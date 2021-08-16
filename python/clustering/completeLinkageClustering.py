import sklearn.metrics
import time
import sys
import math
import random
import copy
import numpy as np
import matplotlib.pyplot as plt

# Matrix file name to read from
MATRIX_FILE_NAME = 'clusteringFiles/distance_matrix.npy'

# Read the .npy file with the distance matrix
def readMatrixFile(path):
    global fullDistanceMatrix
    fullDistanceMatrix = np.load(path, allow_pickle = True)
    fullDistanceMatrix = fullDistanceMatrix.tolist()

# Make a copy of the full matrix to use in the clustering
def resetMatrix():
    global distanceMatrix
    distanceMatrix = copy.deepcopy(fullDistanceMatrix)

# Create indexed array of arrays to combine indeces
def createMatrixIndexArray():
    global matrixIndeces
    matrixIndeces = []
    for i in range(len(distanceMatrix)):
        matrixIndeces.append([i])

# Get an array of the minimum distances of the matrix and their location
def getSmallestDistance(randomSelection = False):
    minArray = []
    for i in range(len(distanceMatrix) - 1):
        row = distanceMatrix[i][i+1:len(distanceMatrix[i])]
        rowMin = min(row)
        rowMinIdx = row.index(rowMin) + i + 1
        if len(minArray) < 1 or rowMin < minArray[0][2]:
            minArray = [[i, rowMinIdx, rowMin]]
            continue
        if rowMin == minArray[0][2]:
            minArray.append([i, rowMinIdx, rowMin])
    
    returnValue = minArray[0]
    if randomSelection:
        returnValue = minArray[random.randint(0, len(minArray) - 1)]
    return returnValue

# Combine two indeces by selecting the max distance between them,
# and deleting one of the corresponding rows and columns
def combineMinimumValues():
    minIdx = getSmallestDistance(True)
    for i in range(len(distanceMatrix)):
        if i != minIdx[0] and i != minIdx[1]:
            newDist = max(distanceMatrix[i][minIdx[0]], distanceMatrix[i][minIdx[1]])
            distanceMatrix[i][minIdx[0]] = newDist
            distanceMatrix[minIdx[0]][i] = newDist
    
    del distanceMatrix[minIdx[1]]
    for i in range(len(distanceMatrix)):
        del distanceMatrix[i][minIdx[1]]
    
    for i in range(len(matrixIndeces[minIdx[1]])):
        matrixIndeces[minIdx[0]].append(matrixIndeces[minIdx[1]][i])
    del matrixIndeces[minIdx[1]]

# Create a one dimensional label array to be used in scoring
def createLabelArray():
    global labelList
    labelList = [-1] * len(fullDistanceMatrix)
    for i in range(len(matrixIndeces)):
        for j in range(len(matrixIndeces[i])):
            labelList[matrixIndeces[i][j]] = i

# Run cluster, recording the results for clusters in range (start, end)
def runCluster(start, end, trial):
    while len(distanceMatrix) >= start:
        curLen = len(distanceMatrix)
        if(curLen % 10 == 0):
            percent = math.ceil((1 - ((curLen - start) / (len(fullDistanceMatrix) - start))) * 100)
            sys.stdout.write("\rProgress: %i%%" % percent)
            sys.stdout.flush()
        if(curLen <= end and (curLen % STEP == 0 or curLen < 10)):
            createLabelArray()
            score = sklearn.metrics.silhouette_score(np.array(fullDistanceMatrix, dtype=np.float32), labelList, metric='precomputed')
            scores[trial][int(curLen / STEP) - INIT] = score
        combineMinimumValues()


# Initialize the the distance matrix file
readMatrixFile(MATRIX_FILE_NAME)

# Run cluster from INIT to LAST with a step of STEP for #TRIALS trials,
# recording scores and timing the run, then showing results
INIT = 4500
STEP = 1
LAST = 6000
TRIALS = 5

scores = [[0] * (int((LAST - INIT) / STEP) + 1) for i in range(TRIALS)]

for i in range(TRIALS):
    print('Trial:', (i + 1))
    resetMatrix()
    createMatrixIndexArray()
    
    startTime = time.perf_counter()
    runCluster(INIT, LAST, i)
    endTime = time.perf_counter()

    print('\nTIME: ', (endTime - startTime), 'seconds')
    for j in range(len(scores[i])):
        print((j * STEP) + INIT, ' - ', scores[i][j])
    print()

bestScores = [0] * (int((LAST - INIT) / STEP) + 1)
for i in range(len(scores[0])):
    bestScores[i] = max(np.array(scores)[:,i])

print('Best Scores Overall:')
for i in range(len(bestScores)):
    print((i * STEP) + INIT, ' - ', bestScores[i])

clusterNumbers = []
for i in range(len(bestScores)):
    clusterNumbers.append(INIT + (STEP * i))

plt.plot(clusterNumbers, bestScores, '-o', markersize='5')
plt.show()