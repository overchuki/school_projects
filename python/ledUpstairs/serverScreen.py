import time
import sys
sys.path.append("/home/pi/.local/lib/python3.7/site-packages")
from rpi_ws281x import *
import argparse
import socketio
import eventlet
import math
import threading

sio = socketio.Server()
app = socketio.WSGIApp(sio)

LED_COUNT      = 102      # Number of LED pixels.
LED_PIN        = 18      # GPIO pin connected to the pixels (18 uses PWM!).
#LED_PIN        = 10      # GPIO pin connected to the pixels (10 uses SPI /dev/spidev0.0).
LED_FREQ_HZ    = 800000  # LED signal frequency in hertz (usually 800khz)
LED_DMA        = 10      # DMA channel to use for generating signal (try 10)
LED_BRIGHTNESS = 255     # Set to 0 for darkest and 255 for brightest
LED_INVERT     = False   # True to invert the signal (when using NPN transistor level shift)
LED_CHANNEL    = 0       # set to '1' for GPIOs 13, 19, 41, 45 or 53

startBottom = 0
endBottom = 34
startLeft = 35
endLeft = 50
startTop = 51
endTop = 85
startRight = 86
endRight = 101
pixNum = endRight+1

modifierCoefficient = 0.5
fil = 1
filterValues = True

upOld = [[0 for x in range(3)] for y in range(35)]
downOld = [[0 for x in range(3)] for y in range(35)]
leftOld = [[0 for x in range(3)] for y in range(16)]
rightOld = [[0 for x in range(3)] for y in range(16)]

def colorWipe(strip, color):
    """Wipe color across display a pixel at a time."""
    for i in range(startBottom,endRight+1):
        strip.setPixelColor(i, color)
        strip.show()
        time.sleep(0.001)

@sio.event
def disconnect(sid):
    print('disconnect ', sid)
    colorWipe(strip,Color(0,0,0))

@sio.on("change filter")
def adjustFilter(sid,data):
    global filterValues
    global modifierCoefficient
    if(data==0):
        filterValues = False
    else:
        filterValues = True
        modifierCoefficient = data/10.0

def colorModifier(arr,len, filterVal):
    for i in range(0,len):
        maxInd = arr[i].index(max(arr[i]))
        minInd = arr[i].index(min(arr[i]))
        midInd = -1
        for x in range(0,3):
            if(x!=maxInd and x!=minInd):
                midInd = x
        minVal = arr[i][minInd]
        midVal = arr[i][midInd]
        maxVal = arr[i][maxInd]

        if(filterVal == 2):
            topDiff = (maxVal-midVal)/modifierCoefficient
            botDiff = (midVal-minVal)/modifierCoefficient
            minVal = minVal - botDiff
            midVal = midVal - topDiff + botDiff
            maxVal = maxVal + topDiff
            if(maxVal>255):
                    maxVal = 255
            if(midVal<0):
                midVal = 0
            if(midVal>255):
                midVal = 255
            if(minVal<0):
                minVal = 0

        if(maxVal>0 and filterVal == 1):
            maxRatio = maxVal/255
            colRatio = midVal/maxVal
            maxVal = (((1-maxRatio)*modifierCoefficient)+maxRatio)*255
            midVal = midVal*colRatio
            minVal = minVal/(modifierCoefficient*10)
        
        arr[i][maxInd] = maxVal
        arr[i][midInd] = midVal
        arr[i][minInd] = minVal
    return arr

@sio.on("rgb values")
def setRGBs(sid, data):
    timeStart = time.perf_counter()
    up = data["up"]
    down = data["down"]
    left = data["left"]
    right = data["right"]

    if(filterValues):
        up = colorModifier(up,35, fil)
        down = colorModifier(down,35, fil)
        left = colorModifier(left,16, fil)
        right = colorModifier(right,16, fil)
    
    upStep = [[0 for x in range(3)] for y in range(35)]
    downStep = [[0 for x in range(3)] for y in range(35)]
    leftStep = [[0 for x in range(3)] for y in range(16)]
    rightStep = [[0 for x in range(3)] for y in range(16)]
    
    arrIndexUpStep = 0
    for i in range(startTop,endTop+1):
        upStep[arrIndexUpStep][0] = (up[arrIndexUpStep][0]-upOld[arrIndexUpStep][0])/10
        upStep[arrIndexUpStep][1] = (up[arrIndexUpStep][1]-upOld[arrIndexUpStep][1])/10
        upStep[arrIndexUpStep][2] = (up[arrIndexUpStep][2]-upOld[arrIndexUpStep][2])/10
        arrIndexUpStep+=1
    
    arrIndexDownStep = 0
    for i in range(endBottom,startBottom-1,-1):
        downStep[arrIndexDownStep][0] = (down[arrIndexDownStep][0]-downOld[arrIndexDownStep][0])/10
        downStep[arrIndexDownStep][1] = (down[arrIndexDownStep][1]-downOld[arrIndexDownStep][1])/10
        downStep[arrIndexDownStep][2] = (down[arrIndexDownStep][2]-downOld[arrIndexDownStep][2])/10
        arrIndexDownStep+=1

    arrIndexRightStep = 0
    for i in range(startRight,endRight+1):
        rightStep[arrIndexRightStep][0] = (right[arrIndexRightStep][0]-rightOld[arrIndexRightStep][0])/10
        rightStep[arrIndexRightStep][1] = (right[arrIndexRightStep][1]-rightOld[arrIndexRightStep][1])/10
        rightStep[arrIndexRightStep][2] = (right[arrIndexRightStep][2]-rightOld[arrIndexRightStep][2])/10
        arrIndexRightStep+=1

    arrIndexLeftStep = 0
    for i in range(endLeft,startLeft-1,-1):
        leftStep[arrIndexLeftStep][0] = (left[arrIndexLeftStep][0]-leftOld[arrIndexLeftStep][0])/10
        leftStep[arrIndexLeftStep][1] = (left[arrIndexLeftStep][1]-leftOld[arrIndexLeftStep][1])/10
        leftStep[arrIndexLeftStep][2] = (left[arrIndexLeftStep][2]-leftOld[arrIndexLeftStep][2])/10
        arrIndexLeftStep+=1

    for x in range(1,11):
        arrIndexUp = 0
        for i in range(startTop,endTop+1):
            strip.setPixelColor(i, Color(round(upOld[arrIndexUp][0]+(upStep[arrIndexUp][0]*x)),round(upOld[arrIndexUp][1]+(upStep[arrIndexUp][1]*x)),round(upOld[arrIndexUp][2]+(upStep[arrIndexUp][2]*x))))
            arrIndexUp+=1

        arrIndexDown = 0
        for i in range(endBottom,startBottom-1,-1):
            strip.setPixelColor(i, Color(round(downOld[arrIndexDown][0]+(downStep[arrIndexDown][0]*x)),round(downOld[arrIndexDown][1]+(downStep[arrIndexDown][1]*x)),round(downOld[arrIndexDown][2]+(downStep[arrIndexDown][2]*x))))
            arrIndexDown+=1

        arrIndexRight = 0    
        for i in range(startRight,endRight+1):
            strip.setPixelColor(i, Color(round(rightOld[arrIndexRight][0]+(rightStep[arrIndexRight][0]*x)),round(rightOld[arrIndexRight][1]+(rightStep[arrIndexRight][1]*x)),round(rightOld[arrIndexRight][2]+(rightStep[arrIndexRight][2]*x))))
            arrIndexRight+=1
        
        arrIndexLeft = 0
        for i in range(endLeft,startLeft-1,-1):
            strip.setPixelColor(i, Color(round(leftOld[arrIndexLeft][0]+(leftStep[arrIndexLeft][0]*x)),round(leftOld[arrIndexLeft][1]+(leftStep[arrIndexLeft][1]*x)),round(leftOld[arrIndexLeft][2]+(leftStep[arrIndexLeft][2]*x))))
            arrIndexLeft+=1
        
        strip.show()
        time.sleep(0.002)
    resetVals(up,down,left,right)
    timeEnd = time.perf_counter()
    totalTime = timeEnd-timeStart
    # print(totalTime)

def resetVals(u,d,l,r):
    global upOld
    upOld = u
    global downOld
    downOld = d
    global leftOld
    leftOld = l
    global rightOld
    rightOld = r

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
        eventlet.wsgi.server(eventlet.listen(('', 8000)), app)
    except KeyboardInterrupt:
        if args.clear:
            colorWipe(strip, Color(0,0,0))