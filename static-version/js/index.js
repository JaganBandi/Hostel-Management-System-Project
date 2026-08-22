// ====================================
// CampusStay Home Page JavaScript
// ====================================

// Welcome Message in Console
console.log("Welcome to CampusStay");

// Register Button Click
const registerButton = document.querySelector(".register-btn");

registerButton.addEventListener("click", function () {

    console.log("Opening Registration Page...");

});

// Navigation Links
const navLinks = document.querySelectorAll(".nav-left a");

navLinks.forEach(function(link){

    link.addEventListener("mouseover", function(){

        this.style.transition = "0.3s";

    });

});

// Contact Boxes Hover Effect
const contactBoxes = document.querySelectorAll(".contact-box");

contactBoxes.forEach(function(box){

    box.addEventListener("mouseenter", function(){

        this.style.transform = "scale(1.05)";

    });

    box.addEventListener("mouseleave", function(){

        this.style.transform = "scale(1)";

    });

});

// Smooth Scroll to Top
function goToTop(){

    window.scrollTo({

        top:0,

        behavior:"smooth"

    });

}