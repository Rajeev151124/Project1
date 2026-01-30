<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.*"%>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<% Utility util = Utility.getInstance(); %>
<%	String pid = request.getParameter("patientId");
	String eid = request.getParameter("episodeId");
	String pname = request.getParameter("patientName");
	String age = request.getParameter("age");
	String gender = request.getParameter("gender");	
	String status = request.getParameter("status");
	String receiptNo = request.getParameter("receiptNo");%>
<!DOCTYPE html>
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
		<title>Untitled Document</title>
		<script>
			window.onload = function() {
		<%		HttpSession userses=request.getSession(true);
				ArrayList al=null;		
				al=(ArrayList)userses.getAttribute("serviceslist");
				String pgroup=(String)userses.getAttribute("pgroup");%>	
				window.print("inPatientfinalBill.jsp");
			}
		</script>	
	</head>
	<body>
		<form name="bill" action="">
	<%  	int status1=0;
			try{
				status1 = Integer.parseInt(status);
			}catch(Exception e){}
			if(status1==1){%>
				<p align="center" class="style1">FinalBill</p>
	<%   	}
			if(status1==0){%>
				<p align="center" class="style1">InterimBill</p>
	<%  	}%>
			<p><em><strong>Patient ID
			</strong></em> <%=pid%>&nbsp;<em> <strong> Episode ID
			</strong></em> <%=eid%>&nbsp;<em> <strong> Bill No
			</strong></em> <%=receiptNo%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<hr/>  </p>
			<p><em><strong>Patient Name </strong></em>&nbsp;&nbsp;&nbsp;<%=pname%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong>Age</strong></em><%=age%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong>Gender </strong></em> <%=gender%><hr/>
			</p>
	<%		if(!pgroup.equals("Self") && !pgroup.equals("")){%>
			<p><em><strong>Particulars</strong></em>&nbsp;&nbsp;&nbsp;&nbsp; <em><strong>PayerAmount</strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong>PatientAmount</strong></em>
			<hr/>  </p>
	<%  	} else {%>
			<p><em><strong>Particulars</strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<em><strong>TotalAmount</strong></em>
			<hr/>  </p>
	<% 		}
			try{
				if(al!=null){
					Iterator it=al.iterator();
					while(it.hasNext()){	
						PatientMainMenuVO main=(PatientMainMenuVO)it.next();%>
			<p>
	<%					if(!pgroup.equalsIgnoreCase("Self") && !pgroup.equalsIgnoreCase("")){%>
			<em><strong><%=main.getServiceGroup()%></strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong><%=df.format(main.getPayerContribution())%></strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong><%=df.format(main.getPatientContribution())%></strong></em>
	<%  				}else{%>		
			<em><strong><%=main.getServiceGroup()%></strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong><%=df.format(main.getSelfPayerAmount())%></strong></em>
	<% 					}
					} 
				}                               
			}catch(Exception e1){
			}%> 
			<hr/>  </p>
		</form>
	</body>
</html>