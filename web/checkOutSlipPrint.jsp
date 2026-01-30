<%@page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.BookBedTbl"%>
<%@ page import= "java.util.List"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@page import="java.util.Date"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterCssdsetTbl" scope="page" />
<%Utility util = Utility.getInstance();%>

<html>
	<head>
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
			margin: 35mm 10mm 25mm 10mm;  
			} 
			tr.spaceUnder > td
			{
			  padding-bottom: 1em;
			}
		</style>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<script>
			<%
			   String disDate 	     =  null;
			   String patientId	     =  null;
			   String episodeId	     =  null;
			   String patientName	 =  null;
			   String doctorName	 =  null;
			   String department	 =  null;
			   String disType    	 =  null;
			   String wardName		 =  null;
			   String bedNo			 =  null;
			   String genBy			 =  null;
			   SimpleDateFormat  sdf2=   new SimpleDateFormat("dd/MM/yyyy HH:mm");
			   Date   date			 =	new Date();
			   String cuddDate       =	sdf2.format(date);
			   String username 		 = 	""; 
			   HttpSession userSession	=	request.getSession(false);
			   UserProfilesTbl user	 =	(UserProfilesTbl)session.getAttribute("LoginDetails");
			   username	             =	util.getDoctorFullName(user.getEmpDetailsTbl());
			   disDate		         =  request.getParameter("dischargeDate");
			   disType	   			 =  request.getParameter("dischargeType");
			   genBy	   			 =  request.getParameter("generatedBy");
			   BookBedTbl bean   = null;
			   if(request.getParameter("episodeId")!=null && !request.getParameter("episodeId").equals("")){
				   episodeId		=	request.getParameter("episodeId");
				   bean	=	(BookBedTbl)util.getObject("BookBedTbl", "episodeDetailsTbl.episodeId", episodeId, 0, 0);
			   }
			   if(bean!=null){
				   if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getPatientId()!=null){
					   patientId = bean.getPatientDetailsTbl().getPatientId();
				   }
				   if(bean.getPatientDetailsTbl()!=null){
					  patientName = util.getPatientFullName(bean.getPatientDetailsTbl());
				   }
				   if(bean.getEmpDetailsTbl()!=null){
					   doctorName =  util.getDoctorFullName(bean.getEmpDetailsTbl());
				   }
				   if(bean.getEpisodeDetailsTbl().getMasterDepartmentTbl()!=null && bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()!=null){
					   department =  bean.getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc();
				   }
				   if(bean.getMasterRateTypeTbl()!=null && bean.getMasterRateTypeTbl().getRateTypeDesc()!=null){
					   wardName =  bean.getMasterRateTypeTbl().getRateTypeDesc();
				   }
				   if(bean.getMasterBedTbl()!=null && bean.getMasterBedTbl().getBedName()!=null){
					   bedNo =  bean.getMasterBedTbl().getBedName();
				   }
			   }
			%>	
			window.onload = function() {	
				window.print();
			}
		</script>
	</head>
	<body class="">
		<div id="content">            
			<div id="wrapper1">
				<table width="100%" border="0" cellspacing="0" cellpadding="0">
					<table width="100%">
						<tr>
							<td><div align="left" id="innerOpdDiv">
							<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>							
						</tr>
								</table>
					<table width="100%">
					    <tr><td colspan="4"></td></tr>
						<tr>
							<td colspan="4" align="center" style="font-size: 20px;"><b>Checkout Slip</b></td>
						</tr>
						<tr><td colspan="4"></td></tr>
						<tr >
							<td width="15%"><b>Patient ID</b></td>
							<td width="40%">:&nbsp;<%=patientId%></td>
							<td width="15%"><b>Discharge Date</b></td>
							<td width="30%">:&nbsp;<%=disDate%> </td>
						</tr>
						<tr>
							<td><b>Episode Id</b></td>
							<td>:&nbsp;<%=episodeId%> </td>
							<td><b>Ward Name</b></td>
							<td>:&nbsp;<%=wardName %></td>
						</tr>
						<tr>
							<td></td>
							<td></td>
							<td><b>Bed No</b></td>
							<td>:&nbsp;<%=bedNo %> </td>
						</tr>
						<tr><td colspan="4"></td></tr>
					</table>
					</tr>
					<table width="100%">
						<tr>
							  <td width="35%"><b>Patient Name </b> </td>
							  <td width="35%">:&nbsp;<%=patientName%></td>
							  <td>&nbsp;</td>
							  <td>&nbsp;</td>
						</tr>
						<tr><td colspan="4"></td></tr>
						<tr><td colspan="4"></td></tr>
						<tr>
							  <td><b>Doctor Name </b> </td>
							  <td>:&nbsp;<%=doctorName%></td>
							  <td>&nbsp;</td>
							  <td>&nbsp;</td>
						 </tr>
						 <tr><td colspan="4"></td></tr>
						 <tr><td colspan="4"></td></tr>
						<tr>
						 <td><b>Department </b></td>
							  <td>:&nbsp;<%=department%></td>
							  <td>&nbsp;</td>
							  <td>&nbsp;</td>
						</tr>
						<tr><td colspan="4"></td></tr>
						<tr><td colspan="4"></td></tr>
						<tr>
						 <td><b>Discharge Status </b></td>
							  <td>:&nbsp;<%=disType%></td>
							  <td>&nbsp;</td>
							  <td>&nbsp;</td>
						</tr>
						<tr><td colspan="4"></td></tr>
						<tr><td colspan="4"></td></tr>
						<tr>
						 <td><b>No Dues :<input type="checkBox"></b></td>
							  <td>&nbsp;</td>
							  <td>&nbsp;</td>
							  <td>&nbsp;</td>
						</tr>
						<tr><td colspan="4"></td></tr>
						<tr><td colspan="4"></td></tr>
						<tr>
						  
						  <td>&nbsp;</td>
						  <td>&nbsp;</td>
						  <td>&nbsp;</td>
						  <td><b>Signature</b></td>
						</tr>
					</table>
				</table>
				<table>
				  <tr><td colspan="5"></td></tr>
				  <tr><td colspan="5"></td></tr>
				  <tr><td colspan="5"></td></tr>
				  <tr><td colspan="5"></td></tr>
						<tr >
							<td width="15%"><b>Prepared By</b></td>
							<td width="40%">:&nbsp;<%=genBy%></td>
							<td></td>
							<td width="15%"><b>Prepared On</b></td>
							<td width="30%">:&nbsp;<%=disDate%> </td>
						</tr>
						<tr>
							<td><b>Printed By</b></td>
							<td>:&nbsp;<%=username%> </td>
							<td></td>
							<td><b>Printed On</b></td>
							<td>:&nbsp;<%=cuddDate%></td>
						</tr>
				
				</table>
			</div>
		</div>
	</body>
</html>