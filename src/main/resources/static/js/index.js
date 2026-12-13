const dropdownContainer = document.querySelector(".dropdown-container");
const dropdownTrigger = document.querySelector(".dropdown-trigger");

if (dropdownTrigger) {
    dropdownTrigger.addEventListener('click', (evt) => {
        evt.stopPropagation();
        dropdownContainer.classList.toggle("active-dropdown");
    });
}

document.addEventListener('click', (evt) => {
    dropdownContainer.classList.remove("active-dropdown");
});

function previewImage(input) {
    const preview = input.parentElement.querySelector('.image-preview');
    const file = input.files && input.files[0];

    if (file) {
        preview.src = URL.createObjectURL(file);
        preview.hidden = false;
        preview.onload = () => {
            URL.revokeObjectURL(preview.src);
            preview.onload = null;
        };
    } else if (preview.dataset.originalSrc) {
        preview.src = preview.dataset.originalSrc;
        preview.hidden = false;
    } else {
        preview.removeAttribute('src');
        preview.hidden = true;
    }
}

let slideIndex = 0;
const visibleCount = 5;
showSlides();

function showSlides() {
    let i;
    let slides = document.getElementsByClassName("mySlides");
    let dots = document.getElementsByClassName("slideshow-dot");

    if (slides.length === 0) return;

    for (i = 0; i < slides.length; i++) {
        slides[i].style.display = "none";
    }

    slideIndex++;
    if (slideIndex > slides.length) {slideIndex = 1}
    for (i = 0; i < dots.length; i++) {
        dots[i].className = dots[i].className.replace(" active", "");
    }

    for (let k = 0; k < visibleCount; k++) {
        let current = slideIndex + k;
        while (current > slides.length) {
            current -= slides.length;
        }
        slides[current - 1].style.display = "block";
        slides[current - 1].style.order = k;
    }

    dots[slideIndex-1].className += " active";
    setTimeout(showSlides, 3000); // Change image every 2 seconds
}