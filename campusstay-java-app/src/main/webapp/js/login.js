// =============================
// CampusStay Login Page
// =============================

// Get Login Form
const loginForm = document.querySelector(".login-form");

// Run when Login button is clicked
loginForm.addEventListener("submit", function(event){

    // Stop page refresh
    event.preventDefault();

    // Get username
    const username = document.getElementById("username").value.trim();

    // Get password
    const password = document.getElementById("password").value.trim();

    // Check empty fields
    if(username === "" || password === ""){

        alert("Please enter Username and Password.");

        return;

    }

    // Minimum password length
    if(password.length < 6){

        alert("Password must contain at least 6 characters.");

        return;

    }

    // Login Success
    alert("Login Successful!\nWelcome to CampusStay.");

    loginForm.reset();

});