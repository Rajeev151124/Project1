<%	String pid = request.getParameter("patientId");
	String eid = request.getParameter("episodeId");
	String RNo = request.getParameter("receiptNo");
	String pname = request.getParameter("patientName");
	String age = request.getParameter("age");
	String gender = request.getParameter("gender");
	String cdr = request.getParameter("consultingDr");
	String pamount = request.getParameter("payingAmount");
	String discount = request.getParameter("lessDiscount");
	String pmode = request.getParameter("paymentMode");
	String amount = request.getParameter("amount");%>
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
		<title>IP RECIEPT</title>
		<script>
		 function abc(){
			 window.print("ipReciept.jsp");
		  }
		</script>
	</head>
	<body onload="abc()" >
		<form name="bill" action="">
			<p align="center" class="style1">Receipt</p>
			<p>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong>BillCum Receipt No</strong></em> <%=RNo%>
			<hr/>  </p>
			<p><em><strong>Patient ID
			</strong></em> <%=pid%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em> <strong> Episode ID
			</strong></em> <%=eid%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<hr/>  </p>
			<p><em><strong>Patient Name </strong></em>&nbsp;&nbsp;&nbsp;<%=pname%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong>Age</strong></em><%=age%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong>Gender </strong></em> <%=gender%><hr/>
			</p>
			<p><em><strong>  </strong></em></p>
			<p><em><strong>Paid Rs.<%=pamount%> /- (Only)</strong></em> </p>
			<hr/>
		</form>
	</body>
</html>