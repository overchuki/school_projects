//login screen prodcedure
var arrUser = ["igor"]
var arrPass = ["overchuk"]
var username = document.getElementById("username");
var password = document.getElementById("password");
var submit = document.getElementById("submit");
var body = document.getElementById("body");
var currentUser;

var homepage = document.getElementById("home");
var welcome = document.getElementById("second");
var welcomeBar = document.getElementById("welcomeHere");
var incorrect = document.getElementById("incorrect");

var logout = document.getElementById("logout");

submit.addEventListener("click", check);
body.addEventListener("keypress", check2);
logout.addEventListener("click", retrn);

//Sign up procedure
var username1 = document.getElementById("user");
var password1 = document.getElementById("pass");
var password2 = document.getElementById("pass2");
var submit11 = document.getElementById("submit11");
var buttonSign = document.getElementById("signupnow");
var signupScreen = document.getElementById("signup");
var cancel = document.getElementById("cancel");

buttonSign.addEventListener("click", screenChange);
submit11.addEventListener("click", check1);
body.addEventListener("keypress", submit13);
body.addEventListener("keyup", cancelFunc2);
cancel.addEventListener("click", cancelFunc);

function cancelFunc() {
	homepage.className = "see";
	signupScreen.className = "hide";
	incorrect.className = "hide";
	username1.value = "";
	password1.value = "";
	password2.value = "";
}

function cancelFunc2(event) {
	if (signupScreen.className === "see") {
		if (event.which === 27) {
			homepage.className = "see";
			signupScreen.className = "hide";
			incorrect.className = "hide";
			username1.value = "";
			password1.value = "";
			password2.value = "";
		}
	}
}

function submit13(event) {
	if (signupScreen.className === "see") {
		if (event.which === 13) {
			var user1 = "";
			var pass1 = "";
			if (password1.value === "" || username1.value === "" || password2.value === "") {
				alert("Please fill out every part of the form.");
			} else {
			 	if (password1.value === password2.value) {
			 		user1 = username1.value;
			 		pass1 = password1.value;
			 		arrUser.push(user1);
			 		arrPass.push(pass1);
			 		currentUser=user1;
			 		alert("Your username is: '"+user1+"'  Your password is: '"+pass1+"'");
			 		signupScreen.className = "hide";
			 		welcome.className = "see";
			 		welcomeBar.innerHTML="Welcome, "+currentUser;
			 		incorrect.className = "hide";
					username1.value = "";
					password1.value = "";
			 		password2.value = "";
			 	} else {
			 		alert("The passwords don't match!");
			 	}
			}
		}
	}
}

function check2(event) {
	if (homepage.className === "see") {
		if (event.which === 13) {
			var user = username.value;
			var pass = password.value;
			var userIndex = findUser(user);
			if (userIndex >= 0) {
				if (arrPass[userIndex] === pass) {
                    currentUser=arrUser[userIndex];
					login();
				} else {
					incorrect.className = "incorrect";
                    password.value="";
                    username.value="";
				}
			} else {
				incorrect.className = "incorrect";
                password.value="";
                username.value="";
			}
		}
	}
}

function check() {
	var user = username.value;
	var pass = password.value;
	var userIndex = findUser(user);
	if (userIndex >= 0) {
		if (arrPass[userIndex] === pass) {
			currentUser=arrUser[userIndex];
			login();
		} else {
			incorrect.className = "incorrect";
			password.value="";
			username.value="";
		}
	} else {
		incorrect.className = "incorrect";
        password.value="";
        username.value="";
	}
}

function login() {
	homepage.className = "hide";
	welcome.className = "see";
    welcomeBar.innerHTML="Welcome, "+currentUser;
	incorrect.className = "hide";
	username.value = "";
	password.value = "";
}

function retrn() {
	homepage.className = "see";
	welcome.className = "hide";
	incorrect.className = "hide";
	homePara();
}

function check1() {
	var user1 = "";
	var pass1 = "";
	if (password1.value === password2.value) {
		if (password1.value === "" || username1.value === "" || password2.value === "") {
			alert("Please fill out every part of the form.")
		} else {
			user1 = username1.value;
			pass1 = password1.value;
			arrUser.push(user1);
			arrPass.push(pass1);
			currentUser=user1;
			alert("Your username is: '"+user1+"'  Your password is: '"+pass1+"'");
			signupScreen.className = "hide";
			welcome.className = "see";
            welcomeBar.innerHTML="Welcome, "+currentUser;
			incorrect.className = "hide";
			username1.value = "";
			password1.value = "";
			password2.value = "";
		}
	} else {
		alert("The passwords don't match!");
	}
}

function screenChange() {
	homepage.className = "hide";
	signupScreen.className = "see";
	incorrect.className = "hide";
}

function findUser(user) {
	var index = (-1);
	for (i = 0; i < arrUser.length; ++i) {
		if (arrUser[i] === user) {
			index = i;
			break;
		}
	}
	return index;
}

function findPass(pass) {
	var index = (-1);
	for (i = 0; i < arrPass.length; ++i) {
		if (arrPass[i] === user) {
			index = i;
			break;
		}
	}
	return index;
}


var homeButton = document.getElementById("homebar");
var htmlButton = document.getElementById("tabOne");
var cssButton = document.getElementById("tabTwo");
var javaButton = document.getElementById("tabThree");
var jquerryButton = document.getElementById("tabFour");

var homePage = document.getElementById("homeBody");
var htmlPage = document.getElementById("htmlBody");
var cssPage = document.getElementById("cssBody");
var javaPage = document.getElementById("javaBody");
var jquerryPage = document.getElementById("jquerryBody");

homeButton.addEventListener("click", homePara);
htmlButton.addEventListener("click", htmlPara);
cssButton.addEventListener("click", cssPara);
javaButton.addEventListener("click", javaPara);
jquerryButton.addEventListener("click", jquerryPara);

function homePara() {
	homePage.className = "see";
	homeButton.className = "active";

	htmlPage.className = "hide";
	htmlButton.className = "bars";

	cssPage.className = "hide";
	cssButton.className = "bars";

	javaPage.className = "hide";
	javaButton.className = "bars";

	jquerryPage.className = "hide";
	jquerryButton.className = "bars";
}

function htmlPara() {
	homePage.className = "hide";
	homeButton.className = "bars";

	htmlPage.className = "see";
	htmlButton.className = "active";

	cssPage.className = "hide";
	cssButton.className = "bars";

	javaPage.className = "hide";
	javaButton.className = "bars";

	jquerryPage.className = "hide";
	jquerryButton.className = "bars";
}

function cssPara() {
	homePage.className = "hide";
	homeButton.className = "bars";

	htmlPage.className = "hide";
	htmlButton.className = "bars";

	cssPage.className = "see";
	cssButton.className = "active";

	javaPage.className = "hide";
	javaButton.className = "bars";

	jquerryPage.className = "hide";
	jquerryButton.className = "bars";
}

function javaPara() {
	homePage.className = "hide";
	homeButton.className = "bars";

	htmlPage.className = "hide";
	htmlButton.className = "bars";

	cssPage.className = "hide";
	cssButton.className = "bars";

	javaPage.className = "see";
	javaButton.className = "active";

	jquerryPage.className = "hide";
	jquerryButton.className = "bars";
}

function jquerryPara() {
	homePage.className = "hide";
	homeButton.className = "bars";

	htmlPage.className = "hide";
	htmlButton.className = "bars";

	cssPage.className = "hide";
	cssButton.className = "bars";

	javaPage.className = "hide";
	javaButton.className = "bars";

	jquerryPage.className = "see";
	jquerryButton.className = "active";
}