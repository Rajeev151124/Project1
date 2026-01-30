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
		margin: 20mm 10mm 25mm 10mm;  
		}
		tr.break td {
			padding-top: 10px;
			/*font-size: 13px !important;*/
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
            <div id="wrapper1; overflow:scroll;" >
				<form>
				<table style="border:0px solid #000;" width="100%">
						<thead  align="left" style="display: table-header-group">
						     <td width="100%"><div align="left">
						        <img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></div></td>
						    </tr>
							<tr>
								<th width="100%" colspan="3">
									<table style="border:2px solid #000; font-size:13px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
										<tr class="break">
											<td width="19%" ><b>Patient ID</b></td>
											<td width="4%" >:</td>
											<td><label id="patientId">-</label></td>
											
											<td width="23%" ><b>Patient Name</b></td>
											<td width="4%" >:</td>
											<td><label id="patientName">-</label></td>
										</tr>
										<tr class="break">	
											<td><b>Age/Gender</b></td>
											<td>:</td>
											<td><label id="age">-</label> / <label id="gender">-</label></td>
											
											<td><b>Encounter ID</b></td>
											<td>:</td>
											<td><label id="episodeId">-</label></td>
										</tr>
										<tr class="break">	
											<td><b>Speciality</b></td>
											<td>:</td>
											<td><label id="speciality"></b></label></td>
											<td><b>Attending Physician</b></td>
											<td>:</td>
											<td><label id="attndDoc"></label></td>
										</tr>
										<tr class="break">	
											<td><b>Admission Date</b></td>
											<td>:</td>
											<td><label id="admissionDate">-</label></td>
											<td><b>Discharge Date</b></td>
											<td>:</td>
											<td><label id="dischargeDate">-</label></td>
										</tr>
									</table>
								</th>
							</tr>
						</thead>
						<tbody>
							<tr>
								<td colSpan="3" width="100%">
									<table width="100%" id="commonTable" >
										<tr>
											<td colSpan="3" ><center><b><h3 id="nameOfPrint"></h3></b></center></td>
										</tr>
										<tr id="dateRow" style="display:none" class="break" >
											<td width="25%" valign="top" ><b>Date & Time</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"> <label id="dateP"></label> &nbsp; <label id="hhP">-</label>:<label id="mmP">-</label></td>
										</tr>
										<tr style="display:none" id="heartRateRow" class="break">
											<td width="25%" valign="top"><b>Heart Rate</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><label id="heartRateP" ></label> beats / Min</td>
										</tr>
										<tr style="display:none" id="temperatureRow" class="break">
											<td width="25%" valign="top"><b>Temperature</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td><label id="temperatureFP">-</label> Farenheit</td>
										</tr>
										<tr style="display:none" id="respirationRow" class="break">
											<td width="25%" valign="top"><b>Respiration Rate</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td><label id="respirationP">-</label> breaths / Min</td>
										</tr>
										<tr style="display:none" id="spo2Row" class="break">
											<td width="25%" valign="top"><b>Spo2</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td><label id="spo2P">-</label> %</td>
										</tr>
										<tr style="display:none" id="bloodPressureRow" class="break">
											<td width="25%" valign="top"><b>Blood Pressure</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<!-- <td><label id="bloodPressureSBPP">-</label>&nbsp;&nbsp;SBP-mmHg </br>
												<label id="bloodPressureDBPP">-</label>&nbsp;&nbsp;DBP-mmHg
											</td> -->
											<td><label id="bloodPressureSBPP">-</label>/<label id="bloodPressureDBPP">-</label>&nbsp;&nbsp;mmHg</td>
										</tr>
										<tr style="display:none" id="diagnosisRow" class="break" >
											<td width="25%" valign="top"><b>Diagnosis</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="diagnosis" style="white-space: pre-line" ></div></td>
										</tr>
										<tr style="display:none" id="procedureDoneRow" class="break" >
											<td width="25%" valign="top"><b>Procedure Done</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="procedureDone" style="white-space: pre-line" ></div></td>
										</tr>
										<tr style="display:none" id="findingsRow" class="break" >
											<td width="25%" valign="top"><b>Findings</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="findings" style="white-space: pre-line" ></div></td>
										</tr>
										<tr style="display:none" id="operativeStepsRow" class="break" >
											<td width="25%" valign="top"><b>Operative Steps</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="operativeSteps" style="white-space: pre-line" ></div></td>
										</tr>
										<tr style="display:none" id="commentsRow" class="break" >
											<td width="25%" valign="top"><b><label id="eventsLabel"></label></b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="comments" style="white-space: pre-line" ></div></td>
										</tr>
										<tr class="break" id="generatedByRow" >
											<td colSpan="3" align="right"><label id="generatedBy"></label>&nbsp;&nbsp;&nbsp;&nbsp;<label id="generatedDate"></label></td>
										</tr>
										
									</table>
					
									<table width="100%" id="aldreteTbl" style="display:none">
										<tr>
											<td colSpan="3" ><center><b><h3 id="nameOfPrint">Aldrete Score</h3></b></center></td>
										</tr>
										<tr  class="break">
											<th>Measures</th>
											<th>Task</th>
											<th>Past Recovery</th>
										</tr>
										<tr  class="break" id="activityRow" style="display:none">
											<td align="center">Activity</td>
											<td><div align="center" id="activityTask" style="white-space: pre-line" ></div></td>
											<td><div align="center" id="activityScore" style="white-space: pre-line" ></div></td>
										</tr>
										<tr  class="break" id="respRow" style="display:none">
											<td align="center">Respiration</td>
											<td><div align="center" id="respirationTask" style="white-space: pre-line" ></div></td>
											<td><div align="center" id="respirationScore" style="white-space: pre-line" ></div></td>
										</tr>
										<tr  class="break" id="circulationRow"  style="display:none">
											<td align="center">Circulation</td>
											<td><div align="center" id="circulationTask" style="white-space: pre-line" ></div></td>
											<td><div align="center" id="circulationScore" style="white-space: pre-line" ></div></td>
										</tr>
										<tr  class="break" id="consciousnessRow" style="display:none">
											<td align="center">Consciousness</td>
											<td><div align="center" id="consciousnessTask" style="white-space: pre-line" ></div></td>
											<td><div align="center" id="consciousnessScore" style="white-space: pre-line" ></div></td>
										</tr>
										<tr  class="break" id="saturationRow" style="display:none">
											<td align="center">02 Saturation</td>
											<td><div align="center" id="o2SatTask" style="white-space: pre-line" ></div></td>
											<td><div align="center" id="o2SatScore" style="white-space: pre-line" ></div></td>
										</tr>
										<tr class="break" id="totalScoreRow">
											<td colSpan="2" align="right">Total Score</td>
											<td><div align="center" id="totalScore" style="white-space: pre-line" ></div></td>
										</tr>
										<tr class="break">
											<td colSpan="3" align="right"><label id="aldreteGenBy"></label>&nbsp;&nbsp;&nbsp;&nbsp;<label id="aldreteGenDate"></label></td>
										</tr>
									</table>
					
									<table width="100%" id="postOpCheckListTbl" style="display:none">
										<tr>
											<td colSpan="3" ><center><b><h3 id="nameOfPrint">Post Operative CheckList</h3></b></center></td>
										</tr>
										<tr>
											<td colSpan="3" ><u><b><h3>Vitals:</h3></b></u></td>
										</tr>
										<tr id="tempRow" class="break" >
											<td width="25%" valign="top"><b>Temp</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="temp" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="tempNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="tempNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="pulseRow" class="break" >
											<td width="25%" valign="top"><b>Pulse</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="pulse" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="pulseNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="pulseNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="respRateRow" class="break" >
											<td width="25%" valign="top"><b>Resp Rate</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="respRate" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="respRateNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="respRateNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="bpRow" class="break" >
											<td width="25%" valign="top"><b>BP</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="bp" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="bpNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="bpNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="antibioticsRow" class="break" >
											<td width="25%" valign="top"><b>Pre Op antibiotics given</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="antibiotics" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="antibioticsNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="antibioticsNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="anesthesiaTypeRow" class="break" >
											<td width="25%" valign="top"><b>Type of Anaesthesia</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="anesthesiaType" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="conciousnessRow" class="break" >
											<td width="25%" valign="top"><b>Conciousness</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="conciousness" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="o2SuppliRow" class="break" >
											<td width="25%" valign="top"><b>O2 Suppliment</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="o2Suppli" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="o2SuppliNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="o2SuppliNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="etTubeRow" class="break" >
											<td width="25%" valign="top"><b>ET Tube</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="etTube" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="airwayRow" class="break" >
											<td width="25%" valign="top"><b>Airway</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="airway" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="airwayNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="airwayNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="ivFluidRow" class="break" >
											<td width="25%" valign="top"><b>IV Fluid</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="ivFluid" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="ivFluidNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="ivFluidNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="painScoreRow" class="break" >
											<td width="25%" valign="top"><b>Pain Score</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="painScore" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="painScoreNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="painScoreNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="drainRow" class="break" >
											<td width="25%" valign="top"><b>Drain/Tubes</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="drain" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="drainNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="drainNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="foleysRow" class="break" >
											<td width="25%" valign="top"><b>Foleys Catheter</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="foleys" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="foleysNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="foleysNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="skinIntactRow" class="break" >
											<td width="25%" valign="top"><b>Skin Intact</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="skinIntact" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="skinIntactNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="skinIntactNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="analgesicsRow" class="break" >
											<td width="25%" valign="top"><b>Post OP Analgesics</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="analgesics" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="analgesicsNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="analgesicsNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="epiduralRow" class="break" >
											<td width="25%" valign="top"><b>Epidural Catheter</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="epidural" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="epiduralNotesRow" class="break" style="display:none">
											<td width="25%" valign="top"><b>Comments</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="65%"><div id="epiduralNotes" style="white-space: pre-line" ></div></td>
										</tr>
										<tr class="break">
											<td colSpan="3" align="right"><label id="postOpCheckListGenBy"></label>&nbsp;&nbsp;&nbsp;&nbsp;<label id="postOpCheckListGenDate"></label></td>
										</tr>
									</table>
					
									<table id="surSafetyTbl" style="display:none">
										<tr>
											<td colSpan="3" ><center><b><h3 id="nameOfPrint">Surgical Safety CheckList</h3></b></center></td>
										</tr>
										<tr>
											<td colSpan="3" ><b><h3>Before Induction of Anaesthesia:</h3></b></td>
										</tr>
										<tr id="patConfirmRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>Has the patient confirmed his/her identity,site,procedure and consent?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="patConfirm" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="siteMarkRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>Is the site marked?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="siteMark" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="machineCheckRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>Is the anaesthesia machine and medication check complete?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="machineCheck" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="pulseRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>Is the Pulse Oximeter on the patient and functioning?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="pulse" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="allergyRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>Does the patient have Known Allergy?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="allergy" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="airwayRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>Difficult airway or aspiration risk?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="airway" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="remarksRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>Remarks</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="remarks" style="white-space: pre-line" ></div></td>
										</tr>
										
										<tr>
											<td colSpan="3" ><b><h3>Before Skin Incision:</h3></b></td>
										</tr>
										<tr id="teamCnfrmRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>Confirmed all team members have introduced themselves by name and role.</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="teamCnfrm" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="patCnfrmRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>Confirmed the patients name, procedure and where the incision will be made.</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="patCnfrm" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="antibioticRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>Has antibiotic prophylaxis been given within the last 60 min?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="antibiotic" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="remarks1Row" class="break" style="display:none">
											<td width="60%" valign="top"><b>Remarks</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="remarks1" style="white-space: pre-line" ></div></td>
										</tr>
										
										<tr>
											<td colSpan="3" ><b><h3>Anticipated Critical Events:</h3></b></td>
										</tr>
										<tr>
											<td colSpan="3" ><b><h3>1. To Surgeon:</h3></b></td>
										</tr>
										<tr id="criticalStepRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>What are the critical or non-routine steps?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="criticalStep" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="timeRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>How long will the cause take?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="time" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="bloodLossRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>What is the anticipated blood loss?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="bloodLoss" style="white-space: pre-line" ></div></td>
										</tr>
										
										<tr id="toAnaesthetistRow" style="display:none">
											<td colSpan="3" ><b><h3>2. To Anaesthetist:</h3></b></td>
										</tr>
										<tr id="patConcernsRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>Are there any patient-specific concerns?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="patConcerns" style="white-space: pre-line" ></div></td>
										</tr>
										
										<tr>
											<td colSpan="3" ><b><h3>3. To Nursing Team:</h3></b></td>
										</tr>
										<tr id="sterilityRow" class="break" >
											<td width="60%" valign="top"><b>Has sterility (including indicator results) been confirmed?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><input type="checkbox" name="sterility" id="sterility"/></td>
										</tr>
										<tr id="equipIssueRow" class="break" >
											<td width="60%" valign="top"><b>Are there equipment issues or any concerns?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><input type="checkbox" name="equipIssue" id="equipIssue"/></td>
										</tr>
										<tr id="imgDispRow" class="break" >
											<td width="60%" valign="top"><b>Is essential imaging displayed?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><input type="checkbox" name="imgDisp" id="imgDisp"/></td>
										</tr>
										<tr>
											<td colSpan="3" ><b><h3>Before patient leaves Operating Room</h3></b></td>
										</tr>
										<tr>
											<td colSpan="3" ><b><h3>Nurses verbally confirms:</h3></b></td>
										</tr>
										<tr id="nameRow" class="break" >
											<td width="60%" valign="top"><b>The name of the procedure</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><input type="checkbox" name="name" id="name"/></td>
										</tr>
										<tr id="countRow" class="break" >
											<td width="60%" valign="top"><b>Completion of instrument, sponge and needle counts</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><input type="checkbox" name="count" id="count"/></td>
										</tr>
										<tr id="specLabelRow" class="break" >
											<td width="60%" valign="top"><b>Specimen labelling (read specimen labels aloud,including patient name)</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><input type="checkbox" name="specLabel" id="specLabel"/></td>
										</tr>
										<tr id="equiProblmRow" class="break" >
											<td width="60%" valign="top"><b>Whether there are any equipment problems to be addressed</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><input type="checkbox" name="equiProblm" id="equiProblm"/></td>
										</tr>
										<tr id="surgeonAnaesthetistNursesRow" style="display:none">
											<td colSpan="3" ><b><h3>To Surgeon, Anaesthetist and Nurses:</h3></b></td>
										</tr>
										<tr id="recoveryConcernRow" class="break" style="display:none">
											<td width="60%" valign="top"><b>What are the key concerns for recovery and management of this patient?</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="recoveryConcern" style="white-space: pre-line" ></div></td>
										</tr>
										<tr id="remarks2Row" class="break" style="display:none">
											<td width="60%" valign="top"><b>Remarks</b></td>
											<td width="10%" valign="top" ><b>:</b></td>
											<td width="30%"><div valign="top" id="remarks2" style="white-space: pre-line" ></div></td>
										</tr>
										<tr class="break">
											<td colSpan="3" align="right"><label id="surSafetyGenBy"></label>&nbsp;&nbsp;&nbsp;&nbsp;<label id="surSafetyGenDate"></label></td>
										</tr>
									</table>
								</td>
							</tr>
						</tbody>
				</table>	
				</form>
			</div>
		</div>
	<script>
		function onLoad(){	
			//Patient Banner
			document.getElementById('nameOfPrint').innerHTML = window.opener.document.getElementById('titletxt1').innerHTML;
			document.getElementById('patientId').innerHTML = window.opener.document.getElementById('patientId').innerHTML;
			document.getElementById('episodeId').innerHTML = window.opener.document.getElementById('visit').innerHTML;
			document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patName').innerHTML;
			document.getElementById('age').innerHTML = window.opener.document.getElementById('years').innerHTML;
			document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
			document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('attendingDoctor').innerHTML;
			document.getElementById('speciality').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
			document.getElementById('admissionDate').innerHTML = window.opener.document.getElementById('admissionDate').innerHTML;
			document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDate').innerHTML;
			var genBy = "";
			var genDate = "";
			if(window.opener.document.getElementById('generatedBy')!=null && window.opener.document.getElementById('generatedBy').value!=""){
				var generate = window.opener.document.getElementById('generatedBy').value;
				generate1 = generate.split("-");
				genBy=generate1[1];
				document.getElementById('generatedBy').innerHTML = genBy;
			}
			if(window.opener.document.getElementById('generatedDate')!=null && window.opener.document.getElementById('generatedDate').value!=""){
				genDate = window.opener.document.getElementById('generatedDate').value;
				document.getElementById('generatedDate').innerHTML = genDate;
			}
			//Aldrete Notes
			if(window.opener.document.getElementById('titletxt1')!=null && window.opener.document.getElementById('titletxt1').innerHTML=="Aldrete Score"){
				document.getElementById('commonTable').style.display = 'none';
				document.getElementById('aldreteTbl').style.display = 'table';
				if(window.opener.document.getElementById("activityTask")!=null && window.opener.document.getElementById("activityTask").value!=""){
					document.getElementById('activityRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("activityTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('activityTask').innerHTML = selectedText;
					document.getElementById('activityScore').innerHTML = window.opener.document.getElementById('activityScore').value;
				}
				if(window.opener.document.getElementById("respirationTask")!=null && window.opener.document.getElementById("respirationTask").value!=""){
					document.getElementById('respRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("respirationTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('respirationTask').innerHTML = selectedText;
					document.getElementById('respirationScore').innerHTML = window.opener.document.getElementById('respirationScore').value;
				}
				if(window.opener.document.getElementById("circulationTask")!=null && window.opener.document.getElementById("circulationTask").value!=""){
					document.getElementById('circulationRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("circulationTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('circulationTask').innerHTML = selectedText;
					document.getElementById('circulationScore').innerHTML = window.opener.document.getElementById('circulationScore').value;
				}
				if(window.opener.document.getElementById("consciousnessTask")!=null && window.opener.document.getElementById("consciousnessTask").value!=""){
					document.getElementById('consciousnessRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("consciousnessTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('consciousnessTask').innerHTML = selectedText;
					document.getElementById('consciousnessScore').innerHTML = window.opener.document.getElementById('consciousnessScore').value;
				}
				if(window.opener.document.getElementById("o2SatTask")!=null && window.opener.document.getElementById("o2SatTask").value!=""){
					document.getElementById('saturationRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("o2SatTask");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('o2SatTask').innerHTML = selectedText;
					document.getElementById('o2SatScore').innerHTML = window.opener.document.getElementById('o2SatScore').value;
				}
				document.getElementById('totalScore').innerHTML = window.opener.document.getElementById('totalScore').value;
				document.getElementById('aldreteGenBy').innerHTML = genBy;
				document.getElementById('aldreteGenDate').innerHTML = genDate;
			}
			//Post Operative CheckList
			if(window.opener.document.getElementById('titletxt1')!=null && window.opener.document.getElementById('titletxt1').innerHTML=="Post Operative CheckList"){
				document.getElementById('commonTable').style.display = 'none';
				document.getElementById('aldreteTbl').style.display = 'none';
				document.getElementById('postOpCheckListTbl').style.display = 'table';
				
				if(window.opener.document.getElementById("temp")!=null && window.opener.document.getElementById("temp").value!=""){
					var skillsSelect = window.opener.document.getElementById("temp");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('temp').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("tempNotes")!=null && window.opener.document.getElementById("tempNotes").value!=""){
					document.getElementById('tempNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("tempNotes").value;
					document.getElementById('tempNotes').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("pulse")!=null && window.opener.document.getElementById("pulse").value!=""){
					var skillsSelect = window.opener.document.getElementById("pulse");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('pulse').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("pulseNotes")!=null && window.opener.document.getElementById("pulseNotes").value!=""){
					document.getElementById('pulseNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("tempNotes").value;
					document.getElementById('pulseNotes').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("respRate")!=null && window.opener.document.getElementById("respRate").value!=""){
					var skillsSelect = window.opener.document.getElementById("respRate");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('respRate').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("respRateNotes")!=null && window.opener.document.getElementById("respRateNotes").value!=""){
					document.getElementById('respRateNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("respRateNotes").value;
					document.getElementById('respRateNotes').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("bp")!=null && window.opener.document.getElementById("bp").value!=""){
					var skillsSelect = window.opener.document.getElementById("bp");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('bp').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("bpNotes")!=null && window.opener.document.getElementById("bpNotes").value!=""){
					document.getElementById('bpNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("bpNotes").value;
					document.getElementById('bpNotes').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("antibiotics")!=null && window.opener.document.getElementById("antibiotics").value!=""){
					var skillsSelect = window.opener.document.getElementById("antibiotics");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('antibiotics').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("antibioticsNotes")!=null && window.opener.document.getElementById("antibioticsNotes").value!=""){
					document.getElementById('antibioticsNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("antibioticsNotes").value;
					document.getElementById('antibioticsNotes').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("anesthesiaType")!=null && window.opener.document.getElementById("anesthesiaType").value!=""){
					var skillsSelect = window.opener.document.getElementById("anesthesiaType");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('anesthesiaType').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("conciousness")!=null && window.opener.document.getElementById("conciousness").value!=""){
					var skillsSelect = window.opener.document.getElementById("conciousness");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('conciousness').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("o2Suppli")!=null){
					var skillsSelect = window.opener.document.getElementById("o2Suppli");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('o2Suppli').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("o2SuppliNotes")!=null && window.opener.document.getElementById("o2SuppliNotes").value!=""){
					document.getElementById('o2SuppliNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("o2SuppliNotes").value;
					document.getElementById('o2SuppliNotes').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("etTube")!=null && window.opener.document.getElementById("etTube").value!=""){
					var skillsSelect = window.opener.document.getElementById("etTube");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('etTube').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("airway")!=null && window.opener.document.getElementById("airway").value!=""){
					var skillsSelect = window.opener.document.getElementById("airway");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('airway').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("airwayNotes")!=null && window.opener.document.getElementById("airwayNotes").value!=""){
					document.getElementById('o2SuppliNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("airwayNotes").value;
					document.getElementById('airwayNotes').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("ivFluid")!=null && window.opener.document.getElementById("ivFluid").value!=""){
					var skillsSelect = window.opener.document.getElementById("ivFluid");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('ivFluid').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("ivFluidNotes")!=null && window.opener.document.getElementById("ivFluidNotes").value!=""){
					document.getElementById('ivFluidNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("ivFluidNotes").value;
					document.getElementById('ivFluidNotes').innerHTML = comments;
				}
				if(window.opener.document.getElementById("painScore")!=null && window.opener.document.getElementById("painScore").value!=""){
					var skillsSelect = window.opener.document.getElementById("painScore");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('painScore').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("painScoreNotes")!=null && window.opener.document.getElementById("painScoreNotes").value!=""){
					document.getElementById('painScoreNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("painScoreNotes").value;
					document.getElementById('painScoreNotes').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("drain")!=null && window.opener.document.getElementById("drain").value!=""){
					var skillsSelect = window.opener.document.getElementById("drain");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('drain').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("drainNotes")!=null && window.opener.document.getElementById("drainNotes").value!=""){
					document.getElementById('drainNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("drainNotes").value;
					document.getElementById('drainNotes').innerHTML = comments;
				}
				if(window.opener.document.getElementById("foleys")!=null && window.opener.document.getElementById("foleys").value!=""){
					var skillsSelect = window.opener.document.getElementById("foleys");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('foleys').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("foleysNotes")!=null && window.opener.document.getElementById("foleysNotes").value!=""){
					document.getElementById('foleysNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("foleysNotes").value;
					document.getElementById('foleysNotes').innerHTML = comments;
				}
				if(window.opener.document.getElementById("skinIntact")!=null && window.opener.document.getElementById("skinIntact").value!=""){
					var skillsSelect = window.opener.document.getElementById("skinIntact");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('skinIntact').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("skinIntactNotes")!=null && window.opener.document.getElementById("skinIntactNotes").value!=""){
					document.getElementById('skinIntactNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("skinIntactNotes").value;
					document.getElementById('skinIntactNotes').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("analgesics")!=null && window.opener.document.getElementById("analgesics").value!=""){
					var skillsSelect = window.opener.document.getElementById("analgesics");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('analgesics').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("analgesicsNotes")!=null && window.opener.document.getElementById("analgesicsNotes").value!=""){
					document.getElementById('analgesicsNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("analgesicsNotes").value;
					document.getElementById('analgesicsNotes').innerHTML = comments;
				}
				if(window.opener.document.getElementById("epidural")!=null && window.opener.document.getElementById("epidural").value!=""){
					var skillsSelect = window.opener.document.getElementById("epidural");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('epidural').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("epiduralNotes")!=null && window.opener.document.getElementById("epiduralNotes").value!=""){
					document.getElementById('epiduralNotesRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("epiduralNotes").value;
					document.getElementById('epiduralNotes').innerHTML = comments;
				}
				document.getElementById('postOpCheckListGenBy').innerHTML = genBy;
				document.getElementById('postOpCheckListGenDate').innerHTML = genDate;
			}
			//Surgery Safety CheckList
			if(window.opener.document.getElementById('titletxt1')!=null && window.opener.document.getElementById('titletxt1').innerHTML=="Surgical Safety CheckList"){
				document.getElementById('commonTable').style.display = 'none';
				document.getElementById('surSafetyTbl').style.display = 'table';
				
				if(window.opener.document.getElementById("patConfirm")!=null && window.opener.document.getElementById("patConfirm").value!=""){
					document.getElementById('patConfirmRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("patConfirm");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('patConfirm').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("siteMark")!=null && window.opener.document.getElementById("siteMark").value!=""){
					document.getElementById('siteMarkRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("siteMark");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('siteMark').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("machineCheck")!=null && window.opener.document.getElementById("machineCheck").value!=""){
					document.getElementById('machineCheckRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("machineCheck");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('machineCheck').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("pulse")!=null && window.opener.document.getElementById("pulse").value!=""){
					document.getElementById('pulseRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("pulse");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('pulse').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("allergy")!=null && window.opener.document.getElementById("allergy").value!=""){
					document.getElementById('allergyRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("allergy");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('allergy').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("airway")!=null && window.opener.document.getElementById("airway").value!=""){
					document.getElementById('airwayRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("airway");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('airway').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("remarks")!=null && window.opener.document.getElementById("remarks").value!=""){
					document.getElementById('remarksRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("remarks").value;
					document.getElementById('remarks').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("teamCnfrm")!=null && window.opener.document.getElementById("teamCnfrm").value!=""){
					document.getElementById('teamCnfrmRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("teamCnfrm");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('teamCnfrm').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("patCnfrm")!=null && window.opener.document.getElementById("patCnfrm").value!=""){
					document.getElementById('patCnfrmRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("patCnfrm");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('patCnfrm').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("antibiotic")!=null && window.opener.document.getElementById("antibiotic").value!=""){
					document.getElementById('antibioticRow').style.display = 'table-row';
					var skillsSelect = window.opener.document.getElementById("antibiotic");
					var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					document.getElementById('antibiotic').innerHTML = selectedText;
				}
				if(window.opener.document.getElementById("remarks1")!=null && window.opener.document.getElementById("remarks1").value!=""){
					document.getElementById('remarks1Row').style.display = 'table-row';
					var comments = window.opener.document.getElementById("remarks1").value;
					document.getElementById('remarks1').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("criticalStep")!=null && window.opener.document.getElementById("criticalStep").value!=""){
					document.getElementById('criticalStepRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("criticalStep").value;
					document.getElementById('criticalStep').innerHTML = comments;
				}
				if(window.opener.document.getElementById("time")!=null && window.opener.document.getElementById("time").value!=""){
					document.getElementById('timeRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("time").value;
					document.getElementById('time').innerHTML = comments;
				}
				if(window.opener.document.getElementById("bloodLoss")!=null && window.opener.document.getElementById("bloodLoss").value!=""){
					document.getElementById('bloodLossRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("bloodLoss").value;
					document.getElementById('bloodLoss').innerHTML = comments;
				}
				if(window.opener.document.getElementById("patConcerns")!=null && window.opener.document.getElementById("patConcerns").value!=""){
					document.getElementById('toAnaesthetistRow').style.display = 'table-row';
					document.getElementById('patConcernsRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("patConcerns").value;
					document.getElementById('patConcerns').innerHTML = comments;
				}
				if(window.opener.document.getElementById("sterility").checked){
					document.getElementById('sterility').checked = true;
				}
				if(window.opener.document.getElementById("equipIssue").checked){
					document.getElementById('equipIssue').checked = true;
				}
				if(window.opener.document.getElementById("imgDisp").checked){
					document.getElementById('imgDisp').checked = true;
				}
				if(window.opener.document.getElementById("name").checked){
					document.getElementById('name').checked = true;
				}
				if(window.opener.document.getElementById("count").checked){
					document.getElementById('count').checked = true;
				}
				if(window.opener.document.getElementById("specLabel").checked){
					document.getElementById('specLabel').checked = true;
				}
				if(window.opener.document.getElementById("equiProblm").checked){
					document.getElementById('equiProblm').checked = true;
				}
				if( (window.opener.document.getElementById("recoveryConcern")!=null && window.opener.document.getElementById("recoveryConcern").value!="") || (window.opener.document.getElementById("remarks2")!=null && window.opener.document.getElementById("remarks2").value!="") ){
					document.getElementById('surgeonAnaesthetistNursesRow').style.display = 'table-row';
					
					if(window.opener.document.getElementById("recoveryConcern")!=null && window.opener.document.getElementById("recoveryConcern").value!=""){
						document.getElementById('recoveryConcernRow').style.display = 'table-row';
						var comments = window.opener.document.getElementById("recoveryConcern").value;
						document.getElementById('recoveryConcern').innerHTML = comments;
					}
					if(window.opener.document.getElementById("remarks2")!=null && window.opener.document.getElementById("remarks2").value!=""){
						document.getElementById('remarks2Row').style.display = 'table-row';
						var comments = window.opener.document.getElementById("remarks2").value;
						document.getElementById('remarks2').innerHTML = comments;
					}
				}
				document.getElementById('surSafetyGenBy').innerHTML = genBy;
				document.getElementById('surSafetyGenDate').innerHTML = genDate;
			}
			
			//common Table
			if((window.opener.document.getElementById('date')!=null && window.opener.document.getElementById('date').value!="")||(window.opener.document.getElementById('hh')!=null && window.opener.document.getElementById('hh').value!="")||(window.opener.document.getElementById('mm')!=null && window.opener.document.getElementById('mm').value!="")){
				document.getElementById('dateRow').style.display = 'table-row';
				document.getElementById('dateP').innerHTML = window.opener.document.getElementById('date').value;
				document.getElementById('hhP').innerHTML = window.opener.document.getElementById('hh').value;
				document.getElementById('mmP').innerHTML = window.opener.document.getElementById('mm').value;
			}
			if(window.opener.document.getElementById('heartRate')!=null && window.opener.document.getElementById('heartRate').value!=""){
				document.getElementById('heartRateRow').style.display = 'table-row';
				document.getElementById('heartRateP').innerHTML = window.opener.document.getElementById('heartRate').value;
			}
			if(window.opener.document.getElementById('temperatureF')!=null && window.opener.document.getElementById('temperatureF').value!=""){
				document.getElementById('temperatureRow').style.display = 'table-row';
				document.getElementById('temperatureFP').innerHTML = window.opener.document.getElementById('temperatureF').value;
			}
			if(window.opener.document.getElementById('respiration')!=null && window.opener.document.getElementById('respiration').value!=""){
				document.getElementById('respirationRow').style.display = 'table-row';
				document.getElementById('respirationP').innerHTML = window.opener.document.getElementById('respiration').value;
			}
			if(window.opener.document.getElementById('spo2')!=null && window.opener.document.getElementById('spo2').value!=""){
				document.getElementById('spo2Row').style.display = 'table-row';
				document.getElementById('spo2P').innerHTML = window.opener.document.getElementById('spo2').value;
			}
			if((window.opener.document.getElementById('bloodPressureSBP')!=null && window.opener.document.getElementById('bloodPressureSBP').value!="") || (window.opener.document.getElementById('bloodPressureDBP')!=null && window.opener.document.getElementById('bloodPressureDBP').value!="")){
				document.getElementById('bloodPressureRow').style.display = 'table-row';
				document.getElementById('bloodPressureSBPP').innerHTML = window.opener.document.getElementById('bloodPressureSBP').value;
				document.getElementById('bloodPressureDBPP').innerHTML = window.opener.document.getElementById('bloodPressureDBP').value;
			}
			if(window.opener.document.getElementById('diagnosis')!=null && window.opener.document.getElementById('diagnosis').value!=""){
				document.getElementById('diagnosisRow').style.display = 'table-row';
				document.getElementById('diagnosis').innerHTML = window.opener.document.getElementById('diagnosis').value;
			}
			if(window.opener.document.getElementById('procedureDone')!=null && window.opener.document.getElementById('procedureDone').value!=""){
				document.getElementById('procedureDoneRow').style.display = 'table-row';
				document.getElementById('procedureDone').innerHTML = window.opener.document.getElementById('procedureDone').value;
			}
			if(window.opener.document.getElementById('findings')!=null && window.opener.document.getElementById('findings').value!=""){
				document.getElementById('findingsRow').style.display = 'table-row';
				document.getElementById('findings').innerHTML = window.opener.document.getElementById('findings').value;
			}
			if(window.opener.document.getElementById('operativeSteps')!=null && window.opener.document.getElementById('operativeSteps').value!=""){
				document.getElementById('operativeStepsRow').style.display = 'table-row';
				document.getElementById('operativeSteps').innerHTML = window.opener.document.getElementById('operativeSteps').value;
			}
			if(window.opener.document.getElementById('comments')!=null && window.opener.document.getElementById('comments').value!=""){
				if(document.getElementById('nameOfPrint').innerHTML=="Operation Notes"){
					document.getElementById('eventsLabel').innerHTML = "Events/Remarks";
				}else if(document.getElementById('nameOfPrint').innerHTML=="Post Operative Notes"){
					document.getElementById('eventsLabel').innerHTML = "Post Operative Notes";
				}else if(document.getElementById('nameOfPrint').innerHTML=="Pre Operative Notes"){
					document.getElementById('eventsLabel').innerHTML = "Pre Operative Notes";
				}else if(document.getElementById('nameOfPrint').innerHTML=="Intra Operative Anaesthesia Notes"){
					document.getElementById('eventsLabel').innerHTML = "Intra Operative Anaesthesia Notes";
				}else if(document.getElementById('nameOfPrint').innerHTML=="Post Anaesthesia Notes"){
					document.getElementById('eventsLabel').innerHTML = "Post Anaesthesia Notes";
				}else if(document.getElementById('nameOfPrint').innerHTML=="Pre Operative Nursing Notes"){
					document.getElementById('eventsLabel').innerHTML = "Pre Operative Nursing Notes";
				}else if(document.getElementById('nameOfPrint').innerHTML=="Post Operative Nursing Notes"){
					document.getElementById('eventsLabel').innerHTML = "Post Operative Nursing Notes";
				}else if(document.getElementById('nameOfPrint').innerHTML=="Intra Operative Nursing Notes"){
					document.getElementById('eventsLabel').innerHTML = "Intra Operative Nursing Notes";
				}
				document.getElementById('commentsRow').style.display = 'table-row';
				document.getElementById('comments').innerHTML = window.opener.document.getElementById('comments').value;
			}
			window.print();
		}	
		
	</script>
	</body>
</html> 