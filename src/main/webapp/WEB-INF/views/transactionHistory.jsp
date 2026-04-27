<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Transaction History</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body{
        background:linear-gradient(to right,#dbeafe,#f8fafc);
        min-height:100vh;
        padding:40px;
    }

    .main-card{
        max-width:900px;
        margin:auto;
        background:#ffffff;
        border-radius:20px;
        padding:35px;
        box-shadow:0 10px 25px rgba(0,0,0,0.08);
    }

    .title{
        text-align:center;
        font-size:42px;
        font-weight:700;
        color:#2563eb;
        margin-bottom:30px;
    }

    .txn-row{
        display:flex;
        justify-content:space-between;
        align-items:center;
        padding:22px 25px;
        border-radius:16px;
        margin-bottom:16px;
        background:#f8fafc;
        border:1px solid #e2e8f0;
        text-decoration:none;
    }

    .txn-row:hover{
        background:#eff6ff;
    }

    .left-box{
        width:260px;
    }

    .center-box{
        width:220px;
        text-align:center;
    }

    .right-box{
        width:220px;
        text-align:right;
    }

    .party{
        font-size:20px;
        font-weight:700;
        color:#0f172a;
    }

    .purpose{
        font-size:18px;
        font-weight:600;
        color:#2563eb;
    }

    .date{
        font-size:14px;
        color:#64748b;
        margin-top:6px;
    }

    .credit{
        font-size:30px;
        font-weight:700;
        color:#16a34a;
    }

    .debit{
        font-size:30px;
        font-weight:700;
        color:#dc2626;
    }

    .empty{
        text-align:center;
        font-size:24px;
        color:#64748b;
        padding:35px;
    }

    .btn-home{
        margin-top:25px;
        width:100%;
        height:54px;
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

<div class="main-card">

    <div class="title">Transaction History</div>

    <c:choose>

        <c:when test="${not empty transactions}">

            <c:forEach var="t" items="${transactions}">

                <a href="${pageContext.request.contextPath}/transaction/${t.transactionId}" class="txn-row">

                    <!-- Left Side -->
                    <div class="left-box">

                        <c:choose>

                            <c:when test="${t.toCustomer.customerId == customerId}">
                                <div class="party">
                                    + Received from ${t.fromCustomer.fullName}
                                </div>
                            </c:when>

                            <c:otherwise>
                                <div class="party">
                                    - Sent to ${t.toCustomer.fullName}
                                </div>
                            </c:otherwise>

                        </c:choose>

                        <div class="date">
                            ${t.transactionDate}
                        </div>

                    </div>

                    <!-- Center Purpose -->
                    <div class="center-box">
                        <div class="purpose">
                            ${t.transactionType}
                        </div>
                    </div>

                    <!-- Right Amount -->
                    <div class="right-box">

                        <c:choose>

                            <c:when test="${t.toCustomer.customerId == customerId}">
                                <div class="credit">
                                    + ₹${t.amount}
                                </div>
                            </c:when>

                            <c:otherwise>
                                <div class="debit">
                                    - ₹${t.amount}
                                </div>
                            </c:otherwise>

                        </c:choose>

                    </div>

                </a>

            </c:forEach>

        </c:when>

        <c:otherwise>
            <div class="empty">
                No Transactions Found
            </div>
        </c:otherwise>

    </c:choose>

    <form action="/account/home" method="get">
        <button type="submit" class="btn-home">
            Go To Home Page
        </button>
    </form>

</div>

</body>
</html>