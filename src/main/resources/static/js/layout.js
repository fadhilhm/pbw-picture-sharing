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
        preview.src = URL.createObjectURL(file); // create temp URL to hide real path
        preview.hidden = false;
        preview.onload =  () => URL.revokeObjectURL(preview.src); // remove temp URL after loaded
    } else if (preview.dataset.originalSrc) {
        preview.src = preview.dataset.originalSrc;
        preview.hidden = false;
    } else {
        preview.src = '';
        preview.hidden = true;
    }
}