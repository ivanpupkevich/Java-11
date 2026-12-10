(() => {
  const isInteractive = (target) => target instanceof Element
    && target.closest('a, button, input, select, textarea, label');

  document.querySelectorAll('tr[data-edit-url]').forEach((row) => {
    row.classList.add('clickable-row');
    row.tabIndex = 0;
    row.setAttribute('role', 'link');

    row.addEventListener('click', (event) => {
      if (!isInteractive(event.target)) {
        window.location.assign(row.dataset.editUrl);
      }
    });

    row.addEventListener('keydown', (event) => {
      if ((event.key === 'Enter' || event.key === ' ') && !isInteractive(event.target)) {
        event.preventDefault();
        window.location.assign(row.dataset.editUrl);
      }
    });
  });

  document.addEventListener('submit', (event) => {
    const form = event.target;
    const message = form.dataset.confirm;
    if (message && !window.confirm(message)) {
      event.preventDefault();
      return;
    }
    if (form.matches('[data-validate]') && !form.checkValidity()) {
      event.preventDefault();
      form.reportValidity();
    }
  });
})();
