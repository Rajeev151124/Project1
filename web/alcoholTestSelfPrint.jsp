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
									<table width="100%">
									<tr>
										<td width="35%"><div align="left" id="innerOpdDiv">
										<img height="auto" align="left" src="images/Print_logos/logoAndAddress.png" style="margin: 5px;"></div></td>
										<!--<td width="70%"><div align="left" style="font-size: 20px;">&nbsp;<%=util.getHospitalFullName() %></div>
										<div align="left" style="font-size: 12px;">&nbsp;&nbsp;&nbsp;<%=util.getStreetAddress() %><br></div>
										<div align="left" style="font-size: 12px;">&nbsp;&nbsp;&nbsp;<%=util.getMainAddress() %><br></div></td>-->
									</tr>
								</table>
								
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
								<td colSpan="6" ><center><b><h3>THE ALCOHOL USE DISORDERS IDENTIFICATION TEST: SELF-REPORT VERSION</h3></b></center></td>
							</tr>
							<tr style="display:none" id="alcoholSelfRow1" class="break">
    <td></td>
    <td><span id="drinkContainingAlcoholSerialNo"></span>How often do you have a drink containing alcohol?</td>
    <td>:</td>
    <td width="65%"><div id="drinkContainingAlcohol" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="alcoholSelfRow2" class="break">
    <td></td>
    <td><span id="typicalDayDrinkingSerialNo"></span>How many drinks containing alcohol do you have on a typical day when you are drinking?</td>
    <td>:</td>
    <td width="65%"><div id="typicalDayDrinking" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="alcoholSelfRow3" class="break">
    <td></td>
    <td><span id="moreDrinksSerialNo"></span>How often do you have six or more drinks on one occasion?</td>
    <td>:</td>
    <td width="65%"><div id="moreDrinks" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="alcoholSelfRow4" class="break">
    <td></td>
    <td><span id="stopDrinkingSerialNo"></span>How often during the last year have you found that you were not able to stop drinking once you had started?</td>
    <td>:</td>
    <td width="65%"><div id="stopDrinking" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="alcoholSelfRow5" class="break">
    <td></td>
    <td><span id="expectedDrinkingSerialNo"></span>How often during the last year have you failed to do what was normally expected from you because of drinking?</td>
    <td>:</td>
    <td width="65%"><div id="expectedDrinking" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="alcoholSelfRow6" class="break">
    <td></td>
    <td><span id="firstDrinkMorningSerialNo"></span>How often during the last year have you needed a first drink in the morning to get yourself going after a heavy drinking session?</td>
    <td>:</td>
    <td width="65%"><div id="firstDrinkMorning" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="alcoholSelfRow7" class="break">
    <td></td>
    <td><span id="guiltAfterDrinkingSerialNo"></span>How often during the last year have you had a feeling of guilt or remorse after drinking?</td>
    <td>:</td>
    <td width="65%"><div id="guiltAfterDrinking" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="alcoholSelfRow8" class="break">
    <td></td>
    <td><span id="nightBeforeDrinkingSerialNo"></span>How often during the last year have you been unable to remember what happened the night before because you had been drinking?</td>
    <td>:</td>
    <td width="65%"><div id="nightBeforeDrinking" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="alcoholSelfRow9" class="break">
    <td></td>
    <td><span id="someoneInjuredDrinkingSerialNo"></span>Have you or someone else been injured as a result of your drinking?</td>
    <td>:</td>
    <td width="65%"><div id="someoneInjuredDrinking" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="alcoholSelfRow10" class="break">
    <td></td>
    <td><span id="concernedAboutDrinkingSerialNo"></span>Has a relative or friend or a doctor or another health worker been concerned about your drinking or suggested you cut down?</td>
    <td>:</td>
    <td width="65%"><div id="concernedAboutDrinking" style="white-space: pre-line"></div></td>
</tr>

							
							
							
							<tr style="display:none" id="alcoholSelfRow11" class="break">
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
				
				var serialNo = 0;

				if(window.opener.document.getElementById('drinkContainingAlcoholTask') != null && window.opener.document.getElementById('drinkContainingAlcoholTask').value != "") {
				    document.getElementById('alcoholSelfRow11').style.display = 'table-row';
				    document.getElementById('alcoholSelfRow1').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("drinkContainingAlcoholTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('drinkContainingAlcoholTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('drinkContainingAlcoholSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('drinkContainingAlcohol').innerHTML = window.opener.document.getElementById('drinkContainingAlcoholTask').value;
				}

				if(window.opener.document.getElementById('typicalDayDrinkingTask') != null && window.opener.document.getElementById('typicalDayDrinkingTask').value != "") {
				    document.getElementById('alcoholSelfRow11').style.display = 'table-row';
				    document.getElementById('alcoholSelfRow2').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("typicalDayDrinkingTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('typicalDayDrinkingTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('typicalDayDrinkingSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('typicalDayDrinking').innerHTML = window.opener.document.getElementById('typicalDayDrinkingTask').value;
				}

				if(window.opener.document.getElementById('moreDrinksTask') != null && window.opener.document.getElementById('moreDrinksTask').value != "") {
				    document.getElementById('alcoholSelfRow11').style.display = 'table-row';
				    document.getElementById('alcoholSelfRow3').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("moreDrinksTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('moreDrinksTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('moreDrinksSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('moreDrinks').innerHTML = window.opener.document.getElementById('moreDrinksTask').value;
				}

				if(window.opener.document.getElementById('stopDrinkingTask') != null && window.opener.document.getElementById('stopDrinkingTask').value != "") {
				    document.getElementById('alcoholSelfRow11').style.display = 'table-row';
				    document.getElementById('alcoholSelfRow4').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("stopDrinkingTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('stopDrinkingTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('stopDrinkingSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('stopDrinking').innerHTML = window.opener.document.getElementById('stopDrinkingTask').value;
				}

				if(window.opener.document.getElementById('expectedDrinkingTask') != null && window.opener.document.getElementById('expectedDrinkingTask').value != "") {
				    document.getElementById('alcoholSelfRow11').style.display = 'table-row';
				    document.getElementById('alcoholSelfRow5').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("expectedDrinkingTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('expectedDrinkingTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('expectedDrinkingSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('expectedDrinking').innerHTML = window.opener.document.getElementById('expectedDrinkingTask').value;
				}

				if(window.opener.document.getElementById('firstDrinkMorningTask') != null && window.opener.document.getElementById('firstDrinkMorningTask').value != "") {
				    document.getElementById('alcoholSelfRow11').style.display = 'table-row';
				    document.getElementById('alcoholSelfRow6').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("firstDrinkMorningTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('firstDrinkMorningTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('firstDrinkMorningSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('firstDrinkMorning').innerHTML = window.opener.document.getElementById('firstDrinkMorningTask').value;
				}

				if(window.opener.document.getElementById('guiltAfterDrinkingTask') != null && window.opener.document.getElementById('guiltAfterDrinkingTask').value != "") {
				    document.getElementById('alcoholSelfRow11').style.display = 'table-row';
				    document.getElementById('alcoholSelfRow7').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("guiltAfterDrinkingTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('guiltAfterDrinkingTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('guiltAfterDrinkingSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('guiltAfterDrinking').innerHTML = window.opener.document.getElementById('guiltAfterDrinkingTask').value;
				}

				if(window.opener.document.getElementById('nightBeforeDrinkingTask') != null && window.opener.document.getElementById('nightBeforeDrinkingTask').value != "") {
				    document.getElementById('alcoholSelfRow11').style.display = 'table-row';
				    document.getElementById('alcoholSelfRow8').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("nightBeforeDrinkingTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('nightBeforeDrinkingTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('nightBeforeDrinkingSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('nightBeforeDrinking').innerHTML = window.opener.document.getElementById('nightBeforeDrinkingTask').value;
				}

				if(window.opener.document.getElementById('someoneInjuredDrinkingTask') != null && window.opener.document.getElementById('someoneInjuredDrinkingTask').value != "") {
				    document.getElementById('alcoholSelfRow11').style.display = 'table-row';
				    document.getElementById('alcoholSelfRow9').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("someoneInjuredDrinkingTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('someoneInjuredDrinkingTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('someoneInjuredDrinkingSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('someoneInjuredDrinking').innerHTML = window.opener.document.getElementById('someoneInjuredDrinkingTask').value;
				}

				if(window.opener.document.getElementById('concernedAboutDrinkingTask') != null && window.opener.document.getElementById('concernedAboutDrinkingTask').value != "") {
				    document.getElementById('alcoholSelfRow11').style.display = 'table-row';
				    document.getElementById('alcoholSelfRow10').style.display = 'table-row';
				    var skillsSelect = window.opener.document.getElementById("concernedAboutDrinkingTask");
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    //document.getElementById('concernedAboutDrinkingTask').innerHTML = selectedText;
				    serialNo++;
				    document.getElementById('concernedAboutDrinkingSerialNo').innerHTML = serialNo + '. ';
				    document.getElementById('concernedAboutDrinking').innerHTML = window.opener.document.getElementById('concernedAboutDrinkingTask').value;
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