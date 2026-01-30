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
				getbriefPsychiatricNoteWhileLoad();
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
			 var jqxhr = $.post("briefPsychiatricRatingAction.do?dispatch=saveBriefpsychiatric&patientId="+patId+"&episodeId="+epdId, $( "#briefpsychiatricForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Brief Psychiatric', 
						message:  responseText, 
						timeout:   3000 
					});
					getbriefPsychiatricNoteWhileLoad();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		}
		 function signOffPage(){
			//var flag = $("#briefpsychiatricForm").validationEngine('validate');
		//	if(flag){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			var briefPsychiatricId=document.getElementById('briefPsychiatricId').value;
			var jqxhr = $.post("briefPsychiatricRatingAction.do?dispatch=saveBriefpsychiatric&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&briefPsychiatricId="+briefPsychiatricId, $( "#briefpsychiatricForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#briefpsychiatricForm')[0].reset();
					getbriefPsychiatricNoteWhileLoad();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		} 
		 function getbriefPsychiatricNoteWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "briefPsychiatricRatingAction.do?dispatch=getbreifPsychiatric&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.breifpsychiatric.length){
						$.each(data.breifpsychiatric, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("briefPsychiatricId").value = data.briefPsychiatricId;
								document.getElementById("somaticTask").value = data.somaticTask;
								document.getElementById("anxietyTask").value = data.anxietyTask;
								document.getElementById("emotionTask").value = data.emotionTask;
								document.getElementById("conceptualTask").value = data.conceptualTask;
								document.getElementById("guiltFeelingTask").value = data.guiltFeelingTask;
								document.getElementById("tensionTask").value = data.tensionTask;
								document.getElementById("mannerismsTask").value = data.mannerismsTask;
								document.getElementById("grandiosityTask").value = data.grandiosityTask;
								document.getElementById("depressiveTask").value = data.depressiveTask;
								document.getElementById("hostilityTask").value = data.hostilityTask;
								document.getElementById("suspiciousTask").value = data.suspiciousTask;
								document.getElementById("hallucinatoryTask").value = data.hallucinatoryTask;
								document.getElementById("motorRetardationTask").value = data.motorRetardationTask;
								document.getElementById("uncoooperativeTask").value = data.uncoooperativeTask;
								document.getElementById("unusalThroughTask").value = data.unusalThroughTask;
								document.getElementById("bluntedTask").value = data.bluntedTask;
								document.getElementById("excitementTask").value = data.excitementTask;
								document.getElementById("disorientedTask").value = data.disorientedTask;
							
								
								//
					          	document.getElementById("briefPsychiatricId").value = data.briefPsychiatricId;
								document.getElementById("somaticConcern").value = data.somaticTask;
								document.getElementById("anxietyScore").value = data.anxietyTask;
								document.getElementById("emotionWithdrawal").value = data.emotionTask;
								document.getElementById("conceptualDisorg").value = data.conceptualTask;
								document.getElementById("guiltFeeling").value = data.guiltFeelingTask;
								document.getElementById("tensionScore").value = data.tensionTask;
								document.getElementById("mannerismsPosturing").value = data.mannerismsTask;
								document.getElementById("grandiosityScore").value = data.grandiosityTask;
								document.getElementById("depressiveMood").value = data.depressiveTask;
								document.getElementById("hostilityScore").value = data.hostilityTask;
								document.getElementById("suspiciousScore").value = data.suspiciousTask;
								document.getElementById("hallucinatoryBehaviour").value = data.hallucinatoryTask;
								document.getElementById("motorRetardation").value = data.motorRetardationTask;
								document.getElementById("uncoooperativeScore").value = data.uncoooperativeTask;
								document.getElementById("unusalThroughContent").value = data.unusalThroughTask;
								document.getElementById("bluntedAffect").value = data.bluntedTask;
								document.getElementById("excitementScore").value = data.excitementTask;
								document.getElementById("disorientedScore").value = data.disorientedTask;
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
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;s7=0,s8=0,s9=0,s10=0,s11=0,s12=0,s13=0,s14=0,s15=0,s16=0,s17=0,s18=0;
				if(document.getElementById("somaticTask").value!=""){
					s1	=	document.getElementById("somaticTask").value;
				}
				if(document.getElementById("anxietyTask").value!=""){
					s2	=	document.getElementById("anxietyTask").value;
				}
				if(document.getElementById("emotionTask").value!=""){
					s3	=	document.getElementById("emotionTask").value;
				}
				if(document.getElementById("conceptualTask").value!=""){
					s4	=	document.getElementById("conceptualTask").value;
				}
				if(document.getElementById("guiltFeelingTask").value!=""){
					s5	=	document.getElementById("guiltFeelingTask").value;
				}
				if(document.getElementById("tensionTask").value!=""){
					s6	=	document.getElementById("tensionTask").value;
				}
				if(document.getElementById("mannerismsTask").value!=""){
					s7	=	document.getElementById("mannerismsTask").value;
				}
				if(document.getElementById("grandiosityTask").value!=""){
					s8	=	document.getElementById("grandiosityTask").value;
				}
				if(document.getElementById("depressiveTask").value!=""){
					s9	=	document.getElementById("depressiveTask").value;
				}
				if(document.getElementById("hostilityTask").value!=""){
					s10	=	document.getElementById("hostilityTask").value;
				}
				if(document.getElementById("suspiciousTask").value!=""){
					s11	=	document.getElementById("suspiciousTask").value;
				}
				if(document.getElementById("hallucinatoryTask").value!=""){
					s12	=	document.getElementById("hallucinatoryTask").value;
				}
				if(document.getElementById("motorRetardationTask").value!=""){
					s13	=	document.getElementById("motorRetardationTask").value;
				}
				 if(document.getElementById("uncoooperativeTask").value!=""){
					s14	=	document.getElementById("uncoooperativeTask").value;
				}
                if(document.getElementById("unusalThroughTask").value!=""){
					s15	=	document.getElementById("unusalThroughTask").value;
				}	
               if(document.getElementById("bluntedTask").value!=""){
					s16	=	document.getElementById("bluntedTask").value;
				}
               if(document.getElementById("excitementTask").value!=""){
					s17	=	document.getElementById("excitementTask").value;
				}
            if(document.getElementById("disorientedTask").value!=""){
					s18	=	document.getElementById("disorientedTask").value;
				}				
				document.getElementById("totalScore").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10)+parseInt(s11)+parseInt(s12)+parseInt(s13)+parseInt(s14)+parseInt(s15)+parseInt(s16)+parseInt(s17)+parseInt(s18);
				
			}
		function disableAllFields(){
			document.getElementById("somaticTask").disabled = true;
			document.getElementById("anxietyTask").disabled = true;
			document.getElementById("emotionTask").disabled = true;
			document.getElementById("conceptualTask").disabled = true;
			document.getElementById("guiltFeelingTask").disabled = true;
			document.getElementById("tensionTask").disabled = true;
			document.getElementById("mannerismsTask").disabled = true;
			document.getElementById("grandiosityTask").disabled = true;
			document.getElementById("depressiveTask").disabled = true;
			document.getElementById("hostilityTask").disabled = true;
			document.getElementById("suspiciousTask").disabled = true;
			document.getElementById("hallucinatoryTask").disabled = true;
			document.getElementById("motorRetardationTask").disabled = true;
			document.getElementById("uncoooperativeTask").disabled = true;
			document.getElementById("unusalThroughTask").disabled = true;
			document.getElementById("bluntedTask").disabled = true;
			document.getElementById("excitementTask").disabled = true;
			document.getElementById("disorientedTask").disabled = true;
			document.getElementById("totalScore").readOnly = true;
			
			
			document.getElementById("somaticTask").readOnly = true;
			document.getElementById("anxietyTask").readOnly = true;
			document.getElementById("emotionTask").readOnly = true;
			document.getElementById("conceptualTask").readOnly = true;	
			document.getElementById("guiltFeelingTask").readOnly = true;
			document.getElementById("tensionTask").readOnly = true;
			document.getElementById("mannerismsTask").readOnly = true;
			document.getElementById("grandiosityTask").readOnly = true;
			document.getElementById("depressiveTask").readOnly = true;
			document.getElementById("hostilityTask").disabled = true;
			document.getElementById("suspiciousTask").readOnly = true;
			document.getElementById("hallucinatoryTask").readOnly = true;
			document.getElementById("motorRetardationTask").readOnly = true;
			document.getElementById("uncoooperativeTask").readOnly = true;
			document.getElementById("unusalThroughTask").readOnly = true;
			document.getElementById("bluntedTask").readOnly = true;
			document.getElementById("excitementTask").readOnly = true;
			document.getElementById("disorientedTask").readOnly = true;
			
			$('#preview').show()
		} 
		 function openPrintPage(){
		        window.open('briefPsychiatricRatingPrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="briefpsychiatricForm" name="briefpsychiatricForm" method="POST">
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
									<tr align="center"><b><h2><u>BRIEF PSYCHIATRIC RATING SCALE (BPRS)</u><br></b></h2>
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
				<div style="text-align: left;"><h3>Select one of the five responses for each of the fourteen questions:<h3></div>
				<div style="text-align: left;"><h3>0= not assessed, 1=not present, 2=very mild, 3=mild, 4=moderate, 5=moderately severe, 6=severe, 7=extremely severe</h3><div>
				<table width="100%" border="1">
						<tr class="hder" >
						    <th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
							<td><b>1.SOMATIC CONCERN</b>
							<p>Preoccupation with physical health,fear of physical illness,hypochondriasis</p></td>
							<td>
								<select name="somaticTask" id="somaticTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'somaticConcern','somatic')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="somaticConcern" name="somaticConcern" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>2.ANXIETY</b><p>Worry,fear,over-concern for present or future,uneasiness</p></td>
							<td>
								<select name="anxietyTask" id="anxietyTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'anxietyScore','anxiety')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="anxietyScore" name="anxietyScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>3.EMOTIONAL WITHDRAWAL</b><p>Lack of spontaneous interaction,isolation deficiency in relating to others</p></td>
							<td>
								<select name="emotionTask" id="emotionTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'emotionWithdrawal','emotion')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="emotionWithdrawal" name="emotionWithdrawal" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>4.CONCEPTUAL DISORGANIZATION</b><p>Thought processes confused,disconnected,disorganized,disrupted</p></td>
							<td>
								<select name="conceptualTask" id="conceptualTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'conceptualDisorg','conceptual')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="conceptualDisorg" name="conceptualDisorg" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>5.GUILT FEELINGS</b><p>Self-blame,shame,remorse for past behavior</p></td>
							<td>
								<select name="guiltFeelingTask" id="guiltFeelingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'guiltFeeling','guilt')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="guiltFeeling" name="guiltFeeling" class="input_field_medium" readOnly />
							</td>
						</tr>
					<tr>
							<td><b>6.TENSION</b><p>Physical and motor manifestations of nervousness,over-activation</p></td>
							<td>
								<select name="tensionTask" id="tensionTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'tensionScore','tension')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="tensionScore" name="tensionScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>7.MANNERISMS AND POSTURING</b><p>Peculiar,bizarre,unnatural motor behavior</p></td>
							<td>
								<select name="mannerismsTask" id="mannerismsTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'mannerismsPosturing','mannerisms')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="mannerismsPosturing" name="mannerismsPosturing" class="input_field_medium" readOnly />
							</td>
						</tr>
							<tr>
							<td><b>8.GRANDIOSITY</b><p>Exaggerated self-opinion,arrogancee,conviction of unusual power or abilities</p></td>
							<td>
								<select name="grandiosityTask" id="grandiosityTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'grandiosityScore','grandiosity')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="grandiosityScore" name="grandiosityScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>9.DEPRESSIVE MOOD</b><p>Sorrow,sadness,despondency,pessimism</p></td>
							<td>
								<select name="depressiveTask" id="depressiveTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'depressiveMood','depressive')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="depressiveMood" name="depressiveMood" class="input_field_medium" readOnly />
							</td>
						</tr>
					<tr>
							<td><b>10.HOSTILITY</b><p>Animosity,contempt,belligerence,disdain for others</p></td>
							<td>
								<select name="hostilityTask" id="hostilityTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'hostilityScore','hostility')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="hostilityScore" name="hostilityScore" class="input_field_medium" readOnly />
							</td>
						</tr>
					<tr>
							<td><b>11.SUSPICIOUSNESS</b><p>Mistrust,belief others harbor malicious or discriminatory intent</p></td>
							<td>
								<select name="suspiciousTask" id="suspiciousTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'suspiciousScore','suspicious')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="suspiciousScore" name="suspiciousScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>12.HALLUCINATORY BEHAVIOR</b><p>Preceptions without normal external stimulus correspondence</p></td>
							<td>
								<select name="hallucinatoryTask" id="hallucinatoryTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'hallucinatoryBehaviour','hallucinatory')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="hallucinatoryBehaviour" name="hallucinatoryBehaviour" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>13.MOTOR RETARDATION</b><p>Slowed,weakened movements or speech,reduced body tone</p></td>
							<td>
								<select name="motorRetardationTask" id="motorRetardationTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'motorRetardation','motor')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="motorRetardation" name="motorRetardation" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>14.UNCOOPERATIVENESS</b><p>Resistance,guardedness,rejection of authority</p></td>
							<td>
								<select name="uncoooperativeTask" id="uncoooperativeTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'uncoooperativeScore','uncoooperative')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="uncoooperativeScore" name="uncoooperativeScore" class="input_field_medium" readOnly />
							</td>
						</tr>
							<tr>
							<td><b>15.UNUSUAL THOUGHT CONTENT</b><p>Unusual,odd,strange,bizarre thought content</p></td>
							<td>
								<select name="unusalThroughTask" id="unusalThroughTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'unusalThroughContent','unusalThrough')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="unusalThroughContent" name="unusalThroughContent" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>16.BLUNTED AFFECT</b><p>Reduced emotional tone,reduction in formal intensity of feelings,flatness</p></td>
							<td>
								<select name="bluntedTask" id="bluntedTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'bluntedAffect','blunted')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="bluntedAffect" name="bluntedAffect" class="input_field_medium" readOnly />
							</td>
						</tr>
							<tr>
							<td><b>17.EXCITEMENT</b><p>Heightened emotional tone,agitation,increased reactivity</p></td>
							<td>
								<select name="excitementTask" id="excitementTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'excitementScore','excitement')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="excitementScore" name="excitementScore" class="input_field_medium" readOnly />
							</td>
						</tr>
							<tr>
							<td><b>18.DISORIENTATION</b><p>Confusion or lack of proper association for person,place or time</p></td>
							<td>
								<select name="disorientedTask" id="disorientedTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'disorientedScore','disoriented')">	
									<option  value="">Select</option>
									<option  value="0">not assessed</option>
									<option  value="1">not present</option>
									<option  value="2">very mild</option>
								    <option  value="3">mild</option>
									<option  value="4">moderate</option>
									<option  value="5">moderately severe</option>
									<option  value="6">severe</option>
									<option  value="7">extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="disorientedScore" name="disorientedScore" class="input_field_medium" readOnly />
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
								<input type="hidden" name="otWorklistId" id="otWorklistId"/> 
								<input type="hidden" name="first" id="first"/>
								<input type="hidden" name="anxiety" id="anxiety"/>
								<input type="hidden" name="somatic" id="somatic"/>
								<input type="hidden" name="conceptual" id="conceptual"/>
								<input type="hidden" name="guilt" id="guilt"/>
								<input type="hidden" name="tension" id="tension"/>
								<input type="hidden" name="language" id="language"/>
								<input type="hidden" name="grandiosity" id="grandiosity"/>
								<input type="hidden" name="depressive" id="depressive"/>
								<input type="hidden" name="hostility" id="hostility"/>
								<input type="hidden" name="suspicious" id="suspicious"/>
								<input type="hidden" name="hallucinatory" id="hallucinatory"/>
								<input type="hidden" name="motor" id="motor"/>
								<input type="hidden" name="uncoooperative" id="uncoooperative"/>
								<input type="hidden" name="unusalThrough" id="unusalThrough"/>
								<input type="hidden" name="blunted" id="blunted"/>
								<input type="hidden" name="excitement" id="excitement"/>
								<input type="hidden" name="disoriented" id="disoriented"/>
								<input type="hidden" name="generatedBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
								<input type="hidden" name="briefPsychiatricId" id="briefPsychiatricId"/>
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