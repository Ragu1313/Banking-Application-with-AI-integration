<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Enter Interest Rate</title>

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

    .card-box{
        width:520px;
        background:#ffffff;
        padding:45px;
        border-radius:22px;
        box-shadow:0 12px 30px rgba(0,0,0,0.08);
        text-align:center;
    }

    .title{
        font-size:38px;
        font-weight:700;
        color:#2563eb;
        margin-bottom:15px;
    }

    .sub{
        font-size:18px;
        color:#64748b;
        margin-bottom:30px;
    }

    .form-label{
        display:block;
        text-align:left;
        font-size:20px;
        font-weight:600;
        margin-bottom:10px;
        color:#0f172a;
    }

    .form-control{
        height:55px;
        border-radius:12px;
        font-size:20px;
        margin-bottom:28px;
    }

    .btn-submit{
        width:100%;
        height:55px;
        border:none;
        border-radius:12px;
        background:#2563eb;
        color:#ffffff;
        font-size:22px;
        font-weight:700;
    }

    .btn-submit:hover{
        background:#1d4ed8;
    }
</style>
</head>

<body>

<div class="card-box">

    <div class="title">Loan Advice</div>

    <div class="sub">
        Enter expected interest rate to get smart loan suggestions
    </div>

    <form action="/aiAPI/loan-advice" method="get">

        <label class="form-label">Interest Rate (%)</label>

        <input type="number"
               class="form-control"
               name="interest"
               placeholder="Enter interest rate"
               step="0.01"
               min="0"
               required>

        <button type="submit" class="btn-submit">
            Submit
        </button>

    </form>

</div>

</body>
</html>