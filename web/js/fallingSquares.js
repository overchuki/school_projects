var canvas = document.getElementById("canvas");
var c=canvas.getContext("2d");;
var x1,y1,speed,score,posX;
var end = true;

var num1 = document.getElementById("leader1");
var num2 = document.getElementById("leader2");
var num3 = document.getElementById("leader3");
var num4 = document.getElementById("leader4");
var num5 = document.getElementById("leader5");

num1.innerHTML = localStorage.getItem("first");
num2.innerHTML = localStorage.getItem("second");
num3.innerHTML = localStorage.getItem("third");
num4.innerHTML = localStorage.getItem("fourth");
num5.innerHTML = localStorage.getItem("fifth");

var current1,current2,current3,current4;

c.font="30px Ariel";
c.fillStyle="white";
c.fillText("Click anywhere to begin!",((canvas.width/2)-150),(canvas.height/2)-30);

canvas.addEventListener("click",squareFall);

function change5() {
    localStorage.setItem("fifth", current4);
    num5.innerHTML = localStorage.getItem("fifth");
}

function change4() {
    localStorage.setItem("fourth", current3);
    num4.innerHTML = localStorage.getItem("fourth");
}

function change3() {
    localStorage.setItem("third", current2);
    num3.innerHTML = localStorage.getItem("third");
}

function change2() {
    localStorage.setItem("second", current1);
    num2.innerHTML = localStorage.getItem("second");
}

function addScore() {
    current1=localStorage.getItem("first");
    current2=localStorage.getItem("second");
    current3=localStorage.getItem("third");
    current4=localStorage.getItem("fourth");

    if(score>localStorage.getItem("fifth")){
        if(score>localStorage.getItem("fourth")){
            if(score>localStorage.getItem("third")){
                if(score>localStorage.getItem("second")){
                    if(score>localStorage.getItem("first")){
                        localStorage.setItem("first", score);
                        num1.innerHTML=localStorage.getItem("first");
                        change2();
                        change3();
                        change4();
                        change5();
                    }else {
                        localStorage.setItem("second", score);
                        num2.innerHTML=localStorage.getItem("second");
                        change3();
                        change4();
                        change5();
                    }
                }else {
                    localStorage.setItem("third", score);
                    num3.innerHTML=localStorage.getItem("third");
                    change4();
                    change5();
                }
            }else {
                localStorage.setItem("fourth", score);
                num4.innerHTML=localStorage.getItem("fourth");
                change5();
            }
        }else {
            localStorage.setItem("fifth", score+"");
            num5.innerHTML=localStorage.getItem("fifth");
        }
    }
}

function squareFall() {
    if(end) {
        x1 = Math.random() * (canvas.width - 100);
        y1 = -50;
        speed = 5;
        score = 0;
        end = false;
        animate();
        userAnimate();
    }
}

function userAnim(e) {
    posX = e.clientX-405;
}

function userAnimate() {
    if(!end) {
        requestAnimationFrame(userAnimate);
    }
    c.fillStyle="yellow";
    if(posX>=0&&posX<=451) {
        c.fillRect(posX, 545, 50, 50);
    }else if(posX<0){
        c.fillRect(0,545,50,50);
    }else if(posX>canvas.width-50){
        c.fillRect(canvas.width-50,545,50,50);
    }
    if(end){
        endScreen();
    }
    if(y1>=445&&(posX<(x1+100)&&(posX+50)>x1)){
        end=true;
    }
}

function endScreen() {
    c.clearRect(0,0,canvas.width,canvas.height);
    c.font="30px Ariel";
    c.fillStyle="white";
    c.fillText("Game Over!",((canvas.width/2)-70),(canvas.height/2)-30);
    c.font="20px Ariel";
    c.fillText("Your score: "+score,((canvas.width/2)-50),canvas.height/2);
    c.font="20px Ariel";
    c.fillText("Click anywhere to start again!",((canvas.width/2)-115),(canvas.height/2)+30);
}

function animate() {
    if(!end) {
        requestAnimationFrame(animate);
    }
    c.clearRect(0,0,canvas.width,canvas.height);
    c.font="15px Ariel";
    c.fillStyle="white";
    c.fillText("Score: "+score,(canvas.width-80),25);
    c.fillStyle="red";
    c.fillRect(x1,y1, 100,100);
    y1+=speed;
    if(y1>canvas.height){
        y1=-100;
        x1=Math.random()*(canvas.width-100);
        if(speed<25) {
            speed++;
        }
        score++;
    }
    if(end){
        endScreen();
        addScore();
    }
}