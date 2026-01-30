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
								<td colSpan="6" ><center><b><h3>YOUNG MANIA RATING SCALE (YMRS)</h3></b></center></td>
							</tr>
							<tr style="display:none" id="youngManiaRow1" class="break">
    <td></td>
    <td><span id="elevatedMoodSerialNo"></span>Elevated Mood</td>
    <td>:</td>
    <td width="65%"><div id="elevatedMood" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="youngManiaRow2" class="break">
    <td></td>
    <td><span id="increasedMotorSerialNo"></span>Increased Motor Activity-Energy</td>
    <td>:</td>
    <td width="65%"><div id="increasedMotor" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="youngManiaRow3" class="break">
    <td></td>
    <td><span id="sexualInterestSerialNo"></span>Sexual Interest</td>
    <td>:</td>
    <td width="65%"><div id="sexualInterest" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="youngManiaRow4" class="break">
    <td></td>
    <td><span id="sleepSerialNo"></span>Sleep</td>
    <td>:</td>
    <td width="65%"><div id="sleep" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="youngManiaRow5" class="break">
    <td></td>
    <td><span id="irritabilitySerialNo"></span>Irritability</td>
    <td>:</td>
    <td width="65%"><div id="irritability" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="youngManiaRow6" class="break">
    <td></td>
    <td><span id="speechSerialNo"></span>Speech (Rate and Amount)</td>
    <td>:</td>
    <td width="65%"><div id="speech" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="youngManiaRow7" class="break">
    <td></td>
    <td><span id="languageDisorderSerialNo"></span>Language-Thought Disorder</td>
    <td>:</td>
    <td width="65%"><div id="languageDisorder" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="youngManiaRow8" class="break">
    <td></td>
    <td><span id="contentscoreSerialNo"></span>Content</td>
    <td>:</td>
    <td width="65%"><div id="contentscore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="youngManiaRow9" class="break">
    <td></td>
    <td><span id="disruptiveAggressiveSerialNo"></span>Disruptive-Aggressive Behaviour</td>
    <td>:</td>
    <td width="65%"><div id="disruptiveAggressive" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="youngManiaRow10" class="break">
    <td></td>
    <td><span id="appearanceSerialNo"></span>Appearance</td>
    <td>:</td>
    <td width="65%"><div id="appearance" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="youngManiaRow11" class="break">
    <td></td>
    <td><span id="insightSerialNo"></span>Insight</td>
    <td>:</td>
    <td width="65%"><div id="insight" style="white-space: pre-line" ></div></td>
</tr>

							<tr style="display:none" id="youngManiaRow12" class="break">
								<td></td>
								<td></td><td><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="total" style="white-space: pre-line" ></div></td>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							
							<tr>
								<td></td>
								<td colSpan="2" width="120%" align='right' ><div id="generatedBy" style="white-space: pre-line" ></div></td>
								<td></td>
							</tr>
							<tr>
								<td></td>
								<td  colSpan="2" width="120%" align='right'><div id="generatedDate" style="white-space: pre-line" ></div></td>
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
					if(window.opener.document.getElementById('elevated')!=null && window.opener.document.getElementById('elevated').value!=""){
						document.getElementById('youngManiaRow12').style.display = 'table-row';
						document.getElementById('youngManiaRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("elevated");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('elevatedMoodSerialNo').innerHTML = serialNo+'. '; //document.getElementById('elevated').innerHTML = selectedText;
						document.getElementById('elevatedMood').innerHTML = window.opener.document.getElementById('elevated').value;
				    }
					if(window.opener.document.getElementById('increased')!=null && window.opener.document.getElementById('increased').value!=""){
						document.getElementById('youngManiaRow12').style.display = 'table-row';
						document.getElementById('youngManiaRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("increased");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('increasedMotorSerialNo').innerHTML = serialNo+'. '; //document.getElementById('increased').innerHTML = selectedText;
						document.getElementById('increasedMotor').innerHTML = window.opener.document.getElementById('increased').value;
					}
					if(window.opener.document.getElementById('interest')!=null && window.opener.document.getElementById('interest').value!=""){
						document.getElementById('youngManiaRow12').style.display = 'table-row';
						document.getElementById('youngManiaRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("interest");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('sexualInterestSerialNo').innerHTML = serialNo+'. '; //document.getElementById('interest').innerHTML = selectedText;
						document.getElementById('sexualInterest').innerHTML = window.opener.document.getElementById('interest').value;
					}
					if(window.opener.document.getElementById('sleepTask')!=null && window.opener.document.getElementById('sleepTask').value!=""){
						document.getElementById('youngManiaRow12').style.display = 'table-row';
						document.getElementById('youngManiaRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("sleepTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('sleepSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('sleepTask').innerHTML = selectedText;
						document.getElementById('sleep').innerHTML = window.opener.document.getElementById('sleepTask').value;
					}
					if(window.opener.document.getElementById('irritableTask')!=null && window.opener.document.getElementById('irritableTask').value!=""){
						document.getElementById('youngManiaRow12').style.display = 'table-row';
						document.getElementById('youngManiaRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("irritableTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('irritabilitySerialNo').innerHTML = serialNo+'. '; //document.getElementById('irritableTask').innerHTML = selectedText;
						document.getElementById('irritability').innerHTML = window.opener.document.getElementById('irritableTask').value;
					}
					if(window.opener.document.getElementById('speechTask')!=null && window.opener.document.getElementById('speechTask').value!=""){
						document.getElementById('youngManiaRow12').style.display = 'table-row';
						document.getElementById('youngManiaRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("speechTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('speechSerialNo').innerHTML = serialNo+'. '; //document.getElementById('speechTask').innerHTML = selectedText;
						document.getElementById('speech').innerHTML = window.opener.document.getElementById('speechTask').value;
					}
					if(window.opener.document.getElementById('languageTask')!=null && window.opener.document.getElementById('languageTask').value!=""){
						document.getElementById('youngManiaRow12').style.display = 'table-row';
						document.getElementById('youngManiaRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("languageTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('languageDisorderSerialNo').innerHTML = serialNo+'. '; //document.getElementById('languageTask').innerHTML = selectedText;
						document.getElementById('languageDisorder').innerHTML = window.opener.document.getElementById('languageTask').value;
					}
					if(window.opener.document.getElementById('behaviour')!=null && window.opener.document.getElementById('behaviour').value!=""){
						document.getElementById('youngManiaRow12').style.display = 'table-row';
						document.getElementById('youngManiaRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("behaviour");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('disruptiveAggressiveSerialNo').innerHTML = serialNo+'. '; //document.getElementById('behaviour').innerHTML = selectedText;
						document.getElementById('disruptiveAggressive').innerHTML = window.opener.document.getElementById('behaviour').value;
				      }
				   if(window.opener.document.getElementById('contentTask')!=null && window.opener.document.getElementById('contentTask').value!=""){
						document.getElementById('youngManiaRow12').style.display = 'table-row';
						document.getElementById('youngManiaRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("contentTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('contentscoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('contentTask').innerHTML = selectedText;
						document.getElementById('contentscore').innerHTML = window.opener.document.getElementById('contentTask').value;
					}
					if(window.opener.document.getElementById('apperanceTask')!=null && window.opener.document.getElementById('apperanceTask').value!=""){
						document.getElementById('youngManiaRow12').style.display = 'table-row';
						document.getElementById('youngManiaRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("apperanceTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('appearanceSerialNo').innerHTML = serialNo+'. '; //document.getElementById('apperanceTask').innerHTML = selectedText;
						document.getElementById('appearance').innerHTML = window.opener.document.getElementById('apperanceTask').value;
					}
					if(window.opener.document.getElementById('insightTask')!=null && window.opener.document.getElementById('insightTask').value!=""){
						document.getElementById('youngManiaRow12').style.display = 'table-row';
						document.getElementById('youngManiaRow11').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("insightTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('insightSerialNo').innerHTML = serialNo+'. '; //document.getElementById('insightTask').innerHTML = selectedText;
						document.getElementById('insight').innerHTML = window.opener.document.getElementById('insightTask').value;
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