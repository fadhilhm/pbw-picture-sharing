function filterTags(query) {
    const term = query.toLowerCase().trim();
    let visibleCount = 0;

    document.querySelectorAll('.tag-options .tag').forEach(pill => {
        const name = pill.querySelector('span').textContent.toLowerCase();
        const matches = name.includes(term);
        //display if the term matches the tag names
        pill.style.display = matches ? 'inline-flex' : 'none';
        if (matches) visibleCount++;
    });

    //Show "No matching tags found." if there's no matches
    const noTagsMsg = document.getElementById('no-tags-msg');
    if (noTagsMsg) {
        noTagsMsg.style.display = visibleCount === 0 ? 'block' : 'none';
    }
}

function renderSelectedTags() {
    const container = document.getElementById('selected-tags');
    if (!container) return;
    container.innerHTML = '';

    document.querySelectorAll('.tag-options input[type="checkbox"]:checked').forEach(checkbox => {
        const pill = document.createElement('span');
        const text = document.createElement('span');
        pill.className = 'tag';
        text.textContent = checkbox.dataset.name;
        pill.appendChild(text);

        //x button to remove tags from being selected
        const removeBtn = document.createElement('button');
        removeBtn.type = 'button';
        removeBtn.className = 'tag';
        removeBtn.innerHTML = '&times;';
        removeBtn.setAttribute('aria-label', 'Remove ' + checkbox.dataset.name);
        removeBtn.onclick = () => {
            checkbox.checked = false;
            renderSelectedTags();
        };

        pill.appendChild(removeBtn);
        container.appendChild(pill);
    });
}

document.addEventListener("DOMContentLoaded", () => {
    renderSelectedTags();
});