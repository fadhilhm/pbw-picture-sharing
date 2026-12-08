const dropdownContainer = document.querySelector(".dropdown-container");
const dropdownTrigger = document.querySelector(".dropdown-trigger");

if (dropdownTrigger) {
    dropdownTrigger.addEventListener('click', (evt) => {
        evt.stopPropagation();
        dropdownContainer.classList.toggle("active-dropdown");
    });

    document.addEventListener('click', (evt) => {
        if (!dropdownContainer.contains(evt.target)) {
            dropdownContainer.classList.remove("active-dropdown");
        }
    });
}

function previewImage(input) {
    const preview = input.parentElement.querySelector('.image-preview');
    const file = input.files && input.files[0];

    if (file) {
        preview.src = URL.createObjectURL(file);
        preview.onload =  () => URL.revokeObjectURL(preview.src);
    } else {
        preview.src = preview.dataset.originalSrc;
    }
}