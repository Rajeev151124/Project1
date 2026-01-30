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
            <div id="wrapper1" >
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
								<td colSpan="6" ><center><b><h3>MONTGOMERY ASBERG DEPRESSION RATING SCALE(MADRS)</h3></b></center></td>
							</tr>
							<tr style="display:none" id="mantgomeryAsberg1" class="break">
    <td></td>
    <td><span id="apparentSadnessSerialNo"></span>Apparent Sadness</td>
    <td>:</td>
    <td width="65%"><div id="apparentSadness" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="mantgomeryAsberg2" class="break">
    <td></td>
    <td><span id="reportedSadnessSerialNo"></span>Reported Sadness</td>
    <td>:</td>
    <td width="65%"><div id="reportedSadness" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="mantgomeryAsberg3" class="break">
    <td></td>
    <td><span id="innerTensionSerialNo"></span>Inner tension</td>
    <td>:</td>
    <td width="65%"><div id="innerTension" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="mantgomeryAsberg4" class="break">
    <td></td>
    <td><span id="reducedSleepSerialNo"></span>Reduced Sleep</td>
    <td>:</td>
    <td width="65%"><div id="reducedSleep" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="mantgomeryAsberg5" class="break">
    <td></td>
    <td><span id="reducedAppetiteSerialNo"></span>Reduced Appetite</td>
    <td>:</td>
    <td width="65%"><div id="reducedAppetite" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="mantgomeryAsberg6" class="break">
    <td></td>
    <td><span id="concentrationDifficultiesSerialNo"></span>Concentration Difficulties</td>
    <td>:</td>
    <td width="65%"><div id="concentrationDifficulties" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="mantgomeryAsberg7" class="break">
    <td></td>
    <td><span id="lassitudeScoreSerialNo"></span>Lassitude</td>
    <td>:</td>
    <td width="65%"><div id="lassitudeScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="mantgomeryAsberg8" class="break">
    <td></td>
    <td><span id="inabilityToFeelSerialNo"></span>Inability to feel</td>
    <td>:</td>
    <td width="65%"><div id="inabilityToFeel" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="mantgomeryAsberg9" class="break">
    <td></td>
    <td><span id="pessimisticThoughtsSerialNo"></span>Pessimistic Thoughts</td>
    <td>:</td>
    <td width="65%"><div id="pessimisticThoughts" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="mantgomeryAsberg10" class="break">
    <td></td>
    <td><span id="suicidalThoughtsSerialNo"></span>Suicidal thoughts</td>
    <td>:</td>
    <td width="65%"><div id="suicidalThoughts" style="white-space: pre-line" ></div></td>
</tr>

							<tr style="display:none" id="mantgomeryAsberg11" class="break">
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
					if(window.opener.document.getElementById('apprentTask')!=null && window.opener.document.getElementById('apprentTask').value!=""){
						document.getElementById('mantgomeryAsberg11').style.display = 'table-row';
						document.getElementById('mantgomeryAsberg1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("apprentTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('apparentSadnessSerialNo').innerHTML = serialNo+'. '; //document.getElementById('elevated').innerHTML = selectedText;
						document.getElementById('apparentSadness').innerHTML = window.opener.document.getElementById('apprentTask').value;
				    }
					if(window.opener.document.getElementById('reportedTask')!=null && window.opener.document.getElementById('reportedTask').value!=""){
						document.getElementById('mantgomeryAsberg11').style.display = 'table-row';
						document.getElementById('mantgomeryAsberg2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("reportedTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('reportedSadnessSerialNo').innerHTML = serialNo+'. '; //document.getElementById('increased').innerHTML = selectedText;
						document.getElementById('reportedSadness').innerHTML = window.opener.document.getElementById('reportedTask').value;
					}
					if(window.opener.document.getElementById('innerTensionTask')!=null && window.opener.document.getElementById('innerTensionTask').value!=""){
						document.getElementById('mantgomeryAsberg11').style.display = 'table-row';
						document.getElementById('mantgomeryAsberg3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("innerTensionTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('innerTensionSerialNo').innerHTML = serialNo+'. '; //document.getElementById('interest').innerHTML = selectedText;
						document.getElementById('innerTension').innerHTML = window.opener.document.getElementById('innerTensionTask').value;
					}
					if(window.opener.document.getElementById('reducedSleepTask')!=null && window.opener.document.getElementById('reducedSleepTask').value!=""){
						document.getElementById('mantgomeryAsberg11').style.display = 'table-row';
						document.getElementById('mantgomeryAsberg4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("reducedSleepTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('reducedSleepSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('sleepTask').innerHTML = selectedText;
						document.getElementById('reducedSleep').innerHTML = window.opener.document.getElementById('reducedSleepTask').value;
					}
					if(window.opener.document.getElementById('reducedAppetiteTask')!=null && window.opener.document.getElementById('reducedAppetiteTask').value!=""){
						document.getElementById('mantgomeryAsberg11').style.display = 'table-row';
						document.getElementById('mantgomeryAsberg5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("reducedAppetiteTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('reducedAppetiteSerialNo').innerHTML = serialNo+'. '; //document.getElementById('irritableTask').innerHTML = selectedText;
						document.getElementById('reducedAppetite').innerHTML = window.opener.document.getElementById('reducedAppetiteTask').value;
					}
					if(window.opener.document.getElementById('concentrationTask')!=null && window.opener.document.getElementById('concentrationTask').value!=""){
						document.getElementById('mantgomeryAsberg11').style.display = 'table-row';
						document.getElementById('mantgomeryAsberg6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("concentrationTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('concentrationDifficultiesSerialNo').innerHTML = serialNo+'. '; //document.getElementById('speechTask').innerHTML = selectedText;
						document.getElementById('concentrationDifficulties').innerHTML = window.opener.document.getElementById('concentrationTask').value;
					}
					if(window.opener.document.getElementById('lassitudeTask')!=null && window.opener.document.getElementById('lassitudeTask').value!=""){
						document.getElementById('mantgomeryAsberg11').style.display = 'table-row';
						document.getElementById('mantgomeryAsberg7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("lassitudeTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('lassitudeScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('languageTask').innerHTML = selectedText;
						document.getElementById('lassitudeScore').innerHTML = window.opener.document.getElementById('lassitudeTask').value;
					}
					if(window.opener.document.getElementById('inabilityToFeelTask')!=null && window.opener.document.getElementById('inabilityToFeelTask').value!=""){
						document.getElementById('mantgomeryAsberg11').style.display = 'table-row';
						document.getElementById('mantgomeryAsberg8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("inabilityToFeelTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('inabilityToFeelSerialNo').innerHTML = serialNo+'. '; //document.getElementById('behaviour').innerHTML = selectedText;
						document.getElementById('inabilityToFeel').innerHTML = window.opener.document.getElementById('inabilityToFeelTask').value;
				      }
				   if(window.opener.document.getElementById('pessimisticTask')!=null && window.opener.document.getElementById('pessimisticTask').value!=""){
						document.getElementById('mantgomeryAsberg11').style.display = 'table-row';
						document.getElementById('mantgomeryAsberg9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("pessimisticTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('pessimisticThoughtsSerialNo').innerHTML = serialNo+'. '; //document.getElementById('contentTask').innerHTML = selectedText;
						document.getElementById('pessimisticThoughts').innerHTML = window.opener.document.getElementById('pessimisticTask').value;
					}
					if(window.opener.document.getElementById('suicidalTask')!=null && window.opener.document.getElementById('suicidalTask').value!=""){
						document.getElementById('mantgomeryAsberg11').style.display = 'table-row';
						document.getElementById('mantgomeryAsberg10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("suicidalTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('suicidalThoughtsSerialNo').innerHTML = serialNo+'. '; //document.getElementById('apperanceTask').innerHTML = selectedText;
						document.getElementById('suicidalThoughts').innerHTML = window.opener.document.getElementById('suicidalTask').value;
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