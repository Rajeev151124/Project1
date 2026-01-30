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
								<td colSpan="6" ><center><b><h3>FOLSTEIN MINI-MENTAL STATE EXAMINATION (MMSE)</h3></b></center></td>
							</tr>
							<tr style="display:none" id="folsteinMiniMentalRow1" class="break">
    <td></td>
    <td><span id="firstTaskScoreSerialNo"></span>a) What is today's date?<br>
        &nbsp &nbsp b) What is the month? <br>
        &nbsp &nbsp c) What is the year? <br>
        &nbsp &nbsp d) What is the day of the week today?<br>
        &nbsp &nbsp e) What season is it?</td>
    <td>:</td>
    <td width="65%"><div id="firstTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="folsteinMiniMentalRow2" class="break">
    <td></td>
    <td><span id="secondTaskScoreSerialNo"></span>a) In which country are we?<br>
        &nbsp &nbsp b) In which province are we? <br>
        &nbsp &nbsp c) In which town or city are we? <br>
        &nbsp &nbsp d) In which hospital are we?<br>
        &nbsp &nbsp e) In which floor/clinic/ward are we?</td>
    <td>:</td>
    <td width="65%"><div id="secondTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="folsteinMiniMentalRow3" class="break">
    <td></td>
    <td><span id="thirdTaskScoreSerialNo"></span>Ask if you may test his/her memory. Then say "ball", "flag", "tree" clearly and slowly, about 1 second for each. After you have said all 3 words, ask him/her to repeat them - the first repetition determines the score (0-3):</td>
    <td>:</td>
    <td width="65%"><div id="thirdTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="folsteinMiniMentalRow4" class="break">
    <td></td>
    <td><span id="fourthTaskScoreSerialNo"></span>Ask the individual to begin with 100 and count backwards by 7. Stop after 5 subtractions. Score the correct subtractions.<br>Ask the individual to spell the word "WORLD" backwards. The score is the number of letters in correct position.</td>
    <td>:</td>
    <td width="65%"><div id="fourthTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="folsteinMiniMentalRow5" class="break">
    <td></td>
    <td><span id="fifthTaskScoreSerialNo"></span>Ask the individual to recall the 3 words you previously asked him/her to remember (as in question 3). Score one point for each correct answer</td>
    <td>:</td>
    <td width="65%"><div id="fifthTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="folsteinMiniMentalRow6" class="break">
    <td></td>
    <td><span id="sixthTaskScoreSerialNo"></span>Show the individual a wrist watch and ask him/her what it is. Repeat for pencil.</td>
    <td>:</td>
    <td width="65%"><div id="sixthTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="folsteinMiniMentalRow7" class="break">
    <td></td>
    <td><span id="sevenTaskScoreSerialNo"></span>Tell patient "I am going to say something once and then I want you to repeat it". Then say "No if, ands, or buts"</td>
    <td>:</td>
    <td width="65%"><div id="sevenTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="folsteinMiniMentalRow8" class="break">
    <td></td>
    <td><span id="eightTaskScoreSerialNo"></span>Ask patient to follow this three-stage command "Take the paper in your hand, fold it in half, and put it on the floor".</td>
    <td>:</td>
    <td width="65%"><div id="eightTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="folsteinMiniMentalRow9" class="break">
    <td></td>
    <td><span id="nineTaskScoreSerialNo"></span>Hold up the card reading: "Close your eyes" so the individual can see it clearly. Ask him/her to read it and do what it says. Score correctly only if the individual actually closes his/her eyes.</td>
    <td>:</td>
    <td width="65%"><div id="nineTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="folsteinMiniMentalRow10" class="break">
    <td></td>
    <td><span id="tenTaskScoreSerialNo"></span>Give the individual a piece of paper and ask him/her to write a sentence. It is to be written spontaneously. It must contain a subject and verb and be sensible</td>
    <td>:</td>
    <td width="65%"><div id="tenTaskScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="folsteinMiniMentalRow11" class="break">
    <td></td>
    <td><span id="elevenTaskScoreSerialNo"></span>Give the individual a piece of paper and ask him/her to copy a design of two intersecting shapes. One point is awarded for correctly copying the shapes. All angles on both figures must be present, and the figures must have one overlapping angle.</td>
    <td>:</td>
    <td width="65%"><div id="elevenTaskScore" style="white-space: pre-line"></div></td>
</tr>

							<tr style="display:none" id="folsteinMiniMentalRow12" class="break">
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
						document.getElementById('folsteinMiniMentalRow12').style.display = 'table-row';
						document.getElementById('folsteinMiniMentalRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("firstTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('firstTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('elevated').innerHTML = selectedText;
						document.getElementById('firstTaskScore').innerHTML = window.opener.document.getElementById('firstTask').value;
				    }
					if(window.opener.document.getElementById('secondTask')!=null && window.opener.document.getElementById('secondTask').value!=""){
						document.getElementById('folsteinMiniMentalRow12').style.display = 'table-row';
						document.getElementById('folsteinMiniMentalRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("secondTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('secondTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('secondTask').innerHTML = selectedText;
						document.getElementById('secondTaskScore').innerHTML = window.opener.document.getElementById('secondTask').value;
					}
					if(window.opener.document.getElementById('thirdTask')!=null && window.opener.document.getElementById('thirdTask').value!=""){
						document.getElementById('folsteinMiniMentalRow12').style.display = 'table-row';
						document.getElementById('folsteinMiniMentalRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("thirdTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('thirdTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('thirdTask').innerHTML = selectedText;
						document.getElementById('thirdTaskScore').innerHTML = window.opener.document.getElementById('thirdTask').value;
					}
					if(window.opener.document.getElementById('fourthTask')!=null && window.opener.document.getElementById('fourthTask').value!=""){
						document.getElementById('folsteinMiniMentalRow12').style.display = 'table-row';
						document.getElementById('folsteinMiniMentalRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fourthTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('fourthTaskScoreSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('fourthTask').innerHTML = selectedText;
						document.getElementById('fourthTaskScore').innerHTML = window.opener.document.getElementById('fourthTask').value;
					}
					if(window.opener.document.getElementById('fifthTask')!=null && window.opener.document.getElementById('fifthTask').value!=""){
						document.getElementById('folsteinMiniMentalRow12').style.display = 'table-row';
						document.getElementById('folsteinMiniMentalRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fifthTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fifthTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fifthTask').innerHTML = selectedText;
						document.getElementById('fifthTaskScore').innerHTML = window.opener.document.getElementById('fifthTask').value;
					}
					if(window.opener.document.getElementById('sixthTask')!=null && window.opener.document.getElementById('sixthTask').value!=""){
						document.getElementById('folsteinMiniMentalRow12').style.display = 'table-row';
						document.getElementById('folsteinMiniMentalRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("sixthTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('sixthTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('sixthTask').innerHTML = selectedText;
						document.getElementById('sixthTaskScore').innerHTML = window.opener.document.getElementById('sixthTask').value;
					}
					if(window.opener.document.getElementById('seventhTask')!=null && window.opener.document.getElementById('seventhTask').value!=""){
						document.getElementById('folsteinMiniMentalRow12').style.display = 'table-row';
						document.getElementById('folsteinMiniMentalRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("seventhTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('sevenTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('seventhTask').innerHTML = selectedText;
						document.getElementById('sevenTaskScore').innerHTML = window.opener.document.getElementById('seventhTask').value;
					}
					if(window.opener.document.getElementById('eigthTask')!=null && window.opener.document.getElementById('eigthTask').value!=""){
						document.getElementById('folsteinMiniMentalRow12').style.display = 'table-row';
						document.getElementById('folsteinMiniMentalRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("eigthTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('eightTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('eigthTask').innerHTML = selectedText;
						document.getElementById('eightTaskScore').innerHTML = window.opener.document.getElementById('eigthTask').value;
				      }
				   if(window.opener.document.getElementById('ninthTask')!=null && window.opener.document.getElementById('ninthTask').value!=""){
						document.getElementById('folsteinMiniMentalRow12').style.display = 'table-row';
						document.getElementById('folsteinMiniMentalRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("ninthTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('nineTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('ninthTask').innerHTML = selectedText;
						document.getElementById('nineTaskScore').innerHTML = window.opener.document.getElementById('ninthTask').value;
					}
					if(window.opener.document.getElementById('tenthTask')!=null && window.opener.document.getElementById('tenthTask').value!=""){
						document.getElementById('folsteinMiniMentalRow12').style.display = 'table-row';
						document.getElementById('folsteinMiniMentalRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("tenthTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('tenTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('tenthTask').innerHTML = selectedText;
						document.getElementById('tenTaskScore').innerHTML = window.opener.document.getElementById('tenthTask').value;
					}
					if(window.opener.document.getElementById('elevenTask')!=null && window.opener.document.getElementById('elevenTask').value!=""){
						document.getElementById('folsteinMiniMentalRow12').style.display = 'table-row';
						document.getElementById('folsteinMiniMentalRow11').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("elevenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('elevenTaskScoreSerialNo').innerHTML = serialNo+'. '; //document.getElementById('elevenTask').innerHTML = selectedText;
						document.getElementById('elevenTaskScore').innerHTML = window.opener.document.getElementById('elevenTask').value;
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