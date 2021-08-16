import sklearn.metrics
import random
import time
import math

VECTOR_FILE_NAME = 'toy_vector_list.txt'
INIT = 5
LAST = 5
CONVERGENCE_EFFICIENCY_FACTOR = 0.1
ITERATION_MAX = 100

vectorList = []
distanceMatrix = []
labelList = []
clusterCenterList = []
clusteredVectorList = []

def readVectorFile(path):
    vectorListFile = open(path, 'r')

    line = vectorListFile.readline()
    while line:
        lineList = line.split(',')
        vectorList.append([int(num_str) for num_str in lineList])
        line = vectorListFile.readline()

    vectorListFile.close()

def editDistance(vOne, vTwo):
    global iteration
    iteration+=1
    if(iteration > ITERATION_MAX):
        return math.floor((len(vOne) + len(vTwo))/2)
    if(len(vTwo) == 0):
        return len(vOne)
    if(len(vOne) == 0):
        return len(vTwo)
    if(vOne[0] == vTwo[0]):
        return editDistance(tail(vOne), tail(vTwo))
    return 1 + min(
        editDistance(tail(vOne), vTwo),
        editDistance(vOne, tail(vTwo)),
        editDistance(tail(vOne), tail(vTwo))
    )

def tail(vector):
    return vector[1:len(vector)]

def getAndPutEditDistance(vOne,vTwo, iOne, iTwo):
    d = distanceMatrix[iOne][iTwo]
    if(d == 0):
        global iteration
        iteration = 0
        d = editDistance(vOne, vTwo)
        distanceMatrix[iOne][iTwo] = d
        distanceMatrix[iTwo][iOne] = d
    return d

def resetVariables():
    global distanceMatrix
    distanceMatrix = [[0] * len(vectorList) for i in range(len(vectorList))]
    global labelList
    labelList = [-1] * len(vectorList)

def fillDistanceMatrix():
    for column in range(len(labelList)):
        for row in range(column):
            distance = getAndPutEditDistance(vectorList[column], vectorList[row], row, column)

def distributeVectorsToNodes(similarityFactor):
    nodeList = []
    for i in range(len(vectorList)):
        if(i%10 == 0):
            print('\n'+len(nodeList))
        notAssigned = True
        for node in nodeList:
            editNode = getAndPutEditDistance(vectorList[i], node[0], i, vectorList.index(node[0]))
            if(editNode <= similarityFactor):
                node.append(vectorList[i])
                notAssigned = False
                break
        if notAssigned:
            nodeList.append([vectorList[i]])
    # print(len(nodeList))
    # print(nodeList[0][:10])

def assignRandomClusters(r):
    for i in range(r):
        center = random.randint(0,len(vectorList))
        while center in clusterCenterList:
            center = random.randint(0,len(vectorList)-1)
        clusterCenterList.append(center)

def assignLabels():
    global clusteredVectorList
    clusteredVectorList = [[] for i in range(len(clusterCenterList))]
    for i in range(len(vectorList)):
        distanceList = []
        for c in clusterCenterList:
            d = getAndPutEditDistance(vectorList[i], vectorList[c], i, c)
            distanceList.append(d)
        minIndex = distanceList.index(min(distanceList))
        clusteredVectorList[minIndex].append(i)

def createLabelList():

    print()

def convergeClusters():
    avgDistanceIndeces = [[] for i in range(len(clusterCenterList))]
    avgDistance = [[] for i in range(len(clusterCenterList))]
    for c in range(len(clusterCenterList)):
        avgDistanceIndeces[c].append(clusterCenterList[c])
        for i in range(math.ceil(len(clusteredVectorList[c]) * CONVERGENCE_EFFICIENCY_FACTOR)):
            idx = random.randint(0, len(clusteredVectorList[c])-1)
            while idx in avgDistanceIndeces[c]:
                idx = random.randint(0, len(clusteredVectorList[c])-1)
            avgDistanceIndeces[c].append(clusteredVectorList[c][idx])
        avgDistance[c] = [0] * len(avgDistanceIndeces[c])

    converged = True
    for c in range(len(clusterCenterList)):
        for i in range(len(avgDistanceIndeces[c])):
            for member in range(len(avgDistanceIndeces[c])):
                if i != member:
                    d = getAndPutEditDistance(vectorList[avgDistanceIndeces[c][i]], vectorList[avgDistanceIndeces[c][member]], i, member)
                    avgDistance[c][i]+=d
        newCenter = avgDistanceIndeces[c][avgDistance[c].index(min(avgDistance[c]))]
        if newCenter != clusterCenterList[c]:
            converged = False
            clusterCenterList[c] = newCenter
    
    if(converged):
        return 1
    return 0

def runCluster(r, max_iter = 5):
    assignRandomClusters(r)
    assignLabels()
    for i in range(max_iter):
        conv = convergeClusters()
        assignLabels()
        if conv == 1:
            print('Converged at iteration: ', i)
            break

def runRangeOfClusters(start, end):
    print()


readVectorFile(VECTOR_FILE_NAME)
resetVariables()

start = time.perf_counter()

runCluster(5, 1)

end = time.perf_counter()
print(end-start)

