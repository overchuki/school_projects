var input1 = document.getElementById("inputNum");
var button1 = document.getElementById("button");
var answer = document.getElementById("answer");
var a = 0;
var base = 2;
var sb = 0;
var answerReal = [];
var hexDict = {};
hexDict[10] = "A";
hexDict[11] = "B";
hexDict[12] = "C";
hexDict[13] = "D";
hexDict[14] = "E";
hexDict[15] = "F";

button1.addEventListener("click", setA);

function setA() {
  a = input1.value;
  answerReal = [];
  calculate();
}

function shiftVal() {
  if(sb > 9) {
    answerReal.unshift(hexDict[sb]);
  } else {
    answerReal.unshift(String(sb));
  }
}

function calculate() {
  while(a > 0) {
    sb = a % base;
    shiftVal();
    a = Math.floor(a/base);
  }
  answer.innerHTML = "";
  for (i = 0; i < answerReal.length; ++i)
    answer.innerHTML = answer.innerHTML + answerReal[i];
}