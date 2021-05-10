import time
import sys
import random
import math
sys.path.append("/home/pi/.local/lib/python3.7/site-packages")
from rpi_ws281x import *
import argparse

# LED strip configuration:
LED_COUNT      = 845      # Number of LED pixels.
LED_PIN        = 18      # GPIO pin connected to the pixels (18 uses PWM!).
#LED_PIN        = 10      # GPIO pin connected to the pixels (10 uses SPI /dev/spidev0.0).
LED_FREQ_HZ    = 800000  # LED signal frequency in hertz (usually 800khz)
LED_DMA        = 10      # DMA channel to use for generating signal (try 10)
LED_BRIGHTNESS = 255     # Set to 0 for darkest and 255 for brightest
LED_INVERT     = False   # True to invert the signal (when using NPN transistor level shift)
LED_CHANNEL    = 0       # set to '1' for GPIOs 13, 19, 41, 45 or 53

def setBrightnessStrip(strip,brightness):
    strip.setBrightness(brightness)

def getRandomNumWhole(start,end):
    return random.randrange(start,end,1)

def getRandomNumHun(start,end):
    start*=100
    end*=100
    num = random.randrange(start,end,1)
    return num/100.0

def colorWipe(r,g,b, delay, step):
    """Wipe color across display a pixel at a time."""
    for i in range(0,strip.numPixels(),step):
        for x in range(0,step):
            strip.setPixelColor(i+x, Color(r,g,b))
        strip.show()
        time.sleep(delay)

def setSolid(r,g,b):
    for i in range (0,LED_COUNT):
        strip.setPixelColor(i, Color(r,g,b))
    strip.show()


def sendPulse():
    c = 24

def userPulses(r,g,b, random, speed):
    c = r

# seconds,delay,start/end color, min/max size, min/max speed, min/max spacing
def chillStart(secs, delay, valArr, sizeArr, speedArr, spacingArr):
    stripArr = list(range(845))
    currentFilled = 0
    nodeList = []
    while(currentFilled<(844-sizeArr[1]-spacingArr[1])):
        rgb = getRainbowValRGB(getRandomNumWhole(valArr[0],valArr[1]))
        r = rgb[0]
        g = rgb[1]
        b = rgb[2]
        size = getRandomNumWhole(sizeArr[0],sizeArr[1])
        speed = getRandomNumHun(speedArr[0],speedArr[1])
        loc = currentFilled
        nodeList.append([r,g,b,size,speed,loc])
        currentFilled = currentFilled+size+getRandomNumWhole(spacingArr[0],spacingArr[1])
    
    for x in range(0,round(secs*(1/delay))):
        for i in range(0,len(stripArr)):
            stripArr[i] = [0,0,0,0]
        
        for i in range(0,len(nodeList)):
            curNode = nodeList[i]
            loc = curNode[5]
            right = loc-math.floor(loc)
            left = 1-right
            
            curStrip = stripArr[math.floor(loc)]
            stripArr[math.floor(loc)] = [curStrip[0]+round(curNode[0]*left),curStrip[1]+round(curNode[1]*left),curStrip[2]+round(curNode[2]*left),curStrip[3]+1]
            
            if(right>0):
                rightLoc = math.floor(loc)+curNode[3]
                if(rightLoc>844):
                    rightLoc-=845
                curStrip = stripArr[rightLoc]
                stripArr[rightLoc] = [curStrip[0]+round(curNode[0]*right),curStrip[1]+round(curNode[1]*right),curStrip[2]+round(curNode[2]*right),curStrip[3]+1]
            
            if(curNode[3]>1):
                for j in range(math.floor(loc)+1,math.floor(loc)+curNode[3],1):
                    if(j>844):
                        j-=845
                    curStrip = stripArr[j]
                    stripArr[j] = [curStrip[0]+curNode[0],curStrip[1]+curNode[1],curStrip[2]+curNode[2],curStrip[3]+1]
            
            nodeList[i][5] = loc+curNode[4]
            if(nodeList[i][5]>=845):
                nodeList[i][5]-=845
        
        for i in range(0,len(stripArr)):
            curStrip = stripArr[i]
            factor = curStrip[3]
            if(factor>0):
                strip.setPixelColor(i,Color(round(curStrip[0]/factor),round(curStrip[1]/factor),round(curStrip[2]/factor)))
            else:
                strip.setPixelColor(i,Color(0,0,0))
        
        strip.show()
        time.sleep(delay)


def userLeft():
    global mA
    mA = -1

def userRight():
    global mA
    mA = 1

def userStop():
    global mA
    mA = 0

def setMvtemp():
    global mV
    mV = 0

mA = 0.1
mV = 0.1
def userControl(r,g,b, delay, secs):
    stripArr = list(range(845))

    mX = 11
    # mV = 0
    
    mKMax = 0.1
    mKMin = 0.01
    
    nodes = list(range(110))
    colStr = 0.05
    nodeR = colStr*r
    nodeG = colStr*g
    nodeB = colStr*b
    
    indexLoc = 1
    strengthIndex = 0
    strCounter = 0
    
    for i in range(0,110):
        dist = getDistVal(i)*indexLoc
        nodes[i] = [dist,mX+dist,0,mKMax - ((mKMax/55)*strengthIndex)+mKMin,1 - ((1/55)*strengthIndex)]
        indexLoc*=-1
        strCounter+=1
        if(strCounter==2):
            strCounter=0
            strengthIndex+=1

    for x in range(0,round(secs*(1/delay))):
        if(x>50):
            setMvtemp()
            userStop()
        for i in range(0,len(stripArr)):
            stripArr[i] = [0,0,0,0]
        
        stripArr = leftRight(mX,stripArr,r,g,b)
        
        for i in range(0,len(nodes)):
            curNode = nodes[i]
            nA = curNode[3]*(curNode[0]-(curNode[1]-mX))
            nV = curNode[2]+nA
            nX = curNode[1]
            
            stripArr = leftRight(nX,stripArr,nodeR,nodeG,nodeB)

            nodes[i][1]=curNode[1]+nV
            nodes[i][2]=nV
        
        global mV
        mV+=mA
        mX+=mV
        if(mX>=845):
            mX-=845

        for i in range(0,len(stripArr)):
            curStrip = stripArr[i]
            factor = curStrip[3]
            if(factor>0):
                for x in range(0,3):
                    if(curStrip[x]>255):
                        stripArr[i][x] = 255
                strip.setPixelColor(i,Color(round(stripArr[i][0]),round(stripArr[i][1]),round(stripArr[i][2])))
            else:
                strip.setPixelColor(i,Color(0,0,0))
        
        strip.show()
        time.sleep(delay)

def leftRight(x,arr,r,g,b):
    right = x-math.floor(x)
    left = 1-right
    leftLoc = math.floor(x)
    rightLoc = math.floor(x)+1
    if(leftLoc>844):
        leftLoc-=845

    curStrip = arr[leftLoc]
    arr[leftLoc] = [round(left*r)+curStrip[0],round(left*g)+curStrip[1],round(left*b)+curStrip[2], curStrip[3]+1]

    if(right>0):
        if(rightLoc>844):
            rightLoc-=845
        curStrip = arr[rightLoc]
        arr[rightLoc] = [round(right*r)+curStrip[0],round(right*g)+curStrip[1],round(right*b)+curStrip[2], curStrip[3]+1]

    return arr

def getDistVal(i):
    if(i<20):
        return 1
    elif(i<38):
        return 2
    elif(i<54):
        return 3
    elif(i<68):
        return 4
    elif(i<80):
        return 5
    elif(i<90):
        return 6
    elif(i<98):
        return 7
    elif(i<104):
        return 8
    elif(i<108):
        return 9
    elif(i<110):
        return 10
    return -1

def explosion(startVal, endVal):
    c = startVal

def disco(random, delay, smooth):
    c= delay

def wormChase(r, g, b, cycles, len):
    colorArr = [0,-84,-168,-252,-336,-420,-504,-588,-672,-756]
    
    rStep = r/len
    gStep = g/len
    bStep = b/len
    
    rList = list(range(len))
    gList = list(range(len))
    bList = list(range(len))
    
    done = False
    cycleMeasure = 0
    
    for i in range(0,len):
        rList[i] = round(r-(rStep*(i+1)))
        gList[i] = round(g-(gStep*(i+1)))
        bList[i] = round(b-(bStep*(i+1)))
    
    for i in range(0,845*cycles):
        if(cycleMeasure<844):
            cycleMeasure+=1
        else:
            done = True
        for x in range(0,10):
            strip.setPixelColor(colorArr[x], Color(r,g,b))
            for y in range(1,len+1):
                loc = colorArr[x]-y
                if(loc<0 and done):
                    loc+=845
                if(loc>-1):
                    strip.setPixelColor(loc, Color(rList[y-1],gList[y-1],bList[y-1]))
            colorArr[x]+=1
            if(colorArr[x]>844):
                colorArr[x]=0
        strip.show()
        time.sleep(0.001)

def getRainbowValRGB(n):
    n = round(n)
    if(n<256):
        return [255,n,0]
    elif(n<511):
        return [255-(n-255),255,0]
    elif(n<766):
        return [0,255,(n-510)]
    elif(n<1020):
        return [0,255-(n-765),255]
    elif(n<1275):
        return [(n-1020),0,255]
    else:
        return [255,0,255-(n-1275)]

def getRainbowVal(n):
    n = round(n)
    if(n<256):
        return Color(255,n,0)
    elif(n<511):
        return Color(255-(n-255),255,0)
    elif(n<766):
        return Color(0,255,(n-510))
    elif(n<1020):
        return Color(0,255-(n-765),255)
    elif(n<1275):
        return Color((n-1020),0,255)
    else:
        return Color(255,0,255-(n-1275))

def rainbow(speed,freq,cycles,step):
    startNum = 0
    numStep = 1530/(845.0/freq)
    
    for x in range((845*cycles)):
        curNum = startNum
        for i in range(LED_COUNT-1, -1, -1):
            strip.setPixelColor(i,getRainbowVal(curNum))
            curNum+=numStep
            if(curNum>1530):
                curNum-=1530
        strip.show()
        startNum+=step
        if(startNum>1530):
            startNum-=1530
        time.sleep(speed)

if __name__ == '__main__':
    # Process arguments
    parser = argparse.ArgumentParser()
    parser.add_argument('-c', '--clear', action='store_true', help='clear the display on exit')
    args = parser.parse_args()

    # Create NeoPixel object with appropriate configuration.
    strip = Adafruit_NeoPixel(LED_COUNT, LED_PIN, LED_FREQ_HZ, LED_DMA, LED_INVERT, LED_BRIGHTNESS, LED_CHANNEL)
    # Intialize the library (must be called once before other functions).
    strip.begin()

    print ('Press Ctrl-C to quit.')
    if not args.clear:
        print('Use "-c" argument to clear LEDs on exit')

    try:

        while True:
            # wormChase(255,0,255, 10, 60)
            # rainbow(0.001,4,5,15)
            # seconds,delay,start/end color, min/max size, min/max speed, min/max spacing
            # chillStart(60,0.001,[0,255],[1,5],[0.05,0.8],[1,4])
            userControl(255,0,0, 0.001,30)
            time.sleep(10)

    except KeyboardInterrupt:
        if args.clear:
            colorWipe(0,0,0, 0.001, 10)