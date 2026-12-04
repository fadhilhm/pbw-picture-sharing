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
