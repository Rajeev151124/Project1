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
								<td colSpan="6" ><center><b><h3>ABNORMAL INVOLUNTARY MOVEMENT SCALE (AIMS)</h3></b></center></td>
							</tr>
							<tr></tr>
							<tr style="display:none" id="abnormalRow1" class="break">
								<td></td>
								<td><span id="faceExpressionSerialNo"></span>Muscles of Facial Expression</td>
								<td>:</td>
								<td width="65%"><div id="faceExpression" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="abnormalRow2" class="break">
								<td></td>
								<td><span id="armPerioalAreaSerialNo"></span>Lips and Perioral Area</td>
								<td>:</td>
								<td width="65%"><div id="armPerioalArea" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="abnormalRow3" class="break">
								<td></td>
								<td><span id="jawScoreSerialNo"></span>Jaw</td>
								
								<td>:</td>
								<td width="65%"><div id="jawScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="abnormalRow4" class="break">
								<td></td>
								<td><span id="tongueScoreSerialNo"></span>Tongue</td>
								<td>:</td>
								<td width="65%"><div id="tongueScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="abnormalRow5" class="break">
								<td></td>
								<td><span id="upperScoreSerialNo"></span>Upper(arms, wrists,, hands, fingers)</td>
								
								<td>:</td>
								<td width="65%"><div id="upperScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="abnormalRow6" class="break">
								<td></td>
								<td><span id="lowerScoreSerialNo"></span>Lower(legs, knees, ankles, toes)</td>
								
								<td>:</td>
								<td width="65%"><div id="lowerScore" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="abnormalRow7" class="break">
								<td></td>
								<td><span id="neckShouldersSerialNo"></span>Neck, shoulders, hips</td>
								
								<td>:</td>
								<td width="65%"><div id="neckShoulders" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="abnormalRow8" class="break">
								<td></td>
								<td><span id="abnormalMovementsSerialNo"></span>Severity of abnormal movements overall</td>
								
								<td>:</td>
								<td width="65%"><div id="abnormalMovements" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="abnormalRow9" class="break">
								<td></td>
								<td><span id="incapacitationScoreSerialNo"></span>Incapacitation due to abnormal movements</td>
								
								<td>:</td>
								<td width="65%"><div id="incapacitationScore" style="white-space: pre-line" ></div></td>
							</tr>
							
							<tr style="display:none" id="abnormalRow10" class="break">
								<td></td>
								<td><span id="patientAwarenessSerialNo"></span>Patient's awareness of abnormal movements</td>
								
								<td>:</td>
								<td width="65%"><div id="patientAwareness" style="white-space: pre-line" ></div></td>
							</tr>
								<tr style="display:none" id="abnormalRow11" class="break">
								<td></td>
								<td><span id="currentProblemsSerialNo"></span>Current problems with teeth and/or dentures?</td>
								<td>:</td>
								<td width="65%"><div id="currentProblems" style="white-space: pre-line" ></div></td>
							</tr>
								<tr style="display:none" id="abnormalRow12" class="break">
								<td></td>
								<td><span id="denturesScoreSerialNo"></span>Are dentures usually worn?</td>
								
								<td>:</td>
								<td width="65%"><div id="denturesScore" style="white-space: pre-line" ></div></td>
							</tr>
								<tr style="display:none" id="abnormalRow13" class="break">
								<td></td>
								<td><span id="edentiaScoreSerialNo"></span>Edentia?</td>
								
								<td>:</td>
								<td width="65%"><div id="edentiaScore" style="white-space: pre-line" ></div></td>
							</tr>
								<tr style="display:none" id="abnormalRow14" class="break">
								<td></td>
								<td><span id="movementsDisappearSerialNo"></span>Do movements disappear in sleep?</td>
								
								<td>:</td>
								<td width="65%"><div id="movementsDisappear" style="white-space: pre-line" ></div></td>
							</tr>
							<tr style="display:none" id="abnormalRow19" class="break">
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
					if(window.opener.document.getElementById('faceExpressionTask')!=null && window.opener.document.getElementById('faceExpressionTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("faceExpressionTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('faceExpressiontask').innerHTML = selectedText;
						serialNo++;
						document.getElementById('faceExpressionSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('faceExpression').innerHTML = window.opener.document.getElementById('faceExpressionTask').value;
				    }
					if(window.opener.document.getElementById('armPerioalTask')!=null && window.opener.document.getElementById('armPerioalTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("armPerioalTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('armPerioalTask').innerHTML = selectedText;
						serialNo++;
						document.getElementById('armPerioalAreaSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('armPerioalArea').innerHTML = window.opener.document.getElementById('armPerioalArea').value;
					}
					if(window.opener.document.getElementById('jawTask')!=null && window.opener.document.getElementById('jawTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("jawTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('jawTask').innerHTML = selectedText;
						serialNo++;
						document.getElementById('jawScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('jawScore').innerHTML = window.opener.document.getElementById('jawTask').value;
					}
					if(window.opener.document.getElementById('tongueTask')!=null && window.opener.document.getElementById('tongueTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("tongueTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//	document.getElementById('tongueTask').innerHTML = selectedText;
						serialNo++;
						document.getElementById('tongueScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('tongueScore').innerHTML = window.opener.document.getElementById('tongueTask').value;
					}
					if(window.opener.document.getElementById('upperTask')!=null && window.opener.document.getElementById('upperTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("upperTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('upperTask').innerHTML = selectedText;
						serialNo++;
						document.getElementById('upperScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('upperScore').innerHTML = window.opener.document.getElementById('upperTask').value;
					}
					if(window.opener.document.getElementById('lowerTask')!=null && window.opener.document.getElementById('lowerTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("lowerTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('lowerTask').innerHTML = selectedText;
						serialNo++;
						document.getElementById('lowerScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('lowerScore').innerHTML = window.opener.document.getElementById('lowerTask').value;
					}
					if(window.opener.document.getElementById('neckShouldersTask')!=null && window.opener.document.getElementById('neckShouldersTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("neckShouldersTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('neckShouldersTask').innerHTML = selectedText;
						serialNo++;
						document.getElementById('neckShouldersSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('neckShoulders').innerHTML = window.opener.document.getElementById('neckShouldersTask').value;
					}
					if(window.opener.document.getElementById('abnormalTask')!=null && window.opener.document.getElementById('abnormalTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("abnormalTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('abnormalTask').innerHTML = selectedText;
												serialNo++;
						document.getElementById('abnormalMovementsSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('abnormalMovements').innerHTML = window.opener.document.getElementById('abnormalTask').value;
				      }
				   if(window.opener.document.getElementById('incapacitationTask')!=null && window.opener.document.getElementById('incapacitationTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("incapacitationTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('incapacitationTask').innerHTML = selectedText;
												serialNo++;
						document.getElementById('incapacitationScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('incapacitationScore').innerHTML = window.opener.document.getElementById('incapacitationTask').value;
					}
					if(window.opener.document.getElementById('patientTask')!=null && window.opener.document.getElementById('patientTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("patientTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('patientTask').innerHTML = selectedText;
												serialNo++;
						document.getElementById('patientAwarenessSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('patientAwareness').innerHTML = window.opener.document.getElementById('patientTask').value;
					}
					if(window.opener.document.getElementById('patientTask')!=null && window.opener.document.getElementById('patientTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow11').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("patientTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('patientTask').innerHTML = selectedText;
												serialNo++;
						document.getElementById('currentProblemsSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('currentProblems').innerHTML = window.opener.document.getElementById('patientTask').value;
					}
					if(window.opener.document.getElementById('denturesTask')!=null && window.opener.document.getElementById('denturesTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow12').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("denturesTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('denturesTask').innerHTML = selectedText;
												serialNo++;
						document.getElementById('denturesScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('denturesScore').innerHTML = window.opener.document.getElementById('denturesTask').value;
					}
					if(window.opener.document.getElementById('edentiaTask')!=null && window.opener.document.getElementById('edentiaTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow13').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("edentiaTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('edentiaTask').innerHTML = selectedText;
												serialNo++;
						document.getElementById('edentiaScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('edentiaScore').innerHTML = window.opener.document.getElementById('edentiaTask').value;
					}
					if(window.opener.document.getElementById('movementsTask')!=null && window.opener.document.getElementById('movementsTask').value!=""){
						document.getElementById('abnormalRow19').style.display = 'table-row';
						document.getElementById('abnormalRow14').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("movementsTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('movementsTask').innerHTML = selectedText;
												serialNo++;
						document.getElementById('movementsDisappearSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('movementsDisappear').innerHTML = window.opener.document.getElementById('movementsTask').value;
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