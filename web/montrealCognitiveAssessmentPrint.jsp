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
								<td colSpan="6" ><center><b><h3>MONTREAL COGNITIVE ASSESSMENT (MOCA)</h3></b></center></td>
							</tr>
							<tr style="display:none" id="montreakRow1" class="break">
    <td></td>
    <td><span id="visuospatialScoreSerialNo"></span><b>VISUOSPATIAL/EXECUTIVE</b> </td>
    <td>:</td>
    <td width="65%"><div id="visuospatialScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="montreakRow2" class="break">
    <td></td>
    <td><span id="namingScoreSerialNo"></span><b>NAMING(Correct name for given three animals)</b></td>
    <td>:</td>
    <td width="65%"><div id="namingScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="montreakRow3" class="break">
    <td></td>
    <td><span id="digitListSerialNo"></span><b>Read list of digits (1 digit/ sec.)</b>.Subject has to repeat them in the forward order [ ] 2 1 8 5 4 ,Subject has to repeat them in the backward order [ ] 7 4 2</td>
    <td>:</td>
    <td width="65%"><div id="digitList" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="montreakRow4" class="break">
    <td></td>
    <td><span id="lettersListSerialNo"></span><b>Read list of letters.</b> The subject must tap with his hand at each letter A.No points if >= 2 errors [ ] FBACMNAAJKLBAFAKDEAAAJAMOFAAB</td>
    <td>:</td>
    <td width="65%"><div id="lettersList" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="montreakRow5" class="break">
    <td></td>
    <td><span id="subtractionScoreSerialNo"></span>Serial 7 subtraction starting at 100   [ ]93 [ ]86 [ ]79 [ ]72 [ ]65</td>
    <td>:</td>
    <td width="65%"><div id="subtractionScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="montreakRow6" class="break">
    <td></td>
    <td><span id="helpTodaySerialNo"></span><b>a.Repeat :</b> I only know that John is the one to help today.[ ] The cat always hid under the couch when dogs were in the room. [ ]</td>
    <td>:</td>
    <td width="65%"><div id="helpToday" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="montreakRow7" class="break">
    <td></td>
    <td><span id="maximumNumbersSerialNo"></span><b>Fluency </b>/ Name maximum number of words in one minute that begin with the letter F_____[ ] ( N >= 11 words)</td>
    <td>:</td>
    <td width="65%"><div id="maximumNumbers" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="montreakRow8" class="break">
    <td></td>
    <td><span id="abstractionScoreSerialNo"></span><b>ABSTRACTION:</b>Similarity between e.g. banana - orange = fruit  [ ]train - bicycle  [ ]watch - ruler</td>
    <td>:</td>
    <td width="65%"><div id="abstractionScore" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="montreakRow9" class="break">
    <td></td>
    <td><span id="delayedRecallSerialNo"></span><b>DELAYED RECALL:</b>Has to recall words WITH NO CUE</td>
    <td>:</td>
    <td width="65%"><div id="delayedRecall" style="white-space: pre-line" ></div></td>
</tr>
<tr style="display:none" id="montreakRow10" class="break">
    <td></td>
    <td><span id="orientationScoreSerialNo"></span><b>ORIENTATION</b></td>
    <td>:</td>
    <td width="65%"><div id="orientationScore" style="white-space: pre-line" ></div></td>
</tr>

							<tr style="display:none" id="montreakRow11" class="break">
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
					if(window.opener.document.getElementById('visuospatialTask')!=null && window.opener.document.getElementById('visuospatialTask').value!=""){
						document.getElementById('montreakRow11').style.display = 'table-row';
						document.getElementById('montreakRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("visuospatialTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('visuospatialScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('elevated').innerHTML = selectedText;
						document.getElementById('visuospatialScore').innerHTML = window.opener.document.getElementById('visuospatialTask').value;
				    }
					if(window.opener.document.getElementById('namingTask')!=null && window.opener.document.getElementById('namingTask').value!=""){
						document.getElementById('montreakRow11').style.display = 'table-row';
						document.getElementById('montreakRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("namingTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('namingScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('increased').innerHTML = selectedText;
						document.getElementById('namingScore').innerHTML = window.opener.document.getElementById('namingTask').value;
					}
					if(window.opener.document.getElementById('digitListTask')!=null && window.opener.document.getElementById('digitListTask').value!=""){
						document.getElementById('montreakRow11').style.display = 'table-row';
						document.getElementById('montreakRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("digitListTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('digitListSerialNo').innerHTML = serialNo+'. '; //document.getElementById('interest').innerHTML = selectedText;
						document.getElementById('digitList').innerHTML = window.opener.document.getElementById('digitListTask').value;
					}
					if(window.opener.document.getElementById('lettersListTask')!=null && window.opener.document.getElementById('lettersListTask').value!=""){
						document.getElementById('montreakRow11').style.display = 'table-row';
						document.getElementById('montreakRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("lettersListTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('lettersListSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('sleepTask').innerHTML = selectedText;
						document.getElementById('lettersList').innerHTML = window.opener.document.getElementById('lettersListTask').value;
					}
					if(window.opener.document.getElementById('subtractionTask')!=null && window.opener.document.getElementById('subtractionTask').value!=""){
						document.getElementById('montreakRow11').style.display = 'table-row';
						document.getElementById('montreakRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("subtractionTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('subtractionScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('irritableTask').innerHTML = selectedText;
						document.getElementById('subtractionScore').innerHTML = window.opener.document.getElementById('subtractionTask').value;
					}
					if(window.opener.document.getElementById('helpTodayTask')!=null && window.opener.document.getElementById('helpTodayTask').value!=""){
						document.getElementById('montreakRow11').style.display = 'table-row';
						document.getElementById('montreakRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("helpTodayTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('helpTodaySerialNo').innerHTML = serialNo+'. '; //document.getElementById('speechTask').innerHTML = selectedText;
						document.getElementById('helpToday').innerHTML = window.opener.document.getElementById('helpTodayTask').value;
					}
					if(window.opener.document.getElementById('numbersTask')!=null && window.opener.document.getElementById('numbersTask').value!=""){
						document.getElementById('montreakRow11').style.display = 'table-row';
						document.getElementById('montreakRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("numbersTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('maximumNumbersSerialNo').innerHTML = serialNo+'. '; //document.getElementById('languageTask').innerHTML = selectedText;
						document.getElementById('maximumNumbers').innerHTML = window.opener.document.getElementById('numbersTask').value;
					}
					if(window.opener.document.getElementById('abstractionTask')!=null && window.opener.document.getElementById('abstractionTask').value!=""){
						document.getElementById('montreakRow11').style.display = 'table-row';
						document.getElementById('montreakRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("abstractionTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('abstractionScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('behaviour').innerHTML = selectedText;
						document.getElementById('abstractionScore').innerHTML = window.opener.document.getElementById('abstractionTask').value;
				      }
				   if(window.opener.document.getElementById('delayedRecallTask')!=null && window.opener.document.getElementById('delayedRecallTask').value!=""){
						document.getElementById('montreakRow11').style.display = 'table-row';
						document.getElementById('montreakRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("delayedRecallTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('delayedRecallSerialNo').innerHTML = serialNo+'. '; //document.getElementById('contentTask').innerHTML = selectedText;
						document.getElementById('delayedRecall').innerHTML = window.opener.document.getElementById('delayedRecallTask').value;
					}
					if(window.opener.document.getElementById('orientationTask')!=null && window.opener.document.getElementById('orientationTask').value!=""){
						document.getElementById('montreakRow11').style.display = 'table-row';
						document.getElementById('montreakRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("orientationTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('orientationScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('apperanceTask').innerHTML = selectedText;
						document.getElementById('orientationScore').innerHTML = window.opener.document.getElementById('orientationTask').value;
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