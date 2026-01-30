<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<html>
	<head>
	<link href="css/mainstyle.css " type="text/css" rel="stylesheet">
	<link href="css/style.css " type="text/css" rel="stylesheet">
	<script src="autocompleteManager/cgslJquery.js"></script>
	<style>	
	@page  
	{ 
	size: auto;   /* auto is the initial value */ 

	/* this affects the margin in the printer settings */ 
	margin: 15mm 10mm 15mm 10mm; 
	}
	body{
		font-family:Tahoma !important;
	}
	tr.break td {
	 /* height: 10px;*/
		font-size: 13px !important;
	}
	tr.spaceUnder td {
		padding-top: 25px;
		font-size: 13px !important;
	}

    @media print {
		thead {
			display: table-header-group;
		}
	}
	
	</style>
	
	</head>
	<body onload="onLoad()">
		<div id="content">            
            <div id="wrapper1" ">
				<form>				    
					<table  style="border:0px solid #000;" width="100%" >
						<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="4">
								<table width="100%">
									<tr>
										<td width="35%"><div align="left" id="innerOpdDiv">
										<img height="auto" align="left" src="images/Print_logos/logoAndAddress.png" style="margin: 5px;"></div></td>
										<!--<td width="70%"><div align="left" style="font-size: 20px;">&nbsp;<%=util.getHospitalFullName() %></div>
										<div align="left" style="font-size: 12px;">&nbsp;&nbsp;&nbsp;<%=util.getStreetAddress() %><br></div>
										<div align="left" style="font-size: 12px;">&nbsp;&nbsp;&nbsp;<%=util.getMainAddress() %><br></div></td>-->
									</tr>
								</table>
								<br>
								<table style="border:2px solid #000; font-size:12px; margin-bottom:10px;" align="right" width="100%" border="0" cellspacing="0" cellpadding="4" >
									<tr>
										<td width="19%" ><b>Patient ID</b></td>
										<td width="4%" >:</td>
										<td width="25%"><label id="patientIdPP">-</label></td>
										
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
										<td><label id="attndDocDept"></b></label></td>
										<td><strong><label id="attendingDoctorLbl">Attending Doctor</label></strong></td>
										<td>:</td>
										<td><label id="attndDoc"></label></td>
									</tr>
									<tr >	
										<td><strong><label id="admsnDateTilte">Admission Date</label></strong></td>
										<td>:</td>
										<td><label id="admissionDate">-</label></td>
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
					<tbody>
							<tr>
								<td colSpan="6" ><center><b><h3>COGNITIVE FAB A FRONTAL ASSESSMENT BATTERY AT BEDSIDE</h3></b></center></td>
							</tr>
							<tr style="display:none" id="cognitiveRow1" class="break">
    <td></td>
    <td><span id="similaritiesScoreSerialNo"></span>Similarities (conceptualization)</td>
    <td>:</td>
    <td width="65%"><div id="similaritiesScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="cognitiveRow2" class="break">
    <td></td>
    <td><span id="lexicalFluencySerialNo"></span>Lexical fluency (mental flexibility)</td>
    <td>:</td>
    <td width="65%"><div id="lexicalFluency" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="cognitiveRow3" class="break">
    <td></td>
    <td><span id="motorSeriesSerialNo"></span>Motor series (programming)</td>
    <td>:</td>
    <td width="65%"><div id="motorSeries" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="cognitiveRow4" class="break">
    <td></td>
    <td><span id="conflictingInstructionsSerialNo"></span>Conflicting instructions (sensitivity to interference)</td>
    <td>:</td>
    <td width="65%"><div id="conflictingInstructions" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="cognitiveRow5" class="break">
    <td></td>
    <td><span id="goNoGoSerialNo"></span>Go-No Go (inhibitory control)</td>
    <td>:</td>
    <td width="65%"><div id="goNoGo" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="cognitiveRow6" class="break">
    <td></td>
    <td><span id="prehensionBehaviourSerialNo"></span>Prehension behavior (environmental autonomy)</td>
    <td>:</td>
    <td width="65%"><div id="prehensionBehaviour" style="white-space: pre-line"></div></td>
</tr>

							<tr style="display:none" id="cognitiveRow7" class="break">
								<td></td>
								<td></td><td><b>Total Score:&nbsp;</b></td>
								<td width="65%"><div id="totalScore" style="white-space: pre-line" ></div></td>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							
							<tr>
								<td></td>
								<td colSpan="2" width="65%" align='right' ><div id="generatedBy" style="white-space: pre-line" ></div></td>
								<td></td>
							</tr>
							<tr>
								<td></td>
								<td  colSpan="2" width="65%" align='right'><div id="generatedDate" style="white-space: pre-line" ></div></td>
								<td></td>
							</tr>
						</tbody>
					</table>
				</form>
			</div>
		</div>
		<script type="text/javascript">
			function onLoad(){	
			//alert("hi");
				document.getElementById('patientIdPP').innerHTML = window.opener.document.getElementById('patientIdPP').innerHTML;
				document.getElementById('episodeId').innerHTML = window.opener.document.getElementById('episodeId').innerHTML;
				document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patientName').innerHTML;
				document.getElementById('age').innerHTML = window.opener.document.getElementById('age').innerHTML;
				document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
				document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('attndDoc').innerHTML;
				document.getElementById('attndDocDept').innerHTML = window.opener.document.getElementById('attndDocDept').innerHTML;
				document.getElementById('admissionDate').innerHTML = window.opener.document.getElementById('admsnDate').innerHTML;
				document.getElementById('admsnDateTilte').innerHTML =	'Date Of Visit';
				var serialNo=0;
					if(window.opener.document.getElementById('similaritiesTask')!=null && window.opener.document.getElementById('similaritiesTask').value!=""){
						document.getElementById('cognitiveRow7').style.display = 'table-row';
						document.getElementById('cognitiveRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("similaritiesTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('similaritiesScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('elevated').innerHTML = selectedText;
						document.getElementById('similaritiesScore').innerHTML = window.opener.document.getElementById('similaritiesTask').value;
				    }
					if(window.opener.document.getElementById('lexicalTask')!=null && window.opener.document.getElementById('lexicalTask').value!=""){
						document.getElementById('cognitiveRow7').style.display = 'table-row';
						document.getElementById('cognitiveRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("lexicalTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('lexicalFluencySerialNo').innerHTML = serialNo+'. '; //document.getElementById('increased').innerHTML = selectedText;
						document.getElementById('lexicalFluency').innerHTML = window.opener.document.getElementById('lexicalTask').value;
					}
					if(window.opener.document.getElementById('motorSeriesTask')!=null && window.opener.document.getElementById('motorSeriesTask').value!=""){
						document.getElementById('cognitiveRow7').style.display = 'table-row';
						document.getElementById('cognitiveRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorSeriesTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('motorSeriesSerialNo').innerHTML = serialNo+'. '; //document.getElementById('interest').innerHTML = selectedText;
						document.getElementById('motorSeries').innerHTML = window.opener.document.getElementById('motorSeriesTask').value;
					}
					if(window.opener.document.getElementById('conflictingTask')!=null && window.opener.document.getElementById('conflictingTask').value!=""){
						document.getElementById('cognitiveRow7').style.display = 'table-row';
						document.getElementById('cognitiveRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("conflictingTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('conflictingInstructionsSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('sleepTask').innerHTML = selectedText;
						document.getElementById('conflictingInstructions').innerHTML = window.opener.document.getElementById('conflictingTask').value;
					}
					if(window.opener.document.getElementById('goNoGoTask')!=null && window.opener.document.getElementById('goNoGoTask').value!=""){
						document.getElementById('cognitiveRow7').style.display = 'table-row';
						document.getElementById('cognitiveRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("goNoGoTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('goNoGoSerialNo').innerHTML = serialNo+'. '; //document.getElementById('irritableTask').innerHTML = selectedText;
						document.getElementById('goNoGo').innerHTML = window.opener.document.getElementById('goNoGoTask').value;
					}
					if(window.opener.document.getElementById('prehensionTask')!=null && window.opener.document.getElementById('prehensionTask').value!=""){
						document.getElementById('cognitiveRow7').style.display = 'table-row';
						document.getElementById('cognitiveRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("prehensionTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('prehensionBehaviourSerialNo').innerHTML = serialNo+'. '; //document.getElementById('speechTask').innerHTML = selectedText;
						document.getElementById('prehensionBehaviour').innerHTML = window.opener.document.getElementById('prehensionTask').value;
					}
					if(window.opener.document.getElementById('totalScore')!=null && window.opener.document.getElementById('totalScore').value>=0){
						
						document.getElementById('totalScore').innerHTML = window.opener.document.getElementById('totalScore').value;
					}
				if(window.opener.document.getElementById('generatedBy')!=null && window.opener.document.getElementById('generatedBy').value!=""){
						document.getElementById('generatedBy').innerHTML = window.opener.document.getElementById('generatedBy').value;
				}
				if(window.opener.document.getElementById('generatedDate')!=null && window.opener.document.getElementById('generatedDate').value!=""){
						document.getElementById('generatedDate').innerHTML = window.opener.document.getElementById('generatedDate').value;
				}
				window.print();
			}
		</script>
	</body>
</html> 