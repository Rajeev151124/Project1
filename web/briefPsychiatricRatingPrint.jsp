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
            <div id="wrapper1">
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
								<td colSpan="6" ><center><b><h3>BRIEF PSYCHIATRIC RATING SCALE (BPRS)</h3></b></center></td>
							</tr>
							<tr style="display:none" id="briefRow1" class="break">
    <td></td>
    <td><span id="somaticConcernSerialNo"></span>SOMATIC CONCERN</td>
    <td>:</td>
    <td width="65%"><div id="somaticConcern" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow2" class="break">
    <td></td>
    <td><span id="anxietyScoreSerialNo"></span>ANXIETY</td>
    <td>:</td>
    <td width="65%"><div id="anxietyScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow3" class="break">
    <td></td>
    <td><span id="emotionWithdrawalSerialNo"></span>EMOTIONAL WITHDRAWAL</td>
    <td>:</td>
    <td width="65%"><div id="emotionWithdrawal" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow4" class="break">
    <td></td>
    <td><span id="conceptualDisorgSerialNo"></span>CONCEPTUAL DISORGANIZATION</td>
    <td>:</td>
    <td width="65%"><div id="conceptualDisorg" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow5" class="break">
    <td></td>
    <td><span id="guiltFeelingSerialNo"></span>GUILT FEELINGS</td>
    <td>:</td>
    <td width="65%"><div id="guiltFeeling" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow6" class="break">
    <td></td>
    <td><span id="tensionScoreSerialNo"></span>TENSION</td>
    <td>:</td>
    <td width="65%"><div id="tensionScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow7" class="break">
    <td></td>
    <td><span id="mannerismsPosturingSerialNo"></span>MANNERISMS AND POSTURING</td>
    <td>:</td>
    <td width="65%"><div id="mannerismsPosturing" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow8" class="break">
    <td></td>
    <td><span id="grandiosityScoreSerialNo"></span>GRANDIOSITY</td>
    <td>:</td>
    <td width="65%"><div id="grandiosityScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow9" class="break">
    <td></td>
    <td><span id="depressiveMoodSerialNo"></span>DEPRESSIVE MOOD</td>
    <td>:</td>
    <td width="65%"><div id="depressiveMood" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow10" class="break">
    <td></td>
    <td><span id="hostilityScoreSerialNo"></span>HOSTILITY</td>
    <td>:</td>
    <td width="65%"><div id="hostilityScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow11" class="break">
    <td></td>
    <td><span id="suspiciousScoreSerialNo"></span>SUSPICIOUSNESS</td>
    <td>:</td>
    <td width="65%"><div id="suspiciousScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow12" class="break">
    <td></td>
    <td><span id="hallucinatoryBehaviourSerialNo"></span>HALLUCINATORY BEHAVIOR</td>
    <td>:</td>
    <td width="65%"><div id="hallucinatoryBehaviour" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow13" class="break">
    <td></td>
    <td><span id="motorRetardationSerialNo"></span>MOTOR RETARDATION</td>
    <td>:</td>
    <td width="65%"><div id="motorRetardation" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow14" class="break">
    <td></td>
    <td><span id="uncoooperativeScoreSerialNo"></span>UNCOOPERATIVENESS</td>
    <td>:</td>
    <td width="65%"><div id="uncoooperativeScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow15" class="break">
    <td></td>
    <td><span id="unusalThroughContentSerialNo"></span>UNUSUAL THOUGHT CONTENT</td>
    <td>:</td>
    <td width="65%"><div id="unusalThroughContent" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow16" class="break">
    <td></td>
    <td><span id="bluntedAffectSerialNo"></span>BLUNTED AFFECT</td>
    <td>:</td>
    <td width="65%"><div id="bluntedAffect" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow17" class="break">
    <td></td>
    <td><span id="excitementScoreSerialNo"></span>EXCITEMENT</td>
    <td>:</td>
    <td width="65%"><div id="excitementScore" style="white-space: pre-line"></div></td>
</tr>
<tr style="display:none" id="briefRow18" class="break">
    <td></td>
    <td><span id="disorientedScoreSerialNo"></span>DISORIENTATION</td>
    <td>:</td>
    <td width="65%"><div id="disorientedScore" style="white-space: pre-line"></div></td>
</tr>

							<tr style="display:none" id="briefRow19" class="break">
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
					if(window.opener.document.getElementById('somaticTask')!=null && window.opener.document.getElementById('somaticTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow1').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("somaticTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('somaticTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('somaticConcernSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('somaticConcern').innerHTML = window.opener.document.getElementById('somaticTask').value;
				    }
					if(window.opener.document.getElementById('anxietyTask')!=null && window.opener.document.getElementById('anxietyTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow2').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("anxietyTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('increaanxietyTasksed').innerHTML = selectedText;
						serialNo++;
					document.getElementById('anxietyScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('anxietyScore').innerHTML = window.opener.document.getElementById('anxietyTask').value;
					}
					if(window.opener.document.getElementById('emotionTask')!=null && window.opener.document.getElementById('emotionTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow3').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("emotionTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('emotionTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('emotionWithdrawalSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('emotionWithdrawal').innerHTML = window.opener.document.getElementById('emotionTask').value;
					}
					if(window.opener.document.getElementById('conceptualTask')!=null && window.opener.document.getElementById('conceptualTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow4').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("conceptualTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					//	document.getElementById('conceptualTask').innerHTML = selectedText;
					serialNo++;
					document.getElementById('conceptualDisorgSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('conceptualDisorg').innerHTML = window.opener.document.getElementById('conceptualTask').value;
					}
					if(window.opener.document.getElementById('guiltFeelingTask')!=null && window.opener.document.getElementById('guiltFeelingTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow5').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("guiltFeelingTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('guiltFeelingTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('guiltFeelingSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('guiltFeeling').innerHTML = window.opener.document.getElementById('guiltFeelingTask').value;
					}
					if(window.opener.document.getElementById('tensionTask')!=null && window.opener.document.getElementById('tensionTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow6').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("tensionTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('tensionTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('tensionScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('tensionScore').innerHTML = window.opener.document.getElementById('tensionTask').value;
					}
					if(window.opener.document.getElementById('mannerismsTask')!=null && window.opener.document.getElementById('mannerismsTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow7').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("mannerismsTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('mannerismsTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('mannerismsPosturingSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('mannerismsPosturing').innerHTML = window.opener.document.getElementById('mannerismsTask').value;
					}
					if(window.opener.document.getElementById('grandiosityTask')!=null && window.opener.document.getElementById('grandiosityTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow8').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("grandiosityTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('grandiosityTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('grandiosityScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('grandiosityScore').innerHTML = window.opener.document.getElementById('grandiosityTask').value;
				      }
				   if(window.opener.document.getElementById('depressiveTask')!=null && window.opener.document.getElementById('depressiveTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow9').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("depressiveTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('depressiveTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('depressiveMoodSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('depressiveMood').innerHTML = window.opener.document.getElementById('depressiveTask').value;
					}
					if(window.opener.document.getElementById('hostilityTask')!=null && window.opener.document.getElementById('hostilityTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow10').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("hostilityTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('hostilityTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('hostilityScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('hostilityScore').innerHTML = window.opener.document.getElementById('hostilityTask').value;
					}
					if(window.opener.document.getElementById('suspiciousTask')!=null && window.opener.document.getElementById('suspiciousTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow11').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("suspiciousTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('suspiciousTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('suspiciousScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('suspiciousScore').innerHTML = window.opener.document.getElementById('suspiciousTask').value;
					}
					if(window.opener.document.getElementById('hallucinatoryTask')!=null && window.opener.document.getElementById('hallucinatoryTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow12').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("hallucinatoryTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('hallucinatoryTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('hallucinatoryBehaviourSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('hallucinatoryBehaviour').innerHTML = window.opener.document.getElementById('hallucinatoryTask').value;
					}
					if(window.opener.document.getElementById('motorRetardationTask')!=null && window.opener.document.getElementById('motorRetardationTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow13').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("motorRetardationTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('motorRetardationTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('motorRetardationSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('motorRetardation').innerHTML = window.opener.document.getElementById('motorRetardationTask').value;
					}
					if(window.opener.document.getElementById('uncoooperativeTask')!=null && window.opener.document.getElementById('uncoooperativeTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow14').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("uncoooperativeTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('uncoooperativeTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('uncoooperativeScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('uncoooperativeScore').innerHTML = window.opener.document.getElementById('uncoooperativeTask').value;
					}
					if(window.opener.document.getElementById('unusalThroughTask')!=null && window.opener.document.getElementById('unusalThroughTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow15').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("unusalThroughTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('unusalThroughTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('unusalThroughContentSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('unusalThroughContent').innerHTML = window.opener.document.getElementById('unusalThroughTask').value;
					}
					if(window.opener.document.getElementById('bluntedTask')!=null && window.opener.document.getElementById('bluntedTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow16').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("bluntedTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('bluntedTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('bluntedAffectSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('bluntedAffect').innerHTML = window.opener.document.getElementById('bluntedTask').value;
					}
					if(window.opener.document.getElementById('excitementTask')!=null && window.opener.document.getElementById('excitementTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow17').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("excitementTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('excitementTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('excitementScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('excitementScore').innerHTML = window.opener.document.getElementById('excitementTask').value;
					}
					if(window.opener.document.getElementById('disorientedTask')!=null && window.opener.document.getElementById('disorientedTask').value!=""){
						document.getElementById('briefRow19').style.display = 'table-row';
						document.getElementById('briefRow18').style.display = 'table-row';
						var skillsSelect = window.opener.document.getElementById("disorientedTask");
						var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
						//document.getElementById('disorientedTask').innerHTML = selectedText;
						serialNo++;
					document.getElementById('disorientedScoreSerialNo').innerHTML = serialNo+'. ';
						document.getElementById('disorientedScore').innerHTML = window.opener.document.getElementById('disorientedTask').value;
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