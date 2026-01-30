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
								<td colSpan="6" ><center><b><h3>YALE-BROWN OBSESSIVE COMPULSIVE SCALE(Y-BOCS)</h3></b></center></td>
							</tr>
							<tr style="display:none" id="yaleBrownRow1" class="break">
    <td></td>
    <td><span id="timeOccupiedSerialNo"></span>TIME OCCUPIED BY OBSESSIVE THOUGHTS</td>
    <td>:</td>
    <td width="65%"><div id="timeOccupied" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="yaleBrownRow2" class="break">
    <td></td>
    <td><span id="interferenceObsessiveSerialNo"></span>INTERFERENCE DUE TO OBSESSIVE THOUGHTS</td>
    <td>:</td>
    <td width="65%"><div id="interferenceObsessive" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="yaleBrownRow3" class="break">
    <td></td>
    <td><span id="distressObsessiveSerialNo"></span>DISTRESS ASSOCIATED WITH OBSESSIVE THOUGHTS</td>
    <td>:</td>
    <td width="65%"><div id="distressObsessive" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="yaleBrownRow4" class="break">
    <td></td>
    <td><span id="resistanceObsessionsSerialNo"></span>RESISTANCE AGAINST OBSESSIONS</td>
    <td>:</td>
    <td width="65%"><div id="resistanceObsessions" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="yaleBrownRow5" class="break">
    <td></td>
    <td><span id="degreeControlObsessiveSerialNo"></span>DEGREE OF CONTROL OVER OBSESSIVE THOUGHTS</td>
    <td>:</td>
    <td width="65%"><div id="degreeControlObsessive" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="yaleBrownRow6" class="break">
    <td></td>
    <td><span id="timeSpentPerformingSerialNo"></span>TIME SPENT PERFORMING COMPULSIVE BEHAVIORS</td>
    <td>:</td>
    <td width="65%"><div id="timeSpentPerforming" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="yaleBrownRow7" class="break">
    <td></td>
    <td><span id="interferenceCompulsiveSerialNo"></span>INTERFERENCE DUE TO COMPULSIVE BEHAVIORS</td>
    <td>:</td>
    <td width="65%"><div id="interferenceCompulsive" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="yaleBrownRow8" class="break">
    <td></td>
    <td><span id="distressCompulsiveSerialNo"></span>DISTRESS ASSOCIATED WITH COMPULSIVE BEHAVIOR</td>
    <td>:</td>
    <td width="65%"><div id="distressCompulsive" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="yaleBrownRow9" class="break">
    <td></td>
    <td><span id="resistanceCompulsionsSerialNo"></span>RESISTANCE AGAINST COMPULSIONS</td>
    <td>:</td>
    <td width="65%"><div id="resistanceCompulsions" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="yaleBrownRow10" class="break">
    <td></td>
    <td><span id="degreeControlCompulsiveSerialNo"></span>DEGREE OF CONTROL OVER COMPULSIVE BEHAVIOR</td>
    <td>:</td>
    <td width="65%"><div id="degreeControlCompulsive" style="white-space: pre-line" ></div></td>
</tr>

							<tr style="display:none" id="yaleBrownRow11" class="break">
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
					if(window.opener.document.getElementById('timeOccupiedTask')!=null && window.opener.document.getElementById('timeOccupiedTask').value!=""){
						document.getElementById('yaleBrownRow11').style.display = 'table-row';
						document.getElementById('yaleBrownRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("timeOccupiedTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('timeOccupiedSerialNo').innerHTML = serialNo+'. '; //document.getElementById('elevated').innerHTML = selectedText;
						document.getElementById('timeOccupied').innerHTML = window.opener.document.getElementById('timeOccupiedTask').value;
				    }
					if(window.opener.document.getElementById('interferenceTask')!=null && window.opener.document.getElementById('interferenceTask').value!=""){
						document.getElementById('yaleBrownRow11').style.display = 'table-row';
						document.getElementById('yaleBrownRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("interferenceTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('interferenceObsessiveSerialNo').innerHTML = serialNo+'. '; //document.getElementById('increased').innerHTML = selectedText;
						document.getElementById('interferenceObsessive').innerHTML = window.opener.document.getElementById('interferenceTask').value;
					}
					if(window.opener.document.getElementById('distressObsessiveTask')!=null && window.opener.document.getElementById('distressObsessiveTask').value!=""){
						document.getElementById('yaleBrownRow11').style.display = 'table-row';
						document.getElementById('yaleBrownRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("distressObsessiveTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('distressObsessiveSerialNo').innerHTML = serialNo+'. '; //document.getElementById('interest').innerHTML = selectedText;
						document.getElementById('distressObsessive').innerHTML = window.opener.document.getElementById('distressObsessiveTask').value;
					}
					if(window.opener.document.getElementById('resistanceTask')!=null && window.opener.document.getElementById('resistanceTask').value!=""){
						document.getElementById('yaleBrownRow11').style.display = 'table-row';
						document.getElementById('yaleBrownRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("resistanceTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('resistanceObsessionsSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('sleepTask').innerHTML = selectedText;
						document.getElementById('resistanceObsessions').innerHTML = window.opener.document.getElementById('resistanceTask').value;
					}
					if(window.opener.document.getElementById('degreeObsTask')!=null && window.opener.document.getElementById('degreeObsTask').value!=""){
						document.getElementById('yaleBrownRow11').style.display = 'table-row';
						document.getElementById('yaleBrownRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("degreeObsTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('degreeControlObsessiveSerialNo').innerHTML = serialNo+'. '; //document.getElementById('irritableTask').innerHTML = selectedText;
						document.getElementById('degreeControlObsessive').innerHTML = window.opener.document.getElementById('degreeObsTask').value;
					}
					if(window.opener.document.getElementById('timeSpentTask')!=null && window.opener.document.getElementById('timeSpentTask').value!=""){
						document.getElementById('yaleBrownRow11').style.display = 'table-row';
						document.getElementById('yaleBrownRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("timeSpentTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('timeSpentPerformingSerialNo').innerHTML = serialNo+'. '; //document.getElementById('speechTask').innerHTML = selectedText;
						document.getElementById('timeSpentPerforming').innerHTML = window.opener.document.getElementById('timeSpentTask').value;
					}
					if(window.opener.document.getElementById('compulsiveTask')!=null && window.opener.document.getElementById('compulsiveTask').value!=""){
						document.getElementById('yaleBrownRow11').style.display = 'table-row';
						document.getElementById('yaleBrownRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("compulsiveTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('interferenceCompulsiveSerialNo').innerHTML = serialNo+'. '; //document.getElementById('languageTask').innerHTML = selectedText;
						document.getElementById('interferenceCompulsive').innerHTML = window.opener.document.getElementById('compulsiveTask').value;
					}
					if(window.opener.document.getElementById('distressCompulsiveTask')!=null && window.opener.document.getElementById('distressCompulsiveTask').value!=""){
						document.getElementById('yaleBrownRow11').style.display = 'table-row';
						document.getElementById('yaleBrownRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("distressCompulsiveTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('distressCompulsiveSerialNo').innerHTML = serialNo+'. '; //document.getElementById('behaviour').innerHTML = selectedText;
						document.getElementById('distressCompulsive').innerHTML = window.opener.document.getElementById('distressCompulsiveTask').value;
				      }
				   if(window.opener.document.getElementById('resistanceCompulsionsTask')!=null && window.opener.document.getElementById('resistanceCompulsionsTask').value!=""){
						document.getElementById('yaleBrownRow11').style.display = 'table-row';
						document.getElementById('yaleBrownRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("resistanceCompulsionsTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('resistanceCompulsionsSerialNo').innerHTML = serialNo+'. '; //document.getElementById('contentTask').innerHTML = selectedText;
						document.getElementById('resistanceCompulsions').innerHTML = window.opener.document.getElementById('resistanceCompulsionsTask').value;
					}
					if(window.opener.document.getElementById('degreeControlTask')!=null && window.opener.document.getElementById('degreeControlTask').value!=""){
						document.getElementById('yaleBrownRow11').style.display = 'table-row';
						document.getElementById('yaleBrownRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("degreeControlTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('degreeControlCompulsiveSerialNo').innerHTML = serialNo+'. '; //document.getElementById('apperanceTask').innerHTML = selectedText;
						document.getElementById('degreeControlCompulsive').innerHTML = window.opener.document.getElementById('degreeControlTask').value;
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