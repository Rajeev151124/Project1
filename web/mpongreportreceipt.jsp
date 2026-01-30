<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.HivMopngReportTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%
			Utility util = Utility.getInstance();
%>
<script type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<jsp:useBean id="form" class="com.cgsl.neura.bean.HivMopngReportTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
	        <script>
		window.onload = function() {
	<%
				SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");	
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			int selectedLoc=0;
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }
           
				
				String sno		=	request.getParameter("hivReportId");
				String reportingYear="";
				String rq1="";
				String cn1="";
				String rq2="";
				String cn2="";
				String rq3="";
				String cn3="";
				String rq4="";
				String cn4="";
				String rq5="";
				String cn5="";
				String generatedBy="";
				String generatedDate="";
				String generatedTime="";
				HivMopngReportTbl hrdt	=null;
				hrdt=	(HivMopngReportTbl)util.getObject("HivMopngReportTbl","hivReportId",sno,0,0);
				
				
				if(hrdt!=null){
					
					if(hrdt.getReportingYear() != null && !hrdt.getReportingYear().equals("")) {
						reportingYear			=	hrdt.getReportingYear();
					}
					
					if(hrdt.getRq1() != null && !hrdt.getRq1().equals("")) {
						rq1			=	hrdt.getRq1();
					}
					if(hrdt.getRq2() != null && !hrdt.getRq2().equals("")) {
						rq2			=	hrdt.getRq2();
					}
					if(hrdt.getRq3() != null && !hrdt.getRq3().equals("")) {
						rq3			=	hrdt.getRq3();
					}
					if(hrdt.getRq4() != null && !hrdt.getRq4().equals("")) {
						rq4			=	hrdt.getRq4();
					}
					if(hrdt.getRq5() != null && !hrdt.getRq5().equals("")) {
						rq5			=	hrdt.getRq5();
					}
					if(hrdt.getCn1() != null && !hrdt.getCn1().equals("")) {
						cn1			=	hrdt.getCn1();
					}
					if(hrdt.getCn2() != null && !hrdt.getCn2().equals("")) {
						cn2			=	hrdt.getCn2();
					}
					if(hrdt.getCn3() != null && !hrdt.getCn3().equals("")) {
						cn3			=	hrdt.getCn3();
					}
					if(hrdt.getCn4() != null && !hrdt.getCn4().equals("")) {
						cn4			=	hrdt.getCn4();
					}
					if(hrdt.getCn5() != null && !hrdt.getCn5().equals("")) {
						cn5			=	hrdt.getCn5();
					}
					if(hrdt.getGeneratedBy() != null && !hrdt.getGeneratedBy().equals("")) {
						generatedBy			=	hrdt.getGeneratedBy();
					}
					if(hrdt.getGeneratedDate() != null && !hrdt.getGeneratedDate().equals("")) {
						generatedDate			=	sdf1.format(hrdt.getGeneratedDate());
					}
					if(hrdt.getGeneratedTime() != null && !hrdt.getGeneratedTime().equals("")) {
						generatedTime			=	sdf2.format(hrdt.getGeneratedTime());
					}
				}%>
				window.print();
			}
			
			
		</script>
		<style>
		body{
			width:100%;
		}
		form{
			width:95%;
			margin:0 auto;
		}
		</style>
	</head>
	
	<body >
		
		<form name="saveForm" id="saveForm" action="saveHMRAction.do" method="post">
				
				
				<!-- header logo and banner start here -->
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%" style="display;">
									<tr>
										<td width="100%"><div align="left">
						        <img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></div></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
				<!-- header logo and banner end here -->
				<br>
				<h2 align="center"><u>HIV MOPNG MINISTRY REPORT</u> <h2>
				
				<table  border="1" cellpadding="0" cellspacing="0" align="center" width="100%" >
					<tr align="center" >
						<td>Name of PSU : </td>
						<td>Mangalore Refinery & Petrochemical Limited,<br>Mangalore</td>
					</tr>
					<tr align="center">
						<td>Reporting Year : </td>
						<td><%=reportingYear%></td>
					</tr>
				</table>
				<h3 align="left" ><u>INFORMATION ON THE NUMBER OF BENEFICIARIES:</u></h3>
				<table  border="1" cellpadding="0" cellspacing="0"  align="center" width="100%" >
					<tr align="center">
						<td><b>Particulars</b></td>
						<td><b>Reporting Quarter</b></td>
						<td><b>Cumulative Number</b></td>
					</tr>
					<tr style="padding-top:10px" align="center">
						<td align="center">Number of person tested for</td>
						<td><%=rq1%></td>
						<td><%=cn1%></td>
					</tr>
				
					<tr align="center"> 
						<td align="center" style="padding-top:10px">Number of person diagnosed with HIV</td>
						<td><%=rq2%></td>
						<td><%=cn2%></td>
					</tr>
					<tr align="center">
						<td style="padding-bottom:10px">Number of person recieving ART</td>
						<td><%=rq3%></td>
						<td><%=cn3%></td>
					</tr>
					<tr align="center">
						<td style="padding-bottom:10px">Number of patients offered HIV <br>viral load test among</td>
						<td><%=rq4%></td>
						<td><%=cn4%></td>
					</tr>
					<tr align="center">
						<td>Number of patients virally <br>suppressed (<1000 copies/ml) among</td>
						<td><%=rq5%></td>
						<td><%=cn5%></td>
					</tr>
				</table>
				<table>
					<tr width="70%" >
						<td style="padding-top:20px; colspan="3">&#187; Include unique individuals and does not include visits made by patient for ARV refill in the quarter</td>
					</tr>
					<tr>
						<td style="padding-top:20px; colspan="3">&#187; Virological suppression indicated a viral load of less than 1000 copies / ml after at least six months on ART</td>
					</tr>
					<tr>
						<td style="padding-top:20px; colspan="3">&#187; Cumulative number is to be filled only for PLHIV on ART</td>
					</tr>
					<tr>
						<td><br> <br>Lab Technician</td>
					</tr>		 
				</table>				
		</form>
				
	</div>
	</div>
	</body>
</html>