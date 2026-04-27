<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Bank Dashboard</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body{
        background: linear-gradient(to right,#e0f2fe,#f8fafc);
        min-height:100vh;
        position:relative;
    }

    .card{
        border-radius:15px;
        box-shadow:0 8px 20px rgba(0,0,0,0.1);
    }

    .btn-custom{
        padding:15px;
        font-size:18px;
        font-weight:600;
        border-radius:10px;
    }

    .logout-top{
        position:absolute;
        top:25px;
        right:30px;
        padding:10px 22px;
        border:none;
        border-radius:10px;
        background:#dc2626;
        color:white;
        font-size:17px;
        font-weight:700;
        text-decoration:none;
    }

    .logout-top:hover{
        background:#b91c1c;
        color:white;
    }

    .edit-top{
        position:absolute;
        top:25px;
        left:30px;
        padding:10px 22px;
        border:none;
        border-radius:10px;
        background:#2563eb;
        color:white;
        font-size:17px;
        font-weight:700;
        text-decoration:none;
    }

    .edit-top:hover{
        background:#1d4ed8;
        color:white;
    }
</style>
</head>

<body>

<a href="/customer/edit-profile" class="edit-top">
    Edit Profile
</a>

<a href="/account/logout" class="logout-top">
    Logout
</a>

<div class="container mt-5 pt-5">
    <div class="row justify-content-center">
        <div class="col-md-6">

            <div class="card p-4">

                <h2 class="text-center text-primary mb-4">
                    User Dashboard
                </h2>

                <div class="d-grid gap-3">

                    <a href="/transaction/sendMoney" class="btn btn-success btn-custom">
                        Send Money
                    </a>

                    <a href="/customer/getBalance" class="btn btn-primary btn-custom">
                        Check Balance
                    </a>

                    <a href="/aiAPI/cardsTips" class="btn btn-warning btn-custom">
                        Effective Use of Cards
                    </a>

                    <a href="/aiAPI/interest" class="btn btn-info btn-custom text-white">
                        Enter Interest
                    </a>

                    <a href="/transaction/customer" class="btn btn-dark btn-custom">
                        Transaction History
                    </a>

                </div>

            </div>

        </div>
    </div>
</div>

</body>
</html>