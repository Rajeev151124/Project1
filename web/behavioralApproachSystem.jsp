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
<jsp:useBean id="behavioralBean" class="com.cgsl.neura.bean.BehavioralApproachSystemTbl" scope="page" />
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
				getBehavioralAppNoteWhileLoad();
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
			 var jqxhr = $.post("behavioralApproachSystemAction.do?dispatch=saveBehavioralApp&patientId="+patId+"&episodeId="+epdId, $( "#behaviorApproachForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Behavioral Approach System', 
						message:  responseText, 
						timeout:   3000 
					});
					getBehavioralAppNoteWhileLoad();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		}
		 function signOffPage(){
			//var flag = $("#behaviorApproachForm").validationEngine('validate');
		//	if(flag){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var behavioralId=document.getElementById('behavioralId').value;
			var jqxhr = $.post("behavioralApproachSystemAction.do?dispatch=saveBehavioralApp&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&behavioralId="+behavioralId, $( "#behaviorApproachForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#behaviorApproachForm')[0].reset();
					getBehavioralAppNoteWhileLoad();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		} 
		 function getBehavioralAppNoteWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "behavioralApproachSystemAction.do?dispatch=getBehavioralApp&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.behavoralApproach.length){
						$.each(data.behavoralApproach, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("behavioralId").value = data.behavioralId;
								document.getElementById("familyTask").value = data.familyTask;
								document.getElementById("experienceTask").value = data.experienceTask;
								document.getElementById("getThingsTask").value = data.getThingsTask;
								document.getElementById("doingWellTask").value = data.doingWellTask;
								document.getElementById("somethingNewTask").value = data.somethingNewTask;
								document.getElementById("dressImportantTask").value = data.dressImportantTask;
								document.getElementById("exictedTask").value = data.exictedTask;
								document.getElementById("criticismTask").value = data.criticismTask;
								document.getElementById("allOutTask").value = data.allOutTask;
								document.getElementById("otherReasonTask").value = data.otherReasonTask;
								document.getElementById("getHaircutTask").value = data.getHaircutTask;
								document.getElementById("rightWayTask").value = data.rightWayTask;
								document.getElementById("prettyWorriedTask").value = data.prettyWorriedTask;
								document.getElementById("opportunityTask").value = data.opportunityTask;
								document.getElementById("spurmomentTask").value = data.spurmomentTask;
								document.getElementById("workedUpTask").value = data.workedUpTask;
								document.getElementById("wonderPeopleTask").value = data.wonderPeopleTask;
								document.getElementById("goodThingsTask").value = data.goodThingsTask;
								document.getElementById("poorlyTask").value = data.poorlyTask;
								document.getElementById("newSensationsTask").value = data.newSensationsTask;
								document.getElementById("noHoldsBarredTask").value = data.noHoldsBarredTask;
								document.getElementById("fearsComparedTask").value = data.fearsComparedTask;
								document.getElementById("winContestTask").value = data.winContestTask;
								document.getElementById("makingTask").value = data.makingTask;
								
							
								
								//
					          	document.getElementById("behavioralId").value = data.behavioralId;
								document.getElementById("familyImp").value = data.familyTask;
								document.getElementById("experienceFear").value = data.experienceTask;
								document.getElementById("getThings").value = data.getThingsTask;
								document.getElementById("doingWell").value = data.doingWellTask;
								document.getElementById("somethingNew").value = data.somethingNewTask;
								document.getElementById("dressImportant").value = data.dressImportantTask;
								document.getElementById("exictedEnergized").value = data.exictedTask;
								document.getElementById("criticismScore").value = data.criticismTask;
								document.getElementById("allOut").value = data.allOutTask;
								document.getElementById("otherReason").value = data.otherReasonTask;
								document.getElementById("getHaircut").value = data.getHaircutTask;
								document.getElementById("rightWay").value = data.rightWayTask;
								document.getElementById("prettyWorried").value = data.prettyWorriedTask;
								document.getElementById("opportunityScore").value = data.opportunityTask;
								document.getElementById("spurmoment").value = data.spurmomentTask;
								document.getElementById("workedUp").value = data.workedUpTask;
								document.getElementById("wonderPeople").value = data.wonderPeopleTask;
								document.getElementById("goodThings").value = data.goodThingsTask;
								document.getElementById("poorlyImportant").value = data.poorlyTask;
								document.getElementById("newSensations").value = data.newSensationsTask;
								document.getElementById("noHoldsBarred").value = data.noHoldsBarredTask;
								document.getElementById("fearsCompared").value = data.fearsComparedTask;
								document.getElementById("winContest").value = data.winContestTask;
								document.getElementById("makingMistakes").value = data.makingTask;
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
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;s7=0,s8=0,s9=0,s10=0,s11=0,s12=0,s13=0,s14=0,s15=0,s16=0,s17=0,s18=0,s19=0,s20=0,s21=0,s22=0,s23=0,s24=0;
				if(document.getElementById("familyTask").value!=""){
					s1	=	document.getElementById("familyTask").value;
				}
				if(document.getElementById("experienceTask").value!=""){
					s2	=	document.getElementById("experienceTask").value;
				}
				if(document.getElementById("getThingsTask").value!=""){
					s3	=	document.getElementById("getThingsTask").value;
				}
				if(document.getElementById("doingWellTask").value!=""){
					s4	=	document.getElementById("doingWellTask").value;
				}
				if(document.getElementById("somethingNewTask").value!=""){
					s5	=	document.getElementById("somethingNewTask").value;
				}
				if(document.getElementById("dressImportantTask").value!=""){
					s6	=	document.getElementById("dressImportantTask").value;
				}
				if(document.getElementById("exictedTask").value!=""){
					s7	=	document.getElementById("exictedTask").value;
				}
				if(document.getElementById("criticismTask").value!=""){
					s8	=	document.getElementById("criticismTask").value;
				}
				if(document.getElementById("allOutTask").value!=""){
					s9	=	document.getElementById("allOutTask").value;
				}
				if(document.getElementById("otherReasonTask").value!=""){
					s10	=	document.getElementById("otherReasonTask").value;
				}
				if(document.getElementById("getHaircutTask").value!=""){
					s11	=	document.getElementById("getHaircutTask").value;
				}
				if(document.getElementById("rightWayTask").value!=""){
					s12	=	document.getElementById("rightWayTask").value;
				}
				if(document.getElementById("prettyWorriedTask").value!=""){
					s13	=	document.getElementById("prettyWorriedTask").value;
				}
				 if(document.getElementById("opportunityTask").value!=""){
					s14	=	document.getElementById("opportunityTask").value;
				}
                if(document.getElementById("spurmomentTask").value!=""){
					s15	=	document.getElementById("spurmomentTask").value;
				}	
               if(document.getElementById("workedUpTask").value!=""){
					s16	=	document.getElementById("workedUpTask").value;
				}
               if(document.getElementById("wonderPeopleTask").value!=""){
					s17	=	document.getElementById("wonderPeopleTask").value;
				}
               if(document.getElementById("goodThingsTask").value!=""){
					s18	=	document.getElementById("goodThingsTask").value;
				}
                if(document.getElementById("poorlyTask").value!=""){
					s19	=	document.getElementById("poorlyTask").value;
				}
                if(document.getElementById("newSensationsTask").value!=""){
					s20	=	document.getElementById("newSensationsTask").value;
				}
                if(document.getElementById("noHoldsBarredTask").value!=""){
					s21	=	document.getElementById("noHoldsBarredTask").value;
				}
                if(document.getElementById("fearsComparedTask").value!=""){
					s22	=	document.getElementById("fearsComparedTask").value;
				}
                if(document.getElementById("winContestTask").value!=""){
					s23	=	document.getElementById("winContestTask").value;
				}
                if(document.getElementById("makingTask").value!=""){
					s24	=	document.getElementById("makingTask").value;
				}				
				document.getElementById("totalScore").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10)+parseInt(s11)+parseInt(s12)+parseInt(s13)+parseInt(s14)+parseInt(s15)+parseInt(s16)+parseInt(s17)+parseInt(s18)+parseInt(s19)+parseInt(s20)+parseInt(s21)+parseInt(s22)+parseInt(s23)+parseInt(s24);
				
			}
		function disableAllFields(){
			document.getElementById("familyTask").disabled = true;
			document.getElementById("experienceTask").disabled = true;
			document.getElementById("getThingsTask").disabled = true;
			document.getElementById("doingWellTask").disabled = true;
			document.getElementById("somethingNewTask").disabled = true;
			document.getElementById("dressImportantTask").disabled = true;
			document.getElementById("exictedTask").disabled = true;
			document.getElementById("criticismTask").disabled = true;
			document.getElementById("allOutTask").disabled = true;
			document.getElementById("otherReasonTask").disabled = true;
			document.getElementById("getHaircutTask").disabled = true;
			document.getElementById("rightWayTask").disabled = true;
			document.getElementById("prettyWorriedTask").disabled = true;
			document.getElementById("opportunityTask").disabled = true;
			document.getElementById("spurmomentTask").disabled = true;
			document.getElementById("workedUpTask").disabled = true;
			document.getElementById("wonderPeopleTask").disabled = true;
			document.getElementById("goodThingsTask").disabled = true;
			document.getElementById("poorlyTask").disabled = true;
			document.getElementById("newSensationsTask").disabled = true;
			document.getElementById("noHoldsBarredTask").disabled = true;
			document.getElementById("fearsComparedTask").disabled = true;
			document.getElementById("winContestTask").disabled = true;
			document.getElementById("makingTask").disabled = true;
			
			document.getElementById("totalScore").readOnly = true;
			
			
			document.getElementById("familyTask").readOnly = true;
			document.getElementById("experienceTask").readOnly = true;
			document.getElementById("getThingsTask").readOnly = true;
			document.getElementById("doingWellTask").readOnly = true;	
			document.getElementById("somethingNewTask").readOnly = true;
			document.getElementById("dressImportantTask").readOnly = true;
			document.getElementById("exictedTask").readOnly = true;
			document.getElementById("criticismTask").readOnly = true;
			document.getElementById("allOutTask").readOnly = true;
			document.getElementById("otherReasonTask").disabled = true;
			document.getElementById("getHaircutTask").readOnly = true;
			document.getElementById("rightWayTask").readOnly = true;
			document.getElementById("prettyWorriedTask").readOnly = true;
			document.getElementById("opportunityTask").readOnly = true;
			document.getElementById("spurmomentTask").readOnly = true;
			document.getElementById("workedUpTask").readOnly = true;
			document.getElementById("wonderPeopleTask").readOnly = true;
			document.getElementById("goodThingsTask").readOnly = true;
			document.getElementById("poorlyTask").readOnly = true;
			document.getElementById("newSensationsTask").readOnly = true;
			document.getElementById("noHoldsBarredTask").readOnly = true;
			document.getElementById("fearsComparedTask").readOnly = true;
			document.getElementById("winContestTask").readOnly = true;
			document.getElementById("makingTask").readOnly = true;
			$('#preview').show()
		} 
		 function openPrintPage(){
		        window.open('behavioralApproachSystemPrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="behaviorApproachForm" name="behaviorApproachForm" method="POST">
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
									<tr align="center"><b><h2><u>BIS/BAS Scales Behavioral Approach System</u><br></b></h2>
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
				<div style="text-align: left;"><h3><div style="text-align: left;"><h3>Select one of the five responses for each of the fourteen questions:<h3></div><h3></div>
				<div style="text-align: left;"><h3>Choose from the following four response options::<h3></div>
				<div style="text-align: left;"><h3>1=very true for me, 2=somewhat true for me, 3=somewhat false for me, 4=very false for me</h3><div>
				<table width="100%" border="1">
						<tr class="hder" >
						    <th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
							<td>1.A person's family is the most important thing in life.<td>
								<select name="familyTask" id="familyTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'familyImp','family')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="familyImp" name="familyImp" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>2.Even if something bad is about to happen to me, I rarely experience fear or nervousness.</td>
							<td>
								<select name="experienceTask" id="experienceTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'experienceFear','experience1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="experienceFear" name="experienceFear" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>3.I go out of my way to get things I want.</td>
							<td>
								<select name="getThingsTask" id="getThingsTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'getThings','getThings1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="getThings" name="getThings" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>4.When I'm doing well at something I love to keep at it.</td>
							<td>
								<select name="doingWellTask" id="doingWellTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'doingWell','doingWell1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="doingWell" name="doingWell" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>5. I'm always willing to try something new if I think it will be fun.</td>
							<td>
								<select name="somethingNewTask" id="somethingNewTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'somethingNew','somethingNew1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="somethingNew" name="somethingNew" class="input_field_medium" readOnly />
							</td>
						</tr>
					<tr>
							<td>6.How I dress is important to me.</td>
							<td>
								<select name="dressImportantTask" id="dressImportantTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'dressImportant','dressImp1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="dressImportant" name="dressImportant" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>7.When I get something I want, I feel excited and energized.</td>
							<td>
								<select name="exictedTask" id="exictedTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'exictedEnergized','exicted1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="exictedEnergized" name="exictedEnergized" class="input_field_medium" readOnly />
							</td>
						</tr>
							<tr>
							<td>8.Criticism or scolding hurts me quite a bit.</td>
							<td>
								<select name="criticismTask" id="criticismTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'criticismScore','criticism1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="criticismScore" name="criticismScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>9.When I want something I usually go all-out to get it.</td>
							<td>
								<select name="allOutTask" id="allOutTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'allOut','allOut1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="allOut" name="allOut" class="input_field_medium" readOnly />
							</td>
						</tr>
					<tr>
							<td>10.I will often do things for no other reason than that they might be fun.</td>
							<td>
								<select name="otherReasonTask" id="otherReasonTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'otherReason','otherReason1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="otherReason" name="otherReason" class="input_field_medium" readOnly />
							</td>
						</tr>
					<tr>
							<td>11.It's hard for me to find the time to do things such as get a haircut.</td>
							<td>
								<select name="getHaircutTask" id="getHaircutTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'getHaircut','getHaircut1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="getHaircut" name="getHaircut" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>12.If I see a chance to get something I want I move on it right away.</td>
							<td>
								<select name="rightWayTask" id="rightWayTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'rightWay','rightWay1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="rightWay" name="rightWay" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>13.I feel pretty worried or upset when I think or know somebody is angry at me.</td>
							<td>
								<select name="prettyWorriedTask" id="prettyWorriedTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'prettyWorried','pretty1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="prettyWorried" name="prettyWorried" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>14.When I see an opportunity for something I like I get excited right away.</td>
							<td>
								<select name="opportunityTask" id="opportunityTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'opportunityScore','opportunity')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="opportunityScore" name="opportunityScore" class="input_field_medium" readOnly />
							</td>
						</tr>
							<tr>
							<td>15.I often act on the spur of the moment.</td>
							<td>
								<select name="spurmomentTask" id="spurmomentTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'spurmoment','spurmoment1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="spurmoment" name="spurmoment" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>16. If I think something unpleasant is going to happen I usually get pretty "worked up."</td>
							<td>
								<select name="workedUpTask" id="workedUpTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'workedUp','workedUp1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="workedUp" name="workedUp" class="input_field_medium" readOnly />
							</td>
						</tr>
							<tr>
							<td>17. I often wonder why people act the way they do.</td>
							<td>
								<select name="wonderPeopleTask" id="wonderPeopleTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'wonderPeople','wonderPeople1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="wonderPeople" name="wonderPeople" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>18.When good things happen to me, it affects me strongly.</td>
							<td>
								<select name="goodThingsTask" id="goodThingsTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'goodThings','goodThings1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="goodThings" name="goodThings" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>19. I feel worried when I think I have done poorly at something important.</td>
							<td>
								<select name="poorlyTask" id="poorlyTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'poorlyImportant','poorlyImportant1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="poorlyImportant" name="poorlyImportant" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>20. I crave excitement and new sensations.</td>
							<td>
								<select name="newSensationsTask" id="newSensationsTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'newSensations','newSensations1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="newSensations" name="newSensations" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>21. When I go after something I use a "no holds barred" approach.</td>
							<td>
								<select name="noHoldsBarredTask" id="noHoldsBarredTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'noHoldsBarred','noHoldsBarred1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="noHoldsBarred" name="noHoldsBarred" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>22. I have very few fears compared to my friends.</td>
							<td>
								<select name="fearsComparedTask" id="fearsComparedTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'fearsCompared','fearsCompared1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="fearsCompared" name="fearsCompared" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>23. It would excite me to win a contest.</td>
							<td>
								<select name="winContestTask" id="winContestTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'winContest','winContest1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="winContest" name="winContest" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>24. I worry about making mistakes.</td>
							<td>
								<select name="makingTask" id="makingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'makingMistakes','makingMistakes1')">	
									<option  value="">Select</option>
									<option  value="1">very true for me</option>
									<option  value="2">somewhat true for me</option>
									<option  value="3">somewhat false for me</option>
								    <option  value="4">very false for me</option>
								</select>
							</td>
							<td>
								<input type="text" id="makingMistakes" name="makingMistakes" class="input_field_medium" readOnly />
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
								<input type="hidden" name="behavioralId" id="behavioralId"/> 
								<input type="hidden" name="family" id="family"/>
								<input type="hidden" name="experience1" id="experience1"/>
								<input type="hidden" name="getThings1" id="getThings1"/>
								<input type="hidden" name="doingWell1" id="doingWell1"/>
								<input type="hidden" name="somethingNew1" id="somethingNew1"/>
								<input type="hidden" name="dressImp1" id="dressImp1"/>
								<input type="hidden" name="criticism1" id="criticism1"/>
								<input type="hidden" name="allOut1" id="allOut1"/>
								<input type="hidden" name="depressive" id="depressive"/>
								<input type="hidden" name="otherReason1" id="otherReason1"/>
								<input type="hidden" name="getHaircut1" id="getHaircut1"/>
								<input type="hidden" name="rightWay1" id="rightWay1"/>
								<input type="hidden" name="pretty1" id="pretty1"/>
								<input type="hidden" name="opportunity" id="opportunity"/>
								<input type="hidden" name="spurmoment1" id="spurmoment1"/>
								<input type="hidden" name="workedUp1" id="workedUp1"/>
								<input type="hidden" name="wonderPeople1" id="wonderPeople1"/>
								<input type="hidden" name="goodThings1" id="goodThings1"/>
								<input type="hidden" name="poorlyImportant1" id="poorlyImportant1"/>
								<input type="hidden" name="newSensations1" id="newSensations1"/>
								<input type="hidden" name="noHoldsBarred1" id="noHoldsBarred1"/>
								<input type="hidden" name="fearsCompared1" id="fearsCompared1"/>
								<input type="hidden" name="winContest1" id="winContest1"/>
								<input type="hidden" name="makingMistakes1" id="makingMistakes1"/>
								<input type="hidden" name="generatedBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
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