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
								<td colSpan="6" ><center><b><h3>ZUNG SELF RATING DEPRESSION SCALE</h3></b></center></td>
							</tr>
							<tr style="display:none" id="zungDepRow1" class="break">
    <td></td>
    <td><span id="firstTaskScoreSerialNo"></span>I feel down hearted and blue</td>
    <td>:</td>
    <td width="65%"><div id="firstTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow2" class="break">
    <td></td>
    <td><span id="secondTaskScoreSerialNo"></span>Morning is the when i feel the best</td>
    <td>:</td>
    <td width="65%"><div id="secondTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow3" class="break">
    <td></td>
    <td><span id="thirdTaskScoreSerialNo"></span>I have crying spells or feel like it</td>
    <td>:</td>
    <td width="65%"><div id="thirdTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow4" class="break">
    <td></td>
    <td><span id="fourthTaskScoreSerialNo"></span>I have trouble sleeping at night</td>
    <td>:</td>
    <td width="65%"><div id="fourthTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow5" class="break">
    <td></td>
    <td><span id="fifthTaskScoreSerialNo"></span>I eat as much as i used to</td>
    <td>:</td>
    <td width="65%"><div id="fifthTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow6" class="break">
    <td></td>
    <td><span id="sixthTaskScoreSerialNo"></span>I still enjoy sex</td>
    <td>:</td>
    <td width="65%"><div id="sixthTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow7" class="break">
    <td></td>
    <td><span id="seventhTaskScoreSerialNo"></span>I notice that i am losing weight</td>
    <td>:</td>
    <td width="65%"><div id="seventhTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow8" class="break">
    <td></td>
    <td><span id="eigthTaskScoreSerialNo"></span>i have trouble with constipation</td>
    <td>:</td>
    <td width="65%"><div id="eigthTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow9" class="break">
    <td></td>
    <td><span id="ninthTaskScoreSerialNo"></span>My heartbeats faster than usual</td>
    <td>:</td>
    <td width="65%"><div id="ninthTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow10" class="break">
    <td></td>
    <td><span id="tenthTaskScoreSerialNo"></span>I get tired for no reason</td>
    <td>:</td>
    <td width="65%"><div id="tenthTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow11" class="break">
    <td></td>
    <td><span id="elevenTaskScoreSerialNo"></span>My mind is as clear as it used to be</td>
    <td>:</td>
    <td width="65%"><div id="elevenTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow12" class="break">
    <td></td>
    <td><span id="tweleTaskScoreSerialNo"></span>I find it easy to do things i used to</td>
    <td>:</td>
    <td width="65%"><div id="tweleTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow13" class="break">
    <td></td>
    <td><span id="thirteenTaskScoreSerialNo"></span>I am restless and cant keep still</td>
    <td>:</td>
    <td width="65%"><div id="thirteenTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow14" class="break">
    <td></td>
    <td><span id="fourteenTaskScoreSerialNo"></span>I feel hopeful about the future</td>
    <td>:</td>
    <td width="65%"><div id="fourteenTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow15" class="break">
    <td></td>
    <td><span id="fifteenTaskScoreSerialNo"></span>I am more irritable than usual</td>
    <td>:</td>
    <td width="65%"><div id="fifteenTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow16" class="break">
    <td></td>
    <td><span id="sixteenTaskScoreSerialNo"></span>I find it easy to make decissions</td>
    <td>:</td>
    <td width="65%"><div id="sixteenTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow17" class="break">
    <td></td>
    <td><span id="seventeenTaskScoreSerialNo"></span>I feel that i am useful and needed</td>
    <td>:</td>
    <td width="65%"><div id="seventeenTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow18" class="break">
    <td></td>
    <td><span id="eighteenTaskScoreSerialNo"></span>My life is pretty full</td>
    <td>:</td>
    <td width="65%"><div id="eighteenTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow19" class="break">
    <td></td>
    <td><span id="ninteenTaskScoreSerialNo"></span>I feel that others would be better off if i were dead</td>
    <td>:</td>
    <td width="65%"><div id="ninteenTaskScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="zungDepRow20" class="break">
    <td></td>
    <td><span id="twentyTaskScoreSerialNo"></span>I still enjoy the things i used to do</td>
    <td>:</td>
    <td width="65%"><div id="twentyTaskScore" style="white-space: pre-line" ></div></td>
</tr>

							<tr style="display:none" id="zungDepressionRow21" class="break">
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
					if(window.opener.document.getElementById('firstTaskScore')!=null && window.opener.document.getElementById('firstTaskScore').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("firstTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('firstTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('activityTask').innerHTML = selectedText;
						document.getElementById('firstTaskScore').innerHTML = window.opener.document.getElementById('firstTask').value;
					}
					if(window.opener.document.getElementById('secondTask')!=null && window.opener.document.getElementById('secondTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("secondTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('secondTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('secondTask').innerHTML = selectedText;
						document.getElementById('secondTaskScore').innerHTML = window.opener.document.getElementById('secondTask').value;
					}
					if(window.opener.document.getElementById('thirdTask')!=null && window.opener.document.getElementById('thirdTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("thirdTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('thirdTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('thirdTask').innerHTML = selectedText;
						document.getElementById('thirdTaskScore').innerHTML = window.opener.document.getElementById('thirdTask').value;
					}
					if(window.opener.document.getElementById('fourthTask')!=null && window.opener.document.getElementById('fourthTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fourthTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('fourthTaskScoreSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('fourthTask').innerHTML = selectedText;
						document.getElementById('fourthTaskScore').innerHTML = window.opener.document.getElementById('fourthTask').value;
					}
					if(window.opener.document.getElementById('fifthTask')!=null && window.opener.document.getElementById('fifthTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fifthTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fifthTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fifthTask').innerHTML = selectedText;
						document.getElementById('fifthTaskScore').innerHTML = window.opener.document.getElementById('fifthTask').value;
					}
					if(window.opener.document.getElementById('sixthTask')!=null && window.opener.document.getElementById('sixthTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("sixthTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('sixthTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('sixthTask').innerHTML = selectedText;
						document.getElementById('sixthTaskScore').innerHTML = window.opener.document.getElementById('sixthTask').value;
					}
					if(window.opener.document.getElementById('seventhTask')!=null && window.opener.document.getElementById('seventhTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("seventhTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('seventhTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('seventhTask').innerHTML = selectedText;
						document.getElementById('seventhTaskScore').innerHTML = window.opener.document.getElementById('seventhTask').value;
					}
					if(window.opener.document.getElementById('eigthTask')!=null && window.opener.document.getElementById('eigthTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("eigthTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('eigthTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('eigthTask').innerHTML = selectedText;
						document.getElementById('eigthTaskScore').innerHTML = window.opener.document.getElementById('eigthTask').value;
					}
					if(window.opener.document.getElementById('ninthTask')!=null && window.opener.document.getElementById('ninthTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("ninthTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('ninthTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('ninthTask').innerHTML = selectedText;
						document.getElementById('ninthTaskScore').innerHTML = window.opener.document.getElementById('ninthTask').value;
					}
					if(window.opener.document.getElementById('tenthTask')!=null && window.opener.document.getElementById('tenthTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("tenthTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('tenthTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('tenthTask').innerHTML = selectedText;
						document.getElementById('tenthTaskScore').innerHTML = window.opener.document.getElementById('tenthTask').value;
					}
					if(window.opener.document.getElementById('elevenTask')!=null && window.opener.document.getElementById('elevenTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow11').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("elevenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('elevenTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('elevenTask').innerHTML = selectedText;
						document.getElementById('elevenTaskScore').innerHTML = window.opener.document.getElementById('elevenTask').value;
					}
					if(window.opener.document.getElementById('tweleTask')!=null && window.opener.document.getElementById('tweleTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow12').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("tweleTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('tweleTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('tweleTask').innerHTML = selectedText;
						document.getElementById('tweleTaskScore').innerHTML = window.opener.document.getElementById('tweleTask').value;
					}
					if(window.opener.document.getElementById('thirteenTask')!=null && window.opener.document.getElementById('thirteenTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow13').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("thirteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('thirteenTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('automatic').innerHTML = selectedText;
						document.getElementById('thirteenTaskScore').innerHTML = window.opener.document.getElementById('thirteenTask').value;
					}
					if(window.opener.document.getElementById('fourteenTask')!=null && window.opener.document.getElementById('fourteenTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow14').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fourteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fourteenTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('behavior').innerHTML = selectedText;
						document.getElementById('fourteenTaskScore').innerHTML = window.opener.document.getElementById('fourteenTask').value;
					}
					if(window.opener.document.getElementById('fifteenTask')!=null && window.opener.document.getElementById('fifteenTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow15').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fifteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fifteenTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('automatic').innerHTML = selectedText;
						document.getElementById('fifteenTaskScore').innerHTML = window.opener.document.getElementById('fifteenTask').value;
					}
					if(window.opener.document.getElementById('sixteenTask')!=null && window.opener.document.getElementById('sixteenTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow16').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("sixteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('sixteenTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('automatic').innerHTML = selectedText;
						document.getElementById('sixteenTaskScore').innerHTML = window.opener.document.getElementById('sixteenTask').value;
					}
					if(window.opener.document.getElementById('seventeenTask')!=null && window.opener.document.getElementById('seventeenTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow17').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("seventeenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('seventeenTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('automatic').innerHTML = selectedText;
						document.getElementById('seventeenTaskScore').innerHTML = window.opener.document.getElementById('seventeenTask').value;
					}
					if(window.opener.document.getElementById('eighteenTask')!=null && window.opener.document.getElementById('eighteenTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow18').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("eighteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('eighteenTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('automatic').innerHTML = selectedText;
						document.getElementById('eighteenTaskScore').innerHTML = window.opener.document.getElementById('eighteenTask').value;
					}
					if(window.opener.document.getElementById('ninteenTask')!=null && window.opener.document.getElementById('ninteenTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow19').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("ninteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('ninteenTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('automatic').innerHTML = selectedText;
						document.getElementById('ninteenTaskScore').innerHTML = window.opener.document.getElementById('ninteenTask').value;
					}
					if(window.opener.document.getElementById('twentyTask')!=null && window.opener.document.getElementById('twentyTask').value!=""){
						document.getElementById('zungDepressionRow21').style.display = 'table-row';
						document.getElementById('zungDepRow20').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("twentyTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('twentyTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('automatic').innerHTML = selectedText;
						document.getElementById('twentyTaskScore').innerHTML = window.opener.document.getElementById('twentyTask').value;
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