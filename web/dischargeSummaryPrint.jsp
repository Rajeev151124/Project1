<%@page import="com.cgsl.neura.utility.Utility"%>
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
	margin: 25mm 10mm 25mm 10mm; 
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
        table {
            width: 100%;
            table-layout: auto;
        }

        td, div {
            white-space: pre-wrap;
            word-wrap: break-word;
        }
    }
	.barCOdeDisplay{
		position: absolute !important;
		/*top:0;*/
		right:0;
		
	}
	.barCOdeDisplay label{
		text-align:center !important;
		display:block;
	}
	 td, div {
        word-wrap: break-word;
        word-break: break-word;
        white-space: normal;
    }
	</style>
	
	</head>
	<script type="text/javascript">
       window.onload = function(){
	<%
	Utility util=Utility.getInstance();
	String medDisId ="";
	%>
}
</script>
	<body onload="onLoad()">
		<div id="content">            
            <div id="wrapper1" >
				<form>				    
					<table  style="border:0px solid #000;" width="100%" >
						<thead  align="left" style="display: table-header-group">
							<tr>
								<th width="100%" colspan="3">
				<table id="dischargeLogoTbl"width="100%">
					<tr>
						<td><div align="left" id="innerOpdDiv">
						<img src="images/Print_logos/logoAndAddress.png" height="auto" width="100%" align="left"  /></td>
						
					</tr>
				 </table>
									<table id="dischargeWithOutLogoTbl" style="height:110px;display:none">
										 <tr></tr>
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
											<td><b>Admission No</b></td>
											<td>:</td>
											<td><label id="episodeId">-</label></td>
											<td><b>Visit Type</b></td>
											<td>:</td>
											<td><label id="episodeType"></label></td>
										</tr>
										<tr class="break">	
											<td><b>Speciality</b></td>
											<td>:</td>
											<td><label id="speciality"></b></label></td>
											<td><b>Consultant</b></td>
											<td>:</td>
											<td><label id="attndDoc"></label></td>
										</tr>
										<tr class="break">	
											<td></td>
											<td></td>
											<td></td>
											<td></td>
											<!--<td><b>2ndAdmittingDoctor</b></td>-->
											<!--<td>:</td>
											<td><label id="admittingDoc"></label></td>-->
										</tr>
										<tr class="break">	
											<td><b>Admission Date</b></td>
											<td>:</td>
											<td><label id="admissionDate">-</label></td>
											<td><strong><label id="dischargeDateTilte">Discharge Date</label></strong></td>
											<td id="dischargeDateColaon" >:</td>
											<td><label id="dischargeDate"></label></td>
										</tr>
									</table>
									<table width="100%" style="position:relative;">
									 <tr>
									 <td align="right">
										<!--code start here -->
									 <div class="barCOdeDisplay" id="myImgRow" style="display:none">
									 <img id="myImg" height="25" width="210"/>
									 <label style="text-align:left;	" id="episodeId1">-</label>	
									  <!--<label style="text-align:left;" id="patientId">-</label> -->
									 </div>
									 <!--code end here -->
									 </td>
									 </tr> 
									</table>
								</th>
							</tr>
						</thead>
						
						<tbody >
							<tr>
								<td colSpan="3" ><center><b><h3 id="disNameText"></h3></b></center></td>
							</tr>
							<tr style="display:none" id="dateOfSurgeryRow" class="break">
								<td width="25%"><b>Date of Surgery / procedure</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td width="65%"><div id="dateOfSurgery" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="referringDoctorRow" class="break">
								<td width="25%" valign="top"><b>Consultants</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td width="65%"><div id="referringDoctor" style="white-space: pre-wrap;" ></div></td>
							</tr>
						    	<tr style="display:none" id="finalDiagRow" class="break">
								<td width="28%" valign="top"><b>Diagnosis at Discharge</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="finalDiag" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="reasonForAdmRow" class="break">
								<td width="28%" valign="top"><b>Complaints and History of Presenting illness</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="reasonForAdm" style="white-space: pre-wrap;" ></div></td>
							</tr>
						
							<tr style="display:none" id="procedureRow" class="break">
								<td width="28%" valign="top"><b>Procedure(s) / Surgeries</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="procedure" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="presentationRow" class="break">
								<td width="28%" valign="top" ><b>Hx of Presentation</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="presentation" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="pastMedicalRow" class="break" >
								<td width="28%" valign="top"><b>Past Med/Surg Hx</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="pastMedical" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="allergiesRow" class="break">
								<td width="28%" valign="top" ><b>Allergies</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="allergies" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="physicalExamRow" class="break">
								<td width="28%" valign="top" ><b>Physical / Systemic Examination</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="physicalExam" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="hospitalCourseRow" class="break">
								<td width="28%" valign="top" ><b>Hospital course/Treatment Given</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="hospitalCourse" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="keyTestresRow" class="break" >
								<td colSpan="3" ><b><h3>Key Test Results</h3></b></td>
							</tr>
							<tr style="display:none" id="labResultsRow" class="break" >
								<td width="28%"  valign="top" ><b>Lab Results</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="labResults" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="radResultsRow" class="break">
								<td width="28%" valign="top" ><b>Radiology Results</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="radResults" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="diagTestsRow" class="break">
								<td width="28%" valign="top" ><b>Other Diagnostic Tests</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="diagTests" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="condAtDisRow" class="break">
								<td colSpan="3" ><b><h3>Condition at Discharge</h3></b></td>
							</tr>
							<tr style="display:none" id="conditionAtDischargeRow" class="break" >
								<td width="28%" valign="top" ><b>Condition at Discharge</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="conditionAtDischarge" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="medAtDisRow" class="break">
								<td colSpan="3" ><b><h3>Medication at Discharge</h3></b></td>
							</tr>
							<tr style="display:none" id="medicationsAtDischargeRow" class="break" >
								<td width="28%"  valign="top" ><b>Medications</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="medications" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="patInstRow" class="break">
								<td colSpan="3" ><b><h3>Patient Instructions</h3></b></td>
							</tr>
							<tr style="display:none" id="dietaryRow" class="break" >
								<td width="28%" valign="top" ><b>Dietary/Activity/Others</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="dietary" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="remarksRow" class="break">
								<td width="28%" valign="top" ><b>Remarks</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="remarks" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="followUpAdvRow" class="break">
								<td colSpan="3" ><b><h3>Follow up Advice</h3></b></td>
							</tr>
							<tr style="display:none" id="pendingInvestRow" class="break">
								<td width="28%" valign="top" ><b>Pending Investigations</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="pendingInvest" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="appointmentRow" class="spaceUnder" >
								<td width="28%" valign="top" ><b>Follow up Appointment</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="appointment" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<tr style="display:none" id="appointmentDescRow" class="spaceUnder" >
								<td width="28%" valign="top" ><b>Follow up Appointment Remarks</b></td>
								<td width="10%" valign="top" ><b>:</b></td>
								<td><div id="desc" style="white-space: pre-wrap;" ></div></td>
							</tr>
							<!-- <tr class="spaceUnder">
								<td colSpan="3">
								If you experience any of the following symptoms, please contact our emergency number at 040-67000000
								Headache, Fever, Moderate to Severe Pain (any part of the body), Loose Stools, Vomitings, Bleeding (Nose, Ears,
								Mouth, Operative site, While passing motions and urine).</td>
							</tr>-->
							<tr><td align='right' colspan='3'><hr><b><div id="generatedBy" style="white-space: pre-wrap;" ></div></b>&nbsp;&nbsp;&nbsp;<i><div id="generatedDate" style="white-space: pre-wrap;" ></div></i></td></tr>
							<!-- <tr class="spaceUnder">
								<td width="39%" >This note is electronically signed by .</td><td colSpan="2" id="practioner"></td>
							</tr> -->
							
							<!-- <tr class="break">
								<td colspan="3">
									<table border="1px" cellspacing="0" cellpadding="0" width="100%" >
										<tr><td colSpan="3"><b>Signature:</b></td></tr>
									</table>
								</td>
							</tr> -->
						</tbody>
						 <!-- <tfoot>
							<tr><td width="100%" colspan="3">
							<table width="100%"><tr><td><img src="images/chlstamp.jpeg" height="auto" width="90px" align="right"  style="margin: 5px;"/></table></tr></td>
							</td></tr>
						</tfoot>-->
					</table>
				</form>
			</div>
		</div>
		<script type="text/javascript">
			function onLoad(){	
				<% if(request.getParameter("purpose")!=null && request.getParameter("purpose").equals("withoutLogo")){%>
					document.getElementById('dischargeLogoTbl').style.display = 'none';
					document.getElementById('dischargeWithOutLogoTbl').style.display = 'table';
					
				<%}%>
				//code start here
				if(window.opener.document.getElementById('bCode')!=null && window.opener.document.getElementById('bCode').src!=""){
					document.getElementById('myImgRow').style.display = 'table-row';
					document.getElementById("myImg").src =	window.opener.document.getElementById('bCode').src;
					
				}
				if(window.opener.document.getElementById('episodeId1')!=null && window.opener.document.getElementById('episodeID').value!=""){
					document.getElementById('episodeId1Row').style.display = 'table-row';
					document.getElementById("episodeId1").innerHTML  =	window.opener.document.getElementById('episodeID').value;
					document.getElementById('patientId').innerHTML = window.opener.document.getElementById('patientID').value;
				}
				//document.getElementById('episodeId').innerHTML = window.opener.document.getElementById('episodeID').value;
				//code end here
				<%
				medDisId = util.getSingleColumnFromTblWithTwoConditions("dischargeType","MedicalDischargeDetailsTbl", "episodeDetailsTbl.episodeId", request.getParameter("episodeId"), "cancelFlag", "0");
				%>
				document.getElementById('disNameText').innerHTML ='<%=medDisId%>';
				document.getElementById('patientId').innerHTML = window.opener.document.getElementById('patientID').value;
				document.getElementById('episodeId').innerHTML = window.opener.document.getElementById('episodeID').value;
				document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patNamePP').value;
				document.getElementById('age').innerHTML = window.opener.document.getElementById('patAgePP').value;
				document.getElementById('gender').innerHTML = window.opener.document.getElementById('patGenderPP').value;
				document.getElementById('episodeType').innerHTML = window.opener.document.getElementById('encounterTypePP').value;
				document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('patAttndDocPP').value;
				//document.getElementById('admittingDoc').innerHTML = window.opener.document.getElementById('AdmitttingDoc').value;
				document.getElementById('speciality').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
				
				document.getElementById('admissionDate').innerHTML = window.opener.document.getElementById('dateOfAdmissionPP').value;
				document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDatePP').value;
				
				if(window.opener.document.getElementById('dateOfSurgery1')!=null && window.opener.document.getElementById('dateOfSurgery1').value!=""){
					document.getElementById('dateOfSurgeryRow').style.display = 'table-row';
					document.getElementById('dateOfSurgery').innerHTML = window.opener.document.getElementById('dateOfSurgery1').value;
				}
				if(window.opener.document.getElementById('referringDoctor')!=null && window.opener.document.getElementById('referringDoctor').value!=""){
					document.getElementById('referringDoctorRow').style.display = 'table-row';
					document.getElementById('referringDoctor').innerHTML = window.opener.document.getElementById('referringDoctor').value;
				}
				if(window.opener.document.getElementById('reasonForAdm')!=null && window.opener.document.getElementById('reasonForAdm').value!=""){
					document.getElementById('reasonForAdmRow').style.display = 'table-row';
					document.getElementById('reasonForAdm').innerHTML = window.opener.document.getElementById('reasonForAdm').value;
				}
				if(window.opener.document.getElementById('finalDiag')!=null && window.opener.document.getElementById('finalDiag').value!=""){
					document.getElementById('finalDiagRow').style.display = 'table-row';
					document.getElementById('finalDiag').innerHTML = window.opener.document.getElementById('finalDiag').value;
				}
				if(window.opener.document.getElementById('procedure')!=null && window.opener.document.getElementById('procedure').value!=""){
					document.getElementById('procedureRow').style.display = 'table-row';
					document.getElementById('procedure').innerHTML = window.opener.document.getElementById('procedure').value;
				}
				if(window.opener.document.getElementById('presentation')!=null && window.opener.document.getElementById('presentation').value!=""){
					document.getElementById('presentationRow').style.display = 'table-row';
					document.getElementById('presentation').innerHTML = window.opener.document.getElementById('presentation').value;
				}
				if(window.opener.document.getElementById('pastMedical')!=null && window.opener.document.getElementById('pastMedical').value!=""){
					document.getElementById('pastMedicalRow').style.display = 'table-row';
					document.getElementById('pastMedical').innerHTML = window.opener.document.getElementById('pastMedical').value;
				}
				if(window.opener.document.getElementById('allergies')!=null && window.opener.document.getElementById('allergies').value!=""){
					document.getElementById('allergiesRow').style.display = 'table-row';
					document.getElementById('allergies').innerHTML = window.opener.document.getElementById('allergies').value;
				}
				if(window.opener.document.getElementById('physicalExam')!=null && window.opener.document.getElementById('physicalExam').value!=""){
					document.getElementById('physicalExamRow').style.display = 'table-row';
					document.getElementById('physicalExam').innerHTML = window.opener.document.getElementById('physicalExam').value;
				}
				if(window.opener.document.getElementById('hospitalCourse')!=null && window.opener.document.getElementById('hospitalCourse').value!=""){
					document.getElementById('hospitalCourseRow').style.display = 'table-row';
					document.getElementById('hospitalCourse').innerHTML = window.opener.document.getElementById('hospitalCourse').value;
				}
				//Key Test Results
				if((window.opener.document.getElementById('labResults')!=null && window.opener.document.getElementById('labResults').value!="") || ( window.opener.document.getElementById('radResults')!=null && window.opener.document.getElementById('radResults').value!="") || (window.opener.document.getElementById('diagTests')!=null && window.opener.document.getElementById('diagTests').value!="") ){
					document.getElementById('keyTestresRow').style.display = 'table-row';
				}
				if(window.opener.document.getElementById('labResults')!=null && window.opener.document.getElementById('labResults').value!=""){
					document.getElementById('labResultsRow').style.display = 'table-row';
					document.getElementById('labResults').innerHTML = window.opener.document.getElementById('labResults').value;
				}
				if(window.opener.document.getElementById('radResults')!=null && window.opener.document.getElementById('radResults').value!=""){
					document.getElementById('radResultsRow').style.display = 'table-row';
					document.getElementById('radResults').innerHTML = window.opener.document.getElementById('radResults').value;
				}
				if(window.opener.document.getElementById('diagTests')!=null && window.opener.document.getElementById('diagTests').value!=""){
					document.getElementById('diagTestsRow').style.display = 'table-row';
					document.getElementById('diagTests').innerHTML = window.opener.document.getElementById('diagTests').value;
				}
				//Condition At Discharge
				if(window.opener.document.getElementById('conditionAtDischarge')!=null && window.opener.document.getElementById('conditionAtDischarge').value!=""){
					document.getElementById('condAtDisRow').style.display = 'table-row';
					document.getElementById('conditionAtDischargeRow').style.display = 'table-row';
					document.getElementById('conditionAtDischarge').innerHTML = window.opener.document.getElementById('conditionAtDischarge').value;
				}
				//Medication At Discharge
				if(window.opener.document.getElementById('medications')!=null && window.opener.document.getElementById('medications').value!=""){
					document.getElementById('medAtDisRow').style.display = 'table-row';
					document.getElementById('medicationsAtDischargeRow').style.display = 'table-row';
					document.getElementById('medications').innerHTML = window.opener.document.getElementById('medications').value;
				}
				//Patient Instructions
				if(window.opener.document.getElementById('dietary')!="" || window.opener.document.getElementById('remarks').value!=""){
					document.getElementById('patInstRow').style.display = 'table-row';
				}
				if(window.opener.document.getElementById('dietary')!=null && window.opener.document.getElementById('dietary').value!=""){
					document.getElementById('dietaryRow').style.display = 'table-row';
					document.getElementById('dietary').innerHTML = window.opener.document.getElementById('dietary').value;
				}
				if(window.opener.document.getElementById('remarks')!=null && window.opener.document.getElementById('remarks').value!=""){
					document.getElementById('remarksRow').style.display = 'table-row';
					document.getElementById('remarks').innerHTML = window.opener.document.getElementById('remarks').value;
				}
				//Follow Up Advice
				if((window.opener.document.getElementById('pendingInvest')!= null && window.opener.document.getElementById('pendingInvest').value!="") || (window.opener.document.getElementById('appointment')!=null && window.opener.document.getElementById('appointment').value!="")){
					document.getElementById('followUpAdvRow').style.display = 'table-row';
				}
				if(window.opener.document.getElementById('pendingInvest')!=null && window.opener.document.getElementById('pendingInvest').value!=""){
					document.getElementById('pendingInvestRow').style.display = 'table-row';
					document.getElementById('pendingInvest').innerHTML = window.opener.document.getElementById('pendingInvest').value;
				}
				if(window.opener.document.getElementById('appointment1')!=null && window.opener.document.getElementById('appointment1').value!=""){
					document.getElementById('appointmentRow').style.display = 'table-row';
					document.getElementById('appointment').innerHTML = window.opener.document.getElementById('appointment1').value;
					//document.getElementById('desc').innerHTML = window.opener.document.getElementById('description').value;
				}
				if(window.opener.document.getElementById('description')!=null && window.opener.document.getElementById('description').value!=""){
					document.getElementById('appointmentDescRow').style.display = 'table-row';
					document.getElementById('desc').innerHTML = window.opener.document.getElementById('description').value;
				}
				//Practioner
				/*var skillsSelect = window.opener.document.getElementById("practioner");
				var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				if(selectedText!="Select"){
					document.getElementById('practioner').innerHTML = selectedText;
				}*/
				if(window.opener.document.getElementById('generatedBy')!=null && window.opener.document.getElementById('generatedBy').value!=""){
					var generate = window.opener.document.getElementById('generatedBy').value.split("-");
					generatedBy=generate[1];
					document.getElementById('generatedBy').innerHTML = generatedBy;
				}
				if(window.opener.document.getElementById('generatedDate1')!=null && window.opener.document.getElementById('generatedDate1').value!=""){
					document.getElementById('generatedDate').innerHTML = window.opener.document.getElementById('generatedDate1').value;
				}
				
				window.print();
			}
		</script>
	</body>
</html> 