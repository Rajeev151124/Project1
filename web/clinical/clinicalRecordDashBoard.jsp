<%@page import="com.cgsl.neura.login.ExpiryDateCheck"%>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.PatientPersonalHistoryTbl" %> 
<%@ page import="com.cgsl.neura.bean.AllergyDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.PatientMedicationVO" %>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.ClinicalMenusUserAssgnTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.bean.DieticianWorklistTbl" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="java.util.Date" %>
<%@ page import="com.cgsl.neura.bean.PatientVitalsTbl" %>
<%@ page import="com.cgsl.neura.bean.AssignClinicalIconsTbl" %>
<% Utility util = Utility.getInstance(); 
   UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   Integer 	departId			=	user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
   Integer empTypeId			=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
   Integer roleId=user.getEmpDetailsTbl().getMasterRoleTbl().getRoleId(); System.out.println("====id="+roleId);
   Date disDate=null;
   String episodeIdJ 		=	"";String ipaddress	=	request.getServerName();int port =	request.getLocalPort();%>
<jsp:useBean id="epForm" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page" />
<!DOCTYPE html>
	<head>
	<link type="text/css" rel="stylesheet" href="css/clinicalBeds.css"/> <link type="text/css" rel="stylesheet" href="css/style.css"/><link type="text/css" rel="stylesheet" href="css/mainstyle.css"/><link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/><link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/><link rel="stylesheet" type="text/css" href="css/jquery-ui.css"><link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/> <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/><link type="text/css" rel="stylesheet" href="grid/media/dataTables/TableTools.css"/><link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<link type="text/css" rel="stylesheet" href="css/template.css"/><link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css"><link rel="stylesheet" type="text/css" href="css/uploadImageZoom.css"><link rel="stylesheet" type="text/css" href="css/clinicalRecordDashBoard.css"><script src="autocompleteManager/cgslJquery.js"></script> 
	<script src="autocompleteManager/jquery-ui.js"></script><script src="js/jquery.ui.timepicker.js"></script>
	<script language="javaScript" type="text/javascript" src="js/generic.js"></script><script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script><script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script><script type="text/javascript" src="grid/scripts/TableTools.js"></script><script type="text/javascript" src="grid/scripts/ZeroClipboard.js"></script><script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script><script type="text/javascript" src="webcam_files/jquery.js"></script><script type="text/javascript" src="webcam_files/prettify.js"></script><script src="webcam_files/default.js"></script><script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script><script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script><script type="text/javascript" src="js/jquery.blockUI.js"></script><script type="text/javascript" src="js/jquery.session.js"></script>
	<script type="text/javascript" src="js/jquery.sidr.min.js"></script><script language="javaScript" type="text/javascript" src="js/ajax.js"></script><script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script><script src="js/descOTajax.js"></script>
	<script language="javaScript" type="text/javascript" src="js/generic.js"></script><link href="css/tab.webfx.css " type="text/css" rel="stylesheet"><script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
	<script language="javaScript" type="text/javascript" src="js/clinicalRecordDashboardScript.js"></script><script language="javaScript" type="text/javascript" src="js/dynamicNote.js"></script><script language="javaScript" type="text/javascript" src="js/bloodBankScript.js"></script><script language="javaScript" type="text/javascript" src="js/clinicalRecordLoadScript.js"></script><script language="javaScript" type="text/javascript" src="js/uploadImageZoom.js"></script>
	<script language="javaScript" type="text/javascript" src="http://code.highcharts.com/highcharts.js"></script><script language="javaScript" type="text/javascript" src="healthica-ABDM/js/wrapr.js"></script>
		<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/helper.js"></script>
		<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/system.js"></script>
<style>
.ui-widget-overlay {
    background:unset !important;
}
.displayNone{
display:none !important;	
} .openslot1{background-color:#CCEEFF;line-height: 17px;color:#fff; }1.openslot1 a { color:#fff; text-decoration:none;}.openslot a:hover { color:#0000FF;}.patientBanner1 {   background: transparent url(../images/patientbanner_bg_left.png) repeat;   background-color: #e33d1a6b;  width: 97.5%; height: 89px;   float: left;  padding: 1px 8px 25px 10px;} 
		.withHoldCss{
			background-color:#FF7F50;	} 
		.narcoticCss{
			background-color:#00CC33; }
		.highRisk{
			background-color:#FF3333;
		}#patientBannerTable{
					color:#000;
					background:#f3acac;
				}
		.stop{
			background-color:#D3D3D3; }
			.filedDesign{
				width:25px !important; }
			.errorMsg{
	color: #990D10;
    font-weight: bold;
    text-align: center;
    font-size: 10px !important;
    border: 0px !important;
	box-shadow:unset !important;
	margin: 0 !important;
    padding: 4px;
	width: 170px;
    background: unset !important;
			}
			.errorMsg:focus {
  box-shadow:unset !important;
    outline: medium none !important; }
.ui-tabs-anchor span{
	min-height:30px;
	display:block;
}.shift-right {
      padding-left: 3in;
    }
	.shift-left {
      padding-right: 0.5in;}
	 .pointerEvents{ pointer-events:none !important; }
</style>
<script>
		$(document).ready(function(){
    $(".fancybox").fancybox({ openEffect: "none", closeEffect: "none"});
		basedOnIcon();   });
$(document).ready(function() {$( "#tabs" ).tabs();  });
	function basedOnIcon(){
		var loc = window.location.href; var dotDoName = loc.substring(loc.lastIndexOf("&icon") + 1, loc.length);
		 if(dotDoName == "icon"){
			 $( "#tabs" ).tabs({active: 11});
			 document.getElementById('clinicalNotesId').style.display='none';
									document.getElementById('clinicalCalculatorsId').style.display='none'; document.getElementById('chartsId').style.display='none';
									document.getElementById('medAdminChartId').style.display='none'; document.getElementById('orderId').style.display='none';
									document.getElementById('generalInstructionId').style.display='none'; document.getElementById('recordDiagnosisId').style.display='none';
									document.getElementById('recordProcedureId').style.display='none'; document.getElementById('referralSummaryId').style.display='none';
									document.getElementById('allergiesId').style.display='none'; document.getElementById('uploadImagesId').style.display='none';
									document.getElementById('bedManagementId').style.display='none'; document.getElementById('transferPractitionerId').style.display='none';
									document.getElementById('radiotheraphyId').style.display='none'; document.getElementById('consentFormId').style.display='none';
									document.getElementById('DietNotesId').style.display='none'; document.getElementById('tentativeId').style.display='none';
									document.getElementById('attributeId').style.display='none'; document.getElementById('vaccineId').style.display='none';
									document.getElementById('opToIpTransferId').style.display='none'; document.getElementById('investigationFormId').style.display='none';document.getElementById('orderId1').style.display='none';document.getElementById('orderId2').style.display='none';
		} else{  } var dotDoNameDocWL = loc.substring(loc.lastIndexOf("=doctorWL") + 1, loc.length);
var opDocWL = loc.substring(loc.lastIndexOf("=opwl") + 1, loc.length); 
		 if(dotDoNameDocWL == "doctorWL"){
			$( "#tabs" ).tabs({active: 1});
validateSericeAssign1(); 
		} else if(opDocWL =="opwl" || opDocWL =="opwl#"){
				$( "#tabs" ).tabs({active: 1});
validateSericeAssign1();
		} }
		function getMaterialIdFromMaterialSFS(value){
		document.getElementById('allergenID').value=value;
		if(document.getElementById('allergenID').value!=null && document.getElementById('allergenID').value!=''){
		$("select[name='allergenID'] option[value='"+value+"']").attr("selected", true);
		}else{getAllergen(document.getElementById('allergyCategoryID').value,'allergenID',value);} }
	   function getDrugMaterialIdFromMaterialSFS(val){
		document.getElementById('molecule').value=val;
		$("select[name='molecule'] option[value='"+val+"']").attr("selected", true);
		getDrugsBasedOnGeneric(val,'allergenID')}
		function getmaterial(val){// alert(val);
		var url="materialSFSForAllergy.jsp?lno="+val+"";
		window.open(url,'_blank','width=850,height=650')}
	function getmaterialSfsDrugs(val){ //alert(val);
		var url="materialSFSForDrugs.jsp?lno="+val+"";
		window.open(url,'_blank','width=850,height=650')}
 function validateInput(event) {const input = event.target;  const value = input.value; if (/[^0-9.]/.test(value)) {alert('Special characters or letters are not allowed. Please enter only numbers and decimal points.'); input.value = value.replace(/[^0-9.]/g, '');  return;};const parts = input.value.split('.'); }    function checkQuote() {
		if(event.keyCode == 34 || event.keyCode == 39) { event.keyCode = 0;return false;}
		if(event.keyCode == 60 || event.keyCode == 62) { event.keyCode = 0;return false;}
		if(event.keyCode == 27 || event.keyCode == 92 ||event.keyCode == 124) { event.keyCode = 0;return false;} }
 function checkQuoteExtRef() {
		if(event.keyCode == 34 || event.keyCode == 39) { event.keyCode = 0;return false;}
		if(event.keyCode == 96 || event.keyCode == 35) { event.keyCode = 0;return false;}
		if(event.keyCode == 37 || event.keyCode == 94) { event.keyCode = 0;return false;}
		if(event.keyCode == 38 || event.keyCode == 43) { event.keyCode = 0;return false;}
		if(event.keyCode == 123 || event.keyCode == 125) { event.keyCode = 0;return false;}
		if(event.keyCode == 60 || event.keyCode == 62) { event.keyCode = 0;return false;}
		if(event.keyCode == 27 || event.keyCode == 92 ||event.keyCode == 124) { event.keyCode = 0;return false;} }
	function printPatient() { var epdId=document.getElementById('episodeId').value;	 var queryString 	= 	"";		queryString 		= 	queryString +"episodeId="+epdId+"";  MM_openBrWindows('radiotheraphyPrintIdCard.jsp?'+queryString,'','width=750,height=900'); }	
	function MM_openBrWindows(theURL,winName,features) { 	
		targetWin 			= 	window.open(theURL,winName,features);
		if(targetWin != null ) {targetWin.focus();}	 } window.onload = function() { prettyPrint();}
		function set(target) {
			$('.addPointerEvents').addClass('pointerEvents'); setTimeout(function () {$('.addPointerEvents').removeClass('pointerEvents'); }, 3000); document.displayForm.dispatch.value		=	target;} var oTable;
		$(document).ready(function() { $('.emd span').remove();	
			$('#bloodGroupType').removeClass("input_field_mdropdown validate[required]");
			$('#simple-menu').sidr();
			document.getElementById("favUser").value = '<%=user.getUserId()%>';
			hideLinks();
			document.getElementById('tab1').click();
			var Location = window.location.href; var locTC = Location.substring(Location.lastIndexOf("&TC") + 1, Location.length);if(locTC == 'TC'){setTimeout(function() {document.getElementById('orderId1').click();}, 500);}
			<%	if(request.getAttribute("encounterStatus")!=null && !request.getAttribute("encounterStatus").equals("") && request.getAttribute("encounterStatus").equals("close")){	%>
				document.getElementById('encounterStatus').value	=	'close';
				$('#menu li').addClass("displayNone");
			$('#menu li#dischargesummaryId').removeClass("displayNone");
				<%	}else{%>window.moveTo(0,0); 
				window.resizeTo(screen.availWidth ,screen.availHeight); 
		<%	}%>var epType='';
			<%String deptArr1	= "1282,1278,1010,1011,1012";
			String patientId 		=	"";String age1				=	"";String category         =   ""; String genderAgeDesc="";	  
			String genderr         =   "";	 	String categoryPatient         =   "";		
			Date ageForReferral				=	null;
			SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
			SimpleDateFormat sdfv 	= 	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdfv1 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm");
			SimpleDateFormat sdfvt 	= 	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			String patFullName = "";
			AssignClinicalIconsTbl acitbl	= null;
			String episodeType=""; String workListType="";  String epiStat=""; Integer departIdOfEncounter=0;
				if(request.getAttribute("PatientVitalsTbl") != null && !request.getAttribute("PatientVitalsTbl").equals("")) {
				PatientVitalsTbl patientVitalsTbl 				=	(PatientVitalsTbl) request.getAttribute("PatientVitalsTbl");
				if(patientVitalsTbl!=null){%>
					document.getElementById('updateVitalBtn').style.display='table-row';document.getElementById('clearVitalBtn').style.display='table-row';
					document.getElementById('saveVitalBtn').style.display='none';
					<%if(patientVitalsTbl.getTemperature()!=null){%>document.getElementById('tempc').value='<%=patientVitalsTbl.getTemperature()%>';<%}%>
				<%if(patientVitalsTbl.getPulseRate()!=null){%>	document.getElementById('pulseRate').value='<%=patientVitalsTbl.getPulseRate()%>';<%}%>
				<%if(patientVitalsTbl.getCbg()!=null){%>	document.getElementById('cbg').value='<%=patientVitalsTbl.getCbg()%>';<%}%>
				<%if(patientVitalsTbl.getHeartRate()!=null){%>	document.getElementById('heart').value='<%=patientVitalsTbl.getHeartRate()%>';<%}%>
				<%if(patientVitalsTbl.getRespiratoryRate()!=null){%>	document.getElementById('resp').value='<%=patientVitalsTbl.getRespiratoryRate()%>';<%}%>
				<%if(patientVitalsTbl.getBpSbp()!=null){%>	document.getElementById('lowBP').value='<%=patientVitalsTbl.getBpSbp()%>';<%}%>
				<%if(patientVitalsTbl.getBpDbp()!=null){%>	document.getElementById('highBP').value='<%=patientVitalsTbl.getBpDbp()%>';<%}%>
				<%if(patientVitalsTbl.getSpo()!=null){%>	document.getElementById('spo').value='<%=patientVitalsTbl.getSpo()%>';<%}%>
				<%if(patientVitalsTbl.getWeight()!=null){%>	document.getElementById('weight').value='<%=patientVitalsTbl.getWeight()%>';<%}%>
				<%if(patientVitalsTbl.getHeight()!=null){%>	document.getElementById('height').value='<%=patientVitalsTbl.getHeight()%>';<%}%>
				<%if(patientVitalsTbl.getBmi()!=null){%>	document.getElementById('bmiVit').value='<%=patientVitalsTbl.getBmi()%>';<%}%>
					<%}}if(request.getAttribute("episodeBean") != null) {
				epForm 				=	(EpisodeDetailsTbl) request.getAttribute("episodeBean");
                workListType = (String) request.getParameter("wList");				
				if(request.getAttribute("patientCategory")!= null && !request.getAttribute("patientCategory").equals("")){
					category = request.getAttribute("patientCategory").toString();%>
					document.getElementById("payrCategory").innerHTML       =   '<%=category%>';
			<% if(!category.equalsIgnoreCase("cash")){%>
						$(".payerLabelChange").css("color","red");
			<%	} } %>
 //Rahiman added here alert('<%=epForm.getPrescriptionLinked()%>');
<%if(epForm.getPrescriptionLinked() != null  && epForm.getPrescriptionLinked().equals("true")  ) { %>
document.getElementById('BooleanFlag').value='<%=epForm.getPrescriptionLinked()%>';
document.getElementById('adbmM2Prescription').disabled=true;
document.getElementById('adbmM2Prescription').checked=true;
<%}else{%>
document.getElementById('BooleanFlag').value='<%=epForm.getPrescriptionLinked()%>';
document.getElementById('adbmM2Prescription').disabled=false;
<%}%>
//Rahiman added code end here
<%if(epForm.getMasterDepartmentTbl()!=null){
					departIdOfEncounter	=	epForm.getMasterDepartmentTbl().getDeptId();%>
					document.getElementById("encounterDeptId").value				=	'<%=epForm.getMasterDepartmentTbl().getDeptId()%>';
			<%	}
			episodeIdJ=epForm.getEpisodeId(); %>//abha address and number added start here 
			<% if(epForm.getPatientDetailsTbl().getAbhaNumber()!=null){%>//fName	=	epiBean.getPatientDetailsTbl().getAbhaNumber();
					document.getElementById("abhaNumber").innerHTML		= '<%=epForm.getPatientDetailsTbl().getAbhaNumber()%>'; <%} %>
<% if(epForm.getPatientDetailsTbl().getAbhaAddress()!=null){%> //fName	=	epiBean.getPatientDetailsTbl().getAbhaNumber();
					document.getElementById("abhaAddress").innerHTML		= '<%=epForm.getPatientDetailsTbl().getAbhaAddress()%>';<%} %>//abha address and number added end here 
			<%if(epForm.getTatId()!=null){%>
					document.getElementById("tatId").value				=	'<%=epForm.getTatId()%>';	
			<%	}if(epForm.getTatSignOffTime()!=null){	%>
					document.getElementById("signOftime").value			=	'<%=sdfv1.format(epForm.getTatSignOffTime())%>';
			<%	}else if(epForm.getSignOfTime()!=null && epForm.getEpisodeType()!=null && (epForm.getEpisodeType().equalsIgnoreCase("ipd") || epForm.getEpisodeType().equalsIgnoreCase("emg") || epForm.getEpisodeType().equalsIgnoreCase("dac") )){	%>
					document.getElementById("signOftime").value			=	'<%=sdfv1.format(epForm.getSignOfTime())%>';
			<%	}if(epForm.getTatSignOffUser()!=null ){	
					if(epForm.getTatSignOffUser().getUserName()!=null && !epForm.getTatSignOffUser().getUserName().equals("")){	%>
						document.getElementById("signOfUser").value		=	'<%=epForm.getTatSignOffUser().getUserName()%>'+'-';
				<%	}if(epForm.getTatSignOffUser().getEmpDetailsTbl()!=null){	
						String signoffGenBy	=	util.getDoctorFullName(epForm.getTatSignOffUser().getEmpDetailsTbl());
						if(signoffGenBy!=null && !signoffGenBy.equals("")){	%>
							document.getElementById("signOfUser").value	=	document.getElementById("signOfUser").value+""+'<%=signoffGenBy%>';
					<%	}	%>
				<%	}%>
			<%	}else if(epForm.getUserProfilesTbl()!=null  && epForm.getEpisodeType()!=null && (epForm.getEpisodeType().equalsIgnoreCase("ipd") || epForm.getEpisodeType().equalsIgnoreCase("emg") || epForm.getEpisodeType().equalsIgnoreCase("dac") )){	
					if(epForm.getUserProfilesTbl().getUserName()!=null && !epForm.getUserProfilesTbl().getUserName().equals("")){	%>
						document.getElementById("signOfUser").value		=	'<%=epForm.getUserProfilesTbl().getUserName()%>'+'-';
				<%	}if(epForm.getUserProfilesTbl().getEmpDetailsTbl()!=null){	
						String signoffGenBy	=	util.getDoctorFullName(epForm.getUserProfilesTbl().getEmpDetailsTbl());
						if(signoffGenBy!=null && !signoffGenBy.equals("")){	%>
							document.getElementById("signOfUser").value	=	document.getElementById("signOfUser").value+""+'<%=signoffGenBy%>';
					<%	}	%>
				<%	}%>
			<%	} if(epForm.getMasterBedTbl()!=null){%>
						document.getElementById("bookBedId").value	=	'<%=epForm.getMasterBedTbl().getBedId()%>';
				<%}if(epForm.getEpisodeType().equals("opd") || epForm.getEpisodeType().equals("tc")){%>				  $('#dischargesummaryId').hide();  $('#orderId');  $('#recordDiagnosisId');<%}%>
				  <%  if(epForm!=null && epForm.getEpisodeType()!=null){
					episodeType=epForm.getEpisodeType(); System.out.println("==epi=="+episodeType);
				}  if(epForm!=null && epForm.getStatus()!=null){
					epiStat=epForm.getStatus();	
				}acitbl=(AssignClinicalIconsTbl)util.getObjectWithThreeConditionsforroleId("AssignClinicalIconsTbl","","","masterRoleTbl.roleId",roleId,"masterDivisionTbl.episodeDesc",episodeType);   System.out.println("=list=="+acitbl);%>
				<%if(epForm.getPatientDetailsTbl()!=null) {
					String imagePath=	epForm.getPatientDetailsTbl().getPatientImagePath();		%>
					document.getElementById("patId").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
					document.getElementById("patientId").value				=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
		<%			if(epForm.getPatientDetailsTbl().getMasterTitleTbl()!=null){
						patFullName = epForm.getPatientDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}if(epForm.getPatientDetailsTbl().getFirstName()!=null){
						patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getFirstName();
					}if(epForm.getPatientDetailsTbl().getMiddleName()!=null){
						patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getMiddleName();
					}if(epForm.getPatientDetailsTbl().getLastName()!=null){
						patFullName = patFullName+" "+epForm.getPatientDetailsTbl().getLastName();
					}%>	//Rahiman added here
if(document.getElementById("abhaAddress").innerHTML =='' || document.getElementById("abhaNumber").innerHTML =='' ){
						document.getElementById('adbmM2Prescription').style.display="none";
						document.getElementById('linkAbha').style.display="none"; }else{
						document.getElementById('adbmM2Prescription').style.display="inline-block";
						document.getElementById('linkAbha').style.display="inline-block"; }
<%String abhaName = "";
if(epForm.getPatientDetailsTbl().getFirstName()!=null){
						abhaName = epForm.getPatientDetailsTbl().getFirstName();
					}if(epForm.getPatientDetailsTbl().getMiddleName()!=null){
						abhaName = abhaName+" "+epForm.getPatientDetailsTbl().getMiddleName();
					}if(epForm.getPatientDetailsTbl().getLastName()!=null){
						abhaName = abhaName+" "+epForm.getPatientDetailsTbl().getLastName();
					}%>	
					document.getElementById("abhaName").value="<%=abhaName%>";//Rahiman Ended here
					document.getElementById("patName").innerHTML		=	'<%=patFullName%>';
					updatePatientName(document.getElementById('patName').innerHTML,'patName',33);
		<%			if(epForm.getPatientDetailsTbl().getMobile()!=null){%>
						document.getElementById("phoneNo").value =	'<%=epForm.getPatientDetailsTbl().getMobile()%>';
		<%			}if(epForm.getPatientDetailsTbl().getMasterPatientcategoryTbl() != null && epForm.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()!=null){%>
						document.getElementById("payrCategory").value =	'<%=epForm.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()%>';
						document.getElementById("payrCategory").innerHTML =	'<%=epForm.getPatientDetailsTbl().getMasterPatientcategoryTbl().getPatientCategoryDesc()%>';
		<%			}%>
		<%			if(epForm.getRefDoctor()!=null){%>
						document.getElementById("referalDr").value =	'<%=epForm.getRefDoctor()%>';
		<%			}%>
		<%			if(epForm.getPatientDetailsTbl().getDob() != null) {%>
						if(document.getElementById('encounterStatus').value=='close'){
		<%					if(deptArr1.contains(departIdOfEncounter.toString())){
								String age2 = util.convertDatetoAgeForClosedEncounters(sdf.format(epForm.getPatientDetailsTbl().getDob()),epForm.getGeneratedTime());
								if(age2.equals("")){
									age2 = "0 Days";	}%>
								document.getElementById("years").innerHTML		=	'<%=age2%>';
		<%					}else{
								String str1 = util.convertDatetoAgeForClosedEncounters(sdf.format(epForm.getPatientDetailsTbl().getDob()),epForm.getGeneratedTime());
								if(str1.equals("")){
									str1 = "0 Days";
								}else{
									String[] splited = str1.split("\\s+");
									if(splited.length>=2){
										age1	=	splited[0]+" "+splited[1];
									}else {
										age1	=	"0 Yrs";
									}	
								}%>
								document.getElementById("years").innerHTML		=	'<%=age1%>';
		<%					}%>
						}else{
		<%					if(deptArr1.contains(departIdOfEncounter.toString())){%>
								document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdf.format(epForm.getPatientDetailsTbl().getDob()))%>';
		<%					}else{
								String str1 = util.convertDatetoAge(sdf.format(epForm.getPatientDetailsTbl().getDob()));
								String[] splited = str1.split("\\s+");
								if(splited.length>=2){
									age1	=	splited[0]+" "+splited[1];
								}else {
									age1	=	"0 Yrs";
								}	%>
								document.getElementById("years").innerHTML		=	'<%=age1%>';
		<%					}	%>
						}
						var dateSplit= "<%=epForm.getPatientDetailsTbl().getDob()%>";
								dateSplit = dateSplit.split('-'); //alert(dateSplit[0]);
                                document.getElementById("FullYear").value		=	dateSplit[0];
								document.getElementById("years").innerHTML		=	'<%=age1%>';
		<%			}%>
		<%		if(epForm.getEmpDetailsTblAdmitingDoctor() != null) { 
						String admtngDocName = "";
						if(epForm.getEmpDetailsTblAdmitingDoctor()!=null && epForm.getEmpDetailsTblAdmitingDoctor().getMasterTitleTbl()!=null && epForm.getEmpDetailsTblAdmitingDoctor().getMasterTitleTbl().getTitleDesc()!=null){
							admtngDocName = epForm.getEmpDetailsTblAdmitingDoctor().getMasterTitleTbl().getTitleDesc();
						}if(epForm.getEmpDetailsTblAdmitingDoctor()!=null && epForm.getEmpDetailsTblAdmitingDoctor().getFirstName()!=null){
							admtngDocName = admtngDocName+" "+epForm.getEmpDetailsTblAdmitingDoctor().getFirstName();
						}if(epForm.getEmpDetailsTblAdmitingDoctor()!=null && epForm.getEmpDetailsTblAdmitingDoctor().getMiddleName()!=null){
							admtngDocName = admtngDocName+" "+epForm.getEmpDetailsTblAdmitingDoctor().getMiddleName();
						}if(epForm.getEmpDetailsTblAdmitingDoctor()!=null && epForm.getEmpDetailsTblAdmitingDoctor().getLastName()!=null){
							admtngDocName = admtngDocName+" "+epForm.getEmpDetailsTblAdmitingDoctor().getLastName();
						}%>
						document.getElementById("admittingDoctor").innerHTML		=	'<%=admtngDocName%>';
		<%			}if(epForm.getGeneratedTime()!= null) { %>
						document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv1.format(epForm.getGeneratedTime())%>';
						document.getElementById("admDate").innerHTML				=	'<%=sdfv.format(epForm.getGeneratedTime())%>';
						document.getElementById("admissionDateTime").value		=	'<%=sdfvt.format(epForm.getGeneratedTime())%>';
		<%			}	genderr = epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc();%>
					document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
		<%			if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")){%>
						document.getElementById("femalePatientForBBRow").style.display="table-row";
		<%			}if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
						document.getElementById("bloodGroup").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
						$("select[name='bloodGroupType'] option[value='<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupId()%>']").attr("selected", true);
		<%			}else{  %>
						$("select[name='bloodGroupType'] option[value='']").attr("disabled", false);
		<%			}if(epForm.getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(epForm.getPatientDetailsTbl().getPhotoIdCard());%>
		<%			}else{
					}
				categoryPatient	=	(String)util.getSingleColumnFromTblWithTwoConditions("categoryPat","PatientDetailsTbl","patientId",epForm.getPatientDetailsTbl().getPatientId(),"","");%>
				document.getElementById("categoryPat").innerHTML	 = '<%=categoryPatient%>';
				<%}	%>
				document.getElementById("visit").innerHTML				=	'<%=epForm.getEpisodeId()%>';
				document.getElementById("episodeId").value					=	'<%=epForm.getEpisodeId()%>';
				
				document.getElementById("episodeType").value					=	'<%=epForm.getEpisodeType()%>';
			<%	if(epForm!=null && epForm.getEpisodeType()!=null){%>
					 epType=document.getElementById("episodeType").value;
					if(epType=='ipd' || epType=='emg' || epType=='dac' ){
						document.getElementById("bedNameView").innerHTML			=	'<%=epForm.getBedName()%>';
						document.getElementById("nursingStationView").innerHTML		=	'<%=epForm.getNursingStationName()%>';
					<%	if(epForm.getFinanceDischargeDate()!= null) {
							disDate = epForm.getFinanceDischargeDate();%>
							document.getElementById("dischargeDate").innerHTML	=	'<%=sdfv1.format(epForm.getFinanceDischargeDate())%>';
							document.getElementById("dischargeDateTime").value	=	'<%=sdfvt.format(epForm.getFinanceDischargeDate())%>';
					<%	}if(epForm.getMedDischargeDate()!= null) { %>
							document.getElementById("medDischargeDate").innerHTML	=	'<%=sdfv1.format(epForm.getMedDischargeDate())%>';
							document.getElementById("medDischargeDateTime").value	=	'<%=sdfvt.format(epForm.getMedDischargeDate())%>';
					<%	}	%>
					}
			<%	}%>if(document.getElementById("episodeType").value=='opd' || document.getElementById("episodeType").value=='proc' || document.getElementById("episodeType").value=='hlck' || document.getElementById("episodeType").value=='tc'){
					document.getElementById('adviceAdmissionRow').style.display = "table-row";
					$("select[name='templateId'] option[value='ipNote']").attr("disabled", true);
					$("select[name='templateId'] option[value='dischargeNote']").attr("disabled", true);
				}else{$("select[name='templateId'] option[value='opNote']").attr("disabled", true);
					$("select[name='templateId'] option[value='opFollowUpNote']").attr("disabled", true);
					$("select[name='templateId'] option[value='OPPrescriptionNote']").attr("disabled", true);
					$("select[name='templateId'] option[value='neuroClinicalNote']").attr("disabled", true);
					$("select[name='templateId'] option[value='PrescriptionNote']").attr("disabled", true);
				}
		<%		if(epForm.getEmpDetailsTbl()!=null){
					String doctorName = "";
					if(epForm.getEmpDetailsTbl().getMasterTitleTbl()!=null && epForm.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
						doctorName = epForm.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}if(epForm.getEmpDetailsTbl().getFirstName()!=null){
						doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getFirstName();
					}if(epForm.getEmpDetailsTbl().getMiddleName()!=null){
						doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getMiddleName();
					}if(epForm.getEmpDetailsTbl().getLastName()!=null){
						doctorName = doctorName+" "+epForm.getEmpDetailsTbl().getLastName();
					}%>
					document.getElementById("doctor").innerHTML				=	'<%=doctorName%>';
					updatePatientName(document.getElementById('doctor').innerHTML,'doctor',40);
					document.getElementById("fromDoctorName").value		    =	'<%=doctorName%>'; //document.getElementById("fromDoctorName123").value		    =	'<%=doctorName%>';
				//	document.getElementById("fromDoctorId").value		    =	'<%=epForm.getEmpDetailsTbl().getEmployeeId()%>';
					document.getElementById("fromSpecialityName").value		=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';
					document.getElementById("consDoctorId").value			=	'<%=epForm.getEmpDetailsTbl().getEmployeeId()%>';
					document.getElementById("consDoctorName").value			=	'<%=doctorName%>';
					document.getElementById("orderById").value				=	'<%=epForm.getEmpDetailsTbl().getEmployeeId()%>';
					document.getElementById("orderByName").value			=	'<%=doctorName%>';
					document.getElementById("orderByName").readOnly			=	true;
					document.getElementById("consFeeDocId").value			=	'<%=epForm.getEmpDetailsTbl().getEmployeeId()%>';
					document.getElementById("consFeeDocName").value			=	'<%=doctorName%>';
					document.getElementById("consFeeDocName").readOnly		=	true;
					$("select[name='fromMedicalDiscipline'] option[value='<%= (epForm.getMasterMedicalDisciplineTbl() != null && epForm.getMasterMedicalDisciplineTbl().getMedicalDisciplineId() != null) ? epForm.getMasterMedicalDisciplineTbl().getMedicalDisciplineId() : "" %>']").attr("selected", true);
					$("select[name='fromSpecialityName'] option[value='<%= (epForm.getMasterDepartmentTbl() != null && epForm.getMasterDepartmentTbl().getDeptId() != null) ? epForm.getMasterDepartmentTbl().getDeptId() : "" %>']").attr("selected", true);
					$("select[name='fromDoctorName'] option[value='<%= (epForm.getEmpDetailsTbl() != null && epForm.getEmpDetailsTbl().getEmployeeId() != null) ? epForm.getEmpDetailsTbl().getEmployeeId() : "" %>']").attr("selected", true);
		<%		}if(epForm.getMasterDepartmentTbl()!=null){%>
					document.getElementById("speciality").innerHTML			=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';		
		<%		}%>
				if(epType=='ipd' || epType=='emg' || epType=='dac' ){
					document.getElementById("ipdConsTbl").style.display='table'
				}
		<%	} if(request.getAttribute("patientId") != null) { 
				patientId												=	(String)request.getAttribute("patientId");
			} if(request.getAttribute("linksList")!=null){
				ArrayList linkList=(ArrayList)request.getAttribute("linksList");
				Iterator it=linkList.iterator();
				while(it.hasNext()){
					ClinicalMenusUserAssgnTbl cli=(ClinicalMenusUserAssgnTbl)it.next();
					if(cli.getMasterClinicalMenusTbl().getClinicalMenusDesc().equalsIgnoreCase("Medication Administration Record")){%>
						if(epType=='ipd' || epType=='emg' || epType=='dac' ){ 
							document.getElementById("medAdminChartId").style.display='block';document.getElementById("orderId1").style.display='none'
						} <%			}%> <%} }%>
		<%	if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl()!=null){
				String empTypeId1	=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId().toString();
				if(empTypeId1.equals("1086") || empTypeId1.equals("1106") || empTypeId1.equals("1001")){
					String loginDocName = 	"";
					if(user.getEmpDetailsTbl().getMasterTitleTbl()!=null && user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc()!=null){
						loginDocName 	= 	user.getEmpDetailsTbl().getMasterTitleTbl().getTitleDesc();
					}if(user.getEmpDetailsTbl().getFirstName()!=null){
						loginDocName 	= 	loginDocName+" "+user.getEmpDetailsTbl().getFirstName();
					}if(user.getEmpDetailsTbl().getMiddleName()!=null){
						loginDocName 	= 	loginDocName+" "+user.getEmpDetailsTbl().getMiddleName();
					}if(user.getEmpDetailsTbl().getLastName()!=null){
						loginDocName 	= 	loginDocName+" "+user.getEmpDetailsTbl().getLastName();
					}	%>
					document.getElementById("orderById").value				=	'<%=user.getEmpDetailsTbl().getEmployeeId()%>'
					document.getElementById("orderByName").value			=	'<%=loginDocName%>';
					document.getElementById("orderByName").readOnly			=	true;
			<%	}	
			}	if(request.getAttribute("encounterStatus")!=null && !request.getAttribute("encounterStatus").equals("") && request.getAttribute("encounterStatus").equals("close")){	%>
				document.getElementById('orderRowID').style			=	'display:none';document.getElementById('instructionRowID').style	=	'display:none';document.getElementById('diagnosisRowID').style		=	'display:none';document.getElementById('procedureRowID').style		=	'display:none';document.getElementById('referralRowID').style		=	'display:none';document.getElementById('imageUplodRowID').style	=	'display:none';document.getElementById('allergyRowID').style		=	'display:none';				document.getElementById('recConsultationFee').style	=	'display:none';document.getElementById('transferPracRowID').style	=	'display:none';	document.getElementById("updateVitalBtn").style     =   'display:none';document.getElementById('clearVitalBtn').style      ='display:none';document.getElementById("saveVitalBtn").style     =   'display:none';
			<%	if(disDate!=null && ExpiryDateCheck.dateDifference(disDate)>3){%>					
					document.getElementById('marSave').style			=	'display:none';
			<%	}	}%>var theme = "";
			getActiveProblems();getCurrentMedication();getNotes();getAllergies();getResults();getPendingOrders(); 
			getProcedureDetails();getPreviousEncountersDetails();getPreviousAllergies();getLatestVitals();
			getNursingNotes1();getServiceNotes();getOutSideReports();getPsychiatricNotes();
			if(epType=='ipd'){
				document.getElementById('adviceAdmission').disabled=true;
			}if(epType=='opd' || epType=='diag' || epType=='hlck' || epType=='proc' || epType=='tc' || epType=='rtd'){document.getElementById('dietOrdertbl').style.display='none';}
		//	dietSearchUpdateFun();
			document.getElementById("emrID").value = 'one';
			if((epType == "opd" || epType == "hlck" || epType == "tc" || epType == "proc" || epType == "rtd") && parseInt(document.getElementById("years").innerHTML) <= 18){ //document.getElementById("growthChartId").style.display='block';
			}
			 });
         function MM_openBrWindow(theURL,winName,features) { 
			window.open(theURL,winName,features); 
		}
		var patId ='';$('#extraNotes').live('click', function (event) {
			 patId=document.getElementById('patientId').value;
			var epdId=document.getElementById('episodeId').value;	
			var url='bannerNotes.jsp?patientId='+patId+'&episodeId='+epdId;
					var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		});
		  // Get the patient ID and gender from backend
  var patientValue = '<%= (epForm.getPatientDetailsTbl() != null && epForm.getPatientDetailsTbl().getPatientId() != null) ? epForm.getPatientDetailsTbl().getPatientId() : "" %>';
  var gender = '<%= (epForm.getPatientDetailsTbl() != null && epForm.getPatientDetailsTbl().getMasterGenderTbl() != null) ? epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc() : "" %>';

  if (patientValue) {
    var request1 = new XMLHttpRequest();
    var imageUrl = 'https://<%=ipaddress%>:<%=port%>/Patientimages/' + patientValue + '.jpg';
    
    request1.open("GET", imageUrl, true);
    request1.onload = function() {
      if (request1.status === 200) {
        document.getElementById("photoCard").innerHTML = '<img src="' + imageUrl + '" alt="Photo" height="75" width="80">';
      } else {
        if (gender.toLowerCase() === "female") {
          document.getElementById("photoCard").innerHTML = '<img src="images/femaleImage.jpeg" alt="Photo" height="75" width="80">';
        } else {
          document.getElementById("photoCard").innerHTML = '<img src="images/maleImage.jpeg" alt="Photo" height="75" width="80">';
        }
      }
    };
    request1.onerror = function() {
      // handle error fallback
      if (gender.toLowerCase() === "female") {
        document.getElementById("photoCard").innerHTML = '<img src="images/femaleImage.jpeg" alt="Photo" height="75" width="80">';
      } else {
        document.getElementById("photoCard").innerHTML = '<img src="images/maleImage.jpeg" alt="Photo" height="75" width="80">';
      }
    };
    request1.send();
  }
		function getPreviousAllergies(){
			var str="";
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getAllergies&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
				dataType:"json",
				success: function(data){
					if(data.Allergies.length){ 
						$.each(data.Allergies, function(i,data){
							if(data.noAllergy==""){
								if(data.allergen!="" ){
									    if(str=="" && data.StatusValue!='Close'  ){
												str	= data.allergen;
										}else if(data.StatusValue!='Close'){
											str	= str+", "+data.allergen;
										}else{  } }} });
						if(str!=""){ document.getElementById("allergiesMain").innerHTML	=	str; }else{
							document.getElementById("allergiesMain").innerHTML	=	"NKA"; } } } }); }
		function getLatestVitals(){
			document.getElementById("lowBP").innerHTML = "";document.getElementById("highBP").innerHTML = ""; document.getElementById("heart").innerHTML = "";document.getElementById("tempc").innerHTML = "";document.getElementById("weight").innerHTML = "";document.getElementById("height").innerHTML = "";document.getElementById("resp").innerHTML = "";document.getElementById("spo").innerHTML = "";document.getElementById("bmiVit").innerHTML = "";document.getElementById("vitGenTime").innerHTML = "";
			var j = 0;
			$.ajax({
				type: "POST",				url: "clinicalRecordAjaxAction.do?dispatch=getLatestVitals&patientId="+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value,
				dataType:"json", 
				success: function(data){ 
					if(data.Vitals.length){
						$.each(data.Vitals, function(i,data){
							if(data.bps!="" && document.getElementById("lowBP").innerHTML==""){
								document.getElementById("lowBP").innerHTML=data.bps;
								j++;
							}if(data.bpd!="" && document.getElementById("highBP").innerHTML==""){
								document.getElementById("highBP").innerHTML=data.bpd;
								j++;
							}if(data.heart!="" && document.getElementById("heart").innerHTML==""){
								document.getElementById("heart").innerHTML=data.heart;
								j++;
							}if(data.tempc!="" && document.getElementById("tempc").innerHTML==""){
								document.getElementById("tempc").innerHTML=data.tempc;
								j++;
							}if(data.weight!="" && document.getElementById("weight").innerHTML==""){
								document.getElementById("weight").innerHTML=data.weight;
								j++;
							}if(data.height!="" && document.getElementById("height").innerHTML==""){
								document.getElementById("height").innerHTML=data.height;
								j++;
							}if(data.resp!="" && document.getElementById("resp").innerHTML==""){
								document.getElementById("resp").innerHTML=data.resp;
								j++;
							}if(data.spo!="" && document.getElementById("spo").innerHTML==""){
								document.getElementById("spo").innerHTML=data.spo;
								j++;
							}if(data.bmi!="" && document.getElementById("bmiVit").innerHTML==""){
								document.getElementById("bmiVit").innerHTML=data.bmi;
								j++;
							}if(data.genTime!="" && document.getElementById("vitGenTime").innerHTML==""){
								document.getElementById("vitGenTime").innerHTML=data.genTime;
							}if(j>=9){
								return false; } }); 	} } });	 }	
		$('#orderByResetBtn').live('click', function (event) {
			document.getElementById('orderById').value="";document.getElementById('orderByName').value="";document.getElementById('orderByName').readOnly=false;
		});
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#orderByName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchDoctorsForOrderingInClinicalRecord",
				select: function( event, ui ) {
					$( "#orderByName" ).val( ui.item.name);
					$( "#orderById" ).val( ui.item.id);
					document.getElementById("orderByName").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("orderByName").value='';
						document.getElementById("orderById").value='';
						return false;
					}else{
						document.getElementById("orderByName").readOnly=true; } }
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (validOptions[i]==(this.value.slice(-1))) {
						isValid = true; } }
				if (isValid) {
					this.value = previousValue
				} else {
					previousValue = this.value;
				}
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.name +"</a>" )
				.appendTo( ul ); }; });	
		function resetServiceValue(){
		document.getElementById("dietName").value="";
		document.getElementById("dietName").readOnly=false;
			document.getElementById('serviceId').value="";
			document.getElementById('serviceName').value="";
			document.getElementById('serviceName').readOnly=false;
			$( "#dietName" ).val("");$( "#dietType1" ).val("");$( "#dietType2" ).val("");$( "#dietType3" ).val("");$( "#dietType4" ).val("");$( "#dietType5" ).val("");$( "#dietIds" ).val("");
		}
		function bloodBankClear(){
			document.getElementById('bloodBankServiceId').value="";document.getElementById('bloodBankServiceName').value="";document.getElementById('bloodBankServiceName').readOnly=false;
		}	
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#serviceName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchServicesForClinicalRecord",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#serviceName" ).val( ui.item.matName);
					$( "#serviceId" ).val( ui.item.matId);
					document.getElementById("serviceName").readOnly=true;
					<%if(epForm.getMedDischargeDate()!=null && !epForm.getMedDischargeDate().equals("")){%>
                 alert("You are unable to order the Medicine/Service because the medical/Services discharge for this patient has been completed.");
				document.getElementById("serviceName").value='';
					<%}else{%>
					  getServicePriceandUOM();
					<%}%>
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("serviceName").value='';
						document.getElementById("serviceId").value='';
						return false; }else{
						document.getElementById("serviceName").readOnly=true; } }
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (validOptions[i]==(this.value.slice(-1))) {
						isValid = true; } }
				if (isValid) {
					this.value = previousValue } else { previousValue = this.value; }
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.matName +"=>"+item.matGrpName+"=>"+item.matDeptName+"</a>" )
				.appendTo( ul );
			};	
		});	
		function getServicePriceandUOMForDiet() { 
			$('.emd span').remove();
			$('#bloodGroupType').removeClass("input_field_mdropdown validate[required]");
			if(document.getElementById("patientId").value==""){
				alert("select Patient ID");
				resetServiceValue();
				return false;
			} 
			var str			=	document.getElementById('dietName').value;
			if(str == "") {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Clinical Record', 
					message:  'Diet Name Should Not Be Empty', 
					timeout:   2000 
				}); return false;
			}else{document.getElementById('dietOrderGrid').style.display='table'; //resetServiceValue(); 
			} }function getServicePriceandUOM() {
			$('.emd span').remove();
			$('#bloodGroupType').removeClass("input_field_mdropdown validate[required]");
			if(document.getElementById("patientId").value==""){
				alert("select Patient ID");
				resetServiceValue();
				return false;} 
			var str			=	document.getElementById('serviceId').value;
			if(str == "") {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Clinical Record', 
					message:  'Select Service', 
					timeout:   2000 
				});return false;}
			var epType=document.getElementById("episodeType").value;
			if(str=='CHHC0000059' && (epType=='ipd' || epType=='emg' || epType=='dac')){
				getHelthCheckPriceForClinical(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
			}else {if(str=='CHHC0000059'){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Clinical Record', 
						message:  'This Service Cannot be Added For this Episode Type', 
						timeout:   2000 
					});return false;}else{
					getServicePriceMatrix(str,"","","",$('#patientId').val(),$('#episodeId').val(),"",""); }}}
		function getRadioServicePriceandUOM() {
			if(document.getElementById("patientId").value==""){
				alert("select Patient ID");
				resetRadioTheraphyServiceValue();
				return false;} 
			var str			=	document.getElementById('radioTheraphyserviceId').value;
			if(str == "") {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Clinical Record', 
					message:  'Select Service', 
					timeout:   2000 
				});return false;}
			var epType=document.getElementById("episodeType").value;
			if((epType=='ipd' || epType=='emg' || epType=='dac')){
				getHelthCheckPriceForClinical1(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
			}else {
				if(str=='CHHC0000059'){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Clinical Record', 
						message:  'This Service Cannot be Added For this Episode Type', 
						timeout:   2000 
					});return false;}else{
					getRadioServicePrice(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
				}}}	function getServicePriceForBloodBank() {
			var str = document.getElementById('bloodBankServiceId').value;
			if(str == "") {
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Clinical Record', 
					message:  'Select Service', 
					timeout:   2000 
				});
				return false;
			}
			addRowForBloodBank(str,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
			$('.emd span').remove();
			$('.emd').append("<span class='mandatory'>*</span>");
			$('#bloodGroupType').addClass("input_field_mdropdown validate[required]");
		}
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#drugs" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchDrugs&episodeId="+document.getElementById("episodeType").value+"",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});	
				  return false 
				  },
				select: function( event, ui ) {
					$( "#drugs" ).val( ui.item.name);
					$( "#drugsID" ).val( ui.item.id);
					checkDrugForOrder(ui.item);
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("drugs").value='';
						return false; }else{
						document.getElementById("drugs").readOnly=true; } }
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (validOptions[i]==(this.value.slice(-1))) {
						isValid = true;
					}
				}
				if (isValid) {
					this.value = previousValue
				} else {
					previousValue = this.value;
				}
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.name +"-"+item.Qty +"</a>")
				.appendTo( ul );											
			};
			$('.emd span').remove();
			$('#bloodGroupType').removeClass("input_field_mdropdown validate[required]");
		});	
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#Consumabledrugs" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchConsumableDrugs",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#Consumabledrugs" ).val( ui.item.name);
					$( "#drugsID1" ).val( ui.item.id);
					checkDrugForOrder1(ui.item);
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("Consumabledrugs").value='';
						return false;
					}else{
						document.getElementById("Consumabledrugs").readOnly=true;
					}
				}
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (validOptions[i]==(this.value.slice(-1))) {
						isValid = true;
					}
				}
				if (isValid) {
					this.value = previousValue
				} else {
					previousValue = this.value;
				}
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.name +"</a>" )
				.appendTo( ul );											
			};
			$('.emd span').remove();
			$('#bloodGroupType').removeClass("input_field_mdropdown validate[required]");
		});	
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#radioTheraphyserviceName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchRadiotheraphy",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#radioTheraphyserviceName" ).val( ui.item.matName);
					$( "#radioTheraphyserviceId" ).val( ui.item.matId);
					document.getElementById("radioTheraphyserviceName").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("radioTheraphyserviceName").value='';document.getElementById("radioTheraphyserviceId").value='';
						return false;
					}else{document.getElementById("radioTheraphyserviceName").readOnly=true;}
				}
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (validOptions[i]==(this.value.slice(-1))) {
						isValid = true;
					}
				}
				if (isValid) {
					this.value = previousValue
				} else {
					previousValue = this.value;
				}
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.matName +"=>"+item.matGrpName+"=>"+item.matDeptName+"</a>" )
				.appendTo( ul );
			};	
		});
		function resetRadioTheraphyServiceValue(){
			document.getElementById('radioTheraphyserviceId').value="";document.getElementById('radioTheraphyserviceName').value="";document.getElementById('radioTheraphyserviceName').readOnly=false;
		}
		function resetDrugValue(){
			document.getElementById('drugsID').value="";document.getElementById('drugs').value="";document.getElementById('drugs').readOnly=false;
		}
		function ConsumableResetDrugValue(){
			document.getElementById('drugsID1').value="";document.getElementById('Consumabledrugs').value="";document.getElementById('Consumabledrugs').readOnly=false;
		}
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#bloodBankServiceName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchServicesForBloodBank",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
					$( "#bloodBankServiceName" ).val( ui.item.matName);
					$( "#bloodBankServiceId" ).val( ui.item.matId);
					document.getElementById("bloodBankServiceName").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("bloodBankServiceName").value='';document.getElementById("bloodBankServiceId").value='';
						return false;
					}else{document.getElementById("bloodBankServiceName").readOnly=true;}
				}
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (validOptions[i]==(this.value.slice(-1))) {
						isValid = true;
					}
				}
				if (isValid) {
					this.value = previousValue
				} else {
					previousValue = this.value;
				}
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.matName+"</a>" )
				.appendTo( ul );
				
			};	
		});
		function removeTimeValidation(it){
			if(document.getElementById('buildMar'+it).checked){
				$('#startTime'+it).addClass("validate[required]");
				document.getElementById('startTime'+it).disabled=false;
			}else{
				$('#startTime'+it).removeClass("validate[required]");
				$("#orderForm").validationEngine("hide");
				document.getElementById('startTime'+it).value="";document.getElementById('startTime'+it).disabled=true;
			}
		}
		function removeRadioTimeValidation(it){
			if(document.getElementById('buildMar'+it).checked){
				$('#startTime'+it).addClass("validate[required]");
				document.getElementById('startTime'+it).disabled=false;
			}else{
				$('#startTime'+it).removeClass("validate[required]");
				$("#radioTheraphyForm").validationEngine("hide");
				document.getElementById('startTime'+it).value="";document.getElementById('startTime'+it).disabled=true;
			}
		}
		function dynamicTimeForDrug(num){
			$('#startTime'+num).timepicker();
		}
		function changeAutoCompleteSource(val) {var epdType1	=	document.getElementById('episodeType').value;
			if(val) {
				$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchFavDrugs&epdType1="+epdType1+"" );
				document.getElementById("favImage").value	=	"1";
			} else {
				$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchDrugs" );
				document.getElementById("favImage").value	=	"0";
			}
		}
		function checkDosage(val,i) {
			var dUom	=	'durationUom'+i;
			var uom 	= 	'duration'+i;
			var dsgQty;
			if(document.getElementById("episodeType").value=='ipd'){
				dsgQty = 'dsgQtyIP'+i;
			}else{
				dsgQty = 'dsgQty'+i;
			}
			var duration = 'duration'+i;
			if(val == "SOS"|| val == "STAT") {
				$("select[name='"+dUom+"'] option[value='Day(s)']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", true);
				if(val == "STAT") {
					$("select[name='"+uom+"'] option[value='1']").attr("selected", true);
					$("select[name='"+uom+"'] option[value!='1']").attr("disabled", true);
					if(document.getElementById("episodeType").value=='ipd'){
					 	getTotalQuantityDynamicallyIPD(i,document.getElementById('dsgQtyIP' + i).value);
					}else{
						getTotalQuantityDynamically(i);
					}
					$("select[name='"+dsgQty+"'] option[value='1']").attr("selected", true);
					 
				} else {
					 $("select[name='"+uom+"'] option[value!='1']").attr("disabled", false);
				}
			} else if(val == "HS") {
				$("select[name='"+uom+"'] option[value!='1']").attr("disabled", false); 
				$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", false);
			} else if(val == "ADVBYDOC"){
				$("select[name='"+duration+"'] option[value!='1']").attr("disabled", false);
				$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", true);
				$('#predescription'+i).addClass("validate[required]");
			} else if(val== "OD" || val== "BD" || val== "TD" || val== "QD"){
				$("select[name='"+duration+"'] option[value!='1']").attr("disabled", false);
			}else{
				$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
				$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", false);
			}
			calQuantity(val,i);
		}
		function calQuantity(val,i) {
			var dUom		=	document.getElementById('durationUom'+i).value;
			var uom 		= 	document.getElementById('duration'+i).value;
			var dosage 		=	document.getElementById('dosages'+i).value;
			var calDosage 	= 	0;
			var calDUom		=	0;
			if(dosage != "") {  
				if(dosage == "OD") {
					calDosage 	= 	1;
				} else if(dosage == "BD") {
					calDosage 	= 	2;
				} else if(dosage == "TD") {
					calDosage 	= 	3;
				} else if(dosage == "QD") {
					calDosage 	= 	4;
				} else if(dosage == "HS") {
					calDosage 	= 	1;
				} else if(dosage == "SOS") {
					calDosage 	= 	1;
				} else if(dosage == "STAT") {
					calDosage 	= 	1;
				} else if(dosage == "ADVBYDOC") {
					calDosage 	= 	1;
				}
				if(dUom != "") {
					if(dUom == "Day(s)") {
						calDUom = 	1;
					} else if(dUom == "Week(s)") {
						calDUom = 	7;
					} else if(dUom == "Month(s)") {
						calDUom = 	30;
					} else if(dUom == "Year(s)") {
						calDUom = 	365;
					}
					if(uom != 0) {
						document.getElementById('hQuantity'+i).value= Number(calDosage) * Number(calDUom) * Number(uom);
					}
				}
			}									
		}
			function openCovidCheckListNote(id,count,patId,tempDesc){
			var epdId=document.getElementById('episodeId').value;
			var jqxhr = $.post("ClinicalRecordDBAction.do?dispatch=saveCoviCheckListForPdf&patientId="+patId+"&episodeId="+epdId, $( "#clinicalForm" ).serialize(),{type: "data",success: function (data) {
					 }	})
						.done(function(responseText) { 
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Covid Screen Checklist', 
								message:  responseText, 
								timeout:   4000 
							});
							
						})
			printFilePdfNote3(epdId);
		}
		function openAncNote(id,count,patId,tempDesc){
			var epdId=document.getElementById('episodeId').value;
			var jqxhr = $.post("clinicalAncNoteAction.do?dispatch=printBill&patientId="+patId+"&episodeId="+epdId, $( "#AncNoteForm" ).serialize(),{type: "data",success: function (data) {}	})
						.done(function(responseText) { 
							 console.log(responseText);printFilePdfNote4(responseText);
						})}
		function printFilePdfNote4(printName){
			window.open("Prints/"+printName+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		}
		
		function printFilePdfNote3(epId){
			window.open("Prints/"+"CovidScreenChecklist_"+epId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		}
		function openNotesSFS(id,count,patId,tempDesc){
			var url='openNotesSFS.jsp?patientId='+patId+'&templateCount='+count+'&templateId='+id+'&desc='+tempDesc;
			window.open(url,'_blank','scrollbars=yes,width:1300height:650;');
		}function openDischargeNoteSFS(){
			var url='showclinicalRecordAction.do?dispatch=showClinicalRecord&patientId='+document.getElementById('patientId').value+'&tatId='+document.getElementById('tatId').value+'&episodeId='+document.getElementById('episodeId').value+'&epdType='+document.getElementById('episodeType').value+'&consDocId='+document.getElementById('consDoctorId').value+'&consDocName='+document.getElementById('consDoctorName').value+'&templateId=dischargeNote&encounterStatus='+document.getElementById('encounterStatus').value+'&medDisDate='+document.getElementById('medDischargeDateTime').value+'&disDateTime='+document.getElementById('dischargeDateTime').value;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openMealPlanNoteSFS(){
			var url='mealPlan.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
			window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function openRylesTubeFeedNoteSFS(){
			var url='rylesTubeFeedNote.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
			window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function openPhysiotherapyNoteSFS(){ 
			var url='physiotherapyNote.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
			window.open(url,'new','status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		let childWindow = null;

       function openvitalsSFS() {
    if (childWindow && !childWindow.closed) { childWindow.focus(); return;   }
    url = 'vitalsABDM.jsp?patientId=' + document.getElementById('patientId').value + '&episodeId=' + document.getElementById('episodeId').value;
    childWindow = window.open(url, '', 'width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
      }function openOPFollowUpNoteSFS(id,tatId){
			var url='showclinicalRecordAction.do?dispatch=showClinicalRecord&patientId='+document.getElementById('patientId').value+'&tatId='+tatId+'&episodeId='+document.getElementById('episodeId').value+'&epdType='+document.getElementById('episodeType').value+'&consDocId='+document.getElementById('consDoctorId').value+'&consDocName='+document.getElementById('consDoctorName').value+'&templateId=opFollowUpNote&encounterStatus='+document.getElementById('encounterStatus').value+'&medDisDate='+document.getElementById('medDischargeDateTime').value+'&disDateTime='+document.getElementById('dischargeDateTime').value+'&opFollowUpNoteId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openOPPrescriptionNoteSFS(id,tatId){
			var url='showclinicalRecordAction.do?dispatch=showClinicalRecord&patientId='+document.getElementById('patientId').value+'&tatId='+tatId+'&episodeId='+document.getElementById('episodeId').value+'&epdType='+document.getElementById('episodeType').value+'&consDocId='+document.getElementById('consDoctorId').value+'&consDocName='+document.getElementById('consDoctorName').value+'&templateId=opFollowUpNote&encounterStatus='+document.getElementById('encounterStatus').value+'&medDisDate='+document.getElementById('medDischargeDateTime').value+'&disDateTime='+document.getElementById('dischargeDateTime').value+'&PrescriptionNoteId='+id+'&icon';
			var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
		}function openOPFollowUpNoteSFSFromSearchNotes(id){
			var url='showclinicalRecordAction.do?dispatch=showClinicalRecord&patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&epdType='+document.getElementById('episodeType').value+'&consDocId='+document.getElementById('consDoctorId').value+'&consDocName='+document.getElementById('consDoctorName').value+'&templateId=opFollowUpNote&encounterStatus='+document.getElementById('encounterStatus').value+'&medDisDate='+document.getElementById('medDischargeDateTime').value+'&disDateTime='+document.getElementById('dischargeDateTime').value+'&opFollowUpNoteId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openPreOpNotesSFS(id){
			var url='otSurgeonWorkListAction.do?dispatch=displayPreOperativeNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openPostOpNotesSFS(id){
			var url='otSurgeonWorkListAction.do?dispatch=displayPostOperativeNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openSurgeonNotesSFS(id,generatedBy){
			var url='otSurgeonWorkListAction.do?dispatch=displaySurgeonNotes&otWorklistId='+id+'&generatedBy='+generatedBy;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function clinicalNotesSFS(tatId){
			var url='clinicalPrintSFS.jsp?opdTatID='+tatId;
			window.open(url,'_blank','scrollbars=yes,width:1300,height:650;');
		}function clinicalNotesPrintPreviewSFS(id){
			var url='clinicalPrintPreview.jsp?tatId='+id;
			window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openPostAnesthesiaNotesSFS(id){
			var url='otAnesWorkListAction.do?dispatch=displayPostAnesthesiaNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openPreAnesthesiaNotesSFS(id){
			var url='preAnaesthesiaWLAction.do?dispatch=displayPreAnesNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openIntraOpAnesthesiaNotesSFS(id){
			var url='otAnesWorkListAction.do?dispatch=displayIntraOpAnesthesiaNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openPreOPNurseNotesSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displayPreOpNursingNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openPostOPNurseNotesSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displayPostOpNursingNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openIntraOpNurseNotesSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displayIntraOpNursingNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openSurgerySafetyNotesSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displaySurgicalSafetyCheckList&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openPostOPCheckListNotesSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displayPostOpCheckList&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openAldreteScoreNotesSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displayAldreteScore&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openPreOPCheckListSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displayPreOpCheckList&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function openSwabCountFormSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displaySwabCount&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}function psychiatricHamiltonAnxietyNote(){/*Hamilton Anxiety Note */
			var url='hamiltonRatingScale.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function adultSelfReportsNote(){/*Adult Self Reports Note*/
			var url='adultSelfReportScale.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function ageingMaleNote(){/* Ageing Male Note */
			var url='ageingMaleSymptomsQuestionnaire.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function zungSelfNote(){ /* Zung Self Note */
			var url='zungSelfDepressionScale.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function hamiltonDepressionRatingNote(){ /* Hamilton Depression Rating Note */
			var url='hamiltonDepressionRating.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function alcoholTestNote(){/* Alcohol Test Note */
			var url='alcoholTestSelf.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function clinicalOpiateNote(){/* Clinical Opiate Note */
			var url='clinicalOpiate.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function barnessNote(){/* Barness Note */
			var url='barnessAkathisia.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function clinicalGlobalNote(){/* Clinical Global Note */
			var url='clinicalGlobalImpression.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function liebowitzNote(){/* liebowitz Note */
			var url='liebowitzSocialPhobia.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function folsteinNote(){/* folstein Note */
			var url='folsteinMiniMental.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function youngManiaNote(){/* Young Mania Note */
			var url='youngManiaRatingScale.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function montgomeryNote(){/* Montgomery Note */
			var url='mantgomeryAsbergDepRating.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function briefPsychiatricNote(){/* Brief Psychiatric Note */
			var url='briefPsychiatricRating.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function yaleBrownNote(){/* Yale Brown Note */
			var url='yaleBrownObsessionCompulsive.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function cognitiveFabNote(){/* Cognitive Fab Note */
			var url='cognitiveFabAtBedside.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function simpsonAngusNote(){/* Simpson Angus Note */
			var url='simpsonAngusExtraPyramidal.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function bISBASScalesNote(){/* BIS BAS Scales Note */
			var url='behavioralApproachSystem.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function abnormalInvoluntaryNote(){/* Abnormal Involuntary Note */
			var url='abnormalInvoluntaryMovement.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function montrealCognitiveNote(){/* Montreal Cognitive Note */
			var url='montrealCognitiveAssessment.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}function internationalHIVNote(){/* International HIV Note */
			var url='internationalHivDementia.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function getResults(){
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getResults&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
				dataType:"json",
				success: function(data){
					$('#resultsTbl').empty();
					if(data.Results.length){
						$.each(data.Results, function(key,val){	
							if(val.servGroupName =='Lab Services'){
								k="<tr><td colspan='5' class='COLUMNHEADERCENTERICONS14'>"+val.servGroupName+"</td></tr>"
								$("#resultsTbl").append(k);
								k="";
								var grp="";
								var dates="";
								$.each(val["servArray"], function(ke, va){
									if(dates=="" || dates!=va.date){
										dates=va.date;
										k="<tr><td colspan='3' ><center><b>"+va.date+"</b></center></td></tr>";
										$("#resultsTbl").append(k);
										k="";
									}
									if(grp=="" || grp!=va.testGrpName){
										grp=	va.testGrpName;
										if(va.testGrpName!=""){
											k="<tr><td colSpan='3'><b>"+va.testGrpName+"</b></td><td colSpan='2'><b>"+va.time+"</b></td></tr>"
										}else{
											k="<tr><td colSpan='4'><b>"+va.testGrpName+"</b></td><td></td></tr>"
										}
										$("#resultsTbl").append(k);
										k="";
									}else{
										k="<tr><td></td></tr>"
										$("#resultsTbl").append(k);
										k="";
									}
									if(va.testGrpName!=""){
										if(va.prefix=='H' || va.prefix=='HA'){
											if(va.resultType=='Template'){
												k="<tr><td width=5%><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td></tr>"
											}else if(va.resultType=='Editor'){
												k="<tr><td width=5%><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td></tr>"
											}else if(va.resultType=='Fixed'){
												k="<tr><td width=5%><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td>"+va.result+"</td><td></td><td></td></tr>"
											}else{
												k="<tr><td width=5%><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td width=45%>"+va.testDesc+"</td><td width=50%>"+va.result+"</td><td width=2%><img src=images/highValue_icon.gif></td><td width=2%><a href=javascript:graphSFS('"+va.episodeId+"','"+va.testId+"') title=Graph><img src=images/graph_icon.gif></a></td></tr>"
											}
										}else if(va.prefix=='L' || va.prefix=='LA'){
											if(va.resultType=='Template'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td><td></td><td></td></tr>"
											}else if(va.resultType=='Editor'){
												k="<tr><td width=5%><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td></tr>"
											}else if(va.resultType=='Fixed'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td>"+va.result+"</td><td></td><td></td></tr>"
											}else{
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td width=45%>"+va.testDesc+"</td><td width=50%>"+va.result+"</td><td width=2%><img src=images/lowValue_icon.gif></td><td width=2%><a href=javascript:graphSFS('"+va.episodeId+"','"+va.testId+"') title=Graph><img src=images/graph_icon.gif></a></td></tr>"
											}
										}else{
											if(va.resultType=='Template'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td><td></td><td></td></tr>"
											}else if(va.resultType=='Editor'){
												k="<tr><td width=5%><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td></tr>"
											}else if(va.resultType=='Fixed'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td>"+va.result+"</td><td></td><td></td></tr>"
											}else{
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td width=45%>"+va.testDesc+"</td><td width=50%>"+va.result+"</td><td width=2%><img src=images/rightValue_icon.gif></td><td width=2%><a href=javascript:graphSFS('"+va.episodeId+"','"+va.testId+"') title=Graph><img src=images/graph_icon.gif></a></td></tr>"
											}
										}
										$("#resultsTbl").append(k);
										k="";
										if(va.resultType=='Template' || va.resultType=='Editor' || va.resultType=='Fixed'){
											k="<tr id="+va.labResultId+" style=display:none><td colSpan='5' class=gridData>Reported By :"+va.reportedBy+" <br/>Patient Class:"+va.patientType+"</td></tr>";
										}else{
											k="<tr id="+va.labResultId+" style=display:none><td colSpan='5' class=gridData>Normal Range :"+va.range+" <br/> Reported By :"+va.reportedBy+" <br/>Patient Class:"+va.patientType+"</td></tr>";
										}
										$("#resultsTbl").append(k);
										k="";
									}else{
										if(va.prefix=='H' || va.prefix=='HA'){
											if(va.resultType=='Template'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'><b>"+va.testDesc+"</b></td><td>"+va.time+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td></tr>"
											}else if(va.resultType=='Editor'){
												k="<tr><td width=5%><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td></tr>"
											}else if(va.resultType=='Fixed'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'><b>"+va.testDesc+"</b></td><td>"+va.time+"</td><td>"+va.result+"</td><td></td><td></td></tr>"
											}else{
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td width=45%><b>"+va.testDesc+"</b></td><td>"+va.time+"</td><td width=50%>"+va.result+"</td><td width=2%><img src=images/highValue_icon.gif></td><td width=2%><a href=javascript:graphSFS('"+va.episodeId+"','"+va.testId+"') title=Graph><img src=images/graph_icon.gif></a></td></tr>"
											}
										}else if(va.prefix=='L' || va.prefix=='LA'){
											if(va.resultType=='Template'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'><b>"+va.testDesc+"</b></td><td>"+va.time+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td><td></td><td></td></tr>"
											}else if(va.resultType=='Editor'){
												k="<tr><td width=5%><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td></tr>"
											}else if(va.resultType=='Fixed'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'><b>"+va.testDesc+"</b></td><td>"+va.time+"</td><td>"+va.result+"</td><td></td><td></td></tr>"
											}else{
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td width=45%><b>"+va.testDesc+"</b></td><td>"+va.time+"</td><td width=50%>"+va.result+"</td><td width=2%><img src=images/lowValue_icon.gif></td><td width=2%><a href=javascript:graphSFS('"+va.episodeId+"','"+va.testId+"') title=Graph><img src=images/graph_icon.gif></a></td></tr>"
											}	
										}else {
											if(va.resultType=='Template'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'><b>"+va.testDesc+"</b></td><td>"+va.time+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td><td></td><td></td></tr>"
											}else if(va.resultType=='Editor'){
												k="<tr><td width=5%><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='3'>"+va.testDesc+"</td><td><a href=javascript:labTemplateResult('"+va.labResultId+"')><img src=images/flow_text.gif></a></td></tr>"
											}else if(va.resultType=='Fixed'){
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td colspan='2'><b>"+va.testDesc+"</b></td><td>"+va.time+"</td><td>"+va.result+"</td><td></td><td></td></tr>"
											}else{
												k="<tr><td><a href=javascript:displayRow('"+va.labResultId+"') ><img id=plus src=images/icon_plus.jpg></a></td><td width=45%><b>"+va.testDesc+"</b></td><td>"+va.time+"</td><td width=50%>"+va.result+"</td><td width=2%><img src=images/rightValue_icon.gif></td><td width=2%><a href=javascript:graphSFS('"+va.episodeId+"','"+va.testId+"') title=Graph><img src=images/graph_icon.gif></a></td></tr>"
											}
										}
										$("#resultsTbl").append(k);
										k="";
										if(va.resultType=='Template' || va.resultType=='Editor' || va.resultType=='Fixed'){
											k="<tr id="+va.labResultId+" style=display:none><td colSpan='5' class=gridData>Reported By :"+va.reportedBy+" <br/> Patient Class:"+va.patientType+"</td></tr>";
										}else{
											k="<tr id="+va.labResultId+" style=display:none><td colSpan='5' class=gridData>Normal Range :"+va.range+" <br/> Reported By :"+va.reportedBy+" <br/> Patient Class:"+va.patientType+"</td></tr>";
										}
										$("#resultsTbl").append(k);
										k="";
									}	
								});
							}else if(val.servGroupName =='RADIOLOGY'){
								k="<tr><td colspan='5' class='COLUMNHEADERCENTERICONS14'>"+val.servGroupName+"</td></tr>"
								$("#resultsTbl").append(k);
								k="";
								$.each(val["servArray"], function(ke, va){
									if(va.pageId == 'Verified'){
										k="<tr><td></td><td>"+va.service+"</td><td><b>"+va.date+"</b></td><td><a id=="+va.serviceId+" onclick=radilogySFS('"+va.patResultId+"')><img src=images/radiology_icon.png></a></td><td><a href=javascript:radResult('"+va.serviceId+"')><img src=images/radiologyResult_icon.png></a><div id=rad123 class='"+va.patResultId+"' style=display:none>'"+va.result+"'</div></td></tr>";
									}else{
									k="<tr><td></td><td>"+va.service+"</td><td><b>"+va.date+"</b></td><td><a   id="+va.serviceId+" onclick=radilogySFS('"+va.serviceId+"')><img src=images/radiology_icon.png></a></td><td><a href=javascript:radResult('"+va.serviceId+"')><img src=images/radiologyResult_icon.png></td></tr>";
									}
									$("#resultsTbl").append(k);
									k="";
								});
							}else if(val.servGroupName =='CARDIOLOGY'){
								k="<tr><td colspan='5' class='COLUMNHEADERCENTERICONS14'>"+val.servGroupName+"</td></tr>"
								$("#resultsTbl").append(k);
								k="";
								$.each(val["servArray"], function(ke, va){
									k="<tr><td></td><td>"+va.service+"</td><td><b>"+va.date+"</b></td><td><a href=javascript:cardiologyResult('"+va.cardId+"','"+va.servId+"')><img src=images/radiologyResult_icon.png></a><div id=rad123 class='"+va.cardId+"' style=display:none>'"+va.result+"'</div></td></tr>";
									$("#resultsTbl").append(k);
									k="";
								});
							}else if(val.servGroupName =='Endoscopy'){
								k="<tr><td colspan='5' class='COLUMNHEADERCENTERICONS14'>"+val.servGroupName+"</td></tr>"
								$("#resultsTbl").append(k);
								k="";
								$.each(val["servArray"], function(ke, va){
									k="<tr><td></td><td>"+va.service+"</td><td><b>"+va.date+"</b></td></tr>";
									$("#resultsTbl").append(k);
									k="";
								});
							}else if(val.servGroupName =='ENT'){
								k="<tr><td colspan='5' class='COLUMNHEADERCENTERICONS14'>"+val.servGroupName+"</td></tr>"
								$("#resultsTbl").append(k);
								k="";
								$.each(val["servArray"], function(ke, va){
									k="<tr><td></td><td>"+va.service+"</td><td><b>"+va.date+"</b></td></tr>";
									$("#resultsTbl").append(k);
									k="";
								});
							}else if(val.servGroupName =='Nuclear Medicine'){
								k="<tr><td colspan='5' class='COLUMNHEADERCENTERICONS14'>"+val.servGroupName+"</td></tr>"
								$("#resultsTbl").append(k);
								k="";
								$.each(val["servArray"], function(ke, va){
									if(va.pageId == 'Verified'){
										k="<tr><td></td><td>"+va.service+"</td><td><b>"+va.date+"</b></td><td><a href=javascript:nuclearMdSFS('"+va.patResultId+"')><img src=images/radiology_icon.png></a></td><td><a href=javascript:radResult('"+va.patResultId+"')><img src=images/radiologyResult_icon.png></a><div id=rad123 class='"+va.patResultId+"' style=display:none>'"+va.result+"'</div></td></tr>";
									}else{
										k="<tr><td></td><td>"+va.service+"</td><td><b>"+va.date+"</b></td><td><a href=javascript:nuclearMdSFS('"+va.patResultId+"')><img src=images/radiology_icon.png></a></td><td><img src=images/radiologyResult_icon.png></td></tr>";
									}
									$("#resultsTbl").append(k);
									k="";
								});
							}
							else{
								k="<tr><td colspan='5' class='COLUMNHEADERCENTERICONS14'>"+val.servGroupName+"</td></tr>"
								$("#resultsTbl").append(k);
								k="";
								$.each(val["servArray"], function(ke, va){
									k="<tr><td></td><td>"+va.service+"</td><td><b>"+va.date+"</b></td><td><img src=images/flow_text.gif></td></tr>";
									$("#resultsTbl").append(k);
									k="";
								});
							}
						});
					}
				}
			});
		}
		function displayRow(result){
			var res='#'+result
			$(res).toggle();
		}
		function graphSFS(episodeId,testId){
			var url='graphSFS.jsp?episodeId='+episodeId+'&testId='+testId;
			window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function radilogySFS(value){
			value = value;
			var url='ie:http://191.191.192.1/Launch_Viewer.asp?Username=hisuser&Password=hisuser&AccessionNumber='+value;
			$("#"+value).attr("href", url);
		}
		function radResult(value){
			var url="doctorWorkListAction.do?dispatch=getRadiologyResult&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value+"&id="+value;
			var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:600; dialogLeft:150px; dialogTop:70px;');
		}
		function labTemplateResult(labResultId){
			var url="doctorWorkListAction.do?dispatch=getLabTemplateResult&resultId="+labResultId;
			var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:600; dialogLeft:150px; dialogTop:70px;');
		}
		function cardiologyResult(result,servId){
			var url="doctorWorkListAction.do?dispatch=getCardiologyResult&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value+"&cardId="+result+"&servId="+servId;
			var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:600; dialogLeft:150px; dialogTop:70px;');
		}
		$('#resultsView').live('click', function (event) {
			var url='resultsFullView.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
			var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:600; dialogLeft:150px; dialogTop:70px;');
		});
		$('#labResultsTreeView').live('click', function (event) {
			var url='labResultsTreeView.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
			var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:990; dialogHeight:680; dialogLeft:80px; dialogTop:40px;');
		});
		$('#vitalsId').live('click', function (event) {
			var url='vitalsSFS.jsp?purpose=clinicalRecord&vitaltype=normal&patientID='+document.getElementById('patientId').value;
			var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
		});
		function clinicalRecordFullView(type){
			var url="clinicalRecordBoxesFullView.jsp?boxtype="+type;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		$('#homeId').live('click', function (event) {
			getActiveProblems();getCurrentMedication(); getNotes();getAllergies();getResults();getPendingOrders();getProcedureDetails();getPreviousEncountersDetails();getPreviousAllergies();getLatestVitals();getNursingNotes1();getServiceNotes();getOutSideReports();getPsychiatricNotes();
		});
		function printPatientDetails() {
			var queryString 	= 	"";	 
			var pid				= 	document.getElementById("patientId").value;	 
			queryString 		= 	queryString +"patientId="+pid+"&";   
			MM_openBrWindow('patientInfoForClinical.jsp?'+queryString,'','width=750,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function MM_openBrWindow(theURL,winName,features) { 	
			targetWin 			= 	window.open(theURL,winName,features);
			if(targetWin != null ) {
				targetWin.focus();
			}	
		}function openMultipleImagesLink(){
			var url='doctorWorkListAction.do?dispatch=clinicalRecordImages&patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
			}
		$('#uploadImagesId').live('click', function (event) {
			openMultipleImagesLink();
			document.getElementById('tab41').click();
		});  $('#orderId1').live('click', function (event){var url='showclinicalRecordAction.do?dispatch=showClinicalRecord&patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&tatId='+document.getElementById('tatId').value+'&epdType='+document.getElementById('episodeType').value+'&templateId=neuroClinicalNote'+'&encounterStatus='+document.getElementById('encounterStatus').value+'&consDocId='+document.getElementById('consDoctorId').value+'&consDocName='+document.getElementById('consDoctorName').value+'&medDisDate='+document.getElementById('medDischargeDateTime').value+'&disDateTime='+document.getElementById('dischargeDateTime').value;var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=800,height=1000,left=0,top=0');});
		// $('#orderId1').live('click', function (event){ var telemedicineVideo = "video.html#Rahiman";	console.log("telemedicineVideo"+telemedicineVideo);window.open(telemedicineVideo,'_blank', 'scrollbars=1,resizable=1,width=430,height=580,left=0,top=0');		});
		//$('#orderId1').live('click', function (event){ var telemedicineVideo = "video.html#Rahiman";	console.log("telemedicineVideo"+telemedicineVideo);window.open(telemedicineVideo,'_blank', 'scrollbars=1,resizable=1,width=430,height=580,left=0,top=0');		});
		$('#orderId2').live('click', function (event) {openPhysiotherapyNoteSFS();});
		$('#vitalABDM').live('click', function (event) {openvitalsSFS();});
		$(function() {
			$('#tentativeDateOfDischarge').datepicker({
				minDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true,
			});
		});
			function dietSearchUpdateFun(){				
				<%DieticianWorklistTbl dis = new DieticianWorklistTbl();
				dis = (DieticianWorklistTbl)util.getObjectWithTwoConditions("DieticianWorklistTbl", "episodeDetailsTbl.episodeId", episodeIdJ, "status", "active");
				if(dis!=null && !dis.equals("")){%>				
				$( "#dietName" ).val('<%=dis.getMasterDietTypeTbl().getDietTypeDesc()%>');
					$( "#dietType1" ).val('<%=dis.getMasterDietTypeTbl().getDietTypeId()%>');$( "#dietType2" ).val('<%=dis.getMasterDietTypeTbl().getDietTypeId()%>');$( "#dietType3" ).val('<%=dis.getMasterDietTypeTbl().getDietTypeId()%>');$( "#dietType4" ).val( '<%=dis.getMasterDietTypeTbl().getDietTypeId()%>');$( "#dietType5" ).val( '<%=dis.getMasterDietTypeTbl().getDietTypeId()%>');$( "#dietIds" ).val( '<%=dis.getMasterDietTypeTbl().getDietTypeId()%>');
					<% if(dis.getBfRemarks()!=null){%>
					$( "#remarks1" ).val('<%=dis.getBfRemarks().replaceAll("\\r\\n|\\r|\\n", " ")%>');
					<%}%>
					<% if(dis.getMmRemarks()!=null){%>
					$( "#remarks2" ).val('<%=dis.getMmRemarks().replaceAll("\\r\\n|\\r|\\n", " ")%>');
					<%}%>
					<% if(dis.getLunchRemarks()!=null){%>
					$( "#remarks3" ).val('<%=dis.getLunchRemarks().replaceAll("\\r\\n|\\r|\\n", " ")%>');
					<%}%>
					<% if(dis.getEvesnaRemarks()!=null){%>
					$( "#remarks4" ).val('<%=dis.getEvesnaRemarks().replaceAll("\\r\\n|\\r|\\n", " ")%>');
					<%}%>
					<% if(dis.getDinRemarks()!=null){%>
					$( "#remarks5" ).val('<%=dis.getDinRemarks().replaceAll("\\r\\n|\\r|\\n", " ")%>');
					<%}%>
					<% if(dis.getDieticianNote()!=null){%>
					$( "#DieticianNote" ).val('<%=dis.getDieticianNote().replaceAll("\\r\\n|\\r|\\n", " ")%>');
					<%}%>
					<% if(dis.getOthersHandover()!=null){%>
					$( "#OthersHandover" ).val('<%=dis.getOthersHandover().replaceAll("\\r\\n|\\r|\\n", " ")%>');
					<%}%>
				<%}
				%>
			}
					$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#dietName" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchDietAutoComplete",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
				},
				select: function( event, ui ) {
				if(ui.item.isBreakFast=='1'){
				}
					$( "#dietName" ).val( ui.item.dietDesc);$( "#dietType1" ).val( ui.item.dietId);$( "#dietType2" ).val( ui.item.dietId);$( "#dietType3" ).val( ui.item.dietId);$( "#dietType4" ).val( ui.item.dietId);$( "#dietType5" ).val( ui.item.dietId);$( "#dietIds" ).val( ui.item.dietId);
					$("#dietType1 option[value='"+document.getElementById("dietType1").value+"']").attr("selected","selected");
					$("#dietType1 option[value!='"+document.getElementById("dietType1").value+"']").attr("disabled","disabled");
					$("#dietType2 option[value='"+document.getElementById("dietType2").value+"']").attr("selected","selected");
					$("#dietType2 option[value!='"+document.getElementById("dietType2").value+"']").attr("disabled","disabled");
					$("#dietType3 option[value='"+document.getElementById("dietType3").value+"']").attr("selected","selected");
					$("#dietType3 option[value!='"+document.getElementById("dietType3").value+"']").attr("disabled","disabled");$("#dietType4 option[value='"+document.getElementById("dietType4").value+"']").attr("selected","selected");$("#dietType4 option[value!='"+document.getElementById("dietType4").value+"']").attr("disabled","disabled");$("#dietType5 option[value='"+document.getElementById("dietType5").value+"']").attr("selected","selected");$("#dietType5 option[value!='"+document.getElementById("dietType5").value+"']").attr("disabled","disabled");
					document.getElementById("dietName").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null || ui.item==""){
						document.getElementById("dietName").value='';
						return false;
					}else{
						document.getElementById("dietName").readOnly=true;
					}
				}
			}).keyup(function() {
				var isValid = false;
				for (i in validOptions) {
					if (validOptions[i]==(this.value.slice(-1))) {
						isValid = true;
					}
				}
				if (isValid) {
					this.value = previousValue
				} else {
					previousValue = this.value;
				}
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.dietDesc +"=>"+"</a>" )
				.appendTo( ul );
				
			};	if(document.getElementById("episodeType").value=='opd' || document.getElementById("episodeType").value=='tc'){
			document.getElementById("searchOrder").options[3].disabled = true;
			document.getElementById("clincalCharts").options[1].disabled = true;
			}
		});	
		$('#PUReportsId').live('click', function (event) {
	                               var url='patUploadReports.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
			window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
        });	
		var targetWin = null;$('#vaccineId').live('click', function (event) {if (targetWin && !targetWin.closed) { targetWin.focus(); } else {
				 var url='vaccinechart.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
				targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0'); 	} });
		$('#opToIpTransferId').live('click', function (event) {
			<%if(request.getAttribute("ipdEpisodeStatus") != null && !request.getAttribute("ipdEpisodeStatus").equals("") && request.getAttribute("ipdEpisodeStatus").equals("close")) {
			    session.setAttribute("patIdClinicalDashBoard", request.getParameter("patientId"));
				session.setAttribute("patNameClinicalDashBoard", patFullName);
				session.setAttribute("visitIdClinicalDashBoard", epForm.getEpisodeId());%>
				
				window.location.href = "episode.do?transferRequest=fromOpToIp";
				//<a href="episode.do?transferRequest=fromOpToIp">Link</a>
				//self.close();
				<%}else{%>
				alert("IPD encounter is already open for this patient");	
				<%}%>		});	
        function removeValidations(value){
			if(value!=null && value!=""){
				$('#StaicTemplateId').removeClass("validate[required]");	
				$('.ms span').remove();									
			}else{	
				$('.ms span').remove();										
				$('#StaicTemplateId').addClass("validate[required]");	
				$('.ms').append("<span class='mandatory'>*</span>");
			}																
		}
		function getDeptListForCrossReferral(val){getDepartmentListFromMedicalDiscipline(val,'fromSpecialityName');}
		function changeDepartmentSelectionForCrossRefferal(val){getMasterTableIdsAndNamesForDeptAndMedDescId(val,'fromDoctorName');}
		function clearVitals(){;document.getElementById('cbg').value="" ;document.getElementById('pulseRate').value="" ;document.getElementById('tempc').value="";document.getElementById('heart').value="" ;document.getElementById('resp').value="" ;document.getElementById('lowBP').value="" ;document.getElementById('highBP').value="" ;document.getElementById('spo').value="" ;document.getElementById('height').value="";document.getElementById('weight').value="";document.getElementById('bmiVit').value="";}
	</script>
	</head>
	<body>
		<div id="content">
		<div id="wrapper1">				
		<table width="100%" height="100%" border="0" cellspacing="2" cellpadding="2">
		<tr>
			<td height="10%" valign="top">
			<input type="hidden" name="patientId" id="patientId"/>
			<input type="hidden" id="episodeId" name="episodeId"/>
			<input type="hidden" id="categoryPat" name="categoryPat"/>
			<input type="hidden" id="tatId" name="tatId"/>
			<input type="hidden" name="encounterStatus" id="encounterStatus" value=""/>
			<input type="hidden" name="encounterDeptId" id="encounterDeptId" value=""/>
			<input type="hidden" id="episodeType" name="episodeType"/>
			<input type="hidden" id="consDoctorId" name="consDoctorId"/>
			<input type="hidden" id="consDoctorName" name="consDoctorName"/>
			<input type="hidden" id="dischargeDateTime" name="dischargeDateTime" value=""/>
			<input type="hidden" id="medDischargeDateTime" name="medDischargeDateTime" value=""/>
			<input type="hidden" id="admissionDateTime" name="admissionDateTime" value=""/>
			<input type="hidden" id="signOfUser" name="signOfUser" value=""/>
			<input type="hidden" id="signOftime" name="signOftime" value=""/>
			<input type="hidden" id="dispatch" name="dispatch">
			<input type="hidden" id="openingFrom" name="openingFrom" value="Clinical Record">
			<input type="hidden" id="phoneNo" name="phoneNo"/>
			<input type="hidden" id="referalDr" name="referalDr"/>
	<body><div id="content"><div id="wrapper1">			<table width="100%" height="100%" border="0" cellspacing="2" cellpadding="2">
		<tr><td height="10%" valign="top"><input type="hidden" name="patientId" id="patientId"/><input type="hidden" id="episodeId" name="episodeId"/><input type="hidden" id="tatId" name="tatId"/><input type="hidden" name="encounterStatus" id="encounterStatus" value=""/><input type="hidden" name="encounterDeptId" id="encounterDeptId" value=""/><input type="hidden" id="episodeType" name="episodeType"/><input type="hidden" id="consDoctorId" name="consDoctorId"/><input type="hidden" id="consDoctorName" name="consDoctorName"/><input type="hidden" id="dischargeDateTime" name="dischargeDateTime" value=""/><input type="hidden" id="medDischargeDateTime" name="medDischargeDateTime" value=""/><input type="hidden" id="admissionDateTime" name="admissionDateTime" value=""/><input type="hidden" id="signOfUser" name="signOfUser" value=""/><input type="hidden" id="signOftime" name="signOftime" value=""/><input type="hidden" id="dispatch" name="dispatch"><input type="hidden" id="openingFrom" name="openingFrom" value="Clinical Record"><input type="hidden" id="phoneNo" name="phoneNo"/>	<input type="hidden" id="referalDr" name="referalDr"/><input type="hidden" id="agefix" name="agefix" value=""> 	<input type="hidden" id="age" name="age" value="">	<input type="hidden" id="FullYear" name="FullYear"/>
				<%	if(epForm!=null && epForm.getEpisodeType()!=null){
						if(epForm.getEpisodeType().equalsIgnoreCase("opd") || epForm.getEpisodeType().equalsIgnoreCase("hlck") || epForm.getEpisodeType().equalsIgnoreCase("proc") || epForm.getEpisodeType().equalsIgnoreCase("rtd") || epForm.getEpisodeType().equalsIgnoreCase("tc")){%>
							<table width="100%">
								<tr><td><div id="patientBanner" ><table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
												<tr><td width="10%" align="left">Patient Name</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
													<td width="10%" align="left">Patient ID</td><td width="20%" align="left">:&nbsp;&nbsp;<a href="#" onclick="printPatientDetails()"><strong><label id="patId" value=""></label></strong></a></td>
													<td width="10%" align="left">Encounter ID</td><td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
													<td rowspan="3" align="left"><input type="button" name="extraNotes" id="extraNotes" tile="Patient Notes"/></div>
													<td width="20%" rowspan="5" align="right"><div id="photoCard" align="center"><img id="photoCard" width="80" height="75">
	</div></td>
	</div></td>								</tr>
												<tr><td align="left">Age</td><td align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
													<td align="left">Gender </td><td align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
													<td align="left">Blood Group</td><td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr><td align="left">Speciality</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
													<td align="left">Consulting Doctor</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
													<td align="left">Visit Date</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr>
												<td align="left">Category</td>
													<td align="left">:&nbsp;&nbsp;<strong><label class="payerLabelChange" id="payrCategory" value=""></label></strong></td>
													<td align="left">ABHA Address</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaAddress" name="abhaAddress"></label></strong></td>
													<td align="left">ABHA Number</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaNumber" name="abhaNumber"></label></strong></td>
												</tr>
												<tr><td><label id="medDischargeDate" value="" style="display:none" ></label></td>
													<td><label id="admDate" value="" style="display:none" ></label><label id="admittingDoctor" value="" style="display:none"></td>
													<td><label id="dischargeDate" value="" style="display:none"></label></td>
													<td><label id="nursingStationView" value="" style="display:none"></label><label id="bedNameView" value="" style="display:none"></label></td><td></td><td></td><td></td></tr></table></div></td></tr></table>
			<%			}else{%>
							<table width="100%"><tr><td><div id="patientBanner" ><table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
												<tr><td width="10%" align="left">Patient Name</td>
													<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
													<td width="10%" align="left">Patient ID</td>
													<td width="20%" align="left">:&nbsp;&nbsp;<a href="#" onclick="printPatientDetails()"><strong><label id="patId" value=""></label></strong></a></td>
													<td width="10%" align="left">Encounter ID</td>
													<td width="25%" align="left">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
													<td rowspan="3" align="left"><input type="button" name="extraNotes" id="extraNotes" tile="Patient Notes"/></div>
													<td width="20%" rowspan="5" align="right"><div id="photoCard"  ><img id="photoCard" width="80" height="75"></div></td>
												</tr>
												<tr><td align="left">Age</td><td align="left">:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
													<td align="left">Gender </td><td align="left">:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
													<td align="left">Blood Group</td><td align="left">:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr><td align="left">Speciality</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
													<td align="left">Attending Doctor</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
													<td align="left">Category</td>
													<td align="left">:&nbsp;&nbsp;<strong><label class="payerLabelChange" id="payrCategory" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr><td align="left">Date of Admission</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
													<td align="left">Discharge Date</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="dischargeDate" value=""></label></strong></td>
													<td align="left" width="11%">Nursing Station/Bed</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong> / <strong><label id="bedNameView" value=""></label></strong></td>
													<td align="left"></td>
												</tr>
												<tr><td align="left">ABHA Address</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaAddress" name="abhaAddress"></label></strong></td>
													<td align="left">ABHA Number</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaNumber" name="abhaNumber"></label></strong></td>
													<td align="left"></td>
													<td align="left"></td>
													<td align="left"></td>
												</tr>
												<tr><td><label id="medDischargeDate" value="" style="display:none" ></label></td>
													<td><label id="admDate" value="" style="display:none" ></label> <label id="admittingDoctor" value="" style="display:none"></label></td>
													<td></td><td></td><td></td><td></td><td></td>
												</tr></table></div></td></tr></table><%			}
					}%>
					<table width="100%" border="0"><tr><td><table width="100%"><tr><td colspan ='4' align='left'><strong>Vitals - Recorded at:</strong><span style="font-size:12px; font-weight:bold"> <label id="vitGenTime"></label> </span></td></tr>
								<tr><td colspan="10"><table width="100%"><tr><td align="right">Pulse Rate:</td><td align="left"><span style="font-size:12px; font-weight:bold"> <input type="text" id="pulseRate" size="3"  oninput="valid(this,'pulseRate')">/min</span></td>
										<td align="right">Temp:</td><td align="left"><span style="font-size:12px; font-weight:bold"> <input type="text" id="tempc" size="3"  oninput="valid(this,'tempc')"> <sup>o</sup>F</span></td>
										<td align="right">Heart Rate:</td><td align="left"><span style="font-size:12px; font-weight:bold"> <input type="text" id="heart" size="3"  oninput="valid(this,'heart')">/min</span></td>
										<td align="right">Resp:</td><td align="left"><span style="font-size:12px; font-weight:bold"> <input type="text" id="resp" size="3"  oninput="valid(this,'resp')">/min</span></td>
										<td align="right">BP:</td><td align="left"><span style="font-size:12px; font-weight:bold"> <input type="text" id="lowBP" size="3"  oninput="valid(this,'lowBP')">/<input type="text" id="highBP" size="3"  oninput="valid(this,'highBP')"> mmHg</span></td>
									</tr>
									<tr><td align="right">CBG:</td><td align="left"><span style="font-size:12px; font-weight:bold"> <input type="text" id="cbg" size="3"  oninput="valid(this,'cbg')"> mg/dl</span></td>
										<td align="right">SPO<sub>2</sub>:</td><td align="left"><span style="font-size:12px; font-weight:bold"> <input type="text" id="spo" size="3"  oninput="valid(this,'spo')"> %</span></td>
										<td align="right">Height:</td><td align="left"><span style="font-size:12px; font-weight:bold"> <input type="text" id="height" size="3" onChange ="calculatePounds()"  oninput="valid(this,'height')"> cms</span></td>
										<td align="right">Weight:</td><td align="left"><span style="font-size:12px; font-weight:bold"> <input type="text" id="weight" size="3" onChange ="calculatePounds()"  oninput="valid(this,'weight')"> kgs</span></td>
										<td align="right">BMI:</td><td align="left"><span style="font-size:12px; font-weight:bold"> <input type="text" id="bmiVit" size="3"  readOnly ><span style="margin-left:12px;"><input style="font-size: 20;font-weight: bold;padding: 5px 15px;  border-radius: 2px; margin: 6px; background: #51fd26d4;" type="button" id="saveVitalBtn"value="Save" onClick="checkAvailablityExternalCat()">
										</span><span style="margin-left:10px;"><input style="display:none; font-size: 20;font-weight: bold;padding: 5px 15px;  border-radius: 2px; margin: 6px; background: #51fd26d4;" type="button" id="updateVitalBtn"value="Update" onClick="checkAvailablityExternalCat()" ></span><span style="margin-left:10px;"><input style="display:none; font-size: 20;font-weight: bold;padding: 5px 15px;  border-radius: 2px; margin: 6px; background: #51fd26d4;" type="button" id="clearVitalBtn"value="Clear" onClick="clearVitals();" ></span></td>
									</tr></table></td></tr></table></td></tr>
						<tr><td align="left" width="38%"><strong>Allergies:</strong><strong><label id="allergiesMain"></label>	</strong></td>
						<!-- <tr><td align="left" width="38%"><a href="#" onclick="openNewJSP();" class="hyperLink"><b>Old Clinical Records</b></a></td></tr> --></table>
<%-- 	<script>
	   function openNewJSP() {MM_openBrWindow('patOldClinicalRecords.jsp?patId=<%=patientId%>','','width=750,height=900,scrollbars=yes');	  }
	</script> --%>
  <div id="blockedId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(255, 255, 255); font-weight: 700; font-size: small;"></div>
  <div id="remarksId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(0, 255, 255); font-weight: 700; font-size: small;"></div>
  <tr valign="top">
    <td height="90%" style="background-color:#FFFFFF">
    	<div id="tabs">
			<ul  style="width:100%;">
<li id="homeId"><a href="#home" alt="Home" title="Home"><span><img id="homeImg" src="images/MI_Home.gif" ></span><div class="iconText">Home</div></a></li></li>
<% if((acitbl!=null && !acitbl.equals(""))||(roleId==1231 || roleId==1281) && acitbl.getChartsId().toString().equals("1")){ System.out.println("---1686---"+roleId); %>
<% if(((roleId==1231 || roleId==1281) && acitbl.getOpConsultantNoteId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) ||"proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)) && ("open".equalsIgnoreCase(epiStat)))) {  %>
<li id="orderId1"><a href="#order1" alt="op note" title="OP Note"><span><img id="opnoImg" src="images/MI_OpConsultantNote.gif" style="height:26px; width:30px" ></span><div class="iconText">OP Note</div></a></li>
<%}else if(acitbl!=null && !acitbl.equals("") && acitbl.getOpConsultantNoteId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) ){ %><li id="orderId1"><a href="#order1"  id="opnoImg"  alt="op note" title="Op Note"  ><span><img id="opnoImg" style="width:24px;" src="images/MI_OpConsultantNote.gif" ></span><div class="iconText" >OP NOTE</div></a></li>
<%}else{%><li id="orderId1" style="display:none;"><a href="#order1"  id="opConsultantNotesClick"  alt="op note" title="OP Note"  ><span><img id="opnoImg" style="width:24px;" src="images/MI_OpConsultantNote.gif" ></span><div class="iconText" >OP NOTE </div></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getPtNo().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase("episodeType") || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)) && ("open".equalsIgnoreCase(epiStat)))) {  %>
<li id="orderId2"><a href="#order1" alt="op note" title="Physiotherapy Note"><span><img id="opno" src="images/physiotherapy.gif" style="width:24px;height:30px" ></span><div class="iconText">PT Note</div></a></li>
<%}else if(acitbl!=null && !acitbl.equals("") && acitbl.getPtNo().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) ){ %><li id="orderId2"><a href="#order1"  id="opno"  alt="op note" title="Op Note"  ><span><img id="opno" style="width:24px;height:30px;" src="images/physiotherapy.gif" ></span><div class="iconText" >PT Note</div></a></li>
<%}else{%><li id="orderId2" style="display:none;"><a href="#order1"  id="opConsultantNotesClick"  alt="op note" title="OP Note"  ><span><img id="opno" style="width:24px;height:30px;" src="images/physiotherapy.gif" ></span><div class="iconText" >PT Note</div></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getClinicalNotesId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase("episodeType") || "hlck".equalsIgnoreCase("episodeType") || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)) && ("open".equalsIgnoreCase(epiStat)))) {  %>
<li id="clinicalNotesId" ><a href="#clinicalNotes" alt="Clinical Notes" title="Clinical Notes"><span><img id="clinicalnotesImg" src="images/MI_ClinicalNotes.gif" ></span><div class="iconText" >NOTES</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getClinicalNotesId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) ){%><li id="clinicalNotesId"><a href="#clinicalNotes" alt="Clinical Notes" title="Clinical Notes"><span><img id="clinicalnotesImg" src="images/MI_ClinicalNotes.gif" ></span><div class="iconText" >NOTES</div></a></li>
<%}else{%><li id="clinicalNotesId" style="display:none;"><a href="#clinicalNotes" alt="Clinical Notes" title="Clinical Notes"><span><img id="clinicalnotesImg" src="images/MI_ClinicalNotes.gif" ></span><div class="iconText" >NOTES</div></a></li><%} %>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getClinicalCalculatorsId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
	<li id="clinicalCalculatorsId" ><a href="#clinicalCalculators" alt="Clinical Calculators" title="Clinical Calculators"><span><img id="clinicalcalImg" src="images/MI_ClinicalCalc.gif" ></span><div class="iconText" >CALC</div><div class="iconText" >CALC</div></a></li>
<%} else if(acitbl!=null && !acitbl.equals("") && acitbl.getClinicalCalculatorsId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat))){%><li id="clinicalCalculatorsId"><a href="#clinicalCalculators" alt="Clinical Calculators" title="Clinical Calculators"><span><img id="clinicalcalImg" src="images/MI_ClinicalCalc.gif" ></span><div class="iconText" >CALC</div></a></li>
<%}else{%><li id="clinicalCalculatorsId" style="display:none;"><a href="#clinicalCalculators" alt="Clinical Calculators" title="Clinical Calculators"><span><img id="clinicalcalImg" src="images/MI_ClinicalCalc.gif" ></span><div class="iconText" >CALC</div></a></li><%} %>
<% if(((roleId==1231 || roleId==1281) && acitbl.getChartsId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && acitbl.getChartsId().toString().equals("1")&&  ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
	<li id="chartsId" ><a href="#charts" alt="Charts" title="Charts"><span><img id="chartsImg" src="images/MI_ChartSummary.gif" ></span><div class="iconText" >CHARTS</div></a></li>
<%}else if(acitbl!=null && !acitbl.equals("") && acitbl.getChartsId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) ) { %>
<li id="chartsId"><a href="#charts" alt="Charts" title="Charts"><span><img id="chartsImg" src="images/MI_ChartSummary.gif" ></span><div class="iconText" >CHARTS</div></a></li>
<%}else{%><li id="chartsId" style="display:none;"><a href="#charts" alt="Charts" title="Charts"><span><img id="chartsImg" src="images/MI_ChartSummary.gif" ></span><div class="iconText" >CHARTS</div></a></li><%} %>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getMedAdminChartId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)) && ("open".equalsIgnoreCase(epiStat)))) {  %>
	<%if("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType)){}else{%><li id="medAdminChartId"><a href="#medAdminChart" alt="MAR" title="MAR"><span><img id="marImg" src="images/MI_MAR.gif" ></span><div class="iconText" >MAR</div></a></li><%}%>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getMedAdminChartId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) && (!episodeType.equalsIgnoreCase("opd") || !episodeType.equalsIgnoreCase("tc"))){%><li id="medAdminChartId"><a href="#medAdminChart" alt="MAR" title="MAR"><span><img id="marImg" src="images/MI_MAR.gif" ></span><div class="iconText" >MAR</div></a></li>
<%}else{%><li id="medAdminChartId" style="display:none;"><a href="#medAdminChart" alt="MAR" title="MAR"><span><img id="marImg" src="images/MI_MAR.gif" ></span><div class="iconText" >MAR</div></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getOrderId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType)|| "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
	<li id="orderId" style="display:none;"><a href="#order" alt="Plan Of Care" title="Internal Service Order"><span><img id="planofcareImg" src="images/MI_Orders.gif"  style="width:30px;" ></span><div class="iconText" >Rx</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getOrderId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat))){%><li id="orderId"><a href="#order" alt="Plan Of Care" title="Internal Service Order"><span><img id="planofcareImg" src="images/MI_Orders.gif" style="width:30px;" ></span><div class="iconText" >Rx</div></a></li>
<% }else {%><li id="orderId" style="display:none;"><a href="#order" alt="Plan Of Care" title="Internal Service Order"><span><img id="planofcareImg" src="images/MI_Orders.gif"  style="width:30px;" ></span><div class="iconText" >Rx</div></a></li><%} %>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getGeneralInstructionId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
	<li id="generalInstructionId" ><a href="#generalInstruction" alt="General Instruction" title="General Instruction"><span><img id="generalInstructionImg" src="images/generalInstruction.gif" ></span><div class="iconText" >INST</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getGeneralInstructionId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) ){%> 
	<li id="generalInstructionId"><a href="#generalInstruction" alt="General Instruction" title="General Instruction"><span><img id="generalInstructionImg" src="images/generalInstruction.gif" ></span><div class="iconText" >INST</div></a></li>
<%}else{%><li id="generalInstructionId" style="display:none;"><a href="#generalInstruction" alt="General Instruction" title="General Instruction"><span><img id="generalInstructionImg" src="images/generalInstruction.gif" ></span><div class="iconText" >INST</div></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getRecordDiagnosisId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)) && ("open".equalsIgnoreCase(epiStat)))) {  %>
	<li id="recordDiagnosisId" ><a href="#recordDiagnosis" alt="Record Diagnosis" title="Diagnosis"><span><img id="diagnosisImg" src="images/MI_Diagnosis.gif" ></span><div class="iconText" >Ds</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getRecordDiagnosisId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) ){%>
	<li id="recordDiagnosisId"><a href="#recordDiagnosis" alt="Record Diagnosis" title="Diagnosis"><span><img id="diagnosisImg" src="images/MI_Diagnosis.gif" ></span><div class="iconText" >Ds</div></a></li>
<%}else{%><li id="recordDiagnosisId" style="display:none;"><a href="#recordDiagnosis" alt="Record Diagnosis" title="Diagnosis"><span><img id="diagnosisImg" src="images/MI_Diagnosis.gif" ></span><div class="iconText" >Ds</div></a></li> <%} %>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getRecordProcedureId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
	<li id="recordProcedureId" ><a href="#recordProcedure" alt="Record Procedure" title="Procedure "><span><img id="proceduresImg" src="images/MI_Procedures.gif" ></span><div class="iconText" >Pr</div></a></li>
<%}else  if(acitbl!=null && !acitbl.equals("") && acitbl.getRecordProcedureId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) ){%><li id="recordProcedureId"><a href="#recordProcedure" alt="Record Procedure" title="Procedure "><span><img id="proceduresImg" src="images/MI_Procedures.gif" ></span><div class="iconText" >Pr</div></a></li>
<%}else{%><li id="recordProcedureId" style="display:none;"><a href="#recordProcedure" alt="Record Procedure" title="Procedure "><span><img id="proceduresImg" src="images/MI_Procedures.gif" ></span><div class="iconText" >Pr</div></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getReferralSummaryId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
	<li id="referralSummaryId" ><a href="#referralSummary" alt="Referral" title="Internal Referral"><span><img id="referralImg" src="images/MI_RecordRefferalletter.gif" ></span><div class="iconText" >Int Ref</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getReferralSummaryId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat))){%><li id="referralSummaryId"><a href="#referralSummary" alt="Referral" title="Internal Referral"><span><img id="referralImg" src="images/MI_RecordRefferalletter.gif" ></span><div class="iconText" >Int Ref</div></a></li>
<%}else{%><li id="referralSummaryId" style="display:none;"><a href="#referralSummary" alt="Referral" title="Internal Referral"><span><img id="referralImg" src="images/MI_RecordRefferalletter.gif" ></span><div class="iconText" >Int Ref</div></a></li><%} %>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getUploadImagesId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
	<li id="uploadImagesId" ><a href="#uploadImages" alt="Upload Images" title="Upload Images"><span><img id="imgUploadImg" src="images/image_upload.gif" ></span><div class="iconText" >Upload</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getUploadImagesId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat))){%><li id="uploadImagesId"><a href="#uploadImages" alt="Upload Images" title="Upload Images"><span><img id="imgUploadImg" src="images/image_upload.gif" ></span><div class="iconText" >Upload</div></a></li>
<%}else{%><li id="uploadImagesId" style="display:none;"><a href="#uploadImages" alt="Upload Images" title="Upload Images"><span><img id="imgUploadImg" src="images/image_upload.gif" ></span><div class="iconText" >Upload</div></a></li><%} %>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getBedManagementId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType) ||"tc".equalsIgnoreCase(episodeType)) && ("open".equalsIgnoreCase(epiStat)))) {  %>
	<%if("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType)){}else{%></script><li id="bedManagementId" ><a href="#bedManagement" alt="Bed Management" title="Bed Management"><span><img id="bedImg" src="images/bed.gif" style="height:32px; width:30px"></span><div class="iconText" >Bed Tx</div></a></li><%} %>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getBedManagementId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) && (!episodeType.equalsIgnoreCase("opd") || !episodeType.equalsIgnoreCase("tc"))){%><li id="bedManagementId"><a href="#bedManagement" alt="Bed Management" title="Bed Management"><span><img id="bedImg" src="images/bed.gif" style="height:32px; width:30px"></span><div class="iconText" >Bed Tx</div></a></li>
<%}else{%><li id="bedManagementId" style="display:none;"><a href="#bedManagement" alt="Bed Management" title="Bed Management"><span><img id="bedImg" src="images/bed.gif" style="height:32px; width:30px"></span></a><div class="iconText" >Bed Tx</div></li><%} %>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getAllergiesId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
	<li id="allergiesId" ><a href="#allergies" alt="Record Allergies" title="Record Allergies"><span><img id="allegyImg" src="images/RecordAllergy.png" ></span><div class="iconText" >ALLERGIES</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getAllergiesId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) ){%><li id="allergiesId"><a href="#allergies" alt="Record Allergies" title="Record Allergies"><span><img id="allegyImg" src="images/RecordAllergy.png" ></span><div class="iconText" >ALLERGIES</div></a></li>
<%}else{%><li id="allergiesId" style="display:none;"><a href="#allergies" alt="Record Allergies" title="Record Allergies"><span><img id="allegyImg" src="images/RecordAllergy.png" ></span><div class="iconText" >ALLERGIES</div></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getTransferPractitionerId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
	<li id="transferPractitionerId" ><a href="#transferPractitioner" alt="Transfer Practitioner" title="Transfer Practitioner"><span><img id="transferPractitionerImg" src="images/transferPract.jpg" ></span><div class="iconText" >Tr Dr</div></a></li>
<%}else  if(acitbl!=null && !acitbl.equals("") && acitbl.getTransferPractitionerId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) ){%><li id="transferPractitionerId"><a href="#transferPractitioner" alt="Transfer Practitioner" title="Transfer Practitioner"><span><img id="transferPractitionerImg" src="images/transferPract.jpg" ></span><div class="iconText" >Tr Dr</div></a></li>
<%}else{%><li id="transferPractitionerId" style="display:none;"><a href="#transferPractitioner" alt="Transfer Practitioner" title="Transfer Practitioner"><span><img id="transferPractitionerImg" src="images/transferPract.jpg" ></span><div class="iconText" >Tr Dr</div></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getRadiotheraphyId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)) && ("open".equalsIgnoreCase(epiStat)))) {  %>
	<%if("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType)){}else{%><li id="radiotheraphyId" ><a href="#radiotheraphy" alt="Radiotheraphy" title="Radiotheraphy"><span><img id="radiotheraphyImg" src="images/ICON_LINAC_table.gif" ></span><div class="iconText" >RT</div></a></li><%}%>
<%}else  if(acitbl!=null && !acitbl.equals("") && acitbl.getRadiotheraphyId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) && (!episodeType.equalsIgnoreCase("opd") || !episodeType.equalsIgnoreCase("tc"))){%><li id="radiotheraphyId"><a href="#radiotheraphy" alt="Radiotheraphy" title="Radiotheraphy"><span><img id="radiotheraphyImg" src="images/ICON_LINAC_table.gif" ></span><div class="iconText" >RT</div></a></li>
<%}else{%><li id="radiotheraphyId" style="display:none;"><a href="#radiotheraphy" alt="Radiotheraphy" title="Radiotheraphy"><span><img id="radiotheraphyImg" src="images/ICON_LINAC_table.gif" ></span></a><div class="iconText" >RT</div></li><%} %>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getConsentFormId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
	<li id="consentFormId" ><a href="#consentForm" alt="ConsentForm" title="ConsentForm"><span><img id="consentFormImg" src="images/consentForm.jpg" ></span><div class="iconText" >CONSENT</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getConsentFormId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat))){%><li id="consentFormId"><a href="#consentForm" alt="ConsentForm" title="ConsentForm" onclick="validateSericeAssign12('<%=epForm.getPatientDetailsTbl().getCategoryPat()%>')"><span><img id="consentFormImg" src="images/consentForm.jpg" ></span><div class="iconText" >CONSENT</div></a></li>
<%}else{%><li id="consentFormId" style="display:none;"><a href="#consentForm" alt="ConsentForm" title="ConsentForm"><span><img id="consentFormImg" src="images/consentForm.jpg" ></span><div class="iconText" >CONSENT</div></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getDietNotesId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)) && ("open".equalsIgnoreCase(epiStat)))) {  %>
	<li id="DietNotesId" ><a href="#DietNotes" alt="DietNotes" title="DietNotes"><span><img id="dsImg" src="images/Diet.png.jpeg" ></span><div class="iconText" >DN</div></a></li>
<%}else  if(acitbl!=null && !acitbl.equals("") && acitbl.getDietNotesId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) ){%><li id="DietNotesId"><a href="#DietNotes" alt="DietNotes" title="DietNotes"><span><img id="dsImg" src="images/Diet.png.jpeg" ></span><div class="iconText" >DN</div></a></li> 
<%}else{%><li id="DietNotesId" style="display:none;"><a href="#DietNotes" alt="DietNotes" title="DietNotes"><span><img id="dsImg" src="images/Diet.png.jpeg" ></span><div class="iconText" >DN</div></a></li> <%} %>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getTentativeId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) ||"hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
	<%if("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType)){}else{%><li id="tentativeId" ><a href="#tentative" alt="Tentative" title="Tentative Discharge Date"><span><img id="tddImg" src="images/tantative.png" ></span><div class="iconText" >TDD</div></a></li><%}%>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getTentativeId().toString().equals("1") && (!episodeType.equalsIgnoreCase("opd") || !episodeType.equalsIgnoreCase("tc")) && ("open".equalsIgnoreCase(epiStat))){%><li id="tentativeId"><a href="#tentative" alt="Tentative" title="Tentative Discharge Date"><span><img id="tddImg" src="images/tantative.png" ></span><div class="iconText" >TDD</div></a></li>
<%}else{%><li id="tentativeId" style="display:none;"><a href="#tentative" alt="Tentative" title="Tentative Discharge Date"><span><img id="tddImg" src="images/tantative.png" ></span></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getAttributeId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
	<li id="attributeId" ><a href="#attribute" alt="Attribute" title="Attribute"><span><img id="attImg" src="images/attribute.png" ></span><div class="iconText" >Attr</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getAttributeId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat))){%><li id="attributeId"><a href="#attribute" alt="Attribute" title="Attribute"><span><img id="attImg" src="images/attribute.png" ></span><div class="iconText" >Attr</div></a></li>
<%}else{%><li id="attributeId" style="display:none;"><a href="#attribute" alt="Attribute" title="Attribute"><span><img id="attImg" src="images/attribute.png" ></span><div class="iconText" >Attr</div></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
	<li style="display:none;" id="docLinksId"><a href="#docLinks" alt="Links" title="Links"><span><img id="stripImg" src="images/MI_RightStrip2.gif" ></span><div class="iconText" >doc</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("")){%><li style="display:none;" id="docLinksId"><a href="#docLinks" alt="Links" title="Links"><span><img id="stripImg" src="images/MI_RightStrip2.gif" ></span><div class="iconText" >doc</div></a></li><%}else{%><li style="display:none;" id="docLinksId"><a href="#docLinks" alt="Links" title="Links"><span><img id="stripImg" src="images/MI_RightStrip2.gif" ></span><div class="iconText" >doc</div></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getOpToIpTransferId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)) && ("open".equalsIgnoreCase(epiStat)))) {  %>
	<li id="opToIpTransferId"><a href="#opToIpTransfer" alt="opToIpTransfer" title="OP to IP Transfer"><span ><img style="width:24px;height:24px;" id="opToIpTransferImg" src="images/op-ip-transfer.jpg" ></span><div class="iconText" >OP to IP</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getOpToIpTransferId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) &&               !"ipd".equalsIgnoreCase(episodeType) ){%><li id="opToIpTransferId" ><a href="#opToIpTransfer" alt="opToIpTransfer" title="OP to IP Transfer"><span ><img style="width:24px;height:24px;" id="opToIpTransferImg" src="images/op-ip-transfer.jpg" ></span><div class="iconText" >OP to IP</div></a></li>
<%}else{%><li id="opToIpTransferId" style="display:none;"><a href="#opToIpTransfer" alt="opToIpTransfer" title="OP to IP Transfer"><span ><img style="width:24px;height:24px;" id="opToIpTransferImg" src="images/op-ip-transfer.jpg" ></span><div class="iconText" >OP to IP</div></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getDischargeSummaryId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)) && ("open".equalsIgnoreCase(epiStat)))) {  %>
<%if("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType)){}else{%><li id="dischargesummaryId" ><a href="#DischargeSummary" alt="DischargeSummary" title="Discharge Summary"><span><img id="dischargesummaryImg" src="images/DischargeSummary.png" ></span><div class="iconText" >DS</div></a></li><%}%>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getDischargeSummaryId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) && (!episodeType.equalsIgnoreCase("opd") || !episodeType.equalsIgnoreCase("tc"))){%><li id="dischargesummaryId" ><a href="#DischargeSummary" alt="DischargeSummary" title="Discharge Summary"><span><img id="dischargesummaryImg" src="images/DischargeSummary.png" ></span><div class="iconText" >DS</div></a></li>
<%}else if( ("close".equalsIgnoreCase(epiStat)) && (episodeType.equalsIgnoreCase("ipd") || episodeType.equalsIgnoreCase("dac") || episodeType.equalsIgnoreCase("emg") ) ){%><li id="dischargesummaryId" ><a href="#DischargeSummary" alt="DischargeSummary" title="Discharge Summary"><span><img id="dischargesummaryImg" src="images/DischargeSummary.png" ></span><div class="iconText" >DS</div></a></li>
<%}else{%><li id="dischargesummaryId" style="display:none;"><a href="#DischargeSummary" alt="DischargeSummary" title="Discharge Summary"><span><img id="dischargesummaryImg" src="images/DischargeSummary.png" ></span><div class="iconText" >DS</div></a></li><%} %>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getPUReportsId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
<li id="PUReportsId" ><a href="#PUReports" alt="Pat Upload Reports" title="Pat Upload Reports"><span><img id="PUReportsImg" src="images/ascForIamges.gif" ></span><div class="iconText" >pat Img</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getPUReportsId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat))){%><li id="PUReportsId"><a href="#PUReports" alt="Pat Upload Reports" title="Pat Upload Reports"><span><img id="PUReportsImg" src="images/ascForIamges.gif" ></span><div class="iconText" >pat Img</div></a></li>
<%}else{%><li id="PUReportsId" style="display:none;"><a href="#PUReports" alt="Pat Upload Reports" title="Pat Upload Reports"><span><img id="PUReportsImg" src="images/ascForIamges.gif" ></span><div class="iconText" >pat Img</div></a></li><%}%>	
<% if( ((roleId==1231 || roleId==1281) && acitbl.getVaccineId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) ||"hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) { System.out.println("==episode="+episodeType); %>
<li id="vaccineId" ><a href="#Vaccine" alt="Vaccine" title="Vaccine"><span><img id="vaccineImg" src="images/vaccine.png" ></span><div class="iconText" >VACCINE</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getVaccineId()!=null && acitbl.getVaccineId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) ){ %>
<li id="vaccineId"><a href="#Vaccine" alt="Vaccine" title="Vaccine"><span><img id="vaccineImg" src="images/vaccine.png" ></span><div class="iconText" >VACCINE</div></a></li>
<%}else{%><li id="vaccineId" style="display:none;"><a href="#Vaccine" alt="Vaccine" title="Vaccine"><span><img id="vaccineImg" src="images/vaccine.png" ></span><div class="iconText" >VACCINE</div></a></li><%}%>	
<% if( ((roleId==1231 || roleId==1281) && acitbl.getInvestigationFormId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
<li id="investigationFormId" ><a href="#investigationForm" alt="External Referral" title="External Referral"><span><img id="investigationImg" src="images/MI_RecordRefferalletter.gif" ></span><div class="iconText" >Ext Ref</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getInvestigationFormId()!=null && acitbl.getInvestigationFormId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) ){  %><li id="investigationFormId"><a href="#investigationForm" alt="External Referral" title="External Referral"><span><img id="investigationImg" src="images/MI_RecordRefferalletter.gif" ></span><div class="iconText" >Ext Ref</div></a></li>
<%}else{%><li id="investigationFormId" style="display:none;"><a href="#investigationForm" alt="External Referral" title="External Referral"><span><img id="investigationImg" src="images/MI_RecordRefferalletter.gif" ></span><div class="iconText" >Ext Ref</div></a></li><%}%>	
<% if( ((roleId==1231 || roleId==1281) && acitbl.getTnmId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
<li id="TnmId" ><a href="#Tnm" alt="Tnm" title="Tnm"><span><img id="tnmImg" src="images/tnm.jpeg" ></span><div class="iconText" >TNM</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getTnmId()!=null && acitbl.getTnmId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat)) ){  %><li id="TnmId"><a href="#Tnm" alt="Tnm" title="Tnm"><span><img id="tnmImg" src="images/tnm.jpeg" ></span><div class="iconText" >TNM</div></a></li>
<%}else{%><li id="TnmId" style="display:none;"><a href="#Tnm" alt="Tnm" title="Tnm"><span><img id="tnmImg" src="images/tnm.jpeg" ></span><div class="iconText" >TNM</div></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getVitalABDM().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
<li id="vitalABDM"><a href="#vitalABHA" alt="Vitals" title="Vitals"><span><img id="vitals" src="images/vital-signs.png" style="height:26px; width:30px" ></span><div class="iconText">Vitals</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getVitalABDM()!=null && acitbl.getVitalABDM().toString().equals("1") && ("open".equalsIgnoreCase(epiStat))){  %>
<li id="vitalABDM"><a href="#vitalABHA" alt="Vitals" title="Vitals"><span><img id="vitals" src="images/vital-signs.png" style="height:26px; width:30px" ></span><div class="iconText">Vitals</div></a></li>
<%}else{%>
<li id="vitalABDM" style="display:none;"><a href="#vitalABHA" alt="Vitals" title="Vitals"><span><img id="vitals" src="images/vital-signs.png" style="height:26px; width:30px" ></span><div class="iconText">Vitals</div></a></li><%}%>
<% if( ((roleId==1231 || roleId==1281) && acitbl.getGrowthChartId().toString().equals("1") && !("doctorWL".equalsIgnoreCase(workListType)) && ("opd".equalsIgnoreCase(episodeType) || "tc".equalsIgnoreCase(episodeType) || "hlck".equalsIgnoreCase(episodeType) || "proc".equalsIgnoreCase(episodeType) || "rtd".equalsIgnoreCase(episodeType) || "dac".equalsIgnoreCase(episodeType) || "emg".equalsIgnoreCase(episodeType)))) {  %>
<li id="growthChartId" ><a href="#GrowthChart" alt="GrowthChart" title="GrowthChart"><span><img id="growthChartImg" src="images/growthChart.png" ></span><div class="iconText" >GROWTH</div></a></li>
<% }else if(acitbl!=null && !acitbl.equals("") && acitbl.getGrowthChartId()!=null && acitbl.getGrowthChartId().toString().equals("1") && ("open".equalsIgnoreCase(epiStat))){  %><li id="growthChartId"><a href="#GrowthChart" alt="GrowthChart" title="GrowthChart"><span><img id="growthChartImg" src="images/growthChart.png" ></span><div class="iconText" >GROWTH</div></a></li>
<%}else{%><li id="growthChartId" style="display:none;"><a href="#GrowthChart" alt="GrowthChart" title="GrowthChart"><span><img id="growthChartImg" src="images/growthChart.png" ></span><div class="iconText" >GROWTH</div></a></li><%}%>	
            <%}else{%> 
				<li id="orderId1" style="display: none;" ><a href="#order1" alt="op note" title="OP Note"><span><img id="opnoImg" src="images/MI_OpConsultantNote.gif" style="height:26px; width:30px" ></span><div class="iconText">OP Note</div></a></li>
				<li id="orderId2" style="display: none;"><a href="#order1" alt="op note" title="Physiotherapy Note"><span><img id="opno" src="images/physiotherapy.gif" style="height:26px; width:30px" ></span><div class="iconText">PT Note</div></a></li>
				<li id="vitalABDM" style="display: none;"><a href="#vitalABHA" alt="Vitals" title="Vitals"><span><img id="vitals" src="images/vital-signs.png" style="height:26px; width:30px" ></span><div class="iconText">Vitals</div></a></li>
				<li id="clinicalNotesId" style="display: none;"><a href="#clinicalNotes" alt="Clinical Notes" title="Clinical Notes"><span><img id="clinicalnotesImg" src="images/MI_ClinicalNotes.gif" ></span><div class="iconText">NOTES</div></a></li>
				<li id="clinicalCalculatorsId" style="display: none;"><a href="#clinicalCalculators" alt="Clinical Calculators" title="Clinical Calculators"><span><img id="clinicalcalImg" src="images/MI_ClinicalCalc.gif" ></span><div class="iconText">CALC</div></a></li>
				<li id="chartsId" style="display: none;"><a href="#charts" alt="Charts" title="Charts"><span><img id="chartsImg" src="images/MI_ChartSummary.gif" ></span><div class="iconText">CHARTS</div></a></li>
				<%if("opd".equalsIgnoreCase(episodeType)){}else{%><li id="medAdminChartId" style="display: none;"><a href="#medAdminChart" alt="MAR" title="MAR"><span><img id="marImg" src="images/MI_MAR.gif" ></span><div class="iconText">MAR</div></a></li><%}%>
				<li id="orderId" style="display: none;"><a href="#order" alt="Plan Of Care" title="Plan Of Care"><span><img id="planofcareImg" src="images/MI_Orders.gif" ></span><div class="iconText">Rx</div></a>
				<li id="generalInstructionId" style="display: none;"><a href="#generalInstruction" alt="General Instruction" title="General Instruction"><span><img id="generalInstructionImg" src="images/generalInstruction.gif" ></span><div class="iconText">INST</div></a></li>
				<li id="recordDiagnosisId" style="display: none;"><a href="#recordDiagnosis" alt="Record Diagnosis" title="Diagnosis"><span><img id="diagnosisImg" src="images/MI_Diagnosis.gif" ></span><div class="iconText">Ds</div></a></li>
				<li id="recordProcedureId" style="display: none;"><a href="#recordProcedure" alt="Record Procedure" title="Procedure "><span><img id="proceduresImg" src="images/MI_Procedures.gif" ></span><div class="iconText">Pr</div></a></li>
				<li id="referralSummaryId" style="display: none;"><a href="#referralSummary" alt="Referral" title="Referral"><span><img id="referralImg" src="images/MI_RecordRefferalletter.gif" ></span><div class="iconText">Int Ref</div></a></li>
				<li id="investigationFormId" style="display: none;"><a href="#investigationForm" alt="External Referral" title="External Referral"><span><img id="investigationImg" src="images/MI_RecordRefferalletter.gif" ></span><div class="iconText">Ext Ref</div></a></li>
				<li id="uploadImagesId" style="display: none;"><a href="#uploadImages" alt="Upload Images" title="Upload Images"><span><img id="imgUploadImg" src="images/image_upload.gif" ></span><div class="iconText">Upload</div></a></li>
				<%if("opd".equalsIgnoreCase(episodeType)){}else{%><li id="bedManagementId" style="display: none;"><a href="#bedManagement" alt="Bed Management" title="Bed Management"><span><img id="bedImg" src="images/bed.gif" ></span><div class="iconText">Bed Tx</div></a></li><%} %>
				<li id="allergiesId" style="display: none;"><a href="#allergies" alt="Record Allergies" title="Record Allergies"><span><img id="allegyImg" src="images/RecordAllergy.png" ></span><div class="iconText">Allergies</div></a></li>
				<li id="transferPractitionerId" style="display: none;"><a href="#transferPractitioner" alt="Transfer Practitioner" title="Transfer Practitioner"><span><img id="transferPractitionerImg" src="images/transferPract.jpg" ></span><div class="iconText">Tr Dr</div></a></li>
				<%if("opd".equalsIgnoreCase(episodeType)){}else{%><li id="radiotheraphyId" style="display: none;"><a href="#radiotheraphy" alt="Radiotheraphy" title="Radiotheraphy"><span><img id="radiotheraphyImg" src="images/ICON_LINAC_table.gif" ></span><div class="iconText">RT</div></a></li><% }%>
				<li id="consentFormId" style="display: none;"><a href="#consentForm" alt="ConsentForm" title="ConsentForm"><span><img id="consentFormImg" src="images/consentForm.jpg" ></span><div class="iconText">CONSENT</div></a></li>
				<li id="DietNotesId" style="display: none;"><a href="#DietNotes" alt="DietNotes" title="DietNotes"><span><img id="dsImg" src="images/Diet.png.jpeg" ></span><div class="iconText">Diet</div></a></li> 
				<%if("opd".equalsIgnoreCase(episodeType)){}else{%><li id="tentativeId" style="display: none;"><a href="#tentative" alt="Tentative" title="Tentative Discharge Date"><span><img id="tddImg" src="images/tantative.png" ></span><div class="iconText">TDD</div></a></li><%} %>
				<li id="attributeId" style="display: none;"><a href="#attribute" alt="Attribute" title="Attribute"><span><img id="attImg" src="images/attribute.png" ></span><div class="iconText">Attr</div></a></li>
				<%if("opd".equalsIgnoreCase(episodeType)){}else{%><li id="dischargesummaryId" style="display: none;"><a href="#DischargeSummary" alt="DischargeSummary" title="Discharge Summary"><span><img id="dischargesummaryImg" src="images/DischargeSummary.png" ></span><div class="iconText">DS</div></a></li><%} %>
				<li id="vaccineId" style="display: none;"><a href="#Vaccine" alt="Vaccine" title="Vaccine"  ><span><img id="vaccineImg" style="width:24px;" src="images/vaccine.png" ></span><div class="iconText">VACCINE</div></a></li>
				<li id="TnmId" style="display: none;"><a href="#Tnm" alt="Tnm" title="Tnm"><span><img id="tnmImg" src="images/tnm.png.jpeg" ></span><div class="iconText">TNM</div></a></li>
				<li id="opToIpTransferId" style="display: none;"><a href="#opToIpTransfer" alt="opToIpTransfer" title="OP to IP Transfer"><span ><img style="width:24px; id="opToIpTransferImg" src="images/op-ip-transfer.jpg" ></span><div class="iconText">OP to IP</div></a></li>
				<li id="growthChartId" style="display:none;"><a href="#GrowthChart" alt="GrowthChart" title="GrowthChart"><span><img id="growthChartImg" src="images/growthChart.png" ></span><div class="iconText" >GROWTH</div></a></li>
				<li id="jointclinicaId" style="display: none;"><a href="#jointclinic" alt="jointclinic" title="jointclinicAssesment"><span><img id="orgsjoinImg" src="images/joint.jpg" ></span><div class="iconText">JCA</div></a></li>
				<li id="docLinksId" style="display: none;"><a href="#docLinks" alt="Links" title="Links"><span><img id="stripImg" src="images/MI_RightStrip2.gif" ></span><div class="iconText">LINKS</div></a></li>
				<script>
				document.addEventListener("DOMContentLoaded", function () {
				document.getElementById("floorId").style.display = "none";
				document.getElementById("search").style.display = "none";
				});
				</script>
			<%}  %>		
				<input type="hidden" name="ipdHead" id="ipdHead" /><input type="hidden" name="ipdDiet" id="ipdDiet" /> </ul>
			<div id="home" style="padding:0px !important"><table width="100%" height="100%" border="1" cellpadding="0" cellspacing="0" style="overflow:auto;">
					<tr valign="middle"><td class="contentCA" valign="top" width="33%"><h3><span class="activeproblems">Active Problems<a href="javascript:clinicalRecordFullView('Active Problems');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3>
							<div><table class="grid" style="font-size:19.4px; font-family:Verdana,Arial,sans-serif;"	width="100%" align="center" id="activeProblemsTbl" name="activeProblemsTbl">
										<tbody><tr><td class="COLUMNHEADERCENTER1" align="center" wrap="">
													<FONT align="top">ICD Code</FONT></td><td colSpan="3" class="COLUMNHEADERCENTER1" noWrap align="center">
													<FONT align="top">Description</FONT></td></tr></tbody></table>
								<input type="hidden" name="activeProblemsTblLength" id="activeProblemsTblLength" /></div></td>
						<td class="contentCA" valign="top" width="33%"><h3><span class="currentmedications">Current Medications<a href="javascript:clinicalRecordFullView('Current Medications');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3>
							<div><table style="font-size:19.4px; font-family:Verdana,Arial,sans-serif;" width="100%" border="0" cellspacing="0" cellpadding="0" id="currentMedicationTbl" name="currentMedicationTbl"></table>
							<input type="hidden" name="currentMedicationTblLength" id="currentMedicationTblLength" /></div></td>
						<td class="contentCA" valign="top" width="33%"><h3><span class="clinicalnotes">Clinical Notes<a href="javascript:clinicalRecordFullView('Clinical Notes');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3>
							<div><table style="font-size:19.4px; font-family:Verdana,Arial,sans-serif;" class="grid" width="100%" align="center" id="notesTbl" name="notesTbl"></table>
							   <input type="hidden" name="notesTblLength" id="notesTblLength" /></div></td></tr>
					  <tr valign="middle"><td class="contentCA" valign="top"><h3><span class="allergies">Allergies<a href="javascript:clinicalRecordFullView('Allergies');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3>
							<div><table style="font-size:19.4px; font-family:Verdana,Arial,sans-serif;" class="grid" width="100%" align="center" id="allergiesTbl" name="allergiesTbl">
													<tbody><tr><td class="COLUMNHEADERCENTERICONS2" align="center" wrap="">
																<FONT align="top">Event Type</FONT>
															</td>
															<td class="COLUMNHEADERCENTERICONS2" noWrap align="center">
																<FONT align="top">Allergen</FONT>
															</td>
															<td class="COLUMNHEADERCENTERICONS2" noWrap align="center">
																<FONT align="top">Recorded Date</FONT>
															</td>
															<td class="COLUMNHEADERCENTERICONS2" noWrap align="center">
																<FONT align="top">Status</FONT></td></tr></tbody></table>
							   <input type="hidden" name="allergiesTblLength" id="allergiesTblLength" /></div></td>
						<td class="contentCA" valign="top"><h3><span class="Results">Results(Lab,Radiology and Cardiology)<a href="#resultsFullView" id="resultsView" title="View All"><img src="images/Max.png" align="right"></a><a href="#labResultsTreeView" id="labResultsTreeView" title="Results - LAB"><img src="images/LabResults.png" align="right"></a></span></h3>
							<div>
							<table style="font-size:19.4px; font-family:Verdana,Arial,sans-serif;" class="grid" width="100%" align="center" id="resultsTbl" name="resultsTbl">	</table>	 </div></td>
						<td class="contentCA" valign="top"><h3><span class="pendingorders">Pending Orders<a href="javascript:clinicalRecordFullView('Pending Orders');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3>
							<div><table style="font-size:19.4px; font-family:Verdana,Arial,sans-serif;" width="100%" border="0" cellspacing="0" cellpadding="0" id="pendingOrdersTbl" name="pendingOrdersTbl"></table>	
							<input type="hidden" name="pendingOrdersTblLength" id="pendingOrdersTblLength" /></div></td>  </tr>
                         <tr valign="middle">
						<td class="contentCA" valign="top" width="33%"><h3><span class="nursingNoteOne">Nursing Notes<a href="javascript:clinicalRecordFullView('Nursing Notes');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3>
							<div><table class="grid" style="font-size:19.4px; font-family:Verdana,Arial,sans-serif;"	width="100%" align="center" id="nursingNoteOneTbl" name="nursingNoteOneTbl"><tbody></tbody></table>
								<input type="hidden" name="nursingNoteOneTblLength" id="nursingNoteOneTblLength" /></div></td>
						<td class="contentCA" valign="top" width="33%"><h3><span class="nursingNoteTwo">Psychiatric Notes<a href="javascript:clinicalRecordFullView('Psychiatric Notes');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3>
							<div>
							<table style="font-size:19.4px; font-family:Verdana,Arial,sans-serif;" width="100%" border="0" cellspacing="0" cellpadding="0" id="psychiatricNoteTbl" name="psychiatricNoteTbl"></table>
							<input type="hidden" name="psychiatricNoteTblLength" id="psychiatricNoteTblLength" /></div></td>
						<td class="contentCA" valign="top" width="33%"><h3><span class="servicenotes">Service Notes<a href="javascript:clinicalRecordFullView('Service Notes');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3>
							<div><table style="font-size:19.4px; font-family:Verdana,Arial,sans-serif;" class="grid" width="100%" align="center" id="serviceNotesTbl" name="serviceNotesTbl"></table>
							   <input type="hidden" name="servicenotesTblLength" id="servicenotesTblLength" /></div></td>
					  </tr>
					   <tr valign="middle">
						<td class="contentCA" valign="top"><h3><span class="proceduredetails">Procedures Details<a href="javascript:clinicalRecordFullView('Procedure Details');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3>
							<div>
							<table style="font-size:19.4px; font-family:Verdana,Arial,sans-serif;" width="100%" border="0" cellspacing="0" cellpadding="0" id="currentProcedureTbl" name="currentProcedureTbl"></table>	
							<input type="hidden" name="currentProcedureTblLength" id="currentProcedureTblLength" /></div>
						</td>
						<td class="contentCA" valign="top"><h3><span class="encounters">Encounters<a href="javascript:clinicalRecordFullView('Encounters');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3>
							<div>
							<table style="font-size:19.4px; font-family:Verdana,Arial,sans-serif;" width="100%" border="0" cellspacing="0" cellpadding="0" id="prevEncountersTbl" name="prevEncountersTbl">
							</table>	
							<input type="hidden" name="prevEncountersTblLength" id="prevEncountersTblLength" />
							</div>
						</td>
						<td class="contentCA" valign="top"><h3><span class="outsideReport">Outside Reports<a href="javascript:clinicalRecordFullView('Outside Report');"  title="View All"><img src="images/Max.png" align="right"></a></span></h3>
							<div><table style="font-size:19.4px; font-family:Verdana,Arial,sans-serif;" width="100%" border="0" cellspacing="0" cellpadding="0" id="outsideReportTbl" name="outsideReportTbl"></table>
								<input type="hidden" name="outsideReportTblLength" id="outsideReportTblLength" />
								<div class="modal_bg2"></div><div class="modal2" style="display:none" ><img class="enlarged_img"><a class="popup_close" href="javascript:closeDiv();">X</a></div></div></td> </tr></table>
</div>					<div id="clinicalNotes"><script>
								$(function() {
									var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
									previousValue = "";
									$( "#consFeeDocName" ).autocomplete({
										minLength: 3,
										source: "ajaxAction.do?dispatch=searchDoctorsForRecordFeeAtNotesIcon",
										select: function( event, ui ) {
											$( "#consFeeDocName" ).val( ui.item.name);
											$( "#consFeeDocId" ).val( ui.item.id);
											document.getElementById("consFeeDocName").readOnly=true;
											return false;
										},
										change: function( event, ui ) {
											if(ui.item==null){
												document.getElementById("consFeeDocName").value='';
												document.getElementById("consFeeDocId").value='';
												return false;
											}else{
												document.getElementById("consFeeDocName").readOnly=true;
											}
										}
									}).keyup(function() {
										var isValid = false;
										for (i in validOptions) {
											if (validOptions[i]==(this.value.slice(-1))) {
												isValid = true;
											}
										}
										if (isValid) {
											this.value = previousValue
										} else {
											previousValue = this.value;
										}
									}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
										return $( "<li>" )
										.append( "<a>" + item.name +"</a>" )
										.appendTo( ul );
										
									};$("#consFeeDocName").on('keydown', function(event) {if ( event.keyCode === 13) {event.preventDefault();}});
								});
								$('#save').live('click', function (event) {
									var patId=document.getElementById('patientId').value;
									var epdId=document.getElementById('episodeId').value;
									var tempId=document.getElementById('templateId').value;
									var flag = $("#clinicalForm").validationEngine('validate');								
									if(flag){
										document.getElementById("save").disabled=true;
										document.getElementById("SignOff").disabled=true;
										var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveTemplateData&patientId="+patId+"&episodeId="+epdId+"&templateId="+tempId+"&draft=1",$( "#clinicalForm" ).serialize(), {type: "data",success: function (data) {	}	})
														.done(function(responseText) { 
															jQuery.blockUI({ 
																theme:     true, 
																title:    'Clinical Note Save', 
																message:  responseText, 
																timeout:   3000 
															});
															document.getElementById('templateId').value=tempId;
															document.getElementById("save").disabled=false;
															document.getElementById("save").style.display="table";
															document.getElementById("SignOff").disabled=false;
															document.getElementById("SignOff").style.display="table";
														})
									}					
								});
								$('#SignOff').live('click', function (event) {
									var patId=document.getElementById('patientId').value;
									var epdId=document.getElementById('episodeId').value;
									var tempId=document.getElementById('templateId').value;
									var flag = $("#clinicalForm").validationEngine('validate');								
									if(flag){
										document.getElementById("save").disabled=true;
										document.getElementById("SignOff").disabled=true;
										var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveTemplateData&patientId="+patId+"&episodeId="+epdId+"&templateId="+tempId,$( "#clinicalForm" ).serialize(), {type: "data",success: function (data) {	}	})
														.done(function(responseText) { 
															jQuery.blockUI({ 
																theme:     true, 
																title:    'Clinical Note Save', 
																message:  responseText, 
																timeout:   3000 
															});
															$('#clinicalForm')[0].reset();
															$("#displayTemplate").empty();
															document.getElementById("save").disabled=false;
															document.getElementById("save").style.display="none";
															document.getElementById("SignOff").disabled=false;
															document.getElementById("SignOff").style.display="none";
														})
									}					
								});
								$('#consFeeDocResetBtn').live('click', function (event) {
									document.getElementById('consFeeDocId').value="";
									document.getElementById('consFeeDocName').value="";
									document.getElementById('consFeeDocName').readOnly=false;
								});		
								$('#recConsultationFee').live('click', function (event) {
									var patId	=	document.getElementById('patientId').value;
									var epdId	=	document.getElementById('episodeId').value;
									var epdType	=	document.getElementById('episodeType').value;
									var docId	=	document.getElementById('consFeeDocId').value;
									var orderedItems	=	document.getElementById('previousDoctorFee').value;
									var n 				= 	-1;
									if(orderedItems!=""){
										n 				= 	orderedItems.indexOf(docId);
									}
									if(parseInt(n)>=0){
										$('<div></div>').appendTo('body')
										.html('<div><h6><br> Consultation fee has already been added. Do You Still Want to record it?</h6></div>')
										.dialog({
											modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
											width: 'auto', resizable: false,
											buttons: {
												Yes: function () {
													$(this).remove();
													var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveDoctorFee&patientId="+patId+"&episodeId="+epdId+"&epdType="+epdType,$( "#clinicalForm" ).serialize(), {type: "data",success: function (data) {	}	})
													.done(function(responseText) { 
														jQuery.blockUI({ 
															theme:     true, 
															title:    'Clinical Note Save', 
															message:  responseText, 
															timeout:   3000 
														});
														$('#clinicalForm')[0].reset();
														checkForPreviousDayDoctorFee();
													})
												},
												No: function () {
													$(this).dialog("close");
												}
											},
											close: function (event, ui) {
												$(this).remove();
											}
										});
									}else{
										$('<div></div>').appendTo('body')
										.html('<div><h6><br> Do you want to Collect Consultation fee?</h6></div>')
										.dialog({
											modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
											width: 'auto', resizable: false,
											buttons: {
												Yes: function () {
													$(this).remove();
													var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveDoctorFee&patientId="+patId+"&episodeId="+epdId+"&epdType="+epdType,$( "#clinicalForm" ).serialize(), {type: "data",success: function (data) {	}	})
													.done(function(responseText) { 
														jQuery.blockUI({ 
															theme:     true, 
															title:    'Clinical Note Save', 
															message:  responseText, 
															timeout:   3000 
														});
														$('#clinicalForm')[0].reset();
														checkForPreviousDayDoctorFee();
													})
												},
												No: function () {
													$(this).dialog("close");
												}
											},
											close: function (event, ui) {
												$(this).remove();
											}
										});
									}
								});	
								$('#clinicalNotesId').live('click', function (event) {
									document.getElementById('tab31').click();
									checkForPreviousDayDoctorFee();		
								});
								function checkForPreviousDayDoctorFee(){
									var patId=document.getElementById('patientId').value;
									var epdId=document.getElementById('episodeId').value;
									var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPreiousDayDoctorFee&patientId="+patId+"&episodeId="+epdId,{type: "data",success: function (data) {	}	})
													.done(function(responseText) { 
														document.getElementById('previousDoctorFee').value=responseText;
													})
								}
								$(function() {
									$('#templateFromDate').datepicker({ 
										maxDate: new Date,
										dateFormat: 'dd/mm/yy',
									});
									$('#templateToDate').datepicker({ 
										maxDate: new Date,
										dateFormat: 'dd/mm/yy',
									});
								});
								$(function() {
									var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
									previousValue = "";
									$( "#templateGenBy" ).autocomplete({
										minLength: 3,
										source: "ajaxAction.do?dispatch=searchUserNames",
										select: function( event, ui ) {
											$( "#templateGenBy" ).val( ui.item.userName);
											document.getElementById("templateGenBy").readOnly=true;
											return false;
										},
										change: function( event, ui ) {
											if(ui.item==null){
												document.getElementById("templateGenBy").value='';
												return false;
											}else{
												document.getElementById("templateGenBy").readOnly=true;
											}
										}
									}).keyup(function() {
										var isValid = false;
										for (i in validOptions) {
											if (validOptions[i]==(this.value.slice(-1))) {
												isValid = true;
											}
										}
										if (isValid) {
											this.value = previousValue
										} else {
											previousValue = this.value;
										}
									}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
										return $( "<li>" )
										.append( "<a>" + item.userName+"</a>" )
										.appendTo( ul );
									};	
								});
								$('#templateGenByClear').live('click', function (event) {
									document.getElementById("templateGenBy").value='';
									document.getElementById("templateGenBy").readOnly=false;	
								});
								function displayForOTNotes(val){
									var epdId=document.getElementById('episodeId').value;
									if(val==""){
										document.getElementById('dynamicNotesSearchBTN').style.display	=	"table-row";
										document.getElementById('dateNotesRow').style.display			=	"none";
										document.getElementById('generatedByNotesRow').style.display	=	"none";
										document.getElementById('notesNameRow').style.display			=	"table-row";
										getTemplateNameAccToTemplateType(val,'templateIdForSearch',epdId,document.getElementById("recordTemplate").checked);
										$("#searchSaveData tr").remove();
										$("#otNotesTbl tr").remove();
									}else if(val=="otNotes"){
										document.getElementById('dynamicNotesSearchBTN').style.display	=	"none";
										document.getElementById('dateNotesRow').style.display			=	"none";
										document.getElementById('generatedByNotesRow').style.display	=	"none";
										document.getElementById('notesNameRow').style.display			=	"none";
										$("#searchSaveData tr").remove();
										$("#otNotesTbl tr").remove();
										otProcedureSearch();
									}else{
										document.getElementById('dynamicNotesSearchBTN').style.display	=	"table-row";
										document.getElementById('dateNotesRow').style.display			=	"none";
										document.getElementById('generatedByNotesRow').style.display	=	"none";
										document.getElementById('notesNameRow').style.display			=	"table-row";
										getTemplateNameAccToTemplateType(val,'templateIdForSearch',epdId,document.getElementById("recordTemplate").checked);
										$("#searchSaveData tr").remove();
										$("#otNotesTbl tr").remove();
									}
								}
								function otProcedureSearch() {
									var patId=document.getElementById('patientId').value;
									var epdId=document.getElementById('episodeId').value;
									$.ajax({
										type: "GET",
										url: "ajaxAction.do?dispatch=searchOTSurgeryDetails&patientId="+patId+"&episodeId="+epdId,
										dataType:"json",
										success: function(data){
											if(data.Messages.length){
												document.getElementById('otNotesTbl').style.display	=	"table";
												$.each(data.Messages, function(i,data){
													addRowToOtNotesTbl(data);
												});
											}else{
												jQuery.blockUI({ 
													theme:     true, 
													title:    'OT Notes', 
													message:  'No Surgery Performed', 
													timeout:   3000 
												});
											}
										}
									});
								}
								$('#tab32').live('click', function (event) {
									getTemplateNotes('<%=epForm.getEpisodeId()%>','templateIdForSearch');	
								});
							</script>
							<div class="webfx-main-body"><div class="tab-pane" id="article-tab2">
									<script type="text/javascript">tabPane = new WebFXTabPane( document.getElementById( "article-tab2" ), true );</script><div class="tab-page" id="create-page2" ><h2 id="tab31" class="tab">Save Notes</h2><form  name="clinicalForm" id="clinicalForm"><table width="100%"><tr>
												<td align="left" width="11%" class="ms" >PSYCHIATRIC NOTES</td>
												<td align="left" width="40%"><select class="input_field_mdropdown validate[required]" id="StaicTemplateId" name="StaicTemplateId"  />            
															<option value="">Select</option>
															<option value="hamilton">Hamilton Anxiety Rating Scale(HAM-A)</option> <option value="zungDepression">ZUNG SELF RATING DEPRESSION SCALE</option>
															<option value="adultSelfNote">Adult ADHD Self-Report(ASRS-V1.1)Sympton Checklist</option> <option value="ageingSymptoms">Ageing Male's Symptoms (AMS) Questionnaire</option>
															<option value="hamiltonDepression">Hamilton Depression Rating Scale</option> <option value="alcoholTestSelf">The Alcohol Use Disorders Identification Test: Self-Report Version</option>
															<option value="clinicalOpiate">Clinical Opiate Withdrawal Scale </option> <option value="barness">Barnes Akathisia Rating Scale (BAS) </option>
															<option value="clinicalGlobal">Clinical Global Impression (CGI)</option> <option value="liebowitzSocial">Liebowitz Social Phobia Symptom Scale</option>
															<option value="folsteinMiniMental">Folstein Mini-Mental State Examination(MMSE)</option> <option value="yongMania">Young Mania Rating Scale(YMRS)</option>
															<option value="mantgomery">Montgomery Asberg Depression Rating Scale(MADRS)</option> <option value="briefPsychiatric">Brief Psychiatric Rating Scale(BPRS)</option>
															<option value="yaleBrown">Yale Brown Obsessive Compulsive Scale (Y-BOCS)</option> <option value="congnitive">Cognitive Fab A Frontal Assessment Battery at Bedside</option>
															<option value="simpsonAngus">Simpson Angus Extrapyramidal Side Effects Scale</option> <option value="behavioral">BIS BAS scales Behavioral Approach System</option>
															<option value="abnormal">Abnormal Involuntary Movement Scale(AIMS)</option> <option value="montreal">Montreal Cognitive Assessment (MOCA)</option>
															<option value="dementia">International HIV Dementia Scale (IHDS)</option></select></td>
													<td align="left">Notes <span class="mandatory">*</span></td><td  style="padding-right:400px">
														<select class="input_field_mdropdown validate[required]" id="templateId" name="templateId" onclick="removeValidations(this.value)";/>            
															<option value="">Select</option>
															<option value="ipNote">Admission Note</option>
															<option value="dischargeNote">Discharge Note</option>
															<option value="opFollowUpNote"   >OP FollowUP note </option> 
															<option value="mealNote">Meal Note</option>
															<option value="rylesTubeNote">Ryles Tube Feed Note</option>
															<option value="physiotherapyNote">Physiotherapy Note</option>
														<!--	<option value="CovidScreenCheckList">Covid Screen Checklist</option>
															<option value="ancNote">ANC Note</option> -->
															<option value="neuroClinicalNote">OP Consult Notes</option>
												<% 	try {
																Hashtable ht		= 	util.getTemplatesListByEmpType(empTypeId);
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0; 
																String desc			=	"";
																for(int i=0;i<listOfIds.size();i++) {
																	id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																	desc 			= 	ht.get(id).toString();%>
																		<option value="<%=id%>" > <%=desc%></option>
												<% 					}				
																}catch (Exception e) {
																	e.printStackTrace();
																} 	%>
														</select></td></tr></table>
											<table width="100%" border="0" id="ipdConsTbl" style="display:none;"><tr><td align="right" width="50%">Select Doctor<span class="mandatory">*</span></td><td align="left" width="50%">
														<input type="text" size="25" class="input_field_medium" name="consFeeDocName" id="consFeeDocName">
														<input type="hidden" name="consFeeDocId"  id="consFeeDocId"/>
														<input type="hidden" name="previousDoctorFee"  id="previousDoctorFee" value=""/>
														<input type="button" id="consFeeDocResetBtn" name="consFeeDocResetBtn" value="Clear"/>
													<%	if(epForm.getMedDischargeDate()!=null && !epForm.getMedDischargeDate().equals("")){%>
															<input type="button" name="recConsultationFee" id="recConsultationFee" value="Record Fee" disabled="true" />
													<%	}else{%>
															<input type="button" name="recConsultationFee" id="recConsultationFee" value="Record Fee"/>
													<%	}%>
													</td></tr></table>
											<table id="searchData"  border="0" align="center" width="100%"></table>
											<input type="hidden" id="saveData" name="saveData" value="">
											<table id="displayTemplate"  border="0" align="center" width="100%"></table>
											<table id='dynamicNotesRowID' width="100%">
											<tr><td align='right' width='96%'>
											<input type="button" value="Record" id="save" name="save" style="display:none"/></td>
											<td><input type="button" value="SignOff" id="SignOff" name="SignOff" style="display:none"/></td></tr></table></form></div>
									<div class="tab-page" id="search-page2" ><h2 id="tab32" class="tab">Search Notes</h2><form  name="clinicalForm" id="clinicalForm"><table width="100%">
												<tr id="dateNotesRow" style='display:none' > 
													<td align="right" width="50%">Date [From-To]</td><td align="left" width="50%">
														<input type="text" id="templateFromDate" name="templateFromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker" readonly /> -
														<input type="text" id="templateToDate" name="templateToDate" class="input_field_medium validate[custom[custdate],future[#templateFromDate],past[now]] text-input datepicker" readonly /></td></tr>
												<tr id="generatedByNotesRow" style='display:none'  >
													<td align="right" width="50%">Generated By</td>
													<td align="left" width="50%">
														<input type="text" id="templateGenBy" name="templateGenBy" class="input_field_medium"/>
														<input type="button" value="Clear" id="templateGenByClear" name="templateGenByClear" /></td></tr>
												<tr id="dynamicNotesCatRow"><td align="right" width="50%">Note Category</td><td align="left" width="50%">
														<select id="templateType" name="templateType" onchange="displayForOTNotes(this.value)" >
															<option value="">Select</option>
															<option value="physician">Physician</option>
															<option value="nurse">Nurse</option>
															<option value="otNotes">OT Notes</option>
														</select></td></tr>
												<tr id="notesNameRow"><td align="right" width="50%">Notes</td><td align="left" width="50%">
														<select class="input_field_mdropdown" id="templateIdForSearch" name="templateIdForSearch"  >            
															<option value="">Select</option>
														<% 	try {
																Hashtable ht		= 	util.getTemplatesListForPatient(epForm.getEpisodeId());
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0; 
																String desc			=	"";
																for(int i=0;i<listOfIds.size();i++) {
																	id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																	desc 			= 	ht.get(id).toString();%>
																		<option value="<%=id%>" > <%=desc%></option>
														<% 		}				
															}catch (Exception e) {
																e.printStackTrace();
															} 	%>
														</select>
														<input type="checkbox" id="recordTemplate" name="recordTemplate" onclick="displayForOTNotes(document.getElementById('templateType').value)"/>Recorded Notes</td></tr>
												<tr id="dynamicNotesSearchBTN">
													<td colspan="2" align="right"><input type="button" value="Search" id="searchTemplate" name="searchTemplate" /></td></tr></table>
											<table width="100%" id="otNotesTbl" style="display:none"></table>
											<table id="searchSaveData"  border="0" align="center" width="100%"></table>
											<input type="hidden" id="saveData" name="saveData" value="">
											<input type="button" value="Save" id="save" name="save" style="display:none"/></form></div></div></div></div>
						<div id="clinicalCalculators">
							<script>
								var ecogTable;
								function ecogSearch(){
									var patId=document.getElementById('patientId').value;
									var episodeId=document.getElementById('episodeId').value;
									var ecogTable1 = $("#ecogTbl").dataTable();
									ecogTable1.fnDestroy();
									ecogTable	=	$("#ecogTbl").dataTable( {
										"bServerSide": true,
										"sAjaxSource": "clinicalSearchAction.do?dispatch=searchEcog&patientId="+patId+"&episodeId="+episodeId,
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
										"iDisplayLength": 5
									});
								}
								$('#calBMI').live('click', function (event) {
									var height=$('#heightBmiId').val();
									var weight=$('#weightBmiId').val();
									var bmiValue=parseFloat(weight)*parseFloat(100*100)/(parseFloat(height)*parseFloat(height));
									bmiValue = round(bmiValue, 2);
									$('#bmiValue').val(round(bmiValue,2));
								});
								$('#calBSA').live('click', function (event) {
									var height=$('#heightBsaId').val();
									var weight=$('#weightBsaId').val();
									var bsaValue=parseFloat(0.0235 )*Math.pow(parseFloat(height),parseFloat(0.42246))*Math.pow(parseFloat(weight),parseFloat(0.51456));
									bsaValue = round(bsaValue, 2);
									$('#bsaValue').val(bsaValue);
								});
								function round(number,X){
									X = (!X ? 2 : X);
									return Math.round(number*Math.pow(10,X))/Math.pow(10,X);
								}
								$(function() {
									$( "#weightCiId" ).blur(function() {
										var height=$('#heightCiId').val();
										var weight=$('#weightCiId').val();
										if(height!="" && weight!=""){
											var bsaValue=parseFloat(0.0235 )*Math.pow(parseFloat(height),parseFloat(0.42246))*Math.pow(parseFloat(weight),parseFloat(0.51456));
											bsaValue = round(bsaValue, 2);
											$('#bsaCiId').val(bsaValue);
										}
									});
									$( "#heightCiId" ).blur(function() {
										var height=$('#heightCiId').val();
										var weight=$('#weightCiId').val();
										if(height!="" && weight!=""){
											var bsaValue=parseFloat(0.0235 )*Math.pow(parseFloat(height),parseFloat(0.42246))*Math.pow(parseFloat(weight),parseFloat(0.51456));
											bsaValue = round(bsaValue, 2);
											$('#bsaCiId').val(bsaValue);
										}
									});
								});
								$('#calCi').live('click', function (event) {
									var cardVal=$('#cardOutId').val();
									var bsaVal=$('#bsaCiId').val();
									var bsaValue=parseFloat(cardVal)/parseFloat(bsaVal);
									bsaValue = round(bsaValue, 2);
									$('#ciValue').val(bsaValue);
								});
								$('#calCpp').live('click', function (event) {
									var map=$('#mapId').val();
									var ip=$('#ipId').val();
									if(map!="" && ip!=""){
										if(parseFloat(map)<parseFloat(ip)){
											$('#cppValue').val('');
											alert("Mean arterial pressure should be greater than Intracranial pressure");
										}else{
											var cppValue=parseFloat(map)-parseFloat(ip);
											cppValue = round(cppValue, 2);
											$('#cppValue').val(cppValue);
										}
									}else{
										alert("Values Required");
									}
								});
								$('#calCC').live('click', function (event) {
									var gender=$( "input:radio[name=genderCC]:checked" ).val();
									var age=$('#ageCCId').val();
									var weight=$('#weightCCId').val();
									var plasma=$('#pcCCId').val();
									if(age!="" && weight!="" && plasma!=""){
										var ccval=((140-parseInt(age))*parseFloat(weight))/(72*parseFloat(plasma));
										if(gender=="male"){
											$('#ccValue').val(round(ccval,2));
										}else{
											var fccval=parseFloat(ccval)*0.85;
											$('#ccValue').val(round(fccval,2));
										}
									}else{
										alert("Values Required");
									}
								});
								$('#calGfr').live('click', function (event) {
									var gender=$( "input:radio[name=genderGfr]:checked" ).val();
									var age=$('#ageGfrId').val();
									var weight=$('#weightGfrId').val();
									var serum=$('#scGfrId').val();
									if(age!="" && weight!="" && serum!=""){
										var ccval=175*Math.pow(parseFloat(serum),parseFloat(-1.154))*Math.pow(parseFloat(age),parseFloat(-0.203));
										if(gender=="male"){
											$('#gfrValue').val(round(ccval,2));
										}else{
											var fccval=parseFloat(ccval)*0.742;
											$('#gfrValue').val(round(fccval,2));
										}
									}else{ alert("Values Required");
									}
								});
								$('#calMbp').live('click', function (event) {
									var sbp=$('#sbpId').val();
									var dbp=$('#dbpId').val();
									if(sbp!="" && dbp!=""){
										var mbpValue=(parseInt(sbp) + 2*(parseInt(dbp))) / 3;
										mbpValue = round(mbpValue, 2);
										$('#mbpValue').val(mbpValue);
									}else{ alert("Values Required");
									}
								});
								$('#calRcva').live('click', function (event) {
									var gender=$( "input:radio[name=genderRcva]:checked" ).val();
									var Weight = $('#weightRcvaId').val();
									var Height = $('#heightRcvaId').val();
									var bSA = (Math.pow(parseFloat(Weight),0.425) * Math.pow(parseFloat(Height),0.725))*0.007184
									var rcVolume ='';
									if (isNaN(Weight) || isNaN(Height)==true) {
										alert("Please enter numbers");
									}else if ((Weight=='') || (Height=='')) {
										alert("Please enter values");
									}else{
										if(gender=='male'){
											rcVolume = parseFloat(bSA)*1050
										}else if(gender=='female'){
											rcVolume = parseFloat(bSA)*850
										}
										$('#rcvaValue').val(round(rcVolume,2));
									}
								});
								function round(number,X){
									X = (!X ? 2 : X);
									return Math.round(number*Math.pow(10,X))/Math.pow(10,X);
								}
								function CheckNum(obj) {
									if ( trimCheck(obj.value) && isNaN(obj.value) == false && obj.value >= 0) {
										return true;
									}
									else {
										if ( obj.value.length > 0 ) {
											alert("Only Numbers");
											obj.select();
											obj.focus();
											return false;
										}
									}
								}
								function trimCheck(inString) {
									if ( (inString != 'undefined') && (inString != undefined ) ) {
										var startPos;
										var ch;
										startPos = 0;
										strlength = inString.length;
										for(var i=0;i<=strlength;i++) {
											ch = inString.charAt(startPos);
											if((ch == " ") || (ch == "\b") || (ch == "\f") || (ch == "\n") || (ch == "\r") || (ch == "\n")) {
												startPos++;
											}
										}
										if(startPos == inString.length) return false;
										else return true;
									}
								}
								function clearIBW(obj){
									if(obj.value==""){
										$('#IBW').val('');
									}
								}
								function calWt(formObj) {
									var weight = formObj.wtInput.value;
									if ( weight > 0) {
										if (formObj.wtUnits.selectedIndex == 1) {
											formObj.wtInput.value = rounding( weight / 0.45359237,8);
										} else {
											if (weight > 219) {
												formObj.wtInput.value = rounding( weight * 0.45359237,8);
											} else {
												formObj.wtInput.value = rounding( weight * 0.45359237,8);
											}
										}
										formObj.wtInput.select()
										formObj.wtInput.focus()
									}
									return true;
								}
								function rounding(number,decimal) {
									multi = Math.pow(10,decimal);
									number = Math.round(number * multi) / multi;
									return number;
								}
								function callsetFeetAndInches(formObj){
									var height = formObj.htInput.value;
									if (height > 0) {
										if (formObj.htUnits.selectedIndex == 1) {
											setFeetAndInches(formObj, height ); 
										} else {		
											setFeetAndInches(formObj, height*0.39);
										}
										return true;
									}else{
										formObj.htInFt.selectedIndex=0;
										formObj.htInInch.selectedIndex=0;
										formObj.IBW.value='';
									}
								}
								function setFeetAndInches(formObj,inchies) {
									var feet = Math.min( Math.max( Math.floor( inchies / 12 ), 1), 7);
									formObj.htInFt.selectedIndex = feet - 1;
									inchies = rounding( inchies - feet*12,8);
									formObj.htInInch.selectedIndex = Math.min( Math.max( inchies,0), 11 );
									return true;
								}
								function calHt(formObj){
									var height = formObj.htInput.value;
									if (height > 0) {
										if (formObj.htUnits.selectedIndex == 1) {
											setFeetAndInches(formObj, height *0.39 ); 
											formObj.htInput.value = rounding( height*0.39 ,2) ; 
										} else {
											setFeetAndInches(formObj, height);
											formObj.htInput.value = rounding( height/0.39 ,2);
										}  
										formObj.htInput.select()
										formObj.htInput.focus()
									}
									return true;
								}
								function feetAndInches(formObj) {
									var inchies = 0;
									inchies = ((formObj.htInFt.selectedIndex+1) * 12) + formObj.htInInch.selectedIndex;
									if (formObj.htUnits.selectedIndex == 1) formObj.htInput.value = rounding( inchies ,2);
									if (formObj.htUnits.selectedIndex == 0) formObj.htInput.value = rounding( inchies/0.39 ,2);
									return true;
								}
								function calAge(formObj) {
									if (formObj.ageRng.selectedIndex == 0) {
										formObj.ageInput.value = 75;
									} else {
										if (formObj.ageRng.selectedIndex < 6) {
											formObj.ageInput.value = 65 - (formObj.ageRng.selectedIndex -1)*10;
										} else {
											if (formObj.ageRng.selectedIndex == 6 ) {
												formObj.ageInput.value = 19;
											} else {
												if (formObj.ageRng.selectedIndex < 23) {
													formObj.ageInput.value = 17 - (formObj.ageRng.selectedIndex-7);
												} else {
													if (formObj.ageRng.selectedIndex == 23) {
														formObj.ageInput.value = 1.5;
													} else {
														if (formObj.ageRng.selectedIndex == 24) {
															formObj.ageInput.value = 1;
														} else {
															if (formObj.ageRng.selectedIndex == 25) {
																formObj.ageInput.value = 30;
															} else {
																if (formObj.ageInput.value > 19) formObj.ageInput.value = "";
															}}}}}}}return true;}	
								function calculateIBW(formObj) {
									var Age = formObj.ageInput.value;
									var weight =  formObj.wtInput.value;
									var formula_ref_id = document.all.formula_ref_id.value;
									if (!checkWeight(weight)) return false;
									if (formObj.wtUnits.selectedIndex == 1) {
										kg = weight * 0.45359237;
									} else {
										kg = weight;
									}
									var height =  formObj.htInput.value;
									if ((isNaN(height)) || (height == null)  || (height == "") || (height < 0)) {
										feetAndInches(formObj);
										height =  formObj.htInput.value;
									}
									if (formObj.htUnits.selectedIndex == 1) {
										heightInches = height;
										heightMeters = height/(0.39 *  100);
									} else {
										heightInches = height * 0.39;
										heightMeters = height / 100;
									}
									setFeetAndInches(formObj,heightInches);
									if(formula_ref_id=="DE"){
										if ((isNaN(Age)) || (Age == null)  || (Age == "")) {
											Age = GetAge(formObj);
											if (formObj.ageRng.selectedIndex == 26) {
												alert("Age cannot be blank");	
												return false;
											}else if (formObj.ageRng.selectedIndex == 25) {
												alert("Age cannot be blank");
												return false;
											}
										} else {
											if ( Age < 1 ) {
											} else {
												if (Age > 120) {
												}
											}
											if (Age > 18) {
												formObj.ageRng.selectedIndex = 25;
											} else {
												formObj.ageRng.selectedIndex = 26;
											}}}
								 	var idKg="";
									var exwt="";
									if (formObj.gender.selectedIndex == 1)  {
										if(formula_ref_id=="DE"){
											idPivot = 45.5;
											idSlope = 2.3;
										}else if(formula_ref_id=="RO"){
											idPivot = 49.0;
											idSlope = 1.7;
										}else if(formula_ref_id=="MI"){
											idPivot = 53.1;
											idSlope = 1.36;
										}
									} else {
										if(formula_ref_id=="DE"){
											idPivot = 50;
											idSlope = 2.3;
										}else if(formula_ref_id=="RO"){
											idPivot = 52.0;
											idSlope = 1.9;
										}else if(formula_ref_id=="MI"){
											idPivot = 56.2;
											idSlope = 1.41;
										}
									}
									if((formula_ref_id=="DE")&&(Age<=18)){
										if(heightInches<60){
											idKg = 2.05*Math.pow(parseFloat(2.71828182845),(0.02*(heightInches/0.39)))
										}else{
											if(formObj.gender.selectedIndex == 0){
												idKg = 39+2.27 *(heightInches - 60);
											}else{
												idKg = 42.2 + 2.27 *(heightInches - 60) 
											}
										}
									}else{
										exwt = idSlope * (heightInches - 60);
										if(exwt>0){
											idKg = idPivot + exwt;
										}else{
											idKg = idPivot;
										}
									}
									if (formObj.wtUnits.selectedIndex == 1) {
										formObj.IBW.value = parseFloat(idKg * 2.2046226).toFixed(2) + " lbs";
									} else {
										formObj.IBW.value = parseFloat(idKg).toFixed(2) + " kg";
									}
									return null;
								}
								function checkWeight(val) {
									if ((isNaN(val)) || (val == null)  || (val == "") || (val < 0)) {
										alert("Only Numbers");
										return false;
									}
									return true;
								}
								function GetAge(form) {
									if (form.ageRng.selectedIndex == 0) {
										return 75;
									} else {
										if (form.ageRng.selectedIndex < 6) {
											return 65 - (form.ageRng.selectedIndex -1)*10;
										} else {
											if (form.ageRng.selectedIndex == 6 ) {
												return 19;
											} else {
												if (form.ageRng.selectedIndex < 23) {
													return 17 - (form.ageRng.selectedIndex-7);
												} else {
													if (form.ageRng.selectedIndex == 23) {
														return 1.5;
													} else {
														if (form.ageRng.selectedIndex == 24) {
															return 1;
														} else {
															if (form.ageRng.selectedIndex == 25) {
																return 30;
															} else {
																return 13;
															}}}}}}}}
								function hideCalculators(){
									document.getElementById('ibwId').style.display="none";
									document.getElementById('rcvaId').style.display="none";
									document.getElementById('mbpId').style.display="none";
									document.getElementById('gfrId').style.display="none";
									document.getElementById('ccId').style.display="none";
									document.getElementById('cppId').style.display="none";
									document.getElementById('ciId').style.display="none";
									document.getElementById('bsaId').style.display="none";
									document.getElementById('bmiId').style.display="none"; }
								function displayCal(val){
									hideCalculators();
									if(val=="bmi"){
										document.getElementById('bmiId').style.display="table-row";
									}else if(val=="bsa"){
										document.getElementById('bsaId').style.display="table-row";
									}else if(val=="ci"){
										document.getElementById('ciId').style.display="table-row";
									}else if(val=="cpp"){
										document.getElementById('cppId').style.display="table-row";
									}else if(val=="cc"){
										document.getElementById('ccId').style.display="table-row";
									}else if(val=="gfr"){
										document.getElementById('gfrId').style.display="table-row";
									}else if(val=="ibw"){
										document.getElementById('ibwId').style.display="table-row";
									}else if(val=="mbp"){
										document.getElementById('mbpId').style.display="table-row";
									}else if(val=="rcva"){
										document.getElementById('rcvaId').style.display="table-row";
									}
								}
								$('#saveEcog').live('click', function (event) {
									var patId=document.getElementById('patientId').value;
									var epdId=document.getElementById('episodeId').value;
									var ecogId=document.getElementById('ecogId').value;
									if(ecogId!=null && ecogId!=""){
										document.getElementById("saveEcog").disabled=true;
										var jqxhr = $.post("clinicalSearchAction.do?dispatch=saveEcogData&patientId="+patId+"&episodeId="+epdId+"&ecogId="+ecogId,$( "#clinicalForm" ).serialize(), {type: "data",success: function (data) {	}	})
											.done(function(responseText) { 
												jQuery.blockUI({ 
													theme:     true, 
													title:    'ECOG Performance Status', 
													message:  responseText, 
													timeout:   3000 
												});
												document.getElementById('ecogId').value='';
												ecogSearch();
												document.getElementById("saveEcog").disabled=false;
											})
									}else{
										jQuery.blockUI({ theme: true,title: 'ECOG Performance Status', message:'Please Select Performance Status Score ',timeout:   3000 });
									}
								});
								$('#clinicalCalculatorsId').live('click', function (event) {
									hideCalculators();
									ecogSearch();
								});
							</script>
							<form name="caliculatorSaveForm" id="caliculatorSaveForm"><div id="container"><div id="demo_jui"><table id="ecogTbl" class="display" width="100%"><thead><tr><th>Patient Id</th><th>Encounter Id</th><th>PERFORMANCE STATUS</th><th>Recorded By</th><th>Recorded Date</th></tr></thead><tbody> </tbody></table></div></div>
								<table border="0" align="center" width="100%">
									<tr><td ><fieldset class="step"><legend>Clinical Calculators</legend></fieldset></td></tr>
									<tr><td width="100%"><table width="100%"><tr><td align="right" width="50%" >Clinical Calculators</td>
													<td align="left" width="50%" ><select name="clincalCal" id="clincalCal" class="input_field_mdropdown validate[required]" onchange="displayCal(this.value)">
															<option  value="">Select</option><option  value="bmi">BMI Calculator</option><option  value="bsa">Body Surface Area</option>
															<option  value="ci">Cardiac Index</option><option  value="cpp">Cerebral Perfusion Pressure</option>
															<option  value="cc">Creatinine Clearance</option><option  value="gfr">Glomerular Filtration Rate</option><option  value="ibw">Ideal Body Weight</option>
															<option  value="mbp">Mean Blood Pressure</option><option  value="rcva">Red Cell Volume in Adults</option></select></td></tr></table></td></tr>
									<tr id="ibwId" style="display:none;"><td width="100%" >
											<table border=0 cellSpacing=0 cellPadding=0 width="100%" align=center height="25%">
												<tbody ><tr><td colspan="4"><fieldset class="step"  readOnly ><legend>IBW</legend></fieldset></td></tr>
													<tr><td  width="20%" align=right>Weight&nbsp;</td><td  width="25%" >
															<input onblur=CheckNum(this);clearIBW(this) style="TEXT-ALIGN: right" maxLength=10 size=10 name=wtInput> 
															<select onchange=calWt(this.form) name=wtUnits><option selected value=kg>Kilograms</option> <option  value=lbs>Pounds</option></select> </td>
														<td  colSpan=2><I>&nbsp;Can convert lbs to kg</I></td></tr>
													<tr><td  width="20%" align=right>Height&nbsp;</td><td  width="25%" >
															<input onblur=CheckNum(this);callsetFeetAndInches(this.form); style="TEXT-ALIGN: right"  maxLength=10 size=10 name=htInput> 
															<select onchange=calHt(this.form) name=htUnits> <option selected value=cm>Cm</option> <option  value=inches>Inch</option></select> </td>
														<td  width="15%" align=middle>Or&nbsp;</td>
														<td   align=left>
															<select onchange=feetAndInches(this.form) name=htInFt> 
																<option selected value=1>1'</option> <option value=2>2'</option> <option value=3>3'</option> 
																<option value=4>4'</option> <option value=5>5'</option> <option value=6>6'</option> <option value=7>7'</option>
															</select> 
															<select onchange=feetAndInches(this.form) name=htInInch> 
																<option selected value=0>0"</option> <option value=1>1"</option> <option value=2>2"</option> <option value=3>3"</option> 
																<option value=4>4"</option> <option value=5>5"</option> <option value=6>6"</option> <option value=7>7"</option> 
																<option value=8>8"</option> <option value=9>9"</option> <option value=10>10"</option> <option value=11>11"</option>
															</select></td>
													</tr>
													<tr><td  width="20%" align=right>Age&nbsp;</td>
														<td  width="15%">
															<input onblur=CheckNum(this);clearIBW(this) style="TEXT-ALIGN: right"  maxLength=10 size=10 name=ageInput>&nbsp;Years&nbsp; 
														<td  width="15%" align=middle>Or&nbsp;</td>
														<td   align=left>
															<select onchange=calAge(this.form) name=ageRng> 
																<option>70 + Years</option>0 <option>60 - 69 yrs</option>1<option>50 - 59 yrs</option>2 
																<option>40 - 49 yrs</option>3 <option>30 - 39 yrs</option>4 <option>20 - 29 yrs</option>5 
																<option>18 - 19 yrs</option>6 <option>17 yrs</option>7 <option>16 yrs</option>8 
																<option>15 yrs</option>9 <option>14 yrs</option>10 <option>13 yrs</option>11 
																<option>12 yrs</option>12 <option>11 yrs</option>13 <option>10 yrs</option>14 
																<option>9 yrs</option>15 <option>8 yrs</option>16 <option>7 yrs</option>17 
																<option>6 yrs</option>18 <option>5 yrs</option>19 <option>4 yrs</option>20 
																<option>3 yrs</option>21 <option>2 yrs</option>22 <option>1.5 yrs</option>23 <option>1 yrs</option>24 
																<option selected>Adult</option>25 
																<option>Child</option>26
															</select> 
														<td></td>
													</tr>	
													<tr><td  width="20%" align=right>Gender&nbsp;</td>
														<td  width="25%" >
															<select name=gender> 
																<option selected value=M>Male</option> <option value=F>Female</option>
															</select> 
														</td>
														<td colSpan=2>&nbsp;</td>
													</tr>
													<tr><td colSpan=4 align=middle><input class=BUTTON onclick=calculateIBW(this.form) value=Calculate type=button></td>
													</tr>
													<tr><td width="30%" align=right>IBW&nbsp;</td>
														<td align=left><INPUT  readOnly name=IBW id=IBW>
														<INPUT value=DE type=hidden name=formula_ref_id>
														</td>
													</tr>
												</tbody>
											</table></td>
									</tr>
									<tr id="rcvaId" style="display:none;">
										<td width="100%" >
											<table width="100%" >
												<tr><td colspan="2"><fieldset class="step"><legend>Red Cell Volume in Adults based on Body Surface Area</legend></fieldset></td>
												</tr>
												<tr><td align="right">Gender</td>
													<td><input type="radio" name="genderRcva" checked id="genderRcvaMale" value="male" />Male
														<input type="radio" name="genderRcva" id="genderRcvaFemale" value="female"/>Female
													</td></tr>
												<tr><td align="right">Weight</td>
													<td><input type="text" name="weightRcvaId" id="weightRcvaId" maxLength="6" oninput="validateInput(event)"/>Kgs</td>
												</tr>
												<tr><td align="right">Height</td>
													<td><input type="text" name="heightRcvaId" id="heightRcvaId"  maxLength="6" oninput="validateInput(event)"/>Cms</td>
												</tr>
												<tr><td colspan="2" align="center"><input type="button" name="calRcva" id="calRcva" value="calculate"/></td>
												</tr>
												<tr><td align="right">Red Cell Volume</td>
													<td><input type="text" name="rcvaValue" id="rcvaValue" readOnly  /></td>
												</tr></table></td>
									</tr>
									<tr id="mbpId" style="display:none;">
										<td width="100%" >
											<table width="100%" >
												<tr><td colspan="2"><fieldset class="step"><legend>Mean Blood Pressure</legend></fieldset></td>
												</tr><tr><td align="right">Systolic blood pressure</td>
													<td><input type="text" name="sbpId" id="sbpId" maxLength="6" oninput="validateInput(event)" class="input_field_medium validate[required,custom[amount]]"/>mm Hg</td>
												</tr>
												<tr><td align="right">Diastolic blood pressure</td>
													<td><input type="text" name="dbpId" id="dbpId"  maxLength="6" oninput="validateInput(event)" class="input_field_medium validate[required,custom[amount]]"/>mm Hg</td>
												</tr>
												<tr><td colspan="2" align="center"><input type="button" name="calMbp" id="calMbp" value="calculate"/></td>
												</tr>
												<tr><td align="right">Mean Blood Pressure</td>
													<td><input type="text" name="mbpValue" id="mbpValue" readOnly />mm Hg</td>
												</tr>
												<tr><td align="left" colspan="2">
														<h3>Reference Range:</h3>
														<p>Normal mean BP is 93.3 mm Hg</p>
													</td></tr></table></td>
									</tr>
									<tr id="gfrId" style="display:none;">
										<td width="100%" >
											<table width="100%" >
												<tr><td colspan="2"><fieldset class="step"><legend>Glomerular Filtration Rate</legend></fieldset></td>
												</tr>
												<tr><td align="right">Gender</td>
													<td><input type="radio" name="genderGfr" checked id="genderGfrMale" value="male" />Male
														<input type="radio" name="genderGfr" id="genderGfrFemale" value="female"/>Female
													</td>
												</tr>
												<tr><td align="right">Age</td><td><input type="text" maxLength="6" name="ageGfrId" id="ageGfrId" oninput="validateInput(event)"/>years</td></tr>
												<tr><td align="right">Weight</td><td><input type="text"  maxLength="6" name="weightGfrId" id="weightGfrId" oninput="validateInput(event)"/>Kgs</td></tr>
												<tr><td align="right">Serum Creatinine</td><td><input type="text"  maxLength="6" name="scGfrId" id="scGfrId" oninput="validateInput(event)"/>umol/L</td></tr>
												<tr><td colspan="2" align="center"><input type="button" name="calGfr" id="calGfr" value="calculate"/></td></tr>
												<tr><td align="right">Glomerular Filtration Rate</td>
													<td><input type="text" name="gfrValue" id="gfrValue" readOnly />ml/min</td>
												</tr>
												<tr><td align="left" colspan="2">
														<h3>Reference Range:</h3>
														<p><h4>Male:</h4>100-130ml/min</p>
														<p><h4>Female:</h4>85-105ml/min</p>
													</td></tr></table></td>
									</tr>
									<tr id="ccId" style="display:none;">
										<td width="100%" >
											<table width="100%" >
												<tr><td colspan="2"><fieldset class="step"><legend>Creatinine Clearance</legend></fieldset></td>
												</tr>
												<tr><td align="right">Gender</td>
													<td><input type="radio" name="genderCC" checked id="genderCCMale" value="male" />Male
														<input type="radio" name="genderCC" id="genderCCFemale" value="female"/>Female
													</td>
												</tr>
												<tr><td align="right">Age</td><td><input type="text" maxLength="6" name="ageCCId" id="ageCCId" oninput="validateInput(event)"/>years</td></tr>
												<tr><td align="right">Weight</td><td><input type="text" maxLength="6" name="weightCCId" id="weightCCId" oninput="validateInput(event)"/>Kgs</td></tr>
												<tr><td align="right">Plasma Creatinine</td>
													<td><input type="text" name="pcCCId" id="pcCCId" maxLength="6" oninput="validateInput(event)"/>mmol/L</td></tr>
												<tr><td colspan="2" align="center"><input type="button" name="calCC" id="calCC" value="calculate"/></td></tr>
												<tr><td align="right">Creatinine Clearance</td><td><input type="text" name="ccValue" id="ccValue" readOnly />ml/min</td></tr>
												<tr><td align="left" colspan="2">
														<h3>Reference Range:</h3><h4>Men:</h4><p>Average:120 ml/min</p><p>Range:97 - 137 ml/min</p>
														<h4>Women:</h4><p>Average:95 ml/min</p><p>Range:88 - 128 ml/min</p>
													</td></tr></table></td>
									</tr>
									<tr id="cppId" style="display:none;">
										<td width="100%" >
											<table width="100%" >
												<tr><td colspan="2"><fieldset class="step"><legend>Cerebral Perfusion Pressure</legend></fieldset></td>
												</tr>
												<tr><td align="right">Mean arterial pressure</td>
													<td><input type="text" name="mapId" id="mapId"  maxLength="6" oninput="validateInput(event)"/>Kgs</td>
												</tr>
												<tr><td align="right">Intracranial pressure</td>
													<td><input type="text" name="ipId" id="ipId" maxLength="6" oninput="validateInput(event)"/>Cms</td>
												</tr>
												<tr><td colspan="2" align="center"><input type="button" name="calCpp" id="calCpp" value="calculate"/></td>
												</tr>
												<tr><td align="right">Cerebral Perfusion Pressure</td><td><input type="text" name="cppValue" id="cppValue" readOnly /></td>
												</tr>
												<tr><td align="left" colspan="2">
														<h3>Reference Range:</h3>
														<p>Normal CPP:60-80</p>
													</td></tr></table></td>
									</tr>
									<tr id="ciId" style="display:none;">
										<td width="100%" >
											<table width="100%" >
												<tr><td colspan="2"><fieldset class="step"><legend>Cardiac Index</legend></fieldset></td>
												</tr>
												<tr><td align="right">Cardiac Output</td>
													<td><input type="text" name="cardOutId" maxLength="6" id="cardOutId" oninput="validateInput(event)"/>liters/min</td></tr>	
												<tr><td align="right">Weight</td>
													<td><input type="text" name="weightCiId" maxLength="6" id="weightCiId" oninput="validateInput(event)"/>Kgs</td>
												</tr>
												<tr><td align="right">Height</td>
													<td><input type="text" name="heightCiId" maxLength="6" id="heightCiId" oninput="validateInput(event)"/>Cms</td>
												</tr>
												<tr><td align="right">BSA</td>
													<td><input type="text" name="bsaCiId"  maxLength="6" id="bsaCiId" oninput="validateInput(event)"/>M"2</td>
												</tr>
												<tr><td colspan="2" align="center"><input type="button" name="calCi" id="calCi" value="Calculate"/></td>
												</tr>
												<tr><td align="right">Cardiac Index</td>
													<td><input type="text" name="ciValue" id="ciValue" readOnly />L/min/M2</td>
												</tr>
												<tr><td align="left" colspan="2">
														<h3>Cardiac Index</h3>
														<h4>Normal:</h4>
														<p>Normal 2.5 to 3.6 L/ min /M2</p>
													</td></tr></table></td>
									</tr>
									<tr id="bsaId" style="display:none;">
										<td width="100%" >
											<table width="100%" >
												<tr><td colspan="2"><fieldset class="step"><legend>Body Surface Area</legend></fieldset></td>
												</tr>
												<tr><td align="right">Weight</td>
													<td><input type="text" name="weightBsaId"  maxLength="6" id="weightBsaId" oninput="validateInput(event)" />Kgs</td>
												</tr>
												<tr><td align="right">Height</td>
													<td><input type="text" name="heightBsaId" maxLength="6" id="heightBsaId" oninput="validateInput(event)"/>Cms</td>
												</tr>
												<tr><td colspan="2" align="center"><input type="button" name="calBSA" id="calBSA" value="Calculate"/></td>
												</tr>
												<tr><td align="right">BSA Value</td>
													<td><input type="text" name="bsaValue" id="bsaValue" data-decimal="2" readOnly  /></td>
												</tr>
												<tr><td align="left" colspan="2">
														<h3>BSA</h3>
														<p>BSA (m? = 0.0235 x Height(cm)0.42246 x Weight(kg)0.51456</p>
														<p>(The Gehan and George4 formula)</p>
													</td></tr></table></td>
									</tr>
									<tr id="bmiId" style="display:none;">
										<td width="100%" >
											<table width="100%" >
												<tr><td colspan="2"><fieldset class="step"><legend>BMI Calculator</legend></fieldset></td>
												</tr>
												<tr><td align="right">Weight</td>
														<td> <input type="text" name="weightBmiId" id="weightBmiId" maxLength="6" oninput="validateInput(event)" />  Kgs</td>												<tr>
													<td align="right">Height</td>
													<td><input type="text" name="heightBmiId" id="heightBmiId" maxLength="6"  oninput="validateInput(event)" />Cms</td>
												</tr>
												<tr><td colspan="2" align="center"><input type="button" name="calBMI" id="calBMI" value="BMI Calculator"/></td>
												</tr>
												<tr><td align="right">BMI Value</td>
													<td><input type="text" name="bmiValue" id="bmiValue" readonly /></td>
												</tr>
												<tr><td align="left" colspan="2">
														<h3>Reference Range</h3>Normal 
														<p>Range for adult (aged 18 and above) is between 18.5 and 25</p>
														<p>If Your BMI is Less than 18.5, you are underweight</p>
														<p>If Your BMI is 18.5 to less than 25, your weight is desirable</p>
														<p>If Your BMI is 25 to less than 30, you are overweight</p>
														<p>If Your BMI is 30 or more, you are obese</p>
													</td></tr></table></td>
									</tr>
									<tr><td ><fieldset class="step"><legend>ECOG Performance Status</legend></fieldset></td>
									</tr>
									<tr><td width="100%">
											<table width="100%">
												<tr><td align="right" width="50%">PERFORMANCE STATUS SCORE</td>
													<td align="left" width="50%">
														<select name="ecogId" id="ecogId" class="input_field_mdropdown validate[required]" >
															<option  value="">Select</option>
												<% 			try {	    
																Hashtable ht		= 	util.getEcogList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0; 
																String desc			=	"";
																for(int i=0;i<listOfIds.size();i++) {
																	id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																	desc 			= 	ht.get(id).toString();%>
																	<option value="<%=id%>" > <%=desc%></option>
															<%	}
															} catch (Exception e) {
																e.printStackTrace();
															} 	%>
														</select>
													<input type="button" id="saveEcog" name="saveEcog" value="Save" ></td>
												</tr></table></td></tr></table></form>
						</div>
						<div id="charts">
							<script>
								function displayChart(val){
									var encounterStat 	=	document.getElementById('encounterStatus').value;
									$('#clincalCharts').val('');
										if(val=="ioChart"){
											var url='showIONursing.do?dispatch=fetch&patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&epdType='+document.getElementById('episodeType').value+'&encounterStat='+document.getElementById('encounterStatus').value;
											var targetWin = window.open(url, '_blank', 'width=1366,height=580,left=0,top=0');
										}else if(val=='vitalChart'){
											var url='vitalsSFS.jsp?purpose=clinicalRecord&vitaltype=normal&patientID='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&encounterStat='+document.getElementById('encounterStatus').value;
											var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1366,height=580,left=0,top=0');
										}
								}
							</script>
							<form id="chartForm" name="chartForm">
								<table border="0" align="center" width="100%">
									<tr><td ><fieldset class="step"><legend>CHARTS</legend></fieldset></td>
									</tr>
									<tr><td width="100%">
											<table width="100%">
												<tr><td align="right">Charts</td>
													<td><select name="clincalCharts" id="clincalCharts" class="input_field_mdropdown validate[required]" onchange="displayChart(this.value)">
															<option  value="">Select</option><option  value="ioChart">IO Chart</option><option  value="vitalChart">Vitals Chart</option>
														</select></td></tr></table></td></tr></table>	
							</form>
						</div>
						<div id="tentative" style="display:none;">
							<script>
								$('#tentativeSave').live('click', function (event) {
									var patId=document.getElementById('patientId').value;
									var epdId=document.getElementById('episodeId').value;
									var bedId= document.getElementById('bookBedId').value;
									var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveTentativeDischargeDateData&patientId="+patId+"&episodeId="+epdId+"&bedId="+bedId,$( "#tentativeForm" ).serialize(), {type: "data",success: function (data) {	}	})
															.done(function(responseText) { 
																jQuery.blockUI( { 
																	theme:     true, 
																	title:    'Tentative Discharge Date Saved', 
																	message:  responseText, 
																	timeout:   2000 
																});
															}) 
								});
							</script>
							<form id="tentativeForm" name="tentativeForm">
								<table border="0" align="center" width="100%">
									<tr><td ><fieldset class="step"><legend>TENTATIVE DISCHARGE DATE</legend></fieldset></td>
									</tr>
									<tr><td width="100%">
											<table width="100%">
												<tr><td width="37%"align="right">Tentative Discharge Date&nbsp;<input type="text" id="tentativeDateOfDischarge" name="tentativeDateOfDischarge" class="input_field_medium text-input datepicker" onkeydown="return false"/></td>
													<td width="20" align="right"><input type="button" id="tddclear" name="tddclear" value="Clear" onclick="resetdate()"/>
                                                    <td width="38%">Remarks&nbsp;<textarea id="tentativeRemarks" name="tentativeRemarks" rows="3" cols="50" style="vertical-align: middle;"></textarea></td>
													<td width="25%"><input type="button" id="tentativeSave" name="tentativeSave" value="Save"></td>
												</tr></table></td></tr></table>	
							</form>
						</div>
						  <script>
                        function resetdate(){document.getElementById("tentativeDateOfDischarge").value=""; }
                        </script>
						 <div id="dischargesummary">
							<script>
								$('#dischargesummarySave').live('click', function (event) {
									var patId=document.getElementById('patientId').value;
									var epdId=document.getElementById('episodeId').value;
									var bedId= document.getElementById('bookBedId').value;
									var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveDischargeSummaryData&patientId="+patId+"&episodeId="+epdId+"&bedId="+bedId,$( "#dischargesummaryForm" ).serialize(), {type: "data",success: function (data) {	}	})
															.done(function(responseText) { 
																jQuery.blockUI( { 
																	theme:     true, 
																	title:    'Discharge Summary Date Saved', 
																	message:  responseText, 
																	timeout:   2000 
																});
															}) 
								});
							</script>
						</div>
						<div id="attribute">
							<script>
								$('#attributeSave').live('click', function (event) {
									var patId=document.getElementById('patientId').value;
									var epdId=document.getElementById('episodeId').value;
									var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=savePatientAttributeData&patientId="+patId+"&episodeId="+epdId,$( "#attributeForm" ).serialize(), {type: "data",success: function (data) {	}	})
															.done(function(responseText) { 
																jQuery.blockUI( { 
																	theme:     true, 
																	title:    'Attributes Saved', 
																	message:  responseText, 
																	timeout:   2000 
																});
															}) 
								});
							</script>
							<Script>
							var targetWin = null;  
							$('#dischargesummaryId').live('click', function (event) { if (targetWin && !targetWin.closed) { targetWin.focus(); } else {var url = 'DischargeSummaryCli.do?dispatch=fetch&patientId=' + document.getElementById('patientId').value +  '&episodeId=' + document.getElementById('episodeId').value ; targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1300,height=650,left=0,top=0'); } });
							</script>
							<form id="attributeForm" name="attributeForm">
								<table border="0" align="center" width="100%">
									<tr><td ><fieldset class="step"><legend>ATTRIBUTES</legend></fieldset></td></tr>
									<tr><td width="100%">
											<table  cellspacing="20" width="100%">
											   <tr><td width="25%" align="left"><input type="checkbox" id="infective" name="infective"/>Infective risk (HIV, HbsAg, HCV)</td>
												</tr>
												<tr><td align="left"><input type="checkbox" id="foleysCatheter" name="foleysCatheter"/>Foley's Catheter</td>
													<td align="left"><input type="checkbox" id="bedSore" name="bedSore"/>Bed Sore</td>
												</tr>
												<tr><td align="left"><input type="checkbox" id="physicalRestraint" name="physicalRestraint"/>Physical Restraint</td>
													<td align="left"><input type="checkbox" id="chemicalRestraint" name="chemicalRestraint"/>Chemical Restraint</td>
												</tr>
												<tr><td align="left"><input type="checkbox" id="surgery" name="surgery"/>Surgery</td>
													<td align="left"><input type="checkbox" id="drain" name="drain"/>Drain</td>
													<td align="left"><input type="checkbox" id="evd" name="evd"/>EVD</td>
													<td align="left"><input type="checkbox" id="epiduralCatheter" name="epiduralCatheter"/>Epidural Catheter</td>
													<td align="left"><input type="checkbox" id="lumbarDrain" name="lumbarDrain"/>Lumbar Drain</td>
													<td align="left"><input type="checkbox" id="others" name="others"/>Others</td>
												</tr>
												<tr> <td align="left"><input type="checkbox" id="icuStay" name="icuStay"/>ICU Stay</td>
													<td align="left"><input type="checkbox" id="isolation" name="isolation"/>Isolation</td>
													<td align="left"><input type="checkbox" id="endotrachealTube" name="endotrachealTube"/>Endotracheal Tube</td>
													<td align="left"><input type="checkbox" id="ventilator" name="ventilator"/>Ventilator</td>
													<td align="left"><input type="checkbox" id="tracheostomy" name="tracheostomy"/>Tracheostomy</td>
													<td align="left"><input type="checkbox" id="centralLine" name="centralLine"/>Central Line</td>
													<td align="left"><input type="checkbox" id="bloodTransfusion" name="bloodTransfusion"/>Blood Transfusion</td>
													<td align="left"><input type="checkbox" id="dialysis" name="dialysis"/>Dialysis</td>
												</tr>
												<tr><td align="right" colspan="8"><input type="button" id="attributeSave" name="attributeSave" value="Save"></td>
												</tr>
											</table></td></tr></table></form>
						</div>
						<script>
							$(function() {
								$('#marFromDate').datepicker({ 
									maxDate: new Date,
									dateFormat: 'dd/mm/yy',
								});
								$('#marToDate').datepicker({ 
									maxDate: new Date,
									dateFormat: 'dd/mm/yy',
								});
							});			
							$('#medAdminChartId').live('click', function (event) {
								getMedicatioAdmissionRecords();	
								document.getElementById('tab1').click();							
							});
							function getMedicatioAdmissionRecords(){
								$.ajax({
									type: "GET",
									url: "clinicalRecordAjaxAction.do?dispatch=searchPatMAR&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
									dataType:"json",
									success: function(data){
										$('#tblMedAdmRec').empty()
										$("#medAdmRectablelength").val("");
										if(data.Messages.length){
											document.getElementById('marSave').style.display='block'
											$.each(data.Messages, function(i,data){
												addRowToMedAdmRecTable(data);
											});
										}
									}
								});
							}							
							function kk(str){
								var k = '#'+str;
								$(k).timepicker();
							}
							function checkTime(time,id, len, it, dosageQty, frequency){
								if(document.getElementById(id).checked){var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=checkTimeWithCurrentTime&time="+time,$( "#marSaveForm" ).serialize(), {type: "data",success: function (data) {	}	})
														.done(function(responseText) {if(responseText!=null && responseText!=''){document.getElementById('mtext'+id.substring(6)).value=responseText;document.getElementById('mtext'+id.substring(6)).readOnly=true;}})
								}else{document.getElementById('mtext'+id.substring(6)).value='';document.getElementById('mtext'+id.substring(6)).readOnly=false;}
								var c = 0;
								for (var j = 0; j < len; j++){if(document.getElementById('mcheck'+it+j).checked){c = c + 1;}if(document.getElementById('mtext'+it+j).value != null && document.getElementById('mtext'+it+j).value != "" && document.getElementById('mtext'+it+j).disabled==true){c = c + 1;}}
								var noOfDays = frequency.substring(0, 1);
								var calculatedMedIssueQuantity = dosageQty * c * noOfDays;
								document.getElementById('medIssueQuantity'+it).value = parseInt(calculatedMedIssueQuantity);
							}
							function enableTimeForRemarks(statusId,statusValue,it, len){
								if(statusValue!=''){
									if(statusValue=='stop' || statusValue=='withhold' || statusValue=='Continue'){
										document.getElementById('medRemarkTiming'+it).disabled=false;
										$('#medRemarkTiming'+it).addClass('validate[required]');
									}else{
										document.getElementById('medRemarkTiming'+it).disabled=true;
										$('#medRemarkTiming'+it).removeClass('validate[required]');
										$('#medVerifiedBy'+it).removeClass('validate[required]');
									}
									$('#medRemarks'+it).addClass('validate[required]');
									for (var j = 0; j < len; j++){document.getElementById('mcheck'+it+j).disabled = true;document.getElementById('mtext'+it+j).value='';}
								}else{
									for (var j = 0; j < len; j++){document.getElementById('mcheck'+it+j).disabled = false;}
									document.getElementById('medRemarkTiming'+it).disabled=true;
									$('#medRemarkTiming'+it).removeClass('validate[required]');$('#medRemarks'+it).removeClass('validate[required]');$('#medVerifiedBy'+it).removeClass('validate[required]');
								}$("#marSaveForm").validationEngine();
							}
							function dynamicTime(num){$('#medRemarkTiming'+num).timepicker({});}							
							$('#marSave').live('click', function (event) {var flag = $("#marSaveForm").validationEngine('validate');if(flag){
									var patId=document.getElementById('patientId').value;var epdId=document.getElementById('episodeId').value;var epdType=document.getElementById('episodeType').value;	
									var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveMARData&patientId="+patId+"&episodeId="+epdId+"&epdType="+epdType,$( "#marSaveForm" ).serialize(), {type: "data",success: function (data) {	}	})
														.done(function(responseText) {jQuery.blockUI({ theme:     true, title:    'MAR Save', message:  'Record(s) saved successfully', timeout:   2000 });getMedicatioAdmissionRecords();})}
							});						
							var patMARTable;
							function patMARSearch(){
								var patId=document.getElementById('patientId').value;
								var fromDate=document.getElementById('marFromDate').value;
								var toDate=document.getElementById('marToDate').value;
								var patMARTable1 = $("#patMARDetails").dataTable();
								patMARTable1.fnDestroy();
								patMARTable	=	$("#patMARDetails").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatMAR&patientId="+patId+"&fromDate="+fromDate+"&toDate="+toDate,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aoColumns": [	{  "sName": "date" ,"bSortable": false},
													{ "sName": "drug_name" ,"bSortable": false},
													{ "sName": "dilution" ,"bSortable": false},
													{ "sName": "aslot","bSortable": false },
													{ "sName": "iSolt" ,"bSortable": false},
													{ "sName": "comments","bSortable": false },
													{ "sName": "Action","bSortable": false},
													{ "sName": "Time" ,"bSortable": false},
													{ "sName": "gene_by","bSortable": false},
													{ "sName": "gene_date" ,"bSortable": false}
												 ]	
								});
							}							
							$('#tab2').live('click', function (event) {
								patMARSearch();
							});							
							$('#searchMarByDate').live('click', function (event) {
								patMARSearch();
							});
						</script>
						<div id="medAdminChart" style="display:none;">
							<div class="webfx-main-body">
								<div class="tab-pane" id="article-tab">
									<script type="text/javascript">
										tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
									</script>
									<div class="tab-page" id="create-page" >
										<h2 id="tab1" class="tab">Create MAR</h2>
										<form id="marSaveForm" name="marSaveForm">
											<table width="100%" border="0">
												<tr><td ><fieldset class="step"><legend>MAR</legend></fieldset></td>
												</tr>
												<tr><td colspan="4">
														<table width="50%">
															<tr class="tblFooters">
																<td class="tblFooters" align="left"></td>&nbsp;&nbsp;
																<td align="right"class="highRisk" width="50px">&nbsp;&nbsp;</td>
																<td align="left">High Risk Drugs</td>
																<td  class="narcoticCss" width="50px">&nbsp;</td>
																<td align="left">Narcotic Drug</td>
																<td  class="withHoldCss" width="50px">&nbsp;</td>
																<td align="left">With Hold</td>
																<td  class="stop" width="50px">&nbsp;</td>
																<td align="left">Stop</td>
															</tr></table></td>
												</tr>
												<tr><td><table class="odd" id="tblMedAdmRec" border="1" width="100%">
														</table>
														<input type="hidden" name="medAdmRectablelength" id="medAdmRectablelength" /> 
													</td>
												</tr>
												<tr><td align="right"> 
														<input type="button" name="marSave" id="marSave" class="addPointerEvents" value="Save" style="display:none;"/>  
													</td>
												</tr>
											</table>
										</form>
									</div>
									<div class="tab-page" id="search-page" >
										<h2 id="tab2" class="tab">Search MAR</h2>
										<div id="container">
											<div id="demo_jui">
												<table>
													<tr><td>From Date</td>
														<td><input type="text" id="marFromDate" name="marFromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
														<td>To Date</td>
														<td><input type="text" id="marToDate" name="marToDate" class="input_field_medium validate[custom[custdate],future[#marFromDate],past[now]] text-input datepicker"/></td>
														<td><input type="button" id="searchMarByDate" name="searchMarByDate" value="Search"/></td>
													</tr>
												</table>
												<table id="patMARDetails" class="display" width="100%">
													<thead>
														<tr><th>Date</th><th>Drug Name</th><th>Dilution</th><th>Prescribed Time</th><th>Administered Time</th>
															<th>Comments</th><th>Action</th><th>Time</th><th>Recorded By</th><th>Recorded Date</th>
														</tr>
													</thead>
													<tbody> </tbody>
												</table></div></div></div></div></div>
						</div>
						<script>
							$('#orderSave').live('click', async function (event) {
								var flag=$("#orderForm").validationEngine('validate');
								if(flag){
									await prescriptionLinkLab();
									document.getElementById('orderSave').disabled	=	true;
									var patId=document.getElementById('patientId').value;
									var epdId=document.getElementById('episodeId').value;
									var epdType=document.getElementById('episodeType').value;
									var tatId=document.getElementById('tatId').value;
									var bloodGrpId=document.getElementById('bloodGroupType').value;
									var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveOrdersData&patientId="+patId+"&episodeId="+epdId+"&epdType="+epdType+"&tatId="+tatId+"&bloodGrpId="+bloodGrpId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
														.done(function(responseText) { let string = responseText; 
														let match = string.match(/^(\d+)(.*)$/); let numberPart;let textPart;
															if (match) {  numberPart = match[1]; textPart = match[2];}if(textPart==undefined){textPart="Saved Successfully";}
															$('#serviceTbl').empty();
															$('#tblDrugs').empty();
															$('#tblDrugs1').empty();
															$('#bloodBankServiceTbl').empty();
															$('#indicationTbl').empty();
															$("#serviceTblLength").val("");
															$("#drugstablelength").val("");
															$("#drugstablelength1").val("");
															$("#bloodBankServiceTblLength").val("");
															$('#orderForm')[0].reset();
															getCurrentMedication();
															jQuery.blockUI( { 
																theme:     true, 
																title:    'Order Save', 
																message:  textPart, 
																timeout:   2000 
															});
															var b=responseText.substring(18);
															if(b=="."){
															}else{
															printFile(patId, numberPart);
															}
															document.getElementById("dietOrderGrid").style.display='none';
															document.getElementById("dietName").value="";
															document.getElementById("dietName").readOnly=false;
															document.getElementById('orderSave').disabled	=	false;
															resetDoctor();
															getPreviousDayOrders();
															$("#dietType1 option" ).prop('selected', false);
															$("#dietType2 option" ).prop('selected', false);
															$("#dietType3 option" ).prop('selected', false);
															$("#dietType4 option" ).prop('selected', false);
															$("#dietType5 option" ).prop('selected', false); //	dietSearchUpdateFun();
															}) 
								}
							});
							var wind="";
							function printFile(patId,numberPart) 			
							{  if(numberPart!=undefined && numberPart!=0 && numberPart!="0"){var epdTpe=document.getElementById('episodeType').value;
								if(epdTpe=='ipd'|| epdTpe=='dac' || epdTpe=='emg' || epdTpe=='opd' || epdTpe=='tc'){
									wind = window.open("Prints/"+numberPart+"Pharmacy"+patId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
									wind.window.focus();
							}}
							}
							$('#radioSave').live('click', function (event) {
								var flag=$("#radioTheraphyForm").validationEngine('validate');
								if(flag){
									document.getElementById('radioSave').disabled	=	true;
									var patId=document.getElementById('patientId').value;
									var epdId=document.getElementById('episodeId').value;
									var epdType=document.getElementById('episodeType').value;
									var tatId=document.getElementById('tatId').value;	
									var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveRadiotheraphyData&patientId="+patId+"&episodeId="+epdId+"&epdType="+epdType+"&tatId="+tatId,$( "#radioTheraphyForm" ).serialize(), {type: "data",success: function (data) {	}	})
														.done(function(responseText) { 
														var resSplitRad = responseText.split("@"); 
															$('#radioTheraphyserviceTbl').empty();
															$("#radioTheraphyserviceTblLength").val("");
															$('#radioTheraphyForm')[0].reset();
															jQuery.blockUI( { 
																theme:     true, 
																title:    'Radiotherpahy Save', 
																message:  resSplitRad[0], 
																timeout:   2000 
															});
															document.getElementById('radioSave').disabled	=	false;
															getRadioPreviousDayOrders();
															if(resSplitRad[1]!=""){
																printPatient();
															}
														}) 
								}
							});
							function resetDoctor(){
								document.getElementById('orderById').value=document.getElementById('consDoctorId').value;
								document.getElementById('orderByName').value=document.getElementById('consDoctorName').value;
								document.getElementById("orderByName").readOnly			=	true;
							}
							$('#orderId').live('click', function (event) {
								var epdType=document.getElementById('episodeType').value;
								if(epdType!='opd'){
								}
								getPreviousDayOrders();
							});
							function getPreviousDayOrders(){
								var patId=document.getElementById('patientId').value;
								var epdId=document.getElementById('episodeId').value;
								var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPreiousDayOrder&patientId="+patId+"&episodeId="+epdId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
														.done(function(responseText) { 
															document.getElementById('previousOrders').value=responseText;
														}) 
							}
							function getPatPaymentInfo(){
								var patId=document.getElementById('patientId').value;
								var epdId=document.getElementById('episodeId').value;
								var epdType=document.getElementById('episodeType').value;
								if(epdType!='opd' && epdType!='hlck' && epdType!='proc' && epdType!='diag' && epdType!='rtd'){
								var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPatPaymentInfo&patientId="+patId+"&episodeId="+epdId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
											.done(function(responseText) {
						                        var rtext = responseText;
												var res = rtext.split("@");
												$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
												document.getElementById("marque").textContent = "Patient Total Amount:"+res[0]+" , Patient Due Amount:"+res[1]+" and Patient Paid Amount:"+res[2];
											    $('#remarksId').html("<marquee width='100%' id='marqueRemarks'></marquee>");
												document.getElementById("marqueRemarks").textContent = "Patient Remarks : "+res[3];
											}) 
								} 
								else if(epdType=='rtd'){
									var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPatPaymentInfo&patientId="+patId+"&episodeId="+epdId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
											.done(function(responseText) {
						                        var rtext = responseText;
												var res = rtext.split("@");
												$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
												document.getElementById("marque").textContent = "Patient Total Amount:"+res[0]+" , Patient Due Amount:"+res[1]+" and Patient Paid Amount:"+res[2];
											    $('#remarksId').html("<marquee width='100%' id='marqueRemarks'></marquee>");
												document.getElementById("marqueRemarks").textContent = "Patient Remarks : "+res[3];
											})
								}
							}
							$('#radiotheraphyId').live('click', function (event) {
								var epdType=document.getElementById('episodeType').value;
								if(epdType!='rtd'){
									document.getElementById('ipdHead').style.display='table-row';
									document.getElementById('ipdDiet').style.display='table-row';
								}
								getRadioPreviousDayOrders();
								getPatPaymentInfo();
							});
							function getRadioPreviousDayOrders(){
								var patId=document.getElementById('patientId').value;
								var epdId=document.getElementById('episodeId').value;
								var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPreiousDayOrder&patientId="+patId+"&episodeId="+epdId,$( "#radioTheraphyForm" ).serialize(), {type: "data",success: function (data) {	}	})
														.done(function(responseText) { 
															document.getElementById('previousOrdersr').value=responseText;
														}) 
							}
							function displayOrderTabe(){
								$('#patServicesDetails').parents('div.dataTables_wrapper').first().hide();
								$('#patOpdDrugsDetails').parents('div.dataTables_wrapper').first().hide();
								$('#patIpdDrugsDetails').parents('div.dataTables_wrapper').first().hide();
								$('#patDietDetails').parents('div.dataTables_wrapper').first().hide();
								$('#patPhysicianAdviceTbl').parents('div.dataTables_wrapper').first().hide();
								$('#patBloodBankServicesTbl').parents('div.dataTables_wrapper').first().hide();
								document.getElementById('patServicesDetails').style.display='none';
								document.getElementById('patOpdDrugsDetails').style.display='none';
								document.getElementById('patIpdDrugsDetails').style.display='none';
								document.getElementById('patDietDetails').style.display='none';
								document.getElementById('patPhysicianAdviceTbl').style.display='none';
								document.getElementById('patBloodBankServicesTbl').style.display='none';
							}
							$(function() {
								displayOrderTabe();
								$('#searchOrder').change(function() {
									displayOrderTabe();
									var hisVal=$('#searchOrder').val();
									if(hisVal=="serviceOrder"){
										document.getElementById('patServicesDetails').style.display='table';
										patServicesSearch();
									}else if(hisVal=="drugOrder"){
										var epdTpe=document.getElementById('episodeType').value;
										if(epdTpe=='opd' || epdTpe=='tc'){
											document.getElementById('patOpdDrugsDetails').style.display='table'; //document.getElementById('patIpdDrugsDetails').style.display='table';
											patOPDDrugsSearch(); //patIPDDrugsSearch();
										}else if(epdTpe=='ipd' || epdTpe=='emg' || epdTpe=='dac' ){
											document.getElementById('patIpdDrugsDetails').style.display='table';
											document.getElementById('patOpdDrugsDetails').style.display='table';
											patIPDDrugsSearch();
											patOPDDrugsSearch();
										}
									}else if(hisVal=="dietOrder"){
										document.getElementById('patDietDetails').style.display='table';
										patDietSearch();
									} else if(hisVal=="physicianAdvice"){
										document.getElementById('patPhysicianAdviceTbl').style.display='table';
										patPhysicianAdvice();
									}
									else if(hisVal=="bloodBank"){
										document.getElementById('patBloodBankServicesTbl').style.display='table';
										patBloodBankServicesSearch();
									}
								});	
							});
							var patServicesTable;
							function patServicesSearch(){
								var patId=document.getElementById('patientId').value;
								var epdId=document.getElementById('episodeId').value;
								var patServicesTable1 = $("#patServicesDetails").dataTable();
								patServicesTable1.fnDestroy();
								patServicesTable	=	$("#patServicesDetails").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatServicesfromOPtoIPtransfer&patientId="+patId+"&episodeId="+epdId,
									"bProcessing": true,
									"oTableTools" : {"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf","aButtons": ["xls",{"sExtends": "pdf","sPdfOrientation": "landscape","sPdfMessage": "Sales Material List"},]},
									"sDom" : 'W T<"clear">lfrtip',
									"bJQueryUI" : true,
									"sPaginationType": "full_numbers",
									"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
									"iDisplayLength": 5,
									aoColumnDefs  : [
									{"bUseRendered": false,"fnRender" : function ( oObj ) {return '<input type="checkbox" value='+ oObj.aData +'> ';
										},sClass: 'center',"aTargets": [ 0 ],bVisible:false
									},{ "aTargets": [14],"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){if(oData[15]==1){}else {
									$(nTd).empty().prepend($('<button style="margin:0;height:25px;font-size:8pt;" class="displayBtn">Cancel</button>').button().on('click', function() {
									$('<div id="opdDrugDynamicDiv"></div>').appendTo('body').html('<h6>Do you want to Cancel?</h6>').dialog({modal: true, title: 'Message', zIndex: 10000, resizable: false, buttons: {Close: function() { $(this).dialog("close"); }, Cancel: function() { $.post("clinicalSearchAction.do?dispatch=deleteService", {type: "data", orderId: oData[2], service: oData[10]}).done(function(responseText) { $.blockUI({theme: true, title: 'IP Admission', message: responseText, timeout: 2000}); patServicesTable.fnDraw(); }); $(this).dialog("close"); }}}); return false; }));
								}},
														"bSortable": false	}
									],"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patServicesTable.fnGetNodes()).attr('checked',this.checked);});}
								});
								patServicesTable.fnSetColumnVis( 9, false,false );
								patServicesTable.fnSetColumnVis( 8, false,false );
								patServicesTable.fnSetColumnVis( 10, false,false );
								patServicesTable.fnSetColumnVis( 0, false,false );
							}
							var patIpdDrugsTable;
							function patIPDDrugsSearch(){
								var patId=document.getElementById('patientId').value;
								var patIpdDrugsTable1 = $("#patIpdDrugsDetails").dataTable();
								patIpdDrugsTable1.fnDestroy();
								patIpdDrugsTable	=	$("#patIpdDrugsDetails").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatIpdDrugs&patientId="+patId,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"oTableTools" : {
													"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
													"aButtons": [
															"xls",
															{
																"sExtends": "pdf",
																"sPdfOrientation": "landscape",
																"sPdfMessage": "Sales Material List"
															},
														]
												},
									"sDom" : 'W T<"clear">lfrtip',
									"bJQueryUI" : true,
									"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
									"iDisplayLength": 5,
									"aoColumnDefs"  : [
									{"bUseRendered": false,"fnRender" : function ( oObj ) {return '<input type="checkbox" value='+ oObj.aData +'> ';
										},sClass: 'center', "aTargets": [ 0 ],bVisible:false
									},{
														"aTargets": [13],
														"fnCreatedCell": function(nTd, sData, oData, iRow, iCol) { if (oData[14] != 1 && oData[15] != "true") { $(nTd).empty().prepend($('<button style="margin:0;height:25px;font-size:8pt;">Remove</button>').button().on('click', () => { var patId = document.getElementById('patientId').value; $('<div id="opdDrugDynamicDiv"></div>').appendTo('body').html('<h6>Do you want to Remove?</h6>').dialog({ modal: true, title: 'Message', zIndex: 10000, resizable: false, buttons: { Close: function() { $(this).dialog("close"); }, Remove: function() { $.post("clinicalSearchAction.do?dispatch=deleteDrugsIPAdmission", { type: "data", orderId: oData[2], service: oData[12], episodeId: oData[1], patId: patId }).done(responseText => { $.blockUI({ theme: true, title: "IP Admission", message: responseText, timeout: 2000 }); patIpdDrugsTable.fnDraw(); }); $(this).dialog("close"); } } }); })); } },

														"bSortable": false},],
									"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patIpdDrugsTable.fnGetNodes()).attr('checked',this.checked);});}
								});
								patIpdDrugsTable.fnSetColumnVis( 4, false,false );
								patIpdDrugsTable.fnSetColumnVis( 8, false,false );
								patIpdDrugsTable.fnSetColumnVis( 12, false,false );
							}
							var patPhysicianAdviceTable;
							function patPhysicianAdvice(){
								var patId=document.getElementById('patientId').value;
								var patPhysicianAdviceTable1 = $("#patPhysicianAdviceTbl").dataTable();
								patPhysicianAdviceTable1.fnDestroy();
								patPhysicianAdviceTable	=	$("#patPhysicianAdviceTbl").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatPhysicianAdv&patientId="+patId,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"oTableTools" : {
													"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
													"aButtons": [
															"xls",
															{
																"sExtends": "pdf",
																"sPdfOrientation": "landscape",
																"sPdfMessage": "Sales Material List"
															},
														]
												},
									"sDom" : 'W T<"clear">lfrtip',
									"bJQueryUI" : true,
									"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
									"iDisplayLength": 5,
									aoColumnDefs  : [
									{
										"bUseRendered": false,
										"fnRender" : function ( oObj ) {
											return '<input type="checkbox" value='+ oObj.aData +'> ';
										},
										sClass: 'center', 
										"aTargets": [ 0 ],
										bVisible:false
										
									}],
									"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patPhysicianAdviceTable.fnGetNodes()).attr('checked',this.checked);});}
									
								});
							}
							var patDietTable;
							function patDietSearch(){
								var patId=document.getElementById('patientId').value;
								var patDietTable1 = $("#patDietDetails").dataTable();
								patDietTable1.fnDestroy();
								patDietTable	=	$("#patDietDetails").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatDiet&patientId="+patId,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"oTableTools" : {
													"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
													"aButtons": [
															"xls",
															{
																"sExtends": "pdf",
																"sPdfOrientation": "landscape",
																"sPdfMessage": "Sales Material List"
															},
														]
												},
									"sDom" : 'W T<"clear">lfrtip',
									"bJQueryUI" : true,
									"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
									"iDisplayLength": 5,
									aoColumnDefs  : [
									{
										"bUseRendered": false,
										"fnRender" : function ( oObj ) {
											return '<input type="checkbox" value='+ oObj.aData +'> ';
										},
										sClass: 'center', 
										"aTargets": [ 0 ],
										bVisible:false
										
									}],
									"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patDietTable.fnGetNodes()).attr('checked',this.checked);});}
								});
							}
							var patBloodBankServicesTable;
							function patBloodBankServicesSearch(){
								var patId=document.getElementById('patientId').value;
								var patBloodBankServicesTable1 = $("#patBloodBankServicesTbl").dataTable();
								patBloodBankServicesTable1.fnDestroy();
								patBloodBankServicesTable	=	$("#patBloodBankServicesTbl").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatServicesForBloodBank&patientId="+patId,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"oTableTools" : {
													"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
													"aButtons": [
															"xls",
															{
																"sExtends": "pdf",
																"sPdfOrientation": "landscape",
																"sPdfMessage": "Sales Material List"
															},
														]
												},
									"sDom" : 'W T<"clear">lfrtip',
									"bJQueryUI" : true,
									"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
									"iDisplayLength": 5,
									aoColumnDefs  : [
									{
										"bUseRendered": false,
										"fnRender" : function ( oObj ) {
											return '<input type="checkbox" value='+ oObj.aData +'> ';
										},
										sClass: 'center', 
										"aTargets": [ 0 ],
										bVisible:false
										
									}],
									"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patBloodBankServicesTable.fnGetNodes()).attr('checked',this.checked);});}
								});
								patBloodBankServicesTable.fnSetColumnVis( 0, false,false );
							}
							function openGridForServices(id){
								var url='orderGridSFS.jsp?serviceCat='+id+'&patientID='+$('#patientId').val()+'&episodeID='+$('#episodeId').val();
								var targetWin = window.open(url,'123','overflow:auto;scrollbars=yes;dialogWidth:500; dialogHeight:500;');
							}
							function changeIcon(){
								if(document.getElementById('imgVal').value=="1"){
									document.getElementById('toggleMenu').src="images/rewind.png";
									document.getElementById('imgVal').value="0";
								}	
								else{
									document.getElementById('toggleMenu').src="images/fastforward.png";
									document.getElementById('imgVal').value="1";
								}	
							}
							function changeAutoCompleteSourceForChemoDrug(val) {
								if(val) {
									$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchDrugsForChemo" );
								} else {
									$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchDrugs" );
								}
							}
						</script>
						<div id="order">
							<div class="webfx-main-body">
								<div class="tab-pane" id="article-tab1">
									<script type="text/javascript">
										tabPane = new WebFXTabPane( document.getElementById( "article-tab1" ), true );
									</script>
									<div class="tab-page" id="create-page1" >
										<h2 id="tab11" class="tab">Create Order</h2>
										<form id="orderForm" name="orderForm" method="POST">
											<table width="100%" border="0">
												<tr><td width="10px"><a id="simple-menu" href="#sidr" ><img id ="toggleMenu" src="images/fastforward.png" onclick="changeIcon()"/></a>
													<input type="hidden" id="imgVal" value="1"></td>
													<td><div id="sidr">
															<ul><li class="labMainClass">Laboratory
																	<ul><li><a id ="Biochemistry" class="labClass" onclick ="openGridForServices(this.id)" href="#">Biochemistry</a></li>
																		<li><a id="Hematology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Hematology & Hemostasis</a></li>
																		<li><a id="Immunology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Immunology</a></li>
																		<li><a id="Microbiology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Microbiology</a></li>
																		<li><a id="Infectious" class="labClass" onclick ="openGridForServices(this.id)" href="#">Infectious Molecular Biology</a></li>
																		<li><a id="Pathology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Pathology</a></li>
																		<li><a id="Histopathology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Histopathology</a></li>
																		<li><a id="Toxicology" class="labClass" onclick ="openGridForServices(this.id)" href="#">Toxicology</a></li>
																		<li><a id="Panel" class="labClass" onclick ="openGridForServices(this.id)" href="#">Panel</a></li>
																		<li><a id="Urine" class="labClass" onclick ="openGridForServices(this.id)" href="#">Urine</a></li>
																		<li><a id="Stool" class="labClass" onclick ="openGridForServices(this.id)" href="#">Stool</a></li>
																	</ul>
																</li>
																<li class="radMainClass">Radiology
																	<ul><li><a id="XRay" class="radClass" onclick ="openGridForServices(this.id)" href="#">XRay</a></li>
																		<li><a id="Sonogram" class="radClass" onclick ="openGridForServices(this.id)" href="#">Ultrasonography</a></li>
																		<li><a id="CT" class="radClass" onclick ="openGridForServices(this.id)" href="#">CT Scan</a></li>
																		<li><a id="MRI" class="radClass" onclick ="openGridForServices(this.id)" href="#">MRI</a></li>
																		<li><a id="Nuclear" class="radClass" onclick ="openGridForServices(this.id)" href="#">Nuclear Medicine</a></li>
																		<li><a id="PET" class="radClass" onclick ="openGridForServices(this.id)" href="#">PET CT</a></li>
																		<li><a id="MammoGraphy" class="radClass" onclick ="openGridForServices(this.id)" href="#">Mammography</a></li>
																		<li><a id="BMD" class="radClass" onclick ="openGridForServices(this.id)" href="#">BMD</a></li>
																		<li><a id="Other" class="radClass" onclick ="openGridForServices(this.id)" href="#">Other Radiology</a></li>
																	</ul>
																</li>
																<li><a id="cardVasc" class="cardVascMainClass" onclick="openGridForServices(this.id)" href="#">Cardio Vascular</a></li>
																<li><a id="Pulmonary" class="cardVascMainClass" onclick="openGridForServices(this.id)" href="#">Pulmonary</a></li>
																<li><a id="NeuroDiag" class="cardVascMainClass" onclick="openGridForServices(this.id)" href="#">Neuro Diagnostics</a></li>
																<li class="rehabMainClass">Rehabilitation
																	<ul><li><a id="Ortho" class="rehabClass" onclick ="openGridForServices(this.id)" href="#">Ortho</a></li>
																		<li><a id="Neuro" class="rehabClass" onclick ="openGridForServices(this.id)" href="#">Neuro</a></li>
																		<li><a id="Cardiac" class="rehabClass" onclick ="openGridForServices(this.id)" href="#">Cardiac</a></li>
																	</ul></li></ul></div>
													</td>
													<td><table width="100%" border="0">
															<tr><td><table width="100%" bgcolor="#bad99f" align=center>
																		<tr>
																<td ><fieldset class="step"><legend>Orders</legend></fieldset></td>
															</tr>
															<tr><td width="100%">
																	<table width="100%">
																		<tr><td width="22%" align="right">Ordering Practitioner</td>
																			<td align="left" width="80%" >
																				<input type="text" size="25" class="input_field_medium" name="orderByName" id="orderByName">
																				<input type="hidden" name="orderById"  id="orderById">
																				<input type="button" id="orderByResetBtn" name="orderByResetBtn" value="Clear"/>
																			</td></tr></table></td>
															</tr>
																	</table>
																</td>
															</tr>
															<tr><td><table width="100%" align="center" bgcolor="#a7cfe8">
																		<tr><td ><fieldset class="step"><legend>Service Order </legend></fieldset></td>
																		</tr>
																		<tr><td width="100%">
																				<table width="100%">
																					<tr><td width="22%" align="right">Services</td>
																						<td align="left" width="80%" >
																							<%if(epForm.getMedDischargeDate()!=null && !epForm.getMedDischargeDate().equals("")){%>
                                                                                                <input type="text" size="25" class="input_field_medium" name="serviceName" id="serviceName"  disabled="true"  >
                                                                                                 <input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue()"/>
																							<%}else{%>
                                                                                               <input type="text" size="25" class="input_field_medium" name="serviceName" id="serviceName">
																							<input type="hidden" name="serviceId"  id="serviceId">
																							<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue()"/>
																							<%}
																							if(epForm.getEpisodeType()!=null && epForm.getEpisodeType().equalsIgnoreCase("ipd")  && epForm.getMedDischargeDate()==null){%>
																							<%}%>
																						</td></tr></table></td>
																		</tr>
																		<tr>
																<td><table width="100%" border="0" id="serviceTbl" name="serviceTbl" style="display:none;">
																		<tr class="hder">
																			<td>S.No</td><td>Service Group</td><td>Department</td><td>Service</td>
																			<%if(departIdOfEncounter.toString().equals("1074")){%>
																				<td>Price</td>
																			<%}else{%>
																				<td style="display:none">Price</td>
																			<%}%>	
																			<td style="display:display">Quantity</td><td style="display:none">UOM</td><td style="display:none">Duration</td>
																			<td>Reason For Procedure</td><td>Remarks</td><td>Priority</td><td>Calc</td><td>Remove</td>
																		</tr>
																	</table>
																	<input type="hidden" name="serviceTblLength" id="serviceTblLength" value="0"/>
																</td>
															</tr>
																	</table>
																</td>
															</tr>
															<tr><td><table width="100%" align="center" bgcolor="#fbabaa">
																		<tr><td ><fieldset class="step"><legend>Medication Order</legend></fieldset></td>
																		</tr>
																<tr>
																<td width="100%">
																	<table width="100%">
																		<tr id="drugsRow">
																			<td width="22%" align="right">Medication</td>
																			<td width="80%" align="left">
																				<%if(epForm.getMedDischargeDate()!=null && !epForm.getMedDischargeDate().equals("")){%>
																					<input type="text" name="drugs" id="drugs" size="25" class="input_field_medium" disabled="true" />
																				<%}else{%>
																					<input type="text" name="drugs" id="drugs" size="25" class="input_field_medium"/>
																				<%}%>
																				<input type="hidden" id="drugsID" name="drugsID"/>
																				<input type="hidden" id="favUser" name="favUser" value="">
																				<input type="hidden" id="favImage" name="favImage" value="">
																				<input type="hidden" id="strength" name="strength"/>
																				<input type="button" id="drugResetBtn" name="drugResetBtn" value="Clear" onclick="resetDrugValue()"/>
																				<input type="hidden" id="favCheck" name="favCheck" onclick="changeAutoCompleteSource(this.checked)"/> 
																				<input type="hidden" id="chemoCheck" name="chemoCheck" onclick="changeAutoCompleteSourceForChemoDrug(this.checked)"/>
																				<%if(epForm.getMedDischargeDate()!=null && !epForm.getMedDischargeDate().equals("")){%>
																				<input type="checkbox" id="monthlyMedAdd" name="monthlyMedAdd" onClick="addMonthlyMedicine(this.checked);" disabled="true" />
																				<%}else{%>
																				<input type="checkbox" id="monthlyMedAdd" name="monthlyMedAdd" onClick="addMonthlyMedicine(this.checked);"/>
                                                                                Repeat Medicine	<p style="color:red;">Note: Please Select Dosage Details Before Adding Repeat Medicine.
                                                                                <%}%>
																			</td></tr></table></td>
															</tr>
															<tr><td> <table class="odd" id="tblDrugs" border="0" width="100%">
																	</table>
																	<input type="hidden" name="drugstablelength" id="drugstablelength" />
																</td></tr>
														</table>
																</td>
															</tr>
																<tr><td><table width="100%" align="center" bgcolor="#F39C12">
																			<tr><td><fieldset class="step">
																						<legend>Consumable Order</legend>
																					</fieldset></td>
																			</tr>
																			<tr><td width="100%">
																					<table width="100%">
																						<tr id="drugsRow">
																							<td width="22%" align="right">Consumable
																								Items</td>
																							<td width="80%" align="left">
																								<%if (epForm.getMedDischargeDate() != null
																											&& !epForm.getMedDischargeDate().equals("")) {
																								%>
																								<input type="text" name="Consumabledrugs"id="Consumabledrugs" size="25"class="input_field_medium" disabled="true" /> 
																								<%} else {%>
																								<input type="text" name="Consumabledrugs"
																								id="Consumabledrugs" size="25"
																								class="input_field_medium" /> <%}%> 
																								<input type="hidden" id="drugsID1" name="drugsID1" /> <input
																								type="hidden" id="favUser" name="favUser"
																								value=""> <input type="hidden"
																								id="favImage" name="favImage" value="">
																								<input type="hidden" id="strength"
																								name="strength" /> 
																								<input type="button" id="drugResetBtn"
																								name="drugResetBtn" value="Clear"
																								onclick="ConsumableResetDrugValue()" /> 
																							</td></tr></table></td></tr>
																			<tr><td><table class="odd" id="tblDrugs1" border="0"
																						width="100%">
																					</table> <input type="hidden" name="drugstablelength1"
																					id="drugstablelength1" />
																				</td></tr></table></td></tr>
															<tr><td><fieldset class="step"><legend>Physician's Advice</legend></fieldset></td>
															</tr>
															<tr><td width="100%">
																	<table width="100%">
																		<tr><td align="right">Recommendations</td>
																			<td align="left"><textarea id="physianAdvice" name="physianAdvice" rows="3" cols="125"  onkeypress="return checkQuote();"
																			 ></textarea></td>
																		</tr>
																		<tr id="adviceAdmissionRow" style="display:none">
																			<td align="right"><input type="checkbox" name="adviceAdmissionCheck" id="adviceAdmissionCheck" onClick="enableAdvAdmission();"/>Advice Admission</td>
																			<td align="left" id="adviceAdmissionTD" style="display:none"><textarea id="adviceAdmission" class="validate[required]" name="adviceAdmission" rows="3" cols="125"  onkeypress="return checkQuote();" ></textarea></td>								
																		</tr></table></td></tr>
															<tr><td><table id='dietOrdertbl' width="100%" align="center" bgcolor="#bad99f">
																			<tr><td><fieldset class="step">
																						<legend>Diet Order</legend>
																					</fieldset></td>
																			</tr>
																			<tr><td width="100%">
																					<table width="100%">
																						<tr id="drugsRow">
																							<td width="22%" align="right">Diet Order</td>
																							<td width="80%" align="left">
																							<input type="text" size="25" class="input_field_medium" name="dietName" id="dietName">
																							<input type="hidden" name="serviceId"  id="serviceId">
																							<input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onclick="resetServiceValue()"/>
																							<input type="button" value="Add" onclick="getServicePriceandUOMForDiet();"/>
																							</td>
																						</tr></table></td>
																			</tr>
															<tr>
																<td><table width="100%" border="0" id='dietOrderGrid' style="display:none;">
																		<tr class="hder">
																			<td>Meal Type</td><td>Diet type</td><td>Remarks</td>
																			<td>Dietician Note</td>
																			<td>Others Handover</td>
																		</tr>
																		<tr ><td>Break Fast<input type="hidden" id="mealType1" name="mealType1" value="Breakfast"/></td>
																			<%if(epForm!=null && epForm.getMedDischargeDate()!=null && epForm.getMedDischargeDate()==null && !epForm.getMedDischargeDate().equals("")){%>
																				<td><select name="dietType1" id="dietType1" class="input_field_mdropdown">
																					<option  value="">Select</option></select>
																			</td>
																			<%}else{%>
																				<td><select name="dietType1" id="dietType1" class="input_field_mdropdown"  >
																						<option  value="">Select</option>
																					<% try{
																							Hashtable ht=  util.getDietTypeByFlag("1");
																							ArrayList listOfIds =(ArrayList)ht.get("Ids");
																							Integer id=0;
																							String desc="";
																							int bloodGroupId=0;
																							for(int i=0;i<listOfIds.size();i++){
																								id = Integer.parseInt(listOfIds.get(i).toString());
																								desc = ht.get(id).toString();%>
																								   <option value="<%=id%>" > <%=desc%> </option>
																							 <%     	
																							 } }catch(Exception ex){ex.printStackTrace();} %>
																					</select>
																				</td>
																			<%}%>
																			<td ><input type="text" id="remarks1" name="remarks1" onkeypress="return checkQuote();"></td>
																		<td rowspan="5"><textarea id="DieticianNote" name="DieticianNote" rows="8" cols="15"  onkeypress="return checkQuote();" ></textarea></td>
																		<td rowspan="5"><textarea id="OthersHandover" name="OthersHandover" rows="8" cols="15"  onkeypress="return checkQuote();" ></textarea></td>	
																		</tr>
																		<tr><td>Mid Morning<input type="hidden" id="mealType2" name="mealType2" value="midmorn"/></td>
																		<%	if(epForm!=null && epForm.getMedDischargeDate()!=null && epForm.getMedDischargeDate()==null && !epForm.getMedDischargeDate().equals("")){%>
																				<td><select name="dietType2" id="dietType2" class="input_field_mdropdown">
																					<option  value="">Select</option></select>
																				</td>
																		<%	}else{%>
																				<td><select name="dietType2" id="dietType2" class="input_field_mdropdown">
																						<option  value="">Select</option>
																					<% try{
																							Hashtable ht=  util.getDietTypeByFlag("");
																							ArrayList listOfIds =(ArrayList)ht.get("Ids");
																							Integer id=0;
																							String desc="";
																							int bloodGroupId=0;
																							for(int i=0;i<listOfIds.size();i++){
																								id = Integer.parseInt(listOfIds.get(i).toString());
																								desc = ht.get(id).toString();%>
																								   <option value="<%=id%>" > <%=desc%></option>
																							 <%     	
																							 }
																							 }catch(Exception ex){ex.printStackTrace();} %>
																					</select>
																				</td>
																		<%	}%>
																		<td ><input type="text" id="remarks2" name="remarks2" onkeypress="return checkQuote();"></td>
																		</tr>
																		<tr><td>Lunch<input type="hidden" id="mealType3" name="mealType3" value="Lunch"/></td>
																		<%	if(epForm!=null && epForm.getMedDischargeDate()!=null && epForm.getMedDischargeDate()==null && !epForm.getMedDischargeDate().equals("")){%>
																				<td><select name="dietType3" id="dietType3" class="input_field_mdropdown">
																					<option  value="">Select</option></select>
																				</td>
																		<%	}else{%>
																				<td>
																					<select name="dietType3" id="dietType3" class="input_field_mdropdown">
																						<option  value="">Select</option>
																					<% try{
																							Hashtable ht=  util.getDietTypeByFlag("");
																							ArrayList listOfIds =(ArrayList)ht.get("Ids");
																							Integer id=0;
																							String desc="";
																							int bloodGroupId=0;
																							for(int i=0;i<listOfIds.size();i++){
																								id = Integer.parseInt(listOfIds.get(i).toString());
																								desc = ht.get(id).toString();%>
																								   <option value="<%=id%>" > <%=desc%></option>
																							 <%     	
																							 } }catch(Exception ex){ex.printStackTrace();} %>
																					</select>
																				</td>
																		<%	}%>
																		<td ><input type="text" id="remarks3" name="remarks3" onkeypress="return checkQuote();"></td>
																		</tr>
																		<tr><td>Evening Snacks<input type="hidden" id="mealType4" name="mealType4" value="snacks"/></td>
																		<%	if(epForm!=null && epForm.getMedDischargeDate()!=null && epForm.getMedDischargeDate()==null && !epForm.getMedDischargeDate().equals("")){%>
																				<td><select name="dietType4" id="dietType4" class="input_field_mdropdown">
																					<option  value="">Select</option></select>
																				</td>
																		<%	}else{%>
																				<td><select name="dietType4" id="dietType4" class="input_field_mdropdown">
																						<option  value="">Select</option>
																					<% try{
																							Hashtable ht=  util.getDietTypeByFlag("");
																							ArrayList listOfIds =(ArrayList)ht.get("Ids");
																							Integer id=0;
																							String desc="";
																							int bloodGroupId=0;
																							for(int i=0;i<listOfIds.size();i++){
																								id = Integer.parseInt(listOfIds.get(i).toString());
																								desc = ht.get(id).toString();%>
																								   <option value="<%=id%>" > <%=desc%></option>
																							 <%     	
																							 } }catch(Exception ex){ex.printStackTrace();} %>
																					</select>
																				</td>
																		<%	}%>
																		<td ><input type="text" id="remarks4" name="remarks4" onkeypress="return checkQuote();"></td>
																		</tr>
																		<tr><td>Dinner<input type="hidden" id="mealType5" name="mealType5" value="Dinner"/></td>
																		<%	if(epForm!=null && epForm.getMedDischargeDate()!=null && epForm.getMedDischargeDate()==null && !epForm.getMedDischargeDate().equals("")){%>
																				<td><select name="dietType5" id="dietType5" class="input_field_mdropdown">
																					<option  value="">Select</option></select>
																				</td>
																		<%	}else{%>
																				<td><select name="dietType5" id="dietType5" class="input_field_mdropdown">
																						<option  value="">Select</option>
																					<% try{
																							Hashtable ht=  util.getDietTypeByFlag("");
																							ArrayList listOfIds =(ArrayList)ht.get("Ids");
																							Integer id=0;
																							String desc="";
																							int bloodGroupId=0;
																							for(int i=0;i<listOfIds.size();i++){
																								id = Integer.parseInt(listOfIds.get(i).toString());
																								desc = ht.get(id).toString();%>
																								   <option value="<%=id%>" > <%=desc%></option>
																							 <%     	
																							 } }catch(Exception ex){ex.printStackTrace();} %>
																					</select>
																				</td>
																		<%	}%>
																		<td ><input type="text" id="remarks5" name="remarks5" onkeypress="return checkQuote();"></td>
																		</tr></table>
																	<input type="hidden" name="dietTblLength" id="dietTblLength" value="5"/>
																</td>
															</tr></table>  
																</td>
															</tr>
															<tr><td><table width="100%" align="center" bgcolor="#9999FF">
																		<tr><td ><fieldset class="step"><legend>Blood Bank Order </legend></fieldset></td>
																		</tr>
																		<tr><td width="100%">
																				<table width="100%">
																					<tr><td width="22%" align="right">Blood Bank</td>
																						<td align="left" width="80%" >
																							<input type="text" size="25" class="input_field_medium" name="bloodBankServiceName" id="bloodBankServiceName">
																							<input type="hidden" name="bloodBankServiceId"  id="bloodBankServiceId">
																							<input type="button" id="bloodBankServiceResetBtn" name="bloodBankServiceResetBtn" value="Clear" onclick="bloodBankClear()"/>
																							<%if(epForm.getMedDischargeDate()!=null && !epForm.getMedDischargeDate().equals("")){%>
																								<input type="button" value="Add" disabled="true" />
																							<%}else{%>
																								<input type="button" value="Add" onclick="getServicePriceForBloodBank();"/>
																							<%}%>
																						</td></tr></table></td></tr>
																		<tr>
																	<td><table width="100%" border="0" id="bloodBankServiceTbl" name="bloodBankServiceTbl" style="display:none;">
																			<tr class="hder">
																				<td>S.No</td><td>Service Group</td><td>Req.Component</td><td>Req.Quantity(Units)<span class="mandatory">*</span></td>
																				<td>Req.Date<span class="mandatory">*</span></td><td>Req.Time<span class="mandatory">*</span></td><td>Remarks</td><td>Remove</td>
																			</tr>
																		</table>
																		<table id="indicationTbl" style="display:none">
																			<tr><td>Indication<span class="mandatory">*</span></td>
																				<td colspan="7" align="left"><select name="indication" id="indication" class=" input_field_mdropdown validate[required]" onchange="enableIndication()">
																					<option value="">Select</option><option value="surgery">Surgery</option><option value="therapeutic">Therapeutic</option>
																					</select></td>
																			</tr>
																			<tr id="surgeryIndicationRow" style="display:none">
																				<td style="white-space: nowrap" align="right">Previous Tranfusion<span class="mandatory">*</span></td>
																				<td align="left" ><select name="previousTranfusion" id="previousTranfusion" class=" input_field_mdropdown validate[required]">
																					<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
																				</td>
																				<td style="white-space: nowrap" align="right">Any Tranfusion Reaction<span class="mandatory">*</span></td>
																				<td align="left" colSpan="5"><select name="tranfusionReaction" id="tranfusionReaction" class=" input_field_mdropdown validate[required]">
																					<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
																				</td>
																			</tr>
																			<tr id="femalePatientForBBRow" style="display:none">
																				<td align="right">Pregnant<span class="mandatory">*</span></td>
																				<td align="left"><select name="pregnant" id="pregnant" class=" input_field_mdropdown validate[required]">
																					<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
																				</td>
																				<td align="right">H/O Miscarriage<span class="mandatory">*</span></td>
																				<td align="left"><select name="miscarriage" id="miscarriage" class=" input_field_mdropdown validate[required]">
																					<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
																				</td>
																				<td align="right">Still birth<span class="mandatory">*</span></td>
																				<td align="left"><select name="stillbirth" id="stillbirth" class=" input_field_mdropdown validate[required]">
																					<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
																				</td>
																				<td align="right">Erythroblastosis<span class="mandatory">*</span></td>
																				<td align="left"><select name="erythroblastosis" id="erythroblastosis" class=" input_field_mdropdown validate[required]">
																					<option value="">Select</option><option value="Yes">Yes</option><option value="No">No</option></select>
																				</td>
																			</tr>
																		</table>
																		<input type="hidden" name="bloodBankServiceTblLength" id="bloodBankServiceTblLength" value="0"/>
																	</td>
															</tr>
															<tr><td><table width="100%" align="center" bgcolor="#fbabaa">
																		<td width="22%" align="right" class="emd">Blood Group</td>
																		<td align="left" width="80%" >
																			<select name="bloodGroupType" id="bloodGroupType" >
																				<option  value="">Select</option>
																					<% try{
																							Hashtable ht=  (Hashtable)application.getAttribute("bloodGroupList");
																							ArrayList listOfIds =(ArrayList)ht.get("Ids");
																							Integer id=0;
																							String desc="";
																							for(int i=0;i<listOfIds.size();i++){
																								id = Integer.parseInt(listOfIds.get(i).toString());
																								desc = ht.get(id).toString(); %>
																								<option value="<%=id%>" > <%=desc%></option>
																				<%     		}	
																						}catch(Exception ex){ex.printStackTrace();} %>
																			</select>
																		</td>
																	</table>
																</td>
															</tr>
																	</table>
																</td>
															</tr>
															<tr id='orderRowID'>
																<td align="right"> 
																	<input type="hidden" name="previousOrders" id="previousOrders">
																	
																	<!-- Abdm Check box start here -->
								<input type="checkbox" name="adbmM2Prescription" id="adbmM2Prescription" ><lable id="linkAbha">Link with ABHA</lable>
								<!-- Abdm Check box end here -->
																	<input type="button" name="orderSave" id="orderSave" class="addPointerEvents" value="Save" />  
																</td></tr></table></td></tr></table>
										</form>
									</div>
									<script>
										$('#IPD1').click(function() {
											$(".ttip").fadeOut("fast");
											$(".large").fadeOut("fast");
											var $this = $(this);
											var patientId = document.getElementById("patientId").value;
											var episodeId = document.getElementById("episodeId").value;
											$.ajax({
												type: "POST",
												url: "clinicalRecordAjaxAction.do?dispatch=getIPDPackDetails&episodeId="+episodeId+"&patientId="+patientId,
												dataType:"json",
												success: function(data){
													if(data.services.length){
														var servicesList = "<table><tr><th>Services</th></tr>";
														$.each(data.services, function(key,val){
															$.each(val.servArray, function(ke,va){
																servicesList += '<tr><td><a href=javascript:serviceOrder("'+va.serviceId+'")>'+va.serviceDesc+'</a></td></tr>';
															});
														});
														servicesList += "</table>";
														$this.parent().children('#large0').html(function() {
															$('#tip0').css({
																left: $this.position() + '20px',
																top: $this.position() + '50px'
															}).show().html(servicesList);
														}).fadeIn("fast");
													}else{
														jQuery.blockUI( { 
															theme:     true, 
															title:    'IPD Package', 
															message:  'Package is not assigned to patient', 
															timeout:   2000 
														});
													}
												}
											});
										});
										$('.ttip').mouseleave(function() {
											$(this).hide();
											$(".large").fadeOut("fast");
										});
										function serviceOrder(id){
											getServicePriceMatrix(id,"","","",$('#patientId').val(),$('#episodeId').val(),"","");
										}
										function enableAdvAdmission(){
											$("#orderForm").validationEngine();
											if(document.getElementById("adviceAdmissionCheck").checked) {
												document.getElementById("adviceAdmissionTD").style.display="table-cell";
											}else{
												document.getElementById("adviceAdmissionTD").style.display="none";
											}
										}
									</script>
									<div class="tab-page" id="search-page1" >
										<h2 id="tab22" class="tab">Search Order</h2>
						 <table width="100%" border="0">
											<tr><td><fieldset class="step"><legend>Order Search</legend></fieldset></td>
											</tr>
											<tr><td><table>
														<tr><td width="19%" align="right">Search Criteria</td>
															<td width="67%" align="left">
																<select name="searchOrder" id="searchOrder" class="input_field_color" >
																	<option value=""></option>
																	<option value="serviceOrder">Services</option><option value="drugOrder">Drugs</option>
																	<option value="dietOrder">Diet</option><option value="bloodBank">Blood Bank</option><option value="physicianAdvice">Physician Advice</option>
																</select>
															</td>
														</tr></table></td></tr>
										</table>	
										<div id="container">
											<div id="demo_jui">
												<table id="patServicesDetails" class="display" width="100%">
													<thead>
														<tr><th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
															<th>Encounter Id</th><th>Order Id</th><th>Service Group</th><th>Service Name</th><th>Department</th><th>Reason</th><th>Comments</th><th>Status</th><th>Service Group Id</th><th>Service Id</th><th>Department Id</th><th>Recorded By</th><th>Recorded Date</th><th>Cancel</th>
														</tr>
													</thead>
													<tbody> </tbody>
												</table>
												<table id="patOpdDrugsDetails" class="display" width="100%">
													<thead>
														<tr><th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked" disabled /></th>
															<th>Encounter Id</th><th>Order Id</th><th>Prescribed/Dispensed Drug</th><th>Prescribed/Dispensed Drug</th><th>Laboratory</th><th>Generic</th><th>Comments</th><th>Drug Id</th><th>Drug Id</th><th>Recorded By</th><th>Recorded Date</th>
														</tr>
													</thead>
													<tbody> </tbody>
												</table>
												<table id="patIpdDrugsDetails" class="display" width="100%">
													<thead>
														<tr><th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
															<th>Encounter Id</th><th>Order Id</th><th>Prescribed/Dispensed Drug</th><th>Laboratory</th><th>Generic</th><th>Comments</th><th>Drug Id</th><th>Drug Id</th><th>Recorded By</th><th>Recorded Date</th><th>Start Time</th><th>Remove1</th><th>Remove</th>
														</tr>
													</thead>
													<tbody> </tbody>
												</table>
												<table id="patPhysicianAdviceTbl" class="display" width="100%">
													<thead>
														<tr><th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
															<th>Patient Id</th><th>Encounter Id</th><th>Physician Advice</th><th>Recorded By</th><th>Recorded Date</th>
														</tr>
													</thead>
													<tbody> </tbody>
												</table>
												<table id="patDietDetails" class="display" width="100%">
													<thead>
														<tr><th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
															<th>Encounter Id</th><th>Meal Type</th><th>Diet Type</th><th>Recorded By</th><th>Recorded Date</th>
														</tr></thead><tbody> </tbody></table>
												<table id="patBloodBankServicesTbl" class="display" width="100%">
													<thead><tr><th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
															<th>Encounter Id</th><th>Service Group</th><th>Component</th><th>Quantity</th><th>Req.Date</th><th>Req.Time</th><th>Remarks</th><th>Recorded By</th><th>Recorded Date</th>
														</tr></thead><tbody> </tbody></table></div></div>	</div></div></div></div>
						<div id="radiotheraphy" style="display:none;">
							<div class="webfx-main-body">
								<div class="tab-pane" id="article-tabr">
									<script type="text/javascript">
										tabPane = new WebFXTabPane( document.getElementById( "article-tabr" ), true );
									</script>
									<div class="tab-page" id="create-page1" >
										<h2 id="tab11" class="tab">Create Order</h2>
										<form id="radioTheraphyForm" name="radioTheraphyForm" method="POST" >
											<table width="100%" align="center" bgcolor="#a7cfe8">
																		<tr><td ><fieldset class="step"><legend>RadioTheraphy Order </legend></fieldset></td>
																		</tr>
																		<tr><td width="100%">
																				<table width="100%">
																					<tr><td width="22%" align="right">RadioTheraphy  Services</td>
																						<td align="left" width="80%" >
																							<input type="text" size="25" class="input_field_medium" name="radioTheraphyserviceName" id="radioTheraphyserviceName">
																							<input type="hidden" name="radioTheraphyserviceId"  id="radioTheraphyserviceId">
																							<input type="button" id="radioTheraphyserviceResetBtn" name="radioTheraphyserviceResetBtn" value="Clear" onclick="resetRadioTheraphyServiceValue()"/>
																							<%if(epForm.getMedDischargeDate()!=null && !epForm.getMedDischargeDate().equals("")){%>
																								<input type="button" value="Add" disabled="true" />
																							<%}else{%>
																								<input type="button" value="Add" onclick="getRadioServicePriceandUOM();"/>
																							<%}
																							if(epForm.getEpisodeType()!=null && epForm.getEpisodeType().equalsIgnoreCase("rtd")  && epForm.getMedDischargeDate()==null){%>
																								<a href="#" id="RTD1">RTD Package Details</a><div id="large0" class="large"><div id="tip0" class="ttip"></div></div>
																							<%}%>
																						</td></tr></table>
																			</td>
																		</tr>
																		<tr>
																<td><table width="100%" border="0" id="radioTheraphyserviceTbl" name="radioTheraphyserviceTbl" style="display:none;">
																		<tr class="rhder">
																			<td>S.No</td><td>Service Group</td><td>Department</td><td>Service</td>
																			<%if(departIdOfEncounter.toString().equals("1074")){%>
																				<td>Price</td>
																			<%}else{%>
																				<td style="display:none">Price</td>
																			<%}%>	
																			<td style="display:display">No of Fractions</td><td style="display:none">UOM</td><td style="display:none">Duration</td><td>Description</td><td>Remove</td>
																		</tr>
																	</table><input type="hidden" name="radioTheraphyserviceTblLength" id="radioTheraphyserviceTblLength" value="0"/>	</td></tr></table>					
												<table>	<tr id='radioRowIDr' align="right"><td><input type="hidden" name="previousOrdersr" id="previousOrdersr"><input type="button" name="radioSave" id="radioSave" value="Save" /></td></tr>			</table><form>	</div>
								<div class="tab-page" id="search-pager" ><h2 id="tab4r" class="tab">Search Order</h2>
										<table width="100%" border="0"><tr><td><fieldset class="step"><legend>Order Search</legend></fieldset></td></tr>
											<tr><td><table><tr><td width="19%" align="right">Search Criteria</td>
															<td width="67%" align="left">
																<select name="searchOrder" id="searchOrder" class="input_field_color" >
																	<option value=""></option>
																	<option value="serviceOrder">Services</option>
																	<option value="drugOrder">Drugs</option>
																	<option value="dietOrder">Diet</option>
																	<option value="bloodBank">Blood Bank</option>
																	<option value="physicianAdvice">Physician Advice</option>
																</select></td></tr></table></td></tr></table>	</div></div></div></div>	
					<div id="consentForm">	<form id="consentForm" name="consentForm">
								<table border="0" align="center" width="100%">
									<tr><td colspan="2"><h2 style="padding-right:10px"><u>Consent Forms</u></h2></td><td colspan="2"  ><h2 style="padding-left:100px"><u >Organwise Consent Forms</u></h2></td></tr><tr>
<td colspan="2"><a href="#" onClick="openConsentFormLink();"> BLOOD DONOR CARD </a></td><td colspan="2" style="padding-left:100px"><a href="#" onClick="openConsentFormLink12();">CONSENT FOR SURGICAL PROCEDURE-ABDOMINO-PERINEAL RESECTION</a></td></tr><tr><td colspan="2"><a href="#" onClick="openConsentFormLink1();">CONSENT FOR CENTRAL VENOUS CANNUL1ATION</a></td><td colspan="2" style="padding-left:100px"><a href="#" onClick="openConsentFormLink13();">CONSENT FOR SURGICAL PROCEDURE-GASTRECOMTOMY DISTAL/PROXIMAL/TOTAL</a></td></tr><tr><td colspan="2"><a href="#" onClick="openConsentFormLink2();">CONSENT FORM</a></td><td colspan="2" style="padding-left:100px"><a href="#" onClick="openConsentFormLink14();">SPECIAL CONSENT FOR RIGHT HEMICOLECTOMY SOS RIGHT EXTENDED HEMICOLECTOMY</a></td></tr><tr>
<td colspan="2"><a href="#" onClick="openConsentFormLink3();">COUNSELLORS STATEMENT</a></td><td colspan="2" style="padding-left:100px"><a href="#" onClick="openConsentFormLink15();">SPECIAL CONSENT FOR REVISION CHOLECYSTECTOMY</a></td></tr>
<tr><td colspan="2"><a href="#" onClick="openConsentFormLink4();">DEPARTMENT OF TRANSFUSION MEDICINE</a></td><td colspan="2" style="padding-left:100px"><a href="#" onClick="openConsentFormLink16();">CONSENT FOR SURGICAL PROCEDURE-STOMA CLOSURE</a></td></tr><tr><td colspan="2"><a href="#" onClick="openConsentFormLink5();">DISCHARGE AGAINST MEDICAL ADVICE (DAMA)</a></td><td colspan="2" style="padding-left:100px"><a href="#" onClick="openConsentFormLink17();">STOMA QUESTIONNAIRE</a></td></tr><tr><td colspan="2"><a href="#" onClick="openConsentFormLink6();">HIV CONSENT FORM FOR BLOOD</a></td><td colspan="2" style="padding-left:100px"><a href="#" onClick="openConsentFormLink18();">SPECIAL CONSENT FOR WHIPPLES SURGERY</a></td></tr><tr><td colspan="2"><a href="#" onClick="openConsentFormLink7();">INFORMATION FOR PERSONS UNDERGOING PET-CT</a></td><td colspan="2" style="padding-left:100px"><a href="#" onClick="openConsentFormLink19();">SPECIAL CONSENT FOR PAROTID SURGERY</a></td></tr><tr><td colspan="2"><a href="#" onClick="openConsentFormLink8();">INFORMED CONSENT FOR USE OF RESTRAINTS</a></td><td colspan="2" style="padding-left:100px"><a href="#" onClick="openConsentFormLink20();">SPECIAL CONSENT FOR NECK DISSECTION </a></td></tr><tr><td colspan="2"><a href="#" onClick="openConsentFormLink9();">CONSENT FOR CHEMOTHERAPY</a></td><td colspan="2" style="padding-left:100px"><a href="#" onClick="openConsentFormLink21();">SPECIAL CONSENT FOR MAXILLA SURGERY</a></td></tr><tr><td colspan="2"><a href="#" onClick="openConsentFormLink10();">CONSENT FOR HIGH RISK ANAESTHESIA</a></td><td colspan="2" style="padding-left:100px"><a href="#" onClick="openConsentFormLink22();">SPECIAL CONSENT FOR LATERAL SKULL BASE RESECTION</a></td></tr><tr><td colspan="2"><a href="#" onClick="openConsentFormLink11();">CONSENT FOR SURGERY</a></td><td colspan="2" style="padding-left:100px"><a href="#" onClick="openConsentFormLink23();">SPECIAL CONSENT FOR THYROIDECTOMY</a></td></tr><tr><td colspan="2" style="padding-left:100px"></td><td colspan="2" style="padding-left:100px"><a href="#" onClick="openConsentFormLink24();">SPECIAL CONSENT FOR TONGUE SURGERY</a></td></tr></table>	
							</form>			</div>
						<div id="uploadImages"><div class="webfx-main-body">	<div class="tab-pane" id="article-tab3">
									<script type="text/javascript">tabPane = new WebFXTabPane( document.getElementById( "upload-page1" ), true );</script>
									<div class="tab-page" id="upload-page1" ><h2 id="tab41" class="tab">Upload Images</h2>
										<form name="imageUploadForm" id="imageUploadForm" method="post" encType="multipart/form-data">
											<table cellpadding="0" cellspacing="0" border="0" width="100%"><input type="hidden" id="jsonImg" name="jsonImg" value="">
												<tr><td colspan="2"><fieldset class="step"><legend>Capture through Camera</legend></fieldset></td></tr>
												<tr><td><p id="status" style="height:10px; color:#c00;font-weight:bold;">notify: Camera started</p></td></tr>
												<tr><td><div id="webcam"></div><p style="width:360px;text-align:center;font-size:12px"><a href="javascript:webcam.capture(3);changeFilter();void(0);">Take a picture after 3 seconds</a> | <a href="javascript:webcam.capture();changeFilter();void(0);">Take a picture instantly</a></p></td>
													<td><div id="imgHolder"></div>
													<p><canvas id="canvas" height="240" width="320" style="display:none"></canvas></p>
														<script type="text/javascript">
															var pos = 0;
															var ctx = null;
															var cam = null;
															var image = null;
															var filter_on = false;
															var filter_id = 0;
															var di	=	0;
															var myArray = new Array();
															function changeFilter() {
																if (filter_on) {
																	filter_id = (filter_id + 1) & 7;
																}
															}
															function toggleFilter(obj) {
																if (filter_on =!filter_on) {
																	obj.parentNode.style.borderColor = "#c00";
																} else {
																	obj.parentNode.style.borderColor = "#333";
																}
															}
															jQuery("#webcam").webcam({
																width: 320,
																height: 240,
																mode: "callback",
																swffile: "webcam_files/jscam_canvas_only.swf",
																onTick: function(remain) {
																	if (0 == remain) {
																		jQuery("#status").text("Cheese!");
																	} else {
																		jQuery("#status").text(remain + " seconds remaining...");
																	}
																},
																onSave: function(data) {
																	var col = data.split(";");
																	var img = image;
																	if (false == filter_on) {
																		for(var i = 0; i < 320; i++) {
																			var tmp = parseInt(col[i]);
																			img.data[pos + 0] = (tmp >> 16) & 0xff;
																			img.data[pos + 1] = (tmp >> 8) & 0xff;
																			img.data[pos + 2] = tmp & 0xff;
																			img.data[pos + 3] = 0xff;
																			pos+= 4;
																		}
																	} else {
																		var id = filter_id;
																		var r,g,b;
																		var r1 = Math.floor(Math.random() * 255);
																		var r2 = Math.floor(Math.random() * 255);
																		var r3 = Math.floor(Math.random() * 255);
																		for(var i = 0; i < 320; i++) {
																			var tmp = parseInt(col[i]);
																			if (id == 0) {
																				r = (tmp >> 16) & 0xff;
																				g = 0xff;
																				b = 0xff;
																			} else if (id == 1) {
																				r = 0xff;
																				g = (tmp >> 8) & 0xff;
																				b = 0xff;
																			} else if (id == 2) {
																				r = 0xff;
																				g = 0xff;
																				b = tmp & 0xff;
																			} else if (id == 3) {
																				r = 0xff ^ ((tmp >> 16) & 0xff);
																				g = 0xff ^ ((tmp >> 8) & 0xff);
																				b = 0xff ^ (tmp & 0xff);
																			} else if (id == 4) {
																				r = (tmp >> 16) & 0xff;
																				g = (tmp >> 8) & 0xff;
																				b = tmp & 0xff;
																				var v = Math.min(Math.floor(.35 + 13 * (r + g + b) / 60), 255);
																				r = v;
																				g = v;
																				b = v;
																			} else if (id == 5) {
																				r = (tmp >> 16) & 0xff;
																				g = (tmp >> 8) & 0xff;
																				b = tmp & 0xff;
																				if ((r+= 32) < 0) r = 0;
																					if ((g+= 32) < 0) g = 0;
																						if ((b+= 32) < 0) b = 0;
																			} else if (id == 6) {
																				r = (tmp >> 16) & 0xff;
																				g = (tmp >> 8) & 0xff;
																				b = tmp & 0xff;
																				if ((r-= 32) < 0) r = 0;
																					if ((g-= 32) < 0) g = 0;
																						if ((b-= 32) < 0) b = 0;
																			} else if (id == 7) {
																				r = (tmp >> 16) & 0xff;
																				g = (tmp >> 8) & 0xff;
																				b = tmp & 0xff;
																				r = Math.floor(r / 255 * r1);
																				g = Math.floor(g / 255 * r2);
																				b = Math.floor(b / 255 * r3);
																			}
																			img.data[pos + 0] = r;
																			img.data[pos + 1] = g;
																			img.data[pos + 2] = b;
																			img.data[pos + 3] = 0xff;
																			pos+= 4;
																		}
																	}
																	if (pos >= 4 * 320 * 240) {
																		ctx.putImageData(img, 0, 0);
																		localStorage.clear();
																		localStorage.setItem(di, canvas.toDataURL("image/png"));
																		var newImag 	= { "imgId": di,
																							"imgVal":canvas.toDataURL("image/png")};
																		myArray.push(newImag);
																		var imag 		= 	localStorage.getItem(di);
																		$("#tmpImg").attr("src", localStorage.getItem(di));
																		createThumbNail(imag,di);
																		di++;
																		var JSONString	=	JSON.stringify(myArray);
																		document.getElementById("jsonImg").value	=	JSONString.toString();
																	}
																	if (pos >= 0x4B000) {
																		ctx.putImageData(img, 0, 0);
																		pos = 0;
																	}
																},
																onCapture: function () {
																	webcam.save('webCamSave.jsp');
																	jQuery("#flash").css("display", "block");
																	jQuery("#flash").fadeOut(100, function () {
																		jQuery("#flash").css("opacity", 1);
																	});
																},
																debug: function (type, string) {
																	jQuery("#status").html(type + ": " + string);
																},
																onLoad: function () {
																	var cams = webcam.getCameraList();
																	for(var i in cams) {
																		jQuery("#cams").append("<li>" + cams[i] + "</li>");
																	}
																}
															});
															function createThumbNail(imag,i){
																var divTag = document.createElement('div');												
																divTag.setAttribute("id", "imgThumb"+i);
																divTag.setAttribute("name", "imgThumb"+i);
																divTag.setAttribute("style", "border: 3px solid #CCCCCC;display:table;padding:4px;");
																var imgTag = document.createElement('img');
																imgTag.setAttribute("src", imag);
																imgTag.setAttribute("width", "80");
																imgTag.setAttribute("height", "60");
																divTag.appendChild(imgTag);
																var closeImgTag = document.createElement('img');
																closeImgTag.setAttribute("src", "images/x.png");
																closeImgTag.onclick = function(){removeImage(i);};
																divTag.appendChild(closeImgTag);
																imgHolder.appendChild(divTag);
															}
															function removeImage(i){
																document.getElementById("imgThumb"+i).style.display	=	"none";
																localStorage.removeItem(i);
																myArray.remove("imgId", i);
																if(myArray.length>0) {
																	var JSONString	=	JSON.stringify(myArray);
																	document.getElementById("jsonImg").value	=	JSONString.toString();
																} else {
																	document.getElementById("jsonImg").value	=	"";
																}
															}
															Array.prototype.remove = function(name, value) {  
																var rest = $.grep(this, function(item){    
																	return (item[name] !== value); 
																});
																this.length = 0;
																this.push.apply(this, rest);
																return this; 
															};
															function getPageSize() {
																var xScroll, yScroll;
																if (window.innerHeight && window.scrollMaxY) {
																	xScroll = window.innerWidth + window.scrollMaxX;
																	yScroll = window.innerHeight + window.scrollMaxY;
																} else if (document.body.scrollHeight > document.body.offsetHeight){ 
																	xScroll = document.body.scrollWidth;
																	yScroll = document.body.scrollHeight;
																} else { 
																	xScroll = document.body.offsetWidth;
																	yScroll = document.body.offsetHeight;
																}
																var windowWidth, windowHeight;
																if (self.innerHeight) { 
																	if(document.documentElement.clientWidth){
																		windowWidth = document.documentElement.clientWidth;
																	} else {
																		windowWidth = self.innerWidth;
																	}
																	windowHeight = self.innerHeight;
																} else if (document.documentElement && document.documentElement.clientHeight) { 
																	windowWidth = document.documentElement.clientWidth;
																	windowHeight = document.documentElement.clientHeight;
																} else if (document.body) { 
																	windowWidth = document.body.clientWidth;
																	windowHeight = document.body.clientHeight;
																}
																if(yScroll < windowHeight){
																	pageHeight = windowHeight;
																} else {
																	pageHeight = yScroll;
																}
																if(xScroll < windowWidth){
																	pageWidth = xScroll;
																} else {
																	pageWidth = windowWidth;
																}
																return [pageWidth, pageHeight];
															}
															window.addEventListener("load", function() {
																jQuery("body").append("<div id=\"flash\"></div>");
																var canvas = document.getElementById("canvas");
																if (canvas.getContext) {
																	ctx = document.getElementById("canvas").getContext("2d");
																	ctx.clearRect(0, 0, 320, 240);
																	var img = new Image();
																	img.src = "images/neura_logo.png";
																	img.onload = function() {
																		ctx.drawImage(img, 129, 89);
																	}
																	image = ctx.getImageData(0, 0, 320, 240);
																}
																var pageSize = getPageSize();
																jQuery("#flash").css({ height: pageSize[1] + "px" });
															}, false);
															window.addEventListener("resize", function() {
																var pageSize = getPageSize();
																jQuery("#flash").css({ height: pageSize[1] + "px" });
															}, false);
															function addFileRows() {
																var mlastRow	=	document.getElementById('fileTable').rows.length-1;
																var tbl 		= 	document.getElementById('fileTable');
																var lastRow 	= 	tbl.rows.length;
																var iteration 	= 	lastRow;
																var row 		= 	tbl.insertRow(lastRow);
																var cell1 		= 	row.insertCell(0);
																var el1 		= 	document.createElement('input');
																el1.type 		= 	'file';
																el1.name 		= 	'uploads['+iteration+']';
																el1.id 			= 	'file' + iteration;
																cell1.appendChild(el1);
																document.getElementById("fileTableLength").value=lastRow; 
															}
															$('#imageUploadSave').live('click', function (event) {
																document.getElementById('imageUploadSave').disabled	=	true;
																var patId=document.getElementById('patientId').value;
																var epdId=document.getElementById('episodeId').value;	
																	var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveImageData&patientId="+patId+"&episodeId="+epdId,$( "#imageUploadForm" ).serialize(), {type: "data",success: function (data) {	}	})
																						.done(function(responseText) { 
																							jQuery.blockUI( { 
																								theme:     true, 
																								title:    'Order Save', 
																								message:  responseText, 
																								timeout:   2000 
																							});
																							$('#imageUploadForm')[0].reset();
																							genInstructionsSearch();
																							document.getElementById('imageUploadSave').disabled	=	false;
																						}) 
															});
function openMultipleImagesLink(){var url='doctorWorkListAction.do?dispatch=clinicalRecordImages&patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:550; dialogHeight:350;');}
function openConsentFormLink() {var queryString 	= 	"";	var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;	queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;   MM_openBrWindow('blood donor card.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');	  }function openConsentFormLink1() {var queryString 	= 	"";	
var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;MM_openBrWindow('CONSENT FOR CENTRAL VENOUS CANNUL1ATION.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}function openConsentFormLink2() {var queryString 	= 	"";	var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;  MM_openBrWindow('CONSENT FORM.jsp?'+queryString,'','width=750,height=1000,scrollbars=yes');}function openConsentFormLink3() {var queryString 	= 	"";	var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;   MM_openBrWindow('COUNSELLORS STATEMENT.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}function openConsentFormLink4() {var queryString 	= 	"";	var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;   MM_openBrWindow('DEPARTMENT OF TRANSFUSION MEDICINE.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');	}function openConsentFormLink5() {var queryString 	= 	"";	
var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;   
MM_openBrWindow('DISCHARGE AGAINST MEDICAL ADVICE (DAMA).jsp?'+queryString,'','width=750,height=900,scrollbars=yes');	  
}function openConsentFormLink6() {var queryString 	= 	"";	var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;   MM_openBrWindow('HIV CONSENT FORM FOR BLOOD.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');	  }function openConsentFormLink7() {var queryString 	= 	"";	
var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;   
MM_openBrWindow('INFORMATION FOR PERSONS UNDERGOING PET-CT.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');	  
}function openConsentFormLink8() {var queryString 	= 	"";	var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;   MM_openBrWindow('INFORMED CONSENT FOR USE OF RESTRAINTS.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');	  }function openConsentFormLink9() {var queryString 	= 	"";	
var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;   
MM_openBrWindow('ConsentFormForChemotherapy.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}function openConsentFormLink10() {var queryString 	= 	"";	var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;   MM_openBrWindow('ConsentFormForHighRiskAnaesthesia.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}function openConsentFormLink11() {var queryString 	= 	"";	
var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;   
MM_openBrWindow('ConsentFormForSurgery.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');	  
}function openConsentFormLink12() {var queryString 	= 	"";var patientId		= 	document.getElementById("patientId").value;
				var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;MM_openBrWindow('SpecialConsentForAnteriorResection.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');	  
				}function openConsentFormLink13() {var queryString 	= 	"";	var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;	queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;MM_openBrWindow('ConsentFormForSurgicalProcedure.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}function openConsentFormLink14() {var queryString 	= 	"";	var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;MM_openBrWindow('SpecialConsentForRightHemicolectomySosRightExtendedHemicolectomy.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}
		function openConsentFormLink15() {var queryString 	= 	"";var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId; MM_openBrWindow('SpecialConsentForRevisionCholecystectomy.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}
		function openConsentFormLink16() {var queryString 	= 	"";var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;	queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;MM_openBrWindow('ConsentForSurgicalProcedureStomaClosure.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}
		function openConsentFormLink17() {var queryString 	= 	"";var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;MM_openBrWindow('StomaQuestionnaire.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}
		function openConsentFormLink18() {var queryString 	= 	"";var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;MM_openBrWindow('SpecialConsentForWhipplesSurgery.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}
		function openConsentFormLink19() {var queryString 	= 	"";var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;MM_openBrWindow('Specialconsentforparotidsurgery.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}
		function openConsentFormLink20() {var queryString 	= 	"";var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;MM_openBrWindow('Specialconsentforneckdissection.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}
		function openConsentFormLink21() {var queryString 	= 	"";var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId;MM_openBrWindow('Specialconsentformaxillasurgery.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');	}
		function openConsentFormLink22() {var queryString 	= 	"";var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId; MM_openBrWindow('Specialconsentforlateralskulbaseresection.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}
		function openConsentFormLink23() {var queryString 	= 	"";	var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId; MM_openBrWindow('Specialconsentforthyroidectomy.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}
		function openConsentFormLink24() {var queryString 	= 	"";var patientId		= 	document.getElementById("patientId").value;var episodeId		= 	document.getElementById("episodeId").value;queryString 		= 	queryString +"patientId="+patientId+"&episodeId="+episodeId; MM_openBrWindow('SpecialConsentForTongueSurgery.jsp?'+queryString,'','width=750,height=900,scrollbars=yes');}
		function MM_openBrWindow(theURL,winName,features) {targetWin 			= 	window.open(theURL,winName,features);if(targetWin != null ) {targetWin.focus();}}
	$('#tab42').live('click', function (event) {
    $('#dispImgHolderDet').empty();
    $('#dispImgHolder').empty();
	getMinData();
    });
 function getMinData() {var patientId = encodeURIComponent($('#patientId').val()); var episodeId = encodeURIComponent($('#episodeId').val());
 $.post( "clinicalRecordAjaxAction.do?dispatch=getTheImagedataToFrontend", { patientId: patientId, episodeId: episodeId },
        function (response) {  var responseData;if (typeof response === 'string') {
                try { responseData = JSON.parse(response);} catch (e) { console.error("Error parsing JSON response:", e);return;}
            } else { responseData = response;}
if (responseData.imageFetch && responseData.imageFetch.length > 0) {
                $("#outsideReportTbl").empty();
responseData.imageFetch.forEach((item, index) => {
                    let imageName = item.ClinicalImages; let generatedDate = item.generatedDate;  let imgId = item.getPatientClinicalImagesId;
 var filePath = 'https://<%=ipaddress%>:<%=port%>/PatientClinicalImages/' + encodeURIComponent(imageName);
createThumbNailForDisplayImages(filePath, index, '', generatedDate, imageName, imgId);
         }); $(document).on('click', '.thumbnail', function (e) { e.preventDefault();
                    $(this).css({ 'padding': '15px', 'width': 'auto','height': 'auto'});});
            } else {  console.error("No data found");} },
        "json" ).fail(function (jqXHR, textStatus, errorThrown) {
        console.error("Request failed: " + textStatus + ", " + errorThrown);});}
function createThumbNailForDisplayImages(imag, i, userName, date, imageName, imgId) {
    var fileExtension = imageName.split(".").pop().toLowerCase();
    var thumbnailSrc = 'images/pdf-Icon.png';
    var fullSizeHref;
    if (fileExtension === "pdf") {
        fullSizeHref = imag; 
    } else {  thumbnailSrc = imag; fullSizeHref = imag; 
    } var a = "<div class='dynDiv' id='" + imgId + "'>" +
        "<a class='thumbnail fancybox' rel='lightbox' data-fancybox-type='" + (fileExtension === "pdf" ? "iframe" : "image") + "' href='" + fullSizeHref + "'>" +
        "<img class='img-responsive' alt='" + imageName + "' src='" + thumbnailSrc + "'>" +
        "</a>" +
        "<br /> Date: " + date +
        "<br /><span title='" + imageName + "' class='titleDis'>" + imageName + "</span>" +
        "<div class='addDeletIcon' id='deletIcon' onclick='removeInputField(this, \"" + imageName + "\");'>" +
        "<img src='images/deleteIcon.png' title='Remove'>" +
        "</div>" +
        "</div>";
 $('#dispImgHolder').append(a);
if (fileExtension === "pdf") {
        $('[data-fancybox-type="iframe"]').fancybox({
            type: 'iframe',
            iframe: { css: { width: '80%', height: '80%' } } });  } else {
        $('[data-fancybox-type="image"]').fancybox({  });  } }
function removeInputField(selectedField, imageName){ var confirmABC = confirm("Are you sure to Remove?"); if (confirmABC == true) {selectedField.closest('.dynDiv').remove(); var imgId = selectedField.closest('.dynDiv').id;
$.ajax({ type: "POST",url: "ajaxAction.do?dispatch=deleteclinicalRecordDashBoardImages", data: { imgId: imgId, imageName: imageName }, dataType: "json", success: function (data) { }, error: function (xhr, status, error) {} }); } else { }}
</script><script>function getDeptList(val){document.getElementById('medicalSpeciality').value="";
document.getElementById('consultingDoctor').value="";getDepartmentListFromMedicalDiscipline(val,'medicalSpeciality'); }
function changeDepartmentSelection(val){getMasterTableIdsAndNamesForDeptAndMedDescId(val,'consultingDoctor');}
							</script> </td> </tr> <tr> <td colspan="2"></td> </tr>
												<tr style="display:none;">	<td>Uploaded images</td><td> <img id="tmpImg" name="tmpImg" border="0" src="" alt="image" width="304" height="228"></td></tr>
												<tr><td colspan="2"></td></tr><tr></tr>
												<tr><td colspan="2"><fieldset class="step"><legend>Multiple Images to Upload</legend></fieldset></td></tr>
												<tr><td colspan="2"><a href="#" onClick="openMultipleImagesLink();">Multiple Images Upload</a></td></tr>
												<tr id='imageUplodRowID'><td align="right" colspan="2"> <input type="button" name="imageUploadSave" id="imageUploadSave" value="Save" />  </td></tr></table></form></div>
									<script type="text/javascript">tabPane = new WebFXTabPane( document.getElementById( "upload-page2" ), true );</script>
									<div class="tab-page" id="upload-page2" ><h2 id="tab42" class="tab">Display Images</h2>
										<div id="left"><div><table width='100%'><tr>
											<td width='100%' id="dispImgHolder"class='gallery uploaddisp'></td></tr></table></div>
											<div class="s-bg1"></div>
											<div class="modal1"><a href="" class="close"></a><img class="enlarged-img"><span class="image-title"></span></div>
											<span class="loader"><img src="images/loader.gif" alt="Loading..."></span>
										</div></div>	</div></div></div>
						<div id="generalInstruction"><script>
								function ipInstReArangeId(num){
									$('#ipstartDate'+num).datepicker("destroy");
									$('#ipendDate'+num).datepicker("destroy");
								}
								function ipInstDynCalendar(num){
									$('#ipstartDate'+num).datepicker({
										minDate:0,
										dateFormat: 'dd/mm/yy',
									});
									$('#ipendDate'+num).datepicker({
										minDate:0,
										dateFormat: 'dd/mm/yy',
									});
								}
								function addRowToIPInstTable() {
									var flag=false;if(document.getElementById('ipInstruction').value == ""){alert("Select Instruction to nurse");flag = true;}
									if (document.getElementById('ipinsttablelength').value>=1) {var a=document.getElementById('ipinsttablelength').value;
										var b;for(b=1;b<=a;b++) {if(document.getElementById('hipInstructions'+b) !=null && (document.getElementById('hipInstructions'+b).value) == (document.getElementById('ipInstruction').value) ) {
												alert('Record Already there, Update that Record');flag=true; return;}}}
									var mlastRow=document.getElementById('tblIPInst').rows.length-1;var aRow1 = document.getElementById('txtRow1'+mlastRow);
									var tbl = document.getElementById('tblIPInst');var lastRow = tbl.rows.length;var iteration = lastRow;var row = tbl.insertRow(lastRow);
									if (flag!=true) {
										
										if(lastRow ==0)$(row).addClass('hder');
										var flag="flase";if(mlastRow==-1) {
											var cell0 = row.insertCell(0);var textNode = document.createTextNode('S.No.');cell0.appendChild(textNode);
											var cell1 = row.insertCell(1);var textNode = document.createTextNode('Services');cell1.appendChild(textNode);
											var cell311 = row.insertCell(2);var textNode = document.createTextNode('Item Name');cell311.appendChild(textNode); 
											var cell3 = row.insertCell(3);var textNode = document.createTextNode('Instructions');cell3.appendChild(textNode); 
											var cell51 = row.insertCell(4);var textNode = document.createTextNode('ROA');cell51.appendChild(textNode);
											var cell32 = row.insertCell(5);var textNode = document.createTextNode('Dosage');cell32.appendChild(textNode); 
											var cell4 = row.insertCell(6);var textNode = document.createTextNode('Interval(in hrs)');cell4.appendChild(textNode);
											var cell5 = row.insertCell(7);var textNode = document.createTextNode('Start Date');cell5.appendChild(textNode);
											var cell6 = row.insertCell(8);var textNode = document.createTextNode('End Date');cell6.appendChild(textNode);
											var cell7 = row.insertCell(9);var textNode = document.createTextNode('Description');cell7.appendChild(textNode);
											var cell9 = row.insertCell(10);var textNode = document.createTextNode('Remove');cell9.appendChild(textNode);
											var iteration = 1;var row = tbl.insertRow(1);mlastRow=0;
										}document.getElementById('ipinsttablelength').value=iteration;
										if(mlastRow>=0) {
											var cell0 = row.insertCell(0);var el0=document.createElement("div");el0.id="ipSno"+iteration;el0.name="ipSno"+iteration;
											var textNode = document.createTextNode(iteration);el0.appendChild(textNode);cell0.appendChild(el0);var cell2 = row.insertCell(1);
											var el2h = document.createElement('input');el2h.type = 'hidden';el2h.name = 'hipInstructions' + iteration;el2h.id = 'hipInstructions' + iteration;
											el2h.value = document.getElementById('ipInstruction').value;var el2 = document.createElement('input');el2.type = 'text';
											el2.name = 'ipInstructions' + iteration;el2.id = 'ipInstructions' + iteration;el2.setAttribute('readonly','readonly');
											el2.style='font-weight:bold';el2.size = 15;el2.disabled=true;el2.value=document.getElementById("ipInstruction").options[document.getElementById('ipInstruction').selectedIndex].text;
											cell2.appendChild(el2);cell2.appendChild(el2h);
											var cell31 = row.insertCell(2);if(document.getElementById("ipInstruction").value!="102" && document.getElementById("ipInstruction").value!="1096"){
											var el31 = document.createElement('select');el31.name = 'itemName' + iteration;el31.id = 'itemName' + iteration;
											var objOption 	= 	document.createElement('option') ;objOption.text="Select";objOption.value	=	"";
											el31.options.add(objOption)	
											const ipValue = document.getElementById("ipInstruction").value;
											if (["41","42","43","44","45","46","47","48","49","50",
											"80","81","82","83","84","85","86","87","88","89","90"].includes(ipValue)) {
											<% 	try {
												Hashtable ht		=	util.getPharmacyListBasedOnFormOfDosage();
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String id			=	"";String desc			=	"";
												for(int i=0;i<listOfIds.size();i++) {
													id 				= 	listOfIds.get(i).toString();desc 			= 	ht.get(id).toString();	  %>
													var objOption1 	= 	document.createElement('option') ;objOption1.text	=	"<%=desc%>"; 
													objOption1.value=	"<%=id%>";
													el31.options.add(objOption1) ;	
										<% 		} 
											} catch (Exception e) {
												e.printStackTrace();
											} 	%> }
											cell31.appendChild(el31);
											}else{
											var el3a = document.createElement('input');el3a.type = 'text';el3a.name = 'itemNamee' + iteration;el3a.id = 'itemNamee' + iteration;
											el3a.readOnly	=	true;var el3ab = document.createElement('input');el3ab.type = 'hidden';el3ab.name = 'itemId' + iteration;
											el3ab.id = 'itemId' + iteration;el3ab.readOnly	=	true;var el3b = document.createElement('input');
											el3b.type = 'button';cell31.style.display='inline-flex';el3b.value= '...';el3b.onclick= function(){MM_openBrWindow3('generalServicesSFS.jsp?lno='+iteration,'123','width=800,height=400')};
											cell31.appendChild(el3a);cell31.appendChild(el3ab);cell31.appendChild(el3b);}
											var cell4 = row.insertCell(3);var el4 = document.createElement('select');el4.name = 'genInstructions' + iteration;
											el4.id = 'genInstructions' + iteration;var objOption0 = document.createElement('option');objOption0.text="Select"; 
											objOption0.value="";el4.options.add(objOption0);var objOption1 = document.createElement('option');
											objOption1.text="ANKLE-LEFT"; objOption1.value="ANKLE-LEFT";el4.options.add(objOption1)
							                var objOption2 = document.createElement('option');objOption2.text="ARM-LEFT";objOption2.value="ARM-LEFT";el4.options.add(objOption2)
							                var objOption3 = document.createElement('option');objOption3.text="ARM-RIGHT";objOption3.value="ARM-RIGHT";el4.options.add(objOption3)
							                var objOption4 = document.createElement('option');objOption4.text="CERVICAL";objOption4.value="CERVICAL";el4.options.add(objOption4)
							                var objOption5 = document.createElement('option');objOption5.text="ELBOW-LEFT";objOption5.value="ELBOW-LEFT";el4.options.add(objOption5)
							                var objOption6 = document.createElement('option');objOption6.text="ELBOW-RIGHT";objOption6.value="ELBOW-RIGHT";el4.options.add(objOption6)
							                var objOption7 = document.createElement('option');objOption7.text="FACIAL";objOption7.value="FACIAL";el4.options.add(objOption7)
							                var objOption8 = document.createElement('option');objOption8.text="FOOT-LEFT";objOption8.value="FOOT-LEFT";el4.options.add(objOption8);
											var objOption9 = document.createElement('option');objOption9.text="FOOT-RIGHT";objOption9.value="FOOT-RIGHT";el4.options.add(objOption9);
											var objOption10 = document.createElement('option');objOption10.text="FOREARM-LEFT";objOption10.value="FOREARM-LEFT";el4.options.add(objOption10);
											var objOption11 = document.createElement('option');objOption11.text="FOREARM-RIGHT";objOption11.value="FOREARM-RIGHT";el4.options.add(objOption11);
											var objOption12 = document.createElement('option');objOption12.text="GLUTEAL REGION-LEFT";objOption12.value="GLUTEAL REGION-LEFT";el4.options.add(objOption12);
											var objOption13 = document.createElement('option');objOption13.text="GLUTEAL REGION-RIGHT";objOption13.value="GLUTEAL REGION-RIGHT";el4.options.add(objOption13);
											var objOption14 = document.createElement('option');objOption14.text="HAND-LEFT";objOption14.value="HAND-LEFT";el4.options.add(objOption14);
											var objOption15 = document.createElement('option');objOption15.text="HAND-RIGHT";objOption15.value="HAND-RIGHT";el4.options.add(objOption15);
											var objOption16 = document.createElement('option');objOption16.text="HIP-LEFT";objOption16.value="HIP-LEFT";el4.options.add(objOption16);
											var objOption17 = document.createElement('option');objOption17.text="HIP-RIGHT";objOption17.value="HIP-RIGHT";el4.options.add(objOption17);
											var objOption18 = document.createElement('option');objOption18.text="KNEE-LEFT";objOption18.value="KNEE-LEFT";el4.options.add(objOption18);
											var objOption19 = document.createElement('option');objOption19.text="KNEE-RIGHT";objOption19.value="KNEE-RIGHT";el4.options.add(objOption19);
											var objOption20 = document.createElement('option');objOption20.text="LEG-LEFT";objOption20.value="LEG-LEFT";el4.options.add(objOption20);
											var objOption21 = document.createElement('option');objOption21.text="LEG-RIGHT";objOption21.value="LEG-RIGHT";el4.options.add(objOption21);
											var objOption22 = document.createElement('option');objOption22.text="LUMBO_SACRAL";objOption22.value="LUMBO_SACRAL";el4.options.add(objOption22);
											var objOption23 = document.createElement('option');objOption23.text="SHOULDER-LEFT";objOption23.value="SHOULDER-LEFT";el4.options.add(objOption23);
											var objOption24 = document.createElement('option');objOption24.text="SHOULDER-RIGHT";objOption24.value="SHOULDER-RIGHT";el4.options.add(objOption24);
											var objOption25 = document.createElement('option');objOption25.text="STAT";objOption25.value="STAT";el4.options.add(objOption25);
											var objOption26 = document.createElement('option');objOption26.text="THIGH-LEFT";objOption26.value="THIGH-LEFT";el4.options.add(objOption26);
											var objOption27 = document.createElement('option');objOption27.text="THIGH-RIGHT";objOption27.value="THIGH-RIGHT";el4.options.add(objOption27);
											var objOption28 = document.createElement('option');objOption28.text="THORACO_LUMBAR";objOption28.value="THORACO_LUMBAR";el4.options.add(objOption28);
											var objOption29 = document.createElement('option');objOption29.text="WRIST-LEFT";objOption29.value="WRIST-LEFT";el4.options.add(objOption29);
											var objOption30 = document.createElement('option');objOption30.text="WRIST-RIGHT";objOption30.value="WRIST-RIGHT";el4.options.add(objOption30);
											cell4.appendChild(el4);
											var cell41 = row.insertCell(4);var el419 = document.createElement('select');el419.name = 'routeOfAdmin' + iteration;el419.id = 'routeOfAdmin' + iteration;
											var objOption0 = document.createElement('option');objOption0.text="Select";objOption0.value="";el419.options.add(objOption0);
											var objOption1 = document.createElement('option');objOption1.text="DEEP IM";objOption1.value="DEEP IM";el419.options.add(objOption1);
											var objOption2 = document.createElement('option');objOption2.text="DEEP IM AID";objOption2.value="DEEP IM AID";el419.options.add(objOption2);
											var objOption3 = document.createElement('option');objOption3.text="DEEP IM DELTOIDE";objOption3.value="DEEP IM DELTOIDE";el419.options.add(objOption3);
											var objOption4 = document.createElement('option');objOption4.text="DEEP IM AFTER TEST";objOption4.value="DEEP IM AFTERTEST";el419.options.add(objOption4);
											var objOption5 = document.createElement('option');objOption5.text="IM";objOption5.value="IM";el419.options.add(objOption5)
											var objOption6 = document.createElement('option');objOption6.text="IV";objOption6.value="IV";el419.options.add(objOption6);
											var objOption7 = document.createElement('option');objOption7.text="INTRAARTICULAR";objOption7.value="INTRAARTICULAR";el419.options.add(objOption7);
											var objOption8 = document.createElement('option');objOption8.text="INTRA-DERMAL";objOption8.value="INTRA-DERMAL";el419.options.add(objOption8)
											var objOption9 = document.createElement('option');objOption9.text="INTRA-MUSCULAR";objOption9.value="INTRA-MUSCULAR";el419.options.add(objOption9)
											var objOption10 = document.createElement('option');objOption10.text="I.M,AFTER SKIN TEST";objOption10.value="I.M,AFTER SKIN TEST";el419.options.add(objOption10)
											var objOption11 = document.createElement('option');objOption11.text="LOCAL";objOption11.value="LOCAL";el419.options.add(objOption11)
							                var objOption12 = document.createElement('option');objOption12.text="ORAL";objOption12.value="ORAL";el419.options.add(objOption12)
											var objOption13 = document.createElement('option');objOption13.text="PR";objOption13.value="PR";el419.options.add(objOption13);
							                var objOption14 = document.createElement('option');objOption14.text="SC";objOption14.value="SC";el419.options.add(objOption14)
											var objOption15 = document.createElement('option');objOption15.text="SLOW IV";objOption15.value="SLOW IV";el419.options.add(objOption15);cell41.appendChild(el419); 
											var cell42 = row.insertCell(5);var el81 = document.createElement('textarea');el81.name = 'instDosage' + iteration;el81.id = 'instDosage' + iteration;
											el81.style.width ='178px';el81.style.height= '17px';el81.style.overflow="auto";el81.setAttribute('class','input_field_color');el81.cols= 8;el81.maxLength=100;
											el81.style.overflow="auto";cell42.appendChild(el81);var cell5 = row.insertCell(6);var el5 = document.createElement('select');el5.name = 'interval' + iteration;
											el5.id = 'interval' + iteration;el5.setAttribute('class','input_field_color');
											var objOption0 = document.createElement('option');objOption0.text="24 (Once in a day)";objOption0.value=24;el5.options.add(objOption0)
							                var objOption1 = document.createElement('option');objOption1.text="12 (Twice in a day)";objOption1.value=12;el5.options.add(objOption1)
							                var objOption2 = document.createElement('option');objOption2.text="8 (Thrice in a day)";objOption2.value=8;el5.options.add(objOption2)
							                var objOption3 = document.createElement('option');objOption3.text="6 (Four times a day)";objOption3.value=6;el5.options.add(objOption3)
							                var objOption4 = document.createElement('option');objOption4.text="4 (Six times a day)";objOption4.value=4;el5.options.add(objOption4)
							                var objOption5 = document.createElement('option');objOption5.text="3 (Eight times a day)";objOption5.value=3;el5.options.add(objOption5)
							                var objOption6 = document.createElement('option');objOption6.text="2 (Twevle times a day)";objOption6.value=2;el5.options.add(objOption6)
							                var objOption7 = document.createElement('option');objOption7.text="1 (Twenty four times a day)";objOption7.value=1;el5.options.add(objOption7);
											cell5.appendChild(el5);var cell6 = row.insertCell(7);var today = new Date();var dd = String(today.getDate()).padStart(2, '0');
											var mm = String(today.getMonth() + 1).padStart(2, '0');var yyyy = today.getFullYear();today = dd + '/' + mm + '/' + yyyy;
											var el6 = document.createElement('input');el6.name = 'ipstartDate' + iteration;el6.id = 'ipstartDate' + iteration;
											el6.value = today;el6.setAttribute('readonly','readonly');el6.setAttribute('class','input_field_medium validate[required,custom[custdate],future[now],past[#ipendDate'+iteration+'],maxSize[10]] text-input datepicker ');
											el6.type = 'text';cell6.appendChild(el6);el6.onkeydown = function(event) { if (event.key === "Enter" || event.keyCode === 13) {  event.preventDefault();}};
											var cell7 = row.insertCell(8);var el7 = document.createElement('input');
											el7.name = 'ipendDate' + iteration;el7.id = 'ipendDate' + iteration;el7.value 	= 	today;el7.setAttribute('readonly','readonly');el7.setAttribute('class','input_field_medium validate[required,custom[custdate],future[now],maxSize[10]] text-input datepicker ');
											el7.type = 'text';cell7.appendChild(el7);el7.onkeydown = function(event) { if (event.key === "Enter" || event.keyCode === 13) {  event.preventDefault();}};var cell8 = row.insertCell(9);
											var el8 = document.createElement('textarea');el8.name = 'ipdescription' + iteration;el8.id = 'ipdescription' + iteration;
											el8.style.width ='178px';el8.style.height= '17px';el8.style.overflow="auto";el8.setAttribute('class','input_field_color');el8.cols= 8;
											el8.maxLength=100;el8.style.overflow="auto";cell8.appendChild(el8);
											var cell9 = row.insertCell(10);var el9 = document.createElement('img');el9.name = 'ipInstDel' + iteration;el9.id = 'ipInstDel' + iteration;
											el9.src="images/delete.png";el9.onclick = function(){deleteRecordFromIPInstTable(iteration)};cell9.appendChild(el9);
										}$("select[name='ipInstruction'] option[value='']").attr("selected", true);
										ipInstDynCalendar(iteration);
									}
									$("#patientHistory").validationEngine();
								}
								function MM_openBrWindow3(theURL,winName,features) {targetWin = window.open(theURL,winName,features);targetWin.focus();}
								$('#instructionSave').live('click', function (event) {
									flag= false; validationflag= false;
                                   	var validationflag = $("#genInstructionForm").validationEngine('validate');
									if(document.getElementById('ipinsttablelength').value!=0){
                                      var tablen = document.getElementById('ipinsttablelength').value;
                                        for(var i=1;i<=tablen ;i++){
											if(document.getElementById('ipstartDate'+i)!=null&&document.getElementById('ipstartDate'+i).value!=""){flag=true;}else{alert("Please Select Start Date");  return false;}
									        if(document.getElementById('ipendDate'+i)!=null&&document.getElementById('ipendDate'+i).value!=""){flag=true;}else{alert("Please Select End Date");  return false;}
											if(document.getElementById('interval'+i)!=null&&document.getElementById('interval'+i).value!=0){flag=true; }else{alert("Select the Interval");  return false;}
										}if(flag && validationflag){
											document.getElementById('instructionSave').disabled	= true;
										    var patId=document.getElementById('patientId').value;var epdId=document.getElementById('episodeId').value;var tatId=document.getElementById('tatId').value;	
											var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveGeneralInstructionData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId,$( "#genInstructionForm" ).serialize(), {type: "data",success: function (data) {	}	})
															.done(function(responseText) { 
																jQuery.blockUI( { 
																	theme:     true, 
																	title:    'Order Save', 
																	message:  responseText, 
																	timeout:   2000 
																});
																$('#tblIPInst').empty();
																$("#ipinsttablelength").val("");
																$('#genInstructionForm')[0].reset();
																genInstructionsSearch();
																document.getElementById('instructionSave').disabled	=	false;
															}) 
									}
									}else{
                                      jQuery.blockUI( { theme:     true, title:    'Order Save', message:  "Add at least one row", 
																	timeout:   2000 });
                                   }
								});
								$('#generalInstructionId').live('click', function (event) {genInstructionsSearch();});
							</script>
							General Instructions
							<form name="genInstructionForm" id="genInstructionForm">
								<div id="container"><div id="demo_jui"><table id="genInstructionDetails" class="display" width="100%">
											<thead><tr><th width="10%">Encounter Id</th><th width="10%">Services</th><th width="10%">Item Name</th><th width="10%">Instructions</th><th width="10%">ROA</th><th width="10%">Dosage</th><th>Interval(in hrs)</th><th>Start Date</th><th>End Date</th><th width="10%">Description</th><th width="10%">Instructed by</th><th width="15%">Instructed Date</th><th width="15%">Instructed Id</th><th>Remove</th></tr></thead>
											<tbody> </tbody></table></div></div>
								<table width="100%" border="0">	<tr><td ><fieldset class="step"><legend>General Instructions</legend></fieldset></td></tr>
									<tr><td width="100%"><table width="100%">	<tr><td width="20%" align="right">General Instructions to nurse</td>
													<td width="80%" ><select name="ipInstruction" id="ipInstruction" ><option selected value="">Select</option>
			<% 												try{
																Hashtable ht		= 	util.getIpInstructionListBasedOnEpdType(epForm.getEpisodeType());
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();
																		if(deptId == id) {  %>
																			<option value="<%=id%>" selected="selected"> <%=desc%></option>
			<%															} else {  %>
																			<option value="<%=id%>" > <%=desc%></option>
			<%															}
																	} 
																}
															} catch (Exception e) {
																e.printStackTrace();
															}	%>
														</select> &nbsp;<input type="button" name="add" value="Add" onclick="addRowToIPInstTable();"/>
													</td></tr></table></td></tr>
									<tr><td> <table class="odd" id="tblIPInst" border="0" width="100%"></table>
											<input type="hidden" name="ipinsttablelength" id="ipinsttablelength" />
										</td></tr>
									<tr id='instructionRowID'>
										<td align="right"> 
											<input type="button" name="instructionSave" id="instructionSave" value="Save" />  
										</td></tr>
								</table>
							</form>
						</div>
						<div id="recordDiagnosis">
							<script>
								function openProDiagSFS(){
									var url='ICDSearchSFS.jsp?purpose=proDiag';
									window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
								}
								function openFinDiagSFS(){
									var url='ICDSearchSFS.jsp?purpose=finDiag';
									window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
								}
								function GetICDValueFromChild(id,purpose,code,desc) {
									if(purpose=="famHis"){
										document.getElementById("familyHistoryID").value=id;
										document.getElementById("familyHistory").value=code;
									} if(purpose  =="proDiag"){
										addRowToProvisionalTable(id,code+":"+desc,"");
									} if(purpose  =="finDiag"){
										addRowToFinalTable(id,code+":"+desc,"");
									} if(purpose  =="drugs"){
										document.getElementById("drugsID").value=id;
										document.getElementById("drugs").value=id;
									}
								}
								$('#recordDiagnosisId').live('click', function (event) {
									diagnosisSearch();
									addICDLOAD('<%=user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId()%>');
									getDiagnosisWhileLoad();
									if(document.getElementById('provisionaltablelength').value == "" || parseInt(document.getElementById('provisionaltablelength').value)<1){
										document.getElementById('icd0').checked=true;
										moveOptionsToPD();
									}
								});
var targetWin = null;  $('#TnmId').live('click', function (event) {if (targetWin && !targetWin.closed) { targetWin.focus(); } else { var url = 'tnm.do?dispatch=fetch&patientId=' + document.getElementById('patientId').value +  '&episodeId=' + document.getElementById('episodeId').value +  '&epdType=' + document.getElementById('episodeType').value +  '&encounterStat=' + document.getElementById('encounterStatus').value; targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');  } });
                                   $('#DietNotesId').live('click', function (event) {
									var url='DietSummaryCli.do?dispatch=fetch&patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
									var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
								});	
								$('#patorgansId').live('click', function (event) {
									var url='PatientOrgans.do?dispatch=fetch&patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&payrCategory='+document.getElementById("payrCategory").innerHTML;
									var targetWin = window.open(url,'_blank',"toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes,width=1300,height=650;");
								});
								$('#diagnosisSave').live('click', function (event) {
									document.getElementById("diagnosisSave").disabled = true;
									var patId=document.getElementById('patientId').value;
									var epdId=document.getElementById('episodeId').value;
									var tatId=document.getElementById('tatId').value;	
										var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveDiagnosisData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId,$( "#diagnosisSaveForm" ).serialize(), {type: "data",success: function (data) {	}	})
															.done(function(responseText) { 
																alert(responseText);
																$('#tblProvisional').empty();
																$('#tblFinal').empty();
																$("#provisionaltablelength").val("");
																$("#finaltablelength").val("");
																$('#diagnosisSaveForm')[0].reset();
																document.getElementById("diagnosisSave").disabled = false;
																diagnosisSearch();
																getActiveProblems();
																addICDLOAD('<%=user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId()%>');
																getDiagnosisWhileLoad();
															}) 
								});
								function moveOptionsToPD(){
									var x=document.getElementById("icdTableLen").value;
									for (var i = 0; i <= x; i++) {
										if(document.getElementById("icd"+i).checked){
											addRowToProvisionalTable(document.getElementById("icd"+i).value,document.getElementById("icdLong"+i).innerHTML,"");
										}
									}
								}
								function moveOptionsToFD(){
									var x=document.getElementById("icdTableLen").value;
									for (var i = 0; i <= x; i++) {
										if(document.getElementById("icd"+i).checked){
											addRowToFinalTable(document.getElementById("icd"+i).value,document.getElementById("icdLong"+i).innerHTML,"");
										}
									}
								}
								function favICDCodeClick(){
									if(document.getElementById('favICDCheck').checked){
										getICDCodesFromFavourites(document.getElementById('favUser').value,'diagnosis');
									}else{
										addICDLOAD('<%=user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId()%>');
									}
								}
								function copyFromProvisionalDiag(){
									var len	=	document.getElementById("provisionaltablelength").value;
									for(var i=1;i<=len;i++){
										var ids		=	document.getElementById("hprovisionalDiagnosiss"+i).value;
										var text	=	document.getElementById("provisionalDiagnosiss"+i).innerHTML;
										var desc	=	document.getElementById("pddescriptionn"+i).value;
										addRowToFinalTable(ids,text,desc);
									}
								}
								var xhr;
								function getFromICDAjax(){
									if(xhr && xhr.readystate != 4){
										xhr.abort(); }
									$('#icdTable').empty();
									addRowToICDTable('others','Others');
									xhr	=	$.ajax({
												type: "GET",
												url: "ajaxAction.do?dispatch=getICDCodeFromAjax&searchString="+document.getElementById("icdAjax").value+"&deptId="+'<%=user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId()%>',
												dataType:"json",
												beforeSend: function(){
													$('#icdAjax').addClass('ui-autocomplete-loading');
												},
												complete: function(){
													$('#icdAjax').removeClass('ui-autocomplete-loading');
												},
												success: function(data){
													if(data.Messages.length){
														$.each(data.Messages, function(i,data){
															addRowToICDTable(data.icdID,data.icdCode+":"+data.icdDesc);
														});
													}
												}
											});
								}
								function addRowToICDTable(ids,desc){
									var tbl = document.getElementById('icdTable');
									var lastRow = tbl.rows.length;
									var iteration = lastRow;
									var row = tbl.insertRow(lastRow);
									var cell01 	= 	row.insertCell(0);
									cell01.style=	"width:1%";
									var el01 	= 	document.createElement('input');
									el01.type 	= 	'checkbox';
									el01.name 	= 	'icd' + iteration;
									el01.id 	= 	'icd' + iteration;
									el01.value	=	ids;
									cell01.appendChild(el01);
									var cell1 = row.insertCell(1);
									var el1=document.createElement("div");
									el1.id="icdLong"+iteration;
									el1.name="icdLong"+iteration;
									var textNode = document.createTextNode(desc);
									el1.appendChild(textNode);
									cell1.appendChild(el1);
									document.getElementById("icdTableLen").value	=	iteration;
								}
							</script>
							<form id="diagnosisSaveForm" name="diagnosisSaveForm">
								<div id="container"><div id="demo_jui"><table id="diagnosisDetails" class="display" width="100%">
											<thead><tr><th></th><th>Id</th><th>Encounter Id</th><th>Diagnosis</th><th>Description</th><th>Diagnosis Type</th><th>Diagnosis Id</th><th>Recorded By</th><th>Recorded Date</th></tr></thead>	<tbody> </tbody></table></div></div>
								<table width="100%" border="0">
									<tr><td width="32%" valign="top"> 
											<table><tr><td><table width="100%">
															<tr><td align="left">
																<input type="checkbox" id="favICDCheck" name="favICDCheck" onclick="favICDCodeClick()"/>From Favourites
																</td>
																<td align="right">
																	<input type="text" id="icdAjax" name="icdAjax" onkeyup="getFromICDAjax()" />
																</td></tr>
														</table></td></tr>
												<tr><td><div id="icdTableStyle"><table id="icdTable" width="100%"></table><input type="hidden" id="icdTableLen"></div>
													</td>
												</tr></table></td>
										<td width="50px" valign="top">
											<table border="0" cellspacing="0" cellpadding="0" style="border-spacing: 0 14em;">
												<tr><td class="leftcurvebtn">&nbsp;</td>
													<td><input type="button" value="&nbsp;&gt;&nbsp;" class="middlebtn" onclick="moveOptionsToPD();"  />																					
													</td>
													<td class="rightcurvebtn"></td></tr>
												<br/>																		
												<tr><td class="leftcurvebtn">&nbsp;</td>
													<td><input type="button" value="&nbsp;&gt;&nbsp;" class="middlebtn" onclick="moveOptionsToFD();" /></td>
													<td class="rightcurvebtn"></td>
												</tr></table></td>
										<td align="left" valign="top">
										<div xmlns="" class="codeSnippetContainer" id="code-snippet-2">
                              <div class="codeSnippetContainerTabs">
                                <div dir="ltr" class="codeSnippetContainerTabSingle"><a>Provisional Diagnosis</a><a id="afocus" href="javascript:openProDiagSFS(); "><img border="0" src="images/icon_sfs.gif" class="icon"></a></div>
                              </div>
                              <div class="codeSnippetContainerCodeContainer">
                                <div dir="ltr" class="codeSnippetContainerCode" id="CodeSnippetContainerCode_e04f7d09-29ba-4f80-a837-0be52cc5b827">
                                  <div style="color:Black; height:365px" id="ccStyle">
                                   <table id="tblProvisional" name="tblProvisional" border="0" width="100%" ></table>
									<input type="hidden" id="provisionaltablelength" name="provisionaltablelength"/>
                                    <input type="hidden" id="chiefComplaintTblLen" name="chiefComplaintTblLen"/></div></div>  </div></div>
							<div xmlns="" class="codeSnippetContainer" id="code-snippet-2"> <div class="codeSnippetContainerTabs">
                                <div dir="ltr" class="codeSnippetContainerTabSingle"><a>Final Diagnosis</a><a id="afocus" href="javascript:openFinDiagSFS(); "><img border="0" src="images/icon_sfs.gif" class="icon"></a></div>
                              </div>
                              <div class="codeSnippetContainerCodeContainer">
                                <div dir="ltr" class="codeSnippetContainerCode" id="CodeSnippetContainerCode_e04f7d09-29ba-4f80-a837-0be52cc5b827">
                                  <div style="color:Black; height:365px" id="hisIllnessStyle">
                                   <table id="tblFinal" name="tblFinal" border="0" width="100%"></table><input type="hidden" id="finaltablelength" name="finaltablelength"/> </div></div>  </div>
                            </div></td></tr><tr id='diagnosisRowID'><td align="right" colspan="3"> <input type="button" name="diagnosisSave" id="diagnosisSave" value="save" /> </td></tr></table></form></div>
						<div id="recordProcedure"><script>
								function openProcedureSFS(){
									var url='procedureSearchSFS.jsp';
									window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
								}
								function getCptValueFromChild(id,desc) {
									document.getElementById('procedure').value=id;
									document.getElementById('procedureId').value=id;
									document.getElementById('procedureDesc').value=desc;
								}
								var procedureTable;
								function procedureSearch(){
									var patId=document.getElementById('patientId').value;
									var procedureTable1 = $("#procedureDetails").dataTable();
									procedureTable1.fnDestroy();
									procedureTable	=	$("#procedureDetails").dataTable( {
										"bServerSide": true,
										"sAjaxSource": "clinicalSearchAction.do?dispatch=searchProcedure&patientId="+patId,
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										"aLengthMenu": [[5,10,25,50,100], [5,10,25,50,100]],
										"iDisplayLength": 5,
										aoColumnDefs  : [
										{
											"bUseRendered": false,
											"fnRender" : function ( oObj ) {
												return '<input type="checkbox" value='+ oObj.aData +'> ';
											},
											sClass: 'center', 
											"aTargets": [ 0 ],
											bVisible:false
										}],
										"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', procedureTable.fnGetNodes()).attr('checked',this.checked);});}
									});
								}
								$('#recordProcedureId').live('click', function (event) {
									procedureSearch();
									if(document.getElementById("proceduretablelength").value>0){
									}else{
									}
								});
								$('#procedureSave').live('click', function (event) {
									document.getElementById("procedureSave").disabled = true;
									var patId=document.getElementById('patientId').value;
									var epdId=document.getElementById('episodeId').value;
									var tatId=document.getElementById('tatId').value;		
										var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveProcedureData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId,$( "#procedureSaveForm" ).serialize(), {type: "data",success: function (data) {	}	})
															.done(function(responseText) { 
																getProcedureDetails();
																jQuery.blockUI( { 
																	theme:     true, 
																	title:    'Order Save', 
																	message:  responseText, 
																	timeout:   2000 
																});
																$('#tblProcedure').empty();
																$("#proceduretablelength").val("");
																$('#procedureSaveForm')[0].reset();
																document.getElementById("procedureSave").disabled = false;
																procedureSearch();
															}) 
								});
								 function functionsendemail() {
									$('input:checked', procedureTable.fnGetNodes()).each(function(i){
										   $(this).closest('tr').find(':input').each(function(i, input){
												var data=$(input).val();
												var da=data.split(",");
											});
									});
								} 
							</script>
							<form id="procedureSaveForm" name="procedureSaveForm"><div id="container"><div id="demo_jui">
										<table id="procedureDetails" class="display" width="100%">
											<thead><tr><th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
													<th>Encounter Id</th><th>CPT Code</th><th>Description</th><th>Date Of Procedure</th>
													<th>Recorded By</th><th>Recorded Date</th>
												</tr></thead>	<tbody> </tbody></table></div></div>
								<table width="100%" border="0"><tr><td ><fieldset class="step"><legend>Record Procedure</legend></fieldset></td></tr>
									<tr><td width="100%" valign="top">
											<table width="100%" border="0">
												<tr><td align="left" valign="top" width="10%">Procedures</td>
													<td valign="top" width="30%">
														<input type="text" name="procedure" id="procedure" size="10" readonly="readonly" class="input_field_medium"/>
														<input type="hidden" id="procedureId" name="procedureId"/>
														<input type="hidden" id="procedureDesc" name="procedureDesc"/>
														<a id="afocus" href="javascript:openProcedureSFS(); ">
															<img border="0" src="images/icon_sfs.gif" class="icon">
														</a>													
														<input type="button" name="add" value="Add" onclick="addRowToProcedureTable();"/>
													</td>
													<td width="6%" valign="top">Free Text</td>
													<td width="55%" valign="top"><textarea name="procedureTextDesc" id="procedureTextDesc" cols="65" rows="3"  ></textarea><input type="button" name="add" value="Add" onclick="addRowToProcedureTable();"/></td>
												</tr></table></td></tr>
									<tr><td> <table class="odd" id="tblProcedure" border="0" width="100%"></table>
											<input type="hidden" name="proceduretablelength" id="proceduretablelength" /></td></tr>
									<tr id='procedureRowID'><td align="right"><input type="button" name="procedureSave" id="procedureSave" value="Save" />  
										</td></tr></table></form></div>
						<script>
						$('#fromSpecialityBtn').live('click', function (event) {document.getElementById('fromSpecialityName').value="";document.getElementById('fromSpecialityName').readOnly=false;document.getElementById('fromDoctorName').value="";document.getElementById('fromDoctorName').readOnly=false;
						
						});
						$('#fromDoctorBtn').live('click', function (event) {document.getElementById('fromDoctorName').value="";document.getElementById('fromDoctorName').readOnly=false;});
						$('#fromMedicalDisciplineBtn').live('click', function (event) {document.getElementById('fromMedicalDiscipline').value="";document.getElementById('fromSpecialityName').value="";document.getElementById('fromDoctorName').value="";document.getElementById('fromMedicalDiscipline').readOnly=false;document.getElementById('fromDoctorName').readOnly=false;document.getElementById('fromSpecialityName').readOnly=false;
						});
						$('#toMedicalDisciplineBtn').live('click', function (event) {document.getElementById('toMedicalDiscipline').value="";document.getElementById('toSpecialityName').value="";document.getElementById('toDoctorName').value="";document.getElementById('toMedicalDiscipline').readOnly=false;document.getElementById('toDoctorName').readOnly=false;document.getElementById('toSpecialityName').readOnly=false;
							
						});
						$('#toSpecialityBtn').live('click', function (event) {document.getElementById('toSpecialityName').value="";document.getElementById('toSpecialityName').readOnly=false;document.getElementById('toDoctorName').value="";document.getElementById('toDoctorName').readOnly=false;
							
						});
						$('#toDoctorBtn').live('click', function (event) {document.getElementById('toDoctorName').value="";document.getElementById('toDoctorName').readOnly=false;});
						
							
							$('#InvetigationDetUpdate').live('click', function (event) {
								var flag = $("#investigationDetailsForm").validationEngine('validate');
								if(flag){
									externalReferenceValidation();
									if(document.getElementById('toInfo').value!="" && document.getElementById('hospitalName').value!=""
										&& (document.getElementById('forAdmission').checked == true 
												|| document.getElementById('splAdvice').checked == true
												|| document.getElementById('investigation').checked == true)){
										document.getElementById("InvetigationDetUpdate").disabled = true;
										var patId=document.getElementById('patientId').value;
										var epdId=document.getElementById('episodeId').value;
										var extRefId=document.getElementById("extRefId").value;
											 var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=editExternalReferral&patientId="+patId+"&episodeId="+epdId+"&extRefId="+extRefId+"&toInfo="+document.getElementById("toInfo").value+"&hospitalName="+
													 document.getElementById("hospitalName").value+"&referralReason="+document.getElementById("referralReason").value+"&nameForInvetigation="+
													 document.getElementById("nameForInvetigation").value+"&ageForInvetigation="+document.getElementById("ageForInvetigation").value+"&genderForInvetigation="+
													 document.getElementById("genderForInvetigation").value+"&notesForInvetigation="+document.getElementById("notesForInvetigation").value+
													 "&formTypeCheckedVal="+document.getElementById("formTypeCheckedVal").value, $( "#InvetigationDetSave" ).serialize(), {type: "data",success: function (data) {	}	})
																.done(function(responseText) { 
																	$('#investigationDetailsForm')[0].reset();
																	investigationDetailsSearch();
																	jQuery.blockUI( { 
																		theme:     true, 
																		title:    'External Referral', 
																		message:  responseText, 
																		timeout:   2000 
																	});
																	document.getElementById("InvetigationDetUpdate").disabled = false;
																})  
									}
								}	
							});
							$('#InvetigationDetSave').live('click', function (event) {
									var flag = $("#investigationDetailsForm").validationEngine('validate');
									if(flag){
										externalReferenceValidation();
										if(document.getElementById('toInfo').value!="" && document.getElementById('hospitalName').value!=""
											 && (document.getElementById('forAdmission').checked == true 
														|| document.getElementById('splAdvice').checked == true
														|| document.getElementById('investigation').checked == true)){
											document.getElementById("InvetigationDetSave").disabled = true;
											var patId=document.getElementById('patientId').value;
											var epdId=document.getElementById('episodeId').value;
											var epdType=document.getElementById('episodeType').value;
												 var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveExternalReferral&patientId="+patId+"&episodeId="+epdId+"&toInfo="+document.getElementById("toInfo").value+"&hospitalName="+
														 document.getElementById("hospitalName").value+"&referralReason="+document.getElementById("referralReason").value+"&nameForInvetigation="+
														 document.getElementById("nameForInvetigation").value+"&ageForInvetigation="+document.getElementById("ageForInvetigation").value+"&genderForInvetigation="+
														 document.getElementById("genderForInvetigation").value+"&notesForInvetigation="+document.getElementById("notesForInvetigation").value+
														 "&formTypeCheckedVal="+document.getElementById("formTypeCheckedVal").value, $( "#InvetigationDetSave" ).serialize(), {type: "data",success: function (data) {	}	})
																	.done(function(responseText) { 
																		$('#investigationDetailsForm')[0].reset();
																		investigationDetailsSearch();
																		jQuery.blockUI( { 
																			theme:     true, 
																			title:    'External Referral', 
																			message:  responseText, 
																			timeout:   2000 
																		});
																		document.getElementById("InvetigationDetSave").disabled = false;
																	})  
										}
									}	
								});
							$('#referralSave').live('click', function (event) {
								var flag = $("#refferalSaveForm").validationEngine('validate');
								if(flag)
								{
									var consDocFeeVal ="";
									if(document.getElementById("consDocFee").checked){
										consDocFeeVal = "1";
									}
									var toMedicalDiscipline = document.getElementById('toMedicalDiscipline').value;var toSpecialityName = document.getElementById('toSpecialityName').value;var toDoctorName = document.getElementById('toDoctorName').value;var fromMedicalDiscipline = document.getElementById('fromMedicalDiscipline').value;var fromSpecialityName = document.getElementById('fromSpecialityName').value;var fromDoctorName = document.getElementById('fromDoctorName').value;	
									if (toMedicalDiscipline === "" || toMedicalDiscipline === "Select") {
											$.blockUI({
												theme: true,
												title: 'Referral Save',
												message: 'Please choose To Medical Discipline',
												timeout: 2000
											});
										} else if (toSpecialityName === "" || toSpecialityName === "Select") {
											$.blockUI({
												theme: true,
												title: 'Referral Save',
												message: 'Please choose To Speciality',
												timeout: 2000
											});
										} else if (toDoctorName === "" || toDoctorName === "Select") {
											$.blockUI({
												theme: true,
												title: 'Referral Save',
												message: 'Please choose To Doctor',
												timeout: 2000
											});
										} else if (fromMedicalDiscipline === "" || fromMedicalDiscipline === "Select") {
											$.blockUI({
												theme: true,
												title: 'Referral Save',
												message: 'Please choose From Medical Discipline',
												timeout: 2000
											});
										} else if (fromSpecialityName === "" || fromSpecialityName === "Select") {
											$.blockUI({
												theme: true,
												title: 'Referral Save',
												message: 'Please choose From Medical Speciality',
												timeout: 2000
											});
										} else if (fromDoctorName === "" || fromDoctorName === "Select") {
											$.blockUI({
												theme: true,
												title: 'Referral Save',
												message: 'Please choose From Doctor',
												timeout: 2000
											});
										} else {
											document.getElementById("referralSave").disabled = true;
											var patId=document.getElementById('patientId').value;
											var epdId=document.getElementById('episodeId').value;
											var tatId=document.getElementById('tatId').value;
											var epdType=document.getElementById('episodeType').value;	
												 var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveReferralData&patientId="+patId+"&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId+"&patientName="+document.getElementById("patName").innerHTML+"&primarySpeciality="+document.getElementById("speciality").innerHTML+"&consltDocFee="+consDocFeeVal,$( "#refferalSaveForm" ).serialize(), {type: "data",success: function (data) {	}	})
																	.done(function(responseText) { 
																		$('#refferalSaveForm')[0].reset();
																		refferalSearch();
																		getReferralData();
																		jQuery.blockUI( { 
																			theme:     true, 
																			title:    'Referral Save', 
																			message:  responseText, 
																			timeout:   2000  });
											document.getElementById("referralSave").disabled = false; });
										}} });
						var reffTable;
							function refferalSearch(){
								var patId=document.getElementById('patientId').value;
								var reffTable1 = $("#referralDetails").dataTable();
								reffTable1.fnDestroy();
								reffTable	=	$("#referralDetails").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "clinicalSearchAction.do?dispatch=searchRefferals&patientId="+patId,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
									"iDisplayLength": 5,
									aoColumnDefs  : [
									{
										"bUseRendered": false,
										"fnRender" : function ( oObj ) {
											return '<input type="checkbox" value='+ oObj.aData +'> ';
										},
										sClass: 'center', 
										"aTargets": [ 0 ],
										bVisible:false
									}],
									"fnInitComplete"  : function () {$('#check_all_ref').click( function() {$('input', reffTable.fnGetNodes()).attr('checked',this.checked);});}
								});
								reffTable.fnSetColumnVis( 7, false,false );reffTable.fnSetColumnVis( 8, false,false );reffTable.fnSetColumnVis( 9, false,false );reffTable.fnSetColumnVis( 10, false,false );reffTable.fnSetColumnVis( 11, false,false );
							}
							$('#referralSummaryId').live('click', function (event) {
								refferalSearch();
							});
							$('#investigationFormId').live('click', function (event) {
								investigationDetailsSearch();
							});$('#jointclinicaId').live('click', function (event) {var url='PatientOrgans.do?dispatch=fetch1&patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&payrCategory='+document.getElementById("payrCategory").innerHTML;var targetWin = window.open(url,'_blank',"toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes,width=1300,height=650;");});
						</script>
						<div id="GrowthChart"><div id="container"><div id="demo_jui"><h3>Growth Chart</h3></div></div>
								<div id="containerGrowthChart" style="width:550px; float:left;">  </div> 
								<div id="containerWeightGrowthChart" style="width:550px;float:left;"> </div> 
								<div id="containerBMIGrowthChart" style="width:600px; margin: 0 auto"></div>
								<script>var scriptP1 = document.createElement('script'); scriptP1.src ="js/growthChart.js"; document.head.appendChild(scriptP1);</script>
						</div>
						<div id="investigationForm"><form name="investigationDetailsForm" id="investigationDetailsForm">
								<div id="investigationContainer"><div id="demo_jui">
										<table id="investigationDetails" class="display" style="border:1px ;" width="100%" border="1" cellspacing="0" cellpadding="4">
											<thead><tr><th>s</th><th><b>Patient ID</b></th><th><b>Episode ID</b></th><th><b>Referral To</b></th><th><b>Hospital</b></th><th><b>Reason for Referral</b></th><th><b>Clinical Notes</b></th><th><b>Generated By</b></th><th><b>Generated Date</b></th><th></th></tr></thead>
											<tbody></tbody>
										</table></div></div>
								<table align="left" width="100%"><tr height = "45px">&nbsp;</tr><tr><td width="100%"><fieldset class="step"><legend>External Referral</legend></fieldset></td></tr>
									<tr  width="50%"><td width="50%" valign="top"><table id="externalReferralsDetails" width="50%">
												<tr align="left" style="display:none"><td>Patient ID</td>
													<td align="left"><input type="text" name="invPatientId" id="invPatientId" value = '<%=patientId%>' readonly="readonly" class="input_field_medium"/></td>
												</tr>
												<tr align="left" style="display:none">
													<td>Episode ID</td><td align="left"><input type="text" name="invEpisodeId" id="invEpisodeId" value = '<%=episodeIdJ%>' readonly="readonly" class="input_field_medium"/>
													</td>
												</tr><tr align="left" style="display:none">
													<td>Name</td>
													<td><input type="text" name="nameForInvetigation" id="nameForInvetigation" value = '<%=patFullName%>' readonly="readonly" class="input_field_medium"/></td>
												</tr>
												<tr align="left" style="display:none">
													<td>Age</td>
													<td><input type="text" name="ageForInvetigation" id="ageForInvetigation" value = '<%=age1%>' readonly="readonly" class="input_field_medium"/></td>
												</tr>
												<tr align="left" style="display:none">
													<td>Gender</td>
													<td><input type="text" name="genderForInvetigation" id="genderForInvetigation" value = '<%=genderr%>' readonly="readonly" class="input_field_medium"/></td>
												<tr><td width="43%" align=left>Form Type<span class="mandatory">*</span></td>
													<td width="57%" align=left>
														<input type="radio" name="formType" id="forAdmission" value="forAdmission" onchange="formTypeChecked(this.value)"/>For Admission
														<input type="radio" name="formType" id="splAdvice" value="splAdvice" onchange="formTypeChecked(this.value)"/>Spl. Advice
														<input type="radio" name="formType" id="investigation" value="investigation" onchange="formTypeChecked(this.value)"/>Investigation 
														<input type="hidden" name="formTypeCheckedVal" id="formTypeCheckedVal" value="forAdmission">
													</td></tr> 
												<tr align="left"><td>Referral To<span class="mandatory">*</span></td>
													<td align="left">
														<input type="text" name="toInfo" id="toInfo" onkeypress="return checkQuoteExtRef();" style="text-transform:uppercase" maxLength=100 class="input_field_exlarge"/>
													</td></tr>
												<tr align="left"><td>Hospital<span class="mandatory">*</span></td>
													<td><input type="text" name="hospitalName" id="hospitalName" onkeypress="return checkQuoteExtRef();" style="text-transform:uppercase" maxLength=100 class="input_field_exlarge"/>
													</td>
												</tr>
												<tr align="left"><td>Reason for Referral </td>
													<td><input type="text" name="referralReason" id="referralReason" onkeypress="return checkQuoteExtRef();" maxLength=100 class="input_field_exlarge"/></td>
												</tr>
												<tr align="left"><td>Clinical Notes</td>
													<td><textarea name="notesForInvetigation" id="notesForInvetigation" cols="61" rows="3" style="overflow:auto" maxLength=500 onkeypress="return checkQuoteExtRef();" class="input_field_color"></textarea></td>
												</tr></table>
											<table align="left" width="50%">
												<tr id='invRowID' align="left" width="100%" >
													<td id="extRefSave" style="display:block" align="right"><input type="button" name="InvetigationDetSave" id="InvetigationDetSave" value="Save"/></td>
													<td id="extRefUpdate" style="display:none" align="right"><input type="button" name="InvetigationDetUpdate" id="InvetigationDetUpdate" value="Update"/></td>
													<td id="extRefSaveReset" align="left"><input type="button" value="Reset" onClick="extRefReset();"/></td>
												</tr><input type="hidden" name="extRefId"  id="extRefId">
											</table></td></tr></table></form></div>
						<div id="referralSummary"><form name="refferalSaveForm" id="refferalSaveForm">
						<div id="container"><div id="demo_jui"><table id="referralDetails" class="display" width="100%"><thead><tr><th width="10%"><input type="checkbox" name="check_all_ref" id="check_all_ref" class="mainchecked"/></th><th>Encounter Id</th><th>From Speciality</th><th>From Doctor</th><th>To Speciality</th><th>To Doctor </th><th>Remarks</th><th>Acknowledgement</th><th>From Speciality Id</th><th>From Doctor Id</th><th>To Speciality Id</th><th>To Doctor Id</th><th>Recorded By</th><th>Recorded Date</th></tr></thead><tbody> </tbody></table></div></div><table border="0" align="center" width="100%"><tr><td width="50%" valign="top"><table width="100%"><tr><td colspan="2" align="center"><fieldset class="step"><legend>From</legend></fieldset></td></tr><tr><td align="right">Medical Discipline<span class="mandatory">*</span></td><td><select id="fromMedicalDiscipline" name="fromMedicalDiscipline" class="input_field_mdropdown validate[required]" onchange="getDeptListForCrossReferral(this.value,'fromSpecialityName');"><option value="">Select</option><% 					try {Hashtable ht		= 	util.getMedicalDisiciplineList();ArrayList listOfIds =	(ArrayList)ht.get("Ids");int id				=	0; String desc			=	"";if(listOfIds != null) {for(int i=0;i<listOfIds.size();i++) {id 			= 	Integer.parseInt(listOfIds.get(i).toString());desc 		= 	ht.get(id).toString();%><option value="<%=id%>"> <%=desc%></option>	<%							}}} catch(Exception ex) {ex.printStackTrace();	} 	%></select></td><td><input style="display:none;" type="button" id="fromMedicalDisciplineBtn" name="fromMedicalDisciplineBtn" value="Clear" /></td></tr><tr><td align="right">Speciality<span class="mandatory">*</span></td><td><select id="fromSpecialityName" name="fromSpecialityName" class="input_field_mdropdown validate[required]" onchange="changeDepartmentSelectionForCrossRefferal(this.value,'fromDoctorName');"><option value="">Select</option><% 					try {Hashtable ht		= 	util.getDepartmentListFromMedicalDiscipline(0);ArrayList listOfIds =	(ArrayList)ht.get("Ids");int id				=	0; String desc			=	"";if(listOfIds != null) {for(int i=0;i<listOfIds.size();i++) {id 			= 		Integer.parseInt(listOfIds.get(i).toString());desc 		= 	ht.get(id).toString();%><option value="<%=id%>"> <%=desc%></option><%							}	}} catch(Exception ex) {ex.printStackTrace();}%></select></td><td><input style="display:none;" type="button" id="fromSpecialityBtn" name="fromSpecialityBtn" value="Clear" /></td></tr><tr><td align="right">Doctor<span class="mandatory">*</span></td><td><select id="fromDoctorName" name="fromDoctorName" class="input_field_mdropdown validate[required]"><option value="">Select</option><% 					try {Hashtable ht		= 	util.getEmployeeList();ArrayList listOfIds = 	(ArrayList)ht.get("Ids");Integer id			=	0;String desc			=	"";Integer doctorId			=	0;if(epForm.getEmpDetailsTbl()!= null) {doctorId	=	epForm.getEmpDetailsTbl().getEmployeeId().intValue();}if(listOfIds != null) {for(int i=0;i<listOfIds.size();i++) {id 			= 	Integer.parseInt(listOfIds.get(i).toString());desc 		= 	ht.get(id).toString();if(id == doctorId) {   %><option value="<%=id%>" selected><%=desc%></option><%							} else {   			%><option value="<%=id%>"><%=desc%></option><%					  		}}}} catch(Exception ex) {ex.printStackTrace();}	%></select></td><td><input style="display:none;" type="button" id="fromDoctorBtn" name="fromDoctorBtn" value="Clear" /></td></tr><tr><td align="right">Referral Notes</td><td ><textarea name="referralRemarks" id="referralRemarks" cols="25" rows="3" style="overflow:auto" class="input_field_color"></textarea></td></tr></table></td><td width="50%" valign="top"><table width="100%"><tr ><td colspan="2" align="center"><fieldset class="step"><legend>To</legend></fieldset></td></tr><tr><td align="right">Medical Discipline<span class="mandatory">*</span></td><td><select id="toMedicalDiscipline" name="toMedicalDiscipline" class="input_field_mdropdown validate[required]" onchange="getDeptListForToCrossReferral(this.value,'toSpecialityName');"><option value="">Select</option><% 					try {Hashtable ht		= 	util.getMedicalDisiciplineList();ArrayList listOfIds =	(ArrayList)ht.get("Ids");int id				=	0; String desc			=	"";if(listOfIds != null) {for(int i=0;i<listOfIds.size();i++) {id 			= 	Integer.parseInt(listOfIds.get(i).toString());desc 		= 	ht.get(id).toString();%><option value="<%=id%>"> <%=desc%></option>	<%							}}} catch(Exception ex) {ex.printStackTrace();} 	%></select></td><td><input type="button" id="toMedicalDisciplineBtn" name="toMedicalDisciplineBtn" value="Clear" /></td></tr><tr><td align="right">Speciality<span class="mandatory">*</span></td><td><select id="toSpecialityName" name="toSpecialityName" class="input_field_mdropdown validate[required]" onchange="changeDepartmentSelectionForToCrossRefferal(this.value,'toDoctorName');"><option value="">Select</option><% 					try {Hashtable ht		= 	util.getDepartmentListFromMedicalDiscipline(0);ArrayList listOfIds =	(ArrayList)ht.get("Ids");int id				=	0; String desc			=	"";if(listOfIds != null) {for(int i=0;i<listOfIds.size();i++) {id 			= 		Integer.parseInt(listOfIds.get(i).toString());desc 		= 	ht.get(id).toString();%><option value="<%=id%>"> <%=desc%></option>	<%							}}} catch(Exception ex) {ex.printStackTrace();}%></select></td><td><input type="button" id="toSpecialityBtn" name="toSpecialityBtn" value="Clear" /></td></tr><tr><td align="right">Doctor<span class="mandatory">*</span></td><td><select id="toDoctorName" name="toDoctorName" class="input_field_mdropdown validate[required]"><option value="">Select</option><% 					try {Hashtable ht		= 	util.getEmployeeList();ArrayList listOfIds = 	(ArrayList)ht.get("Ids");Integer id			=	0; String desc			=	"";Integer doctorId			=	0;if(epForm.getEmpDetailsTbl()!= null) {doctorId	=	epForm.getEmpDetailsTbl().getEmployeeId().intValue(); }if(listOfIds != null) {for(int i=0;i<listOfIds.size();i++) {id 			= 	Integer.parseInt(listOfIds.get(i).toString());desc 		= 	ht.get(id).toString();if(id == doctorId) {   %><option value="<%=id%>" selected><%=desc%></option><%							} else {   			%><option value="<%=id%>"><%=desc%></option><%					  		}}}} catch(Exception ex) {ex.printStackTrace();}	%></select></td><td><input type="button" id="toDoctorBtn" name="toDoctorBtn" value="Clear" /></td></tr><tr id='referralRowID'> <td align="right" style='display:none'>With Fee(uncheck means no fee)<input type="checkbox" id="consDocFee" name="consDocFee" ></td><td align="center"><input type="button" name="referralSave" id="referralSave" value="Save"/></td></tr></table></td></tr>	</table></form></div>
						<div id="bedManagement"><script>
								function searchValidations(){
									var floorID=document.getElementById('floorId').value;
									if(floorID==""){
										jQuery.blockUI({ 
											theme:     true, 
											title:    'BED SEARCH', 
											message:  'Please Select any Floor', 
											timeout:   3000 
										});
										$('#floorId').focus();
										return false;	
									}
									var searchFloor='';
									var floorId=document.getElementById('floorId').value;
									$.ajax({
											type: "GET",
											url: "clinicalSearchAction.do?dispatch=searchBedView&floorId="+floorId,
											dataType:"json",
											success: function(data){
												if(data.Messages.length){
													$.each(data.Messages, function(k, v){
														nursingstation = '<div class="nursingStation"><span class="nursingTitle">'+v["nuractivityDesc"]+'</span>';
														$.each(v["catArray"], function(ke, va){
															rumRow = '<div class="category"><fieldset>'+va["catDesc"]+'<ul>';
															$.each(va["bedArray"], function(key,val){
																bed = '<li style="height:46px"><span font size="16"  style=" font-size:9px; border: 0px solid; text-align:center; display: block; padding: 7px 0; margin: 3px 0 2px;  position: relative; background-color: rgb(206, 206, 206);">'+val['bedName']+'</span><a catid="'+va['catId']+'" catCode="'+va['catCode']+'" bid="'+val['bedId']+'" class="'+val['bedStatus']+'" title="'+val['bedName']+'" "'+val['bedCode']+'"></a></li>';
																rumRow += bed;
															});
															rumRow += '</ul></fieldset></div>';
															nursingstation += rumRow
														});
														searchFloor += nursingstation+"</div>";
													});
													$('#searchFloor').html(searchFloor);
													$('.A').click(function(){
														$('.A').removeClass('S');
														$(this).addClass('A S');
														$('#bedID').val($(this).attr('bid'));
														$('#catID').val($(this).attr('catid'));
														$('#catCode').val($(this).attr('catCode'));
													});
													 $('.B').click(function(){
														$('.A').removeClass('S');
														$('#bedID').val('');
														$('#catID').val('');
														$('#catCode').val('');
													});
													if(searchFloor != ""){
														$('#priority_bookbed_table').css('display','table-row');
													}
												}else{
													$('#searchFloor').empty();
													document.getElementById('priority_bookbed_table').style.display='none';
													jQuery.blockUI({ 
														theme:     true, 
														title:    'BED SEARCH', 
														message:  'No Records Found', 
														timeout:   3000 
													}); } }
									});
									return true;  }
								function transferValidations(){
				$('.addPointerEvents').addClass('pointerEvents');  setTimeout(function () {  $('.addPointerEvents').removeClass('pointerEvents');  }, 3000);
									if(document.getElementById("medDischargeDate").innerHTML!=""){
										jQuery.blockUI({ 
											theme:     true, 
											title:    'BED TRANSFER', 
											message:  'You can not do Bed Transfer after Medical Discharge.', 
											timeout:   2500 
										});
										return false;
									}else{
										var patientId = document.getElementById('patientId').value;
										var episodeId = document.getElementById('episodeId').value;
										var reasonForTransfer = document.getElementById('reasonForTransfer').value;
										var bedID = document.getElementById('bedID').value;
										var catID = document.getElementById('catID').value;
										if(bedID=="" || reasonForTransfer==""){
												if(reasonForTransfer==""){
													jQuery.blockUI({ 
														theme:     true, 
														title:    'BED TRANSFER', 
														message:  'Please select Reason For Transfer', 
														timeout:   2000 
													});
													$('#reasonForTransfer').focus();
													return false;
												}else{
													jQuery.blockUI({ 
														theme:     true, 
														title:    'BED TRANSFER', 
														message:  'Please Choose One Bed', 
														timeout:   3000 
													});
													$('#bedID').focus();
													return false; }
										}
										if(document.getElementById("checkUnAvailability").checked){
											if(document.getElementById('rateTypeId').value==""){
												jQuery.blockUI({ 
													theme:     true, 
													title:    'BED TRANSFER', 
													message:  'Please Select RateType', 
													timeout:   2000 
												});
												return false;
											}else if(document.getElementById('remarks').value==""){
												jQuery.blockUI({ 
													theme:     true, 
													title:    'BED TRANSFER', 
													message:  'Please Enter Remarks', 
													timeout:   2000 
												});
												return false; }
										}
										var patientId = document.getElementById('patientId').value;
										var episodeId = document.getElementById('episodeId').value;
										var jqxhr = $.post("clinicalSearchAction.do?dispatch=transferBed&patientId="+patientId+"&episodeId="+episodeId, $( "#bedMgmtForm" ).serialize(),{type: "data",success: function (data) {	}	})
													.done(function(responseText) { 
														jQuery.blockUI({ 
															theme:     true, 
															title:    'BED TRANSFER', 
															message:  responseText, 
															timeout:   2000 
														});
														bedViewSearch();
														$('#searchFloor').empty();
														document.getElementById('priority_bookbed_table').style.display='none';
													}) 
										return true; }
								}
								$('#bedManagementId').live('click', function (event) {
									bedViewSearch();
									$('#floorId').val('');
									$('#searchFloor').empty();
									document.getElementById('priority_bookbed_table').style.display='none';
								});
								function enable(){
									if(document.getElementById("checkUnAvailability").checked ) {
										document.getElementById("checkUnAvailRow").style.display="table-row";
									}else{
										document.getElementById('rateTypeId').value='';
										document.getElementById("checkUnAvailRow").style.display="none";
									}
								}
							</script>
							<form name="bedMgmtForm" id="bedMgmtForm"><table border="0" align="center" width="100%"><tr><td colspan="2"><table><tr><td></td><td>Floor<span class="mandatory">*</span><select id="floorId" name="floorId" class="input_field_mdropdown validate[required]">
															<option value="">Select</option>
												<% 			try {	    
																Hashtable ht		= 	util.getFloorList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0; 
																String desc			=	"";
																int floorId			=	0;
																if(listOfIds!=null){
																	for(int i=0;i<listOfIds.size();i++) {
																		id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 			= 	ht.get(id).toString();%>
																		<option value="<%=id%>" > <%=desc%></option>
													<% 				}				
																}
															} catch (Exception e) {
																e.printStackTrace();
															} 	%>
														</select>&nbsp;
														<input type="button" id="search" name="search" value="Search" onclick="return searchValidations()" />
													</td> </tr> </table> </td> </tr> <tr>
										<td width="50%" valign="top"><table width="100%"><tr><div id="floor" class="floor" style="pointer-events: none;"></div></tr><tr id="bed_status_details" style="display:none"><td><table><tr><td class="availabledates" width="20"></td>	<td class="">Available</td><td class="bookeddates" width="20"></td><td class="">Booked</td><td class="occupieddates" width="20"></td><td class="">Occupied</td><td class="medicalDischarge" width="20"></td><td class="">Medical Discharge</td><td class="financialDischarge" width="20"></td><td class="">Financial Discharge</td></tr> </table> </td> </tr> </table> </td>
										<td width="50%" valign="top"><table width="100%"><tr><div id="searchFloor" class="searchFloor" ></div></tr>
												<tr id="priority_bookbed_table"><td></td><td align="left"><table><TR><td colspan="4"></td><td align="">Reasons For Transfer <span class="mandatory">*</span></td><td ><select id="reasonForTransfer" name="reasonForTransfer" class="input_field_mdropdown validate[required]">
																		<option value=""> Select </option>
															<% 			try{
																			Hashtable ht= util.getReasonForTransferList();
																			ArrayList listOfIds =(ArrayList)ht.get("Ids");
																			int id=0; String desc="";
																			if(listOfIds!=null){
																				for(int i=0;i<listOfIds.size();i++){
																					id = Integer.parseInt(listOfIds.get(i).toString());
																					desc = ht.get(id).toString(); %>
																						<option value="<%=id%>"> <%=desc%> </option>
															<%        			} 
																			}
																		}catch(Exception ex){ex.printStackTrace();}%>
																	</select></td>
																<td >Check Unavailability</td><td ><input type="checkbox" id="checkUnAvailability" name="checkUnAvailability" onClick="enable();"  /></td></TR>
															<tr id="checkUnAvailRow" style="display:none"><td colspan="3"></td><td align="right" >Rate Type<span class="mandatory">*</span></td><td><select id="rateTypeId" name="rateTypeId" class="input_field_mdropdown validate[required]"><option value="">Select</option>
														<% 			try {	    
																		Hashtable ht		=	util.getRateTypeListForEncBedBook();			
																		ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																		Integer id			=	0; 
																		String desc			=	"";
																		if(listOfIds!=null){
																			for(int i=0;i<listOfIds.size();i++) {
																				id 				= 	Integer.parseInt(listOfIds.get(i).toString());
																				desc 			= 	ht.get(id).toString();%>
																				<option value="<%=id%>" > <%=desc%></option>
															 	<%			}
																		}
																	}catch(Exception e) {
																		e.printStackTrace();
																	} 	%>
																	</select>
																</td><td>Remarks<span class="mandatory">*</span></td><td><textarea id="remarks" name="remarks" rows="3" cols="25" class="validate[required]" ></textarea></td></tr> 
															<tr><td colSpan="4"></td><td><input type="button"   name="transferBed" id="transferBed" class="addPointerEvents" value="Transfer Bed" onclick="return transferValidations()"/><input type="hidden" name="bedID" id="bedID" ><input type="hidden" name="catID" id="catID"/><input type="hidden" name="catCode" id="catCode"/></td> </tr> </table> </td> </tr> </table> </td> </tr> 	</table> </form></div>
						<div id="allergies"><script>
								function validations(){
									var acotagory=document.getElementById("allergyCategoryID").value;
									var allergennn=document.getElementById("allergenID").value;
									var reactionnn=document.getElementById("reactionID").value;
									if(acotagory==""){
										alert("Please Select Allergy Category");
										document.getElementById("allergyCategoryID").focus();
										return false;
									}else if(allergennn==""){
										alert("Please Select Allergen");
										document.getElementById("allergenID").focus();
										return false;
									}else if(reactionnn==""){
										alert("Please Select Reaction");
										document.getElementById("reactionID").focus();
										return false;
									}
									return true;
								}
								function getPatientAllergies(){
									var flag="false";
									$.ajax({
										type: "POST",
										url: "clinicalRecordAjaxAction.do?dispatch=searchPatAllergy&patientId="+document.getElementById('patientId').value+" &episodeId="+document.getElementById('episodeId').value,
										dataType:"json",
										success: function(data){
											if(data.Allergies.length){
												$.each(data.Allergies, function(i,data){
														if(data.noAllergy==""){
															flag="true";
															addRowToPTable(data);
														}else{
															document.getElementById("noAllergy").checked	=	true;
															disableAllergyFields();
														}  });
												if(flag=="true")
													document.getElementById("noAllergy").disabled	=	true;  }  }  }); }
								$('#allergiesId').live('click', function (event) {
									$("#allergyTable").find("tr:gt(0)").remove();
									$("#allergyTableLength").val("0");
									getPatientAllergies();
								});
								$('#allergySave').live('click', function (event) {
									$('#allergyCategoryID').removeClass("validate[required]");
									$('#allergenID').removeClass("validate[required]");
									$('#reactionID').removeClass("validate[required]");
									var flag=$("#allergyForm").validationEngine('validate');
									if(flag){
										document.getElementById("allergySave").disabled = true;
										var patId=document.getElementById('patientId').value;
										var epdId=document.getElementById('episodeId').value;
										var epdType=document.getElementById('episodeType').value;	
										var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveAllergyData&patientId="+patId+"&episodeId="+epdId+"&epdType="+epdType,$( "#allergyForm" ).serialize(), {type: "data",success: function (data) {	}	})
															.done(function(responseText) { 
																$("#allergyTable").find("tr:gt(0)").remove();
																$("#allergyTableLength").val("0");
																$('#allergyForm')[0].reset();
																jQuery.blockUI( { 
																	theme:     true, 
																	title:    'Allergy Save', 
																	message:  responseText, 
																	timeout:   2000 
																});
																document.getElementById("allergySave").disabled = false;
																getPatientAllergies();
																getPreviousAllergies();
															}) }
								});
								function disableAllergyFields(){
									if(document.getElementById("noAllergy").checked){
										document.getElementById("allergyCategoryID").disabled	=	true;
										document.getElementById("allergenID").disabled	=	true;
										document.getElementById("reactionID").disabled	=	true;
									}else{
										document.getElementById("allergyCategoryID").disabled	=	false;
										document.getElementById("allergenID").disabled	=	false;
										document.getElementById("reactionID").disabled	=	false;
									} }
								$('#tentativeId').live('click', function (event) {
									getPatientTentativeDischargeDateDetails();
								});
								function getPatientTentativeDischargeDateDetails(){
									$.ajax({
										type: "POST",
										url: "clinicalRecordAjaxAction.do?dispatch=searchTentativeDischargeDatePatients&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
										dataType:"json",
										success: function(data){
											if(data.Tentative.length){
												$.each(data.Tentative, function(i,data){
														document.getElementById("tentativeDateOfDischarge").value=data.dischargeDate;
														document.getElementById("tentativeRemarks").value=data.remarks;
												}); } } }); }
								$('#attributeId').live('click', function (event) {
									getPatientAttributeDetails();
								});
								function getPatientAttributeDetails(){
									$.ajax({
										type: "POST",
										url: "clinicalRecordAjaxAction.do?dispatch=searchPatientAttributeDetails&patientId="+document.getElementById('patientId').value+"&episodeId="+document.getElementById('episodeId').value,
										dataType:"json",
										success: function(data){
											if(data.Attribute.length){
												$.each(data.Attribute, function(i,data){
														document.getElementById("infective").value=data.infective;
														if(data.infective=='1'){
															document.getElementById("infective").checked 	= true;
														}else{
															document.getElementById("infective").checked 	= false;
														}
														document.getElementById("centralLine").value=data.centralLine;
														if(data.centralLine=='1'){
															document.getElementById("centralLine").checked 	= true;
														}else{
															document.getElementById("centralLine").checked 	= false;
														}
														document.getElementById("endotrachealTube").value=data.endotrachealTube;
														if(data.endotrachealTube=='1'){
															document.getElementById("endotrachealTube").checked 	= true;
														}else{
															document.getElementById("endotrachealTube").checked 	= false;
														}
														document.getElementById("ventilator").value=data.ventilator;
														if(data.ventilator=='1'){
															document.getElementById("ventilator").checked 	= true;
														}else{
															document.getElementById("ventilator").checked 	= false;
														}
														document.getElementById("foleysCatheter").value=data.foleysCatheter;
														if(data.foleysCatheter=='1'){
															document.getElementById("foleysCatheter").checked 	= true;
														}else{
															document.getElementById("foleysCatheter").checked 	= false;
														}
														document.getElementById("bedSore").value=data.bedSore;
														if(data.bedSore=='1'){
															document.getElementById("bedSore").checked 	= true;
														}else{
															document.getElementById("bedSore").checked 	= false;
														}
														document.getElementById("isolation").value=data.isolation;
														if(data.isolation=='1'){
															document.getElementById("isolation").checked 	= true;
														}else{
															document.getElementById("isolation").checked 	= false;
														}
														document.getElementById("dialysis").value=data.dialysis;
														if(data.dialysis=='1'){
															document.getElementById("dialysis").checked 	= true;
														}else{
															document.getElementById("dialysis").checked 	= false;
														}
														document.getElementById("bloodTransfusion").value=data.bloodTransfusion;
														if(data.bloodTransfusion=='1'){
															document.getElementById("bloodTransfusion").checked 	= true;
														}else{
															document.getElementById("bloodTransfusion").checked 	= false;
														}
														document.getElementById("physicalRestraint").value=data.physicalRestraint;
														if(data.physicalRestraint=='1'){
															document.getElementById("physicalRestraint").checked 	= true;
														}else{
															document.getElementById("physicalRestraint").checked 	= false;
														}
														document.getElementById("surgery").value=data.surgery;
														if(data.surgery=='1'){
															document.getElementById("surgery").checked 	= true;
														}else{
															document.getElementById("surgery").checked 	= false;
														}
														document.getElementById("evd").value=data.evd;
														if(data.evd=='1'){
															document.getElementById("evd").checked 	= true;
														}else{
															document.getElementById("evd").checked 	= false;
														}
														document.getElementById("drain").value=data.drain;
														if(data.drain=='1'){
															document.getElementById("drain").checked 	= true;
														}else{
															document.getElementById("drain").checked 	= false;
														}
														document.getElementById("epiduralCatheter").value=data.epiduralCatheter;
														if(data.epiduralCatheter=='1'){
															document.getElementById("epiduralCatheter").checked 	= true;
														}else{
															document.getElementById("epiduralCatheter").checked 	= false;
														}
														document.getElementById("lumbarDrain").value=data.lumbarDrain;
														if(data.lumbarDrain=='1'){
															document.getElementById("lumbarDrain").checked 	= true;
														}else{
															document.getElementById("lumbarDrain").checked 	= false;
														}
														document.getElementById("others").value=data.others;
														if(data.others=='1'){
															document.getElementById("others").checked 	= true;
														}else{
															document.getElementById("others").checked 	= false;
														}
														document.getElementById("chemicalRestraint").value=data.chemicalRestraint;
														if(data.chemicalRestraint=='1'){
															document.getElementById("chemicalRestraint").checked 	= true;
														}else{
															document.getElementById("chemicalRestraint").checked 	= false;
														}
														document.getElementById("icuStay").value=data.icuStay;
														if(data.icuStay=='1'){
															document.getElementById("icuStay").checked 	= true;
														}else{
															document.getElementById("icuStay").checked 	= false;
														}
														document.getElementById("tracheostomy").value=data.tracheostomy;
														if(data.tracheostomy=='1'){
															document.getElementById("tracheostomy").checked 	= true;
														}else{
															document.getElementById("tracheostomy").checked 	= false;
														} }); } } }); }
							</script>
							<form name="allergyForm" id="allergyForm"><table width="100%" border="0">
									<tr> <td ><fieldset class="step"><legend>Allergies</legend></fieldset></td> </tr> <tr> <td> 
											<table width="100%" > <tr>
													<td width="49%" align=right>
														<input type="checkbox" id="noAllergy" name="noAllergy" onclick="disableAllergyFields()"/>
													</td>
													<td width="51%" align="left">NKA</td> </tr>  <tr>
													<td width="49%" align=right>Allergy Category <span class="mandatory">*</span></td>
													<td width="51%" align="left">
														<select style="width:200px;" id="allergyCategoryID" name="allergyCategoryID" class="validate[required]" onchange="getAllergen(this.value,'allergenID')">
															<option value=""> </option>
															<option value="others">Others</option>
													   <% 	try{
																Hashtable ht		= 	util.getAllergyCategoryList();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;											
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();
																		if(deptId == id) {  %>
																			<option value="<%=id%>" selected="selected"> <%=desc%></option>
													<%					} else {  %>
																			<option value="<%=id%>" > <%=desc%></option>
													<%					}
																	} 
																}
															} catch (Exception e) {
																e.printStackTrace();
															}	%>
															
														</select>  </td> </tr> <tr >
													<td align=right>Allergen<span class="mandatory">*</span></td>
													<td align="left">
														<select style="width:200px;" id="allergenID" name="allergenID" class="validate[required]" >
															<option value=""> </option>
															<option value="others">Others</option>
														</select>        
													</td>
												</tr>    
												<tr >
													<td align=right>Reactions <span class="mandatory">*</span></td>
													<td align="left">
														<select style="width:200px;" id="reactionID" name="reactionID" class="validate[required]">
															<option value=""> </option>
															<option value="others">Others</option>
														<% 	try{
																Hashtable ht		= 	util.getReactionListWithoutAssignment();
																ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																Integer id			=	0;
																String desc			=	"";
																int deptId 			= 	0;											
																if(listOfIds != null) {
																	for(int i=0;i<listOfIds.size();i++) {
																		id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																		desc 		= 	ht.get(id).toString();
																		if(deptId == id) {  %>
																			<option value="<%=id%>" selected="selected"> <%=desc%></option>
													<%					} else {  %>
																			<option value="<%=id%>" > <%=desc%></option>
													<%					}
																	} 
																}
															} catch (Exception e) {
																e.printStackTrace();
															}	%>
														</select> </td> </tr> <tr>
													<td colspan="2" align="right">
														<input id="btnAdd" type="button" value="Add" onClick="addRowToPTable();" />
													</td> </tr>  </table> </td> </tr>	 <tr>
										<td valign="top">
											<table id="allergyTable" name="allergyTable" border="0" width="100%">
												<tr class="hder">
													<td>S No</td><td><b>Allergy Category</b></td><td><b>Allergen</b></td><td><b>Reactions</b></td>
													<td><b>Remarks</b></td>
													<td><b>Status</b></td><td><b>Recorded Date</b></td><td><b>Recorded Time</b></td><td><b>Delete</b></td>
												</tr> </table>	 </td>  </tr>
									<tr id='allergyRowID'>
										<td align="right"> 
											<input type="hidden" name="recordedDate"  id="recordedDate" />
											<input type="hidden" name="allergyTableLength"  id="allergyTableLength" value="0" />
											<input type="button" name="allergySave" id="allergySave" value="Save" />  
										</td> </tr> </table></form></div>	
						<div id="transferPractitioner">
							<script>
								$('#transferSpecialityBtn').live('click', function (event) {
									document.getElementById('transferSpecialityId').value="";
									document.getElementById('transferSpecialityName').value="";
									document.getElementById('transferSpecialityName').readOnly=false;
									document.getElementById('transferDoctorId').value="";
									document.getElementById('transferDoctorName').value="";
									document.getElementById('transferDoctorName').readOnly=false;
									$( "#transferDoctorName" ).attr( "disabled",true);
								});
								$('#transferDoctorBtn').live('click', function (event) {
									document.getElementById('transferDoctorId').value="";
									document.getElementById('transferDoctorName').value="";
									document.getElementById('transferDoctorName').readOnly=false;
								});
								$(function() {
									var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
									previousValue = "";
									$( "#transferSpecialityName" ).autocomplete({
										minLength: 3,
										source: "ajaxAction.do?dispatch=searchSpecialities",
										select: function( event, ui ) {
											$( "#transferSpecialityName" ).val( ui.item.name);
											$( "#transferSpecialityId" ).val( ui.item.id);
											$( "#transferDoctorName" ).attr( "disabled",false);
											document.getElementById("transferSpecialityName").readOnly=true;
											return false;
										},
										change: function( event, ui ) {
											if(ui.item==null){
												document.getElementById("transferSpecialityName").value='';
												document.getElementById("transferSpecialityId").value='';
												return false;
											}else{
												document.getElementById("transferSpecialityName").readOnly=true; } }
									}).keyup(function() {
										var isValid = false;
										for (i in validOptions) {
											if (validOptions[i]==(this.value.slice(-1))) {
												isValid = true; } }
										if (isValid) {
											this.value = previousValue
										} else {
											previousValue = this.value;
										}
									}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
										return $( "<li>" )
										.append( "<a>" + item.code +"-"+item.name+"</a>" )
										.appendTo( ul ); }; });
								$(function() {
									var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
									previousValue = "";
									$( "#transferDoctorName" ).focus(function() {
										$( "#transferDoctorName" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchDoctorBySpecialityId&specialityId="+$( "#transferSpecialityId" ).val()+"",
											select: function( event, ui ) {
												$( "#transferDoctorName" ).val( ui.item.name);
												$( "#transferDoctorId" ).val( ui.item.id);
												document.getElementById("transferDoctorName").readOnly=true;
												getDoctorAvailStatusForTransfer(ui.item.id);
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("transferDoctorName").value='';
													document.getElementById("transferDoctorId").value='';
													return false;
												}else{
													document.getElementById("transferDoctorName").readOnly=true; } }
										}).keyup(function() {
											var isValid = false;
											for (i in validOptions) {
												if (validOptions[i]==(this.value.slice(-1))) {
													isValid = true; } }
											if (isValid) {
												this.value = previousValue
											} else {
												previousValue = this.value;
											}
										}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
											return $( "<li>" )
											.append( "<a>" +item.name+"</a>" )
											.appendTo( ul ); }; }); });
								$('#transferPracSave').live('click', function (event) {
									document.getElementById("transferPracSave").disabled = true;
									//var flag = $("#transferPractitionerForm").validationEngine('validate');
									//if(flag){
										if(document.getElementById('consultingDoctor').value!="" && document.getElementById('medicalSpeciality').value!="" && document.getElementById('medicalDiscipline').value!=""){
										var patId=document.getElementById('patientId').value;
										var epdId=document.getElementById('episodeId').value;
										var tatId=document.getElementById('tatId').value;
										var docId=document.getElementById("consDoctorId").value;
										var epdType=document.getElementById('episodeType').value;
											var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveTransferPractitioner&patientId="+patId+"&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId+"&doctorId="+docId,$( "#transferPractitionerForm" ).serialize(), {type: "data",success: function (data) {	}	})
																.done(function(responseText) { 
																	var resText = null;
																	if(responseText.includes("#")){
																		resText = responseText.split("#");
																		responseText = resText[0];
																		document.getElementById("consDoctorId").value = resText[1];
																	}
																	$('#transferPractitionerForm')[0].reset();
																	$( "#transferDoctorName" ).attr( "disabled",true);
																	jQuery.blockUI( { 
																		theme:     true, 
																		title:    'Transfer Practitioner', 
																		message:  responseText, 
																		timeout:   2000 
																	});
																	document.getElementById("transferPracSave").disabled = false;})
												} else{
												if (document.getElementById('consultingDoctor').value === "" && document.getElementById('medicalSpeciality').value === ""
													&& document.getElementById('medicalDiscipline').value === "") {
													$.blockUI({
														theme: true,
														title: 'Transfer Practitioner',
														message: 'Please choose Medical Discipline,Speciality and Consulting Doctor',
														timeout: 2000
													});
												} else if (document.getElementById('medicalDiscipline').value === "" ) {
													$.blockUI({
														theme: true,
														title: 'Transfer Practitioner',
														message: 'Please choose Medical Discipline',
														timeout: 2000
													});
												}else if (document.getElementById('medicalSpeciality').value === "") {
													$.blockUI({
														theme: true,
														title: 'Transfer Practitioner',
														message: 'Please choose  Speciality',
														timeout: 2000
													});
												} else if (document.getElementById('consultingDoctor').value === "") {
													$.blockUI({
														theme: true,
														title: 'Transfer Practitioner',
														message: 'Please choose Consulting Doctor',
														timeout: 2000
													});
												} else {}

											document.getElementById("transferPracSave").disabled = false;}});
							</script>
							<form name="transferPractitionerForm" id="transferPractitionerForm"><table width="100%" border="0"><tr> <td colspan='2'><fieldset class="step"><legend>Transfer Practitioner</legend></fieldset></td></tr> <tr>
							<td align="right">Medical Discipline<span class="mandatory">*</span></td><td>
								<select id="medicalDiscipline" name="medicalDiscipline" class="input_field_mdropdown validate[required]" onchange="getDeptList(this.value,'medicalSpeciality');">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getMedicalDisiciplineList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();%>
												<option value="<%=id%>"> <%=desc%></option>					 
							<%	} } } catch(Exception ex) { ex.printStackTrace(); }%> </select> </td>
							<td align="right"> Speciality<span class="mandatory">*</span></td> <td>
											<select id="medicalSpeciality" name="medicalSpeciality" class="input_field_mdropdown validate[required]" onchange="changeDepartmentSelection(this.value,'consultingDoctor');">
												<option value="">Select</option>
						<% 					try {
										Hashtable ht		= 	util.getDepartmentListFromMedicalDiscipline(0);
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 		Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												%>
													<option value="<%=id%>"> <%=desc%></option>						 
				<%							} } } catch(Exception ex) {
										ex.printStackTrace();
									}%> </select> </td>
							<td align="right">Consulting Doctor<span class="mandatory">*</span></td>
							<td><select id="consultingDoctor" name="consultingDoctor" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
				<% 					try {
										Hashtable ht		= 	util.getEmployeeList();
										ArrayList listOfIds = 	(ArrayList)ht.get("Ids");
										Integer id			=	0; 
										String desc			=	"";
										Integer doctorId			=	0;
										if(epForm.getEmpDetailsTbl()!= null) {
											doctorId	=	epForm.getEmpDetailsTbl().getEmployeeId().intValue(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == doctorId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%	} } } } catch(Exception ex) { ex.printStackTrace(); }	%>
								</select> </td></tr></tr>
					<tr id='transferPracRowID'><td colspan="2" align="center"><input type="button" name="transferPracSave" id="transferPracSave" value="Save"/></td></tr></table> </form> </div>				
						<div id="docLinks">
							<script>
								$('#docLinksId').live('click', function (event) {
									searchLinksForDoctor(); 	});
								function hideLinks(){  }
								$('#linkSave').live('click', function (event) {
										var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveLinks",$( "#linksForm" ).serialize(), {type: "data",success: function (data) {	}	})
															.done(function(responseText) { 
																$('#linksForm')[0].reset();
																searchLinksForDoctor();   }) });</script>
							<form name="linksForm" id="linksForm"><table border="0" align="center" width="100%"><tr><td align="right"><input type="checkbox" name="1" id="clinicalNoteLink"/><td><td>Clinical Notes</td></tr><tr><td align="right"><input type="checkbox" name="2" id="clinicalCalLink"/><td><td>Clinical Calculators</td></tr><tr><td align="right"><input type="checkbox" name="3" id="chartLink"/><td><td>Charts</td></tr><tr><td align="right"><input type="checkbox" name="4" id="marLink"/><td><td>MAR</td></tr><tr><td align="right"><input type="checkbox" name="5" id="planOfCarLink"/><td><td>Plan Of Care</td></tr><tr><td align="right"><input type="checkbox" name="7" id="generalInstructionLink"/><td><td>General Instructions</td></tr><tr><td align="right"><input type="checkbox" name="8" id="rocordDiagnosisLink"/><td><td>Diagnosis</td></tr><tr><td align="right"><input type="checkbox" name="9" id="recordProcedureLink"/><td><td>Procedures</td></tr><tr><td align="right"><input type="checkbox" name="10" id="referralLink"/><td><td>Referral</td></tr><tr><td align="right"><input type="checkbox" name="6" id="uploadImagesLink"/><td><td>Upload Images</td></tr> <tr><td align="right"><input type="checkbox" name="11" id="bedManagementLink"/><td><td>Bed Management</td></tr><tr><td align="right"><input type="checkbox" name="12" id="allergiesLink"/><td><td>Allergies</td></tr><tr><td align="right"><input type="checkbox" name="13" id="transferPractitionerLink"/><td><td>Transfer Practitioner</td></tr><tr><td align="right"><input type="checkbox" name="15" id="consentFormLink"/><td><td>Consent Form</td></tr><tr><td align="right"><input type="checkbox" name="18" id="tddLink"/><td><td>Tentative Discharge Date</td></tr> <tr><td align="right"><input type="checkbox" name="20" id="dischargesummaryLink"/><td><td>DischargeSummary</td></tr> <tr><td align="right"><input type="checkbox" name="20" id="vaccineLink"/><td><td>Vaccine Chart</td></tr><tr><td align="right"><input type="checkbox" name="21" id="growthChartLink"/><td><td>Growth Chart</td></tr> <tr><td align="right"><input type="checkbox" name="14" id="radiothearphyLink"/><td><td>Radiotheraphy</td></tr><tr><td align="right"><input type="checkbox" name="16" id="tnmLink"/><td><td>TNM</td></tr><tr><td align="right"><input type="checkbox" name="21" id="externalReferralLink"/><td><td>External Referral</td></tr><tr><td align="right"><input type="checkbox" name="22" id="OpClinicalNoteLink"/><td><td>OP Consultant Note</td></tr><tr><td align="right"><input type="checkbox" name="23" id="PTLink"/><td><td>Physiotherapy Note</td></tr><tr><td align="right"><input type="checkbox" name="24" id="opToIpTransferLink"/><td><td>op To Ip Transfer</td></tr><tr><td align="right"><input type="checkbox" name="26" id="organwise"/><td><td>Organ Wise Assessment</td></tr><tr><td align="right" colspan="2"><input type="button" name="linkSave" id="linkSave" value="Save"/></td></tr><input type="hidden" name="bookBedId" id="bookBedId"/><input type="hidden" name="dietIds" id="dietIds"/><input type="hidden" name="emrID" id="emrID"/><input type="hidden" name="abhaName" id="abhaName"/><input type="hidden" name="BooleanFlag" id="BooleanFlag"/></table></form></div></div></td></tr></table></div></div><style>
									</table></form></div></div></td></tr></table></div></div><style>
.gallery{margin: 0px !important;}.uploaddisp {padding: 0px  !important;
}.uploaddisp img{ width: 150px; height: 150px;}.uploaddisp iframe{ width: 150px; height: 150px;}.addPrintBtn{z-index: 9000000;
    right: 0; position: absolute;padding: 3px 20px; border-radius: 15px;margin-top: 3px;cursor: pointer;top: -32px;}
	.rotateImgIcon{right:75px;background: #ffffff;padding: 6px 10px;}.fancybox-skin{padding-bottom:30px !important;}
	.addDeletIcon img{ width: 16px; height: 16px;  position: absolute; border: 0;top: 9px;  right: 18px;cursor: pointer;
	}.dynDiv{width: 14.2%;	margin: 5px;	padding: 5px;	float:left;	position: relative;	}.titleDis{text-overflow: ellipsis;white-space: nowrap;overflow: hidden;width:100%;display:block;}
	.fancybox-nav{width: 10% !important;height: auto; top: 100px;}.fancybox-prev span { left: 0px!important;}.fancybox-next span {right: 0!important; }
	.fancybox-skin{padding:15px !important;background:none !important;box-shadow:none !important;}.fancybox-inner img{width:100% !important;padding:15px !important;background: #ffffff;}
	.addPrintBtn img{width:15px!important;padding:0px !important;background: none!important;}
	.btnCOde{}	#stockInfo{display: table; border-collapse: separate; box-sizing: border-box; text-indent: initial;
    white-space: normal;line-height: normal; font-weight: normal;  font-size: medium; font-style: normal; color: -internal-quirk-inherit;
    text-align: start; border-spacing: 2px; border-color: gray; font-variant: normal;}#stockInfo tbody{ display: table;
    border-collapse: separate;   box-sizing: border-box;text-indent: initial;white-space: normal; line-height: normal;
    font-weight: normal; font-size: medium; font-style: normal; color: -internal-quirk-inherit;  text-align: start; border-spacing: 2px;  border-color: gray; font-variant: normal;
	}.notissued{ color: #FFFFFF;background-color: #fbb87d !important;font-weight: bold;}.issuedstock{color: #FFFFFF;
		background-color:rgb(177, 212, 146) !important;font-weight: bold;}.returnstock{color: #FFFFFF; background-color: #AA336A; font-weight: bold;
	}.issueddrugrow{background-color: rgb(177, 212, 146) !important;}	.statusclosedrugrow{background-color:#fbb87d !important;
}.fancybox-inner {
    overflow: hidden; height: 500px !important;}.fancybox-nav {
    position: absolute;
    top: 100px !important;
}	
.iconText {
    font-size: 9px;
    font-weight: bold;
    text-align: center;
} #opno { width: 24px;  height: 24px;font-size: 9px; font-weight: bold;text-align: center;}.iconText1 {font-size: 9px;     font-weight: bold;     text-align: center;     }
.ui-tabs .ui-tabs-nav li a {
    float: left;
    padding: .5em 10px;
    text-decoration: none; }	
 ./* hyperLink{
				color:#0000ff !important; }
			.hyperLink:hover{
				color: red !important; }	*/ 
</style>
<link rel="stylesheet prefetch" href="css/jquery.fancybox.min.css">		
<script src="js/jquery.waypoints.min.js"></script><script src="js/jquery.stellar.min.js"></script><script src="js/jquery.fancybox.min.js"></script>
	<script>
		function refreshParent() { }
	</script>
	<script>
	function checkAvailablityExternalCat(){ 
									  saveVitals(); var saveButton = document.getElementById('saveVitalBtn'); var updateButton=document.getElementById('updateVitalBtn');saveButton.disabled = true;  updateButton.disabled=true;  setTimeout(function() { updateButton.disabled = false;  }, 3000);
									  setTimeout(function() { saveButton.disabled = false;  }, 3000);
}
	function calculatePounds(){
			var cms = 0;    var age = 0; var val =document.getElementById('weight').value; cms = document.getElementById('height').value; var bmi = 0;
			if(cms!="" && cms!=0 && val !="" && val !=0){
				bmi = val/((cms/100)*(cms/100)); }
			document.getElementById('bmiVit').value = bmi.toFixed(2); }
		function valid(elem,field) {
			if (isNaN(elem.value)) {
			alert("Must input numbers");
			document.getElementById(field).value=document.getElementById(field).value.substring(0,document.getElementById(field).value.length-1);
			return false;  }
		  if(document.getElementById(field).value.length>6){
			  alert("Only 6 characters  is allowed");
			  document.getElementById(field).value=document.getElementById(field).value.substring(0,6);
			  return false;  }   }
			  function saveVitals(){
		var epdId=document.getElementById('episodeId').value; var patId=document.getElementById('patientId').value;var cbg=document.getElementById('cbg').value;var pulseRate=document.getElementById('pulseRate').value;var heartRate=document.getElementById('heart').value;
		var resp=document.getElementById('resp').value;var lowBP=document.getElementById('lowBP').value;var highBP=document.getElementById('highBP').value;
		var tempc=document.getElementById('tempc').value;var spo=document.getElementById('spo').value;var height=document.getElementById('height').value;
		var weight=document.getElementById('weight').value;var bmiVit=document.getElementById('bmiVit').value;
		if(document.getElementById('cbg').value!="" || document.getElementById('pulseRate').value!="" || document.getElementById('tempc').value!="" || document.getElementById('heart').value!="" || document.getElementById('resp').value!="" || document.getElementById('lowBP').value!="" || document.getElementById('highBP').value!="" || document.getElementById('spo').value!=""  || document.getElementById('height').value!="" || document.getElementById('weight').value!="" ){ var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveVitals&patientId="+patId+"&episodeId="+epdId+"&cbg="+cbg+"&pulseRate="+pulseRate+"&pulse="+heartRate+"&respiration="+resp+"&bloodPressureSBP="+lowBP+"&bloodPressureDBP="+highBP+"&temperatureF="+tempc+"&spo2="+spo+"&height="+height+"&weight="+weight+"&bmiVit="+bmiVit,$( "#clinicalForm" ).serialize(), {type: "data",success: function (data) {	}	})
							.done(function(responseText) { 
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Clinical Vitals Save', 
									message:  responseText, 
									timeout:   3000 
								});
								document.getElementById('updateVitalBtn').style.display='table-row';document.getElementById('clearVitalBtn').style.display='table-row';
								document.getElementById('saveVitalBtn').style.display='none';
								getLatestVitals();
	})}else{
		jQuery.blockUI({ theme:     true, title:    'Clinical Vitals Save', message:  "Please Select Atleast One Vital Text Box", timeout:   3000 });
}   }
	</script>
	<script>$( "#tabs" ).tabs();</script>
</body> 