<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.FirstInformationReportTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%
			Utility util = Utility.getInstance();
%>
<script type="text/javaScript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<jsp:useBean id="form" class="com.cgsl.neura.bean.FirstInformationReportTbl" scope="page" />

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Linen ::..</title>
	        <script>
			
			
			
		window.onload = function() {
			<% SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
				SimpleDateFormat  sdf1 	=   new SimpleDateFormat("dd/MM/yyyy");	
				SimpleDateFormat  sdf2 	=   new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
				SimpleDateFormat  sdf3 	=   new SimpleDateFormat("HH:mm");
				SimpleDateFormat sdf4=new SimpleDateFormat(util.getDateFormat());
				
				int selectedLoc=0;
			String loc="";
			UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
										  if(user!=null){
											  selectedLoc	=	user.getMasterLocationTbl().getLocationId();
											 loc=util.getLocationNameFromLocationId(selectedLoc);
											 
										  }
				String sno		=	request.getParameter("firId");
				String head = null;
				String patientId = null;
				String patientName = null;
				String printDate= null;
				String desg = null;
				String empCode = null;
				String reportTimeOhc=null;
				String department = null;
				String section = null;
				String hospArrivalTime = null;
				String age = null;
				String gender = null;
				String address = null;
				String how = null;
				String whr = null;
				String whn = null;
				String identificationMarks1 = null;
				String identificationMarks2 = null;
				String byStander = null;
				String contractorsName =null;
				String caseDetails = null;
				String status = null;
				String advisedRest = null;
				String provisionalDiagnosis = null;
				String givenTreatment = null;
				String referTo = null;
				String generatedBy="";
				String generatedDate="";
				String generatedTime="";
				String othrs="";
				FirstInformationReportTbl firt	=null;
				firt=(FirstInformationReportTbl)util.getObject("FirstInformationReportTbl","firId",sno,0,0);
				if(firt!=null){
					if(firt.getHead() != null && !firt.getHead().equals("")) {
						head			=	firt.getHead();
					}
					if(firt.getPatientId() != null && !firt.getPatientId().equals("")) {
						patientId			=	firt.getPatientId();
					}
					if(firt.getPatientName() != null && !firt.getPatientName().equals("")) {
						patientName			=	firt.getPatientName();
						if(patientName==null){%>
							document.getElementById('ptname').style.display='table-cell';
							document.getElementById("ptname").value='<%=patientName%>';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
					}
					if(firt.getPrintDate() != null && !firt.getPrintDate().equals("")) {
						printDate			=	sdf1.format(firt.getPrintDate());
					}
					if(firt.getDesg() != null && !firt.getDesg().equals("")) {
						desg			=	firt.getDesg();
						if(desg!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getEmpCode() != null && !firt.getEmpCode().equals("")) {
						empCode			=	firt.getEmpCode();
						if(empCode!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getReportTimeOhc() != null && !firt.getReportTimeOhc().equals("")) {
						reportTimeOhc			=	sdf3.format(firt.getReportTimeOhc());
						if(reportTimeOhc!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getDepartment() != null && !firt.getDepartment().equals("")) {
						department			=	firt.getDepartment();
						if(department!=null){%>
							document.getElementById('ptname').style.display='table-cell';
							//alert('<%=department%>');
							if('<%=department%>'=="Others"){
								//alert("others");
								document.getElementById('ptname').style.display='table-cell';
							}else{
								document.getElementById('ptname').style.display='none';
							}
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getSection() != null && !firt.getSection().equals("")) {
						section			=	firt.getSection();
						if(section!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getHospArrivalTime() != null && !firt.getHospArrivalTime().equals("")) {
						hospArrivalTime			=	sdf3.format(firt.getHospArrivalTime());
						if(hospArrivalTime!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getContrName() != null && !firt.getContrName().equals("")) {
						contractorsName			=	firt.getContrName();
						if(contractorsName!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getAge() != null && !firt.getAge().equals("")) {
						Date d = new SimpleDateFormat("dd/MM/yyyy").parse(firt.getAge());
						String conAge=util.convertDatetoAge(sdf4.format(d));
						age			=	conAge;
						if(age!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getGender() != null && !firt.getGender().equals("")) {
						gender			=	firt.getGender();
						if(gender!=null && !gender.equals("select")){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getAddress() != null && !firt.getAddress().equals("")) {
						address			=	firt.getAddress();
						if(address!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getHow() != null && !firt.getHow().equals("")) {
						how			=	firt.getHow();
						if(how!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getWhere() != null && !firt.getWhere().equals("")) {
						whr			=	firt.getWhere();
						if(whr!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getWhen() != null && !firt.getWhen().equals("")) {
						whn			=	firt.getWhen();
						if(whn!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getIdentificationMarks1() != null && !firt.getIdentificationMarks1().equals("")) {
						identificationMarks1			=	firt.getIdentificationMarks1();
						if(identificationMarks1!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getIdentificationMarks2() != null && !firt.getIdentificationMarks2().equals("")) {
						identificationMarks2			=	firt.getIdentificationMarks2();
						if(identificationMarks2!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
					}
					if(firt.getByStander() != null && !firt.getByStander().equals("")) {
						byStander			=	firt.getByStander();
						if(byStander!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getCaseDetails() != null && !firt.getCaseDetails().equals("")) {
						caseDetails			=	firt.getCaseDetails();
						if(caseDetails!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getStatus() != null && !firt.getStatus().equals("")) {
						status			=	firt.getStatus();
						if(status!=null && !status.equals("select")){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getAdvisedRest() != null && !firt.getAdvisedRest().equals("")) {
						advisedRest			=	firt.getAdvisedRest();
						if(advisedRest!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getProvisionalDiagnosis() != null && !firt.getProvisionalDiagnosis().equals("")) {
						provisionalDiagnosis			=	firt.getProvisionalDiagnosis();
						if(provisionalDiagnosis!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getGivenTreatment() != null && !firt.getGivenTreatment().equals("")) {
						givenTreatment			=	firt.getGivenTreatment();
						if(givenTreatment!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
						
					}
					if(firt.getReferTo() != null && !firt.getReferTo().equals("")) {
						referTo			=	firt.getReferTo();
						if(referTo!=null){%>
							document.getElementById('ptname').style.display='table-cell';
						<%}else{%>
						document.getElementById('ptname').style.display='none';
						<%}
					}					
					if(firt.getGeneratedBy() != null && !firt.getGeneratedBy().equals("")) {
						generatedBy			=	firt.getGeneratedBy();
					}
					if(firt.getGeneratedDate() != null && !firt.getGeneratedDate().equals("")) {
						generatedDate			=	sdf1.format(firt.getGeneratedDate());
					}
					if(firt.getGeneratedTime() != null && !firt.getGeneratedTime().equals("")) {
						generatedTime			=	sdf2.format(firt.getGeneratedTime());
					}
					if(firt.getOthers1() != null && !firt.getOthers1().equals("")) {
						othrs			=	firt.getOthers1();
					}
				}%>
				
				var year1 = new Date().getFullYear();
			var year2 = parseInt(year1)+1;
			//alert(year1+"===="+year2);
			document.getElementById('year1').innerHTML = year1+'-'+year2;
			window.print();
			}
			
			
		</script>
		<style>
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
		
		<form name="saveForm" id="saveForm" action="/saveFIRAction.do" method="post" style="margin:30px">
				
				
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
			
			<h2 align="center" style="position: relative;">FIRST INFORMATION REPORT <span style="position: absolute; font-size:18px;top:20px;">OHC/FIR/<span id="year1"> :</span>/: <%if(head!=null){%><%=head%><%}%></span><br>(CGSL Secondary Workforce) <h2>
			
				<div>
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<!--<table width="100%">
									<tr>
										<td width="35%"><div align="left" id="innerOpdDiv">
										<img height="auto" align="left" src="images/logo.jpg" style="margin: 5px;"></div></td>
										<td width="70%"><div align="left" style="font-size: 20px;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;MRPL HOSPITAL</div>
										<div align="left" style="font-size: 12px;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;KUTHETHOOR, MANGALORE-575030, INDIA<br></div>
										<br><br>
										<div align="left" style="font-size: 20px;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;EMPLOYEE MEDICAL RECORD<br></div></td>
									</tr>
								</table>-->
								
								
								<table style="border:1px solid #000; font-size:13px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
									<tr>
										<td width="19%" ><b>Name</b></td>
										<td width="4%" >:</td>
										<td width="25%"><label id="ptname"></label><%if(patientName!=null){%><%=patientName%><%}%></td>
										
										<td width="19%" ><b>Date</b></td>
										<td width="4%" >:</td>
										<td><label id="Date"></label><%if(printDate!=null){%><%=printDate%><%}%></td>
									</tr>
									<tr >	
										<td><b>Designation</b></td>
										<td>:</td>
										<td><label id="Designation"></label><%if(desg!=null){%><%=desg%><%}%></td>
										
										<td><b>Emp Code</b></td>
										<td>:</td>
										<td><label id="employeeCode"></label><%if(empCode!=null){%><%=empCode%><%}%></td>
									</tr>
									<tr >	
										<td><b>Time of reporting at OHC</b></td>
										<td>:</td>
										<td><label id="reportOhc"></b></label><%if(reportTimeOhc!=null){%><%=reportTimeOhc%><%}%></td>
										<!-- <td><b>Attending Doctor</b></td> -->
										<td><strong><label id="departmnt">Department</label></strong></td>
										<td>:</td>
										<td><label id="Department"></label><%if(department!=null){%><%=department%><%}%></td>
									</tr>
									<tr >	
										<td><strong><label id="admsnDateTilte">Section</label></strong></td>
										<td>:</td>
										<td><label id="Section"></label><%if(section!=null){%><%=section%><%}%></td>
										<td><strong><label id="secton">Hospital arrival time</label></strong></td>
										<td id="dischargeDateColaon" >:</td>
										<td><label id="dischargeDate"></label><%if(hospArrivalTime!=null){%><%=hospArrivalTime%><%}%></td>
									</tr>
									<tr >	
										<td><strong><label>Others</label></strong></td>
										<td>:</td>
										<td><label id="Others"></label><%if(othrs!=null){%><%=othrs%><%}%></td>
										<td><strong><label >Contractors Name</label></strong></td>
										<td>:</td>
										<td><label id="ContractorsName"></label><%if(contractorsName!=null){%><%=contractorsName%><%}%></td>
									</tr>
									<tr >	
										<td><strong><label >Age</label></strong></td>
										<td>:</td>
										<td><label id="Age"></label><%if(age!=null){%><%=age%><%}%></td>
										<td><strong><label>Gender</label></strong></td>
										<td>:</td>
										<td><label id="page"></label><%if(gender!=null){%><%=gender%><%}%></td>
									</tr>
									<tr>
										<td width="19%" ><b>Address</b></td>
										<td width="4%" >:</td>
										<td colspan="6"><label id="Address"></label><%if(address!=null){%><%=address%><%}%></td>
										
										
									</tr>
								</table>
								<table id="consultByTbl" style="border:2px solid #000; font-size:14px; margin-top:5px; margin-bottom:5px; display:none;" width="100%" border="0" cellspacing="0" cellpadding="2" >
									<tr>
										<td  width="19%"><b>Consult By</b></td>
										<td width="4%">:</td>
										<td><label id="consultBy"></b></label></td>
										
									</tr>
								</table>
							</th>
						</tr>
					</thead>
				</table>
					<h4>PLACE OF ACCIDENT & DETAILS OF ACCIDENT</h4>
				<table class="accDetails " width="100%" border="0" cellspacing="2" style="font-size:20px">
						<tr>
										<td width="19%" ><b>How</b></td>
										<td width="4%" >:</td>
										<td colspan="6"><label id="howtr"></label><%if(how!=null){%><%=how%><%}%></td>
										
										
									</tr>
						<tr>
										<td width="19%" ><b>Where</b></td>
										<td width="4%" >:</td>
										<td colspan="6"><label id="whrtr"></label><%if(whr!=null){%><%=whr%><%}%></td>
										
										
									</tr>
					<tr>
										<td width="19%" ><b>When</b></td>
										<td width="4%" >:</td>
										<td colspan="6"><label id="whrtr"></label><%if(whn!=null){%><%=whn%><%}%></td>
										
										
									</tr>
						
					
						
						
						<tr>
							<td style="width:400px !important;"><b>Identification Marks</b></td>
							<td >:</td>
							<td id="idMarks" >1.<%if(identificationMarks1!=null){%><%=identificationMarks1%><%}%></td>
							<tr>
							<td ></td>
							<td ></td>
							<td colspan="6" id="idMarks">2.<%if(identificationMarks2!=null){%><%=identificationMarks2%><%}%></td>
							</tr>
						</tr>
					

							<tr>
										<td width="19%" style="width:400px !important;"><b>Name of the Bystander</b></td>
										<td width="4%" >:</td>
										<td colspan="6"><label id="whrtr"></label><%if(byStander!=null){%><%=byStander%><%}%></td>
										
										
									</tr>
						<td ></td>
										<tr>
										<td  align="right" style="padding-top:30px;" colspan="6" ><b>Signature of the Patient / Attendant</b></td>
										</tr>
									
						
				</table>
						
						<div class="lineStyle"></div>
				
						
				<table class="accDetails" width="100%" border="0" cellspacing="2" style="font-size:20px">
						<tr class="caseDetails">
										<td width="19%" style="width:400px !important;"><b>CASE DETAILS</b></td>
										<td width="4%" >:</td>
										<td colspan="6"><label id="whrtr"></label><%if(caseDetails!=null){%><%=caseDetails%><%}%></td>
										
										
									</tr>
        
				</table>
				<div class="lineStyle"></div>
				<table>
						<tr>
							<td><hr></td>
						</tr>
				</table>
				<table class="accDetails" width="100%" border="0" cellspacing="2" style="font-size:20px">
						<tr>
										<td width="19%" style="width:400px !important;"><b>Fit / Unfit to resume work</b></td>
										<td width="4%" >:</td>
										<td colspan="6"><label id="whrtr"></label><%if(status!=null){%><%=status%><%}%></td>
										
										
									</tr>
						
						<tr >
							<td ><b>In case of Unfit number of days rest advised</b></td>
							<td >:</td>
							<td  colspan="2" id="advRest" ><%if(advisedRest!=null){%><%=advisedRest%><%}%></td>
						</tr>
						<tr>
							<td ><b>Provisional Diagnosis</b></td>
							<td >:</td>
							<td  colspan="2" id="provDiag" ><%if(provisionalDiagnosis!=null){%><%=provisionalDiagnosis%><%}%></td>
						</tr>
						<tr >
							<td ><b>Treatment given</b></td>
							<td >:</td>
							<td  colspan="2" id="treatGiven" ><%if(givenTreatment!=null){%><%=givenTreatment%><%}%></td>
						</tr>
						<tr >
							<td ><b>Referred to</b></td>
							<td >:</td>
							<td id="referredTo" ><%if(referTo!=null){%><%=referTo%><%}%></td>
							
						</tr>

						<tr>
<td></td>
						</tr>
<tr><td></td>
						</tr>
<tr><td></td>
						</tr>
<tr><td></td>
						</tr>
<tr><td></td>
						</tr>
<tr ><td style="padding-top:30px;"></td>
						</tr><tr>
						</tr>
						<tr>
								<td  align="right" colspan="6" ><b>Signature Of the Medical Officer</b></td>
						</tr>

				</table>
				
				
				
				
		</form>
				
	</div>
	</div>
	<style>
	.namePat{
		width:100%;
		
	}
	
	.lineStyle{
	border-top:1px solid #000000;
	height:5px;
	}
	.threeCols tr td:nth-child(1),.threeCols tr td:nth-child(4){width:150px !important;}
	.threeCols tr td:nth-child(7){width:190px !important;}
	.threeCols tr td:nth-child(2),.threeCols tr td:nth-child(5),.threeCols tr td:nth-child(8){width:5px !important;}
	.threeCols tr td:nth-child(3),.threeCols tr td:nth-child(6),.threeCols tr td:nth-child(9){width:200px !important;}
	
	.accDetails tr td:nth-child(1){width:150px !important;}
	.accDetails tr td:nth-child(2){width:5px !important;}
		
	</style>
	</body>
</html>