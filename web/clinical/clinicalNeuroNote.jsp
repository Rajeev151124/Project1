<%@ page import="com.cgsl.neura.bean.PatientClinicalRecordTbl" %>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterReviewSystemsTbl" %>
<%@ page import="com.cgsl.neura.bean.ReviewOfSystemsItemsTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterGeneralExaminationTbl" %>
<%@ page import="com.cgsl.neura.bean.MasterGeneralExamItemsTbl" %>
<%@ page import="com.cgsl.neura.bean.ShedulingDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Enumeration"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="crheadervo" class="com.cgsl.neura.bean.PatientClinicalRecordTbl" scope="page" /><jsp:useBean id="sch" class="com.cgsl.neura.bean.ShedulingDetailsTbl" scope="page" /><%	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	if(request.getAttribute("crheadervo")!=null){
		crheadervo = (PatientClinicalRecordTbl)request.getAttribute("crheadervo");
	}	
	String patId=request.getParameter("patientId");
	String epdId=request.getParameter("episodeId");
	String epdType=request.getParameter("epdType");
	String consDocId=request.getParameter("consDocId");
	String consDocName=request.getParameter("consDocName");
	String medDisDate=request.getParameter("medDisDate");
	Integer consDeptId = 0;
	Hashtable departmentHt = util.getDepartmentListByCondition();String ipaddress	=	request.getServerName();int port =	request.getLocalPort();
	%>
<!DOCTYPE html>
<html>
<head>
	<meta name="viewport" content="width=device-width, initial-scale=1.0">
<link type="text/css" rel="stylesheet" href="css/style.css"/>
<link type="text/css" rel="stylesheet" href="css/clinicalNeura.css"/>
<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
<link type="text/css" rel="stylesheet" href="css/template.css"/>
<link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css">
<script language="javaScript" type="text/javascript" src="js/clinicalRecordLoadScript.js"></script>
<script src="autocompleteManager/cgslJquery.js"></script>
<script src="autocompleteManager/jquery-ui.js"></script>
<script src="js/jquery.ui.timepicker.js"></script>
<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript">
</script>
<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.blockUI.js"></script>
<script type="text/javascript" src="js/jquery.session.js"></script>
<script type="text/javascript" src="js/jquery.sidr.min.js"></script>
<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
<script language="javaScript" type="text/javascript" src="js/calendar.js"></script>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
<script language="javaScript" type="text/javascript" src="js/clinicalNeuroNoteScript.js"></script>
<script language="javaScript" type="text/javascript" src="js/clinicalNoteFun.js"></script>

<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/wrapr.js"></script>
<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/helper.js"></script>
<script language="javaScript" type="text/javascript" src="healthica-ABDM/js/system.js"></script>

		
<script src="js/descOTajax.js"></script>
<script src="js/clinicalScript.js"></script>
<style type="text/css">
			.ui-autocomplete-loading {
				background: white url('images/waitloader.gif') right center no-repeat;
			}
				#content{
					width: 100% !important;
					overflow-x: hidden;
				}
				#tblDrugs{
					font-size: 11px !important;
				}
				#tblDrugs,td {
					font-size: unset;
				}
		</style>
<script type="text/javascript">
			//window.moveTo(0,0); 
		//	window.resizeTo('_blank','scrollbars=1,resizable=1,width=800,left=0,top=0, bottom=0');
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status,gender,dob) {
				document.getElementById("patientID").value=id;
				document.getElementById("episodeID").value=episodeId;
				if(epiosdeType!='opd'){
					document.getElementById("ipinst").style.display='table-row';
				} else {
					document.getElementById("ipinst").style.display='none';
				}
				if(gender != 'Male') {
					document.getElementById("obstreticHry").style.display='table-row';
					document.getElementById("menstrualH").style.display='table-row';
				}
				document.getElementById("dob").value=dob;
				if(dob != ""){
					findAgeFromDOB(dob,'ageYear','ageMonth','ageDays','dob');
				}
				document.getElementById("gend").value=gender;
				document.getElementById("patName").value=firstName;
			}
            // added for allergen releated
		function getMaterialIdFromMaterialSFS(value){
		document.getElementById('allergenID').value=value;
		if(document.getElementById('allergenID').value!=null && document.getElementById('allergenID').value!=''){
		$("select[name='allergenID'] option[value='"+value+"']").attr("selected", true);
		}else{
			getAllergen(document.getElementById('allergyCategoryID').value,'allergenID',value);
		  }
		}
		// added for Generic releated
	   function getDrugMaterialIdFromMaterialSFS(val){
		document.getElementById('molecule').value=val;
		$("select[name='molecule'] option[value='"+val+"']").attr("selected", true);
		getDrugsBasedOnGeneric(val,'allergenID')
	}
			function getPat(){
				var patid= document.getElementById("patientID").value;
				var url='vitalsSFS.jsp?purpose=clinicalRecord&vitaltype=normal&patientID='+patid;
				MM_openBrWindow(url,'123','scrollbars=yes,width=1030,height=650')
			}
		
			function GetICDValueFromChild(id,purpose,code,desc) {
				if(purpose=="famHis"){
					document.getElementById("familyHistoryID").value=id;
					document.getElementById("familyHistory").value=code;
				} if(purpose  =="proDiag"){
					document.getElementById("pDiagnosisID").value=id;
					document.getElementById("provisionalDiagnosis").value=code;
					document.getElementById("provdesc").value=desc;
				} if(purpose  =="finDiag"){
					document.getElementById("fDiagnosisID").value=id;
					document.getElementById("finalDiagnosis").value=code;
					document.getElementById("finaldesc").value=desc;
				} if(purpose  =="drugs"){
					document.getElementById("drugsID").value=id;
					document.getElementById("drugs").value=id;
				}
			}

			function GetValueFromICD(idval,myVal,purpose,desc) {
				if(purpose=="famHis") {
					document.getElementById("familyHistoryID").value=idval;
					document.getElementById("familyHistory").value=myVal;
				} if(purpose=="proDiag") {
					document.getElementById("pDiagnosisID").value=idval;
					document.getElementById("provisionalDiagnosis").value=myVal;
				} if(purpose=="finDiag") {
					document.getElementById("fDiagnosisID").value=idval;
					document.getElementById("finalDiagnosis").value=myVal;
				} if(purpose=="drugs") {
					document.getElementById("drugsID").value=idval;
					document.getElementById("drugs").value=myVal;
				}
			}

			function getDrugValuesFromDrugSFS(idval,myVal,purpose,molecule,route,strength,stock) {
				if(purpose=="drugs"){
					document.getElementById("drugsID").value=idval;
					document.getElementById("drugs").value=myVal;
					document.getElementById("molecule").value=molecule;
					document.getElementById("route").value=route;
					document.getElementById("strength").value=strength;
					document.getElementById("stock").value=stock;
				}
			}

			function MM_openBrWindow(theURL,winName,features) {
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			function validations(target){
				var patientId	=	document.patientHistory.patientID.value;
				var episodeId	=	document.patientHistory.episodeID.value;
				var ccLength	=	document.getElementById('tablelength').value;
				var pmLength	=	document.getElementById('medicaltablelength').value;
				if(patientId==""){
					alert("Enter Patient ID");
					return false;
				} if(episodeId==""){
					alert("Enter Episode ID");
					return false;
				} if (ccLength < 1) {
					alert("Enter Chief Complaints");
					return false;
				} else {
					for(i=1;i<=ccLength;i++){
						var ccStartDate 	= 	document.getElementById("startDate"+i).value;
						var ccStartHr		=	document.getElementById("startHH"+i).value;
						var ccStartMin		=	document.getElementById("startMM"+i).value;
						var ccEndDate		=	document.getElementById("endDate"+i).value;
						var ccEndHr			=	document.getElementById("endHH"+i).value;
						var ccEndMin		=	document.getElementById("endMM"+i).value;
						if(ccStartDate != "" && ccEndDate != "" ) {
							var dt1   = parseInt(ccStartDate.substring(0,2),10); 
							var mon1  = parseInt(ccStartDate.substring(3,5),10);
							var yr1   = parseInt(ccStartDate.substring(6,10),10); 
							var dt2   = parseInt(ccEndDate.substring(0,2),10); 
							var mon2  = parseInt(ccEndDate.substring(3,5),10); 
							var yr2   = parseInt(ccEndDate.substring(6,10),10); 
							var stDate = new Date(yr1, mon1-1, dt1,ccStartHr,ccStartMin,0,0); 
							var edDate = new Date(yr2, mon2-1, dt2,ccEndHr,ccEndMin,0,0); 
							if(edDate < stDate) {
								alert("Cheif compliants End Date & End Time should be Greater than Start Date & Start Time");
								document.getElementById('tab1').click();
								document.getElementById("startHH"+i).focus();
								return false;
							}
						}
					}
				}
				if(	pmLength >= 1) {
					for(i=1;i<=pmLength;i++){
						var pmStartDate 	= 	document.getElementById("mstartDate"+i).value;
						var pmStartHr		=	document.getElementById("mstartHH"+i).value;
						var pmStartMin		=	document.getElementById("mstartMM"+i).value;
						var pmEndDate		=	document.getElementById("mendDate"+i).value;
						var pmEndHr			=	document.getElementById("mendHH"+i).value;
						var pmEndMin		=	document.getElementById("mendMM"+i).value;
						if(pmStartDate != "" && pmEndDate != "" ) {
							var dt1   = parseInt(pmStartDate.substring(0,2),10); 
							var mon1  = parseInt(pmStartDate.substring(3,5),10);
							var yr1   = parseInt(pmStartDate.substring(6,10),10); 
							var dt2   = parseInt(pmEndDate.substring(0,2),10); 
							var mon2  = parseInt(pmEndDate.substring(3,5),10); 
							var yr2   = parseInt(pmEndDate.substring(6,10),10); 
							var stDate = new Date(yr1, mon1-1, dt1,pmStartHr,pmStartMin,0,0); 
							var edDate = new Date(yr2, mon2-1, dt2,pmEndHr,pmEndMin,0,0); 
							if(edDate < stDate) {
								alert("Past Medical/Surgical History End Date & End Time should be Greater than Start Date & Start Time");
								document.getElementById('tab1').click();
								document.getElementById("mstartHH"+i).focus();
								return false;
							}
						}
					}
				}
				if (document.getElementById('provisionaltablelength').value < 1 && document.getElementById('finaltablelength').value < 1){
					alert("Enter Diagnosis");
					return false;
				}
				document.patientHistory.dispatch.value	=	target;
				return true;
			}
	var wind=""; 
			function printFile(consultationId){ // patientReport is process related Name this name should be same as given in controller print method also
				wind = window.open("Prints/Prescription"+consultationId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
	function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			$(document).ready(function(){
			$('#simple-menu').sidr();
				$("#patientHistory").validationEngine();
				document.getElementById("consDoctorId").value			=	'<%=consDocId%>';
				document.getElementById("consDoctorName").value			=	'<%=consDocName%>';
				document.getElementById("orderById").value				=	'<%=consDocId%>'
				document.getElementById("orderByName").value			=	'<%=consDocName%>';
				document.getElementById("orderByName").readOnly			=	true;
			<%	
				UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
				String deptArr	= "1085,1120,1278,1010,1011,1012";
				if(user.getEmpDetailsTbl()!= null && user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!=null && deptArr.contains(user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId().toString()) ){ %>
					document.getElementById('immunizationRow').style.display='table-row';
		<%		}
				int deptGR	=	0;
				if(user.getEmpDetailsTbl()!= null && user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!=null){ 
					deptGR	=	user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
				} %>
				document.getElementById("favUser").value = '<%=user.getUserId()%>';
		<%		if(request.getAttribute("ConsultationId")!=null) {
					String id = request.getAttribute("ConsultationId").toString(); %>
					printFile('<%=id%>');
		<%		} if(request.getAttribute("conStatus")!=null) {
					String dcID = (String)request.getAttribute("conStatus");	%>
					document.getElementById('tempId').value = '<%=(String)request.getAttribute("conStatus")%>';
					jQuery.blockUI( {
						theme:     true,
						title:    'Clinical Record',
						message:  "Clinical Record Created Successfully with ID : "+'<%=(String)request.getAttribute("conStatus")%>',
						timeout:   2000
					});
		<%		} 
				EpisodeDetailsTbl ed 	=	null;
				if(request.getAttribute("episodeBean") != null) {
					ed 						=	(EpisodeDetailsTbl)request.getAttribute("episodeBean");	
					 int MedicalLeaveValue = 0;
					MedicalLeaveValue = util.getLatestNumberOfDays(ed.getPatientDetailsTbl().getPatientId(),ed.getEpisodeId());%>
                     if('<%=MedicalLeaveValue%>'>0){
                     document.getElementById('numDays').value='<%=MedicalLeaveValue%>'
					 document.getElementById('recommendYes').checked=true;
                       showDaysInput();
                     }
                     <%if(ed.getTatId()!=null){%>
						document.getElementById('tatId').value	=	'<%=ed.getTatId()%>';
		<%			} %>

					//Rahiman added code here 
					 //alert("<%=ed.getOpConsultLinked()%>");
					<%if(ed.getOpConsultLinked() != null && ed.getOpConsultLinked().equals("true") ) { %>
					document.getElementById('BooleanFlag').value='<%=ed.getOpConsultLinked()%>';
					document.getElementById('adbmM2OPConsult').disabled=true;
					document.getElementById('adbmM2OPConsult').checked=true;
					<%}else{%>
					document.getElementById('BooleanFlag').value='<%=ed.getOpConsultLinked()%>';
					document.getElementById('adbmM2OPConsult').disabled=false;
					<%}%>
					// This line was commented out by Anil Kumar due to a OP note issue.... 
					//window.opener.close();
					//Rahiman added code end here

					<%
					consDeptId = ed.getMasterDepartmentTbl().getDeptId(); if(ed.getSignOfTime()!=null){%>  document.getElementById("mainSignOff").disabled = true;document.getElementById("mainRecord").disabled = true; <%}%>
					document.getElementById('patientID').value	=	'<%=ed.getPatientDetailsTbl().getPatientId()%>';
					var patientValue = '<%=ed.getPatientDetailsTbl().getPatientId()%>';var request1 = new XMLHttpRequest();
					request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg', true);
					request1.send();request1.onload = function() { status = request1.status;if (request1.status == 200){  
					document.getElementById('photoCard1').style.display='block';
					document.getElementById("photoCard1").innerHTML                = '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientValue+'.jpg" alt="Photo" height="80" width="80">';				 } else {}}
					document.getElementById('episodeID').value	=	'<%=ed.getEpisodeId()%>';
					document.getElementById("temp").style.display = "none";
		<%			if(!ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Male")) { %>
						document.getElementById("obstreticHry").style.display	=	'table-row';
						document.getElementById("menstrualH").style.display		=	'table-row';
		<%			}if(ed.getPatientDetailsTbl().getDob()!=null){	%>
						var dob 									=	'<%=sdf.format(ed.getPatientDetailsTbl().getDob())%>';
						document.getElementById("dob").value		=	dob;
						if(dob != "") {
							//findAgeFromDOB(dob,'ageYear','ageMonth','ageDays','dob');
						}
		<%			}%>				
					document.getElementById("gend").value		=	'<%=ed.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
					//document.getElementById("patName").value	= 	'<%=ed.getPatientDetailsTbl().getFirstName()%>';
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
					
		<%			if(ed.getEpisodeType().equalsIgnoreCase("opd") || ed.getEpisodeType().equalsIgnoreCase("hlck") || ed.getEpisodeType().equalsIgnoreCase("proc") ||ed.getEpisodeType().equalsIgnoreCase("tc")){	%>
		               
						document.getElementById('adviceAdmissionRow').style.display = "table-row";
						document.getElementById("patId").innerHTML				=	window.opener.document.getElementById('patId').innerHTML;
						document.getElementById("patName").innerHTML			=	window.opener.document.getElementById('patName').innerHTML;
						document.getElementById("patName").setAttribute('title',window.opener.document.getElementById('patName').getAttribute('title'));
						document.getElementById("abhaName").value			=	window.opener.document.getElementById('abhaName').value;
						document.getElementById("visit").innerHTML				=	window.opener.document.getElementById('visit').innerHTML;
						
						document.getElementById("years").innerHTML				=	window.opener.document.getElementById('years').innerHTML;
						document.getElementById("gender").innerHTML				=	window.opener.document.getElementById('gender').innerHTML;
						document.getElementById("bloodGroup").innerHTML			=	window.opener.document.getElementById('bloodGroup').innerHTML;
						
						document.getElementById("speciality").innerHTML			=	window.opener.document.getElementById('speciality').innerHTML;
						document.getElementById("doctor").innerHTML				=	window.opener.document.getElementById('doctor').innerHTML;
						document.getElementById("doctor").setAttribute('title',window.opener.document.getElementById('doctor').getAttribute('title'));
						document.getElementById("dateOfAdmission").innerHTML	=	window.opener.document.getElementById('dateOfAdmission').innerHTML;
						document.getElementById("admissionDateTime").value		=	window.opener.document.getElementById('admissionDateTime').value;
		<%			}else{	%>
			
						document.getElementById("patId").innerHTML				=	window.opener.document.getElementById('patId').innerHTML;
						document.getElementById("patName").innerHTML			=	window.opener.document.getElementById('patName').innerHTML;
						document.getElementById("patName").setAttribute('title',window.opener.document.getElementById('patName').getAttribute('title'));
						document.getElementById("abhaName").value			=	window.opener.document.getElementById('abhaName').value;
						document.getElementById("visit").innerHTML				=	window.opener.document.getElementById('visit').innerHTML;
						
						document.getElementById("years").innerHTML				=	window.opener.document.getElementById('years').innerHTML;
						document.getElementById("gender").innerHTML				=	window.opener.document.getElementById('gender').innerHTML;
						document.getElementById("bloodGroup").innerHTML			=	window.opener.document.getElementById('bloodGroup').innerHTML;
						
						document.getElementById("speciality").innerHTML			=	window.opener.document.getElementById('speciality').innerHTML;
						document.getElementById("doctor").innerHTML				=	window.opener.document.getElementById('doctor').innerHTML;
						document.getElementById("doctor").setAttribute('title',window.opener.document.getElementById('doctor').getAttribute('title'));
						document.getElementById("admittingDoctor").innerHTML	=	window.opener.document.getElementById('admittingDoctor').innerHTML;
						
						document.getElementById("dateOfAdmission").innerHTML	=	window.opener.document.getElementById('dateOfAdmission').innerHTML;
						document.getElementById("nursingStationView").innerHTML	=	window.opener.document.getElementById('nursingStationView').innerHTML;
						document.getElementById("bedNameView").innerHTML		=	window.opener.document.getElementById('bedNameView').innerHTML;
						document.getElementById("dischargeDate").innerHTML		=	window.opener.document.getElementById('dischargeDate').innerHTML;
						document.getElementById("admissionDateTime").value		=	window.opener.document.getElementById('admissionDateTime').value;
						document.getElementById("dischargeDateTime").value		=	window.opener.document.getElementById('dischargeDateTime').value;
		<%			}	%>
					document.getElementById("payrCategory").innerHTML = window.opener.document.getElementById('payrCategory').innerHTML;
					document.getElementById("phoneNo").value = window.opener.document.getElementById('phoneNo').value;
					document.getElementById('noteSignOfUser1').value = window.opener.document.getElementById('signOfUser').value;
					document.getElementById('noteSignOftime1').value = window.opener.document.getElementById('signOftime').value;
		<%		}
				if(request.getAttribute("encounterStatus")!=null && !request.getAttribute("encounterStatus").equals("") && request.getAttribute("encounterStatus").equals("close")){	%>
					//Akshat
					document.getElementById('cheCompSaveBtn').style		=	'display:none';
					document.getElementById('allergySave').style		=	'display:none';
					document.getElementById('historySaveBtn').style		=	'display:none';
					document.getElementById('rosSaveBtn').style			=	'display:none';
					document.getElementById('genExamSaveBtn').style		=	'display:none';
					document.getElementById('diagnosisSave').style		=	'display:none';
					document.getElementById('orderSave').style			=	'display:none';
					document.getElementById('appointmentButn').style	=	'display:none';
					document.getElementById('mainSignOff').style		=	'display:none';
					document.getElementById('mainRecord').style		=	'display:none';
			<%	}
				if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterEmpTypeTbl()!=null){
					String empTypeId1	=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId().toString();
					if(empTypeId1.equals("1086") || empTypeId1.equals("1106") || empTypeId1.equals("1001")){
						String loginDocName = 	"";
						if(user.getEmpDetailsTbl()!=null){
							loginDocName = util.getDoctorFullName(user.getEmpDetailsTbl());
						}%>
						document.getElementById("orderById").value				=	'<%=consDocId%>'
						document.getElementById("orderByName").value			=	'<%=consDocName%>';
						document.getElementById("orderByName").readOnly			=	true;
				<%	}	
				}%>
				
				document.getElementById("abhaAddress").innerHTML	=window.opener.document.getElementById('abhaAddress').innerHTML;
				document.getElementById("abhaNumber").innerHTML	=window.opener.document.getElementById('abhaNumber').innerHTML;
				document.getElementById("mobileAppend").value	=window.opener.document.getElementById('phoneNo').value;


				document.getElementById('tab1').click();
				chiefComplaintsSearch();getChiefComplaintsBasedOnSpeciality(window.opener.document.getElementById("fromSpecialityName").value,'chiefComplaintDraft');		getPreviousAllergies();getLatestVitals();getMedicationHistoryDataWhileLoad();//for all forms
				getPastMedicationAndSurgicalHistoryDataWhileLoad();getOccupationHistoryDataWhileLoad();getFamilyHistoryDataWhileLoad();getSocialTableWhileLoad();getMensturalHistoryTableWhileLoad();getObstraticHistoryTableWhileLoad();getChildBirthHistoryTableWhileLoad();getImmunizationHistoryDataWhileLoad();getRosWhileLoad();getGeneralExaminationsWhileLoad();getLevelWiseExaminationsWhileLoad();getDiagnosisWhileLoad('clinical');
				if(document.getElementById("abhaAddress").innerHTML =='' || document.getElementById("abhaNumber").innerHTML =='' ){document.getElementById('adbmM2OPConsult').style.display="none";document.getElementById('linkAbha').style.display="none";return false;
					}else{document.getElementById('adbmM2OPConsult').style.display="inline-block";document.getElementById('linkAbha').style.display="inline-block";} });
					function createThumbNailForPhoto(imag){imag = 'data:image/png;base64,'+imag;photoCard.setAttribute("src", imag);}	
					function getPreviousAllergies(){var str="";
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getAllergies&patientId="+document.getElementById('patientID').value+"&episodeId="+document.getElementById('episodeID').value,
					dataType:"json",
					success: function(data){
						if(data.Allergies.length){
							$.each(data.Allergies, function(i,data){
									if(data.noAllergy==""){
										if(data.allergen!=""){
											 if(str=="" && data.StatusValue!='Close'  ){
												 str	= data.allergen;
											}else if(data.StatusValue!='Close'){
												str	= str+", "+data.allergen;
											}else{
												
											}
										}
								}	
							});
							if(str!=""){document.getElementById("allergiesMain").innerHTML	=	str;
							}else{document.getElementById("allergiesMain").innerHTML	=	"NKA";
							}
						}
					}
				});
			}
			
					function getLatestVitals(){document.getElementById("lowBP").innerHTML = "";document.getElementById("highBP").innerHTML = "";document.getElementById("heart").innerHTML = "";document.getElementById("tempc").innerHTML = "";document.getElementById("weight").innerHTML = "";
						document.getElementById("height").innerHTML = "";
						document.getElementById("resp").innerHTML = "";
						document.getElementById("spo").innerHTML = "";
						document.getElementById("bmiVit").innerHTML = "";
						document.getElementById("pulseRate").innerHTML = "";  //Added by srikar for vitals
						document.getElementById("cbg").innerHTML = "";//End here
						document.getElementById("vitGenTime").innerHTML = ""; // alert("----"+document.getElementById('episodeID').value);
						var j = 0;
				$.ajax({
					type: "POST",
					url: "clinicalRecordAjaxAction.do?dispatch=getLatestVitals&patientId="+document.getElementById('patientID').value+"&episodeId="+document.getElementById('episodeID').value,
					dataType:"json",
					success: function(data){
						if(data.Vitals.length){ 
							$.each(data.Vitals, function(i,data){
								if(data.bps!="" && document.getElementById("lowBP").innerHTML==""){
									document.getElementById("lowBP").innerHTML=data.bps;
									j++;
								}
								if(data.bpd!="" && document.getElementById("highBP").innerHTML==""){
									document.getElementById("highBP").innerHTML=data.bpd;
									j++;
								}
								if(data.heart!="" && document.getElementById("heart").innerHTML==""){
									document.getElementById("heart").innerHTML=data.heart;
									j++;
								}
								if(data.tempc!="" && document.getElementById("tempc").innerHTML==""){
									var xx	=	data.tempc;// data.tempc*1.8+32  commented based on the rised issue.
									document.getElementById("tempc").innerHTML=data.tempc;
									j++;
								}
								if(data.weight!="" && document.getElementById("weight").innerHTML==""){
									document.getElementById("weight").innerHTML=data.weight;
									j++;
								}
								if(data.height!="" && document.getElementById("height").innerHTML==""){
									document.getElementById("height").innerHTML=data.height;
									j++;
								}
								if(data.resp!="" && document.getElementById("resp").innerHTML==""){
									document.getElementById("resp").innerHTML=data.resp;
									j++;
								}
								if(data.spo!="" && document.getElementById("spo").innerHTML==""){
									document.getElementById("spo").innerHTML=data.spo;
									j++;
								}
								if(data.bmi!="" && document.getElementById("bmiVit").innerHTML==""){
									document.getElementById("bmiVit").innerHTML=data.bmi;
									j++;
								}
								if(data.genTime!="" && document.getElementById("vitGenTime").innerHTML==""){
									document.getElementById("vitGenTime").innerHTML=data.genTime;
								}
								if(data.pulseRate!="" && document.getElementById("pulseRate").innerHTML==""){//Added by srikar for vitals
									document.getElementById("pulseRate").innerHTML=data.pulseRate;
									j++;
								}
								if(data.cbg!="" && document.getElementById("cbg").innerHTML==""){
									document.getElementById("cbg").innerHTML=data.cbg;
									j++;
								}//End here
								if(j>=11){
									return false;
								}
							});
						}
					}
				});
			}
		function signOffFullNotes(){// added for sign off 
		OpconsultLinkLab();
				document.getElementById("mainRecord").disabled = true;
				document.getElementById("mainSignOff").disabled = true;
                 var tatId = document.getElementById('tatId').value;
			    var patId=document.getElementById('patientID').value;
				var epdId=document.getElementById('episodeID').value;
				document.getElementById("cheCompSignOffBtn").click();	
				document.getElementById("examinationSignOffBtn").click();
				document.getElementById("historySignOffBtn").click();	
				document.getElementById("rosSignOffBtn").click();	
				document.getElementById("genExamSignOffBtn").click();	
				document.getElementById("diagnosisSignOff").click();
				var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=updateEpisodeTableForSignOff&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId+"&signOff=yes",{type: "data",success: function (data) {	}	})
								.done(function(responseText) {
									jQuery.blockUI( { 
										theme:     true, 
										title:    'Note', 
										message:  responseText, 
										timeout:   2000 
									}); document.getElementById("mainSignOff").disabled = true;
									document.getElementById("mainSignOff").disabled = true;
								});
								getPastMedicationAndSurgicalHistoryDataWhileLoadForPreviousEncounter(); 
								getFamilyHistoryForcheckPreviousData();
								getOccupationHistoryForPreviousEncounter();
								getMedicationHistoryPreviousEncounter();
								getSocialHistoryPreviousEncounter();
				}
					function recordFullNotes(){  
					   var tatId=document.getElementById('tatId').value;
						document.getElementById("mainRecord").disabled	=	true;
						document.getElementById("mainSignOff").disabled	=	true;
						document.getElementById("cheCompSaveBtn").click();
						document.getElementById("examinationSaveBtn").click();
						document.getElementById("historySaveBtn").click();	
						document.getElementById("rosSaveBtn").click();	
						document.getElementById("genExamSaveBtn").click();	
						document.getElementById("diagnosisSave").click();
				
				var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=updateTatTblWhileRecord&tatId="+tatId,{type: "data",success: function (data) {	}	})
					.done(function(responseText) {});
                 // document.getElementById("print_preview").click();
                   //document.getElementById('tab7').click();
				document.getElementById("mainRecord").disabled	=	false;
				document.getElementById("mainSignOff").disabled	=	false;
				alert('Note Recorded Successfully');
			}
			function checkQuote() {
				if(event.keyCode == 34 || event.keyCode == 39) {//double quotes //single quotes
					event.keyCode = 0;
					return false;
				}
				if(event.keyCode == 60 || event.keyCode == 62) {//< and >
					event.keyCode = 0;
					return false;
				}
				if(event.keyCode == 27 || event.keyCode == 92 ||event.keyCode == 124) {//escape,pipe,backslash
					event.keyCode = 0;
					return false;
				}
			}
			function checkQuoteForRemarks(it){
				if(event.keyCode == 13) {//Enter
	                event.keyCode = 0;
	                return false;
                }
				if(event.keyCode == 34 || event.keyCode == 39) {//double quotes //single quotes
					event.keyCode = 0;
					return false;
				}
				if(event.keyCode == 60 || event.keyCode == 62) {//< and >
					event.keyCode = 0;
					return false;
				}
				if(event.keyCode == 27 || event.keyCode == 92 ||event.keyCode == 124) {//escape,pipe,backslash
					event.keyCode = 0;
					return false;
				}
				var remarksLen = document.getElementById("remarkss"+it).value.length;
                if(remarksLen >= 100){
                	event.keyCode = 0;
                    return false;
                }
			}
		</script>
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
			.hyperLink{
				color:#0000ff !important;
			}
			.hyperLink:hover{
				color: red !important;
			}
		</style>
</head>
<body>        
<div id="content">
  <div id="wrapper1">
		<input type="hidden" id="dischargeDateTime" name="dischargeDateTime"/>
		<input type="hidden" id="admissionDateTime" name="admissionDateTime"/>
		<input type="hidden" name="noteSignOfUser1" id="noteSignOfUser1" />
		<input type="hidden" name="noteSignOftime1" id="noteSignOftime1" />
	<%	if(ed!=null && ed.getEpisodeType()!=null){
			if(ed.getEpisodeType().equalsIgnoreCase("opd") || ed.getEpisodeType().equalsIgnoreCase("hlck") || ed.getEpisodeType().equalsIgnoreCase("proc") ||ed.getEpisodeType().equalsIgnoreCase("tc")){%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" >
								<table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
									<tr align="left">
										<td width="10%">Patient Name</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
										<td width="10%">Encounter ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
										<td width="20%" rowspan="4" align="right"><div id="photoCard1" ><img id="photoCard" width="80" height="80"></div></td>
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
									<td align="left">Category</td>
									<td align="left">:&nbsp;&nbsp;<strong><label class="payerLabelChange" id="payrCategory" value=""></label></strong><input type="hidden" id="phoneNo" name="phoneNo" /></td>
									
									<td align="left">ABHA Address</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaAddress" name="abhaAddress"></label></strong></td>
													<td align="left">ABHA Number</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaNumber" name="abhaNumber"></label></strong></td>
									
									</tr>
									<tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td></tr>
								</table>
							</div>
							<!--<div id="patientbannerRight" class="patientbannerRight"></div>-->
						</td>
					</tr>
				</table>
<%			}else{%>
				<table width="100%">
					<tr>
						<td>
							<div id="patientBanner" >
								<table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
									<tr align="left">
										<td width="10%">Patient Name</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
										<td width="10%">Encounter ID</td>
										<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
										<td rowspan="4" valign="middle"></td>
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
										<td>Admitting Doctor</td>
										<td>:&nbsp;&nbsp;<strong><label id="admittingDoctor" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr align="left"> 
										<td>Date of Admission</td>
										<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
										<td>Discharge Date</td>
										<td>:&nbsp;&nbsp;<strong><label id="dischargeDate" value=""></label></strong></td>
										<td width="11%">Nursing Station/Bed</td>
										<td>:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong> / <strong><label id="bedNameView" value=""></label></strong></td>
										<td></td>
									</tr>
									<tr>
									<td align="left">Category</td>
									<td align="left">:&nbsp;&nbsp;<strong><label class="payerLabelChange" id="payrCategory" value=""></label></strong><input type="hidden" id="phoneNo" name="phoneNo" /></td>
									
									<td align="left">ABHA Address</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaAddress" name="abhaAddress"></label></strong></td>
													<td align="left">ABHA Number</td>
													<td align="left">:&nbsp;&nbsp;<strong><label id="abhaNumber" name="abhaNumber"></label></strong></td>
									</tr>
									<tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td></tr>
								</table>
							</div>
							<!--<div id="patientbannerRight" class="patientbannerRight"></div>-->
						</td>
					</tr>
				</table>
<%			}
		}%>
	<table width="100%" border="0">
		<tr>
			<td>
				<table width="100%">
					<tr>
						<td colspan ='7' align='left'><strong>Vitals - Recorded at:</strong><span style="font-size:12px; font-weight:bold"> <label id="vitGenTime"></label> </span></td>
						<td  align="right" width="250px;">
							<input type="button" name="mainRecord" id="mainRecord" value="Record" style=" background-color: #00FF00; " onclick="recordFullNotes()"/>
						<!-- Abdm Check box start here -->
								<input type="checkbox" name="adbmM2OPConsult" id="adbmM2OPConsult" ><lable  id="linkAbha">Link with ABHA</lable>
								<!-- Abdm Check box end here -->
								

							<input type="button" name="mainSignOff" id="mainSignOff" value="Sign Off" style=" background-color: #00FF00; " onclick="signOffFullNotes()"/>
						</td>
					</tr>
					<tr>
										<td>Pulse Rate:<span style="font-size:12px; font-weight:bold"> <label id="pulseRate"></label> /min</span></td>
										<td>Temp:<span style="font-size:12px; font-weight:bold"> <label id="tempc"></label> <sup> o</sup>F</span></td>
										<td>Heart Rate:<span style="font-size:12px; font-weight:bold"> <label id="heart"></label> /min</span></td>
										<td>Resp:<span style="font-size:12px; font-weight:bold"> <label id="resp"></label> /min</span></td>
										<td>BP:<span style="font-size:12px; font-weight:bold"> <label id="lowBP"></label>/<label id="highBP"></label>  mmHg</span></td>
										<tr>
										<td colspan ='1' >CBG:<span style="font-size:12px; font-weight:bold"> <label id="cbg"></label> mg/dl</span></td>
										<td>SPO2:<span style="font-size:12px; font-weight:bold"> <label id="spo"></label> %</span></td>
										<td>Weight:<span style="font-size:12px; font-weight:bold"> <label id="weight"></label>  kgs</span></td>
										<td>Height:<span style="font-size:12px; font-weight:bold"> <label id="height"></label>  cms</span></td>
										<td>BMI:<span style="font-size:12px; font-weight:bold"><label id="bmiVit"></label></td>
										</tr>
					</tr>
				</table>
			</td>
		</tr>
		<td align="left" width="38%">
				<strong>Allergies:</strong><label id="allergiesMain"></label>	
	    </td>
	  <!--   <tr><td align="left" width="38%">

					           <a href="#" onclick="openNewJSP();" class="hyperLink"><b>Old Clinical Records</b></a>
		</td></tr> -->
	</table>
	<!-- <script>
	   function openNewJSP() {  
			MM_openBrWindow('patOldClinicalRecords.jsp?patId='+document.getElementById("patId").innerHTML,'','width=750,height=900,scrollbars=yes');	  
		}
	</script> -->
	<!--<form name="patientHistory" id="patientHistory"  action="saveclinicalrecord.do" method="post" encType="multipart/form-data">-->
    <div class="webfx-main-body">
      <!-- begin tab pane -->
      <div class="tab-pane" id="article-tab">
        <script type="text/javascript">
			tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
		</script>
        <!--  BEGIN OF CHEIF COMPLAINTS  -->
        <div class="tab-page" id="usage-page" >
          <h2 id="tab1" class="tab">Chief Complaints</h2>
          <script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "usage-page" ) );
								</script>
          <script>
								function checkStartDate(stDate,endDate,row) {
										if(document.getElementById(endDate+row).value != "") {
											checkDateValid(stDate,endDate,row);
										}
									}
								function checkEndDate(stDate,endDate,row) {
										if(document.getElementById(stDate+row).value != "") {
											checkDateValid(stDate,endDate,row);
										} else {
											alert("First Select Start Date");
											document.getElementById(endDate+row).value = "";
										}
									}
			
									function checkDateValid(stDate,endDate,row){
										var ft = document.getElementById(stDate+row).value;
										var tt = document.getElementById(endDate+row).value;
										var fdate = new Date();
										var frmArr = ft.split("/");
										fdate.setFullYear(frmArr[2],frmArr[1]-1,frmArr[0]);
										var tDate = new Date();
										var toArr = tt.split("/");
										tDate.setFullYear(toArr[2],toArr[1]-1,toArr[0]);
										if(tDate.getTime() < fdate.getTime()){
											alert("End date should be greater than start date");
											document.getElementById(endDate+row).value = "";
											document.getElementById(endDate+row).focus();
											return false;
										}	
									}
			
									function checkTimes(stDate,endDate,stHr,stMin,endHr,endMin,row) {
										if(document.getElementById(stDate+row).value != "" && document.getElementById(endDate+row).value != "" ) {
											var ccStartDate = 	document.getElementById(stDate+row).value;
											var ccEndDate	=	document.getElementById(endDate+row).value;
											var dt1   		= 	parseInt(ccStartDate.substring(0,2),10); 
											var mon1  		= 	parseInt(ccStartDate.substring(3,5),10);
											var yr1   		= 	parseInt(ccStartDate.substring(6,10),10); 
											var dt2   		= 	parseInt(ccEndDate.substring(0,2),10); 
											var mon2  		= 	parseInt(ccEndDate.substring(3,5),10); 
											var yr2  		=	parseInt(ccEndDate.substring(6,10),10);
											var stDate 		= 	new Date(yr1, mon1-1, dt1,document.getElementById(stHr+row).value,document.getElementById(stMin+row).value,0,0); 
											var edDate 		= 	new Date(yr2, mon2-1, dt2,document.getElementById(endHr+row).value,document.getElementById(endMin+row).value,0,0); 
											if(edDate < stDate) {
												alert("End Date & End Time should be Greater than Start Date & Start Time");
												document.getElementById(stHr+row).focus();
												return false;
											}
										}
									}

									function calculateEDD(date,edd){
										var lmp = new Date();
										var dateArr = date.split("/");
										lmp.setFullYear(dateArr[2],dateArr[1]-1,dateArr[0]);
										var tedd = new Date();
										tedd.setFullYear(lmp.getFullYear(),lmp.getMonth()+9,lmp.getDate()+7);
										var month = tedd.getMonth()+1;
										var eddvalue = tedd.getDate()+"/"+month+"/"+tedd.getFullYear();
										document.getElementById(edd).value = eddvalue;
										return true;
									}
									function disableDaysCycle(value,field){
										if(value!=""){
											if(value=="Irregular"){
												document.getElementById(field).disabled = true;
											}
											if(value=="Regular"){
												document.getElementById(field).disabled = false;
											}
										}
									}

									function set(target){
										document.patientHistory.dispatch.value	=	target;
									}
		//Opconsult link start here
		//alert("episode==="+document.getElementById("visit").innerHTML+"==="+"patId==="+document.getElementById("patId").innerHTML+"==="+"patName==="+document.getElementById("patName").innerHTML+"==="+"gender==="+document.getElementById("gender").innerHTML+"==="+"FullYear==="+window.opener.document.getElementById("FullYear").value+"==="+"abhaAddress"+window.opener.document.getElementById("abhaAddress").innerHTML+"==="+"abhaNumber==="+window.opener.document.getElementById("abhaNumber").innerHTML);
				async function OpconsultLinkLab() {
				console.log("episode==="+document.getElementById("visit").innerHTML+"==="+"patId==="+document.getElementById("patId").innerHTML+"==="+"patName==="+document.getElementById("abhaName").value+"==="+"gender==="+document.getElementById("gender").innerHTML+"==="+"FullYear==="+window.opener.document.getElementById("FullYear").value+"==="+"abhaAddress"+window.opener.document.getElementById("abhaAddress").innerHTML+"==="+"abhaNumber==="+window.opener.document.getElementById("abhaNumber").innerHTML);
				if(document.getElementById('BooleanFlag').value != "true" && (window.opener.document.getElementById("abhaAddress").innerHTML !='' ||  window.opener.document.getElementById("abhaNumber").innerHTML !='')){
				if(document.getElementById("adbmM2OPConsult").checked == true )
				{
				const records = [
				{
			id: "CN"+document.getElementById("visit").innerHTML,
			title: "OP Consult",
			}
			]
		const patient = {
			id: document.getElementById("patId").innerHTML,
			name: document.getElementById("abhaName").value,
			gender: document.getElementById("gender").innerHTML,
			birthYear: window.opener.document.getElementById("FullYear").value,
			abhaAddress: window.opener.document.getElementById("abhaAddress").innerHTML,
			abhaNumber: window.opener.document.getElementById("abhaNumber").innerHTML
		}

		const link = await wrapr.linkRecord('Records for '+formatDate(new Date()), patient, records, 'OPConsultation');
    
		if (link.status === false) {
			alert("Unable to link Record");
		}

	} else{
		const deeplink = await wrapr.deeplinkRecord(document.getElementById("mobileAppend").value);
		if (deeplink.status === false) {
			alert("Unable to deep link Record");
		}
	}
}
	//document.saveForm.dispatch.value	=	target;	
	
}
			//Opconsult link end here
			
									function PopupCenter(pageURL, title,w,h,criteria) {
										var pageURL				=	""+pageURL+"?criteria="+criteria;
										var left 				= 	(screen.width/2)-(w/2)+85;
										var top 				= 	(screen.height/2)-(h/2)-32;
										var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
										targetWin.focus();
									}
									
									function PopupCenterForScheduling(pageURL, title,w,h) {
										var patId				=	document.getElementById("patientID").value;
										var patName				=	document.getElementById("patName").value;
										var gender				=	document.getElementById("gend").value;
										var dob					=	document.getElementById("dob").value;
										var pageURL				=	""+pageURL+"?patId="+patId+"&patName="+patName+"&gender="+gender+"&dob="+dob;
										var left 				= 	(screen.width/2)-(w/2)+85;
										var top 				= 	(screen.height/2)-(h/2)-32;
										var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
										targetWin.focus();
									}

									function getScheduleDetails(){
										var pID = document.getElementById("patientID").value;
										getScheduleDetailsFromPatId(pID,'schedule','schedule','');
										var sch = document.getElementById("schedule").value;
										var schArr = sch.split(",");
									}
									function moveOptionsFrom(){
										var x=document.getElementById("chiefComplaintDraft");
										for (var i = 0; i < x.options.length; i++) {
											if(x.options[i].selected ==true){
												if ($('#'+x.options[i].value+'Row').length) {
													jQuery.blockUI( { 
														theme:     true, 
														title:    'Chief Complaint', 
														message:  'You have already added '+x.options[i].text+' !!', 
														timeout:   2000 
													});
												}else{
													addLevelWiseRowToChiefComplaintTable(x.options[i].value,x.options[i].text);
												}
												
											}
										}
									}
									function moveOptionsToHisIll(){
										var x=document.getElementById("chiefComplaintDraft");
										for (var i = 0; i < x.options.length; i++) {
											if(x.options[i].selected ==true){
										if ($('#chiefComplaint'+x.options[i].value).length) {
													jQuery.blockUI( { 
														theme:     true, 
														title:    'History Of Presenting Illness', 
														message:  'You have already added '+x.options[i].text+' !!', 
														timeout:   2000 
													});
												}else{
												addRowToHistoryIllnessTable(x.options[i].value,x.options[i].text);
												}	
											}
										}
									}
									function addRowToHistoryIllnessTable(ids,text){
										var mlastRow=document.getElementById('hisIllnessTbl').rows.length-1;
										var tbl = document.getElementById('hisIllnessTbl');
										var lastRow = tbl.rows.length;
										var iteration = lastRow+1;
										var row = tbl.insertRow(lastRow);
											row.id="chiefComplaint"+ids;
										var cell0 = row.insertCell(0);
										//cell0.style.width="30%";
										var el0=document.createElement("div");
										el0.id="hisIllnessName"+iteration;
										el0.name="hisIllnessName"+iteration;
										var textNode = document.createTextNode(text);
										el0.appendChild(textNode);
										el0.align="right";
										var el0h = document.createElement('input');
										el0h.type="hidden";
										el0h.id="hisIllnessId"+ iteration;
										el0h.name="hisIllnessId"+ iteration;
										el0h.value=ids;
										var el02h = document.createElement('input');
										el02h.type="hidden";
										el02h.id="hisIllnessPkId"+ iteration;
										el02h.name="hisIllnessPkId"+ iteration;
										el02h.value="";
										cell0.appendChild(el0h);
										cell0.appendChild(el02h);
										cell0.appendChild(el0);
										
										var cell01 = row.insertCell(1);
										//cell01.style.width="70%";
										var el01=document.createElement("textarea");
										if(ids=='others'){el01.value=text;}
										el01.id="hisIllnessDesc"+iteration;
										el01.name="hisIllnessDesc"+iteration;
										cell01.align="left";
										el01.setAttribute('class','underLine');
										cell01.appendChild(el01);
										
										var cell7 = row.insertCell(2);
										var el7 = document.createElement('img');
										el7.id = 'hisdel'+iteration;
										el7.name = 'hisdel'+iteration;
										if(ids=='others'){el7.src="";}else{el7.src="images/delete.png";}
										el7.onclick = function(event){deleteRecordFromHistoryIllnessTable(iteration)};
										cell7.appendChild(el7);
										
										document.getElementById('hisIllnessTblLen').value=iteration;
										
									}
									function deleteRecordFromHistoryIllnessTable(event) {
										var index= event;
										document.getElementById('hisdel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Remove?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('hisdel' + index).onclick			=	function(){deleteRecordFromHistoryIllnessTable(index)};
													},
													Yes: function () {
														var tbl 		= 	document.getElementById('hisIllnessTbl');
														var length  	= 	tbl.rows.length;
														if(length>0){
															var hisIllnessPkId		=	document.getElementById('hisIllnessPkId'+index).value;
															if(hisIllnessPkId!=""){
																$.ajax({
																	type: "GET",
																	url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=PatHistPresentIllnessTbl&column=patHistPresentIllnessId&id="+hisIllnessPkId,
																	success: function(data){ }
																});
															}
															document.getElementById("hisIllnessTbl").deleteRow(index-1);
															for(var i=parseInt(index)+1;i<=length;i++) {
																(function(i) {
																	var j	=	i-1;
																	document.getElementById('hisIllnessName' + i).id			=	'hisIllnessName' + j;
																	document.getElementById('hisIllnessName' + j).name			=	'hisIllnessName' + j;
																	document.getElementById('hisIllnessPkId' + i).id			=	'hisIllnessPkId' + j;
																	document.getElementById('hisIllnessPkId' + j).name			=	'hisIllnessPkId' + j;
																	document.getElementById('hisIllnessId' + i).id				=	'hisIllnessId' + j;
																	document.getElementById('hisIllnessId' + j).name			=	'hisIllnessId' + j;
																	document.getElementById('hisIllnessDesc' + i).id			=	'hisIllnessDesc' + j;
																	document.getElementById('hisIllnessDesc' + j).name			=	'hisIllnessDesc' + j;
																	document.getElementById('hisdel'+i).id						=	'hisdel'+j;
																	document.getElementById('hisdel'+j).name					=	'hisdel' + j;
																	document.getElementById('hisdel'+j).onclick					=	function(event){deleteRecordFromHistoryIllnessTable(j)};
																}(i));
															}
															document.getElementById('hisIllnessTblLen').value					=	length-1;
														}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('hisIllnessTblLen').value != 0){
														document.getElementById('hisdel' + index).onclick			=	function(){deleteRecordFromHistoryIllnessTable(index)};
													}
												}
											});
									}
									
									$('#cheCompSaveBtn').live('click', function (event) {
										var opt = $("#chiefComplaint :selected").length;
										var des= $('#cheifComText').val();
										if(opt!=0 || des!=""){
											
										}else{
											alert("Plese select any on option or enter text");
										}
									});
									
									$('#cheCompSaveBtn').live('click', function (event) {
										document.getElementById("cheCompSaveBtn").disabled	=	true;
										document.getElementById("cheCompSignOffBtn").disabled	=	true;
										var patId=document.getElementById('patientID').value;
										var epdId=document.getElementById('episodeID').value;
										var tatId=document.getElementById('tatId').value;	
											var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveLevelWiseCheifComplaintsData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId,$( "#cheifComplaintsForm" ).serialize(), {type: "data",success: function (data) {	}	})
																.done(function(responseText) {
																	$('#cheifComplaintsForm')[0].reset();
																	$('#chiefComplaintTbl').empty();
																	$('#hisIllnessTbl').empty();
																	$("#chiefComplaintTblLen").val("0");
																	$("#hisIllnessTblLen").val("");
																	document.getElementById("cheCompSaveBtn").disabled	=	false;
																	document.getElementById("cheCompSignOffBtn").disabled	=	false;
																	getLevelWiseChiefComplaintsWhileLoad();
																	getPatHistPresentIllnessWhileLoad();
																	getPainScoreWhileLoad();
																}) 
									});
									
									$('#cheCompSignOffBtn').live('click', function (event) {
										 document.getElementById("cheCompSignOffBtn").disabled	=	true;
										document.getElementById("cheCompSaveBtn").disabled		=	true;
										var patId=document.getElementById('patientID').value;
										var epdId=document.getElementById('episodeID').value;
										var tatId=document.getElementById('tatId').value;	
											var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveLevelWiseCheifComplaintsData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId+"&signOff=yes",$( "#cheifComplaintsForm" ).serialize(), {type: "data",success: function (data) {	}	})
																.done(function(responseText) {
																	$('#cheifComplaintsForm')[0].reset();
																	$('#chiefComplaintTbl').empty();
																	$('#hisIllnessTbl').empty();
																	$("#chiefComplaintTblLen").val("0");
																	$("#hisIllnessTblLen").val("");
																	document.getElementById("cheCompSaveBtn").disabled	=	false;
																	document.getElementById("cheCompSignOffBtn").disabled	=	false;
																	getLevelWiseChiefComplaintsWhileLoad();
																	getPatHistPresentIllnessWhileLoad();
																	getPainScoreWhileLoad();
																}) 
									});
									
									var chiefCompTable;
									function chiefComplaintsSearch(){
										var patId=document.getElementById('patientID').value;
										var chiefCompTable1 = $("#patCheifDetailsDetails").dataTable();
										chiefCompTable1.fnDestroy();
										chiefCompTable	=	$("#patCheifDetailsDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchChiefComplaints&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', chiefCompTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										chiefCompTable.fnSetColumnVis( 4, false,false );
										chiefCompTable.fnSetColumnVis( 0, false,false);
										chiefCompTable.fnSetColumnVis( 3, false,false);
										chiefCompTable.fnSetColumnVis( 6, false,false);
										return true;
									}
									
									var patIllnessTable;
									function patIllnessSearch(){
										var patId=document.getElementById('patientID').value;
										var patIllnessTable1 = $("#patIllenessHistoryDetails").dataTable();
										patIllnessTable1.fnDestroy();
										patIllnessTable	=	$("#patIllenessHistoryDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchIllnessHistory&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patIllnessTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patIllnessTable.fnSetColumnVis( 0, false,false );
									}
									
									function displayCCTabe(){
										$('#patIllenessHistoryDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patCheifDetailsDetails').parents('div.dataTables_wrapper').first().hide();
										document.getElementById('patIllenessHistoryDetails').style.display='none';
										document.getElementById('patCheifDetailsDetails').style.display='none';
									}
									
									$(function() {
										displayCCTabe();
										$('#searchChiefComp').change(function() {
											displayCCTabe();
											var hisVal=$('#searchChiefComp').val();
											if(hisVal=="illnessHistory"){
												document.getElementById('patIllenessHistoryDetails').style.display='table';
												patIllnessSearch();
											}if(hisVal=="chiefComplaintOpt"){
												document.getElementById('patCheifDetailsDetails').style.display='table';
												chiefComplaintsSearch();
											}
										});	
									});
									
									$('#tab1').live('click', function (event) {
										$('#cheifComText').attr('disabled',false);
										if(document.getElementById("chiefComplaintTblLen").value>0){
										}else{
											getLevelWiseChiefComplaintsWhileLoad();
										}
										if(document.getElementById("hisIllnessTblLen").value>0){
										}else{
										getPatHistPresentIllnessWhileLoad();
										}
										getPainScoreWhileLoad();
										});
									
									function SeverityCheck(){
										if(document.getElementById('Severity').checked){
											document.getElementById('SeverityCell').style.display='table-cell'
										}else{
											document.getElementById('SeverityCell').style.display='none'
										}
									}
									function SeverityCheck1(){
										if(document.getElementById('VisualAnalogScale').checked || document.getElementById('ImpairingADL').checked){
											document.getElementById('SeverityRemarks').style.display='table-cell'
										}else{
											document.getElementById('SeverityRemarks').style.display='none'
										}
									}
function clearAppointmentDate() {
    document.getElementById('appointmentDate').value = "";
    document.getElementById('fromHour').value = "";

    const appointmentDate = document.getElementById('appointmentDate');
   //alert(appointmentDate);
    if (appointmentDate.value === "") {
        appointmentDate.classList.remove('validate[required]');
    } else {
        appointmentDate.classList.add('validate[required]');
    }
    document.getElementById('fromHour').classList.remove('validate[required]');
}

								</script>
          <div id="basic-chief-content"></div>
          <form name="cheifComplaintsForm" id="cheifComplaintsForm">
            <div id="container">
              <div id="demo_jui">
                 <table id="patCheifDetailsDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Chief Complaint Header</th>
                      <th>Description</th>
                      <th>Chief Complaint Id</th>
                      <th>Chief Complaint</th> <th>Recorded By</th> <th>Recorded By</th> <th>Recorded Date</th> 
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
                <table id="patIllenessHistoryDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Illness</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
              </div>
            </div>
            <table width="100%" border="0">
              <tr>
                <td><fieldset class="step">
                  <legend>Search</legend>
                  </fieldset></td>
              </tr>
              <tr>
                <td><table>
                    <tr>
                      <td width="19%" align="right">Search Criteria</td>
                      <td width="67%" align="left"><select name="searchChiefComp" id="searchChiefComp" class="input_field_color" >
                          <option value="">Select</option>
                          <option value="illnessHistory">History Of Presenting Illness</option>
                          <option value="chiefComplaintOpt">Chief Complaint</option>
                        </select>
                      </td>
                    </tr>
                  </table></td>
              </tr>
              <tr>
                <td width="100%"><table width="100%">
                    <tr style="display:none;">
                      <td width=22% align="right">Patient ID <span class="mandatory">*</span></td>
                      <td width=78%><input type="text" name="patientID" id="patientID" class="input_field_medium validate[required]"  readonly value="<%=patId%>" />
                        <a id="temp" href="javascript:PopupCenter('patientOpenSFS.jsp','111',835,650,'search'); "><img border="0" src="images/icon_sfs.gif" class="icon"></a>&nbsp; &nbsp; &nbsp; </td>
                    </tr>
                    <tr style="display:none;">
                      <td  width=22% align="right">Episode ID <span class="mandatory">*</span></td>
                      <td><input type="text" maxlength="10" name="episodeID" id="episodeID" value="<%=epdId%>" class="input_field_medium" readonly />
                        <input type="hidden" name="maritalStatus" id="maritalStatus" value="<%="status" %>"/>
                        <input type="hidden" name="dob" id="dob" value=""/>
						<input type="hidden" name="tatId" id="tatId"/>
                        <input type="hidden" name="ageYear" id="ageYear" value=""/>
                        <input type="hidden" name="ageMonth" id="ageMonth" value=""/>
                        <input type="hidden" name="ageDays" id="ageDays" value=""/>
                        <input type="hidden" name="consDoctorId" id="consDoctorId" value="<%=consDocId%>"/>
                        <input type="hidden" name="consDoctorName" id="consDoctorName" value="<%=consDocName%>"/>
                        <input type="hidden" name="gend" id="gend" value=""/>
                        <input type="hidden" name="episodeType" id="episodeType" value="<%=epdType%>"/>
                      </td>
                    </tr>
                    <tr>
                      <table border="0" cellspacing="0" cellpadding="0" width="100%" class="chief_complaints">
                        <tr>
                          <td colspan="3"><fieldset>
                            <legend>Chief Complaints</legend>
                            </fieldset></td>
                        </tr>
						<tr>
							<td>Speciality</td>
						   <td>
								<select id="ccSpeciality" name="ccSpeciality" class="input_field_mdropdown validate[required]" onchange="getChiefComplaintsBasedOnSpeciality(this.value,'chiefComplaintDraft')" >
									<option value="">Select</option>
				<% 					try {
										ArrayList listOfIds =	(ArrayList)departmentHt.get("Ids");
										int id				=	0; 
										String desc			=	"";
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	departmentHt.get(id).toString();	
												if(consDeptId==id){%>
													<option value="<%=id%>" selected="true"> <%=desc%></option>	
											<%	}else{%>
													<option value="<%=id%>"> <%=desc%></option>	
											<% 	}%>
																 
				<%							}
										} 
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
                        </tr>
                        <tr>
                         <!-- <td valign="top" width="15%" align="left"><select name="chiefComplaintDraft" class="multiselect1" id="chiefComplaintDraft" class="input_field_mdropdown" multiple="multiple" size="43" style="width: 200px;"> -->
<script> function searchOptions() {
            const searchInput = document.getElementById('search-input');
            const searchValue = searchInput.value.toLowerCase();
            const selectElement = document.getElementById('chiefComplaintDraft');
            const options = selectElement.options;

            for (let i = 0; i < options.length; i++) {
                const optionText = options[i].text.toLowerCase();
                if (optionText.includes(searchValue)) {
                    options[i].style.display = 'block';
                } else {
                    options[i].style.display = 'none';
                }
            }
        }
 function clearInput() {
   document.getElementById('search-input').value='';
searchOptions();
}
$("#ccSpeciality").change(function(){
  document.getElementById('search-input').value='';
searchOptions();
});
</script>
                          <td valign="top" width="15%" align="left">
 <input type="text" id="search-input" placeholder="Search options..." onkeyup="searchOptions()" style="    width: 183px;margin-right:10px"><input type="button" name="clear" id="clearFiled" value="clear" onclick="clearInput()">
<select name="chiefComplaintDraft" class="multiselect1" id="chiefComplaintDraft" class="input_field_mdropdown" multiple="multiple" size="13" style="width: 250px;" >

                            
                            </select>
                          </td>
                          <td width="5%" align="center"><table height="370">
                              <tr>
                                <td height="50%" valign="middle"><table border="0" cellspacing="0" cellpadding="0">
                                    <tr>
                                      <td class="leftcurvebtn">&nbsp;</td>
                                      <td><input type="button" value="&nbsp;&gt;&nbsp;"  id="movebutton" class="middlebtn" onClick="moveOptionsFrom();"  />
                                      </td>
                                      <td class="rightcurvebtn"></td>
                                    </tr>
                                    <br/>
                                  </table></td>
                              </tr>
                              <tr>
                                <td height="50%" style="vertical-align: bottom;"><table border="0" cellspacing="0" cellpadding="0">
                                    <tr>
                                      <td class="leftcurvebtn">&nbsp;</td>
                                      <td><input type="button" value="&nbsp;&gt;&nbsp;" class="middlebtn" onClick="moveOptionsToHisIll();"  />
                                      </td>
                                      <td class="rightcurvebtn"></td>
                                    </tr>
                                  </table></td>
                              </tr>
                            </table></td>
                          <td class="cc_container" valign="top">
							<div xmlns="" class="codeSnippetContainer" id="code-snippet-2">
                              <div class="codeSnippetContainerTabs">
                                <div dir="ltr" class="codeSnippetContainerTabSingle"><a>Chief Complaints</a></div>
                              </div>
                              <div class="codeSnippetContainerCodeContainer">
                                <div dir="ltr" class="codeSnippetContainerCode" id="CodeSnippetContainerCode_e04f7d09-29ba-4f80-a837-0be52cc5b827">
                                  <div style="color:Black; height:280px; overflow-y:scroll;">
                                    <table id="chiefComplaintTbl" name="chiefComplaintTbl" border="0" width="100%">
										
                                    </table>
                                    <input type="hidden" id="chiefComplaintTblLen" name="chiefComplaintTblLen" value="0" />
                                  </div>
                                </div>
                              </div>
                            </div>
                            <div xmlns="" class="codeSnippetContainer" id="code-snippet-2">
                              <div class="codeSnippetContainerTabs">
                                <div dir="ltr" class="codeSnippetContainerTabSingle"><a>History Of Presenting Illness</a></div>
                              </div>
                              <div class="codeSnippetContainerCodeContainer">
                                <div dir="ltr" class="codeSnippetContainerCode" id="CodeSnippetContainerCode_e04f7d09-29ba-4f80-a837-0be52cc5b827">
                                  <div style="color:Black; height:100px; overflow-y:scroll;">
                                    <table id="hisIllnessTbl" name="hisIllnessTbl" border="0">
                                    </table>
                                    <input type="hidden" id="hisIllnessTblLen" name="hisIllnessTblLen"/>
                                  </div>
                                </div>
                              </div>
                            </div></td>
                        </tr>
						<tr>
							<td></td>
							<td></td>
							<td>
								<table width="100%">
									<td style="white-space: nowrap"><label>Pain Score</label></td>
									<td><select name="painScore"  id="painScore" class="input_field_mdropdown" >
										<option value="">Select</option>
										<%for(int p=0;p<=9;p++){%>
											<option value="<%=p%>"><%=p%></option>
										<%}%>
										<option value="cantBeAssessed">Cannot be assessed</option>
										</select></td>
									<td><textarea id="painScoreRemarks" name="painScoreRemarks" rows="4" cols="74" ></textarea></td>
									<input type="hidden" id="painScoreId" name="painScoreId" />
								</table>
							</td>
						</tr>
                      </table>
                    </tr>
                    <tr>
                      <td valign="top" align="left"></td>
                      <td width="50px"></td>
                      <td align="left" ></td>
                    </tr>
					<tr id='chefComplntRowID'>
						<td align="right" style="position: fixed; top: 226px; right: 12px; ">
							<input type="button" name="cheCompSaveBtn" id="cheCompSaveBtn" value="Record" style=" background-color: #00FF00;display:none; "/>
							<input type="button" name="cheCompSignOffBtn" id="cheCompSignOffBtn" value="Sign Off" style=" background-color: #00FF00;display:none; "/>
						</td>
					</tr>
                  </table></td>
              </tr>
              
            </table>
          </form>
        </div>
        <!--  END OF CHEIF COMPLAINTS TAB    -->
		<!--  Start OF Examination TAB    -->
		<div class="tab-page" id="patient_examination" >
			<h2 id="tab9" style="display:none" class="tab">Examination</h2>
			<script type="text/javascript">
				//tabPane.addTabPage( document.getElementById( "patient_examination" ) );
			</script>
			<script>
				$('#tab9').live('click', function (event) {
					getExaminationBasedOnSpeciality(window.opener.document.getElementById("fromSpecialityId").value,'examinationDraft');
					//getLevelWiseExaminationsWhileLoad();
				});
				$('#examinationSaveBtn').live('click', function (event) {
					var patId=document.getElementById('patientID').value;
					var epdId=document.getElementById('episodeID').value;
					var tatId=document.getElementById('tatId').value;	
						var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveLevelWiseExaminationsData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId,$( "#ExaminationForm" ).serialize(), {type: "data",success: function (data) {	}	})
											.done(function(responseText) {
												$('#ExaminationForm')[0].reset();
												$('#examinationTbl').empty();
												$("#examinationTblLen").val("0");
												getLevelWiseExaminationsWhileLoad();
											}) 
				});
				$('#examinationSignOffBtn').live('click', function (event) {
					var patId=document.getElementById('patientID').value;
					var epdId=document.getElementById('episodeID').value;
					var tatId=document.getElementById('tatId').value;	
						var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveLevelWiseExaminationsData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId+"&signOff=yes",$( "#ExaminationForm" ).serialize(), {type: "data",success: function (data) {	}	})
											.done(function(responseText) {
												$('#ExaminationForm')[0].reset();
												$('#examinationTbl').empty();
												$("#examinationTblLen").val("0");
												getLevelWiseExaminationsWhileLoad();
											}) 
				});
				function addExamination(id){   //alert(id);
					var x=document.getElementById("examinationDraft");
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							if ($('#'+x.options[i].value+'ExaminationRow').length) {
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Examination', 
									message:  'You have already added '+x.options[i].text+' !!', 
									timeout:   2000 
								});
							}else{
								addLevelWiseRowToExaminationTable(x.options[i].value,x.options[i].text);
							}
						}
					}
				}
				
			</script>
			<div id="basic-examination-content"></div>
			<form name="ExaminationForm" id="ExaminationForm">
				<table width="100%" border="0">
				  <tr style="display:none">
					<td><fieldset class="step">
					  <legend>Search</legend>
					  </fieldset></td>
				  </tr>
				  <tr style="display:none">
					<td><table>
						<tr>
						  <td width="19%" align="right">Search Criteria</td>
						  <td width="67%" align="left"><select name="searchExamination" id="searchExamination" class="input_field_color" >
							  <option value="">Select</option>
							  <option value="examination">Examination</option>
							</select>
						  </td>
						</tr>
					  </table></td>
				  </tr>
				  <tr>
					<td width="100%"><table width="100%">
					   <tr>
						  <table border="0" cellspacing="0" cellpadding="0" width="100%">
							<tr>
							  <td colspan="2"><fieldset>
								<legend>Examination</legend>
								</fieldset></td>
							</tr>
							<tr>
								<td align="right">Speciality &nbsp;</td>
							   <td align="left">
									<select id="examinationSpeciality" name="examinationSpeciality" class="input_field_mdropdown validate[required]" onchange="getExaminationBasedOnSpeciality(this.value,'examinationDraft')" >
										<option value>Select</option>
					<% 					try {
											ArrayList listOfIds =	(ArrayList)departmentHt.get("Ids");
											int id				=	0; 
											String desc			=	"";
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	departmentHt.get(id).toString();	
													if(consDeptId==id){%>
														<option value="<%=id%>" selected="true"> <%=desc%></option>	
												<%	}else{%>
														<option value="<%=id%>"> <%=desc%></option>	
												<% 	}%>
																	 
					<%							}
											} 
										} catch(Exception ex) {
											ex.printStackTrace();
										} 	%>
									</select>
								</td>
							</tr>
							<tr>
							  <td valign="top" width="15%" align="left"><select name="examinationDraft" class="multiselect1" id="examinationDraft" class="input_field_mdropdown" ondblclick="addExamination(this.value)"  size="43" style="width: 200px;">
								
								</select>
							  </td>
							 <td class="cc_container" valign="top">
								<div xmlns="" class="codeSnippetContainer" id="code-snippet-2">
								  <div class="codeSnippetContainerTabs">
									<div dir="ltr" class="codeSnippetContainerTabSingle"><a>Examinations</a></div>
								  </div>
								  <div class="codeSnippetContainerCodeContainer">
									<div dir="ltr" class="codeSnippetContainerCode" id="CodeSnippetContainerCode_e04f7d09-29ba-4f80-a837-0be52cc5b827">
									  <div style="color:Black; height:661px; overflow-y:scroll;">
										<table id="examinationTbl" name="examinationTbl" border="0" width="100%"></table>
										<input type="hidden" id="examinationTblLen" name="examinationTblLen" value="0" />
									  </div>
									</div>
								  </div>
								</div>
							   </td>
							</tr>
							<tr id='examinationRowID'>
								<td align="right" style="position: fixed; top: 226px; right: 12px; ">
									<input type="button" name="examinationSaveBtn" id="examinationSaveBtn" value="Record" style=" background-color: #00FF00;display:none; "/>
									<input type="button" name="examinationSignOffBtn" id="examinationSignOffBtn" value="Sign Off" style=" background-color: #00FF00;display:none; "/>
								</td>
							</tr>
						</table>
						</tr>
					</table></td>
				  </tr>
				  </table>	
			</form>
        </div>
		<!--  END OF Examination    -->
		 <!--  START OF PatientAllergies    -->
        <div class="tab-page" id="patient_allergy">
          <h2 id="tab8" class="tab">Allergies</h2>
          <script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "patient_allergy" ) );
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
								var episodeid= document.getElementById('episodeID').value;
									var flag="false";
									$.ajax({
										type: "POST",
										url: "clinicalRecordAjaxAction.do?dispatch=searchPatAllergy&patientId="+document.getElementById('patientID').value+"&episodeId="+episodeid,
										dataType:"json",
										success: function(data){
											if(data.Allergies.length){
												$.each(data.Allergies, function(i,data){
														if(data.noAllergy==""){
															flag="true";
															addRowToPTable(data); 
															document.getElementById("btnAdd1").disabled	=	true;
														}else{
															document.getElementById("noAllergy").checked	=	true;
															disableAllergyFields();
														}
												});
												if(flag=="true")
													document.getElementById("noAllergy").disabled	=	true;
											}
										}
									});
								}
								$('#tab8').live('click', function (event) { // added By Anil Kumar
									if(document.getElementById("allergyTableLength").value<=0){
									getPatientAllergies();
			                        }
								 });
								/*$(document).ready(function() {
									$("#allergyForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
								});*/	
								function addRowToPTable(data){
									var flag=false;
									var flag1= true;
									if(data==undefined){
										flag=validations();
										//flag=$('allergyForm').validationEngine('validate');
										flag1= false;
									}
									
									if(flag==true) {
										flag1= true;
										var a=document.getElementById('allergyTableLength').value;
										for(b=1;b <=a;b++){			
											var allergy5=document.getElementById('allergyCategoryID').value;
											var abc = document.getElementById("allergyCategoryID");
											var cateValue = abc.options[abc.selectedIndex].value;
											var allergen5=document.getElementById("allergenID").value;
											var allergy= document.getElementById("allergenID");
											var cateValue1 = allergy.options[allergy.selectedIndex].value;
											var reaction5=document.getElementById("reactionID").value;
											var reaction= document.getElementById("reactionID");
											var cateValue2 = reaction.options[reaction.selectedIndex].value;
											if((document.getElementById('allergycategoryId'+b).value) == (cateValue) && (document.getElementById('allergenId'+b).value) == (cateValue1) && (document.getElementById('reactionId'+b).value) == (cateValue2)){				
												alert('Record Already there, Update that Record');
												flag1=false;	
												break;			
											}
										}
									}
									 if(flag1){
										var mlastRow = document.getElementById('allergyTableLength').value ;
										var lastRow=0;
										lastRow =  parseInt(mlastRow) + 1 ;
										var tbl = document.getElementById('allergyTable');
										var iteration = lastRow;
										var row = tbl.insertRow(lastRow);
										//create cell0 for index------0
										var cell0 = row.insertCell(0);
										var textNode = document.createTextNode(iteration);
										var el0=document.createElement("div");
										el0.id="alSno"+iteration;
										el0.name="alSno"+iteration;
										var textNode = document.createTextNode(iteration);
										el0.appendChild(textNode);
										var el1 = document.createElement('input');
										el1.type = 'hidden';
										el1.name = 'itemId' + iteration;
										el1.id = 'itemId' + iteration;
										if(data!=null && data.itemId!=""){
											el1.value=data.itemId;
										}else{
											el1.value=iteration;
										}
										
										var el11 = document.createElement('input');
										el11.type = 'hidden';
										el11.name = 'allergyEpisodeId' + iteration;
										el11.id = 'allergyEpisodeId' + iteration;
										if(data!=undefined && data.episodeId!=""){
											el11.value=data.episodeId;
										}else{
											el11.value=document.getElementById('episodeID').value;
										}
										cell0.appendChild(el0);
										cell0.appendChild(el1);
										cell0.appendChild(el11);
										//create cell--------------------1 
										var abc = document.getElementById("allergyCategoryID");
										var cateValue ="";
										var cateId ="";
										var catFlag	=	"false";
										if(data!=undefined && data.allergyCategaryId!=""){
											cateId=data.allergyCategaryId;
											catFlag	=	"true";
										}else{
											cateId = abc.options[abc.selectedIndex].value;
										}
										if(data!=undefined && data.allergyCategaryDesc!=""){
											cateValue=data.allergyCategaryDesc;
										}else{
											cateValue = abc.options[abc.selectedIndex].text;
										}
										//create cell---------2
										var cell2 = row.insertCell(1);
										var el2;
										if(cateId=='others'){
											el2=document.createElement("input");
											el2.type="text";
											//el2.setAttribute('class','input_field_large');
											el2.className	=	"input_field_large validate[required]";
											if(catFlag=="true"){
												el2.value=cateValue;
												el2.readOnly=true;
											}
										}else{
											el2=document.createElement("div");
											var textNode = document.createTextNode(cateValue);
											el2.appendChild(textNode);
										}
										el2.id="allergycategoryDesc"+iteration;
										el2.name="allergycategoryDesc"+iteration;
										var el21 = document.createElement('input');
										el21.type = 'hidden';
										el21.name = 'allergycategoryId' + iteration;
										el21.id = 'allergycategoryId' + iteration;
										el21.value=cateId;
										cell2.appendChild(el21);
										cell2.appendChild(el2);
										var allergy= document.getElementById("allergenID");
										var allValue = "";
										var allId = "";
										var allergyFlag="false";
										if(data!=undefined && data.allergyId!=""){
											allId=data.allergyId;
											allergyFlag="true";
										}else{
											allId = allergy.options[allergy.selectedIndex].value;
										}
										if(data!=undefined && data.allergyDesc!=""){
											allValue=data.allergyDesc;
										}else{
											allValue = allergy.options[allergy.selectedIndex].text;
										}
										
										var cell3 = row.insertCell(2);
										var el31;
										if(allId=='others'){
											el31=document.createElement("input");
											el31.type="text";
											//el31.setAttribute('class','input_field_large');
											el31.className	=	"input_field_large validate[required]";
											if(allergyFlag=="true"){
												el31.value=allValue;
												el31.readOnly=true;
											}
										}else{
											el31=document.createElement("div");
											var textNode = document.createTextNode(allValue);
											el31.appendChild(textNode);
										}
										el31.id="allergenDesc"+iteration;
										el31.name="allergenDesc"+iteration;
										var el3 = document.createElement('input');
										el3.type = 'hidden';
										el3.name = 'allergenId' + iteration;
										el3.id = 'allergenId' + iteration;
										el3.value=allId;
										cell3.appendChild(el31);
										cell3.appendChild(el3);
										var reaction= document.getElementById("reactionID");
										var reactionDesc = "";
										var reactionId = "";
										var allergyReactionFlag="false";
										if(data!=undefined && data.allergyReactionId!=""){
											reactionId=data.allergyReactionId;
											allergyReactionFlag	=	"true";
										}else{
											reactionId = reaction.options[reaction.selectedIndex].value;
										}
										if(data!=undefined && data.allergyReactionDesc!=""){
											reactionDesc=data.allergyReactionDesc;
										}else{
											reactionDesc = reaction.options[reaction.selectedIndex].text;
										}
										
										//create cell---------4
										var cell4 = row.insertCell(3);
										var el41;
										if(reactionId=="others"){
											el41=document.createElement("input");
											el41.type="text";
											//el41.setAttribute('class','input_field_large');
											el41.className	=	"input_field_large validate[required]";
											if(allergyReactionFlag=="true"){
												el41.value=reactionDesc;
												el41.readOnly=true;
											}
										}else{
											el41=document.createElement("div");
											var textNode = document.createTextNode(reactionDesc);
											el41.appendChild(textNode);
										}
										el41.id="reactionDesc"+iteration;
										el41.name="reactionDesc"+iteration;
										var el4 = document.createElement('input');
										el4.type = 'hidden';
										el4.name = 'reactionId' + iteration;
										el4.id = 'reactionId' + iteration;
										el4.value=reactionId;
										cell4.appendChild(el41);
										cell4.appendChild(el4);
										
										var cell9 = row.insertCell(4);
										var el119 = document.createElement('input');
										el119.type = 'text';
										el119.name = 'remarkss' + iteration;
										el119.id = 'remarkss' + iteration;
										el119.maxLength = 100;
										var remarks="";
										if(data!=undefined && data.remarks!=""){
											remarks = data.remarks;
										}
										el119.value=remarks;
										el119.onkeypress = function(){return checkQuoteForRemarks(iteration)};
										cell9.appendChild(el119);
										//create cell-------------------------5
										var cell5 = row.insertCell(5);
										var el5 = document.createElement('SELECT') ;
										el5.name = 'allergyStatus' + iteration;
										el5.id = 'allergyStatus' + iteration;
										var objOption = document.createElement('option') ;  
										var objOption1 = document.createElement('option') ; 
										var objOption2 = document.createElement('option') ; 
										objOption.text="Open"; 
										objOption.value="Open";
										objOption1.text="Close"; 
										objOption1.value="Close";
										objOption2.text="Reopen"; 
										objOption2.value="Reopen";
										el5.options.add(objOption) 
										el5.options.add(objOption1) 
										el5.options.add(objOption2) 
										cell5.appendChild(el5);
										if(data!=undefined && data.alStatus!=""){
											var alStatus="allergyStatus"+iteration;
											$("select[name='"+alStatus+"'] option[value='"+data.alStatus+"']").attr("selected", true);
										}
										
										var rdate = "";
										if(data!=undefined && data.recordedDate!=""){
											rdate=data.recordedDate;
										}else{
											rdate = new Date().getDate()+"/"+(new Date().getMonth()+1) +"/"+new Date().getFullYear();
										}
										
										//create cell---------6
										var cell6 = row.insertCell(6);
										var el6 = document.createElement('input');
										el6.type = 'text';
										el6.readOnly=true;
										el6.name = 'datee' + iteration;
										el6.id = 'datee' + iteration;
										el6.value=rdate;
										cell6.appendChild(el6);
										var time="";
										if(data!=undefined && data.recordedTime!=""){
											time=data.recordedTime;
										}else{
											time = new Date().getHours()+":"+ new Date().getMinutes()+":"+ new Date().getSeconds();
										}
										//create cell---------7
										var cell7 = row.insertCell(7);
										var el7 = document.createElement('input');
										el7.type = 'text';
										el7.readOnly=true;
										el7.name = 'timee' + iteration;
										el7.id = 'timee' + iteration;
										el7.value=time;
										var recBy="";
										if(data!=undefined && data.recordedBy!=""){
											recBy=data.recordedBy;
										}else{
											recBy = "";
										}
										var el71 = document.createElement('input');
										el71.type = 'hidden';
										el71.name = 'allergyRecordBy' + iteration;
										el71.id = 'allergyRecordBy' + iteration;
										el71.value=recBy;
										cell7.appendChild(el7);
										cell7.appendChild(el71);
										var cell8 = row.insertCell(8);
										var el8 = document.createElement('img');
										el8.name = 'alDel' + iteration;
										el8.id = 'alDel' + iteration;
										el8.src="images/delete.png";
										
										var el9 = document.createElement('input');
										el9.type = 'hidden';
										el9.name = 'recStatus' + iteration;
										el9.id = 'recStatus' + iteration;
										if(data==undefined){
											el8.onclick = function(){deleteRecordFromAllergyTable(iteration)};
											el9.value="New"	
										}else{
											el9.value="Update"
										}
										cell8.appendChild(el8);
										cell8.appendChild(el9);										
										document.allergyForm.allergyTableLength.value=parseInt(lastRow); 
										$("#allergyForm").validationEngine();
									}
								}
								
								
								function deleteRecordFromAllergyTable(index) {
									//alert(index);
									document.getElementById('alDel' + index).onclick			=	"";
									$('<div></div>').appendTo('body')
										.html('<div><h6><br> Do you want to Delete?</h6></div>')
										.dialog({
											modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
											width: 'auto', resizable: false,
											buttons: {
												No: function () {
													$(this).dialog("close");
													document.getElementById('alDel' + index).onclick			=	function(){deleteRecordFromAllergyTable(index)};
												},
												Yes: function () {
													var length  	= 	document.getElementById('allergyTableLength').value;
													document.getElementById("allergyTable").deleteRow(index);
													for(var i=index+1;i<=length;i++) {
														(function(i) {
															var j	=	i-1;
															document.getElementById('alSno' + i).id					=	'alSno' + j;
															document.getElementById('alSno' + j).name				=	'alSno' + j;
															document.getElementById('alSno' + j).innerHTML			=	j;
															document.getElementById('itemId'+i).id					=	'itemId' + j;
															document.getElementById('itemId'+j).name				=	'itemId' + j; 	document.getElementById('itemId'+j).value				= j;
															document.getElementById('allergyEpisodeId'+i).id		=	'allergyEpisodeId' + j;
															document.getElementById('allergyEpisodeId'+j).name		=	'allergyEpisodeId' + j;
															document.getElementById('allergycategoryDesc'+i).id		=	'allergycategoryDesc' + j;
															document.getElementById('allergycategoryDesc'+j).name	=	'allergycategoryDesc' + j;
															document.getElementById('allergycategoryId'+i).id		=	'allergycategoryId' + j;
															document.getElementById('allergycategoryId'+j).name		=	'allergycategoryId' + j;
															document.getElementById('allergenDesc'+i).id			=	'allergenDesc' + j;
															document.getElementById('allergenDesc'+j).name			=	'allergenDesc' + j;
															document.getElementById('allergenId' + i).id			=	'allergenId' + j;
															document.getElementById('allergenId' + j).name			=	'allergenId' + j;
															document.getElementById('reactionDesc' + i).id			=	'reactionDesc' + j;
															document.getElementById('reactionDesc' + j).name		=	'reactionDesc' + j;
															document.getElementById('reactionId' + i).id			=	'reactionId' + j;
															document.getElementById('reactionId' + j).name			=	'reactionId' + j;
															document.getElementById('remarkss' + i).id				=	'remarkss' + j;
															document.getElementById('remarkss' + j).name			=	'remarkss' + j;
															document.getElementById('allergyStatus' + i).id			=	'allergyStatus' + j;
															document.getElementById('allergyStatus' + j).name		=	'allergyStatus' + j;
															document.getElementById('datee' + i).id					=	'datee' + j;
															document.getElementById('datee' + j).name				=	'datee' + j;
															document.getElementById('timee' + i).id					=	'timee' + j;
															document.getElementById('timee' + j).name				=	'timee' + j;document.getElementById('recStatus' + i).id					=	'recStatus' + j; document.getElementById('recStatus' + j).name				=	'recStatus' + j;
															document.getElementById('allergyRecordBy' + i).id		=	'allergyRecordBy' + j;
															document.getElementById('allergyRecordBy' + j).name		=	'allergyRecordBy' + j;
															document.getElementById('alDel' + i).id			=	'alDel' + j;
															document.getElementById('alDel' + j).name		=	'alDel' + j;
															document.getElementById('alDel' + j).onclick		=	function(){deleteRecordFromAllergyTable(j)};
														}(i));	
													}
													document.getElementById('allergyTableLength').value			=	length-1;
													$(this).remove();
												}
											},
											close: function (event, ui) {
												$(this).remove();
												if(document.getElementById('allergyTableLength').value != 0){
													document.getElementById('alDel' + index).onclick			=	function(){deleteRecordFromAllergyTable(index)};
												}
											}
										});
								}
								 var flag="";
								
								$('#allergySave').live('click', function (event) {
									if (document.getElementById("noAllergy").checked) {
										document.getElementById("allergySave").disabled = true;
										var patId = document.getElementById('patientID').value;
										var epdId = document.getElementById('episodeID').value;
										var epdType = document.getElementById('episodeType').value;

										var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveAllergyData&patientId=" + patId + "&episodeId=" + epdId + "&epdType=" + epdType,
											$("#allergyForm").serialize(),
											{
												type: "data",
												success: function (data) { }
											})
											.done(function (responseText) {
												$("#allergyTable").find("tr:gt(0)").remove();
												$("#allergyTableLength").val("0");
												$('#allergyForm')[0].reset();
												jQuery.blockUI({
													theme: true,
													title: 'Allergy Save',
													message: responseText,
													timeout: 2000
												});
												document.getElementById("allergySave").disabled = false;
												getPatientAllergies();
												getPreviousAllergies();
												window.opener.getPreviousAllergies();
											});

									} else if (document.getElementById("allergyTableLength").value != "0") {
										$('#allergyCategoryID').removeClass("validate[required]");
										$('#allergenID').removeClass("validate[required]");
										$('#reactionID').removeClass("validate[required]");

										var flag = $("#allergyForm").validationEngine('validate');
										if (flag) {
											document.getElementById("allergySave").disabled = true;
											var patId = document.getElementById('patientID').value;
											var epdId = document.getElementById('episodeID').value;
											var epdType = document.getElementById('episodeType').value;

											var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveAllergyData&patientId=" + patId + "&episodeId=" + epdId + "&epdType=" + epdType,
												$("#allergyForm").serialize(),
												{
													type: "data",
													success: function (data) { }
												})
												.done(function (responseText) {
													$("#allergyTable").find("tr:gt(0)").remove();
													$("#allergyTableLength").val("0");
													$('#allergyForm')[0].reset();
													jQuery.blockUI({
														theme: true,
														title: 'Allergy Save',
														message: responseText,
														timeout: 2000
													});
													document.getElementById("allergySave").disabled = false;
													getPatientAllergies();
													getPreviousAllergies();
													window.opener.getPreviousAllergies();
												});
										}

									} else {
										jQuery.blockUI({
											theme: true,
											title: 'Allergy Save',
											message: "Add at least one Allergy.",
											timeout: 2000
										});
									}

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
									}
								}
								
								function checkMinOne(len){
									var flag = false;
									for(var i = 1; i<=len; i++){
										if(document.getElementById('gesDeptCheck' +i).checked){
											flag	=	true;
											break;											
										}
									}
									if(flag == false){
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Checkbox Alert', 
											message:  'Please check atleast one row', 
											timeout:   2000 
										});
									}
									return flag;
								}
								function checkAleastOne(len){
									var flag = false;
									for(var i = 1; i<=len; i++){
										if(document.getElementById('rosDeptCheck' +i).checked){
											flag	=	true;
											break;											
										}
									}
									if(flag == false){
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Checkbox Alert', 
											message:  'Please check atleast one row', 
											timeout:   2000 
										});
									}
									return flag;
								}
								</script>
         	<form name="allergyForm" id="allergyForm">
								<table width="100%" border="0" class="allergy">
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
													<td colspan="2" align="right" style="position: absolute;right: 20px;top:125px">
														<input id="btnAdd" type="button" value="Add" onClick="addRowToPTable();" />
														<input  style="display:none" id="btnAdd1" type="button" value="search For Allergies" onClick="Allergies();" />
													</td> </tr>  </table> </td> </tr>	 <tr>
										<td valign="top">
											<div style="overflow-x: auto; width: 100%;" class="allergyTable">
											  <table id="allergyTable" name="allergyTable" border="0" width="100%">
												<tr class="hder">
													<td>S No</td><td><b>Allergy Category</b></td><td><b>Allergen</b></td><td><b>Reactions</b></td>
													<td><b>Remarks</b></td>
													<td><b>Status</b></td><td><b>Recorded Date</b></td><td><b>Recorded Time</b></td><td><b>Delete</b></td>
												</tr> 
											</table>
											</div>
											</td>  </tr>
									<tr id='allergyRowID'>
										<td align="right" style="position: absolute;right: 20px;" > 
											<input type="hidden" name="recordedDate"  id="recordedDate" />
											<input type="hidden" name="allergyTableLength"  id="allergyTableLength" value="0" />
											<input type="button" name="allergySave" id="allergySave" value="Save" />  
										</td> </tr> </table> </form></div>
		<!--End of patient allergies-->
        <!--  START OF HISTORY TAB    -->
        <div class="tab-page" id="past_medial_and_surgical_history">
          <h2 id="tab2" class="tab">History</h2>
          <script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "past_medial_and_surgical_history" ) );
									$('#historySaveBtn').live('click', function (event) {
										document.getElementById("historySaveBtn").disabled	=	true;
										document.getElementById("historySignOffBtn").disabled	=	true;
										var patId=document.getElementById('patientID').value;
										var epdId=document.getElementById('episodeID').value;
										var tatId=document.getElementById('tatId').value;	
											var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=savePatientHistoryData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId,$( "#medicalForm" ).serialize(), {type: "data",success: function (data) {	}	})
																.done(function(responseText) { 
																	/*jQuery.blockUI( { 
																		theme:     true, 
																		title:    'History Save', 
																		message:  responseText, 
																		timeout:   2000 
																	});*/
																	document.getElementById("historySaveBtn").disabled	=	false;
																	document.getElementById("historySignOffBtn").disabled	=	false;
																	$('#tblMedical').empty();
																	$("#medicaltablelength").val("");
																	
																	$('#tblFamily').empty();
																	$("#familytablelength").val("");
																	
																	$('#tblPersonal').empty();
																	$("#personaltablelength").val("");
																	
																	$('#tblOccupational').empty();
																	$("#occupationaltablelength").val("");
																	
																	$('#tblMenstrual').empty();
																	$("#menstrualtablelength").val("");
																	
																	
																	$('#tblObstretic').empty();
																	$("#obstretictablelength").val("");
																	
																	$('#tblPreBirth').empty();
																	$("#pbirthtablelength").val("");
																	
																	$('#medicalForm')[0].reset();
												getMedicationHistoryDataWhileLoad();
												getPastMedicationAndSurgicalHistoryDataWhileLoad();
												getOccupationHistoryDataWhileLoad();
												getFamilyHistoryDataWhileLoad();
												getSocialTableWhileLoad();
												getMensturalHistoryTableWhileLoad();
												getObstraticHistoryTableWhileLoad();
												getChildBirthHistoryTableWhileLoad();
												getImmunizationHistoryDataWhileLoad();
												getPastMedicationAndSurgicalHistoryDataWhileLoadForPreviousEncounter(); 
												getFamilyHistoryForcheckPreviousData();
												getOccupationHistoryForPreviousEncounter();
												getMedicationHistoryPreviousEncounter();
												getSocialHistoryPreviousEncounter();
												
																}) 
									});
									
									$('#historySignOffBtn').live('click', function (event) {
										document.getElementById("historySaveBtn").disabled	=	true;
										document.getElementById("historySignOffBtn").disabled	=	true;
										var patId=document.getElementById('patientID').value;
										var epdId=document.getElementById('episodeID').value;
										var tatId=document.getElementById('tatId').value;	
											var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=savePatientHistoryData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId+"&signOff=yes",$( "#medicalForm" ).serialize(), {type: "data",success: function (data) {	}	})
																.done(function(responseText) { 
																	document.getElementById("historySaveBtn").disabled	=	false;
																	document.getElementById("historySignOffBtn").disabled	=	false;
																	$('#tblMedical').empty();
																	$("#medicaltablelength").val("");
																	
																	$('#tblFamily').empty();
																	$("#familytablelength").val("");
																	
																	$('#tblPersonal').empty();
																	$("#personaltablelength").val("");
																	
																	$('#tblOccupational').empty();
																	$("#occupationaltablelength").val("");
																	
																	$('#tblMenstrual').empty();
																	$("#menstrualtablelength").val("");
																	
																	
																	$('#tblObstretic').empty();
																	$("#obstretictablelength").val("");
																	
																	$('#tblPreBirth').empty();
																	$("#pbirthtablelength").val("");
																	
																	$('#medicalForm')[0].reset();
																	$("#medicalAndSurgicalHistoryTextId").val("");
																	$("#surgicalHistoryTextId").val("");
																	$("#familyHistoryTextId").val("");
																	$("#occupationalHistoryTextId").val("");
																	$("#medicationTextHistoryId").val("");
																	}) 
									});
									
									var patMedSurTable;
									function patMedAndSurgSearch(){
										var patId=document.getElementById('patientID').value;
										var patMedSurTable1 = $("#patSurgicalHistoryDetails").dataTable();
										patMedSurTable1.fnDestroy();
										patMedSurTable	=	$("#patSurgicalHistoryDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchMedicalAndSurgicalHistory&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patMedSurTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patMedSurTable.fnSetColumnVis( 4, false,false );
										patMedSurTable.fnSetColumnVis( 2, false,false );
										patMedSurTable.fnSetColumnVis( 0, false,false );
									}
									
									var patSurigicalTable;
									function patSurgSearch(){
										var patId=document.getElementById('patientID').value;
										var patMedSurTable1 = $("#patOnlySurgicalHistoryDetails").dataTable();
										patMedSurTable1.fnDestroy();
										patSurigicalTable	=	$("#patOnlySurgicalHistoryDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searcOnlySurgicalHistory&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patSurigicalTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patSurigicalTable.fnSetColumnVis( 4, false,false );
										patSurigicalTable.fnSetColumnVis( 2, false,false );
										patSurigicalTable.fnSetColumnVis( 0, false,false );
									}
									
									var patFamHisTable;
									function patFamHisSearch(){
										var patId=document.getElementById('patientID').value;
										var patFamHisTable1 = $("#patFamilyHistoryDetails").dataTable();
										patFamHisTable1.fnDestroy();
										patFamHisTable	=	$("#patFamilyHistoryDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchFamilyHistory&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patFamHisTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patFamHisTable.fnSetColumnVis( 5, false,false );
										patFamHisTable.fnSetColumnVis( 3, false,false );
										patFamHisTable.fnSetColumnVis( 2, false,false );
										patFamHisTable.fnSetColumnVis( 0, false,false );
									}
									
									var patPerHisTable;
									function patPersonalHisSearch(){
										var patId=document.getElementById('patientID').value;
										var patPerHisTable1 = $("#patPersonalHistoryDetails").dataTable();
										patPerHisTable1.fnDestroy();
										patPerHisTable	=	$("#patPersonalHistoryDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPersonalHistory&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patPerHisTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										//patPerHisTable.fnSetColumnVis( 3, false );
										patPerHisTable.fnSetColumnVis( 4, false,false );
										patPerHisTable.fnSetColumnVis( 0, false,false );
									}
									
									var patSocHisTable;
									function patCoMorbidHisSearch(){
										var patId=document.getElementById('patientID').value;
										var patSocHisTable1 = $("#patCoMorbidHistoryDetails").dataTable();
										patSocHisTable1.fnDestroy();
										patSocHisTable	=	$("#patCoMorbidHistoryDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchSocilHistory&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patSocHisTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patSocHisTable.fnSetColumnVis( 0, false,false );
									}
									
									var patMedicaHisTable;
									function patMedicationHisSearch(){
										var patId=document.getElementById('patientID').value;
										var patMedicaHisTable1 = $("#patMedicationHistoryDetails").dataTable();
										patMedicaHisTable1.fnDestroy();
										patMedicaHisTable	=	$("#patMedicationHistoryDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchMedicationHistory&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patMedicaHisTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patMedicaHisTable.fnSetColumnVis( 0, false,false );
									}
									
									var patOccupationalTable;
									function patOccupationSearch(){
										var patId=document.getElementById('patientID').value;
										var patOccupationalTable1 = $("#patOccupationalHistoryDetails").dataTable();
										patOccupationalTable1.fnDestroy();
										patOccupationalTable	=	$("#patOccupationalHistoryDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchOccupationalHistory&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patOccupationalTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patOccupationalTable.fnSetColumnVis( 4, false,false );
										patOccupationalTable.fnSetColumnVis( 2, false,false );
										patOccupationalTable.fnSetColumnVis( 0, false,false );
									}
									
									var patimmunizationTable;
									function patImmunizationSearch(){
										var patId=document.getElementById('patientID').value;
										var patimmunizationTable1 = $("#patImmunizationHistoryDetails").dataTable();
										patimmunizationTable1.fnDestroy();
										patimmunizationTable	=	$("#patImmunizationHistoryDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchImmunizationHistory&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patimmunizationTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patimmunizationTable.fnSetColumnVis( 0, false,false );
									}
									
									var patMenstrualTable;
									function patMenstruationSearch(){
										var patId=document.getElementById('patientID').value;
										var patMenstrualTable1 = $("#patMenstrualHistoryDetails").dataTable();
										patMenstrualTable1.fnDestroy();
										patMenstrualTable	=	$("#patMenstrualHistoryDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchMenstrualHistory&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patMenstrualTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patMenstrualTable.fnSetColumnVis( 4, false,false );
										patMenstrualTable.fnSetColumnVis( 0, false,false );
									}
									
								var patObestricTable;
									function patObstetricSearch(){
										var patId=document.getElementById('patientID').value;
										var patObestricTable1 = $("#patObestricHistoryDetails").dataTable();
										patObestricTable1.fnDestroy();
										patObestricTable	=	$("#patObestricHistoryDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchObstetricHistory&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patObestricTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patObestricTable.fnSetColumnVis( 4, false,false );
										patObestricTable.fnSetColumnVis( 0, false,false );
									}
									
									function displayHistoryTabe(){
										$('#patSurgicalHistoryDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patOnlySurgicalHistoryDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patFamilyHistoryDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patPersonalHistoryDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patCoMorbidHistoryDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patMedicationHistoryDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patOccupationalHistoryDetails').parents('div.dataTables_wrapper').first().hide();
										//$('#patIllenessHistoryDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patImmunizationHistoryDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patMenstrualHistoryDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patObestricHistoryDetails').parents('div.dataTables_wrapper').first().hide();
										document.getElementById('patSurgicalHistoryDetails').style.display='none';
										document.getElementById('patOnlySurgicalHistoryDetails').style.display='none';
										document.getElementById('patFamilyHistoryDetails').style.display='none';
										document.getElementById('patPersonalHistoryDetails').style.display='none';
										document.getElementById('patCoMorbidHistoryDetails').style.display='none';
										document.getElementById('patMedicationHistoryDetails').style.display='none';
										document.getElementById('patOccupationalHistoryDetails').style.display='none';
										//document.getElementById('patIllenessHistoryDetails').style.display='none';
										document.getElementById('patImmunizationHistoryDetails').style.display='none';
										document.getElementById('patMenstrualHistoryDetails').style.display='none';
										document.getElementById('patObestricHistoryDetails').style.display='none';
									}
									$('#tab2').live('click', function (event) {
										getMedicationHistoryDataWhileLoad();
										getPastMedicationAndSurgicalHistoryDataWhileLoad();
										getOccupationHistoryDataWhileLoad();
										getFamilyHistoryDataWhileLoad();
										getSocialTableWhileLoad(); 
										// added by anilkumar 
										getPastMedicationAndSurgicalHistoryDataWhileLoadForPreviousEncounter(); 
										getFamilyHistoryForcheckPreviousData();
										getOccupationHistoryForPreviousEncounter();
										getMedicationHistoryPreviousEncounter();
										getSocialHistoryPreviousEncounter();
										// added by anilkumar 
										getMensturalHistoryTableWhileLoad();
										getObstraticHistoryTableWhileLoad();
										getChildBirthHistoryTableWhileLoad();
										getImmunizationHistoryDataWhileLoad();
									});
									
									
									$(function() {
										displayHistoryTabe();
										$('#searchHistory').change(function() {
											displayHistoryTabe();
											var hisVal=$('#searchHistory').val();
											if(hisVal=="medicalAndSurgicalHistory"){
												document.getElementById('patSurgicalHistoryDetails').style.display='table';
												patMedAndSurgSearch();
											}if(hisVal=="surgicalHistoryText"){
												document.getElementById('patOnlySurgicalHistoryDetails').style.display='table';
												patSurgSearch();
											}else if(hisVal=="familyHistory"){
												document.getElementById('patFamilyHistoryDetails').style.display='table';
												patFamHisSearch();
											}else if(hisVal=="personalHistory"){
												document.getElementById('patPersonalHistoryDetails').style.display='table';
												patPersonalHisSearch();
											}else if(hisVal=="coMorbidHistory"){
												document.getElementById('patCoMorbidHistoryDetails').style.display='table';
												patCoMorbidHisSearch();
											}else if(hisVal=="medicationHistory"){
												document.getElementById('patMedicationHistoryDetails').style.display='table';
												patMedicationHisSearch();
											}else if(hisVal=="occupationHistory"){
												document.getElementById('patOccupationalHistoryDetails').style.display='table';
												patOccupationSearch();
											}else if(hisVal=="immunizationHistory"){
												document.getElementById('patImmunizationHistoryDetails').style.display='table';
												patImmunizationSearch();
											}else if(hisVal=="menstrualHistory"){
												document.getElementById('patMenstrualHistoryDetails').style.display='table';
												patMenstruationSearch();
											}else if(hisVal=="obstreticHistory"){
												document.getElementById('patObestricHistoryDetails').style.display='table';
												patObstetricSearch();
											} 
										});	
									});
									
								</script>
          <form name="medicalForm" id="medicalForm">
            <div id="container">
              <div id="demo_jui">
                <table id="patImmunizationHistoryDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Immunization</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
                <table id="patMenstrualHistoryDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Menstruation</th>
                      <th>Description</th>
                      <th>Menstruation Id</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
                <table id="patObestricHistoryDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Marital Status</th>
                      <th>Years</th>
                      <th>Months</th>
                      <th>Gravida</th>
                      <th>Parity</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
                <table id="patSurgicalHistoryDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Medication History</th>
                      <th>Description</th>
                      <th>Medication History Id</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
                <table id="patOnlySurgicalHistoryDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Medication History</th>
                      <th>Description</th>
                      <th>Medication History Id</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
                <table id="patFamilyHistoryDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Family History</th>
                      <th>Relation</th>
                      <th>Description</th>
                      <th>Family History Id</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
                <table id="patPersonalHistoryDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Social History</th>
                      <th>Description</th>
                      <!-- <th>Years</th>
														<th>Months</th>
														<th>Quantity</th>
														<th>Diet</th> -->
                      <th>Social History Id</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
                <table id="patCoMorbidHistoryDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Description</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
                <table id="patMedicationHistoryDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Medication History</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
                <table id="patOccupationalHistoryDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Occupational History</th>
                      <th>Description</th>
                      <th>Occupational History Id</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
              </div>
            </div>
            <table width="100%" border="0">
              <tr>
                <td><fieldset class="step">
                  <legend>Patient History Search</legend>
                  </fieldset></td>
              </tr>
              <tr>
                <td><table width="100%">
                    <tr>
                      <td width="55%" align="left">Search Criteria</td>
                      <td width="32%" align="left"><select name="searchHistory" id="searchHistory" class="input_field_color" >
                         <option value>Select</option>
                          <!--			<option value="illnessHistory">History Of Present Illness</option>
																<option value="medicalAndSurgicalHistory">Past Medical / Surgical History</option> -->
                          <option value="medicalAndSurgicalHistory">past Medical history</option>
                          <option value="surgicalHistoryText">past Surgical history</option>
                          <%if(user.getEmpDetailsTbl()!= null && user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!=null && deptArr.contains(user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId().toString()) ){  %>
                          <option value="immunizationHistory">immunizations</option><%}%>
                          <option value="familyHistory">family history</option>
                          <option value="personalHistory">social history</option>
                          <option value="occupationHistory">occupational history</option>
                          <!--	<option value="coMorbidHistory">Co-Morbid Conditions</option> -->
                          <option value="medicationHistory">medication history</option>
                          <option value="menstrualHistory">menstrual history</option>
                          <option value="obstreticHistory">obstetric history</option>
                        </select>
                      </td>
                    </tr>
                  </table></td>
              </tr>
          
		<tr>
			<td width="100%">
				<table width="100%">
				<tr>
					<td width="38%" align="center">
					<fieldset class="step">
					<legend style="color: black !important;font-weight: 800 !important;opacity: 1.5  !important;text-align: center;" >Present History</legend> 
					</fieldset>
					</td>
					<td width="50%" align="left">
						<fieldset class="step">
							<legend style="opacity: 1.5  !important;padding-left: 81px;">Previous History</legend>
                         </fieldset>
					</td>
				</tr>
			</table>
		</td>
	</tr>
										
              <!--	<tr>
											<td width="100%">
												<table width="100%">
													<tr>
														<td width="15%" align="left">History Of Present Illness</td>
														<td width="85%" align="left">
															<textarea name="presentIllNessText" id="presentIllNessText" cols="70" rows="3" style="overflow:auto" class="input_field_color"></textarea>
														</td>
													</tr>
												</table>
											</td>
										</tr> -->
              <tr>
                <td width="100%"><table width="100%">
                    <tr>
                      <td width="15%" align="left">Past Medical History</td>
                      <td width="85%" align="left">
						<input type="hidden" name="medicalAndSurgicalHistoryTextId" id="medicalAndSurgicalHistoryTextId"/>
						<input type="hidden" name="medicalAndSurgicalHistoryTextUser" id="medicalAndSurgicalHistoryTextUser"/>
						<textarea name="medicalAndSurgicalHistoryText" id="medicalAndSurgicalHistoryText" cols="45" rows="6" style="overflow:auto" class="input_field_color"></textarea>
						<textarea name="medicalAndSurgicalHistoryText1" id="medicalAndSurgicalHistoryText1"  readOnly cols="50" rows="6" style="overflow:auto" class="input_field_color"></textarea>
                      </td>
                    </tr>
                  </table></td>
              </tr>
              <tr>
                <td width="100%"><table width="100%">
                    <tr>
                      <td width="15%" align="left">Past Surgical History</td>
                      <td width="85%" align="left">
						<input type="hidden" name="surgicalHistoryTextId" id="surgicalHistoryTextId"/>
						<input type="hidden" name="surgicalHistoryTextUser" id="surgicalHistoryTextUser"/>
						<textarea name="surgicalHistoryText" id="surgicalHistoryText" cols="45" rows="6" style="overflow:auto" class="input_field_color"></textarea>
						<textarea name="surgicalHistoryText1" id="surgicalHistoryText1"  readOnly cols="50" rows="6" style="overflow:auto" class="input_field_color"></textarea>
                      </td>
                    </tr>
                  </table></td>
              </tr>
              <script>
												function addImmunizationTotext(val,ch){
													if(document.getElementById('immunization'+ch).checked){
														if(document.getElementById('immunizationText').value!=""){
															document.getElementById('immunizationText').value=document.getElementById('immunizationText').value+","+val
														}else{
															document.getElementById('immunizationText').value=val;
														}	
													}
													var len =document.getElementById('imLength').value
													var flag=true;
													for(var i=0;i<parseInt(len);i++){
														if(document.getElementById('immunization'+i).checked){
															flag=false;
														}
													}
													if(flag){
														document.getElementById('immunizationText').value=document.getElementById('immunizationTextTemp').value;
													}
												}
										</script>
              <style>
											.tableScroll{
												overflow:scroll;
													height:100px;
													width:254px;
											}
											
										</style>
              
              <tr id="immunizationRow" style="display:none;">
                <td width="100%"><table width="100%" >
                    <tr>
                      <td width="15%" align="left">Immunizations</td>
                      <td width="62%" align="left">
						<textarea name="immunizationText" id="immunizationText" cols="50" rows="6" style="overflow:auto" class="input_field_color"></textarea>
						<textarea name="immunizationText1" id="immunizationText1" readOnly cols="50" rows="6" style="overflow:auto" class="input_field_color"></textarea>
						<input type="hidden" name="immunizationTextTemp" id="immunizationTextTemp"/>
						<input type="hidden" name="immunizationTextId" id="immunizationTextId"/>
					</td>
                      <td  width="23%" align="left"><div class="tableScroll" style="border:1px solid;">
                          <table border="0">
                            <% 												int lSize=0;
																try{
																	Hashtable ht		= 	util.getImmunizations();
																	ArrayList listOfIds =	(ArrayList) ht.get("Ids");
																	Integer id			=	0;
																	String desc			=	"";
																	if(listOfIds != null) {
																		System.out.println("size----"+listOfIds.size());
																		lSize			=	listOfIds.size();	
																		for(int i=0;i<listOfIds.size();i++) {
																			id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																			desc 		= 	ht.get(id).toString();%>
                            <tr>
                              <td align="left"><input type="checkbox" name="immunization" id="immunization<%=i%>" value="<%=desc%>" onClick="addImmunizationTotext('<%=desc%>',<%=i%>);"/>
                                <%=desc%> </td>
                            </tr>
                            <%														}
																	}
																} catch (Exception e) {
																	e.printStackTrace();
																}	%>
                            <input type="hidden" name="imLength" id="imLength" value="<%=lSize%>"/>
                          </table>
                        </div></td>
                    </tr>
                  </table></td>
              </tr>
              
              <tr>
                <td><table id="tblMedical" border="0" width="100%">
                  </table>
                  <input type="hidden" name="medicaltablelength" id="medicaltablelength" />
                </td>
              </tr>
              <tr>
                <td width="100%"><table width="100%">
                    <tr>
                      <td width="15%" align="left">Family History</td>
                      <td width="85%" align="left">
						<input type="hidden" name="familyHistoryTextId" id="familyHistoryTextId"/>
						<input type="hidden" name="familyHistoryTextUser" id="familyHistoryTextUser"/>
						<textarea name="familyHistoryText" id="familyHistoryText" cols="45" rows="6" style="overflow:auto" class="input_field_color"></textarea>
						<textarea name="familyHistoryText1" id="familyHistoryText1" readonly cols="50" rows="6" style="overflow:auto" class="input_field_color"></textarea>
                      </td>
                    </tr>
                  </table></td>
              </tr>
              <tr>
                <td><table class="odd" id="tblFamily" border="0" width="100%">
                  </table>
                  <input type="hidden" name="familytablelength" id="familytablelength" />
                </td>
              </tr>
              <script>
											function showAdditionalOption(id){
												for(var i=1001;i<=1015;i++){
													if(i==id){
														if(i==1015){
															document.getElementById('sh'+id).style="table";
															addRowFromOthers();
														}else{
															document.getElementById('sh'+id).style="table";
														}
													}else{
														document.getElementById('sh'+i).style="display:none";
													}
												}
											}
											
										</script>
              <tr>
                <td width="100%"><table width="100%">
                    <tr>
                      <td width="14%" align="left">Social History</td>
                      <td width="24%" align="left" style="padding-left:10px"><select name="personalHistory" id="personalHistory" class="input_field_color" onChange="showAdditionalOption(this.value)" >
                         <option value>Select</option>
                          <% 												try{
																	Hashtable ht		= 	util.getPersonalHistoryList();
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
                        </select>
                        &nbsp;
                        <!--<textarea name="personalHistoryText" id="personalHistoryText" cols="25" rows="2" style="overflow:auto" class="input_field_color"></textarea>
															<input type="button" name="add" value="Add" onclick="addRowToPersonalTable();"/>
														<input type="button" name="newPH" id="newPH" value="New"/> -->
                      </td>
                    </tr>
                    <tr align="center" width="100%">
                      <td  width="50%" colspan="2">
					   <!-- ***********Others****************** -->
                        <table width="100%"  id="sh1015" style="display:none">
							<tr>
								<td colSpan="4" align="right">Others:</td>
							</tr>
						</table>
					   <!-- ***********Smoking****************** -->
                        <table width="100%" border="1" id="sh1001" style="display:none">
                          <tr>
                            <td valign="top"><input type="radio" name="smokingCond" id="smokingCond1" value="1" onChange="showSmoking(this.value)" checked="true"/>
                              Yes
                              <input type="radio" name="smokingCond" id="smokingCond2" value="0" onChange="showSmoking(this.value)"/>
                              No </td>
                            <td id="smokeTable"><table>
                                <tr>
                                  <td align="left"><input type="radio" name="smokeTime" id="smokeTime1" value="1" onChange="hideSmokeLong(this.value)" checked="true"/>
                                    Previous
                                    <input type="radio" name="smokeTime" id="smokeTime2" value="0" onChange="hideSmokeLong(this.value)"/>
                                    Current </td>
                                </tr>
                                <tr>
                                  <td align="left">No Of Packs</td>
                                  <td align="left"><input type="text" name="smokePack" id="smokePack" size="2" value="1">
                                    <select name="smokeTimes" id="smokeTimes">
                                      <option value="Hour">Hour</option>
                                      <option value="Day">Day</option>
                                      <option value="Week">Week</option>
                                    </select>
                                  </td>
                                </tr>
                                <tr>
                                  <td align="left">No Of Years</td>
                                  <td align="left"><input type="text" name="smokeYear" id="smokeYear" size="2" value="1">
                                  </td>
                                </tr>
                                <tr id="smokePrevrow">
                                  <td align="left">How Long Ago</td>
                                  <td align="left"><input type="text" name="smokeQuit" id="smokeQuit" size="2" value="1">
                                  </td>
                                </tr>
								<tr id="smokePrevrow">
                                  <td align="left">Tobacco</td>
                                  <td align="left"><input type="radio" name="tobacooCond" id="tobacooCond1" value="1" />
													Yes
												  <input type="radio" name="tobacooCond" id="tobacooCond2" value="0" />
												  No 
												  
                                  </td>
                                </tr>
                              </table></td>
                            <td><input type="button" name="add" value="Add" onClick="addRowFromSmoke();"/>
                            </td>
                          </tr>
                        </table>
                        <!-- ***********Alcohol****************** -->
                        <table width="100%" border="1" id="sh1003" style="display:none">
                          <tr>
                            <td valign="top"><input type="radio" name="alcoholCond" id="alcoholCond1" value="1" onChange="showAlcohol(this.value)" checked="true"/>
                              Yes
                              <input type="radio" name="alcoholCond" id="alcoholCond2" value="0" onChange="showAlcohol(this.value)"/>
                              No </td>
                            <td id="alcoholTable"><table>
                                <tr>
                                  <td align="left"><input type="radio" name="alcoholTime" id="alcoholTime1" value="1" onChange="hideAlcoholLong(this.value)" checked="true"/>
                                    Previous
                                    <input type="radio" name="alcoholTime" id="alcoholTime2" value="0" onChange="hideAlcoholLong(this.value)"/>
                                    Current </td>
                                </tr>
                                <tr>
                                  <td align="left"> Cans/Pint </td>
                                  <td align="left"> Per Week </td>
                                </tr>
                                <tr>
                                  <td align="left"><input type="checkbox" name="beerAlc" id="beerAlc" size="1">
                                    Beer </td>
                                  <td align="left"><input type="text" name="beerYear" id="beerYear" size="2" value="1">
                                  </td>
                                </tr>
                                <tr>
                                  <td align="left"><input type="checkbox" name="wineAlc" id="wineAlc" size="1">
                                    Wine </td>
                                  <td align="left"><input type="text" name="wineYear" id="wineYear" size="2" value="1">
                                  </td>
                                </tr>
                                <tr>
                                  <td align="left"><input type="checkbox" name="liqAlc" id="liqAlc" size="1">
                                    Liqour </td>
                                  <td align="left"><input type="text" name="liqYear" id="liqYear" size="2" value="1">
                                  </td>
                                </tr>
                                <tr>
                                  <td align="left">No Of Years</td>
                                  <td align="left"><input type="text" name="drinkYear" id="drinkYear" size="2" value="1">
                                  </td>
                                </tr>
                                <tr id="alcPrevrow">
                                  <td align="left">How Long Ago</td>
                                  <td align="left"><input type="text" name="drinkQuit" id="drinkQuit" size="2" value="1">
                                  </td>
                                </tr>
                              </table></td>
                            <td><input type="button" name="add" value="Add" onClick="addRowFromAlcohol();"/>
                            </td>
                          </tr>
                        </table>
                        <!-- ***********Aspirin****************** -->
                        <table width="100%" border="1" id="sh1006" style="display:none">
                          <tr>
                            <td>No. Per Day</td>
                            <td valign="top"><input type="text" name="aspPerDay" id="aspPerDay" value="" />
                            </td>
                            <td> Others </td>
                            <td><input type="text" name="aspOthers" id="aspOthers" value="" />
                            </td>
                          </tr>
                          <tr>
                            <td>No. of Years</td>
                            <td valign="top"><input type="text" name="aspPerYear" id="aspPerYear" value="" />
                            </td>
                            <td colspan="2"><input type="button" name="add" value="Add" onClick="addRowFromAspirin();"/>
                            </td>
                          </tr>
                        </table>
                        <!-- ***********Caffeine****************** -->
                        <table width="100%" border="1" id="sh1007" style="display:none">
                          <tr>
                            <td valign="top"><input type="radio" name="caffeineCond" id="caffeineCond1" value="1" onChange="showCaffeine(this.value)" checked="true"/>
                              Yes
                              <input type="radio" name="caffeineCond" id="caffeineCond2" value="0" onChange="showCaffeine(this.value)"/>
                              No </td>
                            <td id="caffeineTable"><table>
                                <tr>
                                  <td align="left"><input type="radio" name="caffeineTime" id="caffeineTime1" value="1" onChange="hideCaffeineLong(this.value)" />
                                    Previous
                                    <input type="radio" name="caffeineTime" id="caffeineTime2" value="0" onChange="hideCaffeineLong(this.value)"/>
                                    Current </td>
                                </tr>
                                <tr>
                                  <td align="left"><input type="checkbox" name="coffee" id="coffee" size="1">
                                    Coffee </td>
                                  <td align="left"><input type="checkbox" name="tea" id="tea" size="1">
                                    Tea </td>
                                </tr>
                                <tr>
                                  <td align="left"><input type="checkbox" name="soda" id="soda" size="1">
                                    Soda </td>
                                  <td align="left"><input type="checkbox" name="caffOthers" id="caffOthers" size="1" onClick="displayCaffOthers()">
                                    Others
                                    <input type="hidden" id="caffOthersText" >
                                  </td>
                                </tr>
                                <tr>
                                  <td align="left"> No. Of Cups </td>
                                  <td align="left"><input type="text" name="caffCup" id="caffCup" size="2" value="">
                                  </td>
                                </tr>
                                <tr>
                                  <td align="left">No Of Years</td>
                                  <td align="left"><input type="text" name="caffYear" id="caffYear" size="2" value="">
                                  </td>
                                </tr>
                                <tr id="caffPrevrow">
                                  <td align="left">Stopped Drinking</td>
                                  <td align="left"><input type="text" name="caffQuit" id="caffQuit" size="2" value="">
                                    Years ago </td>
                                </tr>
                              </table></td>
                            <td><input type="button" name="add" value="Add" onClick="addRowFromCaffeine();"/>
                            </td>
                          </tr>
                        </table>
                        <!-- ***********Mental Work****************** -->
                        <table width="100%" border="1" id="sh1008" style="display:none">
                          <tr>
                            <td width="25%">Heavy
                              <input type="radio" name="mentalWork" id="mentalHeavy" /></td>
                            <td width="48%"> Moderate
                              <input type="radio" name="mentalWork" id="mentalMod" /></td>
                            <td> Light
                              <input type="radio" name="mentalWork" id="mentalLight" /></td>
                          </tr>
                          <tr>
                            <td>No. of hours per day</td>
                            <td valign="top"><input type="text" name="mentalWorkHour" id="mentalWorkHour" value="" />
                            </td>
                            <td align="right"><input type="button" name="add" value="Add" onClick="addRowFromMentalWork();"/>
                            </td>
                          </tr>
                        </table>
                        <!-- ***********Nutrition****************** -->
                        <table width="100%" border="1" id="sh1002" style="display:none">
                          <tr>
                            <td><input type="checkbox" name="mentalWork" id="diet1" />
                              Non Vegetarian Diet</td>
                            <td><input type="checkbox" name="mentalWork" id="diet2" />
                              Vegan Diet</td>
                          </tr>
                          <tr>
                            <td><input type="checkbox" name="mentalWork" id="diet3" />
                              Vegetarian Diet</td>
                            <td><input type="checkbox" name="mentalWork" id="diet4" />
                              Diabetic Diet</td>
                          </tr>
                          <tr>
                            <td><input type="checkbox" name="breakfast" id="breakfastNT" />
                              BreakFast
                              <input type="text" name="breakfastText" id="breakfastText" value="" />
                            </td>
                            <td valign="top"><input type="checkbox" name="lunch" id="lunchNT" />
                              Lunch
                              <input type="text" name="lunchText" id="lunchText" value="" />
                            </td>
                          </tr>
                          <tr>
                            <td><input type="checkbox" name="dinner" id="dinnerNT" />
                              Dinner
                              <input type="text" name="dinnerText" id="dinnerText" value="" />
                            </td>
                            <td valign="top"><input type="checkbox" name="snacks" id="snacksNT" />
                              Snacks
                              <input type="text" name="snacksText" id="snacksText" value="" />
                            </td>
                          </tr>
                          <tr>
                            <td><input type="checkbox" name="othersDiet" id="othersDiet" />
                              Others
                              <input type="text" name="othersDietText" id="othersDietText" value="" />
                            </td>
                            <td align="right"><input type="button" name="add" value="Add" onClick="addRowFromNutrition();"/>
                            </td>
                          </tr>
                        </table>
                        <!-- ***********Exercise****************** -->
                        <table width="100%" border="1" id="sh1005" style="display:none">
                          <tr>
                            <td width="25%">Heavy
                              <input type="radio" name="exercise" id="exerciseHeavy" /></td>
                            <td width="48%"> Moderate
                              <input type="radio" name="exercise" id="exerciseMod" /></td>
                            <td> Light
                              <input type="radio" name="exercise" id="exerciseLight" /></td>
                          </tr>
                          <tr>
                            <td>No. of hours per day</td>
                            <td valign="top"><input type="text" name="exerciseHour" id="exerciseHour" value="" />
                            </td>
                            <td align="right"><input type="button" name="add" value="Add" onClick="addRowFromExercise();"/>
                            </td>
                          </tr>
                        </table>
                        <!-- ***********Physical Work****************** -->
                        <table width="100%" border="1" id="sh1009" style="display:none">
                          <tr>
                            <td width="25%"><input type="radio" name="phyWork" id="phyWorkHeavy" />
                              Heavy</td>
                            <td width="26%"><input type="radio" name="phyWork" id="phyWorkMod" />
                              Moderate</td>
                            <td width="26%"><input type="radio" name="phyWork" id="phyWorkLight" />
                              Light</td>
                            <td><input type="radio" name="phyWork" id="phyWorkNone" />
                              None</td>
                          </tr>
                          <tr>
                            <td>No. of hours per day</td>
                            <td valign="top" colspan="2"><input type="text" name="phyWorkHour" id="phyWorkHour" value="" />
                            </td>
                            <td align="right"><input type="button" name="add" value="Add" onClick="addRowFromPhyWork();"/>
                            </td>
                          </tr>
                        </table>
                        <!-- ***********Sleep****************** -->
                        <table width="100%" border="1" id="sh1010" style="display:none">
                          <tr>
                            <td><input type="checkbox" id="diffSleep" />
                              Difficulty falling asleep</td>
                            <td><input type="text" id="diffSleepText" value="" /></td>
                          </tr>
                          <tr>
                            <td><input type="checkbox" id="snoring" />
                              Snoring</td>
                            <td><input type="text" id="snoringText" value="" /></td>
                          </tr>
                          <tr>
                            <td><input type="checkbox" id="dayDrowsy" />
                              Daytime drowsiness</td>
                            <td><input type="text" id="dayDrowsyText" value="" /></td>
                          </tr>
                          <tr>
                            <td><input type="checkbox" id="contDist" />
                              Continuity disturbances</td>
                            <td><input type="text" id="contDistText" value="" /></td>
                          </tr>
                          <tr>
                            <td><input type="checkbox"  id="morngAwake" />
                              Early morning awakening</td>
                            <td><input type="text"  id="morngAwakeText" value="" /></td>
                          </tr>
                          <tr>
                            <td><input type="checkbox" id="othersSleep" />
                              Others</td>
                            <td><input type="text" id="othersSleepText" value="" /></td>
                          </tr>
                          <tr>
                            <td colspan="2" align="right"><input type="button" name="add" value="Add" onClick="addRowFromSleep();"/></td>
                          </tr>
                        </table>
                        <!-- ***********Blood Transfusion****************** -->
                        <table width="100%" border="1" id="sh1011" style="display:none">
                          <tr>
                            <td width="25%"><input type="radio" name="bloodTrans" id="bloodTrans1" value="1" onChange="hideBloodRow(this.value)"/>
                              Yes</td>
                            <td width="48%"><input type="radio" name="bloodTrans" id="bloodTrans2" value="0" onChange="hideBloodRow(this.value)"/>
                              No</td>
                          </tr>
                          <tr id="bloodRow">
                            <td width="25%"><input type="radio" name="bloodTime" id="bloodTime1" />
                              Prior to 1991</td>
                            <td width="48%"><input type="radio" name="bloodTime" id="bloodTime2" />
                              After 1991</td>
                          </tr>
                          <tr>
                            <td align="right" colspan="2"><input type="button" name="add" value="Add" onClick="addRowFromBloodTrans();"/>
                            </td>
                          </tr>
                        </table>
                        <!-- ***********Personal****************** -->
                        <table width="100%" border="1" id="sh1012" style="display:none">
                          <tr>
                            <td>Born In</td>
                            <td align="left"><input type="text" name="bornIn" id="bornIn" value=""/></td>
                            <td>Living In</td>
                            <td align="left"><input type="text" name="livingIn" id="livingIn" value=""/></td>
                          </tr>
                          <tr>
                            <td>Marital Status</td>
                            <td align="left"><input type="text" name="maritalStat" id="maritalStat" value=""/></td>
                            <td>No. of children</td>
                            <td align="left"><input type="text" name="noOfChild" id="noOfChild" value=""/></td>
                          </tr>
                          <tr>
                            <td>Past Occupation</td>
                            <td align="left"><input type="text" name="pastOccup" id="pastOccup" value=""/></td>
                            <td>Present Occupation</td>
                            <td align="left"><input type="text" name="presntOccup" id="presntOccup" value=""/></td>
                          </tr>
                          <tr>
                            <td>Sexually Active</td>
                            <td align="left"><input type="radio" name="activeYes" id="activeYes1" value="1" onChange="showSexuallyActiveGrid(this.value)"/>
                              Yes </td>
                            <td><input type="radio" name="activeYes" id="activeYes2" value="0" onChange="showSexuallyActiveGrid(this.value)"/>
                              No </td>
                          </tr>
                          <tr id="sexuallyActRow">
                            <td colspan="4"><table>
                                <tr>
                                  <td width="58%"><input type="radio" name="diffSex" id="diffSex1" value="1"/>
                                    Hetrosexual</td>
                                </tr>
                                <tr>
                                  <td><input type="radio" name="diffSex" id="diffSex2" value="2"/>
                                    Homosexual</td>
                                  <td>Partner
                                    <input type="text" name="partner" id="partner" value="" class="input_field_medium"/></td>
                                </tr>
                                <tr>
                                  <td><input type="radio" name="diffSex" id="diffSex3" value="12"/>
                                    Both</td>
                                </tr>
                              </table></td>
                          </tr>
                          <tr>
                            <td><input type="checkbox" id="tatoo" name="tatoo"/>
                              Tatoo</td>
                            <td align="left" colspan="3"><input type="text" name="tatooText" id="tatooText" value="" class="input_field_large"/>
                            </td>
                          </tr>
                          <tr>
                            <td>Immunization</td>
                            <td align="left" colspan="3"><input type="text" name="immunText" id="immunText" value="" class="input_field_large"/>
                            </td>
                          </tr>
                          <tr>
                            <td align="right" colspan="4"><input type="button" name="add" value="Add" onClick="addRowFromPersonal();"/>
                            </td>
                          </tr>
                        </table>
                        <!-- ***********Drugs****************** -->
                        <table width="100%" border="1" id="sh1004" style="display:none">
                          <tr>
                            <td><input type="radio" name="drugsCond" id="drugsCond1" value="1" onChange="toggleDrugsOption(this.value)">
                              Yes</td>
                            <td><input type="radio" name="drugsCond" id="drugsCond2" value="0" onChange="toggleDrugsOption(this.value)">
                              No</td>
                            <td><input type="radio" name="drugsCond" id="drugsCond3" value="1" onChange="toggleDrugsOption(this.value)">
                              Drugs Used by sexual contact</td>
                          </tr>
                          <tr id="drugsOption" style="display:none">
                            <td colspan="3"><table width="100%">
                                <tr>
                                  <td><select name="drugsUsed" id="drugsUsed" multiple="true">
                                      <option value="" selected>Select</option>
                                      <option value="Vitamins">Vitamins</option>
                                      <option value="Laxatives">Laxatives</option>
                                      <option value="Sleeping(Pills)">Sleeping(Pills)</option>
                                      <option value="Antacids">Antacids</option>
                                      <option value="Marijuana">Marijuana</option>
                                      <option value="IV Drugs">IV Drugs</option>
                                      <option value="Cocaine">Cocaine</option>
                                      <option value="Sharing Needles">Sharing Needles</option>
                                    </select>
                                  </td>
                                  <td align="right"> When
                                    <input type="text" name="drugsWhen" id="drugsWhen" value=""/>
                                  </td>
                                </tr>
                                <tr>
                                  <td colspan="2" align="right"> How Long
                                    <input type="text" name="drugsLong" id="drugsLong" value=""/>
                                  </td>
                                </tr>
                              </table></td>
                          </tr>
                          <tr>
                            <td colspan="3" align="right"><input type="button" name="add" value="Add" onClick="addRowFromDrugs();"/></td>
                          </tr>
                        </table>
                        <!-- ***********Educational Need****************** -->
                        <table width="100%" border="1" id="sh1013" style="display:none">
                          <tr>
                            <td align="left"> Any Barrier to Learning? </td>
                            <td><input type="radio" name="learnCond" id="learnCond1" value="0" onChange="hideLearnCond(this.value)">
                              No</td>
                            <td><input type="radio" name="learnCond" id="learnCond2" value="1" onChange="hideLearnCond(this.value)">
                              Yes</td>
                          </tr>
                          <tr id="learnCondRow">
                            <td colspan="3"><table width="100%">
                                <tr>
                                  <td><input type="checkbox" id="language" onClick="displayLangOthers();"/>
                                    Language
                                    <input type="hidden" id="langText" value=""></td>
                                  <td><input type="checkbox" id="cultural"/>
                                    Cultural</td>
                                </tr>
                                <tr>
                                  <td><input type="checkbox" id="cognitive"/>
                                    Cognitive</td>
                                  <td><input type="checkbox" id="behavioural"/>
                                    Behavioural</td>
                                </tr>
                                <tr>
                                  <td><input type="checkbox" id="postProc"/>
                                    Post Procedure Care</td>
                                  <td><input type="checkbox" id="preOpIns"/>
                                    Pre-Op/Post-Op Instructions</td>
                                </tr>
                                <tr>
                                  <td><input type="checkbox" id="medReaction" onClick="hideMedReactOptions()"/>
                                    Medication Reaction</td>
                                  <td id="medoptionsRow" style="display:none"><table>
                                      <tr>
                                        <td><input type="checkbox" id="infConsent"/>
                                          Informed Consent</td>
                                      </tr>
                                      <tr>
                                        <td><input type="checkbox" id="medOthers" onClick="displayMROthers();"/>
                                          Other
                                          <input type="hidden" id="medOthersText" value=""></td>
                                      </tr>
                                    </table></td>
                                </tr>
                              </table></td>
                          </tr>
                          <tr id="learnCondRow1" >
                            <td>Education Provided To:</td>
                            <td colspan="2"><table>
                                <tr>
                                  <td><input type="checkbox" id="edPatient"/>
                                    Patient</td>
                                  <td><input type="checkbox" id="edSpouse"/>
                                    Spouse</td>
                                  <td><input type="checkbox" id="edHomeCare"/>
                                    Home Care Nurse</td>
                                  <td><input type="checkbox" id="edOther" onClick="displayEDOthers();"/>
                                    Other:
                                    <input type="hidden" id="edOtherText" value=""></td>
                                </tr>
                              </table></td>
                          </tr>
                          <tr>
                            <td align="right" colspan="3"><input type="button" name="add" value="Add" onClick="addRowFromEducational();"/>
                            </td>
                          </tr>
                        </table>
                        <!-- ***********Physical Abuse****************** -->
                        <table width="100%" border="1" id="sh1014" style="display:none">
                          <tr>
                            <td><select id="abuseOpt">
                                <option value="" selected>Select</option>
                                <option value="Domestic Abuse">Domestic Abuse</option>
                                <option value="Sexual Abuse">Sexual Abuse</option>
                                <option value="Child Abuse">Child Abuse</option>
                              </select>
                            </td>
                          </tr>
                          <tr>
                            <td align="right"><input type="button" name="add" value="Add" onClick="addRowFromPhysicalAbuse();"/>
                            </td>
                          </tr>
                        </table></td>
                  <!--    <td width="100%"><table width="100%">
                        <tr>
                         <td width="15%"></td>
                         <td width="85%"><div id="socialHistoryStyle">
                          <table class="odd" id="tblPersonal" border="0" width="100%">
                           </table>
                         <input type="hidden" name="personaltablelength" id="personaltablelength" />
                       </div></td>
                          </tr>
						  
                        </table></td> -->
						 <td width="50%"><table width="100%"><tr></tr>
                    <tr>
                      
                      <td width="50%" align="left">
						<div id="socialHistoryStyle">
                          <table class="odd" id="tblPersonal" border="0" >
                           </table>
                         <input type="hidden" name="personaltablelength" id="personaltablelength" />
                       </div>
                      </td>
                      </tr>
                      <tr><td width="50%" align="left" >
					  <textarea name="tblPersonalvalue" id="tblPersonalvalue" cols="50" rows="6" style="overflow:auto" class="input_field_color" readonly></textarea>
					  </td></tr>
                    </tr>
                  </table></td>
                    </tr>
                  </table></td>
              </tr>
              <tr> </tr>
              <tr>
			 
                <td width="100%"><table width="100%">
                    <tr>
                      <td width="15%" align="left">Occupational History</td>
                      <td width="85%" align="left">
						<input type="hidden" name="occupationalHistoryTextId" id="occupationalHistoryTextId"/>
						<input type="hidden" name="occupationalHistoryTextUser" id="occupationalHistoryTextUser"/>
						<textarea name="occupationalHistoryText" id="occupationalHistoryText" cols="45" rows="6" style="overflow:auto" class="input_field_color"></textarea>
						<textarea name="occupationalHistoryText1" id="occupationalHistoryText1" readOnly cols="50" rows="6" style="overflow:auto" class="input_field_color"></textarea>
                        <!--<select name="occupationalHistory" id="occupationalHistory" class="input_field_color" onfocus="getOccupationalHistory(this.id)">
																<option value="default"></option>
				<% 												try{
																	Hashtable ht		=	util.getOccupationalHistoryList();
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
															</select>&nbsp;<input type="button" name="add" value="Add" onclick="addRowToOccupationalTable(); "/>
																			<input type="button" name="newOH" id="newOH" value="New"/>-->
                      </td>
                    </tr>
                  </table></td>
              </tr>
              <tr>
                <td><table class="odd" id="tblOccupational" border="0" width="100%">
                  </table>
                  <input type="hidden" name="occupationaltablelength" id="occupationaltablelength" />
                </td>
              </tr>
              <tr>
                <td width="100%"><table width="100%">
                    <tr>
                      <td width="15%" align="left">Medication History</td>
                      <td width="85%" align="left">
						<input type="hidden" name="medicationTextHistoryId" id="medicationTextHistoryId"/>
						<input type="hidden" name="medicationTextHistoryUser" id="medicationTextHistoryUser"/>
						<textarea name="medicationHistoryText" id="medicationHistoryText" cols="45" rows="6"  style="overflow:auto" class="input_field_color"></textarea>
						<textarea name="medicationHistoryText1" id="medicationHistoryText1"  readOnly cols="50" rows="6" style="overflow:auto" class="input_field_color"></textarea>
					</td>
                    </tr>
                  </table></td>
              </tr>
              <tr id="menstrualH" style="display:none;">
                <td width="100%"><table width="100%">
                    <tr>
                      <td width="15%" align="left">Menstrual History</td>
                      <td width="85%" align="left"><select name="menstrualHistory" id="menstrualHistory" >
                          <option value="">Select</option>
                          <%												try{
																	Hashtable ht		= 	util.getMenstrualHistoryList();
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
                        </select>
                        &nbsp;
                        <input type="button" name="add" value="Add" onClick="addRowToMenstrualTable('0','');"/>
                      </td>
                    </tr>
                  </table></td>
              </tr>
              <tr>
                <td><table class="odd" id="tblMenstrual" border="0" width="100%">
                  </table>
                  <input type="hidden" name="menstrualtablelength" id="menstrualtablelength" />
                </td>
              </tr>
              <tr id="obstreticHry" style="display:none;">
                <td width="100%"><table width="100%">
                    <tr>
                      <td width="15%" align="left">Obstetric History</td>
                      <td width="85%" align="left"><select name="obstreticHistory" id="obstreticHistory" >
                          <option value="default">Select</option>
						  <option value="Others">Others</option>
                          <option value="Obstreric History Details" > Obstetric History Details</option>
                        </select>
                        &nbsp;
                        <input type="button" name="add" value="Add" onClick="addRowToObstreticTable('0');"/>
                      </td>
                    </tr>
                  </table></td>
              </tr>
              <tr>
                <td><table class="odd" id="tblObstretic" border="0" width="100%">
                  </table>
                  <input type="hidden" name="obstretictablelength" id="obstretictablelength" />
                  <table class="odd" id="tblPreBirth" border="0" width="100%">
                  </table>
                  <input type="hidden" name="pbirthtablelength" id="pbirthtablelength" />
                </td>
              </tr>
              <tr>
                <td align="right" style="position: fixed; top: 195px; right: 12px; " >
					<input type="button" name="historySaveBtn" id="historySaveBtn" value="Record" style=" background-color: #00FF00;display:none; "/>
					<input type="button" name="historySignOffBtn" id="historySignOffBtn" value="Sign Off" style=" background-color: #00FF00;display:none; "/>
                </td><!-- background:#FF0000; padding:4px; -->
              </tr>
            </table>
          </form>
        </div>
        <!--  END OF HISTORY TAB    -->
        <!--  BEGIN OF REVIEW OF SYSTEMS  -->
        <div class="tab-page" id="api-page">
          <h2 id="tab4" class="tab">Review Of Systems</h2>
          <script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "api-page" ) );
								</script>
          <script>
									function enableRosDesc(val){
										if(document.getElementById('rosCheck'+val).checked){
											document.getElementById('rosTextDesc'+val).disabled=false;
										}else{
											document.getElementById('rosTextDesc'+val).value="";
											document.getElementById('rosTextDesc'+val).disabled=true;
										}
									}
									
									$('#rosSaveBtn').live('click', function (event) {
											document.getElementById("rosSaveBtn").disabled	=	true;
											document.getElementById("rosSignOffBtn").disabled	=	true;
											var patId=document.getElementById('patientID').value;
											var epdId=document.getElementById('episodeID').value;	
											var tatId=document.getElementById('tatId').value;
												var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveRosData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId,$( "#rosForm" ).serialize(), {type: "data",success: function (data) {	}	})
																	.done(function(responseText) { 
																		document.getElementById("rosSaveBtn").disabled	=	false;
																		document.getElementById("rosSignOffBtn").disabled	=	false;
																		$('#rosForm')[0].reset();
																		rosSearch();
																		getRosWhileLoad();
																	})
										});
									
									$('#rosSignOffBtn').live('click', function (event) {
											document.getElementById("rosSaveBtn").disabled	=	true;
											document.getElementById("rosSignOffBtn").disabled	=	true;
											var patId=document.getElementById('patientID').value;
											var epdId=document.getElementById('episodeID').value;	
											var tatId=document.getElementById('tatId').value;
												var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveRosData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId+"&signOff=yes",$( "#rosForm" ).serialize(), {type: "data",success: function (data) {	}	})
																	.done(function(responseText) { 
																		
																		document.getElementById("rosSaveBtn").disabled		=	false;
																		document.getElementById("rosSignOffBtn").disabled	=	false;
																		$('#rosForm')[0].reset();
																		rosSearch();
																		var rosItemLen=parseInt(document.getElementById('rosDataLen').value);
																		for(var j=1;j<=parseInt(rosItemLen);j++){
																			document.getElementById("rosPkId"+j).value			=	"";
																		}
																	})
									});
									
									var rosTable;
									function rosSearch(){
										var patId=document.getElementById('patientID').value;
										var rosTable1 = $("#rosDetails").dataTable();
										rosTable1.fnDestroy();
										rosTable	=	$("#rosDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchReviewofSystems&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', rosTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										rosTable.fnSetColumnVis( 4, false,false );
									}
									
									$('#tab4').live('click', function (event) {
										rosSearch();
										//getRosWhileLoad();
									});
									
									function getTextForROS(id,iVal,desc){
										var rosItemLen=parseInt(document.getElementById('rosItemLength'+iVal).value)-1;
										var count=0;
										for(var i=1;i<=parseInt(rosItemLen);i++){
											if(document.getElementById('rosCheck'+iVal+'r'+i).checked){
												count=parseInt(count)+1;
											}
										}
										if(count==1 && document.getElementById(id).checked && document.getElementById("rosPkId"+iVal).value==""){
											document.getElementById('rosTextDesc'+iVal).value="";
										}else if(count==0){
											document.getElementById('rosTextDesc'+iVal).value=document.getElementById('prePopuTxtRos'+iVal).value;
										}
										if(document.getElementById(id).checked){
											if(document.getElementById('rosTextDesc'+iVal).value==""){
												document.getElementById('rosTextDesc'+iVal).value=document.getElementById('rosTextDesc'+iVal).value+desc
											}else{
												document.getElementById('rosTextDesc'+iVal).value=document.getElementById('rosTextDesc'+iVal).value+","+desc
											}
										}else{
											if(document.getElementById('rosTextDesc'+iVal).value.includes(','+desc)){
												document.getElementById('rosTextDesc'+iVal).value=document.getElementById('rosTextDesc'+iVal).value.replace(','+desc, '');
											}else if(document.getElementById('rosTextDesc'+iVal).value.includes(desc+',')){
												document.getElementById('rosTextDesc'+iVal).value=document.getElementById('rosTextDesc'+iVal).value.replace(desc+',', '');
											}else if(document.getElementById('rosTextDesc'+iVal).value.includes(desc)){
												document.getElementById('rosTextDesc'+iVal).value=document.getElementById('rosTextDesc'+iVal).value.replace(desc, '');
											}
										}	
									}
									
									
			function checkALLforROS(len){
			  var cAll = document.getElementById('checkAll').checked;
			  if(cAll){
				for (var i=1; i<=len; i++)  {
				      document.getElementById('rosDeptCheck'+i).checked = true;
				}
				}else{
               for (var i=1; i<=len; i++)  {
				      document.getElementById('rosDeptCheck'+i).checked = false;
				}
              }			
			}							
		</script>
          <style>
				.rosScroll{
					overflow:scroll;
					height:100px;
					width:100%;
			 }
			 
			   .underLine{width:25em !important}
		</style>
          <form name="rosForm" id="rosForm">
            <div id="container">
              <div id="demo_jui">
                <table id="rosDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>Review Of Systems</th>
                      <th>Remarks</th>
                      <th>Review Of Systems Id</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
              </div>
            </div>
            <table width="100%" border="0" >
			<%
			  int rosSize=0;
			  ArrayList rosht			= 	util.getReviewOfSystemsForClinicalRecordList(consDeptId);
			  rosSize					=	rosht.size();
			  
			%>
              <tr>
                <td width="100%"><table width="100%" border="0" class="reviews_system">
                    <tr class="hder">
					  <th width="10%">Check ALL <input type="checkbox" name="checkAll" id="checkAll" class="mainchecked" onclick="checkALLforROS('<%=rosSize%>')"/></th>
                      <th width="10%">System</th>
                      <th width="50%">Comments</th>
                      <th width="30%" ></th>
                    </tr>
				<%	
					try{
						int i=1;
						Iterator rosList		=	rosht.iterator();
						while(rosList.hasNext()){
							String canTextDesc	=	"";
							MasterReviewSystemsTbl ros	=	(MasterReviewSystemsTbl)rosList.next();
							if(ros.getCantext()!=null){
								canTextDesc	=	ros.getCantext();
								System.out.println("========="+canTextDesc);
							}	%>
							 <script>"<%=canTextDesc%>"</script>
							<tr>
								<td align="center" valign="top" style="border-bottom:1px solid #000" >
								<%  if(ros.getFlag()){ %>
										<input type="checkBox" name="rosDeptCheck<%=i%>" id="rosDeptCheck<%=i%>" /><!--checked="true"-->
								<%  } else {  %>
										<input type="checkBox" name="rosDeptCheck<%=i%>" id="rosDeptCheck<%=i%>"/>
								<%  } %>
								</td>
								<td style="border-bottom:1px solid #000" valign="top"><%=ros.getReviewSystemsDesc()%>
									<input type="hidden" name="rosId<%=i%>" id="rosId<%=i%>" value="<%=ros.getReviewSystemsId()%>"/>
									<input type="hidden" name="rosPkId<%=i%>" id="rosPkId<%=i%>" value=""/>
								</td>
								<td style="border-bottom:1px solid #000" valign="top" align="left">
									<textarea name="rosTextDesc<%=i%>" id="rosTextDesc<%=i%>" cols="85" rows="5" style="overflow:auto" class="input_field_color"><%=canTextDesc %></textarea>
									<input type="hidden" name="prePopuTxtRos<%=i%>" id="prePopuTxtRos<%=i%>" value="<%=canTextDesc%>"/>
								</td>
								<td style="border-bottom:1px solid #000" valign="top">
									<div class="rosScroll" style="border:1px solid;">
										<table width="100%" border="0">
										<%	
											ArrayList itList	=	ros.getReviewOfSystemsItemsTbl();
											Iterator itemIt		=	itList.iterator();
											int j=1;
											while(itemIt.hasNext()){
												ReviewOfSystemsItemsTbl rItem	=	(ReviewOfSystemsItemsTbl)itemIt.next();%>
												<tr>
													<td align="left" >
														<input type="checkBox" name="rosCheck<%=i%><%=j%>" id="rosCheck<%=i%>r<%=j%>" value="<%=rItem.getDescription()%>" onChange="getTextForROS(this.id,<%=i%>,'<%=rItem.getDescription()%>')"/>
														<%=rItem.getDescription()%>
													</td>
												</tr>
										<%		j++;
											}%>
											<input type="hidden" name="rosItemLength<%=i%>" id="rosItemLength<%=i%>" value='<%=j%>'/>
										</table>
									</div>
								</td>
							</tr>
                    <%		i++;
						}
						} catch (Exception e) {
							e.printStackTrace();
						}	%>
                    <input type="hidden" name="rosDataLen" id="rosDataLen" value="<%=rosSize%>" />
                  </table></td>
              </tr>
              <tr>
                <td align="right" style="position: fixed; top: 268px; right: 12px;">
					<input type="button" name="rosSaveBtn" id="rosSaveBtn" value="Record" style=" background-color: #00FF00;display:none; "/>
					<input type="button" name="rosSignOffBtn" id="rosSignOffBtn" value="Sign Off" style=" background-color: #00FF00;display:none; "/>
                </td>
              </tr>
            </table>
          </form>
        </div>
        <!--  End OF REVIEW OF SYSTEMS  -->
        <!--  START OF GENERAL EXAMINATION TAB    -->
        <div class="tab-page" id="general_examination">
          <h2 id="tab3" class="tab">Physical Examination</h2>
          <script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "general_examination" ) );
									
									$('#genExamSaveBtn').live('click', function (event) {
											document.getElementById("genExamSaveBtn").disabled	=	true;
											document.getElementById("genExamSignOffBtn").disabled	=	true;
											var patId=document.getElementById('patientID').value;
											var epdId=document.getElementById('episodeID').value;
											var tatId=document.getElementById('tatId').value;	
												var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveGeneralExaminationData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId,$( "#generalExaminationForm" ).serialize(), {type: "data",success: function (data) {	}	})
																	.done(function(responseText) { 
																		$('#generalExaminationForm')[0].reset();
																		document.getElementById("genExamSaveBtn").disabled	=	false;
																		document.getElementById("genExamSignOffBtn").disabled	=	false;
																		generalExaminationsSearch();
																		getGeneralExaminationsWhileLoad();
																	}) 
									});
									
									$('#genExamSignOffBtn').live('click', function (event) {
											document.getElementById("genExamSaveBtn").disabled	=	true;
											document.getElementById("genExamSignOffBtn").disabled	=	true;
											var patId=document.getElementById('patientID').value;
											var epdId=document.getElementById('episodeID').value;
											var tatId=document.getElementById('tatId').value;	
												var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveGeneralExaminationData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId+"&signOff=yes",$( "#generalExaminationForm" ).serialize(), {type: "data",success: function (data) {	}	})
																	.done(function(responseText) { 
																		$('#generalExaminationForm')[0].reset();
																		document.getElementById("genExamSaveBtn").disabled	=	false;
																		document.getElementById("genExamSignOffBtn").disabled	=	false;
																		generalExaminationsSearch();
																		var rosItemLen=parseInt(document.getElementById('genExamDataLen').value);
																		for(var j=1;j<=parseInt(rosItemLen);j++){
																			document.getElementById("genExamPkId"+j).value			=	"";
																		}
																	}) 
										//}						
									});
									var genExamTable;
									function generalExaminationsSearch(){
										var patId=document.getElementById('patientID').value;
										var genExamTable1 = $("#genExamTblDetails").dataTable();
										genExamTable1.fnDestroy();
										genExamTable	=	$("#genExamTblDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchGeneralExamination&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', genExamTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										genExamTable.fnSetColumnVis( 4, false,false );
									}
									
									$('#tab3').live('click', function (event) {
										generalExaminationsSearch();
										//getGeneralExaminationsWhileLoad();
									});
									
									function getTextForGenExam(id,iVal,desc){
										var genItemLen=parseInt(document.getElementById('genExamItemLength'+iVal).value)-1;
										var count=0;
										var txt="";
										if(desc=="Shoulder"){
											desc = "Shoulder:   Beighton's	:     /9\n"
											desc += "            ROM         :   Flexion  :\n";
											desc += "                            Abduction:\n";
											desc += "                            E R      :\n";
											desc += "            Tender on   :   GT:        LT:         Biceps:      ACJ:\n";
											desc += "            No Impingement\n";
											desc += "            Rotator Cuff :   Subscapularis: Good/weak/Painful\n";
											desc += "                             Supraspinatus: Good/weak/Painful\n";
											desc += "                             Infraspinatus:  Good/weak/Painful\n";
											desc += "            No Distal NVD\n";
										}else if(desc=="Elbow"){
											desc =  "Elbow:   No Swelling\n";
											desc += "         No Skin lesions\n";
											desc += "         No Distal NVD\n";
											desc += "         No Instability\n";
											desc += "         No redness\n";
											desc += "         Tenderness\n";
											desc += "         ROM:               Flexion     :\n";
											desc += "                            Extension   :\n";
											desc += "                            Pronation   :\n";
											desc += "                            Supination  :\n";
										}else if(desc=="Knees" || desc=="Joints"){
											if(desc=="Knees"){
												desc =  "Knees:   No Skin lesions\n";
											}else{
												desc =  "Joints:  No Skin lesions\n";
											}
											desc += "         No Distal NVD\n";
											desc += "         No Instability\n";
											desc += "         No redness\n";
											desc += "         Tenderness\n";
											desc += "         ROM:          Flexion:\n";
											desc += "                       Extension:\n";
											desc += "         ACL: Intact,   PCL: Intact / lax\n";
											desc += "         MCL: Intact,   LCL: Intact / lax\n";
											desc += "         No Distal NVD\n";
										}
										for(var i=1;i<=parseInt(genItemLen);i++){
											if(document.getElementById('genExamCheck'+iVal+'g'+i).checked){
												count=parseInt(count)+1;
											}
										}
										
										if(count==1 && document.getElementById(id).checked && document.getElementById("genExamPkId"+iVal).value=="" ){
											document.getElementById('genExamTextDesc'+iVal).value="";
										}else if(count==0){
											document.getElementById('genExamTextDesc'+iVal).value=document.getElementById('prePopuTxt'+iVal).value;
										}
										
										if(document.getElementById(id).checked){
											if(document.getElementById('genExamTextDesc'+iVal).value==""){
												document.getElementById('genExamTextDesc'+iVal).value=document.getElementById('genExamTextDesc'+iVal).value+desc
											}else{
												document.getElementById('genExamTextDesc'+iVal).value=document.getElementById('genExamTextDesc'+iVal).value+","+desc
											}
										}	
									
									}
									
			function checkALL(len){
				var cAll = document.getElementById('checkall').checked;
			  if(cAll){
				for (var i=1; i<=len; i++)  {
				      document.getElementById('gesDeptCheck'+i).checked = true;
				}
				}else{
               for (var i=1; i<=len; i++)  {
				      document.getElementById('gesDeptCheck'+i).checked = false;
				}
              }	

			
			}
			
			</script>
          <form name="generalExaminationForm" id="generalExaminationForm">
            <div id="container">
              <div id="demo_jui">
                <table id="genExamTblDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th>
                      <th>General Examination</th>
                      <th>Remarks</th>
                      <th>General Examination Id</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
              </div>
            </div>
            <table width="100%" border="0">
			  <%
			     int checksize = 0;
				 ArrayList generalExamHt = new ArrayList();
			    try{
					generalExamHt = 	util.getGeneralInstructionsForClinicalRecordList(deptGR);					
					checksize	  =	generalExamHt.size();
				 }catch(Exception e){
				   e.printStackTrace();
				 }
			  %>
              <tr>
                <td width="100%">
					<table width="100%" border="0" class="physical_exmination">
                    <tr class="hder">
					  <th  width="10%">Check ALL <input type="checkBox" name="checkall" id="checkall" onclick="checkALL('<%=checksize%>')"/></th>
                      <th  width="10%">General Examination</th>
                      <th  width="50%">Remarks</th>
                      <th  width="30%"></th>
					  <th></th>
                    </tr>
				<%	int genExamSize				=	0;
					try{						
						genExamSize				=	generalExamHt.size();
						int i=1;
						Iterator genList		=	generalExamHt.iterator();
						while(genList.hasNext()){
							MasterGeneralExaminationTbl gen=(MasterGeneralExaminationTbl)genList.next();%>
							<tr>
								<td align="center" style="border-bottom:1px solid #000" valign="top" >
								
								<%  if(gen.getFlag()){ %>
										<input type="checkBox" name="gesDeptCheck<%=i%>" id="gesDeptCheck<%=i%>" checked="true"/>
								<%  } else{  %>
										<input type="checkBox" name="gesDeptCheck<%=i%>" id="gesDeptCheck<%=i%>"/>
								<%  } %>
								</td>
								<td style="border-bottom:1px solid #000" valign="top"><%=gen.getGeneralExaminationDesc()%>
									<input type="hidden" name="genExamId<%=i%>" id="genExamId<%=i%>" value="<%=gen.getGeneralExaminationId()%>"/>
									<input type="hidden" name="genExamPkId<%=i%>" id="genExamPkId<%=i%>" value=""/>
								</td>
								<td style="border-bottom:1px solid #000" valign="top"><textarea name="genExamTextDesc<%=i%>" id="genExamTextDesc<%=i%>" cols="85" rows="4" style="overflow:auto" class="input_field_color"><%=gen.getPrepopulatedText()%></textarea>
									<input type="hidden" name="prePopuTxt<%=i%>" id="prePopuTxt<%=i%>" value="<%=gen.getPrepopulatedText()%>"/>
								</td>
								<td style="border-bottom:1px solid #000" valign="top">
									<div class="rosScroll" style="border:1px solid;">
										<table width="100%" border="0">
										<%	ArrayList itList	=	gen.getMasterGeneralExamItemsTbl();
											Iterator itemIt		=	itList.iterator();
											int j=1;
											while(itemIt.hasNext()){
												MasterGeneralExamItemsTbl rItem	=	(MasterGeneralExamItemsTbl)itemIt.next();%>
												<tr>
												  <td align="left" ><input type="checkBox" name="genExamCheck<%=i%><%=j%>" id="genExamCheck<%=i%>g<%=j%>" value="<%=rItem.getGeneralExamItemsDesc()%>" onChange="getTextForGenExam(this.id,<%=i%>,'<%=rItem.getGeneralExamItemsDesc()%>')"/>
													<%=rItem.getGeneralExamItemsDesc()%></td>
												</tr>
										<%		j++;
											}%>
											<input type="hidden" name="genExamItemLength<%=i%>" id="genExamItemLength<%=i%>" value='<%=j%>'/>
										</table>
									</div>
								</td>
							</tr>
                    <%		i++;
						}
					} catch (Exception e) {
						e.printStackTrace();
					}	%>
                    <input type="hidden" name="genExamDataLen" id="genExamDataLen" value="<%=genExamSize%>" />
					</table>
				</td>
              </tr>
              <tr>
                <td align="right" style="position: fixed; top: 268px; right: 12px;">
					<input type="button" name="genExamSaveBtn" id="genExamSaveBtn" value="Record" style=" background-color: #00FF00;display:none; "/>
					<input type="button" name="genExamSignOffBtn" id="genExamSignOffBtn" value="Sign Off" style=" background-color: #00FF00;display:none; "/>
                </td>
              </tr>
            </table>
          </form>
        </div>
        <!--  END OF GENERAL EXAMINATION TAB    -->
        <!--  BEGIN OF Diagnosis  -->
        <div class="tab-page" id="record_diagnosis">
          <h2 id="tab5" class="tab">Impressions</h2>
          <script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "record_diagnosis" ) );
								</script>
          <script>
									function openProDiagSFS(){
										var url='ICDSearchSFS.jsp?purpose=proDiag';
										window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
									}
									
									function openFinDiagSFS(){
										var url='ICDSearchSFS.jsp?purpose=finDiag';
										window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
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
									function addRowToProvisionalTable(ids,text,desc){
										var flag="false";
										if (document.getElementById('provisionaltablelength').value>=1)	{
											var a=document.getElementById('provisionaltablelength').value;
											var b;
											for(b=1;b<=a;b++) {
												if(ids!=""){
													if( (document.getElementById('hprovisionalDiagnosiss'+b).value) == ids ) {
														//alert('Record Already there, Update that Record');
														flag="true";
														
													}
												}
											}
										}
											if (flag!="true") {
											var mlastRow=document.getElementById('tblProvisional').rows.length-1;
											var tbl = document.getElementById('tblProvisional');
											var lastRow = tbl.rows.length;
											var iteration = lastRow+1;
											var row = tbl.insertRow(lastRow);
											
											//create a cell for Favourite
											var cell0 = row.insertCell(0);
											var el0=document.createElement("div");
											el0.id="pdSno"+iteration;
											el0.name="pdSno"+iteration;
											var textNode = document.createTextNode(iteration+")");
											el0.appendChild(textNode);
											cell0.appendChild(el0);
											var el01h = document.createElement('input');
											el01h.type = 'hidden';
											el01h.name = 'pdDiagPkId' + iteration;
											el01h.id = 'pdDiagPkId' + iteration;
											el01h.value =	"";
											cell0.appendChild(el01h);
										
											var cell11 = row.insertCell(1);
											var el11h = document.createElement('input');
											el11h.type = 'hidden';
											el11h.name = 'idFavPDICD' + iteration;
											el11h.id = 'idFavPDICD' + iteration;
											cell11.appendChild(el11h);
											var el11 = document.createElement('img');
											el11.name = 'pdICDFav' + iteration;
											el11.id = 'pd'+ids;
											if(ids!='others'){
												$.ajax({
													type: "GET",
													url: "ajaxAction.do?dispatch=checkFavICDCode&icdId="+ids+"&userId="+document.getElementById("favUser").value,
													dataType:"json",
													success: function(data){
														if(data){
															document.getElementById('pd'+ids).src="images/favourite_icon.png";
															document.getElementById('pd'+ids).onclick = function(event){makeUnFavouriteICDCode(event.target.id,document.getElementById("favUser").value)};
														}else{
															document.getElementById('pd'+ids).src="images/unfavourite_icon.png";
															document.getElementById('pd'+ids).onclick = function(event){makeFavouriteICDCode(event.target.id,document.getElementById("favUser").value)};
														}
													}
												});
											}
											cell11.appendChild(el11);
												
											var cell2 = row.insertCell(2);
											cell2.style.width="25%";
											var el2h = document.createElement('input');
											el2h.type = 'hidden';
											el2h.name = 'hprovisionalDiagnosiss' + iteration;
											el2h.id = 'hprovisionalDiagnosiss' + iteration;
											el2h.value = ids;
											var el2=document.createElement("div");
											el2.id="provisionalDiagnosiss"+iteration;
											el2.name="provisionalDiagnosiss"+iteration;
											var textNode = document.createTextNode(text);
											el2.appendChild(textNode);
											cell2.appendChild(el2);
											cell2.appendChild(el2h);
											
											// create a new cell   --3
											var cell3 = row.insertCell(3);
											var el3 = document.createElement('textarea');
											//el3.type = 'text';
											el3.name = 'pddescriptionn' + iteration;
											el3.id = 'pddescriptionn' + iteration;
											el3.value =desc;
											el3.setAttribute('class','underLine');
											cell3.appendChild(el3);
											
											
										
											// create a new cell for delete
											var cell5 = row.insertCell(4);
											var el5 = document.createElement('img');
											el5.name = 'proDel' + iteration;
											el5.id = 'proDel' + iteration;
											el5.src="images/delete.png";
											el5.onclick = function(){deleteRecordFromProvisionalTable(iteration)};
											cell5.appendChild(el5);
											document.getElementById('provisionaltablelength').value=iteration;
										}
									}
									
									//Delete record from Provisional Table
									function deleteRecordFromProvisionalTable(event) {
										var index= event;
										document.getElementById('proDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Remove?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														document.getElementById('proDel' + index).onclick			=	function(){deleteRecordFromProvisionalTable(index)};
														$(this).dialog("close");
													},
													Yes: function () {
														var tbl 		= 	document.getElementById('tblProvisional');
														var length  	= 	tbl.rows.length;
														if(length>0){
															var cpID		=	document.getElementById('pdDiagPkId'+index).value;
															document.getElementById("tblProvisional").deleteRow(index-1);
															if(cpID!=""){
																$.ajax({
																	type: "GET",
																	url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=PatientDiagnosisTbl&column=id&id="+cpID,
																	success: function(data){ 
																		diagnosisSearch();
																	}
																});
															}
															for(var i=parseInt(index)+1;i<=length;i++) {
																(function(i) {
																	var j	=	i-1;
																	document.getElementById('pdSno'+i).id						=	'pdSno' + j;
																	document.getElementById('pdSno'+j).name						=	'pdSno' + j;
																	document.getElementById('pdSno'+j).innerHTML				=	 j;
																	document.getElementById('pdDiagPkId'+i).id					=	'pdDiagPkId' + j;
																	document.getElementById('pdDiagPkId'+j).name				=	'pdDiagPkId' + j;
																	document.getElementById('idFavPDICD'+i).id					=	'idFavPDICD' + j;
																	document.getElementById('idFavPDICD'+j).name				=	'idFavPDICD' + j;
																	document.getElementsByName('pdICDFav'+i)[0].name			=	'pdICDFav' + j;
																	document.getElementById('hprovisionalDiagnosiss'+i).id		=	'hprovisionalDiagnosiss' + j;
																	document.getElementById('hprovisionalDiagnosiss'+j).name	=	'hprovisionalDiagnosiss' + j;
																	document.getElementById('provisionalDiagnosiss'+i).id		=	'provisionalDiagnosiss' + j;
																	document.getElementById('provisionalDiagnosiss'+j).name		=	'provisionalDiagnosiss' + j;
																	document.getElementById('pddescriptionn' + i).id			=	'pddescriptionn' + j;
																	document.getElementById('pddescriptionn' + j).name			=	'pddescriptionn' + j;
																	document.getElementById('proDel'+i).id						=	'proDel'+j;
																	document.getElementById('proDel'+j).name					=	'proDel' + j;
																	document.getElementById('proDel'+j).onclick					=	function(event){deleteRecordFromProvisionalTable(j)};
																}(i));
															}
															document.getElementById('provisionaltablelength').value				=	length-1;
														}										
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('provisionaltablelength').value != 0){
														document.getElementById('proDel' + index).onclick			=	function(){deleteRecordFromProvisionalTable(index)};
													}
												}
											});
									}
									function addRowToFinalTable(ids,text,desc) {
										var flag="false";
										if (document.getElementById('finaltablelength').value>=1)	{
											var a=document.getElementById('finaltablelength').value;
											var b;
											for(b=1;b<=a;b++) {
												if(ids!=""){
													if( (document.getElementById('hfinalDiagnosiss'+b).value) == ids ) {
														flag="true";
													}
												}
											}
										}
									if (flag!="true") {
											var mlastRow=document.getElementById('tblFinal').rows.length-1;
											var tbl = document.getElementById('tblFinal');
											var lastRow = tbl.rows.length;
											var iteration = lastRow+1;
											var row = tbl.insertRow(lastRow);
											//create a cell for Favourite
											var cell0 = row.insertCell(0);
											var el0=document.createElement("div");
											el0.id="fdSno"+iteration;
											el0.name="fdSno"+iteration;
											var textNode = document.createTextNode(iteration+")");
											el0.appendChild(textNode);
											cell0.appendChild(el0);
											var el01h = document.createElement('input');
											el01h.type = 'hidden';
											el01h.name = 'fdDiagPkId' + iteration;
											el01h.id = 'fdDiagPkId' + iteration;
											el01h.value =	"";
											cell0.appendChild(el01h);
											
											var cell11 = row.insertCell(1);
											var el11h = document.createElement('input');
											el11h.type = 'hidden';
											el11h.name = 'idFavFDICD' + iteration;
											el11h.id = 'idFavFDICD' + iteration;
											cell11.appendChild(el11h);
											var el11 = document.createElement('img');
											el11.name = 'fdICDFav' + iteration;
											el11.id = 'fd'+ids;
											if(ids!='others'){
												$.ajax({
													type: "GET",
													url: "ajaxAction.do?dispatch=checkFavICDCode&icdId="+ids+"&userId="+document.getElementById("favUser").value,
													dataType:"json",
													success: function(data){
														if(data){
															document.getElementById('fd'+ids).src="images/favourite_icon.png";
															document.getElementById('fd'+ids).onclick = function(event){makeUnFavouriteICDCode(event.target.id,document.getElementById("favUser").value)};
														}else{
															document.getElementById('fd'+ids).src="images/unfavourite_icon.png";
															document.getElementById('fd'+ids).onclick = function(event){makeFavouriteICDCode(event.target.id,document.getElementById("favUser").value)};
														}
													}
												});
											}
											cell11.appendChild(el11);
											
											var cell2 = row.insertCell(2);
											cell2.style.width="25%";
											var el2h = document.createElement('input');
											el2h.type = 'hidden';
											el2h.name = 'hfinalDiagnosiss' + iteration;
											el2h.id = 'hfinalDiagnosiss' + iteration;
											el2h.value = ids;
											var el2=document.createElement("div");
											el2.id="finalDiagnosiss"+iteration;
											el2.name="finalDiagnosiss"+iteration;
											var textNode = document.createTextNode(text);
											el2.appendChild(textNode);
											cell2.appendChild(el2);
											cell2.appendChild(el2h);
											// create a new cell   --3
											var cell3 = row.insertCell(3);
											var el3 = document.createElement('textarea');
											//el3.type = 'textarea';
											el3.name = 'fddescriptionn' + iteration;
											el3.id = 'fddescriptionn' + iteration;
											el3.value=desc;
											el3.setAttribute('class','underLine');
											cell3.appendChild(el3);
											// create a new cell for delete
											var cell5 = row.insertCell(4);
											var el5 = document.createElement('img');
											el5.name = 'finDel' + iteration;
											el5.id = 'finDel' + iteration;
											el5.src="images/delete.png";
											el5.onclick = function(){deleteRecordFromFinalTable(iteration)};
											cell5.appendChild(el5);
											
											document.getElementById('finaltablelength').value=iteration;
										}
									}
									
									//Delete record from Final Table
									function deleteRecordFromFinalTable(event) {
										var index= event;
										document.getElementById('finDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Remove?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														document.getElementById('finDel' + index).onclick			=	function(){deleteRecordFromFinalTable(index)};
														$(this).dialog("close");
													},
													Yes: function () {
														var tbl 		= 	document.getElementById('tblFinal');
														var length  	= 	tbl.rows.length;
														if(length>0){
															var cpID		=	document.getElementById('fdDiagPkId'+index).value;
															document.getElementById("tblFinal").deleteRow(index-1);
															if(cpID!=""){
																$.ajax({
																	type: "GET",
																	url: "ajaxAction.do?dispatch=deleteRowFromTable&tableName=PatientDiagnosisTbl&column=id&id="+cpID,
																	success: function(data){
																		diagnosisSearch();
																	}
																});
															}
															for(var i=parseInt(index)+1;i<=length;i++) {
																(function(i) {
																	var j	=	i-1;
																	document.getElementById('fdSno'+i).id						=	'fdSno' + j;
																	document.getElementById('fdSno'+j).name						=	'fdSno' + j;
																	document.getElementById('fdSno'+j).innerHTML				=	 j;
																	document.getElementById('fdDiagPkId'+i).id					=	'fdDiagPkId' + j;
																	document.getElementById('fdDiagPkId'+j).name				=	'fdDiagPkId' + j;
																	document.getElementById('idFavFDICD'+i).id					=	'idFavFDICD' + j;
																	document.getElementById('idFavFDICD'+j).name				=	'idFavFDICD' + j;
																	document.getElementsByName('fdICDFav'+i)[0].name			=	'fdICDFav' + j;
																	document.getElementById('hfinalDiagnosiss'+i).id			=	'hfinalDiagnosiss' + j;
																	document.getElementById('hfinalDiagnosiss'+j).name			=	'hfinalDiagnosiss' + j;
																	document.getElementById('finalDiagnosiss'+i).id				=	'finalDiagnosiss' + j;
																	document.getElementById('finalDiagnosiss'+j).name			=	'finalDiagnosiss' + j;
																	document.getElementById('fddescriptionn' + i).id			=	'fddescriptionn' + j;
																	document.getElementById('fddescriptionn' + j).name			=	'fddescriptionn' + j;
																	document.getElementById('finDel'+i).id						=	'finDel'+j;
																	document.getElementById('finDel'+j).name					=	'finDel' + j;
																	document.getElementById('finDel'+j).onclick					=	function(event){deleteRecordFromFinalTable(j)};
																}(i));
															}
															document.getElementById('finaltablelength').value				=	length-1;
														}										
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('finaltablelength').value != 0){
														document.getElementById('finDel' + index).onclick			=	function(){deleteRecordFromFinalTable(index)};
													}
												}
											});
									}	
									
									var diagnosisTable;
									function diagnosisSearch(){
										var patId=document.getElementById('patientID').value;
										var diagnosisTable1 = $("#diagnosisDetails").dataTable();
										diagnosisTable1.fnDestroy();
										diagnosisTable	=	$("#diagnosisDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchDiagnosis&patientId="+patId,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aLengthMenu": [[5,10, 25, 50, 100], [5,10,25, 50, 100]],
											"iDisplayLength": 5,
											aoColumnDefs  : [
											{
												"bUseRendered": false,
												"fnRender" : function ( oObj ) {
													return '<input type="checkbox" id=sd'+oObj.aData[1]+' onchange="addRow(this.id)"> ';
												},
												sClass: 'center', 
												"aTargets": [ 0 ],
												
											}]
										});
										diagnosisTable.fnSetColumnVis( 1, false,false );
										diagnosisTable.fnSetColumnVis( 6, false,false );
									}
									
									function addRow(ids){
										if(document.getElementById(ids).checked){
											$('<div></div>').appendTo('body')
												.html('<div><h6><br> Add To</h6></div>')
												.dialog({
													modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
													width: 'auto', resizable: false,
													buttons: {
														Final: function () {
															$.ajax({
																type: "GET",
																url: "ajaxAction.do?dispatch=searchDiagnosisForClinical&id="+ids.substring(2),
																dataType:"json",
																success: function(data){
																	if(data.Messages.length){
																		$.each(data.Messages, function(i,data){
																			if(data.code=="Others"){
																				addRowToFinalTable(data.id,data.code,data.desc);
																			}else{
																				addRowToFinalTable(data.id,data.code+":"+data.longDesc,data.desc);
																			}
																		});
																	}
																}
															});
															$(this).remove();
														}
													},
												
													close: function (event, ui) {
														document.getElementById(ids).checked=false;
														$(this).remove();
													}
												});
											
										}
									}
								
									$('#tab5').live('click', function (event) {
										if(document.getElementById("finaltablelength").value>0){
										$("#tblFinal tr").remove();
										document.getElementById("finaltablelength").value=0;
								}
										diagnosisSearch();
										addICDLOAD();
										getDiagnosisWhileLoad('clinical');
									});
									
									function addICDLOAD(){
										$('#icdTable').empty();
										addRowToICDTable('others','Others');
										jQuery.blockUI({ css: { border: 'none', 
											padding: '10px', 
											backgroundColor: '#000', 
											'-webkit-border-radius': '10px', 
											'-moz-border-radius': '10px', 
											opacity: .5, 
											color: '#fff'
										} });
										$.ajax({
											type: "GET",
											url: "ajaxAction.do?dispatch=getICDCodeFromAjax&searchString="+""+"&deptId="+'<%=user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId()%>',
											dataType:"json",
											success: function(data){
												if(data.Messages.length){
													$.each(data.Messages, function(i,data){
														//addRowToICDTable(data.icdID,data.icdCode+":"+data.icdDesc);
														addRowToFinalTable(data.id,data.code+":"+data.longDesc,data.desc);
													});
													//jQuery.unblockUI();
												}
												jQuery.unblockUI();
											}
										});
									}
									
									$('#diagnosisSave').live('click', function (event) {
										document.getElementById("diagnosisSave").disabled	=	true;
										document.getElementById("diagnosisSignOff").disabled	=	true;
										var patId=document.getElementById('patientID').value;
										var epdId=document.getElementById('episodeID').value;
										var tatId=document.getElementById('tatId').value;	
											var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveDiagnosisData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId,$( "#diagnosisSaveForm" ).serialize(), {type: "data",success: function (data) {	}	})
																.done(function(responseText) { 
																	$('#tblProvisional').empty();
																	$('#tblFinal').empty()
																	$("#provisionaltablelength").val("");
																	$("#finaltablelength").val("");
																	$('#diagnosisSaveForm')[0].reset();
																	document.getElementById("diagnosisSave").disabled	=	false;
																	document.getElementById("diagnosisSignOff").disabled	=	false;
																	diagnosisSearch();
																	//getICDCodesFromDept('<%=user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId()%>','diagnosis');
																	addICDLOAD();
																	getDiagnosisWhileLoad('clinical');
																}) 
									});
									
									$('#diagnosisSignOff').live('click', function (event) {
										document.getElementById("diagnosisSignOff").disabled	=	true;
										document.getElementById("diagnosisSave").disabled	=	true;
										var patId=document.getElementById('patientID').value;
										var epdId=document.getElementById('episodeID').value;
										var tatId=document.getElementById('tatId').value;	
											var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveDiagnosisData&patientId="+patId+"&episodeId="+epdId+"&tatId="+tatId+"&signOff=yes",$( "#diagnosisSaveForm" ).serialize(), {type: "data",success: function (data) {	}	})
																.done(function(responseText) { 
																	$('#tblProvisional').empty();
																	$('#tblFinal').empty()
																	$("#provisionaltablelength").val("");
																	$("#finaltablelength").val("");
																	$('#diagnosisSaveForm')[0].reset();
																	document.getElementById("diagnosisSave").disabled	=	false;
																	document.getElementById("diagnosisSignOff").disabled	=	false;
																	diagnosisSearch();
																	addICDLOAD();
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
											addICDLOAD();
											//getICDCodesFromDept('<%=user.getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId()%>','diagnosis');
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
											xhr.abort();
										}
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
          <form id="diagnosisSaveForm" name="diagnosisSaveForm" width="100%">
            <div id="container">
              <div id="demo_jui">
                <table id="diagnosisDetails" class="display" width="100%">
                  <thead>
                    <tr>
                      <th></th>
                      <th>Id</th>
                      <th>Encounter Id</th>
                      <th>Diagnosis</th>
                      <th>Description</th>
                      <th>Diagnosis Type</th>
                      <th>Diagnosis Id</th>
                      <th>Recorded By</th>
                      <th>Recorded Date</th>
                    </tr>
                  </thead>
                  <tbody>
                  </tbody>
                </table>
              </div>
            </div>
            <table width="100%" border="0" class="impressions">
              <tr>
                <td width="25%" colspan="2">
					<table width="100%">
						<tr class="icdAjax">
							<td align="left" style="padding-left:10px">
								<input type="checkbox" id="favICDCheck" name="favICDCheck" onClick="favICDCodeClick()">
								From Favourites
							</td>
							<td align="right">
								Search:<input type="text" id="icdAjax" name="icdAjax" onkeyup="getFromICDAjax()" />
							</td>
						</tr>
						<tr>
						  <td width="100%" align="left" colspan="2">
							<div id="icdTableStyle"><table id="icdTable" width="100%"></table><input type="hidden" id="icdTableLen"></div>
						  </td>
						</tr>
					</table>
				</td>               
              </tr>
			  <tr>
			  <td valign="top" align="center">
			  <table border="0" cellspacing="4" cellpadding="4"><tr><td><table border="0" cellspacing="0" cellpadding="0">
                    <tr>
                      <td class="leftcurvebtn">&nbsp;</td>
                      <td><input type="button" value="Add to Provisional Diagnosis" class="middlebtn" onClick="moveOptionsToPD();"  />
                      </td>
                      <td class="rightcurvebtn"></td>
                    </tr>
                  </table></td><td><table border="0" cellspacing="0" cellpadding="0">
                    <tr>
                      <td class="leftcurvebtn">&nbsp;</td>
                      <td><input type="button" value="Add to Final Diagnosis" class="middlebtn" onClick="moveOptionsToFD();" />
                      </td>
                      <td class="rightcurvebtn"></td>
                    </tr>
			</table></td></tr></table>
				
			</td>
			</tr>
			<tr>
			<td>
				<table border="0"><tr>
				<td align="left" valign="top">
				<div xmlns="" class="codeSnippetContainer" id="code-snippet-2">
                              <div class="codeSnippetContainerTabs">
                                <div dir="ltr" class="codeSnippetContainerTabSingle"><a>Provisional Diagnosis</a><a id="afocus" href="javascript:openProDiagSFS(); "><img border="0" src="images/icon_sfs.gif" class="icon"></a></div>
                              </div>
                              <div class="codeSnippetContainerCodeContainer">
                                <div dir="ltr" class="codeSnippetContainerCode" id="CodeSnippetContainerCode_e04f7d09-29ba-4f80-a837-0be52cc5b827">
                                  <div style="color:Black; height:300px" id="ccStyle">
                                    <table id="tblProvisional" name="tblProvisional" border="0" width="100%" >
									</table>
									<input type="hidden" id="provisionaltablelength" name="provisionaltablelength"/>
                                  </div>
                                </div>
                              </div>
                            </div>
                  </td>
				
							</tr>
							
							<tr>
                <td align="left" valign="top">
				<div xmlns="" class="codeSnippetContainer" id="code-snippet-2">
                              <div class="codeSnippetContainerTabs">
                                <div dir="ltr" class="codeSnippetContainerTabSingle"><a>Final Diagnosis</a><a id="afocus" href="javascript:openFinDiagSFS(); "><img border="0" src="images/icon_sfs.gif" class="icon"></a></div>
                              </div>
                              <div class="codeSnippetContainerCodeContainer">
                                <div dir="ltr" class="codeSnippetContainerCode" id="CodeSnippetContainerCode_e04f7d09-29ba-4f80-a837-0be52cc5b827">
                                  <div style="color:Black; height:300px" id="hisIllnessStyle">
                                    <table id="tblFinal" name="tblFinal" border="0" width="100%">
									</table>
									<input type="hidden" id="finaltablelength" name="finaltablelength"/>
                                  </div>
                                </div>
                              </div>
                            </div>
				</td>
			  </tr>
							
							
							</table></td>
			</tr>
			
              <tr>
                <td align="right" colspan="3" style="position: fixed; top: 268px; right: 12px;">
					<input type="button" name="diagnosisSave" id="diagnosisSave" value="Record" style=" background-color: #00FF00;display:none; "/>
					<input type="button" name="diagnosisSignOff" id="diagnosisSignOff" value="Sign Off" style=" background-color: #00FF00;display:none; "/>
                </td>
              </tr>
            </table>
          </form>
        </div>
        <!--  End OF REVIEW OF SYSTEMS  -->
        <!--  BEGIN OF PLAN OF CARE  -->
        <div class="tab-page" id="plan_of_care">
          <h2 id="tab6" class="tab">Plan Of Care</h2>
          <script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "plan_of_care" ) );
								</script>
          <script>
									$('#orderByResetBtn').live('click', function (event) {
										document.getElementById('orderById').value="";
										document.getElementById('orderByName').value="";
										document.getElementById('orderByName').readOnly=false;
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
													document.getElementById("orderByName").readOnly=true;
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
									});


									function resetServiceValue(){
										document.getElementById('serviceId').value="";
										document.getElementById('serviceName').value="";
										document.getElementById('serviceName').readOnly=false;
									}

									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#serviceName" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchServicesForClinicalRecord",
											select: function( event, ui ) {
												
												var jqxhr = $.post("ajaxAction.do?dispatch=checkTestPanelAvailable&packServiceId="+ui.item.matId+"&testOrPanel=serviceOrder", {type: "data",success: function (data){} })
												.done(function(responseText) { 
													
														$( "#serviceName" ).val( ui.item.matName);
														$( "#serviceId" ).val( ui.item.matId);
														document.getElementById("serviceName").readOnly=true;
														getServicePriceandUOM();
														return false;
												})
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("serviceName").value='';
													document.getElementById("serviceId").value='';
													return false;
												}else{
													document.getElementById("serviceName").readOnly=true;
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
											.append( "<a>" + item.matName +"=>"+item.matGrpName+"=>"+item.matDeptName+"</a>" )
											.appendTo( ul );
											
										};	
									});

									function getServicePriceandUOM() {
										if(document.getElementById("patientID").value==""){
											alert("select Patient ID");
											resetServiceValue();
											return false;
										} 
										var str			=	document.getElementById('serviceId').value;
										if(str == "") {
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Clinical Record', 
												message:  'Select Service', 
												timeout:   2000 
											});
											return false;
										}
										var epType=document.getElementById("episodeType").value;
										if(str=='CHHC0000059' && (epType=='ipd' || epType=='emg' || epType=='dac')){
											getHelthCheckPriceForClinical(str,"","","",$('#patientID').val(),$('#episodeID').val(),"","");
											//getHelthCheckPriceForClinical(str,payerName,name,payerGrp,rateType,interPatCat);
										}else {
											if(str=='CHHC0000059'){
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Clinical Record', 
													message:  'This Service Cannot be Added For this Episode Type', 
													timeout:   2000 
												});
												return false;
											}else{
												getServicePriceMatrix(str,"","","",$('#patientID').val(),$('#episodeID').val(),"","");
											}
										}
									}
									
									function addServiceRows(result) {
										jQuery.unblockUI();
										var orderedItems	=	document.getElementById('previousOrders').value;
										var items			=	result.split("#");
										var n 				= 	orderedItems.indexOf(items[4]);
										var preViousFalg	=	false;
										var currentFalg		=	false;
										if(parseInt(n)>=0){
											preViousFalg=true;
										}
										var tblLength=document.getElementById('serviceTblLength').value;
										for(var i=1;i<=tblLength;i++){
											if(document.getElementById('service'+i).value == items[4]){
												currentFalg=true;
											}
										}
										if(preViousFalg || currentFalg){
											$('<div></div>').appendTo('body')
												.html('<div><h6><br> Service has been ordered. Do you want to add it?</h6></div>')
												.dialog({
													modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
													width: 'auto', resizable: false,
													buttons: {
														Yes: function () {
															$(this).remove();
															adjustServiceTable(result);
														},
														No: function () {
															$(this).dialog("close");
															resetServiceValue();
														}
													},
													close: function (event, ui) {
														$(this).remove();
														resetServiceValue();
													}
												});
										}else{
											adjustServiceTable(result);
										}
									}
									function placeOrder(result,rowNo){
										document.getElementById("serviceTbl").style.display ="table";
										var items		=	result.split("#");
										var mlastRow	=	document.getElementById('serviceTbl').rows.length;
										var tbl 		= 	document.getElementById('serviceTbl');
										//var lastRow 	= 	tbl.rows.length;
										// if there's no header row in the table, then iteration = lastRow + 1
										//console.log('---in add---'+rowNo);
										var lastRow		=	rowNo;
										var iteration 	= 	lastRow;
										var row 		= 	tbl.insertRow(lastRow);		
										if(lastRow==0) {
											$(row).addClass('hder'); 
											var cell0 = row.insertCell(0);
											var textNode = document.createTextNode('S.No');
											cell0.appendChild(textNode);
											var cell20 = row.insertCell(1);
											var textNode = document.createTextNode('Service Group');
											cell20.appendChild(textNode);
											var cell01 = row.insertCell(2);
											var textNode = document.createTextNode('Department');
											cell01.appendChild(textNode);
											var cell21 = row.insertCell(3);
											var textNode = document.createTextNode('Service');
											cell21.appendChild(textNode);
											var cell02 = row.insertCell(4);
											var textNode = document.createTextNode('Quantity');
											cell02.appendChild(textNode);
											var cell22 = row.insertCell(5);
											cell22.style =	'display:none';
											var textNode = document.createTextNode('UOM');
											cell22.appendChild(textNode);
											var cell03 = row.insertCell(6);
											cell03.style =	'display:none';
											var textNode = document.createTextNode('Duration');
											cell03.appendChild(textNode);
											var cell23 = row.insertCell(7);
											var textNode = document.createTextNode('Reason For Procedure');
											cell23.appendChild(textNode);
											var cell24 = row.insertCell(8);
											var textNode = document.createTextNode('Remarks');
											cell24.appendChild(textNode);
											var cell04 = row.insertCell(9);
											var textNode = document.createTextNode('Priority');
											cell04.appendChild(textNode);
											var cell25 = row.insertCell(10);
											var textNode = document.createTextNode('Calc');
											cell25.appendChild(textNode);
											var cell26 = row.insertCell(11);
											var textNode = document.createTextNode('Cancel');
											cell26.appendChild(textNode);
											
											var iteration = 1;
											var row = tbl.insertRow(1);
											mlastRow=0;
										}
										var cell0 		= 	row.insertCell(0);
										var el0			=	document.createElement("div");
										el0.id			=	"serSno"+iteration;
										el0.name		=	"serSno"+iteration;
										var textNode 	= 	document.createTextNode(iteration);
										el0.appendChild(textNode);
										cell0.appendChild(el0);										
										var el11 		= 	document.createElement('input') ;
										el11.type		=	'hidden';
										el11.name		=	'payerPlan'+iteration;
										el11.id			=	'payerPlan'+iteration;
										el11.value		=	items[9];
										cell0.appendChild(el11);
										
										var el11a 		= 	document.createElement('input') ;
										el11a.type		=	'hidden';
										el11a.name		=	'matBillHeadsCode'+iteration;
										el11a.id		=	'matBillHeadsCode'+iteration;
										el11a.value		=	items[18];
										cell0.appendChild(el11a);
										var el11b 		= 	document.createElement('input') ;
										el11b.type		=	'hidden';
										el11b.name		=	'matMtposMara'+iteration;
										el11b.id		=	'matMtposMara'+iteration;
										el11b.value		=	items[19];
										cell0.appendChild(el11b);
										
										var cell2 		= 	row.insertCell(1);
										var el2 		= 	document.createTextNode(items[1]);
										cell2.appendChild(el2);
										var el21 		= 	document.createElement('input') ;
										el21.type		=	'hidden';
										el21.name		=	'serviceGroup'+iteration;
										el21.id			=	'serviceGroup'+iteration;
										el21.value		=	items[0];
										cell2.appendChild(el21);				
										var cell3 		=	row.insertCell(2);
										var el3 		=	document.createTextNode(items[3]);
										cell3.appendChild(el3); 
										var el31 		= 	document.createElement('input') ;
										el31.type		=	'hidden';
										el31.name		=	'department'+iteration;
										el31.id			=	'department'+iteration;
										el31.value		=	items[2];
										cell3.appendChild(el31);
										var cell4 		= 	row.insertCell(3);
										if(items[19] != "ZER1" && items[19] != "ZLEI") {
												var el4 	= 	document.createTextNode(items[5]+"("+items[7]+")");
											cell4.appendChild(el4);
										} else {  
											var el4=document.createElement("div");
											var alink = document.createElement("a");
											alink.id="link"+iteration;
											alink.href = "javaScript:void(0)";
											//alink.href = "javascript:getTestDetails('"+items[4]+"','"+iteration+"')";
											alink.text = items[5]+"("+items[7]+")";
											el4.appendChild(alink);
											
											var el5=document.createElement("div");
											el5.id="large"+iteration;
											el5.className	=	'large';
											var innerDiv=document.createElement("div");
											innerDiv.id="tip"+iteration;
											innerDiv.className	=	'ttip';
											el5.appendChild(innerDiv);
											el4.appendChild(el5);
											cell4.appendChild(el4);
											
											$('#link'+iteration).click(function() {
												$(".ttip").fadeOut("fast");
												$(".large").fadeOut("fast");
												var $this = $(this);
												$.ajax({
													type: "POST",
													url: "episodeAction.do?dispatch=getTestDetails&materialId="+items[4],
													dataType:"json",
													success: function(data){
														if(data.test.length){
															var testsList = "<table><tr><td><b>'"+items[5]+"'</b></td></tr>"
															$.each(data.test, function(key,val){
																testsList += '<tr><td>'+val.testDesc+'</td></tr>';
															});
															testsList += "</table>";
															$this.parent().children('#large'+iteration).html(function() {
																$('#tip'+iteration).css({
																	left: $this.position() + '20px',
																	top: $this.position() + '50px'
																}).show().html(testsList);
															}).fadeIn("fast");
														}else{
															jQuery.blockUI( { 
																theme:     true, 
																title:    'Lab Details', 
																message:  'No Test Under This Panel', 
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
										}
										var el41 		= 	document.createElement('input') ;
										el41.type		=	'hidden';
										el41.name		=	'service'+iteration;
										el41.id			=	'service'+iteration;
										el41.value		=	items[4];
										cell4.appendChild(el41);	 
										var el51 		= 	document.createElement('input');
										el51.type 		= 	'hidden';
										el51.name 		= 	'servicePrice' + iteration;
										el51.id 		= 	'servicePrice' + iteration;
										el51.value		=	items[7];
										cell4.appendChild(el51);
										var cell6 		= 	row.insertCell(4);
										if(items[0]!='172'){
											cell6.style =	'display:table-column';
										}
										if(items[19]!='ZSUR'){
											var el6		 	= 	document.createElement('input');
											el6.className	=	'input_field_text';
											el6.type		=	'text';
											el6.style		=   'width:40px';
											el6.name 		= 	'frequency' + iteration;
											el6.id 			= 	'frequency' + iteration;
											if(items[0] == "1014") {
												el6.readOnly=	true;
											}
											el6.value		=	'1';
											el6.size 		= 	5;
											el6.maxLength 	= 	3;
											el6.className	=	"input_field_mdropdown validate[required,custom[onlyNumbers]]";	
											cell6.appendChild(el6);
										}
										var cell7 		= 	row.insertCell(5);
										cell7.style =	'display:none';
										if(items[19]!='ZSUR'){
											var el7 		= 	document.createElement('select');
											el7.name 		= 	'uom' + iteration;
											el7.id 			= 	'uom' + iteration;
											el7.setAttribute('class','input_field_color');
											var objOption1 	=	document.createElement('option') ;
											objOption1.text	=	"Days"; 
											objOption1.value=	"Days";
											el7.options.add(objOption1)
											var objOption2 	=	document.createElement('option') ;
											objOption2.text	=	"Weeks"; 
											objOption2.value=	"Weeks";
											el7.options.add(objOption2)
											var objOption3 	=	document.createElement('option') ;
											objOption3.text	=	"Months";
											objOption3.value=	"Months";
											el7.options.add(objOption3)
											var objOption4 	=	document.createElement('option') ;
											objOption4.text	=	"Years"; 
											objOption4.value=	"Years";
											el7.options.add(objOption4)
											cell7.appendChild(el7);										
										}
										var cell8 		=	row.insertCell(6);
										cell8.style =	'display:none';
										if(items[19]!='ZSUR'){
											var el8 		= 	document.createElement('input');
											el8.type 		= 	'text';
											el8.name 		= 	'durationS' + iteration;
											el8.id 			= 	'durationS' + iteration;
											el8.setAttribute('class','input_field_medium validate[custom[integer]]');
											el8.size		=	5;
											el8.maxLength 	=	2;
											el8.value		=	1;
											cell8.appendChild(el8);
										}
										var cell9 		= 	row.insertCell(7);
										if(items[19]!='ZSUR'){
											
											var el91 		= 	document.createElement('textarea');
											el91.type 		= 	'text';
											el91.name 		= 	'serReasons' + iteration;
											el91.id 		= 	'serReasons' + iteration;
											if(items[0]==38){
											//	el91.className='validate[required]';
											}
											cell9.appendChild(el91);
										}	
										var cell9 		= 	row.insertCell(8);
										if(items[19]!='ZSUR'){
												
											var el91 		= 	document.createElement('textarea');
											el91.type 		= 	'text';
											el91.name 		= 	'serComments' + iteration;
											el91.id 		= 	'serComments' + iteration;
											cell9.appendChild(el91);
										}	
										var cell11 		= 	row.insertCell(9);
										if(items[19]!='ZSUR'){
												
											var el11 		= 	document.createElement('input');
											el11.type 		= 	'checkbox';
											el11.name 		= 	'serPriority' + iteration;
											el11.id 		= 	'serPriority' + iteration;
											cell11.appendChild(el11);
										}
										var cell12 		= 	row.insertCell(10);
										if(items[19]=='ZSUR'){
												
											var el121 		= 	document.createElement('input');
											el121.type 		= 	'checkbox';
											el121.name 		= 	'calcFee' ;
											el121.id 		= 	'calcFee' + iteration;
											el121.value		=	iteration;
											el121.setAttribute('class','validate[minCheckbox[1],maxCheckbox[1]] checkbox');
											cell12.appendChild(el121);
										}
										//<input class=" type="checkbox" name="group[group]" id="maxcheck1" value="5"/>
										//create a cell for delete
										var cell10 = row.insertCell(11);
										var el10 = document.createElement('img');
										el10.name = 'ServcDel' + iteration;
										el10.id = 'ServcDel' + iteration;
										el10.src="images/delete.png";
										el10.onclick = function(){deleteRecordFromServicesTable(iteration)};
										cell10.appendChild(el10);
										
										var el11c 		= 	document.createElement('input');
										el11c.type 		= 	'hidden';
										el11c.name 		= 	'serviceAlias' + iteration;
										el11c.id 		= 	'serviceAlias' + iteration;
										el11c.value		=	items[5];
										cell10.appendChild(el11c);
										
										var el111c 		= 	document.createElement('input');
										el111c.type 	= 	'hidden';
										el111c.name 	= 	'serviceCode' + iteration;
										el111c.id 		= 	'serviceCode' + iteration;
										el111c.value	=	items[10];
										cell10.appendChild(el111c);
										
										var el1111c 		= 	document.createElement('input');
										el1111c.type 	= 	'hidden';
										el1111c.name 	= 	'serPackId' + iteration;
										el1111c.id 		= 	'serPackId' + iteration;
										el1111c.value	=	items[11];
										cell10.appendChild(el1111c);
										resetServiceValue();
										$("#orderForm").validationEngine();
									}
									
									function adjustServiceTable(result) {
										var tbl 		= 	document.getElementById('serviceTbl');
										var length  	= 	tbl.rows.length;
										if(parseInt(length)==0){
											placeOrder(result,0);
											document.getElementById('serviceTblLength').value	=	1;
										}else if(parseInt(length)==1){
											placeOrder(result,1);
											document.getElementById('serviceTblLength').value	=	1;
										}else{
											var items		=	result.split("#");
											var groupId		=	items[0];
											var rowNo=0,rowNo1=0;
											if(parseInt(groupId) ==	29){
												for(var j=1;j<parseInt(length);j++){
													if(document.getElementById("serviceGroup"+j).value=="29"){
														rowNo	=	j;
													}
												}
												if(rowNo==0){
													rowNo	=	1;
												}else{
													rowNo	=	rowNo+1;
												}
											}else if(parseInt(groupId) ==	38){
												for(var j=1;j<parseInt(length);j++){
													if(document.getElementById("serviceGroup"+j).value=="38"){
														rowNo	=	j;
													}else if(document.getElementById("serviceGroup"+j).value=="29"){
														rowNo1	=	j;
													}
												}
												if(rowNo==0){
													if(parseInt(rowNo1)>0){
														rowNo	=	parseInt(rowNo1)+1;
													}else{
														rowNo	=	1;
													}
												}else{
													rowNo	=	rowNo+1;
												}
											}else{
												rowNo	=	length;
											}
											if(parseInt(rowNo)<parseInt(length)){
												for(var i=parseInt(length)-1;i>=parseInt(rowNo);i--) {
													(function(i) {
														var j	=	i+1;
														document.getElementById('payerPlan'+i).id			=	'payerPlan' + j;
														document.getElementById('payerPlan'+j).name			=	'payerPlan' + j;
														document.getElementById('payerPlan'+j).onchange 	= 	function() { document.getElementById("service"+j).value	=""};
														document.getElementById('serviceGroup'+i).id		=	'serviceGroup' + j;
														document.getElementById('serviceGroup'+j).name		=	'serviceGroup' + j;
														document.getElementById('serviceGroup'+j).onchange 	= 	function() { getRos(this.value,'department',j)  };
														document.getElementById('department' + i).id		=	'department' + j;
														document.getElementById('department' + j).name		=	'department' + j;
														document.getElementById('department' + j).onchange 	= 	function() { getRos(this.value,'service',j)  };
														document.getElementById('service' + i).id			=	'service' + j;
														document.getElementById('service' + j).name			=	'service' + j;
														document.getElementById('service' + j).onchange 	= 	function() { getClinicalSerPriceMinPriceFromSerId(this.value,'servicePrice','servicePrice',j,document.patientHistory.patientID.value,document.patientHistory.episodeID.value,'minPrice')}; 
														document.getElementById('serviceCode' + i).id		=	'serviceCode' + j;
														document.getElementById('serviceCode' + j).name		=	'serviceCode' + j;
														document.getElementById('serviceAlias' + i).id		=	'serviceAlias' + j;
														document.getElementById('serviceAlias' + j).name	=	'serviceAlias' + j;
														document.getElementById('serPackId' + i).id			=	'serPackId' + j;
														document.getElementById('serPackId' + j).name		=	'serPackId' + j;
														document.getElementById('servicePrice' + i).id		=	'servicePrice' + j;
														document.getElementById('servicePrice' + j).name	=	'servicePrice' + j;
														if(document.getElementById("matMtposMara"+i).value!="ZSUR"){
															document.getElementById('frequency' + i).id			=	'frequency' + j;
															document.getElementById('frequency' + j).name		=	'frequency' + j;
															document.getElementById('uom' + i).id				=	'uom' + j;
															document.getElementById('uom' + j).name				=	'uom' + j;
															document.getElementById('durationS' + i).id			=	'durationS' + j;
															document.getElementById('durationS' + j).name		=	'durationS' + j;
															document.getElementById('serReasons' + i).id		=	'serReasons' + j;
															document.getElementById('serReasons' + j).name		=	'serReasons' + j;
															document.getElementById('serComments' + i).id		=	'serComments' + j;
															document.getElementById('serComments' + j).name		=	'serComments' + j;
															document.getElementById('serPriority' + i).id		=	'serPriority' + j;
															document.getElementById('serPriority' + j).name		=	'serPriority' + j;
														}else{
															document.getElementById('calcFee' + i).id			=	'calcFee' + j;
															document.getElementById('calcFee' + j).name			=	'calcFee' ;
														}
														document.getElementById('matBillHeadsCode' + i).id		=	'matBillHeadsCode' + j;
														document.getElementById('matBillHeadsCode' + j).name	=	'matBillHeadsCode' + j;
														document.getElementById('matMtposMara' + i).id			=	'matMtposMara' + j;
														document.getElementById('matMtposMara' + j).name		=	'matMtposMara' + j;
														
														document.getElementById('ServcDel' + i).id			=	'ServcDel' + j;
														document.getElementById('ServcDel' + j).name		=	'ServcDel' + j;
														document.getElementById('serSno' + i).id			=	'serSno' + j;
														document.getElementById('serSno' + j).name			=	'serSno' + j;
														document.getElementById('serSno' + j).innerHTML 	=	j;
														document.getElementById('ServcDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
													}(i));
												}
											}
											placeOrder(result,parseInt(rowNo));
											document.getElementById('serviceTblLength').value	=	length;
										}
										
									}
									//Delete from Services Table
									function deleteRecordFromServicesTable(index) {
										document.getElementById('ServcDel' + index).onclick			=	"";
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Do you want to Cancel?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													No: function () {
														$(this).dialog("close");
														document.getElementById('ServcDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
													},
													Yes: function () {
														var length  	= 	document.getElementById('serviceTblLength').value;
														document.getElementById("serviceTbl").deleteRow(index);
														for(var i=index+1;i<=length;i++) {
															(function(i) {
																var j	=	i-1;
																document.getElementById('payerPlan'+i).id			=	'payerPlan' + j;
																document.getElementById('payerPlan'+j).name			=	'payerPlan' + j;
																document.getElementById('payerPlan'+j).onchange 	= 	function() { document.getElementById("service"+j).value	=""};
																document.getElementById('serviceGroup'+i).id		=	'serviceGroup' + j;
																document.getElementById('serviceGroup'+j).name		=	'serviceGroup' + j;
																document.getElementById('serviceGroup'+j).onchange 	= 	function() { getRos(this.value,'department',j)  };
																document.getElementById('department' + i).id		=	'department' + j;
																document.getElementById('department' + j).name		=	'department' + j;
																document.getElementById('department' + j).onchange 	= 	function() { getRos(this.value,'service',j)  };
																document.getElementById('service' + i).id			=	'service' + j;
																document.getElementById('service' + j).name			=	'service' + j;
																document.getElementById('service' + j).onchange 	= 	function() { getClinicalSerPriceMinPriceFromSerId(this.value,'servicePrice','servicePrice',j,document.patientHistory.patientID.value,document.patientHistory.episodeID.value,'minPrice')}; 
																document.getElementById('servicePrice' + i).id		=	'servicePrice' + j;
																document.getElementById('servicePrice' + j).name	=	'servicePrice' + j;
																document.getElementById('serviceCode' + i).id		=	'serviceCode' + j;
																document.getElementById('serviceCode' + j).name		=	'serviceCode' + j;
																document.getElementById('serviceAlias' + i).id		=	'serviceAlias' + j;
																document.getElementById('serviceAlias' + j).name	=	'serviceAlias' + j;
																document.getElementById('serPackId' + i).id			=	'serPackId' + j;
																document.getElementById('serPackId' + j).name		=	'serPackId' + j;
																if(document.getElementById("matMtposMara"+i).value!="ZSUR"){
																	document.getElementById('frequency' + i).id			=	'frequency' + j;
																	document.getElementById('frequency' + j).name		=	'frequency' + j;
																	document.getElementById('uom' + i).id				=	'uom' + j;
																	document.getElementById('uom' + j).name				=	'uom' + j;
																	document.getElementById('durationS' + i).id			=	'durationS' + j;
																	document.getElementById('durationS' + j).name		=	'durationS' + j;
																	document.getElementById('serReasons' + i).id		=	'serReasons' + j;
																	document.getElementById('serReasons' + j).name		=	'serReasons' + j;
																	document.getElementById('serComments' + i).id		=	'serComments' + j;
																	document.getElementById('serComments' + j).name		=	'serComments' + j;
																	document.getElementById('serPriority' + i).id		=	'serPriority' + j;
																	document.getElementById('serPriority' + j).name		=	'serPriority' + j;
																}else{
																	document.getElementById('calcFee' + i).id			=	'calcFee' + j;
																	document.getElementById('calcFee' + j).name			=	'calcFee' ;
																}
																document.getElementById('matBillHeadsCode' + i).id		=	'matBillHeadsCode' + j;
																document.getElementById('matBillHeadsCode' + j).name	=	'matBillHeadsCode' + j;
																document.getElementById('matMtposMara' + i).id			=	'matMtposMara' + j;
																document.getElementById('matMtposMara' + j).name		=	'matMtposMara' + j;
																
																document.getElementById('ServcDel' + i).id			=	'ServcDel' + j;
																document.getElementById('ServcDel' + j).name		=	'ServcDel' + j;
																document.getElementById('serSno' + i).id			=	'serSno' + j;
																document.getElementById('serSno' + j).name			=	'serSno' + j;
																document.getElementById('serSno' + j).innerHTML 	=	j;
																document.getElementById('ServcDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
															}(i));	
														}
														document.getElementById('serviceTblLength').value		=	length-1;
														if(document.getElementById('serviceTblLength').value == 0) {
															//document.getElementById("serviceTbl").deleteRow(0);
															document.getElementById("serviceTbl").style.display ="none";
														}
														$(this).remove();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													if(document.getElementById('serviceTblLength').value != 0){
														document.getElementById('ServcDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
													}
												}
											});
									}

									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#drugs" ).autocomplete({
											minLength: 3,
											source: "ajaxAction.do?dispatch=searchDrugs&episodeId="+document.getElementById("episodeType").value+"",
											select: function( event, ui ) {
												$( "#drugs" ).val( ui.item.name);
												$( "#drugsID" ).val( ui.item.id);
												checkDrugForOrder(ui.item);
												//addRowToDrugsTable(ui.item);
												return false;
											},
											change: function( event, ui ) {
												if(ui.item != null){
													 $( "#drugs" ).val( ui.item.name);$( "#drugsID" ).val( ui.item.id);
						                           checkDrugForOrder(ui.item);
												}else{
													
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
											.append( "<a>"+item.name +"-"+ item.generic +"-"+item.Qty +"</a>" )
											.appendTo( ul );											
										};
									});
									
									var global=0;
	function checkDrugForOrder(data1,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp) {
	var orderedItems	=	document.getElementById('previousOrders').value;
		var n 				= 	orderedItems.indexOf(data1.id);
		var preViousFalg	=	false;
		var currentFalg		=	false;
		if(parseInt(n)>=0){
			preViousFalg=true;
		}
		if (document.getElementById('drugstablelength').value>=1) {
			var a=document.getElementById('drugstablelength').value;
			var b;
			for(b=1;b<=a;b++) {
				if( document.getElementById('hdrugss'+b).value == data1.id ) {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Cinical Note', 
						message:  'Record Already there, Update that Record', 
						timeout:   2000 
					});
					document.getElementById('drugs').value="";
					document.getElementById('drugs').readOnly=false;
					document.getElementById('drugsID').value="";	
					return false;
				}
			}
		}
		var leng;
		var patId=document.getElementById('patientID').value;
		$.ajax({
				type: "GET",
				url: "ajaxAction.do?dispatch=getDrugAllergyIsThereForPatient&drugId="+data1.id+"&patientId="+patId+"&moleculeDesc="+data1.genericDesc,
				dataType:"json",
				success: function(data){
					if(data.Routes.length){
						$.each(data.Routes, function(i,data){
							if(data.routeId!='null' && data.routeId!='' && data.routeDesc!='null' && data.routeDesc!=''){
								if(preViousFalg){
										$('<div></div>').appendTo('body')
											.html('<div><h6><br> Drug has been ordered. Do you want to add it?</h6></div>')
											.dialog({
												modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
												width: 'auto', resizable: false,
												buttons: {
													Yes: function () {
														$(this).remove();
														addRowToDrugsTable(data1,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp);
													},
													No: function () {
														$(this).dialog("close");
														resetDrugValue();
													}
												},
												close: function (event, ui) {
													$(this).remove();
													resetDrugValue();
												}
											});
									}else{
										addRowToDrugsTable(data1,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp);
									}
							}else {
								var alertMess='';
								if(data.moleculeDesc!="null" &&data.moleculeDesc!=""){
									alertMess='<td style="color:red;"><b>Patient Is Having Allergy With Medicine:"'+data.moleculeDesc+'"</b></td>';
								}else if(data.matIdToDelete!="null" &&data.matIdToDelete!=""){
									alertMess='<td style="color:red;"><b>Patient Is Having Allergy With Medicine:"'+data.matIdDescDelete+'"</b></td>';
								}else{
									alertMess='<td style="color:red;"><b>Patient Is Having Allergy With Medicine</b></td>';
								}
								jQuery.blockUI( { 
									theme:     true, 
									title:    '<b>Allergies Note</b>', 
									message:  alertMess,
									timeout:   2000 
								}); 
								document.getElementById('drugs').value="";
								document.getElementById('drugs').readOnly=false;
								document.getElementById('drugsID').value="";
								if(data.matIdToDelete!=""){
									var lengthVal=parseInt(document.getElementById('drugstablelength').value);
									for(var ci=1;ci<=lengthVal;ci++){
										if(document.getElementById('hdrugss'+ci)!=null && document.getElementById('hdrugss'+ci)!=""){
											if(document.getElementById('hdrugss'+ci).value==data.matIdToDelete){
												deleteRecordFromDrugsTableWithOutYesNo(ci);
											}
										}	
									}
								}else if(data.moleculeDesc!=""){
									var lengthVal=parseInt(document.getElementById('drugstablelength').value);
									for(var ci=1;ci<=lengthVal;ci++){
										deleteRecordFromDrugsTableWithOutYesNo(ci);
									}
								}else{
									deleteRecordFromDrugsTableWithOutYesNo(global);	
								}								
								return false;
							}
						});
					}else{
						if(preViousFalg){
							$('<div></div>').appendTo('body')
								.html('<div><h6><br> Drug has been ordered. Do you want to add it?</h6></div>')
								.dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: 'auto', resizable: false,
							buttons: {
								Yes: function () {
									$(this).remove();
									addRowToDrugsTable(data1,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp);
								},
								No: function () {
									$(this).dialog("close");
									resetDrugValue();
								}
							},
							close: function (event, ui) {
								$(this).remove();
								resetDrugValue();
							}
						});
					}else{
						addRowToDrugsTable(data1,monthlyMedicine,monthlyMedDosagePerid,monthlyMedDosageQty,monthlyMedDosages,monthlyMedDuration,monthlyMedDurationUom,monthlyMedMedInsts,monthlyMedMedRoute,anewdata,anewdataIp);
					}
				}
			}
		});
	}
									function resetDrugValue(){
										document.getElementById('drugsID').value="";
										document.getElementById('drugs').value="";
										document.getElementById('drugs').readOnly=false;
									}
									function removeTimeValidation(it){
										if(document.getElementById('buildMar'+it).checked){
											$('#startTime'+it).addClass("validate[required]");
											document.getElementById('startTime'+it).disabled=false;
										}else{
											$('#startTime'+it).removeClass("validate[required]");
											$("#orderForm").validationEngine("hide");
											document.getElementById('startTime'+it).value="";
											document.getElementById('startTime'+it).disabled=true;
										}
									}
									function dynamicTimeForDrug(num){
										$('#startTime'+num).timepicker(); }
									//Delete from Drugs Table
									function changeAutoCompleteSource(val) {
										if(val) {
											$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchFavDrugs" );
											document.getElementById("favImage").value	=	"1";
										} else {
											$("#drugs").autocomplete( "option", "source", "ajaxAction.do?dispatch=searchDrugs" );
											document.getElementById("favImage").value	=	"0";
										}
									}
									function checkDosage(val,i) {
										var dUom	=	'durationUom'+i;
										var uom 	= 	'duration'+i;
										var dsgQty = 'dsgQty'+i;
										var duration = 'duration'+i;
										if(val == "SOS"|| val == "STAT") {
											$("select[name='"+dUom+"'] option[value='Day(s)']").attr("selected", true);
											$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", true);
											if(val == "STAT") {
												$("select[name='"+uom+"'] option[value='1']").attr("selected", true);
												$("select[name='"+uom+"'] option[value!='1']").attr("disabled", true);
												 $("select[name='"+dsgQty+"'] option[value='1']").attr("selected", true);
												 getTotalQuantityDynamically(i); /*$("select[name='"+dsgQty+"'] option[value!='1']").attr("disabled", false); */
											} else {
												 $("select[name='"+uom+"'] option[value!='1']").attr("disabled", false);/*$("select[name='"+uom+"'] option[value='0']").attr("selected", true); */
											}
										} else if(val == "HS") {/* $("select[name='"+uom+"'] option[value='1']").attr("selected", true);*/
											$("select[name='"+uom+"'] option[value!='1']").attr("disabled", false); 
											$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
											$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", false);
											/* $("select[name='"+dsgQty+"'] option[value='1']").attr("selected", true);$("select[name='"+dsgQty+"'] option[value!='1']").attr("disabled", false); */
										} else if(val == "ADVBYDOC"){
											/* $("select[name='"+dsgQty+"'] option[value='1']").attr("selected", true);$("select[name='"+dsgQty+"'] option[value!='1']").attr("disabled", false); */
											/* $("select[name='"+duration+"'] option[value='1']").attr("selected", true);*/
											$("select[name='"+duration+"'] option[value!='1']").attr("disabled", false);
											$("select[name='"+dUom+"'] option[value='']").attr("selected", true);
											$("select[name='"+dUom+"'] option[value!='Day(s)']").attr("disabled", true);
											//document.getElementById("startTime"+i).disabled = true;
											$('#predescription'+i).addClass("validate[required]");
										} else if(val== "OD" || val== "BD" || val== "TD" || val== "QD"){
											$("select[name='"+duration+"'] option[value!='1']").attr("disabled", false);
										}else{
											/* $("select[name='"+duration+"'] option[value='1']").attr("selected", true);*/ //$("select[name='"+duration+"'] option[value!='1']").attr("disabled", false);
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
									$('#orderSave').live('click', function (event) { var recommendYesChecked = document.getElementById("recommendYes").checked; var recommendNoChecked = document.getElementById("recommendNo").checked;
										if(document.getElementById("adviceAdmissionCheck").checked && document.getElementById("adviceAdmission").value ==''){ // added by Anil kumar for checking the admission condition .
											jQuery.blockUI( { theme:     true, title:    'Order Save', message:  'please enter the Advice Admission' , timeout:   2000 });
											return false;  
										}else if(document.getElementById("numDays").value =='' && document.getElementById("recommendYes").checked){jQuery.blockUI( { theme:     true, title:    'Plan of care save', message: '<div style="white-space: nowrap; overflow: hidden; text-overflow: ellipsis;">Please enter the No. of days in Medical Leave Recommendations</div>',timeout: 3000});
											return false;}//else if(!recommendYesChecked && !recommendNoChecked){ jQuery.blockUI( { theme:     true, title:    'Plan of care save', message: '<div style="white-space: nowrap; overflow: hidden; text-overflow: ellipsis;">Please select an option for Medical Leave Recommendation.</div>',timeout: 5000});
											//return false; }
										else{
									    document.getElementById('fromHour').classList.remove('validate[required]');// Modified by Anil Kumar to remove the mandatory field (fromHour )while saving the plan of care. 	
										var flag=$("#orderForm").validationEngine('validate');
										if(flag){if(document.getElementById("hisIllnessTblLen").value>0){
											document.getElementById("orderSave").disabled	=	true; 				document.getElementById("cheCompSaveBtn").click();
											var patId=document.getElementById('patientID').value;
											var epdId=document.getElementById('episodeID').value;
											var tatId=document.getElementById('tatId').value;
											var epdType=document.getElementById('episodeType').value;	
											var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveOrdersData&patientId="+patId+"&episodeId="+epdId+"&epdType="+epdType+"&tatId="+tatId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
													.done(function(responseText) { let string = responseText; if(!string){ alert("The response text is null or empty.");} else {
														let match = string.match(/^(\d+)(.*)$/); let numberPart;let textPart;// alert("---"+textPart);
															if (match) {  numberPart = match[1]; textPart = match[2];console.log("Number part:", numberPart);console.log("Text part:", textPart);}if(textPart==undefined){textPart="Saved Successfully";}
																	jQuery.blockUI( { theme:     true, title:    ' Save', message:  textPart, timeout:   2000 
																	});}getmedicalleaves();
																	$('#serviceTbl').empty();
																	$('#tblDrugs').empty()
																	$("#serviceTblLength").val("");
																	$("#drugstablelength").val("");
																	$('#orderForm')[0].reset();
																	getScheduleDetailsOfPatient('<%=patId%>');
																	document.getElementById("orderSave").disabled	=	false;
																	resetDoctor();
																}) 
                                           } else{alert("Select at least one chief complaint.");}	}
								}});//
									function resetDoctor(){
										document.getElementById('orderById').value=document.getElementById('consDoctorId').value;
										document.getElementById('orderByName').value=document.getElementById('consDoctorName').value;
										document.getElementById("orderByName").readOnly			=	true;
									}
									$('#tab6').live('click', function (event) { // alert("plane of care");
										var epdType=document.getElementById('episodeType').value;
										if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){
											//document.getElementById('ipdHead').style.display='table-row'; //document.getElementById('ipdDiet').style.display='table-row';
											document.getElementById('appointment').style='display:none';
											document.getElementById('appiontmentTblRow').style='display:none';
											document.getElementById('appointmentBookRow').style='display:none';
										}
									});
									function displayOrderTabe(){
										$('#patServicesDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patOpdDrugsDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patIpdDrugsDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patDietDetails').parents('div.dataTables_wrapper').first().hide();
										$('#patPhysicianAdviceTbl').parents('div.dataTables_wrapper').first().hide();
										document.getElementById('patServicesDetails').style.display='none';
										document.getElementById('patOpdDrugsDetails').style.display='none';
										document.getElementById('patIpdDrugsDetails').style.display='none';
										document.getElementById('patDietDetails').style.display='none';
										document.getElementById('patPhysicianAdviceTbl').style.display='none';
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
										});	
									});
									var patServicesTable;
									function patServicesSearch(){// added by anil for fetching the service.
										var patId=document.getElementById('patientID').value;
										var epdId=document.getElementById('episodeID').value;  //alert("====episodeID==="+epdId);
										var patServicesTable1 = $("#patServicesDetails").dataTable();
										patServicesTable1.fnDestroy();
										patServicesTable	=	$("#patServicesDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatServicesfromOPtoIPtransfer&patientId="+patId+"&episodeId="+epdId,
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
												},{      
														"aTargets": [14],
														"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
														if(oData[15]==1){
														}else{
														  var b = $('<button style="margin:0;height:25px;font-size:8pt;" class="diaplyBtn">Cancel</button>');
																b.button();
																b.on('click',function(){
																$('#opdDrugDynamicDiv').remove();
																$('<div id="opdDrugDynamicDiv"></div>').appendTo('body')
																	.html('<div><h6>Do you want to Cancel?</h6></div>')
																	.dialog({
																		modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
																		width: 'auto', resizable: false,
																		buttons: {
																			Close: function () {
																				$(this).dialog("close");
																			},
																			Cancel: function () { 
																				var jqxhr = $.post("clinicalSearchAction.do?dispatch=deleteService", {type: "data", orderId:oData[2],service:oData[10],success: function (data) {	}	})
																				.done(function(responseText) { 
																					jQuery.blockUI( { 
																						theme:     true, 
																						title:    'OP Prescription Note', 
																						message:  responseText, 
																						timeout:   2000 
																					});
																					patServicesTable.fnDraw();
																				})
																				$(this).dialog("close");
																			}
																		},
																		close: function (event, ui) {
																			//$(this).remove();
																		}
																});
																return false;
															});
																$(nTd).empty();
																$(nTd).prepend(b);
															//}
														}
														},
														"bSortable": false
													}
												],
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patServicesTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patServicesTable.fnSetColumnVis( 8, false,false ); //patServicesTable.fnSetColumnVis( 7, false,false );
										patServicesTable.fnSetColumnVis( 9, false,false );
										patServicesTable.fnSetColumnVis( 10, false,false );
										patServicesTable.fnSetColumnVis( 0, false,false );
									}
									var patIpdDrugsTable;
									function patIPDDrugsSearch(){
										var patId=document.getElementById('patientID').value;
										var patIpdDrugsTable1 = $("#patIpdDrugsDetails").dataTable();
										patIpdDrugsTable1.fnDestroy();
										patIpdDrugsTable	=	$("#patIpdDrugsDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatIpdDrugs&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patIpdDrugsTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patIpdDrugsTable.fnSetColumnVis( 6, false,false );
										patIpdDrugsTable.fnSetColumnVis( 7, false,false );
										patIpdDrugsTable.fnSetColumnVis( 0, false,false );
									}
									var patOpdDrugsTable;
									function patOPDDrugsSearch(){
										var patId=document.getElementById('patientID').value;
										var epsId=document.getElementById('episodeID').value.trim().replace(/[()]/g, '');;
										var patOpdDrugsTable1 = $("#patOpdDrugsDetails").dataTable();
										patOpdDrugsTable1.fnDestroy();
										patOpdDrugsTable	=	$("#patOpdDrugsDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatOpdDrugs&patientId="+patId,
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
												"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol) {
													var b = $('<input style="margin:0" disabled name="enter'+oData[8]+oData[3]+'" id="enter'+oData[8]+oData[3]+'"  type="checkbox">');
																b.on('click',function(){
																addElementsFromSearchGrid(oData[8],'','','','','','','','',oData[1],'');
																document.getElementById('enter'+oData[8]+oData[3]).checked=false;
																	});
																$(nTd).empty();
																$(nTd).prepend(b);
												},
												sClass: 'tableCell'
												},{
														"aTargets": [12],
														"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
														  if(oData[13]==1){
															}else{
																var dataVal = oData[1];
																var b = $('<button style="margin:0;height:25px;font-size:8pt;">Cancel</button>');
																if (epsId !== dataVal) {
																	b.prop('disabled', true);
																}
																b.button();
																b.on('click',function(){
															    var patId=document.getElementById('patientID').value; //alert("---------"+patId);
																$('#opdDrugDynamicDiv').remove();
																$('<div id="opdDrugDynamicDiv"></div>').appendTo('body')
																	.html('<div><h6>Do you want to Cancel?</h6></div>')
																	.dialog({
																		modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
																		width: 'auto', resizable: false,
																		buttons: {
																			Close: function () {
																				$(this).dialog("close");
																			},
																			Cancel: function () { //alert(oData[1]);
																				var jqxhr = $.post("clinicalSearchAction.do?dispatch=deleteDrug", {type: "data", orderId:oData[2],drugId:oData[8],episodeId:oData[1],patId:patId,success: function (data) {	}	})
																				.done(function(responseText) { 
																					jQuery.blockUI( { 
																						theme:     true, 
																						title:    'OP Prescription Note', 
																						message:  responseText, 
																						timeout:   2000 
																					});
																					patOpdDrugsTable.fnDraw();
																				})
																				$(this).dialog("close");
																			}
																		},
																		close: function (event, ui) {
																		}
																});
																return false;
															});
																$(nTd).empty();
																$(nTd).prepend(b);
															}
														},
														"bSortable": false
													},
												],
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patOpdDrugsTable.fnGetNodes()).attr('checked',this.checked);});}
										});
										patOpdDrugsTable.fnSetColumnVis( 4, false,false );
										patOpdDrugsTable.fnSetColumnVis( 5, false,false );
										patOpdDrugsTable.fnSetColumnVis( 9, false,false );
									}
									var patPhysicianAdviceTable;
									function patPhysicianAdvice(){
										var patId=document.getElementById('patientID').value;
										var patPhysicianAdviceTable1 = $("#patPhysicianAdviceTbl").dataTable();
										patPhysicianAdviceTable1.fnDestroy();
										patPhysicianAdviceTable	=	$("#patPhysicianAdviceTbl").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatPhysicianAdv&patientId="+patId,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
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
										var patId=document.getElementById('patientID').value;
										var patDietTable1 = $("#patDietDetails").dataTable();
										patDietTable1.fnDestroy();
										patDietTable	=	$("#patDietDetails").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "clinicalSearchAction.do?dispatch=searchPatDiet&patientId="+patId,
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
											"fnInitComplete"  : function () {$('#check_all').click( function() {$('input', patDietTable.fnGetNodes()).attr('checked',this.checked);});}
										});
									}
									function openGridForServices(id){
										var url='orderGridSFS.jsp?serviceCat='+id+'&patientID='+$('#patientID').val()+'&episodeID='+$('#episodeID').val();
										var targetWin = window.open(url,'_blank','overflow:auto;scrollbars=yes;dialogWidth:500; dialogHeight:500;');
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
									function displayDrugsField(){
										if(document.getElementById("drugsRow").style.display=="none"){
											document.getElementById("drugsRow").style.display="table-row";
										}else{
											document.getElementById("drugsRow").style.display="none";
										}
									}
									function displayDietField(){
										if(document.getElementById("ipdDiet").style.display=="none"){
											document.getElementById("ipdDiet").style.display="table-row";
										}else{
											document.getElementById("ipdDiet").style.display="none";
											document.getElementById("dietType1").value="";
											document.getElementById("dietType2").value="";
											document.getElementById("dietType3").value="";
										}
									}
								<!-- Appointment script start -->	
									$(function(){
										$('#appointmentDate').datepicker({
											minDate: new Date,
											dateFormat: 'dd/mm/yy',
											onSelect: function(dateText, inst) {
												getTimeSlots($(this).val());
											}
										});
									});
									function getTimeSlots(time){
										document.getElementById("fromHour").style.display =	"table-row";
										var frmhour = document.getElementById("fromHour");
										frmhour.innerHTML='<option value="">Select</option>';
										var	rosDate	=	document.getElementById("appointmentDate").value;
										var consDoctorId = document.getElementById("consDoctorId").value;
										if(rosDate!="null" || rosDate!="") {
											$.ajax({
														type: "POST",
														url: "clinicalRecordAjaxAction.do?dispatch=getRosteredDoctorTimeSlots&fromDate="+rosDate+"&toDate="+rosDate+"&empId="+consDoctorId,
														dataType:"json", 
														success: function(data){ 
															if(data.Messages.length){  
																$.each(data.Messages, function(i,data){
																  var  fromTime = document.getElementById('fromHour');
																  var csv = data.scheDetailID;
																  var schedData=csv.split(',');
																  schedData.forEach(function(value){
																	  const option = document.createElement('option');
																	  option.text = value.trim();
																	  option.value = value.trim();
																	  fromTime.add(option);
																  });
																});
															}else{
																jQuery.blockUI( { 
																	theme:     true, 
																	title:    'Book Scheduling', 
																	message:  'Roster is Not Created For This Employee', 
																	timeout:   1000 
																});		
															}
														}
													});
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Cinical Note', 
												message:  'Plz Select Date', 
												timeout:   2000 
											});
											return false;
										}
									}
									function MM_openBrWindowBook(theURL,winName,features) { 				
										window.open(theURL,winName,features);				 	
									}
									function getBooKAppointment(doctorIdRTr,patId) { 
										var	rosDate	=	document.getElementById("appointmentDate").value;
										var rosTime =  document.getElementById("fromHour").value;
										var slotTime = rosTime.split("-");
										var slotFrmTime	=	slotTime[0];
										var slotToTime	=	slotTime[1];
										var clinicalNeuroNote ="clinicalNeuroNote";
										if(doctorIdRTr !="" && rosDate!="" && rosTime!=""){
											  $.ajax({
												type: "POST",
												url: "clinicalRecordAjaxAction.do?dispatch=getRoasterDetailsOfDoctor&doctorIdRTr="+doctorIdRTr+"&rosDate="+rosDate+"&slotFromTime="+slotFrmTime+"&slotToTime="+slotToTime,
												dataType:"json",
												success: function(data){
													if(data.Messages.length){
														$.each(data.Messages, function(i,data){
															MM_openBrWindowBook('showcalend.do?dispatch=displayDate&rosName='+data.rosDetailID+'&patId='+patId+'&slotDate='+rosDate+'&slotFrmTime1='+slotFrmTime+'&slotToTime1='+slotToTime+'&clinicalNeuroNote='+clinicalNeuroNote,'124','width=1100,height=600,scrollbars=1,toolbar=no,location=no');
														});
													}else{
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Episode', 
															message:  'Roaster Not Created', 
															timeout:   2000 
														});		
													}
												}
											});
										}else{
											jQuery.blockUI( { 
												theme:     true, 
												title:    'Cinical Note', 
												message:  'Plz Select Date/Time Slot', 
												timeout:   2000 
											});
											return false;
										}
									}
									$('#tab6').live('click', function (event) {//alert("test");
										getScheduleDetailsOfPatient('<%=patId%>');
										getPreviousDayOrders();// alert("testing ");
                                        getmedicalleaves();
									});// added for medical Leave / by Anilkumar 
									 function getmedicalleaves(){ 
                                     var patId=document.getElementById('patientID').value;
                                      var epdId=document.getElementById('episodeID').value;
                                        var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=getLatestNumberOfDaysFromAjaxCall&patientId="+patId+"&episodeId="+epdId, {type: "data",success: function (data) {	}	})
																.done(function(responseText) { // alert("====="+ responseText);
                                                                        if(responseText>0){
																		document.getElementById('numDays').value=responseText;
                                                                       document.getElementById('recommendYes').checked=true;
																		showDaysInput();
                                                                        }else if(responseText==-2){
                                                                             hideDaysInput();
                                                                        document.getElementById('recommendNo').checked=true;
                                                                       }
																}) 
                                     }
									function getPreviousDayOrders(){
										var patId=document.getElementById('patientID').value;
										var epdId=document.getElementById('episodeID').value;
										var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=searchPreiousDayOrder&patientId="+patId+"&episodeId="+epdId,$( "#orderForm" ).serialize(), {type: "data",success: function (data) {	}	})
																.done(function(responseText) { 
																	document.getElementById('previousOrders').value=responseText;
																}) 
									}
									function disablebutton(patVal){
										var button = document.getElementById("butn");
										button.disabled=true;
										getScheduleDetailsOfPatient(patVal);
										setTimeout(()=>{
												button.disabled=false;
											},2000);
									}
									function getScheduleDetailsOfPatient(patVal){
										var button = document.getElementById("butn");
										button.disabled=true;
										if(document.getElementById("appointmentTableLength").value!="" && document.getElementById("appointmentTableLength").value>0){
											$("#appointmentTable tr").remove();
											document.getElementById("appointmentTableLength").value=0;
										}
										$.ajax({
											type: "POST",
											url: "clinicalRecordAjaxAction.do?dispatch=getAppointmentDetails&patVal="+patVal,
											dataType:"json",
											success: function(data){
												if(data.Messages.length){
													$.each(data.Messages, function(i,small){
														$.each(small, function(property, cheif) {
															if(property=="scheArray"){
																if(cheif.length){
																	$.each(cheif, function(s,scheData){
																		addRowAppointmentDetails(scheData);
																	});	
																}
															}
														});	
													});
												}else{
													jQuery.blockUI( { 
														theme:     true, 
														title:    ' Clinical Notes ', 
														message:  'No Next Appointments', 
														timeout:   2000 
													});
												}
											}
										});
										setTimeout(()=>{
												button.disabled=false;
											},2000);
									}
									function enable(){
										if(document.getElementById("adviceAdmissionCheck").checked) {
											document.getElementById("adviceAdmissionTD").style.display="table-cell";
										}else{
											document.getElementById("adviceAdmissionTD").style.display="none";
										}
									}
								<!-- Appointment script END -->		
                         function showDaysInput() { 
							document.getElementById('days').style.display = 'inline'; // document.getElementById('numDays').style.display = 'inline';
							
							}
					    function hideDaysInput() {
							document.getElementById('days').style.display = 'none'; // document.getElementById('numDays').style.display = 'none';
							}		
								</script>
          <form id="orderForm" name="orderForm" method="POST">
            <div id="container">
              <div id="demo_jui">
                <table id="patServicesDetails" class="display" width="100%">
                  <thead>
                    <tr><th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                      <th>Encounter Id</th><th>Order Id</th><th>Service Group</th><th>Service Name</th><th>Department</th><th>Reason</th><th>Comments</th><th>Status</th><th>Service Group Id</th><th>Service Id</th><th >Department Id</th><th>Recorded By</th><th>Recorded Date</th><th>Cancel</th> 
                    </tr></thead>
                  <tbody></tbody></table>
                <table id="patOpdDrugsDetails" class="display" width="100%">
                  <thead>
                    <tr><th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked" disabled /></th>
                      <th>Encounter Id</th> <!--<th>Prescribed/Dispensed Drug</th> --> <th>Order Id</th><th>Prescribed/Dispensed Drug</th><th>Generic</th>
                      <!--<th>Comments</th>--><th>Generic</th><th>Generic</th><th>Comments</th><th>Drug Id<th><th>Generated By</th>
					  <th>Generated Date</th><th>Cancel</th> 
                    </tr></thead><tbody>
                  </tbody>
                </table>
                <table id="patIpdDrugsDetails" class="display" width="100%">
                  <thead>
                    <tr><th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
                    <th>Encounter Id</th><th>Order Id</th><th>Prescribed/Dispensed Drug</th><th>Laboratory</th><th>Generic</th><th>Comments</th><th>Drug Id</th><th>Drug Id</th><th>Recorded By</th><th>Recorded Date</th><th>Start Time</th><th>Cancel</th>
                    </tr></thead>
                  <tbody>
                  </tbody>
                </table>
				<table id="patPhysicianAdviceTbl" class="display" width="100%">
					<thead>
						<tr><th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
							<th>Patient Id</th><th>Encounter Id</th><th>Physician Advice</th><th>Recorded By</th><th>Recorded Date</th>
						</tr></thead>
					<tbody> </tbody>
				</table>
				<table id="patDietDetails" class="display" width="100%">
					<thead>
						<tr><th width="10%"><input type="checkbox" name="check_all" id="check_all" class="mainchecked"/></th>
							<th>Encounter Id</th><th>Meal Type</th><th>Diet Type</th><th>Recorded By</th><th>Recorded Date</th>
						</tr></thead>
					<tbody> </tbody></table>
              </div>
            </div>
            <table width="100%" border="0">
              <tr> <td width="10px"><a id="simple-menu" href="#sidr" ><img id ="toggleMenu" src="images/fastforward.png" onClick="changeIcon()"/></a>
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
								<!--<li><a id="Cardio" class="radClass" onclick ="openGridForServices(this.id)" href="#">Cardio Respiratory Test</a></li>-->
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
							</ul>
						</li>
					</ul>
                  </div></td>
                <td><table width="100%" border="0">
                    <tr><td><fieldset class="step">
                        <legend>Order Search</legend>
                        </fieldset></td>
                    </tr>
                    <tr><td><table width="100%">
                          <tr><td width="19%" align="right">Search Criteria</td>
                            <td width="67%" align="left"><select name="searchOrder" id="searchOrder" class="input_field_color" >
                                <option value>Select</option>
                                <option value="serviceOrder">Services</option>
                                <option value="drugOrder">Medication</option>
								<option style="display:none" value="dietOrder">Diet</option>
								<option value="physicianAdvice">Physician Advice</option>
                              </select>
                            </td>
                          </tr>
                        </table></td>
                    </tr>
                    <tr> <td ><fieldset class="step">
                        <legend>Orders</legend>
                        </fieldset></td></tr>
                    <tr>
                      <td width="100%"><table width="100%">
                          <tr> <td width="22%" align="right">Ordering Practitioner</td>
                            <td align="left" width="80%" ><input type="text" size="25" class="input_field_medium" name="orderByName" id="orderByName">
                              <input type="hidden" name="orderById"  id="orderById">
                              <input type="button" id="orderByResetBtn" name="orderByResetBtn" value="Clear"/>
                            </td> </tr>
                        </table></td>
                    </tr>
                    <tr><td ><fieldset class="step">
                        <legend>Service Order</legend>
                        </fieldset></td>
                    </tr>
                    <tr><td width="100%"><table width="100%">
                          <tr><td width="22%" align="right">Services</td>
                            <td align="left" width="80%" ><input type="text" size="25" class="input_field_medium" name="serviceName" id="serviceName">
                              <input type="hidden" name="serviceId"  id="serviceId">
                              <input type="button" id="serviceResetBtn" name="serviceResetBtn" value="Clear" onClick="resetServiceValue()"/>
                           <%	if(medDisDate!=null && !medDisDate.equals("")){%>
									<!--<input type="button" value="Add" onClick="getServicePriceandUOM();" disabled="true" />-->
							<%	}else{%>
									<!--<input type="button" value="Add" onClick="getServicePriceandUOM();"/>-->
							<%	}%>
							  
                            </td>
                          </tr>
                        </table></td>
                    </tr>
                    <tr>
                      <td><table width="100%" border="0" id="serviceTbl" name="serviceTbl" style="display:none;">
                          <tr class="hder">
                            <td>S.No</td><td>Service Group</td><td>Department</td><td>Service</td><td style="display:display">Quantity</td><td style="display:none">UOM</td><td style="display:none">Duration</td><td>Reason For Procedure</td>
                            <td>Remarks</td><td>Priority</td><td>Calc</td><td>Cancel</td>
                          </tr></table>
                        <input type="hidden" name="serviceTblLength" id="serviceTblLength" value="0"/>
                      </td>
                    </tr>
                    <tr><td ><fieldset class="step">
                        <legend>Medication Order</legend>
                        </fieldset></td>
                    </tr>
                    <tr><td width="100%"><table width="100%">
                          <tr id="drugsRow" >
                            <td width="22%" align="right">Medication</td>
                            <td width="80%" align="left" >
						<%	if(medDisDate!=null && !medDisDate.equals("")){%>
								<input type="text" name="drugs" id="drugs" size="25" disabled="true" class="input_field_medium"/>
						<%	}else{%>
								<input type="text" name="drugs" id="drugs" size="25" class="input_field_medium"/>
						<%	}%>
								<input type="hidden" id="drugsID" name="drugsID"/>
								<input type="hidden" id="favUser" name="favUser" value="">
								<input type="hidden" id="favImage" name="favImage" value="">
								<input type="hidden" id="strength" name="strength"/>
								<input type="button" id="resetDrugs" name="resetDrugs" value="Clear" onClick="resetDrugValue()"/>
								<input type="hidden" id="favCheck" name="favCheck" onClick="changeAutoCompleteSource(this.checked)"/>
                              <!-- From Favourites -->
							  <input type="checkbox" id="monthlyMedAdd" name="monthlyMedAdd" onClick="addMonthlyMedicine(this.checked);"/>
                               Repeat Medicine	<p style="color:red;">Note: Please Select Dosage Details Before Adding Repeat Medicine.</td>
                          </tr>
                        </table></td>
                    </tr>
                    <tr><td>
						<div style="overflow-x:auto;" class="drug">
							<table class="odd" id="tblDrugs" border="0" width="100%">
							</table>
						</div>
						<input type="hidden" name="drugstablelength" id="drugstablelength" />
                      </td>
                    </tr>
                    <tr><td><fieldset class="step"><legend>Physician's Advice</legend></fieldset></td>
					</tr>
					<tr><td width="100%">
							<table width="100%" class="plan_care">
                    <tr>
                      <td align="right">Medical Leave Recommendations</td> <!-- <span style="color: red;">*</span>-->
                      <td align="left">
                      <input type="radio" id="recommendYes" name="medicalLeaveRecommendation" value="yes" onclick="showDaysInput()" required>
                      <label for="recommendYes">Yes</label>
                      <input type="radio" id="recommendNo" name="medicalLeaveRecommendation" value="no" onclick="hideDaysInput()">
                       <label for="recommendNo">No</label>
					   <span id="days" style="display: none;">
						<label id="daysLabel" for="numDays" style="margin-left: 10px;">Number of Days:<span style="color: red;">*</span></label>
						<input type="text" id="numDays" name="numDays" maxlength="5" size="5" oninput="this.value = this.value.replace(/[^0-9]/g, '');">
					   </span>
                        </td></tr>
								<tr><td align="right">Recommendations</td>
									<td align="left"><textarea id="physianAdvice" name="physianAdvice" rows="3" cols="100" onkeypress="return checkQuote();" ></textarea></td>
								</tr>
								<tr id="adviceAdmissionRow" style="display:none" >
									<td align="right"><input type="checkbox" name="adviceAdmissionCheck" id="adviceAdmissionCheck" onclick="enable();"/>Advice Admission</td>
									<td align="left" id="adviceAdmissionTD"    style="display:none"><textarea id="adviceAdmission" name="adviceAdmission" rows="3" cols="100"  onkeypress="return checkQuote();"   ></textarea></td>								
								</tr>
								<tr id="pendingInvestigaionRow">
									<td align="right">Pending Investigations</td>
									<td align="left"><textarea id="pendingInvestigations" name="pendingInvestigations" rows="3" cols="100"></textarea></td>								
								</tr>
							</table></td></tr>
                    <tr id="ipdHead" style="display:none;">
                      <td ><fieldset class="step">
                        <legend>Diet Order</legend>
                        </fieldset></td>
                    </tr>
                    <tr id="ipdDiet" style="display:none;">
                      <td><table width="100%" border="0" cellspacing="6">
                          <tr class="hder">
                            <td align="right" width="22%">Meal Type</td>
                            <td align="left">Diet type</td>
                          </tr>
                          <tr><td align="right">Break Fast
                              <input type="hidden" id="mealType1" name="mealType1" value="Breakfast"/></td>
					  <%		if(medDisDate!=null && !medDisDate.equals("")){%>
									<td align="left"><select name="dietType1" id="dietType1" class="input_field_mdropdown">
										<option  value="">Select</option>
										</select>
									</td>
					<%			}else{%>
									<td align="left"><select name="dietType1" id="dietType1" class="input_field_mdropdown">
										<option  value="">Select</option>
									<% 	try{
											Hashtable ht=  util.getDietTypeByFlag("1");
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int bloodGroupId=0;
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();%>
												<option value="<%=id%>" > <%=desc%></option>
										<% 	} 
										}catch(Exception ex){ex.printStackTrace();} %>
									  </select>
									</td>
					<%			}%>
                          </tr>
                          <tr >
                            <td align="right">Lunch
                              <input type="hidden" id="mealType2" name="mealType2" value="Lunch"/></td>
					   <%		if(medDisDate!=null && !medDisDate.equals("")){%>
									<td align="left"><select name="dietType2" id="dietType2" class="input_field_mdropdown">
										<option  value="">Select</option>
										</select>
									</td>
						<%		}else{%>
									<td align="left"><select name="dietType2" id="dietType2" class="input_field_mdropdown">
										<option  value="">Select</option>
										<% try{
											Hashtable ht=  util.getDietTypeByFlag("0");
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int bloodGroupId=0;
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();%>
												<option value="<%=id%>" > <%=desc%></option>
										<%  }
										}catch(Exception ex){ex.printStackTrace();} %>
									  </select>
									</td>
					<%			}%>
                          </tr>
                          <tr>
                            <td align="right">Dinner
                              <input type="hidden" id="mealType3" name="mealType3" value="Dinner"/></td>
					   <%		if(medDisDate!=null && !medDisDate.equals("")){%>
									<td align="left"><select name="dietType3" id="dietType3" class="input_field_mdropdown">
										<option  value="">Select</option>
										</select>
									</td>
						<%		}else{%>
									<td align="left"><select name="dietType3" id="dietType3" class="input_field_mdropdown">
										<option  value="">Select</option>
										<% try{
											Hashtable ht=  util.getDietTypeByFlag("0");
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int bloodGroupId=0;
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();%>
												<option value="<%=id%>" > <%=desc%></option>
										<%	}
										}catch(Exception ex){ex.printStackTrace();} %>
									  </select>
									</td>
						<%		}%>
                          </tr>
                        </table>
                        <input type="hidden" name="dietTblLength" id="dietTblLength" value="3"/>
                      </td>
                    </tr>
					<tr ><td  id="appointment" ><fieldset class="step"><legend>Follow up date</legend></fieldset></td>
					</tr>
					<tr id="appiontmentTblRow">
						<td><table id="appointmentTable" border="0" width="100%"></table>
							<input type="hidden" name="appointmentTableLength" id="appointmentTableLength" /></td></tr>
					<tr><td>
			<table width="100%" border="0" class="plan_care">
				<tr id="appointmentBookRow">
						   <td align="left">Appointment Date</td>
							 <td align="left" width="90%">
						   <input type="text" name="appointmentDate" id="appointmentDate" class="input_field_medium validate[optional,custom[custdate]] text-input datepicker" readonly />
							 <input type="button" name="clearDate" id="clearDate" value="Clear" onclick="clearAppointmentDate()" />
							&nbsp;&nbsp;&nbsp;
							<select style="width:15%;display:none" id="fromHour" name="fromHour" class="input_field_color validate[required]" ">
							<option value="">Select</option>
						</select>

						<input type="button" name="appointmentButn" id="appointmentButn" value="Book Appointment" onclick="getBooKAppointment('<%=consDocId%>','<%=patId%>');"/>
						<input type="button" name="butn" id="butn" value="Get Appointment Info" onclick="getScheduleDetailsOfPatient('<%=patId%>');" />
					</td>
				</tr>
				<tr id="followupadviceRow">
						<td align="left" >Follow up advise</td>
						<td align="left"><textarea id="followupAdvice" name="followupAdvice" rows="3" cols="100"></textarea></td>
					</tr>
		</table>
						</td>
					</tr>
					<tr>
						<input type="hidden" name="previousOrders" id="previousOrders">
						<td align="right" style="position: absolute;right: 12px;" class="orderSave"><input type="button" name="orderSave" id="orderSave" value="Save"   style=" background-color: #00FF00; "/>
                    </td>
                    </tr>
                  </table></td>
				</tr>
            </table>
          </form>
        </div>
        <!--  End OF PLAN OF CARE  -->
        <!-- Start Of Print Preview -->
        <div class="tab-page" id="print_preview">
            <h2 id="tab7" class="tab">Print Preview</h2>
            <script type="text/javascript">
				tabPane.addTabPage( document.getElementById( "print_preview" ) );
			</script>
			<script>
				function openPrintPage(){
					var left 		= 	(screen.width/2)-(w/2)+85;
					var top 		= 	(screen.height/2)-(h/2)-32;
					window.open('clinicalPrint.jsp','op note','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450, top='+top+', left='+left);
				}					
			</script>
        <form id="printPreviewForm" name="printPreviewForm" method="POST">
            <table width="100%" border="0">
              <tr id="ccRowPP"> <td><fieldset class="step"><legend>Chief Complaints</legend> </fieldset></td></tr>
              <tr id="ccRowPP1" > <td><table class="odd" id="ccTblPP" border="0" width="100%"></table><input type="hidden" name="ccTblPPL" id="ccTblPPL" /></td></tr>
              <tr id="patHistRowPP">
                <td ><fieldset class="step">
                  <legend>History Of Presenting Illness</legend>
                  </fieldset></td>
              </tr>
              <tr id="patHistRowPP1" >
                <td><table class="odd" id="presentIllnessTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="presentIllnessTblPPL" id="presentIllnessTblPPL" />
                </td>
              </tr>
			  <tr id="patPainScoreRowPP">
                <td ><fieldset class="step">
                  <legend>Pain Score</legend>
                  </fieldset></td>
              </tr>
			  <tr id="patPainScoreRowPP1"  >
                <td  ><table class="odd" id="painScoreTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="painScoreTblPPL" id="painScoreTblPPL" />
                </td>
              </tr>
			  <tr id="examinationRowPP"><td><fieldset class="step"><legend>Examination</legend></fieldset></td></tr>
              <tr id="examinationRowPP1"  ><td><table class="odd" id="examinationTblPP" border="0" width="100%"></table><input type="hidden" name="examinationTblPPL" id="examinationTblPPL" /></td></tr>
              <tr id="allergiesPP">
				<td ><fieldset class="step">
				  <legend>Allergies</legend>
				  </fieldset></td>
			  </tr>
			  <tr id="allergiesPP1" >
				<td><table class="odd" id="patientAllergiesTblPP" border="0" width="100%">
				  </table>
				  <input type="hidden" name="patientAllergiesTblPPL" id="patientAllergiesTblPPL" />
				</td>
			  </tr>
              <tr id="mediRowPP">
                <td ><fieldset class="step">
                  <legend>Past Medical History</legend>
                  </fieldset></td>
              </tr>
              <tr  id="mediRowPP1" >
                <td ><table class="odd" id="medHistTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="medHistTblPPL" id="medHistTblPPL" />
                </td>
              </tr>
			  <tr id="surgRowPP">
                <td ><fieldset class="step">
                  <legend>Past Surgical History</legend>
                  </fieldset></td>
              </tr>
              <tr id="surgRowPP1" >
                <td><table class="odd" id="surgHistTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="surgHistTblPPL" id="surgHistTblPPL" />
                </td>
              </tr>
              <tr id="immunRowPP">
                <td ><fieldset class="step">
                  <legend>Immunizations</legend>
                  </fieldset></td>
              </tr>
              <tr id="immunRowPP1" >
                <td><table class="odd" id="immunizationTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="immunizationTblPPL" id="immunizationTblPPL" />
                </td>
              </tr>
              <tr id="famHistRowPP">
                <td ><fieldset class="step">
                  <legend>Family History</legend>
                  </fieldset></td>
              </tr>
              <tr id="famHistRowPP1">
                <td ><table class="odd" id="famHistTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="famHistTblPPL" id="famHistTblPPL" />
                </td>
              </tr>
              <tr  id="perHistRowPP">
                <td  ><fieldset class="step">
                  <legend>Social History</legend>
                  </fieldset></td>
              </tr>
              <tr id="perHistRowPP1" >
                <td><table class="odd" id="persHistTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="persHistTblPPL" id="persHistTblPPL" />
                </td>
              </tr>
              <tr id="medicationRowPP">
                <td ><fieldset class="step">
                  <legend>Medication History</legend>
                  </fieldset></td>
              </tr>
              <tr  id="medicationRowPP1" >
                <td><table class="odd" id="medicationTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="medicationTblPPL" id="medicationTblPPL" />
                </td>
              </tr>
              <tr id="occupRowPP">
                <td ><fieldset class="step">
                  <legend>Occupational History</legend>
                  </fieldset></td>
              </tr>
              <tr id="occupRowPP1" >
                <td><table class="odd" id="occupationalTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="occupationalTblPPL" id="occupationalTblPPL" />
                </td>
              </tr>
              <tr id="menstRowPP">
                <td ><fieldset class="step">
                  <legend>Menstrual History</legend>
                  </fieldset></td>
              </tr>
              <tr id="menstRowPP1" >
                <td><table class="odd" id="menstrualTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="menstrualTblPPL" id="menstrualTblPPL" />
                </td>
              </tr>
              <tr id="obsRowPP">
                <td ><fieldset class="step">
                  <legend>Obstetric History</legend>
                  </fieldset></td>
              </tr>
              <tr id="obsRowPP1" >
                <td><table class="odd" id="obstetricTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="obstetricTblPPL" id="obstetricTblPPL" />
                </td>
              </tr>
              <tr id="childBirthRowPP">
                <td ><fieldset class="step">
                  <legend>Child Birth History</legend>
                  </fieldset></td>
              </tr>
              <tr id="childBirthRowPP1" >
                <td><table class="odd" id="birthTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="birthTblPPL" id="birthTblPPL" />
                </td>
              </tr>
			  <tr id="vitalsRowPP">
                <td ><fieldset class="step">
                  <legend>Vitals</legend>
                  </fieldset></td>
              </tr>
              <tr id="vitalsRowPP1" >
                <td><table class="odd" id="vitalsTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="vitalsTblPPL" id="vitalsTblPPL" />
                </td>
              </tr>
              <tr id="rosRowPP">
                <td ><fieldset class="step">
                  <legend><input type="checkbox" name="chkros_All" id="chkros_All"  onclick="checkALLforROSPP();" checked=true/>   Review Of System</legend>
                  </fieldset></td>
              </tr>
              <tr id="rosRowPP1" >
                <td ><table class="odd" id="rosTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="rosTblPPL" id="rosTblPPL" />
                </td>
              </tr>
              <tr id="genExaminationRowPP">
                <td ><fieldset class="step">
                  <legend>
				  <input type="checkbox" name="chkge_All" id="chkge_All" onclick="checkALLforGEPP();" checked=true/>   General Examination</legend>
                  </fieldset></td>
              </tr>
              <tr id="genExaminationRowPP1">
                <td><table class="odd" id="genExamTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="genExamTblPPL" id="genExamTblPPL" />
                </td>
              </tr>
              <tr>
                <td id="ProvisionalDiagnosisRowPP" ><fieldset class="step">
                  <legend>Provisional Diagnosis</legend>
                  </fieldset></td>
              </tr>
              <tr id="ProvisionalDiagnosisRowPP1" >
                <td><table class="odd" id="provDiagnosisTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="provDiagnosisTblPPL" id="provDiagnosisTblPPL" />
                </td>
              </tr>
              <tr>
                <td id='FinalDiagnosisRowPP'><fieldset class="step">
                  <legend>Final Diagnosis</legend>
                  </fieldset></td>
              </tr>
              <tr id='FinalDiagnosisRowPP1'>
                <td><table class="odd" id="finalDiagnosisTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="finalDiagnosisTblPPL" id="finalDiagnosisTblPPL" />
                </td>
              </tr>
              <tr id="servicesRowPP">
                <td><fieldset class="step">
                  <legend>Services</legend>
                  </fieldset></td>
              </tr>
              <tr>
                <td><table class="odd" id="servicesTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="servicesTblPPL" id="servicesTblPPL" />
                </td></tr>
              <tr>
                <td id='MedicationOrderRowPP'> <fieldset class="step">
                  <legend>Medication</legend>
                  </fieldset></td>
              </tr>
              <tr>
                <td><table class="odd" id="drugsTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="drugsTblPPL" id="drugsTblPPL" />
                  <input type="hidden" name="drugsTblTyp" id="drugsTblTyp" />
                </td>
              </tr>
              <tr id="dietRowPP" style="display:none">
                <td><fieldset class="step">
                  <legend>Diet</legend>
                  </fieldset></td>
              </tr>
              <tr>
                <td><table class="odd" id="dietTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="dietTblPPL" id="dietTblPPL" />
                </td>
              </tr>
              <tr id="genInstructionRowPP"  style="display:none">
                <td><fieldset class="step">
                  <legend>General Instruction</legend>
                  </fieldset></td>
              </tr>
              <tr>
                <td><table class="odd" id="genInstTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="genInstTblPPL" id="genInstTblPPL" />
                </td>
              </tr>
              <tr id="recProcedureRowPP"  style="display:none">
                <td><fieldset class="step">
                  <legend>Record Procedure</legend>
                  </fieldset></td>
              </tr>
              <tr>
                <td><table class="odd" id="procTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="procTblPPL" id="procTblPPL" />
                </td>
              </tr>
              <tr id="adviceRowPP" >
                <td  ><fieldset class="step">
                  <legend>Recommendations</legend>
                  </fieldset></td>
              </tr>
              <tr id="adviceRowPP1" > 
                <td><table class="odd" id="adviceTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="adviceTblPPL" id="adviceTblPPL" />
                </td>
              </tr>
			  <tr id="adviceAdmissionRowPP">
                <td><fieldset class="step">
                  <legend>Advice Admission</legend>
                  </fieldset></td>
              </tr>
              <tr>
                <td><table class="odd" id="adviceAdmissionTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="adviceAdmissionTblPPL" id="adviceAdmissionTblPPL" />
                </td>
              </tr>
              <tr id="pendingIvestigationsPP">
                <td><fieldset class="step">
                  <legend>Pending Investigations</legend>
                  </fieldset></td>
              </tr>
              <tr id='pendingIvestigationsTblPPRow' >
                <td><table class="odd" id="pendingIvestigationsTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="pendingIvestigationsTblPPL" id="pendingIvestigationsTblPPL" />
                </td>
              </tr>
			    <tr id="MedicalLeaveRecommendations	">
                <td><fieldset class="step">
                  <legend>Medical Leave Recommendations	</legend>
                  </fieldset></td>
              </tr>
			  <tr id='MedicalLeaveRecommendationsPPRow' >
                <td><table class="odd" id="MedicalLeaveRecommendationsPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="MedicalLeaveRecommendationsPPL" id="MedicalLeaveRecommendationsPPL" />
                </td>
              </tr>
			  <tr id="referralRowPP"  style="display:none">
                <td><fieldset class="step">
                  <legend>Referral</legend>
                  </fieldset></td>
              </tr>
              <tr>
                <td><table class="odd" id="reffTblPP" border="0" width="100%">
                  </table>
                  <input type="hidden" name="reffTblPPL" id="reffTblPPL" />
                </td>
              </tr>
			  <tr id="nextAppointRowPP"  >
                <td  ><fieldset class="step">
                  <legend>Follow Up Date</legend>
                  </fieldset></td>
              </tr>
			  <tr id="nextAppointRowPP1" >
				<td>
					<table id="nextAppointmentTablePP" border="0" width="100%">
						<input type="hidden" name="nextAppointmentTableLengthPP" id="nextAppointmentTableLengthPP" />
					</table>
				</td>
			  </tr>
			  <tr id="appointmentTablePPRowPP">
				<td>
					<table id="appointmentTablePP" border="0" width="100%">
						<input type="hidden" name="appointmentTableLengthPP" id="appointmentTableLengthPP" />
					</table>
				</td>
			  </tr>
			  <tr id="followupAdvicePP">
                <td><fieldset class="step">
                  <legend>Follow Up Advice</legend>
                  </fieldset></td>
              </tr>
			  <tr id="followupAdvicePP1" >
				<td>
					<table id="followupAdviceTblPP" border="0" width="100%">
						<input type="hidden" name="followupAdviceTblPPL" id="followupAdviceTblPPL" />
					</table>
				</td>
			  </tr>
			  <tr align="right">
                <td>
					<input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()"/>
					<label id="attendingDoctorLbl" style="display:none;"></label>
					<label id="attndDoc" style="display:none;"></label>
					<label id="speciality" style="display:none;"></label>
				</td>
              </tr>
              <input type="hidden" name="patNamePP" id="patNamePP"/>
              <input type="hidden" name="patAgePP" id="patAgePP" />
              <input type="hidden" name="patGenderPP" id="patGenderPP" />
              <input type="hidden" name="patAttndDocPP" id="patAttndDocPP" />
            </table>
          </form>
        </div>
        <!-- End Of Print Preview -->
      </div>
	 </div>
	 <input type="hidden" id="mobileAppend" name="mobileAppend" value="">
    <input type="hidden" id="jsonImg" name="jsonImg" value="">
    <input type="hidden" id="favUser" name="favUser" value="">
    <input type="hidden" id="favImage" name="favImage" value="">
    <input type="hidden" id="abhaName" name="abhaName" value="">
    <input type="hidden" id="BooleanFlag" name="BooleanFlag" value="">
    <!--</form>-->
  </div>
</div>
</body>
</html>