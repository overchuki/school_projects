from PIL import ImageGrab
import time
import socketio
import sys
import threading
import tkinter as tk

sio = socketio.Client()

SCREEN_WIDTH = ImageGrab.grab().size[0]
SCREEN_HEIGHT = ImageGrab.grab().size[1]
RECTANGLE_SIZE = 200
ignoreGrayLight = False
threadDead = False

infoNeeded = True
timeDelay = 0.15

connected = False

@sio.event
def connect():
    print("I'm connected!")
    global connected
    connected = True

@sio.event
def connect_error(e):
    print("The connection failed!")

@sio.event
def disconnect():
    print("I'm disconnected!")
    global connected
    connected = False

class Application(tk.Frame):
    def __init__(self, master=None):
        super().__init__(master)
        self.master = master
        self.pack()
        self.create_widgets()

    def create_widgets(self):
        self.connectLabel = tk.Label(self, text = "Not Sending", fg="red")
        self.connectLabel.pack(side="top")

        self.launchBtn = tk.Button(self, text = "Launch", state = "normal", command = self.launchDisplay)
        self.launchBtn.pack(side="top")

        self.filterStrength = tk.Scale(self, from_=0, to=10, orient="horizontal")
        self.filterStrength.set(5)
        self.filterStrength.pack(side="top")

        self.filterBtn = tk.Button(self, text = "Change Filter", state = "normal", command = self.sendFilter)
        self.filterBtn.pack(side="top")

        self.quit = tk.Button(self, text="QUIT", fg="red", command=self.on_closing)
        self.quit.pack(side="bottom")

        sio.connect('http://192.168.1.189:8000')

    def launchDisplay(self):
        if(connected):
            self.launchBtn["state"] = "disabled"
            self.connectLabel["text"] = "Sending"
            self.connectLabel["fg"] = "green"
            infoThread = threading.Thread(target=infoLoop)
            infoThread.start()
            dataThread = threading.Thread(target=loop)
            dataThread.start()

    def sendFilter(self):
        if(connected):
            sio.emit("change filter", self.filterStrength.get())

    def on_closing(self):
        self.master.destroy
        destroy()

def loop():
    while True:
        if(threadDead):
            break
        time.sleep(timeDelay)
        sio.emit("rgb values", curInfo)
        global infoNeeded
        infoNeeded = True

def infoLoop():
    while True:
        if(threadDead):
            break
        if(infoNeeded):
            getAve()
        time.sleep(0.01)

def modifyArr(arr,r):
    arrNew = [[0 for x in range(3)] for y in range(r)]
    for i in range(0,r):
        tot = arr[i][3]
        if(tot>0):
            arrNew[i][0] = round(arr[i][0]/tot)
            arrNew[i][1] = round(arr[i][1]/tot)
            arrNew[i][2] = round(arr[i][2]/tot)
    return arrNew

def getxArr(img,yStart,yEnd):
    arr = [[0 for x in range(4)] for y in range(35)]
    for x in range(15, 1905, 10):
        for y in range(yStart,yEnd,10):
            rgb = img[x,y]
            r = rgb[0]
            g = rgb[1]
            b = rgb[2]
            i = (x-15)//54
            if(ignoreGrayLight):
                if(abs(r-g)>5 or abs(r-b)>5 or abs(b-g)>5):
                    arr[i][0]+=r
                    arr[i][1]+=g
                    arr[i][2]+=b
                    arr[i][3]+=1
            else:
                arr[i][0]+=r
                arr[i][1]+=g
                arr[i][2]+=b
                arr[i][3]+=1
    arr = modifyArr(arr,35)
    return arr

def getyArr(img,xStart,xEnd):
    arr = [[0 for x in range(4)] for y in range(16)]
    for x in range(xStart, xEnd, 10):
        for y in range(5,869,10):
            rgb = img[x,y]
            r = rgb[0]
            g = rgb[1]
            b = rgb[2]
            i = (y-5)//54
            if(ignoreGrayLight):
                if(abs(r-g)>5 or abs(r-b)>5 or abs(b-g)>5):
                    arr[i][0]+=r
                    arr[i][1]+=g
                    arr[i][2]+=b
                    arr[i][3]+=1
            else:
                arr[i][0]+=r
                arr[i][1]+=g
                arr[i][2]+=b
                arr[i][3]+=1
    arr = modifyArr(arr,16)
    return arr

def getAve():
    img = ImageGrab.grab().load()
    upAve = getxArr(img,0,RECTANGLE_SIZE)
    downAve = getxArr(img,SCREEN_HEIGHT-RECTANGLE_SIZE,SCREEN_HEIGHT)
    leftAve = getyArr(img,0,RECTANGLE_SIZE)
    rightAve = getyArr(img,SCREEN_WIDTH-RECTANGLE_SIZE,SCREEN_WIDTH)
    global curInfo
    curInfo = {"up": upAve, "down": downAve, "left": leftAve, "right": rightAve}
    global infoNeeded
    infoNeeded = False

def destroy():
    print("ending program")
    global threadDead
    threadDead = True
    time.sleep(0.1)
    sio.disconnect()
    sys.exit()

def windowClose():
    destroy()

try:
    root = tk.Tk()
    root.geometry("300x150")
    root.protocol("WM_DELETE_WINDOW", windowClose)
    app = Application(master=root)
    app.mainloop()
except KeyboardInterrupt:
    destroy()