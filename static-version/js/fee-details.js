//=====================================
// Fee Details
//=====================================

const searchButton = document.getElementById("searchFee");
const payButton = document.getElementById("payNow");

// Search Student

searchButton.addEventListener("click", function () {

    const studentId = document.getElementById("studentSearch").value.trim();

    if (studentId === "") {

        alert("Please enter Student ID.");

        return;

    }

    alert(
        "Searching student fee details...\n\n" +
        "This feature will connect to Spring Boot + MySQL later."
    );

});

// Payment

payButton.addEventListener("click", function () {

    const paymentMethod = document.querySelector('input[name="payment"]:checked');

    if (!paymentMethod) {

        alert("Please select a payment method.");

        return;

    }

    if (paymentMethod.value === "UPI") {

        const upi = document.getElementById("upiId").value.trim();

        if (upi === "") {

            alert("Please enter your UPI ID.");

            return;

        }

    }

    if (paymentMethod.value === "Card") {

        const card = document.getElementById("cardNumber").value.trim();

        if (card === "") {

            alert("Please enter your Card Number.");

            return;

        }

    }

    if (paymentMethod.value === "Bank") {

        const bank = document.getElementById("bank").value;

        if (bank === "Select Bank") {

            alert("Please select your bank.");

            return;

        }

    }

    alert(
        "Payment Successful!\n\n" +
        "Payment Method : " + paymentMethod.value + "\n\n" +
        "Thank you for your payment."
    );

});