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
								<td colSpan="6" ><center><b><h3>SIMPSON ANGUS EXTRAPYRAMIDAL SIDE EFFECTS SCALE</h3></b></center></td>
							</tr>
							<tr style="display:none" id="simpsonRow1" class="break">
    <td></td>
    <td><span id="gaitScoreSerialNo"></span>Gait</td>
    <td>:</td>
    <td width="65%"><div id="gaitScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="simpsonRow2" class="break">
    <td></td>
    <td><span id="armDroppingSerialNo"></span>Arm Droppings</td>
    <td>:</td>
    <td width="65%"><div id="armDropping" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="simpsonRow3" class="break">
    <td></td>
    <td><span id="shoulderShakingSerialNo"></span>Shoulder Shaking</td>
    <td>:</td>
    <td width="65%"><div id="shoulderShaking" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="simpsonRow4" class="break">
    <td></td>
    <td><span id="elbowRigiditySerialNo"></span>Elbow Rigidity</td>
    <td>:</td>
    <td width="65%"><div id="elbowRigidity" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="simpsonRow5" class="break">
    <td></td>
    <td><span id="wristFixationSerialNo"></span>Wrist Rigidity or Fixation of Position</td>
    <td>:</td>
    <td width="65%"><div id="wristFixation" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="simpsonRow6" class="break">
    <td></td>
    <td><span id="legPendulousSerialNo"></span>Leg Pendulousness</td>
    <td>:</td>
    <td width="65%"><div id="legPendulous" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="simpsonRow7" class="break">
    <td></td>
    <td><span id="headDroppingSerialNo"></span>Head Dropping</td>
    <td>:</td>
    <td width="65%"><div id="headDropping" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="simpsonRow8" class="break">
    <td></td>
    <td><span id="glabellaTapSerialNo"></span>Glabella Tap</td>
    <td>:</td>
    <td width="65%"><div id="glabellaTap" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="simpsonRow9" class="break">
    <td></td>
    <td><span id="tremorScoreSerialNo"></span>Tremor</td>
    <td>:</td>
    <td width="65%"><div id="tremorScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="simpsonRow10" class="break">
    <td></td>
    <td><span id="salivationScoreSerialNo"></span>Salivation</td>
    <td>:</td>
    <td width="65%"><div id="salivationScore" style="white-space: pre-line" ></div></td>
</tr>

							<tr style="display:none" id="simpsonRow11" class="break">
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
					if(window.opener.document.getElementById('gaitTask')!=null && window.opener.document.getElementById('gaitTask').value!=""){
						document.getElementById('simpsonRow11').style.display = 'table-row';
						document.getElementById('simpsonRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("gaitTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('gaitScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('elevated').innerHTML = selectedText;
						document.getElementById('gaitScore').innerHTML = window.opener.document.getElementById('gaitTask').value;
				    }
					if(window.opener.document.getElementById('armDroppingTask')!=null && window.opener.document.getElementById('armDroppingTask').value!=""){
						document.getElementById('simpsonRow11').style.display = 'table-row';
						document.getElementById('simpsonRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("armDroppingTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('armDroppingSerialNo').innerHTML = serialNo+'. '; //document.getElementById('increased').innerHTML = selectedText;
						document.getElementById('armDropping').innerHTML = window.opener.document.getElementById('armDroppingTask').value;
					}
					if(window.opener.document.getElementById('shoulderShakingTask')!=null && window.opener.document.getElementById('shoulderShakingTask').value!=""){
						document.getElementById('simpsonRow11').style.display = 'table-row';
						document.getElementById('simpsonRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("shoulderShakingTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('shoulderShakingSerialNo').innerHTML = serialNo+'. '; //document.getElementById('interest').innerHTML = selectedText;
						document.getElementById('shoulderShaking').innerHTML = window.opener.document.getElementById('shoulderShakingTask').value;
					}
					if(window.opener.document.getElementById('elbowTask')!=null && window.opener.document.getElementById('elbowTask').value!=""){
						document.getElementById('simpsonRow11').style.display = 'table-row';
						document.getElementById('simpsonRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("elbowTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('elbowRigiditySerialNo').innerHTML = serialNo+'. '; //	document.getElementById('sleepTask').innerHTML = selectedText;
						document.getElementById('elbowRigidity').innerHTML = window.opener.document.getElementById('elbowRigidity').value;
					}
					if(window.opener.document.getElementById('wristFixationTask')!=null && window.opener.document.getElementById('wristFixationTask').value!=""){
						document.getElementById('simpsonRow11').style.display = 'table-row';
						document.getElementById('simpsonRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("wristFixationTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('wristFixationSerialNo').innerHTML = serialNo+'. '; //document.getElementById('irritableTask').innerHTML = selectedText;
						document.getElementById('wristFixation').innerHTML = window.opener.document.getElementById('wristFixationTask').value;
					}
					if(window.opener.document.getElementById('legPendulousTask')!=null && window.opener.document.getElementById('legPendulousTask').value!=""){
						document.getElementById('simpsonRow11').style.display = 'table-row';
						document.getElementById('simpsonRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("legPendulousTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('legPendulousSerialNo').innerHTML = serialNo+'. '; //document.getElementById('speechTask').innerHTML = selectedText;
						document.getElementById('legPendulous').innerHTML = window.opener.document.getElementById('legPendulousTask').value;
					}
					if(window.opener.document.getElementById('headDroppingTask')!=null && window.opener.document.getElementById('headDroppingTask').value!=""){
						document.getElementById('simpsonRow11').style.display = 'table-row';
						document.getElementById('simpsonRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("headDroppingTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('headDroppingSerialNo').innerHTML = serialNo+'. '; //document.getElementById('languageTask').innerHTML = selectedText;
						document.getElementById('headDropping').innerHTML = window.opener.document.getElementById('headDroppingTask').value;
					}
					if(window.opener.document.getElementById('glabellaTapTask')!=null && window.opener.document.getElementById('glabellaTapTask').value!=""){
						document.getElementById('simpsonRow11').style.display = 'table-row';
						document.getElementById('simpsonRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("glabellaTapTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('glabellaTapSerialNo').innerHTML = serialNo+'. '; //document.getElementById('behaviour').innerHTML = selectedText;
						document.getElementById('glabellaTap').innerHTML = window.opener.document.getElementById('glabellaTapTask').value;
				      }
				   if(window.opener.document.getElementById('tremorTask')!=null && window.opener.document.getElementById('tremorTask').value!=""){
						document.getElementById('simpsonRow11').style.display = 'table-row';
						document.getElementById('simpsonRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("tremorTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('tremorScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('contentTask').innerHTML = selectedText;
						document.getElementById('tremorScore').innerHTML = window.opener.document.getElementById('tremorTask').value;
					}
					if(window.opener.document.getElementById('salivationTask')!=null && window.opener.document.getElementById('salivationTask').value!=""){
						document.getElementById('simpsonRow11').style.display = 'table-row';
						document.getElementById('simpsonRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("salivationTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('salivationScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('apperanceTask').innerHTML = selectedText;
						document.getElementById('salivationScore').innerHTML = window.opener.document.getElementById('salivationTask').value;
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