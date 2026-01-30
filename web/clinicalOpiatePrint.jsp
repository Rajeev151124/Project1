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
								<td colSpan="6" ><center><b><h3>CLINICAL OPIATE WITHDRAWAL SCALE</h3></b></center></td>
							</tr>
							<tr style="display:none" id="clinicalRow1" class="break">
    <td></td>
    <td><span id="restingPulseSerialNo"></span>Resting Pulse Rate:</td>
    <td>:</td>
    <td width="65%"><div id="restingPulse" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow2" class="break">
    <td></td>
    <td><span id="sweatingSerialNo"></span><b>Sweating:</b><br>over past 1/2 hour not accounted for by room temperature or patient activity.</td>
    <td>:</td>
    <td width="65%"><div id="sweating" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow3" class="break">
    <td></td>
    <td><span id="restlessnessSerialNo"></span>Restlessness Observation during assessment</td>
    <td>:</td>
    <td width="65%"><div id="restlessness" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow4" class="break">
    <td></td>
    <td><span id="pupilSizeSerialNo"></span>Pupil size</td>
    <td>:</td>
    <td width="65%"><div id="pupilSize" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow5" class="break">
    <td></td>
    <td><span id="boneAchesSerialNo"></span>Bone or Joint aches if patient was having pain previously, only the additional component attributed to opiates withdrawal is scored</td>
    <td>:</td>
    <td width="65%"><div id="boneAches" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow6" class="break">
    <td></td>
    <td><span id="runnyNoseSerialNo"></span>Runny nose or tearing Not accounted for by cold symptoms or allergies</td>
    <td>:</td>
    <td width="65%"><div id="runnyNose" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow7" class="break">
    <td></td>
    <td><span id="giUpsetSerialNo"></span>GI Upset:</b> over last 1/2 hour</td>
    <td>:</td>
    <td width="65%"><div id="giUpset" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow8" class="break">
    <td></td>
    <td><span id="tremorSerialNo"></span>Tremor observation of outstretched hands</td>
    <td>:</td>
    <td width="65%"><div id="tremor" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow9" class="break">
    <td></td>
    <td><span id="yawningSerialNo"></span>Yawning Observation during assessment</td>
    <td>:</td>
    <td width="65%"><div id="yawning" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow10" class="break">
    <td></td>
    <td><span id="anxietySerialNo"></span>Anxiety or Irritability</td>
    <td>:</td>
    <td width="65%"><div id="anxiety" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="clinicalRow11" class="break">
    <td></td>
    <td><span id="gooseFleshSkinSerialNo"></span>Gooseflesh skin</td>
    <td>:</td>
    <td width="65%"><div id="gooseFleshSkin" style="white-space: pre-line"></div></td>
</tr>

							
							
							<tr style="display:none" id="clinicalRow12" class="break">
								<td></td>
								<td></td><td><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="total" style="white-space: pre-line" ></div></td>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							</tr>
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
					if(window.opener.document.getElementById('restingPulseTask')!=null && window.opener.document.getElementById('restingPulseTask').value!=""){
						document.getElementById('clinicalRow12').style.display = 'table-row';
						document.getElementById('clinicalRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("restingPulseTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('restingPulseSerialNo').innerHTML = serialNo+'. '; //document.getElementById('restingPulseTask').innerHTML = selectedText;
						document.getElementById('restingPulse').innerHTML = window.opener.document.getElementById('restingPulseTask').value;
				    }
					if(window.opener.document.getElementById('sweatingTask')!=null && window.opener.document.getElementById('sweatingTask').value!=""){
						document.getElementById('clinicalRow12').style.display = 'table-row';
						document.getElementById('clinicalRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("sweatingTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('sweatingSerialNo').innerHTML = serialNo+'. '; //document.getElementById('sweatingTask').innerHTML = selectedText;
						document.getElementById('sweating').innerHTML = window.opener.document.getElementById('sweatingTask').value;
					}
					if(window.opener.document.getElementById('restlessnessTask')!=null && window.opener.document.getElementById('restlessnessTask').value!=""){
						document.getElementById('clinicalRow12').style.display = 'table-row';
						document.getElementById('clinicalRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("restlessnessTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('restlessnessSerialNo').innerHTML = serialNo+'. '; //document.getElementById('restlessnessTask').innerHTML = selectedText;
						document.getElementById('restlessness').innerHTML = window.opener.document.getElementById('restlessnessTask').value;
					}
					if(window.opener.document.getElementById('pupilSizeTask')!=null && window.opener.document.getElementById('pupilSizeTask').value!=""){
						document.getElementById('clinicalRow12').style.display = 'table-row';
						document.getElementById('clinicalRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("pupilSizeTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('pupilSizeSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('pupilSizeTask').innerHTML = selectedText;
						document.getElementById('pupilSize').innerHTML = window.opener.document.getElementById('pupilSizeTask').value;
					}
					if(window.opener.document.getElementById('boneAchesTask')!=null && window.opener.document.getElementById('boneAchesTask').value!=""){
						document.getElementById('clinicalRow12').style.display = 'table-row';
						document.getElementById('clinicalRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("boneAchesTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('boneAchesSerialNo').innerHTML = serialNo+'. '; //document.getElementById('boneAchesTask').innerHTML = selectedText;
						document.getElementById('boneAches').innerHTML = window.opener.document.getElementById('boneAchesTask').value;
					}
					if(window.opener.document.getElementById('runnyNoseTask')!=null && window.opener.document.getElementById('runnyNoseTask').value!=""){
						document.getElementById('clinicalRow12').style.display = 'table-row';
						document.getElementById('clinicalRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("runnyNoseTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('runnyNoseSerialNo').innerHTML = serialNo+'. '; //document.getElementById('runnyNoseTask').innerHTML = selectedText;
						document.getElementById('runnyNose').innerHTML = window.opener.document.getElementById('runnyNoseTask').value;
					}
					if(window.opener.document.getElementById('giUpsetTask')!=null && window.opener.document.getElementById('giUpsetTask').value!=""){
						document.getElementById('clinicalRow12').style.display = 'table-row';
						document.getElementById('clinicalRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("giUpsetTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('giUpsetSerialNo').innerHTML = serialNo+'. '; //document.getElementById('giUpsetTask').innerHTML = selectedText;
						document.getElementById('giUpset').innerHTML = window.opener.document.getElementById('giUpsetTask').value;
					}
					if(window.opener.document.getElementById('tremorTask')!=null && window.opener.document.getElementById('tremorTask').value!=""){
						document.getElementById('clinicalRow12').style.display = 'table-row';
						document.getElementById('clinicalRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("tremorTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('tremorSerialNo').innerHTML = serialNo+'. '; //document.getElementById('tremorTask').innerHTML = selectedText;
						document.getElementById('tremor').innerHTML = window.opener.document.getElementById('tremorTask').value;
				      }
				   if(window.opener.document.getElementById('yawningTask')!=null && window.opener.document.getElementById('yawningTask').value!=""){
						document.getElementById('clinicalRow12').style.display = 'table-row';
						document.getElementById('clinicalRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("yawningTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('yawningSerialNo').innerHTML = serialNo+'. '; //document.getElementById('yawningTask').innerHTML = selectedText;
						document.getElementById('yawning').innerHTML = window.opener.document.getElementById('yawningTask').value;
					}
					if(window.opener.document.getElementById('anxietyTask')!=null && window.opener.document.getElementById('anxietyTask').value!=""){
						document.getElementById('clinicalRow12').style.display = 'table-row';
						document.getElementById('clinicalRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("anxietyTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('anxietySerialNo').innerHTML = serialNo+'. '; //document.getElementById('anxietyTask').innerHTML = selectedText;
						document.getElementById('anxiety').innerHTML = window.opener.document.getElementById('anxietyTask').value;
					}
					if(window.opener.document.getElementById('gooseFleshSkinTask')!=null && window.opener.document.getElementById('gooseFleshSkinTask').value!=""){
						document.getElementById('clinicalRow12').style.display = 'table-row';
						document.getElementById('clinicalRow11').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("gooseFleshSkinTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('gooseFleshSkinSerialNo').innerHTML = serialNo+'. '; //document.getElementById('gooseFleshSkinTask').innerHTML = selectedText;
						document.getElementById('gooseFleshSkin').innerHTML = window.opener.document.getElementById('gooseFleshSkinTask').value;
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