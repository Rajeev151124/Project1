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
								<td colSpan="6" ><center><b><h3>ADULT ADHD SELF-REPORT(ASRS-V1.1) SYMPTON CHECKLIST</h3></b></center></td>
							</tr>
							<tr style="display:none" id="adultSelfReportRow1" class="break">
    <td></td>
    <td><span id="firstTaskScoreSerialNo"></span>How often do you have trouble wrapping up the final details of a project, once the challenging parts have been done?</td>
    <td>:</td>
    <td width="65%"><div id="firstTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow2" class="break">
    <td></td>
    <td><span id="secondTaskScoreSerialNo"></span>How often do you have difficulty getting things in order when you have to do a task that requires organization?</td>
    <td>:</td>
    <td width="65%"><div id="secondTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow3" class="break">
    <td></td>
    <td><span id="thirdTaskScoreSerialNo"></span>How often do you have problems remembering appointments or obligations?</td>
    <td>:</td>
    <td width="65%"><div id="thirdTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow4" class="break">
    <td></td>
    <td><span id="fourthTaskScoreSerialNo"></span>When you have a task that requires a lot of thought, how often do you avoid or delay getting started?</td>
    <td>:</td>
    <td width="65%"><div id="fourthTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow5" class="break">
    <td></td>
    <td><span id="fifthTaskScoreSerialNo"></span>How often do you fidget or squirm with your hands or feet when you have to sit down for a long time?</td>
    <td>:</td>
    <td width="65%"><div id="fifthTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow6" class="break">
    <td></td>
    <td><span id="sixthTaskScoreSerialNo"></span>How often do you feel overly active and compelled to do things, like you were driven by a motor?</td>
    <td>:</td>
    <td width="65%"><div id="sixthTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow7" class="break">
    <td></td>
    <td><span id="sevenTaskScoreSerialNo"></span>How often do you make careless mistakes when you have to work on a boring or difficult project?</td>
    <td>:</td>
    <td width="65%"><div id="sevenTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow8" class="break">
    <td></td>
    <td><span id="eightTaskScoreSerialNo"></span>How often do you have difficulty keeping your attention when you are doing boring or repetitive work?</td>
    <td>:</td>
    <td width="65%"><div id="eightTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow9" class="break">
    <td></td>
    <td><span id="nineTaskScoreSerialNo"></span>How often do you have difficulty concentrating on what people say to you, even when they are speaking to you directly?</td>
    <td>:</td>
    <td width="65%"><div id="nineTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow10" class="break">
    <td></td>
    <td><span id="tenTaskScoreSerialNo"></span>How often do you misplace or have difficulty finding things at home or at work?</td>
    <td>:</td>
    <td width="65%"><div id="tenTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow11" class="break">
    <td></td>
    <td><span id="elevenTaskScoreSerialNo"></span>How often are you distracted by activity or noise around you?</td>
    <td>:</td>
    <td width="65%"><div id="elevenTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow12" class="break">
    <td></td>
    <td><span id="twelveTaskScoreSerialNo"></span>How often do you leave your seat in meetings or other situations in which you are expected to remain seated?</td>
    <td>:</td>
    <td width="65%"><div id="twelveTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow13" class="break">
    <td></td>
    <td><span id="thirteenTaskScoreSerialNo"></span>How often do you feel restless or fidgety?</td>
    <td>:</td>
    <td width="65%"><div id="thirteenTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow14" class="break">
    <td></td>
    <td><span id="fourteenTaskScoreSerialNo"></span>How often do you have difficulty unwinding and relaxing when you have time to yourself?</td>
    <td>:</td>
    <td width="65%"><div id="fourteenTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow15" class="break">
    <td></td>
    <td><span id="fifteenTaskScoreSerialNo"></span>How often do you find yourself talking too much when you are in social situations?</td>
    <td>:</td>
    <td width="65%"><div id="fifteenTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow16" class="break">
    <td></td>
    <td><span id="sixteenTaskScoreSerialNo"></span>When you're in a conversation, how often do you find yourself finishing the sentences of the people you are talking to, before they can finish them themselves?</td>
    <td>:</td>
    <td width="65%"><div id="sixteenTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow17" class="break">
    <td></td>
    <td><span id="seventeenTaskScoreSerialNo"></span>How often do you have difficulty waiting your turn in situations when turn taking is required?</td>
    <td>:</td>
    <td width="65%"><div id="seventeenTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="adultSelfReportRow18" class="break">
    <td></td>
    <td><span id="eighteenTaskScoreSerialNo"></span>How often do you interrupt others when they are busy?</td>
    <td>:</td>
    <td width="65%"><div id="eighteenTaskScore" style="white-space: pre-line"></div></td>
</tr>

							
							<tr style="display:none" id="adultSelfReportRow19" class="break">
								<td></td>
								<td></td><td><b>Total:&nbsp;</b></td>
								<td width="65%"><div id="total" style="white-space: pre-line" ></div></td>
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
					if(window.opener.document.getElementById('firstTask')!=null && window.opener.document.getElementById('firstTask').value!=""){
						document.getElementById('adultSelfReportRow19').style.display = 'table-row';
						document.getElementById('adultSelfReportRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("firstTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('elevated').innerHTML = selectedText;
						serialNo++;
					document.getElementById('firstTaskScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('firstTaskScore').innerHTML = window.opener.document.getElementById('firstTask').value;
				    }
					if(window.opener.document.getElementById('secondTask')!=null && window.opener.document.getElementById('secondTask').value!=""){
						document.getElementById('adultSelfReportRow19').style.display = 'table-row';
						document.getElementById('adultSelfReportRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("secondTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('secondTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('secondTaskScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('secondTaskScore').innerHTML = window.opener.document.getElementById('secondTask').value;
					}if(window.opener.document.getElementById('thirdTask')!=null && window.opener.document.getElementById('thirdTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow3').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("thirdTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('thirdTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('thirdTaskScore').innerHTML = window.opener.document.getElementById('thirdTask').value;
					}

					if(window.opener.document.getElementById('fourthTask')!=null && window.opener.document.getElementById('fourthTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow4').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("fourthTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('fourthTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('fourthTaskScore').innerHTML = window.opener.document.getElementById('fourthTask').value;
					}

					if(window.opener.document.getElementById('fifthTask')!=null && window.opener.document.getElementById('fifthTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow5').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("fifthTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('fifthTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('fifthTaskScore').innerHTML = window.opener.document.getElementById('fifthTask').value;
					}

					if(window.opener.document.getElementById('sixthTask')!=null && window.opener.document.getElementById('sixthTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow6').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("sixthTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('sixthTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('sixthTaskScore').innerHTML = window.opener.document.getElementById('sixthTask').value;
					}

					if(window.opener.document.getElementById('seventhTask')!=null && window.opener.document.getElementById('seventhTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow7').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("seventhTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('sevenTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('sevenTaskScore').innerHTML = window.opener.document.getElementById('seventhTask').value;
					}

					if(window.opener.document.getElementById('eigthTask')!=null && window.opener.document.getElementById('eigthTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow8').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("eigthTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('eightTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('eightTaskScore').innerHTML = window.opener.document.getElementById('eigthTask').value;
					}

					if(window.opener.document.getElementById('ninthTask')!=null && window.opener.document.getElementById('ninthTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow9').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("ninthTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('nineTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('nineTaskScore').innerHTML = window.opener.document.getElementById('ninthTask').value;
					}

					if(window.opener.document.getElementById('tenthTask')!=null && window.opener.document.getElementById('tenthTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow10').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("tenthTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('tenTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('tenTaskScore').innerHTML = window.opener.document.getElementById('tenthTask').value;
					}

					if(window.opener.document.getElementById('elevenTask')!=null && window.opener.document.getElementById('elevenTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow11').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("elevenTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('elevenTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('elevenTaskScore').innerHTML = window.opener.document.getElementById('elevenTask').value;
					}

					if(window.opener.document.getElementById('twelveTask')!=null && window.opener.document.getElementById('twelveTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow12').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("twelveTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('twelveTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('twelveTaskScore').innerHTML = window.opener.document.getElementById('twelveTask').value;
					}

					if(window.opener.document.getElementById('thirteenTask')!=null && window.opener.document.getElementById('thirteenTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow13').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("thirteenTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('thirteenTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('thirteenTaskScore').innerHTML = window.opener.document.getElementById('thirteenTask').value;
					}

					if(window.opener.document.getElementById('fourteenTask')!=null && window.opener.document.getElementById('fourteenTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow14').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("fourteenTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('fourteenTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('fourteenTaskScore').innerHTML = window.opener.document.getElementById('fourteenTask').value;
					}

					if(window.opener.document.getElementById('fifteenTask')!=null && window.opener.document.getElementById('fifteenTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow15').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("fifteenTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('fifteenTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('fifteenTaskScore').innerHTML = window.opener.document.getElementById('fifteenTask').value;
					}

					if(window.opener.document.getElementById('sixteenTask')!=null && window.opener.document.getElementById('sixteenTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow16').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("sixteenTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('sixteenTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('sixteenTaskScore').innerHTML = window.opener.document.getElementById('sixteenTask').value;
					}

					if(window.opener.document.getElementById('seventeenTask')!=null && window.opener.document.getElementById('seventeenTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow17').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("seventeenTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('seventeenTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('seventeenTaskScore').innerHTML = window.opener.document.getElementById('seventeenTask').value;
					}

					if(window.opener.document.getElementById('eighteenTask')!=null && window.opener.document.getElementById('eighteenTask').value!=""){
					    document.getElementById('adultSelfReportRow19').style.display = 'table-row';
					    document.getElementById('adultSelfReportRow18').style.display = 'table-row';
					    var skillsSelect = window.opener.document.getElementById("eighteenTask");
					    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					    serialNo++;
					    document.getElementById('eighteenTaskScoreSerialNo').innerHTML = serialNo + '. ';
					    document.getElementById('eighteenTaskScore').innerHTML = window.opener.document.getElementById('eighteenTask').value;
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