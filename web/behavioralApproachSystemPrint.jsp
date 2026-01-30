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
								<td colSpan="6" ><center><b><h3>BIS/BAS SCALES BEHAVIORAL APPROACH SYSTEM</h3></b></center></td>
							</tr>
							<tr style="display:none" id="behavioralRow1" class="break">
    <td></td>
    <td><span id="familyImpSerialNo"></span>A person's family is the most important thing in life.</td>
    <td>:</td>
    <td width="65%"><div id="familyImp" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow2" class="break">
    <td></td>
    <td><span id="experienceFearSerialNo"></span>Even if something bad is about to happen to me, I rarely experience fear or nervousness.</td>
    <td>:</td>
    <td width="65%"><div id="experienceFear" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow3" class="break">
    <td></td>
    <td><span id="getThingsSerialNo"></span>I go out of my way to get things I want.</td>
    <td>:</td>
    <td width="65%"><div id="getThings" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow4" class="break">
    <td></td>
    <td><span id="doingWellSerialNo"></span>When I'm doing well at something I love to keep at it.</td>
    <td>:</td>
    <td width="65%"><div id="doingWell" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow5" class="break">
    <td></td>
    <td><span id="somethingNewSerialNo"></span>I'm always willing to try something new if I think it will be fun.</td>
    <td>:</td>
    <td width="65%"><div id="somethingNew" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow6" class="break">
    <td></td>
    <td><span id="dressImportantSerialNo"></span>How I dress is important to me.</td>
    <td>:</td>
    <td width="65%"><div id="dressImportant" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow7" class="break">
    <td></td>
    <td><span id="exictedEnergizedSerialNo"></span>When I get something I want, I feel excited and energized.</td>
    <td>:</td>
    <td width="65%"><div id="exictedEnergized" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow8" class="break">
    <td></td>
    <td><span id="criticismScoreSerialNo"></span>Criticism or scolding hurts me quite a bit.</td>
    <td>:</td>
    <td width="65%"><div id="criticismScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow9" class="break">
    <td></td>
    <td><span id="allOutSerialNo"></span>When I want something I usually go all-out to get it.</td>
    <td>:</td>
    <td width="65%"><div id="allOut" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow10" class="break">
    <td></td>
    <td><span id="otherReasonSerialNo"></span>I will often do things for no other reason than that they might be fun.</td>
    <td>:</td>
    <td width="65%"><div id="otherReason" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow11" class="break">
    <td></td>
    <td><span id="getHaircutSerialNo"></span>It's hard for me to find the time to do things such as get a haircut.</td>
    <td>:</td>
    <td width="65%"><div id="getHaircut" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow12" class="break">
    <td></td>
    <td><span id="rightWaySerialNo"></span>If I see a chance to get something I want I move on it right away.</td>
    <td>:</td>
    <td width="65%"><div id="rightWay" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow13" class="break">
    <td></td>
    <td><span id="prettyWorriedSerialNo"></span>I feel pretty worried or upset when I think or know somebody is angry at me.</td>
    <td>:</td>
    <td width="65%"><div id="prettyWorried" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow14" class="break">
    <td></td>
    <td><span id="opportunityScoreSerialNo"></span>When I see an opportunity for something I like I get excited right away.</td>
    <td>:</td>
    <td width="65%"><div id="opportunityScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow15" class="break">
    <td></td>
    <td><span id="spurmomentSerialNo"></span>I often act on the spur of the moment.</td>
    <td>:</td>
    <td width="65%"><div id="spurmoment" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow16" class="break">
    <td></td>
    <td><span id="workedUpSerialNo"></span>If I think something unpleasant is going to happen I usually get pretty "worked up."</td>
    <td>:</td>
    <td width="65%"><div id="workedUp" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow17" class="break">
    <td></td>
    <td><span id="wonderPeopleSerialNo"></span>I often wonder why people act the way they do.</td>
    <td>:</td>
    <td width="65%"><div id="wonderPeople" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow18" class="break">
    <td></td>
    <td><span id="goodThingsSerialNo"></span>When good things happen to me, it affects me strongly.</td>
    <td>:</td>
    <td width="65%"><div id="goodThings" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow19" class="break">
    <td></td>
    <td><span id="poorlyImportantSerialNo"></span>I feel worried when I think I have done poorly at something important.</td>
    <td>:</td>
    <td width="65%"><div id="poorlyImportant" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow20" class="break">
    <td></td>
    <td><span id="newSensationsSerialNo"></span>I crave excitement and new sensations.</td>
    <td>:</td>
    <td width="65%"><div id="newSensations" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow21" class="break">
    <td></td>
    <td><span id="noHoldsBarredSerialNo"></span>When I go after something I use a "no holds barred" approach.</td>
    <td>:</td>
    <td width="65%"><div id="noHoldsBarred" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow22" class="break">
    <td></td>
    <td><span id="fearsComparedSerialNo"></span>I have very few fears compared to my friends.</td>
    <td>:</td>
    <td width="65%"><div id="fearsCompared" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow23" class="break">
    <td></td>
    <td><span id="winContestSerialNo"></span>It would excite me to win a contest.</td>
    <td>:</td>
    <td width="65%"><div id="winContest" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="behavioralRow24" class="break">
    <td></td>
    <td><span id="makingMistakesSerialNo"></span>I worry about making mistakes.</td>
    <td>:</td>
    <td width="65%"><div id="makingMistakes" style="white-space: pre-line"></div></td>
</tr>

							<tr style="display:none" id="behavioralRow25" class="break">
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
					if(window.opener.document.getElementById('familyTask')!=null && window.opener.document.getElementById('familyTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("familyTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('familyImp').innerHTML = selectedText;
						serialNo++;
					document.getElementById('familyImpSerialNo').innerHTML = serialNo+'. ';
					
						document.getElementById('familyImp').innerHTML = window.opener.document.getElementById('familyTask').value;
				    }
					if(window.opener.document.getElementById('experienceTask')!=null && window.opener.document.getElementById('experienceTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("experienceTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('increaexperienceTasksed').innerHTML = selectedText;
						serialNo++;
					document.getElementById('experienceFearSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('experienceFear').innerHTML = window.opener.document.getElementById('experienceTask').value;
					}
					if(window.opener.document.getElementById('getThingsTask')!=null && window.opener.document.getElementById('getThingsTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("getThingsTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('getThingsTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('getThingsSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('getThings').innerHTML = window.opener.document.getElementById('getThingsTask').value;
					}
					if(window.opener.document.getElementById('doingWellTask')!=null && window.opener.document.getElementById('doingWellTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("doingWellTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//	document.getElementById('doingWellTask').innerHTML = selectedText;
					serialNo++;
					document.getElementById('doingWellSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('doingWell').innerHTML = window.opener.document.getElementById('doingWellTask').value;
					}
					
					if(window.opener.document.getElementById('somethingNewTask')!=null && window.opener.document.getElementById('somethingNewTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("somethingNewTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('somethingNewTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('somethingNewSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('somethingNew').innerHTML = window.opener.document.getElementById('somethingNewTask').value;
					}
					if(window.opener.document.getElementById('dressImportantTask')!=null && window.opener.document.getElementById('dressImportantTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("dressImportantTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('dressImportantTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('dressImportantSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('dressImportant').innerHTML = window.opener.document.getElementById('dressImportantTask').value;
					}
					if(window.opener.document.getElementById('exictedTask')!=null && window.opener.document.getElementById('exictedTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("exictedTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('exictedTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('exictedEnergizedSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('exictedEnergized').innerHTML = window.opener.document.getElementById('exictedTask').value;
					}
					if(window.opener.document.getElementById('criticismTask')!=null && window.opener.document.getElementById('criticismTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("criticismTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('criticismTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('criticismScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('criticismScore').innerHTML = window.opener.document.getElementById('criticismTask').value;
				      }
				   if(window.opener.document.getElementById('allOutTask')!=null && window.opener.document.getElementById('allOutTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("allOutTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('allOutTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('allOutSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('allOut').innerHTML = window.opener.document.getElementById('allOut').value;
					}
					if(window.opener.document.getElementById('otherReasonTask')!=null && window.opener.document.getElementById('otherReasonTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("otherReasonTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('otherReasonTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('otherReasonSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('otherReason').innerHTML = window.opener.document.getElementById('otherReasonTask').value;
					}
					if(window.opener.document.getElementById('getHaircutTask')!=null && window.opener.document.getElementById('getHaircutTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow11').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("getHaircutTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('getHaircutTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('getHaircutSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('getHaircut').innerHTML = window.opener.document.getElementById('getHaircutTask').value;
					}
					if(window.opener.document.getElementById('rightWayTask')!=null && window.opener.document.getElementById('rightWayTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow12').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("rightWayTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('rightWayTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('rightWaySerialNo').innerHTML = serialNo+'. ';
						document.getElementById('rightWay').innerHTML = window.opener.document.getElementById('rightWayTask').value;
					}
					if(window.opener.document.getElementById('prettyWorriedTask')!=null && window.opener.document.getElementById('prettyWorriedTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow13').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("prettyWorriedTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('prettyWorriedTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('prettyWorriedSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('prettyWorried').innerHTML = window.opener.document.getElementById('prettyWorriedTask').value;
					}
					if(window.opener.document.getElementById('opportunityTask')!=null && window.opener.document.getElementById('opportunityTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow14').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("opportunityTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('opportunityTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('opportunityScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('opportunityScore').innerHTML = window.opener.document.getElementById('opportunityTask').value;
					}
					if(window.opener.document.getElementById('spurmomentTask')!=null && window.opener.document.getElementById('spurmomentTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow15').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("spurmomentTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('spurmomentTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('spurmomentSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('spurmoment').innerHTML = window.opener.document.getElementById('spurmomentTask').value;
					}
					if(window.opener.document.getElementById('workedUpTask')!=null && window.opener.document.getElementById('workedUpTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow16').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("workedUpTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('workedUpTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('workedUpSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('workedUp').innerHTML = window.opener.document.getElementById('workedUpTask').value;
					}
					if(window.opener.document.getElementById('wonderPeopleTask')!=null && window.opener.document.getElementById('wonderPeopleTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow17').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("wonderPeopleTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('wonderPeopleTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('wonderPeopleSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('wonderPeople').innerHTML = window.opener.document.getElementById('wonderPeopleTask').value;
					}
					if(window.opener.document.getElementById('goodThingsTask')!=null && window.opener.document.getElementById('goodThingsTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow18').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("goodThingsTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('goodThingsTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('goodThingsSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('goodThings').innerHTML = window.opener.document.getElementById('goodThingsTask').value;
					}
					if(window.opener.document.getElementById('poorlyTask')!=null && window.opener.document.getElementById('poorlyTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow19').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("poorlyTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('poorlyTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('poorlyImportantSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('poorlyImportant').innerHTML = window.opener.document.getElementById('poorlyTask').value;
					}
					if(window.opener.document.getElementById('newSensationsTask')!=null && window.opener.document.getElementById('newSensationsTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow20').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("newSensationsTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('uncoooperativeTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('newSensationsSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('newSensations').innerHTML = window.opener.document.getElementById('newSensationsTask').value;
					}
					if(window.opener.document.getElementById('noHoldsBarredTask')!=null && window.opener.document.getElementById('noHoldsBarredTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow21').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("noHoldsBarredTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('unusalThroughTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('noHoldsBarredSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('noHoldsBarred').innerHTML = window.opener.document.getElementById('noHoldsBarredTask').value;
					}
					if(window.opener.document.getElementById('fearsComparedTask')!=null && window.opener.document.getElementById('fearsComparedTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow22').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("fearsComparedTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('fearsComparedTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('fearsComparedSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('fearsCompared').innerHTML = window.opener.document.getElementById('fearsComparedTask').value;
					}
					if(window.opener.document.getElementById('winContestTask')!=null && window.opener.document.getElementById('winContestTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow23').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("winContestTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('winContestTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('winContestSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('winContest').innerHTML = window.opener.document.getElementById('winContestTask').value;
					}
					if(window.opener.document.getElementById('makingTask')!=null && window.opener.document.getElementById('makingTask').value!=""){
						document.getElementById('behavioralRow25').style.display = 'table-row';
						document.getElementById('behavioralRow24').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("makingTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('makingTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('makingMistakesSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('makingMistakes').innerHTML = window.opener.document.getElementById('makingTask').value;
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