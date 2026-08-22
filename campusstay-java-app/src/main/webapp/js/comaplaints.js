// =======================================
// CampusStay Complaint Page JavaScript
// =======================================

const complaintForm = document.querySelector(".complaint-form form");

complaintForm.addEventListener("submit", function(event){

    event.preventDefault();

    const studentName = complaintForm.querySelector('input[placeholder="Student Name"]').value.trim();

    const roomNumber = complaintForm.querySelector('input[placeholder="Room Number"]').value.trim();

    const email = complaintForm.querySelector('input[type="email"]').value.trim();

    const mobile = complaintForm.querySelector('input[type="tel"]').value.trim();

    const category = complaintForm.querySelectorAll("select")[0].value;

    const priority = complaintForm.querySelectorAll("select")[1].value;

    const complaint = complaintForm.querySelector("textarea").value.trim();

    if(
        studentName==="" ||
        roomNumber==="" ||
        email==="" ||
        mobile==="" ||
        complaint===""
    ){

        alert("Please fill all the fields.");

        return;

    }

    if(mobile.length!==10){

        alert("Enter a valid 10-digit mobile number.");

        return;

    }

    if(!email.includes("@")){

        alert("Enter a valid Email Address.");

        return;

    }

    if(category==="Select Complaint Category"){

        alert("Please select a Complaint Category.");

        return;

    }

    if(priority==="Select Priority"){

        alert("Please select Complaint Priority.");

        return;

    }

    alert("Complaint Submitted Successfully!\n\nOur team will contact you shortly.");

    complaintForm.reset();

});