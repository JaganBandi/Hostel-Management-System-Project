//=========================================
// Complaint Registration
//=========================================

const complaintForm = document.querySelector(".complaint-form");

complaintForm.addEventListener("submit", function(event){

    event.preventDefault();

    const studentId = complaintForm.querySelector('input[placeholder="Student ID"]').value.trim();

    const category = complaintForm.querySelectorAll("select")[0].value;

    const priority = complaintForm.querySelectorAll("select")[1].value;

    const description = complaintForm.querySelector("textarea").value.trim();

    if(studentId === ""){

        alert("Please enter Student ID.");

        return;

    }

    if(category === ""){

        alert("Please select a Complaint Category.");

        return;

    }

    if(priority === ""){

        alert("Please select Complaint Priority.");

        return;

    }

    if(description === ""){

        alert("Please enter the complaint description.");

        return;

    }

    alert(
        "Complaint Submitted Successfully!\n\n" +
        "Your complaint will be saved to the database after Spring Boot integration."
    );

    complaintForm.reset();

});