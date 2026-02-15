<%@ page import="java.util.*, com.loan.model.Loan" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Loans</title>
<link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
<link rel="stylesheet" href="<%=request.getContextPath()%>/css/style.css">

</head>

<body>

<div class="container mt-5">
    <div class="card shadow-lg p-4 card-custom">
        <h3 class="text-center text-primary mb-4">Loan Records</h3>

        <div class="table-responsive">
            <table class="table table-bordered table-hover text-center table-theme">
                <thead>
                    <tr>
                        <th>ID</th>
                        <th>Name</th>
                        <th>Amount</th>
                        <th>Interest</th>
                        <th>Status</th>
                        <th>Action</th>
                    </tr>
                </thead>

                <tbody>
                <%
                List<Loan> list = (List<Loan>) request.getAttribute("loanList");
                if(list != null){
                    for(Loan l : list){
                %>
                    <tr>
                        <td><%=l.getLoanId()%></td>
                        <td><%=l.getBorrowerName()%></td>
                        <td><%=l.getLoanAmount()%></td>
                        <td><%=l.getInterestRate()%>%</td>
                        <td>
                            <span class="badge bg-success">
                                <%=l.getStatus()%>
                            </span>
                        </td>
                        <td>
                            <a href="<%=request.getContextPath()%>/deleteLoan?id=<%=l.getLoanId()%>" 
                               class="btn btn-danger btn-sm">
                               Delete
                            </a>
                        </td>
                    </tr>
                <%
                    }
                }
                %>
                </tbody>
            </table>
        </div>

        <div class="text-center mt-3">
           <a href="<%=request.getContextPath()%>/view/add_loan.jsp" 
   class="btn btn-theme px-4">
   + Add New Loan
</a>
 
        </div>

    </div>
</div>

</body>
</html>
