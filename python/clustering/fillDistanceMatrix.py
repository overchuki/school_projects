import numpy as np
import time
import math

# Vector file name to read from and matrix file name to create
VECTOR_FILE_NAME = 'clusteringFiles/vector_list.npy'
MATRIX_FILE_NAME = 'clusteringFiles/distance_matrix.npy'

# Initiate vector list, dist matrix
vectorList = []
distanceMatrix = []

# Read the vector file, splitting and parsing each value from the text file
def readVectorFile(path):
    global vectorList
    vectorList = np.load(VECTOR_FILE_NAME, allow_pickle = True)
    vectorList = vectorList.tolist()

# Levenshtein distance function publically published
def editDistance(vOne, vTwo):
    len1 = len(vOne) + 1
    len2 = len(vTwo) + 1
    d = [[0] * (len2) for i in range(len1)]

    for i in range(1, len1):
        d[i][0] = i
    for j in range(1, len2):
        d[0][j] = j
    
    for j in range(1, len2):
        for i in range(1, len1):
            subCost = 1
            if(vOne[i-1] == vTwo[j-1]):
                subCost = 0
            
            d[i][j] = min(d[i-1][j] + 1, d[i][j-1] + 1, d[i-1][j-1] + subCost)

    return d[len1-1][len2-1]

# Another way of getting distance for experimentation
def euclideanDistance(v1,v2):
    total = 0
    for i in range(max(len(v1),len(v2))):
        dOne = 0
        dTwo = 0
        if(i < len(v1)):
            dOne = v1[i]
        if(i < len(v2)):
            dTwo = v2[i]
        total += pow((dOne - dTwo), 2)
    return math.sqrt(total)

# Create matrix with dimensions from the vector file
def setUpMatrix():
    global distanceMatrix
    distanceMatrix = [[0] * len(vectorList) for i in range(len(vectorList))]

# Fill top half triangularly, filling the bottom half too for the silhoutte function, leaving the diagonal as 0
def fillDistanceMatrix():
    for column in range(1, len(distanceMatrix)):
        if(column % 100 == 0):
            print(column)
        for row in range(column):
            d = editDistance(vectorList[column], vectorList[row])
            distanceMatrix[row][column] = d
            distanceMatrix[column][row] = d

# Read vector, fill matrix (keeping track of time), and save as .npy file for quick access
readVectorFile(VECTOR_FILE_NAME)
setUpMatrix()
print('matrix: ', len(distanceMatrix), 'x', len(distanceMatrix[0]))

start = time.perf_counter()
fillDistanceMatrix()
end = time.perf_counter()
print(end-start)

np.save(MATRIX_FILE_NAME, distanceMatrix)