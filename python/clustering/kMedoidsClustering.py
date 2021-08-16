import sklearn.metrics
import time
import math
import random
import numpy as np
import matplotlib.pyplot as plt

# Matrix file name to read from
MATRIX_FILE_NAME = 'clusteringFiles/distance_matrix.npy'

# Number of random tries for a cluster assignment
MAX_ITERATIONS_FOR_CENTERS = 1000

# Initiate all neccessary lists
distanceMatrix = []
labelList = []
clusterCenterList = []
vectorList = []

# Read the .npy file with the distance matrix
def readMatrixFile(path):
    global distanceMatrix
    distanceMatrix = np.load(path, allow_pickle = True)
    distanceMatrix = distanceMatrix.tolist()

# Reset variables to empty lists
def resetVariables():
    global labelList
    labelList = []
    global clusterCenterList
    clusterCenterList = []

# Initiate r random clusters, making sure there are no repeats and they are as far apart as possible
def assignRandomClusters(r):
    for c in range(r):
        allMinDistances = []
        clusterDistances = []

        for i in range(MAX_ITERATIONS_FOR_CENTERS):
            center = random.randint(0,len(distanceMatrix)-1)
            clusterDistances = []
            
            if(center not in clusterCenterList):
                for cluster in range(len(clusterCenterList)):
                    clusterDistances.append(distanceMatrix[clusterCenterList[cluster]][center])
                
                centerDouble = [center, 0]
                if(len(clusterDistances) > 0):
                    centerDouble = [center, min(clusterDistances)]
                
                allMinDistances.append(centerDouble)
                
                if(len(clusterDistances) == 0):
                    break

        savedDistances = np.array(allMinDistances)[:,1]
        idx = np.where(savedDistances == max(savedDistances))                
        center = allMinDistances[idx[0][0]][0]

        clusterCenterList.append(center)

# Reset label list by finding nearest cluster by shortest edit distance of each cluster center
# Make sure to assign cluster centers to themselves in case of repeated values in the vector list
def assignLabels():
    global vectorList
    vectorList = [[] for i in range(len(clusterCenterList))]
    
    for i in range(len(distanceMatrix)):
        distanceList = []
        atCluster = False
        
        for c in clusterCenterList:
            if(i == c):
                atCluster = True
                break
            else:
                d = distanceMatrix[i][c]
                distanceList.append(d)
        if(atCluster):
            vectorList[clusterCenterList.index(i)].append(i)
        else:
            minIndex = distanceList.index(min(distanceList))
            vectorList[minIndex].append(i)

# Create a 1D version of the 2D vector list for the silhoutte score
def createLabelList():
    global labelList
    labelList = [0] * len(distanceMatrix)
    
    for c in range(len(vectorList)):
        for i in vectorList[c]:
            labelList[i] = c    

# Main function to find new center of each cluster
# Each node is assigned a sum of distances to every other node inside that cluster
# Smallest sum is the new center, if there are no new centers in any cluster, the algorithm converged
def convergeClusters():
    avgDistance = []

    converged = True
    for c in range(len(clusterCenterList)):
        avgDistance.append([0] * len(vectorList[c]))
        
        for i in range(len(vectorList[c])):
            for member in vectorList[c]:
                avgDistance[c][i] += distanceMatrix[vectorList[c][i]][member]
        
        newCenter = vectorList[c][avgDistance[c].index(min(avgDistance[c]))]
        if newCenter != clusterCenterList[c]:
            converged = False
            clusterCenterList[c] = newCenter
    
    if(converged):
        return 1
    return 0

# Runs cluster with r centers and given max iterations
def runCluster(r, max_iter):
    resetVariables()
    assignRandomClusters(r)
    assignLabels()
    
    for i in range(max_iter):
        conv = convergeClusters()
        assignLabels()
        if conv == 1:
            print('Converged at iteration: ', i)
            break
    
    createLabelList()

# Run a range of clusters from int start to int end, inclusive, with default max iterations at 10
# Appends scores to 2D array, in case of multiple trials
def runRangeOfClusters(start, end, max_iter = 10):
    for i in range(start, end+1):
        start = time.perf_counter()
        runCluster(i, max_iter)
        end = time.perf_counter()
        
        score = sklearn.metrics.silhouette_score(np.array(distanceMatrix, dtype=np.float32), labelList, metric='precomputed')
        print(i, ' - ', score, ': ', (end-start), 'seconds')
        scores[i-INIT].append(score)
    
    npArrCurTrial = np.array(scores)[:,len(scores[0])-1]
    bestScore = max(npArrCurTrial)
    bestClusterIdx = np.where(npArrCurTrial == bestScore)
    print('MAX: ', bestScore, ' at ', INIT + bestClusterIdx[0], ' clusters\n')

# Run the program, printing scores as they come in
# Best scores printed at the end, and displayed in a plot
readMatrixFile(MATRIX_FILE_NAME)

INIT = 5
LAST = 5
TRIAL_NUM = 5

scores = [[] for i in range((LAST-INIT)+1)]

for i in range(TRIAL_NUM):
    print('TRIAL:', i)
    runRangeOfClusters(INIT, LAST)

bestScores = []
for i in range(len(scores)):
    bestScores.append(max(scores[i]))

print('Best Scores from Each Trial:')
for i in range(len(scores)):
    print((i + INIT), ' - ', bestScores[i])

plt.plot(list(range(INIT,LAST+1)), bestScores, '-o', markersize='5')
plt.show()

# Code for checking cluster center assignment and its distances

# assignRandomClusters(100)

# distMat = [[0] * len(clusterCenterList) for i in range(len(clusterCenterList))]
# for i in range(len(clusterCenterList)):
#     for j in range(i):
#         d = distanceMatrix[clusterCenterList[i]][clusterCenterList[j]]
#         distMat[i][j] = d
#         distMat[j][i] = d

# for i in range(len(distMat)):
#     print(distMat[i])