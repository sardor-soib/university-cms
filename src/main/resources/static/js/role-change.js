document.addEventListener('DOMContentLoaded', function() {
    const changeRoleModal = document.getElementById('changeRoleModal');
    const changeRoleForm = document.getElementById('changeRoleForm');

    changeRoleModal.addEventListener('show.bs.modal', function(event) {
        const button = event.relatedTarget;
        const userId = button.getAttribute('data-user-id');
        const userName = button.getAttribute('data-user-name');
        const currentRole = button.getAttribute('data-current-role');

        // Only set the userId if it's present
        if (userId) {
            document.getElementById('userId').value = userId;
        } else {
            console.error('UserId is null or undefined');
            // Optionally prevent modal from opening or show error message
        }

        // Reset the new role selection
        document.getElementById('newRole').value = '';

        // Hide options that match current role
        const newRoleSelect = document.getElementById('newRole');
        const options = newRoleSelect.querySelectorAll('option');
        options.forEach(option => {
            if (option.value === currentRole) {
                option.style.display = 'none';
            } else {
                option.style.display = 'block';
            }
        });
    });

    // Handle form submission with confirmation
    changeRoleForm.addEventListener('submit', function(event) {
        const userId = document.getElementById('userId').value;
        const newRole = document.getElementById('newRole').value;

        // Additional validation to ensure userId is present
        if (!userId || userId.trim() === '') {
            alert('User ID is missing. Please try again.');
            event.preventDefault();
            return;
        }

        const confirmed = confirm(`Are you sure you want to change the user's role to ${newRole}?`);

        if (!confirmed) {
            event.preventDefault();
        }
    });
});
