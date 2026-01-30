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
								<br><br>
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
								<td colSpan="6" ><center><b><h3>LIEBOWITZ SOCIAL PHOBIA SYMPTOM SCALE</h3></b></center></td>
							</tr>
							<tr style="display:none" id="liebowitzRow1" class="break">
    <td></td>
    <td><span id="fearOneSerialNo"></span>Using a telephone in public</td>
    <td>:</td>
    <td width="50%"><div id="fearOne" style="white-space: pre-line"></div></td>
    <td width="50%"><div id="avoidanceOne" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow2" class="break">
    <td></td>
    <td><span id="fearTwoSerialNo"></span>Participating in a small group activity</td>
    <td>:</td>
    <td width="65%"><div id="fearTwo" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceTwo" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow3" class="break">
    <td></td>
    <td><span id="fearThreeSerialNo"></span>Eating in public</td>
    <td>:</td>
    <td width="65%"><div id="fearThree" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceThree" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow4" class="break">
    <td></td>
    <td><span id="fearFourSerialNo"></span>Drinking with others</td>
    <td>:</td>
    <td width="65%"><div id="fearFour" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceFour" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow5" class="break">
    <td></td>
    <td><span id="fearFiveSerialNo"></span>Talking to someone in authority</td>
    <td>:</td>
    <td width="65%"><div id="fearFive" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceFive" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow6" class="break">
    <td></td>
    <td><span id="fearSixSerialNo"></span>Acting, performing, or speaking in front of an audience</td>
    <td>:</td>
    <td width="65%"><div id="fearSix" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceSix" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow7" class="break">
    <td></td>
    <td><span id="fearSevenSerialNo"></span>Going to a party</td>
    <td>:</td>
    <td width="65%"><div id="fearSeven" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceSeven" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow8" class="break">
    <td></td>
    <td><span id="fearEightSerialNo"></span>Working while being observed</td>
    <td>:</td>
    <td width="65%"><div id="fearEight" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceEight" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow9" class="break">
    <td></td>
    <td><span id="fearNineSerialNo"></span>Writing while being observed</td>
    <td>:</td>
    <td width="65%"><div id="fearNine" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceNine" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow10" class="break">
    <td></td>
    <td><span id="fearTenSerialNo"></span>Calling someone you don't know very well</td>
    <td>:</td>
    <td width="65%"><div id="fearTen" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceTen" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow11" class="break">
    <td></td>
    <td><span id="fearElevenSerialNo"></span>Talking face to face with someone you don't know very well</td>
    <td>:</td>
    <td width="65%"><div id="fearEleven" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceEleven" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow12" class="break">
    <td></td>
    <td><span id="fearTwelveSerialNo"></span>Meeting strangers</td>
    <td>:</td>
    <td width="65%"><div id="fearTwelve" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceTwelve" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow13" class="break">
    <td></td>
    <td><span id="fearThirteenSerialNo"></span>Urinating in a public bathroom</td>
    <td>:</td>
    <td width="65%"><div id="fearThirteen" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceThirteen" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow14" class="break">
    <td></td>
    <td><span id="fearFourteenSerialNo"></span>Entering a room when others are already seated</td>
    <td>:</td>
    <td width="65%"><div id="fearFourteen" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceFourteen" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow15" class="break">
    <td></td>
    <td><span id="fearFifteenSerialNo"></span>Being the center of attention</td>
    <td>:</td>
    <td width="65%"><div id="fearFifteen" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceFifteen" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow16" class="break">
    <td></td>
    <td><span id="fearSixteenSerialNo"></span>Speaking up at a meeting</td>
    <td>:</td>
    <td width="65%"><div id="fearSixteen" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceSixteen" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow17" class="break">
    <td></td>
    <td><span id="fearSeventeenSerialNo"></span>Taking a test of your ability, skill, or knowledge</td>
    <td>:</td>
    <td width="65%"><div id="fearSeventeen" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceSeventeen" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow18" class="break">
    <td></td>
    <td><span id="fearEighteenSerialNo"></span>Expressing disagreement or disapproval to someone you don't know very well</td>
    <td>:</td>
    <td width="65%"><div id="fearEighteen" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceEighteen" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow19" class="break">
    <td></td>
    <td><span id="fearNineteenSerialNo"></span>Looking someone who you don't know very well straight in the eyes</td>
    <td>:</td>
    <td width="65%"><div id="fearNineteen" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceNineteen" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow20" class="break">
    <td></td>
    <td><span id="fearTwentySerialNo"></span>Giving a prepared oral talk to a group</td>
    <td>:</td>
    <td width="65%"><div id="fearTwenty" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceTwenty" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow21" class="break">
    <td></td>
    <td><span id="fearTwentyOneSerialNo"></span>Trying to make someone's acquaintance for the purpose of a romantic/sexual relationship</td>
    <td>:</td>
    <td width="65%"><div id="fearTwentyOne" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceTwentyOne" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow22" class="break">
    <td></td>
    <td><span id="fearTwentyTwoSerialNo"></span>Returning goods to a store for a refund</td>
    <td>:</td>
    <td width="65%"><div id="fearTwentyTwo" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceTwentyTwo" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow23" class="break">
    <td></td>
    <td><span id="fearTwentyThreeSerialNo"></span>Giving a party</td>
    <td>:</td>
    <td width="65%"><div id="fearTwentyThree" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceTwentyThree" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="liebowitzRow24" class="break">
    <td></td>
    <td><span id="fearTwentyFourSerialNo"></span>Resisting a high pressure sales person</td>
    <td>:</td>
    <td width="65%"><div id="fearTwentyFour" style="white-space: pre-line"></div></td>
    <td width="65%"><div id="avoidanceTwentyFour" style="white-space: pre-line"></div></td>
</tr>

							
							<tr style="display:none" id="liebowitzRow25" class="break">
								<td></td>
								<td></td><td><b>Total Score:&nbsp;</b></td>
								<td width="65%"><div id="totalFear" style="white-space: pre-line" ></div></td>
							<!--<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>-->
							<td style="display:none" id="liebowitzRow26" class="break">
							<!--	<td></td><td><b>Total Score:&nbsp;</b></td>-->
								<div id="totalAvoidance" style="white-space: pre-line" ></div>
							<!--<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>
							<tr><td colSpan="4"></td></tr>-->
								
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
					if(window.opener.document.getElementById('fearOneTask')!=null && window.opener.document.getElementById('fearOneTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearOneTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearOneSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearOneTask').innerHTML = selectedText;
						document.getElementById('fearOne').innerHTML = window.opener.document.getElementById('fearOneTask').value;
				    }
					if(window.opener.document.getElementById('avoidanceOneTask')!=null && window.opener.document.getElementById('avoidanceOneTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceOneTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceOneSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceOneTask').innerHTML = selectedText;
						document.getElementById('avoidanceOne').innerHTML = window.opener.document.getElementById('avoidanceOneTask').value;
					}
					if(window.opener.document.getElementById('fearTwoTask')!=null && window.opener.document.getElementById('fearTwoTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearTwoTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearTwoSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearTwoTask').innerHTML = selectedText;
						document.getElementById('fearTwo').innerHTML = window.opener.document.getElementById('fearTwoTask').value;
					}
					if(window.opener.document.getElementById('avoidanceTwoTask')!=null && window.opener.document.getElementById('avoidanceTwoTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceTwoTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//serialNo++;document.getElementById('avoidanceTwoSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('avoidanceTwoTask').innerHTML = selectedText;
						document.getElementById('avoidanceTwo').innerHTML = window.opener.document.getElementById('avoidanceTwoTask').value;
					}
					if(window.opener.document.getElementById('fearThreeTask')!=null && window.opener.document.getElementById('fearThreeTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearThreeTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearThreeSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearThreeTask').innerHTML = selectedText;
						document.getElementById('fearThree').innerHTML = window.opener.document.getElementById('fearThreeTask').value;
					}
					if(window.opener.document.getElementById('avoidanceThreeTask')!=null && window.opener.document.getElementById('avoidanceThreeTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceThreeTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceThreeSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceThreeTask').innerHTML = selectedText;
						document.getElementById('avoidanceThree').innerHTML = window.opener.document.getElementById('avoidanceThreeTask').value;
					}
					if(window.opener.document.getElementById('fearFourTask')!=null && window.opener.document.getElementById('fearFourTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearFourTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearFourSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearFourTask').innerHTML = selectedText;
						document.getElementById('fearFour').innerHTML = window.opener.document.getElementById('fearFourTask').value;
					}
					if(window.opener.document.getElementById('avoidanceFourTask')!=null && window.opener.document.getElementById('avoidanceFourTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceFourTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceFourSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceFourTask').innerHTML = selectedText;
						document.getElementById('avoidanceFour').innerHTML = window.opener.document.getElementById('avoidanceFourTask').value;
				      }
				   if(window.opener.document.getElementById('fearFiveTask')!=null && window.opener.document.getElementById('fearFiveTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearFiveTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearFiveSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearFiveTask').innerHTML = selectedText;
						document.getElementById('fearFive').innerHTML = window.opener.document.getElementById('fearFiveTask').value;
					}
					if(window.opener.document.getElementById('avoidanceFiveTask')!=null && window.opener.document.getElementById('avoidanceFiveTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceFiveTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceFiveSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceFiveTask').innerHTML = selectedText;
						document.getElementById('avoidanceFive').innerHTML = window.opener.document.getElementById('avoidanceFiveTask').value;
					}
					if(window.opener.document.getElementById('fearSixTask')!=null && window.opener.document.getElementById('fearSixTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearSixTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearSixSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearSixTask').innerHTML = selectedText;
						document.getElementById('fearSix').innerHTML = window.opener.document.getElementById('fearSixTask').value;
					}
					if(window.opener.document.getElementById('avoidanceSixTask')!=null && window.opener.document.getElementById('avoidanceSixTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceSixTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceSixSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceSixTask').innerHTML = selectedText;
						document.getElementById('avoidanceSix').innerHTML = window.opener.document.getElementById('avoidanceSixTask').value;
					}
					if(window.opener.document.getElementById('fearSevenTask')!=null && window.opener.document.getElementById('fearSevenTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearSevenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearSevenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearSevenTask').innerHTML = selectedText;
						document.getElementById('fearSeven').innerHTML = window.opener.document.getElementById('fearSevenTask').value;
					}
					if(window.opener.document.getElementById('avoidanceSevenTask')!=null && window.opener.document.getElementById('avoidanceSevenTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceSevenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceSevenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceSevenTask').innerHTML = selectedText;
						document.getElementById('avoidanceSeven').innerHTML = window.opener.document.getElementById('avoidanceSevenTask').value;
					}
					if(window.opener.document.getElementById('fearEightTask')!=null && window.opener.document.getElementById('fearEightTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearEightTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearEightSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearEightTask').innerHTML = selectedText;
						document.getElementById('fearEight').innerHTML = window.opener.document.getElementById('fearEightTask').value;
				      }
				   if(window.opener.document.getElementById('avoidanceEightTask')!=null && window.opener.document.getElementById('avoidanceEightTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceEightTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceEightSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceEightTask').innerHTML = selectedText;
						document.getElementById('avoidanceEight').innerHTML = window.opener.document.getElementById('avoidanceEightTask').value;
					}
					if(window.opener.document.getElementById('fearNineTask')!=null && window.opener.document.getElementById('fearNineTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearNineTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearNineSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearNineTask').innerHTML = selectedText;
						document.getElementById('fearNine').innerHTML = window.opener.document.getElementById('fearNineTask').value;
					}
					if(window.opener.document.getElementById('avoidanceNineTask')!=null && window.opener.document.getElementById('avoidanceNineTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceNineTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceNineSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceNineTask').innerHTML = selectedText;
						document.getElementById('avoidanceNine').innerHTML = window.opener.document.getElementById('avoidanceNineTask').value;
					}
					if(window.opener.document.getElementById('fearTenTask')!=null && window.opener.document.getElementById('fearTenTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearTenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearTenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearTenTask').innerHTML = selectedText;
						document.getElementById('fearTen').innerHTML = window.opener.document.getElementById('fearTenTask').value;
					}
		
					if(window.opener.document.getElementById('avoidanceTenTask')!=null && window.opener.document.getElementById('avoidanceTenTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceTenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceTenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceTenTask').innerHTML = selectedText;
						document.getElementById('avoidanceTen').innerHTML = window.opener.document.getElementById('avoidanceTenTask').value;
					}
					if(window.opener.document.getElementById('fearElevenTask')!=null && window.opener.document.getElementById('fearElevenTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow11').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearElevenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearElevenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearElevenTask').innerHTML = selectedText;
						document.getElementById('fearEleven').innerHTML = window.opener.document.getElementById('fearElevenTask').value;
					}
					if(window.opener.document.getElementById('avoidanceElevenTask')!=null && window.opener.document.getElementById('avoidanceElevenTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow11').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceElevenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceElevenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceElevenTask').innerHTML = selectedText;
						document.getElementById('avoidanceEleven').innerHTML = window.opener.document.getElementById('avoidanceElevenTask').value;
					}
					if(window.opener.document.getElementById('fearTwelveTask')!=null && window.opener.document.getElementById('fearTwelveTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow12').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearTwelveTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearTwelveSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearTwelveTask').innerHTML = selectedText;
						document.getElementById('fearTwelve').innerHTML = window.opener.document.getElementById('fearTwelveTask').value;
					}
					
					
					
					if(window.opener.document.getElementById('avoidanceTwelveTask')!=null && window.opener.document.getElementById('avoidanceTwelveTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow12').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceTwelveTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceTwelveSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceTwelveTask').innerHTML = selectedText;
						document.getElementById('avoidanceTwelve').innerHTML = window.opener.document.getElementById('avoidanceTwelveTask').value;
				    }
					if(window.opener.document.getElementById('fearThirteenTask')!=null && window.opener.document.getElementById('fearThirteenTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow13').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearThirteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearThirteenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearThirteenTask').innerHTML = selectedText;
						document.getElementById('fearThirteen').innerHTML = window.opener.document.getElementById('fearThirteenTask').value;
					}
					if(window.opener.document.getElementById('avoidanceThirteenTask')!=null && window.opener.document.getElementById('avoidanceThirteenTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow13').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceThirteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceThirteenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceThirteenTask').innerHTML = selectedText;
						document.getElementById('avoidanceThirteen').innerHTML = window.opener.document.getElementById('avoidanceThirteenTask').value;
					}
					if(window.opener.document.getElementById('fearFourteenTask')!=null && window.opener.document.getElementById('fearFourteenTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow14').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearFourteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					serialNo++;document.getElementById('fearFourteenSerialNo').innerHTML = serialNo+'. '; //	document.getElementById('fearFourteenTask').innerHTML = selectedText;
						document.getElementById('fearFourteen').innerHTML = window.opener.document.getElementById('fearFourteenTask').value;
					}
					if(window.opener.document.getElementById('avoidanceFourteenTask')!=null && window.opener.document.getElementById('avoidanceFourteenTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow14').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceFourteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceFourteenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceFourteenTask').innerHTML = selectedText;
						document.getElementById('avoidanceFourteen').innerHTML = window.opener.document.getElementById('avoidanceFourteenTask').value;
					}
					if(window.opener.document.getElementById('fearFfifteenTask')!=null && window.opener.document.getElementById('fearFfifteenTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow15').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearFfifteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('generalWellBeingSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearFfifteenTask').innerHTML = selectedText;
						//document.getElementById('fearFfifteen').innerHTML = window.opener.document.getElementById('fearFfifteenTask').value;
					}
					if(window.opener.document.getElementById('avoidanceFifteenTask')!=null && window.opener.document.getElementById('avoidanceFifteenTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow15').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceFifteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceFifteenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceFifteenTask').innerHTML = selectedText;
						document.getElementById('avoidanceFifteen').innerHTML = window.opener.document.getElementById('avoidanceFifteenTask').value;
					}
					if(window.opener.document.getElementById('fearSixteenTask')!=null && window.opener.document.getElementById('fearSixteenTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow16').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearSixteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearSixteenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearSixteenTask').innerHTML = selectedText;
						document.getElementById('fearSixteen').innerHTML = window.opener.document.getElementById('fearSixteenTask').value;
				      }
				   if(window.opener.document.getElementById('avoidanceSixteenTask')!=null && window.opener.document.getElementById('avoidanceSixteenTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow16').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceSixteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceSixteenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceSixteenTask').innerHTML = selectedText;
						document.getElementById('avoidanceSixteen').innerHTML = window.opener.document.getElementById('avoidanceSixteenTask').value;
					}
					if(window.opener.document.getElementById('fearSeventeenTask')!=null && window.opener.document.getElementById('fearSeventeenTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow17').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearSeventeenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearSeventeenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearSeventeenTask').innerHTML = selectedText;
						document.getElementById('fearSeventeen').innerHTML = window.opener.document.getElementById('fearSeventeenTask').value;
					}
					if(window.opener.document.getElementById('avoidanceSeventeenTask')!=null && window.opener.document.getElementById('avoidanceSeventeenTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow17').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceSeventeenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceSeventeenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceSeventeenTask').innerHTML = selectedText;
						document.getElementById('avoidanceSeventeen').innerHTML = window.opener.document.getElementById('avoidanceSeventeenTask').value;
					}
					if(window.opener.document.getElementById('fearEighteenTask')!=null && window.opener.document.getElementById('fearEighteenTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow18').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearEighteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearEighteenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearEighteenTask').innerHTML = selectedText;
						document.getElementById('fearEighteen').innerHTML = window.opener.document.getElementById('fearEighteenTask').value;
					}
					if(window.opener.document.getElementById('avoidanceEighteenTask')!=null && window.opener.document.getElementById('avoidanceEighteenTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow18').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceEighteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceEighteenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceEighteenTask').innerHTML = selectedText;
						document.getElementById('avoidanceEighteen').innerHTML = window.opener.document.getElementById('avoidanceEighteenTask').value;
					}
					if(window.opener.document.getElementById('fearNineteenTask')!=null && window.opener.document.getElementById('fearNineteenTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow19').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearNineteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearNineteenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearNineteenTask').innerHTML = selectedText;
						document.getElementById('fearNineteen').innerHTML = window.opener.document.getElementById('fearNineteenTask').value;
					}
					if(window.opener.document.getElementById('avoidanceNineteenTask')!=null && window.opener.document.getElementById('avoidanceNineteenTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow19').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceNineteenTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceNineteenSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceNineteenTask').innerHTML = selectedText;
						document.getElementById('avoidanceNineteen').innerHTML = window.opener.document.getElementById('avoidanceNineteenTask').value;
				      }
				   if(window.opener.document.getElementById('fearTwentyTask')!=null && window.opener.document.getElementById('fearTwentyTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow20').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearTwentyTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearTwentySerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearTwentyTask').innerHTML = selectedText;
						document.getElementById('fearTwenty').innerHTML = window.opener.document.getElementById('fearTwentyTask').value;
					}
					if(window.opener.document.getElementById('avoidanceTwentyTask')!=null && window.opener.document.getElementById('avoidanceTwentyTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow20').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceTwentyTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceTwentySerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceTwentyTask').innerHTML = selectedText;
						document.getElementById('avoidanceTwenty').innerHTML = window.opener.document.getElementById('avoidanceTwentyTask').value;
					}
					if(window.opener.document.getElementById('fearTwentyOneTask')!=null && window.opener.document.getElementById('fearTwentyOneTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow21').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearTwentyOneTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearTwentyOneSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearTwentyOneTask').innerHTML = selectedText;
						document.getElementById('fearTwentyOne').innerHTML = window.opener.document.getElementById('fearTwentyOneTask').value;
					}
					if(window.opener.document.getElementById('avoidanceTwentyOneTask')!=null && window.opener.document.getElementById('avoidanceTwentyOneTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow21').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceTwentyOneTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceTwentyOneSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceTwentyOneTask').innerHTML = selectedText;
						document.getElementById('avoidanceTwentyOne').innerHTML = window.opener.document.getElementById('avoidanceTwentyOneTask').value;
					}
		
					if(window.opener.document.getElementById('fearTwentyTwoTask')!=null && window.opener.document.getElementById('fearTwentyTwoTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow22').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearTwentyTwoTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearTwentyTwoSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearTwentyTwoTask').innerHTML = selectedText;
						document.getElementById('fearTwentyTwo').innerHTML = window.opener.document.getElementById('fearTwentyTwoTask').value;
					}
					if(window.opener.document.getElementById('avoidanceTwentyTwoTask')!=null && window.opener.document.getElementById('avoidanceTwentyTwoTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow22').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceTwentyTwoTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceTwentyTwoSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceTwentyTwoTask').innerHTML = selectedText;
						document.getElementById('avoidanceTwentyTwo').innerHTML = window.opener.document.getElementById('avoidanceTwentyTwoTask').value;
					}
					if(window.opener.document.getElementById('fearTwentyThreeTask')!=null && window.opener.document.getElementById('fearTwentyThreeTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow23').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearTwentyThreeTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearTwentyThreeSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearTwentyThreeTask').innerHTML = selectedText;
						document.getElementById('fearTwentyThree').innerHTML = window.opener.document.getElementById('fearTwentyThreeTask').value;
					}
					if(window.opener.document.getElementById('avoidanceTwentyThreeTask')!=null && window.opener.document.getElementById('avoidanceTwentyThreeTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow23').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceTwentyThreeTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceTwentyThreeSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceTwentyThreeTask').innerHTML = selectedText;
						document.getElementById('avoidanceTwentyThree').innerHTML = window.opener.document.getElementById('avoidanceTwentyThreeTask').value;
					}
					if(window.opener.document.getElementById('fearTwentyFourTask')!=null && window.opener.document.getElementById('fearTwentyFourTask').value!=""){
						document.getElementById('liebowitzRow25').style.display = 'table-row';
						document.getElementById('liebowitzRow24').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearTwentyFourTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						serialNo++;document.getElementById('fearTwentyFourSerialNo').innerHTML = serialNo+'. '; //document.getElementById('fearTwentyFourTask').innerHTML = selectedText;
						document.getElementById('fearTwentyFour').innerHTML = window.opener.document.getElementById('fearTwentyFourTask').value;
					}
					if(window.opener.document.getElementById('avoidanceTwentyFourTask')!=null && window.opener.document.getElementById('avoidanceTwentyFourTask').value!=""){
						document.getElementById('liebowitzRow26').style.display = 'table-row';
						document.getElementById('liebowitzRow24').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("avoidanceTwentyFourTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//serialNo++;document.getElementById('avoidanceTwentyFourSerialNo').innerHTML = serialNo+'. '; //document.getElementById('avoidanceTwentyFourTask').innerHTML = selectedText;
						document.getElementById('avoidanceTwentyFour').innerHTML = window.opener.document.getElementById('avoidanceTwentyFourTask').value;
					}
			
					if(window.opener.document.getElementById('totalFear')!=null && window.opener.document.getElementById('totalFear').value>=0){
						
						document.getElementById('totalFear').innerHTML = window.opener.document.getElementById('totalFear').value;
					}
					if(window.opener.document.getElementById('totalAvoidance')!=null && window.opener.document.getElementById('totalAvoidance').value>=0){
						
						document.getElementById('totalAvoidance').innerHTML = window.opener.document.getElementById('totalAvoidance').value;
					}
				if(window.opener.document.getElementById('generatedBy')!=null && window.opener.document.getElementById('generatedBy').value!=""){
						document.getElementById('generatedBy').innerHTML = window.opener.document.getElementById('generatedBy').value;
				}
				//alert(window.opener.document.getElementById('generatedDate').value);
				if(window.opener.document.getElementById('generatedDate')!=null && window.opener.document.getElementById('generatedDate').value!=""){
						document.getElementById('generatedDate').innerHTML = window.opener.document.getElementById('generatedDate').value;
				}
				window.print();
			}
		</script>
	</body>
</html> 