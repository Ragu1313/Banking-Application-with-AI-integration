<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>User Registration</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body{
        background:linear-gradient(to right,#e0f2fe,#f8fafc);
        min-height:100vh;
        display:flex;
        justify-content:center;
        align-items:center;
    }

    .card{
        width:550px;
        border-radius:18px;
        box-shadow:0 8px 20px rgba(0,0,0,0.1);
        padding:30px;
        background:#ffffff;
    }

    .title{
        text-align:center;
        font-size:34px;
        font-weight:700;
        color:#2563eb;
        margin-bottom:25px;
    }

    .form-label{
        font-weight:600;
        margin-bottom:8px;
    }

    .form-control,
    .form-select{
        height:48px;
        border-radius:10px;
    }

    .btn-custom{
        height:52px;
        font-size:20px;
        font-weight:700;
        border-radius:10px;
    }

    #msg{
        font-size:15px;
        font-weight:600;
        margin-top:6px;
        display:block;
    }
</style>
</head>

<body>

<div class="card">

    <div class="title">Create User Account</div>

    <form action="/account/create" method="post">

        <!-- Customer ID -->
        <input type="hidden"
               name="customer.customerId"
               value="${customer.customerId}">

        <!-- Status -->
        <input type="hidden"
               name="status"
               value="ACTIVE">

        <!-- Username -->
        <div class="mb-3">

            <label class="form-label">Username</label>

            <input type="text"
                   class="form-control"
                   name="username"
                   id="username"
                   placeholder="Enter username"
                   required>

            <small id="msg"></small>

        </div>

        <!-- Password -->
        <div class="mb-3">

            <label class="form-label">Password</label>

            <input type="password"
                   class="form-control"
                   name="password"
                   placeholder="Enter password"
                   required>

        </div>

        <!-- Role -->
        <div class="mb-4">

            <label class="form-label">Role</label>

            <select class="form-select"
                    name="role"
                    required>

                <option value="">Select Role</option>
                <option value="USER">USER</option>
                <option value="ADMIN">ADMIN</option>

            </select>

        </div>

        <!-- Button -->
        <button type="submit"
                id="submitBtn"
                class="btn btn-primary w-100 btn-custom">

            Register User

        </button>

    </form>

</div>

<script>

let usernameInput = document.getElementById("username");
let msg = document.getElementById("msg");
let submitBtn = document.getElementById("submitBtn");

usernameInput.addEventListener("keyup", function(){

    let username = usernameInput.value.trim();

    if(username.length < 3){
        msg.innerHTML = "";
        submitBtn.disabled = false;
        return;
    }

    fetch("/account/check-username?username=" + username)
        .then(response => response.text())
        .then(data => {

            if(data === "EXISTS"){

                msg.innerHTML =
                    "<span style='color:red'>Username already exists</span>";

                submitBtn.disabled = true;

            }else{

                msg.innerHTML =
                    "<span style='color:green'>Username available</span>";

                submitBtn.disabled = false;
            }

        });

});

</script>

</body>
</html>