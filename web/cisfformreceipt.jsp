<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.CisfFormDetailsTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.EmpDetailsTbl" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%
			Utility util = Utility.getInstance();
%>
<script type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<jsp:useBean id="form" class="com.cgsl.neura.bean.CisfFormDetailsTbl" scope="page" />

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
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");	
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				int selectedLoc=0;
			
				
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }
				byte[] Signature=null;
			EmpDetailsTbl empObj =null;
				String sno		=	request.getParameter("cvdformId");
				String name="";
				String gender="";
				String age="";
				String empType="";
				String idno="";
				String mobile="";
				String cvdtestdateon="";
				String cvdteststatus="";
				String vaccineDetails="";
				String quarfrom="";
				String quarto="";
				String testpositiveon="";
				String testpositive="";
				String reteston="";
				String retest="";
				String quarperiod="";
				String leaveFrom="";
				String leaveTo="";
				String temp="";
				String spo2="";
				String pr="";
				String asympto="";
				String fitduty="";
				String generatedBy="";
				String generatedDate="";
				String generatedTime="";
				String empId="";
				String empName ="";
				String empRegNum="";
				CisfFormDetailsTbl cfdt	=null;
				String traHistory="";
				cfdt=	(CisfFormDetailsTbl)util.getObject("CisfFormDetailsTbl","cvdFormId",sno,0,0);
				
				
				if(cfdt!=null){
					
					if(cfdt.getName() != null && !cfdt.getName().equals("")) {
						name			=	cfdt.getName();
					}
					
					if(cfdt.getGender() != null && !cfdt.getGender().equals("")) {
						gender			=	cfdt.getGender().substring(0,1).toUpperCase()+cfdt.getGender().substring(1);
					}
					if(cfdt.getAge() != null && !cfdt.getAge().equals("")) {
						age			=	cfdt.getAge();
					}
					if(cfdt.getEmpType() != null && !cfdt.getEmpType().equals("")) {
						empType			=	cfdt.getEmpType();
					}
					if(cfdt.getIdNo() != null && !cfdt.getIdNo().equals("")) {
						idno			=	cfdt.getIdNo();
					}
					if(cfdt.getMobile() != null && !cfdt.getMobile().equals("")) {
						mobile			=	cfdt.getMobile();
					}
					if(cfdt.getCvdTestDateOn() != null && !cfdt.getCvdTestDateOn().equals("")) {
						cvdtestdateon			=	sdf1.format(cfdt.getCvdTestDateOn());
					}
						
					if(cfdt.getCvdTestStatus() != null && !cfdt.getCvdTestStatus().equals("")) {
						cvdteststatus			=	cfdt.getCvdTestStatus().substring(0,1).toUpperCase()+cfdt.getCvdTestStatus().substring(1);
						//System.out.println(cvdteststatus);
						if(cvdteststatus.equals("Negative")){%>
							//alert("Negative");
						<%}else{%>
							//alert("Positive");
							document.getElementById('quarfrom').style.display='table-row';
							document.getElementById('testpositiveon').style.display='table-row';
						<%}
					}
					if(cfdt.getVaccineDetails() != null && !cfdt.getVaccineDetails().equals("")) {
						vaccineDetails			=	cfdt.getVaccineDetails();
					}
					if(cfdt.getQuarFrom() != null && !cfdt.getQuarFrom().equals("")) {
						quarfrom			=	sdf1.format(cfdt.getQuarFrom());
					}
					if(cfdt.getQuarTo() != null && !cfdt.getQuarTo().equals("")) {
						quarto			=	sdf1.format(cfdt.getQuarTo());
					}
					if(cfdt.getTestPositiveOn() != null && !cfdt.getTestPositiveOn().equals("")) {
						testpositiveon			=	sdf1.format(cfdt.getTestPositiveOn());
					}
					if(cfdt.getTestStatus() != null && !cfdt.getTestStatus().equals("")) {
						testpositive			=	cfdt.getTestStatus().substring(0,1).toUpperCase()+cfdt.getTestStatus().substring(1);
						if(testpositive.equals("Negative")){%>
							//alert("Negative");
						<%}else{%>
							//alert("Positive");
							document.getElementById('quarfrom').style.display='table-row';
							document.getElementById('testpositiveon').style.display='table-row';
							document.getElementById('reteston').style.display='table-row';
							
						<%}
					}
					if(cfdt.getRetestOn() != null && !cfdt.getRetestOn().equals("")) {
						reteston			=	sdf1.format(cfdt.getRetestOn());
					}
					if(cfdt.getReTest() != null && !cfdt.getReTest().equals("")) {
						retest			=	cfdt.getReTest().substring(0,1).toUpperCase()+cfdt.getReTest().substring(1);
						if(retest.equals("Negative")){%>
							//alert("Negative");
						<%}else{%>
							//alert("Positive");
							document.getElementById('quarfrom').style.display='table-row';
							document.getElementById('testpositiveon').style.display='table-row';
							document.getElementById('reteston').style.display='table-row';
							document.getElementById('quarperiod').style.display='table-row';
							
						<%}
					}
					if(cfdt.getQuarPeriod() != null && !cfdt.getQuarPeriod().equals("")) {
						quarperiod			=	sdf1.format(cfdt.getQuarPeriod());
					}
					if(cfdt.getLeaveFrom() != null && !cfdt.getLeaveFrom().equals("")) {
						leaveFrom			=	sdf1.format(cfdt.getLeaveFrom());
					}
					if(cfdt.getLeaveTo() != null && !cfdt.getLeaveTo().equals("")) {
						leaveTo			=	sdf1.format(cfdt.getLeaveTo());
					}
					if(cfdt.getTemp() != null && !cfdt.getTemp().equals("")) {
						temp			=	cfdt.getTemp();
					}
					if(cfdt.getSpo2() != null && !cfdt.getSpo2().equals("")) {
						spo2			=	cfdt.getSpo2();
					}
					if(cfdt.getPr() != null && !cfdt.getPr().equals("")) {
						pr			=	cfdt.getPr();
					}
					if(cfdt.getAsympto() != null && !cfdt.getAsympto().equals("")) {
						asympto			=	cfdt.getAsympto();
					}
					if(cfdt.getTravelHistory() != null && !cfdt.getTravelHistory().equals("")) {
						traHistory			=	cfdt.getTravelHistory().replaceAll("\\r\\n|\\r|\\n", " ");
					}
					if(cfdt.getFitDuty() != null && !cfdt.getFitDuty().equals("")) {
						fitduty			=	cfdt.getFitDuty();
					}
					if(cfdt.getGeneratedBy() != null && !cfdt.getGeneratedBy().equals("")) {
						generatedBy			=	cfdt.getGeneratedBy();
					}
					if(cfdt.getGeneratedDate() != null && !cfdt.getGeneratedDate().equals("")) {
						generatedDate			=	sdf1.format(cfdt.getGeneratedDate());
					}
					if(cfdt.getGeneratedTime() != null && !cfdt.getGeneratedTime().equals("")) {
						generatedTime			=	sdf2.format(cfdt.getGeneratedTime());
					}
					if(cfdt.getEmployeeId() != null && !cfdt.getEmployeeId().equals("")) {
						empId			=	cfdt.getEmployeeId();
						System.out.println(empId+"@@@@@@@@@@");
						empObj=(EmpDetailsTbl) util.getObject("EmpDetailsTbl","employeeId",empId,0,0l);
						empName="Dr "+empObj.getFirstName()+" "+empObj.getLastName();
						//empRegNum=empObj.getEmpRegNum().toString();
						if(empObj.getEmpRegNum()== "" ){
							empRegNum="";
						}else{
							empRegNum=empObj.getEmpRegNum().toString();
						}
						if(empObj!=null && empObj.getDigitalSignature()!=null){
						Signature=Base64.encodeBase64(empObj.getDigitalSignature());%>
						//alert('<%=Signature%>');
						document.getElementById('imagePath').style.display='block';
						createThumbNailForPhoto('<%=new String(Signature)%>')
						<%}%>
					<%}%>
				<%}%>
				window.print();
			}
			
			
		</script>
		<style>
		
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
		
		<form name="saveForm" id="saveForm" action="saveCisfFormAction.do" method="post">
				
				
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
				
				<h2 align="center"><u>Covid Screening Form </u> <h2>
				
				<table width="90%" border="0" cellspacing="2" >
					<tr>
					<% 	Date d= new Date();
								String currDate=sdf.format(d);%>
					<td><b>Date</b></td>
					<td>:</td>
					<td><%=currDate%> </td>
					</tr>
					<tr width="100%">
						<td width="25%" ><b>Patient Name</b></td>
						<td width="5%">:</td>
						<td width="25%"><%=name%> </td>
						</tr>
						<tr>
						<td width="25%"><b>Age </b></td>
						<td width="5%">:</td>
						<td width="15%"><%=age%></td>
					</tr>
					
					<tr width="100%">
						<td width="25%"><b>Gender</b></td>
						<td width="5%">:</td>
						<td width="25%"><%=gender%></td>
						</tr>
						<tr>
						<td width="25%"><b>(<%=empType%>)Id-No</b></td>
						<td width="5%">:</td>
						<td width="15%"><%=idno%></td>
					
					</tr>
					
					
					<tr width="100%">
						<td width="25%"><b>Mobile no</b></td>
						<td width="15%">:</td>
						<td width="25%"><%=mobile%></td>
					</tr>
				
					<tr width="100%"> 
						<td width="25%"><b>Covid Test Done On</b></td>
						<td width="5%">:</td>
						<td width="25%"> <%=cvdtestdateon%></td>
						<td width="25%"><b>Reported</b></td>
						<td width="5%">:</td>
						<td width="15%"><%=cvdteststatus%></td>
					</tr>
					<tr width="100%">
						<td width="25%"><b>Vaccination Details</b></td>
						<td width="5%">:</td>
						<td width="25%"><%=vaccineDetails%></td>
					</tr>
					<tr style="display:none" id="quarfrom" width="100%">
						<td width="25%"><b>Quarantined from</b></td>
						<td width="5%">:</td>
						<td width="25%"> <%=quarfrom%></td>
						<td width="25%"><b>To</b></td>
						<td width="5%">:</td>
						<td width="15%"><%=quarto%></td>
					</tr>
					
					<tr style="display:none" id="testpositiveon" width="100%">
						<td width="25%"><b>Tested positive on</b></td>
						<td width="5%">:</td>
						<td width="25%"><%=testpositiveon%></td>
						<td width="25%"><b>Reported</b></td>
						<td width="5%">:</td>
						<td width="15%"><%=testpositive%></td>
					</tr>
					
					<tr style="display:none" id="reteston" width="100%">
						<td width="25%"><b>Re-tested on</b></td>
						<td width="5%">:</td>
						<td width="25%"><%=reteston%></td>
						<td width="25%"><b>Reported</b></td>
						<td width="5%">:</td>
						<td width="15%"><%=retest%></td>
					</tr>
					
					<tr style="display:none" id="quarperiod" width="100%">
						<td width="25%"><b>If Re-tested Positive,<br>Quarantine period has<br> been extended till</b></td>
						<td width="15%">:</td>
						<td width="25%"><%=quarperiod%></td>
					</tr>
					
					<tr width="100%">
						<td width="25%"><b>Leave From</b></td>
						<td width="5%">:</td>
						<td width="25%"><%=leaveFrom%></td>
						<td width="25%"><b>Leave To</b></td>
						<td width="5%">:</td>
						<td width="15%"><%=leaveTo%></td>
					</tr>
					
					<tr width="100%">
						<td width="25%"><b>Temp</b></td>
						<td width="5%">:</td>
						<td width="25%"><%=temp%><sup>  o</sup>f</td>
						<td width="25%"><b>SPO2</b></td>
						<td width="5%">:</td>
						<td width="15%"><%=spo2%> %</td>
					</tr>
					
				
					
					<tr width="100%">
						<td width="25%"><b>PR</b></td>
						<td width="5%">:</td>
						<td width="25%"><%=pr%> /min</td>
					</tr>
						<tr>
						<td width="25%"><b>Asymptomatic </b></td>
						<td width="5%">:</td>
						<td><%=asympto%></td>
					</tr>
					<tr>
							<td><b>Travel History</b></td>
							<td>:</td>
							<td><%=traHistory%></td>
						</tr>
				
					
					<tr width="100%">
						<td width="25%"><b>Fit to resume duty on </b></td>
						<td width="15%">:</td>
						<td width="25%"><%=fitduty%></td>
					</tr>
					
					
				</table>
				<table width="98%">
					<tr>
						<td align="right">
						<%if(cfdt!=null && cfdt.getEmployeeId()!=null && !cfdt.getEmployeeId().equals("") && !cfdt.getEmployeeId().equals("0")){%>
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