// =============================
// CampusStay Register Page
// =============================

const registerForm = document.querySelector(".register-form");

if (registerForm) {

    registerForm.addEventListener("submit", function(event) {

        const fullName = registerForm.querySelector('input[name="fullName"]').value.trim();

        const mobile = registerForm.querySelector('input[name="mobile"]').value.trim();

        const email = registerForm.querySelector('input[name="email"]').value.trim();

        const username = registerForm.querySelector('input[name="username"]').value.trim();

        const password = registerForm.querySelector('input[name="password"]').value;

        const passwords = registerForm.querySelectorAll('input[type="password"]');

        const confirmPassword = passwords[1].value;

        if (
            fullName === "" ||
            mobile === "" ||
            email === "" ||
            username === "" ||
            password === "" ||
            confirmPassword === ""
        ) {

            event.preventDefault();

            alert("Please fill in all required fields.");

            return;
        }

        if (mobile.length !== 10) {

            event.preventDefault();

            alert("Mobile number must contain 10 digits.");

            return;
        }

        if (!email.includes("@")) {

            event.preventDefault();

            alert("Please enter a valid email address.");

            return;
        }

        if (password.length < 8) {

            event.preventDefault();

            alert("Password must be minimum 8 characters.");

            return;
        }

        if (password !== confirmPassword) {

            event.preventDefault();

            alert("Passwords do not match.");

            return;
        }

        // Important:
        // Do not use event.preventDefault() here.
        // Form will submit to StudentRegistrationServlet.
    });
}
