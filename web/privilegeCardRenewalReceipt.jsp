<%@ page language="java" %>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import	=	"java.util.Date" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import	=	"com.cgsl.neura.bean.PatientPrivilegeCardRenewalTbl" %>
<%@page import="com.cgsl.neura.administration.PatientRegistrationDAO"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.clinical.EpisodeDAO" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>

	

<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<link href="css/mainstyle.css " type="text/css" rel="stylesheet">
<link href="css/style.css " type="text/css" rel="stylesheet">
<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
<title>..:: Neura - Privilege Card Receipt ::..</title>
<style>
			.duplicate{
				background-image:url('images/duplicate_watermark.jpg');
				background-size: 750px 650px;
				background-repeat: no-repeat;
			}
			 @page  
			{ 
			size: auto;   /* auto is the initial value */ 

			/* this affects the margin in the printer settings */ 
			margin: 10mm 10mm 25mm 10mm;  
			} 
			tr.spaceUnder > td
			{
			  padding-bottom: 1em;
			}
		</style>
		

<script>
 window.onload = function() {
	<% PatientPrivilegeCardRenewalTbl bean=null;
	 PatientDetailsTbl patable=null;
	 patable=new PatientDetailsTbl();
				SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm");
				String currentTime		=	util.getCurrentDate();
				Date   date				=	new Date();
				String cuddDate         =	sdf2.format(date);
				String genBy			=	"";
				String generatedDate	=	null;
				String fullName		    =	"";
				String paymentDate		=	"";
				String gender			=	"";
				String age				=	"";
				String payDate			=	"";
				String des				=	"";
				String num				=	"";
				String mobile			=	"";
				double amt				=	0;
				String firstName		=	"";
				String middleName		=	"";
				String lastName			=	"";
				
				
		
	 
	if(request.getParameter("patientId")!=null && !request.getParameter("patientId").equals("")){
					String patientId		=	request.getParameter("patientId");
					System.out.println(patientId+"before");
					bean	=	(PatientPrivilegeCardRenewalTbl)util.getObject("PatientPrivilegeCardRenewalTbl", "patientDetailsTbl.patientId", patientId, 0, 0);
					System.out.println(bean+"after");
				}
	if(bean != null) {
						if(bean.getGeneratedBy()!=null){
						genBy			=	bean.getGeneratedBy();
					}
					if(bean.getGeneratedDate()!=null){
						generatedDate	=	sdf1.format(bean.getGeneratedDate());
					}
					
						if(bean.getPatientDetailsTbl().getFirstName()!=null){
						firstName=bean.getPatientDetailsTbl().getFirstName();
						}
						else{
							firstName="";
						}
						if(bean.getPatientDetailsTbl().getMiddleName()!=null){
						middleName=bean.getPatientDetailsTbl().getFirstName();
						}
						else{
							middleName="";
						}
						if(bean.getPatientDetailsTbl().getLastName()!=null){
						lastName=bean.getPatientDetailsTbl().getLastName();
						}
						else{
							lastName="";
						}
						fullName		=firstName+middleName+lastName;
					
					if(bean.getGeneratedTime() != null) {
						paymentDate		=	sdf2.format(bean.getGeneratedTime());
						payDate			=	sdf1.format(bean.getGeneratedDate());
					}
					if(bean.getPatientDetailsTbl().getMasterTitleTbl() != null) {
						des				=	bean.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}
					if(bean.getPatientDetailsTbl().getMasterGenderTbl()!= null) {
						gender			=	bean.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();
					}
					if(bean.getPatientDetailsTbl().getDob()!=null){
						age				=	util.convertDatetoAge(sdf.format(bean.getPatientDetailsTbl().getDob()));
					}
					if(bean.getPatientDetailsTbl().getPatientId()!= null) {
						num				=	bean.getPatientDetailsTbl().getPatientId();
					}
					if(bean.getPatientDetailsTbl().getMobile()!=null){
						mobile			=	bean.getPatientDetailsTbl().getMobile();
					}
					if(bean.getRenewalCharge() != null) {
						amt				=	Math.round(bean.getRenewalCharge());
					}
					
				}
				String username 		= 	""; 
				HttpSession userSession	=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				//username	=	userSession.getAttribute("LoginUser")+"";
				username	=	util.getDoctorFullName(user.getEmpDetailsTbl());
				if(bean.getGeneratedBy()!=null){
					genBy			=	bean.getGeneratedBy();
					String [] genBy2=genBy.split("-");
					genBy			=genBy2[1];
					
	}%>
	window.print();
 }
 
	
</script>
</head>
<body>
<div id="content">            
			<div id="wrapper1">
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<thead  align="left" style="display: table-header-group">
					<tr>
						<th width="100%" colspan="3">
					<table id="receiptWithlogoTbl"width="100%">
									<tr>
										<td width="28%"><div align="left" id="innerOpdDiv">
										<img src="images/CHARNOCKLOGO1.jpg" height="auto" width="120px" align="left"  style="margin: 5px;"/></div></td>
										<td colspan="19"><div align="left" style="font-size: 20px;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<%=util.getHospitalFullName()%></div></td>
									</tr>
									<tr>
										<td colspan="20"><div align="center" style="font-size: 12px;"><%=util.getStreetAddress()%><br/></div></td>
									</tr>
									<tr>
										<td colspan="20"><div align="center" style="font-size: 12px;"><%=util.getMainAddress()%><br/></div></td>
									</tr>
									<tr>
										<td colspan="20"><div align="center" style="font-size: 12px;"><%=util.getPhoneNo()%><br/></div></td>
									</tr>
						</table>
						<br>
							<table width="100%" style="font-size: 12px;">
								<tr >
									<td width="15%"><b>Patient ID</b></td>
									<td width="40%">: <%=num%></td>
									
									
								</tr>
								<tr>
									<td><b>Patient Name</b></td>
									<td>: <%=fullName%></td>
									<td><b>Bill Date</b></td>
									<td>: <%=paymentDate%></td>
								</tr>
								<tr>
									<td><b>Age/Gender</b></td>
									<td>: <%=age%>/<%=gender%></td>
									<td><b>Patient Phone</b></td>
									<td>: <%=mobile%></td>
								</tr>
						   </table>
					    </th>
					</tr>
				</thead>
				<tr>
					<td colspan="4">
							<table width="100%" border="0" cellspacing="0" cellpadding="0" style="font-size: 12px;">
								<tr>
									<td width="67%" style="border-top:1px solid #000"><div></div></td>
									<td width="13%" style="border-top:1px solid #000"><div align="left"><b>Rate</b></div></td>
									<td width="12%" style="border-top:1px solid #000"><div align="center"></div>
									<td width="8%" style="border-top:1px solid #000"><div align="Right"><b>Total</b></div></td>
									
								</tr>
								<tr>
									<td><b>CARD RENEWAL FEE</b></td>
									<td align="left"><%=df.format(amt)%></td>
									<td>&nbsp;</td>
									<td align="right"><%=df.format(amt)%></td>
								</tr>
								<tr>
									<td colspan="4" style="border-top:1px solid #000">
									<table width="100%" border="0" cellpadding="0" cellspacing="0" style="font-size: 12px;">
									<tr>
												<td align="right"><b>Total Amount</b></td>
												<td>&nbsp;</td>
												<td align="right"><b><%=df.format(amt)%></b></td>
									</tr>
									</table>
									<table style="font-size: 12px;">
										<tr>
										<td colspan="4" ><font size="2mm">Received with thanks from <%=fullName%> an amount of Rupees <%=df.format(amt)%>/-</font></td>
										</tr>
									</table>
								</tr>
				</tr>
				</table>
	</table>
	<table width="100%" style="font-size: 12px;">
						<tr>
							<td align="left"><b>Printed By: </b><%=username%></td>
							<td align="right"><b>Generated By: </b><%=genBy%></td>
						</tr>
						<tr>
							<td align="left"><b>Printed Date: </b><%=cuddDate%></td>
							<td align="right"><b>Generated Date: </b><%=payDate%></td>
						</tr>
					</table>
					
			</div>
		</div>
				
</body>
</html>