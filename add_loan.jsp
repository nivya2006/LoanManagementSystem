<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Add Loan</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">

</head>

<body>

<div class="container mt-5">
    <div class="card shadow-lg p-4 card-custom">
        <h3 class="text-center text-primary mb-4">Add Loan</h3>

        <form action="<%=request.getContextPath()%>/addLoan" method="post">

            <div class="row mb-3">
                <div class="col-md-6">
                    <label class="form-label">Borrower Name</label>
                    <input type="text" name="borrowerName" class="form-control" required>
                </div>

                <div class="col-md-6">
                    <label class="form-label">Loan Amount</label>
                    <input type="number" step="0.01" name="loanAmount" class="form-control" required>
                </div>
            </div>

            <div class="row mb-3">
                <div class="col-md-6">
                    <label class="form-label">Interest Rate (%)</label>
                    <input type="number" step="0.01" name="interestRate" class="form-control" required>
                </div>

                <div class="col-md-6">
                    <label class="form-label">Status</label>
                    <input type="text" name="status" class="form-control" required>
                </div>
            </div>

            <div class="text-center mt-4">
                <button type="submit" class="btn btn-theme px-5">Add Loan</button>
            </div>

        </form>
    </div>
</div>

</body>
</html>
