// ======================================
// Student Registration
// ======================================

const form = document.querySelector(".registration-form");

form.addEventListener("submit", function(event){

    event.preventDefault();

    const studentName = form.querySelector('input[placeholder="Enter Student Name"]').value.trim();
    const fatherName = form.querySelector('input[placeholder="Enter Father Name"]').value.trim();
    const mobile = form.querySelector('input[placeholder="9876543210"]').value.trim();
    const email = form.querySelector('input[type="email"]').value.trim();
    const aadhaar = form.querySelector('input[placeholder="12 Digit Aadhaar Number"]').value.trim();

    if(studentName === ""){

        alert("Please enter Student Name");
        return;

    }

    if(fatherName === ""){

        alert("Please enter Father Name");
        return;

    }

    if(!/^[0-9]{10}$/.test(mobile)){

        alert("Enter a valid 10-digit Mobile Number");
        return;

    }

    if(email !== "" && !email.includes("@")){

        alert("Enter a valid Email Address");
        return;

    }

    if(aadhaar !== "" && !/^[0-9]{12}$/.test(aadhaar)){

        alert("Aadhaar Number must contain 12 digits");
        return;

    }

    alert("🎉 Student Registered Successfully!");

    form.reset();

});