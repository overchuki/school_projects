var turnText = document.getElementById('turnNumber');
var overScreen = document.getElementById('gameOver');
var overTitle = document.getElementById('overTitle');
var restartGame = document.getElementById('restartGame');

restartGame.addEventListener('click', resetGame);

var squares = [
    document.getElementById('square0'),
    document.getElementById('square1'),
    document.getElementById('square2'),
    document.getElementById('square3'),
    document.getElementById('square4'),
    document.getElementById('square5'),
    document.getElementById('square6'),
    document.getElementById('square7'),
    document.getElementById('square8')
];

squares[0].addEventListener('click', function(){squareClicked(0)});
squares[1].addEventListener('click', function(){squareClicked(1)});
squares[2].addEventListener('click', function(){squareClicked(2)});
squares[3].addEventListener('click', function(){squareClicked(3)});
squares[4].addEventListener('click', function(){squareClicked(4)});
squares[5].addEventListener('click', function(){squareClicked(5)});
squares[6].addEventListener('click', function(){squareClicked(6)});
squares[7].addEventListener('click', function(){squareClicked(7)});
squares[8].addEventListener('click', function(){squareClicked(8)});

var sqrArr = [0,0,0,0,0,0,0,0,0];
var turn = 1;

function squareClicked(x){
    if(sqrArr[x]===0&&turn!=0){
        sqrArr[x] = turn;
        if(turn === 1){
            squares[x].src = 'XShape.png';
            turnText.innerHTML = "O's Turn";
        }else if(turn === -1){
            squares[x].src = 'OShape.png';
            turnText.innerHTML = "X's Turn";
        }
        var win = checkForWinner();
        if(win!=0){
            if(win===1){
                overTitle.innerHTML = "X's Win!";
            }else if(win === -1){
                overTitle.innerHTML = "O's Win!";
            }else if(win === 2){
                overTitle.innerHTML = "It's a tie!";
            }
            gameOver();
            turn = 0;
        }
        turn = turn*-1;
    }
}

function gameOver(x){
    overScreen.className = 'show';
}

function resetGame(){
    for(var i = 0;i<squares.length;i++){
        squares[i].src = 'BlankShape.png';
        sqrArr[i] = 0;
        turn = 1;
    }
    overScreen.className = 'hide';
    turnText.innerHTML = "X's Turn";
}

function checkForWinner(){
    if(sqrArr[0]===sqrArr[1]&&sqrArr[1]===sqrArr[2]){
        return sqrArr[0];
    }else if(sqrArr[3]===sqrArr[4]&&sqrArr[4]===sqrArr[5]){
        return sqrArr[3];
    }else if(sqrArr[6]===sqrArr[7]&&sqrArr[7]===sqrArr[8]){
        return sqrArr[6];
    }else if(sqrArr[0]===sqrArr[3]&&sqrArr[3]===sqrArr[6]){
        return sqrArr[0];
    }else if(sqrArr[1]===sqrArr[4]&&sqrArr[4]===sqrArr[7]){
        return sqrArr[1];
    }else if(sqrArr[2]===sqrArr[5]&&sqrArr[5]===sqrArr[8]){
        return sqrArr[2];
    }else if(sqrArr[0]===sqrArr[4]&&sqrArr[4]===sqrArr[8]){
        return sqrArr[0];
    }else if(sqrArr[2]===sqrArr[4]&&sqrArr[4]===sqrArr[6]){
        return sqrArr[2];
    }
    for(var i = 0;i<sqrArr.length;i++){
        if(sqrArr[i]===0){
            return 0;
        }
    }
    return 2;
}