<%@ page import="java.util.*"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.Base64"%>
<%@page import="java.util.Arrays"%>
<%@page import="java.io.BufferedReader"%>
<%@page import="java.io.FileReader"%>
<%@page import="java.io.File"%>
<%@page import="java.io.IOException"%>
<%@page import="java.io.BufferedReader"%>
<%@page import="java.io.FileReader"%>
<%@page import="java.nio.file.Files"%>
<%Utility util = Utility.getInstance();%>
<%String ipaddress	=	request.getServerName();//ownIP.getHostAddress();	
	int port			=	request.getLocalPort();%>
<html>
<head>
	
	<link href="css/mainstyle.css " type="text/css" rel="stylesheet">
	<link href="css/style.css " type="text/css" rel="stylesheet">	
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<script src="autocompleteManager/cgslJquery.js"></script>    
	<script src="autocompleteManager/jquery-ui.js"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<script type="text/javascript" src="js/clinicalRecordDashboardScript.js"></script>
	<link rel="stylesheet" type="text/css" href="css/uploadImageZoom.css">
	<link rel="stylesheet" type="text/css" href="css/clinicalRecordDashBoard.css">
	<script language="javaScript" type="text/javascript" src="js/uploadImageZoom.js"></script>
	<style>
#printImg{
	    height: fit-content !important;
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
		TD.COLUMNHEADERCENTER16 {
			BORDER-BOTTOM: #af6c85 1px solid;
			BORDER-LEFT: #af6c85 2px solid;
			PADDING-BOTTOM: 3px;
			BACKGROUND-COLOR: #f3e9ef;
			PADDING-LEFT: 3px;
			PADDING-RIGHT: 3px;
			BORDER-COLLAPSE: collapse;
			FONT-FAMILY: Verdana;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			FONT-WEIGHT: bold;
			PADDING-TOP: 3px
		}
		TD.COLUMNHEADERCENTER4 {
			BORDER-BOTTOM: #50d3bc 1px solid;
			BORDER-LEFT: #50d3bc 2px solid;
			PADDING-BOTTOM: 3px;
			BACKGROUND-COLOR: #f0f9f4;
			PADDING-LEFT: 3px;
			PADDING-RIGHT: 3px;
			BORDER-COLLAPSE: collapse;
			FONT-FAMILY: Verdana;
			COLOR: #000000;
			FONT-SIZE: 8pt;
			FONT-WEIGHT: bold;
			PADDING-TOP: 3px
		}
		tr.spaceUnder td {
			padding-top: 8px;
		}
		
	</style>
	</head>
<body>
	<div id="content">            
		<div id="wrapper1">
			<div style="height:auto" id="titletxt">
				<b><h3 id="titletxt1"></h3></b>
			</div>
			<FORM name="fullView"  id="fullView" >
				<table style="border:2px solid #000; font-size:13px margin-bottom:10px;display:none" width="100%" border="0" cellspacing="0" cellpadding="4" >
					<tr class="break">
						<td width="19%" ><b>Patient ID</b></td>
						<td width="4%" >:</td>
						<td><label id="patientId">-</label><label id="patId" value=""></label></td>
						
						<td width="23%" ><b>Patient Name</b></td>
						<td width="4%" >:</td>
						<td><label id="patientName">-</label><label id="patName" value=""></label></td>
					</tr>
					<tr class="break">	
						<td><b>Age/Gender</b></td>
						<td>:</td>
						<td><label id="age">-</label><label id="years" value=""></label> / <label id="gender">-</label></td>
						
						<td><b>Encounter ID</b></td>
						<td>:</td>
						<td><label id="episodeId">-</label><label id="visit" value=""></td>
					</tr>
					<tr class="break">	
						<td><b>Speciality</b></td>
						<td>:</td>
						<td><label id="speciality"></b></label></td>
						<td><b>Attending Physician</b></td>
						<td>:</td>
						<td><label id="attndDoc"></label><!--<label id="admittingDoctor" value=""></label>--></td>
					</tr>
					<tr class="break">	
						<td><b>Admission Date</b></td>
						<td>:</td>
						<td><label id="admissionDate">-</label><label id="dateOfAdmission" value=""></td>
						<td><b>Discharge Date</b></td>
						<td>:</td>
						<td><label id="dischargeDate">-</label></td>
					</tr>
					<tr>
						<td><label id="nursingStationView" value=""></label><label id="bedNameView" value=""></label></td>
						<td><label id="bloodGroup" value=""></label></td>
						<td><label id="medDischargeDate" value="" style="display:none" ></label></td>
						<td><label id="admDate" value="" style="display:none" ></label></td>
						<td><label id="doctor" value=""></td>
						<td></td>
					</tr>
				</table>
				
				<table 	width="100%" id="activeProblemsTbl" name="activeProblemsTbl" style="display:none">
					<tbody>
						<tr>
							<td class="COLUMNHEADERCENTER1" align="center" wrap="">
								<FONT align="top">ICD Code</FONT>
							</td>
							<td colSpan="3" class="COLUMNHEADERCENTER1" noWrap align="center">
								<FONT align="top">Description</FONT>
							</td>
						</tr>
					</tbody>
				</table>
				
				<table width="100%"  id="currentMedicationTbl" name="currentMedicationTbl" style="display:none">
					
				</table>
				<table style="font-size:19.4px; font-family:Verdana,Arial,sans-serif;" width="100%" border="0" cellspacing="0" cellpadding="0" id="outsideReportTbl" name="outsideReportTbl">
								</table>
				<table width="100%"  id="notesTbl" name="notesTbl" style="display:none">
												
				</table>
				<table  width="100%"  id="allergiesTbl" name="allergiesTbl" style="display:none">
					<tbody>
						
						<tr>
							<td class="COLUMNHEADERCENTERICONS2" align="center" wrap="">
								<b>Event Type</b>
							</td>
							<td class="COLUMNHEADERCENTERICONS2"  align="center">
								<b>Allergen</b>
							</td>
							<td class="COLUMNHEADERCENTERICONS2"  align="center">
								<b>Recorded Date</b>
							</td>
							<td class="COLUMNHEADERCENTERICONS2"  align="center">
								<b>Status</b>
							</td>
						</tr>
					</tbody>
				</table>
				<table width="100%"  id="pendingOrdersTbl" name="pendingOrdersTbl" style="display:none">
				</table>
				<!--<table width="100%"  id="nursingNoteOneTbl" name="nursingNoteOneTbl" style="display:none">
				</table>-->
				<table width="100%"  id="nursingNoteTwoTbl" name="nursingNoteTwoTbl" style="display:none">
				</table>
				<table width="100%"  id="serviceNotesTbl" name="serviceNotesTbl" style="display:none">
				</table>
				<table width="100%"  id="currentProcedureTbl" name="currentProcedureTbl" style="display:none">
				</table>
				<table width="100%"  id="prevEncountersTbl" name="prevEncountersTbl" style="display:none">
				</table>
				<table width="100%"  id="psychiatricNoteTbl" name="psychiatricNoteTbl" style="display:none">
				</table>
				<table  width="100%"  name="referralDataTbl" id="referralDataTbl" style="display:none">
					<tbody>
						
						<tr>
							<td class="COLUMNHEADERCENTER17" align="center" >
								<b>Referred From</b>
							</td>
							<td class="COLUMNHEADERCENTER17"  align="center">
								<b>Referred To</b>
							</td>
							<td class="COLUMNHEADERCENTER17"  align="center">
								<b>Date</b>
							</td>
						</tr>
					</tbody>
				</table>
				<input type="hidden" name="admissionDateTime" id="admissionDateTime" />
				<input type="hidden" name="dischargeDateTime" id="dischargeDateTime" />
				<input type="hidden" name="encounterStatus" id="encounterStatus" />
				<input type="hidden" name="episodeType" id="episodeType" />
				<input type="hidden" name="patientId" id="patientId" />
				<input type="hidden" name="episodeId" id="episodeId" />
				<input type="hidden" name="tatId" id="tatId" />
				<input type="hidden" name="consDoctorId" id="consDoctorId" />
				<input type="hidden" name="consDoctorName" id="consDoctorName" />
				<input type="hidden" id="signOfUser" name="signOfUser" value=""/>
				<input type="hidden" id="signOftime" name="signOftime" value=""/>
				<input type="hidden" id="medDischargeDateTime" name="medDischargeDateTime" value=""/>
				<input type="hidden" name="emrID" id="emrID"/>	
			</form>
		</div>
	</div>
	
	<script>
		var title = "";
		var activeCount = 1;
		var medCount=0;
		var allergiesCount = 1;
		var procedureCount=0;
		var prevEncounterCount=0;
		var referralCount = 1;
		$(document).ready(function() {
			
			title = '<%=request.getParameter("boxtype")%>';
			document.getElementById('titletxt1').innerHTML = title;
			document.getElementById('patientId').innerHTML = window.opener.document.getElementById('patId').innerHTML;
			document.getElementById('episodeId').innerHTML = window.opener.document.getElementById('visit').innerHTML;
			document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patName').innerHTML;
			document.getElementById('age').innerHTML = window.opener.document.getElementById('years').innerHTML;
			document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
			document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('doctor').innerHTML;
			document.getElementById('admissionDate').innerHTML = window.opener.document.getElementById('dateOfAdmission').innerHTML;
			document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDate').innerHTML;
			document.getElementById("admissionDateTime").value = window.opener.document.getElementById('admissionDateTime').value;
			document.getElementById("medDischargeDateTime").value = window.opener.document.getElementById('medDischargeDateTime').value;
			document.getElementById("dischargeDateTime").value = window.opener.document.getElementById('dischargeDateTime').value;
			document.getElementById("signOfUser").value = window.opener.document.getElementById('signOfUser').value;
			document.getElementById("signOftime").value = window.opener.document.getElementById('signOftime').value;
			document.getElementById("episodeType").value = window.opener.document.getElementById('episodeType').value;
			document.getElementById("tatId").value = window.opener.document.getElementById('tatId').value;
			document.getElementById("consDoctorId").value = window.opener.document.getElementById('consDoctorId').value;
			document.getElementById("consDoctorName").value = window.opener.document.getElementById('consDoctorName').value;
			document.getElementById("patientId").value = window.opener.document.getElementById('patientId').value;
			document.getElementById("episodeId").value = window.opener.document.getElementById('episodeId').value;
			document.getElementById("patId").innerHTML				=	window.opener.document.getElementById('patId').innerHTML;
			document.getElementById("patName").innerHTML			=	window.opener.document.getElementById('patName').innerHTML;
			document.getElementById("visit").innerHTML				=	window.opener.document.getElementById('visit').innerHTML;
			document.getElementById('encounterStatus').value 		= window.opener.document.getElementById('encounterStatus').value;
			document.getElementById("years").innerHTML				=	window.opener.document.getElementById('years').innerHTML;
			document.getElementById("bloodGroup").innerHTML			=	window.opener.document.getElementById('bloodGroup').innerHTML;
			document.getElementById("speciality").innerHTML			=	window.opener.document.getElementById('speciality').innerHTML;
			document.getElementById("doctor").innerHTML				=	window.opener.document.getElementById('doctor').innerHTML;
			//document.getElementById("admittingDoctor").innerHTML	=	window.opener.document.getElementById('admittingDoctor').innerHTML;
			document.getElementById("dateOfAdmission").innerHTML	=	window.opener.document.getElementById('dateOfAdmission').innerHTML;
			document.getElementById("dischargeDate").value			=	window.opener.document.getElementById('dischargeDate').innerHTML;
			document.getElementById("nursingStationView").innerHTML	=	window.opener.document.getElementById('nursingStationView').innerHTML;
			document.getElementById("bedNameView").innerHTML		=	window.opener.document.getElementById('bedNameView').innerHTML;
			
			if(title == "Active Problems"){
				document.getElementById('activeProblemsTbl').style.display = 'table';
				var activePrblmLength=window.opener.document.getElementById('activeProblemsTblLength').value;
				for(var k=1;k<=activePrblmLength;k++){
					addRowToActiveProbTable(k);
				}
			}
			if(title == "Current Medications"){
				document.getElementById('currentMedicationTbl').style.display = 'table';
				var curMedLength=window.opener.document.getElementById('currentMedicationTblLength').value;
				for(var k=0;k<curMedLength;k++){
					addRowToCurrentMedTable(k);
				}
			}
			// modified for pdf
			if(title == "Outside Report"){
				document.getElementById('outsideReportTbl').style.display = 'table';
				var curMedLength=window.opener.document.getElementById('outsideReportTblLength').value;
				getMinData();
			}
			if(title == "Clinical Notes"){
				//alert("Notes");
				document.getElementById('notesTbl').style.display = 'table';
				var notesLength=window.opener.document.getElementById('notesTblLength').value;
				for(var k=1;k<=notesLength;k++){
					if(window.opener.document.getElementById('tempDesc'+k)!=null && window.opener.document.getElementById('tempDesc'+k).value!=""){
						addRowToNotesTable(k,"tempDesc");
					}
				}
			}
			if(title == "Allergies"){
				document.getElementById('allergiesTbl').style.display = 'table';
				var allergiesLength=window.opener.document.getElementById('allergiesTblLength').value;
				for(var k=1;k<=allergiesLength;k++){
					addRowToAllergiesTable(k);
				}
			}
			if(title == "Pending Orders"){
				document.getElementById('pendingOrdersTbl').style.display = 'table';
				var pendingOrdersLength=window.opener.document.getElementById('pendingOrdersTblLength').value;
				for(var k=1;k<=pendingOrdersLength;k++){
					if(window.opener.document.getElementById('servName'+k)!=null && window.opener.document.getElementById('servName'+k).innerHTML!=""){
						addRowToPendingOrdersTable(k,"service");
					}else{
						addRowToPendingOrdersTable(k,"groupName");
					}
				}
			}
			if(title == "Nursing Notes"){
				document.getElementById('nursingNoteOneTbl').style.display = 'table';
				var notesLength=window.opener.document.getElementById('nursingNoteOneTblLength').value;
				for(var k=1;k<=notesLength;k++){
						addRowToNursingNotesOneTable(k,"nursingOneTempDesc");
				}
			}
			/*if(title == "Nursing Notes2"){
				document.getElementById('nursingNoteTwoTbl').style.display = 'table';
				var notesLength=window.opener.document.getElementById('nursingNoteTwoTblLength').value;
				for(var k=1;k<=notesLength;k++){
						addRowToNursingNotesTwoTable(k,"nursingTwoTempDesc");
					
				}
			}*/
			if(title == "Psychiatric Notes"){
					document.getElementById('psychiatricNoteTbl').style.display = 'table';
					var notesLength=window.opener.document.getElementById('psychiatricNoteTblLength').value;
					for(var k=1;k<=notesLength;k++){
							addRowToPsychiatricNotesTable(k,"psychiatricTempDesc");
						
					} 
				}
			if(title == "Service Notes"){
				document.getElementById('serviceNotesTbl').style.display = 'table';
				var notesLength=window.opener.document.getElementById('servicenotesTblLength').value;
				for(var k=1;k<=notesLength;k++){
						addRowToServiceNotesTable(k,"servTempDesc");
				}
			}
			if(title == "Procedure Details"){
				document.getElementById('currentProcedureTbl').style.display = 'table';
				var curProcLength=window.opener.document.getElementById('currentProcedureTblLength').value;
				for(var k=0;k<curProcLength;k++){
					addRowToCurrentProcedureTable(k);
				}
			}
			if(title == "Encounters"){
				document.getElementById('prevEncountersTbl').style.display = 'table';
				var prevEncounterLength=window.opener.document.getElementById('prevEncountersTblLength').value;
				for(var k=0;k<prevEncounterLength;k++){
					addRowToPrevEncounterTable(k);
				}
			}
			if(title == "Referral Summary"){
				document.getElementById('referralDataTbl').style.display = 'table';
				var referralLength=window.opener.document.getElementById('referralDataTblLength').value;
				for(var k=1;k<=referralLength;k++){
					addRowToReferralDataTable(k);
				}
			}
		});
		//Active Problems
		function addRowToActiveProbTable(k){
			var tbl = document.getElementById('activeProblemsTbl');
			var row = tbl.insertRow(activeCount);
			$(row).addClass('spaceUnder'); 
			
			var cell1 = row.insertCell(0);
			if(window.opener.document.getElementById('activeId'+k)!=null && window.opener.document.getElementById('activeId'+k).value!=""){
				var el1 = document.createElement('img');
				el1.src="images/Problems.gif";
				var textNode = document.createTextNode(window.opener.document.getElementById('activeId'+k).value);
			}else{
				var textNode = document.createTextNode("");
			}
			cell1.appendChild(el1);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('activeDesc'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode(window.opener.document.getElementById('activeFreq'+k).innerHTML);
			cell3.appendChild(textNode);
			
			activeCount	=	activeCount+1;
		}
		//Current medications
		function addRowToCurrentMedTable(k){
			var tbl = document.getElementById('currentMedicationTbl');
			var row = tbl.insertRow(medCount);
			$(row).addClass('spaceUnder'); 
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('drugName'+k).innerHTML);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var dosageElement = window.opener.document.getElementById('dsgQty' + k);
			if (dosageElement && dosageElement.innerHTML) {
				var textNode = document.createTextNode(dosageElement.innerHTML);
				cell2.appendChild(textNode);
			}
			
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode(window.opener.document.getElementById('dosage'+k).innerHTML);
			cell3.appendChild(textNode);
			
			var cell4 = row.insertCell(3);
			var textNode = document.createTextNode(window.opener.document.getElementById('dosageDate'+k).innerHTML);
			cell4.appendChild(textNode);
			medCount	=	medCount+1;
		}
		//Clinical Notes
		function addRowToNotesTable(k,row){
			//alert(row);
			if(row=="tempDesc"){
				//alert("if"+window.opener.document.getElementById('tempDesc'+k).value);
				var s = "<tr class=spaceUnder><td width=50%>"+window.opener.document.getElementById('tempDesc'+k).innerHTML+"</td><td width=10%>"+window.opener.document.getElementById('icon'+k).innerHTML+"</td><td><b>"+window.opener.document.getElementById('tempDate'+k).innerHTML+"</b></td></tr>";
				$("#notesTbl").append(s);
				s="";
			}else{
				
				var s = "<tr class=spaceUnder><td class=COLUMNHEADERCENTER16 colSpan=3>"+window.opener.document.getElementById('tempType'+k).innerHTML+"</td></tr>";
				$("#notesTbl").append(s);
				s="";
			}
		}
		//Allergies
		function addRowToAllergiesTable(k){
			var tbl = document.getElementById('allergiesTbl');
			var row = tbl.insertRow(allergiesCount);
			$(row).addClass('spaceUnder'); 
			
			var cell1 = row.insertCell(0);
			if(window.opener.document.getElementById('allergy'+k)!=null && window.opener.document.getElementById('allergy'+k).innerHTML!=""){
				var textNode = document.createTextNode(window.opener.document.getElementById('allergy'+k).innerHTML);
			}else{
				var textNode = document.createTextNode("");
			}
			cell1.setAttribute('align','center');
			cell1.setAttribute('width','35%');
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('allergen'+k).innerHTML);
			cell2.setAttribute('align','center');
			cell2.appendChild(textNode);
			
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode(window.opener.document.getElementById('allergyDate'+k).innerHTML);
			cell3.setAttribute('align','center');
			cell3.appendChild(textNode);
			
			var cell4 = row.insertCell(3);
			var textNode = document.createTextNode(window.opener.document.getElementById('allergyStatus'+k).innerHTML);
			cell4.setAttribute('align','center');
			cell4.appendChild(textNode);
			
			allergiesCount	=	allergiesCount+1;
		}
		//Pending Orders
		function addRowToPendingOrdersTable(k,row){
			if(row=="service"){
				var s = "<tr class=spaceUnder><td width=50%>"+window.opener.document.getElementById('servName'+k).innerHTML+"</td><td><b>"+window.opener.document.getElementById('servDate'+k).innerHTML+"</b></td></tr>";
				$("#pendingOrdersTbl").append(s);
				s="";
			}else{
				var s = "<tr class=spaceUnder><td class=COLUMNHEADERCENTER4 colSpan=2>"+window.opener.document.getElementById('grpName'+k).innerHTML+"</td></tr>";
				$("#pendingOrdersTbl").append(s);
				s="";
			}
		}
		//Nursing Notes 1
		function addRowToNursingNotesOneTable(k,row){
			if(row=="nursingOneTempDesc"){
				var s = "<tr class=spaceUnder><td width=50%>"+window.opener.document.getElementById('nursingOneTempDesc'+k).innerHTML+"</td><td width=10%>"+window.opener.document.getElementById('nursingOneIcon'+k).innerHTML+"</td><td><b>"+window.opener.document.getElementById('nursingOneTempDate'+k).innerHTML+"</b></td></tr>";
				$("#nursingNoteOneTbl").append(s);
				s="";
			}
		}
		//Nursing Notes 2
		/*function addRowToNursingNotesTwoTable(k,row){
			if(row=="nursingTwoTempDesc"){
				var s = "<tr class=spaceUnder><td width=50%>"+window.opener.document.getElementById('nursingTwoTempDesc'+k).innerHTML+"</td><td width=10%>"+window.opener.document.getElementById('nursingTwoIcon'+k).innerHTML+"</td><td><b>"+window.opener.document.getElementById('nursingTwoTempDate'+k).innerHTML+"</b></td></tr>";
				$("#nursingNoteTwoTbl").append(s);
				s="";
			}
		}*/
		function addRowToPsychiatricNotesTable(k,row){
			if(row=="psychiatricTempDesc")
				{
				var s = "<tr class=spaceUnder><td width=50%>"+window.opener.document.getElementById('psychiatricTempDesc'+k).innerHTML+"</td><td width=10%>"+window.opener.document.getElementById('psychiatricIcon'+k).innerHTML+"</td><td><b>"+window.opener.document.getElementById('psychiatricTempDate'+k).innerHTML+"</b></td></tr>";
				$("#psychiatricNoteTbl").append(s);
				s="";
			}
		}
		//service notes
		function addRowToServiceNotesTable(k,row){
			if(row=="servTempDesc"){
				var s = "<tr class=spaceUnder><td width=50%>"+window.opener.document.getElementById('servTempDesc'+k).innerHTML+"</td><td width=10%>"+window.opener.document.getElementById('servTempIcon'+k).innerHTML+"</td><td><b>"+window.opener.document.getElementById('servTempDate'+k).innerHTML+"</b></td></tr>";
				$("#serviceNotesTbl").append(s);
				s="";
			}
		}
		//Current Procedures
		function addRowToCurrentProcedureTable(k){
			var tbl = document.getElementById('currentProcedureTbl');
			var row = tbl.insertRow(procedureCount);
			$(row).addClass('spaceUnder'); 
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('procDesc'+k).innerHTML);
			cell1.setAttribute("width","45%");
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('orderBy'+k).innerHTML);
			cell2.appendChild(textNode);
			
			var cell3 = row.insertCell(2);
			var bold = document.createElement("b");
			bold.appendChild(document.createTextNode(window.opener.document.getElementById('orderDate'+k).innerHTML));
			cell3.appendChild(bold);
			
			procedureCount	=	procedureCount+1;
		}
		//Previous Encounters
		function addRowToPrevEncounterTable(k){
			var tbl = document.getElementById('prevEncountersTbl');
			var row = tbl.insertRow(prevEncounterCount);
			$(row).addClass('spaceUnder'); 
			
			var cell1 = row.insertCell(0);
			var textNode = document.createTextNode(window.opener.document.getElementById('episodeDate'+k).innerHTML);
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('epiOrderBy'+k).value);
			cell2.appendChild(textNode);
			
			var cell3 = row.insertCell(2);
			//var bold = document.createElement("b");
			var bold	= document.createElement('a');
			bold.href = "#";
			bold.appendChild(document.createTextNode(window.opener.document.getElementById('prevEncounterId'+k).value));
			var episodeIDForPrevious = window.opener.document.getElementById('prevEncounterId'+k).value;
			bold.onclick	=	function(){openEncounterDetails(window.opener.document.getElementById('epiOrderBy'+k).value,window.opener.document.getElementById('epiOrderBy'+k).value,  episodeIDForPrevious)};

			cell3.appendChild(bold);
			
			prevEncounterCount	=	prevEncounterCount+1;
		}
		//Referral Summary
		function addRowToReferralDataTable(k){
			var tbl = document.getElementById('referralDataTbl');
			var row = tbl.insertRow(referralCount);
			$(row).addClass('spaceUnder'); 
			
			var cell1 = row.insertCell(0);
			if(window.opener.document.getElementById('fromRefer'+k)!=null && window.opener.document.getElementById('fromRefer'+k).innerHTML!=""){
				var textNode = document.createTextNode(window.opener.document.getElementById('fromRefer'+k).innerHTML);
			}else{
				var textNode = document.createTextNode("");
			}
			cell1.setAttribute('align','center');
			cell1.setAttribute('width','35%');
			cell1.appendChild(textNode);
			
			var cell2 = row.insertCell(1);
			var textNode = document.createTextNode(window.opener.document.getElementById('toRefer'+k).innerHTML);
			cell2.setAttribute('align','center');
			cell2.appendChild(textNode);
			
			var cell3 = row.insertCell(2);
			var textNode = document.createTextNode(window.opener.document.getElementById('referDate'+k).innerHTML);
			cell3.setAttribute('align','center');
			cell3.appendChild(textNode);
			
			referralCount	=	referralCount+1;
		}
		function openNotesSFS(id,count,patId,tempDesc){
			var url='openNotesSFS.jsp?patientId='+patId+'&templateCount='+count+'&templateId='+id+'&desc='+tempDesc;
			window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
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
		function printFilePdfNote3(epId){
			window.open("Prints/"+"CovidScreenChecklist_"+epId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		}
		
		function openPhysiotherapyNoteSFS(){
			var url='physiotherapyNote.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
			window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function openRylesTubeFeedNoteSFS(){
			var url='rylesTubeFeedNote.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value;
			window.open(url,'','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function openDischargeNoteSFS(){
			var url='showclinicalRecordAction.do?dispatch=showClinicalRecord&patientId='+document.getElementById('patientId').value+'&tatId='+document.getElementById('tatId').value+'&episodeId='+document.getElementById('episodeId').value+'&epdType='+document.getElementById('episodeType').value+'&consDocId='+document.getElementById('consDoctorId').value+'&consDocName='+document.getElementById('consDoctorName').value+'&templateId=dischargeNote&encounterStatus='+document.getElementById('encounterStatus').value+'&medDisDate='+document.getElementById('medDischargeDateTime').value;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openOPFollowUpNoteSFS(id,tatId){
			var url='showclinicalRecordAction.do?dispatch=showClinicalRecord&patientId='+document.getElementById('patientId').value+'&tatId='+tatId+'&episodeId='+document.getElementById('episodeId').value+'&epdType='+document.getElementById('episodeType').value+'&consDocId='+document.getElementById('consDoctorId').value+'&consDocName='+document.getElementById('consDoctorName').value+'&templateId=opFollowUpNote&encounterStatus='+document.getElementById('encounterStatus').value+'&medDisDate='+document.getElementById('medDischargeDateTime').value+'&disDateTime='+document.getElementById('dischargeDateTime').value+'&opFollowUpNoteId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openPreOpNotesSFS(id){
			var url='otSurgeonWorkListAction.do?dispatch=displayPreOperativeNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openPostOpNotesSFS(id){
			var url='otSurgeonWorkListAction.do?dispatch=displayPostOperativeNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openSurgeonNotesSFS(id){
			var url='otSurgeonWorkListAction.do?dispatch=displaySurgeonNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		/* function clinicalNotesSFS(){
			//var url='clinicalPrintPreview.jsp';
			var url='clinicalPrintSFS.jsp';
			window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		} */
		function openAncNote(id,count,patId,tempDesc){
			//alert("1730"+id+"=count="+count+"=patId=="+patId+"=tempDesc=="+tempDesc);
			var epdId=document.getElementById('episodeId').value;
			//alert("epdId"+epdId);
			var jqxhr = $.post("clinicalAncNoteAction.do?dispatch=printBill&patientId="+patId+"&episodeId="+epdId, $( "#AncNoteForm" ).serialize(),{type: "data",success: function (data) {}	})
						.done(function(responseText) { 
							 console.log(responseText);
							printFilePdfNote4(responseText);
						})
			
		}
		function printFilePdfNote4(printName){
			window.open("Prints/"+printName+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		}
		
		
		function clinicalNotesSFS(tatId){
			//var url='clinicalPrintPreview.jsp';
			var url='clinicalPrintSFS.jsp?opdTatID='+tatId;
			window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openPostAnesthesiaNotesSFS(id){
			var url='otAnesWorkListAction.do?dispatch=displayPostAnesthesiaNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openPreAnesthesiaNotesSFS(id){
			var url='preAnaesthesiaWLAction.do?dispatch=displayPreAnesNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openIntraOpAnesthesiaNotesSFS(id){
			var url='otAnesWorkListAction.do?dispatch=displayIntraOpAnesthesiaNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		//NursingNotes
		function openPreOPNurseNotesSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displayPreOpNursingNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openPostOPNurseNotesSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displayPostOpNursingNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openIntraOpNurseNotesSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displayIntraOpNursingNotes&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openSurgerySafetyNotesSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displaySurgicalSafetyCheckList&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openPostOPCheckListNotesSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displayPostOpCheckList&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openAldreteScoreNotesSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displayAldreteScore&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openPreOPCheckListSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displayPreOpCheckList&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		function openSwabCountFormSFS(id){
			var url='otNurseWorkListAction.do?dispatch=displaySwabCount&otWorklistId='+id;
			var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
		}
		  var patientId1="";
		  var episodeId2="";
          var imageName="";
          var departmentID="";
          var spacilityFromDb="";
	function getMinData() {
    var patientId = encodeURIComponent($('#patientId').val());
    var episodeId = encodeURIComponent($('#episodeId').val());
	$.post(
        "clinicalRecordAjaxAction.do?dispatch=getTheImagedataToFrontend",
        { patientId: patientId, episodeId: episodeId },
        function (response) {
            var responseData;
            if (typeof response === 'string') {
                try {
                    responseData = JSON.parse(response);
                } catch (e) {
                    console.error("Error parsing JSON response:", e);
                    return;
                }
            } else {
                responseData = response;
            }
             if (responseData.imageFetch && responseData.imageFetch.length > 0) {
                var specialtyGroups = {};
				responseData.imageFetch.forEach(item => {
                    let patientId1 = item.PatientId;
                    let episodeId2 = item.EpisodeID;
                    let imageName = item.ClinicalImages;
                    let departmentID = item.departmentID;
                    let generatedDate = item.generatedDate;
                    let spacilityFromDb = '';
                     if (departmentID == 1104) {
                        spacilityFromDb = 'Cardiology';
                    } else if (departmentID == 1561) {
                        spacilityFromDb = 'Others';
                    } else if(departmentID==1046){
						spacilityFromDb ='LABORATORY';
					}else if(departmentID=1088){
						spacilityFromDb='RADIOLOGY';
					}
					console.log("PatientId:", patientId1);
                    console.log("EpisodeID:", episodeId2);
                    console.log("Clinical Image Name:", imageName);
                    console.log("Department ID:", departmentID);
                 
                    var filePath = 'https://<%=ipaddress%>:<%=port%>/PatientClinicalImages/' +  encodeURIComponent(imageName);
					
                    let report = {
                        specility: spacilityFromDb,
                        imageDesc: imageName,
                        filePath: filePath,
                        imageDate: generatedDate 
                    };
					if (!specialtyGroups[spacilityFromDb]) {
                        specialtyGroups[spacilityFromDb] = [];
                    }
                    specialtyGroups[spacilityFromDb].push(report);
                });

                // Clear previous data in the table
                $("#outsideReportTbl").empty();

                // Step 3: Iterate over the grouped specialties and create rows
                $.each(specialtyGroups, function (specility, reports) {
                    // Add specialty header
                    var headerRow = "<tr class='specility-header' style='font-size: 15px; text-align: auto;'><th colspan='2'>" + specility + "</th></tr>";
                    $("#outsideReportTbl").append(headerRow);

                    // Add each report in the group
                    $.each(reports, function (i, report) {
                        var fileExt = report.imageDesc.split(".").pop().toLowerCase(); // Get the file extension
                        var rowContent = "<tr class='gallery'>" +
                            "<td width='10%'></td>" +
                            "<td width='20%'>" + report.imageDesc + "</td>" +
                            "<td width='50%' class='uploaddisp2'>";

                        // Check file extension and set the correct path
                        if (fileExt === "pdf") {
                            // Display PDF with a thumbnail icon
                            rowContent += "<div class='dynDiv' style='height: auto; overflow: unset;'>" +
                                "<a class='thumbnail fancybox' rel='ligthbox' data-fancybox-type='iframe' href='" + report.filePath + "'>" +
                                "<img class='img-responsive' alt='PDF Icon' src='images/pdf-Icon.png'>" +
                                "</a>" +
                                "</div>";
                        } else {
                            // Display actual image
                            rowContent += "<div class='dynDiv' style='height: auto; overflow: unset;'>" +
                                "<a class='thumbnail fancybox' rel='ligthbox' href='" + report.filePath + "'>" +
                                "<img class='img-responsive' alt='" + report.imageDesc + "' src='" + report.filePath + "'>" +
                                "</a>" +
                                "</div>";
                        }

                        rowContent += "</td>" +
                            "<td width='20%'>" + report.imageDate + "</td>" +
                            "</tr>";
                        $("#outsideReportTbl").append(rowContent);
                    });
                });

                // Add click event to dynamically loaded .thumbnail elements for styling
                $(document).on('click', '.thumbnail', function (e) {
                    e.preventDefault();
                    // Apply styling when the thumbnail is clicked
                    $(this).css({
                        'padding': '15px',
                        'width': 'auto',
                        'height': 'auto'
                    });
                });

            } else {
                console.error("No data found");
            }
        },
        "json" // Tell jQuery to expect JSON
    ).fail(function (jqXHR, textStatus, errorThrown) {
        console.error("Request failed: " + textStatus + ", " + errorThrown);
    });
}
	function openEncounterDetails(epID,docName,episodeIDForPrevious){
		var pid				= 	document.getElementById("patientId").value;
		var epID				= 	episodeIDForPrevious;
		var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+pid+'&episodeId='+epID+'&encounterStatus=close';
		var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1080; dialogHeight:680; dialogLeft:30px;dialogRight:30px; dialogTop:35px;');
	}	
	
	function psychiatricHamiltonAnxietyNote(){/*Hamilton Anxiety Note */
			var url='hamiltonRatingScale.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function adultSelfReportsNote(){/*Adult Self Reports Note*/
			var url='adultSelfReportScale.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function ageingMaleNote(){/* Ageing Male Note */
			var url='ageingMaleSymptomsQuestionnaire.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function zungSelfNote(){ /* Zung Self Note */
			var url='zungSelfDepressionScale.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function hamiltonDepressionRatingNote(){ /* Hamilton Depression Rating Note */
			var url='hamiltonDepressionRating.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function alcoholTestNote(){/* Alcohol Test Note */
			var url='alcoholTestSelf.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function clinicalOpiateNote(){/* Clinical Opiate Note */
			var url='clinicalOpiate.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function barnessNote(){/* Barness Note */
			var url='barnessAkathisia.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function clinicalGlobalNote(){/* Clinical Global Note */
			var url='clinicalGlobalImpression.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function liebowitzNote(){/* liebowitz Note */
			var url='liebowitzSocialPhobia.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function folsteinNote(){/* folstein Note */
			var url='folsteinMiniMental.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function youngManiaNote(){/* Young Mania Note */
			var url='youngManiaRatingScale.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function montgomeryNote(){/* Montgomery Note */
			var url='mantgomeryAsbergDepRating.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function briefPsychiatricNote(){/* Brief Psychiatric Note */
			var url='briefPsychiatricRating.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function yaleBrownNote(){/* Yale Brown Note */
			var url='yaleBrownObsessionCompulsive.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function cognitiveFabNote(){/* Cognitive Fab Note */
			var url='cognitiveFabAtBedside.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function simpsonAngusNote(){/* Simpson Angus Note */
			var url='simpsonAngusExtraPyramidal.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function bISBASScalesNote(){/* BIS BAS Scales Note */
			var url='behavioralApproachSystem.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function abnormalInvoluntaryNote(){/* Abnormal Involuntary Note */
			var url='abnormalInvoluntaryMovement.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function montrealCognitiveNote(){/* Montreal Cognitive Note */
			var url='montrealCognitiveAssessment.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}
		function internationalHIVNote(){/* International HIV Note */
			var url='internationalHivDementia.jsp?patientId='+document.getElementById('patientId').value+'&episodeId='+document.getElementById('episodeId').value+'&emrID='+document.getElementById('emrID').value;
			window.open(url,'_blank','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	  
		}

</script><style>
.gallery{margin: 0px !important;}.uploaddisp {padding: 0px  !important;
}.uploaddisp img{ width: 150px; height: 150px;}.uploaddisp iframe{ width: 150px; height: 150px;}.addPrintBtn{z-index: 9000000;
    right: 0; position: absolute;padding: 3px 20px; border-radius: 15px;margin-top: 3px;cursor: pointer;top: -32px;}
	.rotateImgIcon{right:75px;background: #ffffff;padding: 6px 10px;}.fancybox-skin{padding-bottom:30px !important;}
	.addDeletIcon img{ width: 16px; height: 16px;  position: absolute; border: 0;top: 9px;  right: 18px;cursor: pointer;
	}.dynDiv{width: 10.2%;	margin: 5px;	padding: 5px;	float:left;	position: relative;	}.titleDis{text-overflow: ellipsis;white-space: nowrap;overflow: hidden;width:100%;display:block;}
	.fancybox-nav{width: 10% !important;height: auto; top: 100px;}.fancybox-prev span { left: 0px!important;}.fancybox-next span {right: 0!important; }
	.fancybox-skin{padding:15px !important;background:none !important;box-shadow:none !important;}.fancybox-inner img{width:100% !important;padding:15px !important;background: #ffffff;}
	.addPrintBtn img{width:15px!important;padding:0px !important;background: none!important;}.fancybox-inner {
    overflow: hidden; height: 500px !important;}.fancybox-nav {
    position: absolute;
    top: 100px !important;
}

	.btnCOde{}	#stockInfo{display: table; border-collapse: separate; box-sizing: border-box; text-indent: initial;
    white-space: normal;line-height: normal; font-weight: normal;  font-size: medium; font-style: normal; color: -internal-quirk-inherit;
    text-align: start; border-spacing: 2px; border-color: gray; font-variant: normal;}#stockInfo tbody{ display: table;
    border-collapse: separate;   box-sizing: border-box;text-indent: initial;white-space: normal; line-height: normal;
    font-weight: normal; font-size: medium; font-style: normal; color: -internal-quirk-inherit;  text-align: start; border-spacing: 2px;  border-color: gray; font-variant: normal;
	}.notissued{ color: #FFFFFF;background-color: #fbb87d !important;font-weight: bold;}.issuedstock{color: #FFFFFF;
		background-color:rgb(177, 212, 146) !important;font-weight: bold;}.returnstock{color: #FFFFFF; background-color: #AA336A; font-weight: bold;
	}.issueddrugrow{background-color: rgb(177, 212, 146) !important;}	.statusclosedrugrow{background-color:#fbb87d !important;
	
}		
</style>
<link rel="stylesheet prefetch" href="css/jquery.fancybox.min.css">		
<script src="js/jquery.waypoints.min.js"></script>
	<script src="js/jquery.stellar.min.js"></script>
    <script src="js/jquery.fancybox.min.js"></script>
	<script>
	$(document).ready(function(){
    $(".fancybox").fancybox({ openEffect: "none", closeEffect: "none"});
		basedOnIcon();
    });
$(document).ready(function() {$( "#tabs" ).tabs();  });
	function basedOnIcon(){
		var loc = window.location.href; 
		var dotDoName = loc.substring(loc.lastIndexOf("&icon") + 1, loc.length);
		 if(dotDoName == "icon"){
			 $( "#tabs" ).tabs({active: 5});
		} else{
		}
	}
	</script>
  </body>
 
</html>