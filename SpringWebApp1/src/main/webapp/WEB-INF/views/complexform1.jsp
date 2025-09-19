<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Complex Form</title>
    
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
    <div class="container mt-5">
        <h2 class="mb-4">User Registration Form</h2>
        <form class="row g-3 needs-validation" novalidate action="register1" method="post">
            <!-- ID -->
            <div class="col-md-6">
                <label for="userId" class="form-label">ID</label>
                <input type="number" class="form-control" id="userId" placeholder="Enter ID" 
                required name="id">
                <div class="invalid-feedback">Please enter a valid ID.</div>
            </div>

            <!-- Name -->
            <div class="col-md-6">
                <label for="userName" class="form-label">Name</label>
                <input type="text" name="name" class="form-control" id="userName" 
                placeholder="Enter Name" required>
                <div class="invalid-feedback">Please enter your name.</div>
            </div>

            <!-- Date -->
            <div class="col-md-6" >
                <label for="date" class="form-label">Date</label>
                <input type="date" class="form-control" id="date" required name="date" 
                placeholder="dd/mm/yyyy">
                <div class="invalid-feedback">Please select a date.</div>
            </div>

            <!-- Courses Multi-Select -->
            <div class="col-md-6">
                <label for="courses" class="form-label">Courses</label>
                <select class="form-select" id="courses" multiple required name="courses">
                    <option value="math">Mathematics</option>
                    <option value="science">Science</option>
                    <option value="history">History</option>
                    <option value="computer">Computer Science</option>
                    <option value="english">English</option>
                </select>
                <div class="invalid-feedback">Please select at least one course.</div>
            </div>

            <!-- Gender -->
            <div class="col-md-6">
                <label class="form-label">Gender</label>
                <div class="form-check">
                    <input class="form-check-input" type="radio" name="gender" id="male" 
                    value="male" required name="gender">
                    <label class="form-check-label" for="male">Male</label>
                </div>
                <div class="form-check">
                    <input class="form-check-input" type="radio" name="gender" id="female" value="female" required name="gender">
                    <label class="form-check-label" for="female">Female</label>
                </div>
                <div class="form-check">
                    <input class="form-check-input" type="radio" name="gender" id="other" value="other" required name="gender">
                    <label class="form-check-label" for="other">Other</label>
                </div>
                
            </div>
	
            <!-- Type Selection -->
            <div class="col-md-6">
                <label for="type" class="form-label">Type</label>
                <select class="form-select" id="type" required name="type">
                    <option selected disabled value="">Choose...</option>
                    <option value="full-time">Full-Time</option>
                    <option value="part-time">Part-Time</option>
                    <option value="online">Online</option>
                </select>
                <div class="invalid-feedback">Please select a type.</div>
            </div>
            
            <div class="col-md-6">
                <label for="userId" class="form-label">Street</label>
                <input type="text" class="form-control" id="street" placeholder="Enter Street" 
                required name="address.street">
                <div class="invalid-feedback">Please enter a valid Street.</div>
            </div>
            <div class="col-md-6">
                <label for="userId" class="form-label">City</label>
                <input type="text" class="form-control" id="city" placeholder="Enter City" 
                required name="address.city">
                <div class="invalid-feedback">Please enter a valid City.</div>
            </div>

            <!-- Submit Button -->
            <div class="col-12">
                <button class="btn btn-primary w-100" type="submit">Submit</button>
            </div>
        </form>
    </div>

    <!-- Bootstrap JS for validation -->
    <script>
        (function () {
            'use strict'
            var forms = document.querySelectorAll('.needs-validation')
            Array.prototype.slice.call(forms).forEach(function (form) {
                form.addEventListener('submit', function (event) {
                    if (!form.checkValidity()) {
                        event.preventDefault()
                        event.stopPropagation()
                    }
                    form.classList.add('was-validated')
                }, false)
            })
        })();
    </script>
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>