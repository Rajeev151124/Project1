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
	margin: 25mm 10mm 15mm 10mm; 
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
										<td><div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>
										
									</tr>

				</table>
								<br><br>
								<table style="border:1px solid #000; font-size:13px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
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
										<td><strong><label id="dischargeDateTilte">Discharge Date</label></strong></td>
										<td id="dischargeDateColaon" >:</td>
										<td><label id="discDate"></label></td>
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
								<td colSpan="3" ><center><b><h3>Physiotherapy Note</h3></b></center></td>
							</tr>
							<tr style="display:none" id="rankinScaleRow" class="break">
								<td width="45%" ><h3>Modified Rankin Scale</h3></td>
								<td width="65%"><div id="rankinScale" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="rankinScaleScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="rankinScaleRow1" class="break">
							    <td></td><td></td>
								<td><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="rankinScaleTotal" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="barthelIndexRow" class="break">
								<td width="25%" colSpan="3"><h3>The Barthel ADL Index</h3></td>
								<td></td>
							</tr>
							<tr style="display:none" id="barthelIndexRow1" class="break">
								<td></td>
								<td width="65%"><div id="feeding" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="feedingScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="barthelIndexRow2" class="break">
								<td></td>
								<td width="65%"><div id="bathing" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="bathingScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="barthelIndexRow3" class="break">
								<td></td>
								<td width="65%"><div id="grooming" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="groomingScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="barthelIndexRow4" class="break">
								<td></td>
								<td width="65%"><div id="dressing" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="dressingScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="barthelIndexRow5" class="break">
								<td></td>
								<td width="65%"><div id="bowels" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="bowelsScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="barthelIndexRow6" class="break">
								<td></td>
								<td width="65%"><div id="bladder" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="bladderScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="barthelIndexRow7" class="break">
								<td></td>
								<td width="65%"><div id="toiletUse" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="toiletUseScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="barthelIndexRow8" class="break">
								<td></td>
								<td width="65%"><div id="transfers" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="transfersScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="barthelIndexRow9" class="break">
								<td></td>
								<td width="65%"><div id="mobility" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="mobilityScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="barthelIndexRow10" class="break">
								<td></td>
								<td width="65%"><div id="stairs" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="stairsScore" style="white-space: pre-line" ></div></td>
							</tr>	
							<tr style="display:none" id="barthelIndexRow11" class="break">
								<td></td>
								<td></td><td><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="barthelIndexTotal" style="white-space: pre-line" ></div></td>
							</tr>
							<!--3rd one-->
							<tr style="display:none" id="nihStrokeRow" class="break">
								<td width="25%" colSpan="3"><h3>NIH Stroke Scale</h3></td>
								<td></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow1" class="break">
								<td></td>
								<td width="65%"><div id="consciousness" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="consciousnessScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow2" class="break">
								<td></td>
								<td width="65%"><div id="patientAge" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="patientAgeScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow3" class="break">
								<td></td>
								<td width="65%"><div id="patientEyes" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="patientEyesScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow4" class="break">
								<td></td>
								<td width="65%"><div id="gaze" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="gazeScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow5" class="break">
								<td></td>
								<td width="65%"><div id="visualField" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="visualFieldScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow6" class="break">
								<td></td>
								<td width="65%"><div id="facialParesis" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="facialParesisScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow7" class="break">
								<td></td>
								<td width="65%"><div id="rightArm" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="rightArmScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow8" class="break">
								<td></td>
								<td width="65%"><div id="lefttArm" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="lefttArmScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow9" class="break">
								<td></td>
								<td width="65%"><div id="rightLeg" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="rightLegScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow10" class="break">
								<td></td>
								<td width="65%"><div id="leftLeg" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="leftLegScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow11" class="break">
								<td></td>
								<td width="65%"><div id="limbAtaxia" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="limbAtaxiaScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow12" class="break">
								<td></td>
								<td width="65%"><div id="pinprick" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="pinprickScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow13" class="break">
								<td></td>
								<td width="65%"><div id="language" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="languageScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow14" class="break">
								<td></td>
								<td width="65%"><div id="dysarthria" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="dysarthriaScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow15" class="break">
								<td></td>
								<td width="65%"><div id="inattention" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="inattentionScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="nihStrokeRow16" class="break">
								<td></td>
								<td></td><td><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="nihStrokeScaleTotal" style="white-space: pre-line" ></div></td>
							</tr>
							<!--4th one-->
							<tr style="display:none" id="brackmannRow" class="break">
								<td width="34%" colSpan="3"><h3>House-Brackmann Facial Nerve Grading System</h3></td>
								<td></td>
							</tr>
							<tr style="display:none" id="brackmannRow1" class="break">
								<td width="30%">Grade I - Normal</td>
								<td width="65%"><div id="gradeOne" style="white-space: pre-line" ></div></td>
								<td></td><td></td>
							</tr>
							<tr style="display:none" id="brackmannRow2" class="break">
								<td width="30%" >Grade II - Slight Dysfunction</td>
								<td width="65%"><div id="gradeTwo" style="white-space: pre-line" ></div></td>
								<td></td><td></td>
							</tr>
							<tr style="display:none" id="brackmannRow3" class="break">
								<td width="30%">Grade III - Moderate Dysfunction</td>
								<td width="65%"><div id="gradeThree" style="white-space: pre-line" ></div></td>
								<td></td><td></td>
							</tr>
							<tr style="display:none" id="brackmannRow4" class="break">
								<td width="30%">Grade IV - Moderate Severe Dysfunction</td>
								<td width="65%"><div id="gradeFour" style="white-space: pre-line" ></div></td>
								<td></td><td></td>
							</tr>
							<tr style="display:none" id="brackmannRow5" class="break">
								<td width="30%">Grade V - Severe Dysfunction</td>
								<td width="65%"><div id="gradeFive" style="white-space: pre-line" ></div></td>
								<td></td>
								<td></td>
							</tr>
							<tr style="display:none" id="brackmannRow6" class="break">
								<td width="30%">Grade VI - Total Paralysis</td>
								<td width="65%"><div id="gradeSix" style="white-space: pre-line" ></div></td>
								<td></td><td></td>
							</tr>
							<!--5th one-->
							<tr style="display:none" id="saraRow" class="break">
								<td colSpan="3" width="34%"><h3>Scale for the assessment and rating of ataxia(SARA)</h3></td>
								<td></td>
							</tr>
							<tr style="display:none" id="saraRow1" class="break">
								<td></td>
								<td width="65%"><div id="saraGait" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="saraGaitScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="saraRow2" class="break">
								<td></td>
								<td width="65%"><div id="saraStance" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="saraStanceScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="saraRow3" class="break">
								<td></td>
								<td width="65%"><div id="saraSitting" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="saraSittingScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="saraRow4" class="break">
								<td></td>
								<td width="65%"><div id="saraSpeechDisturbance" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="saraSpeechDisturbanceScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="saraRow5" class="break">
								<td></td>
								<td width="65%"><div id="saraFingerChase" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="saraFingerChaseScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="saraRow6" class="break">
								<td></td>
								<td width="65%"><div id="saraNoseFinger" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="saraNoseFingerScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="saraRow7" class="break">
								<td></td>
								<td width="65%"><div id="saraHandMovements" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="saraHandMovementsScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="saraRow8" class="break">
								<td></td>
								<td width="65%"><div id="saraHeelShin" style="white-space: pre-line" ></div></td>
								<td></td>
								<td width="65%"><div id="saraHeelShinScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="saraRow9" class="break">
								<td></td>
								<td></td><td><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="saraGainTotal" style="white-space: pre-line" ></div></td>
							</tr>
							<!--6th one-->
							<tr style="display:none" id="updrsRow" class="break">
								<td colSpan="3" width="34%"><h3>Unified Parkinson's Disease Rating Scale(UPDRS)</h3></td>
								<td></td>
							</tr>
							<tr style="display:none" id="updrsRow51" class="break">
								<td width="34%"><h4>1.Mentation, Behavior and Mood</h4></td>
								<td></td><td></td><td></td>
							</tr>
							<tr style="display:none" id="updrsRow1" class="break">
								<td width="10%">Intellectual Impairment</div></td>
								<td colSpan="2" width="60%"><div id="impairment" style="white-space: pre-line" ></td>
								<td width="20%"><div id="impairmentScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow2" class="break">
								
								<td width="25%">Thought Disorder (Due to dementia or drug intoxication)</div></td>
								<td  colSpan="2"  width="35%"><div id="disorder" style="white-space: pre-line" ></td>
								<td width="40%"><div id="disorderScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow3" class="break">
								
								<td width="25%">Depression</div></td>
								<td  colSpan="2"  width="35%"><div id="depression" style="white-space: pre-line" ></td>
								<td width="40%"><div id="depressionScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow4" class="break">
								
								<td width="25%">Motivation/Initiative</div></td>
								<td  colSpan="2"  width="35%"><div id="motivation" style="white-space: pre-line" ></td>
								<td width="40%"><div id="motivationScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow5" class="break">
								<td></td>
								<td></td><td align="right"><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="updrsMoodTotal" style="white-space: pre-line" ></div></td>
							</tr>
							<!--updrs 2nd part-->
							<tr style="display:none" id="updrsRow52" class="break">
								<td colspan="2" width="34%"><h4>2. Activities of Daily Living (for both "on" and "off")</h4></td>
								<td></td><td></td>
							</tr>
							<tr style="display:none" id="updrsRow6" class="break">
								<td width="25%">Speech</div></td>
								<td colSpan="2" width="35%"><div id="speech" style="white-space: pre-line" ></td>
								<td width="20%"><div id="speechScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow7" class="break">
								<td width="25%">Salivation</div></td>
								<td colSpan="2" width="35%"><div id="salivation" style="white-space: pre-line" ></td>
								<td width="20%"><div id="salivationScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow8" class="break">
								<td width="25%">Swallowing</div></td>
								<td colSpan="2" width="35%"><div id="swallowing" style="white-space: pre-line" ></td>
								<td width="20%"><div id="swallowingScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow9" class="break">
								<td width="25%">Handwriting</div></td>
								<td colSpan="2" width="35%"><div id="handwriting" style="white-space: pre-line" ></td>
								<td width="20%"><div id="handwritingScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow10" class="break">
								<td width="25%">Cutting food and handling utensils</div></td>
								<td colSpan="2" width="35%"><div id="utensils" style="white-space: pre-line" ></td>
								<td width="20%"><div id="utensilsScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow11" class="break">
								<td width="25%">Dressing</div></td>
								<td colSpan="2" width="35%"><div id="updrsDressing" style="white-space: pre-line" ></td>
								<td width="20%"><div id="updrsDressingScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow12" class="break">
								<td width="25%">Hygiene</div></td>
								<td colSpan="2" width="35%"><div id="hygiene" style="white-space: pre-line" ></td>
								<td width="20%"><div id="hygieneScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow13" class="break">
								<td width="25%">Turning in bed and adjusting bed clothes</div></td>
								<td colSpan="2" width="35%"><div id="bedClothes" style="white-space: pre-line" ></td>
								<td width="20%"><div id="bedClothesScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow14" class="break">
								<td width="25%">Falling</div></td>
								<td colSpan="2" width="35%"><div id="falling" style="white-space: pre-line" ></td>
								<td width="20%"><div id="fallingScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow15" class="break">
								<td width="25%">Freezing when walking</div></td>
								<td colSpan="2" width="35%"><div id="freezing" style="white-space: pre-line" ></td>
								<td width="20%"><div id="freezingScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow16" class="break">
								<td width="25%">Walking</div></td>
								<td colSpan="2" width="35%"><div id="walking" style="white-space: pre-line" ></td>
								<td width="20%"><div id="walkingScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow17" class="break">
								<td width="25%">Tremor (Symptomatic complaint of tremor in any part of body.)</div></td>
								<td colSpan="2" width="35%"><div id="tremor" style="white-space: pre-line" ></td>
								<td width="20%"><div id="tremorScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow18" class="break">
								<td width="25%">Sensory complaints related to parkinsonism</div></td>
								<td colSpan="2" width="35%"><div id="parkinsonism" style="white-space: pre-line" ></td>
								<td width="20%"><div id="parkinsonismScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow19" class="break">
								<td></td>
								<td></td><td align="right"><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="updrsDailylivingTotal" style="white-space: pre-line" ></div></td>
							</tr>
							<!--updrs 3rd part-->
							<tr style="display:none" id="updrsRow53" class="break">
								<td colspan="2" width="34%"><h4>3.Motor Examination</h4></td>
								<td></td><td></td>
							</tr>
							<tr style="display:none" id="updrsRow20" class="break">
								<td width="25%">Speech</div></td>
								<td colspan="2" width="35%"><div id="motorSpeech" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorSpeechScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow21" class="break">
								<td width="25%">Facial Expression</div></td>
								<td colspan="2" width="35%"><div id="motorExpression" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorExpressionScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow22" class="break">
								<td width="25%">Tremor at rest</div></td>
								<td colspan="2" width="35%"><div id="motorTremor" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorTremorScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow23" class="break">
								<td width="25%">Action or Postural Tremor of hands</div></td>
								<td colspan="2" width="35%"><div id="motorHands" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorHandsScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow24" class="break">
								<td width="25%">Rigidity</div></td>
								<td colspan="2" width="35%"><div id="motorRigidity" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorRigidityScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow25" class="break">
								<td width="25%">Finger Taps</div></td>
								<td colspan="2" width="35%"><div id="motorFinger" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorFingerScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow26" class="break">
								<td width="25%">Hand Movements</div></td>
								<td colspan="2" width="35%"><div id="motorMovements" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorMovementsScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow27" class="break">
								<td width="25%">Rapid Alternating Movements of Hands</div></td>
								<td colspan="2" width="35%"><div id="motorRapid" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorRapidScore" style="white-space: pre-line" ></div></td>
							</tr>
								<tr style="display:none" id="updrsRow28" class="break">
								<td width="25%">Leg Agility</div></td>
								<td colspan="2" width="35%"><div id="motorLeg" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorLegScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow29" class="break">
								<td width="25%">Arising from Chair</div></td>
								<td colspan="2" width="35%"><div id="motorChair" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorChairScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow30" class="break">
								<td width="25%">Posture</div></td>
								<td colspan="2" width="35%"><div id="motorPosture" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorPostureScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow31" class="break">
								<td width="25%">Gait</div></td>
								<td colspan="2" width="35%"><div id="motorGait" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorGaitScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow32" class="break">
								<td width="25%">Postural Stability</div></td>
								<td colspan="2" width="35%"><div id="motorStability" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorStabilityScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow33" class="break">
								<td width="25%">Body Bradykinesia and Hypokinesia</div></td>
								<td colspan="2" width="35%"><div id="motorHypokinesia" style="white-space: pre-line" ></td>
								<td width="20%"><div id="motorHypokinesiaScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow34" class="break">
								<td></td>
								<td></td><td align="right"><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="updrsMotorexamTotal" style="white-space: pre-line" ></div></td>
							</tr>
							<!--updrs 4th part-->
							<tr style="display:none" id="updrsRow54" class="break">
								<td colspan="2" width="34%"><h4>4.Complications of Therapy-Dyskinesias</h4></td>
								<td></td><td></td>
							</tr>
							<tr style="display:none" id="updrsRow35" class="break">
								<td  width="25%">Duration: What proportion of the waking day are dyskinesias present?</div></td>
								<td  colspan="2" width="35%"><div id="dyskinesiasDuration" style="white-space: pre-line" ></td>
								<td width="20%"><div id="dyskinesiasDurationScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow36" class="break">
								<td width="25%">Disability: How disabling are the dyskinesias?</div></td>
								<td colspan="2" width="35%"><div id="dyskinesiasDisability" style="white-space: pre-line" ></td>
								<td width="20%"><div id="dyskinesiasDisabilityScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow37" class="break">
								<td width="25%">Painful Dyskinesias: How painful are the dyskinesias?</div></td>
								<td colspan="2"width="35%" align="left"><div id="dyskinesiasPainful" style="white-space: pre-line" ></td>
								<td width="20%"><div id="dyskinesiasPainfulScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow38" class="break">
								<td width="25%">Presence of Early Morning Dystonia(Historical information.)</div></td>
								<td colspan="2" width="35%"><div id="dyskinesiasDystonia" style="white-space: pre-line" ></td>
								<td width="20%"><div id="dyskinesiasDystoniaScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow39" class="break">
								<td></td>
								<td></td><td align="right"><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="updrsDyskinesiasTotal" style="white-space: pre-line" ></div></td>
							</tr>
							<!--updrs 5th part-->
							<tr style="display:none" id="updrsRow55" class="break">
								<td colspan="2" width="34%"><h4>5.Complications of Therapy-Clinical Fluctuations</h4></td>
								<td></td><td></td>
							</tr>
							<tr style="display:none" id="updrsRow40" class="break">
								<td width="25%">Are "off" periods predictable as to timing after a dose of medications?</div></td>
								<td colspan="2" width="35%"><div id="periodsPredictable" style="white-space: pre-line" ></td>
								<td width="20%"><div id="periodsPredictableScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow41" class="break">
								<td width="25%">Are "off" periods unpredictable as to timing after a dose of medications?</div></td>
								<td colspan="2" width="35%"><div id="periodsUnpredictable" style="white-space: pre-line" ></td>
								<td width="20%"><div id="periodsUnpredictableScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow42" class="break">
								<td width="25%">Do "off" periods come on suddenly, within a few seconds?</div></td>
								<td colspan="2" width="35%"><div id="periodsComeonSudden" style="white-space: pre-line" ></td>
								<td width="20%"><div id="periodsComeonSuddenScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow43" class="break">
								<td width="25%">What proportion of the waking day is the patient "off" on average?</div></td>
								<td colspan="2" width="35%"><div id="patientWalking" style="white-space: pre-line" ></td>
								<td width="20%"><div id="patientWalkingScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow44" class="break">
								<td></td>
								<td></td><td align="right"><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="updrsClinicalTotal" style="white-space: pre-line" ></div></td>
							</tr>
							<!-- 6th part-->
							<tr style="display:none" id="updrsRow56" class="break">
								<td colspan="2" width="34%"><h4>6.Complications of Therapy-Other Complications</h4></td>
								<td></td><td></td>
							</tr>
							<tr style="display:none" id="updrsRow45" class="break">
								<td width="25%">Does the patient have anorexia, nausea, or vomiting?</div></td>
								<td colspan="2" width="35%"><div id="anorexia" style="white-space: pre-line" ></td>
								<td width="20%"><div id="anorexiaScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow46" class="break">
								<td width="25%">Any sleep disturbances, such as insomnia or hypersomnolence?</div></td>
								<td colspan="2" width="35%"><div id="insomnia" style="white-space: pre-line" ></td>
								<td width="20%"><div id="insomniaScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow47" class="break">
								<td width="25%">Does the patient have symptomatic orthostasis?</div></td>
								<td colspan="2" width="35%"><div id="orthostasis" style="white-space: pre-line" ></td>
								<td width="20%"><div id="orthostasisScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow48" class="break">
								<td></td>
								<td></td><td align="right"><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="updrsOtherclinicalTotal" style="white-space: pre-line" ></div></td>
							</tr>
							<!-- 7th part-->
							<tr style="display:none" id="updrsRow49" class="break">
								<td width="25%"><h4>7. Modified Hoehn And Yahr Staging</h4></td>
								<td colspan="2" width="35%"><div id="hoehnAndYahrstaging" style="white-space: pre-line" ></td>
								<td width="20%"><div id="hoehnAndYahrstagingScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="updrsRow50" class="break">
								<td></td>
								<td></td><td align="right"><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="updrsHoehnandyahrTotal" style="white-space: pre-line" ></div></td>
							</tr>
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
				//document.getElementById('episodeType').value = window.opener.document.getElementById('epdType').value;
				var episodeType	=	window.opener.document.getElementById('epdType').value;
			
				if(episodeType=='opd' || episodeType=='hlck' || episodeType=='proc' || episodeType=='tc' ){
					document.getElementById('admsnDateTilte').innerHTML =	'Date Of Visit';
					document.getElementById('dischargeDateTilte').style.display = 'none';
					document.getElementById('dischargeDateColaon').style.display = 'none';
					document.getElementById('admissionDate').innerHTML = window.opener.document.getElementById('admsnDate').innerHTML;
					document.getElementById('discDate').innerHTML = window.opener.document.getElementById('dischargeDate').innerHTML;
				}else{
					document.getElementById('admsnDateTilte').innerHTML =	'Admission Date';
					document.getElementById('admissionDate').innerHTML = window.opener.document.getElementById('admsnDate').innerHTML;
					document.getElementById('discDate').innerHTML = window.opener.document.getElementById('dischargeDate').innerHTML;
				}
				
				if(window.opener.document.getElementById('rankinScaleCheck').checked){
					document.getElementById('rankinScaleRow').style.display = 'table-row';
					if(window.opener.document.getElementById('rankinScaleDrop')!=null && window.opener.document.getElementById('rankinScaleDrop').value!=""){
						document.getElementById('rankinScaleRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("rankinScaleDrop");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('rankinScale').innerHTML = selectedText;
						document.getElementById('rankinScaleScore').innerHTML = window.opener.document.getElementById('rankinScaleDrop').value;
					}
					if(window.opener.document.getElementById('rankinTotal')!=null && window.opener.document.getElementById('rankinTotal').value>=0){
						
						document.getElementById('rankinScaleTotal').innerHTML = window.opener.document.getElementById('rankinTotal').value;
					}
				}
				if(window.opener.document.getElementById('barthelIndexCheck').checked){
					document.getElementById('barthelIndexRow').style.display = 'table-row';
					if(window.opener.document.getElementById('feeding')!=null && window.opener.document.getElementById('feeding').value!=""){
						document.getElementById('barthelIndexRow11').style.display = 'table-row';
						document.getElementById('barthelIndexRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("feeding");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('feeding').innerHTML = selectedText;
						document.getElementById('feedingScore').innerHTML = window.opener.document.getElementById('feeding').value;
					}
					if(window.opener.document.getElementById('bathing')!=null && window.opener.document.getElementById('bathing').value!=""){
						document.getElementById('barthelIndexRow11').style.display = 'table-row';
						document.getElementById('barthelIndexRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("bathing");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('bathing').innerHTML = selectedText;
						document.getElementById('bathingScore').innerHTML = window.opener.document.getElementById('bathing').value;
					}
					if(window.opener.document.getElementById('grooming')!=null && window.opener.document.getElementById('grooming').value!=""){
						document.getElementById('barthelIndexRow11').style.display = 'table-row';
						document.getElementById('barthelIndexRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("grooming");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('grooming').innerHTML = selectedText;
						document.getElementById('groomingScore').innerHTML = window.opener.document.getElementById('grooming').value;
					}
					if(window.opener.document.getElementById('dressing')!=null && window.opener.document.getElementById('dressing').value!=""){
						document.getElementById('barthelIndexRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("dressing");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('dressing').innerHTML = selectedText;
						document.getElementById('dressingScore').innerHTML = window.opener.document.getElementById('dressing').value;
					}
					if(window.opener.document.getElementById('bowels')!=null && window.opener.document.getElementById('bowels').value!=""){
						document.getElementById('barthelIndexRow11').style.display = 'table-row';
						document.getElementById('barthelIndexRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("bowels");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('bowels').innerHTML = selectedText;
						document.getElementById('bowelsScore').innerHTML = window.opener.document.getElementById('bowels').value;
					}
					if(window.opener.document.getElementById('bladder')!=null && window.opener.document.getElementById('bladder').value!=""){
						document.getElementById('barthelIndexRow11').style.display = 'table-row';
						document.getElementById('barthelIndexRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("bladder");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('bladder').innerHTML = selectedText;
						document.getElementById('bladderScore').innerHTML = window.opener.document.getElementById('bladder').value;
					}
					if(window.opener.document.getElementById('toiletUse')!=null && window.opener.document.getElementById('toiletUse').value!=""){
						document.getElementById('barthelIndexRow11').style.display = 'table-row';
						document.getElementById('barthelIndexRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("toiletUse");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('toiletUse').innerHTML = selectedText;
						document.getElementById('toiletUseScore').innerHTML = window.opener.document.getElementById('toiletUse').value;
					}
					if(window.opener.document.getElementById('transfers')!=null && window.opener.document.getElementById('transfers').value!=""){
						document.getElementById('barthelIndexRow11').style.display = 'table-row';
						document.getElementById('barthelIndexRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("transfers");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('transfers').innerHTML = selectedText;
						document.getElementById('transfersScore').innerHTML = window.opener.document.getElementById('transfers').value;
					}
					if(window.opener.document.getElementById('mobility')!=null && window.opener.document.getElementById('mobility').value!=""){
						document.getElementById('barthelIndexRow11').style.display = 'table-row';
						document.getElementById('barthelIndexRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("mobility");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('mobility').innerHTML = selectedText;
						document.getElementById('mobilityScore').innerHTML = window.opener.document.getElementById('mobility').value;
					}
					if(window.opener.document.getElementById('stairs')!=null && window.opener.document.getElementById('stairs').value!=""){
						document.getElementById('barthelIndexRow11').style.display = 'table-row';
						document.getElementById('barthelIndexRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("stairs");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('stairs').innerHTML = selectedText;
						document.getElementById('stairsScore').innerHTML = window.opener.document.getElementById('stairs').value;
					}
					if(window.opener.document.getElementById('barthelIndexTotal')!=null && window.opener.document.getElementById('barthelIndexTotal').value>=0){
						
						document.getElementById('barthelIndexTotal').innerHTML = window.opener.document.getElementById('barthelIndexTotal').value;
					}
				}
				//3rd one
				if(window.opener.document.getElementById('nihStrokeCheck').checked){
					document.getElementById('nihStrokeRow').style.display = 'table-row';
					if(window.opener.document.getElementById('consciousness')!=null && window.opener.document.getElementById('consciousness').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("consciousness");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('consciousness').innerHTML = selectedText;
						document.getElementById('consciousnessScore').innerHTML = window.opener.document.getElementById('consciousness').value;
					}
					if(window.opener.document.getElementById('patientAge')!=null && window.opener.document.getElementById('patientAge').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("patientAge");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('patientAge').innerHTML = selectedText;
						document.getElementById('patientAgeScore').innerHTML = window.opener.document.getElementById('patientAge').value;
					}
					if(window.opener.document.getElementById('patientEyes')!=null && window.opener.document.getElementById('patientEyes').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("patientEyes");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('patientEyes').innerHTML = selectedText;
						document.getElementById('patientEyesScore').innerHTML = window.opener.document.getElementById('patientEyes').value;
					}
					if(window.opener.document.getElementById('gaze')!=null && window.opener.document.getElementById('gaze').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("gaze");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('gaze').innerHTML = selectedText;
						document.getElementById('gazeScore').innerHTML = window.opener.document.getElementById('gaze').value;
					}
					if(window.opener.document.getElementById('visualField')!=null && window.opener.document.getElementById('visualField').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("visualField");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('visualField').innerHTML = selectedText;
						document.getElementById('visualFieldScore').innerHTML = window.opener.document.getElementById('visualField').value;
					}
					if(window.opener.document.getElementById('facialParesis')!=null && window.opener.document.getElementById('facialParesis').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("facialParesis");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('facialParesis').innerHTML = selectedText;
						document.getElementById('facialParesisScore').innerHTML = window.opener.document.getElementById('facialParesis').value;
					}
					if(window.opener.document.getElementById('rightArm')!=null && window.opener.document.getElementById('rightArm').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("rightArm");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('rightArm').innerHTML = selectedText;
						document.getElementById('rightArmScore').innerHTML = window.opener.document.getElementById('rightArm').value;
					}
					if(window.opener.document.getElementById('lefttArm')!=null && window.opener.document.getElementById('lefttArm').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("lefttArm");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('lefttArm').innerHTML = selectedText;
						document.getElementById('lefttArmScore').innerHTML = window.opener.document.getElementById('lefttArm').value;
					}
					if(window.opener.document.getElementById('rightLeg')!=null && window.opener.document.getElementById('rightLeg').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("rightLeg");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('rightLeg').innerHTML = selectedText;
						document.getElementById('rightLegScore').innerHTML = window.opener.document.getElementById('rightLeg').value;
					}
					if(window.opener.document.getElementById('leftLeg')!=null && window.opener.document.getElementById('leftLeg').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("leftLeg");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('leftLeg').innerHTML = selectedText;
						document.getElementById('leftLegScore').innerHTML = window.opener.document.getElementById('leftLeg').value;
					}
					if(window.opener.document.getElementById('limbAtaxia')!=null && window.opener.document.getElementById('limbAtaxia').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow11').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("limbAtaxia");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('limbAtaxia').innerHTML = selectedText;
						document.getElementById('limbAtaxiaScore').innerHTML = window.opener.document.getElementById('limbAtaxia').value;
					}
					if(window.opener.document.getElementById('pinprick')!=null && window.opener.document.getElementById('pinprick').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow12').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("pinprick");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('pinprick').innerHTML = selectedText;
						document.getElementById('pinprickScore').innerHTML = window.opener.document.getElementById('pinprick').value;
					}
					if(window.opener.document.getElementById('language')!=null && window.opener.document.getElementById('language').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow13').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("language");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('language').innerHTML = selectedText;
						document.getElementById('languageScore').innerHTML = window.opener.document.getElementById('language').value;
					}
					if(window.opener.document.getElementById('dysarthria')!=null && window.opener.document.getElementById('dysarthria').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow14').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("dysarthria");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('dysarthria').innerHTML = selectedText;
						document.getElementById('dysarthriaScore').innerHTML = window.opener.document.getElementById('dysarthria').value;
					}
					if(window.opener.document.getElementById('inattention')!=null && window.opener.document.getElementById('inattention').value!=""){
						document.getElementById('nihStrokeRow16').style.display = 'table-row';
						document.getElementById('nihStrokeRow15').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("inattention");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('inattention').innerHTML = selectedText;
						document.getElementById('inattentionScore').innerHTML = window.opener.document.getElementById('inattention').value;
					}
					if(window.opener.document.getElementById('nihStrokeScaleTotal')!=null && window.opener.document.getElementById('nihStrokeScaleTotal').value>=0){
						
						document.getElementById('nihStrokeScaleTotal').innerHTML = window.opener.document.getElementById('nihStrokeScaleTotal').value;
					}
				}
				//4th one
				if(window.opener.document.getElementById('brackmannCheck').checked){
					document.getElementById('brackmannRow').style.display = 'table-row';
					if(window.opener.document.getElementById('gradeOneCheck').checked){
						document.getElementById('brackmannRow1').style.display = 'table-row';
						document.getElementById('gradeOne').innerHTML = window.opener.document.getElementById('gradeOne').value;
					}
					if(window.opener.document.getElementById('gradeTwoCheck').checked){
						document.getElementById('brackmannRow2').style.display = 'table-row';					
						document.getElementById('gradeTwo').innerHTML = window.opener.document.getElementById('gradeTwo').value;
					}
					if(window.opener.document.getElementById('gradeThreeCheck').checked){
						document.getElementById('brackmannRow3').style.display = 'table-row';
						document.getElementById('gradeThree').innerHTML = window.opener.document.getElementById('gradeThree').value;
					}
					if(window.opener.document.getElementById('gradeFourCheck').checked){
						document.getElementById('brackmannRow4').style.display = 'table-row';
						document.getElementById('gradeFour').innerHTML = window.opener.document.getElementById('gradeFour').value;
					}
					if(window.opener.document.getElementById('gradeFiveCheck').checked){
						document.getElementById('brackmannRow5').style.display = 'table-row';
						document.getElementById('gradeFive').innerHTML = window.opener.document.getElementById('gradeFive').value;
					}
					if(window.opener.document.getElementById('gradeSixCheck').checked){
						document.getElementById('brackmannRow6').style.display = 'table-row';
						document.getElementById('gradeSix').innerHTML = window.opener.document.getElementById('gradeSix').value;
					}
				}
				//5th one
				if(window.opener.document.getElementById('saraGaitCheck').checked){
					document.getElementById('saraRow').style.display = 'table-row';
					if(window.opener.document.getElementById('saraGait')!=null && window.opener.document.getElementById('saraGait').value!=""){
						document.getElementById('saraRow9').style.display = 'table-row';
						document.getElementById('saraRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("saraGait");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('saraGait').innerHTML = selectedText;
						document.getElementById('saraGaitScore').innerHTML = window.opener.document.getElementById('saraGait').value;
					}
					if(window.opener.document.getElementById('saraStance')!=null && window.opener.document.getElementById('saraStance').value!=""){
						document.getElementById('saraRow9').style.display = 'table-row';
						document.getElementById('saraRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("saraStance");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('saraStance').innerHTML = selectedText;
						document.getElementById('saraStanceScore').innerHTML = window.opener.document.getElementById('saraStance').value;
					}
					if(window.opener.document.getElementById('saraSitting')!=null && window.opener.document.getElementById('saraSitting').value!=""){
						document.getElementById('saraRow9').style.display = 'table-row';
						document.getElementById('saraRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("saraSitting");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('saraSitting').innerHTML = selectedText;
						document.getElementById('saraSittingScore').innerHTML = window.opener.document.getElementById('saraSitting').value;
					}
					if(window.opener.document.getElementById('saraSpeechDisturbance')!=null && window.opener.document.getElementById('saraSpeechDisturbance').value!=""){
						document.getElementById('saraRow9').style.display = 'table-row';
						document.getElementById('saraRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("saraSpeechDisturbance");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('saraSpeechDisturbance').innerHTML = selectedText;
						document.getElementById('saraSpeechDisturbanceScore').innerHTML = window.opener.document.getElementById('saraSpeechDisturbance').value;
					}
					if(window.opener.document.getElementById('saraFingerChase')!=null && window.opener.document.getElementById('saraFingerChase').value!=""){
						document.getElementById('saraRow9').style.display = 'table-row';
						document.getElementById('saraRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("saraFingerChase");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('saraFingerChase').innerHTML = selectedText;
						document.getElementById('saraFingerChaseScore').innerHTML = window.opener.document.getElementById('saraFingerChase').value;
					}
					if(window.opener.document.getElementById('saraNoseFinger')!=null && window.opener.document.getElementById('saraNoseFinger').value!=""){
						document.getElementById('saraRow9').style.display = 'table-row';
						document.getElementById('saraRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("saraNoseFinger");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('saraNoseFinger').innerHTML = selectedText;
						document.getElementById('saraNoseFingerScore').innerHTML = window.opener.document.getElementById('saraNoseFinger').value;
					}
					if(window.opener.document.getElementById('saraHandMovements')!=null && window.opener.document.getElementById('saraHandMovements').value!=""){
						document.getElementById('saraRow9').style.display = 'table-row';
						document.getElementById('saraRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("saraHandMovements");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('saraHandMovements').innerHTML = selectedText;
						document.getElementById('saraHandMovementsScore').innerHTML = window.opener.document.getElementById('saraHandMovements').value;
					}
					if(window.opener.document.getElementById('saraHeelShin')!=null && window.opener.document.getElementById('saraHeelShin').value!=""){
						document.getElementById('saraRow9').style.display = 'table-row';
						document.getElementById('saraRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("saraHeelShin");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('saraHeelShin').innerHTML = selectedText;
						document.getElementById('saraHeelShinScore').innerHTML = window.opener.document.getElementById('saraHeelShin').value;
					}
					if(window.opener.document.getElementById('nihStrokeScaleTotal')!=null && window.opener.document.getElementById('nihStrokeScaleTotal').value>=0){
						document.getElementById('saraGainTotal').innerHTML = window.opener.document.getElementById('saraGainTotal').value;
					}
				}
				//6th one
				if(window.opener.document.getElementById('updrsMoodCheck').checked){
					document.getElementById('updrsRow').style.display = 'table-row';
					if(window.opener.document.getElementById('impairment')!=null && window.opener.document.getElementById('impairment').value!=""){
						document.getElementById('updrsRow5').style.display = 'table-row';
						document.getElementById('updrsRow1').style.display = 'table-row';
						document.getElementById('updrsRow51').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("impairment");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('impairment').innerHTML = selectedText;
						document.getElementById('impairmentScore').innerHTML = window.opener.document.getElementById('impairment').value;
					}
					if(window.opener.document.getElementById('disorder')!=null && window.opener.document.getElementById('disorder').value!=""){
						document.getElementById('updrsRow5').style.display = 'table-row';
						document.getElementById('updrsRow2').style.display = 'table-row';
						document.getElementById('updrsRow51').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("disorder");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('disorder').innerHTML = selectedText;
						document.getElementById('disorderScore').innerHTML = window.opener.document.getElementById('disorder').value;
					}
					if(window.opener.document.getElementById('depression')!=null && window.opener.document.getElementById('depression').value!=""){
						document.getElementById('updrsRow5').style.display = 'table-row';
						document.getElementById('updrsRow3').style.display = 'table-row';
						document.getElementById('updrsRow51').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("depression");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('depression').innerHTML = selectedText;
						document.getElementById('depressionScore').innerHTML = window.opener.document.getElementById('depression').value;
					}
					if(window.opener.document.getElementById('motivation')!=null && window.opener.document.getElementById('motivation').value!=""){
						document.getElementById('updrsRow5').style.display = 'table-row';
						document.getElementById('updrsRow4').style.display = 'table-row';
						document.getElementById('updrsRow51').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motivation");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motivation').innerHTML = selectedText;
						document.getElementById('motivationScore').innerHTML = window.opener.document.getElementById('motivation').value;
					}
					if(window.opener.document.getElementById('updrsMoodTotal')!=null && window.opener.document.getElementById('updrsMoodTotal').value>=0){
						document.getElementById('updrsMoodTotal').innerHTML = window.opener.document.getElementById('updrsMoodTotal').value;
					}
					//2nd part
					if(window.opener.document.getElementById('speech')!=null && window.opener.document.getElementById('speech').value!=""){
						document.getElementById('updrsRow19').style.display = 'table-row';
						document.getElementById('updrsRow6').style.display = 'table-row';
						document.getElementById('updrsRow52').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("speech");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('speech').innerHTML = selectedText;
						document.getElementById('speechScore').innerHTML = window.opener.document.getElementById('speech').value;
					}
					if(window.opener.document.getElementById('salivation')!=null && window.opener.document.getElementById('salivation').value!=""){
						document.getElementById('updrsRow19').style.display = 'table-row';
						document.getElementById('updrsRow7').style.display = 'table-row';
						document.getElementById('updrsRow52').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("salivation");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('salivation').innerHTML = selectedText;
						document.getElementById('salivationScore').innerHTML = window.opener.document.getElementById('salivation').value;
					}
					if(window.opener.document.getElementById('swallowing')!=null && window.opener.document.getElementById('swallowing').value!=""){
						document.getElementById('updrsRow19').style.display = 'table-row';
						document.getElementById('updrsRow8').style.display = 'table-row';
						document.getElementById('updrsRow52').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("swallowing");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('swallowing').innerHTML = selectedText;
						document.getElementById('swallowingScore').innerHTML = window.opener.document.getElementById('swallowing').value;
					}
					if(window.opener.document.getElementById('handwriting')!=null && window.opener.document.getElementById('handwriting').value!=""){
						document.getElementById('updrsRow19').style.display = 'table-row';
						document.getElementById('updrsRow9').style.display = 'table-row';
						document.getElementById('updrsRow52').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("handwriting");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('handwriting').innerHTML = selectedText;
						document.getElementById('handwritingScore').innerHTML = window.opener.document.getElementById('handwriting').value;
					}
					if(window.opener.document.getElementById('utensils')!=null && window.opener.document.getElementById('utensils').value!=""){
						document.getElementById('updrsRow19').style.display = 'table-row';
						document.getElementById('updrsRow10').style.display = 'table-row';
						document.getElementById('updrsRow52').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("utensils");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('utensils').innerHTML = selectedText;
						document.getElementById('utensilsScore').innerHTML = window.opener.document.getElementById('utensils').value;
					}
					if(window.opener.document.getElementById('updrsDressing')!=null && window.opener.document.getElementById('updrsDressing').value!=""){
						document.getElementById('updrsRow19').style.display = 'table-row';
						document.getElementById('updrsRow11').style.display = 'table-row';
						document.getElementById('updrsRow52').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("updrsDressing");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('updrsDressing').innerHTML = selectedText;
						document.getElementById('updrsDressingScore').innerHTML = window.opener.document.getElementById('updrsDressing').value;
					}
					if(window.opener.document.getElementById('hygiene')!=null && window.opener.document.getElementById('hygiene').value!=""){
						document.getElementById('updrsRow19').style.display = 'table-row';
						document.getElementById('updrsRow12').style.display = 'table-row';
						document.getElementById('updrsRow52').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("hygiene");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('hygiene').innerHTML = selectedText;
						document.getElementById('hygieneScore').innerHTML = window.opener.document.getElementById('hygiene').value;
					}
					if(window.opener.document.getElementById('bedClothes')!=null && window.opener.document.getElementById('bedClothes').value!=""){
						document.getElementById('updrsRow19').style.display = 'table-row';
						document.getElementById('updrsRow13').style.display = 'table-row';
						document.getElementById('updrsRow52').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("bedClothes");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('bedClothes').innerHTML = selectedText;
						document.getElementById('bedClothesScore').innerHTML = window.opener.document.getElementById('bedClothes').value;
					}
					if(window.opener.document.getElementById('falling')!=null && window.opener.document.getElementById('falling').value!=""){
						document.getElementById('updrsRow19').style.display = 'table-row';
						document.getElementById('updrsRow14').style.display = 'table-row';
						document.getElementById('updrsRow52').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("falling");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('falling').innerHTML = selectedText;
						document.getElementById('fallingScore').innerHTML = window.opener.document.getElementById('falling').value;
					}
					if(window.opener.document.getElementById('freezing')!=null && window.opener.document.getElementById('freezing').value!=""){
						document.getElementById('updrsRow19').style.display = 'table-row';
						document.getElementById('updrsRow15').style.display = 'table-row';
						document.getElementById('updrsRow52').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("freezing");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('freezing').innerHTML = selectedText;
						document.getElementById('freezingScore').innerHTML = window.opener.document.getElementById('freezing').value;
					}
					if(window.opener.document.getElementById('walking')!=null && window.opener.document.getElementById('walking').value!=""){
						document.getElementById('updrsRow19').style.display = 'table-row';
						document.getElementById('updrsRow16').style.display = 'table-row';
						document.getElementById('updrsRow52').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("walking");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('walking').innerHTML = selectedText;
						document.getElementById('walkingScore').innerHTML = window.opener.document.getElementById('walking').value;
					}
					if(window.opener.document.getElementById('tremor')!=null && window.opener.document.getElementById('tremor').value!=""){
						document.getElementById('updrsRow19').style.display = 'table-row';
						document.getElementById('updrsRow17').style.display = 'table-row';
						document.getElementById('updrsRow52').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("tremor");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('tremor').innerHTML = selectedText;
						document.getElementById('tremorScore').innerHTML = window.opener.document.getElementById('tremor').value;
					}
					if(window.opener.document.getElementById('parkinsonism')!=null && window.opener.document.getElementById('parkinsonism').value!=""){
						document.getElementById('updrsRow19').style.display = 'table-row';
						document.getElementById('updrsRow18').style.display = 'table-row';
						document.getElementById('updrsRow52').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("parkinsonism");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('parkinsonism').innerHTML = selectedText;
						document.getElementById('parkinsonismScore').innerHTML = window.opener.document.getElementById('parkinsonism').value;
					}
					if(window.opener.document.getElementById('updrsDailylivingTotal')!=null && window.opener.document.getElementById('updrsDailylivingTotal').value>=0){
						
						document.getElementById('updrsDailylivingTotal').innerHTML = window.opener.document.getElementById('updrsDailylivingTotal').value;
					}
					//3rd part
					if(window.opener.document.getElementById('motorSpeech')!=null && window.opener.document.getElementById('motorSpeech').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow20').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorSpeech");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorSpeech').innerHTML = selectedText;
						document.getElementById('motorSpeechScore').innerHTML = window.opener.document.getElementById('motorSpeech').value;
					}
					if(window.opener.document.getElementById('motorExpression')!=null && window.opener.document.getElementById('motorExpression').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow21').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorExpression");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorExpression').innerHTML = selectedText;
						document.getElementById('motorExpressionScore').innerHTML = window.opener.document.getElementById('motorExpression').value;
					}
					if(window.opener.document.getElementById('motorTremor')!=null && window.opener.document.getElementById('motorTremor').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow22').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorTremor");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorTremor').innerHTML = selectedText;
						document.getElementById('motorTremorScore').innerHTML = window.opener.document.getElementById('motorTremor').value;
					}
					if(window.opener.document.getElementById('motorHands')!=null && window.opener.document.getElementById('motorHands').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow23').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorHands");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorHands').innerHTML = selectedText;
						document.getElementById('motorHandsScore').innerHTML = window.opener.document.getElementById('motorHands').value;
					}
					if(window.opener.document.getElementById('motorRigidity')!=null && window.opener.document.getElementById('motorRigidity').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow24').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorRigidity");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorRigidity').innerHTML = selectedText;
						document.getElementById('motorRigidityScore').innerHTML = window.opener.document.getElementById('motorRigidity').value;
					}
					if(window.opener.document.getElementById('motorFinger')!=null && window.opener.document.getElementById('motorFinger').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow25').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorFinger");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorFinger').innerHTML = selectedText;
						document.getElementById('motorFingerScore').innerHTML = window.opener.document.getElementById('motorFinger').value;
					}
					if(window.opener.document.getElementById('motorMovements')!=null && window.opener.document.getElementById('motorMovements').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow26').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorMovements");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorMovements').innerHTML = selectedText;
						document.getElementById('motorMovementsScore').innerHTML = window.opener.document.getElementById('motorMovements').value;
					}
					if(window.opener.document.getElementById('motorRapid')!=null && window.opener.document.getElementById('motorRapid').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow27').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorRapid");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorRapid').innerHTML = selectedText;
						document.getElementById('motorRapidScore').innerHTML = window.opener.document.getElementById('motorRapid').value;
					}
					if(window.opener.document.getElementById('motorLeg')!=null && window.opener.document.getElementById('motorLeg').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow28').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorLeg");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorLeg').innerHTML = selectedText;
						document.getElementById('motorLegScore').innerHTML = window.opener.document.getElementById('motorLeg').value;
					}
					if(window.opener.document.getElementById('motorChair')!=null && window.opener.document.getElementById('motorChair').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow29').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorChair");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorChair').innerHTML = selectedText;
						document.getElementById('motorChairScore').innerHTML = window.opener.document.getElementById('motorChair').value;
					}
					if(window.opener.document.getElementById('motorPosture')!=null && window.opener.document.getElementById('motorPosture').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow30').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorPosture");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorPosture').innerHTML = selectedText;
						document.getElementById('motorPostureScore').innerHTML = window.opener.document.getElementById('motorPosture').value;
					}
					if(window.opener.document.getElementById('motorGait')!=null && window.opener.document.getElementById('motorGait').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow31').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorGait");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorGait').innerHTML = selectedText;
						document.getElementById('motorGaitScore').innerHTML = window.opener.document.getElementById('motorGait').value;
					}
					if(window.opener.document.getElementById('motorStability')!=null && window.opener.document.getElementById('motorStability').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow32').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorStability");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorStability').innerHTML = selectedText;
						document.getElementById('motorStabilityScore').innerHTML = window.opener.document.getElementById('motorStability').value;
					}
					if(window.opener.document.getElementById('motorHypokinesia')!=null && window.opener.document.getElementById('motorHypokinesia').value!=""){
						document.getElementById('updrsRow34').style.display = 'table-row';
						document.getElementById('updrsRow33').style.display = 'table-row';
						document.getElementById('updrsRow53').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorHypokinesia");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('motorHypokinesia').innerHTML = selectedText;
						document.getElementById('motorHypokinesiaScore').innerHTML = window.opener.document.getElementById('motorHypokinesia').value;
					}
					if(window.opener.document.getElementById('updrsMotorexamTotal')!=null && window.opener.document.getElementById('updrsMotorexamTotal').value>=0){
						document.getElementById('updrsMotorexamTotal').innerHTML = window.opener.document.getElementById('updrsMotorexamTotal').value;
					}
					//4th part
					if(window.opener.document.getElementById('dyskinesiasDuration')!=null && window.opener.document.getElementById('dyskinesiasDuration').value!=""){
						document.getElementById('updrsRow39').style.display = 'table-row';
						document.getElementById('updrsRow35').style.display = 'table-row';
						document.getElementById('updrsRow54').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("dyskinesiasDuration");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('dyskinesiasDuration').innerHTML = selectedText;
						document.getElementById('dyskinesiasDurationScore').innerHTML = window.opener.document.getElementById('dyskinesiasDuration').value;
					}
					if(window.opener.document.getElementById('dyskinesiasDisability')!=null && window.opener.document.getElementById('dyskinesiasDisability').value!=""){
						document.getElementById('updrsRow39').style.display = 'table-row';
						document.getElementById('updrsRow36').style.display = 'table-row';
						document.getElementById('updrsRow54').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("dyskinesiasDisability");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('dyskinesiasDisability').innerHTML = selectedText;
						document.getElementById('dyskinesiasDisabilityScore').innerHTML = window.opener.document.getElementById('dyskinesiasDisability').value;
					}
					if(window.opener.document.getElementById('dyskinesiasPainful')!=null && window.opener.document.getElementById('dyskinesiasPainful').value!=""){
						document.getElementById('updrsRow39').style.display = 'table-row';
						document.getElementById('updrsRow37').style.display = 'table-row';
						document.getElementById('updrsRow54').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("dyskinesiasPainful");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('dyskinesiasPainful').innerHTML = selectedText;
						document.getElementById('dyskinesiasPainfulScore').innerHTML = window.opener.document.getElementById('dyskinesiasPainful').value;
					}
					if(window.opener.document.getElementById('dyskinesiasDystonia')!=null && window.opener.document.getElementById('dyskinesiasDystonia').value!=""){
						document.getElementById('updrsRow39').style.display = 'table-row';
						document.getElementById('updrsRow38').style.display = 'table-row';
						document.getElementById('updrsRow54').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("dyskinesiasDystonia");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('dyskinesiasDystonia').innerHTML = selectedText;
						document.getElementById('dyskinesiasDystoniaScore').innerHTML = window.opener.document.getElementById('dyskinesiasDystonia').value;
					}
					if(window.opener.document.getElementById('updrsDyskinesiasTotal')!=null && window.opener.document.getElementById('updrsDyskinesiasTotal').value>=0){
						document.getElementById('updrsDyskinesiasTotal').innerHTML = window.opener.document.getElementById('updrsDyskinesiasTotal').value;
					}
					//5th part
					if(window.opener.document.getElementById('periodsPredictable')!=null && window.opener.document.getElementById('periodsPredictable').value!=""){
						document.getElementById('updrsRow44').style.display = 'table-row';
						document.getElementById('updrsRow40').style.display = 'table-row';
						document.getElementById('updrsRow55').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("periodsPredictable");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('periodsPredictable').innerHTML = selectedText;
						document.getElementById('periodsPredictableScore').innerHTML = window.opener.document.getElementById('periodsPredictable').value;
					}
					if(window.opener.document.getElementById('periodsUnpredictable')!=null && window.opener.document.getElementById('periodsUnpredictable').value!=""){
						document.getElementById('updrsRow44').style.display = 'table-row';
						document.getElementById('updrsRow41').style.display = 'table-row';
						document.getElementById('updrsRow55').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("periodsUnpredictable");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('periodsUnpredictable').innerHTML = selectedText;
						document.getElementById('periodsUnpredictableScore').innerHTML = window.opener.document.getElementById('periodsUnpredictable').value;
					}
					if(window.opener.document.getElementById('periodsComeonSudden')!=null && window.opener.document.getElementById('periodsComeonSudden').value!=""){
						document.getElementById('updrsRow44').style.display = 'table-row';
						document.getElementById('updrsRow42').style.display = 'table-row';
						document.getElementById('updrsRow55').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("periodsComeonSudden");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('periodsComeonSudden').innerHTML = selectedText;
						document.getElementById('periodsComeonSuddenScore').innerHTML = window.opener.document.getElementById('periodsComeonSudden').value;
					}
					if(window.opener.document.getElementById('patientWalking')!=null && window.opener.document.getElementById('patientWalking').value!=""){
						document.getElementById('updrsRow44').style.display = 'table-row';
						document.getElementById('updrsRow43').style.display = 'table-row';
						document.getElementById('updrsRow55').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("patientWalking");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('patientWalking').innerHTML = selectedText;
						document.getElementById('patientWalkingScore').innerHTML = window.opener.document.getElementById('patientWalking').value;
					}
					if(window.opener.document.getElementById('updrsClinicalTotal')!=null && window.opener.document.getElementById('updrsDyskinesiasTotal').value>=0){
						document.getElementById('updrsClinicalTotal').innerHTML = window.opener.document.getElementById('updrsClinicalTotal').value;
					}
					//6th part
					if(window.opener.document.getElementById('anorexia')!=null && window.opener.document.getElementById('anorexia').value!=""){
						document.getElementById('updrsRow48').style.display = 'table-row';
						document.getElementById('updrsRow45').style.display = 'table-row';
						document.getElementById('updrsRow56').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("anorexia");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('anorexia').innerHTML = selectedText;
						document.getElementById('anorexiaScore').innerHTML = window.opener.document.getElementById('anorexia').value;
					}
					if(window.opener.document.getElementById('insomnia')!=null && window.opener.document.getElementById('insomnia').value!=""){
						document.getElementById('updrsRow48').style.display = 'table-row';
						document.getElementById('updrsRow46').style.display = 'table-row';
						document.getElementById('updrsRow56').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("insomnia");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('insomnia').innerHTML = selectedText;
						document.getElementById('insomniaScore').innerHTML = window.opener.document.getElementById('insomnia').value;
					}
					if(window.opener.document.getElementById('orthostasis')!=null && window.opener.document.getElementById('orthostasis').value!=""){
						document.getElementById('updrsRow48').style.display = 'table-row';
						document.getElementById('updrsRow47').style.display = 'table-row';
						document.getElementById('updrsRow56').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("orthostasis");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('orthostasis').innerHTML = selectedText;
						document.getElementById('orthostasisScore').innerHTML = window.opener.document.getElementById('orthostasis').value;
					}
					if(window.opener.document.getElementById('updrsOtherclinicalTotal')!=null && window.opener.document.getElementById('updrsOtherclinicalTotal').value>=0){
						document.getElementById('updrsOtherclinicalTotal').innerHTML = window.opener.document.getElementById('updrsOtherclinicalTotal').value;
					}
					//7th part
					if(window.opener.document.getElementById('hoehnAndYahrstaging')!=null && window.opener.document.getElementById('hoehnAndYahrstaging').value!=""){
						document.getElementById('updrsRow50').style.display = 'table-row';
						document.getElementById('updrsRow49').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("hoehnAndYahrstaging");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						document.getElementById('hoehnAndYahrstaging').innerHTML = selectedText;
						document.getElementById('hoehnAndYahrstagingScore').innerHTML = window.opener.document.getElementById('hoehnAndYahrstaging').value;
					}
					if(window.opener.document.getElementById('updrsHoehnandyahrTotal')!=null && window.opener.document.getElementById('updrsHoehnandyahrTotal').value>=0){
						document.getElementById('updrsHoehnandyahrTotal').innerHTML = window.opener.document.getElementById('updrsHoehnandyahrTotal').value;
					}
				}
				if(window.opener.document.getElementById('generatedBy')!=null && window.opener.document.getElementById('generatedBy').value!=""){
						document.getElementById('generatedBy').innerHTML = window.opener.document.getElementById('generatedBy').value;
				}
				if(window.opener.document.getElementById('generatedDate1')!=null && window.opener.document.getElementById('generatedDate1').value!=""){
						document.getElementById('generatedDate').innerHTML = window.opener.document.getElementById('generatedDate1').value;
				}
				window.print();
			}
		</script>
	</body>
</html> 