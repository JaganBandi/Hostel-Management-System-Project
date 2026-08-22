//====================================
// Room Booking
//====================================

const bookingForm = document.querySelector(".booking-form");

bookingForm.addEventListener("submit", function(event){

    event.preventDefault();

    const roomType = bookingForm.querySelectorAll("select")[0].value;
    const roomNumber = bookingForm.querySelectorAll("select")[1].value;

    if(roomType === ""){

        alert("Please select a Room Type.");

        return;

    }

    if(roomNumber === ""){

        alert("Please select a Room Number.");

        return;

    }

    alert(
        "Room Booking Request Submitted Successfully!\n\n" +
        "This booking will be stored in MySQL after backend integration."
    );

    bookingForm.reset();

});