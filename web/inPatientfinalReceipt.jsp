<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.*"%>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%	String pid = request.getParameter("patientId");
	String eid = request.getParameter("episodeId");
	String pname = request.getParameter("patientName");
	String age = request.getParameter("age");
	String gender = request.getParameter("gender");	
	String status = request.getParameter("status");	
	String receiptNo = request.getParameter("receiptNo");	%>
<!DOCTYPE html>
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=utf-8" />
		<title>Untitled Document</title>
		<script>
			window.onload = function() {
	<%			HttpSession userses=request.getSession(true);
				ArrayList al=null;	
				String pgroup="";	
				int s=0;
				if(userses.getAttribute("inpaymentlist")!=null){
					al=(ArrayList)userses.getAttribute("inpaymentlist");
				}
				if(userses.getAttribute("pgroup")!=null){
					pgroup=(String)userses.getAttribute("pgroup");
				}
				if(userses.getAttribute("checklength")!=null){
					s=new Integer(userses.getAttribute("checklength").toString());
				}%>	
				window.print("inPatientfinalReceipt.jsp");
		  }
		</script>
	</head>
	<body >
		<form name="bill" action="">
	<%  	int status1=0;
			try{
				status1 = Integer.parseInt(status);
			}catch(Exception e){}
			if(status1==1){%>
				<p align="center" class="style1">Final Bill</p>
	<%   	}
			if(status1==0){%>
				<p align="center" class="style1">Detail Bill</p>
	<%  	}%>
			<p><em><strong>Patient ID
			</strong></em> <%=pid%>&nbsp;<em> <strong> Episode ID
			</strong></em> <%=eid%>&nbsp;Bill No
			</strong></em> <%=receiptNo%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<hr/>  </p>
			<p><em><strong>Patient Name </strong></em>&nbsp;&nbsp;&nbsp;<%=pname%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong>Age</strong></em><%=age%>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong>Gender </strong></em> <%=gender%><hr/>
			</p>
	<%		if(!pgroup.equals("Self") && !pgroup.equals("")){%>
			<p><em><strong>Particulars</strong></em>&nbsp;&nbsp;&nbsp;&nbsp; <em><strong>Date</strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong>Quantity</strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<em><strong>payerContribution</strong></em>&nbsp;&nbsp;&nbsp;&nbsp; <em><strong>patientContribution</strong></em>
			<hr/>  </p>
	<%  	} else  {%>
			<p><em><strong>Particulars</strong></em>&nbsp;&nbsp;&nbsp;&nbsp; <em><strong>Date</strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong>Quantity</strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			<em><strong>Amount</strong></em>&nbsp;&nbsp;&nbsp;&nbsp; <em><strong>TotalAmount</strong></em>
			<hr/>  </p>
	<% 	}
			try{
				ArrayList list=new ArrayList();
				for(int i=0;i<s;i++){
				al=(ArrayList)userses.getAttribute("inpaymentlist"+i);
				PatientMainMenuVO mvo=new PatientMainMenuVO();	
				if(al!=null){
					Iterator it=al.iterator();
					while(it.hasNext()){	
						PatientMainMenuVO main=(PatientMainMenuVO)it.next();%>
			<p>
	<%					if(!main.getServiceGroup().equalsIgnoreCase(mvo.getServiceGroup())){%>
			<em><strong><%=main.getServiceGroup()%></strong></em>&nbsp;&nbsp;&nbsp;&nbsp;
	<%					}%> 
			<hr/>  </p>
			<p>
	<%					if(!pgroup.equalsIgnoreCase("Self") && !pgroup.equalsIgnoreCase("")) {%>
			<em><strong><%=main.getSerName()%></strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <em><strong><%=main.getDate()%></strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong><%=main.getQuantity()%></strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			&nbsp;&nbsp;&nbsp;&nbsp;<em><strong><%=df.format(main.getPayerContribution())%></strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <em><strong><%=df.format(main.getPatientContribution())%></strong></em>
	<%  				} else{
							double totalamount=main.getQuantity()*main.getSelfPayerAmount();%>		
			<em><strong><%=main.getSerName()%></strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <em><strong><%=main.getDate()%></strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<em><strong><%=main.getQuantity()%></strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
			&nbsp;&nbsp;&nbsp;&nbsp;<em><strong><%=main.getSelfPayerAmount()%></strong></em>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <em><strong><%=df.format(totalamount)%></strong></em>
	<% 					}	
						mvo.setServiceGroup(main.getServiceGroup());
						list.add(mvo);
			
					} 
				} 
			}		
			}catch(Exception e1){}%> 
			<hr/>  </p>
		</form>
	</body>
</html>