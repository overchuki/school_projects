var canvas = document.getElementById("canvas");
var c = canvas.getContext("2d");

var started = true;
var lastHit = 0;

var x = canvas.width/2-100;
var y = canvas.height/2;

var stopped = false;

var xDir = 1;
var yDir = 1;

var xSpeed = ((Math.random()+2)*2)*xDir;
var ySpeed = ((Math.random()+2)*2)*xDir;

var lx = 5;
var ly = (canvas.height/2)-40;

var rx = canvas.width-15;
var ry = (canvas.height/2)-40;

var lScore = 0;
var rScore = 0;

var startLeftUp = false;
var startLeftDown = false;
var startRightUp = false;
var startRightDown = false;

c.fillStyle="white";

document.onkeydown=function(event) {
    if(event.which===87){
        startLeftUp=true;
    }
    if(event.which===83){
        startLeftDown=true;
    }
    if(event.which===38){
        startRightUp=true;
    }
    if(event.which===40) {
        startRightDown=true;
    }
}
document.onkeyup=function(event) {
    if(event.which===87){
        startLeftUp=false;
    }
    if(event.which===83){
        startLeftDown=false;
    }
    if(event.which===38){
        startRightUp=false;
    }
    if(event.which===40) {
        startRightDown=false;
    }
}

function stop() {
    stopped=true;
    started=true;
}

function moveLeft() {
    if(!stopped) {
        requestAnimationFrame(moveLeft);
    }
    if(startLeftUp&&ly>0) {
        ly-=5;
    }
    if(startLeftDown&&ly<=(canvas.height-80)){
        ly+=5;
    }
}

function moveRight() {
    if(!stopped) {
        requestAnimationFrame(moveRight);
    }
    if(startRightUp&&ry>0) {
        ry-=5;
    }
    if(startRightDown&&ry<=(canvas.height-80)){
        ry+=5;
    }
}

function start() {
    if(started) {
        stopped=false;
        lScore=0;
        rScore=0;
        animate();
        moveLeft();
        moveRight();
        drawScore();
        resetBall();
        started = false;
    }
}

function drawLeft() {

    c.fillRect(lx,ly,10,80);
}

function drawRight() {
    c.fillRect(rx,ry,10,80);
}

function drawCir() {
    c.clearRect(0,0,canvas.width,canvas.height);
    c.beginPath();
    c.arc(x,y,10,0,2*Math.PI);
    c.fill();
}

function drawScore() {
    c.font="35px arial";
    c.fillStyle="white";
    c.fillText(lScore+"",(canvas.width/2)-50,50);
    c.fillText(rScore+"",(canvas.width/2)+30,50);
}

function resetBall() {
    lastHit=0;
    ly=canvas.height/2-40;
    ry=canvas.height/2-40
    x=canvas.width/2-100;
    y=canvas.height/2;
    xDir=(-xDir);
    yDir=(-yDir);
    xSpeed=((Math.random()+2)*2)*xDir;
    ySpeed=((Math.random()+2)*2)*yDir;
}

function animate() {
    drawCir();
    drawLeft();
    drawRight();
    c.fillRect((canvas.width/2)-2.5,0,5,canvas.height);

    if((((x-10)<=15&&(x-10)>=5)&&(y>ly)&&y<ly+80)&&lastHit!==1){
        if(!startLeftUp&&!startLeftDown) {
            yDir=(-yDir);
        }
        if(startLeftUp&&(xSpeed<10||ySpeed<10)){
            ySpeed+=0.2;
            xSpeed+=0.2;
        }
        if(startLeftDown&&(xSpeed>4||ySpeed>4)){
            ySpeed-=0.2;
            xSpeed-=0.2;
        }
        xDir = (-xDir);
        lastHit=1;
    }
    if(((((x+10)>=(canvas.width-30)&&(x+10))>=(canvas.width-15))&&(y>ry&&y<ry+80))&&lastHit!==2){
        if(!startRightUp&&!startRightDown) {
            yDir=(-yDir);
        }
        if(startRightUp&&(xSpeed<10||ySpeed<10)){
            ySpeed+=0.2;
            xSpeed+=0.2;
        }
        if(startRightDown&&(xSpeed>4||ySpeed>4)){
            ySpeed-=0.2;
            xSpeed-=0.2;
        }
        xDir = (-xDir);
        lastHit=2;
    }
    if(x<0){
        rScore++;
        resetBall();
    }
    if(x>canvas.width){
        lScore++;
        resetBall();
    }
    if((y-10)<=0&&lastHit!==3){
        yDir=(-yDir);
        lastHit=3;
    }
    if((y+10)>=canvas.height&&lastHit!==4){
        yDir=(-yDir);
        lastHit=4;
    }
    drawScore();
    x+=xSpeed*xDir;
    y+=ySpeed*yDir;
    if(!stopped) {
        requestAnimationFrame(animate);
    }
}