var tab1 = document.getElementById("tab1");
var tab2 = document.getElementById("tab2");
var tab3 = document.getElementById("tab3");

var body1 = document.getElementById("body1");
var body2 = document.getElementById("body2");
var body3 = document.getElementById("body3");

tab1.addEventListener("click", func1);
tab2.addEventListener("click", func2);
tab3.addEventListener("click", func3);

function func1 () {
	tab1.className = "activeTabs1";
	tab2.className = "tabs";
	tab3.className = "tabs";

	body1.className = "activeBody";
	body2.className = "body";
	body3.className = "body";
}

function func2 () {
	tab1.className = "tabs1";
	tab2.className = "activeTabs";
	tab3.className = "tabs";

	body1.className = "body";
	body2.className = "activeBody";
	body3.className = "body";
}

function func3 () {
	tab1.className = "tabs1";
	tab2.className = "tabs";
	tab3.className = "activeTabs";

	body1.className = "body";
	body2.className = "body";
	body3.className = "activeBody";
}