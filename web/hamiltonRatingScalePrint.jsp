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
	/*margin: 25mm 10mm 15mm 10mm; */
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
								<td colSpan="6" ><center><b><h3>HAMILTON ANXIETY RATING SCALE (HAM-A)</h3></b></center></td>
							</tr>
							<tr style="display:none" id="hamilRow1" class="break">
    <td></td>
    <td><span id="activityScoreSerialNo"></span>Anxious Mood - Worries, anticipation of the worst, fearful, anticipation, irritability</td>
    <td>:</td>
    <td width="65%"><div id="activityScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamilRow2" class="break">
    <td></td>
    <td><span id="respirationScoreSerialNo"></span>Tension - feelings of tension, fatigability, startle response, moved to tears easily, trembling, feeling of restlessness, inability to relax</td>
    <td>:</td>
    <td width="65%"><div id="respirationScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamilRow3" class="break">
    <td></td>
    <td><span id="circulationScoreSerialNo"></span>Fear - Of dark, of strangers, of being left alone, of animals, of traffic, of crowds</td>
    <td>:</td>
    <td width="65%"><div id="circulationScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamilRow4" class="break">
    <td></td>
    <td><span id="consciousnessScoreSerialNo"></span>Insomnia - Difficulty in falling asleep, broken sleep, unsatisfying sleep and fatigue on waking, dreams, nightmares, night terrors</td>
    <td>:</td>
    <td width="65%"><div id="consciousnessScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamilRow5" class="break">
    <td></td>
    <td><span id="o2SatScoreSerialNo"></span>Intellectual - Difficulty in concentration, poor memory</td>
    <td>:</td>
    <td width="65%"><div id="o2SatScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamilRow6" class="break">
    <td></td>
    <td><span id="depressedScoreSerialNo"></span>Depressed Mood - Loss of interest, lack of pleasure in hobbies, depression, early waking, diurnal swing</td>
    <td>:</td>
    <td width="65%"><div id="depressedScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamilRow7" class="break">
    <td></td>
    <td><span id="somaticScoreSerialNo"></span>Somatic (muscular) - Pains and aches, twitching, stiffness, myoclonic jerks, grinding of teeth, unsteady voice, increased muscular tone</td>
    <td>:</td>
    <td width="65%"><div id="somaticScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamilRow8" class="break">
    <td></td>
    <td><span id="sensoryScoreSerialNo"></span>Somatic (sensory) - Tinnitus, blurring of vision, hot and cold flushes, feeling of weakness, pricking sensation</td>
    <td>:</td>
    <td width="65%"><div id="sensoryScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamilRow9" class="break">
    <td></td>
    <td><span id="cardiovascularScoreSerialNo"></span>Cardiovascular symptoms - Tachycardia, palpitations, pain in chest, throbbing of vessels, fainting</td>
    <td>:</td>
    <td width="65%"><div id="cardiovascularScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamilRow10" class="break">
    <td></td>
    <td><span id="respiratoryScoreSerialNo"></span>Respiratory symptoms - Pressure or constriction in chest, choking feelings, sighing, dyspnea</td>
    <td>:</td>
    <td width="65%"><div id="respiratoryScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamilRow11" class="break">
    <td></td>
    <td><span id="gastointestinalScoreSerialNo"></span>Gastrointestinal symptoms - Difficulty in swallowing, wind, abdominal pain, burning sensation, abdominal fullness, nausea, vomiting, borborygmi, looseness of bowels, loss of weight, constipation</td>
    <td>:</td>
    <td width="65%"><div id="gastointestinalScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamilRow12" class="break">
    <td></td>
    <td><span id="gentiourinaryScoreSerialNo"></span>Genitourinary symptoms - Frequency of micturition, urgency of micturition, amenorrhea, menorrhagia, development of frigidity, pressure ejaculation, loss of libido, impotence</td>
    <td>:</td>
    <td width="65%"><div id="gentiourinaryScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamilRow13" class="break">
    <td></td>
    <td><span id="automaticScoreSerialNo"></span>Autonomic symptoms - Dry mouth, flushing, pallor, tendency to sweat, giddiness, tension headache, raising of hair</td>
    <td>:</td>
    <td width="65%"><div id="automaticScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="hamilRow14" class="break">
    <td></td>
    <td><span id="behaviorScoreSerialNo"></span>Behavior at interview - Fidgeting, restlessness or pacing, tremor of hands, furrowed brow, strained face, sighing or rapid respiration, facial pallor, swallowing, etc.</td>
    <td>:</td>
    <td width="65%"><div id="behaviorScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="nihStrokeRow15" class="break">
    <td></td>
    <td><span id="inattentionScoreSerialNo"></span></td>
    <td>:</td>
    <td width="65%"><div id="inattentionScore" style="white-space: pre-line"></div></td>
</tr>

							<tr style="display:none" id="hamiltonRow15" class="break">
								<td></td>
								<td></td><td><b>Total:&nbsp;</b></td>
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
					if(window.opener.document.getElementById('activityScore')!=null && window.opener.document.getElementById('activityScore').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("activityTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('activityScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('activityTask').innerHTML = selectedText;
						document.getElementById('activityScore').innerHTML = window.opener.document.getElementById('activityTask').value;
					}
					if(window.opener.document.getElementById('respirationTask')!=null && window.opener.document.getElementById('respirationTask').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("respirationTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('respirationScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('respirationTask').innerHTML = selectedText;
						document.getElementById('respirationScore').innerHTML = window.opener.document.getElementById('respirationTask').value;
					}
					if(window.opener.document.getElementById('circulationTask')!=null && window.opener.document.getElementById('circulationTask').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("circulationTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('circulationScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('circulationTask').innerHTML = selectedText;
						document.getElementById('circulationScore').innerHTML = window.opener.document.getElementById('circulationTask').value;
					}
					if(window.opener.document.getElementById('consciousnessTask')!=null && window.opener.document.getElementById('consciousnessTask').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("consciousnessTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('consciousnessScoreSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('consciousnessTask').innerHTML = selectedText;
						document.getElementById('consciousnessScore').innerHTML = window.opener.document.getElementById('consciousnessTask').value;
					}
					if(window.opener.document.getElementById('o2SatTask')!=null && window.opener.document.getElementById('o2SatTask').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("o2SatTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('o2SatScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('o2SatTask').innerHTML = selectedText;
						document.getElementById('o2SatScore').innerHTML = window.opener.document.getElementById('o2SatTask').value;
					}
					if(window.opener.document.getElementById('depressed')!=null && window.opener.document.getElementById('depressed').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("depressed");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('depressedScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('depressed').innerHTML = selectedText;
						document.getElementById('depressedScore').innerHTML = window.opener.document.getElementById('depressed').value;
					}
					if(window.opener.document.getElementById('somatic')!=null && window.opener.document.getElementById('somatic').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("somatic");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('somaticScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('somatic').innerHTML = selectedText;
						document.getElementById('somaticScore').innerHTML = window.opener.document.getElementById('somatic').value;
					}
					if(window.opener.document.getElementById('sensory')!=null && window.opener.document.getElementById('sensory').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("sensory");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('sensoryScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('sensory').innerHTML = selectedText;
						document.getElementById('sensoryScore').innerHTML = window.opener.document.getElementById('sensory').value;
					}
					if(window.opener.document.getElementById('cardiovascular')!=null && window.opener.document.getElementById('cardiovascular').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("cardiovascular");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('cardiovascularScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('cardiovascular').innerHTML = selectedText;
						document.getElementById('cardiovascularScore').innerHTML = window.opener.document.getElementById('cardiovascular').value;
					}
					if(window.opener.document.getElementById('respiratory')!=null && window.opener.document.getElementById('respiratory').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("respiratory");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('respiratoryScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('respiratory').innerHTML = selectedText;
						document.getElementById('respiratoryScore').innerHTML = window.opener.document.getElementById('respiratory').value;
					}
					if(window.opener.document.getElementById('gastointestinal')!=null && window.opener.document.getElementById('gastointestinal').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow11').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("gastointestinal");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('gastointestinalScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('gastointestinal').innerHTML = selectedText;
						document.getElementById('gastointestinalScore').innerHTML = window.opener.document.getElementById('gastointestinal').value;
					}
					if(window.opener.document.getElementById('gentiourinary')!=null && window.opener.document.getElementById('gentiourinary').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow12').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("gentiourinary");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('gentiourinaryScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('gentiourinary').innerHTML = selectedText;
						document.getElementById('gentiourinaryScore').innerHTML = window.opener.document.getElementById('gentiourinary').value;
					}
					if(window.opener.document.getElementById('automatic')!=null && window.opener.document.getElementById('automatic').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow13').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("automatic");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('automaticScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('automatic').innerHTML = selectedText;
						document.getElementById('automaticScore').innerHTML = window.opener.document.getElementById('automatic').value;
					}
					if(window.opener.document.getElementById('behavior')!=null && window.opener.document.getElementById('behavior').value!=""){
						document.getElementById('hamiltonRow15').style.display = 'table-row';
						document.getElementById('hamilRow14').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("behavior");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('behaviorScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('behavior').innerHTML = selectedText;
						document.getElementById('behaviorScore').innerHTML = window.opener.document.getElementById('behavior').value;
					}
					if(window.opener.document.getElementById('totalScore')!=null && window.opener.document.getElementById('totalScore').value>=0){
						
						document.getElementById('totalScore').innerHTML = window.opener.document.getElementById('totalScore').value;
					}
				if(window.opener.document.getElementById('generatedBy')!=null && window.opener.document.getElementById('generatedBy').value!=""){
						document.getElementById('generatedBy').innerHTML = window.opener.document.getElementById('generatedBy').value;
				}
				//alert(window.opener.document.getElementById('generatedDate'));
				if(window.opener.document.getElementById('generatedDate')!=null && window.opener.document.getElementById('generatedDate').value!=""){
						document.getElementById('generatedDate').innerHTML = window.opener.document.getElementById('generatedDate').value;
				}
				window.print();
			}
		</script>
	</body>
</html> 