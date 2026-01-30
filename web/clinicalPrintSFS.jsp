<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%Utility util1			= 	Utility.getInstance(); %>	

<html>
	<head>
	<link href="css/mainstyle.css " type="text/css" rel="stylesheet">
	<link href="css/style.css " type="text/css" rel="stylesheet">
	<script src="autocompleteManager/cgslJquery.js"></script>
	<style>
		@page 	{ 
			size: auto;   /* auto is the initial value */ 

			/* this affects the margin in the printer settings */ 
			margin: 25mm 10mm 15mm 10mm;
		} 
		body{
			font-family:Tahoma !important;
			font-size: 12px !important;
		}
		h3{
			font-size:18px;
		}
		
		#wrapper1 form legend {
			padding: 0px 0px 0px 0px;
			opacity:1;
			font-size: 14px;
			border-top:0px !important;
			background-color: transparent !important;
		}
		.prntHder {
			font-size: 14px !important;
			width: 40%;
		}
		.prntNml {
			font-family: Tahoma !important;	
			font-size: 13px !important;
			width: 40%;
		}
		.prntSign {
			font-size:13px;
		}
		@media print {
			thead {
				display: table-header-group;
			}
		}.spaced-td {
    margin-top: 100px;
}
		.wrapword {
				white-space: -moz-pre-wrap !important;  /* Mozilla, since 1999 */
				white-space: -webkit-pre-wrap;          /* Chrome & Safari */ 
				white-space: -pre-wrap;                 /* Opera 4-6 */
				white-space: -o-pre-wrap;               /* Opera 7 */
				white-space: pre-wrap;                  /* CSS3 */
				word-wrap: break-word;                  /* Internet Explorer 5.5+ */
				word-break: break-all;
				white-space: normal;
		}
		</style>
	<script type="text/javascript">
	 window.onunload = refreshParent;
    function refreshParent() {
        window.parent.location.reload();
    }
		var chiefComplaints = "";
		var levelWiseCC = "";
		var historyIllNess = "";
		var painScore = "";
		var levelWiseExm = "";
		var allergies = "";
		var surgicalHistory = "";
		var medicalHistory = "";
		var immunization = "";
		var familyHistory = "";
		var medication = "";
		var personalHistory = "";
		var occupation = "";
		var menstrual = "";
		var obstetric = "";
		var labServ = "";
		var radServ = "";
		var otherServ = "";
		var chiefCount=0;
		//var levelWiseCCCount=0;
		var historyIllCount=0;
		var painScoreCount=0;
		//var levelWiseExmCount = 0;
		var allergiesCount=0;
		var surCount=0;
		var medCount=0;
		var immunizationCount=0;
		var familyHistCount=0;
		var personalHistCount=0;
		var medicationCount=0;
		var occupationCount=0;
		var rosCount=0;
		var genExamCount=0;
		var pdCount=0
		var fdCount=0;
		var l=0;
		var r=0;
		var o=0;
		var drugsCount=0;
		var genInstCount=0;
		var procCount=0;
		var reffCount=0;
		var appointmentCount=0;
		var nextAppointmentCount=0;
		var vitalsCount=0;
		var physicianAdvCount=0;
		var admissionAdvCount=0
		var medicalLeaveCount=0
		var pendingInvestCount=0;
		var followupAdviceCount=0;
		
		function onLoad(){	
			  var phonen="";
		         var cat   ="";
					const patientId = window.opener.document.getElementById('patientId').value;
		           
			document.getElementById('patientId').innerHTML = patientId;			
			document.getElementById('episodeId').innerHTML = window.opener.document.getElementById('episodeId').value;
			document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patName').innerHTML;
			document.getElementById('age').innerHTML = window.opener.document.getElementById('years').innerHTML;
			document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
			document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('doctor').innerHTML;
			document.getElementById('attndDocDept').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
			
	 if (window.opener && window.opener.document) {
    var payrCategoryElement = window.opener.document.getElementById('payrCategory');
    if (payrCategoryElement) {
      document.getElementById('category').innerHTML = payrCategoryElement.innerHTML;
    } else {
    	document.getElementById('category').innerHTML = "";
      console.log("Element with id 'payrCategory' not found in opener document.");
    }
  } else {
    console.log("window.opener or window.opener.document is null.");
  }
			
  if (window.opener && window.opener.document) {
    var phoneNoElement = window.opener.document.getElementById('phoneNo');
    if (phoneNoElement && phoneNoElement.value) {
      document.getElementById('phoneNo').innerHTML = phoneNoElement.value;
    } else {
      console.log("Element with id 'phoneNo' not found in opener document or it has no value.");
    }
  } else {
    console.log("window.opener or window.opener.document is null.");
  }

			//document.getElementById('patientCat').innerHTML = window.opener.document.getElementById('patientCatageryId').value;
			 //alert(document.getElementById('patientCat').value);
			
			var docId=window.opener.document.getElementById('consDoctorId').value;
			var epdId=window.opener.document.getElementById('episodeId').value;
			var epdType=window.opener.document.getElementById('episodeType').value;
			var patId=window.opener.document.getElementById('patientId').value;
			
			if(epdType=='opd' || epdType=='hlck' || epdType=='proc' || epdType=='tc'){
				document.getElementById('admsnDateTilte').innerHTML =	'Date Of Visit';
				  if (window.opener && window.opener.document) {
				var referalDrElement = window.opener.document.getElementById('referalDr');
					document.getElementById('dischargeDateTilte').style.display = 'none';
					document.getElementById('dischargeDateColaon').style.display = 'none';
					document.getElementById('dischargeDate').style.display = 'none';
    if (referalDrElement && referalDrElement.value) {
      if (referalDrElement.value != null && referalDrElement.value != '') {
        document.getElementById('dischargeDateTilte').innerHTML = 'Referal Doctor';
        document.getElementById('dischargeDate').innerHTML = referalDrElement.value;
      }
    } else {
      console.log("Element with id 'referalDr' not found in opener document or it has no value.");
    }
  } else {
					document.getElementById('dischargeDateTilte').style.display = 'none';
					document.getElementById('dischargeDateColaon').style.display = 'none';
					document.getElementById('dischargeDate').style.display = 'none';
				}
				document.getElementById('mainTitle').innerHTML =	'OP Consult Note';
				document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
			}else{
				document.getElementById('admsnDateTilte').innerHTML =	'Admission Date';
				document.getElementById('mainTitle').innerHTML =	'Admission Note';
				document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
				document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
			}
			
			
			//Note Signed By
			//document.getElementById('attndDoc1').innerHTML = window.opener.document.getElementById('doctor').innerHTML;;
			//SignOff User name and Date
			var name	=	window.opener.document.getElementById('signOfUser').value.split("-");
			if(name.length>1 && (name[1]!='undefined' || name[1]!=undefined)){
				document.getElementById('noteSignOfUserPrt').innerHTML 	= name[1];
				document.getElementById('attndDoc1').innerHTML 			= name[1];
			}
			document.getElementById('noteSignOftimePrt').innerHTML = window.opener.document.getElementById('signOftime').value;
			
			
			var tatId		=	"";
			var windTatId	=	'<%=request.getParameter("opdTatID")%>';
			if(windTatId!=""){
				tatId	=	windTatId;
				getChiefComplaintsForPP(epdId,epdType,tatId);
				getLevelWiseChiefComplaintsForPP(epdId,epdType,tatId);
				getPatHistPresentIllnessForPP(epdId,epdType,tatId);
				getPatPainScoreForPP(epdId,epdType,tatId);
				getLevelWiseExaminationsForPP(epdId,epdType,tatId);
				getPatAllergiesForPP(epdId,epdType);
				getSurgicalHistoryForPP(epdId,epdType,tatId);
				getImmunizationForPP(epdId,epdType,tatId);
				getFamilyHistoryForPP(epdId,epdType,tatId);
				getPersonalHistoryForPP(epdId,epdType,tatId);
				getMedicationHistForPP(epdId,epdType,tatId);
				getOccupationalHistForPP(epdId,epdType,tatId);
				getMenstrualHistForPP(epdId,epdType,tatId);
				getObstetricHistForPP(epdId,epdType,tatId);
				getChildBirthForPP(epdId,epdType,tatId);
				getVitalsForPP(epdId,epdType);
				getROSForPP(epdId,epdType,tatId);
				getGenExaminationForPP(epdId,epdType,tatId);
				getDiagnosisForPP(epdId,epdType,tatId);
				getServicesForPP(epdId,epdType,docId,tatId);
				if(epdType=='opd' || epdType=='hlck' || epdType=='proc' || epdType=='tc'){
					getOpdDrugsForPP(epdId,epdType,docId,tatId);
				}else{
					getIpdDrugsForPP(epdId,epdType,tatId);
				}
				//getDietForPP(epdId,epdType);
				getGenInstructionsForPP(epdId,epdType);
				getProceduresForPP(epdId,epdType,tatId);
				getCrossReferenceForPP(epdId,epdType,tatId);
				getScheduleDetailsOfPatientPP(patId,tatId);
				getPhysicianAdviceForPP(epdId,epdType,docId,tatId);
				getPendingInvestigationForPP(epdId,epdType,docId,tatId);
				getFollowUpAdviceForPP(epdId,epdType,docId,tatId);
				getSignOffTime(epdId,tatId);
				
				//window.opener.document.getElementById('tatId').value;
			}else{
				tatId=window.opener.document.getElementById('tatId').value;
				setTimeout(function () {
				getChiefComplaintsForPP(epdId,epdType,tatId);
				getLevelWiseChiefComplaintsForPP(epdId,epdType,tatId);
				getPatHistPresentIllnessForPP(epdId,epdType,tatId);
				getPatPainScoreForPP(epdId,epdType,tatId);
				getLevelWiseExaminationsForPP(epdId,epdType,tatId);
				getPatAllergiesForPP(epdId,epdType);
				getSurgicalHistoryForPP(epdId,epdType,tatId);
				getImmunizationForPP(epdId,epdType,tatId);
				getFamilyHistoryForPP(epdId,epdType,tatId);
				getPersonalHistoryForPP(epdId,epdType,tatId);
				getMedicationHistForPP(epdId,epdType,tatId);
				getOccupationalHistForPP(epdId,epdType,tatId);
				getMenstrualHistForPP(epdId,epdType,tatId);
				getObstetricHistForPP(epdId,epdType,tatId);
				getChildBirthForPP(epdId,epdType,tatId);
				getVitalsForPP(epdId,epdType);
				getROSForPP(epdId,epdType,tatId);
				getGenExaminationForPP(epdId,epdType,tatId);
				getDiagnosisForPP(epdId,epdType,tatId);
				getServicesForPP(epdId,epdType,docId,tatId);
				if(epdType=='opd' || epdType=='hlck' || epdType=='proc' || epdType=='tc'){
					getOpdDrugsForPP(epdId,epdType,docId,tatId);
				}else{
					getIpdDrugsForPP(epdId,epdType,tatId);
				}
				//getDietForPP(epdId,epdType);
				getGenInstructionsForPP(epdId,epdType);
				getProceduresForPP(epdId,epdType,tatId);
				getCrossReferenceForPP(epdId,epdType,tatId);
				getScheduleDetailsOfPatientPP(patId,tatId);
				getPhysicianAdviceForPP(epdId,epdType,docId,tatId);
				getPendingInvestigationForPP(epdId,epdType,docId,tatId);
				getFollowUpAdviceForPP(epdId,epdType,docId,tatId);
				}, 1500);
			}
			//window.print();
		}
		function getSignOffTime(epdId,tatId){
			$.ajax({
				type: "get",
				url: "clinicalRecordAjaxAction.do?dispatch=getSignOffTime&episodeId="+epdId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.doctorDetails.length){
						$.each(data.doctorDetails, function(i,data){
							document.getElementById("noteSignOftimePrt").innerHTML		=	data.signOffDate;
							document.getElementById("noteSignOfUserPrt").innerHTML	=	data.doctorFullName;
							document.getElementById('attndDoc1').innerHTML 			= 	data.doctorFullName;
							if(data.tatDoctorFullName!=""){
								document.getElementById('attendingDoctorLbl').innerHTML =	'Consulting Doctor';
								document.getElementById('attndDoc').innerHTML = data.tatDoctorFullName;
								document.getElementById('attndDocDept').innerHTML = data.tatDocDeptDesc;
							}
						});
					}
				}
			});	
		}
		/*function getRecordedByAndTime(tatId){
			var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=getRecordedByAndTime&tatId="+tatId,{type: "data",success: function (data) {	}	})
								.done(function(responseText) {
									if(responseText!=""){
										var arr = responseText.split("@");
										document.getElementById('noteSignOfUserPrt').innerHTML 	= arr[0];
										document.getElementById('attndDoc1').innerHTML 			= arr[0];
										document.getElementById('noteSignOftimePrt').innerHTML 	= arr[1];
									}
								});
		}
		function getRecordedByAndTime(tatId){
			console.log("getRecordedByAndTime----:"+tatId);
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getRecordedByAndTime&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data!=""){
						console.log("data----:"+data);
						var arr = data.split("@");
						document.getElementById('noteSignOfUserPrt').innerHTML 	= arr[0];
						document.getElementById('attndDoc1').innerHTML 			= arr[0];
						document.getElementById('noteSignOftimePrt').innerHTML 	= arr[1];
					}
				}
			});
		}*/
		function getChiefComplaintsForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getChiefComplaintsForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){ 
					if(data.Messages.length){ //alert(JSON.stringify(data));
						$.each(data.Messages, function(i,data){
							if(time!=""){ 
								if(data.signOff=="1"){ 
									addRowToChiefComplaintPP(data);
								}else{ //alert("inner ");
								addRowToChiefComplaintPP(data);
							     }
							    }else{ //alert("--- test ");
								addRowToChiefComplaintPP(data);
							}
						});
					}else{
						document.getElementById('ccRow').style="display:none";
					}
					if(chiefCount==0){
						document.getElementById('ccRow').style="display:none";
					}
				}
			});
		}function escapeHtml(unsafe) {return unsafe.replace(/</g, "&lt;") .replace(/>/g, "&gt;");}
		function addRowToChiefComplaintPP(data){ 
			let cheifvalues =data.ccDesc;   //alert(data.ccDesc);
			if(data.ccDesc!=null){
			const escapedData = escapeHtml(data.ccDesc);
			//alert(""escapedData);
			if(chiefCount==0 && escapedData!=null && escapedData!='Others' && escapedData!=''){
				chiefComplaints = data.ccName+" : "+escapedData;
				chiefCount = 1;
			}else if(escapedData!=null && escapedData!='Others' && escapedData!=''){
				chiefComplaints = chiefComplaints+"</br>"+data.ccName+"  : "+escapedData;
			}
			document.getElementById('chief').innerHTML = chiefComplaints;
			}else{ 
				document.getElementById('ccRow').style="display:none";
			}
		}
		function getLevelWiseChiefComplaintsForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getLevelWiseChiefComplaintsForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(data.isLevel1Check=="1"){
								if(time!=""){
									if(data.signOff=="1"){
										addLevelWiseRowToChiefComplaintPP(data);
									}else{
									addLevelWiseRowToChiefComplaintPP(data);
								}
								}else{
									addLevelWiseRowToChiefComplaintPP(data);
								}
							}
						});
					}else{
						document.getElementById('ccLevelRow').style="display:none";
					}
				}
			});
			
		}
		function addLevelWiseRowToChiefComplaintPP(data){
			if(levelWiseCC=="" || levelWiseCC!=data.ccDesc){
				levelWiseCC = data.ccDesc;
				k1="<tr class=prntNml ><td colspan=2><b>"+data.ccDesc+"</b></td></tr>";
				$("#levelWiseChief").append(k1);
				k1="";
			}
			k1="<tr class=prntNml> <td width=2%></td><td>"+data.level3Remarks+"</td></tr>";
			$("#levelWiseChief").append(k1);
			k1="";
		}
		function getPatHistPresentIllnessForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getPatHistPresentIllnessForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToPatHistoryIllnessPP(data);
								}else{
								addRowToPatHistoryIllnessPP(data);
							}
							}else{
								addRowToPatHistoryIllnessPP(data);
							}
						});
					}else{
						document.getElementById('illRow').style="display:none";
					}
					if(historyIllCount==0){
						document.getElementById('illRow').style="display:none";
					}
				}
			});
		} function escapeHtml(unsafe) {return unsafe.replace(/</g, "&lt;") .replace(/>/g, "&gt;");}
		function addRowToPatHistoryIllnessPP(data){
		const escapedData = escapeHtml(data.illnessDesc);
			if(historyIllCount==0){ //alert("--");
			if(data.illnessDesc!='Others' && data.illnessDesc!=''){
				historyIllNess = escapedData;
				historyIllCount = 1;
				}
			}else{if(data.illnessDesc!='Others' && data.illnessDesc!=''){
				historyIllNess = historyIllNess+"</br>"+escapedData;
				}
			}
			document.getElementById('presentIllness').innerHTML = historyIllNess;
		}
		//Pain Score
		function getPatPainScoreForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getPainScoreForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToPatPainScorePP(data);
								}else{
								addRowToPatPainScorePP(data);
							}
							}else{
								addRowToPatPainScorePP(data);
							}
						});
					}else{
						document.getElementById('painScoreRow').style="display:none";
					}
					if(painScoreCount==0){
						document.getElementById('painScoreRow').style="display:none";
					}
				}
			});
		}
		function addRowToPatPainScorePP(data){
			if(painScoreCount==0){   const escapedData = escapeHtml(data.painScoreRemarks);
				painScore = data.painScoreValue+":-"+escapedData;
				painScoreCount = 1;
			}else{
				painScore = painScore+"</br>"+data.painScoreValue+":-"+escapedData;
			}
			document.getElementById('painScore1').innerHTML = painScore;
		}
		function getLevelWiseExaminationsForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getLevelWiseExaminationsForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(data.exmIsLevel1Check=="1"){
								if(time!=""){
									if(data.signOff=="1"){
										addLevelWiseRowToExaminationPP(data);
									}else{
									addLevelWiseRowToExaminationPP(data);
								}
								}else{
									addLevelWiseRowToExaminationPP(data);
								}
							}
						});
					}else{
						document.getElementById('examinationRow').style="display:none";
					}
				}
			});
		}
		function addLevelWiseRowToExaminationPP(data){
			if(levelWiseExm=="" || levelWiseExm!=data.examinationDesc){
				levelWiseExm = data.examinationDesc;
				k1="<tr><td colspan=2><b>"+data.examinationDesc+"</b></td></tr>";
				$("#examination").append(k1);
				k1="";
			}
			k1="<tr><td width=2%></td><td>"+data.exmLevel3Remarks+"</td></tr>";
			$("#examination").append(k1);
			k1="";
		}
		function getPatAllergiesForPP(epdId,epdType){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getPatAllergiesForPP&episodeId="+epdId+"&episodeType="+epdType,
				dataType:"json",
				success: function(data){
					//alert("12"+JSON.stringify(data));;
					if(data.Messages.length){
						document.getElementById('allergiesRow').style="display:table-row";
						$.each(data.Messages, function(i,data){
							addRowToPatAllergiesForPP(data);
						});
					}else{
						document.getElementById('allergiesRow').style="display:none";
					}
				}
			});
			
		}
		function addRowToPatAllergiesForPP(data){
			/*var allergies;
			if(allergiesCount==0){
				alert("IF");
				allergies = data.allergen;
				allergiesCount = 1;
			}else{
				alert("IF");
				allergies = allergies+", "+data.allergen;
			}
			document.getElementById('allergiesLbl').innerHTML = allergies;*/
			if(allergiesCount==0){
				allergies = data.allergy+"-"+data.allergen+"-"+data.reaction;
				allergiesCount = 1;
			}else{
				allergies = allergies+"</br>"+data.allergy+"-"+data.allergen+"-"+data.reaction;
			}
			document.getElementById('allergies').innerHTML = allergies;
		}
		function getSurgicalHistoryForPP(epdId,epdType,tatId){
			var medFlag	=	"0";
			var surFlag	=	"0";
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getSurgicalHistoryForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(data.historyType!="" && data.historyType=="S"){
								if(time!=""){
									if(data.signOff=="1"){
										addRowToSurgicalHistoryTblPP(data);
										surFlag	=	"1";
									}else{
									addRowToSurgicalHistoryTblPP(data);
									surFlag	=	"1";
								}
								}else{
									addRowToSurgicalHistoryTblPP(data);
									surFlag	=	"1";
								}
								
							}else if(data.historyType!="" && data.historyType=="M"){
								if(time!=""){
									if(data.signOff=="1"){
										addRowToMedicalHistoryTblPP(data);
										medFlag	=	"1";
									}else{
									addRowToMedicalHistoryTblPP(data);
									medFlag	=	"1";
								}
								}else{
									addRowToMedicalHistoryTblPP(data);
									medFlag	=	"1";
								}
								
							}
						});
					}else{
						document.getElementById('surgRow').style="display:none";
						document.getElementById('medicalRow').style="display:none";
					}
					if(medFlag	==	"0"){
						document.getElementById('medicalRow').style="display:none";
					}if(surFlag	==	"0"){
						document.getElementById('surgRow').style="display:none";
					}
				}
			});
		}
		function addRowToSurgicalHistoryTblPP(data){
			const escapedData = escapeHtml(data.surHistDesc);
			if(surCount==0){
				surgicalHistory = escapedData;
				surCount = 1;
			}else{
				surgicalHistory = surgicalHistory+"</br>"+escapedData;
			}
			document.getElementById('surgical').innerHTML = surgicalHistory;
		}
		function addRowToMedicalHistoryTblPP(data){
			const escapedData = escapeHtml(data.surHistDesc);
			if(medCount==0){
				medicalHistory = escapedData;
				medCount = 1;
			}else{
				medicalHistory = medicalHistory+"</br>"+escapedData;
			}
			document.getElementById('medical').innerHTML = medicalHistory;
		}
		function getImmunizationForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getImmunizationForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToImmunizationTblPP(data);
								}else{
								addRowToImmunizationTblPP(data);
							}
							}else{
								addRowToImmunizationTblPP(data);
							}
						});
					}else{
						document.getElementById('immunRow').style="display:none";
					}
					if(immunizationCount==0){
						document.getElementById('immunRow').style="display:none";
					}
				}
			});
		}
		function addRowToImmunizationTblPP(data){
			if(immunizationCount==0){
				immunization = data.patImmunDesc;
				immunizationCount = 1;
			}else{
				immunization = immunization+"</br>"+data.patImmunDesc;
			}
			document.getElementById('immunTbl').innerHTML = immunization;
		}
		function getFamilyHistoryForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getFamilyHistoryForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToFamilyHistoryTblPP(data);
								}else{
								addRowToFamilyHistoryTblPP(data);
							}
							}else{
								addRowToFamilyHistoryTblPP(data);
							}
						});
					}else{
						document.getElementById('famRow').style="display:none";
					}
					if(familyHistCount==0){
						document.getElementById('famRow').style="display:none";
					}
				}
			});
		}
		function addRowToFamilyHistoryTblPP(data){
			const escapedData = escapeHtml(data.famHistDesc);
			if(familyHistCount==0){
				familyHistory = escapedData;
				familyHistCount = 1;
			}else{
				familyHistory = familyHistory+"</br>"+escapedData;
			}
			document.getElementById('fHistoryData').innerHTML = familyHistory;
		}
		//Personal History
		function getPersonalHistoryForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getPersonalHistoryForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToPersonalHistoryTblPP(data);
								}else{
								addRowToPersonalHistoryTblPP(data);
							}
							}else{
								addRowToPersonalHistoryTblPP(data);
							}
						});
					}else{
						document.getElementById('persRow').style="display:none";
					}
					if(personalHistCount==0){
						document.getElementById('persRow').style="display:none";
					}
				}
			});
		}
		function addRowToPersonalHistoryTblPP(data){
			if(personalHistCount==0){
				if(data.persHistory=="Others"){
					personalHistory = data.histDesc;
				}else{
					personalHistory = data.persHistory+":"+data.histDesc;
				}
				personalHistCount = 1;
			}else{
				if(data.persHistory=="Others"){
					personalHistory = personalHistory+"</br>"+data.histDesc;
				}else{
					personalHistory = personalHistory+"</br>"+data.persHistory+":"+data.histDesc;
				}
			}
			document.getElementById('pHistoryData').innerHTML = personalHistory;
		}
		//Medication History
		function getMedicationHistForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getMedicationHistForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToMedicationTblPP(data);
								}else{
								addRowToMedicationTblPP(data);
							}
							}else{
								addRowToMedicationTblPP(data);
							}
						});
					}else{
						document.getElementById('medRow').style="display:none";
					}
					if(medicationCount==0){
						document.getElementById('medRow').style="display:none";
					}
				}
			});
		}
		function addRowToMedicationTblPP(data){
			const escapedData = escapeHtml(data.medHistDesc);
			if(medicationCount==0){
				medication = escapedData;
				medicationCount = 1;
			}else{
				medication = medication+"</br>"+escapedData;
			}
			document.getElementById('medctnHistoryData').innerHTML = medication;
		}
		function getOccupationalHistForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getOccupationalHistForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToOccupationTblPP(data);
								}else{
								addRowToOccupationTblPP(data);
							}
							}else{
								addRowToOccupationTblPP(data);
							}
						});
					}else{
						document.getElementById('occupRow').style="display:none";
					}
					if(occupationCount==0){
						document.getElementById('occupRow').style="display:none";
					}
				}
			});
		}
		function addRowToOccupationTblPP(data){
			const escapedData = escapeHtml(data.occupDesc);
			if(occupationCount==0){
				occupation = escapedData;
				occupationCount = 1;
			}else{
				occupation = occupation+"</br>"+escapedData;
			}
			document.getElementById('oHistory').innerHTML = occupation;
		}
		function getMenstrualHistForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getMenstrualHistForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){ //alert("---"+JSON.stringify(data));
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToMenstrualTablePP(data);
								}else{
								addRowToMenstrualTablePP(data);
							}
							}else{
								addRowToMenstrualTablePP(data);
							}
						});
					}else{
						document.getElementById('menstRow').style="display:none";
					}
					var mlastRow3=document.getElementById('menstrualTblPP').rows.length;
					if(mlastRow3==0){
						document.getElementById('menstRow').style="display:none";
					}
				}
			});
		}
		
		function addRowToMenstrualTablePP(data){
			if(data.menstHistory == 1008){
				document.getElementById('othersMenstrualTbl').style.display="table";
				document.getElementById('normalMenstrualTbl').style.display="none";
				menstrual = data.menstHistoryDesc;
				document.getElementById('othersMenstrualTblPP').innerHTML = menstrual;
			}else{
				document.getElementById('normalMenstrualTbl').style.display="table";
				document.getElementById('othersMenstrualTbl').style.display="none";
				var mlastRow=document.getElementById('menstrualTblPP').rows.length-1;
				var tbl = document.getElementById('menstrualTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					//$(row).addClass('prntNml');
					var textNode = document.createTextNode('Print');
					var spanNode = document.createElement('span');
						spanNode.style.fontSize = '12px'; 
						spanNode.style.fontWeight = 'bold'; 
						spanNode.appendChild(textNode);
						spanNode.style="display:none";
					    cell0.appendChild(spanNode);
					var cell2 = row.insertCell(1);
					var textNode1 = document.createTextNode('Menstrual History');
					var spanNode = document.createElement('span');
						spanNode.style.fontSize = '12px'; 
						spanNode.style.fontWeight = 'bold'; 
						spanNode.appendChild(textNode1);
				     cell2.appendChild(spanNode);
					var cell3 = row.insertCell(2);
					var textNode2 = document.createTextNode('Months');
					var spanNode = document.createElement('span');
						spanNode.style.fontSize = '12px'; 
						spanNode.style.fontWeight = 'bold'; 
						spanNode.appendChild(textNode2);
					cell3.appendChild(spanNode);
					var cell4 = row.insertCell(3);
					var textNode3 = document.createTextNode('Years');
					var spanNode = document.createElement('span');
						spanNode.style.fontSize = '12px'; 
						spanNode.style.fontWeight = 'bold'; 
						spanNode.appendChild(textNode3);
					cell4.appendChild(spanNode);
					var cell5 = row.insertCell(4);
					var textNode4 = document.createTextNode('Date');
					var spanNode = document.createElement('span');
						spanNode.style.fontSize = '12px'; 
						spanNode.style.fontWeight = 'bold'; 
						spanNode.appendChild(textNode4);
					cell5.appendChild(spanNode);
					var cell6 = row.insertCell(5);
					var textNode5 = document.createTextNode('Contraception');
					var spanNode = document.createElement('span');
						spanNode.style.fontSize = '12px'; 
						spanNode.style.fontWeight = 'bold'; 
						spanNode.appendChild(textNode5);
					cell6.appendChild(spanNode);
					var cell7 = row.insertCell(6);
					var textNode6 = document.createTextNode('Menstrual Cycle');
					var spanNode = document.createElement('span');
						spanNode.style.fontSize = '12px'; 
						spanNode.style.fontWeight = 'bold'; 
						spanNode.appendChild(textNode6);
					cell7.appendChild(spanNode);
					var cell8 = row.insertCell(7);
					var textNode7 = document.createTextNode('EDD');
					var spanNode = document.createElement('span');
						spanNode.style.fontSize = '12px'; 
						spanNode.style.fontWeight = 'bold'; 
						spanNode.appendChild(textNode7);
					cell8.appendChild(spanNode);
					var cell9 = row.insertCell(8);
					var textNode8 = document.createTextNode('Days cycle');
					var spanNode = document.createElement('span');
						spanNode.style.fontSize = '12px'; 
						spanNode.style.fontWeight = 'bold'; 
						spanNode.appendChild(textNode8);
					
					cell9.appendChild(spanNode);
					var cell10 = row.insertCell(9);
					var textNode9 = document.createTextNode('Period of gestation');
						var spanNode = document.createElement('span');
						spanNode.style.fontSize = '12px'; 
						spanNode.style.fontWeight = 'bold'; 
						spanNode.appendChild(textNode9);
					cell10.appendChild(spanNode);
					var cell11 = row.insertCell(10);
					var textNode10 = document.createTextNode('Description');
					var spanNode = document.createElement('span');
						spanNode.style.fontSize = '12px'; 
						spanNode.style.fontWeight = 'bold'; 
						spanNode.appendChild(textNode10);
					cell11.appendChild(spanNode);
					var cell12 = row.insertCell(11);
					var textNode11 = document.createTextNode('Generated By');
					var spanNode = document.createElement('span');
						spanNode.style.fontSize = '12px'; 
						spanNode.style.fontWeight = 'bold'; 
						spanNode.appendChild(textNode11);
					cell12.appendChild(spanNode);
					//cell12.style="display:none";
					var iteration = 1;
					var row = tbl.insertRow(1);
				}
				mlastRow=0;
				document.getElementById('menstrualTblPPL').value=iteration;
				if(mlastRow>=0){
					$(row).addClass('prntNml');
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'menHistCheckPP' + iteration;
					el0.id 		= 	'menHistCheckPP' + iteration;
					el0.style 	= 	'display:none';
					el0.checked	=	false;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="menHistPP"+iteration;
					el1.name="menHistPP"+iteration;
					var textNode = document.createTextNode(data.menstHistoryDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					var el2=document.createElement("div");
					el2.id="menHistMnthPP"+iteration;
					el2.name="menHistMnthPP"+iteration;
					var textNode = document.createTextNode(data.menstMonths);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --3
					var cell3 = row.insertCell(3);
					var el3=document.createElement("div");
					el3.id="menHistYrPP"+iteration;
					el3.name="menHistYrPP"+iteration;
					var textNode = document.createTextNode(data.menstYear);
					el3.appendChild(textNode);
					cell3.appendChild(el3);
					
					// create a new cell  --3
					var cell4 = row.insertCell(4);
					var el4=document.createElement("div");
					el4.id="menHistDatePP"+iteration;
					el4.name="menHistDatePP"+iteration;
					var textNode = document.createTextNode(data.menstDate);
					el4.appendChild(textNode);
					cell4.appendChild(el4);
					
					// create a new cell  --3
					var cell5 = row.insertCell(5);
					var el5=document.createElement("div");
					el5.id="contraceptionPP"+iteration;
					el5.name="contraceptionPP"+iteration;
					var textNode = document.createTextNode(data.contraceptive);
					el5.appendChild(textNode);
					cell5.appendChild(el5);
					
					// create a new cell  --3
					var cell6 = row.insertCell(6);
					var el6=document.createElement("div");
					el6.id="mensCyclePP"+iteration;
					el6.name="mensCyclePP"+iteration;
					var textNode = document.createTextNode(data.menstCycle);
					el6.appendChild(textNode);
					cell6.appendChild(el6);
					
					// create a new cell  --3
					var cell6 = row.insertCell(7);
					var el6=document.createElement("div");
					el6.id="eddPP"+iteration;
					el6.name="eddPP"+iteration;
					var textNode = document.createTextNode(data.menstEdd);
					el6.appendChild(textNode);
					cell6.appendChild(el6);
					
					// create a new cell  --3
					var cell6 = row.insertCell(8);
					var el6=document.createElement("div");
					el6.id="daysCyclePP"+iteration;
					el6.name="daysCyclePP"+iteration;
					var textNode = document.createTextNode(data.mestDayCycle);
					el6.appendChild(textNode);
					cell6.appendChild(el6);
					
					// create a new cell  --3
					var cell6 = row.insertCell(9);
					var el6=document.createElement("div");
					el6.id="persOfGestPP"+iteration;
					el6.name="persOfGestPP"+iteration;
					var textNode = document.createTextNode(data.periodOfGest);
					el6.appendChild(textNode);
					cell6.appendChild(el6);
					
					// create a new cell  --3
					var cell6 = row.insertCell(10);
					cell6.style='text-align:left;white-space: pre-line;';
					var el6=document.createElement("div");
					el6.id="menHistDescPP"+iteration;
					el6.name="menHistDescPP"+iteration;
					var textNode = document.createTextNode(data.menstDesc);
					el6.appendChild(textNode);
					cell6.appendChild(el6);
					
					// create a new cell  --3
					var cell61 = row.insertCell(11);
					var el61=document.createElement("div");
					el61.id="menHistUserPP"+iteration;
					el61.name="menHistUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el61.appendChild(textNode);
					cell61.appendChild(el61);
				}
			}
		}
		
		
		function getObstetricHistForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getObstetricHistForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){ 
					if(data.Messages.length){ 
						$.each(data.Messages, function(i,data){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToObstetricHistTablePP(data);
								}else{
								addRowToObstetricHistTablePP(data);
							}
							}else{
								addRowToObstetricHistTablePP(data);
							}
						});
					}else{
						document.getElementById('obsRow').style="display:none";
					}
					var mlastRow2=document.getElementById('obstetricTblPP').rows.length;
					if(mlastRow2==0){
						//document.getElementById('obsRow').style="display:none";
					}
				}
			});
		}
		function addRowToObstetricHistTablePP(data){
			if(data.obsHistory=="Others"){
				document.getElementById('othersObstetricTbl').style.display="table";
				document.getElementById('normalObstetricTbl').style.display="none";
				obstetric = data.obsHistDesc;
				document.getElementById('othersObstHistory').innerHTML = obstetric;
			}else{
				document.getElementById('normalObstetricTbl').style.display="table";
				document.getElementById('othersObstetricTbl').style.display="none";
				var mlastRow=document.getElementById('obstetricTblPP').rows.length-1;
				var tbl = document.getElementById('obstetricTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.style	=	'display:none';
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Obstretic History');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Marital Status');
					cell3.appendChild(textNode);
					var cell5 = row.insertCell(3);
					var textNode = document.createTextNode('Duration of marriage [Years - Months]');
					cell5.appendChild(textNode);
					var cell6 = row.insertCell(4);
					var textNode = document.createTextNode('Gravida');
					cell6.appendChild(textNode);
					var cell7 = row.insertCell(5);
					var textNode = document.createTextNode('Parity');
					cell7.appendChild(textNode);
					var cell8 = row.insertCell(6);
					var textNode = document.createTextNode('G/P/L/A');
					cell8.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
				}
				mlastRow=0;
				document.getElementById('obstetricTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'obsHistCheckPP' + iteration;
					el0.id 		= 	'obsHistCheckPP' + iteration;
					el0.checked	=	false;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="obsHistPP"+iteration;
					el1.name="obsHistPP"+iteration;
					var textNode = document.createTextNode('');
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					var el2=document.createElement("div");
					el2.id="obsHistMarStatPP"+iteration;
					el2.name="obsHistMarStatPP"+iteration;
					var textNode = document.createTextNode(data.maritialStat);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --3
					var cell3 = row.insertCell(3);
					var el3=document.createElement("div");
					el3.id="obsHistMarDurPP"+iteration;
					el3.name="obsHistMarDurPP"+iteration;
					var textNode = document.createTextNode(data.obsHistYear+' Yrs '+data.obsHistMonths+' Mnths' );
					el3.appendChild(textNode);
					cell3.appendChild(el3);
					
					// create a new cell  --3
					var cell4 = row.insertCell(4);
					var el4=document.createElement("div");
					el4.id="obsHistGravidaPP"+iteration;
					el4.name="obsHistGravidaPP"+iteration;
					var textNode = document.createTextNode(data.obsHistGravida);
					el4.appendChild(textNode);
					cell4.appendChild(el4);
					
					// create a new cell  --3
					var cell5 = row.insertCell(5);
					var el5=document.createElement("div");
					el5.id="obsHistParityPP"+iteration;
					el5.name="obsHistParityPP"+iteration;
					var textNode = document.createTextNode(data.obsHistParity);
					el5.appendChild(textNode);
					cell5.appendChild(el5);
					
					// create a new cell  --3
					var cell6 = row.insertCell(6);
					var el6=document.createElement("div");
					el6.id="obsHistGPLAPP"+iteration;
					el6.name="obsHistGPLAPP"+iteration;
					var textNode = document.createTextNode(data.obsHistGPLA);
					el6.appendChild(textNode);
					cell6.appendChild(el6);
				}
			}
		}
		function getChildBirthForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getChildBirthForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToChildBirthTablePP(data);
								}else{
								addRowToChildBirthTablePP(data);
							}
							}else{
								addRowToChildBirthTablePP(data);
							}
						});
					}else{
						document.getElementById('childRow').style="display:none";
					}
					var mlastRow1=document.getElementById('birthTblPP').rows.length;
					if(mlastRow1==0){
						document.getElementById('childRow').style="display:none";
					}
				}
			});
		}
		function addRowToChildBirthTablePP(data){
			var mlastRow=document.getElementById('birthTblPP').rows.length-1;
			var tbl = document.getElementById('birthTblPP');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(mlastRow==-1) {
				var cell2 = row.insertCell(0);
				var textNode1 = document.createTextNode('Month / Year');
				var spanNode = document.createElement('span');
				spanNode.style.fontSize = '15px';
				spanNode.style.fontWeight = 'bold';
				spanNode.appendChild(textNode1);
				cell2.appendChild(spanNode);
				cell2.style.textAlign = "left"; // center align the cell
				
				var cell3 = row.insertCell(1);
				var textNode2 = document.createTextNode('Method of delivery');
				var spanNode = document.createElement('span');
				spanNode.style.fontSize = '15px';
				spanNode.style.fontWeight = 'bold';
				spanNode.appendChild(textNode2);
				cell3.appendChild(spanNode);
				cell3.style.textAlign = "left"; // center align the cell
				
				var cell4 = row.insertCell(2);
				var textNode3 = document.createTextNode('Baby Gender');
				var spanNode = document.createElement('span');
				spanNode.style.fontSize = '15px';
				spanNode.style.fontWeight = 'bold';
				spanNode.appendChild(textNode3);
				cell4.appendChild(spanNode);
				cell4.style.textAlign = "left"; // center align the cell
								var iteration = 1;
								var row = tbl.insertRow(1);
								mlastRow=0;
							}
			document.getElementById('birthTblPPL').value=iteration;
			if(mlastRow>=0){
				// create a new cell  --1
				var cell1 = row.insertCell(0);
				var el1=document.createElement("div");
				el1.id="birthMnthYrPP"+iteration;
				el1.name="birthMnthYrPP"+iteration;
				var textNode = document.createTextNode(data.chldMnthYear);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2
				var cell2 = row.insertCell(1);
				var el2=document.createElement("div");
				el2.id="birthDelMthdPP"+iteration;
				el2.name="birthDelMthdPP"+iteration;
				var textNode = document.createTextNode(data.mthdOfDel);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				// create a new cell  --3
				var cell3 = row.insertCell(2);
				var el3=document.createElement("div");
				el3.id="babyGndrPP"+iteration;
				el3.name="babyGndrPP"+iteration;
				var textNode = document.createTextNode(data.babyGender);
				el3.appendChild(textNode);
				cell3.appendChild(el3);
			}
		}
		function getVitalsForPP(epdId,epdType){
			var patId = window.opener.document.getElementById('patientId').value;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getVitalsForPP&episodeId="+epdId+"&episodeType="+epdType+"&patientId="+patId,
				dataType:"json",
				success: function(data){
				//	alert(JSON.stringify(data))
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToVitalsTable(data);
							document.getElementById('vitalsRow').style="display:table-row";
							document.getElementById('genExamRow').style="display:table-row";
						});
					}else{
						document.getElementById('vitalsRow').style="display:none";
						document.getElementById('genExamRow').style="display:none";
					}
				}
			});
		}
		function addRowToVitalsTable(data){
			var tbl = document.getElementById('vitalsTable');
			var cellRowCount	=	0;
			if(data.tempc!="" && document.getElementById("vitTempPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell1 = row.insertCell(parseInt(0));//cellRowCount
				//var xx	=	data.tempc*1.8+32;
				var xx	=	data.tempc;
				//xx = xx+" F";
				//var textNode = document.createTextNode('Temperature'+' :'+xx);
				//document.getElementById("vitTempPP1").innerHTML=Math.round(xx, 3);
				document.getElementById("vitTempPP1").innerHTML=xx+" <sup>0</sup>F";
				document.getElementById("vitTempPP2").innerHTML=xx+" <sup>0</sup>F";
				//cell1.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			
			if(data.heart!="" && document.getElementById("vitPulseRatePP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('Pulse Rate'+' :'+data.heart+ '/Min');
				document.getElementById("vitPulseRatePP1").innerHTML=data.heart+ '/min';
				document.getElementById("vitPulseRatePP2").innerHTML=data.heart+ '/min';
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}

			if(data.resp!="" && document.getElementById("vitRespPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('Resp. Rate'+' :'+data.resp+ "/Min");
				document.getElementById("vitRespPP1").innerHTML=data.resp+ "/min";
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			
			if((data.bps!="" || data.bpd!="") && document.getElementById("vitBpPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('BP'+' :'+data.bps+'/'+data.bpd+ " mmhg");
				document.getElementById("vitBpPP1").innerHTML=data.bps+'/'+data.bpd+ " mmHg";
				document.getElementById("vitBpPP2").innerHTML=data.bps+'/'+data.bpd+ " mmHg";
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			
			if(data.spo!="" && document.getElementById("vitSpo2PP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('SPO2'+' :'+data.spo+"%");
				document.getElementById("vitSpo2PP1").innerHTML=data.spo+"%";
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			
			if(data.weight!="" && document.getElementById("vitWeightPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('Weight'+' :'+data.weight+" Kgs");
				document.getElementById("vitWeightPP1").innerHTML=data.weight+" kgs";
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			
			if(data.height!="" && document.getElementById("vitHeightPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('Height'+' :'+data.height+" Cms");
				document.getElementById("vitHeightPP1").innerHTML=data.height+" cms";
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			
			if(data.bmi!="" && document.getElementById("bmiVitPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('BMI'+' :'+data.bmi);
				document.getElementById("bmiVitPP1").innerHTML=data.bmi;
				document.getElementById("bmiVitPP2").innerHTML=data.bmi;
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			//Added by srikar for vitals
			if(data.pulseRate!="" && document.getElementById("pulseRateVitPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('Pulse Rate'+' :'+data.heart+ '/Min');
				document.getElementById("pulseRateVitPP1").innerHTML=data.pulseRate+ '/min';
				document.getElementById("pulseRateVitPP2").innerHTML=data.pulseRate+ '/min';
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			if(data.cbg!="" && document.getElementById("cbgVitPP1").innerHTML==""){
				//var row = tbl.insertRow(cellRowCount);
				//$(row).addClass('prntNml');
				//var cell2 = row.insertCell(parseInt(0));
				//var textNode = document.createTextNode('Pulse Rate'+' :'+data.heart+ '/Min');
				document.getElementById("cbgVitPP1").innerHTML=data.cbg+ ' mg/dl';
				document.getElementById("cbgVitPP2").innerHTML=data.cbg+ ' mg/dl';
				//cell2.appendChild(textNode);
				//cellRowCount	=	cellRowCount+1;
			}
			//End here
		}
		function getROSForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getROSForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){ 
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(time!=""){
								if(data.signOff=="1"){
									addRowToROSTablePP(data);
								}else{
								addRowToROSTablePP(data);
							}
							}else{
								addRowToROSTablePP(data);
							}
						});
					}else{
						document.getElementById('rosRow').style="display:none";
					}
					if(rosCount==0){
						document.getElementById('rosRow').style="display:none";
					}
				}
			});
		}
		function addRowToROSTablePP(data){
			var tbl = document.getElementById('ros');
			var row = tbl.insertRow(rosCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.width="25%";
			cell1.style.verticalAlign='top';
			var bold = document.createElement("b");
			var textNode = document.createTextNode(data.rosName);
			bold.appendChild(textNode);
			cell1.appendChild(bold);
			
			var cell13 = row.insertCell(1);
			cell13.width="2%";
			cell13.style.verticalAlign='top';
			var bold = document.createElement("b");
			bold.appendChild(document.createTextNode(":"));
			cell13.appendChild(bold);
			
			var cell02 = row.insertCell(2);
			cell02.width="73%";
			cell02.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(data.rosDesc);
			cell02.appendChild(textNode);
			
			rosCount=rosCount+1;
		}
		function getGenExaminationForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getGenExaminationForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				//console.log("General Examination  ===="+ JSON.stringify(data));
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								document.getElementById('genExamRow').style="display:table-row";
								addRowToGenExaminationTablePP(data);
							}else{
								document.getElementById('genExamRow').style="display:table-row";
								addRowToGenExaminationTablePP(data);
							}
						}else{document.getElementById('genExamRow').style="display:table-row";
							addRowToGenExaminationTablePP(data);
						}
					});
				}else{
					document.getElementById('genExamRow').style="display:none";
				}
			}
		  });
		}
		function addRowToGenExaminationTablePP(data){
			var tbl = document.getElementById('genExamination');
			var row = tbl.insertRow(genExamCount);
			$(row).addClass('prntNml');
			var cell01 = row.insertCell(0);
			cell01.width="25%";
			cell01.style.verticalAlign='top';
			var bold = document.createElement("b");
			var textNode = document.createTextNode(data.genExamName);
			bold.appendChild(textNode);
			cell01.appendChild(bold);
			
			var cell13 = row.insertCell(1);
			cell13.width="2%";
			cell13.style.verticalAlign='top';
			var bold = document.createElement("b");
			bold.appendChild(document.createTextNode(":"));
			cell13.appendChild(bold);
			
			var cell1 = row.insertCell(2);
			cell1.width="73%";
			cell1.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(data.genExamDesc);
			cell1.appendChild(textNode);
			
			genExamCount=genExamCount+1;
		}
		function getDiagnosisForPP(epdId,epdType,tatId){
			var time	=	document.getElementById("noteSignOftimePrt").innerHTML;
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getDiagnosisForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){
							$.each(data.Messages, function(i,data){
								if(data.capturedFrom=="" || data.capturedFrom=="ClinicalRecord"){
									if(data.diagType=='Final'){
										if(time!=""){
											if(data.signOff=="1"){
												addRowToFinalDiagnosisTablePP(data);
											}else{
											addRowToFinalDiagnosisTablePP(data);
										}
										}else{
											addRowToFinalDiagnosisTablePP(data);
										}
									}else{
										if(time!=""){
											if(data.signOff=="1"){
												addRowToProvDiagnosisTablePP(data);
											}else{
											addRowToProvDiagnosisTablePP(data);
										}
										}else{
											addRowToProvDiagnosisTablePP(data);
										}
									}
								}
							});
						}else{
							$.each(data.Messages, function(i,data){
								if(data.diagType=='Final'){
									if(time!=""){
										if(data.signOff=="1"){
											addRowToFinalDiagnosisTablePP(data);
										}else{
										addRowToFinalDiagnosisTablePP(data);
									}
									}else{
										addRowToFinalDiagnosisTablePP(data);
									}
								}else{
									if(time!=""){
										if(data.signOff=="1"){
											addRowToProvDiagnosisTablePP(data);
										}else{
										addRowToProvDiagnosisTablePP(data);
									}
									}else{
										addRowToProvDiagnosisTablePP(data);
									}
								}
							});
						}
						
					}
					if(pdCount==0){
						document.getElementById('pdRow').style="display:none";
					}
					if(fdCount==0){
						document.getElementById('fdRow').style="display:none";
					}
					if(pdCount==0 && fdCount==0){
						document.getElementById('impressionRow').style="display:none";
					}
				}
			});
		}
		function addRowToProvDiagnosisTablePP(data){
			var tbl = document.getElementById('pDiagnosis');
			var row = tbl.insertRow(pdCount);
			$(row).addClass('prntNml');
			var cell3 = row.insertCell(0);
			cell3.style.verticalAlign='top';
			cell3.style='text-align:left;white-space: pre-line;';
			var str	=	"";
			if(data.icdId!=""){
				str	=	data.icdId+": ";
			}
			var textNode = document.createTextNode(str+data.diagDesc);
			cell3.appendChild(textNode);
			pdCount=pdCount+1;
		}
		
		function addRowToFinalDiagnosisTablePP(data){
			var tbl = document.getElementById('fDiagnosis');
			var row = tbl.insertRow(fdCount);
			$(row).addClass('prntNml');
			var cell3 = row.insertCell(0);
			cell3.style.verticalAlign='top';
			cell3.style='text-align:left;white-space: pre-line;';
			var str	=	"";
			if(data.icdId!=""){
				str	=	data.icdId+": ";
			}
			var textNode = document.createTextNode(str+data.diagDesc);
			cell3.appendChild(textNode);
			fdCount=fdCount+1;
		}
		//Services
		function getServicesForPP(epdId,epdType,docId,tatId){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getServicesForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						if(epdType=='ipd' || epdType=='emg' || epdType=='dac'){
							$.each(data.Messages, function(i,data){
								if(data.capturedFrom=="ClinicalRecord"){
									addRowToServicesTablePP(data);
								}
							});
						}else{
							$.each(data.Messages, function(i,data){
								addRowToServicesTablePP(data);
							});
						}
					}else{
						document.getElementById('servicesRow').style="display:none";
					}
					if(l<=0){
						document.getElementById('laboratoryRow').style="display:none";
					}
					if(r<=0){
						document.getElementById('radiologyRow').style="display:none";
					}
					if(o<=0){
						document.getElementById('othersRow').style="display:none";
					}
				}
			});
		}
		function addRowToServicesTablePP(data){
			if(data.serMatGrpId=="29"){
				if(l==0){
					labServ = data.serName;
					l=1;
				}else{
					labServ = labServ+"</br>"+data.serName;
				}
				document.getElementById('laboratoryTbl').innerHTML = labServ;
			}else if(data.serMatGrpId=="38"){
				if(r==0){
					radServ = data.serName;
					r=1;
				}else{
					radServ = radServ+"</br>"+data.serName;
				}
				document.getElementById('radiologyTbl').innerHTML = radServ;
			}else{
				if(o==0){
					otherServ = data.serName;
					o=1;
				}else{
					otherServ = otherServ+"</br>"+data.serName;
				}
				document.getElementById('othersTbl').innerHTML = otherServ;
			}
		}
		function getOpdDrugsForPP(epdId,epdType,docId,tatId){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getOpdDrugsForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToOPDDrugsTablePP(data);
						});
					}else{
						document.getElementById('drugsRow').style="display:none";
					} 
				}
			});
		}
		function addRowToOPDDrugsTablePP(data){
			var tbl = document.getElementById('drugsTable');
			var row = tbl.insertRow(drugsCount);
			$(row).addClass('prntNml');
			var str = "";
			
			drugsCount=drugsCount+1;
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(drugsCount+')');
			cell1.appendChild(textNode);
			//Commented by Gopi for showing med insts Mahi.
			/* if(data.opdDrgDosage == "ADVBYDOC"){
				str		=	data.opdDrgName +" "+data.opdDrgDesc;
			}else{ */
				str		=	data.dosesPeriod+" * "+data.opdDrgDuration+" "+data.opdDrgDurationUOM;
				str		=	data.opdDrgName +" * "+str+" "+data.opdDrgDesc;
			/* } */
			
			var cell1 = row.insertCell(1);
			var textNode = document.createTextNode(str);
			cell1.appendChild(textNode);
		}
		function getIpdDrugsForPP(epdId,epdType){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getIpdDrugsForPP&episodeId="+epdId+"&episodeType="+epdType,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToIpdDrugsTablePP(data);
						});
					}else{
						document.getElementById('drugsRow').style="display:none";
					}  
				}
			});
		}
		function addRowToIpdDrugsTablePP(data){
			var tbl = document.getElementById('drugsTable');
			var row = tbl.insertRow(drugsCount);
			var str1 = "";
			$(row).addClass('prntNml');
			
			drugsCount=drugsCount+1;
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(drugsCount+')');
			cell1.appendChild(textNode);
			var str1	=	data.dosesPeriod+" * "+data.ipdDrgDuration+" "+data.ipdDrgDurationUOM;
			str1		=	data.ipdDrgName +" "+str1;
			
			var cell1 = row.insertCell(1);
			var textNode = document.createTextNode(str1);
			cell1.appendChild(textNode);
		}
		function getGenInstructionsForPP(epdId,epdType){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getGenInstructionsForPP&episodeId="+epdId+"&episodeType="+epdType,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToGenInstructTablePP(data);
						});
					}else{
						document.getElementById('genInstRow').style="display:none";
					} 
				}
			});
		}
		function addRowToGenInstructTablePP(data){
			var mlastRow=document.getElementById('genInstTable').rows.length-1;
			var tbl = document.getElementById('genInstTable');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			if(lastRow ==0)
				$(row).addClass('prntHder');
			if(mlastRow==-1) {
				var cell2 = row.insertCell(0);
				var textNode = document.createTextNode('Instruction');
				cell2.appendChild(textNode);
				var cell3 = row.insertCell(1);
				var textNode = document.createTextNode('Interval ( in Hrs)');
				cell3.appendChild(textNode);
				var cell4 = row.insertCell(2);
				var textNode = document.createTextNode('Description');
				cell4.appendChild(textNode);
				var cell5 = row.insertCell(3);
				var textNode = document.createTextNode('Instructed Date');
				cell5.appendChild(textNode);
				var iteration = 1;
				var row = tbl.insertRow(1);
				mlastRow=0;
			}
			if(mlastRow>=0){
				/* if(mlastRow >0){
					var row1 = tbl.insertRow(mlastRow);
					$(row1).addClass('prntNml');
				} */
				// create a new cell  --0 or Index
				var cell1 = row.insertCell(0);
				var el1=document.createElement("div");
				el1.id="genInstPP"+iteration;
				el1.name="genInstPP"+iteration;
				el1.className	=	"prntNml";
				var textNode = document.createTextNode(data.genInst);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				
				// create a new cell  --2  genInstIntrvl
				var cell21 = row.insertCell(1);
				cell21.style='text-align:center;white-space: pre-line;';
				var el21=document.createElement("div");
				el21.id="genInstIntrvlPP"+iteration;
				el21.name="genInstIntrvlPP"+iteration;
				el21.className	=	"prntNml";
				var textNode = document.createTextNode(data.genInstIntrvl);
				el21.appendChild(textNode);
				cell21.appendChild(el21);
				
				var cell2 = row.insertCell(2);
				cell2.style='text-align:left;white-space: pre-line;';
				var el2=document.createElement("div");
				el2.id="genInstDescPP"+iteration;
				el2.name="genInstDescPP"+iteration;
				el2.className	=	"prntNml";
				var textNode = document.createTextNode(data.genInstDesc);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
				// create a new cell  --3
				var cell2 = row.insertCell(3);
				var el2=document.createElement("div");
				el2.id="instDatePP"+iteration;
				el2.name="instDatePP"+iteration;
				el2.className	=	"prntNml";
				var textNode = document.createTextNode(data.genInstStrtDate);
				el2.appendChild(textNode);
				cell2.appendChild(el2);
				
			}
		}
		function getProceduresForPP(epdId,epdType,tatId){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getProceduresForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToProcedureTablePP(data);
						});
					}else{
						document.getElementById('procRow').style="display:none";
					}
				}
			});
		} 
		function addRowToProcedureTablePP(data){
			var tbl = document.getElementById('procTable');
			var row = tbl.insertRow(procCount);
			$(row).addClass('prntNml');
			var cell2 = row.insertCell(0);
			cell2.style.verticalAlign='top';
			cell2.style='text-align:left;white-space: pre-line;';
			var str	=	"";
			if(data.cptCode!=""){
				str	=	data.cptCode+": ";
			}
			var textNode = document.createTextNode(str+data.procDesc);
			cell2.appendChild(textNode);
			
			procCount=procCount+1;
		}
		function getCrossReferenceForPP(epdId,epdType,tatId){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getCrossReferenceForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToReffernceTablePP(data);
						});
					}else{
						document.getElementById('refRow').style="display:none";
					}
				}
			});
		}
		function addRowToReffernceTablePP(data){
			var tbl = document.getElementById('crossReffTable');
			if(reffCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell2 = row1.insertCell(0);
				var textNode = document.createTextNode('From Speciality');
				cell2.appendChild(textNode);
				var cell1 = row1.insertCell(1);
				var textNode = document.createTextNode('From Doctor');
				cell1.appendChild(textNode);
				var cell3 = row1.insertCell(2);
				var textNode = document.createTextNode('To Speciality');
				cell3.appendChild(textNode);
				var cell4 = row1.insertCell(3);
				var textNode = document.createTextNode('To Doctor');
				cell4.appendChild(textNode);
				var cell5 = row1.insertCell(4);
				var textNode = document.createTextNode('Remarks');
				cell5.appendChild(textNode);
				reffCount=1;
			}
			var row = tbl.insertRow(reffCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(data.frmSpeciality);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(data.frmDocName);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode(data.toSpeciality);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(3);
			var textNode = document.createTextNode(data.toDocName);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(4);
			cell2.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(data.reffNotes);
			cell2.appendChild(textNode);
			
			reffCount=reffCount+1;
		}
		function getScheduleDetailsOfPatientPP(patVal,tatId){
			$.ajax({
				type: "POST",
				url: "clinicalRecordAjaxAction.do?dispatch=getAppointmentDetails&patVal="+patVal+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						
						$.each(data.Messages, function(i,small){
							$.each(small, function(property, cheif) {
								if(property=="scheArray"){
									if(cheif.length){
										$.each(cheif, function(s,scheData){
											addRowAppointmentDetailsPP(scheData);
										});	
									}else{
										document.getElementById('appRow').style="display:none";
									}
								}
							});	
						});
					}
				}
			});
		}
		function addRowAppointmentDetailsPP(scheData) {
			var tbl = document.getElementById('appTable');
			if(appointmentCount==0){
				var row1 = tbl.insertRow(0);
				$(row1).addClass('prntHder');
				var cell1 = row1.insertCell(0);
				var textNode1 = document.createTextNode('ScheduleID');
				cell1.appendChild(textNode1);
				var cell2 = row1.insertCell(1);
				var textNode2 = document.createTextNode('PatientId');
				cell2.appendChild(textNode2);
				var cell3 = row1.insertCell(2);
				var textNode3 = document.createTextNode('Schedule Date');
				cell3.appendChild(textNode3);
				var cell4 = row1.insertCell(3);
				var textNode4 = document.createTextNode('From Time');
				cell4.appendChild(textNode4);
				var cell5 = row1.insertCell(4);
				var textNode5 = document.createTextNode('To Time');
				cell5.appendChild(textNode5);
				var cell6 = row1.insertCell(5);
				var textNode6 = document.createTextNode('Doctor Name');
				cell6.appendChild(textNode6);
				appointmentCount=1;
			}
			var row = tbl.insertRow(appointmentCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(scheData.scheId);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(scheData.PatId);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(2);
			var textNode = document.createTextNode(scheData.scheDate);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(3);
			var textNode = document.createTextNode(scheData.scFromtime);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(4);
			var textNode = document.createTextNode(scheData.scTotime);
			cell2.appendChild(textNode);
			
			var cell2 = row.insertCell(5);
			var textNode = document.createTextNode(scheData.docName);
			cell2.appendChild(textNode);
			
			appointmentCount=appointmentCount+1;
		}
		function getPhysicianAdviceForPP(epdId,epdType,docId,tatId){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getPhysicianAdviceForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){ console.log(JSON.stringify(data));
						let remarks = data.remarks.replace(/\t/g, "").trim(); 
						if(data.advice!=""  && remarks!=null){
								document.getElementById('phyAdviceRow').style="table-row"; 
								addRowToPhysicianAdvTablePP(data);
							} if(data.isAdmAdvice==1 && data.admissionAdvice != null && data.admissionAdvice!='' && epdType!='ipd'){
								document.getElementById('admissionAdviceRow').style="table-row";
								addRowToAdmissionAdviceTablePP(data);
							}else{document.getElementById('admissionAdviceRow').style="display:none";}   // added for check the medical leave / by Anilkumar
							if(data.MedicalLeaveFlag==1){ 
							document.getElementById('MedicalLeaveRow').style="table-row";
							addRowToMedicalLeaveRecommendationsPP(data);
						}else if(data.MedicalLeaveFlag==0){ 
							document.getElementById('MedicalLeaveRow').style="table-row";
							addRowToMedicalLeaveRecommendationsPP(data);
						}else{}
						});
					}else{
						document.getElementById('phyAdviceRow').style="display:none";
						document.getElementById('admissionAdviceRow').style="display:none";
						document.getElementById('MedicalLeaveRow').style="display:none";
					}
				}
			});
		} 
function addRowToPhysicianAdvTablePP(data) { 
    var epdType1 = window.opener.document.getElementById('episodeType').value;
    var tbl = document.getElementById('phyAdviceTable');
    var recommandationsDate = "";  

    if (Array.isArray(data.remarks)) {
        // Sort the remarks in descending order before joining
        recommandationsDate = data.remarks.sort((a, b) => {
            return b - a;  // This sorts numerically in descending order
        }).join('\n');  // Join the sorted array with newlines
    } else {
        recommandationsDate = data.remarks;
    }
    var row = tbl.insertRow(0);  
    $(row).addClass('prntNml');
    var cell1 = row.insertCell(0);
    cell1.style.verticalAlign = 'top';
    cell1.style.textAlign = 'left';
    cell1.style.whiteSpace = 'pre-line';  

    var textNode = document.createTextNode(recommandationsDate);
    cell1.appendChild(textNode);
    
    physicianAdvCount = 1;  
}
		//Admission advice
		function addRowToAdmissionAdviceTablePP(data){//  alert("test ");
			var tbl = document.getElementById('admissionAdviceTable');
			var row = tbl.insertRow(admissionAdvCount);
			$(row).addClass('prntNml');
			var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			cell1.style='text-align:left;white-space: pre-line;';
            if (data.admissionAdvice != null) {
			var textNode = document.createTextNode(data.admissionAdvice);
				cell1.appendChild(textNode);
			} 
			admissionAdvCount=admissionAdvCount+1;
		}
				function addRowToMedicalLeaveRecommendationsPP(data) { // alert("---");
					var tbl = document.getElementById('MedicalLeaveTable');
					while (tbl.rows.length > 0) {
						tbl.deleteRow(0);
					}
					medicalLeaveCount = 0;
					var row = tbl.insertRow(medicalLeaveCount);
					$(row).addClass('prntNml');
					var cell1 = row.insertCell(0);
					cell1.style.verticalAlign = 'top';
					cell1.style = 'text-align:left;white-space: pre-line;';//alert("----"+data.NumberOfDays);
					if (data.NumberOfDays != null && data.NumberOfDays!=0 ) {
					var textNode = document.createTextNode("Yes, number of Days: " + data.NumberOfDays);
					var textElement = document.createElement("div");
					textElement.appendChild(textNode);
					textElement.style.marginTop = "0.2em";						
					cell1.appendChild(textElement);
					} else {
						document.getElementById('MedicalLeaveRow').style = "display:none";
					}
				medicalLeaveCount = medicalLeaveCount + 1;
				}

		
		function getPendingInvestigationForPP(epdId,epdType,docId,tatId){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getPendingInvestigationForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							addRowToPendingInvestigationTablePP(data);
						});
					}else{
						document.getElementById('pendingInvestRow').style="display:none";
					}
				}
			});
		}
		function addRowToPendingInvestigationTablePP(data){
			var tbl = document.getElementById('pendingInvestTable');
			var row = tbl.insertRow(pendingInvestCount);
			$(row).addClass('prntNml');
			var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			cell1.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(data.PendingInvestigations);
			cell1.appendChild(textNode);
			pendingInvestCount=pendingInvestCount+1;
		}
		function getFollowUpAdviceForPP(epdId,epdType,docId,tatId){
			$.ajax({
				type: "POST",
				url: "ajaxAction.do?dispatch=getFollowUpAdviceForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
				dataType:"json",
				success: function(data){
					if(data.Messages.length){
						$.each(data.Messages, function(i,data){
							if(data.followupAdvice==""){
								if(data.nextAppointmentDate!=""){
									addRowToNextAppointmentDateTablePP(data);
									document.getElementById('followUPAdviceRow').style="display:none";
								}
							}else{
								document.getElementById('followUPAdviceRow').style="display";
								addRowToFollowUpAdviceTablePP(data);
							}
						});
						if(nextAppointmentCount==0){
							document.getElementById('nextAppRow').style="display:none";
						}
					}else{
						document.getElementById('followUPAdviceRow').style="display:none";
						document.getElementById('nextAppRow').style="display:none";
					}
				}
			});
		}
		
		function addRowToNextAppointmentDateTablePP(data){
		//	if(appointmentCount==0){
				document.getElementById('nextAppointmentDate').innerHTML	=	data.nextAppointmentDate;
				nextAppointmentCount	=	nextAppointmentCount+1;
		//	}
			
		}
		
		function addRowToFollowUpAdviceTablePP(data){
			var tbl = document.getElementById('followupAdivceTable');
			var row = tbl.insertRow(followupAdviceCount);
			$(row).addClass('prntNml');
			
			var cell1 = row.insertCell(0);
			cell1.style.verticalAlign='top';
			cell1.style='text-align:left;white-space: pre-line;';
			var textNode = document.createTextNode(data.followupAdvice);
			cell1.appendChild(textNode);
			
			followupAdviceCount=followupAdviceCount+1;
		}
		$('#print').live('click', function (event) {
			$('#print').hide();
			window.print();
		});
		//Disable the Print Button when user click Ctrl+P
		jQuery(document).bind("keyup keydown", function(e){
			if(e.ctrlKey && e.keyCode == 80){
				$('#print').hide();
			}
		});
	</script>
	<style>
	.addressprint{
		
	}
	</style>
	</head>
	<body onload="onLoad()">
		<div id="content">            
            <div id="wrapper1">
				<form>
					<table  style="border:0px solid #000;" width="100%" >
						<thead  align="left" style="display: table-header-group">
							<tr>
								<th width="100%" colspan="1">
									<table width="100%">
										<tr>
											<td><div align="left" id="innerOpdDiv">
											<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  /></td>
											
										</tr>
                                    </table>
									<table style="border:2px solid #000; font-size:12px; margin-bottom:10px;" align="right" width="100%" border="0" cellspacing="0" cellpadding="4" >
										<tr >
											<td width="14%" ><b>Patient ID</b></td>
											<td width="1%" >:</td>
											<td><label id="patientId">-</label></td>
											
											<td width="16%" ><b>Patient Name</b></td>
											<td width="1%" >:</td>
											<td><label id="patientName">-</label></td>
										</tr>
										<tr >	
											<td><b>Age/Gender</b></td>
											<td>:</td>
											<td><label id="age">-</label> / <label id="gender">-</label></td>
											
											<td><b>Encounter ID</b></td>
											<td>:</td>
											<td><label id="episodeId">-</label></td>
										</tr>
										<tr >	
											<td><b>Speciality</b></td>
											<td>:</td>
											<td><label id="attndDocDept"></b></label></td>
											<!-- <td><b>Attending Doctor</b></td> -->
											<td><strong><label id="attendingDoctorLbl">Consultant</label></strong></td>
											<td>:</td>
											<td><label id="attndDoc"></label></td>
										</tr>
										<tr >	
											<td><b>Phone No</b></td>
											<td>:</td>
											<td><label id="phoneNo"></b></label></td>
											<td><strong><label>Category</label></strong></td>
											<td>:</td>
											<td><label id="category"></label></td>
										</tr>
										<tr >	
											<td><strong><label id="admsnDateTilte">Admission Date</label></strong></td>
											<td>:</td>
											<td><label id="admsnDate">-</label></td>
											<td><strong><label id="dischargeDateTilte">Discharge Date</label></strong></td>
											<td id="dischargeDateColaon">:</td>
											<td><label id="dischargeDate">-</label></td>
										</tr>
									</table>
								</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td width="100%" colSpan="1">
									 <table id="" style="border:1px solid #000;font-size:10px; margin-top:5px; margin-bottom:5px;"  style='display:none' width="100%" border="0" cellspacing="0" cellpadding="2" >
										<tr style='display:none' >
											<td  width="8%"><b>Vitals</b></td>
											<td width="1%">:</td>
											<td width="50%" >
												PR : <label id="vitPulseRatePP1" ></label>; &nbsp;
												BP : <label id="vitBpPP1" ></label>; &nbsp;
												BMI : <label id="bmiVitPP1" ></label>; &nbsp;
												Temp : <label id="vitTempPP1" ></label>;
												Pulse Rate : <label id="pulseRateVitPP1" ></label>;
												CBG : <label id="cbgVitPP1" ></label>;
											</td>
											<td  width="10%"><b>Pain Score</b></td>
											<td width="1%">:</td>
											<td><label id="painScoreLbl"></b></label></td>
										</tr>
										<tr style='display:none' >
											<td  width="8%"><b>Allergies</b></td>
											<td width="1%">:</td>
											<td colSpan="4"><label id="allergiesLbl"></b></label></td>
											
										</tr>
									</table> 
									<table width="100%" cellpadding="0" cellspacing="12">
										<tr>
											<td align="center">
												<u><h3 id="mainTitle">Clinical Record</h3> </u>   
											</td>
										</tr>
										<tr id="ccRow" ">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend valign="top">Chief complaints</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<div id ="chief" class="prntNml" style="white-space: pre-line;width:100%;" ></div>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="ccLevelRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend valign="top">Chief complaints</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<!--<div id ="levelWiseChief" class="prntNml" style="white-space: pre-line;width:100%;" ></div>-->
															<table id ="levelWiseChief" class="prntNml" style="white-space: pre-line;width:100%;"></table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="illRow"> 
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>History Of Presenting Illness</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<div id ="presentIllness" class="prntNml" style="white-space: pre-line;width:100%;" >
															</div>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="painScoreRow"> 
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Pain Score</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<div id ="painScore1" class="prntNml" style="white-space: pre-line;width:100%;" >
															</div>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="examinationRow"> 
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Examination</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<!--<div id ="examination" class="prntNml" style="white-space: pre-line;width:100%;" ></div>-->
															<table id ="examination" class="prntNml" style="white-space: pre-line;width:100%;" ></table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="allergiesRow" style="display:none">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Allergies</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<div id ="allergies" class="prntNml" style="white-space: pre-line;width:100%;">
															</div>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										
										<tr id="medicalRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Past Medical History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<div id ="medical" class="prntNml" style="white-space: pre-line;width:100%;">
															</div>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="surgRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Past Surgical History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<div id ="surgical" class="prntNml" style="white-space: pre-line;width:100%;">
															</div>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="immunRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Immunizations</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<div id ="immunTbl" class="prntNml" style="white-space: pre-line;width:100%;">
															</div>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="famRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Family History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="fHistory" class="prntNml" style="white-space: pre-line;width:100%;">
																<tr width="100%">
																	<td id ="fHistoryData"></td>
																</tr>
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="persRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Social History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="pHistory" class="prntNml" style="white-space: pre-line;width:100%;">
																<tr width="100%">
																	<td id ="pHistoryData"></td>
																</tr>
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="coMorbidRow" style="display:none">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Co-Morbid History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="coMrbdHistory" class="prntNml" style="white-space: pre-line;width:100%;">
																<tr width="100%">
																	<td id ="coMrbdHistoryData"></td>
																</tr>
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="medRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Medication History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="medctnHistory" class="prntNml" style="white-space: pre-line;width:100%;">
																<tr width="100%">
																	<td id ="medctnHistoryData"></td>
																</tr>
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="occupRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Occupational History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<div id ="oHistory" class="prntNml" style="white-space: pre-line;width:100%;">
															</div>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="menstRow">
											<td>
												<table width="100%" id="normalMenstrualTbl" >
													<tr>
														<td valign="top" width="100%">
															<fieldset class="step"> <legend>Menstrual History</legend> </fieldset>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="menstrualTblPP"  style="border-spacing:0px;" width="100%">
															</table>	
															 <input  name="menstrualTblPPL" id="menstrualTblPPL" style='display:none'  />
														</td>
													</tr>
												</table>
												<table width="100%" id="othersMenstrualTbl" >
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Menstrual History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<div id ="othersMenstrualTblPP" class="prntNml" style="white-space: pre-line;width:100%;">
															</div>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="obsRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="100%" id="normalObstetricTbl" >
															<fieldset class="step"> <legend>Obstetric History</legend> </fieldset>
														</td>
													</tr>
													<tr>
														<td><table class="odd" class="prntNml" id="obstetricTblPP" border="0" width="100%">
														  </table>
														  <input type="hidden" name="obstetricTblPPL" id="obstetricTblPPL" />
														</td>
														<td>
															<table id ="obstHistory" style="border-spacing:0px;" width="100%">
															</table>	
														</td>
													</tr>
												</table>
												<table width="100%" id="othersObstetricTbl" >
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Obstetric History</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<div id ="othersObstHistory" class="prntNml" style="white-space: pre-line;width:100%;">
															</div>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="childRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="100%">
															<fieldset class="step"> <legend>Child Birth History</legend> </fieldset>
														</td>
													</tr>
													<tr>
														
															<td><table   id="birthTblPP" style="border-spacing:0px;" width="100%">
															  </table>
															  <input type="hidden" name="birthTblPPL" id="birthTblPPL" />
															</td>
															 <table id ="birthHistory"  class="prntNml" width="100%">
															</table>	
														
													</tr>
												</table>
											</td>
										</tr>
										
										<tr id="rosRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Review Of System</legend> </fieldset>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="ros" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										
										<tr id="genExamRow" style="display:none">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Physical Examination</legend> </fieldset>
														</td>
													</tr>
													<tr id="vitalsRow">
														<td>
															<table width="100%">
																<tr>
																	<td valign="top" width="25%" style="font-size: 13px;"><b>Vitals</b></td>
																	<td width="2%" valign="top" style="font-size: 12px;"><b>:</b></td>
																	<td width="73%">
																		<table id ="vitalsTable" style="border-spacing:0px;" width="100%">
																		    <tr class="prntNml"><td>Pulse Rate : <label id="pulseRateVitPP2" ></label></td></tr>
																			<tr class="prntNml"><td>Temperature : <label id="vitTempPP2" ></label></td></tr>
																			<tr class="prntNml"><td>Heart Rate : <label id="vitPulseRatePP2" ></label></td></tr>
																			<tr class="prntNml"><td>Resp. Rate : <label id="vitRespPP1" ></label></td></tr>
																			<tr class="prntNml"><td>BP : <label id="vitBpPP2" ></label></td></tr>
																			<tr class="prntNml"><td>SPO2 : <label id="vitSpo2PP1" ></label></td></tr>
																			<tr class="prntNml"><td>Weight : <label id="vitWeightPP1" ></label></td></tr>
																			<tr class="prntNml"><td>Height : <label id="vitHeightPP1" ></label></td></tr>
																			<tr class="prntNml"><td>BMI : <label id="bmiVitPP2" ></label></td></tr>
																			<tr class="prntNml"><td>CBG : <label id="cbgVitPP2" ></label></td></tr>
																		</table>
																		<!-- <label id="vitTempPP1" style="display:none"></label><label id="vitPulseRatePP1" style="display:none"></label>
																		<label id="vitRespPP1" style="display:none"></label><label id="vitBpPP1" style="display:none"></label>
																		<label id="vitSpo2PP1" style="display:none"></label><label id="vitWeightPP1" style="display:none"></label>
																		<label id="vitHeightPP1" style="display:none"></label><label id="bmiVitPP1" style="display:none"></label> -->
																	</td>
																</tr>
															</table>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="genExamination" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="impressionRow">
											<td valign="top" width="25%">
												<fieldset class="step"> <legend>Impressions</legend> </fieldset>
											</td>
										</tr>
										<tr id="pdRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%" style="font-size: 13px;" ><b>Provisional Diagnosis</b>
															
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="pDiagnosis" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="fdRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%" style="font-size: 13px;"><b>Final Diagnosis</b>
															
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="fDiagnosis" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="servicesRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Plan Of Care</legend> </fieldset>
														</td>
													</tr>													
													<tr id="laboratoryRow">
														<td valign="top" width="25%">
															<fieldset class="step"> <legend valign="top">Laboratory</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="80%">
															<div id ="laboratoryTbl" class="prntNml" style="white-space: pre-line;width:100%;" ></div>
														</td>
													</tr>
																										
													<tr id="radiologyRow">
														<td valign="top" style="font-size: 12px;"><b>Radiology</b></td>
														<td width="2%" ><b>:</b></td>
														<td width="73%" ><div id ="radiologyTbl" class="prntNml" style="white-space: pre-line;width:100%;" ></div></td>
													</tr>
													<tr id="othersRow" >
														<td valign="top" style="font-size: 12px;"><b>Others</b></td>
														<td width="2%" ><b>:</b></td>
														<td width="73%" ><div id ="othersTbl" class="prntNml" style="white-space: pre-line;width:100%;"></div></td>
													</tr>
													<!-- <tr>
														<td>
															<table id ="serviceTable" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr> -->
												</table>
											</td>
										</tr>
										<tr id="drugsRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Medications</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="drugsTable" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<!--<tr id="dietRow">
											<td>
												<fieldset class="step"> <legend>Diet</legend> </fieldset>
											</td>
										</tr>
										<tr>
											<td>
												<table id ="dietTable" style="border-spacing: 0px;">
												</table>
											</td>
										</tr>-->
										<tr id="genInstRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top">
															<fieldset class="step"> <legend>General Instruction</legend> </fieldset>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="genInstTable" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="procRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Record Procedure</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="procTable" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="MedicalLeaveRow" style="display:none">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%" class="spaced-td" >
															<fieldset class="step"> <legend>Medical Leave Recommendations</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="MedicalLeaveTable" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="phyAdviceRow" style="display:none">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Recommendations</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="phyAdviceTable" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="admissionAdviceRow" style="display:none">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Advice Admission</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="admissionAdviceTable" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="pendingInvestRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Pending Investigation</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="pendingInvestTable" style="border-spacing:0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										
										<tr id="refRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top">
															<fieldset class="step"> <legend>Referral</legend> </fieldset>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="crossReffTable" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="appRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top">
															<fieldset class="step"> <legend>Follow Up Date</legend> </fieldset>
														</td>
													</tr>
													<tr>
														<td>
															<table id ="appTable" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="nextAppRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Next Appointment Date</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<label id ="nextAppointmentDate" style=" font-size:13px;"></label>
														</td>
													</tr>
												</table>
											</td>
										</tr>
										<tr id="followUPAdviceRow">
											<td>
												<table width="100%">
													<tr>
														<td valign="top" width="25%">
															<fieldset class="step"> <legend>Follow Up Advice</legend> </fieldset>
														</td>
														<td width="2%" valign="top" ><b>:</b></td>
														<td width="73%">
															<table id ="followupAdivceTable" style="border-spacing: 0px;" width="100%">
															</table>
														</td>
													</tr>
												</table>
											</td>
										</tr>

										
										<tr class="prntSign">
											<td style=" padding:0px 5px; font-size:13px; margin-top:-3px;">
												<i>This document is electronically signed by <label id="attndDoc1"></label></i>
											</td>
										</tr>
										<tr align="right">
											<td>
												<table width="100%">
													<tr>
														<td id="noteSignOfUserPrt" align="right" width="80%"></td>
														<td id="noteSignOftimePrt" align="right"></td>
													</tr>
												</table>
											</td>
										</tr>
										<tr>
											<td align="right"><input type="button" id="print" name="print" value="Print" /></td>
										</tr>
									</table>
								</td>
							</tr>
						</tbody>
						<!-- <tfoot>
							<tr><td width="100%" colspan="3">
							<table width="100%"><tr><td><img src="images/chlstamp.jpeg" height="auto" width="90px" align="right"  style="margin: 5px;"/></table></tr></td>
							</td></tr>
						</tfoot>-->
					</table>	
					
				</form>
				
			</div>
		</div>
</html> 
	</body>
