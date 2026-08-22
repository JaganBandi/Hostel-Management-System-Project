//=====================================
// Emergency Contact
//=====================================

const callButtons = document.querySelectorAll(".contact-card button");

callButtons.forEach(function(button){

    button.addEventListener("click", function(){

        alert(
            "Calling service...\n\n" +
            "This feature will connect to the phone dialer after backend/mobile integration."
        );

    });

});