<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="com.cgsl.neura.bean.cisfRefLetterEmpTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%
			Utility util = Utility.getInstance();
%>

<jsp:useBean id="form" class="com.cgsl.neura.bean.cisfRefLetterEmpTbl" scope="page" />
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
				String sno		=	request.getParameter("slcId");
				String referDate ="";
				String hospital="";
				String department="";
				String patName="";
				String employeeId="";
				String referLetter="";
				String details1="";
				String details2="";
				String depndEmployeeId="";
				String generatedBy="";
				String generatedDate="";
				String generatedTime="";
				cisfRefLetterEmpTbl slct =null;
				slct= (cisfRefLetterEmpTbl)util.getObject("cisfRefLetterEmpTbl","empReferId",sno,0,0);
				System.out.println("===checking===="+slct);
				if(slct!=null){
				
				if(slct.getReferDate() != null && !slct.getReferDate().equals("")) {
						referDate			=	sdf1.format(slct.getReferDate());
					}
				if(slct.getHospital() != null && !slct.getHospital().equals("")) {
						hospital			=	slct.getHospital();
					}
				if(slct.getDepartment() != null && !slct.getDepartment().equals("")) {
						department			=	slct.getDepartment();
					}
				if(slct.getPatName() != null && !slct.getPatName().equals("")) {
						patName			=	slct.getPatName();
					}
					if(slct.getEmployeeId() != null && !slct.getEmployeeId().equals("")) {
						employeeId			=	slct.getEmployeeId();
						String depType="";
						if(slct.getTitle() != null && !slct.getTitle().equals("")){
							depType=slct.getTitle();
						}
						if(depType!=null && !depType.equals("") && depType.equals("Dep")){%>
							document.getElementById('DRelated').style.display='inline-block';
							document.getElementById('DRelated1').style.display='inline-block';
						<%}else{%>
							document.getElementById('DRelated').style.display='none';
							document.getElementById('DRelated1').style.display='none';
					<%	}
					}
					if(slct.getReferLetter() != null && !slct.getReferLetter().equals("")) {
						referLetter			=	slct.getReferLetter();
					}
					if(slct.getDetails1() != null && !slct.getDetails1().equals("")) {
						details1			=	slct.getDetails1();
					}
					if(slct.getDetails2() != null && !slct.getDetails2().equals("")) {
						details2			=	slct.getDetails2();
					}
					if(slct.getDepndEmployeeId() != null && !slct.getDepndEmployeeId().equals("")) {
						depndEmployeeId			=	slct.getDepndEmployeeId();
					}
				} %>
				window.print();
		}
				</script>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
				
				</div>
				<form id="lettersForm" name="lettersForm" action="sickLeaveCertificateAction.do" method="post">
					<div id="container">
						<div>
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
				<!--1 div -->
				<div id="normalRelated">
							<table >
								<tbody>
									
									<table  width="100%" class="headerImg">
				<tr>
				
				</tr>
				<tr><td><h4 align = 'center'><u>REFERRAL LETTER FOR TREATMENT <span id="DRelated" style="display:none; text-decoration: underline;">&nbsp; DEPENDENT</span></u></h4></td></tr>
				</table>
				<table width="100%">
					<tr>
				
					<td align = 'right'>Date <%=referDate%></td>
					</tr>
					</table>
					<table width="100%" id="t2" >
						<tr>
						<td align = 'left'>To:</td>
						<td></td>
						<td></td>
						</tr>
						<tr class="inputFeild">
						<td style="width:110px;padding-left:20px;">Hospital</td>
						<td style="width:30px">:</td>
						<td> <%=hospital%> </td>
						</tr>
						<tr class="inputFeild">
						<td style="padding-left:20px;">Department</td>
						<td>:</td>
						<td> <%=department%> </td>
						</tr>
						</table>
						<table width="100%" id="t2" >
						<tr align="right" class="inputFeild">
							
							<td colspan="2"  style="padding-top:15px;line-height: 1.6;" align="left">
							Sir / Madam,<br>
							This is to certify that Mr/Mrs/Miss : <%=patName%> <span id="DRelated1" style="display:none">Dependent of Employee <%=depndEmployeeId%></span>
							<br>Patient Id : <%=employeeId%> is referred to your Hospital for the treatment of 
							<br> <%=referLetter%>
							<br>It is requested that necessary treatment may please be given to him/her.
							
							<br>Details / Justification for referring to other hospital:
							<br>1. <%=details1%>
							<br>2. <%=details2%>
							<br><b>Note*: Referral will be given only when the ailment cannot be treated/investigated at CGSL Hospital.</b>
							<br><br>Thanking You,
							<br>Yours Sincerely,

							</td>
							
							</tr>
							<tr><td align ="left" style="padding-top:70px;">CMO/MO :</td></tr>
						<tr><td align ="left" style="padding-top:20px;">Office Seal :</td></tr>
						
					</table>
								</tbody>
							</table>
							</div>
							<!--1 div end -->
<!--2 div start-->

<!--2 div end -->

							
						</div>
						
					</div>						

					
				</form>
			</div>
		</div>
			
	</body>