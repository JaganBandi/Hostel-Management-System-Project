//===============================
// Student Profile
//===============================

const searchBtn = document.getElementById("searchBtn");

searchBtn.addEventListener("click", function(){

    const searchValue = document
    .getElementById("studentSearch")
    .value
    .trim();

    if(searchValue === ""){

        alert("Please enter Student ID or Mobile Number.");

        return;

    }

    alert(
        "Searching student details...\n\n" +
        "This page will connect to Spring Boot + MySQL later."
    );

});