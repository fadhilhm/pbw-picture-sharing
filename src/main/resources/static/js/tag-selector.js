function toggleTagDropdown() {
    const dropdown = document.getElementById('tag-dropdown');
    if (dropdown) {
        dropdown.classList.toggle('active-tag-dropdown');
    }
}

function filterTags(query) {
    const term = query.trim().replace(/^#/, '').trim().toLowerCase();
    const tagPills = document.querySelectorAll('.tag-options .tag-checkbox-pill');
    const noTagsMsg = document.getElementById('no-tags-msg');
    let visibleCount = 0;

    tagPills.forEach(pill => {
        const name = pill.querySelector('span').textContent.toLowerCase();
        const matches = name.includes(term);
        pill.style.display = matches ? 'inline-flex' : 'none';
        if (matches) visibleCount++;
    });

    if (noTagsMsg) {
        noTagsMsg.style.display = visibleCount === 0 ? 'block' : 'none';
    }
}

function renderSelectedTags() {
    const selectedContainer = document.getElementById('selected-tags');
    const checkboxes = document.querySelectorAll('.tag-options input[type="checkbox"]');
    if (!selectedContainer) return;

    selectedContainer.innerHTML = '';

    checkboxes.forEach(checkbox => {
        if (!checkbox.checked) return;

        const pill = document.createElement('span');
        pill.className = 'selected-tag-pill';
        pill.textContent = checkbox.dataset.name;

        const removeBtn = document.createElement('button');
        removeBtn.type = 'button';
        removeBtn.className = 'remove-tag-btn';
        removeBtn.innerHTML = '&times;';
        removeBtn.addEventListener('click', () => {
            checkbox.checked = false;
            renderSelectedTags();
        });

        pill.appendChild(removeBtn);
        selectedContainer.appendChild(pill);
    });
}

(() => {
    const dropdown = document.getElementById('tag-dropdown');
    const trigger = document.querySelector('#tag-dropdown .tag-dropdown-trigger');
    const searchInput = document.getElementById('tag-search');
    const checkboxes = document.querySelectorAll('.tag-options input[type="checkbox"]');

    if (!dropdown || !trigger) return;

    trigger.addEventListener('click', toggleTagDropdown);

    if (searchInput) {
        searchInput.addEventListener('input', (e) => filterTags(e.target.value));
    }

    checkboxes.forEach(checkbox => {
        checkbox.addEventListener('change', renderSelectedTags);
    });

    document.addEventListener('click', (event) => {
        if (!dropdown.contains(event.target)) {
            dropdown.classList.remove('active-tag-dropdown');
        }
    });

    document.addEventListener('keydown', (event) => {
        if (event.key === 'Escape') {
            dropdown.classList.remove('active-tag-dropdown');
        }
    });

    renderSelectedTags();
})();