<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>AI Recommendation</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body{
        margin:0;
        min-height:100vh;
        background:linear-gradient(to right,#dbeafe,#f8fafc);
        padding:40px;
        font-family:Arial, sans-serif;
    }

    .main-card{
        max-width:950px;
        margin:auto;
        background:#ffffff;
        border-radius:22px;
        padding:40px;
        box-shadow:0 12px 30px rgba(0,0,0,0.08);
    }

    .title{
        text-align:center;
        font-size:42px;
        font-weight:700;
        color:#2563eb;
        margin-bottom:30px;
    }

    .sub-title{
        text-align:center;
        font-size:18px;
        color:#64748b;
        margin-bottom:35px;
    }

    .result-box{
        background:#f8fafc;
        border:1px solid #e2e8f0;
        border-radius:18px;
        padding:28px;
        font-size:18px;
        line-height:1.8;
        color:#0f172a;
        white-space:pre-wrap;
        word-break:break-word;
    }

    .btn-home{
        margin-top:30px;
        width:100%;
        height:55px;
        border:none;
        border-radius:14px;
        background:#2563eb;
        color:#ffffff;
        font-size:22px;
        font-weight:600;
    }

    .btn-home:hover{
        background:#1d4ed8;
    }

    .badge-ai{
        display:inline-block;
        background:#dbeafe;
        color:#1d4ed8;
        padding:8px 18px;
        border-radius:30px;
        font-size:16px;
        font-weight:700;
        margin-bottom:20px;
    }
</style>
</head>

<body>

<div class="main-card">

    <div class="title">AI Financial Advice</div>

    <div class="sub-title">
        Personalized recommendation based on your transaction history
    </div>

    <div class="text-center">
        <span class="badge-ai">SMART ANALYSIS</span>
    </div>

    <div class="result-box">
${aiResult}
    </div>

    <form action="/account/home" method="get">
        <button type="submit" class="btn-home">
            Go To Home Page
        </button>
    </form>

</div>

</body>
</html>