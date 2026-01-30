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
<%@ page import="com.cgsl.neura.bean.SickLeaveCertificateItemTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%
			Utility util = Utility.getInstance();
%>

<jsp:useBean id="form" class="com.cgsl.neura.bean.SickLeaveCertificateItemTbl" scope="page" />
<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
	        <script>
		window.onload = function() {


  //alert(<%=request.getParameter("slcItemId")%>);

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
				String sno2		=  request.getParameter("slcItemId");
				String date1 ="";
				String patName="";
				String disease="";
				String sickLeaveFrom="";
				String sickLeaveTo="";
				String resumeFrom="";
				String age="";
				String patId="";
				Integer restFor=0;
				String doctorName="";
				String designation="";
				String generatedBy="";
				String generatedDate="";
				String generatedTime="";
                 String sickLeaveFrom1[]=null;
				String remarks="";
                  int days=0;
				SickLeaveCertificateItemTbl slct =null;
				slct= (SickLeaveCertificateItemTbl)util.getObject("SickLeaveCertificateItemTbl","slcItemId",sno2,0,0);
				if(slct!=null){
				
				if(slct.getDate() != null && !slct.getDate().equals("")) {
						date1			=	sdf1.format(slct.getDate());
					}
				if(slct.getSickLeaveCertificateTbl().getPatName() != null && !slct.getSickLeaveCertificateTbl().getPatName().equals("")) {
						patName			=	slct.getSickLeaveCertificateTbl().getPatName();
					}
					if(slct.getSickLeaveCertificateTbl().getEmployeeId() != null && !slct.getSickLeaveCertificateTbl().getEmployeeId().equals("")) {
						patId			=	slct.getSickLeaveCertificateTbl().getEmployeeId();
					}
					if(slct.getRemarks() != null && !slct.getRemarks().equals("")) {
						remarks			=	slct.getRemarks();
					}
				if(slct.getDisease() != null && !slct.getDisease().equals("")) {
						disease			=	slct.getDisease();
					}
				if(slct.getSickLeaveFrom() != null && !slct.getSickLeaveFrom().equals("")) {
						sickLeaveFrom			=	sdf1.format(slct.getSickLeaveFrom());
					}
				if(slct.getSickLeaveTo() != null && !slct.getSickLeaveTo().equals("")) {
						sickLeaveTo			=	sdf1.format(slct.getSickLeaveTo());
					}
				if(slct.getResumeFrom() != null && !slct.getResumeFrom().equals("")) {
						resumeFrom			=	sdf1.format(slct.getResumeFrom());
					}
					if(slct.getSickLeaveCertificateTbl().getAge() != null && !slct.getSickLeaveCertificateTbl().getAge().equals("")) {
						age			=	slct.getSickLeaveCertificateTbl().getAge();
					}
					if(slct.getRestFor() != null && !slct.getRestFor().equals("")) {
					//	restFor			=	slct.getRestFor();
					}
					if(slct.getDoctorName() != null && !slct.getDoctorName().equals("")) {
						doctorName			=	slct.getDoctorName();
					}
					if(slct.getDesignation() != null && !slct.getDesignation().equals("")) {
						designation			=	slct.getDesignation();
					}

					//SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
           Date start = sdf1.parse(sdf1.format(slct.getSickLeaveFrom()));
           Date end = sdf1.parse(sdf1.format(slct.getSickLeaveTo()));
           long diff = end.getTime() - start.getTime();
            days = (int) (diff / (1000 * 60 * 60 * 24));

				} %>

				//window.print();

		}

				</script>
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
										<td><div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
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
				<tr><td><h4 align = 'center'  style="padding-top:30px;" ><u>SICKNESS CERTIFICATE</u></h4></td></tr>
				</table>
				<table width="100%">
					
					</table>
					<table width="100%" id="t2" >
					     <tr>
						 <td align ="left" ><b>Patient Id : </b><%=patId%></td>
						 <td align ="right" ><b>Date:- </b><%=date1%></td>
						 </tr>
					
					
						<tr align="right" class="inputFeild">
							
							<td colspan="2"  style="padding-top:25px;text-align: justify;text-indent: 50px;line-height: 2.0;" align="left" align="left">This is certified that Mr./Mrs./Ms./Master <b><%=patName%></b> Age/Sex <b><%=age%></b>  is / was suffering from <b><%=disease%></b>. He/she is /was unable to attend Duty from <b><%=sickLeaveFrom%></b>
							to <b><%=sickLeaveTo%></b>. He/She is advised (complete) rest for <b><%=days+1%> Days</b>. 
							</tr>
							
							<tr>
							<tr><td align ="left" ><b>Remarks :</b>  <%=remarks%></td>
							<tr><td align = "left" style="padding-top:30px;"><b>YOUR'S SINCERELY</b></td></tr>
							<tr><td align = "left" style="padding-top:20px;"><b>Name Dr.:-</b><%=doctorName%></td></tr>
							<tr><td align = "left" ><b>Designation :-</b><%=designation%></td></tr>
							<tr><td></td><% if(selectedLoc==1005451){%>
										<td align = "right" style="padding-top:20px;"><b>util.getHospitalFullName()</b></td>
										<% }else if(selectedLoc==1005454 || selectedLoc==1545005){%>
										<tr align="left" class="inputFeild"><td></td><td align = "right" style="padding-top:20px;"><b>util.getHospitalFullName()</b></td>
</tr>
										<%}%></tr>
							
							</tr>
						
						
					</table>
								</tbody>
							</table>
									
						</div>
						
					</div>						

					
				</form>
			</div>
		</div>
					
	</body>