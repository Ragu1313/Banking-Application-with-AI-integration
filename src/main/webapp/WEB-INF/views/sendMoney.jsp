<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Add Transaction</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

<style>
    body{
        background: linear-gradient(to right,#dbeafe,#f8fafc);
        min-height:100vh;
        display:flex;
        justify-content:center;
        align-items:center;
        margin:0;
        padding:30px;
    }

    .form-container{
        background:#ffffff;
        padding:40px;
        width:620px;
        border-radius:18px;
        box-shadow:0 8px 20px rgba(0,0,0,0.08);
    }

    .title{
        text-align:center;
        font-size:38px;
        font-weight:700;
        color:#2563eb;
        margin-bottom:30px;
    }

    .form-label{
        font-size:20px;
        font-weight:600;
        margin-bottom:8px;
    }

    .form-control,
    .form-select{
        height:52px;
        border-radius:10px;
        font-size:17px;
        margin-bottom:22px;
    }

    textarea.form-control{
        height:100px;
        resize:none;
    }

    .btn-custom{
        width:100%;
        height:54px;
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

    <div class="title">Add Transaction</div>

    <form action="/transaction/add" method="post">

        <input type="hidden" name="fromCustomer.customerId" value="${customer.customerId}">



        <label class="form-label">Receiver Account Number</label>
        <input type="number" name="toCustomer.customerId" required>

        <label class="form-label">Expense Category</label>
        <select class="form-select"
                name="transactionType"
                required>
            <option value="">Select Category</option>
            <option value="RENT">RENT</option>
            <option value="FOOD">FOOD</option>
            <option value="GROCERY">GROCERY</option>
            <option value="TRANSPORT">TRANSPORT</option>
            <option value="MEDICAL">MEDICAL</option>
            <option value="ENTERTAINMENT">ENTERTAINMENT</option>
            <option value="CLOTHES">CLOTHES</option>
            <option value="OTHERS">OTHERS</option>
        </select>

        <label class="form-label">Amount</label>
        <input type="number"
               class="form-control"
               name="amount"
               placeholder="Enter amount"
               min="1"
               step="0.01"
               required>

        <label class="form-label">Transaction Date</label>
        <input type="date"
               class="form-control"
               name="transactionDate"
               required>

        <label class="form-label">Payment Mode</label>
        <select class="form-select"
                name="paymentMode"
                required>
            <option value="">Select Payment Mode</option>
            <option value="Cash">Cash</option>
            <option value="Debit Card">Debit Card</option>
            <option value="Credit Card">Credit Card</option>
            <option value="UPI">UPI</option>
            <option value="Net Banking">Net Banking</option>
        </select>

        <label class="form-label">Description</label>
        <textarea class="form-control"
                  name="description"
                  placeholder="Optional note"></textarea>

        <button type="submit" class="btn-custom">
            Submit Transaction
        </button>

    </form>

</div>

</body>
</html>