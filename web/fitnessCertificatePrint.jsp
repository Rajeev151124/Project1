<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="com.cgsl.neura.bean.SickLeaveCertificateTbl"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="com.cgsl.neura.bean.FitnessCertificateTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%
			Utility util = Utility.getInstance();
%>

<jsp:useBean id="form" class="com.cgsl.neura.bean.FitnessCertificateTbl" scope="page" />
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
				String sno		=	request.getParameter("fitnessId");
				Integer fitnessId1 =0;
				String patName="";
				String fatherName="";
				String date1 ="";
				String age="";
				String fromleave="";
				String toleave="";
				String remarks="";
				String purposeOf="";
				String medOfficer="";
				String regNo="";
				String designation="";
				String generatedBy="";
				String approvedBy="";
				String appDesignation="";
				String sickId="";String patId="";
				Integer restFor=0;
				String generatedDate="";
				String generatedTime="";
               int days=0;
				String resumefrom="";
				FitnessCertificateTbl fct =null;
				fct= (FitnessCertificateTbl)util.getObject("FitnessCertificateTbl","fitnessId",sno,0,0);
				if(fct!=null){
				
					if(fct.getDate() != null && !fct.getDate().equals("")) {
						date1			=	sdf1.format(fct.getDate());
					}
				if(fct.getFitnessId() != null && !fct.getFitnessId().equals("")) {
						fitnessId1		=	fct.getFitnessId();
					}
				if(fct.getPatName() != null && !fct.getPatName().equals("")) {
						patName			=	fct.getPatName();
					}
				if(fct.getFatherName() != null && !fct.getFatherName().equals("")) {
						fatherName			=	fct.getFatherName();
					}
				if(fct.getAge() != null && !fct.getAge().equals("")) {
						age			=	fct.getAge();
					}
				if(fct.getPurposeOf() != null && !fct.getPurposeOf().equals("")) {
						purposeOf			=	fct.getPurposeOf();
					}
				if(fct.getMedOfficer() != null && !fct.getMedOfficer().equals("")) {
						medOfficer			=	fct.getMedOfficer();
					}
				if(fct.getRegNo() != null && !fct.getRegNo().equals("")) {
						regNo			=	fct.getRegNo();
					}
					if(fct.getSicknessId() != null && !fct.getSicknessId().equals("")) {
						sickId			=	fct.getSicknessId();
					}
					if(fct.getRemarks() != null && !fct.getRemarks().equals("")) {
						remarks			=	fct.getRemarks();
					}
					if(fct.getDesignation() != null && !fct.getDesignation().equals("")) {
						designation			=	fct.getDesignation();
					}
					if(fct.getApprovedBy() != null && !fct.getApprovedBy().equals("")) {
						approvedBy			=	fct.getApprovedBy();
					}
					if(fct.getApprovedDesg() != null && !fct.getApprovedDesg().equals("")) {
						appDesignation			=	fct.getApprovedDesg();
					}
				} 
				SickLeaveCertificateTbl sct=(SickLeaveCertificateTbl)util.getObject("SickLeaveCertificateTbl", "slcId", sickId, 0, 0l);
				if(sct.getSickLeaveFrom() != null && !sct.getSickLeaveFrom().equals("")) {
						fromleave			=	sdf1.format(sct.getSickLeaveFrom());
					}
					if(sct.getSickLeaveTo() != null && !sct.getSickLeaveTo().equals("")) {
						toleave			=	sdf1.format(sct.getSickLeaveTo());
					}
					if(sct.getRestFor() != null && !sct.getRestFor().equals("")) {
						//restFor			=	sct.getRestFor();
					}
					if(sct.getResumeFrom() != null && !sct.getResumeFrom().equals("")) {
						resumefrom			=	sdf1.format(sct.getResumeFrom());
					}
					if(sct.getEmployeeId() != null && !sct.getEmployeeId().equals("")) {
						patId			=	sct.getEmployeeId();
					}
				 Date start = sdf1.parse(sdf1.format(sct.getSickLeaveFrom()));
           Date end = sdf1.parse(sdf1.format(sct.getSickLeaveTo()));
           long diff = end.getTime() - start.getTime();
            days = (int) (diff / (1000 * 60 * 60 * 24));
				
				%>
				window.print();
		}
				</script>
<style>
  @media print
      {
         @page {
           margin-top: 0;
           margin-bottom: 0;
         }
         body  {
           padding-top: 72px;
           padding-bottom: 72px ;
				
         }
      } 

</style>
	<body>
		<div id="content" style="border: 1px solid black;padding: 50px;height:800px">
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
										<td width="100%"><div align="left" id="innerOpdDiv">
										<% if(selectedLoc==1001){%>
										<img  align="left" src="images/pdf/MRPL-Header-new.jpg" style="margin:5px  5px 0; width:100%;">
										<% }else if(selectedLoc==1004 || selectedLoc==1005){%>
										<img  align="left" src="images/pdf/OHC-Header.jpg" style="margin:5px  5px 0; width:100%;">
										<%}%></div></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
							<table >
								<tbody>
									
									<table  width="100%" class="headerImg">
				<tr>
				
				</tr>
				<tr><td><h4 align = 'center'><u>Medical Fitness Certificate</u></h4></td></tr>
				</table>
				<table width="100%">
					<tr>
				
					<td align = 'right'>Date : <b><%=date1%></b></td>
					</tr>
					</table>
					<table width="100%" id="t2" >
					<tr><td align = "left"style="padding-top:10px;">Patient ID : <b><%=patId%></b></td></tr>
						<tr align="right" class="inputFeild" >
							
							<td colspan="2"  style="padding-top:15px;text-align: justify;text-indent: 50px;line-height: 2.0;" align="left">This is certified that Mr./Mrs./Ms./Master  <b><%=patName%></b> Age/sex  <b><%=age%></b>was suffering from <b><%=purposeOf%></b>.He/She was unable to attend duty from <%=fromleave%> TO <%=toleave%>.He/She is Advised (Complete) rest for <b><%=days+1%></b> days.</td>
							
							</tr>
						<td><tr></tr></td>
						<td><tr></tr></td>
<td><tr></tr></td>
<td><tr></tr></td>
<td><tr></tr></td>
					
					<tr><td style="padding-top:20px;" colspan="6" ><b>Period of rest recommended : </b><%=fromleave%> <b>To</b> <%=toleave%> </td></tr>
					<tr><td align="left" style="padding-top:10px;"><b>Total no.of days : </b><%=days+1%>  </td></tr>
					<tr><td align="left" style="padding-top:10px;"><b>Fit to resume duty on   :  </b><%=resumefrom%>  </td></tr>
					<tr><td align="left" style="padding-top:10px;"><b>Remarks : </b><%=remarks%>  </td></tr>
							
						
							
						<tr><td style="padding-top:50px;" >Signature of Medical Officer___________________</td></tr>
						<td><tr></tr></td>
						<td><tr></tr></td>
						<%if(approvedBy!=null && !approvedBy.equals("")){%>
						<tr><td align = "left"style="padding-top:10px;">Approved By  :- <b><%=approvedBy%></b></td></tr>
						<tr><td align = "left">Designation : <b><%=appDesignation%></b></td></tr> <%}%>
							<tr><td align = "left"style="padding-top:10px;">Name of Medical Officer: Dr. :- <b><%=medOfficer%></b></td></tr>
							<tr><td align = "left">Designation : <b><%=designation%></b></td></tr>
							<tr><td align = "left" width="50%">Registration No. :-<b><%=regNo%></b></td></tr>
					<td><tr></tr></td>
						<td><tr></tr></td>
						<td><tr></tr></td>
						<td><tr></tr></td>
					</table>
								</tbody>
								<td><tr></tr></td><td><tr></tr></td><td><tr></tr></td>
								<tr>
								
						<td align="left" >Note: This is a computer generated certificate.</td>
						</tr>
							</table>
									
						</div>
						
					</div>
										

					
				</form>
			</div>
		</div>
			<td ><p align="center"><B style="font-size: 10;">RASHTRIYA CHEMICALS AND FERTILIZERS LIMITED<B></p></td>
	</body>