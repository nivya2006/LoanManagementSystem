<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Loan Management System</title>

<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">
</head>
<body>

<div class="container d-flex justify-content-center align-items-center" style="min-height:100vh;">
    <div class="card shadow-lg p-5 card-custom text-center" style="width:600px;">
        <h2 class="mb-4 text-primary">Loan Management System</h2>
        <p class="text-muted mb-4">
            Manage loan records easily and professionally.
        </p>
 
        <div class="d-flex justify-content-center gap-3">
           <a href="<%=request.getContextPath()%>/view/add_loan.jsp" 
   class="btn btn-theme px-4">
   Add Loan
</a>

            <a href="<%=request.getContextPath()%>/viewLoan" class="btn btn-theme px-4">View Loans</a>
        </div>
    </div>
</div>

</body>
</html>
