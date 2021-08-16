import numpy as np

vectorListFilePath = 'clusteringFiles/vector_list.txt'
savedFilePath = 'clusteringFiles/vector_list.npy'
vectorList = []

def readVectorFile(path):
    vectorListFile = open(path, 'r')

    line = vectorListFile.readline()
    while line:
        lineList = line.split(',')
        vectorList.append([int(num_str) for num_str in lineList])
        line = vectorListFile.readline()

    vectorListFile.close()

readVectorFile(vectorListFilePath)

np.save(savedFilePath, vectorList)