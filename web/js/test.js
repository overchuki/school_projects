var canvas = document.getElementById("canvas");
var ctx = canvas.getContext("2d");
var body = document.getElementById("body");
var scoreBoard = document.getElementById("score");

canvas.width = window.innerWidth - 16;
canvas.height = window.innerHeight - 110;

var canvasWidth = canvas.width;
var canvasHeight = canvas.height;
var rectHeight = 105;
var rectWidth = 18;
var rectStep = canvasWidth/160;
var rectMargin = 10;
var rect1X = rectMargin;
var rect2X = canvasWidth - rectMargin - rectWidth;

var scoreLeft = 0;
var scoreRight = 0;

var rect1Y = canvasHeight/2.0 - rectHeight/2.0;
var rect2Y = rect1Y;

var currentKeyDown = 0;
var lastKeyDown = 0;

var wKeyDown = false;
var sKeyDown = false;
var upKeyDown = false;
var downKeyDown = false;

window.setInterval(draw, 16);
window.onresize = function(){ location.reload(); }

body.addEventListener("keydown", keyPushDown);
body.addEventListener("keyup", keyPullUp);

function rect(posX, posY){
	ctx.fillStyle = "white";
	ctx.fillRect(posX, posY, rectWidth, rectHeight);
}

var stepZ = canvasWidth/200.0;
var stepX = 1.0;
var stepY = 1.0;
var ballX = canvasWidth/2.0;
var ballY = canvasHeight/2.0;
var ballRadius = 12;
var hitBall = (-1.3);

initStep();

function initStep() {
	stepY = (Math.random() * canvasWidth/800.0) + 1;
	stepX = calcOthStep(stepY, stepX);
	if(Math.random() < 0.5){
		stepY *= (-1);
	}
	if(Math.random() < 0.5){
		stepX *= (-1);
	}
	
}

function calcOthStep(step, otherStep) {
	var otherStepNew = Math.sqrt(stepZ*stepZ - step*step);
	if (otherStep < 0) {
		otherStepNew = otherStepNew*(-1);
	}
	return otherStepNew;
}

function ball() {
	ctx.beginPath();
	ctx.arc(ballX, ballY, ballRadius, 0, Math.PI*2, true); 
	ctx.closePath();
	ctx.fill();
	ballX = ballX + stepX;
	ballY = ballY + stepY;
}

function background(){
	ctx.fillStyle = "black";
	ctx.fillRect(0, 0, canvas.width, canvas.height);
}

function initBall() {
	ballX = canvasWidth/2.0;
	ballY = canvasHeight/2.0;
	rect1Y = canvasHeight/2.0 - rectHeight/2.0;
	rect2Y = rect1Y;
	initStep();
}

function addLeftScore(){
	scoreLeft = scoreLeft + 1;
	
	initBall();
}

function addRightScore(){
	scoreRight = scoreRight + 1;

	initBall();
}

function leftPlank() {
	if ((ballX-ballRadius+3) <= rectMargin+rectWidth & ballY >= rect1Y-5 & ballY <= rect1Y+rectHeight+5) {
		if(wKeyDown){
			if(stepX * hitBall >= stepZ-3){
				stepZ = stepZ + 1;
				stepX = stepX * (-1);
				stepY = calcOthStep(stepX, stepY);
			} else {
				stepX = stepX * hitBall;
				stepY = calcOthStep(stepX, stepY);
			}
		}else if (sKeyDown) {
			if(stepX / hitBall <= 0){
				stepZ = stepZ - 1;
				stepX = stepX / (-1);
				stepY = calcOthStep(stepX, stepY);
			} else {
				stepX = stepX / hitBall;
				stepY = calcOthStep(stepX, stepY);
			}
		}else {
			stepX = stepX * (-1);
			stepY = calcOthStep(stepX, stepY);
		}
	}
}

function rightPlank() {
	if ((ballX+ballRadius-3) >= canvasWidth-(rectMargin+rectWidth) & ballY >= rect2Y-5 & ballY <= rect2Y+rectHeight+5) {
		if(upKeyDown){
			if(stepX * hitBall >= stepZ-3){
				stepZ = stepZ + 1;
				stepX = stepX * (-1);
				stepY = calcOthStep(stepX, stepY);
			} else {
				stepX = stepX * hitBall;
				stepY = calcOthStep(stepX, stepY);
			}
		}else if (downKeyDown) {
			if(stepX / hitBall <= (-stepZ)){
				stepZ = stepZ - 1;
				stepX = stepX / (-1);
				stepY = calcOthStep(stepX, stepY);
			} else {
				stepX = stepX / hitBall;
				stepY = calcOthStep(stepX, stepY);
			}
		}else {
			stepX = stepX * (-1);
			stepY = calcOthStep(stepX, stepY);
		}
	}
}

function ballHit() {
	ball();
	if ((ballY-ballRadius) <= 8) {
		stepY = stepY * (-1);
		stepX = calcOthStep(stepY, stepX);
	}
	if ((ballY+ballRadius) >= canvasHeight) {
		stepY = stepY * (-1);
		stepX = calcOthStep(stepY, stepX);
	}
	leftPlank();
	rightPlank();
	if (ballX <= 0) {
		addRightScore();
	}
	if (ballX >= canvasWidth) {
		addLeftScore();
	}
}

function draw(){
	background();
	rect(rect1X, rect1Y);
	rect(rect2X, rect2Y);
	ballHit();
	if (rect1Y >= 0){
		if(wKeyDown){
			rect1Y = rect1Y - rectStep;
		}
	}
	if(rect1Y <= canvasHeight-rectHeight){
		if(sKeyDown){
			rect1Y = rect1Y + rectStep;
		}
	}    
	if (rect2Y >= 0){
		if(upKeyDown) {
			rect2Y = rect2Y - rectStep;
		}
	}
	if (rect2Y <= canvasHeight-rectHeight) {
		if(downKeyDown) {
			rect2Y = rect2Y + rectStep;
		}
	}
	ctx.fillStyle = "white";
	ctx.fillRect(canvasWidth/2 - 4, 0, 8, canvasHeight);
	ctx.fillRect(0, 0, canvasWidth, 8);
}

function keyPushDown(event){
	lastKeyDown = currentKeyDown = event.which;
	if (currentKeyDown === 87) {
		wKeyDown = true;
	}else if(currentKeyDown === 83) {
		sKeyDown = true;
	}else if (currentKeyDown === 38) {
		upKeyDown = true;
	}else if (currentKeyDown === 40) {
		downKeyDown = true;
	}
}

function keyPullUp(event){
	currentKeyDown = 0;
	if (event.which === 87) {
		wKeyDown = false;
	}else if(event.which === 83) {
		sKeyDown = false;
	}else if (event.which === 38) {
		upKeyDown = false;
	}else if (event.which === 40) {
		downKeyDown = false;
	}
}