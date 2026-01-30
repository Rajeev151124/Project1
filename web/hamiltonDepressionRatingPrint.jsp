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
								<td colSpan="6" ><center><b><h3>HAMILTON DEPRESSION RATING SCALE</h3></b></center></td>
							</tr>
							<tr style="display:none" id="hamiltonRow1" class="break">
    <td></td>
    <td><span id="depressedMoodSerialNo"></span>Depressed Mood</td>
    <td>:</td>
    <td width="65%"><div id="depressedMood" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow2" class="break">
    <td></td>
    <td><span id="feelingsOfGuiltSerialNo"></span>Feelings of Guilt</td>
    <td>:</td>
    <td width="65%"><div id="feelingsOfGuilt" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow3" class="break">
    <td></td>
    <td><span id="suicideSerialNo"></span>Suicide</td>
    <td>:</td>
    <td width="65%"><div id="suicide" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow4" class="break">
    <td></td>
    <td><span id="insomniaEarlySerialNo"></span>Insomnia Early</td>
    <td>:</td>
    <td width="65%"><div id="insomniaEarly" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow5" class="break">
    <td></td>
    <td><span id="insomniaMiddleSerialNo"></span>Insomnia Middle</td>
    <td>:</td>
    <td width="65%"><div id="insomniaMiddle" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow6" class="break">
    <td></td>
    <td><span id="insomniaLateSerialNo"></span>Insomnia Late</td>
    <td>:</td>
    <td width="65%"><div id="insomniaLate" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow7" class="break">
    <td></td>
    <td><span id="workAndActivitiesSerialNo"></span>Work and Activities</td>
    <td>:</td>
    <td width="65%"><div id="workAndActivities" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow8" class="break">
    <td></td>
    <td><span id="retardationSerialNo"></span>Retardation</td>
    <td>:</td>
    <td width="65%"><div id="retardation" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow9" class="break">
    <td></td>
    <td><span id="agitationSerialNo"></span>Agitation</td>
    <td>:</td>
    <td width="65%"><div id="agitation" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow10" class="break">
    <td></td>
    <td><span id="anxietyPsychicSerialNo"></span>Anxiety-Psychic</td>
    <td>:</td>
    <td width="65%"><div id="anxietyPsychic" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow11" class="break">
    <td></td>
    <td><span id="anxietySomaticSerialNo"></span><b>Anxiety-Somatic</b><br>(Physiological concomitants of anxiety such as: Gastrointestinal - dry mouth, wind, indigestion, diarrhea, cramps, belching, Cardiovascular palpitations, headaches, Respiratory - hyperventilation, sighing, Urinary frequency, Sweating)</td>
    <td>:</td>
    <td width="65%"><div id="anxietySomatic" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow12" class="break">
    <td></td>
    <td><span id="somaticSymptomsGastrointestinalSerialNo"></span>Somatic Symptoms - Gastrointestinal</td>
    <td>:</td>
    <td width="65%"><div id="somaticSymptomsGastrointestinal" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow13" class="break">
    <td></td>
    <td><span id="somaticSymptomsGeneralSerialNo"></span>Somatic Symptoms - General</td>
    <td>:</td>
    <td width="65%"><div id="somaticSymptomsGeneral" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow14" class="break">
    <td></td>
    <td><span id="genitalSymptomsSerialNo"></span><b>Genital Symptoms</b><br>(Not ascertained Symptoms such as: loss of libido, menstrual disturbances)</td>
    <td>:</td>
    <td width="65%"><div id="genitalSymptoms" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow15" class="break">
    <td></td>
    <td><span id="hypochondriasisSerialNo"></span>Hypochondriasis</td>
    <td>:</td>
    <td width="65%"><div id="hypochondriasis" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow16" class="break">
    <td></td>
    <td><span id="ratingByHistorySerialNo"></span>A) When Rating by History:</td>
    <td>:</td>
    <td width="65%"><div id="ratingByHistory" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow17" class="break">
    <td></td>
    <td><span id="ratingByWardSerialNo"></span>B) On Weekly Ratings by Ward Psychiatrist, When Actual Changes are Measured:</td>
    <td>:</td>
    <td width="65%"><div id="ratingByWard" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow18" class="break">
    <td></td>
    <td><span id="insightSerialNo"></span>Insight</td>
    <td>:</td>
    <td width="65%"><div id="insight" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow19" class="break">
    <td></td>
    <td><span id="symptomsMorningEveningSerialNo"></span>A) Note whether symptoms are worse in the morning or evening (Mark none if no variations)</td>
    <td>:</td>
    <td width="65%"><div id="symptomsMorningEvening" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow20" class="break">
    <td></td>
    <td><span id="rateSeveritySerialNo"></span>B) If there are variations please rate severity (Mark none if no variations)</td>
    <td>:</td>
    <td width="65%"><div id="rateSeverity" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow21" class="break">
    <td></td>
    <td><span id="depersonalizationAndDerealizationSerialNo"></span>Depersonalization and Derealization (Such as feeling of unreality, nihilistic ideas)</td>
    <td>:</td>
    <td width="65%"><div id="depersonalizationAndDerealization" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow22" class="break">
    <td></td>
    <td><span id="paranoidSymptomsSerialNo"></span>Paranoid Symptoms</td>
    <td>:</td>
    <td width="65%"><div id="paranoidSymptoms" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamiltonRow23" class="break">
    <td></td>
    <td><span id="obsessionalSymptomsSerialNo"></span>Obsessional and Compulsive Symptoms</td>
    <td>:</td>
    <td width="65%"><div id="obsessionalSymptoms" style="white-space: pre-line"></div></td>
</tr>

							
							
							<tr style="display:none" id="hamiltonRow24" class="break">
								<td></td>
								<td></td><td><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="total" style="white-space: pre-line" ></div></td>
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
					if(window.opener.document.getElementById('depressedMoodTask')!=null && window.opener.document.getElementById('depressedMoodTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("depressedMoodTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('depressedMoodSerialNo').innerHTML = serialNo+'. '; //document.getElementById('depressedMoodTask').innerHTML = selectedText;
						document.getElementById('depressedMood').innerHTML = window.opener.document.getElementById('depressedMoodTask').value;
				    }
					if(window.opener.document.getElementById('feelingsOfGuiltTask')!=null && window.opener.document.getElementById('feelingsOfGuiltTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("feelingsOfGuiltTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('feelingsOfGuiltSerialNo').innerHTML = serialNo+'. '; //document.getElementById('feelingsOfGuiltTask').innerHTML = selectedText;
						document.getElementById('feelingsOfGuilt').innerHTML = window.opener.document.getElementById('feelingsOfGuiltTask').value;
					}
					if(window.opener.document.getElementById('suicideTask')!=null && window.opener.document.getElementById('suicideTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("suicideTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('suicideSerialNo').innerHTML = serialNo+'. '; //document.getElementById('suicideTask').innerHTML = selectedText;
						document.getElementById('suicide').innerHTML = window.opener.document.getElementById('suicideTask').value;
					}
					if(window.opener.document.getElementById('insomniaEarlyTask')!=null && window.opener.document.getElementById('insomniaEarlyTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("insomniaEarlyTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('insomniaEarlySerialNo').innerHTML = serialNo+'. '; //	document.getElementById('insomniaEarlyTask').innerHTML = selectedText;
						document.getElementById('insomniaEarly').innerHTML = window.opener.document.getElementById('insomniaEarlyTask').value;
					}
					if(window.opener.document.getElementById('insomniaMiddleTask')!=null && window.opener.document.getElementById('insomniaMiddleTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("insomniaMiddleTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('insomniaMiddleSerialNo').innerHTML = serialNo+'. '; //document.getElementById('insomniaMiddleTask').innerHTML = selectedText;
						document.getElementById('insomniaMiddle').innerHTML = window.opener.document.getElementById('insomniaMiddleTask').value;
					}
					if(window.opener.document.getElementById('insomniaLateTask')!=null && window.opener.document.getElementById('insomniaLateTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("insomniaLateTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('insomniaLateSerialNo').innerHTML = serialNo+'. '; //document.getElementById('insomniaLateTask').innerHTML = selectedText;
						document.getElementById('insomniaLate').innerHTML = window.opener.document.getElementById('insomniaLateTask').value;
					}
					if(window.opener.document.getElementById('workAndActivitiesTask')!=null && window.opener.document.getElementById('workAndActivitiesTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("workAndActivitiesTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('workAndActivitiesSerialNo').innerHTML = serialNo+'. '; //document.getElementById('workAndActivitiesTask').innerHTML = selectedText;
						document.getElementById('workAndActivities').innerHTML = window.opener.document.getElementById('workAndActivitiesTask').value;
					}
					if(window.opener.document.getElementById('retardationTask')!=null && window.opener.document.getElementById('retardationTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("retardationTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('retardationSerialNo').innerHTML = serialNo+'. '; //document.getElementById('retardationTask').innerHTML = selectedText;
						document.getElementById('retardation').innerHTML = window.opener.document.getElementById('retardationTask').value;
				      }
				   if(window.opener.document.getElementById('agitationTask')!=null && window.opener.document.getElementById('agitationTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("agitationTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('agitationSerialNo').innerHTML = serialNo+'. '; //document.getElementById('agitationTask').innerHTML = selectedText;
						document.getElementById('agitation').innerHTML = window.opener.document.getElementById('agitationTask').value;
					}
					if(window.opener.document.getElementById('anxietyPsychicTask')!=null && window.opener.document.getElementById('anxietyPsychicTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("anxietyPsychicTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('anxietyPsychicSerialNo').innerHTML = serialNo+'. '; //document.getElementById('anxietyPsychicTask').innerHTML = selectedText;
						document.getElementById('anxietyPsychic').innerHTML = window.opener.document.getElementById('anxietyPsychicTask').value;
					}
					if(window.opener.document.getElementById('anxietySomaticTask')!=null && window.opener.document.getElementById('anxietySomaticTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow11').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("anxietySomaticTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('anxietySomaticSerialNo').innerHTML = serialNo+'. '; //document.getElementById('anxietySomaticTask').innerHTML = selectedText;
						document.getElementById('anxietySomatic').innerHTML = window.opener.document.getElementById('anxietySomaticTask').value;
					}
					if(window.opener.document.getElementById('somaticSymptomsGastrointestinalTask')!=null && window.opener.document.getElementById('somaticSymptomsGastrointestinalTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow12').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("somaticSymptomsGastrointestinalTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('somaticSymptomsGastrointestinalSerialNo').innerHTML = serialNo+'. '; //document.getElementById('somaticSymptomsGastrointestinalTask').innerHTML = selectedText;
						document.getElementById('somaticSymptomsGastrointestinal').innerHTML = window.opener.document.getElementById('somaticSymptomsGastrointestinalTask').value;
					}
					if(window.opener.document.getElementById('somaticSymptomsGeneralTask')!=null && window.opener.document.getElementById('somaticSymptomsGeneralTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow13').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("somaticSymptomsGeneralTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('somaticSymptomsGeneralSerialNo').innerHTML = serialNo+'. '; //document.getElementById('somaticSymptomsGeneralTask').innerHTML = selectedText;
						document.getElementById('somaticSymptomsGeneral').innerHTML = window.opener.document.getElementById('somaticSymptomsGeneralTask').value;
					}
					if(window.opener.document.getElementById('genitalSymptomsTask')!=null && window.opener.document.getElementById('genitalSymptomsTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow14').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("genitalSymptomsTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('genitalSymptomsSerialNo').innerHTML = serialNo+'. '; //document.getElementById('genitalSymptomsTask').innerHTML = selectedText;
						document.getElementById('genitalSymptoms').innerHTML = window.opener.document.getElementById('genitalSymptomsTask').value;
					}
					if(window.opener.document.getElementById('hypochondriasisTask')!=null && window.opener.document.getElementById('hypochondriasisTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("hypochondriasisTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('hypochondriasisSerialNo').innerHTML = serialNo+'. '; //document.getElementById('hypochondriasisTask').innerHTML = selectedText;
						document.getElementById('hypochondriasis').innerHTML = window.opener.document.getElementById('hypochondriasisTask').value;
				      }
				   if(window.opener.document.getElementById('ratingByHistoryTask')!=null && window.opener.document.getElementById('ratingByHistoryTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow16').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("ratingByHistoryTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('ratingByHistorySerialNo').innerHTML = serialNo+'. '; //document.getElementById('ratingByHistoryTask').innerHTML = selectedText;
						document.getElementById('ratingByHistory').innerHTML = window.opener.document.getElementById('ratingByHistoryTask').value;
					}
					if(window.opener.document.getElementById('ratingByWardTask')!=null && window.opener.document.getElementById('ratingByWardTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow17').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("ratingByWardTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('ratingByWardSerialNo').innerHTML = serialNo+'. '; //document.getElementById('ratingByWardTask').innerHTML = selectedText;
						document.getElementById('ratingByWard').innerHTML = window.opener.document.getElementById('ratingByWardTask').value;
					}
					if(window.opener.document.getElementById('insightTask')!=null && window.opener.document.getElementById('insightTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow18').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("insightTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('insightSerialNo').innerHTML = serialNo+'. '; //document.getElementById('insightTask').innerHTML = selectedText;
						document.getElementById('insight').innerHTML = window.opener.document.getElementById('insightTask').value;
					}
					if(window.opener.document.getElementById('symptomsMorningEveningTask')!=null && window.opener.document.getElementById('symptomsMorningEveningTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow19').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("symptomsMorningEveningTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('symptomsMorningEveningSerialNo').innerHTML = serialNo+'. '; //document.getElementById('symptomsMorningEveningTask').innerHTML = selectedText;
						document.getElementById('symptomsMorningEvening').innerHTML = window.opener.document.getElementById('symptomsMorningEveningTask').value;
					}
		
					if(window.opener.document.getElementById('rateSeverityTask')!=null && window.opener.document.getElementById('rateSeverityTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow20').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("rateSeverityTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('rateSeveritySerialNo').innerHTML = serialNo+'. '; //document.getElementById('rateSeverityTask').innerHTML = selectedText;
						document.getElementById('rateSeverity').innerHTML = window.opener.document.getElementById('rateSeverityTask').value;
					}
					if(window.opener.document.getElementById('depersonalizationAndDerealizationTask')!=null && window.opener.document.getElementById('depersonalizationAndDerealizationTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow21').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("depersonalizationAndDerealizationTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('depersonalizationAndDerealizationSerialNo').innerHTML = serialNo+'. '; //document.getElementById('depersonalizationAndDerealizationTask').innerHTML = selectedText;
						document.getElementById('depersonalizationAndDerealization').innerHTML = window.opener.document.getElementById('depersonalizationAndDerealizationTask').value;
					}
					if(window.opener.document.getElementById('paranoidSymptomsTask')!=null && window.opener.document.getElementById('paranoidSymptomsTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow22').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("paranoidSymptomsTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('paranoidSymptomsSerialNo').innerHTML = serialNo+'. '; //document.getElementById('paranoidSymptomsTask').innerHTML = selectedText;
						document.getElementById('paranoidSymptoms').innerHTML = window.opener.document.getElementById('paranoidSymptomsTask').value;
					}
					if(window.opener.document.getElementById('obsessionalSymptomsTask')!=null && window.opener.document.getElementById('obsessionalSymptomsTask').value!=""){
						document.getElementById('hamiltonRow24').style.display = 'table-row';
						document.getElementById('hamiltonRow23').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("obsessionalSymptomsTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('obsessionalSymptomsSerialNo').innerHTML = serialNo+'. '; //document.getElementById('obsessionalSymptomsTask').innerHTML = selectedText;
						document.getElementById('obsessionalSymptoms').innerHTML = window.opener.document.getElementById('obsessionalSymptomsTask').value;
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