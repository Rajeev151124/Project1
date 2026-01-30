<%@page import="java.util.Date"%>
<%@page import="com.cgsl.neura.administration.PatientRegistrationDAO"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MontrealCognitiveAssessmentTbl" %>
<%@ page import="com.cgsl.neura.clinical.EpisodeDAO" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="montrealBean" class="com.cgsl.neura.bean.MontrealCognitiveAssessmentTbl" scope="page" />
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
				if(epType=='opd' || epType=='hlck' || epType=='proc' || epType=='tc'){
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
				getmontrealCognitiveNoteWhileLoad();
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
			 var jqxhr = $.post("montrealCognitiveAction.do?dispatch=saveMontrealCognitive&patientId="+patId+"&episodeId="+epdId, $( "#montrealCognitiveForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'montreal Cognitive Assessment  rating', 
						message:  responseText, 
						timeout:   3000 
					});
					getmontrealCognitiveNoteWhileLoad();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		}
		 function signOffPage(){
			//var flag = $("#clinicalHamiltonlForm").validationEngine('validate');
		//	if(flag){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var montrealId=document.getElementById('montrealId').value;
			var jqxhr = $.post("montrealCognitiveAction.do?dispatch=saveMontrealCognitive&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&montrealId="+montrealId, $( "#montrealCognitiveForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#montrealCognitiveForm')[0].reset();
					getmontrealCognitiveNoteWhileLoad();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		}  
 function getmontrealCognitiveNoteWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "montrealCognitiveAction.do?dispatch=getMontrealCognitive&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.montralCognitiveScale.length){
						$.each(data.montralCognitiveScale, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("montrealId").value = data.montrealId;
								document.getElementById("visuospatialTask").value = data.visuospatialTask;
								document.getElementById("namingTask").value = data.namingTask;
								document.getElementById("digitListTask").value = data.digitListTask;
								document.getElementById("lettersListTask").value = data.lettersListTask;
								document.getElementById("subtractionTask").value = data.subtractionTask;
								document.getElementById("helpTodayTask").value = data.helpTodayTask;
								document.getElementById("numbersTask").value = data.numbersTask;
								document.getElementById("abstractionTask").value = data.abstractionTask;
								document.getElementById("delayedRecallTask").value = data.delayedRecallTask;
								document.getElementById("orientationTask").value = data.orientationTask;
								
								//
					          	document.getElementById("montrealId").value = data.montrealId;
								document.getElementById("visuospatialScore").value = data.visuospatialTask;
								document.getElementById("namingScore").value = data.namingTask;
								document.getElementById("digitList").value = data.digitListTask;
								document.getElementById("lettersList").value = data.lettersListTask;
								document.getElementById("subtractionScore").value = data.subtractionTask;
								document.getElementById("helpToday").value = data.helpTodayTask;
								document.getElementById("maximumNumbers").value = data.numbersTask;
								document.getElementById("abstractionScore").value = data.abstractionTask;
								document.getElementById("delayedRecall").value = data.delayedRecallTask;
								document.getElementById("orientationScore").value = data.orientationTask;
									//var tot =0;
									//tot = parseInt(elevated)+parseInt(increased)+parseInt(interest)+parseInt(sleepTask)+parseInt(irritableTask)+parseInt(speechTask)+parseInt(languageTask)+parseInt(contentTask)+parseInt(behaviour)+parseInt(apperanceTask)+parseInt(insightTask);
								document.getElementById("totalScore").value = data.totalScore;
								//data.total;
								document.getElementById("generatedBy").value=data.generatedBy;
							document.getElementById("generatedBy").innerHTML=data.generatedBy;
							document.getElementById("generatedDate").value = data.generatedDate;
								document.getElementById("generatedDate").innerHTML = data.generatedDate;
								
								if(data.signOff=="1"){
								//	alert("after signoff 1 method");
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
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;s7=0,s8=0,s9=0,s10=0;
				if(document.getElementById("visuospatialTask").value!=""){
					s1	=	document.getElementById("visuospatialTask").value;
				}
				if(document.getElementById("namingTask").value!=""){
					s2	=	document.getElementById("namingTask").value;
				}
				if(document.getElementById("digitListTask").value!=""){
					s3	=	document.getElementById("digitListTask").value;
				}
				if(document.getElementById("lettersListTask").value!=""){
					s4	=	document.getElementById("lettersListTask").value;
				}
				if(document.getElementById("subtractionTask").value!=""){
					s5	=	document.getElementById("subtractionTask").value;
				}
				if(document.getElementById("helpTodayTask").value!=""){
					s6	=	document.getElementById("helpTodayTask").value;
				}
				if(document.getElementById("numbersTask").value!=""){
					s7	=	document.getElementById("numbersTask").value;
				}
				if(document.getElementById("abstractionTask").value!=""){
					s8	=	document.getElementById("abstractionTask").value;
				}
				if(document.getElementById("delayedRecallTask").value!=""){
					s9	=	document.getElementById("delayedRecallTask").value;
				}
				if(document.getElementById("orientationTask").value!=""){
					s10	=	document.getElementById("orientationTask").value;
				}
				document.getElementById("totalScore").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10);
				
			}
		function disableAllFields(){
			document.getElementById("visuospatialTask").disabled = true;
			document.getElementById("namingTask").disabled = true;
			document.getElementById("digitListTask").disabled = true;
			document.getElementById("lettersListTask").disabled = true;
			document.getElementById("subtractionTask").disabled = true;
			document.getElementById("helpTodayTask").disabled = true;
			document.getElementById("numbersTask").disabled = true;
			document.getElementById("abstractionTask").disabled = true;
			document.getElementById("delayedRecallTask").disabled = true;
			document.getElementById("orientationTask").disabled = true;
			document.getElementById("totalScore").readOnly = true;
			
			document.getElementById("visuospatialTask").readOnly = true;
			document.getElementById("namingTask").readOnly = true;
			document.getElementById("digitListTask").readOnly = true;
			document.getElementById("lettersListTask").readOnly = true;
			document.getElementById("subtractionTask").readOnly = true;
			document.getElementById("helpTodayTask").readOnly = true;	
			document.getElementById("numbersTask").readOnly = true;
			document.getElementById("abstractionTask").readOnly = true;
			document.getElementById("delayedRecallTask").readOnly = true;
			document.getElementById("orientationTask").readOnly = true;
			
			$('#preview').show()
		} 
		 function openPrintPage(){
	        window.open('montrealCognitiveAssessmentPrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="montrealCognitiveForm" name="montrealCognitiveForm" action="montrealCognitiveAction.do"  method="POST">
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
									<tr align="center"><b><h2><u>MONTREAL COGNITIVE ASSESSMENT (MOCA)</u><br></b></h2>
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
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
							<td><b>VISUOSPATIAL/EXECUTIVE </b>
							<p>a.Join the scattered numericals and letters in ascending order</p>
							<p>b.Copy Cube</p>
							<p>c.Draw CLOCK (Ten past eleven)(3points)</p></td>
							<td>
								<select name="visuospatialTask" id="visuospatialTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'visuospatialScore','visuospatial')">	
									<option  value="">Select</option>
									<option  value="0">0</option>
									<option  value="1">1</option>
									<option  value="2">2</option>
									<option  value="3">3</option>
									<option  value="4">4</option>
									<option  value="5">5</option>
								</select>
							</td>
							<td>
								<input type="text" id="visuospatialScore" name="visuospatialScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>NAMING</b><br>
							<p>Correct name for given three animals</p></td>
							<td>
								<select name="namingTask" id="namingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'namingScore','naming')">	
									<option  value="">Select</option>
									<option  value="0">0</option>
									<option  value="1">1</option>
									<option  value="2">2</option>
									<option  value="3">3</option>
								</select>
							</td>
							<td>
								<input type="text" id="namingScore" name="namingScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>ATTENSION</b><br>
							<p>a.Read list of digits (1 digit/ sec.).</p><p>Subject has to repeat them in the forward order [ ] 2 1 8 5 4 </p>
							<p>Subject has to repeat them in the backward order [ ] 7 4 2 </p></td>
							<td>
								<select name="digitListTask" id="digitListTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'digitList','digitList1')">	
									<option  value="">Select</option>
									<option  value="0">0</option>
									<option  value="1">1</option>
									<option  value="2">2</option>
								</select>
							</td>
							<td>
								<input type="text" id="digitList" name="digitList" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>b.Read list of letters. The subject must tap with his hand at each letter A.No points if >= 2 errors [ ] FBACMNAAJKLBAFAKDEAAAJAMOFAAB</td>
							<td>
								<select name="lettersListTask" id="lettersListTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'lettersList','lettersList1')">	
									<option  value="">Select</option>
									<option  value="0">0</option>
									<option  value="1">1</option>
								</select>
							</td>
							<td>
								<input type="text" id="lettersList" name="lettersList" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>c.Serial 7 subtraction starting at 100   [ ]93 [ ]86 [ ]79 [ ]72 [ ]65
							<p>4 or 5 correct subtractions:3 pts, 2 or 3 correct:2 pts, 1 correct:1 pt, 0 correct: 0 pt</p></td>
							<td>
								<select name="subtractionTask" id="subtractionTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'subtractionScore','subtraction')">	
									<option  value="">Select</option>
									<option  value="0">0</option>
									<option  value="1">1</option>
									<option  value="2">2</option>
									<option  value="3">3</option>
								</select>
							</td>
							<td>
								<input type="text" id="subtractionScore" name="subtractionScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>LANGUAGE</b><br>
							<p>a.Repeat : I only know that John is the one to help today. [ ] </p>
							<p>The cat always hid under the couch when dogs were in the room. [ ]</p></td>
							<td>
								<select name="helpTodayTask" id="helpTodayTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'helpToday','helpToday1')">	
									<option  value="">Select</option>
									<option  value="0">0</option>
									<option  value="1">1</option>
									<option  value="2">2</option>
								</select>
							</td>
							<td>
								<input type="text" id="helpToday" name="helpToday" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>b.Fluency / Name maximum number of words in one minute that begin with the letter F      [ ]_____(N >= 11 words)</td>
							<td>
								<select name="numbersTask" id="numbersTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'maximumNumbers','numbers')">	
									<option  value="">Select</option>
									<option  value="0">0</option>
									<option  value="1">1</option>
								</select>
							</td>
							<td>
								<input type="text" id="maximumNumbers" name="maximumNumbers" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>ABSTRACTION</b><p>Similarity between e.g. banana - orange = fruit  [ ]train - bicycle [ ]watch - ruler</p></td>
							<td>
								<select name="abstractionTask" id="abstractionTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'abstractionScore','abstraction')">	
									<option  value="">Select</option>
									<option  value="0">0</option>
									<option  value="1">1</option>
									<option  value="2">2</option>
								</select>
							</td>
							<td>
								<input type="text" id="abstractionScore" name="abstractionScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><p>DELAYED RECALL</p><br>
							<p>Has to recall words WITH NO CUE</p>
							<p>Points for UNCUED recall only </p></td>
							<td>
								<select name="delayedRecallTask" id="delayedRecallTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'delayedRecall','delayed')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Face</option>
									<option  value="2">VELVET</option>
									<option  value="3">CHURCH</option>
									<option  value="4">DAISY</option>
									<option  value="5">RED</option>
								</select>
							</td>
							<td>
								<input type="text" id="delayedRecall" name="delayedRecall" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>ORIENTATION </b><br>
							<p>[ ]Date  [ ]Month [ ]Year [ ]Day [ ]Place [ ]City</p></td>
							<td>
								<select name="orientationTask" id="orientationTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'orientationScore','orientation')">	
									<option  value="">Select</option>
									<option  value="0">0</option>
									<option  value="1">1</option>
									<option  value="2">2</option>
									<option  value="3">3</option>
									<option  value="4">4</option>
									<option  value="5">5</option>
									<option  value="6">6</option>
								</select>
							</td>
							<td>
								<input type="text" id="orientationScore" name="orientationScore" class="input_field_medium" readOnly />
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
								<input type="hidden" name="montrealId" id="montrealId"/> 
								<input type="hidden" name="visuospatial" id="visuospatial"/>
								<input type="hidden" name="naming" id="naming"/>
								<input type="hidden" name="digitList1" id="digitList1"/>
								<input type="hidden" name="lettersList1" id="lettersList1"/>
								<input type="hidden" name="subtraction" id="subtraction"/>
								<input type="hidden" name="helpToday1" id="helpToday1"/>
								<input type="hidden" name="numbers" id="numbers"/>
								<input type="hidden" name="abstraction" id="abstraction"/>
								<input type="hidden" name="delayed" id="delayed"/>
								<input type="hidden" name="orientation" id="orientation"/>
								<input type="hidden" name="generatedBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
							   <input type="hidden" name="signOff" id="signOff" />
							   <input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
							   <input type="hidden" name="episodeID" id="episodeID" value="<%=epdId%>" />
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