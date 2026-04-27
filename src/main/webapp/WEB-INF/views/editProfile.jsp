<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Edit Profile</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body{
        background: linear-gradient(to right,#dbeafe,#f8fafc);
        min-height:100vh;
        position:relative;
    }

    .card{
        border-radius:18px;
        box-shadow:0 10px 25px rgba(0,0,0,0.08);
    }

    .home-btn{
        position:absolute;
        top:25px;
        right:30px;
        padding:10px 22px;
        border:none;
        border-radius:10px;
        background:#2563eb;
        color:white;
        font-size:16px;
        font-weight:700;
        text-decoration:none;
    }

    .home-btn:hover{
        background:#1d4ed8;
        color:white;
    }

    .form-label{
        font-weight:600;
    }

    .readonly-box{
        background:#e5e7eb !important;
    }

    .btn-save{
        padding:12px;
        font-size:18px;
        font-weight:700;
        border-radius:10px;
    }

    .error{
        color:red;
        font-size:14px;
    }
</style>
</head>

<body>

<a href="/account/home" class="home-btn">Go To Home</a>

<div class="container mt-5 pt-5">
    <div class="row justify-content-center">
        <div class="col-md-8">

            <div class="card p-4">

                <h2 class="text-center text-primary mb-4">Edit Profile</h2>

                <form:form action="/customer/save-update-profile" method="post" modelAttribute="customer">

                    <div class="row">

                        <div class="col-md-6 mb-3">
                            <label class="form-label">Full Name</label>
                            <form:input path="fullName" cssClass="form-control"/>
                            <form:errors path="fullName" cssClass="error"/>
                        </div>

                        <div class="col-md-6 mb-3">
                            <label class="form-label">Email</label>
                            <form:input path="email" cssClass="form-control"/>
                            <form:errors path="email" cssClass="error"/>
                        </div>

                        <div class="col-md-6 mb-3">
                            <label class="form-label">Mobile</label>
                            <form:input path="mobile" cssClass="form-control"/>
                            <form:errors path="mobile" cssClass="error"/>
                        </div>

                        <div class="col-md-6 mb-3">
                            <label class="form-label">Age</label>
                            <form:input path="age" cssClass="form-control"/>
                            <form:errors path="age" cssClass="error"/>
                        </div>

                        <div class="col-md-6 mb-3">
                            <label class="form-label">Occupation</label>
                            <form:input path="occupation" cssClass="form-control"/>
                            <form:errors path="occupation" cssClass="error"/>
                        </div>

                        <div class="col-md-6 mb-3">
                            <label class="form-label">Salary</label>
                            <form:input path="salary" cssClass="form-control"/>
                            <form:errors path="salary" cssClass="error"/>
                        </div>



                        <div class="col-md-6 mb-3">
                            <label class="form-label">City</label>
                            <form:input path="city" cssClass="form-control"/>
                            <form:errors path="city" cssClass="error"/>
                        </div>

                        <div class="col-md-6 mb-3">
                             <label class="form-label">Balance</label>
                             <form:input path="balance" cssClass="form-control readonly-box" readonly="true"/>
                        </div>

                    </div>

                    <div class="d-grid mt-3">
                        <button type="submit" class="btn btn-success btn-save">
                            Save Changes
                        </button>
                    </div>

                </form:form>

            </div>

        </div>
    </div>
</div>

</body>
</html>