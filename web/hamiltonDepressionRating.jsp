<%@page import="java.util.Date"%>
<%@page import="com.cgsl.neura.administration.PatientRegistrationDAO"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MealPlanTbl" %>
<%@ page import="com.cgsl.neura.clinical.EpisodeDAO" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="hamiltonDepressionRatingTblBean" class="com.cgsl.neura.bean.HamiltonDepressionRatingTbl" scope="page" />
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
			String emrID=request.getParameter("emrID");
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
						if(epType=='opd' || epType=='hlck' || epType=='proc' || epType=='tc')  {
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
						getHamiltonDepression();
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
			//alert(document.getElementById('record').disabled=true);
			document.getElementById('record').disabled=true;
			document.getElementById('signOffBtn').disabled=true;
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			 var jqxhr = $.post("hamiltonDepressionRatingAction.do?dispatch=saveHamiltonDepressionRating&patientId="+patId+"&episodeId="+epdId, $( "#hamiltonDepressionRatingForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Hamilton Depression Rating Scale', 
						message:  responseText, 
						timeout:   3000 
					});
					
					getHamiltonDepression();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		} 
	 	
		
		function signOffPage(){
			//var flag = $("#hamiltonDepressionRatingForm").validationEngine('validate');
		//	if(flag){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			//alert("signoff"+document.getElementById('patientID').value);
			var epdId=document.getElementById('episodeID').value;
			//alert("episodeId"+ document.getElementById('patientID').value);
			var hamiltonDepressionId=document.getElementById('hamiltonDepressionId').value;
			var jqxhr = $.post("hamiltonDepressionRatingAction.do?dispatch=saveHamiltonDepressionRating&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&hamiltonDepressionId="+hamiltonDepressionId, $( "#hamiltonDepressionRatingForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#hamiltonDepressionRatingForm')[0].reset();
					getHamiltonDepression();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		};
		function getHamiltonDepression(){
			//alert("aa"+document.getElementById('patientID').value);

			var patId=document.getElementById('patientID').value;
		//alert("patId    asdsad"+patId);
			var epdId=document.getElementById('episodeID').value;
			//alert("epdId    asdsad"+epdId);
			$.ajax({
				type: "GET",
				url: "hamiltonDepressionRatingAction.do?dispatch=getHamiltonDepressionRating&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){


					if(data.HamiltonDepressionRating.length){
                      //alert(data.HamiltonDepressionRating.length);
						$.each(data.HamiltonDepressionRating, function(i,data){

							//if(data.signOff=="" || data.signOff=="0"){
								//alert("signoff"+data.signOff);
								document.getElementById("hamiltonDepressionId").value = data.hamiltonDepressionId;
								
								document.getElementById("depressedMoodTask").value = data.depressedMood;
								document.getElementById("feelingsOfGuiltTask").value = data.feelingsOfGuilt;
								document.getElementById("suicideTask").value = data.suicide;
								document.getElementById("insomniaEarlyTask").value = data.insomniaEarly;
								document.getElementById("insomniaMiddleTask").value = data.insomniaMiddle;
								document.getElementById("insomniaLateTask").value = data.insomniaLate;
								document.getElementById("workAndActivitiesTask").value = data.workAndActivities;
								document.getElementById("retardationTask").value = data.retardation;
								document.getElementById("agitationTask").value = data.agitation;
								document.getElementById("anxietyPsychicTask").value = data.anxietyPsychic;
								document.getElementById("anxietySomaticTask").value = data.anxietySomatic;
								document.getElementById("somaticSymptomsGastrointestinalTask").value = data.somaticSymptomsGastrointestinal;
								document.getElementById("somaticSymptomsGeneralTask").value = data.somaticSymptomsGeneral;
								document.getElementById("genitalSymptomsTask").value = data.genitalSymptoms;
								document.getElementById("hypochondriasisTask").value = data.hypochondriasis;
								document.getElementById("ratingByHistoryTask").value = data.ratingByHistory;
								document.getElementById("ratingByWardTask").value = data.ratingByWard;
								document.getElementById("insightTask").value = data.insight;
								document.getElementById("symptomsMorningEveningTask").value = data.symptomsMorningEvening;
								document.getElementById("rateSeverityTask").value = data.rateSeverity;
								document.getElementById("depersonalizationAndDerealizationTask").value = data.depersonalizationAndDerealization;
								document.getElementById("paranoidSymptomsTask").value = data.paranoidSymptoms;
								document.getElementById("obsessionalSymptomsTask").value = data.obsessionalSymptoms;
								
								document.getElementById("depressedMood").value = data.depressedMood;
								document.getElementById("feelingsOfGuilt").value = data.feelingsOfGuilt;
								document.getElementById("suicide").value = data.suicide;
								document.getElementById("insomniaEarly").value = data.insomniaEarly;
								document.getElementById("insomniaMiddle").value = data.insomniaMiddle;
								document.getElementById("insomniaLate").value = data.insomniaLate;	
								document.getElementById("workAndActivities").value = data.workAndActivities;
								document.getElementById("retardation").value = data.retardation;
								document.getElementById("agitation").value = data.agitation;
								document.getElementById("anxietyPsychic").value = data.anxietyPsychic;
								document.getElementById("anxietySomatic").value = data.anxietySomatic;
								document.getElementById("somaticSymptomsGastrointestinal").value = data.somaticSymptomsGastrointestinal;
								document.getElementById("somaticSymptomsGeneral").value = data.somaticSymptomsGeneral;
						        document.getElementById("genitalSymptoms").value = data.genitalSymptoms;
						        document.getElementById("hypochondriasis").value = data.hypochondriasis;
								document.getElementById("ratingByHistory").value = data.ratingByHistory;
								document.getElementById("ratingByWard").value = data.ratingByWard;
								document.getElementById("insight").value = data.insight;
								document.getElementById("symptomsMorningEvening").value = data.symptomsMorningEvening;
								document.getElementById("rateSeverity").value = data.rateSeverity;
								document.getElementById("depersonalizationAndDerealization").value = data.depersonalizationAndDerealization;
								document.getElementById("paranoidSymptoms").value = data.paranoidSymptoms;
								document.getElementById("obsessionalSymptoms").value = data.obsessionalSymptoms;
								document.getElementById("total").value = data.total;
								document.getElementById("generatedBy").value=data.generatedBy;
								document.getElementById("generatedBy").innerHTML=data.generatedBy;
								document.getElementById("generatedDate").value = data.generatedDate;
									document.getElementById("generatedDate").innerHTML = data.generatedDate;
								//alert(data.signOff);
								if(data.signOff=="1"){
												//alert("afetr signoff 1"+" "+data.signOff);
									//alert("afetr signoff 1");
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
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;s7=0,s8=0,s9=0,s10=0,s11=0,s12=0,s13=0,s14=0,s15=0,s16=0,s17=0,s18=0,s19=0,s20=0,s21=0,s22=0,s23=0;
				if(document.getElementById("depressedMoodTask").value!=""){
					s1	=	document.getElementById("depressedMoodTask").value;
				}
				if(document.getElementById("feelingsOfGuiltTask").value!=""){
					s2	=	document.getElementById("feelingsOfGuiltTask").value;
				}
				if(document.getElementById("suicideTask").value!=""){
					s3	=	document.getElementById("suicideTask").value;
				}
				if(document.getElementById("insomniaEarlyTask").value!=""){
					s4	=	document.getElementById("insomniaEarlyTask").value;
				}
				if(document.getElementById("insomniaMiddleTask").value!=""){
					s5	=	document.getElementById("insomniaMiddleTask").value;
				}
				if(document.getElementById("insomniaLateTask").value!=""){
					s6	=	document.getElementById("insomniaLateTask").value;
				}
				if(document.getElementById("workAndActivitiesTask").value!=""){
					s7	=	document.getElementById("workAndActivitiesTask").value;
				}
				if(document.getElementById("retardationTask").value!=""){
					s8	=	document.getElementById("retardationTask").value;
				}
				if(document.getElementById("agitationTask").value!=""){
					s9	=	document.getElementById("agitationTask").value;
				}
				if(document.getElementById("anxietyPsychicTask").value!=""){
					s10	=	document.getElementById("anxietyPsychicTask").value;
				}
				if(document.getElementById("anxietySomaticTask").value!=""){
					s11	=	document.getElementById("anxietySomaticTask").value;
				}
				if(document.getElementById("somaticSymptomsGastrointestinalTask").value!=""){
					s12	=	document.getElementById("somaticSymptomsGastrointestinalTask").value;
				}
				if(document.getElementById("somaticSymptomsGeneralTask").value!=""){
					s13	=	document.getElementById("somaticSymptomsGeneralTask").value;
				}
				 if(document.getElementById("genitalSymptomsTask").value!=""){
					s14	=	document.getElementById("genitalSymptomsTask").value;
				} 
				 if(document.getElementById("hypochondriasisTask").value!=""){
						s15	=	document.getElementById("hypochondriasisTask").value;
					}
					if(document.getElementById("ratingByHistoryTask").value!=""){
						s16	=	document.getElementById("ratingByHistoryTask").value;
					}
					if(document.getElementById("ratingByWardTask").value!=""){
						s17	=	document.getElementById("ratingByWardTask").value;
					}
					if(document.getElementById("insightTask").value!=""){
						s18	=	document.getElementById("insightTask").value;
					}
					if(document.getElementById("symptomsMorningEveningTask").value!=""){
						s19	=	document.getElementById("symptomsMorningEveningTask").value;
				} 
				 if(document.getElementById("rateSeverityTask").value!=""){
						s20	=	document.getElementById("rateSeverityTask").value;
					}
					if(document.getElementById("depersonalizationAndDerealizationTask").value!=""){
						s21	=	document.getElementById("depersonalizationAndDerealizationTask").value;
					}
					if(document.getElementById("paranoidSymptomsTask").value!=""){
						s22	=	document.getElementById("paranoidSymptomsTask").value;
					}
					if(document.getElementById("obsessionalSymptomsTask").value!=""){
						s23	=	document.getElementById("obsessionalSymptomsTask").value;
					}
				document.getElementById("total").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10)+parseInt(s11)+parseInt(s12)+parseInt(s13)+parseInt(s14)+parseInt(s15)+parseInt(s16)+parseInt(s17)+parseInt(s18)+parseInt(s19)+parseInt(s20)+parseInt(s21)+parseInt(s22)+parseInt(s23);
				
			}
		function disableAllFields(){
			//alert("disable method");
			document.getElementById("depressedMoodTask").disabled = true;
			document.getElementById("feelingsOfGuiltTask").disabled = true;
			document.getElementById("suicideTask").disabled = true;
			document.getElementById("insomniaEarlyTask").disabled = true;
			document.getElementById("insomniaMiddleTask").disabled = true;
			document.getElementById("insomniaLateTask").disabled = true;
			document.getElementById("workAndActivitiesTask").disabled = true;
			document.getElementById("retardationTask").disabled = true;
			document.getElementById("agitationTask").disabled = true;
			document.getElementById("anxietyPsychicTask").disabled = true;
			document.getElementById("anxietySomaticTask").disabled = true;
			document.getElementById("somaticSymptomsGastrointestinalTask").disabled = true;
			document.getElementById("somaticSymptomsGeneralTask").disabled = true;
			document.getElementById("genitalSymptomsTask").disabled = true;
			document.getElementById("hypochondriasisTask").disabled = true;
			document.getElementById("ratingByHistoryTask").disabled = true;
			document.getElementById("ratingByWardTask").disabled = true;
			document.getElementById("insightTask").disabled = true;
			document.getElementById("symptomsMorningEveningTask").disabled = true;
			document.getElementById("rateSeverityTask").disabled = true;
			document.getElementById("depersonalizationAndDerealizationTask").disabled = true;
			document.getElementById("paranoidSymptomsTask").disabled = true;
			document.getElementById("obsessionalSymptomsTask").disabled = true;
			document.getElementById("total").readOnly = true;
			
			document.getElementById("depressedMoodTask").readOnly = true;
			document.getElementById("feelingsOfGuiltTask").readOnly = true;
			document.getElementById("suicideTask").readOnly = true;
			document.getElementById("insomniaEarlyTask").readOnly = true;
			document.getElementById("insomniaMiddleTask").readOnly = true;
			document.getElementById("insomniaLateTask").readOnly = true;	
			document.getElementById("workAndActivitiesTask").readOnly = true;
			document.getElementById("retardationTask").readOnly = true;
			document.getElementById("agitationTask").readOnly = true;
			document.getElementById("anxietyPsychicTask").readOnly = true;
			document.getElementById("anxietySomaticTask").readOnly = true;
			document.getElementById("somaticSymptomsGastrointestinalTask").readOnly = true;
			document.getElementById("somaticSymptomsGeneralTask").readOnly = true;
	        document.getElementById("genitalSymptomsTask").readOnly = true;
	        document.getElementById("hypochondriasisTask").readOnly = true;
			document.getElementById("ratingByHistoryTask").readOnly = true;
			document.getElementById("ratingByWardTask").readOnly = true;
			document.getElementById("insightTask").readOnly = true;
			document.getElementById("symptomsMorningEveningTask").readOnly = true;
			document.getElementById("rateSeverityTask").readOnly = true;
			document.getElementById("depersonalizationAndDerealizationTask").readOnly = true;
			document.getElementById("paranoidSymptomsTask").readOnly = true;
			document.getElementById("obsessionalSymptomsTask").readOnly = true;
			$('#preview').show()
		}
		function openPrintPage(){
	
			window.open('hamiltonDepressionRatingPrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="hamiltonDepressionRatingForm" name="hamiltonDepressionRatingForm" action="hamiltonDepressionRatingAction.do" method="POST">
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
									<tr align="center"><b><h2><u>Hamilton Depression Rating Scale</u><br></b></h2>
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
				<!--<div style="text-align: left;"><h3>Which of The following symptoms apply to you at this time?Please mark the appropriate box for each symptom <br>For symptoms that do not apply, please mark "none"<h3></div>
				<div style="text-align: left;"><h3>0= None,1=Mild,2=Moderate,3=Severe,4=Extremely severe </h3><div>-->
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
						<!--<tr bgcolor="orange"><td>Symptoms</td><td><td></td></td></tr>-->
							<td>1. Depressed Mood </td>
							<td>
								<select name="depressedMoodTask" id="depressedMoodTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'depressedMood','depressedMood1')">	
									<option  value="">Select</option>
									<option  value="0">Absent</option>
									<option  value="1">These feeling states indicated only on questioning</option>
									<option  value="2">These feeling states spontaneously reported verbally</option>
									<option  value="3">Communicates feeling states nonverbally, i.e.,through facial expression, posture, voice and tendency to weep</option>
									<option  value="4">Patient reports VIRTUALLY ONLY these feeling states in his spontaneous verbal and nonverbal communication</option>
																
						</select>
							</td>
							<td>
								<input type="text" id="depressedMood" name="depressedMood" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>2. Feelings of Guilt</td>
							<td>
								<select name="feelingsOfGuiltTask" id="feelingsOfGuiltTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'feelingsOfGuilt','feelingsOfGuilt1')">	
									<option  value="">Select</option>
									<option  value="0">Absent</option>
									<option  value="1">Self-reproach, feels he has let people down</option>
									<option  value="2">Ideas of guilt or rumination over past errors or sinful deeds</option>
									<option  value="3">Present illness is a punishment. Delusions of guilt</option>
									<option  value="4">Hears accusatory or denunciatory voices and/or experiences threatening visual hallucinations</option>
								</select>
							</td>
							<td>
								<input type="text" id="feelingsOfGuilt" name="feelingsOfGuilt" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>3. Suicide</td>
							<td>
								<select name="suicideTask" id="suicideTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'suicide','suicideTask1')">	
									<option  value="">Select</option>
									<option  value="0">Absent</option>
									<option  value="1">Feels life is not worth living</option>
									<option  value="2">Wishes he were dead or any thoughts of possible death to self</option>
									<option  value="3">Suicide ideas or gesture</option>
									<option  value="4">Attempts at suicide (any serious attempt rates 4)</option>
								</select>
							</td>
							<td>
								<input type="text" id="suicide" name="suicide" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>4. Insomnia Early</td>
							<td>
								<select name="insomniaEarlyTask" id="insomniaEarlyTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'insomniaEarly','insomniaEarly1')">	
									<option  value="">Select</option>
									<option  value="0">No difficulty falling asleep</option>
									<option  value="1">Complains of occasional difficulty falling asleep i.e., more than 1/2 hour</option>
									<option  value="2">Complains of nightly difficulty falling asleep</option>
								</select>
							</td>
							<td>
								<input type="text" id="insomniaEarly" name="insomniaEarly" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>5. Insomnia Middle</td>
							<td>
								<select name="insomniaMiddleTask" id="insomniaMiddleTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'insomniaMiddle','insomniaMiddle1')">	
									<option  value="">Select</option>
									<option  value="0">No difficulty</option>
									<option  value="1">Patient complains of being restless and disturbed during the night</option>
									<option  value="2">Waking during the night - any getting out of bed rates 2(except for purposes of voiding)</option>
								</select>
							</td>
							<td>
								<input type="text" id="insomniaMiddle" name="insomniaMiddle" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>6. Insomnia Late</td>
							<td>
								<select name="insomniaLateTask" id="insomniaLateTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'insomniaLate','insomniaLate1')">	
									<option  value="">Select</option>
									<option  value="0">No difficulty</option>
									<option  value="1">Waking in early hours of the morning but goes back to sleep</option>
								</select>
							</td>
							<td>
								<input type="text" id="insomniaLate" name="insomniaLate" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
						<td>7. Work and Activities</td>
							<td>
								<select name="workAndActivitiesTask" id="workAndActivitiesTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'workAndActivities','workAndActivities1')">	
									<option  value="">Select</option>
									<option  value="0">No difficulty</option>
									<option  value="1">Thoughts and feelings of incapacity, fatigue or weakness related to activities; work or hobbies</option>
									<option  value="2">Loss of interest in activity; hobbies or work - either directly reported by patient, or indirect in listlessness, indecision and vacillation (feels he has to push self to work or activities)</option>
									<option  value="3">Decrease in actual time spent in activities or decrease in productivity. In hospital, rate 3 if patient does not spend at least three hours a day in activities (hospital job or hobbies) exclusive of ward chores.</option>
									<option  value="4">Stopped working because of present illness. In hospital, rate 4 if patient engages in no activities except ward chores, or if patient fails to perform ward chores unassisted.</option>
								</select>
							</td>
							<td>
								<input type="text" id="workAndActivities" name="workAndActivities" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>8. Retardation</td>
							<td>
								<select name="retardationTask" id="retardationTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'retardation','retardation1')">	
									<option  value="">Select</option>
									<option  value="0">Normal speech and thought</option>
									<option  value="1">Slight retardation at interview</option>
									<option  value="2">Obvious retardation at interview</option>
									<option  value="3">Interview difficult</option>
									<option  value="4">Complete stupor</option>
								</select>
							</td>
							<td>
								<input type="text" id="retardation" name="retardation" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>9. Agitation</td>
							<td>
								<select name="agitationTask" id="agitationTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'agitation','agitation1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">"Playing with" hand, hair, etc.</option>
									<option  value="2">Hand-wringing, nail-biting, biting of lips</option>
								</select>
							</td>
							<td>
								<input type="text" id="agitation" name="agitation" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>10. Anxiety-Psychic </td>
							<td>
								<select name="anxietyPsychicTask" id="anxietyPsychicTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'anxietyPsychic','anxietyPsychic1')">	
									<option  value="">Select</option>
									<option  value="0">No difficulty</option>
									<option  value="1">Subjective tension and irritability</option>
									<option  value="2">Worrying about minor matters</option>
									<option  value="3">Apprehensive attitude apparent in face or speech</option>
									<option  value="4">Fears expressed without questioning</option>
								</select>
							</td>
							<td>
								<input type="text" id="anxietyPsychic" name="anxietyPsychic" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>11. <b>Anxiety-Somatic</b><br>(Physiological concomitants of anxiety such as: Gastrointestinal - dry mouth, wind, indigestion,diarrhea, cramps, belching Cardiovascular palpitations, headaches Respiratory - hyperventilation, sighing Urinary frequency Sweating)</td>
							<td>
								<select name="anxietySomaticTask" id="anxietySomaticTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'anxietySomatic','anxietySomatic1')">	
									<option  value="">Select</option>
									<option  value="0">Absent</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Incapacitating</option>
								</select>
							</td>
							<td>
								<input type="text" id="anxietySomatic" name="anxietySomatic" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>12. Somatic Symptoms - Gastrointestinal</td>
							<td>
								<select name="somaticSymptomsGastrointestinalTask" id="somaticSymptomsGastrointestinalTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'somaticSymptomsGastrointestinal','somaticSymptomsGastrointestinal1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Loss of appetite but eating without staff encouragement. Heavy feelings in abdomen.</option>
									<option  value="2">Difficulty eating without staff urging. Requests or requires laxatives or medications for bowels or medication for G.I. symptoms.</option>
								</select>
							</td>
							<td>
								<input type="text" id="somaticSymptomsGastrointestinal" name="somaticSymptomsGastrointestinal" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>13. Somatic Symptoms - General</td>
							<td>
								<select name="somaticSymptomsGeneralTask" id="somaticSymptomsGeneralTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'somaticSymptomsGeneral','somaticSymptomsGeneral1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Heaviness in limbs, back or head, backaches, headache, muscle aches, loss of energy and fatigability</option>
									<option  value="2">Any clear-cut symptom rates 2</option>
								</select>
							</td>
							<td>
								<input type="text" id="somaticSymptomsGeneral" name="somaticSymptomsGeneral" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>14.<b> Genital Symptoms</b><br>(Not ascertained Symptoms such as: loss of libido, menstrual disturbances)</td>
							<td>
								<select name="genitalSymptomsTask" id="genitalSymptomsTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'genitalSymptoms','genitalSymptoms1')">	
									<option  value="">Select</option>
									<option  value="0">Absent</option>
									<option  value="1">Mild</option>
									<option  value="2">Severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="genitalSymptoms" name="genitalSymptoms" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>15. Hypochondriasis</td>
							<td>
								<select name="hypochondriasisTask" id="hypochondriasisTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'hypochondriasis','hypochondriasis1')">	
									<option  value="">Select</option>
									<option  value="0">Not present</option>
									<option  value="1">Self-absorption (bodily)</option>
									<option  value="2">Preoccupation with health</option>
									<option  value="3">Frequent complaints, requests for help, etc.</option>
									<option  value="4">Hypochondriacal delusions</option>
								</select>
							</td>
							<td>
								<input type="text" id="hypochondriasis" name="hypochondriasis" class="input_field_medium" readOnly />
							</td>
						</tr>
						<td> <align="left">16.<b> Loss of Weight (Rate either A or B)</b></td>
									
						<tr>
							<td> A) When Rating by History:</td>
							<td>
								<select name="ratingByHistoryTask" id="ratingByHistoryTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'ratingByHistory','ratingByHistory1')">	
									<option  value="">Select</option>
									<option  value="0">No weight loss</option>
									<option  value="1">Probable weight loss associated with present illness</option>
									<option  value="2">Definite (according to patient) weight loss</option>
								</select>
							</td>
							<td>
								<input type="text" id="ratingByHistory" name="ratingByHistory" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td> B) On Weekly Ratings by Ward Psychiatrist, When Actual Changes are Measured:</td>
							<td>
								<select name="ratingByWardTask" id="ratingByWardTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'ratingByWard','ratingByWard1')">	
									<option  value="">Select</option>
									<option  value="0">Less than 1 lb. weight loss in week</option>
									<option  value="1">Greater than 1 lb. weight loss in week</option>
									<option  value="2">Greater than 2 lb. weight loss in week</option>
								</select>
							</td>
							<td>
								<input type="text" id="ratingByWard" name="ratingByWard" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>17. Insight</td>
							<td>
								<select name="insightTask" id="insightTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'insight','insight1')">	
									<option  value="">Select</option>
									<option  value="0">Acknowledges being depressed and ill</option>
									<option  value="1">Acknowledges illness but attributes cause to bad food,climate, overwork, virus, need for rest, etc.</option>
									<option  value="2">Denies being ill at all</option>
								</select>
							</td>
							<td>
								<input type="text" id="insight" name="insight" class="input_field_medium" readOnly />
							</td>
						</tr>	
						<td> <align="left">18.<b> Diurnal Variation</b></td>
						<tr>
							<td>A) Note whether symptoms are worse in the morning or evening (Mark none if no variations)</td>
							<td>
								<select name="symptomsMorningEveningTask" id="symptomsMorningEveningTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'symptomsMorningEvening','symptomsMorningEvening1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Symptoms worse in the morning</option>
									<option  value="2">Symptoms worse in the evening</option>
								</select>
							</td>
							<td>
								<input type="text" id="symptomsMorningEvening" name="symptomsMorningEvening" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>B) If there are variations please rate severity (Mark none if no variations)</td>
							<td>
								<select name="rateSeverityTask" id="rateSeverityTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'rateSeverity','rateSeverity1')">	
									<option  value="">Select</option>
									<option  value="0">None.</option>
									<option  value="1">Mild</option>
									<option  value="2">Severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="rateSeverity" name="rateSeverity" class="input_field_medium" readOnly />
							</td>
						</tr>
									
						<tr>
							<td>19. Depersonalization and Derealization (Such as feeling of unreality, nihilistic ideas) </td>
							<td>
								<select name="depersonalizationAndDerealizationTask" id="depersonalizationAndDerealizationTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'depersonalizationAndDerealization','depersonalizationAndDerealization1')">	
									<option  value="">Select</option>
									<option  value="0">Absent</option>
									<option  value="1">Mild</option>
									<option  value="2">incapacitating</option>
								</select>
							</td>
							<td>
								<input type="text" id="depersonalizationAndDerealization" name="depersonalizationAndDerealization" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>20. Paranoid Symptoms</td>
							<td>
								<select name="paranoidSymptomsTask" id="paranoidSymptomsTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'paranoidSymptoms','paranoidSymptoms1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Ideas of reference</option>
									<option  value="2">Suspicious</option>
									<option  value="3">Delutions of reference and persecution</option>
								</select>
							</td>
							<td>
								<input type="text" id="paranoidSymptoms" name="paranoidSymptoms" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>21. Obsessional and Compulsive Symptoms</td>
							<td>
								<select name="obsessionalSymptomsTask" id="obsessionalSymptomsTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'obsessionalSymptoms','obsessionalSymptoms1')">	
									<option  value="">Select</option>
									<option  value="0">Absent</option>
									<option  value="1">Mild</option>
									<option  value="2">Severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="obsessionalSymptoms" name="obsessionalSymptoms" class="input_field_medium" readOnly />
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
								<input type="hidden" name="hamiltonDepressionId" id="hamiltonDepressionId"/> 
								<input type="hidden" name="depressedMood1" id="depressedMood1"/>
								<input type="hidden" name="feelingsOfGuilt1" id="feelingsOfGuilt1"/>
								<input type="hidden" name="suicideTask1" id="suicideTask1"/>
								<input type="hidden" name="insomniaEarly1" id="insomniaEarly1"/>
								<input type="hidden" name="insomniaMiddle1" id="insomniaMiddle1"/>
								<input type="hidden" name="genBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
								<input type="hidden" name="insomniaLate1" id="insomniaLate1"/>
								<input type="hidden" name="workAndActivities1" id="workAndActivities1"/>
								<input type="hidden" name="retardation1" id="retardation1"/>
								<input type="hidden" name="agitation1" id="agitation1"/>
								<input type="hidden" name="anxietyPsychic1" id="anxietyPsychic1"/>
								<input type="hidden" name="anxietySomatic1" id="anxietySomatic1"/>
								<input type="hidden" name="somaticSymptomsGastrointestinal1" id="somaticSymptomsGastrointestinal1"/>
								<input type="hidden" name="somaticSymptomsGeneral1" id="somaticSymptomsGeneral1"/>
								<input type="hidden" name="genitalSymptoms1" id="genitalSymptoms1"/>
								<input type="hidden" name="hypochondriasis1" id="hypochondriasis1"/>
								<input type="hidden" name="ratingByHistory1" id="ratingByHistory1"/>
								<input type="hidden" name="ratingByWard1" id="ratingByWard1"/>
								<input type="hidden" name="insight1" id="insight1"/>
								<input type="hidden" name="symptomsMorningEvening1" id="symptomsMorningEvening1"/>
								<input type="hidden" name="rateSeverity1" id="rateSeverity1"/>
								<input type="hidden" name="depersonalizationAndDerealization1" id="depersonalizationAndDerealization1"/>
								<input type="hidden" name="paranoidSymptoms1" id="paranoidSymptoms1"/>
								<input type="hidden" name="obsessionalSymptoms1" id="obsessionalSymptoms1"/>
								<input type="hidden" name="hamiltonDepressionId" id="hamiltonDepressionId"/>
							   <input type="hidden" name="signOff" id="signOff" />
							  <input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
							   <input type="hidden" name="episodeID" id="episodeID" value="<%=epdId%>" />
							   <input type="hidden" name="genBy" id="generatedBy" />
							   <input type="hidden" name="generatedDateTime1" id="generatedDateTime1" />
								<input type="hidden" name="emrIDD" id="emrIDD" />
							   <input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				<br>
				
			</form>
					
			</div>
		</div>
	</body>
</html>
