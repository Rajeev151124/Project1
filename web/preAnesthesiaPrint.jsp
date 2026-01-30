<html>
	<head>
	<link href="css/mainstyle.css " type="text/css" rel="stylesheet">
	<link href="css/style.css " type="text/css" rel="stylesheet">
	<script src="autocompleteManager/cgslJquery.js"></script>
	<style>
	@page {
    size: auto;
    margin: 10mm 10mm 25mm 10mm;  
}

/* Style for the logo header */
.header {
    width: 100%;
    margin-bottom: 10px;
    position: relative;
    page-break-before: always; /* Ensures the logo appears on every page */
}

/* Style for the logo image */
.header img {
    width: 100%;
    height: auto;
    display: block;
}

/* Table header style */
thead {
    margin-top: 40px;
    display: table-header-group;
}

/* Add space between rows to avoid overlap */
tr.break td {
    padding-top: 10px;
}

@media print {
    .header {
        position: fixed;
        top: 0;
        width: 100%;
        margin-top: 0;
        z-index: 1000;
    }

    /* Ensure table starts below the header */
    .content {
        margin-top: 20%; 
    }

    /* Table header should repeat on each page */
    thead {
        display: table-header-group;
    }
}
</style>

	</head>
	<body onload="onLoad()">
		<div id="content">            
            <div id="wrapper1; overflow:scroll;" >
				<!-- <div style="" id="titletxt">
					<h3 id="nameOfPrint">Clinical Record</h3>    
				</div> -->
				<form>
				  

				<table class="content" id="myTable" style="border:0px solid #000;" width="100%">
					  <tr class="content">
                           <div style="display: table-header-group" class="header" align="center">
								<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="right"  style="margin: 5px;"/>
						   </div>

                     </tr>
				
					<thead class="content" align="left" style="display: table-header-group">
                       
					
						<tr >
							<th width="100%" colspan="4">
								<table  style="border:2px solid #000; font-size:13px " width="100%" border="0" cellspacing="0" cellpadding="4" >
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
										<td><label id="admDate">-</label></td>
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
							<td width="100%" colSpan="6">
								<table id="preAnaesthesiaTbl" style="display:none" width="100%">
									<tr>
										<td colSpan="6" ><center><b><h3 id="nameOfPrint">Pre Anaesthesia Note</h3></b></center></td>
									</tr>
									<tr id="opDiagRow" class="break" style="display:none">
										<td align="right" colSpan="2" valign="top" >Operative Diagnosis&nbsp;:&nbsp;</td>
										<td colSpan="2" valign="top"><div id="opDiag" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="procRow" class="break" style="display:none">
										<td  colSpan="2" align="right"valign="top">Procedures&nbsp;:&nbsp;</td>
										<td colSpan="2" valign="top"><div id="proc" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="PreAllergyRow" class="break" style="display:none">
										<td  align="right" colSpan="2" valign="top">Allergies&nbsp;:&nbsp;</td>
										<td colSpan="2" valign="top"><div id="PreAllergy" style="white-space: pre-line" ></div></td>
									</tr>
									<tr>
										<td colSpan="4" ><b><h3>Vital Signs</h3></b></td>
									</tr>
									<tr id="preTempRow" class="break" style="display:none">
										<td align="right" width="25%">Temp &nbsp;:&nbsp;</td>
										<td width="25%" align="left"><label id="preTemp" ></label>Degree Celsius</td>
										<td align="right" width="25%">Pulse &nbsp;:&nbsp;</td>
										<td width="25%" align="left"><label id="prePulse" ></label>beats / Min</td>
									</tr>
									<tr id="preRespRateRow" class="break" style="display:none">
										<td align="right" width="25%">Resp Rate &nbsp;:&nbsp;</td>
										<td width="25%" align="left"><label id="preRespRate" ></label>breaths / Min</td>
										<td align="right" width="25%">BP &nbsp;:&nbsp;</td>
										<td width="25%" align="left"><label id="preBloodPressureSBP" ></label>SBP - mmHg / </br><label id="preBloodPressureDBP" ></label>DBP - mmHg</td>
									</tr>
									<tr id="heightRow" class="break" style="display:none">
										<td align="right" width="25%">Height &nbsp;:&nbsp;</td>
										<td width="25%" align="left"><label id="height" ></label>Cms.</td>
										<td align="right" width="25%">Weight&nbsp;:&nbsp;</td>
										<td width="25%" align="left"><label id="weight" ></label>Kg.</td>
									</tr>
									<tr id="preSpo2Row" class="break" style="display:none">
										<td colspan="2" align="right">spo2 &nbsp;:&nbsp;</td>
										<td colspan="2" align="left"><label id="preSpo2" ></label>%</td>
									</tr>
									<tr>
										<td colSpan="4" ><b><h3>Social History</h3></b></td>
									</tr>
									<tr>
										<td align="right" width="25%">Smoking</td>
										<td width="25%" align="left"><input type="checkbox" id="smoking" /></td>
										<td align="right" width="25%">Drug Use</td>
										<td width="25%" align="left"><input type="checkbox" id="drugsUse" /></td>
									</tr>
									<tr>
										<td align="right" width="25%">Alcohol</td>
										<td width="25%" align="left"><input type="checkbox" id="alcohol" /></td>
										<td align="right" width="25%">Specify&nbsp;:&nbsp;</td>
										<td width="25%" align="left"><label id="specifySH" ></label></td>
									</tr>
									<tr>
										<td colSpan="4" ><b><h3>Review Of Systems</h3></b></td>
									</tr>
									<tr id="cardioRow" class="break" style="display:none" >
										<td align="right" width="25%" valign="top">Cardiovascular System &nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="cardio" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="cardioNotesLbl" style="display:none">Details / Remarks &nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="cardioNotes" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="gastroRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top">Gastrointestinal System&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="gastro" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="gastroNotesLbl" style="display:none">Details / Remarks&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="gastroNotes" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="respSysRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top">Respiratory System&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="respSys" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="respSysNotesLbl" style="display:none">Details / Remarks&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="respSysNotes" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="muscSysRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top">Musc. and Skeleton System&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="muscSys" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="muscSysNotesLbl" style="display:none">Details / Remarks&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="muscSysNotes" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="geniSysRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top">Genitourinary System&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="geniSys" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="geniSysNotesLbl" style="display:none">Details / Remarks&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="geniSysNotes" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="centralSysRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top">Central Nervous System&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="centralSys" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="centralSysNotesLbl" style="display:none">Details / Remarks&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="centralSysNotes" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="endocrineSysRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top">Endocrine System&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="endocrineSys" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="endocrineSysNotesLbl" style="display:none">Details / Remarks&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="endocrineSysNotes" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="medHistoryHdrRow" class="break" style="display:none">
										<td colSpan="4" ><b><h3>Other Medical History</h3></b></td>
									</tr>
									<tr id="medHistoryRow" class="break" style="display:none">
										<td align="right" valign="top" width="25%" colSpan="2" >Other Medical History&nbsp;:&nbsp;</td>
										<td width="25%" valign="top" align="left" colSpan="2"><div  id="medHistory" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="medicationNotesHdrRow" class="break" style="display:none">
										<td colSpan="4" ><b><h3>Medication History</h3></b></td>
									</tr>
									<tr id="medicationRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top" >Medication&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="medication" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" style="display:none" id="medicationNotesLbl">Remarks&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="medicationNotes" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="prevAnestheticsHdrRow" class="break" style="display:none">
										<td colSpan="4" ><b><h3>Previous Anesthetics</h3></b></td>
									</tr>
									<tr id="prevAnestheticsRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top" >Previous Anesthetics&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="prevAnesthetics" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="prevAnestheticsNotesLbl" style="display:none">Remarks&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="prevAnestheticsNotes" style="white-space: pre-line" ></div></td>
									</tr>
									<tr>
										<td colSpan="4" ><b><h3>Physical Examination</h3></b></td>
									</tr>
									<tr id="cnsRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top" id="cnsLbl" style="display:none">CNS&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="cns" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="cvsLbl" style="display:none">CVS&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="cvs" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="rsRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top" id="rsLbl" style="display:none">RS&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="rs" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="giLbl" style="display:none">GI&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="gi" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="guRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top" id="guLbl">GU&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="gu" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top"id="endoSysLbl" style="display:none" >Endocrine System&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="endoSys" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="othersRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top" id="othersLbl">Others&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="others" style="white-space: pre-line" ></div></td>
										<td></td><td></td>
									</tr>
									<tr id="preAirwayRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top" id="airwayLbl">Airway&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="preAirway" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="airwayNotesLbl" style="display:none">Remarks&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="preAirwayNotes" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="preSpineRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top" id="spineLbl">Spine&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="preSpine" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="spineNotesLbl" style="display:none">Remarks&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="preSpineNotes" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="cardiacRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top" id="cardiacLbl">Cardiac&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="cardiac" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="cardiacNotesLbl" style="display:none">Remarks&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="cardiacNotes" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="lungsRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top" id="lungsLbl">Lungs(Added Sounds)&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="lungs" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="lungsNotesLbl" style="display:none">Remarks&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="lungsNotes" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="othersFindingsHdrRow" class="break" style="display:none" >
										<td colSpan="4" ><b><h3>Other Findings</h3></b></td>
									</tr>
									<tr  id="othersFindingsRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top" colSpan="2" >Others&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" colSpan="2"><div  id="othersFindings" style="white-space: pre-line" ></div></td>
									</tr>
									
									<tr>
										<td colSpan="4" ><b><h3>Investigation</h3></b></td>
									</tr>
									
									<tr  id="labRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top">Laboratory&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="lab" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top"  >Radiology&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="radio" style="white-space: pre-line" ></div></td>
									</tr>
									<tr  id="deptRow" class="break" style="display:none">
										<td align="right" width="25%" valign="top"  >Department Results&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="dept" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top"  >Treatment/ProcedureResults&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="treatment" style="white-space: pre-line" ></div></td>
									</tr>
									<tr  class="break" style="display">
										<td align="right" width="25%" valign="top" id="problemsLbl" style="display"  >Problems&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="problems" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="adviceLbl" style="display" >Advice&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="advice" style="white-space: pre-line" ></div></td>
									</tr>
									<tr  class="break" style="display">
										<td align="right" width="25%" valign="top"  id="RBS1">RBS&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" ><div  id="investigation" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top"  id="inrLbl" style="display">INR&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="inr" style="white-space: pre-line" ></div></td>
									</tr>
									<tr class="break" style="display">
										<td align="right" width="25%" valign="top" id="pttLbl"  style="display">PTT&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="ptt" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="hbLbl"  style="display">HB%&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="hb" style="white-space: pre-line" ></div></td>
									</tr>
									<tr  class="break" style="display">
										<td align="right" width="25%" valign="top" id="wbcLbl" style="display">WBC&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="wbc" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="plateletsLbl"  style="display">Platelets&nbsp&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="platelets" style="white-space: pre-line" ></div></td>
									</tr>
									<tr  class="break" style="display">
										<td align="right" width="25%" valign="top" id="bloodgroupLbl"  style="display">Blood group&nbsp;:&nbsp;</td>
										<td width="25%" align="left"  valign="top"><div  id="bloodgroup" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="cueLbl"  style="display">C.U.E&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="cue" style="white-space: pre-line" ></div></td>
									</tr>
									<tr  class="break" style="display">
										<td align="right" width="25%"  valign="top" id="bloodureaLbl"  style="display">Blood Urea&nbsp;:&nbsp;</td>
										<td width="25%" align="left"  valign="top"><div  id="bloodurea" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%"  valign="top" id="serumcreatinineLbl" style="display">Serum Creatinine&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="serumcreatinine" style="white-space: pre-line" ></div></td>
									</tr>
									<tr  class="break" style="display">
										<td align="right" width="25%"  valign="top" id="serumelectrolyteLbl" style="display">Serum Electrolytes&nbsp;:&nbsp;</td>
										<td width="25%" align="left"  valign="top"><div  id="serumelectrolytes" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="hbsagLbl"  style="display">HBsAG&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="hbsag" style="white-space: pre-line" ></div></td>
									</tr>
									<tr  class="break" style="display">
										<td align="right" width="25%" valign="top" id="hivLbl"  style="display">HIV&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="hiv" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="hcvLbl"  style="display">HCV&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="hcv" style="white-space: pre-line" ></div></td>
									</tr>
									<tr  class="break" style="display">
										<td align="right" width="25%" valign="top" id="xraychestLbl"  style="display">X-Ray Chest&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="xraychest"  style="white-space: pre-line" ></div></td>
									</tr>
									<tr class="break" style="display">
									<td align="right" width="25%" valign="top" id="ecgLbl"  style="display">E.C.G&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="ecg" style="white-space: pre-line" ></div></td>
									</tr>
									<tr  class="break" style="display">
										<td align="right" width="25%" valign="top" id="echoLbl"  style="display">ECHO&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="echo" style="white-space: pre-line" ></div></td>
									</tr>
									<tr class="break" style="display">
										<td align="right" width="25%" valign="top" id="lftLbl"  style="display">LFT&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="lft" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" id="tshLbl"  style="display">S.TSH&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="tsh" style="white-space: pre-line" ></div></td>
									</tr>
								
									<tr  class="break" style="display">
										<td align="right" width="25%" valign="top" id="otherspecificLbl"  style="display">Other&nbsp;Specific&nbsp;investigation&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="specificInevestigation" style="white-space: pre-line" ></div></td>
									</tr>
									<tr>
										<td colSpan="2" ><center><b><h3 id="nameOfPrint">Pre OP Orders</h3></b></center></td>
									</tr>
									<tr>
										<td align="right" width="25%" valign="top"colSpan="2">Pt advised regarding BT</td>
										<td width="25%" align="left" colSpan="2"><input type="checkbox" id="ptAdvise" /></td>
									</tr>
									<tr>
										<td align="right" width="25%" colSpan="2">ABTS for exchange donors</td>
										<td width="25%" align="left" colSpan="2"><input type="checkbox" id="abts" /></td>
									</tr>
									<tr>
										<td align="right" width="25%" colSpan="2">T&H</td>
										<td width="25%" align="left" colSpan="2"><input type="checkbox" id="th" /></td>
									</tr>
									<tr>
										<td align="right" width="25%" colSpan="2">T&C</td>
										<td width="25%" align="left" colSpan="2"><input type="checkbox" id="tc" /></td>
									</tr>
									<tr id="unitsRow" class="break" style="display:none">
										<td align="right" width="25%" colSpan="2" >Units&nbsp;:&nbsp;</td>
										<td width="25%" align="left" colSpan="2"><label  id="units"  ></label></td>
									</tr>
									<tr id="preMedRow" class="break" style="display:none">
										<td align="right" width="25%" colSpan="2" valign="top" >Pre Medication&nbsp;:&nbsp;</td>
										<td width="25%" align="left" colSpan="2" valign="top"><div  id="preMed" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="npoStatusRow" class="break" style="display:none">
										<td align="right" width="25%" colSpan="2" valign="top" >NPO Status&nbsp;:&nbsp;</td>
										<td width="25%" align="left" colSpan="2" valign="top" ><div  id="npoStatus" style="white-space: pre-line" ></div></td>
									</tr>
									<tr id="otherOrderRow" class="break" style="display:none">
										<td align="right" width="25%" colSpan="2" valign="top"  >Others&nbsp;:&nbsp;</td>
										<td width="25%" align="left" colSpan="2" valign="top"><div  id="otherOrder" style="white-space: pre-line" ></div></td>
									</tr>
									<tr>
										<td colSpan="4" ><b><h3>Type of Anesthesia</h3></b></td>
									</tr>
									<tr>
										<td colSpan="6">
											<table  width="100%">
											<tr></tr>
												<tr>
													<td width="33%" align="center">General<input type="checkbox"  id="general" /></td>
													<td width="33%" align="center">Regional<input type="checkbox" id="regional" /></td>
													<td width="33%" align="center">MAC<input type="checkbox"  id="mac" /></td>
												</tr>
												<tr>
													<td width="33%" align="center">Spinal<input type="checkbox" id="spinal" /></td>
													<td width="33%" align="center">Epidural<input type="checkbox" id="epidural"/></td>
													<td width="33%" align="center">Local<input type="checkbox" id="local" /></td>
												</tr>
												<tr>
													<td width="33%" align="center">PNB<input type="checkbox" id="pnb" /></td>
													<td width="33%" align="center">Others<input type="checkbox" id="othersAnesthesia" /></td>
													<td width="33%" align="center">Specify&nbsp;:&nbsp;<label id="specify" /></label></td>
												</tr>
											</table>
										</td>
									</tr>
									
									<tr>
										<td colSpan="6" ><b><h3>ASA Class</h3></b></td>
									</tr>
									<tr>
										<td colSpan="8">
											<table width="100%">
												<tr>
													<td width="33%" align="center">I<input type="checkbox" id="i" /></td>
													<td width="33%" align="center">II<input type="checkbox" id="ii" /></td>
													<td width="33%" align="center">III<input type="checkbox" id="iii" /></td>
												</tr>
												<tr>
													<td width="33%" align="center">IV<input type="checkbox" id="iv" /></td>
													<td width="33%" align="center">V<input type="checkbox" id="v"/></td>
													<td width="33%" align="center">VI<input type="checkbox" id="vi" /></td>
												</tr>
												<tr>
                                                    <td width="33%" align="center">E(Cant Ventilate/Intubate-EMERGENCY)<input type="checkbox" id="ventilate" /></td>
													<td width="33%" align="center">Anaesthesia plan dis with pt<input type="checkbox" id="ansPlan" /></td>
													<td width="33%" align="center">Risks and benefits discussed<input type="checkbox" id="risk" /></td>
													<td width="33%" align="center"></td>
												</tr>
												<tr>
													<td width="33%" align="center">All questions answered<input type="checkbox" id="allQues" /></td>
													<td width="33%" align="center">Inasive montioring explained<input type="checkbox" id="invasive" /></td>
													<td width="33%" align="center"></td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td colSpan="4" ><b><h3>Past History</h3></b></td>
									</tr>
									<tr>
										<td colSpan="8">
											<table  width="100%">
												<tr>
													<td width="33%" align="center">Htn<input type="checkbox" id="htn" /></td>
													<td width="33%" align="center">Dm<input type="checkbox" id="dm" /></td>
													<td width="33%" align="center">Cad<input type="checkbox" id="cad" /></td>
												</tr>
												<tr>
													<td width="33%" align="center">Asthma<input type="checkbox" id="asthma" /></td>
													<td width="33%" align="center">Epilepsy<input type="checkbox" id="epilepsy" /></td>
													<td width="33%" align="center">CVA<input type="checkbox" id="cva" /></td>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td colSpan="3" ><b><h3>Physical Examination</h3></b></td>
									</tr>
									<tr >
										<td  colspan="3" align="center">   Icterus
											<input type="radio" id= "yes1" value="Yes" name="statusIcterus" onclick="enable(this.value)" class="input_field validate[optional]" >
											<label for = "form2_yes" >Yes</label>
											<input type="radio" id= "no1" value="No" name="statusIcterus" onclick="enable(this.value)" class="input_field validate[optional]" >
											<label for = "form2_yes" >No</label>
										</td>	
										<td colspan="3" align="center"> Pallor
											<input type="radio" id= "yes2" value="Yes" name="statusPallor" onclick="enable1(this.value)" class="input_field validate[optional]" >
											<label for = "form1_no" >Yes</label>
											<input type="radio" id= "no2" value="No" name="statusPallor" onclick="enable1(this.value)" class="input_field validate[optional]" >
											<label for = "form2_yes" >No</label>
										</td>
									</tr>
									<tr>
										<td colspan="3" align="center"> Lymphadenopathy
											<input type="radio" id= "yes3" value="Yes" name="statusLymphadenopathy" onclick="enable2(this.value)" class="input_field validate[optional]" >
											<label for = "form1_no" >Yes</label>
											<input type="radio" id= "no3" value="No" name="statusLymphadenopathy" onclick="enable2(this.value)" class="input_field validate[optional]" >
											<label for = "form2_yes" >No</label>
										</td>
										<td colspan="3"  align="center"> Edema
											<input type="radio" id= "yes4" value="Yes" name="statusEdema" onclick="enable3(this.value)" class="input_field validate[optional]" >
											<label for = "form1_no" >Yes</label>
											<input type="radio" id= "no4" value="No" name="statusEdema" onclick="enable3(this.value)" class="input_field validate[optional]" >
											<label for = "form2_yes" >No</label>
										</td>
									</tr>
									
									<tr>
										<td colSpan="2"><b><h3>SGA</h3></b></td>
									</tr>
									<tr>
										<td colSpan="2" width="33%" align="right"> A
											<input align="right" type="radio" id= "a" value="a" name="statusa" onclick="enable4(this.value)" class="input_field validate[optional]"/>
										</td>
										<td colSpan="2" width="33%" align="center"> B
											<input align="right" type="radio" id= "b" value="b" name="statusb" onclick="enable4(this.value)" class="input_field validate[optional]"/>
										</td>
										<td  colSpan="2" width="33%" align="center"> C
											<input align="right" type="radio" id= "c" value="c" name="statusc" onclick="enable4(this.value)" class="input_field validate[optional]"/>
										</td>
									</tr>
									<tr>
										<td colSpan="3" ><b><h3></h3></b></td>
									</tr>
									<tr id="wtlossRow" class="break" style="display">
										<td align="right" width="25%">Wt:Loss &nbsp;:&nbsp;</td>
										<td width="25%"> <label id="wtloss" ></label> Kgs in</td>
										<td width="25%" align="left"><label id="months" ></label> Months</td>
									</tr>
									<tr  id="ecogStatusRow" class="break" style="display">
										<td align="right" width="25%" valign="top" colSpan="2" >ECOG Status&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" colSpan="2"><div  id="ecogStatusRow1" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" colSpan="2" id="Airwayfindings" >Airway&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" colSpan="2"><div  id="airwayFindingsRow1" style="white-space: pre-line" ></div></td>
									</tr>
									<table >
									<td>
									<tr id="riskRow" class="break" style="display">
										<td align="right" width="25%" valign="top" colSpan="2" id="riskLbl" style="display">Risks/complications Specific to the patient&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top"><div  id="risk1" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" colSpan="2" id="riskExpLbl" style="display">Risks explained&nbsp;:&nbsp;</td>
										<td width="25%" align="right" valign="top"><div  id="riskExp" style="white-space: pre-line" ></div></td>
									</tr>
									<tr  id="anaesthesiaRow" class="break" style="display">
										<td align="right" width="25%" valign="top" colSpan="2" >Anaesthesia Care Plan&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" colSpan="2"><div  id="anaesthesia" style="white-space: pre-line" ></div></td>
									</tr>
									<tr>
										<td colspan="3" align="center"> Anaesthesia risk Information Given 
											<input type="radio" id= "yes5" value="Yes" name="statusAnaesthesia" onclick="enable5(this.value)" class="input_field validate[required]" >
											Yes
											<input type="radio" id= "no5" value="No" name="statusAnaesthesia" onclick="enable5(this.value)" class="input_field validate[required]" >
											No
										</td>
										<td align="left" colspan="2" >
											Telugu<input type="checkbox" id="telugu" name="telugu"/>
											English<input type="checkbox" id="english" name="english"/>
										</td>
									</tr>
									<tr>
										<td colspan="4" align="center"> Consent Given
											<input type="radio" id= "yes6" value="Yes" name="statusConsent" onclick="enable6(this.value)" class="input_field validate[required]" >
											<label for = "form1_no" >Yes</label>
											<input type="radio" id= "no6" value="No" name="statusConsent" onclick="enable6(this.value)" class="input_field validate[required]" >
											<label for = "form2_yes" >No</label>
										</td>
									</tr>
									<tr  id="dateRow" class="break" style="display">
										<td align="right" width="25%" valign="top" colSpan="1" >Date&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" colSpan="1"><div  id="date" style="white-space: pre-line" ></div></td>
										<td align="right" width="25%" valign="top" colSpan="1" >Time&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" colSpan="1"><div  id="time" style="white-space: pre-line" ></div></td>
									</tr>
									<table ><td>
									<tr>
										<td colspan="2" align="center">Signature of Attender 
										<div style="border-bottom:1px solid #000000; display: inline-block;width: 145px;">&nbsp;</div></td>
									</tr>
									<tr>
										<td colspan="2" align="center">Signature of patient 
										<div style="border-bottom:1px solid #000000; display: inline-block;width: 150px;">&nbsp;&nbsp;</div></td>
									</tr>
									<tr>
										<td colspan="0" align="center">Name/Relationship of attender 
										<div style="border-bottom:1px solid #000000; display: inline-block;width: 155px;">&nbsp;&nbsp;</div></td>
									</tr>
									</td>
									</table>
									<tr  id="doctorRow" class="break" style="display">
										<td align="right" width="25%" valign="top" colSpan="1" >DoctorName&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" colSpan="1"><div  id="doctorname" style="white-space: pre-line" ></div></td>
										<td align="left" width="25%" valign="top" colSpan="1" >Doctor Signature&nbsp;:&nbsp;</td>
										<td width="25%" align="left" valign="top" colSpan="3"><div  id="doctorsignature" style="white-space: pre-line" ></div></td>
									</tr>
									</td>
									</table>
									<table >
									<td>
									<tr id="commentsHdrRow" class="break" style="display:none">
										<td colSpan="4" ><b><h3>Comments</h3></b></td>
									</tr>
									<tr id="commentsRow1" class="break"  style="display:none">
										<td align="right" width="25%" colSpan="2"  valign="top">Comments&nbsp;:&nbsp;</td>
										<td width="25%" align="left" colSpan="2" valign="top"><div  id="preAnesthesiaComments" style="white-space: pre-line" ></div></td>
									</tr>
									<tr class="break">
										<td colSpan="4" align="right"><label id="preAnesthesiaGenBy"></label>&nbsp;&nbsp;&nbsp;&nbsp;<label id="preAnesthesiaGenDate"></label></td>
									</tr>
									</td>
									</table>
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
			document.getElementById('admDate').innerHTML = window.opener.document.getElementById('admDate').innerHTML;
			document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDate').innerHTML;
			var genBy = "";
			var genDate = "";
			if(window.opener.document.getElementById('generatedBy')!=null && window.opener.document.getElementById('generatedBy').value!=""){
				var generate = window.opener.document.getElementById('generatedBy').value;
				generate1 = generate.split("-");
				genBy=generate1[1];
			}
			if(window.opener.document.getElementById('generatedDate')!=null && window.opener.document.getElementById('generatedDate').value!=""){
				genDate = window.opener.document.getElementById('generatedDate').value;
			}
			if(window.opener.document.getElementById('titletxt1')!=null && window.opener.document.getElementById('titletxt1').innerHTML=="Pre Anaesthesia Notes"){
				document.getElementById('preAnaesthesiaTbl').style.display = 'table';
				if(window.opener.document.getElementById("opDiag")!=null && window.opener.document.getElementById("opDiag").value!=""){
					document.getElementById('opDiagRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("opDiag").value;
					document.getElementById('opDiag').innerHTML = comments;
				}
				if(window.opener.document.getElementById("proc")!=null && window.opener.document.getElementById("proc").value!=""){
					document.getElementById('procRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("proc").value;
					document.getElementById('proc').innerHTML = comments;
				}
				if(window.opener.document.getElementById("allergy")!=null && window.opener.document.getElementById("allergy").value!=""){
					document.getElementById('PreAllergyRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("allergy").value;
					document.getElementById('PreAllergy').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("temp")!=null && window.opener.document.getElementById("temp").value!=""){
					document.getElementById('preTempRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("temp").value;
					document.getElementById('preTemp').innerHTML = comments;
				}
				if(window.opener.document.getElementById("pulse")!=null && window.opener.document.getElementById("pulse").value!=""){
					document.getElementById('preTempRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("pulse").value;
					document.getElementById('prePulse').innerHTML = comments;
				}
				if(window.opener.document.getElementById("respRate")!=null && window.opener.document.getElementById("respRate").value!=""){
					document.getElementById('preRespRateRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("respRate").value;
					document.getElementById('preRespRate').innerHTML = comments;
				}
				if(window.opener.document.getElementById("pulse")!=null && window.opener.document.getElementById("pulse").value!=""){
					document.getElementById('preRespRateRow').style.display = 'table-row';
					document.getElementById('preBloodPressureSBP').innerHTML = window.opener.document.getElementById("bloodPressureSBP").value;
					document.getElementById('preBloodPressureDBP').innerHTML = window.opener.document.getElementById("bloodPressureDBP").value;
				}
				if(window.opener.document.getElementById("height")!=null && window.opener.document.getElementById("height").value!=""){
					document.getElementById('heightRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("height").value;
					document.getElementById('height').innerHTML = comments;
				}
				if(window.opener.document.getElementById("weight")!=null && window.opener.document.getElementById("weight").value!=""){
					document.getElementById('heightRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("weight").value;
					document.getElementById('weight').innerHTML = comments;
				}
				if(window.opener.document.getElementById("spo2")!=null && window.opener.document.getElementById("spo2").value!=""){
					document.getElementById('preSpo2Row').style.display = 'table-row';
					var comments = window.opener.document.getElementById("spo2").value;
					document.getElementById('preSpo2').innerHTML = comments;
				}
				if(window.opener.document.getElementById("smoking").checked){
					document.getElementById('smoking').checked = true;
				}
				if(window.opener.document.getElementById("drugsUse").checked){
					document.getElementById('drugsUse').checked = true;
				}
				if(window.opener.document.getElementById("alcohol").checked){
					document.getElementById('alcohol').checked = true;
				}
				if(window.opener.document.getElementById("specifySH")!=null && window.opener.document.getElementById("specifySH").value!=""){
					document.getElementById('specifySH').innerHTML = window.opener.document.getElementById("specifySH").value;
				}
				
				if(window.opener.document.getElementById("cardio")!=null && window.opener.document.getElementById("cardio").value!=""){
					document.getElementById('cardioRow').style.display = 'table-row';
					var x = window.opener.document.getElementById("cardio");
					var comments = "";
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							comments +=  x.options[i].value+"</br>";
						}
					}
					document.getElementById('cardio').innerHTML = comments;
				}
				if(window.opener.document.getElementById("cardioNotes")!=null && window.opener.document.getElementById("cardioNotes").value!=""){
					document.getElementById('cardioNotesLbl').style.display = 'table-cell';
					document.getElementById('cardioNotes').innerHTML =  window.opener.document.getElementById("cardioNotes").value;
				}
				if(window.opener.document.getElementById("gastro")!=null && window.opener.document.getElementById("gastro").value!=""){
					document.getElementById('gastroRow').style.display = 'table-row';
					var x = window.opener.document.getElementById("gastro");
					var comments = "";
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							comments +=  x.options[i].value+"</br>";
						}
					}
					document.getElementById('gastro').innerHTML = comments;
				}
				if(window.opener.document.getElementById("gastroNotes")!=null && window.opener.document.getElementById("gastroNotes").value!=""){
					document.getElementById('gastroNotesLbl').style.display = 'table-cell';
					document.getElementById('gastroNotes').innerHTML =  window.opener.document.getElementById("gastroNotes").value;
				}
				if(window.opener.document.getElementById("respSys")!=null && window.opener.document.getElementById("respSys").value!=""){
					document.getElementById('respSysRow').style.display = 'table-row';
					var x = window.opener.document.getElementById("respSys");
					var comments = "";
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							comments +=  x.options[i].value+"</br>";
						}
					}
					document.getElementById('respSys').innerHTML = comments;
				}
				if(window.opener.document.getElementById("respSysNotes")!=null && window.opener.document.getElementById("respSysNotes").value!=""){
					document.getElementById('respSysNotesLbl').style.display = 'table-cell';
					document.getElementById('respSysNotes').innerHTML =  window.opener.document.getElementById("respSysNotes").value;
				}
				if(window.opener.document.getElementById("muscSys")!=null && window.opener.document.getElementById("muscSys").value!=""){
					document.getElementById('muscSysRow').style.display = 'table-row';
					var x = window.opener.document.getElementById("muscSys");
					var comments = "";
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							comments +=  x.options[i].value+"</br>";
						}
					}
					document.getElementById('muscSys').innerHTML = comments;
				}
				if(window.opener.document.getElementById("muscSysNotes")!=null && window.opener.document.getElementById("muscSysNotes").value!=""){
					document.getElementById('muscSysNotesLbl').style.display = 'table-cell';
					document.getElementById('muscSysNotes').innerHTML =  window.opener.document.getElementById("muscSysNotes").value;
				}
				if(window.opener.document.getElementById("geniSys")!=null && window.opener.document.getElementById("geniSys").value!=""){
					document.getElementById('geniSysRow').style.display = 'table-row';
					var x = window.opener.document.getElementById("geniSys");
					var comments = "";
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							comments +=  x.options[i].value+"</br>";
						}
					}
					document.getElementById('geniSys').innerHTML = comments;
				}
				if(window.opener.document.getElementById("geniSysNotes")!=null && window.opener.document.getElementById("geniSysNotes").value!=""){
					document.getElementById('geniSysNotesLbl').style.display = 'table-cell';
					document.getElementById('geniSysNotes').innerHTML =  window.opener.document.getElementById("geniSysNotes").value;
				}
				if(window.opener.document.getElementById("centralSys")!=null && window.opener.document.getElementById("centralSys").value!=""){
					document.getElementById('centralSysRow').style.display = 'table-row';
					var x = window.opener.document.getElementById("centralSys");
					var comments = "";
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							comments +=  x.options[i].value+"</br>";
						}
					}
					document.getElementById('centralSys').innerHTML = comments;
				}
				if(window.opener.document.getElementById("centralSysNotes")!=null && window.opener.document.getElementById("centralSysNotes").value!=""){
					document.getElementById('centralSysNotesLbl').style.display = 'table-cell';
					document.getElementById('centralSysNotes').innerHTML =  window.opener.document.getElementById("centralSysNotes").value;
				}
				if(window.opener.document.getElementById("endocrineSys")!=null && window.opener.document.getElementById("endocrineSys").value!=""){
					document.getElementById('endocrineSysRow').style.display = 'table-row';
					var x = window.opener.document.getElementById("endocrineSys");
					var comments = "";
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							comments +=  x.options[i].value+"</br>";
						}
					}
					document.getElementById('endocrineSys').innerHTML = comments;
				}
				if(window.opener.document.getElementById("endocrineSysNotes")!=null && window.opener.document.getElementById("endocrineSysNotes").value!=""){
					document.getElementById('endocrineSysNotesLbl').style.display = 'table-cell';
					document.getElementById('endocrineSysNotes').innerHTML =  window.opener.document.getElementById("endocrineSysNotes").value;
				}
				
				if(window.opener.document.getElementById("medHistory")!=null && window.opener.document.getElementById("medHistory").value!=""){
					document.getElementById('medHistoryHdrRow').style.display = 'table-row';
					document.getElementById('medHistoryRow').style.display = 'table-row';
					document.getElementById('medHistory').innerHTML = window.opener.document.getElementById("medHistory").value;
				}
				
				if(window.opener.document.getElementById("medication")!=null && window.opener.document.getElementById("medication").value!=""){
					document.getElementById('medicationNotesHdrRow').style.display = 'table-row';
					document.getElementById('medicationRow').style.display = 'table-row';
					var x = window.opener.document.getElementById("medication");
					var comments = "";
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							comments +=  x.options[i].value+"</br>";
						}
					}
					document.getElementById('medication').innerHTML = comments;
				}
				if(window.opener.document.getElementById("medicationNotes")!=null && window.opener.document.getElementById("medicationNotes").value!=""){
					document.getElementById('medicationNotesLbl').style.display = 'table-cell';
					document.getElementById('medicationNotes').innerHTML =  window.opener.document.getElementById("medicationNotes").value;
				}
				
				if(window.opener.document.getElementById("prevAnesthetics")!=null && window.opener.document.getElementById("prevAnesthetics").value!=""){
					document.getElementById('prevAnestheticsHdrRow').style.display = 'table-row';
					document.getElementById('prevAnestheticsRow').style.display = 'table-row';
					var x = window.opener.document.getElementById("prevAnesthetics");
					var comments = "";
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							comments +=  x.options[i].value+"</br>";
						}
					}
					document.getElementById('prevAnesthetics').innerHTML = comments;
				}
				if(window.opener.document.getElementById("prevAnestheticsNotes")!=null && window.opener.document.getElementById("prevAnestheticsNotes").value!=""){
					document.getElementById('prevAnestheticsNotesLbl').style.display = 'table-cell';
					document.getElementById('prevAnestheticsNotes').innerHTML =  window.opener.document.getElementById("prevAnestheticsNotes").value;
				}
				
				if((window.opener.document.getElementById("cns")!=null && window.opener.document.getElementById("cns").value!="")||(window.opener.document.getElementById("cvs")!=null && window.opener.document.getElementById("cvs").value!="")){
					document.getElementById('cnsRow').style.display = 'table-row';
				}
				if(window.opener.document.getElementById("cns")!=null && window.opener.document.getElementById("cns").value!=""){
					document.getElementById('cnsLbl').style.display = 'table-cell';
					document.getElementById('cns').innerHTML =  window.opener.document.getElementById("cns").value;
				}
				if(window.opener.document.getElementById("cvs")!=null && window.opener.document.getElementById("cvs").value!=""){
					document.getElementById('cvsLbl').style.display = 'table-cell';
					document.getElementById('cvs').innerHTML =  window.opener.document.getElementById("cvs").value;
				}
				
				if((window.opener.document.getElementById("rs")!=null && window.opener.document.getElementById("rs").value!="")||(window.opener.document.getElementById("gi")!=null && window.opener.document.getElementById("gi").value!="")){
					document.getElementById('rsRow').style.display = 'table-row';
				}
				if(window.opener.document.getElementById("rs")!=null && window.opener.document.getElementById("rs").value!=""){
					document.getElementById('rsLbl').style.display = 'table-cell';
					document.getElementById('rs').innerHTML =  window.opener.document.getElementById("rs").value;
				}
				if(window.opener.document.getElementById("gi")!=null && window.opener.document.getElementById("gi").value!=""){
					document.getElementById('giLbl').style.display = 'table-cell';
					document.getElementById('gi').innerHTML =  window.opener.document.getElementById("gi").value;
				}
				
				if((window.opener.document.getElementById("gu")!=null && window.opener.document.getElementById("gu").value!="")||(window.opener.document.getElementById("endoSys")!=null && window.opener.document.getElementById("endoSys").value!="")){
					document.getElementById('guRow').style.display = 'table-row';
				}
				if(window.opener.document.getElementById("gu")!=null && window.opener.document.getElementById("gu").value!=""){
					document.getElementById('guLbl').style.display = 'table-cell';
					document.getElementById('gu').innerHTML =  window.opener.document.getElementById("gu").value;
				}
				if(window.opener.document.getElementById("endoSys")!=null && window.opener.document.getElementById("endoSys").value!=""){
					document.getElementById('endoSysLbl').style.display = 'table-cell';
					document.getElementById('endoSys').innerHTML =  window.opener.document.getElementById("endoSys").value;
				}
				if(window.opener.document.getElementById("others")!=null && window.opener.document.getElementById("others").value!=""){
					document.getElementById('othersRow').style.display = 'table-row';
					document.getElementById('othersLbl').style.display = 'table-cell';
					document.getElementById('others').innerHTML =  window.opener.document.getElementById("others").value;
				}
				
				if(window.opener.document.getElementById("airway")!=null && window.opener.document.getElementById("airway").value!=""){
					document.getElementById('preAirwayRow').style.display = 'table-row';
					var x = window.opener.document.getElementById("airway");
					var comments = "";
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							comments +=  x.options[i].value+"</br>";
						}
					}
					document.getElementById('preAirway').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("airwayNotes")!=null && window.opener.document.getElementById("airwayNotes").value!=""){
					document.getElementById('airwayNotesLbl').style.display = 'table-cell';
					document.getElementById('preAirwayNotes').innerHTML =  window.opener.document.getElementById("airwayNotes").value;
				}
				if(window.opener.document.getElementById("spine")!=null && window.opener.document.getElementById("spine").value!=""){
					document.getElementById('preSpineRow').style.display = 'table-row';
					var x = window.opener.document.getElementById("spine");
					var comments = "";
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							comments +=  x.options[i].value+"</br>";
						}
					}
					document.getElementById('preSpine').innerHTML = comments;
				}
				if(window.opener.document.getElementById("spineNotes")!=null && window.opener.document.getElementById("spineNotes").value!=""){
					document.getElementById('spineNotesLbl').style.display = 'table-cell';
					document.getElementById('preSpineNotes').innerHTML =  window.opener.document.getElementById("spineNotes").value;
				}
				if(window.opener.document.getElementById("cardiac")!=null && window.opener.document.getElementById("cardiac").value!=""){
					document.getElementById('cardiacRow').style.display = 'table-row';
					var x = window.opener.document.getElementById("cardiac");
					var comments = "";
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							comments +=  x.options[i].value+"</br>";
						}
					}
					document.getElementById('cardiac').innerHTML = comments;
				}
				if(window.opener.document.getElementById("cardiacNotes")!=null && window.opener.document.getElementById("cardiacNotes").value!=""){
					document.getElementById('cardiacNotesLbl').style.display = 'table-cell';
					document.getElementById('cardiacNotes').innerHTML =  window.opener.document.getElementById("cardiacNotes").value;
				}
				if(window.opener.document.getElementById("lungs")!=null && window.opener.document.getElementById("lungs").value!=""){
					document.getElementById('lungsRow').style.display = 'table-row';
					var x = window.opener.document.getElementById("lungs");
					var comments = "";
					for (var i = 0; i < x.options.length; i++) {
						if(x.options[i].selected ==true){
							comments +=  x.options[i].value+"</br>";
						}
					}
					document.getElementById('lungs').innerHTML = comments;
				}
				if(window.opener.document.getElementById("lungsNotes")!=null && window.opener.document.getElementById("lungsNotes").value!=""){
					document.getElementById('lungsNotesLbl').style.display = 'table-cell';
					document.getElementById('lungsNotes').innerHTML =  window.opener.document.getElementById("lungsNotes").value;
				}
				if(window.opener.document.getElementById("othersFindings")!=null && window.opener.document.getElementById("othersFindings").value!=""){
					document.getElementById('othersFindingsHdrRow').style.display = 'table-row';
					document.getElementById('othersFindingsRow').style.display = 'table-row';
					document.getElementById('othersFindings').innerHTML = window.opener.document.getElementById("othersFindings").value;
				}
				
				if(window.opener.document.getElementById("lab")!=null && window.opener.document.getElementById("lab").value!=""){
					document.getElementById('labRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("lab").value;
					document.getElementById('lab').innerHTML = comments;
				}
				if(window.opener.document.getElementById("radio")!=null && window.opener.document.getElementById("radio").value!=""){
					//document.getElementById('radioRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("radio").value;
					document.getElementById('radio').innerHTML = comments;
				}
				if(window.opener.document.getElementById("dept")!=null && window.opener.document.getElementById("dept").value!=""){
					document.getElementById('deptRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("dept").value;
					document.getElementById('dept').innerHTML = comments;
				}
				if(window.opener.document.getElementById("treatment")!=null && window.opener.document.getElementById("treatment").value!=""){
					//document.getElementById('treatmentRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("treatment").value;
					document.getElementById('treatment').innerHTML = comments;
				}
				if(window.opener.document.getElementById("ptAdvise").checked){
					document.getElementById('ptAdvise').checked = true;
				}
				if(window.opener.document.getElementById("abts").checked){
					document.getElementById('abts').checked = true;
				}
				if(window.opener.document.getElementById("th").checked){
					document.getElementById('th').checked = true;
				}
				if(window.opener.document.getElementById("tc").checked){
					document.getElementById('tc').checked = true;
				}
				if(window.opener.document.getElementById("units")!=null && window.opener.document.getElementById("units").value!=""){
					document.getElementById('unitsRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("units").value;
					document.getElementById('units').innerHTML = comments;
				}
				if(window.opener.document.getElementById("preMed")!=null && window.opener.document.getElementById("preMed").value!=""){
					document.getElementById('preMedRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("preMed").value;
					document.getElementById('preMed').innerHTML = comments;
				}
				if(window.opener.document.getElementById("npoStatus")!=null && window.opener.document.getElementById("npoStatus").value!=""){
					document.getElementById('npoStatusRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("npoStatus").value;
					document.getElementById('npoStatus').innerHTML = comments;
				}
				if(window.opener.document.getElementById("otherOrder")!=null && window.opener.document.getElementById("otherOrder").value!=""){
					document.getElementById('otherOrderRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("otherOrder").value;
					document.getElementById('otherOrder').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("general").checked){
					document.getElementById('general').checked = true;
				}
				if(window.opener.document.getElementById("regional").checked){
					document.getElementById('regional').checked = true;
				}
				if(window.opener.document.getElementById("mac").checked){
					document.getElementById('mac').checked = true;
				}
				if(window.opener.document.getElementById("spinal").checked){
					document.getElementById('spinal').checked = true;
				}
				if(window.opener.document.getElementById("epidural").checked){
					document.getElementById('epidural').checked = true;
				}
				if(window.opener.document.getElementById("local").checked){
					document.getElementById('local').checked = true;
				}
				if(window.opener.document.getElementById("pnb").checked){
					document.getElementById('pnb').checked = true;
				}
				if(window.opener.document.getElementById("othersAnesthesia").checked){
					document.getElementById('othersAnesthesia').checked = true;
				}
				if(window.opener.document.getElementById("specify")!=null && window.opener.document.getElementById("specify").value!=""){
					document.getElementById('specify').innerHTML = window.opener.document.getElementById("specify").value;
				}
				
				if(window.opener.document.getElementById("i").checked){
					document.getElementById('i').checked = true;
				}
				if(window.opener.document.getElementById("ii").checked){
					document.getElementById('ii').checked = true;
				}
				if(window.opener.document.getElementById("iii").checked){
					document.getElementById('iii').checked = true;
				}
				if(window.opener.document.getElementById("iv").checked){
					document.getElementById('iv').checked = true;
				}
				if(window.opener.document.getElementById("v").checked){
					document.getElementById('v').checked = true;
				}
				if(window.opener.document.getElementById("6E").checked){
					document.getElementById('6E').checked = true;
				}
				if(window.opener.document.getElementById("ventilate").checked){
					document.getElementById('ventilate').checked = true;
				}
				if(window.opener.document.getElementById("ansPlan").checked){
					document.getElementById('ansPlan').checked = true;
				}
				if(window.opener.document.getElementById("risk").checked){
					document.getElementById('risk').checked = true;
				}
				if(window.opener.document.getElementById("allQues").checked){
					document.getElementById('allQues').checked = true;
				}
				if(window.opener.document.getElementById("invasive").checked){
					document.getElementById('invasive').checked = true;
				}
				if(window.opener.document.getElementById("htn").checked){
					document.getElementById('htn').checked = true;
				}
				if(window.opener.document.getElementById("dm").checked){
					document.getElementById('dm').checked = true;
				}
				if(window.opener.document.getElementById("cad").checked){
					document.getElementById('cad').checked = true;
				}
				if(window.opener.document.getElementById("asthma").checked){
					document.getElementById('asthma').checked = true;
				}
				if(window.opener.document.getElementById("epilepsy").checked){
					document.getElementById('epilepsy').checked = true;
				}
				if(window.opener.document.getElementById("cva").checked){
					document.getElementById('cva').checked = true;
				}
				if(window.opener.document.getElementById("yes1").checked){
					document.getElementById('yes1').checked = true;
				}
				else{
					document.getElementById('no1').checked = true;
				}
				if(window.opener.document.getElementById("yes2").checked){
					document.getElementById('yes2').checked = true;
				}
				else{
					document.getElementById('no2').checked = true;
				}
				if(window.opener.document.getElementById("yes3").checked){
					document.getElementById('yes3').checked = true;
				}
				else{
					document.getElementById('no3').checked = true;
				}
				if(window.opener.document.getElementById("yes4").checked){
					document.getElementById('yes4').checked = true;
				}
				else{
					document.getElementById('no4').checked = true;
				}
				if(window.opener.document.getElementById("a").checked){
					document.getElementById('a').checked = true;
				}
				else if(window.opener.document.getElementById("b").checked){
					document.getElementById('b').checked = true;
				}
				else if(window.opener.document.getElementById("c").checked){
					document.getElementById('c').checked=true;
				}
				if(window.opener.document.getElementById("yes5").checked){
					document.getElementById('yes5').checked = true;
				}
				else{
					document.getElementById('no5').checked = true;
				}
				if(window.opener.document.getElementById("yes6").checked){
					document.getElementById('yes6').checked = true;
				}
				else{
					document.getElementById('no6').checked = true;
				}
				if(window.opener.document.getElementById("telugu").checked){
					document.getElementById('telugu').checked = true;
				}
				if(window.opener.document.getElementById("english").checked){
					document.getElementById('english').checked = true;
				}
				if(window.opener.document.getElementById("wtloss")!=null && window.opener.document.getElementById("wtloss").value!=""){
					document.getElementById('wtlossRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("wtloss").value;
					document.getElementById('wtloss').innerHTML = comments;
				}
				if(window.opener.document.getElementById("months")!=null && window.opener.document.getElementById("months").value!=""){
					document.getElementById('wtlossRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("months").value;
					document.getElementById('months').innerHTML = comments;
				}
				if(window.opener.document.getElementById("ecogStatus")!=null && window.opener.document.getElementById("ecogStatus").value!=""){
					document.getElementById('Airwayfindings').style.display = 'table-cell';
					document.getElementById('ecogStatusRow1').innerHTML =  window.opener.document.getElementById("ecogStatus").value;
				}
					if(window.opener.document.getElementById("airwayNotes")!=null && window.opener.document.getElementById("airwayNotes").value!=""){
					document.getElementById('Airwayfindings').style.display = 'table-cell';
					document.getElementById('airwayFindingsRow1').innerHTML =  window.opener.document.getElementById("airwayNotes").value;
				}
				if(window.opener.document.getElementById("risks")!=null && window.opener.document.getElementById("risks").value!=""){
					document.getElementById('risk1').innerHTML =  window.opener.document.getElementById("risks").value;
				}
				if(window.opener.document.getElementById("investigations")!=null && window.opener.document.getElementById("investigations").value!=""){
					document.getElementById('RBS1').style.display = 'table-cell';
					document.getElementById('investigation').innerHTML =  window.opener.document.getElementById("investigations").value;
				}
				
				if((window.opener.document.getElementById("problems")!=null && window.opener.document.getElementById("problems").value!="")||(window.opener.document.getElementById("advice")!=null && window.opener.document.getElementById("advice").value!="")){
					//document.getElementById('specificRow').style.display = 'table-row';
				}
				if(window.opener.document.getElementById("problems")!=null && window.opener.document.getElementById("problems").value!=""){
					document.getElementById('problemsLbl').style.display = 'table-cell';
					document.getElementById('problems').innerHTML =  window.opener.document.getElementById("problems").value;
				}
				if(window.opener.document.getElementById("advice")!=null && window.opener.document.getElementById("advice").value!=""){
					document.getElementById('adviceLbl').style.display = 'table-cell';
					document.getElementById('advice').innerHTML =  window.opener.document.getElementById("advice").value;
				}
				if(window.opener.document.getElementById("risksExp")!=null && window.opener.document.getElementById("risksExp").value!=""){
				document.getElementById('riskExp').innerHTML =  window.opener.document.getElementById("risksExp").value;
				} 
				if(window.opener.document.getElementById("anaesthesia")!=null && window.opener.document.getElementById("anaesthesia").value!=""){
					var comments = window.opener.document.getElementById("anaesthesia").value;
					document.getElementById('anaesthesia').innerHTML = comments;
				}
				if(window.opener.document.getElementById("toDate")!=null && window.opener.document.getElementById("toDate").value!=""){
					var comments = window.opener.document.getElementById("toDate").value;
					document.getElementById('date').innerHTML = comments;
				}
				if(window.opener.document.getElementById("startTime")!=null && window.opener.document.getElementById("startTime").value!=""){
					document.getElementById('dateRow').style.display = 'table-row';
					document.getElementById('time').innerHTML  = window.opener.document.getElementById("startTime").value;
					}
				if(window.opener.document.getElementById("doctorname")!=null && window.opener.document.getElementById("doctorname").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("doctorname").value;
					document.getElementById('doctorname').innerHTML = comments;
				}
				if(window.opener.document.getElementById("inr")!=null && window.opener.document.getElementById("inr").value!=""){
					//document.getElementById('inr').style.display = 'table-row';
					var comments = window.opener.document.getElementById("inr").value;
					document.getElementById('inr').innerHTML = comments;
				}
				if(window.opener.document.getElementById("ptt")!=null && window.opener.document.getElementById("ptt").value!=""){
				//	document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("ptt").value;
					document.getElementById('ptt').innerHTML = comments;
				}
				if(window.opener.document.getElementById("hb")!=null && window.opener.document.getElementById("hb").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("hb").value;
					document.getElementById('hb').innerHTML = comments;
				}
				if(window.opener.document.getElementById("specificInevestigation")!=null && window.opener.document.getElementById("specificInevestigation").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("specificInevestigation").value;
					document.getElementById('specificInevestigation').innerHTML = comments;
				}
				if(window.opener.document.getElementById("wbc")!=null && window.opener.document.getElementById("wbc").value!=""){
				//	document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("wbc").value;
					document.getElementById('wbc').innerHTML = comments;
				}
				if(window.opener.document.getElementById("platelets")!=null && window.opener.document.getElementById("platelets").value!=""){
				//	document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("platelets").value;
					document.getElementById('platelets').innerHTML = comments;
				}
				if(window.opener.document.getElementById("bloodgroup")!=null && window.opener.document.getElementById("bloodgroup").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("bloodgroup").value;
					document.getElementById('bloodgroup').innerHTML = comments;
				}
				if(window.opener.document.getElementById("cue")!=null && window.opener.document.getElementById("cue").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("cue").value;
					document.getElementById('cue').innerHTML = comments;
				}
				if(window.opener.document.getElementById("bloodurea")!=null && window.opener.document.getElementById("bloodurea").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("bloodurea").value;
					document.getElementById('bloodurea').innerHTML = comments;
				}
				if(window.opener.document.getElementById("serumcreatinine")!=null && window.opener.document.getElementById("serumcreatinine").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("serumcreatinine").value;
					document.getElementById('serumcreatinine').innerHTML = comments;
				}
				if(window.opener.document.getElementById("serumelectrolytes")!=null && window.opener.document.getElementById("serumelectrolytes").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("serumelectrolytes").value;
					document.getElementById('serumelectrolytes').innerHTML = comments;
				}
				if(window.opener.document.getElementById("hbsag")!=null && window.opener.document.getElementById("hbsag").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("hbsag").value;
					document.getElementById('hbsag').innerHTML = comments;
				}
				if(window.opener.document.getElementById("hiv")!=null && window.opener.document.getElementById("hiv").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("hiv").value;
					document.getElementById('hiv').innerHTML = comments;
				}
				if(window.opener.document.getElementById("hcv")!=null && window.opener.document.getElementById("hcv").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("hcv").value;
					document.getElementById('hcv').innerHTML = comments;
				}
				if(window.opener.document.getElementById("xraychest")!=null && window.opener.document.getElementById("xraychest").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("xraychest").value;
					document.getElementById('xraychest').innerHTML = comments;
				}
				if(window.opener.document.getElementById("ecg")!=null && window.opener.document.getElementById("ecg").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("ecg").value;
					document.getElementById('ecg').innerHTML = comments;
				}
				if(window.opener.document.getElementById("echo")!=null && window.opener.document.getElementById("echo").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("echo").value;
					document.getElementById('echo').innerHTML = comments;
				}
				if(window.opener.document.getElementById("lft")!=null && window.opener.document.getElementById("lft").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("lft").value;
					document.getElementById('lft').innerHTML = comments;
				}
				if(window.opener.document.getElementById("tsh")!=null && window.opener.document.getElementById("tsh").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("tsh").value;
					document.getElementById('tsh').innerHTML = comments;
				}
				
				if(window.opener.document.getElementById("doctorsignature")!=null && window.opener.document.getElementById("doctorsignature").value!=""){
					//document.getElementById('doctorRow').style.display = 'table-row';
					var comments = window.opener.document.getElementById("doctorsignature").value;
					document.getElementById('doctorsignature').innerHTML = comments;
				}
				if(window.opener.document.getElementById("comments")!=null && window.opener.document.getElementById("comments").value!=""){
					document.getElementById('commentsHdrRow').style.display = 'table-row';
					document.getElementById('commentsRow1').style.display = 'table-row';
					var comments = window.opener.document.getElementById("comments").value;
					document.getElementById('preAnesthesiaComments').innerHTML = comments;
				}
				
				document.getElementById('preAnesthesiaGenBy').innerHTML = genBy;
				document.getElementById('preAnesthesiaGenDate').innerHTML = genDate;
			}
			
			window.print();
		}	
		
	</script>
	</body>
</html> 