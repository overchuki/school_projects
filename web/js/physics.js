var canv = document.getElementById("canvas");
var c = canv.getContext("2d");

var test = document.getElementById("test");

var end = true;
var xDir = 1;
var yDir = 1;
var x = 200;
var y = 100;
var xSpeed = 3;
var ySpeed = 3;
var gravity = 0.5;
var friction = 0.1;
var radius=10;

requestAnimationFrame(animate);
c.fillStyle="white";

function drawCirc() {
    c.clearRect(0,0,canv.width,canv.height);
    c.beginPath();
    c.arc(x,y,radius,0,2*Math.PI);
    c.fill();
}

function animate() {
    requestAnimationFrame(animate);
    drawCirc();
    if(x-radius<0||x+radius>canv.width){
        xDir=-xDir;
    }
    if((y-radius)<0||(y+radius)>canv.height){
        yDir=-yDir;
    }
    x+=xSpeed*xDir;
    y+=ySpeed*xDir;
    test.innerHTML=x+" "+y;
}