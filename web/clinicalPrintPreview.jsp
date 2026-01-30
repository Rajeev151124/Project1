
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.PermanentAddressTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="com.google.gson.JsonArray"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
<jsp:useBean id="perForm" class="com.cgsl.neura.bean.PermanentAddressTbl" scope="page" />
	<head>
		<style>
			 fieldset{border:none;font-weight:bold;}
			 td {font-size:10pt;font-family:tahoma;padding:3px;}
			.ui-autocomplete-loading {
				background: white url('images/waitloader.gif') right center no-repeat;
			}
			#wrapper1 {
				background-color: #fff;
				border: 2px solid #ffffff;
				border-radius: 10px;
				box-shadow: 0 0 3px #aaaaaa;
				height: auto;
				min-height:100%;
				width: 100%;
			}
			
		</style>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css">
		
		<script src="autocompleteManager/cgslJquery.js"></script>    
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.sidr.min.js"></script>
		
		<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
		<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
		<script language="javaScript" type="text/javascript" src="js/dynamicNote.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
			
			function openPrintPage(){
				//var left 		= 	(screen.width/2)-(w/2)+85;
				//var top 		= 	(screen.height/2)-(h/2)-32;
				window.open('clinicalPrint.jsp','Clinical Record','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450');
			}
				
			window.onload = function() {
				
				document.getElementById('patientIdPP').innerHTML = window.opener.document.getElementById('patientId').value;
				document.getElementById('episodeId').innerHTML = window.opener.document.getElementById('episodeId').value;
				document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patName').innerHTML;
				document.getElementById('age').innerHTML = window.opener.document.getElementById('years').innerHTML;
				document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
				document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('doctor').innerHTML;
				document.getElementById('speciality').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
				document.getElementById('noteSignOfUser').innerHTML = window.opener.document.getElementById('signOfUser').value;
				document.getElementById('noteSignOftime').innerHTML = window.opener.document.getElementById('signOftime').value;
				var epType	=	window.opener.document.getElementById('episodeType').value;
				if(epType=='opd' || epType=='hlck' || epType=='proc' || epType=='tc'){
					document.getElementById('admsnDateTilte').innerHTML =	'Date Of Visit:';
					document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
					//document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
                    document.getElementById('dischargedateTitle').style.display = 'none';
					document.getElementById('dischareDatescmicolan').style.display = 'none';
					document.getElementById('dischargeDate').style.display = 'none';
				}else{
					document.getElementById('admsnDateTilte').innerHTML =	'Admission Date:';
					document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
					document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
				}
				
				var epdId=window.opener.document.getElementById('episodeId').value;
				var epdType=window.opener.document.getElementById('episodeType').value;
				var patId=window.opener.document.getElementById('patientId').value;
				var tatId="";
				var windTatId	=	'<%=request.getParameter("tatId")%>'
				if(windTatId!=null && windTatId!=""){
					tatId		=	windTatId;
				}else{
					tatId		=	window.opener.document.getElementById('tatId').value;
				}
				var docId=window.opener.document.getElementById('consDoctorId').value;
				
				//For Print Preview page
				document.getElementById("patientID").value=window.opener.document.getElementById('patientId').value;
				document.getElementById("episodeID").value=window.opener.document.getElementById('episodeId').value;
				document.getElementById("episodeType").value=window.opener.document.getElementById('episodeType').value;
				document.getElementById("patNamePP").value=window.opener.document.getElementById('patName').innerHTML;
				document.getElementById("patGenderPP").value=window.opener.document.getElementById('gender').innerHTML;
				document.getElementById("patAgePP").value=window.opener.document.getElementById('years').innerHTML;
				if (window.opener && window.opener.document) {
					var phoneNoElement = window.opener.document.getElementById('phoneNo');
					var categoryElement = window.opener.document.getElementById('payrCategory');
					if (phoneNoElement && phoneNoElement.value) {
						document.getElementById('phoneNo').value = phoneNoElement.value;
					} else {
						console.log("Element with id 'phoneNo' not found in opener document or it has no value.");
					}
					if (categoryElement && categoryElement.value) {
						document.getElementById("payrCategory").value = categoryElement.value;
					} else {
						console.log("Element with id 'payrCategory' not found in opener document or it has no value.");
					}
				} else {
					console.log("window.opener or window.opener.document is null.");
				}
				document.getElementById("patAttndDocPP").value=window.opener.document.getElementById('doctor').innerHTML;
				document.getElementById('speciality').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
				document.getElementById('admissionDateTime').value = window.opener.document.getElementById('admissionDateTime').value;
				document.getElementById('dischargeDateTime').value = window.opener.document.getElementById('dischargeDateTime').value;
				
				document.getElementById('noteSignOfUser1').value = window.opener.document.getElementById('signOfUser').value;
				document.getElementById('noteSignOftime1').value = window.opener.document.getElementById('signOftime').value;
				
				if(document.getElementById("ccTblPPL").value>0){
					$("#ccTblPP tr").remove();
					document.getElementById("ccTblPPL").value=0;
				}if(document.getElementById("presentIllnessTblPPL").value>0){
					$("#presentIllnessTblPP tr").remove();
					document.getElementById("presentIllnessTblPPL").value=0;
				}if(document.getElementById("painScoreTblPPL").value>0){
					$("#painScoreTblPP tr").remove();
					document.getElementById("painScoreTblPPL").value=0;
					
					

				}if(document.getElementById("surgHistTblPPL").value>0){
					$("#surgHistTblPP tr").remove();
					document.getElementById("surgHistTblPPL").value=0;
				}if(document.getElementById("immunizationTblPPL").value>0){
					$("#immunizationTblPP tr").remove();
					document.getElementById("immunizationTblPPL").value=0;
				}if(document.getElementById("famHistTblPPL").value>0){
					$("#famHistTblPP tr").remove();
					document.getElementById("famHistTblPPL").value=0;
				}if(document.getElementById("persHistTblPPL").value>0){
					$("#persHistTblPP tr").remove();
					document.getElementById("persHistTblPPL").value=0;
				}/*if(document.getElementById("coMorbidTblPPL").value>0){
					$("#coMorbidTblPP tr").remove();
					document.getElementById("coMorbidTblPPL").value=0;
				}*/if(document.getElementById("medicationTblPPL").value>0){
					$("#medicationTblPP tr").remove();
					document.getElementById("medicationTblPPL").value=0;
				}if(document.getElementById("occupationalTblPPL").value>0){
					$("#occupationalTblPP tr").remove();
					document.getElementById("occupationalTblPPL").value=0;
				}if(document.getElementById("obstetricTblPPL").value>0){
					$("#obstetricTblPP tr").remove();
					document.getElementById("obstetricTblPPL").value=0;
				}if(document.getElementById("menstrualTblPPL").value>0){
					$("#menstrualTblPP tr").remove();
					document.getElementById("menstrualTblPPL").value=0;
				}if(document.getElementById("birthTblPPL").value>0){
					$("#birthTblPP tr").remove();
					document.getElementById("birthTblPPL").value=0;
				}if(document.getElementById("vitalsTblPPL").value>0){
					$("#vitalsTblPP tr").remove();
					document.getElementById("vitalsTblPPL").value=0;
				}if(document.getElementById("rosTblPPL").value>0){
					$("#rosTblPP tr").remove();
					document.getElementById("rosTblPPL").value=0;
				}if(document.getElementById("genExamTblPPL").value>0){
					$("#genExamTblPP tr").remove();
					document.getElementById("genExamTblPPL").value=0;
				}if(document.getElementById("finalDiagnosisTblPPL").value>0){
					$("#finalDiagnosisTblPP tr").remove();
					document.getElementById("finalDiagnosisTblPPL").value=0;
				}if(document.getElementById("provDiagnosisTblPPL").value>0){
					$("#provDiagnosisTblPP tr").remove();
					document.getElementById("provDiagnosisTblPPL").value=0;
				}if(document.getElementById("dietTblPPL").value>0){
					$("#dietTblPP tr").remove();
					document.getElementById("dietTblPPL").value=0;
				}if(document.getElementById("drugsTblPPL").value>0){
					$("#drugsTblPP tr").remove();
					document.getElementById("drugsTblPPL").value=0;
				}if(document.getElementById("servicesTblPPL").value>0){
					$("#servicesTblPP tr").remove();
					document.getElementById("servicesTblPPL").value=0;
				}if(document.getElementById("genInstTblPPL").value>0){
					$("#genInstTblPP tr").remove();
					document.getElementById("genInstTblPPL").value=0;
				}if(document.getElementById("procTblPPL").value>0){
					$("#procTblPP tr").remove();
					document.getElementById("procTblPPL").value=0;
				}if(document.getElementById("reffTblPPL").value>0){
					$("#reffTblPP tr").remove();
					document.getElementById("reffTblPPL").value=0;
				}if(document.getElementById("adviceTblPPL").value>0){
					$("#adviceTblPP tr").remove();
					document.getElementById("adviceTblPPL").value=0;
				}if(document.getElementById("adviceAdmissionTblPPL").value>0){
					$("#adviceAdmissionTblPP tr").remove();
					document.getElementById("adviceAdmissionTblPPL").value=0;
				}if(document.getElementById("pendingIvestigationsTblPPL").value>0){
					$("#pendingIvestigationsTblPP tr").remove();
					document.getElementById("pendingIvestigationsTblPPL").value=0;
				}if(document.getElementById("followupAdviceTblPPL").value>0){
					$("#followupAdviceTblPP tr").remove();
					document.getElementById("followupAdviceTblPPL").value=0;
				}if(document.getElementById("nextAppointmentTableLengthPP").value>0){
					$("#nextAppointmentTablePP tr").remove();
					document.getElementById("nextAppointmentTableLengthPP").value=0;
				}if(document.getElementById("MedicalLeaveRecommendationsPPL").value>0){
					$("#MedicalLeaveRecommendationsPP tr").remove();
					document.getElementById("MedicalLeaveRecommendationsPPL").value=0;
					}
				
				
				$.ajax({
					type: "get",
					url: "clinicalRecordAjaxAction.do?dispatch=getSignOffTime&episodeId="+epdId+"&tatId="+tatId,
					dataType:"json",
					success: function(data){
						if(data.doctorDetails.length){
							$.each(data.doctorDetails, function(i,data){
								if(windTatId!=null || windTatId!="" || document.getElementById("noteSignOftime1").value=="" || document.getElementById("noteSignOfUser1").value==""){
									document.getElementById("noteSignOftime1").value	=	data.signOffDate;
									document.getElementById("noteSignOfUser1").value	=	data.userName+"-"+data.doctorFullName;
								}
								if(data.tatDoctorFullName!=""){
									document.getElementById('attendingDoctorLbl').innerHTML =	'Consulting Doctor';
									document.getElementById('attndDoc').innerHTML = data.tatDoctorFullName;
									document.getElementById('speciality').innerHTML = data.tatDocDeptDesc;
									
								}
							});
						}
						getChiefComplaintsForPP(epdId,epdType,tatId);
						getLevelWiseChiefComplaintsForPP(epdId,epdType,tatId);
						//getPatHistPresentIllnessForPP(epdId,epdType,tatId);
						//getPatPainScoreForPP(epdId,epdType,tatId);
						getLevelWiseExaminationsForPP(epdId,epdType,tatId);
						getPatAllergiesForPP(epdId,epdType);//getPatAllergiesForPP(epdId,epdType,tatId);
						getSurgicalHistoryForPP(epdId,epdType,tatId);
						getImmunizationForPP(epdId,epdType,tatId);
						getFamilyHistoryForPP(epdId,epdType,tatId);
						getPersonalHistoryForPP(epdId,epdType,tatId);
						//getCoMorbidForPP(epdId,epdType);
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
						getOpdDrugsForPP(epdId,epdType,docId,tatId);
						getIpdDrugsForPP(epdId,epdType,tatId);
						getDietForPP(epdId,epdType);
						getGenInstructionsForPP(epdId,epdType);
						getProceduresForPP(epdId,epdType,tatId);
						getCrossReferenceForPP(epdId,epdType,tatId);
						getScheduleDetailsOfPatientPP(patId,tatId);
						getPhysicianAdviceForPP(epdId,epdType,docId,tatId);
						getPendingInvestigationForPP(epdId,epdType,docId,tatId);
						getFollowUpAdviceForPP(epdId,epdType,docId,tatId);
					}
				});
			}
			
			
			function getChiefComplaintsForPP(epdId,epdType,tatId){
				var time	=	document.getElementById("noteSignOftime1").value;
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getChiefComplaintsForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
					dataType:"json", 
					success: function(data){  console.log(JSON.stringify(data));
					if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								if(time!=""){  
									if(data.signOff=="1" && data.chiefComplaintDesc!='Others' ){
									addRowToChiefComplaintPP(data);
									document.getElementById('ccRowPP').style="display"
									}else if(data.chiefComplaintDesc!='Others'){ 
										addRowToChiefComplaintPP(data);
										document.getElementById('ccRowPP').style="display"
									}
								}else if(data.chiefComplaintDesc!='Others') {
									addRowToChiefComplaintPP(data);
									document.getElementById('ccRowPP').style="display"
								}
							});
						}else{ //alert("test ");
							document.getElementById('ccRowPP').style="display:none";
						}
					}
				});
				
			}
			
			function addRowToChiefComplaintPP(data){
				var mlastRow=document.getElementById('ccTblPP').rows.length-1;
				var tbl = document.getElementById('ccTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Chief Complaint');
					cell2.appendChild(textNode);
					var cell5 = row.insertCell(2);
					var textNode = document.createTextNode('Description');
					cell5.appendChild(textNode);
					var cell51 = row.insertCell(3);
					var textNode = document.createTextNode('Generated By');
					cell51.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('ccTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'ccCheckPP' + iteration;
					el0.id 		= 	'ccCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="ccNamePP"+iteration;
					el1.name="ccNamePP"+iteration;
					if(data.ccName==''){
						var textNode = document.createTextNode('Others');
						el1.appendChild(textNode);
					}else{
						var textNode = document.createTextNode(data.ccName);
						el1.appendChild(textNode);
					}
					cell1.appendChild(el1);
					// create a new cell   --2
					var cell2 = row.insertCell(2);
					cell2.style='text-align:left;white-space: pre-line;';
					var el2=document.createElement("div");
					el2.id="ccDescPP"+iteration;
					el2.name="ccDescPP"+iteration;
					var textNode = document.createTextNode(data.ccDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					// create a new cell   --3
					var cell21 = row.insertCell(3);
					var el21=document.createElement("div");
					el21.id="ccUserPP"+iteration;
					el21.name="ccUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el21.appendChild(textNode);
					cell21.appendChild(el21);
				}
			}
			
			
		// added  anil kumar for fetching the data which have saved from op note.
		function getLevelWiseChiefComplaintsForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getLevelWiseChiefComplaintsForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(data.isLevel1Check=="1"){
							if(time!=""){
								if(data.signOff=="1"){document.getElementById('ccRowPP').style="display:table-row";
									addLevelWiseRowToChiefComplaintPP(data);
								}else{document.getElementById('ccRowPP').style="display:table-row";
								addLevelWiseRowToChiefComplaintPP(data);
							}
							}else{document.getElementById('ccRowPP').style="display:table-row";
								addLevelWiseRowToChiefComplaintPP(data);
							}
						}
					});
				}else{
					document.getElementById('ccRowPP').style="display:none";
				}
				getPatHistPresentIllnessForPP(epdId,epdType,tatId);
			}
		});
		
		
	}
	function addLevelWiseRowToChiefComplaintPP(data){
		var mlastRow=document.getElementById('ccTblPP').rows.length-1;
		var tbl = document.getElementById('ccTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Chief Complaint');
			cell2.appendChild(textNode);
			var cell5 = row.insertCell(2);
			var textNode = document.createTextNode('Level 1');
			cell5.appendChild(textNode);
			var cell51 = row.insertCell(3);
			var textNode = document.createTextNode('Level 2');
			cell51.appendChild(textNode);
			var cell52 = row.insertCell(4);
			var textNode = document.createTextNode('Level 3');
			cell52.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('ccTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'ccCheckPP' + iteration;
			el0.id 		= 	'ccCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			
			var cell2 = row.insertCell(1);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="ccDescPP"+iteration;
			el2.name="ccDescPP"+iteration;
			var textNode = document.createTextNode(data.ccDesc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(2);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="level1DescPP"+iteration;
			el2.name="level1DescPP"+iteration;
			var textNode = document.createTextNode(data.level1Desc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(3);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="level2DescPP"+iteration;
			el2.name="level2DescPP"+iteration;
			var textNode = document.createTextNode(data.level2Duration+" "+data.level2Value);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(4);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="level3DescPP"+iteration;
			el2.name="level3DescPP"+iteration;
			var textNode = document.createTextNode(data.level3Remarks);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
		}
	}
	function getPatHistPresentIllnessForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getPatHistPresentIllnessForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				//alert("History Of Presenting Illness===="+ JSON.stringify(data));
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){if(data.illnessDesc!='Others'){
								document.getElementById('patHistRowPP').style="display:table-row";
							addRowToPatHistoryIllnessPP(data);}else{document.getElementById('patHistRowPP').style="display:none";}
							}else{ if(data.illnessDesc!='Others'){document.getElementById('patHistRowPP').style="display:table-row";
								addRowToPatHistoryIllnessPP(data);
							}else{document.getElementById('patHistRowPP').style="display:none";}}
						}else{ if(data.illnessDesc!='Others'){
							document.getElementById('patHistRowPP').style="display:table-row";
							addRowToPatHistoryIllnessPP(data);
						}else{
							document.getElementById('patHistRowPP').style="display:none";
						}
						}
					});
				}else{
					document.getElementById('patHistRowPP').style="display:none";
				}
				getPatPainScoreForPP(epdId,epdType,tatId);
			}
		});
	
	}
			function addRowToPatHistoryIllnessPP(data){
				var mlastRow=document.getElementById('presentIllnessTblPP').rows.length-1;
				var tbl = document.getElementById('presentIllnessTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Description');
					cell2.appendChild(textNode);
					var cell21 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell21.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('presentIllnessTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'prsntIllCheckPP' + iteration;
					el0.id 		= 	'prsntIllCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.style='text-align:left;white-space: pre-line;';
					var el1=document.createElement("div");
					el1.id="prsntIllDescPP"+iteration;
					el1.name="prsntIllDescPP"+iteration;
					var textNode = document.createTextNode(data.illnessDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					// create a new cell  --2
					var cell12 = row.insertCell(2);
					var el12=document.createElement("div");
					el12.id="prsntIllUserPP"+iteration;
					el12.name="prsntIllUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el12.appendChild(textNode);
					cell12.appendChild(el12);
				}
			}
			//PainScore
			function getPatPainScoreForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getPainScoreForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				console.log("pain score =="+JSON.stringify(data));
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){document.getElementById('patPainScoreRowPP').style="display:table-row";
								addRowToPatPainScorePP(data);
							}else{document.getElementById('patPainScoreRowPP').style="display:table-row";
								addRowToPatPainScorePP(data);
							}
						}else{document.getElementById('patPainScoreRowPP').style="display:table-row";
							addRowToPatPainScorePP(data);
						}
					});
				}else{
					document.getElementById('patPainScoreRowPP').style="display:none";
				}
				//getLevelWiseExaminationsForPP(epdId,epdType,tatId);
			}
		});
		return true;
	}
			function addRowToPatPainScorePP(data){
				var mlastRow=document.getElementById('painScoreTblPP').rows.length-1;
				var tbl = document.getElementById('painScoreTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Pain Score');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Remarks');
					cell3.appendChild(textNode);
					var cell21 = row.insertCell(3);
					var textNode = document.createTextNode('Generated By');
					cell21.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('painScoreTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'painScoreCheckPP' + iteration;
					el0.id 		= 	'painScoreCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.style='text-align:left;white-space: pre-line;';
					var el1=document.createElement("div");
					el1.id="painScoreValuePP"+iteration;
					el1.name="painScoreValuePP"+iteration;
					var textNode = document.createTextNode(data.painScoreValue);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					// create a new cell  --2
					var cell12 = row.insertCell(2);
					var el12=document.createElement("div");
					el12.id="painScoreRemarksPP"+iteration;
					el12.name="painScoreRemarksPP"+iteration;
					var textNode = document.createTextNode(data.painScoreRemarks);
					el12.appendChild(textNode);
					cell12.appendChild(el12);
					// create a new cell  --3
					var cell3 = row.insertCell(3);
					var el12=document.createElement("div");
					el12.id="painScoreUserPP"+iteration;
					el12.name="painScoreUserPP"+iteration;
					var textNode = document.createTextNode(data.painScoreUser);
					el12.appendChild(textNode);
					cell3.appendChild(el12);
				}
			}
			function getPatAllergiesForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getPatAllergiesForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToPatAllergiesForPP(data);
							});
						}else{
							document.getElementById('allergiesPP').style="display:none";
						}
					}
				});
				
			}
			//Examination start here
	function getLevelWiseExaminationsForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getLevelWiseExaminationsForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				console.log("Examination ===="+ JSON.stringify(data))
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(data.exmIsLevel1Check=="1"){
							if(time!=""){
								if(data.signOff=="1"){
									document.getElementById('examination').style="display:table-row";
									addLevelWiseRowToExaminationPP(data);
								}else{
									document.getElementById('examination').style="display:table-row";
								addLevelWiseRowToExaminationPP(data);
							}

							}else{document.getElementById('examination').style="display:table-row";
								addLevelWiseRowToExaminationPP(data);
							}
						}
					});
				}else{
					document.getElementById('examination').style="display:none";
				}
				 
			}
			
		});
		
	}
	function addLevelWiseRowToExaminationPP(data){
		var mlastRow=document.getElementById('examinationTblPP').rows.length-1;
		var tbl = document.getElementById('examinationTblPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Examination');
			cell2.appendChild(textNode);
			var cell5 = row.insertCell(2);
			var textNode = document.createTextNode('Level 1');
			cell5.appendChild(textNode);
			var cell51 = row.insertCell(3);
			var textNode = document.createTextNode('Level 2');
			cell51.appendChild(textNode);
			var cell52 = row.insertCell(4);
			var textNode = document.createTextNode('Level 3');
			cell52.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('examinationTblPPL').value=iteration;
		if(mlastRow>=0){
			// create a new cell  --0 or Index
			var cell0 	= 	row.insertCell(0);
			var el0 	= 	document.createElement('input');
			el0.type 	= 	'checkbox';
			el0.name 	= 	'exmCheckPP' + iteration;
			el0.id 		= 	'exmCheckPP' + iteration;
			el0.checked	=	true;
			cell0.appendChild(el0);
			
			var cell2 = row.insertCell(1);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="exmDescPP"+iteration;
			el2.name="exmDescPP"+iteration;
			var textNode = document.createTextNode(data.examinationDesc);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(2);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="exmLevel1DescPP"+iteration;
			el2.name="exmLevel1DescPP"+iteration;
			var textNode = "";
			if(data.exmLevel1Type=="CHECKBOX"){
				textNode = document.createTextNode(data.exmLevel1Desc);
			}else{
				textNode = document.createTextNode(data.exmLevel1Value);
			}
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(3);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="exmLevel2DescPP"+iteration;
			el2.name="exmLevel2DescPP"+iteration;
			var textNode = document.createTextNode(data.exmLevel2Value);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(4);
			cell2.style='text-align:left;white-space: pre-line;';
			var el2=document.createElement("div");
			el2.id="exmLevel3DescPP"+iteration;
			el2.name="exmLevel3DescPP"+iteration;
			var textNode = document.createTextNode(data.exmLevel3Remarks);
			el2.appendChild(textNode);
			cell2.appendChild(el2);
			
		}
	}
	
			
			function addRowToPatAllergiesForPP(data){
				var mlastRow=document.getElementById('patientAllergiesTblPP').rows.length-1;
				var tbl = document.getElementById('patientAllergiesTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell1 = row.insertCell(1);
					var textNode = document.createTextNode('Allergy');
					cell1.appendChild(textNode);
					var cell2 = row.insertCell(2);
					var textNode = document.createTextNode('Allergen');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(3);
					var textNode = document.createTextNode('Reaction');
					cell3.appendChild(textNode);
					var cell31 = row.insertCell(4);
					var textNode = document.createTextNode('Generated By');
					cell31.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('patientAllergiesTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'allergyCheckPP' + iteration;
					el0.id 		= 	'allergyCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="allergyPP"+iteration;
					el1.name="allergyPP"+iteration;
					var textNode = document.createTextNode(data.allergy);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					// create a new cell   --2
					var cell2 = row.insertCell(2);
					var el2=document.createElement("div");
					el2.id="allergenPP"+iteration;
					el2.name="allergenPP"+iteration;
					var textNode = document.createTextNode(data.allergen);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					// create a new cell   --3
					var cell3 = row.insertCell(3);
					var el3=document.createElement("div");
					el3.id="reactionPP"+iteration;
					el3.name="reactionPP"+iteration;
					var textNode = document.createTextNode(data.reaction);
					el3.appendChild(textNode);
					cell3.appendChild(el3);
					// create a new cell   --4
					var cell34 = row.insertCell(4);
					var el34=document.createElement("div");
					el34.id="allUserPP"+iteration;
					el34.name="allUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el34.appendChild(textNode);
					cell34.appendChild(el34);
				}
			}
			function getSurgicalHistoryForPP(epdId,epdType,tatId){
		var medFlag	=	"0";
		var surFlag	=	"0";
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getSurgicalHistoryForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				//alert("1232"+JSON.stringify(data));
				if(data.Messages.length){
					
					$.each(data.Messages, function(i,data){
						if(data.historyType!="" && data.historyType=="S"){
							if(time!=""){
								if(data.signOff=="1"){
									document.getElementById('surgRowPP').style="display";
									addRowToSurgicalHistoryTblPP(data);
									surFlag	=	"1";
								}else{
									document.getElementById('surgRowPP').style="display";
									addRowToSurgicalHistoryTblPP(data);
									surFlag	=	"1";
								}
							}else{
								document.getElementById('surgRowPP').style="display";
								addRowToSurgicalHistoryTblPP(data);
								surFlag	=	"1";
							}
							
						}else if(data.historyType!="" && data.historyType=="M"){
							if(time!=""){
								if(data.signOff=="1"){document.getElementById('mediRowPP').style="display";
									addRowToMedicalHistoryTblPP(data);
									medFlag	=	"1";
								}else{document.getElementById('mediRowPP').style="display:table-row";
								addRowToMedicalHistoryTblPP(data);
								medFlag	=	"1";
							}
							}else{document.getElementById('mediRowPP').style="display:table-row";
								addRowToMedicalHistoryTblPP(data);
								//medFlag	=	"1";
							}
							
						}
					});
				}else{
					document.getElementById('surgRowPP').style="display:none";
					document.getElementById('mediRowPP').style="display:none";
				}
				if(medFlag	==	"0"){
					document.getElementById('mediRowPP').style="display:none";
				}if(surFlag	==	"0"){
					document.getElementById('surgRowPP').style="display:none";
				}
				//getImmunizationForPP(epdId,epdType,tatId);
			}
		});
		
	}
			function addRowToMedicalHistoryTblPP(data){
				var mlastRow=document.getElementById('medHistTblPP').rows.length-1;
				var tbl = document.getElementById('medHistTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Description');
					cell2.appendChild(textNode);
					var cell21 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell21.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('medHistTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'medHistCheckPP' + iteration;
					el0.id 		= 	'medHistCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.style='text-align:left;white-space: pre-line;';
					var el1=document.createElement("div");
					el1.id="medHistDescPP"+iteration;
					el1.name="medHistDescPP"+iteration;
					var textNode = document.createTextNode(data.surHistDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					// create a new cell  --2
					var cell12 = row.insertCell(2);
					var el12=document.createElement("div");
					el12.id="medHistUserPP"+iteration;
					el12.name="medHistUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el12.appendChild(textNode);
					cell12.appendChild(el12);
				}
			}
			
			function addRowToSurgicalHistoryTblPP(data){
				var mlastRow=document.getElementById('surgHistTblPP').rows.length-1;
				var tbl = document.getElementById('surgHistTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Description');
					cell2.appendChild(textNode);
					var cell21 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell21.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('surgHistTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'surgHistCheckPP' + iteration;
					el0.id 		= 	'surgHistCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.style='text-align:left;white-space: pre-line;';
					var el1=document.createElement("div");
					el1.id="surgHistDescPP"+iteration;
					el1.name="surgHistDescPP"+iteration;
					var textNode = document.createTextNode(data.surHistDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					// create a new cell  --2
					var cell12 = row.insertCell(2);
					var el12=document.createElement("div");
					el12.id="surgHistUserPP"+iteration;
					el12.name="surgHistUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el12.appendChild(textNode);
					cell12.appendChild(el12);
					
				}
			}
			
			function getImmunizationForPP(epdId,epdType,tatId){
				var time	=	document.getElementById("noteSignOftime1").value;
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
									}
								}else{
									addRowToImmunizationTblPP(data);
								}
							});
						}else{
							document.getElementById('immunRowPP').style="display:none";
						}
					}
				});
			}
			function addRowToImmunizationTblPP(data){
				var mlastRow=document.getElementById('immunizationTblPP').rows.length-1;
				var tbl = document.getElementById('immunizationTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Description');
					cell2.appendChild(textNode);
					var cell22 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell22.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('immunizationTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'immunizationCheckPP' + iteration;
					el0.id 		= 	'immunizationCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.style='text-align:left;white-space: pre-line;';
					var el1=document.createElement("div");
					el1.id="immunizationDescPP"+iteration;
					el1.name="immunizationDescPP"+iteration;
					var textNode = document.createTextNode(data.patImmunDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					// create a new cell  --2
					var cell12 = row.insertCell(2);
					var el12=document.createElement("div");
					el12.id="immunizationUserPP"+iteration;
					el12.name="immunizationUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el12.appendChild(textNode);
					cell12.appendChild(el12);
					
					
				}
			}
			
			function getFamilyHistoryForPP(epdId,epdType,tatId){
				var time	=	document.getElementById("noteSignOftime1").value;
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getFamilyHistoryForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
					dataType:"json",
					success: function(data){// alert("------"+JSON.stringify(data));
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
							document.getElementById('famHistRowPP').style="display:none";
						}
					}
				});
			}
			function addRowToFamilyHistoryTblPP(data){
				var mlastRow=document.getElementById('famHistTblPP').rows.length-1;
				var tbl = document.getElementById('famHistTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Description');
					cell2.appendChild(textNode);
					var cell22 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell22.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('famHistTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'famHistCheckPP' + iteration;
					el0.id 		= 	'famHistCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.style='text-align:left;white-space: pre-line;';
					var el1=document.createElement("div");
					el1.id="famHistDescPP"+iteration;
					el1.name="famHistDescPP"+iteration;
					var textNode = document.createTextNode(data.famHistDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					// create a new cell  --1
					var cell12 = row.insertCell(2);
					var el12=document.createElement("div");
					el12.id="famHistUserPP"+iteration;
					el12.name="famHistUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el12.appendChild(textNode);
					cell12.appendChild(el12);
				}
			}
			
			function getPersonalHistoryForPP(epdId,epdType,tatId){
				var time	=	document.getElementById("noteSignOftime1").value;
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
									} else{
                                         addRowToPersonalHistoryTblPP(data);
                                   }
								}else{
									addRowToPersonalHistoryTblPP(data);
								}
							});
						}else{
							document.getElementById('perHistRowPP').style="display:none";
						}
					}
				});
			}
			function addRowToPersonalHistoryTblPP(data){
				var mlastRow=document.getElementById('persHistTblPP').rows.length-1;
				var tbl = document.getElementById('persHistTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Personal History');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Description');
					cell3.appendChild(textNode);
					var cell32 = row.insertCell(3);
					var textNode = document.createTextNode('Generated By');
					cell32.appendChild(textNode);
					/*var cell4 = row.insertCell(3);
					var textNode = document.createTextNode('Year');
					cell4.appendChild(textNode);
					var cell5 = row.insertCell(4);
					var textNode = document.createTextNode('Month');
					cell5.appendChild(textNode);
					var cell6 = row.insertCell(5);
					var textNode = document.createTextNode('Qunatity(ml)');
					cell6.appendChild(textNode);
					var cell7 = row.insertCell(6);
					var textNode = document.createTextNode('Diet');
					cell7.appendChild(textNode);*/
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('persHistTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'persHistCheckPP' + iteration;
					el0.id 		= 	'persHistCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="persHistPP"+iteration;
					el1.name="persHistPP"+iteration;
					var textNode = document.createTextNode(data.persHistory);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					cell2.style='text-align:left;white-space: pre-line;';
					var el2=document.createElement("div");
					el2.id="persHistDescPP"+iteration;
					el2.name="persHistDescPP"+iteration;
					var textNode = document.createTextNode(data.histDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --3
					var cell23 = row.insertCell(3);
					var el23=document.createElement("div");
					el23.id="persHistUserPP"+iteration;
					el23.name="persHistUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el23.appendChild(textNode);
					cell23.appendChild(el23);
					
					/*// create a new cell  --3
					var cell3 = row.insertCell(3);
					var el3=document.createElement("div");
					el3.id="persHistYrPP"+iteration;
					el3.name="persHistYrPP"+iteration;
					var textNode = document.createTextNode(data.histYear);
					el3.appendChild(textNode);
					cell3.appendChild(el3);
					
					// create a new cell  --3
					var cell4 = row.insertCell(4);
					var el4=document.createElement("div");
					el4.id="persHistMnthPP"+iteration;
					el4.name="persHistMnthPP"+iteration;
					var textNode = document.createTextNode(data.histMonths);
					el4.appendChild(textNode);
					cell4.appendChild(el4);
					
					// create a new cell  --3
					var cell5 = row.insertCell(5);
					var el5=document.createElement("div");
					el5.id="persHistQuantPP"+iteration;
					el5.name="persHistQuantPP"+iteration;
					var textNode = document.createTextNode(data.histQuant);
					el5.appendChild(textNode);
					cell5.appendChild(el5);
					
					// create a new cell  --3
					var cell6 = row.insertCell(6);
					var el6=document.createElement("div");
					el6.id="persHistDietPP"+iteration;
					el6.name="persHistDietPP"+iteration;
					var textNode = document.createTextNode(data.histDiet);
					el6.appendChild(textNode);
					cell6.appendChild(el6);*/
				}
			}
			
			/*function getCoMorbidForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getCoMorbidForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToCoMorbidTblPP(data);
							});
						}else{
							document.getElementById('coMorbidRowPP').style="display:none";
						}
					}
				});
			}
			function addRowToCoMorbidTblPP(data){
				var mlastRow=document.getElementById('coMorbidTblPP').rows.length-1;
				var tbl = document.getElementById('coMorbidTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Description');
					cell2.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('coMorbidTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'coMorbidCheckPP' + iteration;
					el0.id 		= 	'coMorbidCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="coMorbidDescPP"+iteration;
					el1.name="coMorbidDescPP"+iteration;
					var textNode = document.createTextNode(data.coMorbidDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
				}
			}*/
			
			function getMedicationHistForPP(epdId,epdType,tatId){
				var time	=	document.getElementById("noteSignOftime1").value;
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
									} else{
                                            addRowToMedicationTblPP(data);
                                     }
								}else{
									addRowToMedicationTblPP(data);
								}
							});
						}else{
							document.getElementById('medicationRowPP').style="display:none";
						}
					}
				});
			}
			function addRowToMedicationTblPP(data){
				var mlastRow=document.getElementById('medicationTblPP').rows.length-1;
				var tbl = document.getElementById('medicationTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Description');
					cell2.appendChild(textNode);
					var cell22 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell22.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('medicationTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'medicationCheckPP' + iteration;
					el0.id 		= 	'medicationCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.style='text-align:left;white-space: pre-line;';
					var el1=document.createElement("div");
					el1.id="medicationDescPP"+iteration;
					el1.name="medicationDescPP"+iteration;
					var textNode = document.createTextNode(data.medHistDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					// create a new cell  --1
					var cell12 = row.insertCell(2);
					var el12=document.createElement("div");
					el12.id="medicationUserPP"+iteration;
					el12.name="medicationUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el12.appendChild(textNode);
					cell12.appendChild(el12);
				}
			}
			
			function getOccupationalHistForPP(epdId,epdType,tatId){
				var time	=	document.getElementById("noteSignOftime1").value;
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
									} else{
                                        addRowToOccupationTblPP(data);
                                   }
								}else{
									addRowToOccupationTblPP(data);
								}
							});
						}else{
							document.getElementById('occupRowPP').style="display:none";
						}
					}
				});
			}
			function addRowToOccupationTblPP(data){
				var mlastRow=document.getElementById('occupationalTblPP').rows.length-1;
				var tbl = document.getElementById('occupationalTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Description');
					cell2.appendChild(textNode);
					var cell22 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell22.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('occupationalTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'occupationalCheckPP' + iteration;
					el0.id 		= 	'occupationalCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.style='text-align:left;white-space: pre-line;';
					var el1=document.createElement("div");
					el1.id="occupationalDescPP"+iteration;
					el1.name="occupationalDescPP"+iteration;
					var textNode = document.createTextNode(data.occupDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					// create a new cell  --2
					var cell12 = row.insertCell(2);
					var el12=document.createElement("div");
					el12.id="occupationalUserPP"+iteration;
					el12.name="occupationalUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el12.appendChild(textNode);
					cell12.appendChild(el12);
				}
			}
			
			function getMenstrualHistForPP(epdId,epdType,tatId){
				var time	=	document.getElementById("noteSignOftime1").value;
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getMenstrualHistForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
					dataType:"json",
					success: function(data){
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
							document.getElementById('menstRowPP').style="display:none";
						}
					}
				});
			}
			function addRowToMenstrualTablePP(data){
				var mlastRow=document.getElementById('menstrualTblPP').rows.length-1;
				var tbl = document.getElementById('menstrualTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					if(data.menstHistory == 1008){
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode('Print');
						cell0.appendChild(textNode);
						var cell2 = row.insertCell(1);
						var textNode = document.createTextNode('Menstrual History');
						cell2.appendChild(textNode);
						var cell3 = row.insertCell(2);
						var textNode = document.createTextNode('Description');
						cell3.appendChild(textNode);
						var iteration = 1;
						var row = tbl.insertRow(1);
					}else{
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode('Print');
						cell0.appendChild(textNode);
						var cell2 = row.insertCell(1);
						var textNode = document.createTextNode('Menstrual History');
						cell2.appendChild(textNode);
						var cell3 = row.insertCell(2);
						var textNode = document.createTextNode('Months');
						cell3.appendChild(textNode);
						var cell4 = row.insertCell(3);
						var textNode = document.createTextNode('Years');
						cell4.appendChild(textNode);
						var cell5 = row.insertCell(4);
						var textNode = document.createTextNode('Date');
						cell5.appendChild(textNode);
						var cell6 = row.insertCell(5);
						var textNode = document.createTextNode('Contraception');
						cell6.appendChild(textNode);
						var cell7 = row.insertCell(6);
						var textNode = document.createTextNode('Menstrual Cycle');
						cell7.appendChild(textNode);
						var cell8 = row.insertCell(7);
						var textNode = document.createTextNode('EDD');
						cell8.appendChild(textNode);
						var cell9 = row.insertCell(8);
						var textNode = document.createTextNode('Days cycle');
						cell9.appendChild(textNode);
						var cell10 = row.insertCell(9);
						var textNode = document.createTextNode('Period of gestation');
						cell10.appendChild(textNode);
						var cell11 = row.insertCell(10);
						var textNode = document.createTextNode('Description');
						cell11.appendChild(textNode);
						var cell12 = row.insertCell(11);
						var textNode = document.createTextNode('Generated By');
						cell12.appendChild(textNode);
						var iteration = 1;
						var row = tbl.insertRow(1);
					}
					mlastRow=0;
				}
				document.getElementById('menstrualTblPPL').value=iteration;
				if(mlastRow>=0){
					if(data.menstHistory == 1008){
						// create a new cell  --0 or Index
						var cell0 	= 	row.insertCell(0);
						var el0 	= 	document.createElement('input');
						el0.type 	= 	'checkbox';
						el0.name 	= 	'menHistCheckPP' + iteration;
						el0.id 		= 	'menHistCheckPP' + iteration;
						el0.checked	=	true;
						cell0.appendChild(el0);
						// create a new cell  --1
						var cell1 = row.insertCell(1);
						var el1=document.createElement("div");
						el1.id="menHistPP"+iteration;
						el1.name="menHistPP"+iteration;
						var textNode = document.createTextNode(data.menstHistoryDesc);
						el1.appendChild(textNode);
						cell1.appendChild(el1);
						// create a new cell  --3
						var cell2 = row.insertCell(2);
						cell2.style='text-align:left;white-space: pre-line;';
						var el2=document.createElement("div");
						el2.id="menHistDescPP"+iteration;
						el2.name="menHistDescPP"+iteration;
						var textNode = document.createTextNode(data.menstDesc);
						el2.appendChild(textNode);
						cell2.appendChild(el2);
					}else{
						// create a new cell  --0 or Index
						var cell0 	= 	row.insertCell(0);
						var el0 	= 	document.createElement('input');
						el0.type 	= 	'checkbox';
						el0.name 	= 	'menHistCheckPP' + iteration;
						el0.id 		= 	'menHistCheckPP' + iteration;
						el0.checked	=	true;
						cell0.appendChild(el0);
						// create a new cell  --1
						var cell1 = row.insertCell(1);
						var el1=document.createElement("div");
						el1.id="menHistPP"+iteration;
						el1.name="menHistPP"+iteration;
						var textNode = document.createTextNode(data.menstHistory);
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
				var time	=	document.getElementById("noteSignOftime1").value;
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
							document.getElementById('obsRowPP').style="display:none";
						}
					}
				});
			}
			function addRowToObstetricHistTablePP(data){
				var mlastRow=document.getElementById('obstetricTblPP').rows.length-1;
				var tbl = document.getElementById('obstetricTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					if(data.obsHistory=="Others"){
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode('Print');
						cell0.appendChild(textNode);
						var cell2 = row.insertCell(1);
						var textNode = document.createTextNode('Obstretic History');
						cell2.appendChild(textNode);
						var cell3 = row.insertCell(2);
						var textNode = document.createTextNode('Descrption');
						cell3.appendChild(textNode);
						var iteration = 1;
						var row = tbl.insertRow(1);
					}else{
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode('Print');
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
				}
				document.getElementById('obstetricTblPPL').value=iteration;
				if(mlastRow>=0){
					if(data.obsHistory=="Others"){
						var cell0 	= 	row.insertCell(0);
						var el0 	= 	document.createElement('input');
						el0.type 	= 	'checkbox';
						el0.name 	= 	'obsHistCheckPP' + iteration;
						el0.id 		= 	'obsHistCheckPP' + iteration;
						el0.checked	=	true;
						cell0.appendChild(el0);
						// create a new cell  --1
						var cell1 = row.insertCell(1);
						var el1=document.createElement("div");
						el1.id="obsHistPP"+iteration;
						el1.name="obsHistPP"+iteration;
						var textNode = document.createTextNode(data.obsHistory);
						el1.appendChild(textNode);
						cell1.appendChild(el1);
						// create a new cell  --2
						var cell2 = row.insertCell(2);
						var el2=document.createElement("div");
						el2.id="obsHistDescPP"+iteration;
						el2.name="obsHistDescPP"+iteration;
						var textNode = document.createTextNode(data.obsHistDesc);
						el2.appendChild(textNode);
						cell2.appendChild(el2);
					}else{
						// create a new cell  --0 or Index
						var cell0 	= 	row.insertCell(0);
						var el0 	= 	document.createElement('input');
						el0.type 	= 	'checkbox';
						el0.name 	= 	'obsHistCheckPP' + iteration;
						el0.id 		= 	'obsHistCheckPP' + iteration;
						el0.checked	=	true;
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
				var time	=	document.getElementById("noteSignOftime1").value;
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
							document.getElementById('childBirthRowPP').style="display:none";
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
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Month / Year');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Method of delivery');
					cell3.appendChild(textNode);
					var cell4 = row.insertCell(3);
					var textNode = document.createTextNode('Baby Gender');
					cell4.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('birthTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'birthCheckPP' + iteration;
					el0.id 		= 	'birthCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="birthMnthYrPP"+iteration;
					el1.name="birthMnthYrPP"+iteration;
					var textNode = document.createTextNode(data.chldMnthYear);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					var el2=document.createElement("div");
					el2.id="birthDelMthdPP"+iteration;
					el2.name="birthDelMthdPP"+iteration;
					var textNode = document.createTextNode(data.mthdOfDel);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --3
					var cell3 = row.insertCell(3);
					var el3=document.createElement("div");
					el3.id="babyGndrPP"+iteration;
					el3.name="babyGndrPP"+iteration;
					var textNode = document.createTextNode(data.babyGender);
					el3.appendChild(textNode);
					cell3.appendChild(el3);
					
				}
			}
			
			function getVitalsForPP(epdId,epdType){
				var patId = document.getElementById("patientID").value;
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getVitalsForPP&episodeId="+epdId+"&episodeType="+epdType+"&patientId="+patId,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								if(i==0){
									addRowToVitalsTablePP(data);
								}else{
									var j	=	0;
									if((data.bps!="" || data.bpd!="") && document.getElementById("vitBpPP1").innerHTML==""){
										document.getElementById("vitBpPP1").innerHTML=data.bps+'/'+data.bpd+ " mmhg";
										j++;
									}else if (document.getElementById("vitBpPP1").innerHTML!=""){
										j++;
									}
									if(data.heart!="" && document.getElementById("vitPulseRatePP1").innerHTML==""){
										document.getElementById("vitPulseRatePP1").innerHTML=data.heart+ "/Min";
										j++;
									}else if (document.getElementById("vitPulseRatePP1").innerHTML!=""){
										j++;
									}
									if(data.tempc!="" && document.getElementById("vitTempPP1").innerHTML==""){
										var xx	=	data.tempc*1.8+32;
										document.getElementById("vitTempPP1").innerHTML=Math.round(xx, 3)+ " F";
										j++;
									}else if (document.getElementById("vitTempPP1").innerHTML!=""){
										j++;
									}
									if(data.weight!="" && document.getElementById("vitWeightPP1").innerHTML==""){
										document.getElementById("vitWeightPP1").innerHTML=data.weight+" Kgs";
										j++;
									}else if (document.getElementById("vitWeightPP1").innerHTML!=""){
										j++;
									}
									if(data.height!="" && document.getElementById("vitHeightPP1").innerHTML==""){
										document.getElementById("vitHeightPP1").innerHTML=data.height+" Cms";
										j++;
									}else if (document.getElementById("vitHeightPP1").innerHTML!=""){
										j++;
									}
									if(data.resp!="" && document.getElementById("vitRespPP1").innerHTML==""){
										document.getElementById("vitRespPP1").innerHTML=data.resp+ "/Min";
										j++;
									}else if (document.getElementById("vitRespPP1").innerHTML!=""){
										j++;
									}
									if(data.spo!="" && document.getElementById("vitSpo2PP1").innerHTML==""){
										document.getElementById("vitSpo2PP1").innerHTML=data.spo+"%";
										j++;
									}else if (document.getElementById("vitSpo2PP1").innerHTML!=""){
										j++;
									}
									if(data.bmi!="" && document.getElementById("bmiVitPP1").innerHTML==""){
										document.getElementById("bmiVitPP1").innerHTML=data.bmi;
										j++;
									}else if (document.getElementById("bmiVitPP1").innerHTML!=""){
										j++;
									}
									if(data.pulseRate!="" && document.getElementById("pulseRateVitPP1").innerHTML==""){  //Added by srikar for vitals
								       document.getElementById("pulseRateVitPP1").innerHTML=data.pulseRate;
								       j++;
							        }else if (document.getElementById("pulseRateVitPP1").innerHTML!=""){
								       j++;
							        }
							        if(data.cbg!="" && document.getElementById("cbgVitPP1").innerHTML==""){
								      document.getElementById("cbgVitPP1").innerHTML=data.cbg;
								      j++;
							        }else if (document.getElementById("cbgVitPP1").innerHTML!=""){
								    j++;
							        }//End here
							       if(j>=10){
										return false;
									}
								}
							});
						}else{
							document.getElementById('vitalsRowPP').style="display:none";
						}
					}
				});
			}
			function addRowToVitalsTablePP(data){
				var mlastRow=document.getElementById('vitalsTblPP').rows.length-1;
				var tbl = document.getElementById('vitalsTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			cell2.id='pulseRateIDPP';
			var textNode = document.createTextNode('Pulse Rate');
			cell2.appendChild(textNode);
			var cell3 = row.insertCell(2);
			cell3.id='tempVitIDPP';
			var textNode = document.createTextNode('Temperature');
			cell3.appendChild(textNode);
			var cell31 = row.insertCell(3);
			cell31.id='pulseRateIDPP';
			var textNode = document.createTextNode('Heart Rate');
			cell31.appendChild(textNode);
			var cell32 = row.insertCell(4);
			cell32.id='respRateIDPP';
			var textNode = document.createTextNode('Resp. Rate');
			cell32.appendChild(textNode);
			var cell33 = row.insertCell(5);
			cell33.id='bpIDPP';
			var textNode = document.createTextNode('BP');
			cell33.appendChild(textNode);
			var cell34 = row.insertCell(6);
			cell34.id='spo2IDPP';
			var textNode = document.createTextNode('SPO2');
			cell34.appendChild(textNode);
			var cell35 = row.insertCell(7);
			cell35.id='weightIDPP';
			var textNode = document.createTextNode('Weight');
			cell35.appendChild(textNode);
			var cell36 = row.insertCell(8);
			cell36.id='heightIDPP';
			var textNode = document.createTextNode('Height');
			cell36.appendChild(textNode);
			var cell37 = row.insertCell(9);
			cell37.id='bmiIDPP';
			var textNode = document.createTextNode('BMI');
			cell37.appendChild(textNode);
			var cell38 = row.insertCell(10);
			cell38.id='cbgIDPP';
			var textNode = document.createTextNode('CBG');
			cell38.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('vitalsTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'vitalsCheckPP' + iteration;
					el0.id 		= 	'vitalsCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					
					var cell2 = row.insertCell(1);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="pulseRatePP"+iteration;
			el2.name="pulseRatePP"+iteration;
			if(data.pulseRate!=""){
				var textNode = document.createTextNode(data.pulseRate + "/min");
				el2.appendChild(textNode);
			}
			cell2.appendChild(el2);
			
			// create a new cell  --1
			var cell1 = row.insertCell(2);
			cell1.align="left";
			var el1=document.createElement("div");
			el1.id="vitTempPP"+iteration;
			el1.name="vitTempPP"+iteration;
			var xx="";
			if(data.tempc!=""){
				xx	=	data.tempc + " F";
					//alert(xx);
			}
		
			var textNode = document.createTextNode(xx);
			el1.appendChild(textNode);
			cell1.appendChild(el1);
			
			// create a new cell  --2
			var cell1 = row.insertCell(3);
			cell1.align="left";
			var el1=document.createElement("div");
			el1.id="vitPulseRatePP"+iteration;
			el1.name="vitPulseRatePP"+iteration;
			if(data.heart!=""){
				var textNode = document.createTextNode(data.heart + "/min");
				el1.appendChild(textNode);
			}
			cell1.appendChild(el1);
			
			// create a new cell  --3
			var cell2 = row.insertCell(4);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="vitRespPP"+iteration;
			el2.name="vitRespPP"+iteration;
			if(data.resp!=""){
				var textNode = document.createTextNode(data.resp + "/min");
				el2.appendChild(textNode);
			}
			cell2.appendChild(el2);
			
			// create a new cell  --4
			var cell2 = row.insertCell(5);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="vitBpPP"+iteration;
			el2.name="vitBpPP"+iteration;
			if(data.bps!="" || data.bpd!=""){
				var textNode = document.createTextNode(data.bps +"/"+ data.bpd + " mmHg");
				el2.appendChild(textNode);
			}
			cell2.appendChild(el2);
			
			// create a new cell  --5
			var cell2 = row.insertCell(6);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="vitSpo2PP"+iteration;
			el2.name="vitSpo2PP"+iteration;
			if(data.spo!=""){
				var textNode = document.createTextNode(data.spo+"%");
				el2.appendChild(textNode);
			}
			cell2.appendChild(el2);
			
			// create a new cell  --6
			var cell2 = row.insertCell(7);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="vitWeightPP"+iteration;
			el2.name="vitWeightPP"+iteration;
			if(data.weight!=""){
				var textNode = document.createTextNode(data.weight+" Kgs");
				el2.appendChild(textNode);
			}
			cell2.appendChild(el2);
			
			// create a new cell  --7
			var cell2 = row.insertCell(8);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="vitHeightPP"+iteration;
			el2.name="vitHeightPP"+iteration;
			if(data.height!=""){
				var textNode = document.createTextNode(data.height+" cms");
				el2.appendChild(textNode);
			}
			
			cell2.appendChild(el2);
			
			// create a new cell  --8
			var cell2 = row.insertCell(9);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="bmiVitPP"+iteration;
			el2.name="bmiVitPP"+iteration;
			if(data.bmi!=""){
				var textNode = document.createTextNode(data.bmi);
				el2.appendChild(textNode);
			}
			
			cell2.appendChild(el2);
			
			var cell2 = row.insertCell(10);
			cell2.align="left";
			var el2=document.createElement("div");
			el2.id="VitcbgPP"+iteration;
			el2.name="VitcbgPP"+iteration;
			if(data.cbg!=""){
				var textNode = document.createTextNode(data.cbg + " mg/dl");
				el2.appendChild(textNode);
			}
			cell2.appendChild(el2);
					
				}
			}
			
			function getROSForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getROSForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				//console.log("   Review Of System  ===="+ JSON.stringify(data));
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){document.getElementById('rosRowPP').style="display:table-row";
								addRowToROSTablePP(data);
							}else{document.getElementById('rosRowPP').style="display:table-row";
							addRowToROSTablePP(data);
						}
						}else{
							
						document.getElementById('rosRowPP').style="display:table-row";
							addRowToROSTablePP(data);
						}
					});
				}else{
					document.getElementById('rosRowPP').style="display:none";
				}
				
			}
			
		});
		return true;
	}
			function addRowToROSTablePP(data){
				var mlastRow=document.getElementById('rosTblPP').rows.length-1;
				var tbl = document.getElementById('rosTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('System');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Comments');
					cell3.appendChild(textNode);
					var cell31 = row.insertCell(3);
					var textNode = document.createTextNode('Generated By');
					cell31.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('rosTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'rosCheckPP' + iteration;
					el0.id 		= 	'rosCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.align="left";
					var el1=document.createElement("div");
					el1.id="rsoSysPP"+iteration;
					el1.name="rsoSysPP"+iteration;
					var textNode = document.createTextNode(data.rosName);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					cell2.style='text-align:left;white-space: pre-line;';
					cell2.align="left";
					var el2=document.createElement("div");
					el2.id="rosCommentsPP"+iteration;
					el2.name="rosCommentsPP"+iteration;
					var textNode = document.createTextNode(data.rosDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --2
					var cell23 = row.insertCell(3);
					cell23.align="left";
					var el23=document.createElement("div");
					el23.id="rosUserPP"+iteration;
					el23.name="rosUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el23.appendChild(textNode);
					cell23.appendChild(el23);
					
				}
			}
			
		function getGenExaminationForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
		//alert(time);
		$.ajax({
			type: "POST",
			url: "ajaxAction.do?dispatch=getGenExaminationForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
			dataType:"json",
			success: function(data){
				//alert("General Examination  ===="+ JSON.stringify(data));
				if(data.Messages.length){
					$.each(data.Messages, function(i,data){
						if(time!=""){
							if(data.signOff=="1"){
								document.getElementById('genExaminationRowPP').style="display:table-row";
								addRowToGenExaminationTablePP(data);
							}else{
								document.getElementById('genExaminationRowPP').style="display:table-row";
								addRowToGenExaminationTablePP(data);
							}
						}else{
							document.getElementById('genExaminationRowPP').style="display:table-row";
							addRowToGenExaminationTablePP(data);
						}
					});
				}else{
					document.getElementById('genExaminationRowPP').style="display:none";
				}
				//getDiagnosisForPP(epdId,epdType,tatId);
			}
		});
		
	}
			function addRowToGenExaminationTablePP(data){
				var mlastRow=document.getElementById('genExamTblPP').rows.length-1;
				var tbl = document.getElementById('genExamTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('System');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Comments');
					cell3.appendChild(textNode);
					var cell31 = row.insertCell(3);
					var textNode = document.createTextNode('Generated By');
					cell31.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('genExamTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'genExamCheckPP' + iteration;
					el0.id 		= 	'genExamCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.align="left";
					var el1=document.createElement("div");
					el1.id="genExamPP"+iteration;
					el1.name="genExamPP"+iteration;
					var textNode = document.createTextNode(data.genExamName);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					cell2.style='text-align:left;white-space: pre-line;';
					cell2.align="left";
					var el2=document.createElement("div");
					el2.id="genExamRmrkPP"+iteration;
					el2.name="genExamRmrkPP"+iteration;
					var textNode = document.createTextNode(data.genExamDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --2
					var cell21 = row.insertCell(3);
					cell21.align="left";
					var el21=document.createElement("div");
					el21.id="genExamUserPP"+iteration;
					el21.name="genExamUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el21.appendChild(textNode);
					cell21.appendChild(el21);
					
				}
			}
			
			function getDiagnosisForPP(epdId,epdType,tatId){
		var time	=	document.getElementById("noteSignOftime1").value;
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
										}
									}else{
										addRowToFinalDiagnosisTablePP(data);
									}
								}else{
									if(time!=""){
										if(data.signOff=="1"){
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
				return true;
			}
		});
		return true;
	}
			function addRowToProvDiagnosisTablePP(data){
				var mlastRow=document.getElementById('provDiagnosisTblPP').rows.length-1;
				var tbl = document.getElementById('provDiagnosisTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Diagnosis');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Description');
					cell3.appendChild(textNode);
					var cell31 = row.insertCell(3);
					var textNode = document.createTextNode('Generated By');
					cell31.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('provDiagnosisTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'provDiagCheckPP' + iteration;
					el0.id 		= 	'provDiagCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="provDiagPP"+iteration;
					el1.name="provDiagPP"+iteration;
					var textNode = document.createTextNode(data.icdId);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					cell2.style='text-align:left;white-space: pre-line;';
					var el2=document.createElement("div");
					el2.id="provRmrkPP"+iteration;
					el2.name="provRmrkPP"+iteration;
					var textNode = document.createTextNode(data.diagDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --2
					var cell21 = row.insertCell(3);
					var el21=document.createElement("div");
					el21.id="provUserPP"+iteration;
					el21.name="provUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el21.appendChild(textNode);
					cell21.appendChild(el21);
					
				}
			}
			function addRowToFinalDiagnosisTablePP(data){
				var mlastRow=document.getElementById('finalDiagnosisTblPP').rows.length-1;
				var tbl = document.getElementById('finalDiagnosisTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Diagnosis');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Description');
					cell3.appendChild(textNode);
					var cell31 = row.insertCell(3);
					var textNode = document.createTextNode('Generated By');
					cell31.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('finalDiagnosisTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'finalDiagCheckPP' + iteration;
					el0.id 		= 	'finalDiagCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="finalDiagPP"+iteration;
					el1.name="finalDiagPP"+iteration;
					var textNode = document.createTextNode(data.icdId);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					cell2.style='text-align:left;white-space: pre-line;';
					var el2=document.createElement("div");
					el2.id="finalRmrkPP"+iteration;
					el2.name="finalRmrkPP"+iteration;
					var textNode = document.createTextNode(data.diagDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --2
					var cell21 = row.insertCell(3);
					var el21=document.createElement("div");
					el21.id="finalUserPP"+iteration;
					el21.name="finalUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el21.appendChild(textNode);
					cell21.appendChild(el21);
				}
			}
			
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
							document.getElementById('servicesRowPP').style="display:none";
						}
					}
				});
			}
			function addRowToServicesTablePP(data){
				var mlastRow=document.getElementById('servicesTblPP').rows.length-1;
				var tbl = document.getElementById('servicesTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	"checkbox";
					el0.id 		= 	"servicesCheckAll";
					el0.name 	= 	"servicesCheckAll";
					el0.checked	=	true;
					el0.onclick = function(){checkOrUnCheckAll()};
					cell0.appendChild(el0);
					
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Service Group');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Department');
					cell3.appendChild(textNode);
					cell3.style	=	'display:none';
					var cell4 = row.insertCell(3);
					var textNode = document.createTextNode('Service');
					cell4.appendChild(textNode);
					var cell5 = row.insertCell(4);
					cell5.style	=	'display:none';
					var textNode = document.createTextNode('Frequency');
					cell5.appendChild(textNode);
					var cell6 = row.insertCell(5);
					cell6.style	=	'display:none';
					var textNode = document.createTextNode('UOM');
					cell6.appendChild(textNode);
					var cell7 = row.insertCell(6);
					cell7.style	=	'display:none';
					var textNode = document.createTextNode('Duration');
					cell7.appendChild(textNode);
					var cell8 = row.insertCell(7);
					var textNode = document.createTextNode('Reason For Procedure');
					cell8.appendChild(textNode);
					cell8.style	=	'display:none';
					var cell9 = row.insertCell(8);
					var textNode = document.createTextNode('Comments');
					cell9.appendChild(textNode);
					cell9.style	=	'display:none';
					var cell10 = row.insertCell(9);
					var textNode = document.createTextNode('Generated By');
					cell10.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('servicesTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'servicesCheckPP' + iteration;
					el0.id 		= 	'servicesCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="servGrpPP"+iteration;
					el1.name="servGrpPP"+iteration;
					var textNode = document.createTextNode(data.serMatGrp);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					//hidden
					var el1h = 	document.createElement('input') ;
					el1h.type =	'hidden';
					el1h.name =	'servGrpIdPP'+iteration;
					el1h.id =	'servGrpIdPP'+iteration;
					el1h.value =	data.serMatGrpId;
					cell1.appendChild(el1h);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					cell2.style	=	'display:none';
					var el2=document.createElement("div");
					el2.id="servDeptPP"+iteration;
					el2.name="servDeptPP"+iteration;
					var textNode = document.createTextNode(data.serDept);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					var cell2 = row.insertCell(3);
					var el2=document.createElement("div");
					el2.id="servNamePP"+iteration;
					el2.name="servNamePP"+iteration;
					var textNode = document.createTextNode(data.serName);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					var cell2 = row.insertCell(4);
					cell2.style	=	'display:none';
					var el2=document.createElement("div");
					el2.id="servFreqPP"+iteration;
					el2.name="servFreqPP"+iteration;
					var textNode = document.createTextNode(data.serDosage);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					var cell2 = row.insertCell(5);
					cell2.style	=	'display:none';
					var el2=document.createElement("div");
					el2.id="servUOMPP"+iteration;
					el2.name="servUOMPP"+iteration;
					var textNode = document.createTextNode(data.serDurationUOM);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					var cell2 = row.insertCell(6);
					cell2.style	=	'display:none';
					var el2=document.createElement("div");
					el2.id="servDurationPP"+iteration;
					el2.name="servDurationPP"+iteration;
					var textNode = document.createTextNode(data.serPhDuration);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					var cell2 = row.insertCell(7);
					cell2.style='text-align:left;white-space: pre-line;';
					cell2.style	=	'display:none';
					var el2=document.createElement("div");
					el2.id="servReasnPP"+iteration;
					el2.name="servReasnPP"+iteration;
					var textNode = document.createTextNode(data.serReasnFrProc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					var cell2 = row.insertCell(8);
					cell2.style='text-align:left;white-space: pre-line;';
					cell2.style	=	'display:none';
					var el2=document.createElement("div");
					el2.id="servCommntsPP"+iteration;
					el2.name="servCommntsPP"+iteration;
					var textNode = document.createTextNode(data.serRemarks);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					var cell29 = row.insertCell(9);
					var el29=document.createElement("div");
					el29.id="servUserPP"+iteration;
					el29.name="servUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el29.appendChild(textNode);
					cell29.appendChild(el29);
				}
			}
			function checkOrUnCheckAll(){
				var serTblLen = document.getElementById('servicesTblPPL').value;
				if(document.getElementById("servicesCheckAll").checked){
					for(var i=1;i<=serTblLen;i++){
						document.getElementById('servicesCheckPP'+i).checked = true;
					}
				}else{
					for(var i=1;i<=serTblLen;i++){
						document.getElementById('servicesCheckPP'+i).checked = false;
					}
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
						} 
					}
				});
			}
			function addRowToOPDDrugsTablePP(data){
				var mlastRow=document.getElementById('drugsTblPP').rows.length-1;
				var tbl = document.getElementById('drugsTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Drug');
					cell2.appendChild(textNode);
					var cell22 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell22.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('drugsTblPPL').value=iteration;
				document.getElementById('drugsTblTyp').value='opd';
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var str = "";
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'opdDrugCheckPP' + iteration;
					el0.id 		= 	'opdDrugCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					/* if(data.opdDrgDosage == "ADVBYDOC"){
						str		=	data.opdDrgName +" "+data.opdDrgDesc;
					}else{ */
						str		=	data.dosesPeriod+" * "+data.opdDrgDuration+" "+data.opdDrgDurationUOM;
						str		=	data.opdDrgName +" * "+str+" "+data.opdDrgDesc;
					/* } */
					//var str		=	data.opdDrgDosageQuan+" Dose(s) "+data.opdDrgDosage+" time(s) *  "+data.opdDrgDuration+" "+data.opdDrgDurationUOM;
					//str			=	data.opdDrgName +" "+str;
					
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="opdDrgNamePP"+iteration;
					el1.name="opdDrgNamePP"+iteration;
					var textNode = document.createTextNode(str);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --1
					var cell12 = row.insertCell(2);
					var el12=document.createElement("div");
					el12.id="opdDrgUserPP"+iteration;
					el12.name="opdDrgUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el12.appendChild(textNode);
					cell12.appendChild(el12);
				}
			}
			function getIpdDrugsForPP(epdId,epdType,tatId){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getIpdDrugsForPP&episodeId="+epdId+"&episodeType="+epdType+"&tatId="+tatId,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToIpdDrugsTablePP(data);
							});
						}  
					}
				});
			}
			function addRowToIpdDrugsTablePP(data){
				var mlastRow=document.getElementById('drugsTblPP').rows.length-1;
				var tbl = document.getElementById('drugsTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Drug');
					cell2.appendChild(textNode);
					var cell22 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell22.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('drugsTblTyp').value='ipd';
				document.getElementById('drugsTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'ipdDrugCheckPP' + iteration;
					el0.id 		= 	'ipdDrugCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					
					var str1	=	data.dosesPeriod+" * "+data.ipdDrgDuration+" "+data.ipdDrgDurationUOM;
					str1		=	data.ipdDrgName +" "+str1;
					
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="ipdDrgNamePP"+iteration;
					el1.name="ipdDrgNamePP"+iteration;
					var textNode = document.createTextNode(str1);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --1
					var cell12 = row.insertCell(2);
					var el12=document.createElement("div");
					el12.id="ipdDrgUserPP"+iteration;
					el12.name="ipdDrgUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el12.appendChild(textNode);
					cell12.appendChild(el12);
				}
			}
			
			function getDietForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getDietForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToDietTablePP(data);
							});
						}else{
							document.getElementById('dietRowPP').style="display:none";
						}  
					}
				});
			}
			function addRowToDietTablePP(data){
				var mlastRow=document.getElementById('dietTblPP').rows.length-1;
				var tbl = document.getElementById('dietTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Meal Timings');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Diet Type');
					cell3.appendChild(textNode);
					var cell31 = row.insertCell(3);
					var textNode = document.createTextNode('Generated By');
					cell31.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('dietTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'dietCheckPP' + iteration;
					el0.id 		= 	'dietCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="mealTymPP"+iteration;
					el1.name="mealTymPP"+iteration;
					var textNode = document.createTextNode(data.mealType);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					var el2=document.createElement("div");
					el2.id="dietTypePP"+iteration;
					el2.name="dietTypePP"+iteration;
					var textNode = document.createTextNode(data.dietType);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --2
					var cell23 = row.insertCell(3);
					var el23=document.createElement("div");
					el23.id="dietUserPP"+iteration;
					el23.name="dietUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el23.appendChild(textNode);
					cell23.appendChild(el23);
				}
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
							document.getElementById('genInstructionRowPP').style="display:none";
						} 
					}
				});
			}
			function addRowToGenInstructTablePP(data){
				var mlastRow=document.getElementById('genInstTblPP').rows.length-1;
				var tbl = document.getElementById('genInstTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Instruction');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Interval ( in Hrs)');
					cell3.appendChild(textNode);
					var cell4 = row.insertCell(3);
					var textNode = document.createTextNode('Description');
					cell4.appendChild(textNode);
					var cell5 = row.insertCell(4);
					var textNode = document.createTextNode('Instructed Date');
					cell5.appendChild(textNode);
					var cell41 = row.insertCell(5);
					var textNode = document.createTextNode('Generated By');
					cell41.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('genInstTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'genInstCheckPP' + iteration;
					el0.id 		= 	'genInstCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="genInstPP"+iteration;
					el1.name="genInstPP"+iteration;
					var textNode = document.createTextNode(data.genInst);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --2  genInstIntrvl
					var cell21 = row.insertCell(2);
					cell21.style='text-align:center;white-space: pre-line;';
					var el21=document.createElement("div");
					el21.id="genInstIntrvlPP"+iteration;
					el21.name="genInstIntrvlPP"+iteration;
					var textNode = document.createTextNode(data.genInstIntrvl);
					el21.appendChild(textNode);
					cell21.appendChild(el21);
					
					var cell2 = row.insertCell(3);
					cell2.style='text-align:left;white-space: pre-line;';
					var el2=document.createElement("div");
					el2.id="genInstDescPP"+iteration;
					el2.name="genInstDescPP"+iteration;
					var textNode = document.createTextNode(data.genInstDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --3
					var cell2 = row.insertCell(4);
					var el2=document.createElement("div");
					el2.id="instDatePP"+iteration;
					el2.name="instDatePP"+iteration;
					var textNode = document.createTextNode(data.genInstStrtDate);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --3
					var cell24 = row.insertCell(5);
					var el24=document.createElement("div");
					el24.id="instUserPP"+iteration;
					el24.name="instUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el24.appendChild(textNode);
					cell24.appendChild(el24);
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
							document.getElementById('recProcedureRowPP').style="display:none";
						}
					}
				});
			} 
			function addRowToProcedureTablePP(data){
				var mlastRow=document.getElementById('procTblPP').rows.length-1;
				var tbl = document.getElementById('procTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Diagnosis');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Description');
					cell3.appendChild(textNode);
					var cell33 = row.insertCell(3);
					var textNode = document.createTextNode('Generated By');
					cell33.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('procTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'procCheckPP' + iteration;
					el0.id 		= 	'procCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="procDiagPP"+iteration;
					el1.name="procDiagPP"+iteration;
					var textNode = document.createTextNode(data.cptCode);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					cell2.style='text-align:left;white-space: pre-line;';
					var el2=document.createElement("div");
					el2.id="procDescPP"+iteration;
					el2.name="procDescPP"+iteration;
					var textNode = document.createTextNode(data.procDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					var cell23 = row.insertCell(3);
					var el23=document.createElement("div");
					el23.id="procDescUserPP"+iteration;
					el23.name="procDescUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el23.appendChild(textNode);
					cell23.appendChild(el23);
				}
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
							document.getElementById('referralRowPP').style="display:none";
						}
					}
				});
			}
			function addRowToReffernceTablePP(data){
				var mlastRow=document.getElementById('reffTblPP').rows.length-1;
				var tbl = document.getElementById('reffTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('From Speciality');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('From Doctor');
					cell3.appendChild(textNode);
					var cell1 = row.insertCell(3);
					var textNode = document.createTextNode('To Speciality');
					cell1.appendChild(textNode);
					var cell4 = row.insertCell(4);
					var textNode = document.createTextNode('To Doctor');
					cell4.appendChild(textNode);
					var cell5 = row.insertCell(5);
					var textNode = document.createTextNode('Remarks');
					cell5.appendChild(textNode);
					var cell55 = row.insertCell(6);
					var textNode = document.createTextNode('Generated By');
					cell55.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('reffTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'reffCheckPP' + iteration;
					el0.id 		= 	'reffCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="frmSpclPP"+iteration;
					el1.name="frmSpclPP"+iteration;
					var textNode = document.createTextNode(data.frmSpeciality);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					var el2=document.createElement("div");
					el2.id="fromDocPP"+iteration;
					el2.name="fromDocPP"+iteration;
					var textNode = document.createTextNode(data.frmDocName);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --3
					var cell1 = row.insertCell(3);
					var el1=document.createElement("div");
					el1.id="toSpclPP"+iteration;
					el1.name="toSpclPP"+iteration;
					var textNode = document.createTextNode(data.toSpeciality);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --4
					var cell2 = row.insertCell(4);
					var el2=document.createElement("div");
					el2.id="toDocPP"+iteration;
					el2.name="toDocPP"+iteration;
					var textNode = document.createTextNode(data.toDocName);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --5
					var cell2 = row.insertCell(5);
					cell2.style='text-align:left;white-space: pre-line;';
					var el2=document.createElement("div");
					el2.id="reffRemrksPP"+iteration;
					el2.name="reffRemrksPP"+iteration;
					var textNode = document.createTextNode(data.reffNotes);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --5
					var cell22 = row.insertCell(6);
					var el22=document.createElement("div");
					el22.id="reffUserPP"+iteration;
					el22.name="reffUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el22.appendChild(textNode);
					cell22.appendChild(el22);
				}
			}
			
			function getPhysicianAdviceForPP(epdId,epdType,docId,tatId){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getPhysicianAdviceForPP&episodeId="+epdId+"&episodeType="+epdType+"&docId="+docId+"&tatId="+tatId,
					dataType:"json",
					success: function(data){ 

						if(data.Messages.length){
							$.each(data.Messages, function(i,data){ //alert(JSON.stringify(data));
							let remarks = data.remarks.replace(/\t/g, "").trim();
							
								if(data.advice!='' && remarks!=null && remarks!='' && epdType=='ipd'){ 
									addRowToPhysicianAdvTablePP(data);
								}else if(data.advice!=''){
									addRowToPhysicianAdvTablePPOPD(data);// added By Anil Kumar For OPD Recommendations
								}
								if(data.isAdmAdvice==1 && data.admissionAdvice!=null && data.admissionAdvice!="" && epdType!='ipd' ){
									addRowToAdmissionAdviceTablePP(data); 
								} 
								// added by anilkumar for mecical leave 
								if(data.MedicalLeaveFlag==1){  //alert("1");
								addRowToMedicalLeaveRecommendationsPP(data);
							document.getElementById('MedicalLeaveRecommendations').style="display";

							}else if(data.MedicalLeaveFlag==0){ 
								addRowToMedicalLeaveRecommendationsPP(data);
								document.getElementById('MedicalLeaveRecommendations').style="display";
							}else{}
							});
						}else{
							document.getElementById('adviceRowPP').style="display:none";
							document.getElementById('adviceAdmissionRowPP').style="display:none";
							document.getElementById('MedicalLeaveRecommendations').style="display:none";
						}
					}
				});
			}   
			// added Anil kumar for  Medical Leave
		function addRowToMedicalLeaveRecommendationsPP(data){//alert("2");
		var mlastRow=document.getElementById('MedicalLeaveRecommendationsPP').rows.length-1;
		var tbl = document.getElementById('MedicalLeaveRecommendationsPP');
		var lastRow = tbl.rows.length;
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow);
		if(lastRow ==0)
			$(row).addClass('hder'); 
		if(mlastRow==-1) {
			var cell0 = row.insertCell(0);
			var textNode = document.createTextNode('Print');
			cell0.appendChild(textNode);
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode('Medical Leave Recommendations');
			cell2.appendChild(textNode);
			var cell33 = row.insertCell(2);
			var textNode = document.createTextNode('Generated By');
			cell33.appendChild(textNode);
			var iteration = 1;
			var row = tbl.insertRow(1);
			mlastRow=0;
		}
		document.getElementById('MedicalLeaveRecommendationsPPL').value=iteration;
		if(mlastRow>=0){
           while (tbl.rows.length > 1) {
        tbl.deleteRow(1); 
		}
	var row = tbl.insertRow(1);
	var cell0 = row.insertCell(0);
    var el0 = document.createElement('input');
    el0.type = 'checkbox';
    el0.name = 'MedicalLeaveCheckPP' + (tbl.rows.length - 1); // Use the current row count for the name and ID
    el0.id = 'MedicalLeaveCheckPP' + (tbl.rows.length - 1);
    el0.checked = true;
    cell0.appendChild(el0);
	var cell1 = row.insertCell(1);
    cell1.style = 'text-align:left;white-space: pre-line;';
    var el1 = document.createElement("div");
    el1.id = "MedicalLeaveTextPP" + (tbl.rows.length - 1);
    el1.name = "MedicalLeaveTextPP" + (tbl.rows.length - 1);
    var textNode="";
	if(data.NumberOfDays != 0){
	 textNode =  document.createTextNode("Yes, number of Days: " + data.NumberOfDays);
    }else{
     textNode =  document.createTextNode("No");
    }
    el1.appendChild(textNode);
    cell1.appendChild(el1);

    var cell2 = row.insertCell(2);
    var el2 = document.createElement("div");
    el2.id = "adviceAdmissionUserPP" + (tbl.rows.length - 1);
    el2.name = "adviceAdmissionUserPP" + (tbl.rows.length - 1);
    var textNodeAdvice = document.createTextNode(data.adviceBy);
    el2.appendChild(textNodeAdvice);
    cell2.appendChild(el2);

    document.getElementById('MedicalLeaveRecommendationsPPL').value = tbl.rows.length - 1;
		}
	}
				function addRowToPhysicianAdvTablePP(data) {
				var tbl = document.getElementById('adviceTblPP');
				
				tbl.innerHTML = '';  
				var lastRow = tbl.rows.length;
				var iteration = lastRow;

				var row = tbl.insertRow(lastRow);

				if (lastRow == 0) {
					$(row).addClass('hder');

					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);

					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Advice test');
					cell2.appendChild(textNode);

					var cell33 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell33.appendChild(textNode);

					iteration = 1;
					row = tbl.insertRow(1); 
				}
				document.getElementById('adviceTblPPL').value = iteration;
				var cell0 = row.insertCell(0);
				var el0 = document.createElement('input');
				el0.type = 'checkbox';
				el0.name = 'adviceCheckPP' + iteration;
				el0.id = 'adviceCheckPP' + iteration;
				el0.checked = true;
				cell0.appendChild(el0);
				var cell1 = row.insertCell(1);
				cell1.style = 'text-align:left;white-space: pre-line;';
				var el1 = document.createElement("div");
				el1.id = "adviceTextPP" + iteration;
				el1.name = "adviceTextPP" + iteration;
				var textNode = document.createTextNode(data.advice);
				el1.appendChild(textNode);
				cell1.appendChild(el1);
				var cell23 = row.insertCell(2);
				var el23 = document.createElement("div");
				el23.id = "adviceUserPP" + iteration;
				el23.name = "adviceUserPP" + iteration;
				var textNode = document.createTextNode(data.adviceBy);
				el23.appendChild(textNode);
				cell23.appendChild(el23);
			}
				function addRowToPhysicianAdvTablePPOPD(data){ //alert("----"+JSON.stringify(data));
					var mlastRow=document.getElementById('adviceTblPP').rows.length-1;
					var tbl = document.getElementById('adviceTblPP');
					var lastRow = tbl.rows.length;
					var iteration = lastRow;
					var row = tbl.insertRow(lastRow);
					if(lastRow ==0)
						$(row).addClass('hder'); 
					
					if(mlastRow==-1) {
						var cell0 = row.insertCell(0);
						var textNode = document.createTextNode('Print');
						cell0.appendChild(textNode);
						var cell2 = row.insertCell(1);
						var textNode = document.createTextNode('Advice test');
						cell2.appendChild(textNode);
						var cell33 = row.insertCell(2);
						var textNode = document.createTextNode('Generated By');
						cell33.appendChild(textNode);
						var iteration = 1;
						var row = tbl.insertRow(1);
						mlastRow=0;
					}
					document.getElementById('adviceTblPPL').value=iteration;
					if(mlastRow>=0){
						// if(data.admissionAdvice!=null){
						// create a new cell  --0 or Index
						var cell0 	= 	row.insertCell(0);
						var el0 	= 	document.createElement('input');
						el0.type 	= 	'checkbox';
						el0.name 	= 	'adviceCheckPP' + iteration;
						el0.id 		= 	'adviceCheckPP' + iteration;
						el0.checked	=	true;
						cell0.appendChild(el0);
						// create a new cell  --1
						var cell1 = row.insertCell(1);
						cell1.style='text-align:left;white-space: pre-line;';
						var el1=document.createElement("div");
						el1.id="adviceTextPP"+iteration;
						el1.name="adviceTextPP"+iteration;
						var textNode = document.createTextNode(data.advice);
						el1.appendChild(textNode);
						cell1.appendChild(el1);
						
						var cell23 = row.insertCell(2);
						var el23=document.createElement("div");
						el23.id="adviceUserPP"+iteration;
						el23.name="adviceUserPP"+iteration;
						var textNode = document.createTextNode(data.adviceBy);
						el23.appendChild(textNode);
						cell23.appendChild(el23);
					//}
				  }
				}
			//Advice Admission
			function addRowToAdmissionAdviceTablePP(data){
				var mlastRow=document.getElementById('adviceAdmissionTblPP').rows.length-1;
				var tbl = document.getElementById('adviceAdmissionTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Advice Admission');
					cell2.appendChild(textNode);
					var cell33 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell33.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('adviceAdmissionTblPPL').value=iteration;
				if(mlastRow>=0){  
					// create a new cell  --0 or Index   
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'adviceAdmissionCheckPP' + iteration;
					el0.id 		= 	'adviceAdmissionCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.style='text-align:left;white-space: pre-line;';
					var el1=document.createElement("div");
					el1.id="adviceAdmissionTextPP"+iteration;
					el1.name="adviceAdmissiontyTextPP"+iteration;
					var textNode="";
					if(data.admissionAdvice!=null){
					 textNode = document.createTextNode(data.admissionAdvice);
					 el1.appendChild(textNode);
					}
					
					cell1.appendChild(el1);
					
					var cell23 = row.insertCell(2);
					var el23=document.createElement("div");
					el23.id="adviceAdmissionUserPP"+iteration;
					el23.name="adviceAdmissionUserPP"+iteration;
					var textNode = document.createTextNode(data.adviceBy);
					el23.appendChild(textNode);
					cell23.appendChild(el23);
				}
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
					document.getElementById('pendingIvestigationsPP').style="display:none";
				}
			}
		});
	}
			
			function addRowToPendingInvestigationTablePP(data){
				var mlastRow=document.getElementById('pendingIvestigationsTblPP').rows.length-1;
				var tbl = document.getElementById('pendingIvestigationsTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Pending Investigatons');
					cell2.appendChild(textNode);
					var cell33 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell33.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('pendingIvestigationsTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'pendingInvestPP' + iteration;
					el0.id 		= 	'pendingInvestPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.style='text-align:left;white-space: pre-line;';
					var el1=document.createElement("div");
					el1.id="pendingInvestTextPP"+iteration;
					el1.name="pendingInvestTextPP"+iteration;
					var textNode = document.createTextNode(data.PendingInvestigations);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					var cell23 = row.insertCell(2);
					var el23=document.createElement("div");
					el23.id="pendingInvestUserPP"+iteration;
					el23.name="pendingInvestUserPP"+iteration;
					var textNode = document.createTextNode(data.adviceBy);
					el23.appendChild(textNode);
					cell23.appendChild(el23);
				}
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
									}
								}else{
									addRowToFollowUpAdviceTablePP(data);
								}
							});
						}else{
							document.getElementById('followupAdvicePP').style="display:none";
						}
					}
				});
			}
			
			function addRowToFollowUpAdviceTablePP(data){
				
				var mlastRow=document.getElementById('followupAdviceTblPP').rows.length-1;
				var tbl = document.getElementById('followupAdviceTblPP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Followup Advice');
					cell2.appendChild(textNode);
					var cell33 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell33.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('followupAdviceTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'followupAdvicePP' + iteration;
					el0.id 		= 	'followupAdvicePP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.style='text-align:left;white-space: pre-line;';
					var el1=document.createElement("div");
					el1.id="followupAdvicePPTextPP"+iteration;
					el1.name="followupAdvicePPTextPP"+iteration;
					var textNode = document.createTextNode(data.followupAdvice);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					var cell23 = row.insertCell(2);
					var el23=document.createElement("div");
					el23.id="followupAdvicePPUserPP"+iteration;
					el23.name="followupAdvicePPUserPP"+iteration;
					var textNode = document.createTextNode(data.followedupBy);
					el23.appendChild(textNode);
					cell23.appendChild(el23);
				}
				
			}
			
			function addRowToNextAppointmentDateTablePP(data){
				var mlastRow=document.getElementById('nextAppointmentTablePP').rows.length-1;
				var tbl = document.getElementById('nextAppointmentTablePP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
					$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell0 = row.insertCell(0);
					var textNode = document.createTextNode('Print');
					cell0.appendChild(textNode);
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Next Appointment Date');
					cell2.appendChild(textNode);
					var cell33 = row.insertCell(2);
					var textNode = document.createTextNode('Generated By');
					cell33.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('nextAppointmentTableLengthPP').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'nextApptDatePP' + iteration;
					el0.id 		= 	'nextApptDatePP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					cell1.style='text-align:left;white-space: pre-line;';
					var el1=document.createElement("div");
					el1.id="nextApptDateTextPP"+iteration;
					el1.name="nextApptDateTextPP"+iteration;
					var textNode = document.createTextNode(data.nextAppointmentDate);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					var cell23 = row.insertCell(2);
					var el23=document.createElement("div");
					el23.id="nextApptDateUserPP"+iteration;
					el23.name="nextApptDateUserPP"+iteration;
					var textNode = document.createTextNode(data.followedupBy);
					el23.appendChild(textNode);
					cell23.appendChild(el23);
				}
				
			}
			
			function getScheduleDetailsOfPatientPP(patVal,tatId){
				if(document.getElementById("appointmentTableLengthPP").value!="" && document.getElementById("appointmentTableLengthPP").value>0){
					$("#appointmentTablePP tr").remove();
					document.getElementById("appointmentTableLengthPP").value=0;
				}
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
										}
									}
								});	
							});
						}else{
							document.getElementById('nextAppointRowPP').style="display:none";
						}
					}
				});
			}
			
			function addRowAppointmentDetailsPP(scheData) {
				var mlastRow=document.getElementById('appointmentTablePP').rows.length-1;
				var tbl = document.getElementById('appointmentTablePP');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell11 = row.insertCell(0);
					var textNode11 = document.createTextNode('Print');
					cell11.appendChild(textNode11);
					var cell1 = row.insertCell(1);
					var textNode1 = document.createTextNode('ScheduleID');
					cell1.appendChild(textNode1);
					var cell2 = row.insertCell(2);
					var textNode2 = document.createTextNode('PatientId');
					cell2.appendChild(textNode2);
					var cell3 = row.insertCell(3);
					var textNode3 = document.createTextNode('Schedule Date');
					cell3.appendChild(textNode3);
					var cell4 = row.insertCell(4);
					var textNode4 = document.createTextNode('From Time');
					cell4.appendChild(textNode4);
					var cell5 = row.insertCell(5);
					var textNode5 = document.createTextNode('To Time');
					cell5.appendChild(textNode5);
					var cell6 = row.insertCell(6);
					var textNode6 = document.createTextNode('Doctor Name');
					cell6.appendChild(textNode6);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('appointmentTableLengthPP').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell01 	= 	row.insertCell(0);
					var el01 	= 	document.createElement('input');
					el01.type 	= 	'checkbox';
					el01.name 	= 	'nextappPP' + iteration;
					el01.id 	= 	'nextappPP' + iteration;
					el01.checked	=	true;
					cell01.appendChild(el01);
					
					var cell0 = row.insertCell(1);
					var el0=document.createElement("div");
					el0.id="schPP"+iteration;
					el0.name="schPP"+iteration;
					var textNode = document.createTextNode(scheData.scheId);
					el0.appendChild(textNode);
					cell0.appendChild(el0);
					
					var cell10 = row.insertCell(2);
					var el10=document.createElement("div");
					el10.id="patPP"+iteration;
					el10.name="patPP"+iteration;
					var textNode = document.createTextNode(scheData.PatId);
					el10.appendChild(textNode);
					cell10.appendChild(el10);
					
					var cell30 = row.insertCell(3);
					var el30=document.createElement("div");
					el30.id="scdatePP"+iteration;
					el30.name="scdatePP"+iteration;
					var textNode = document.createTextNode(scheData.scheDate);
					el30.appendChild(textNode);
					cell30.appendChild(el30);
					
					var cell40 = row.insertCell(4);
					var el40=document.createElement("div");
					el40.id="scfrtimePP"+iteration;
					el40.name="scfrtimePP"+iteration;
					var textNode = document.createTextNode(scheData.scFromtime);
					el40.appendChild(textNode);
					cell40.appendChild(el40);
					
					var cell50 = row.insertCell(5);
					var el50=document.createElement("div");
					el50.id="sctotimePP"+iteration;
					el50.name="sctotimePP"+iteration;
					var textNode = document.createTextNode(scheData.scTotime);
					el50.appendChild(textNode);
					cell50.appendChild(el50);
					
					var cell60 = row.insertCell(6);
					var el60=document.createElement("div");
					el60.id="docPP"+iteration;
					el60.name="docPP"+iteration;
					var textNode = document.createTextNode(scheData.docName);
					el60.appendChild(textNode);
					cell60.appendChild(el60);
				}
			}	
		</script>		
	</head>
	<body>	
		<div id="content">            
            <div id="wrapper1">
				<div style="" id="titletxt">
					<h3>Clinical Note</h3>
				</div>
				<form id="printPreviewForm" name="printPreviewForm" method="POST">
					<table style="border:2px solid #000; font-size:13px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
						<!-- <tr>
							<td>
								<strong>Patient ID:</strong>  <label id="patientIdPP">-</label>
							</td>
							<td>
								<strong>Patient Name:</strong>  <label id="patientName">-</label>
							</td>
						</tr>
						<tr>	
							<td>
								<strong>Age/Gender:</strong>  <label id="age">-</label> / <label id="gender">-</label>
							</td>
							<td>
								<strong>Encounter ID:</strong>  <label id="episodeId">-</label>
							</td>
						</tr>
						<tr>	
							<td>
								<strong>Speciality:</strong>  <label id="speciality">-</label>
							</td>
							<td>
								<strong>Attending Doctor:</strong>  <label id="attndDoc">-</label>
							</td>
						</tr>
						<tr>	
							<td>
								<strong><label id="admsnDateTilte">Admission Date:</label></strong>  <label id="admsnDate"></label>
							</td>
							<td>
								<strong>Discharge Date:</strong>  <label id="dischargeDate"></label>
							</td>
						</tr> -->
						<tr >
							<td width="19%" ><b>Patient ID</b></td>
							<td width="4%" >:</td>
							<td><label id="patientIdPP">-</label></td>
							
							<td width="19%" ><b>Patient Name</b></td>
							<td width="4%" >:</td>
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
							<td><label id="speciality"></b></label></td>
							<!-- <td><b>Attending Doctor</b></td> -->
							<td><strong><label id="attendingDoctorLbl">Attending Doctor</label></strong></td>
							<td>:</td>
							<td><label id="attndDoc"></label></td>
						</tr>
						<tr >	
							<td><strong><label id="admsnDateTilte">Admission Date</label></strong></td>
							<td>:</td>
							<td><label id="admsnDate">-</label></td>
							<td id="dischargedateTitle"><b>Discharge Date</b></td>
							<td id="dischareDatescmicolan">:</td>
							<td><label id="dischargeDate">-</label></td>
						</tr>
					</table>
					<table width="100%" border="0">
						<tr id="ccRowPP">
							<td>
								<fieldset class="step">
									<legend>Chief Complaints</legend>
								</fieldset>
							</td>
						</tr>
					  <tr>
						<td><table class="odd" id="ccTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="ccTblPPL" id="ccTblPPL" />
						</td>
					  </tr>
					  <tr id="patHistRowPP">
						<td ><fieldset class="step">
						  <legend>History Of Presenting Illness</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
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
					  <tr>
						<td><table class="odd" id="painScoreTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="painScoreTblPPL" id="painScoreTblPPL" />
						</td>
					  </tr>
					  
					   <tr id="examination">
						<td ><fieldset class="step">
						  <legend>Examination</legend>
						  </fieldset></td>
					  </tr>
					   
					   <tr>
						<td><table class="odd" id="examinationTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="examinationTblPPL" id="examinationTblPPL" />
						</td>
					  </tr>
					  
					   <tr id="allergiesPP">
						<td ><fieldset class="step">
						  <legend>Allergies</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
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
					  <tr>
						<td><table class="odd" id="medHistTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="medHistTblPPL" id="medHistTblPPL" />
						</td>
					  </tr>
					  <tr id="surgRowPP">
						<td ><fieldset class="step">
						  <legend>Past Surgical History</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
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
					  <tr>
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
					  <tr>
						<td><table class="odd" id="famHistTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="famHistTblPPL" id="famHistTblPPL" />
						</td>
					  </tr>
					  <tr id="perHistRowPP">
						<td ><fieldset class="step">
						  <legend>Social History</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="persHistTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="persHistTblPPL" id="persHistTblPPL" />
						</td>
					  </tr>
					  <!--<tr id="coMorbidRowPP">
						<td ><fieldset class="step">
						  <legend>Co-Morbid History</legend>
						  </fieldset></td>
					  </tr>-->
					  <tr>
						<td><table class="odd" id="coMorbidTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="coMorbidTblPPL" id="coMorbidTblPPL" />
						</td>
					  </tr>
					  <tr id="medicationRowPP">
						<td ><fieldset class="step">
						  <legend>Medication History</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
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
					  <tr>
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
					  <tr>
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
					  <tr>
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
					  <tr>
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
					  <tr>
						<td><table class="odd" id="vitalsTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="vitalsTblPPL" id="vitalsTblPPL" />
						</td>
					  </tr>
					  <tr id="rosRowPP">
						<td ><fieldset class="step">
						  <legend>Review Of System</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="rosTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="rosTblPPL" id="rosTblPPL" />
						</td>
					  </tr>
					  <tr id="genExaminationRowPP">
						<td ><fieldset class="step">
						  <legend>General Examination</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="genExamTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="genExamTblPPL" id="genExamTblPPL" />
						</td>
					  </tr>
					  <tr>
						<td ><fieldset class="step">
						  <legend>Provisional Diagnosis</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="provDiagnosisTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="provDiagnosisTblPPL" id="provDiagnosisTblPPL" />
						</td>
					  </tr>
					  <tr>
						<td><fieldset class="step">
						  <legend>Final Diagnosis</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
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
						</td>
					  </tr>
					  <tr>
						<td><fieldset class="step">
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
					  <tr id="dietRowPP">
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
					  <tr id="genInstructionRowPP">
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
					  <tr id="recProcedureRowPP">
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
					  <tr id="adviceRowPP">
						<td><fieldset class="step">
						  <legend>Recommendations</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td><table class="odd" id="adviceTblPP" border="0" width="100%">
						  </table>
						  <input type="hidden" name="adviceTblPPL" id="adviceTblPPL" />
						</td>
					  </tr>
					  <tr>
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
				<tr id="MedicalLeaveRecommendations" style="display:none">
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
              		<tr id="pendingIvestigationsPP">
                		<td><fieldset class="step">
                  		<legend>Pending Investigations</legend>
                  		</fieldset></td>
              		</tr>
              		<tr>
                	<td><table class="odd" id="pendingIvestigationsTblPP" border="0" width="100%">
                  		 </table>
                  		 <input type="hidden" name="pendingIvestigationsTblPPL" id="pendingIvestigationsTblPPL" />
                	</td>
              		</tr>
              		
					  <tr id="referralRowPP">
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
					  <tr id="nextAppointRowPP">
						<td><fieldset class="step">
						  <legend>Follow Up Date</legend>
						  </fieldset></td>
					  </tr>
					  <tr>
						<td>
							<table id="nextAppointmentTablePP" border="0" width="100%">
								<input type="hidden" name="nextAppointmentTableLengthPP" id="nextAppointmentTableLengthPP" />
							</table>
						</td>
					  </tr>
					  <tr>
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
			  		 <tr>
					 <td>
						<table id="followupAdviceTblPP" border="0" width="100%">
						<input type="hidden" name="followupAdviceTblPPL" id="followupAdviceTblPPL" />
						</table>
					 </td>
			  		 </tr>
					  <tr align="right">
						  <td>
								<table>
									<tr>
										<td id="noteSignOfUser"></td>
										<td id="noteSignOftime"></td>
										<td><input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()"/></td>
									</tr>
								</table>
							</td>
					  </tr>
					</table>
					<input type="hidden" name="patientID" id="patientID"/>
					<input type="hidden" name="episodeID" id="episodeID"/>
					<input type="hidden" name="patNamePP" id="patNamePP"/>
					<input type="hidden" name="patAgePP" id="patAgePP" />
					<input type="hidden" name="phoneNo" id="phoneNo" />
					<input type="hidden" name="payrCategory" id="payrCategory" />
					<input type="hidden" name="patGenderPP" id="patGenderPP" />
					<input type="hidden" name="patAttndDocPP" id="patAttndDocPP" />
					<input type="hidden" name="dischargeDateTime" id="dischargeDateTime" />
					<input type="hidden" name="admissionDateTime" id="admissionDateTime" />
					<input type="hidden" name="episodeType" id="episodeType" />
					<input type="hidden" name="noteSignOfUser1" id="noteSignOfUser1" />
					<input type="hidden" name="noteSignOftime1" id="noteSignOftime1" />
				</form>
			</div>			
        </div>		
	</body>