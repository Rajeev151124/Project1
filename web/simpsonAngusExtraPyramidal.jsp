<%@page import="java.util.Date"%>
<%@page import="com.cgsl.neura.administration.PatientRegistrationDAO"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MantgomeryAsbergDepressionRatingTbl" %>
<%@ page import="com.cgsl.neura.clinical.EpisodeDAO" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="simpsonAngusBean" class="com.cgsl.neura.bean.SimpsonAngusExtraPyramidalTbl" scope="page" />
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
				getSimpsonAngusNoteWhileLoad();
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
			 var jqxhr = $.post("simpsonAngusExtraPyramidalAction.do?dispatch=saveSimpsonAngus&patientId="+patId+"&episodeId="+epdId, $( "#simpsonAngusForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'mantgomery Asberg Depression rating', 
						message:  responseText, 
						timeout:   3000 
					});
					getSimpsonAngusNoteWhileLoad();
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
			var simpsonId=document.getElementById('simpsonId').value;
			var jqxhr = $.post("simpsonAngusExtraPyramidalAction.do?dispatch=saveSimpsonAngus&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&simpsonId="+simpsonId, $( "#simpsonAngusForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#simpsonAngusForm')[0].reset();
					getSimpsonAngusNoteWhileLoad();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		}  
 function getSimpsonAngusNoteWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "simpsonAngusExtraPyramidalAction.do?dispatch=getSimpsonAngus&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.simpsonAngusScale.length){
						$.each(data.simpsonAngusScale, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("simpsonId").value = data.simpsonId;
								document.getElementById("gaitTask").value = data.gaitTask;
								document.getElementById("armDroppingTask").value = data.armDroppingTask;
								document.getElementById("shoulderShakingTask").value = data.shoulderShakingTask;
								document.getElementById("elbowTask").value = data.elbowTask;
								document.getElementById("wristFixationTask").value = data.wristFixationTask;
								document.getElementById("legPendulousTask").value = data.legPendulousTask;
								document.getElementById("headDroppingTask").value = data.headDroppingTask;
								document.getElementById("glabellaTapTask").value = data.glabellaTapTask;
								document.getElementById("tremorTask").value = data.tremorTask;
								document.getElementById("salivationTask").value = data.salivationTask;
								
								//
					          	document.getElementById("simpsonId").value = data.simpsonId;
								document.getElementById("gaitScore").value = data.gaitTask;
								document.getElementById("armDropping").value = data.armDroppingTask;
								document.getElementById("shoulderShaking").value = data.shoulderShakingTask;
								document.getElementById("elbowRigidity").value = data.elbowTask;
								document.getElementById("wristFixation").value = data.wristFixationTask;
								document.getElementById("legPendulous").value = data.legPendulousTask;
								document.getElementById("headDropping").value = data.headDroppingTask;
								document.getElementById("glabellaTap").value = data.glabellaTapTask;
								document.getElementById("tremorScore").value = data.tremorTask;
								document.getElementById("salivationScore").value = data.salivationTask;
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
				
				if(document.getElementById("gaitTask").value!=""){
					s1	=	document.getElementById("gaitTask").value;
				}
				if(document.getElementById("armDroppingTask").value!=""){
					s2	=	document.getElementById("armDroppingTask").value;
				}
				if(document.getElementById("shoulderShakingTask").value!=""){
					s3	=	document.getElementById("shoulderShakingTask").value;
				}
				if(document.getElementById("elbowTask").value!=""){
					s4	=	document.getElementById("elbowTask").value;
				}
				if(document.getElementById("wristFixationTask").value!=""){
					s5	=	document.getElementById("wristFixationTask").value;
				}
				if(document.getElementById("legPendulousTask").value!=""){
					s6	=	document.getElementById("legPendulousTask").value;
				}
				if(document.getElementById("headDroppingTask").value!=""){
					s7	=	document.getElementById("headDroppingTask").value;
				}
				if(document.getElementById("glabellaTapTask").value!=""){
					s8 =	document.getElementById("glabellaTapTask").value;
				}
				if(document.getElementById("tremorTask").value!=""){
					s9	=	document.getElementById("tremorTask").value;
				}
				if(document.getElementById("salivationTask").value!=""){
					s10	=	document.getElementById("salivationTask").value;
				}
				document.getElementById("totalScore").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10);
				
			}
		function disableAllFields(){
			document.getElementById("gaitTask").disabled = true;
			document.getElementById("armDroppingTask").disabled = true;
			document.getElementById("shoulderShakingTask").disabled = true;
			document.getElementById("elbowTask").disabled = true;
			document.getElementById("wristFixationTask").disabled = true;
			document.getElementById("legPendulousTask").disabled = true;
			document.getElementById("headDroppingTask").disabled = true;
			document.getElementById("glabellaTapTask").disabled = true;
			document.getElementById("tremorTask").disabled = true;
			document.getElementById("salivationTask").disabled = true;
			document.getElementById("totalScore").readOnly = true;
			
			document.getElementById("gaitTask").readOnly = true;
			document.getElementById("armDroppingTask").readOnly = true;
			document.getElementById("shoulderShakingTask").readOnly = true;
			document.getElementById("elbowTask").readOnly = true;
			document.getElementById("wristFixationTask").readOnly = true;
			document.getElementById("legPendulousTask").readOnly = true;	
			document.getElementById("headDroppingTask").readOnly = true;
			document.getElementById("glabellaTapTask").readOnly = true;
			document.getElementById("tremorTask").readOnly = true;
			document.getElementById("salivationTask").readOnly = true;
			
			$('#preview').show()
		} 
		 function openPrintPage(){
	        window.open('simpsonAngusExtraPyramidalPrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="simpsonAngusForm" name="simpsonAngusForm" action="mantgomeryAsbergDepAction.do"  method="POST">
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
									<tr align="center"><b><h2><u>SIMPSON ANGUS EXTRAPYRAMIDAL SIDE EFFECTS SCALE</u><br></b></h2>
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
				<div style="text-align: left;"><h3><b></b><h3></div>
				<div style="text-align: left;"><h3><b>The exam should be conducted in a room where the subject can walk a sufficient distance to allow him/her to get into a natural
				rhythm (e.g. 15 paces). Each side of the body should be examined. If one side shows more pronounced pathology than the
				other, this score should be noted and this taken. Cogwheel rigidity may be palpated when the examination is carried out for
				items 3, 4, 5, and 6. It is not rated separately and Is merely another way to detect rigidity. It would indicate that a minimum score of 1 would be mandatory.</p>
					<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
							<td>1.<b>Gait:</b>
							The patient is examined as he walks into the examining room, his gait, the swing of his arms, his general 
							posture, all form the basis for an overall score for this item.This is rated as follows:</td>
							<td>
								<select name="gaitTask" id="gaitTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'gaitScore','gait')">	
									<option  value="">Select</option>
									<option  value="0">Normal</option>
									<option  value="1">Diminution in swing while the patient is walking</option>
									<option  value="2">Marked diminution in swing with obvious rigidity in the arm</option>
									<option  value="3">Stiff gait with arms held rigidly before the abdomen</option>
									<option  value="4">Stooped shuffling gait with propulsion and retropulsion</option>
								</select>
							</td>
							<td>
								<input type="text" id="gaitScore" name="gaitScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>2.<b>Arm Dropping:</b>
							The patient and the examiner both raise their arms to shoulder height and let them fall to their sides.In a normal subject,
                            a stout slap is heard as the arms hit the sides. In the patient with extreme Parkinson's  syndrome, the arms fall very slowly:</td>
							<td>
								<select name="armDroppingTask" id="armDroppingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'armDropping','dropping')">	
									<option  value="">Select</option>
									<option  value="0">Normal, free fall with loud slap and rebound</option>
									<option  value="1">Fall slowed slightly with less audible contact and little rebound</option>
									<option  value="2">Fall slowed, no rebound</option>
									<option  value="3">Marked slowing, no slap at all</option>
									<option  value="4">Arms fall as though against resistance; as though through glue</option>
								</select>
							</td>
							<td>
								<input type="text" id="armDropping" name="armDropping" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>3.<b>Shoulder Shaking:</b><br>
							The subject's arms are bent at a right angle at the elbow and are taken one at a time by the examiner who grasps one hand and also clasps the other around the patient's elbow.
							The subject's upper arm is pushed to and fro and the humerus is externally rotated.The degree of resistance from normal to extreme rigidity is scored as follows:
                            </td>
							<td>
								<select name="shoulderShakingTask" id="shoulderShakingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'shoulderShaking','shoulder')">	
									<option  value="">Select</option>
									<option  value="0">Normal</option>
									<option  value="1">Slight stiffness and resistance</option>
									<option  value="2">Moderate stiffness and resistance </option>
									<option  value="3">Marked rigidity with difficulty in passive movement</option>
									<option  value="4">Extreme stiffness and rigidity with almost a frozen shoulder</option>
								</select>
							</td>
							<td>
								<input type="text" id="shoulderShaking" name="shoulderShaking" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>4.<b>Elbow Rigidity: </b><br>
							The elbow joints are separately bent at right angles and passively extended and flexed, with the subject's biceps observed and simultaneously palpated.
							The resistance to this procedure is rated. (The presence of cogwheel rigidity is noted separately.)
							</td>
							<td>
								<select name="elbowTask" id="elbowTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'elbowRigidity','elbow')">	
									<option  value="">Select</option>
									<option  value="0">Normal</option>
									<option  value="1">Slight stiffness and resistance</option>
									<option  value="2">Moderate stiffness and resistance </option>
									<option  value="3">Marked rigidity with difficulty in passive movement</option>
									<option  value="4">Extreme stiffness and rigidity with almost a frozen elbow</option>
								</select>
							</td>
							<td>
								<input type="text" id="elbowRigidity" name="elbowRigidity" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>5.<b>Wrist Rigidity or Fixation of Position: </b><br>
							The wrist is held in one hand and the fingers held by the examiner's other hand,with the wrist moved to extension, flexion and ulnar and radial deviation: </td>
							<td>
								<select name="wristFixationTask" id="wristFixationTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'wristFixation','wrist')">	
									<option  value="">Select</option>
									<option  value="0">Normal</option>
									<option  value="1">Slight stiffness and resistance</option>
									<option  value="2">Moderate stiffness and resistance </option>
									<option  value="3">Marked rigidity with difficulty in passive movement</option>
									<option  value="4">Extreme stiffness and rigidity with almost frozen wrist </option>
								</select>
							</td>
							<td>
								<input type="text" id="wristFixation" name="wristFixation" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>6.<b>Leg Pendulousness: </b><br>
							The patient sits on a table with his legs hanging down and swinging free. The ankle is  grasped by the examiner and raised until the knee is
							partially extended. It is then allowed to fall. The resistance to falling and the lack of swinging form the basis for the score on this item:
							</td>
							<td>
								<select name="legPendulousTask" id="legPendulousTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'legPendulous','legPendulous1')">	
									<option  value="">Select</option>
									<option  value="0">The legs swing freely</option>
									<option  value="1">Slight diminution in the swing of the legs</option>
									<option  value="2">Moderate resistance to swing</option>
									<option  value="3">Marked resistance and damping of swing</option>
									<option  value="4">Complete absence of swing</option>
								</select>
							</td>
							<td>
								<input type="text" id="legPendulous" name="legPendulous" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>7.<b>Head Dropping:</b><br>
							The patient lies on a well-padded examining table and his head is raised by the examiner's hand. The hand is then withdrawn and the head allowed to drop. In the normal subject the head will fall upon the table. The movement is delayed in extrapyramidal system disorder, 
							and in extreme parkinsonism it is absent. The neck muscles are rigid and the head does not reach the examining table. Scoring is as follows:
							</td>
							<td>
								<select name="headDroppingTask" id="headDroppingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'headDropping','headDropping1')">	
									<option  value="">Select</option>
									<option  value="0">The head falls completely with a good thump as it hits the table</option>
									<option  value="1">Slight slowing in fall, mainly noted by lack of slap as head meets the table</option>
									<option  value="2">Moderate slowing in the fall quite noticeable to the eye</option>
									<option  value="3">Head falls stiffly and slowly</option>
									<option  value="4">Head does not reach the examining table</option>
								</select>
							</td>
							<td>
								<input type="text" id="headDropping" name="headDropping" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>8.<b>Glabella Tap</b><br>
							Subject is told to open eyes wide and not to blink. The glabella region is tapped at a steady, rapid speed. The number of times patient blinks in succession is noted:</td>
							<td>
								<select name="glabellaTapTask" id="glabellaTapTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'glabellaTap','glabellaTap1')">	
									<option  value="">Select</option>
									<option  value="0">0-5 blinks</option>
									<option  value="1">6-10 blinks</option>
									<option  value="2">11-15 blinks</option>
									<option  value="3">16-20 blinks</option>
									<option  value="4">21 and more blinks</option>
								</select>
							</td>
							<td>
								<input type="text" id="glabellaTap" name="glabellaTap" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>9.<b>Tremor: </b><br>
							Patient is observed walking into examining room and is then reexamined for this item:</p></td>
							<td>
								<select name="tremorTask" id="tremorTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'tremorScore','tremor')">	
									<option  value="">Select</option>
									<option  value="0">Normal</option>
									<option  value="1">Mild finger tremor, obvious to sight and touch</option>
									<option  value="2">Tremor of hand or arm occurring spasmodically</option>
									<option  value="3">Persistent tremor of one or more limbs</option>
									<option  value="4">Whole body tremor</option>
								</select>
							</td>
							<td>
								<input type="text" id="tremorScore" name="tremorScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>10.<b>Salivation: </b><br>
							<p>Patient is observed while talking and then asked to open his mouth and elevate his tongue. The following ratings are given:</td>
							<td>
								<select name="salivationTask" id="salivationTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'salivationScore','salivation')">	
									<option  value="">Select</option>
									<option  value="0">Normal</option>
									<option  value="1">Excess salivation to the extent that pooling takes place if the mouth is open and the tongue raised</option>
									<option  value="2">When excess salivation is present and might occasionally result in difficulty speaking</option>
							        <option  value="3">Speaking with difficulty because of excess salivation</option>
									<option  value="4">Frank drooling</option>
								</select>
							</td>
							<td>
								<input type="text" id="salivationScore" name="salivationScore" class="input_field_medium" readOnly />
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
								<input type="hidden" name="simpsonId" id="simpsonId"/> 
								<input type="hidden" name="gait" id="gait"/>
								<input type="hidden" name="dropping" id="dropping"/>
								<input type="hidden" name="shoulder" id="shoulder"/>
								<input type="hidden" name="elbow" id="elbow"/>
								<input type="hidden" name="wrist" id="wrist"/>
								<input type="hidden" name="legPendulous1" id="legPendulous1"/>
								<input type="hidden" name="headDropping1" id="headDropping1"/>
								<input type="hidden" name="glabellaTap1" id="glabellaTap1"/>
								<input type="hidden" name="tremor" id="tremor"/>
								<input type="hidden" name="salivation" id="salivation"/>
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