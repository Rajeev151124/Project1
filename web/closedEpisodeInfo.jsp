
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
		
			window.onload = function() {
				document.getElementById('tab1').click();	
				var epdId='<%=request.getParameter("episodeId")%>';
				var epdType='<%=request.getParameter("episodeType")%>';
				var patId='<%=request.getParameter("patientId")%>';
				var docName='<%=request.getParameter("attndDoc")%>';
				var patName='<%=request.getParameter("patName")%>';
				
				document.getElementById("patientID").innerHTML=patId;
				document.getElementById("patientId").value=patId;
				document.getElementById("episodeID").innerHTML=epdId;
				document.getElementById("episodeId").value=epdId;
				document.getElementById("episodeType").value=epdType;
				document.getElementById("patientName").innerHTML=patName;
				//document.getElementById("gender").innerHTML=window.opener.document.getElementById('gender').innerHTML;
				//document.getElementById("age").innerHTML=window.opener.document.getElementById('years').innerHTML;
				//document.getElementById("attndDoc").innerHTML=docName;
				if(epdType=='OPD' || epdType=='Procedures' || epdType=='Health Check' || epdType=='Diagnostics'){
					$("select[name='templateType'] option[value='dischargeNote']").attr("disabled", true);
				}
				
				if(document.getElementById("ccTblPPL").value>0){
					$("#ccTblPP tr").remove();
					document.getElementById("ccTblPPL").value=0;
				}if(document.getElementById("patientAllergiesTblPPL").value>0){
					$("#patientAllergiesTblPP tr").remove();
					document.getElementById("patientAllergiesTblPPL").value=0;
				}if(document.getElementById("presentIllnessTblPPL").value>0){
					$("#presentIllnessTblPP tr").remove();
					document.getElementById("presentIllnessTblPPL").value=0;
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
				}if(document.getElementById("medicationTblPPL").value>0){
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
				}if(document.getElementById("radResultTblPPL").value>0){
					$("#radResultTblPP tr").remove();
					document.getElementById("radResultTblPPL").value=0;
				}
				
				getChiefComplaintsForPP(epdId,epdType);
				getPatAllergiesForPP(epdId,epdType);
				getPatHistPresentIllnessForPP(epdId,epdType);
				getSurgicalHistoryForPP(epdId,epdType);
				getImmunizationForPP(epdId,epdType);
				getFamilyHistoryForPP(epdId,epdType);
				getPersonalHistoryForPP(epdId,epdType);
				getMedicationHistForPP(epdId,epdType);
				getOccupationalHistForPP(epdId,epdType);
				getMenstrualHistForPP(epdId,epdType);
				getObstetricHistForPP(epdId,epdType);
				getChildBirthForPP(epdId,epdType);
				getROSForPP(epdId,epdType);
				getGenExaminationForPP(epdId,epdType);
				getDiagnosisForPP(epdId,epdType);
				getServicesForPP(epdId,epdType);
				getOpdDrugsForPP(epdId,epdType);
				getIpdDrugsForPP(epdId,epdType);
				getDietForPP(epdId,epdType);
				getGenInstructionsForPP(epdId,epdType);
				getProceduresForPP(epdId,epdType);
				getCrossReferenceForPP(epdId,epdType);
				//getScheduleDetailsOfPatientPP(patId);
				getRadiologyResultForPP(epdId,epdType);
			}
			
			function getChiefComplaintsForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getChiefComplaintsForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToChiefComplaintPP(data);
							});
						}else{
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
					var textNode = document.createTextNode(data.ccName);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					// create a new cell   --2
					var cell2 = row.insertCell(2);
					var el2=document.createElement("div");
					el2.id="ccDescPP"+iteration;
					el2.name="ccDescPP"+iteration;
					var textNode = document.createTextNode(data.ccDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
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
					/*var cell31 = row.insertCell(4);
					var textNode = document.createTextNode('Generated By');
					cell31.appendChild(textNode);*/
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
					/*var cell34 = row.insertCell(4);
					var el34=document.createElement("div");
					el34.id="allUserPP"+iteration;
					el34.name="allUserPP"+iteration;
					var textNode = document.createTextNode(data.ccUser);
					el34.appendChild(textNode);
					cell34.appendChild(el34);*/
				}
			}	
			
			function getPatHistPresentIllnessForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getPatHistPresentIllnessForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToPatHistoryIllnessPP(data);
							});
						}else{
							document.getElementById('patHistRowPP').style="display:none";
						}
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
					var el1=document.createElement("div");
					el1.id="prsntIllDescPP"+iteration;
					el1.name="prsntIllDescPP"+iteration;
					var textNode = document.createTextNode(data.illnessDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
				}
			}
			
			function getSurgicalHistoryForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getSurgicalHistoryForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToSurgicalHistoryTblPP(data);
							});
						}else{
							document.getElementById('surgRowPP').style="display:none";
						}
					}
				});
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
					var el1=document.createElement("div");
					el1.id="surgHistDescPP"+iteration;
					el1.name="surgHistDescPP"+iteration;
					var textNode = document.createTextNode(data.surHistDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
				}
			}
			
			function getImmunizationForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getImmunizationForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToImmunizationTblPP(data);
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
					var el1=document.createElement("div");
					el1.id="immunizationDescPP"+iteration;
					el1.name="immunizationDescPP"+iteration;
					var textNode = document.createTextNode(data.patImmunDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
				}
			}
			
			function getFamilyHistoryForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getFamilyHistoryForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToFamilyHistoryTblPP(data);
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
					var el1=document.createElement("div");
					el1.id="famHistDescPP"+iteration;
					el1.name="famHistDescPP"+iteration;
					var textNode = document.createTextNode(data.famHistDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
				}
			}
			
			function getPersonalHistoryForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getPersonalHistoryForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToPersonalHistoryTblPP(data);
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
					var el2=document.createElement("div");
					el2.id="persHistDescPP"+iteration;
					el2.name="persHistDescPP"+iteration;
					var textNode = document.createTextNode(data.histDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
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
			
			function getMedicationHistForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getMedicationHistForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToMedicationTblPP(data);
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
					var el1=document.createElement("div");
					el1.id="medicationDescPP"+iteration;
					el1.name="medicationDescPP"+iteration;
					var textNode = document.createTextNode(data.medHistDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
				}
			}
			
			function getOccupationalHistForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getOccupationalHistForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToOccupationTblPP(data);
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
					var el1=document.createElement("div");
					el1.id="occupationalDescPP"+iteration;
					el1.name="occupationalDescPP"+iteration;
					var textNode = document.createTextNode(data.occupDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
				}
			}
			
			function getMenstrualHistForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getMenstrualHistForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToMenstrualTablePP(data);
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
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('menstrualTblPPL').value=iteration;
				if(mlastRow>=0){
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
					var el6=document.createElement("div");
					el6.id="menHistDescPP"+iteration;
					el6.name="menHistDescPP"+iteration;
					var textNode = document.createTextNode(data.menstDesc);
					el6.appendChild(textNode);
					cell6.appendChild(el6);
				}
			}
			
			function getObstetricHistForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getObstetricHistForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToObstetricHistTablePP(data);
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
					mlastRow=0;
				}
				document.getElementById('obstetricTblPPL').value=iteration;
				if(mlastRow>=0){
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
			
			function getChildBirthForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getChildBirthForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToChildBirthTablePP(data);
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
			
			function getROSForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getROSForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToROSTablePP(data);
							});
						}else{
							document.getElementById('rosRowPP').style="display:none";
						}
					}
				});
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
					cell2.align="left";
					var el2=document.createElement("div");
					el2.id="rosCommentsPP"+iteration;
					el2.name="rosCommentsPP"+iteration;
					var textNode = document.createTextNode(data.rosDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
				}
			}
			
			function getGenExaminationForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getGenExaminationForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToGenExaminationTablePP(data);
							});
						}else{
							document.getElementById('genExaminationRowPP').style="display:none";
						}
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
					cell2.align="left";
					var el2=document.createElement("div");
					el2.id="genExamRmrkPP"+iteration;
					el2.name="genExamRmrkPP"+iteration;
					var textNode = document.createTextNode(data.genExamDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
				}
			}
			
			function getDiagnosisForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getDiagnosisForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								if(data.diagType=='Final'){
									addRowToFinalDiagnosisTablePP(data);
								}else{
									addRowToProvDiagnosisTablePP(data);
								}
								
							});
						}else{
							if(document.getElementById("provDiagnosisTblPPL").value==0){
								document.getElementById('provDiagnosisRowPP').style="display:none";
							}
							if(document.getElementById("finalDiagnosisTblPPL").value==0){
								document.getElementById('finalDiagnosisRowPP').style="display:none";
							}
						}
					}
				});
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
					var el2=document.createElement("div");
					el2.id="provRmrkPP"+iteration;
					el2.name="provRmrkPP"+iteration;
					var textNode = document.createTextNode(data.diagDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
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
					var el2=document.createElement("div");
					el2.id="finalRmrkPP"+iteration;
					el2.name="finalRmrkPP"+iteration;
					var textNode = document.createTextNode(data.diagDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
				}
			}
			
			function getServicesForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getServicesForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToServicesTablePP(data);
							});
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
					var cell2 = row.insertCell(1);
					var textNode = document.createTextNode('Service Group');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Department');
					cell3.appendChild(textNode);
					var cell4 = row.insertCell(3);
					var textNode = document.createTextNode('Service');
					cell4.appendChild(textNode);
					var cell5 = row.insertCell(4);
					var textNode = document.createTextNode('Frequency');
					cell5.appendChild(textNode);
					var cell6 = row.insertCell(5);
					var textNode = document.createTextNode('UOM');
					cell6.appendChild(textNode);
					var cell7 = row.insertCell(6);
					var textNode = document.createTextNode('Duration');
					cell7.appendChild(textNode);
					var cell8 = row.insertCell(7);
					var textNode = document.createTextNode('Reason For Procedure');
					cell8.appendChild(textNode);
					var cell9 = row.insertCell(8);
					var textNode = document.createTextNode('Comments');
					cell9.appendChild(textNode);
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
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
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
					var el2=document.createElement("div");
					el2.id="servFreqPP"+iteration;
					el2.name="servFreqPP"+iteration;
					var textNode = document.createTextNode(data.serDosage);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					var cell2 = row.insertCell(5);
					var el2=document.createElement("div");
					el2.id="servUOMPP"+iteration;
					el2.name="servUOMPP"+iteration;
					var textNode = document.createTextNode(data.serDurationUOM);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					var cell2 = row.insertCell(6);
					var el2=document.createElement("div");
					el2.id="servDurationPP"+iteration;
					el2.name="servDurationPP"+iteration;
					var textNode = document.createTextNode(data.serPhDuration);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					var cell2 = row.insertCell(7);
					var el2=document.createElement("div");
					el2.id="servReasnPP"+iteration;
					el2.name="servReasnPP"+iteration;
					var textNode = document.createTextNode(data.serReasnFrProc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					var cell2 = row.insertCell(8);
					var el2=document.createElement("div");
					el2.id="servCommntsPP"+iteration;
					el2.name="servCommntsPP"+iteration;
					var textNode = document.createTextNode(data.serRemarks);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
				}
			}
			
			function getOpdDrugsForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getOpdDrugsForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							document.getElementById('drugsRowPP').style="table-row";
							$.each(data.Messages, function(i,data){
								addRowToOPDDrugsTablePP(data);
							});
						}else{
							document.getElementById('drugsRowPP').style="display:none";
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
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('drugsTblPPL').value=iteration;
				document.getElementById('drugsTblTyp').value='opd';
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'opdDrugCheckPP' + iteration;
					el0.id 		= 	'opdDrugCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					
					var str		=	data.opdDrgDosageQuan+" Dose(s) "+data.opdDrgDosage+" time(s) *  "+data.opdDrgDuration+" "+data.opdDrgDurationUOM;
					str			=	data.opdDrgName +" "+str;
					
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="opdDrgNamePP"+iteration;
					el1.name="opdDrgNamePP"+iteration;
					var textNode = document.createTextNode(str);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
				}
			}
			function getIpdDrugsForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getIpdDrugsForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							document.getElementById('drugsRowPP').style="table-row";
							$.each(data.Messages, function(i,data){
								addRowToIpdDrugsTablePP(data);
							});
						}else{
							document.getElementById('drugsRowPP').style="display:none";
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
					
					var str1	=	data.ipdDrgDosageQuan+" Tab(s) "+data.ipdDrgDosage+" time(s) *  "+data.ipdDrgDuration+" "+data.ipdDrgDurationUOM;
					str1		=	data.ipdDrgName +" "+str1;
					
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="ipdDrgNamePP"+iteration;
					el1.name="ipdDrgNamePP"+iteration;
					var textNode = document.createTextNode(str1);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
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
					var textNode = document.createTextNode('Instuction');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Description');
					cell3.appendChild(textNode);
					var cell4 = row.insertCell(3);
					var textNode = document.createTextNode('Instructed Date');
					cell4.appendChild(textNode);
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
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					var el2=document.createElement("div");
					el2.id="genInstDescPP"+iteration;
					el2.name="genInstDescPP"+iteration;
					var textNode = document.createTextNode(data.genInstDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
					
					// create a new cell  --3
					var cell2 = row.insertCell(3);
					var el2=document.createElement("div");
					el2.id="instDatePP"+iteration;
					el2.name="instDatePP"+iteration;
					var textNode = document.createTextNode(data.genInstStrtDate);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
				}
			}
			
			function getProceduresForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getProceduresForPP&episodeId="+epdId+"&episodeType="+epdType,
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
					var el2=document.createElement("div");
					el2.id="procDescPP"+iteration;
					el2.name="procDescPP"+iteration;
					var textNode = document.createTextNode(data.procDesc);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
				}
			}
			
			function getCrossReferenceForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getCrossReferenceForPP&episodeId="+epdId+"&episodeType="+epdType,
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
					var el2=document.createElement("div");
					el2.id="reffRemrksPP"+iteration;
					el2.name="reffRemrksPP"+iteration;
					var textNode = document.createTextNode(data.reffNotes);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
				}
			}
			/*function getScheduleDetailsOfPatientPP(patVal){
				if(document.getElementById("appointmentTableLengthPP").value!="" && document.getElementById("appointmentTableLengthPP").value>0){
					$("#appointmentTablePP tr").remove();
					document.getElementById("appointmentTableLengthPP").value=0;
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
			}*/
			function getRadiologyResultForPP(epdId,epdType){
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getRadiologyResultForPP&episodeId="+epdId+"&episodeType="+epdType,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,data){
								addRowToRadiologyTablePP(data);
							});
						}else{
							document.getElementById('radResultRowPP').style="display:none";
						}
					}
				});
			}
			function addRowToRadiologyTablePP(data){
				var mlastRow=document.getElementById('radResultTblPP').rows.length-1;
				var tbl = document.getElementById('radResultTblPP');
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
					var textNode = document.createTextNode('Process Desc.');
					cell2.appendChild(textNode);
					var cell3 = row.insertCell(2);
					var textNode = document.createTextNode('Remarks');
					cell3.appendChild(textNode);
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				document.getElementById('radResultTblPPL').value=iteration;
				if(mlastRow>=0){
					// create a new cell  --0 or Index
					var cell0 	= 	row.insertCell(0);
					var el0 	= 	document.createElement('input');
					el0.type 	= 	'checkbox';
					el0.name 	= 	'radProcCheckPP' + iteration;
					el0.id 		= 	'radProcCheckPP' + iteration;
					el0.checked	=	true;
					cell0.appendChild(el0);
					// create a new cell  --1
					var cell1 = row.insertCell(1);
					var el1=document.createElement("div");
					el1.id="radProcDescPP"+iteration;
					el1.name="radProcDescPP"+iteration;
					var textNode = document.createTextNode(data.processDesc);
					el1.appendChild(textNode);
					cell1.appendChild(el1);
					
					// create a new cell  --2
					var cell2 = row.insertCell(2);
					var el2=document.createElement("div");
					el2.id="radProcRemarksPP"+iteration;
					el2.name="radProcRemarksPP"+iteration;
					var textNode = document.createTextNode(data.procResult);
					el2.appendChild(textNode);
					cell2.appendChild(el2);
				}
			}
			
			function openPrintPage(){
				//var left 		= 	(screen.width/2)-(w/2)+85;
				//var top 		= 	(screen.height/2)-(h/2)-32;
				window.open('closedEpisodeInfoPrint.jsp','Clinical Record','toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width=835, height=450');
			}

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
					.append( "<a>" + item.userName +" - "+item.name+"</a>" )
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
					document.getElementById('dateNotesRow').style.display			=	"table-row";
					document.getElementById('generatedByNotesRow').style.display	=	"table-row";
					document.getElementById('notesNameRow').style.display			=	"table-row";
					getTemplateNameAccToTemplateType(val,'templateIdForSearch',epdId);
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
				}else if(val=="dischargeNote"){
					var patId=document.getElementById('patientId').value;
					var epdId=document.getElementById('episodeId').value;
					var epdType=document.getElementById('episodeType').value;
					var url='showclinicalRecordAction.do?dispatch=showClosedEpisodeDischargePrint&patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&templateId='+val+'&epdType='+epdType;
					var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
				}else{
					document.getElementById('dynamicNotesSearchBTN').style.display	=	"table-row";
					document.getElementById('dateNotesRow').style.display			=	"table-row";
					document.getElementById('generatedByNotesRow').style.display	=	"table-row";
					document.getElementById('notesNameRow').style.display			=	"table-row";
					getTemplateNameAccToTemplateType(val,'templateIdForSearch',epdId);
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

			function addRowToOtNotesTbl(data) {
				var mlastRow=document.getElementById('otNotesTbl').rows.length-1;
				var tbl = document.getElementById('otNotesTbl');
				var lastRow = tbl.rows.length;
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				if(lastRow ==0)
				$(row).addClass('hder'); 
				if(mlastRow==-1) {
					var cell11 = row.insertCell(0);
					var textNode11 = document.createTextNode('Surgery Name');
					cell11.appendChild(textNode11);
					var cell1 = row.insertCell(1);
					var textNode1 = document.createTextNode('Surgeon');
					cell1.appendChild(textNode1);
					var cell2 = row.insertCell(2);
					var textNode2 = document.createTextNode('Anesthetist');
					cell2.appendChild(textNode2);
					var cell3 = row.insertCell(3);
					var textNode3 = document.createTextNode('Operation Date');
					cell3.appendChild(textNode3);
					
					var iteration = 1;
					var row = tbl.insertRow(1);
					mlastRow=0;
				}
				//document.getElementById('appointmentTableLengthPP').value=iteration;
				if(mlastRow>=0){
					// if there's no header row in the table, then iteration = lastRow + 1 
					// create a new cell  --0 or Index
					var cell01 	= 	row.insertCell(0);
					var el01 	= 	document.createElement('div');
					var aTag = document.createElement('a');
					aTag.setAttribute('href',"#otNotes");
					aTag.innerHTML = data.otProc;
					aTag.onclick=	function(){
										var url='otNotesView.jsp?otWorklistId='+data.otId;
										var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
									};
					el01.appendChild(aTag);
					cell01.appendChild(el01);
					
					var cell0 = row.insertCell(1);
					var el0=document.createElement("div");
					el0.id="surgeonOT"+iteration;
					el0.name="surgeonOT"+iteration;
					var textNode = document.createTextNode(data.otSurgeon);
					el0.appendChild(textNode);
					cell0.appendChild(el0);
					
					var cell10 = row.insertCell(2);
					var el10=document.createElement("div");
					el10.id="anesOT"+iteration;
					el10.name="anesOT"+iteration;
					var textNode = document.createTextNode(data.otAnes);
					el10.appendChild(textNode);
					cell10.appendChild(el10);
					
					var cell30 = row.insertCell(3);
					var el30=document.createElement("div");
					el30.id="otDate"+iteration;
					el30.name="otDate"+iteration;
					var textNode = document.createTextNode(data.otDate);
					el30.appendChild(textNode);
					cell30.appendChild(el30);
					
				}
			}	
		</script>		
	</head>
	<body>	
		<div id="content">            
            <div id="wrapper1">
				<div class="webfx-main-body">
				<!-- begin tab pane -->
					<div class="tab-pane" id="article-tab">
						<script type="text/javascript">
							tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
						</script>
						<!--  BEGIN OF CHEIF COMPLAINTS  -->
						<div class="tab-page" id="create-page" >
							<h2 id="tab1" class="tab">Clinical Notes</h2>
							<!--  -->
							<form id="printPreviewForm" name="printPreviewForm" method="POST">
								<table width="100%" border="1">
									<tr>
										<td>
											Patient ID:  <strong><label id="patientID">-</label></strong>
										</td>
										<td>
											Patient Name:  <strong><label id="patientName">-</label></strong>
										</td>
									</tr>
									<!--<tr>	
										<td>
											Age:  <strong><label id="age">-</label></strong>
										</td>
										<td>
											Gender:  <strong><label id="gender">-</label></strong>
										</td>
									</tr>-->
									<tr>	
										<td colspan="2">
											Encounter ID:  <strong><label id="episodeID">-</label></strong>
										</td>
										<!--<td>
											Attending Doctor:  <strong><label id="attndDoc">-</label></strong>
										</td>-->
									</tr>
								</table>
								<table width="100%" border="0">
									<tr id="ccRowPP">
										<td><fieldset class="step">
										<legend>Chief Complaints</legend>
										</fieldset></td>
									</tr>
									<tr>
										<td><table class="odd" id="ccTblPP" border="0" width="100%">
										</table>
										<input type="hidden" name="ccTblPPL" id="ccTblPPL" />
										</td>
									</tr>
									<tr id="allergiesPP">
										<td ><fieldset class="step">
											<legend>Allergies</legend>
											</fieldset></td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="patientAllergiesTblPP" border="0" width="100%">
											</table>
											<input type="hidden" name="patientAllergiesTblPPL" id="patientAllergiesTblPPL" />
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
									<tr id="surgRowPP">
										<td ><fieldset class="step">
										<legend>Past Medical / Surgical History</legend>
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
										<td>
											<table class="odd" id="obstetricTblPP" border="0" width="100%">
											</table>
											<input type="hidden" name="obstetricTblPPL" id="obstetricTblPPL" />
										</td>
									</tr>
									<tr id="childBirthRowPP">
										<td>
											<fieldset class="step">
												<legend>Child Birth History</legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="birthTblPP" border="0" width="100%">
											</table>
											<input type="hidden" name="birthTblPPL" id="birthTblPPL" />
										</td>
									</tr>
									<tr id="rosRowPP">
										<td>
											<fieldset class="step">
												<legend>Review Of System</legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="rosTblPP" border="0" width="100%">
											</table>
											<input type="hidden" name="rosTblPPL" id="rosTblPPL" />
										</td>
									</tr>
									<tr id="genExaminationRowPP">
										<td >
											<fieldset class="step">
												<legend>General Examination</legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="genExamTblPP" border="0" width="100%">
											</table>
											<input type="hidden" name="genExamTblPPL" id="genExamTblPPL" />
										</td>
									</tr>
									<tr id="provDiagnosisRowPP">
										<td >
											<fieldset class="step">
												<legend>Provisional Diagnosis</legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="provDiagnosisTblPP" border="0" width="100%"></table>
											<input type="hidden" name="provDiagnosisTblPPL" id="provDiagnosisTblPPL" />
										</td>
									</tr>
									<tr id="finalDiagnosisRowPP">
										<td>
											<fieldset class="step">
												<legend>Final Diagnosis</legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="finalDiagnosisTblPP" border="0" width="100%"></table>
											<input type="hidden" name="finalDiagnosisTblPPL" id="finalDiagnosisTblPPL" />
										</td>
									</tr>
									<tr id="servicesRowPP">
										<td>
											<fieldset class="step">
												<legend>Services</legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="servicesTblPP" border="0" width="100%"></table>
											<input type="hidden" name="servicesTblPPL" id="servicesTblPPL" />
										</td>
									</tr>
									<tr id="drugsRowPP">
										<td>
											<fieldset class="step">
												<legend>Drugs</legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="drugsTblPP" border="0" width="100%"></table>
											<input type="hidden" name="drugsTblPPL" id="drugsTblPPL" />
											<input type="hidden" name="drugsTblTyp" id="drugsTblTyp" />
										</td>
									</tr>
									<tr id="dietRowPP">
										<td>
											<fieldset class="step">
												<legend>Diet</legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="dietTblPP" border="0" width="100%"></table>
											<input type="hidden" name="dietTblPPL" id="dietTblPPL" />
										</td>
									</tr>
									<tr id="genInstructionRowPP">
										<td>
											<fieldset class="step">
												<legend>General Instruction</legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="genInstTblPP" border="0" width="100%"></table>
											<input type="hidden" name="genInstTblPPL" id="genInstTblPPL" />
										</td>
									</tr>
									<tr id="recProcedureRowPP">
										<td>
											<fieldset class="step">
											<legend>Record Procedure</legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="procTblPP" border="0" width="100%"></table>
											<input type="hidden" name="procTblPPL" id="procTblPPL" />
										</td>
									</tr>
									<tr id="referralRowPP">
										<td>
											<fieldset class="step">
												<legend>Referral</legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="reffTblPP" border="0" width="100%"></table>
											<input type="hidden" name="reffTblPPL" id="reffTblPPL" />
										</td>
									</tr>
									<tr id="radResultRowPP">
										<td>
											<fieldset class="step">
												<legend>Radiology Result</legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td>
											<table class="odd" id="radResultTblPP" border="0" width="100%"></table>
											<input type="hidden" name="radResultTblPPL" id="radResultTblPPL" />
										</td>
									</tr>
									<!--<tr id="nextAppointRowPP">
										<td>
											<fieldset class="step">
												<legend>Next Appointment Details</legend>
											</fieldset>
										</td>
									</tr>
									<tr>
										<td>
											<table id="appointmentTablePP" border="0" width="100%">
												<input type="hidden" name="appointmentTableLengthPP" id="appointmentTableLengthPP" />
											</table>
										</td>
									</tr>-->
									<tr align="right">
										<td><input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()"/></td>
									</tr>
									<input type="hidden" name="patNamePP" id="patNamePP"/>
									<input type="hidden" name="patAgePP" id="patAgePP" />
									<input type="hidden" name="patGenderPP" id="patGenderPP" />
									<input type="hidden" name="patAttndDocPP" id="patAttndDocPP" />
								</table>
							</form>
						</div>
						<!-- New Tab -->
						<div class="tab-page" id="search-page" >
							<h2 id="tab2" class="tab">Dynamic Notes</h2>
							<form  name="clinicalForm" id="clinicalForm">
								<table width="100%">
									<tr id="dateNotesRow"> 
										<td align="right" width="50%">Date [From-To]</td>
										<td align="left" width="50%">
											<input type="text" id="templateFromDate" name="templateFromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker" readonly /> -
											<input type="text" id="templateToDate" name="templateToDate" class="input_field_medium validate[custom[custdate],future[#templateFromDate],past[now]] text-input datepicker" readonly />
										</td>
									</tr>
									<tr id="generatedByNotesRow">
										<td align="right" width="50%">Generated By</td>
										<td align="left" width="50%">
											<input type="text" id="templateGenBy" name="templateGenBy" class="input_field_medium"/>
											<input type="button" value="Clear" id="templateGenByClear" name="templateGenByClear" />
										</td>
									</tr>
									<tr id="dynamicNotesCatRow">
										<td align="right" width="50%">Note Category</td>
										<td align="left" width="50%">
											<select id="templateType" name="templateType" onchange="displayForOTNotes(this.value)" >
												<option value="">Select</option>
												<option value="physician">Physician</option>
												<option value="nurse">Nurse</option>
												<option value="otNotes">OT Notes</option>
												<option value="dischargeNote">Discharge Notes</option>
											</select>
										</td>
									</tr>
									<tr id="notesNameRow">
										<td align="right" width="50%">Notes</td>
										<td align="left" width="50%">
											<select class="input_field_mdropdown" id="templateIdForSearch" name="templateIdForSearch"  >            
												<option value="">Select</option>
											<% 	try {
													Hashtable ht		= 	util.getTemplatesListForPatient(request.getParameter("episodeId"));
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
										</td>
									</tr>
									<tr id="dynamicNotesSearchBTN">
										<td colspan="2" align="right"><input type="button" value="Search" id="searchTemplate" name="searchTemplate" /></td>
									</tr>
								</table>
								<table width="100%" id="otNotesTbl" style="display:none">
												
								</table>
								<table id="searchSaveData"  border="0" align="center" width="100%">
									
								</table>
								
								<input type="hidden" id="saveData" name="saveData" value="">
								<input type="hidden" id="patientId" name="patientId" value="">
								<input type="hidden" id="episodeId" name="episodeId" value="">
								<input type="hidden" id="episodeType" name="episodeType" value="">
								<input type="button" value="Save" id="save" name="save" style="display:none"/>
							</form>
						</div>
					</div>
				</div>
			</div>
        </div>		
	</body>