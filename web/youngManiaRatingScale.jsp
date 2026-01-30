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
<jsp:useBean id="youngManiaBean" class="com.cgsl.neura.bean.YoungManiaRatingScaleTbl" scope="page" />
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
				getYoungManiaNoteWhileLoad();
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
			 var jqxhr = $.post("youngManiaRatingScaleAction.do?dispatch=saveYoungMania&patientId="+patId+"&episodeId="+epdId, $( "#YoungManiaForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Young Mania rating Scale', 
						message:  responseText, 
						timeout:   3000 
					});
					
					getYoungManiaNoteWhileLoad();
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
			var youngManiaId=document.getElementById('youngManiaId').value;
			var jqxhr = $.post("youngManiaRatingScaleAction.do?dispatch=saveYoungMania&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&youngManiaId="+youngManiaId, $( "#YoungManiaForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#YoungManiaForm')[0].reset();
					getYoungManiaNoteWhileLoad();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		} 
		 function getYoungManiaNoteWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "youngManiaRatingScaleAction.do?dispatch=getYoungMania&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.youngManiaRatingScale.length){
						$.each(data.youngManiaRatingScale, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("youngManiaId").value = data.youngManiaId;
								document.getElementById("elevated").value = data.elevated;
								document.getElementById("increased").value = data.increased;
								document.getElementById("interest").value = data.interest;
								document.getElementById("sleepTask").value = data.sleepTask;
								document.getElementById("irritableTask").value = data.irritableTask;
								document.getElementById("speechTask").value = data.speechTask;
								document.getElementById("languageTask").value = data.languageTask;
								document.getElementById("contentTask").value = data.contentTask;
								document.getElementById("behaviour").value = data.behaviour;
								document.getElementById("apperanceTask").value = data.apperanceTask;
								document.getElementById("insightTask").value = data.insightTask;
								
								//
					          	document.getElementById("youngManiaId").value = data.youngManiaId;
								document.getElementById("elevatedMood").value = data.elevated;
								document.getElementById("increasedMotor").value = data.increased;
								document.getElementById("sexualInterest").value = data.interest;
								document.getElementById("sleep").value = data.sleepTask;
								document.getElementById("irritability").value = data.irritableTask;
								document.getElementById("speech").value = data.speechTask;
								document.getElementById("languageDisorder").value = data.languageTask;
								document.getElementById("contentscore").value = data.contentTask;
								document.getElementById("disruptiveAggressive").value = data.behaviour;
								document.getElementById("appearance").value = data.apperanceTask;
								document.getElementById("insight").value = data.insightTask;
								document.getElementById("total").value = data.total;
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
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;s7=0,s8=0,s9=0,s10=0,s11=0;
				if(document.getElementById("elevated").value!=""){
					s1	=	document.getElementById("elevated").value;
				}
				if(document.getElementById("increased").value!=""){
					s2	=	document.getElementById("increased").value;
				}
				if(document.getElementById("interest").value!=""){
					s3	=	document.getElementById("interest").value;
				}
				if(document.getElementById("sleepTask").value!=""){
					s4	=	document.getElementById("sleepTask").value;
				}
				if(document.getElementById("irritableTask").value!=""){
					s5	=	document.getElementById("irritableTask").value;
				}
				if(document.getElementById("speechTask").value!=""){
					s6	=	document.getElementById("speechTask").value;
				}
				if(document.getElementById("languageTask").value!=""){
					s7	=	document.getElementById("languageTask").value;
				}
				if(document.getElementById("contentTask").value!=""){
					s8	=	document.getElementById("contentTask").value;
				}
				if(document.getElementById("behaviour").value!=""){
					s9	=	document.getElementById("behaviour").value;
				}
				if(document.getElementById("apperanceTask").value!=""){
					s10	=	document.getElementById("apperanceTask").value;
				}
				if(document.getElementById("insightTask").value!=""){
					s11	=	document.getElementById("insightTask").value;
				}
				document.getElementById("total").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10)+parseInt(s11);
				
			}
		function disableAllFields(){
			document.getElementById("elevated").disabled = true;
			document.getElementById("increased").disabled = true;
			document.getElementById("interest").disabled = true;
			document.getElementById("sleepTask").disabled = true;
			document.getElementById("irritableTask").disabled = true;
			document.getElementById("speechTask").disabled = true;
			document.getElementById("languageTask").disabled = true;
			document.getElementById("contentTask").disabled = true;
			document.getElementById("behaviour").disabled = true;
			document.getElementById("apperanceTask").disabled = true;
			document.getElementById("insightTask").disabled = true;
			document.getElementById("total").readOnly = true;
			
			document.getElementById("elevated").readOnly = true;
			document.getElementById("increased").readOnly = true;
			document.getElementById("interest").readOnly = true;
			document.getElementById("sleepTask").readOnly = true;
			document.getElementById("irritableTask").readOnly = true;
			document.getElementById("speechTask").readOnly = true;	
			document.getElementById("languageTask").readOnly = true;
			document.getElementById("contentTask").readOnly = true;
			document.getElementById("behaviour").readOnly = true;
			document.getElementById("apperanceTask").readOnly = true;
			document.getElementById("insightTask").readOnly = true;
			$('#preview').show()
		}
		function openPrintPage(){
	        window.open('youngManiaratingScalePrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="YoungManiaForm" name="YoungManiaForm" action="youngManiaRatingScaleAction.do"  method="POST">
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
									<tr align="center"><b><h2><u>YOUNG MANIA RATING SCALE(YMRS)</u><br></b></h2>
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
				<div style="text-align: left;"><h3><b>GUIDE for SCORING ITEMS:</b><h3></div>
				<div style="text-align: left;"><h3>The purpose of each item is rate the severity and abnormality in the patient.When serveral keys are given for a particular grade of severity, the presence of only one is required to qualify for that rating</h3><div>
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
							<td>1.ELEVATED MOOD</td>
							<td>
								<select name="elevated" id="elevated" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'elevatedMood','elevated1')">	
									<option  value="">Select</option>
									<option  value="0">Absent</option>
									<option  value="1">Mildly or possibly increased on questioning</option>
									<option  value="2">Define subjective elevation,optimistic,self-confident; cheerful; appropriate to content</option>
									<option  value="3">Elevated; inappropriate to content; humorous</option>
									<option  value="4">Euphoric; inappropriate laughter; singing</option>
								</select>
							</td>
							<td>
								<input type="text" id="elevatedMood" name="elevatedMood" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>2.INCREASED MOTOR ACTIVITY-ENERGY</td>
							<td>
								<select name="increased" id="increased" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'increasedMotor','increased1')">	
									<option  value="">Select</option>
									<option  value="0">Absent</option>
									<option  value="1">Subjectively increased</option>
									<option  value="2">Animated; gestures increased</option>
									<option  value="3">Excessive energy; hyperactive at times; restless(can be calmed)</option>
									<option  value="4">Motor excitement; continuous hyperactivity(cannot be clamed)</option>
								</select>
							</td>
							<td>
								<input type="text" id="increasedMotor" name="increasedMotor" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>3.SEXUAL INTEREST</td>
							<td>
								<select name="interest" id="interest" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'sexualInterest','interest1')">	
									<option  value="">Select</option>
									<option  value="0">Normal;not increased</option>
									<option  value="1">Mildly or possibly increased </option>
									<option  value="2">Definite subjective increase on questioning </option>
									<option  value="3">Spontaneous sexual content; elaborates on sexual matters; hypersexual by self-report</option>
									<option  value="4">Over sexual acts(toward patients,staff,or interviewer)</option>
								</select>
							</td>
							<td>
								<input type="text" id="sexualInterest" name="sexualInterest" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>4.SLEEP</td>
							<td>
								<select name="sleepTask" id="sleepTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'sleep','sleep1')">	
									<option  value="">Select</option>
									<option  value="0">Report no decrease in sleep</option>
									<option  value="1">Sleeping less than normal amount by up to one hour</option>
									<option  value="2">Sleeping less than normal by more than one hour</option>
									<option  value="3">Reports decreased need for sleep</option>
									<option  value="4">Denies need for sleep</option>
								</select>
							</td>
							<td>
								<input type="text" id="sleep" name="sleep" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>5.IRRITABILITY</td>
							<td>
								<select name="irritableTask" id="irritableTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'irritability','irritability1')">	
									<option  value="">Select</option>
									<option  value="0">Absent</option>
									<option  value="2">Subjectively Increased</option>
									<option  value="4">Irritable at times during interview; recent episodes of anger or annoyance on word</option>
									<option  value="6">Frequently irritable during interview; short, curt throughout</option>
									<option  value="8">Hostile, uncooperative; interview impossible</option>
								</select>
							</td>
							<td>
								<input type="text" id="irritability" name="irritability" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>6.SPEECH(RATE AND AMOUNT)</td>
							<td>
								<select name="speechTask" id="speechTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'speech','speech1')">	
									<option  value="">Select</option>
									<option  value="0">No increase</option>
									<option  value="2">Feels talkative</option>
									<option  value="4">Increased rate or amount at times,verbose at times</option>
									<option  value="6">Push; consistently increased rate and amount; difficult to interrupt</option>
									<option  value="8">Pressured; uninterruptible, continuous speech</option>
								</select>
							</td>
							<td>
								<input type="text" id="speech" name="speech" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>7.LANGUAGE-THOUGHT DISORDER</td>
							<td>
								<select name="languageTask" id="languageTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'languageDisorder','language1')">	
									<option  value="">Select</option>
									<option  value="0">Absent</option>
									<option  value="1">Circumstantial; mild distractibility; quick thoughts</option>
									<option  value="2">Distractible, loses goal of thought; changes topics frequently; racing thoughts</option>
									<option  value="3">Flight of ideas; tangentiality; difficult to follow; rhyming echolalia</option>
									<option  value="4">Incoherent; communication impossible</option>
								</select>
							</td>
							<td>
								<input type="text" id="languageDisorder" name="languageDisorder" class="input_field_medium" readOnly />
							</td>
						</tr>
                         <tr>
							<td>8.CONTENT</td>
							<td>
								<select name="contentTask" id="contentTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'contentscore','contentT')">	
									<option  value="">Select</option>
									<option  value="0">Normal</option>
									<option  value="2">Questionable plans, new interests</option>
									<option  value="4">Special projects(s); hyper-religious</option>
									<option  value="6">Grandiose or paranoid ideas; ideas of reference</option>
									<option  value="8">Delusions; hallucinations</option>
								</select>
							</td>
							<td>
								<input type="text" id="contentscore" name="contentscore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>9.DISRUPTIVE-AGGRESSIVE BEHAVIOUR</td>
							<td>
								<select name="behaviour" id="behaviour" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'disruptiveAggressive','behaviour1')">	
									<option  value="">Select</option>
									<option  value="0">Absent, cooperative</option>
									<option  value="2">Sarcastic; loud at times, guarded</option>
									<option  value="4">Demanding; threats on ward</option>
									<option  value="6">Threatens interviewer; shouting; interview difficult</option>
									<option  value="8">Assaultive; destructive; interview impossible</option>
								</select>
							</td>
							<td>
								<input type="text" id="disruptiveAggressive" name="disruptiveAggressive" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>10.APPEARANCE</td>
							<td>
								<select name="apperanceTask" id="apperanceTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'appearance','apperanceTask1')">	
									<option  value="">Select</option>
									<option  value="0">Appropriate dress and grooming</option>
									<option  value="1">Minimally unkempt</option>
									<option  value="2">Poorly groomed; moderately disheveled; overdressed</option>
									<option  value="3">Disheveled; partly clothed; garish make-up</option>
									<option  value="4">Completely unkempt; decorated; bizarre gard</option>
								</select>
							</td>
							<td>
								<input type="text" id="appearance" name="appearance" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>11.INSIGHT</td>
							<td>
								<select name="insightTask" id="insightTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'insight','insightTask1')">	
									<option  value="">Select</option>
									<option  value="0">Present; admits illness; agrees with need for treatment</option>
									<option  value="1">Possibly ill</option>
									<option  value="2">Admits behaviour change, but denies illness</option>
									<option  value="3">Admits possible change in behaviour, but denies illness</option>
									<option  value="4">Denies any behaviour change</option>
								</select>
							</td>
							<td>
								<input type="text" id="insight" name="insight" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td></td>
							<td align="right">
								Total Score
							</td>
							<td>
								<input type="text" id="total" name="total" class="input_field_medium" readOnly />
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
								<input type="hidden" name="youngManiaId" id="youngManiaId"/> 
								<input type="hidden" name="elevated1" id="elevated1"/>
								<input type="hidden" name="increased1" id="increased1"/>
								<input type="hidden" name="interest1" id="interest1"/>
								<input type="hidden" name="sleep1" id="sleep1"/>
								<input type="hidden" name="irritability1" id="irritability1"/>
								<input type="hidden" name="speech1" id="speech1"/>
								<input type="hidden" name="language1" id="language1"/>
								<input type="hidden" name="contentT" id="contentT"/>
								<input type="hidden" name="behaviour1" id="behaviour1"/>
								<input type="hidden" name="apperanceTask1" id="apperanceTask1"/>
								<input type="hidden" name="insightTask1" id="insightTask1"/>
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