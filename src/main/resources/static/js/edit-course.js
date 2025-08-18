document.addEventListener('DOMContentLoaded', function () {
    // Handle add course form submission
    document.getElementById('addCourseForm').addEventListener('submit', function(event) {
        event.preventDefault();
        
        let name = event.target.querySelector('input[name="name"]').value;
        let description = event.target.querySelector('input[name="description"]').value;
        
        fetch('/api/courses', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({
                name: name,
                description: description
            })
        })
        .then(response => {
            if (response.ok) {
                // Close modal and reload page
                let modal = bootstrap.Modal.getInstance(document.getElementById('addCourseModal'));
                modal.hide();
                window.location.reload();
            } else {
                alert('Error adding course');
            }
        })
        .catch(error => {
            console.error('Error:', error);
            alert('Error adding course');
        });
    });

    let editModal = document.getElementById('editCourseModal');
    editModal.addEventListener('show.bs.modal', function (event) {
        let button = event.relatedTarget;
        let id = button.getAttribute('data-id');
        let name = button.getAttribute('data-name');
        let description = button.getAttribute('data-description');
        
        document.getElementById('editCourseId').value = id;
        document.getElementById('editCourseName').value = name;
        document.getElementById('editCourseDescription').value = description;
    });
    
    // Handle edit course form submission
    document.getElementById('editCourseForm').addEventListener('submit', function(event) {
        event.preventDefault();
        
        let id = document.getElementById('editCourseId').value;
        let name = document.getElementById('editCourseName').value;
        let description = document.getElementById('editCourseDescription').value;
        
        fetch('/api/courses/edit/' + id, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify({
                id: parseInt(id),
                name: name,
                description: description
            })
        })
        .then(response => {
            if (response.ok) {
                // Close modal and reload page
                let modal = bootstrap.Modal.getInstance(document.getElementById('editCourseModal'));
                modal.hide();
                window.location.reload();
            } else {
                alert('Error updating course');
            }
        })
        .catch(error => {
            console.error('Error:', error);
            alert('Error updating course');
        });
    });
});

function deleteCourse(button) {
    if (confirm('Are you sure you want to delete this course?')) {
        let id = button.getAttribute('data-id');
        
        fetch('/api/courses/' + id, {
            method: 'DELETE'
        })
        .then(response => {
            if (response.ok) {
                window.location.reload();
            } else {
                alert('Error deleting course');
            }
        })
        .catch(error => {
            console.error('Error:', error);
            alert('Error deleting course');
        });
    }
}