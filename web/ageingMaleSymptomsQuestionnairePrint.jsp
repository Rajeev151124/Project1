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
									<table width="100%">
									<tr>
										<td width="35%"><div align="left" id="innerOpdDiv">
										<img height="auto" align="left" src="images/Print_logos/logoAndAddress.png" style="margin: 5px;"></div></td>
										<!--<td width="70%"><div align="left" style="font-size: 20px;">&nbsp;<%=util.getHospitalFullName() %></div>
										<div align="left" style="font-size: 12px;">&nbsp;&nbsp;&nbsp;<%=util.getStreetAddress() %><br></div>
										<div align="left" style="font-size: 12px;">&nbsp;&nbsp;&nbsp;<%=util.getMainAddress() %><br></div></td>-->
									</tr>
								</table>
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
								<td colSpan="6" ><center><b><h3>AGEING MALE'S SYMPTOMS (AMS) QUESTIONNAIRE</h3></b></center></td>
							</tr>
							<tr style="display:none" id="ageingMaleSymptomsRow1" class="break">
 <td></td>
    <td><span id="generalWellBeingSerialNo"></span><b>Decline in your feeling of general well being</b> (general state of health, subjective feeling)</td>
    <td>:</td>
    <td width="65%"><div id="generalWellBeing" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow2" class="break">
 <td></td>
    <td><span id="jointMuscularPainSerialNo"></span><b>Joint pain and muscular ache</b> (lower back pain, joint pain, pain in a limb, general backache)</td>
    <td>:</td>
    <td width="65%"><div id="jointMuscularPain" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow3" class="break">
 <td></td>
    <td><span id="excessiveSweatingSerialNo"></span><b>Excessive sweating</b> (unexpected/sudden episodes of sweating, hot flushes independent of strain)</td>
    <td>:</td>
    <td width="65%"><div id="excessiveSweating" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow4" class="break">
 <td></td>
    <td><span id="sleepProblemsSerialNo"></span><b>Sleep problems</b> (difficulty in falling asleep, difficulty in sleeping through, waking up early and feeling tired, poor sleep, sleeplessness)</td>
    <td>:</td>
    <td width="65%"><div id="sleepProblems" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow5" class="break">
 <td></td>
    <td><span id="feelingTiredSerialNo"></span><b>Increased need for sleep, often feeling tired</b></td>
    <td>:</td>
    <td width="65%"><div id="feelingTired" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow6" class="break">
 <td></td>
    <td><span id="irritabilitySerialNo"></span><b>Irritability</b> (feeling aggressive, easily upset about little things, moody)</td>
    <td>:</td>
    <td width="65%"><div id="irritability" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow7" class="break">
 <td></td>
    <td><span id="nervousnessSerialNo"></span><b>Nervousness</b> (inner tension, restlessness, feeling fidgety)</td>
    <td>:</td>
    <td width="65%"><div id="nervousness" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow8" class="break">
 <td></td>
    <td><span id="anxietySerialNo"></span><b>Anxiety</b> (feeling panicky)</td>
    <td>:</td>
    <td width="65%"><div id="anxiety" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow9" class="break">
 <td></td>
    <td><span id="physicalExhaustionSerialNo"></span><b>Physical exhaustion/lacking vitality</b></td>
    <td>:</td>
    <td width="65%"><div id="physicalExhaustion" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow10" class="break">
 <td></td>
    <td><span id="muscularStrengthSerialNo"></span><b>Decrease in Muscular strength</b> (feeling of weakness)</td>
    <td>:</td>
    <td width="65%"><div id="muscularStrength" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow11" class="break">
 <td></td>
    <td><span id="depressiveMoodSerialNo"></span><b>Depressive mood</b> (feeling down, sad, on the verge of tears, lack of drive, mood swings, feeling nothing is of any use)</td>
    <td>:</td>
    <td width="65%"><div id="depressiveMood" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow12" class="break">
 <td></td>
    <td><span id="feelingPeakSerialNo"></span><b>Feeling that you have passed your peak</b></td>
    <td>:</td>
    <td width="65%"><div id="feelingPeak" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow13" class="break">
 <td></td>
    <td><span id="feelingBurntOutSerialNo"></span><b>Feeling burnt out, having hit rock-bottom</b></td>
    <td>:</td>
    <td width="65%"><div id="feelingBurntOut" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow14" class="break">
 <td></td>
    <td><span id="beardGrowthSerialNo"></span><b>Decrease in beard growth</b></td>
    <td>:</td>
    <td width="65%"><div id="beardGrowth" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow15" class="break">
 <td></td>
    <td><span id="decreaseInAbilitySerialNo"></span><b>Decrease in ability/frequency to perform sexually</b></td>
    <td>:</td>
    <td width="65%"><div id="decreaseInAbility" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow16" class="break">
 <td></td>
    <td><span id="morningErectionsSerialNo"></span><b>Decrease in the number of morning erections</b></td>
    <td>:</td>
    <td width="65%"><div id="morningErections" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow17" class="break">
 <td></td>
    <td><span id="sexualDesireSerialNo"></span><b>Decrease in sexual desire/libido</b> (lacking pleasure in sex, lacking desire for sexual intercourse)</td>
    <td>:</td>
    <td width="65%"><div id="sexualDesire" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow18" class="break">
 <td></td>
    <td><span id="otherSymptomsFlagSerialNo"></span>Have you got any other symptoms?</td>
    <td>:</td>
    <td width="65%"><div id="otherSymptomsFlag" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="ageingMaleSymptomsRow19" class="break">
 <td></td>
    <td><span id="otherSymptomsDescriptionSerialNo"></span>If yes, Please describe</td>
    <td>:</td>
    <td width="65%"><div id="otherSymptomsDescription" style="white-space: pre-line"></div></td>
</tr>
							
							<tr style="display:none" id="ageingMaleSymptomsRow20" class="break">
								<td></td>
								<td></td><td><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="total" style="white-space: pre-line" ></div></td>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							
							<tr>
								<td></td>
								<td colSpan="2" width="180%" align='right' ><div id="generatedBy" style="white-space: pre-line" ></div></td>
								<td></td>
							</tr>
							<tr>
								<td></td>
								<td  colSpan="2" width="180%" align='right'><div id="generatedDate" style="white-space: pre-line" ></div></td>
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
				if(window.opener.document.getElementById('generalWellBeingTask')!=null && window.opener.document.getElementById('generalWellBeingTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow1').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("generalWellBeingTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;
					document.getElementById('generalWellBeingSerialNo').innerHTML = serialNo+'. ';
					document.getElementById('generalWellBeing').innerHTML = window.opener.document.getElementById('generalWellBeingTask').value;
			    }
				if(window.opener.document.getElementById('jointMuscularPainTask')!=null && window.opener.document.getElementById('jointMuscularPainTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow2').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("jointMuscularPainTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('jointMuscularPainTask').innerHTML = selectedText;
					document.getElementById('jointMuscularPain').innerHTML = window.opener.document.getElementById('jointMuscularPainTask').value;
					serialNo++;
					document.getElementById('jointMuscularPainSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('excessiveSweatingTask')!=null && window.opener.document.getElementById('excessiveSweatingTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow3').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("excessiveSweatingTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('excessiveSweatingTask').innerHTML = selectedText;
					document.getElementById('excessiveSweating').innerHTML = window.opener.document.getElementById('excessiveSweatingTask').value;
					serialNo++;
					document.getElementById('excessiveSweatingSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('sleepProblemsTask')!=null && window.opener.document.getElementById('sleepProblemsTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow4').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("sleepProblemsTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				//	document.getElementById('sleepProblemsTask').innerHTML = selectedText;
					document.getElementById('sleepProblems').innerHTML = window.opener.document.getElementById('sleepProblemsTask').value;
					serialNo++;
					document.getElementById('sleepProblemsSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('feelingTiredTask')!=null && window.opener.document.getElementById('feelingTiredTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow5').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("feelingTiredTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('feelingTiredTask').innerHTML = selectedText;
					document.getElementById('feelingTired').innerHTML = window.opener.document.getElementById('feelingTiredTask').value;
					serialNo++;
					document.getElementById('feelingTiredSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('irritabilityTask')!=null && window.opener.document.getElementById('irritabilityTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow6').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("irritabilityTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('irritabilityTask').innerHTML = selectedText;
					document.getElementById('irritability').innerHTML = window.opener.document.getElementById('irritabilityTask').value;
					serialNo++;
					document.getElementById('irritabilitySerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('nervousnessTask')!=null && window.opener.document.getElementById('nervousnessTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow7').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("nervousnessTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('nervousnessTask').innerHTML = selectedText;
					document.getElementById('nervousness').innerHTML = window.opener.document.getElementById('nervousnessTask').value;
					serialNo++;
					document.getElementById('nervousnessSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('anxietyTask')!=null && window.opener.document.getElementById('anxietyTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow8').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("anxietyTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('anxietyTask').innerHTML = selectedText;
					document.getElementById('anxiety').innerHTML = window.opener.document.getElementById('anxietyTask').value;
					serialNo++;
					document.getElementById('anxietySerialNo').innerHTML = serialNo+'. ';
			      }
			   if(window.opener.document.getElementById('physicalExhaustionTask')!=null && window.opener.document.getElementById('physicalExhaustionTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow9').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("physicalExhaustionTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('physicalExhaustionTask').innerHTML = selectedText;
					document.getElementById('physicalExhaustion').innerHTML = window.opener.document.getElementById('physicalExhaustionTask').value;
					serialNo++;
					document.getElementById('physicalExhaustionSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('muscularStrengthTask')!=null && window.opener.document.getElementById('muscularStrengthTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow10').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("muscularStrengthTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('muscularStrengthTask').innerHTML = selectedText;
					document.getElementById('muscularStrength').innerHTML = window.opener.document.getElementById('muscularStrengthTask').value;serialNo++;
					document.getElementById('muscularStrengthSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('depressiveMoodTask')!=null && window.opener.document.getElementById('depressiveMoodTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow11').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("depressiveMoodTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('depressiveMoodTask').innerHTML = selectedText;
					document.getElementById('depressiveMood').innerHTML = window.opener.document.getElementById('depressiveMoodTask').value;
					serialNo++;
					document.getElementById('depressiveMoodSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('feelingPeakTask')!=null && window.opener.document.getElementById('feelingPeakTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow12').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("feelingPeakTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('feelingPeakTask').innerHTML = selectedText;
					document.getElementById('feelingPeak').innerHTML = window.opener.document.getElementById('feelingPeakTask').value;
					serialNo++;
					document.getElementById('feelingPeakSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('feelingBurntOutTask')!=null && window.opener.document.getElementById('feelingBurntOutTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow13').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("feelingBurntOutTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('feelingBurntOutTask').innerHTML = selectedText;
					document.getElementById('feelingBurntOut').innerHTML = window.opener.document.getElementById('feelingBurntOutTask').value;
					serialNo++;
					document.getElementById('feelingBurntOutSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('beardGrowthTask')!=null && window.opener.document.getElementById('beardGrowthTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow14').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("beardGrowthTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('beardGrowthTask').innerHTML = selectedText;
					document.getElementById('beardGrowth').innerHTML = window.opener.document.getElementById('beardGrowthTask').value;
					serialNo++;
					document.getElementById('beardGrowthSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('decreaseInAbilityTask')!=null && window.opener.document.getElementById('decreaseInAbilityTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow15').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("decreaseInAbilityTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('decreaseInAbilityTask').innerHTML = selectedText;
					document.getElementById('decreaseInAbility').innerHTML = window.opener.document.getElementById('decreaseInAbilityTask').value;
					serialNo++;
					document.getElementById('decreaseInAbilitySerialNo').innerHTML = serialNo+'. ';
			      }
			   if(window.opener.document.getElementById('morningErectionsTask')!=null && window.opener.document.getElementById('morningErectionsTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow16').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("morningErectionsTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('morningErectionsTask').innerHTML = selectedText;
					document.getElementById('morningErections').innerHTML = window.opener.document.getElementById('morningErectionsTask').value;
					serialNo++;
					document.getElementById('morningErectionsSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('sexualDesireTask')!=null && window.opener.document.getElementById('sexualDesireTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow17').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("sexualDesireTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('sexualDesireTask').innerHTML = selectedText;
					document.getElementById('sexualDesire').innerHTML = window.opener.document.getElementById('sexualDesireTask').value;
					serialNo++;
					document.getElementById('sexualDesireSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('otherSymptomsFlagTask')!=null && window.opener.document.getElementById('otherSymptomsFlagTask').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow18').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("otherSymptomsFlagTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('otherSymptomsFlagTask').innerHTML = selectedText;
					document.getElementById('otherSymptomsFlag').innerHTML = window.opener.document.getElementById('otherSymptomsFlagTask').value;
					serialNo++;
					document.getElementById('otherSymptomsFlagSerialNo').innerHTML = serialNo+'. ';
				}
				if(window.opener.document.getElementById('otherSymptomsDescription')!=null && window.opener.document.getElementById('otherSymptomsDescription').value!=""){
					document.getElementById('ageingMaleSymptomsRow20').style.display = 'table-row';
					document.getElementById('ageingMaleSymptomsRow19').style.display = 'table-row';
					//var skillsSelect = window.opener.document.getElementById("otherSymptomsDescription");
					//var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//document.getElementById('otherSymptomsDescription').innerHTML = selectedText;
					document.getElementById('otherSymptomsDescription').innerHTML = window.opener.document.getElementById('otherSymptomsDescription').value;
					serialNo++;
					document.getElementById('otherSymptomsDescriptionSerialNo').innerHTML = serialNo+'. ';
				}
			
			
					if(window.opener.document.getElementById('total')!=null && window.opener.document.getElementById('total').value>=0){
						
						document.getElementById('total').innerHTML = window.opener.document.getElementById('total').value;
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