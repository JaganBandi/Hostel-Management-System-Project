// =============================
// CampusStay Register Page
// =============================

// Get the registration form
const registerForm = document.querySelector(".register-form");

// Run this function when the form is submitted
registerForm.addEventListener("submit", function(event) {

    // Prevent the page from refreshing
    event.preventDefault();

    // Get all input values
    const fullName = registerForm.querySelector('input[placeholder="Full Name"]').value.trim();

    const fatherName = registerForm.querySelector('input[placeholder="Father\'s Name"]').value.trim();

    const motherName = registerForm.querySelector('input[placeholder="Mother\'s Name"]').value.trim();

    const mobile = registerForm.querySelector('input[placeholder="Mobile Number"]').value.trim();

    const email = registerForm.querySelector('input[type="email"]').value.trim();

    const username = registerForm.querySelector('input[placeholder="Create Username"]').value.trim();

    const passwords = registerForm.querySelectorAll('input[type="password"]');

    const password = passwords[0].value;

    const confirmPassword = passwords[1].value;

    // Check required fields
    if(
        fullName === "" ||
        fatherName === "" ||
        motherName === "" ||
        mobile === "" ||
        email === "" ||
        username === "" ||
        password === "" ||
        confirmPassword === ""
    ){

        alert("Please fill in all required fields.");

        return;
    }

    // Mobile number validation
    if(mobile.length !== 10){

        alert("Mobile number must contain 10 digits.");

        return;
    }

    // Email validation
    if(!email.includes("@")){

        alert("Please enter a valid email address.");

        return;
    }

    // Password check
    if(password !== confirmPassword){

        alert("Passwords do not match.");

        return;
    }

    // Success
    alert("Registration Successful!\n\nWelcome to CampusStay.");

    registerForm.reset();

}); 