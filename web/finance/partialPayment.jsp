<%@page import="java.util.Iterator"%>
<%@page import="java.util.ArrayList"%>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.bean.CorporatePartialPaymentTbl" %>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<html>
<head>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script src="js/jquery-1.js" type="text/javascript"></script>
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
</head>
<script>
	<%ArrayList<CorporatePartialPaymentTbl> list = new ArrayList<CorporatePartialPaymentTbl>();
		Utility			util	=	Utility.getInstance();
		SimpleDateFormat sdf 	=	new SimpleDateFormat(util.getDateFormat());
	%>
	$(document).ready(function (){
		<% if(request.getAttribute("invoiceList") != null ) {
			list	=	(ArrayList<CorporatePartialPaymentTbl>)request.getAttribute("invoiceList");
		}%>
	});
</script>
<body>
	<div id="content">
		<div id="wrapper">
			<div>
				<h3>Corporate Partial Payment Details</h3> 
			</div>
			<% if(list!=null && list.size()>0){%>
				<table border="1" ><tr><th>S.No</th><th>Patient Name</th><th>Patient Id</th><th>Episode Id</th>
				<th>Paid Amount</th><th>Disallowance</th><th>Discount</th><th>TDS</th><th>Date</th><th>User Name</th></tr>
				<%
						int i=0;
						for(CorporatePartialPaymentTbl cp : list){
							i++;
							out.print("<tr>");
							out.print("<td>"+i+"</td>");
							String patName	=	"";
							if(cp.getPatientDetailsTbl()!=null){
								if(cp.getPatientDetailsTbl().getFirstName()!=null && !cp.getPatientDetailsTbl().getFirstName().equals("")){
									patName	=	cp.getPatientDetailsTbl().getFirstName();
								}
								if(cp.getPatientDetailsTbl().getLastName()!=null && !cp.getPatientDetailsTbl().getLastName().equals("")){
									patName	=	patName +"  "+cp.getPatientDetailsTbl().getLastName();
								}
								out.print("<td>"+patName+"</td>");
								out.print("<td>"+cp.getPatientDetailsTbl().getPatientId()+"</td>");
							}else{
								out.print("<td></td>");
								out.print("<td></td>");
							}
							if(cp.getEpisodeDetailsTbl()!=null){
								out.print("<td>"+cp.getEpisodeDetailsTbl().getEpisodeId()+"</td>");
							}else{
								out.print("<td></td>");
							}
							out.print("<td>"+cp.getPayAmount()+"</td>");
							out.print("<td>"+cp.getDisallowance()+"</td>");
							out.print("<td>"+cp.getDiscount()+"</td>");
							out.print("<td>"+cp.getTds()+"</td>");
							out.print("<td>"+sdf.format(cp.getGeneratedDate())+"</td>");
							out.print("<td>"+cp.getGeneratedBy()+"</td>");
							out.print("</tr>");
						}%>
				</table>
			<%}else{%>
				<script>
					window.close();
				</script>
			<%}%>
		</div>
	</div>
</body>
</html>