var input1 = document.getElementById("inputNum");
var button1 = document.getElementById("button");
var answer = document.getElementById("answer");
var a = 0;
var flag = 1;
var answerReal = [];

button1.addEventListener("click", setA);

function setA() {
  a = input1.value;
  calculate();
}

function calculate() {
  while(a >= flag) {
    if ((a & flag) === flag) {
      answerReal.unshift("1");
    }
    else {
      answerReal.unshift("0");
    }
    flag = flag * 2;
  }
  answer.innerHTML = "";
  for (i = 0; i < answerReal.length; ++i)
    answer.innerHTML = answer.innerHTML + answerReal[i];
}