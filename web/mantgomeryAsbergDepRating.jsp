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
<jsp:useBean id="mantgomeryBean" class="com.cgsl.neura.bean.MantgomeryAsbergDepressionRatingTbl" scope="page" />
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
				getMantgomeryNoteWhileLoad();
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
			 var jqxhr = $.post("mantgomeryAsbergDepAction.do?dispatch=savemantgomeryAsberg&patientId="+patId+"&episodeId="+epdId, $( "#mantgomeryForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'mantgomery Asberg Depression rating', 
						message:  responseText, 
						timeout:   3000 
					});
					getMantgomeryNoteWhileLoad();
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
			var mantgomeryId=document.getElementById('mantgomeryId').value;
			var jqxhr = $.post("mantgomeryAsbergDepAction.do?dispatch=savemantgomeryAsberg&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&mantgomeryId="+mantgomeryId, $( "#mantgomeryForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#mantgomeryForm')[0].reset();
					getMantgomeryNoteWhileLoad();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		}  
 function getMantgomeryNoteWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "mantgomeryAsbergDepAction.do?dispatch=getmantgomeryAsberg&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.mantgomeryRatingScale.length){
						$.each(data.mantgomeryRatingScale, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("mantgomeryId").value = data.mantgomeryId;
								document.getElementById("apprentTask").value = data.apprentTask;
								document.getElementById("reportedTask").value = data.reportedTask;
								document.getElementById("innerTensionTask").value = data.innerTensionTask;
								document.getElementById("reducedSleepTask").value = data.reducedSleepTask;
								document.getElementById("reducedAppetiteTask").value = data.reducedAppetiteTask;
								document.getElementById("concentrationTask").value = data.concentrationTask;
								document.getElementById("lassitudeTask").value = data.lassitudeTask;
								document.getElementById("inabilityToFeelTask").value = data.inabilityToFeelTask;
								document.getElementById("pessimisticTask").value = data.pessimisticTask;
								document.getElementById("suicidalTask").value = data.suicidalTask;
								
								//
					          	document.getElementById("mantgomeryId").value = data.mantgomeryId;
								document.getElementById("apparentSadness").value = data.apprentTask;
								document.getElementById("reportedSadness").value = data.reportedTask;
								document.getElementById("innerTension").value = data.innerTensionTask;
								document.getElementById("reducedSleep").value = data.reducedSleepTask;
								document.getElementById("reducedAppetite").value = data.reducedAppetiteTask;
								document.getElementById("concentrationDifficulties").value = data.concentrationTask;
								document.getElementById("lassitudeScore").value = data.lassitudeTask;
								document.getElementById("inabilityToFeel").value = data.inabilityToFeelTask;
								document.getElementById("pessimisticThoughts").value = data.pessimisticTask;
								document.getElementById("suicidalThoughts").value = data.suicidalTask;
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
				if(document.getElementById("apprentTask").value!=""){
					s1	=	document.getElementById("apprentTask").value;
				}
				if(document.getElementById("reportedTask").value!=""){
					s2	=	document.getElementById("reportedTask").value;
				}
				if(document.getElementById("innerTensionTask").value!=""){
					s3	=	document.getElementById("innerTensionTask").value;
				}
				if(document.getElementById("reducedSleepTask").value!=""){
					s4	=	document.getElementById("reducedSleepTask").value;
				}
				if(document.getElementById("reducedAppetiteTask").value!=""){
					s5	=	document.getElementById("reducedAppetiteTask").value;
				}
				if(document.getElementById("concentrationTask").value!=""){
					s6	=	document.getElementById("concentrationTask").value;
				}
				if(document.getElementById("lassitudeTask").value!=""){
					s7	=	document.getElementById("lassitudeTask").value;
				}
				if(document.getElementById("inabilityToFeelTask").value!=""){
					s8	=	document.getElementById("inabilityToFeelTask").value;
				}
				if(document.getElementById("pessimisticTask").value!=""){
					s9	=	document.getElementById("pessimisticTask").value;
				}
				if(document.getElementById("suicidalTask").value!=""){
					s10	=	document.getElementById("suicidalTask").value;
				}
				document.getElementById("totalScore").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10);
				
			}
		function disableAllFields(){
			document.getElementById("apprentTask").disabled = true;
			document.getElementById("reportedTask").disabled = true;
			document.getElementById("innerTensionTask").disabled = true;
			document.getElementById("reducedSleepTask").disabled = true;
			document.getElementById("reducedAppetiteTask").disabled = true;
			document.getElementById("concentrationTask").disabled = true;
			document.getElementById("lassitudeTask").disabled = true;
			document.getElementById("inabilityToFeelTask").disabled = true;
			document.getElementById("pessimisticTask").disabled = true;
			document.getElementById("suicidalTask").disabled = true;
			document.getElementById("totalScore").readOnly = true;
			
			document.getElementById("apprentTask").readOnly = true;
			document.getElementById("reportedTask").readOnly = true;
			document.getElementById("innerTensionTask").readOnly = true;
			document.getElementById("reducedSleepTask").readOnly = true;
			document.getElementById("reducedAppetiteTask").readOnly = true;
			document.getElementById("concentrationTask").readOnly = true;	
			document.getElementById("lassitudeTask").readOnly = true;
			document.getElementById("inabilityToFeelTask").readOnly = true;
			document.getElementById("pessimisticTask").readOnly = true;
			document.getElementById("suicidalTask").readOnly = true;
			
			$('#preview').show()
		} 
		 function openPrintPage(){
	        window.open('mantgomeryAsbergDepRatingPrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="mantgomeryForm" name="mantgomeryForm" action="mantgomeryAsbergDepAction.do"  method="POST">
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
									<tr align="center"><b><h2><u>MONTGOMERY ASBERG DEPRESSION RATING SCALE(MADRS)</u><br></b></h2>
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
				<div style="text-align: left;"><h3><b><i>Please Note:</i></b>This test is typically administered by a third-party clinician,but it is provided here informational purposes. 
				This test may not be as accurate when self-administered,as it relies on a somewhat objective assessment.
				<p>Specify one of the choices listed below by clicking the dot next to the appropriate statement. These questions concern how the patient has felt over the past week. Rate each item on a scale from 0 to6,
				with 0 begin "normal/not present" and  6 begin "extreme"</p>
				<p>Numbers 1,3,and 5 do not have their own textual rating of severity,rather,these numbers are representative of levels in between two choices</p></h3><div>
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
							<td>1.<u>Apparent Sadness</u><br>
							<p>Representing despondency,gloom and despair.(more than just ordinary transient low spirits) reflected in speech,facial expression,and posture.Rate by depth and inability to brighten up.</p></td>
							<td>
								<select name="apprentTask" id="apprentTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'apparentSadness','apparent')">	
									<option  value="">Select</option>
									<option  value="0">No sadness.</option>
									<option  value="1"></option>
									<option  value="2">Looks dispirited but does brighten up without difficulty.</option>
									<option  value="3"></option>
									<option  value="4">Appears sad and unhappy most of the time.</option>
									<option  value="5"></option>
									<option  value="6">Looks miserable all the time. Extremely despondent..</option>
								</select>
							</td>
							<td>
								<input type="text" id="apparentSadness" name="apparentSadness" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>2.<u>Reported Sadness</u><br>
							<p>Representing reports of depressed mood, regardless of whether it is reflected in appearance or not, Includes low spirits, despondency or the feeling beyond help and without hope.
							Rate according to intensity, duration and the extent to which the mood is reported to be influenced by events.</p></td>
							<td>
								<select name="reportedTask" id="reportedTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'reportedSadness','reported')">	
									<option  value="">Select</option>
									<option  value="0">Occasional sadness in keeping with the circumstances.</option>
									<option  value="1"></option>
									<option  value="2">Sad or low brightens up without difficulty.</option>
									<option  value="3"></option>
									<option  value="4">Pervasive feelings of sadness or gloominess. The mood is still influenced by external circumstances.</option>
									<option  value="5"></option>
									<option  value="6">Continuous or unvarying sadness, misery or despondency.</option>
								</select>
							</td>
							<td>
								<input type="text" id="reportedSadness" name="reportedSadness" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>3.<u>Inner tension</u><br>
							<p>Representing feelings of ill-defined discomfort, edginess, inner turmoll, mental tension mounting to either panic, dread or anguish.
							Rate according to intensity, frequency duration and the extent of reassurance called for.</p></td>
							<td>
								<select name="innerTensionTask" id="innerTensionTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'innerTension','tension')">	
									<option  value="">Select</option>
									<option  value="0">Placid.Only fleeting inner tension.</option>
									<option  value="1"></option>
									<option  value="2">Occasional feelings of edginess and ill-defined discomfort.</option>
									<option  value="3"></option>
									<option  value="4">Continuous feelings of inner tension or intermittent panic which the patient can only master with some difficulty.</option>
									<option  value="5"></option>
									<option  value="6">Unrelenting dread or anguish. Overwhelming panic.</option>
								</select>
							</td>
							<td>
								<input type="text" id="innerTension" name="innerTension" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>4.<u>Reduced Sleep</u><br>
							<p>Representing the experience of reduced duration or depth of sleep compared to the subject's own normal pattern when well.</p></td>
							<td>
								<select name="reducedSleepTask" id="reducedSleepTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'reducedSleep','sleep')">	
									<option  value="">Select</option>
									<option  value="0">Sleep as usual.</option>
									<option  value="1"></option>
									<option  value="2">Slight difficulty dropping off to sleep or slightly reduced, light or fitful sleep.</option>
									<option  value="3"></option>
									<option  value="4">Sleep reduced or broken by at least two hours.</option>
									<option  value="5"></option>
									<option  value="6">less than two or three hours sleep.</option>
								</select>
							</td>
							<td>
								<input type="text" id="reducedSleep" name="reducedSleep" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>5.<u>Reduced Appetite</u><br>
							<p>Representing the feeling of a loss of appetite compared with when well. Rate by loss of desire for food or the need to force oneself to eat.</p></td>
							<td>
								<select name="reducedAppetiteTask" id="reducedAppetiteTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'reducedAppetite','appetite')">	
									<option  value="">Select</option>
									<option  value="0">Normal or increased appetite.</option>
									<option  value="1"></option>
									<option  value="2">Slightly reduced appetite.</option>
									<option  value="3"></option>
									<option  value="4">No appetite, Food is tasteless.</option>
									<option  value="5"></option>
									<option  value="6">Needs persuasion to eat at all.</option>
								</select>
							</td>
							<td>
								<input type="text" id="reducedAppetite" name="reducedAppetite" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>6.<u>Concentration Difficulties</u><br>
							<p>Representing difficulties in collecting one's thoughts mounting to incapacitating lack of concentration. Rate according to intensity. Frequency, and degree of incapacity produced.</p></td>
							<td>
								<select name="concentrationTask" id="concentrationTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'concentrationDifficulties','concentration')">	
									<option  value="">Select</option>
									<option  value="0">No difficulties in concentrating.</option>
									<option  value="1"></option>
									<option  value="2">Occasional difficulties in collecting one's thoughts.</option>
									<option  value="3"></option>
									<option  value="4">Difficulties in concentrating and sustaining thought which reduces ability to read or hold a conversation.</option>
									<option  value="5"></option>
									<option  value="6">unable to read or converse without great difficulty.</option>
								</select>
							</td>
							<td>
								<input type="text" id="concentrationDifficulties" name="concentrationDifficulties" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>7.<u>Lassitude</u><br>
							<p>Representing a difficulty getting started or slowness initiating ad performing every day activities.</p></td>
							<td>
								<select name="lassitudeTask" id="lassitudeTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'lassitudeScore','lassitude')">	
									<option  value="">Select</option>
									<option  value="0">Hardly any difficulties in getting started. No sluggishness.</option>
									<option  value="1"></option>
									<option  value="2">Difficulties in starting activities.</option>
									<option  value="3"></option>
									<option  value="4">Difficulties in starting simple routine activities, which are carried out with effort.</option>
									<option  value="5"></option>
									<option  value="6">Complete lassitude. Unable to do anything without help.</option>
								</select>
							</td>
							<td>
								<input type="text" id="lassitudeScore" name="lassitudeScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>8.<u>Inability to feel</u><br>
							<p>Representing the subjective experience of reduced interest in the surroundings, or activities that normally give pleasure.
							The ability to react with adequate emotion to circumstances or people is reduced.</p></td>
							<td>
								<select name="inabilityToFeelTask" id="inabilityToFeelTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'inabilityToFeel','inability')">	
									<option  value="">Select</option>
									<option  value="0">Normal interest in the surrounding and in other people.</option>
									<option  value="1"></option>
									<option  value="2">Reduced ability to enjoy usual interests.</option>
									<option  value="3"></option>
									<option  value="4">Loss of interest in the surroundings. Loss of feelings for friends and acquaintances.</option>
									<option  value="5"></option>
									<option  value="6">The experience of begin emotionally paralyzed, inability to feel anger. grief or pleasure and a complete
									or even painful failure to feel for close relatives and friends.</option>
								</select>
							</td>
							<td>
								<input type="text" id="inabilityToFeel" name="inabilityToFeel" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>9.<u>Pessimistic Thoughts</u><br>
							<p>Representing thoughts of guilt, inferiority,self-reproach, sinfulness,remorse and ruin.</p></td>
							<td>
								<select name="pessimisticTask" id="pessimisticTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'pessimisticThoughts','pessimistic')">	
									<option  value="">Select</option>
									<option  value="0">No pessimistic thoughts.</option>
									<option  value="1"></option>
									<option  value="2">Fluctuating ideas of failure,self-reproach or self-deprecation.</option>
									<option  value="3"></option>
									<option  value="4">Persistent self-acquisitions,or definite but still rational ideas of guilt or sin.Increasingly pessimistic about future.</option>
									<option  value="5"></option>
									<option  value="6">Delusions of ruin,remorse and unredeemable sin.self-acquisitions which are absurd and unshakable.</option>
								</select>
							</td>
							<td>
								<input type="text" id="pessimisticThoughts" name="pessimisticThoughts" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>10.<u>Suicidal thoughts</u><br>
							<p>Representing the feeling that life not worth living,that natural death would welcome,suicidal thoughts,and preparations for.Suicidal attempts should not in themselves influence rating.</p></td>
							<td>
								<select name="suicidalTask" id="suicidalTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'suicidalThoughts','suicidal')">	
									<option  value="">Select</option>
									<option  value="0">Enjoy life or take it as it comes.</option>
									<option  value="1"></option>
									<option  value="2">Weary of life.Only fleeting suicidal thoughts.</option>
									<option  value="3"></option>
									<option  value="4">Probably better of death.Suicidal thoughts are common,and suicide is consider as a possible solution,but without specific plans or intention. </option>
									<option  value="5"></option>
									<option  value="6">Explicit plans for suicide when there is an opportunity.Active preparation for suicide.</option>
								</select>
							</td>
							<td>
								<input type="text" id="suicidalThoughts" name="suicidalThoughts" class="input_field_medium" readOnly />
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
								<input type="hidden" name="mantgomeryId" id="mantgomeryId"/> 
								<input type="hidden" name="apparent" id="apparent"/>
								<input type="hidden" name="reported" id="reported"/>
								<input type="hidden" name="tension" id="tension"/>
								<input type="hidden" name="sleep" id="sleep"/>
								<input type="hidden" name="appetite" id="appetite"/>
								<input type="hidden" name="concentration" id="concentration"/>
								<input type="hidden" name="lassitude" id="lassitude"/>
								<input type="hidden" name="inability" id="inability"/>
								<input type="hidden" name="pessimistic" id="pessimistic"/>
								<input type="hidden" name="suicidal" id="suicidal"/>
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