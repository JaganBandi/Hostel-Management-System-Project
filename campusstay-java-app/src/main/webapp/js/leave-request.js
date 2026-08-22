//=======================================
// Leave Request
//=======================================

const leaveForm = document.querySelector(".leave-form");

leaveForm.addEventListener("submit", function(event){

    event.preventDefault();

    const studentId = leaveForm.querySelector('input[placeholder="Student ID"]').value.trim();

    const leaveType = leaveForm.querySelector("select").value;

    const reason = leaveForm.querySelector("textarea").value.trim();

    const contact = leaveForm.querySelector('input[placeholder="Parent / Guardian Contact Number"]').value.trim();

    if(studentId === ""){

        alert("Please enter Student ID.");

        return;

    }

    if(leaveType === ""){

        alert("Please select Leave Type.");

        return;

    }

    if(reason === ""){

        alert("Please enter the reason for leave.");

        return;

    }

    if(contact === ""){

        alert("Please enter Parent / Guardian Contact Number.");

        return;

    }

    if(contact.length !== 10){

        alert("Please enter a valid 10-digit mobile number.");

        return;

    }

    alert(
        "Leave Request Submitted Successfully!\n\n" +
        "Your request will be sent to the Hostel Warden after Spring Boot + MySQL integration."
    );

    leaveForm.reset();

});