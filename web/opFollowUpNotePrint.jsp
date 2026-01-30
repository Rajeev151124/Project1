<%@ page import="com.cgsl.neura.utility.*" %>
<%Utility util = Utility.getInstance();%>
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
	.logoTD{
		/*position: absolute;*/
		width: 150px;
		height: 55px;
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
            <div id="wrapper1">
				<form>				    
					<table  style="border:0px solid #000;" width="100%" >
						<thead  align="left" style="display: table-header-group">
							<tr>
								<th width="100%" colspan="3">
									<table width="100%">
										<tr>
											<td width="10%" class="logoTD">
												<div align="left" id="innerOpdDiv">
										<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  style="margin: 5px;"/></td>					
										</tr>
									</table>
									<table style="border:2px solid #000; font-size:13px margin-bottom:10px;" width="100%" border="0" cellspacing="0" cellpadding="4" >
										<tr class="break">
											<td width="19%" ><b>Patient ID</b></td>
											<td width="4%" >:</td>
											<td><label id="patientId">-</label></td>
											<td width="19%" ><b>Patient Name</b></td>
											<td width="4%" >:</td>
											<td><label id="patientName">-</label></td>
										</tr>
										<tr class="break">	
											<td><b>Age</b></td>
											<td>:</td>
											<td><label id="age">-</label></td>
											<td><b>Gender</b></td>
											<td>:</td>
											<td><label id="gender">-</label></td>
										</tr>
										<tr class="break">	
											<td><b>Encounter ID</b></td>
											<td>:</td>
											<td><label id="episodeId">-</label></td>
											<td><b>Encounter Type</b></td>
											<td>:</td>
											<td><label id="episodeType"></label></td>
										</tr>
										<tr class="break">	
											<td><b>Speciality</b></td>
											<td>:</td>
											<td><label id="speciality"></b></label></td>
											<!-- <td><b>Attending Physician</b></td> -->
											<td><strong><label id="attendingDoctorLbl">Attending Physician</label></strong></td>
											<td>:</td>
											<td><label style="text-transform: uppercase;" id="attndDoc"></label></td>
										</tr>
										<tr class="break">	
											<td><b>Visit Date</b></td>
											<td>:</td>
											<td><label id="admissionDate">-</label></td>
											<!-- <td><strong><label id="dischargeDateTilte">Discharge Date</label></strong></td>
											<td id="dischargeDateColaon" >:</td>
											<td><label id="dischargeDate"></label></td> -->
										</tr>
									</table>
								</th>
							</tr>
						</thead>
						
						<tbody >
							<tr>
								<td colSpan="3" ><center><b><h3>OP Follow UP Note</h3></b></center></td>
							</tr>
							<tr style="display:none" id="patientsConditionRow" class="break">
								<td width="25%"><b>Patients Condition</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td width="65%"><div id="patientsCondition" style="white-space: pre-line" ></div></td>
							</tr>
							
							 <tr style="display:none" id="pr1Row" class="break">
								<td width="25%"><b>Past Medical History	</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td width="65%"><div id="pr1" style="white-space: pre-line" ></div></td>
							</tr>
							
							<tr style="display:none" id="pr111Row" class="break">
								<td width="25%"><b>Past Surgical History</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td width="65%"><div id="pr111" style="white-space: pre-line" ></div></td>
							</tr>
							
							<tr style="display:none" id="physicalExaminationRow" class="break" >
								<td colSpan="3" ><b><h3>Physical Examination</h3></b></td>
							</tr>
							
							<tr style="display:none" id="generalExaminationRow" class="break">
								<td width="25%" valign="top"><b>General Examination</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td width="65%"><div id="generalExamination" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="headAndNeckRow" class="break">
								<td width="28%" valign="top"><b>Head & Neck</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="headAndNeck" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="eyesRow" class="break">
								<td width="28%" valign="top"><b>Eyes</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="eyes" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="entRow" class="break">
								<td width="28%" valign="top"><b>ENT</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="ent" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="lungsRow" class="break">
								<td width="28%" valign="top" ><b>Lungs</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="lungs" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="heartRow" class="break" >
								<td width="28%" valign="top"><b>Heart</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="heart" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="abdomenRow" class="break">
								<td width="28%" valign="top" ><b>Abdomen</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="abdomen" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="rectalRow" class="break">
								<td width="28%" valign="top" ><b>Rectal</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="rectal" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="pelvisRow" class="break">
								<td width="28%" valign="top" ><b>Pelvis</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="pelvis" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="extremitiesRow" class="break" >
								<td width="28%"  valign="top" ><b>Extremities</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="extremities" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="neurologicalRow" class="break">
								<td width="28%" valign="top" ><b>Neurological</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="neurological" style="white-space: pre-line" ></div></td>
							</tr>
							
							<tr style="display:none" id="vitalParametersRow" class="break" >
								<td colSpan="3" ><b><h3>Vital Parameters</h3></b></td>
							</tr>
							
							<tr style="display:none" id="tempRow" class="break">
								<td width="28%" valign="top" ><b>Temp</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="temp" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="prRow" class="break" >
								<td width="28%" valign="top" ><b>PR</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="pr" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="rrRow" class="break" >
								<td width="28%"  valign="top" ><b>RR</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="rr" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="bpRow" class="break" >
								<td width="28%" valign="top" ><b>BP</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="bp" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="weightRow" class="break">
								<td width="28%" valign="top" ><b>Weight</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="weight" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="heightRow" class="break">
								<td width="28%" valign="top" ><b>Height</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="height" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="bmiRow" class="break" >
								<td width="28%" valign="top" ><b>BMI</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="bmi" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="spo2Row" class="break" >
								<td width="28%" valign="top" ><b>SPO2</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="spo2" style="white-space: pre-line" ></div></td>
							</tr>
							
							<tr style="display:none" id="planOfCareRow" class="break" >
								<td colSpan="3" ><b><h3>Plan of Care</h3></b></td>
							</tr>
							
							<tr style="display:none" id="laboratoryRow" class="break">
								<td width="28%" valign="top" ><b>Laboratory</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="laboratory" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="radiologyRow" class="break" >
								<td width="28%" valign="top" ><b>Radiology</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="radiology" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="recommendationsRow" class="break" >
								<td width="28%" valign="top" ><b>Recommendations</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="recommendations" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="othersRow" class="break" >
								<td width="28%"  valign="top" ><b>Others</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="others" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="impressionRow" class="break" >
								<td width="28%" valign="top" ><b>Impression</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="impression" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="prevInvestigationsRow" class="break">
								<td width="28%" valign="top" ><b>Previous Investigations (External)</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="prevInvestigations" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="medicationsRow" class="break">
								<td width="28%" valign="top" ><b>Medications</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="medications" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="followUpAdviceRow" class="break" >
								<td width="28%" valign="top" ><b>Follow Up Advice</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="followUpAdvice" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="remarksRow" class="break" >
								<td width="28%" valign="top" ><b>Remarks</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="remarks" style="white-space: pre-line" ></div></td>
							</tr>
							
							 <tr style="display:none" id="dateFollowUP" class="break" >
								<td width="28%" valign="top" ><b>Date</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="date1" style="white-space: pre-line" ></div></td>
							</tr>
							<!-- <tr style="display:none" id="followUpDateRow" class="break" >
								<td colSpan="3" ><b><h3>Follow up Date</h3></b></td>
							</tr>
							<tr style="display:none" id="date1Row" class="break" >
								<td width="28%" valign="top" ><b>Date</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="date1" style="white-space: pre-line" ></div></td>
							</tr> -->
							<tr id="appRow">
								<td colSpan="3">
									<table width="100%">
										<tr>
											<td valign="top">
												<fieldset class="step"> <legend>Follow Up Date</legend> </fieldset>
											</td>
										</tr>
										<tr>
											<td>
												<table id ="appTable" style="border-spacing: 0px;" width="100%">
												</table>
											</td>
										</tr>
									</table>
								</td>
							</tr>
							<tr id="nextAppRow">
								<td colSpan="3">
									<table width="100%">
										<tr>
											<td valign="top" width="25%">
												<fieldset class="step"> <legend>Next Appointment Date</legend> </fieldset>
											</td>
											<td width="2%" valign="top" ><b>:</b></td>
											<td width="73%">
												<label id ="nextAppointmentDate" style=" font-size:13px;"></label>
											</td>
										</tr>
									</table>
								</td>
							</tr>
							
							<tr><td align='right' colspan='3'><hr><b><div id="generatedBy" style="white-space: pre-line" ></div></b>&nbsp;&nbsp;&nbsp;<i><div id="generatedDate" style="white-space: pre-line" ></div></i></td></tr>
							
							 <tr style="display:none" id="addendumNotesRow" class="break">
								<td width="28%" valign="top" ><b>Addendum Note</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="addendumNotes" style="white-space: pre-line" ></div></td>
							</tr> 
							<tr style="display:none" id="addendumByRow"><td align='right' colspan='3'><hr><b><div id="addendumBy" style="white-space: pre-line" ></div></b>&nbsp;&nbsp;&nbsp;<i><div id="addendumDate" style="white-space: pre-line" ></div></i></td></tr>
							
						</tbody>
						<tfoot>
							<tr><td width="100%" colspan="3">
							<table width="100%"><tr><td><img src="images/chlstamp.jpeg" height="auto" width="90px" align="right"  style="margin: 5px;"/></table></tr></td>
							</td></tr>
						</tfoot>
					</table>
				</form>
			</div>
		</div>
		<script type="text/javascript">
			var appointmentCount=0;
			var nextAppointmentCount=0;
			function addRowToAppTable(k){
				var tbl = document.getElementById('appTable');
				if(appointmentCount==0){
					var row1 = tbl.insertRow(0);
					$(row1).addClass('prntHder');
					var cell1 = row1.insertCell(0);
					var textNode1 = document.createTextNode('ScheduleID');
					cell1.appendChild(textNode1);
					var cell2 = row1.insertCell(1);
					var textNode2 = document.createTextNode('PatientId');
					cell2.appendChild(textNode2);
					var cell3 = row1.insertCell(2);
					var textNode3 = document.createTextNode('Schedule Date');
					cell3.appendChild(textNode3);
					var cell4 = row1.insertCell(3);
					var textNode4 = document.createTextNode('From Time');
					cell4.appendChild(textNode4);
					var cell5 = row1.insertCell(4);
					var textNode5 = document.createTextNode('To Time');
					cell5.appendChild(textNode5);
					var cell6 = row1.insertCell(5);
					var textNode6 = document.createTextNode('Doctor Name');
					cell6.appendChild(textNode6);
					appointmentCount=1;
				}
				var row = tbl.insertRow(appointmentCount);
				$(row).addClass('prntNml');
				
				var cell1 = row.insertCell(0);
				var textNode = document.createTextNode(window.opener.document.getElementById('schPP'+k).innerHTML);
				cell1.appendChild(textNode);
				
				var cell2 = row.insertCell(1);
				var textNode = document.createTextNode(window.opener.document.getElementById('patPP'+k).innerHTML);
				cell2.appendChild(textNode);
				
				var cell2 = row.insertCell(2);
				var textNode = document.createTextNode(window.opener.document.getElementById('scdatePP'+k).innerHTML);
				cell2.appendChild(textNode);
				
				var cell2 = row.insertCell(3);
				var textNode = document.createTextNode(window.opener.document.getElementById('scfrtimePP'+k).innerHTML);
				cell2.appendChild(textNode);
				
				var cell2 = row.insertCell(4);
				var textNode = document.createTextNode(window.opener.document.getElementById('sctotimePP'+k).innerHTML);
				cell2.appendChild(textNode);
				
				var cell2 = row.insertCell(5);
				var textNode = document.createTextNode(window.opener.document.getElementById('docPP'+k).innerHTML);
				cell2.appendChild(textNode);
				
				
				appointmentCount=appointmentCount+1;
			}
			function onLoad(){	
				document.getElementById('patientId').innerHTML = window.opener.document.getElementById('patientID').value;
				document.getElementById('episodeId').innerHTML = window.opener.document.getElementById('episodeID').value;
				document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patNamePP').value;
				document.getElementById('age').innerHTML = window.opener.document.getElementById('patAgePP').value;
				document.getElementById('gender').innerHTML = window.opener.document.getElementById('patGenderPP').value;
				document.getElementById('episodeType').innerHTML = window.opener.document.getElementById('encounterTypePP').value;
				document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('patAttndDocPP').value;
				document.getElementById('speciality').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
				
				document.getElementById('admissionDate').innerHTML = window.opener.document.getElementById('dateOfAdmissionPP').value;
				//document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDatePP').value;
				
				
				var windTatId	=	'<%=request.getParameter("opdTatID")%>';
				if(windTatId!=""){
					$.ajax({
						type: "get",
						url: "clinicalRecordAjaxAction.do?dispatch=getSignOffTime&episodeId="+document.getElementById('episodeId').innerHTML+"&tatId="+windTatId,
						dataType:"json",
						success: function(data){
							if(data.doctorDetails.length){
								$.each(data.doctorDetails, function(i,data){
									if(data.tatDoctorFullName!=""){
										document.getElementById('attendingDoctorLbl').innerHTML =	'Consulting Doctor';
										document.getElementById('attndDoc').innerHTML = data.tatDoctorFullName;
										document.getElementById('speciality').innerHTML = data.tatDocDeptDesc;
									}
								});
							}
						}
					});	
				}
				
				if(window.opener.document.getElementById('patientsCondition')!=null && window.opener.document.getElementById('patientsCondition').value!=""){
					document.getElementById('patientsConditionRow').style.display = 'table-row';
					document.getElementById('patientsCondition').innerHTML = window.opener.document.getElementById('patientsCondition').value;
				}
				
				if(window.opener.document.getElementById('pr1')!=null && window.opener.document.getElementById('pr1').value!=""){
					document.getElementById('pr1Row').style.display = 'table-row';
					document.getElementById('pr1').innerHTML = window.opener.document.getElementById('pr1').value;
				}
				if(window.opener.document.getElementById('pr111')!=null && window.opener.document.getElementById('pr111').value!=""){
					document.getElementById('pr111Row').style.display = 'table-row';
					document.getElementById('pr111').innerHTML = window.opener.document.getElementById('pr111').value;
				}
				var physicalExamination = "";
				if(window.opener.document.getElementById('generalExamination')!=null && window.opener.document.getElementById('generalExamination').value!=""){
					document.getElementById('generalExaminationRow').style.display = 'table-row';
					document.getElementById('generalExamination').innerHTML = window.opener.document.getElementById('generalExamination').value;
					physicalExamination = "true";
				}
				if(window.opener.document.getElementById('headAndNeck')!=null && window.opener.document.getElementById('headAndNeck').value!=""){
					document.getElementById('headAndNeckRow').style.display = 'table-row';
					document.getElementById('headAndNeck').innerHTML = window.opener.document.getElementById('headAndNeck').value;
					physicalExamination = "true";
				}
				if(window.opener.document.getElementById('eyes')!=null && window.opener.document.getElementById('eyes').value!=""){
					document.getElementById('eyesRow').style.display = 'table-row';
					document.getElementById('eyes').innerHTML = window.opener.document.getElementById('eyes').value;
					physicalExamination = "true";
				}
				if(window.opener.document.getElementById('ent')!=null && window.opener.document.getElementById('ent').value!=""){
					document.getElementById('entRow').style.display = 'table-row';
					document.getElementById('ent').innerHTML = window.opener.document.getElementById('ent').value;
					physicalExamination = "true";
				}
				if(window.opener.document.getElementById('lungs')!=null && window.opener.document.getElementById('lungs').value!=""){
					document.getElementById('lungsRow').style.display = 'table-row';
					document.getElementById('lungs').innerHTML = window.opener.document.getElementById('lungs').value;
					physicalExamination = "true";
				}
				if(window.opener.document.getElementById('heart')!=null && window.opener.document.getElementById('heart').value!=""){
					document.getElementById('heartRow').style.display = 'table-row';
					document.getElementById('heart').innerHTML = window.opener.document.getElementById('heart').value;
					physicalExamination = "true";
				}
				if(window.opener.document.getElementById('abdomen')!=null && window.opener.document.getElementById('abdomen').value!=""){
					document.getElementById('abdomenRow').style.display = 'table-row';
					document.getElementById('abdomen').innerHTML = window.opener.document.getElementById('abdomen').value;
					physicalExamination = "true";
				}
				if(window.opener.document.getElementById('rectal')!=null && window.opener.document.getElementById('rectal').value!=""){
					document.getElementById('rectalRow').style.display = 'table-row';
					document.getElementById('rectal').innerHTML = window.opener.document.getElementById('rectal').value;
					physicalExamination = "true";
				}
				if(window.opener.document.getElementById('pelvis')!=null && window.opener.document.getElementById('pelvis').value!=""){
					document.getElementById('pelvisRow').style.display = 'table-row';
					document.getElementById('pelvis').innerHTML = window.opener.document.getElementById('pelvis').value;
					physicalExamination = "true";
				}
				if(window.opener.document.getElementById('extremities')!=null && window.opener.document.getElementById('extremities').value!=""){
					document.getElementById('extremitiesRow').style.display = 'table-row';
					document.getElementById('extremities').innerHTML = window.opener.document.getElementById('extremities').value;
					physicalExamination = "true";
				}
				if(window.opener.document.getElementById('neurological')!=null && window.opener.document.getElementById('neurological').value!=""){
					document.getElementById('neurologicalRow').style.display = 'table-row';
					document.getElementById('neurological').innerHTML = window.opener.document.getElementById('neurological').value;
					physicalExamination = "true";
				}
				if(physicalExamination=="true"){
					document.getElementById('physicalExaminationRow').style.display = 'table-row';
				}
				//Vitals
				var vitals="";
				if(window.opener.document.getElementById('temp')!=null && window.opener.document.getElementById('temp').value!=""){
					document.getElementById('tempRow').style.display = 'table-row';
					document.getElementById('temp').innerHTML = window.opener.document.getElementById('temp').value;
					vitals = "true";
				}
				if(window.opener.document.getElementById('pr')!=null && window.opener.document.getElementById('pr').value!=""){
					document.getElementById('prRow').style.display = 'table-row';
					document.getElementById('pr').innerHTML = window.opener.document.getElementById('pr').value;
					vitals = "true";
				}
				if(window.opener.document.getElementById('rr')!=null && window.opener.document.getElementById('rr').value!=""){
					document.getElementById('rrRow').style.display = 'table-row';
					document.getElementById('rr').innerHTML = window.opener.document.getElementById('rr').value;
					vitals = "true";
				}
				if(window.opener.document.getElementById('bp')!=null && window.opener.document.getElementById('bp').value!=""){
					document.getElementById('bpRow').style.display = 'table-row';
					document.getElementById('bp').innerHTML = window.opener.document.getElementById('bp').value;
					vitals = "true";
				}
				if(window.opener.document.getElementById('weight')!=null && window.opener.document.getElementById('weight').value!=""){
					document.getElementById('weightRow').style.display = 'table-row';
					document.getElementById('weight').innerHTML = window.opener.document.getElementById('weight').value;
					vitals = "true";
				}
				if(window.opener.document.getElementById('height')!=null && window.opener.document.getElementById('height').value!=""){
					document.getElementById('heightRow').style.display = 'table-row';
					document.getElementById('height').innerHTML = window.opener.document.getElementById('height').value;
					vitals = "true";
				}
				if(window.opener.document.getElementById('bmi')!=null && window.opener.document.getElementById('bmi').value!=""){
					document.getElementById('bmiRow').style.display = 'table-row';
					document.getElementById('bmi').innerHTML = window.opener.document.getElementById('bmi').value;
					vitals = "true";
				}
				if(window.opener.document.getElementById('spo2')!=null && window.opener.document.getElementById('spo2').value!=""){
					document.getElementById('spo2Row').style.display = 'table-row';
					document.getElementById('spo2').innerHTML = window.opener.document.getElementById('spo2').value;
					vitals = "true";
				}
				if(vitals=="true"){
					document.getElementById('vitalParametersRow').style.display = 'table-row';
				}
				//Plan Of Care
				var planOfCare = "";
				if(window.opener.document.getElementById('laboratory')!=null && window.opener.document.getElementById('laboratory').value!=""){
					document.getElementById('laboratoryRow').style.display = 'table-row';
					document.getElementById('laboratory').innerHTML = window.opener.document.getElementById('laboratory').value;
					planOfCare = "true";
				}
				if(window.opener.document.getElementById('radiology')!=null && window.opener.document.getElementById('radiology').value!=""){
					document.getElementById('radiologyRow').style.display = 'table-row';
					document.getElementById('radiology').innerHTML = window.opener.document.getElementById('radiology').value;
					planOfCare = "true";
				}
				if(window.opener.document.getElementById('recommendations')!=null && window.opener.document.getElementById('recommendations').value!=""){
					document.getElementById('recommendationsRow').style.display = 'table-row';
					document.getElementById('recommendations').innerHTML = window.opener.document.getElementById('recommendations').value;
					planOfCare = "true";
				}
				if(window.opener.document.getElementById('others')!=null && window.opener.document.getElementById('others').value!=""){
					document.getElementById('othersRow').style.display = 'table-row';
					document.getElementById('others').innerHTML = window.opener.document.getElementById('others').value;
					planOfCare = "true";
				}
				if(window.opener.document.getElementById('impression')!=null && window.opener.document.getElementById('impression').value!=""){
					document.getElementById('impressionRow').style.display = 'table-row';
					document.getElementById('impression').innerHTML = window.opener.document.getElementById('impression').value;
					planOfCare = "true";
				}
				if(window.opener.document.getElementById('prevInvestigations')!=null && window.opener.document.getElementById('prevInvestigations').value!=""){
					document.getElementById('prevInvestigationsRow').style.display = 'table-row';
					document.getElementById('prevInvestigations').innerHTML = window.opener.document.getElementById('prevInvestigations').value;
					planOfCare = "true";
				}
				if(window.opener.document.getElementById('medications')!=null && window.opener.document.getElementById('medications').value!=""){
					document.getElementById('medicationsRow').style.display = 'table-row';
					document.getElementById('medications').innerHTML = window.opener.document.getElementById('medications').value;
					planOfCare = "true";
				}
				if(window.opener.document.getElementById('followUpAdvice')!=null && window.opener.document.getElementById('followUpAdvice').value!=""){
					document.getElementById('followUpAdviceRow').style.display = 'table-row';
					document.getElementById('followUpAdvice').innerHTML = window.opener.document.getElementById('followUpAdvice').value;
					planOfCare = "true";
				}
				if(window.opener.document.getElementById(remarks)!=null && window.opener.document.getElementById('remarks').value!=""){
					document.getElementById('remarksRow').style.display = 'table-row';
					document.getElementById('remarks').innerHTML = window.opener.document.getElementById('remarks').value;
					planOfCare = "true";
				}
				if(window.opener.document.getElementById('date1')!=null && window.opener.document.getElementById('date1').value!=""){
					document.getElementById('dateFollowUP').style.display = 'table-row';
					document.getElementById('date1').innerHTML = window.opener.document.getElementById('date1').value;
					planOfCare = "true";
				}
				
				if(planOfCare=="true"){
					document.getElementById('planOfCareRow').style.display = 'table-row';
				}
				/*if(window.opener.document.getElementById('date1')!=null && window.opener.document.getElementById('date1').value!=""){
					document.getElementById('date1Row').style.display = 'table-row';
					document.getElementById('followUpDateRow').style.display = 'table-row';
					document.getElementById('date1').innerHTML = window.opener.document.getElementById('date1').value;
				}*/
				//Next Appointments
				var appreflength=window.opener.document.getElementById('appointmentTableLengthPP').value;
				for(var k=1;k<=appreflength;k++){
					if(window.opener.document.getElementById('nextappPP'+k).checked){
						addRowToAppTable(k);
					}
				}
				if(appointmentCount==0){
					document.getElementById('appRow').style="display:none";
				}
				
				if(appreflength=="" || parseInt(appreflength)==0){
					var nextApptDateLength	=	window.opener.document.getElementById('nextAppointmentTableLengthPP').value;
					for(var k=1;k<=nextApptDateLength;k++){
						if(window.opener.document.getElementById('nextApptDatePP'+k).checked){
							document.getElementById('nextAppointmentDate').innerHTML	=	window.opener.document.getElementById('nextApptDateTextPP'+k).innerHTML;
							nextAppointmentCount	=	k;
						}
					}
				}
				
				if(nextAppointmentCount==0){
					document.getElementById('nextAppRow').style="display:none";
				}
				
				
				if(window.opener.document.getElementById('generatedBy')!=null && window.opener.document.getElementById('generatedBy').value!=""){
					var generate = window.opener.document.getElementById('generatedBy').value.split("-");
					generatedBy=generate[1];
					document.getElementById('generatedBy').innerHTML = generatedBy;
				}
				if(window.opener.document.getElementById('generatedDate1')!=null && window.opener.document.getElementById('generatedDate1').value!=""){
					document.getElementById('generatedDate').innerHTML = window.opener.document.getElementById('generatedDate1').value;
				}
				
				//For Addendum
				/* if(window.opener.document.getElementById('addendumNotes')!=null && window.opener.document.getElementById('addendumNotes').value!=""){
					document.getElementById('addendumNotesRow').style.display = 'table-row';
					document.getElementById('addendumNotes').innerHTML = window.opener.document.getElementById('addendumNotes').value;
				} */
				/* if(window.opener.document.getElementById('addendumBy')!=null && window.opener.document.getElementById('addendumBy').value!=""){
					document.getElementById('addendumByRow').style.display = 'table-row';
					var generate = window.opener.document.getElementById('addendumBy').value.split("-");
					document.getElementById('addendumBy').innerHTML = generate[1];
				}
				if(window.opener.document.getElementById('addendumDate1')!=null && window.opener.document.getElementById('addendumDate1').value!=""){
					document.getElementById('addendumDate').innerHTML = window.opener.document.getElementById('addendumDate1').value;
				} */
				
				window.print();
			}
		</script>
	</body>
</html> 