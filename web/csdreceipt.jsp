<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.CovidScreenDetailsTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<% Utility util = Utility.getInstance();
CovidScreenDetailsTbl csdt	=null;
%>
<script type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<jsp:useBean id="form" class="com.cgsl.neura.bean.CovidScreenDetailsTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
	    <script>
		function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
		window.onload = function() {
		<%
			SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());
		    SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			Date d = new Date();
			String d1=sdf2.format(d);
			int selectedLoc=0;
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }
           byte[] Signature=null;
			EmpDetailsTbl empObj =null;
			
			
				
			
			String csid=request.getParameter("csdId");
			String screeningDate="";
			String patName="";
			String age="";
			String gender="";
			String mobileNo="";
			String aadharNo="";
			String locAddress="";
			String conName="";
			String supName="";
			String supMob="";
			String newPass="";
			String shutdown="";
			String Symptomatic="";
			String traHistory="";
			String rtPcrDet="";
			String vacciDetails="";
			String leaveType="";
			String leaveFrom="";
			String leaveTo="";
			Integer heartRate=0;
			Integer spO2=0;
			Float temp=0.0f;
			String empId="";
			String empName ="";
			String empRegNum="";
			
			
				csdt=	(CovidScreenDetailsTbl)util.getObject("CovidScreenDetailsTbl","covidDetailId",csid,0,0);
				
				if(csdt!=null){
					if(csdt.getCovidDate() != null && !csdt.getCovidDate().equals("")) {
						screeningDate			=	sdf1.format(csdt.getCovidDate());
					} 
					if(csdt.getPatName() != null && !csdt.getPatName().equals("")) {
						patName			=	csdt.getPatName();
					}
					if(csdt.getAge() != null && !csdt.getAge().equals("")) {
						age			=	csdt.getAge();
					}
					if(csdt.getGender() != null && !csdt.getGender().equals("")) {
						gender			=	csdt.getGender();
					}
					if(csdt.getMobile() != null && !csdt.getMobile().equals("")) {
						mobileNo			=	csdt.getMobile();
					}
					if(csdt.getAadharNo() != null && !csdt.getAadharNo().equals("")) {
						aadharNo			=	csdt.getAadharNo();
					}
					if(csdt.getLocalAddress() != null && !csdt.getLocalAddress().equals("")) {
						locAddress			=	csdt.getLocalAddress();
					}
					if(csdt.getContractName() != null && !csdt.getContractName().equals("")) {
						conName			=	csdt.getContractName();
					}
					if(csdt.getSuperviserName() != null && !csdt.getSuperviserName().equals("")) {
						supName			=	csdt.getSuperviserName();
					}
					if(csdt.getSupMobileNo() != null && !csdt.getSupMobileNo().equals("")) {
						supMob			=	csdt.getSupMobileNo();
					}
					if(csdt.getNewPass() != null && !csdt.getNewPass().equals("")) {
						newPass			=	csdt.getNewPass();
					}
					if(csdt.getShutdown() != null && !csdt.getShutdown().equals("")) {
						shutdown			=	csdt.getShutdown();
					}
					if(csdt.getSympamatic() != null && !csdt.getSympamatic().equals("")) {
						Symptomatic			=	csdt.getSympamatic();
					}
					if(csdt.getTravelHistory() != null && !csdt.getTravelHistory().equals("")) {
						traHistory			=	csdt.getTravelHistory();
					}
					if(csdt.getRtpcrDetails() != null && !csdt.getRtpcrDetails().equals("")) {
						rtPcrDet			=	csdt.getRtpcrDetails();
					}
					if(csdt.getVaccineDetais() != null && !csdt.getVaccineDetais().equals("")) {
						vacciDetails			=	csdt.getVaccineDetais();
					}
					if(csdt.getLeaveType() != null && !csdt.getLeaveType().equals("")) {
						leaveType			=	csdt.getLeaveType();
					}
					if(csdt.getLeaveFrom() != null && !csdt.getLeaveFrom().equals("")) {
						leaveFrom			=	sdf1.format(csdt.getLeaveFrom());
					}
					if(csdt.getLeaveTo() != null && !csdt.getLeaveTo().equals("")) {
						leaveTo			=	sdf1.format(csdt.getLeaveTo());
					}
					if(csdt.getHeartRate() != null && !csdt.getHeartRate().equals("")) {
						heartRate			=	csdt.getHeartRate();
					}
					if(csdt.getSpO2() != null && !csdt.getSpO2().equals("")) {
						spO2			=	csdt.getSpO2();
					}
					if(csdt.getTemp() != null && !csdt.getTemp().equals("")) {
						temp			=	csdt.getTemp();
					}
					if(csdt.getEmployeeId() != null && !csdt.getEmployeeId().equals("")) {
						empId			=	csdt.getEmployeeId();
						System.out.println(empId+"@@@@@@@@@@");
						empObj=(EmpDetailsTbl) util.getObject("EmpDetailsTbl","employeeId",empId,0,0l);
						empName="Dr "+empObj.getFirstName()+" "+empObj.getLastName();
						//empRegNum=empObj.getEmpRegNum().toString();
						if(empObj.getEmpRegNum()== "" ){
							empRegNum="";
						}else{
							empRegNum=empObj.getEmpRegNum().toString();
						}
						System.out.println(empObj);
						if(empObj!=null && empObj.getDigitalSignature()!=null){
						Signature=Base64.encodeBase64(empObj.getDigitalSignature());%>
						document.getElementById('imagePath').style.display='block';
						createThumbNailForPhoto('<%=new String(Signature)%>')
						<%}%>
					<%}%>
				<%}%>
		
			window.print();
					
		}	 
		</script>
		<style>
		.midTable tr td{
			padding:10px;
		}
		.midTable tr td:first-child{
			width:150px;
		}
		body{
			width:100%;
		}
		form{
			width:100%;
			margin:0 auto;
		}
		.fixed-footer{
        bottom: 0;
    } 
	.fixed-footer{
        width: 100%;
        position: fixed;        
        background: #FFFFFF;
        padding: 10px 0;
        color: #fff;
    }
		
		</style>
	</head>
	
	<body >
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					  
				
					  
				</div>
				<form name="saveForm" id="saveForm" action="saveCsdAction.do" method="post">
				
				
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
				<h3 align="center"><u>Covid Screening Details</u></h3>
			 	

					<table align="center" width="100%" border="0" cellspacing="0" cellpadding="0"  class="midTable">
						<tr>
							<td><b>Screening Date</b></td>
							<td>:</td>
							<td><%=screeningDate%></td>
							<td><b>Patient Name</b></td>
							<td>:</td>							
							<td><%=patName%></td>
						</tr>
						
						<tr>
							<td><b>Age</b></td>	
							<td>:</td>
							<td><%=age%></td>
							<td><b>Gender</b></td>
							<td>:</td>
							<td><%=gender%></td>
						</tr>
						
						<tr>
							<td><b>Mobile No</b></td>
							<td>:</td>
							<td><%=mobileNo%></td>
							<td><b>Aadhar No</b></td>
							<td>:</td>
							<td><%=aadharNo%></td>
						</tr>
						
						<tr>
							<td><b>Local Address</b></td>
							<td>:</td>
							<td><%=locAddress%></td>
						</tr>
						<tr>
							<td><b>Contract Name</b></td>
							<td>:</td>
							<td><%=conName%></td>
							<td><b>Superviser Name</b></td>
							<td>:</td>
							<td><%=supName%></td>
						</tr>
						
						<tr>
							<td><b>Superviser Mob No</b></td>
							<td>:</td>
							<td><%=supMob%></td>
							<td><b>New Pass</b></td>
							<td>:</td>
							<td><%=newPass%></td>
						</tr>
                       
                        <tr>
							<td><b>Shutdown</b></td>
							<td>:</td>
							<td><%=shutdown%></td>
							<td><b>Symptomatic</b></td>
							<td>:</td>
							<td><%=Symptomatic%></td>
						</tr>
						
						<tr>
							<td><b>Travel History</b></td>
							<td>:</td>
							<td><%=traHistory%></td>
						</tr>
						<tr>
							<td><b>RT- PCR Details</b></td>
							<td>:</td>
							<td><%=rtPcrDet%></td>
						</tr>
						<tr>
							<td><b>Vaccination Details</b></td>
							<td>:</td>
							<td><%=vacciDetails%></td>
						</tr> 
						<tr>
							<td><b>Type Of Leave</b></td>
							<td>:</td>
							<td><%=leaveType%></td>
							
						</tr>
						<tr>
							<td><b>Leave From</b></td>
							<td>:</td>
							<td><%=leaveFrom%></td>
							<td><b>Leave To</b></td>
							<td>:</td>
							<td><%=leaveTo%></td>
						</tr>
						<tr>
							<td><b>Heart Rate</b></td>
							<td>:</td>
							<td><%=heartRate%></td>
							<td><b>Spo2</b></td>
							<td>:</td>
							<td><%=spO2%></td>
						</tr>
						<tr>
							<td><b>Temp</b></td>
							<td>:</td>
							<td><%=temp%></td>
						</tr>
						
						
					</table>
				<table width="100%">
					<tr>
						<td align="right">
						<%if(csdt!=null && csdt.getEmployeeId()!=null && !csdt.getEmployeeId().equals("") && !csdt.getEmployeeId().equals("0")){%>
						<div style="max-width: 140px;">
							<div style="display:none;     text-align: center;" id="imagePath"  ><img id="photoCard" width="70" height="60"></div>
							<br>
							<!--Authorized Signature-->
							<%=empName%> <br>
							Reg.No:<%=empRegNum%>
							<br>
						</div>
						<%}else{%>
						
						<%}%>
						</td>
					</tr>
										
			    </table>
				</form>
				
			</div>
		</div>
	</body>
</html>