<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Login Page</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body{
        background: linear-gradient(to right,#dbeafe,#f8fafc);
        height:100vh;
        display:flex;
        justify-content:center;
        align-items:center;
        margin:0;
    }

    .form-container{
        background:#ffffff;
        padding:40px;
        width:550px;
        border-radius:18px;
        box-shadow:0 8px 20px rgba(0,0,0,0.08);
    }

    .title{
        text-align:center;
        font-size:42px;
        font-weight:700;
        color:#2563eb;
        margin-bottom:35px;
    }

    .form-label{
        font-size:22px;
        margin-bottom:10px;
    }

    .form-control{
        height:55px;
        border-radius:10px;
        font-size:18px;
        margin-bottom:25px;
    }

    .btn-custom{
        width:100%;
        height:55px;
        background:#2563eb;
        color:white;
        border:none;
        border-radius:10px;
        font-size:22px;
        font-weight:600;
    }

    .btn-custom:hover{
        background:#1d4ed8;
    }
</style>
</head>

<body>

<div class="form-container">

    <div class="title">Login Account</div>

    <form action="/account/validate" method="post">

        <label class="form-label">Username</label>
        <input type="text"
               class="form-control"
               name="userName"
               placeholder="Enter username"
               required>

        <label class="form-label">Password</label>
        <input type="password"
               class="form-control"
               name="password"
               placeholder="Enter password"
               required>

        <button type="submit" class="btn-custom">
            Submit
        </button>

    </form>

</div>

</body>
</html>