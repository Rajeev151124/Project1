<%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
<%@ page import="com.cgsl.neura.bean.PatientClinicalRecordTbl" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterReviewSystemsTbl" %>
<%@ page import="com.cgsl.neura.bean.ReviewOfSystemsItemsTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterGeneralExaminationTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterGeneralExamItemsTbl" %>
<%@ page import="com.cgsl.neura.bean.ShedulingDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.DischargeHeaderTbl" %>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date" %>
<%! @SuppressWarnings("rawtypes")%>
<% Utility util = Utility.getInstance(); 
String ipaddress	=	request.getServerName();int port =	request.getLocalPort();
  %>
<jsp:useBean id="crheadervo" class="com.cgsl.neura.bean.PatientClinicalRecordTbl" scope="page" />
<jsp:useBean id="sch" class="com.cgsl.neura.bean.ShedulingDetailsTbl" scope="page" />
<jsp:useBean id="disHdrForm" class="com.cgsl.neura.bean.DischargeHeaderTbl" scope="page" />
<%	
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	String purpose = "";
	Date dischargedDate = null;
	if(request.getAttribute("crheadervo")!=null){
		crheadervo = (PatientClinicalRecordTbl)request.getAttribute("crheadervo");
	}	
	String patId=request.getParameter("patientId");
	String epdId=request.getParameter("episodeId");
	String epdType=request.getParameter("epdType");
	String consDocId=request.getParameter("consDocId");
	String consDocName=request.getParameter("consDocName");
	String admittingDoctor = "";
	String signOff1 = "";
	long admittingDocId=0;
	if(request.getParameter("disDateTime")!=null &&!request.getParameter("disDateTime").equals("") ){
		dischargedDate = sdfvt.parse(request.getParameter("disDateTime"));
	}
	%>
<head>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="css/template.css"/>	
	<script type="text/javascript" src="js/cgslJquery.js" ></script>
	<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
	<script src="autocompleteManager/cgslJquery.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
	<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
	<script src="js/descOTajax.js"></script>
	<style>
		#wrapper1 {
			background-color: #FFFFFF;
			border: 2px solid #FFFFFF;
			border-radius: 10px;
			box-shadow: 0 0 3px #AAAAAA;
			height: 100%;
			overflow: scroll;
			width: 100%;
		}
		
	</style>
	<script>
		window.moveTo(0,0); 
		window.resizeTo(screen.availWidth ,screen.availHeight);
		$(function() {
			$('#dateOfSurgery1').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
			$('#appointment1').datepicker({
				minDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
			
		});
		$(document).ready(function(){
			getDischargeSummaryWhileLoad();
		<%		if(request.getAttribute("formBean")!=null){
					disHdrForm = (DischargeHeaderTbl)request.getAttribute("formBean");
					//purpose = "rePrint";
					if(disHdrForm.getDischargeHeaderId()!=null ){	%>
						document.getElementById("dischargeHeaderId").value = '<%=disHdrForm.getDischargeHeaderId()%>';
		<%			}if(disHdrForm.getEmpDetailsTbl()!=null ){	%>
						document.getElementById("practioner").value = '<%=disHdrForm.getEmpDetailsTbl().getEmployeeId()%>';
		<%			}if(disHdrForm.getSignOff()!=null ){	
						signOff1 = disHdrForm.getSignOff();
						if(signOff1.equals("1")){%>
							disableAllFields();
							document.getElementById('record').style.display='none';
							document.getElementById('signOffBtn').style.display='none';
							$('#preview').show();
							$('#preview1').show();
							$('#preview2').show();
		<%				}
					}if(disHdrForm.getDateOfSurgery()!=null ){	%>
						document.getElementById("dateOfSurgery1").value = '<%=sdf.format(disHdrForm.getDateOfSurgery())%>';
		<%			}if(disHdrForm.getReasonForAdm()!=null){
						String reasonForAdm	=	"";
						reasonForAdm = disHdrForm.getReasonForAdm().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var reason = '<%=reasonForAdm%>';
						while(reason.indexOf('br/>') != -1 || reason.indexOf('*-*') != -1){
							reason = reason.replace('<br/>', '\n');
							reason = reason.replace('*-*', "'");
						} 
						document.getElementById("reasonForAdm").value = reason;
		<%			}if(disHdrForm.getReferringDoctor()!=null){
						String referDoc	=	"";
						referDoc = disHdrForm.getReferringDoctor().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var referDoc1 = '<%=referDoc%>';
						//while(referDoc1.contains('br/>')  || referDoc1.contains('*-*')) {
						while(referDoc1.indexOf('br/>') != -1 || referDoc1.indexOf('*-*') != -1){
							referDoc1 = referDoc1.replace('<br/>', '\n');
							referDoc1 = referDoc1.replace('*-*', "'");
						}
						document.getElementById("referringDoctor").value = referDoc1;
			<%		}if(disHdrForm.getFinalDiag()!=null){
						String finalDiag	=	"";
						finalDiag = disHdrForm.getFinalDiag().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var finalDiag1 = '<%=finalDiag%>';
						//while(finalDiag1.contains('br/>')  || finalDiag1.contains('*-*')) {
						while(finalDiag1.indexOf('br/>') != -1 || finalDiag1.indexOf('*-*') != -1){
							finalDiag1 = finalDiag1.replace('<br/>', '\n');
							finalDiag1 = finalDiag1.replace('*-*', "'");
						}
						document.getElementById("finalDiag").value = finalDiag1;
		<%			}if(disHdrForm.getProcedure()!=null){
						String procedure	=	"";
						procedure = disHdrForm.getProcedure().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var procedure1 = '<%=procedure%>';
						//while(procedure1.contains('br/>') || procedure1.contains('*-*')) {
						  while(procedure1.indexOf('br/>') != -1 || procedure1.indexOf('*-*') != -1){	
							procedure1 = procedure1.replace('<br/>', '\n');
							procedure1 = procedure1.replace('*-*', "'");
						}
						document.getElementById("procedure").value = procedure1;
		<%			}if(disHdrForm.getPresentation()!=null){
						String presentation	=	"";
						presentation = disHdrForm.getPresentation().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var presentation1 = '<%=presentation%>';
						//while(presentation1.contains('<br/>') || presentation1.contains('*-*')) {
						  while(presentation1.indexOf('br/>') != -1 || presentation1.indexOf('*-*') != -1){
							presentation1 = presentation1.replace('<br/>', '\n');
							presentation1 = presentation1.replace('*-*', "'");
						} //alert("---===="+presentation1);
						document.getElementById("presentation").value = presentation1;
		<%			}if(disHdrForm.getPastMedical()!=null){
						String pastMedical1	=	"";
						pastMedical1 = disHdrForm.getPastMedical().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var pastMedical2 = '<%=pastMedical1%>';
						//while(pastMedical2.contains('br/>') || pastMedical2.contains('*-*')) {
						while(pastMedical2.indexOf('br/>') != -1 || pastMedical2.indexOf('*-*') != -1){
							pastMedical2 = pastMedical2.replace('<br/>', '\n');
							pastMedical2 = pastMedical2.replace('*-*', "'");
						}
						document.getElementById("pastMedical").value = pastMedical2;
		<%			}if(disHdrForm.getAllergies()!=null){
						String allergies1	=	"";
						allergies1 = disHdrForm.getAllergies().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var allergies2 = '<%=allergies1%>';
						//while(allergies2.contains('br/>') || allergies2.contains('*-*')) {
						  while(allergies2.indexOf('br/>') != -1 || allergies2.indexOf('*-*') != -1){	
							allergies2 = allergies2.replace('<br/>', '\n');
							allergies2 = allergies2.replace('*-*', "'");
						}
						document.getElementById("allergies").value = allergies2;
		<%			}if(disHdrForm.getPhysicalExam()!=null){
						String physicalExam1	=	"";
						physicalExam1 = disHdrForm.getPhysicalExam().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var physicalExam2 = '<%=physicalExam1%>';
						//while(physicalExam2.contains('br/>') || physicalExam2.contains('*-*')) {
						  while(physicalExam2.indexOf('br/>') != -1 || physicalExam2.indexOf('*-*') != -1){	
							physicalExam2 = physicalExam2.replace('<br/>', '\n');
							physicalExam2 = physicalExam2.replace('*-*', "'");
						}
						document.getElementById("physicalExam").value = physicalExam2;
		<%			}if(disHdrForm.getHospitalCourse()!=null){
						String hospitalCourse1	=	"";
						hospitalCourse1 = disHdrForm.getHospitalCourse().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var hospitalCourse2 = '<%=hospitalCourse1%>';
						//while(hospitalCourse2.contains('br/>') || hospitalCourse2.contains('*-*')) {
						while(hospitalCourse2.indexOf('br/>') != -1 || hospitalCourse2.indexOf('*-*') != -1){		
							hospitalCourse2 = hospitalCourse2.replace('<br/>', '\n');
							hospitalCourse2 = hospitalCourse2.replace('*-*', "'");
						}
						document.getElementById("hospitalCourse").value = hospitalCourse2;
		<%			}if(disHdrForm.getLabResults()!=null){
						String labResults1	=	"";
						labResults1 = disHdrForm.getLabResults().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var labResults2 = '<%=labResults1%>';
						//while(labResults2.contains('br/>') || labResults2.contains('*-*')) {
						while(labResults2.indexOf('br/>') != -1 || labResults2.indexOf('*-*') != -1){		
							labResults2 = labResults2.replace('<br/>', '\n');
							labResults2 = labResults2.replace('*-*', "'");
						}
						document.getElementById("labResults").value = labResults2;
		<%			}if(disHdrForm.getRadResults()!=null){
						String radResults1	=	"";
						radResults1 = disHdrForm.getRadResults().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var radResults2 = '<%=radResults1%>';
						//while(radResults2.contains('br/>') || radResults2.contains('*-*')) {
						while(radResults2.indexOf('br/>') != -1 || radResults2.indexOf('*-*') != -1){	
							radResults2 = radResults2.replace('<br/>', '\n');
							radResults2 = radResults2.replace('*-*', "'");
						}
						document.getElementById("radResults").value = radResults2;
		<%			}if(disHdrForm.getDiagTests()!=null){
						String diagTests1	=	"";
						diagTests1 = disHdrForm.getDiagTests().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var diagTests2 = '<%=diagTests1%>';
						//while(diagTests2.contains('br/>') || diagTests2.contains('*-*')) {
						while(diagTests2.indexOf('br/>') != -1 || diagTests2.indexOf('*-*') != -1){	
							diagTests2 = diagTests2.replace('<br/>', '\n');
							diagTests2 = diagTests2.replace('*-*', "'");
						}
						document.getElementById("diagTests").value = diagTests2;
		<%			}if(disHdrForm.getConditionAtDischarge()!=null){
						String conditionAtDis1	=	"";
						conditionAtDis1 = disHdrForm.getConditionAtDischarge().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var conditionAtDis2 = '<%=conditionAtDis1%>';
						//while(conditionAtDis2.contains('br/>') || conditionAtDis2.contains('*-*')) {
						while(conditionAtDis2.indexOf('br/>') != -1 || conditionAtDis2.indexOf('*-*') != -1){	
							conditionAtDis2 = conditionAtDis2.replace('<br/>', '\n');
							conditionAtDis2 = conditionAtDis2.replace('*-*', "'");
						}
						document.getElementById("conditionAtDischarge").value = conditionAtDis2;
		<%			}if(disHdrForm.getMedications()!=null){
						String medications1	=	"";
						medications1 = disHdrForm.getMedications().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var medications2 = '<%=medications1%>';
						//while(medications2.contains('br/>') || medications2.contains('*-*')) {
						while(medications2.indexOf('br/>') != -1 || medications2.indexOf('*-*') != -1){	
							medications2 = medications2.replace('<br/>', '\n');
							medications2 = medications2.replace('*-*', "'");
						}
						document.getElementById("medications").value = medications2;
		<%			}if(disHdrForm.getDietary()!=null){
						String dietary1	=	"";
						dietary1 = disHdrForm.getDietary().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var dietary2 = '<%=dietary1%>';
						//while(dietary2.contains('br/>') || dietary2.contains('*-*')) {
							while(dietary2.indexOf('br/>') != -1 || dietary2.indexOf('*-*') != -1){	
							dietary2 = dietary2.replace('<br/>', '\n');
							dietary2 = dietary2.replace('*-*', "'");
						}
						document.getElementById("dietary").value = dietary2;
		<%			}if(disHdrForm.getRemarks()!=null){
						String remarks1	=	"";
						remarks1 = disHdrForm.getRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var remarks2 = '<%=remarks1%>';
						//while(remarks2.contains('br/>') || remarks2.contains('*-*')) {
						  while(remarks2.indexOf('br/>') != -1 || remarks2.indexOf('*-*') != -1){	
							remarks2 = remarks2.replace('<br/>', '\n');
							remarks2 = remarks2.replace('*-*', "'");
						}
						document.getElementById("remarks").value = remarks2;
		<%			}if(disHdrForm.getPendingInvest()!=null){
						String pendingInvest1	=	"";
						pendingInvest1 = disHdrForm.getPendingInvest().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var pendingInvest2 = '<%=pendingInvest1%>';
						//while(pendingInvest2.contains('br/>') || pendingInvest2.contains('*-*')) {
						  while(pendingInvest2.indexOf('br/>') != -1 || pendingInvest2.indexOf('*-*') != -1){
							pendingInvest2 = pendingInvest2.replace('<br/>', '\n');
							pendingInvest2 = pendingInvest2.replace('*-*', "'");
						}
						document.getElementById("pendingInvest").value = pendingInvest2;
		<%			}if(disHdrForm.getAppointment()!=null ){	%>
						document.getElementById("appointment1").value = '<%=sdf.format(disHdrForm.getAppointment())%>';
		<%			}if(disHdrForm.getGeneratedDate()!=null ){	%>
						document.getElementById("generatedDate1").value = '<%=sdfvt.format(disHdrForm.getGeneratedDate())%>';
		<%			}if(disHdrForm.getGeneratedBy()!=null ){	%>
						document.getElementById("generatedBy").value = '<%=disHdrForm.getGeneratedBy()%>';
		<%			}if(disHdrForm.getDescription()!=null){
						String desc	=	"";
						desc = disHdrForm.getDescription().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>").replaceAll("'","*-*");%>
						var desc2 = '<%=desc%>';
						//while(desc2.contains('br/>') || desc2.contains('*-*')) {
						   while(desc2.indexOf('br/>') != -1 || desc2.indexOf('*-*') != -1){	
							desc2 = desc2.replace('<br/>', '\n');
							desc2 = desc2.replace('*-*', "'");
						}
						document.getElementById("description").value = desc2;
		<%			}
	
				}else{%>
					printPreview();
		<%		}
				EpisodeDetailsTbl ed 	=	null;
				if(request.getAttribute("episodeBean") != null) {
					ed 						=	(EpisodeDetailsTbl)request.getAttribute("episodeBean");	
					if(ed.getEmpDetailsTblAdmitingDoctor()!=null){
						admittingDoctor = util.getDoctorFullName(ed.getEmpDetailsTblAdmitingDoctor());
						admittingDocId = ed.getEmpDetailsTblAdmitingDoctor().getEmployeeId();
					}%>
					document.getElementById('patientID').value	=	'<%=ed.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById('episodeID').value	=	'<%=ed.getEpisodeId()%>';
					var request1 = new XMLHttpRequest();var patientValue='<%=ed.getPatientDetailsTbl().getPatientId()%>';
	     request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg', true);
		   request1.send();request1.onload = function() { status = request1.status;if (request1.status == 200){  
		  document.getElementById('photoCard1').style.display='block';
		  document.getElementById("photoCard1").innerHTML                = '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg" alt="Photo" height="75" width="80">';				 } else {}}
					
					
					
					
		<%			if(!ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Male")) { %>
						
		<%			}
					if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getMobile()!=null ) { %>
						document.getElementById('mobileNo').value	=	'<%=ed.getPatientDetailsTbl().getMobile()%>';
		<%			}
		            if(ed.getPatientDetailsTbl()!=null && ed.getPatientDetailsTbl().getBarcode()!=null ) {
					byte[] barImage=Base64.encodeBase64(ed.getPatientDetailsTbl().getBarcode());%>
					createThumbNailForBarCode('<%=new String(barImage)%>')	
		<%			}
					if(ed.getPatientDetailsTbl().getDob()!=null){	%>
						var dob 									=	'<%=sdf.format(ed.getPatientDetailsTbl().getDob())%>';
						document.getElementById("dob").value		=	dob;
						if(dob != "") {
							//findAgeFromDOB(dob,'ageYear','ageMonth','ageDays','dob');
						}
		<%			}%>				
					document.getElementById("gend").value		=	'<%=ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
		<%			if(ed.getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(ed.getPatientDetailsTbl().getPhotoIdCard());%>
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
		<%			}else{
						if(ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
		<%				} else {%>
							photoCard.setAttribute("src", "images/maleImage.jpeg");
		<%				}
					}	%>
		<%			if(ed.getEpisodeType().equalsIgnoreCase("opd") || ed.getEpisodeType().equalsIgnoreCase("hlck") || ed.getEpisodeType().equalsIgnoreCase("proc")){	%>
						document.getElementById("patId").innerHTML				=	window.opener.document.getElementById('patId').innerHTML;
						document.getElementById("patName").innerHTML			=	window.opener.document.getElementById('patName').innerHTML;
						document.getElementById("visit").innerHTML				=	window.opener.document.getElementById('visit').innerHTML;
						
						document.getElementById("years").innerHTML				=	window.opener.document.getElementById('years').innerHTML;
						document.getElementById("gender").innerHTML				=	window.opener.document.getElementById('gender').innerHTML;
						document.getElementById("bloodGroup").innerHTML			=	window.opener.document.getElementById('bloodGroup').innerHTML;
						
						document.getElementById("speciality").innerHTML			=	window.opener.document.getElementById('speciality').innerHTML;
						document.getElementById("doctor").innerHTML				=	window.opener.document.getElementById('doctor').innerHTML;
						document.getElementById("dateOfAdmission").innerHTML	=	window.opener.document.getElementById('dateOfAdmission').innerHTML;
		<%			}else{	%>
						document.getElementById("patId").innerHTML				=	window.opener.document.getElementById('patId').innerHTML;
						document.getElementById("patName").innerHTML			=	window.opener.document.getElementById('patName').innerHTML;
						document.getElementById("visit").innerHTML				=	window.opener.document.getElementById('visit').innerHTML;
						
						document.getElementById("years").innerHTML				=	window.opener.document.getElementById('years').innerHTML;
						document.getElementById("gender").innerHTML				=	window.opener.document.getElementById('gender').innerHTML;
						document.getElementById("bloodGroup").innerHTML			=	window.opener.document.getElementById('bloodGroup').innerHTML;
						
						document.getElementById("speciality").innerHTML			=	window.opener.document.getElementById('speciality').innerHTML;
						document.getElementById("doctor").innerHTML				=	window.opener.document.getElementById('doctor').innerHTML;
						if(window.opener.document.getElementById('admittingDoctor')!=null && window.opener.document.getElementById('admittingDoctor').innerHTML!="")
						document.getElementById("admittingDoctor").innerHTML	=	window.opener.document.getElementById('admittingDoctor').innerHTML;
						
						document.getElementById("dateOfAdmission").innerHTML	=	window.opener.document.getElementById('dateOfAdmission').innerHTML;
						document.getElementById("dischargeDate").innerHTML		=	window.opener.document.getElementById('dischargeDate').innerHTML;
						document.getElementById("nursingStationView").innerHTML	=	window.opener.document.getElementById('nursingStationView').innerHTML;
						document.getElementById("bedNameView").innerHTML		=	window.opener.document.getElementById('bedNameView').innerHTML;
		<%			}	%>
		
		<%		}
				if(request.getAttribute("encounterStatus")!=null && !request.getAttribute("encounterStatus").equals("") && request.getAttribute("encounterStatus").equals("close")){	
					if(dischargedDate!=null && ExpiryDateCheck.dateDifference(dischargedDate)>3){%>
						//document.getElementById('record').style.display='none';
						//document.getElementById('signOffBtn').style.display='none';
						//$('#preview').show();
			<%		}
				}%>
				document.getElementById("patNamePP").value=window.opener.document.getElementById('patName').innerHTML;
				document.getElementById("patGenderPP").value=window.opener.document.getElementById('gender').innerHTML;
				document.getElementById("patAgePP").value=window.opener.document.getElementById('years').innerHTML;
				document.getElementById("patAttndDocPP").value=window.opener.document.getElementById('doctor').innerHTML;
				document.getElementById("dischargeDatePP").value=window.opener.document.getElementById('dischargeDate').innerHTML;
				document.getElementById("dateOfAdmissionPP").value=window.opener.document.getElementById('dateOfAdmission').innerHTML;
				document.getElementById("specialityPP").value=window.opener.document.getElementById('speciality').innerHTML;
				document.getElementById("AdmitttingDoc").value=window.opener.document.getElementById('admittingDoctor').innerHTML;
				var epType = window.opener.document.getElementById('episodeType').value;
				if(epType=="ipd"){
					document.getElementById("encounterTypePP").value = "InPatient";
				}else if(epType=="emg"){
					document.getElementById("encounterTypePP").value = "EmgPatient";
				}else if(epType=="dac"){
					document.getElementById("encounterTypePP").value = "DayCarePatient";
				}else if(epType=="hlck"){
					document.getElementById("encounterTypePP").value = "HealthChecks";
				}
		});
		function createThumbNailForPhoto(imag){
			imag = 'data:image/png;base64,'+imag;
			photoCard.setAttribute("src", imag);
		}
		function printPreview(){
			var epdId=document.getElementById('episodeID').value;
			var epdType=document.getElementById('episodeType').value;
			var patId=document.getElementById('patientID').value;
			var purpose = document.getElementById('purpose').value;
			var docId=document.getElementById('consDoctorId').value;
			
			setTimeout(function () {
			getSurgicalDetailsForPP(patId,epdId,epdType);
			getCrossReferenceForPP(epdId,epdType,purpose);
			//getChiefComplaintsForPP(epdId,epdType,purpose);
			//getDiagnosisForPP(epdId,epdType,purpose);
			getSurgicalHistoryForPP(epdId,epdType,purpose);
			//getPatHistPresentIllnessForPP(epdId,epdType,purpose);
			//getPatAllergiesForPP(epdId,epdType,purpose);
			//getGenExaminationForPP(epdId,epdType,purpose);
			getChiefComplaintsForPP(epdId,epdType,purpose);
			}, 1000);
			
		}
		function getSurgicalDetailsForPP(patId,epdId,epdType){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getSurgicalDetailsForPP&episodeId="+epdId+"&episodeType="+epdType+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							$('#dateOfSurgery1').val(data.date);
							$('#procedure').val(data.procedureName);
						});
					}
				}
			});
		}
		function getCrossReferenceForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getCrossReferenceForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						var desc = '';
						$.each(data.Messages, function(i,data){
							if(desc==''){
								desc = data.toDocName;
							}else{
								desc = desc+"\r\n"+data.toDocName;
							}
						});
						$('#referringDoctor').val(desc);
					}
					
				}
			});
		}
		function getChiefComplaintsForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getChiefComplaintsForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){//alert(JSON.stringify("get cheif complentsFroPP====="+data));
					if(data.Messages.length){
						var desc = '';
						$.each(data.Messages, function(i,data){
							if(desc==''){
								desc = data.chiefComplaintDesc;
							}else{
								desc = desc+"\r\n"+data.chiefComplaintDesc;
							}
						});
						$('#reasonForAdm').val(desc);
					}
					getPatHistPresentIllnessForPP(epdId,epdType,purpose);
				}
			});
		}
		function getDiagnosisForPP(epdId,epdType,purpose){
		$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getDiagnosisForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){// alert(JSON.stringify(data));
						var diagDesc = '';
						var desc = '';
						$.each(data.Messages, function(i,data){
							if(data.diagType=='Final'){
								diagDesc = data.icdId+"-"+data.diagDesc;
								if(desc ==''){alert()
									desc = diagDesc;
								}else{
									desc = desc+"\r\n"+diagDesc;
								}
							}else{ //added by anilkumar for binding the provisonal dignosis.
								diagDesc = data.icdId+"-"+data.diagDesc;
						         desc = desc+"\r\n"+diagDesc;
							}
						});
						$('#finalDiag').val(desc);
					}
				}
			});
		}
		function getPatHistPresentIllnessForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getPatHistPresentIllnessForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json", 
				success: function(data){ //alert(JSON.stringify("==="+data));
					var desc = '';
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(desc==''){
								desc = data.illnessDesc;
							}else{
								desc = desc+"\r\n"+data.illnessDesc;
							}
						});
						$('#presentation').val(desc);
					}
					getDiagnosisForPP(epdId,epdType,purpose);
				}
				
			});
		}
		function getSurgicalHistoryForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getSurgicalHistoryForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					var desc = '';
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(desc==''){
								desc = data.surHistDesc;
							}else{
								desc = desc+"\r\n"+data.surHistDesc;
							}
						});
						$('#pastMedical').val(desc);
					}
					getPatAllergiesForPP(epdId,epdType,purpose);
				}
			});
		}
		function getPatAllergiesForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getPatAllergiesForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						var desc = '';
						$.each(data.Messages, function(i,data){
							if(desc==''){
								desc = data.allergen;
							}else{
								desc = desc+"\r\n"+data.allergen;
							}
						});
						$('#allergies').val(desc);
					}
					getGenExaminationForPP(epdId,epdType,purpose);
				}
			});
		}
		function getGenExaminationForPP(epdId,epdType,purpose){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getGenExaminationForPP&episodeId="+epdId+"&episodeType="+epdType+"&purpose="+purpose,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						var genExamDesc = '';
						var desc = '';
						$.each(data.Messages, function(i,data){
							genExamDesc = data.genExamName+"-"+data.genExamDesc;
							if(desc==''){
								desc = genExamDesc;
							}else{
								desc = desc+"\r\n"+genExamDesc;
							}
						});
						$('#physicalExam').val(desc);
					}
				}
			});
		}
		function openPrintPage(){
			w = 835;
			h = 650;
			var left 		= 	(screen.width/2)-(w/2)+85;
			var top 		= 	(screen.height/2)-(h/2)-32;
			window.open('dischargeSummaryPrint.jsp?episodeId='+document.getElementById('episodeID').value,'Discharge Summary Print','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450, top='+top+', left='+left);
			
		}
		function openPrintPage1(patId,epiId){
			var url='clinicalDischargeSummaryAction.do?dispatch=saveDischargeSummaryForExcelPrint&patientId='+patId+'&episodeId='+epiId;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openPrintPageWithoutLogo(){
			w = 835;
			h = 650;
			var left 		= 	(screen.width/2)-(w/2)+85;
			var top 		= 	(screen.height/2)-(h/2)-32;
			window.open('dischargeSummaryPrint.jsp?episodeId='+document.getElementById('episodeID').value+'&purpose=withoutLogo','Discharge Summary Print','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450, top='+top+', left='+left);
			
		}
		function savePage(){
			document.getElementById('record').disabled=true;
			document.getElementById('signOffBtn').disabled=true;
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var jqxhr = $.post("clinicalDischargeSummaryAction.do?dispatch=saveDischargeSummaryForRePrint&patientId="+patId+"&episodeId="+epdId+"&patientName="+document.getElementById("patName").innerHTML+"&mobileNo="+document.getElementById("mobileNo").value, $( "#printPreviewForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Discharge Summary', 
						message:  responseText, 
						timeout:   3000 
					});
					getDischargeSummaryWhileLoad();
					$('#preview').show();
					$('#preview1').show();
					$('#preview2').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				}) 
		}
		
		function signOffPage(){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var disId=document.getElementById('dischargeHeaderId').value;
			var jqxhr = $.post("clinicalDischargeSummaryAction.do?dispatch=saveDischargeSummaryForRePrint&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&dischargeHeaderId="+disId+"&patientName="+document.getElementById("patName").innerHTML+"&mobileNo="+document.getElementById("mobileNo").value, $( "#printPreviewForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#printPreviewForm')[0].reset();
					getDischargeSummaryWhileLoad();
					alert("Discharge Summary Saved successfully");
					disableAllFields();
					$('#preview').show();
					$('#preview1').show();
					$('#preview2').show();
					/*jQuery.blockUI({ 
						theme:     true, 
						title:    'Discharge Summary', 
						message:  'Discharge Summary Saved successfully', 
						timeout:   3000 
					});*/
				}) 
		}
		function getDischargeSummaryWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "clinicalDischargeSummaryAction.do?dispatch=getDischargeSummary&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.DischargeSummary.length){
						$.each(data.DischargeSummary, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){ 
							 // alert("==afer record the discharge note ==="+data.surgeonDate);
								document.getElementById("dischargeHeaderId").value = data.dischargeHeaderId;
								document.getElementById("dateOfSurgery1").value = data.dateOfSurgery;
								document.getElementById("referringDoctor").value = data.consultants;
								document.getElementById("reasonForAdm").value = data.reasonForAdm;
								document.getElementById("finalDiag").value = data.diagAtDischarge;
								document.getElementById("procedure").value = data.procAndSurg;
								document.getElementById("presentation").value = data.presentation;
								document.getElementById("pastMedical").value = data.pastMedical;
								document.getElementById("allergies").value = data.allergies;
								document.getElementById("physicalExam").value = data.physicalExam;
								document.getElementById("hospitalCourse").value = data.hospitalCourse;
								document.getElementById("labResults").value = data.labResults;
								document.getElementById("radResults").value = data.radResults;
								document.getElementById("diagTests").value = data.diagTests;
								document.getElementById("conditionAtDischarge").value = data.conditionAtDischarge;
								document.getElementById("medications").value = data.medications;
								document.getElementById("dietary").value = data.dietary;
								document.getElementById("remarks").value = data.remarks;
								document.getElementById("pendingInvest").value = data.pendingInvest;
								document.getElementById("appointment1").value = data.appointment;
								document.getElementById("description").value = data.description;
								document.getElementById("practioner").value = data.practioner;
								document.getElementById("signOff").value = data.signOff;
								document.getElementById("generatedBy").value = data.genBy;
								document.getElementById("generatedDate1").value = data.genDate;
								document.getElementById("preview").style.display='table-row';
								document.getElementById("preview1").style.display='table-row';
								document.getElementById("preview2").style.display='table-row';
							//}
						});
					}
				}
			});
		}
		function disableAllFields(){
			document.getElementById("dateOfSurgery1").readOnly = true;
			$('#dateOfSurgery1').datepicker("destroy");
			document.getElementById("referringDoctor").readOnly = true;
			document.getElementById("reasonForAdm").readOnly = true;
			document.getElementById("finalDiag").readOnly = true;
			document.getElementById("procedure").readOnly = true;
			document.getElementById("presentation").readOnly = true;
			document.getElementById("pastMedical").readOnly = true;
			document.getElementById("allergies").readOnly = true;
			document.getElementById("physicalExam").readOnly = true;
			document.getElementById("hospitalCourse").readOnly = true;
			document.getElementById("labResults").readOnly = true;
			document.getElementById("radResults").readOnly = true;
			document.getElementById("diagTests").readOnly = true;
			document.getElementById("conditionAtDischarge").readOnly = true;
			document.getElementById("medications").readOnly = true;
			document.getElementById("dietary").readOnly = true;
			document.getElementById("remarks").readOnly = true;
			document.getElementById("pendingInvest").readOnly = true;
			document.getElementById("appointment1").readOnly = true;
			document.getElementById("description").readOnly = true;
			$('#appointment1').datepicker("destroy");
			$("select[name='practioner'] option[value="+document.getElementById("practioner").value+"]").attr("selected", true);
			$("select[name='practioner'] option[value!="+document.getElementById("practioner").value+"]").attr("disabled","disabled");
		}
		
		
		function capitalizeSentences(id){ 
			var capText1 = document.getElementById(""+id+"").value;
			var capText = ""; //alert("capText1"+);
			if(capText1!= null && capText1!=""){
				var lastChar = capText1[capText1.length -1];
				if(lastChar=="."){
					capText = capText1.slice("",-1);
				}else{
					capText = capText1;
				}
				var allCaps = false;//document.getElementById("allCaps").checked
				//var capLock = true;//convert to small words
				var capLock = false;//convert to as it is i.e without checks upper and lower case letters
				if(capLock == 1 || capLock == true){
					capText = capText.toLowerCase();
				}
				if(allCaps == 1 || allCaps == true){
					capText = capText.replace(/\n/g,". [-<br>-] ");
					var wordSplit = ' ';
				}else{
					capText = capText.replace(/\.\n/g,".[-<br>-]. ");
					capText = capText.replace(/\.\s\n/g,". [-<br>-]. ");
					var wordSplit = '. ';
				}
				var wordArray = capText.split(wordSplit);
				var numWords = wordArray.length;
				for(x=0;x<numWords;x++) {
					wordArray[x] = wordArray[x].replace(wordArray[x].charAt(0),wordArray[x].charAt(0).toUpperCase());
					if(allCaps == 1 || allCaps == true){
						if(x==0) {
							capText = wordArray[x]+" ";
						}else if(x != numWords -1){
							capText = capText+wordArray[x]+" ";
						}else if(x == numWords -1){
							capText = capText+wordArray[x];
						}
					}else{
						if(x==0) {
							capText = wordArray[x]+". ";
						}else if(x != numWords -1){
							capText = capText+wordArray[x]+". ";
						}else if(x == numWords -1){
							capText = capText+wordArray[x];
						}
					}
				}
				if(allCaps == 1 || allCaps == true){
					capText = capText.replace(/\.\s\[-<br>-\]\s/g,"\n");
					capText = capText.replace(/\.\s\[-<br>-\]/g,"\n");
				}else{
					capText = capText.replace(/\[-<br>-\]\.\s/g,"\n");
				}
				capText = capText.replace(/\si\s/g," I ");      	
				document.getElementById(""+id+"").value = capText; //alert("==+=="+capText);
			}
		}
    //code start here
function createThumbNailForBarCode(imag){
				imag = 'data:image/png;base64,'+imag;
				//alert("data===="+ imag);
				bCode.setAttribute("src", imag);
			}
		//code start here

		
	</script>
</head>
<body id="dt_example">
	<div id="content">
		<div id="wrapper1">
				<div style="" id="titletxt">
					<h3>Physician Discharge Summary</h3>
				</div>
				<%	if(ed!=null && ed.getEpisodeType()!=null){
			if(ed.getEpisodeType().equalsIgnoreCase("opd") || ed.getEpisodeType().equalsIgnoreCase("hlck") || ed.getEpisodeType().equalsIgnoreCase("proc")){%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr align="left">
										<td width="10%">Patient Name</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
										<td width="10%">Encounter ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
										<td width="20%" rowspan="4" align="right"><div  id="photoCard1"><img id="photoCard" width="80" height="80"></div></td>
									</tr>
									<tr align="left">
										<td>Age</td>
										<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
										<td>Gender </td>
										<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
										<td>Blood Group</td>
										<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr align="left">
										<td>Speciality</td>
										<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
										<td>Consulting Doctor</td>
										<td>:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
										<td>Visit Date</td>
										<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
								</table>
							</div>
							<div id="patientbannerRight" class="patientbannerRight"></div>
						</td>
					</tr>
				</table>
<%			}else{%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" class="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr align="left">
										<td width="10%">Patient Name</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
										<td width="10%">Encounter ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
										<td rowspan="3" valign="middle"></td>
										<td width="20%" rowspan="4" align="right" style="padding-top:5px"><div  id="photoCard1" ><img id="photoCard" width="80" height="80"></div></td>
									</tr>
									<tr align="left">
										<td>Age</td>
										<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
										<td>Gender </td>
										<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
										<td>Blood Group</td>
										<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr align="left">
										<td>Speciality</td>
										<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
										<td>Attending Doctor</td>
										<td>:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
										<td>Date of Admission</td>
										<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
										
										<td></td>
									</tr>
									<tr align="left"> 
										<td>Discharge Date</td>
										<td>:&nbsp;&nbsp;<strong><label id="dischargeDate" value=""></label></strong></td>
										<td width="11%">Nursing Station/Bed</td>
										<td>:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong> / <strong><label id="bedNameView" value=""></label></strong></td>
										<td style="display:none">Admitting Doctor</td>
										<td style="display:none">:&nbsp;&nbsp;<strong><label id="admittingDoctor" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
										<td></td>
									</tr>
								</table>
							</div>
							<div id="patientbannerRight" class="patientbannerRight"></div>
						</td>
					</tr>
				</table>
<%			}
		}%>
			
				<form id="printPreviewForm" name="printPreviewForm" method="POST">
					<table width="100%" border="0">
						<tr id="mainRow">
							<td colSpan="3">
								<fieldset class="step"><legend>Physician Discharge Summary</legend></fieldset>
							</td>
						</tr>
						<tr>
							<td width="25%">Date of Surgery / procedure</td>
							<td width="10%" ><b>:</b></td>
							<td><input type="text" id="dateOfSurgery1" name="dateOfSurgery1" class="input_field_medium text-input datepicker"/></td>
						</tr>
						<tr>
							<td width="25%">Consultants</td>
							<td width="10%" ><b>:</b></td>
							<td><textarea id="referringDoctor" name="referringDoctor" rows="3" cols="50" onBlur="capitalizeSentences('referringDoctor');"  ></textarea></td>
						</tr>
							<tr>
							<td>Diagnosis at Discharge / provisonal diagnosis </td>
							<td><b>:</b></td>
							<td><textarea id="finalDiag" name="finalDiag" rows="3" cols="50" onBlur="capitalizeSentences('finalDiag');"></textarea></td>
						</tr>
						<tr>
							<!-- <td>Reason for Admission</td> -->
							<td>Complaints and History of Presenting illness</td>
							<td><b>:</b></td>
							<td><textarea id="reasonForAdm" name="reasonForAdm" rows="3" cols="50" onBlur="capitalizeSentences('reasonForAdm');" ></textarea></td>
						</tr>
					
						<tr>
							<td>procedure(s) / Surgeries</td>
							<td><b>:</b></td>
							<td><textarea id="procedure" name="procedure" rows="2" cols="30" onBlur="capitalizeSentences('procedure');"></textarea></td>
						</tr>
						<tr>
							<td>Hx of Presentation</td>
							<td><b>:</b></td>
							<td><textarea id="presentation" name="presentation" rows="3" cols="50" onBlur="capitalizeSentences('presentation');"></textarea></td>
						</tr>
						<tr>
							<td>Past Med/Surg Hx</td>
							<td><b>:</b></td>
							<td><textarea id="pastMedical" name="pastMedical" rows="3" cols="50" onBlur="capitalizeSentences('pastMedical');"></textarea></td>
						</tr>
						<tr>
							<td>Allergies</td>
							<td><b>:</b></td>
							<td><textarea id="allergies" name="allergies" rows="3" cols="50" onBlur="capitalizeSentences('allergies');"></textarea></td>
						</tr>
						<tr>
							<td>Physical / Systemic Examination</td>
							<td><b>:</b></td>
							<td><textarea id="physicalExam" name="physicalExam" rows="3" cols="50" onBlur="capitalizeSentences('physicalExam');"></textarea></td>
						</tr>
						<tr>
							<td>Hospital course/Treatment Given</td>
							<td><b>:</b></td>
							<td><textarea id="hospitalCourse" name="hospitalCourse" rows="3" cols="50" onBlur="capitalizeSentences('hospitalCourse');"></textarea></td>
						</tr>
						<tr id="resultsRow">
							<td colSpan="3">
								<fieldset class="step"><legend>Key Test Results</legend></fieldset>
							</td>
						</tr>
						<tr>
							<td>Lab Results</td>
							<td><b>:</b></td>
							<td><textarea id="labResults" name="labResults" rows="3" cols="50" onBlur="capitalizeSentences('labResults');"></textarea></td>
						</tr>
						<tr>
							<td>Radiology Results</td>
							<td><b>:</b></td>
							<td><textarea id="radResults" name="radResults" rows="3" cols="50" onBlur="capitalizeSentences('radResults');"></textarea></td>
						</tr>
						<tr>
							<td>Other Diagnostic Tests</td>
							<td><b>:</b></td>
							<td><textarea id="diagTests" name="diagTests" rows="3" cols="50" onBlur="capitalizeSentences('diagTests');"></textarea></td>
						</tr>
						<tr id="condDisRow">
							<td colSpan="3">
								<fieldset class="step"><legend>Condition at Discharge</legend></fieldset>
							</td>
						</tr>
						<tr>
							<td>Condition at Discharge</td>
							<td><b>:</b></td>
							<td><textarea id="conditionAtDischarge" name="conditionAtDischarge" rows="3" cols="50" onBlur="capitalizeSentences('conditionAtDischarge');"></textarea></td>
						</tr>
						<tr id="medDisRow">
							<td colSpan="3">
								<fieldset class="step"><legend>Medications at Discharge</legend></fieldset>
							</td>
						</tr>
						<tr>
							<td>Medications</td>
							<td><b>:</b></td>
							<td><textarea id="medications" name="medications" rows="3" cols="50" onBlur="capitalizeSentences('medications');"></textarea></td>
						</tr>
						<tr id="patInstRow">
							<td colSpan="3" >
								<fieldset class="step"><legend>Patient Instructions</legend></fieldset>
							</td>
						</tr>
						<tr>
							<td>Dietary/Activity/Others</td>
							<td><b>:</b></td>
							<td><textarea id="dietary" name="dietary" rows="3" cols="50" onBlur="capitalizeSentences('dietary');"></textarea></td>
						</tr>
						<tr>
							<td>Remarks</td>
							<td><b>:</b></td>
							<td><textarea id="remarks" name="remarks" rows="3" cols="50" onBlur="capitalizeSentences('remarks');"></textarea></td>
						</tr>
						<tr id="followUpAdviceRow">
							<td colSpan="3">
								<fieldset class="step"><legend>Follow up Advice</legend></fieldset>
							</td>
						</tr>
						<tr>
							<td>Pending Investigations</td>
							<td><b>:</b></td>
							<td><textarea id="pendingInvest" name="pendingInvest" rows="3" cols="50" onBlur="capitalizeSentences('pendingInvest');"></textarea></td>
						</tr>
						<tr>
							<td>Follow up Appointment</td>
							<td><b>:</b></td>
							<td><input type="text" id="appointment1" name="appointment1" class="input_field_medium text-input datepicker"/></td>
						</tr>
						<tr>
							<td>Follow up Appointment Remarks</td>
							<td><b>:</b></td>
							<td><textarea id="description" name="description" rows="3" cols="50" onBlur="capitalizeSentences('medications');"></textarea></td>
						</tr>
						<tr>
							<td>Note is Signed By</td>
							<td><b>:</b></td>
							<td><table width="100%">
								<td>
									<select class="input_field_mdropdown validate[required]" id="practioner" name="practioner"  />            
										<option value="">Select</option>
										<option value="<%=consDocId%>"><%=consDocName%></option>
										<% if(!consDocName.equalsIgnoreCase(admittingDoctor) && !admittingDoctor.equals("")){%>
											<option value="<%=admittingDocId%>"><%=admittingDoctor%></option>
										<% }%>
								</td></table>
							</td>
						</tr>
						<tr>
							<td align="right" colSpan="3">
								<input type="button" id="record" name="record" value="Record" onClick="savePage()"/>
								<input type="button" id="signOffBtn" name="signOffBtn" value="Sign Off" onClick= "signOffPage()" />
								<input type="button" id="preview" name="preview" value="WithLogoPrint" onClick="openPrintPage()" style="display:none"/>
							    <input type="button" id="preview1" name="preview1" value="WithOutLogoPrint" onClick="openPrintPageWithoutLogo()" style="display:none"/>
							    <input type="button" id="preview2" name="preview2" value="ExcelPrint" onClick="openPrintPage1('<%=patId%>','<%=epdId%>')" style="display:none"/>
							</td>
						</tr>
						<tr>
							<input type="hidden" name="dischargeHeaderId" id="dischargeHeaderId"/>
							<input type="hidden" name="signOff" id="signOff" />
							<input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
							<input type="hidden" name="mobileNo" id="mobileNo"  />
							<input type="hidden" maxlength="10" name="episodeID" id="episodeID" value="<%=epdId%>" />
							<input type="hidden" name="maritalStatus" id="maritalStatus" value="<%="status" %>"/>
							<input type="hidden" name="dob" id="dob" value=""/>
							<input type="hidden" name="ageYear" id="ageYear" value=""/>
							<input type="hidden" name="ageMonth" id="ageMonth" value=""/>
							<input type="hidden" name="ageDays" id="ageDays" value=""/>
							<input type="hidden" name="consDoctorId" id="consDoctorId" value="<%=consDocId%>"/>
							<input type="hidden" name="consDoctorName" id="consDoctorName" value="<%=consDocName%>"/>
							<input type="hidden" name="gend" id="gend" value=""/>
							<input type="hidden" name="episodeType" id="episodeType" value="<%=epdType%>"/>
							<input type="hidden" name="" id="patNamePP"/>
							<input type="hidden" name="patAgePP" id="patAgePP" />
							<input type="hidden" name="patGenderPP" id="patGenderPP" />
							<input type="hidden" name="patAttndDocPP" id="patAttndDocPP" />
							<input type="hidden" name="AdmitttingDoc" id="AdmitttingDoc" />
							<input type="hidden" name="dateOfAdmissionPP" id="dateOfAdmissionPP" />
							<input type="hidden" name="specialityPP" id="specialityPP" />
							<input type="hidden" name="encounterTypePP" id="encounterTypePP" />
							<input type="hidden" name="dischargeDatePP" id="dischargeDatePP" />
							<input type="hidden" name="generatedBy" id="generatedBy" />
							<input type="hidden" name="generatedDate1" id="generatedDate1" />
							<input type="hidden" name="purpose" id="purpose" value="<%=purpose%>" />
							<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						     <img id="bCode" height="25" width="210" style="display:none;"/>	
						</tr>
					</table>
				</form>
		</div>
	</div>
</body>
