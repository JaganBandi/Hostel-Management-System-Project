let currentSlide = 0;

function showSlide(index) {

    const slides = document.querySelectorAll(".slide");

    if (slides.length === 0) {
        return;
    }

    if (index >= slides.length) {
        currentSlide = 0;
    } else if (index < 0) {
        currentSlide = slides.length - 1;
    } else {
        currentSlide = index;
    }

    slides.forEach(function(slide) {
        slide.classList.remove("active-slide");
    });

    slides[currentSlide].classList.add("active-slide");
}

function changeSlide(direction) {

    showSlide(currentSlide + direction);
}

setInterval(function() {

    changeSlide(1);

}, 4000);

function closeUpdatePopup() {

    const popup = document.getElementById("updatePopup");

    if (popup) {
        popup.style.display = "none";
    }
}

window.onload = function() {

    showSlide(currentSlide);

    const popup = document.getElementById("updatePopup");

    if (popup) {

        popup.style.display = "block";

        setTimeout(function() {
            popup.style.display = "none";
        }, 7000);
    }
};

function goToTop() {

    window.scrollTo({
        top: 0,
        behavior: "smooth"
    });
}
