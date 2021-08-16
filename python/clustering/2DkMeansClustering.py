import math
import random
import sklearn.metrics
import numpy as np
import matplotlib.pyplot as plt
import matplotlib.colors as mcolors
plt.style.use('dark_background')

COLOR_LIST = list(mcolors.CSS4_COLORS)
MARKER_MAX_SIZE = 30

VECTOR_FILE_NAME = 'clusteringFiles/vector_list.txt'

CONVERGENCE_FACTOR = .0001
GRAPH_X_MAX = 10000
GRAPH_Y_MAX = 10000

INIT = 5
LAST = 5

vectorList = []
pairList = []
labelList = []
clusterCenterList = []
clusterDeviationList = []
emptyClusterList = []
ranges = [[0, 1], [0, 1]]

bestClusterPath = []
bestLabelList = []
tempClusterPath = []
scores = []
maxScore = 0

def readVectorFile(path):
    vectorListFile = open(path, 'r')

    line = vectorListFile.readline()
    while line:
        lineList = line.split(',')
        vectorList.append([int(num_str) for num_str in lineList])
        line = vectorListFile.readline()

    vectorListFile.close()

# distSum = 0
#     for i in range(len(v)):
#         for j in range(i, len(v)):
#             distSum += abs(v[i] - v[j])
#     return 6 * distSum
def normalizedX(v):
    return 8 * pow(sum(v) / len(v), 2)

def normalizedY(v):
    total = 0
    for n in v:
        total += pow(n, 2)
    return total

def createPairs():
    for vector in vectorList:
        x = normalizedX(vector)
        y = normalizedY(vector)
        if(x > ranges[0][1]):
            ranges[0][1] = x
        if(y > ranges[1][1]):
            ranges[1][1] = y
        pairList.append([x,y])
    global labelList
    labelList = [-1] * len(pairList)

def pythagoreanDistance(vOne, vTwo):
    return abs( math.sqrt( ( (vTwo[0]-vOne[0]) ** 2) + ( (vTwo[1]-vOne[1]) ** 2) ) )

def getRandomSign():
    if(random.uniform(0,1) > 0.5):
        return -1
    return 1

def getClosestCluster(v):
    distances = []
    for cluster in clusterCenterList:
        distances.append(pythagoreanDistance(cluster, v))
    return distances.index(min(distances))

def assignLabels():
    for i in range(len(pairList)):
        closestClusterIndex = getClosestCluster(pairList[i])
        labelList[i] = closestClusterIndex
        clusterNodeCount[closestClusterIndex] += 1

def checkForEmptyClusters():
    checkArray = []
    emptyClusterList.clear()
    for label in labelList:
        if(label not in checkArray):
            checkArray.append(label)
    if(len(checkArray) == len(clusterCenterList)):
        return 1
    for i in range(len(clusterCenterList)):
        if i not in checkArray:
            emptyClusterList.append(i)
    return -1

def reassignEmptyClusters():
    for i in emptyClusterList:
        clusterCenterList[i] = getRandomClusterCenter()

def getRandomClusterCenter():
    halfXRange = ranges[0][1]/2
    halfYRange = ranges[1][1]/2
    x = halfXRange + (getRandomSign() * (pow(random.uniform(0,1), 2)) * halfXRange)
    y = halfYRange + (getRandomSign() * (pow(random.uniform(0,1), 2)) * halfYRange)
    return [x,y]

def createRandomClusterCenters(r):
    for i in range(r):
        clusterCenterList.append(getRandomClusterCenter())
        clusterDeviationList.append([0,0])
    resetNodeCount()
    assignLabels()
    check = checkForEmptyClusters()
    while(check != 1):
        reassignEmptyClusters()
        resetNodeCount()
        assignLabels()
        check = checkForEmptyClusters()
    

def resetDeviationList(r):
    for i in range(r):
        clusterDeviationList[i] = [0,0]

def resetNodeCount():
    global clusterNodeCount
    clusterNodeCount = [0] * len(clusterCenterList)

def adjustMeanClusterCenters():
    for i in range(len(pairList)):
        clusterIndex = labelList[i]
        clusterDeviationList[clusterIndex][0] += pairList[i][0] - clusterCenterList[clusterIndex][0]
        clusterDeviationList[clusterIndex][1] += pairList[i][1] - clusterCenterList[clusterIndex][1]
    
    converges = 1
    for i in range(len(clusterDeviationList)):
        factor = clusterNodeCount[i]
        if(factor != 0):
            clusterDeviationList[i][0] /= factor
            clusterDeviationList[i][1] /= factor
            if(abs(clusterDeviationList[i][0]) > CONVERGENCE_FACTOR and abs(clusterDeviationList[i][1]) > CONVERGENCE_FACTOR):
                converges = 0
        else:
            converges = -1
    
    resetNodeCount()
    addClusterCentersToPath(clusterCenterList)

    if(converges != 0):
        return converges
    
    for i in range(len(clusterCenterList)):
        clusterCenterList[i][0] += clusterDeviationList[i][0]
        clusterCenterList[i][1] += clusterDeviationList[i][1]
    
    return 0

def addClusterCentersToPath(clusterList):
    for i in range(len(clusterList)):
        tempClusterPath[i][0].append(clusterList[i][0])
        tempClusterPath[i][1].append(clusterList[i][1])

def recordInitialClusterData(r):
    global tempClusterPath
    tempClusterPath = [[[],[]] for i in range(r)]
    addClusterCentersToPath(clusterCenterList)

def recordFinalClusterData(curScore):
    global maxScore
    global bestClusterPath
    global bestLabelList
    if(curScore > maxScore):
        maxScore = curScore
        bestClusterPath = tempClusterPath
        bestLabelList = labelList

def getLastClusterList(cluster, position):
    clusterList = []
    iterations = len(cluster[0][0])
    for i in range(len(cluster)):
        clusterList.append(cluster[i][position][iterations-1])
    return clusterList

def displayGraphRange():
    fullDisplayList = np.array(pairList)
    displayFinalClusterListX = getLastClusterList(bestClusterPath, 0)
    displayFinalClusterListY = getLastClusterList(bestClusterPath, 1)

    fig, axs = plt.subplots(2)

    axs[0].scatter(fullDisplayList[:,0], fullDisplayList[:,1], 1, color='blue')
    axs[0].scatter(displayFinalClusterListX, displayFinalClusterListY, 10, color='red')

    axs[1].plot(list(range(INIT,LAST+1)), scores, '-o', markersize='5', color='white')

    plt.show()

def createMarkerArray(length):
    markerArray = []
    step = MARKER_MAX_SIZE/length
    for i in range(0,length):
        markerArray.append(1 + (step * i))
    return markerArray

def createPairArray(clusterNum):
    pairArray = [[] for i in range(clusterNum)]
    for i in range(len(pairList)):
        pairArray[labelList[i]].append(pairList[i])
    return pairArray

def getColorArray(length):
    colorArray = ['red', 'blue', 'green', 'yellow', 'orange', 'lime', 'cyan', 'navy', 'violet', 'pink']
    if(length <= len(colorArray)):
        return colorArray[0:length]
    
    for i in range(length-len(colorArray)):
        color = COLOR_LIST[random.randint(0,len(COLOR_LIST)-1)]
        while((color in colorArray) or (color == 'black')):
            color = COLOR_LIST[random.randint(0,len(COLOR_LIST)-1)]
        colorArray.append(color)
    
    return colorArray

def displayGraphSingle():
    fullDisplayList = np.array(pairList)
    displayFinalClusterListX = getLastClusterList(bestClusterPath, 0)
    displayFinalClusterListY = getLastClusterList(bestClusterPath, 1)

    fig, axs = plt.subplots(2)

    pairArray = createPairArray(len(bestClusterPath))
    colorArray = getColorArray(len(bestClusterPath))

    for i in range(len(pairArray)):
        scatterX = np.array(pairArray[i])[:,0]
        scatterY = np.array(pairArray[i])[:,1]
        axs[0].set_xlim([0, GRAPH_X_MAX])
        axs[0].set_ylim([0, GRAPH_Y_MAX])
        axs[0].autoscale(False)
        axs[0].scatter(scatterX, scatterY, 1, color=colorArray[i])

    axs[0].scatter(displayFinalClusterListX, displayFinalClusterListY, MARKER_MAX_SIZE, c=colorArray, edgecolors='white')

    axs[1].set_xlim(0, GRAPH_X_MAX)
    axs[1].set_ylim(0, GRAPH_Y_MAX)
    axs[1].autoscale(False)
    axs[1].scatter(fullDisplayList[:,0], fullDisplayList[:,1], 1, color='blue')
    markerArray = createMarkerArray(len(bestClusterPath[0][0]))

    for i in range(len(bestClusterPath)):
        clusterPathArrayX = bestClusterPath[i][0]
        clusterPathArrayY = bestClusterPath[i][1]

        axs[1].plot(clusterPathArrayX, clusterPathArrayY, '-', linewidth='1', color='red')
        axs[1].scatter(clusterPathArrayX, clusterPathArrayY, markerArray, color='red')
    
    plt.show()

def runCluster(r, max_iter = 5):
    clusterCenterList.clear()
    clusterDeviationList.clear()
    createRandomClusterCenters(r)

    recordInitialClusterData(r)

    currentIter = 0
    while currentIter < max_iter:
        converges = adjustMeanClusterCenters()
        if(converges == 1):
            print('converged at ', currentIter, ' iterations')
            break
        if(converges == -1):
            print('factor is 0, exiting')
            break
        assignLabels()
        currentIter+=1

def runRangeOfClusters(start, end):
    for i in range(start, end+1):
        runCluster(i)
        score = sklearn.metrics.silhouette_score(pairList, labelList)
        recordFinalClusterData(score)
        print(i, ' - ', score)
        scores.append(score)
    
    bestClusterIdx = scores.index(max(scores))
    print('MAX: ', max(scores), ' at ', INIT + bestClusterIdx, ' clusters')
    if(end-start > 0):
        displayGraphRange()
    else:
        displayGraphSingle()

readVectorFile(VECTOR_FILE_NAME)
createPairs()
runRangeOfClusters(INIT, LAST)