<%@page import="java.util.Date"%>
<%@page import="com.cgsl.neura.administration.PatientRegistrationDAO"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MealPlanTbl" %>
<%@ page import="com.cgsl.neura.clinical.EpisodeDAO" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="briefBean" class="com.cgsl.neura.bean.BriefPyschiarticTbl" scope="page" />
<html>
	<head>
	<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<style>
		 body{
			margin: 5mm 20mm 5mm 20mm;  
			/*width:880px;*/
			height: 100%;
		}
		
		 fieldset{border:none;font-weight:bold;}
			 td {font-size:10pt;font-family:tahoma;padding:3px;}
			 ul{
			 margin:0px;
			 padding:0px;
		 }
		 ul li{
		  padding:0px;
		  margin:0px;
		  list-style:none;
		}
		#wrapper1 {
			background-color: #fff;
			border: 2px solid #ffffff;
			border-radius: 10px;
			box-shadow: 0 0 3px #aaaaaa;
			height: auto;
			min-height:100%;
			width: 100%;
		}
	</style>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		
		<script>
		<%	String patId=request.getParameter("patientId");
			String epdId=request.getParameter("episodeId");
			String signOff1 = "";
			String genBy1="";
			String empID=request.getParameter("empID");
		%>
		   $(document).ready(function () {
				document.getElementById('patientIdPP').innerHTML = '<%=request.getParameter("patientId")%>';
				document.getElementById('episodeId').innerHTML = '<%=request.getParameter("episodeId")%>';
				document.getElementById('patientName').innerHTML = window.opener.document.getElementById('patName').innerHTML;
				document.getElementById('age').innerHTML = window.opener.document.getElementById('years').innerHTML;
				document.getElementById('gender').innerHTML = window.opener.document.getElementById('gender').innerHTML;
				document.getElementById('attndDoc').innerHTML = window.opener.document.getElementById('doctor').innerHTML;
				document.getElementById('attndDocDept').innerHTML = window.opener.document.getElementById('speciality').innerHTML;
				
				var epType	=	window.opener.document.getElementById('episodeType').value;
				if(epType=='opd' || epType=='hlck' || epType=='proc' || epType=='tc' ){
					document.getElementById('admsnDateTilte').innerHTML =	'Date Of Visit';
					document.getElementById('dischargeDateTilte').style.display = 'none';
					document.getElementById('dischargeDateColaon').style.display = 'none';
					document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
					document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
				}else{
					document.getElementById('admsnDateTilte').innerHTML =	'Admission Date';
					document.getElementById('admsnDate').innerHTML = window.opener.document.getElementById('admissionDateTime').value;
					document.getElementById('dischargeDate').innerHTML = window.opener.document.getElementById('dischargeDateTime').value;
				}
				getAbnormalNoteWhileLoad();
				var emrIDD = '<%=request.getParameter("emrID")%>';
						if(emrIDD=='one' ){
						document.getElementById('record').disabled=true;
						document.getElementById('signOffBtn').disabled=true;
						$('#record').hide();
						$('#signOffBtn').hide();
						disableAllFields();

						$('#preview').show();
			}
			});
		function savePage(){
			document.getElementById('record').disabled=true;
			document.getElementById('signOffBtn').disabled=true;
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			 var jqxhr = $.post("abnormalInvoluntaryAction.do?dispatch=saveAbnormalMovement&patientId="+patId+"&episodeId="+epdId, $( "#abnormalMovementForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Abnormal Involuntary', 
						message:  responseText, 
						timeout:   3000 
					});
					getAbnormalNoteWhileLoad();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		}
		 function signOffPage(){
			//var flag = $("#abnormalMovementForm").validationEngine('validate');
		//	if(flag){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var abnormalId=document.getElementById('abnormalId').value;
			var jqxhr = $.post("abnormalInvoluntaryAction.do?dispatch=saveAbnormalMovement&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&abnormalId="+abnormalId, $( "#abnormalMovementForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#abnormalMovementForm')[0].reset();
					getAbnormalNoteWhileLoad();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		} 
		 function getAbnormalNoteWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "abnormalInvoluntaryAction.do?dispatch=getAbnormalMovement&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.abnormalMovementScale.length){
						$.each(data.abnormalMovementScale, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("abnormalId").value = data.abnormalId;
								document.getElementById("faceExpressionTask").value = data.faceExpressionTask;
								document.getElementById("armPerioalTask").value = data.armPerioalTask;
								document.getElementById("jawTask").value = data.jawTask;
								document.getElementById("tongueTask").value = data.tongueTask;
								document.getElementById("upperTask").value = data.upperTask;
								document.getElementById("lowerTask").value = data.lowerTask;
								document.getElementById("neckShouldersTask").value = data.neckShouldersTask;
								document.getElementById("abnormalTask").value = data.abnormalTask;
								document.getElementById("incapacitationTask").value = data.incapacitationTask;
								document.getElementById("patientTask").value = data.patientTask;
								document.getElementById("currentTask").value = data.currentTask;
								document.getElementById("denturesTask").value = data.denturesTask;
								document.getElementById("edentiaTask").value = data.edentiaTask;
								document.getElementById("movementsTask").value = data.movementsTask;
								
								
								//
					          	document.getElementById("abnormalId").value = data.abnormalId;
								document.getElementById("faceExpression").value = data.faceExpressionTask;
								document.getElementById("armPerioalArea").value = data.armPerioalTask;
								document.getElementById("jawScore").value = data.jawTask;
								document.getElementById("tongueScore").value = data.tongueTask;
								document.getElementById("upperScore").value = data.upperTask;
								document.getElementById("lowerScore").value = data.lowerTask;
								document.getElementById("neckShoulders").value = data.neckShouldersTask;
								document.getElementById("abnormalMovements").value = data.abnormalTask;
								document.getElementById("incapacitationScore").value = data.incapacitationTask;
								document.getElementById("patientAwareness").value = data.patientTask;
								document.getElementById("currentProblems").value = data.currentTask;
								document.getElementById("denturesScore").value = data.denturesTask;
								document.getElementById("edentiaScore").value = data.edentiaTask;
								document.getElementById("movementsDisappear").value = data.movementsTask;
									//var tot =0;
									//tot = parseInt(elevated)+parseInt(increased)+parseInt(interest)+parseInt(sleepTask)+parseInt(irritableTask)+parseInt(speechTask)+parseInt(languageTask)+parseInt(contentTask)+parseInt(behaviour)+parseInt(apperanceTask)+parseInt(insightTask);
								document.getElementById("totalScore").value = data.totalScore;
								//data.total;
								document.getElementById("generatedBy").value=data.generatedBy;
							document.getElementById("generatedBy").innerHTML=data.generatedBy;
							document.getElementById("generatedDate").value = data.generatedDate;
								document.getElementById("generatedDate").innerHTML = data.generatedDate;
								
								if(data.signOff=="1"){
									disableAllFields();
									$('#record').hide();
									$('#signOffBtn').hide();
									$('#preview').show();
								}
							//}
						});
					}
				}
			});
		} 
		/*getScore*/
		function getScore(id,note,hidField){
				var e = document.getElementById(id);
				var val = e.options[e.selectedIndex].value;
				var val1 = e.options[e.selectedIndex].text;
				document.getElementById(note).value	=	val;
				document.getElementById(hidField).value	=	val1;
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;s7=0,s8=0,s9=0,s10=0,s11=0,s12=0,s13=0,s14=0;
				if(document.getElementById("faceExpressionTask").value!=""){
					s1	=	document.getElementById("faceExpressionTask").value;
				}
				if(document.getElementById("armPerioalTask").value!=""){
					s2	=	document.getElementById("armPerioalTask").value;
				}
				if(document.getElementById("jawTask").value!=""){
					s3	=	document.getElementById("jawTask").value;
				}
				if(document.getElementById("tongueTask").value!=""){
					s4	=	document.getElementById("tongueTask").value;
				}
				if(document.getElementById("upperTask").value!=""){
					s5	=	document.getElementById("upperTask").value;
				}
				if(document.getElementById("lowerTask").value!=""){
					s6	=	document.getElementById("lowerTask").value;
				}
				if(document.getElementById("neckShouldersTask").value!=""){
					s7	=	document.getElementById("neckShouldersTask").value;
				}
				if(document.getElementById("abnormalTask").value!=""){
					s8	=	document.getElementById("abnormalTask").value;
				}
				if(document.getElementById("incapacitationTask").value!=""){
					s9	=	document.getElementById("incapacitationTask").value;
				}
				if(document.getElementById("patientTask").value!=""){
					s10	=	document.getElementById("patientTask").value;
				}
				if(document.getElementById("currentTask").value!=""){
					s11	=	document.getElementById("currentTask").value;
				}
				if(document.getElementById("denturesTask").value!=""){
					s12	=	document.getElementById("denturesTask").value;
				}
				if(document.getElementById("edentiaTask").value!=""){
					s13	=	document.getElementById("edentiaTask").value;
				}
				 if(document.getElementById("movementsTask").value!=""){
					s14	=	document.getElementById("movementsTask").value;
				}
                			
				document.getElementById("totalScore").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10)+parseInt(s11)+parseInt(s12)+parseInt(s13)+parseInt(s14);
				
			}
		function disableAllFields(){
			document.getElementById("faceExpressionTask").disabled = true;
			document.getElementById("armPerioalTask").disabled = true;
			document.getElementById("jawTask").disabled = true;
			document.getElementById("tongueTask").disabled = true;
			document.getElementById("upperTask").disabled = true;
			document.getElementById("lowerTask").disabled = true;
			document.getElementById("neckShouldersTask").disabled = true;
			document.getElementById("abnormalTask").disabled = true;
			document.getElementById("incapacitationTask").disabled = true;
			document.getElementById("patientTask").disabled = true;
			document.getElementById("currentTask").disabled = true;
			document.getElementById("denturesTask").disabled = true;
			document.getElementById("edentiaTask").disabled = true;
			document.getElementById("movementsTask").disabled = true;
			document.getElementById("totalScore").readOnly = true;
			
			
			document.getElementById("faceExpressionTask").readOnly = true;
			document.getElementById("armPerioalTask").readOnly = true;
			document.getElementById("jawTask").readOnly = true;
			document.getElementById("tongueTask").readOnly = true;	
			document.getElementById("upperTask").readOnly = true;
			document.getElementById("lowerTask").readOnly = true;
			document.getElementById("neckShouldersTask").readOnly = true;
			document.getElementById("abnormalTask").readOnly = true;
			document.getElementById("incapacitationTask").readOnly = true;
			document.getElementById("patientTask").disabled = true;
			document.getElementById("currentTask").readOnly = true;
			document.getElementById("denturesTask").readOnly = true;
			document.getElementById("edentiaTask").readOnly = true;
			document.getElementById("movementsTask").readOnly = true;
			
			
			$('#preview').show()
		} 
		 function openPrintPage(){
		        window.open('abnormalInvoluntaryMovementPrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
				//window.print();
			} 
		jQuery(document).bind("keyup keydown", function(e){
			if(e.ctrlKey && e.keyCode == 80){
				$('#preview').hide();
			}
		});
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper1">
			 <form id="abnormalMovementForm" name="abnormalMovementForm" method="POST">
				<table style="border:0px solid #000;" width="100%">
					<thead  align="left" style="display: table-header-group">
						<tr>
							<th width="100%" colspan="1">
								<table width="100%">
									<tr>
										<td width="30%"><div align="left" id="innerOpdDiv">
											<img src="images/Print_logos/logoAndAddress.png" align="left" style="width:100%;height: auto;" />
										<!-- <img src="images/neura_logo.png" height="auto" width="90px" align="left"  style="margin: 5px;"/>
										<td width="70%"><div align="left" style="font-size: 20px;">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Crane Global Solutions Limited</div><div align="left" style="font-size: 12px;">
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Sanali Info Park, 8-2-120/113, Road No.2,<br>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Park View Enclave, Banjara Hills,<br>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Hyderabad, Telangana 500034<br>
            &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;Contact No: 040 23555322.<br>
        </div> --></td></tr>
								</table>
								
								<table style="border:2px solid #000; font-size:12px; margin-bottom:10px;" align="right" width="100%" border="0" cellspacing="0" cellpadding="4" >
									<tr>
										<td width="19%" ><b>Patient ID</b></td>
										<td width="4%" >:</td>
										<td><label id="patientIdPP">-</label></td>
										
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
										<!-- <td><b>Attending Doctor</b></td> -->
										<td><strong><label id="attendingDoctorLbl">Attending Doctor</label></strong></td>
										<td>:</td>
										<td><label id="attndDoc"></label></td>
									</tr>
									<tr >	
										<td><strong><label id="admsnDateTilte">Admission Date</label></strong></td>
										<td>:</td>
										<td><label id="admsnDate">-</label></td>
										<td><strong><label id="dischargeDateTilte">Discharge Date</label></strong></td>
										<td id="dischargeDateColaon" >:</td>
										<td><label id="dischargeDate"></label></td>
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
							<table width="100%">
									<tr align="center"><b><h2><u>ABNORMAL INVOLUNTARY MOVEMENT SCALE (AIMS)</u><br></b></h2>
									</tr>
							</table>
							<table id="searchSaveData"  border="0" align="center" width="100%">
									<input type="hidden" id="patientId" name="patientId"/>
									<input type="hidden" id="templateId" name="templateId"/>
									<input type="hidden" id="templateCount" name="templateCount"/>
									<input type="hidden" id="templateDesc" name="templateDesc"/>
							</table>
						</tr>
					</tbody>
				</table>
				<div style="text-align: left;"><h3><b>MOVEMENT RATINGS: </b> Rate highest severity observed. Rate movements that occur upon activation 
                 one less than those observed spontaneously.  Circle movement as well as code number that applies.<h3></div>
				<div style="text-align: left;"><h3>0= None, 1=Minimal, may be extreme normal, 2=Mild mild, 3=mild, 4=Moderate, 5=Severe</h3><div>
				<table width="100%" border="1">
						<tr class="hder" >
						
						    <th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr><td><h4>Facial and Oral Movements </h4></b></td></tr>
						<tr>
							<td><b>1. Muscles of Facial Expression </b>
							<p>e.g. movements of forehead, eyebrows, periorbital area, cheeks, including frowning, blinking, smiling, grimacing</p></td>
							<td>
								<select name="faceExpressionTask" id="faceExpressionTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'faceExpression','faceExpression1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Minimal, may be extreme normal</option>
									<option  value="2">Mild</option>
								    <option  value="3">Moderate</option>
									<option  value="4">Severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="faceExpression" name="faceExpression" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
						
							<td><b>2. Lips and Perioral Area </b><p>e.g., puckering, pouting, smacking </p></td>
							<td>
								<select name="armPerioalTask" id="armPerioalTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'armPerioalArea','armPerioal1')">	
								    <option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Minimal, may be extreme normal</option>
									<option  value="2">Mild</option>
								    <option  value="3">Moderate</option>
									<option  value="4">Severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="armPerioalArea" name="armPerioalArea" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
						
							<td><b>3.Jaw </b><p>e.g. biting, clenching, chewing, mouth opening,lateral movement </p></td>
							<td>
								<select name="jawTask" id="jawTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'jawScore','jaw1')">	
								    <option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Minimal, may be extreme normal</option>
									<option  value="2">Mild</option>
								    <option  value="3">Moderate</option>
									<option  value="4">Severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="jawScore" name="jawScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
						
							<td><b>4. Tongue </b><p>Rate only increases in movement both in and out of mouth.  NOT inability to sustain movement.  Darting in  and out of mouth.</p></td>
							<td>
								<select name="tongueTask" id="tongueTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'tongueScore','tongue1')">	
								    <option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Minimal, may be extreme normal</option>
									<option  value="2">Mild</option>
								    <option  value="3">Moderate</option>
									<option  value="4">Severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="tongueScore" name="tongueScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr><td><h4>Extremity Movements</h4></b></td></tr>
						<tr>
							<td><b>5. Upper(arms, wrists,, hands, fingers) </b>
							<p> Include choreic movements(i.e., rapid, objectively purposeless, irregular, spontaneous) athetoid movements(i.e.,slow,irregular, complex, serpentine). DO NOT INCLUDE TREMOR(i.e., repetitive, regular, rhythmic)</p></td>
							<td>
								<select name="upperTask" id="upperTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'upperScore','upper1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Minimal, may be extreme normal</option>
									<option  value="2">Mild</option>
								    <option  value="3">Moderate</option>
									<option  value="4">Severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="upperScore" name="upperScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
						
							<td><b>6. Lower(legs, knees, ankles, toes)</b><p>e.g., lateral knee movement, foot tapping, heel dropping, foot squirming, inversion and eversion of foot.</p></td>
							<td>
								<select name="lowerTask" id="lowerTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'lowerScore','lower1')">	
								    <option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Minimal, may be extreme normal</option>
									<option  value="2">Mild</option>
								    <option  value="3">Moderate</option>
									<option  value="4">Severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="lowerScore" name="lowerScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr><td><h4>Trunk Movements</h4></b></td></tr>
						<tr>
							<td><b>7. Neck, shoulders, hips </b>
							<p>e.g., rocking, twisting, squirming, pelvic  gyrations</p></td>
							<td>
								<select name="neckShouldersTask" id="neckShouldersTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'neckShoulders','neckShoulders1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Minimal, may be extreme normal</option>
									<option  value="2">Mild</option>
								    <option  value="3">Moderate</option>
									<option  value="4">Severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="neckShoulders" name="neckShoulders" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr><td><h4>Global Judgements </h4></b></td></tr>
						<tr>
							<td><b>8.Severity of abnormal movements overall </b></td>
							<td>
								<select name="abnormalTask" id="abnormalTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'abnormalMovements','abnormal1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Minimal, may be extreme normal</option>
									<option  value="2">Mild</option>
								    <option  value="3">Moderate</option>
									<option  value="4">Severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="abnormalMovements" name="abnormalMovements" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
						
							<td><b>9.Incapacitation due to abnormal movements</b></td>
							<td>
								<select name="incapacitationTask" id="incapacitationTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'incapacitationScore','incapacitation1')">	
								    <option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Minimal, may be extreme normal</option>
									<option  value="2">Mild</option>
								    <option  value="3">Moderate</option>
									<option  value="4">Severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="incapacitationScore" name="incapacitationScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
						
							<td><b>10.Patient's awareness of abnormal movements</b></td>
							<td>
								<select name="patientTask" id="patientTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'patientAwareness','patient1')">	
								    <option  value="">Select</option>
									<option  value="0">Rate only patient's report No awareness</option>
									<option  value="1">Aware, no distress</option>
									<option  value="2">Aware, mild distress 2</option>
								    <option  value="3">Aware, moderate distress 3</option>
									<option  value="4">Aware, severe distress 4</option>
								</select>
							</td>
							<td>
								<input type="text" id="patientAwareness" name="patientAwareness" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr><td><h4>Dental Status </h4></b></td></tr>
						<tr>
							<td>11.Current problems with teeth and/or dentures?</td>
							<td>
								<select name="currentTask" id="currentTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'currentProblems','currentProblems1')">	
									<option  value="">Select</option>
									<option  value="1">yes</option>
									<option  value="0">No</option>
								</select>
							</td>
							<td>
								<input type="text" id="currentProblems" name="currentProblems" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>12. Are dentures usually worn?</td>
							<td>
								<select name="denturesTask" id="denturesTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'denturesScore','dentures1')">	
									<option  value="">Select</option>
									<option  value="1">yes</option>
									<option  value="0">No</option>
								</select>
							</td>
							<td>
								<input type="text" id="denturesScore" name="denturesScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>13. Edentia?</td>
							<td>
								<select name="edentiaTask" id="edentiaTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'edentiaScore','edentia1')">	
									<option  value="">Select</option>
									<option  value="1">yes</option>
									<option  value="0">No</option>
								</select>
							</td>
							<td>
								<input type="text" id="edentiaScore" name="edentiaScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>14. Do movements disappear in sleep?</b></td>
							<td>
								<select name="movementsTask" id="movementsTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'movementsDisappear','movements1')">	
									<option  value="">Select</option>
									<option  value="1">yes</option>
									<option  value="0">No</option>
								</select>
							</td>
							<td>
								<input type="text" id="movementsDisappear" name="movementsDisappear" class="input_field_medium" readOnly />
							</td>
						</tr>
					
						<tr>
							<td></td>
							<td align="right">
								Total Score
							</td>
							<td>
								<input type="text" id="totalScore" name="totalScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						
						<tr>
							<th class="tblFooters" align="right" colSpan="5">
			               	<tr>
							<td align="right" colSpan="2">
								<input type="button" id="record" name="record" value="Record" onClick="savePage()"/>
								<input type="button" id="signOffBtn" name="signOffBtn" value="Sign Off" onClick= "signOffPage()" />
								<input type="button" id="preview" name="preview" value="Print" onClick="openPrintPage()" style="display:none"/> 
							</td>
						</tr>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="signOff" id="signOff" value="0"/>
								<input type="hidden" name="abnormalId" id="abnormalId"/> 
								<input type="hidden" name="faceExpression1" id="faceExpression1"/>
								<input type="hidden" name="armPerioal1" id="armPerioal1"/>
								<input type="hidden" name="conceptual" id="conceptual"/>
								<input type="hidden" name="jaw1" id="jaw1"/>
								<input type="hidden" name="tongue1" id="tongue1"/>
								<input type="hidden" name="upper1" id="upper1"/>
								<input type="hidden" name="lower1" id="lower1"/>
								<input type="hidden" name="patient1" id="patient1"/>
								<input type="hidden" name="incapacitation1" id="incapacitation1"/>
								<input type="hidden" name="neckShoulders1" id="neckShoulders1"/>
								<input type="hidden" name="abnormal1" id="abnormal1"/>
								<input type="hidden" name="currentProblems1" id="currentProblems1"/>
								<input type="hidden" name="dentures1" id="dentures1"/>
								<input type="hidden" name="edentia1" id="edentia1"/>
								<input type="hidden" name="movements1" id="movements1"/>
								
								<input type="hidden" name="generatedBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
								<input type="hidden" name="abnormalId" id="abnormalId"/>
							   <input type="hidden" name="signOff" id="signOff" />
							   <input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
							   <input type="hidden" maxlength="10" name="episodeID" id="episodeID" value="<%=epdId%>" />
							   <input type="hidden" name="generatedBy" id="generatedBy" />
							   <input type="hidden" name="generatedDate1" id="generatedDate1" />
								<input type="hidden" name="empIDD" id="empIDD" />
							</th>
						</tr>
					</table>
				<br>
				
			</form>
					
			</div>
		</div>
	</body>
</html>