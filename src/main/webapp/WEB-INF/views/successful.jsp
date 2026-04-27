<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Transfer Successful</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body{
        margin:0;
        min-height:100vh;
        display:flex;
        justify-content:center;
        align-items:center;
        background:linear-gradient(to right,#dbeafe,#f8fafc);
        font-family:Arial, sans-serif;
    }

    .success-card{
        width:520px;
        background:#ffffff;
        padding:45px;
        border-radius:20px;
        text-align:center;
        box-shadow:0 10px 25px rgba(0,0,0,0.08);
    }

    .icon{
        width:90px;
        height:90px;
        line-height:90px;
        margin:auto;
        border-radius:50%;
        background:#dcfce7;
        color:#16a34a;
        font-size:42px;
        font-weight:bold;
    }

    .title{
        margin-top:25px;
        font-size:34px;
        font-weight:700;
        color:#16a34a;
    }

    .message{
        margin-top:15px;
        font-size:20px;
        color:#475569;
    }

    .amount{
        margin-top:18px;
        font-size:28px;
        font-weight:700;
        color:#2563eb;
    }

    .btn-home{
        margin-top:35px;
        width:100%;
        height:55px;
        border:none;
        border-radius:12px;
        background:#2563eb;
        color:white;
        font-size:22px;
        font-weight:600;
    }

    .btn-home:hover{
        background:#1d4ed8;
    }
</style>
</head>

<body>

<div class="success-card">

    <div class="icon">✓</div>

    <div class="title">Transfer Successful</div>

    <div class="message">
        Your money transfer has been completed successfully.
    </div>

    <div class="amount">
        ₹ ${transaction.amount}
    </div>

    <form action="/account/home" method="get">
        <button type="submit" class="btn-home">
            Go To Home Page
        </button>
    </form>

</div>

</body>
</html>