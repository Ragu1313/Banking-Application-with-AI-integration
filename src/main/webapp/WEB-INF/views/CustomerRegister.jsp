<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Customer Registration</title>

    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body{
            background: linear-gradient(to right, #dbeafe, #eff6ff);
        }

        .card{
            border-radius:15px;
            box-shadow:0 8px 20px rgba(0,0,0,0.1);
        }

        .btn-custom{
            background:#0d6efd;
            color:white;
        }

        .btn-custom:hover{
            background:#0b5ed7;
        }
    </style>
</head>

<body>

<div class="container mt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card p-4">
                <h2 class="text-center mb-4 text-primary">Customer Registration</h2>

                <form action="/customer/register" method="post">

                    <div class="mb-3">
                        <label class="form-label">Full Name</label>
                        <input type="text" class="form-control"
                               name="fullName"
                               required
                               minlength="3"
                               maxlength="50"
                               pattern="[A-Za-z ]+">
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Email</label>
                        <input type="email" class="form-control"
                               name="email"
                               required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Mobile Number</label>
                        <input type="text" class="form-control"
                               name="mobile"
                               required
                               maxlength="10"
                               pattern="[6-9]{1}[0-9]{9}">
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Age</label>
                        <input type="number" class="form-control"
                               name="age"
                               required
                               min="18"
                               max="100">
                    </div>

                    <div class="mb-3">
                        <label class="form-label">Occupation</label>
                        <input type="text" class="form-control"
                               name="occupation"
                               required
                               minlength="2"
                               maxlength="30">
                    </div>

                    <div class="mb-3">
                         <label class="form-label">Salary</label>
                         <input type="number"
                                class="form-control"
                                name="salary"
                                step="0.01"
                                min="0"
                                placeholder="Enter Salary"
                                required>
                    </div>

                    <div class="mb-3">
                        <label class="form-label">City</label>
                        <input type="text" class="form-control"
                               name="city"
                               required
                               minlength="2"
                               maxlength="30"
                               pattern="[A-Za-z ]+">
                    </div>

                    <button type="submit" class="btn btn-custom w-100">
                        Register
                    </button>

                </form>
            </div>

        </div>
    </div>
</div>

</body>
</html>