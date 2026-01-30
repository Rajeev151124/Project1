
<%@ page import="java.text.DecimalFormat"%>
<style>
.amount1{
padding-right:70px;
}

#wrapper1 {
    background-color: #FFFFFF;
    background-image: url("images/cgsl_logo_watermark.jpg");
    background-position: center center;
    background-repeat: no-repeat;
    border: 2px solid #FFFFFF;
    border-radius: 10px;
    box-shadow: 0 0 3px #AAAAAA;
    height: 100%;
    
    width: 100%;
}

</style>
	<script>
		$(document).ready(function(){ 
			
			
		});			
		
	</script>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<script>
		
			<%		DecimalFormat df     	= 	new DecimalFormat("#0.00");		
				String fromDt =	"";
				String toDt =	"";
				
				Integer cash =	0;
				Integer credit =	0;
				Integer insurance =	0;
				Integer grossAmt =0;
				Integer refundAmt =0;
				
				Integer discount =	0;
				Integer cancellationAmount =	0;
				Integer authorize =	0;
				Integer cashAmt = 0;
				Integer creditAmt = 0;
				Integer insuranceAmt = 0;
				
				Integer ipAmt =	0;
				Integer opAmt =	0;
				Integer diagnosticAmt =	0;
				Integer opPharmacy =	0;
				Integer registration =	0;
				
				Integer cashPatient =	0;
				Integer creditPatient =	0;
				Integer insurancePatient =	0;
				Integer diagpatcount = 0;
				Integer healthCheckct = 0;
				Integer emgpatcount = 0;
				Integer procpatcount = 0;
				Integer deposite = 0;
				Integer radthpatcount = 0;
				
				if(request.getParameter("fromDt")!=null && !request.getParameter("fromDt").equals("")){
					 fromDt  =	request.getParameter("fromDt");					 
				 }
				if(request.getParameter("toDt")!=null && !request.getParameter("toDt").equals("")){
					toDt  =	request.getParameter("toDt");					 
				 }
				 
				if(request.getParameter("cash")!=null && !request.getParameter("cash").equals("")){
					 cash  =	Integer.parseInt(request.getParameter("cash"));					 
				 }
				if(request.getParameter("credit")!=null && !request.getParameter("credit").equals("")){
					credit  =	Integer.parseInt(request.getParameter("credit"));					 
				 }
				 if(request.getParameter("insurance")!=null && !request.getParameter("insurance").equals("")){
					insurance  =	Integer.parseInt(request.getParameter("insurance"));					 
				 }
				if(request.getParameter("discount")!=null && !request.getParameter("discount").equals("")){
					discount  =	Integer.parseInt(request.getParameter("discount"));					 
				 }
				if(request.getParameter("cancellationAmount")!=null && !request.getParameter("cancellationAmount").equals("")){
					cancellationAmount  =	Integer.parseInt(request.getParameter("cancellationAmount"));					 
				 }
				if(request.getParameter("authorize")!=null && !request.getParameter("authorize").equals("")){
					authorize  =	Integer.parseInt(request.getParameter("authorize"));					 
				 }
				if(request.getParameter("ipAmt")!=null && !request.getParameter("ipAmt").equals("")){
					ipAmt  =	Integer.parseInt(request.getParameter("ipAmt"));					 
				 }
				if(request.getParameter("opAmt")!=null && !request.getParameter("opAmt").equals("")){
					opAmt  =	Integer.parseInt(request.getParameter("opAmt"));					 
				 }
				if(request.getParameter("diagnosticAmt")!=null && !request.getParameter("diagnosticAmt").equals("")){
					diagnosticAmt  =	Integer.parseInt(request.getParameter("diagnosticAmt"));					 
				 }
				if(request.getParameter("opPharmacy")!=null && !request.getParameter("opPharmacy").equals("")){
					opPharmacy  =	Integer.parseInt(request.getParameter("opPharmacy"));					 
				 }
				if(request.getParameter("registration")!=null && !request.getParameter("registration").equals("")){
					registration  =	Integer.parseInt(request.getParameter("registration"));					 
				 }
				 if(request.getParameter("cashPatient")!=null && !request.getParameter("cashPatient").equals("")){
					 cashPatient  =	Integer.parseInt(request.getParameter("cashPatient"));					 
				 }
				if(request.getParameter("creditPatient")!=null && !request.getParameter("creditPatient").equals("")){
					creditPatient  =	Integer.parseInt(request.getParameter("creditPatient"));					 
				 }
				 if(request.getParameter("insurancePatient")!=null && !request.getParameter("insurancePatient").equals("")){
					insurancePatient  =	Integer.parseInt(request.getParameter("insurancePatient"));					 
				} if(request.getParameter("diagpatcount")!=null && !request.getParameter("diagpatcount").equals("")){
					diagpatcount  =	Integer.parseInt(request.getParameter("diagpatcount"));					 
				}if(request.getParameter("healthCheckct")!=null && !request.getParameter("healthCheckct").equals("")){
					healthCheckct  =	Integer.parseInt(request.getParameter("healthCheckct"));					 
				}if(request.getParameter("emgpatcount")!=null && !request.getParameter("emgpatcount").equals("")){
					emgpatcount  =	Integer.parseInt(request.getParameter("emgpatcount"));					 
				}if(request.getParameter("procpatcount")!=null && !request.getParameter("procpatcount").equals("")){
					procpatcount  =	Integer.parseInt(request.getParameter("procpatcount"));					 
				}if(request.getParameter("cashAmt")!=null && !request.getParameter("cashAmt").equals("")){
					cashAmt  =	Integer.parseInt(request.getParameter("cashAmt"));					 
				}if(request.getParameter("creditAmt")!=null && !request.getParameter("creditAmt").equals("")){
					creditAmt  =	Integer.parseInt(request.getParameter("creditAmt"));					 
				}if(request.getParameter("insuranceAmt")!=null && !request.getParameter("insuranceAmt").equals("")){
					insuranceAmt  =	Integer.parseInt(request.getParameter("insuranceAmt"));					 
				}if(request.getParameter("grossAmt")!=null && !request.getParameter("grossAmt").equals("")){
					grossAmt  =	Integer.parseInt(request.getParameter("grossAmt"));					 
				}if(request.getParameter("refundAmt")!=null && !request.getParameter("refundAmt").equals("")){
					refundAmt = Integer.parseInt(request.getParameter("refundAmt"));
				}if(request.getParameter("deposite")!=null && !request.getParameter("deposite").equals("")){
					deposite = Integer.parseInt(request.getParameter("deposite"));
				}if(request.getParameter("radthpatcount")!=null && !request.getParameter("radthpatcount").equals("")){
					radthpatcount  =	Integer.parseInt(request.getParameter("radthpatcount"));					 
				}
				
				Integer total = cashAmt+creditAmt+insuranceAmt+deposite;
				Integer total1 = refundAmt+grossAmt;
				Integer total2 = ipAmt+opAmt+opPharmacy+registration;
				Integer total3 = cashPatient+creditPatient+insurancePatient+diagpatcount+healthCheckct+emgpatcount+procpatcount+radthpatcount;
			%>
				
	
	 // total1 = Number(cash)+Number(credit)+Number(insurance);
	</script>
	
	<body>
	<div id="content">
	<div id="wrapper1">	
	
	<table border="1" align="center" width="70%" BORDERCOLOR="black" style="background-color:gold;">
		<tr><td align="center"><b>REPORT BASED ON <%=fromDt%> TO <%=toDt%> </b></td></tr>		
	</table>
	<br>
	<table border="1" align="center" width="70%" BORDERCOLOR="black">
	<tr><td colspan = "2" align="center"><b>TOTAL REVENUE</b></td></tr>
	<tr><td align="left">Registration Amount </td><td><%=df.format(registration)%></td>	</tr>
	<tr><td align="left">OP Amount(OP+DG+HC+PR+ER)</td><td><%=df.format(opAmt)%></td>	</tr>
	<tr><td align="left">OP Pharmacy Amount</td><td><%=df.format(opPharmacy)%></td>	</tr>
	<tr><td align="left" width="50%">IP Amount(IP+DC+RT)</td><td width="50%"><%=df.format(ipAmt)%></td>	</tr>	
	<tr><td align="left">Total </td><td><%=df.format(total2)%></td>	</tr>
	</table>
	<br>
	<table border="1" align="center" width="70%" BORDERCOLOR="black">
	<tr><td colspan = "2" align="center"><b>TOTAL COLLECTIONS</b></td></tr>
	<tr><td align="left">Registration Amount </td><td><%=df.format(cashAmt)%></td>	</tr>
	<tr><td align="left">OP Collection(OP+DG+HC+PR+ER)</td><td><%=df.format(creditAmt)%></td>	</tr>
	<tr><td align="left" width="50%">IP Collection(IP+DC+RT)</td><td align="left" width="50%"><%=df.format(insuranceAmt)%></td>	</tr>
	<tr><td align="left">Deposit </td><td><%=df.format(deposite)%></td>	</tr>
	<tr><td align="left">Total </td><td><%=df.format(total)%></td>	</tr>
	</table>
	<br>
	<table border="1" align="center" width="70%" BORDERCOLOR="black">
	<tr><td colspan = "2" align="center"><b>OUTSTANDING AND REFUND</b></td></tr>
	<tr><td align="left" width="50%">Refund Amount </td><td width="50%"><%=df.format(refundAmt)%></td>	</tr>
	<tr><td align="left">Outstanding Amount</td><td><%=df.format(grossAmt)%></td>	</tr>
	<tr><td align="left">Total </td><td><%=df.format(total1)%></td>	</tr>
	</table>
	<br>
	<table border="1" align="center" width="70%" BORDERCOLOR="black">
	<tr><td colspan = "2" align="center"><b>TOTAL PATIENT COUNT</b></td></tr>
	<tr><td align="left" width="50%">OP Patient </td><td width="50%"><%=cashPatient%></td>	</tr>
	<tr><td align="left">IP Patient </td><td><%=creditPatient%></td>	</tr>
	<tr><td align="left">Day Care Patient</td><td><%=insurancePatient%></td>	</tr>
	<tr><td align="left">Diagnostic Patient </td><td><%=diagpatcount%></td>	</tr>
	<tr><td align="left">Health Check Patient</td><td><%=healthCheckct%></td>	</tr>
	<tr><td align="left">Emergency Patient</td><td><%=emgpatcount%></td>	</tr>
	<tr><td align="left">Procedure Patient</td><td><%=procpatcount%></td>	</tr>
	<tr><td align="left">Radiotheraphy Patient Count</td><td><%=radthpatcount%></td>	</tr>
	<tr><td align="left">Total </td><td><%=total3%></td>	</tr>
	</table>
	
	</div>
	</div>
	</body>	
