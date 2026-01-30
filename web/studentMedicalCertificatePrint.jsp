<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.MedicalCertificateTbl"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>

<%
			Utility util = Utility.getInstance();
%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MedicalCertificateTbl" scope="page" />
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
				String sno		=	request.getParameter("mcId");
				String stdName="";
				String rel="";
				String relName="";
				String dob="";
				String idMark="";
				String reMark1="";
				String reMark2="";
				String reMark3="";
				String reMark4="";
				String bloodGroup="";
				MedicalCertificateTbl mcdbl=null;
				mcdbl=(MedicalCertificateTbl)util.getObject("MedicalCertificateTbl","mcId",sno,0,0);
				if(mcdbl!=null){
					if(mcdbl.getStdName() != null && !mcdbl.getStdName().equals("")) {
						stdName			=	mcdbl.getStdName();
					}
					if(mcdbl.getRel() != null && !mcdbl.getRel().equals("")) {
						rel			=	mcdbl.getRel();
					}
					if(mcdbl.getRelName() != null && !mcdbl.getRelName().equals("")) {
						relName			=	mcdbl.getRelName();
					}
					if(mcdbl.getDob() != null && !mcdbl.getDob().equals("")) {
						dob			=	sdf1.format(mcdbl.getDob());
					}
					if(mcdbl.getIdMark() != null && !mcdbl.getIdMark().equals("")) {
						idMark			=	mcdbl.getIdMark();
					}
					if(mcdbl.getReMark1() != null && !mcdbl.getReMark1().equals("")) {
						reMark1			=	mcdbl.getReMark1();
					}
					if(mcdbl.getReMark2() != null && !mcdbl.getReMark2().equals("")) {
						reMark2			=	mcdbl.getReMark2();
					}
					if(mcdbl.getReMark3() != null && !mcdbl.getReMark3().equals("")) {
						reMark3			=	mcdbl.getReMark3();
					}
					if(mcdbl.getReMark4() != null && !mcdbl.getReMark4().equals("")) {
						reMark4			=	mcdbl.getReMark4();
					}
					if(mcdbl.getBloodGroup() != null && !mcdbl.getBloodGroup().equals("")) {
						bloodGroup			=	mcdbl.getBloodGroup();
					}
				}%>
	window.print();
		}
	</script>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					 
				</div>
		<form name="saveForm" id="saveForm" action="studentMedicalCertificateAction.do" method="post" style="margin:10px">
				
				
				<!-- header logo and banner start here -->
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%" style="display">
									<tr>
										<td width="100%"><div align="left" id="innerOpdDiv">
										<img  align="left" src="images/Print_logos/logoAndAddress.png" style="margin:5px  5px 0; width:100%;"></div></td>
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
				<!-- header logo and banner end here -->
				<h3 align="center"><u>STUDENT MEDICAL CERTIFICATE</u></h3> 
				<table width="100%" border="0" cellspacing="1">
				<tr>
				<td width="45%">Name of the Student</td>
				<td width="5%">:</td>
				<td width="50%"><%=stdName%></td>
				</tr>
				<tr>
				<td width="45%"><%=rel%> Of</td>
				<td width="5%">:</td>
				<td width="50%"><%=relName%></td>
				</tr>
				<tr>
				<td width="45%">Date Of Birth</td>
				<td width="5%">:</td>
				<td width="50%"><%=dob%></td>
				</tr>
				<tr>
				<td width="45%">Identification Mark</td>
				<td width="5%">:</td>
				<td width="50%"><%=idMark%></td>
				</tr>
				</table>
				<br>
				<table width="100%" colspan="2">
				<tr><td><h4><u>DECLARATION TO FITNESS</u></h4></td></tr>
				</table>
				<table width="83%" >
				<tr>
				<td><h4>Observation</h4></td>
				<td><h4>Remarks</h4></td>
				</tr>
				</table>
				<table border="0px"width="100%" >
				<tr>
				<td width="45%">Able to distinguish with each eye at a <br>distance of 25 meters in good day light<br>(with glasses if worn)</td>
				<td width="5%">:</td>
				<td width="50%"><%=reMark1%></td>
				</tr>
				<tr>
				<td width="45%">Readily distinguishes the pigmentary <br>colours red and green</td>
				<td width="5%">:</td>
				<td width="50%"><%=reMark2%></td>
				</tr>
				<tr>
				<td width="45%">Hearing ability</td>
				<td width="5%">:</td>
				<td width="50%"><%=reMark3%></td>
				</tr>
				<tr>
				<td width="45%">Any other disease or disability</td>
				<td width="5%">:</td>
				<td width="50%"><%=reMark4%></td>
				</tr>
				<tr>
				<td width="45%">Blood Group</td>
				<td width="5%">:</td>
				<td width="50%"><%=bloodGroup%></td>
				</tr>
				</table>
									
		</form>
				
	</div>
	</div>
	</body>
</html>