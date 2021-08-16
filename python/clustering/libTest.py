import sklearn.metrics
import matplotlib.pyplot as plt
import numpy as np
import time
import math
import matplotlib.colors as mcolors
import sys

# xy = np.array(np.random.random((100,2)))

# fig, axs = plt.subplots(2)

vectorList = []

# iteration = 0
# def editDistance(vOne, vTwo):
#     global iteration
#     iteration+=1
#     if(iteration > 1000):
#         return math.floor((len(vOne) + len(vTwo))/2)
#     if(len(vTwo) == 0):
#         return len(vOne)
#     if(len(vOne) == 0):
#         return len(vTwo)
#     if(vOne[0] == vTwo[0]):
#         return editDistance(tail(vOne), tail(vTwo))
#     return 1 + min(
#         editDistance(tail(vOne), vTwo),
#         editDistance(vOne, tail(vTwo)),
#         editDistance(tail(vOne), tail(vTwo))
#     )

# def lcs(X, Y, m, n):
#     if m == 0 or n == 0:
#        return 0
#     elif X[m-1] == Y[n-1]:
#        return 1 + lcs(X, Y, m-1, n-1)
#     else:
#        return max(lcs(X, Y, m, n-1), lcs(X, Y, m-1, n))

# def tail(vector):
#     return vector[1:len(vector)]

def readVectorFile():
    vectorListFile = open('vector_list.txt', 'r')

    line = vectorListFile.readline()
    while line:
        lineList = line.split(',')
        vectorList.append([int(num_str) for num_str in lineList])
        line = vectorListFile.readline()

    vectorListFile.close()

def printMatrix(m, r, c):
    for i in range(min(len(m), r)):
        print(m[i][0:min(len(m[i])-1, c)])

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


listSize = 1000
distanceMatrix = [[0] * listSize for i in range(listSize)]

v1 = [30,30,14,13,15,2,20,11,21,8]
v2 = [18,13,20,30,26,13,1,30]
v3 = [30,30,14]
v4 = [23,41,32]
v5 = [30]
v6 = [17,27,12,14,29,2,25,8,26,26]
v7 = [5,26,22,14,25,5,30,14,10,17,20,27,14,8,13,3]

v8 = [9,8,8]
v9 = [10,2,10,10]
v10 = [9,5,10]

vectorMatrix = []
vectorMatrix.append(v1)
vectorMatrix.append(v2)
vectorMatrix.append(v3)
vectorMatrix.append(v4)

scores = [[1,2,3],[1,2,3],[1,2,3],[1,2,3]]

# storedVectors = np.array(scores)
# print(storedVectors[:,0])

# def euclideanDistance(v1,v2):
#     total = 0
#     for i in range(max(len(v1),len(v2))):
#         dOne = 0
#         dTwo = 0
#         if(i < len(v1)):
#             dOne = v1[i]
#         if(i < len(v2)):
#             dTwo = v2[i]
#         total += pow((dOne - dTwo), 2)
#     return math.sqrt(total)

# print(euclideanDistance([5,5], [1,1]))
# print(np.array(scores)[:,len(scores[0])-1])

start = time.perf_counter()
# for i in range(100000):
# readVectorFile()
# print(editDistance(v1,v7))

# np.save('testFile.npy', vectorMatrix)
# matrix = np.load('clusteringFiles/eucl_distance_matrix.npy', allow_pickle = True)
# printMatrix(matrix, 10, 10)

# arr = np.load('clusteringFiles/vector_list.npy', allow_pickle = True)
# arr.tolist()
# print(arr[0])

for i in range(100):
    sys.stdout.write("\r%i%%" % i)
    sys.stdout.flush()
    time.sleep(0.1)

# print([i[0] for i in vectorMatrix])
end = time.perf_counter()
# print(end-start)

# matrix = [[0] * 10 for i in range(10)]
# print(matrix)
# plt.show()

# nodes = [
#     [0,6,2,8],
#     [6,0,9,1],
#     [2,9,0,7],
#     [8,1,7,0]
# ]

# clusterAssignment = [0,1,0,1]

# print(sklearn.metrics.silhouette_score(nodes, clusterAssignment))

# colors = list(mcolors.CSS4_COLORS)

# print(colors.index('black'))