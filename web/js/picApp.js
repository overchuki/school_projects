var lewis = document.getElementById("lewis");
var seb = document.getElementById("seb");
var ric = document.getElementById("ric");

lewis.addEventListener("click", picLink);
seb.addEventListener("click", picLink);
ric.addEventListener("click", picLink);

function picLink() {
	var allImages = document.querySelectorAll("img");
	for (var i = 0; i < allImages.length; i++) {
		allImages[i].className = "hide";
	}
	var picId = this.attributes["data-img"].value;
	var pic = document.getElementById(picId);
	if (pic.className === "hide") {
		pic.className = "";
	} else {
		pic.className = "hide";
	}
}