// =======================================
// CampusStay - Fees Page JavaScript
// =======================================

// Get all Select Plan buttons
const buttons = document.querySelectorAll(".select-btn");

// Add click event to every button
buttons.forEach(button => {

    button.addEventListener("click", function () {

        // Get Room Name
        const roomName = this.parentElement.querySelector("h3").innerText;

        // Get Monthly Fee
        const fee = this.parentElement.querySelectorAll("li strong")[2].innerText;

        // Highlight selected card
        document.querySelectorAll(".fee-card").forEach(card => {
            card.classList.remove("selected");
        });

        this.parentElement.classList.add("selected");

        // Show message
        alert(
            "🏠 CampusStay\n\n" +
            "Selected Room : " + roomName +
            "\nMonthly Fee : " + fee +
            "\n\nClick OK to continue."
        );

    });

});