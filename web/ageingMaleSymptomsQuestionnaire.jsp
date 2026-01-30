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
	
			  	<%--<document.getElementById('patientIdPP').innerHTML = '<%=request.getParameter("patientId")%>';
				document.getElementById('episodeId').innerHTML = '<%=request.getParameter("episodeId")%>';
			   
			  <%		if(request.getAttribute("status") != null) {	%>
				 //alert("status");
				 <%	String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Adult ADHD Self-Report Note', 
			            message:  '<%=status%>', 
			            timeout:   10000 
			        });
		<%		}	%>	  --%>
 
			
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
				getAgeingMaleSymptoms();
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
			 var jqxhr = $.post("ageingMaleSymptomsQuestionnaireAction.do?dispatch=saveAgeingMaleSymptomsQuestionnaire&patientId="+patId+"&episodeId="+epdId, $( "#ageingMaleSymptomsQuestionnaireForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Ageing Males Symptoms (AMS) Questionnaire', 
						message:  responseText, 
						timeout:   3000 
					});
					
					getAgeingMaleSymptoms();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		} 
	 	
		<%-- <%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
	%>
		function set(target) {
			alert(document.getElementById("episodeId1").value);
			alert('rasheed');
			alert(target);
			document.adultSelfReportScaleForm.dispatch.value	=	target;
			
			
		}  --%>
		function signOffPage(){
			//var flag = $("#ageingMaleSymptomsQuestionnaireForm").validationEngine('validate');
		//	if(flag){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			//alert("signoff"+document.getElementById('patientID').value);
			var epdId=document.getElementById('episodeID').value;
			//alert("episodeId"+ document.getElementById('patientID').value);
			var ageingSymptomsId=document.getElementById('ageingSymptomsId').value;
			var jqxhr = $.post("ageingMaleSymptomsQuestionnaireAction.do?dispatch=saveAgeingMaleSymptomsQuestionnaire&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&ageingSymptomsId="+ageingSymptomsId, $( "#ageingMaleSymptomsQuestionnaireForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#ageingMaleSymptomsQuestionnaireForm')[0].reset();
					getAgeingMaleSymptoms();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		}
		function getAgeingMaleSymptoms(){
			//alert("aa"+document.getElementById('patientID').value);

			var patId=document.getElementById('patientID').value;
		//alert("patId    asdsad"+patId);
			var epdId=document.getElementById('episodeID').value;
			//alert("epdId    asdsad"+epdId);
			$.ajax({
				type: "GET",
				url: "ageingMaleSymptomsQuestionnaireAction.do?dispatch=getAgeingMaleSymptomsQuestionnaire&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){


					if(data.AgeingMaleSymptomsQuestionnaire.length){
                      //alert(data.AgeingMaleSymptomsQuestionnaire.length);
						$.each(data.AgeingMaleSymptomsQuestionnaire, function(i,data){

							//if(data.signOff=="" || data.signOff=="0"){
								//alert("signoff"+data.signOff);
								document.getElementById("ageingSymptomsId").value = data.ageingSymptomsId;
								
								document.getElementById("generalWellBeingTask").value = data.generalWellBeing;
								document.getElementById("jointMuscularPainTask").value = data.jointMuscularPain;
								document.getElementById("excessiveSweatingTask").value = data.excessiveSweating;
								document.getElementById("sleepProblemsTask").value = data.sleepProblems;
								document.getElementById("feelingTiredTask").value = data.feelingTired;
								document.getElementById("irritabilityTask").value = data.irritability;
								document.getElementById("nervousnessTask").value = data.nervousness;
								document.getElementById("anxietyTask").value = data.anxiety;
								document.getElementById("physicalExhaustionTask").value = data.physicalExhaustion;
								document.getElementById("muscularStrengthTask").value = data.muscularStrength;
								document.getElementById("depressiveMoodTask").value = data.depressiveMood;
								document.getElementById("feelingPeakTask").value = data.feelingPeak;
								document.getElementById("feelingBurntOutTask").value = data.feelingBurntOut;
								document.getElementById("beardGrowthTask").value = data.beardGrowth;
								document.getElementById("decreaseInAbilityTask").value = data.decreaseInAbility;
								document.getElementById("morningErectionsTask").value = data.morningErections;
								document.getElementById("sexualDesireTask").value = data.sexualDesire;
								document.getElementById("otherSymptomsFlagTask").value = data.otherSymptomsFlag;
								document.getElementById("otherSymptomsDescription").value = data.otherSymptomsDescription;
								
								document.getElementById("generalWellBeing").value = data.generalWellBeing;
								document.getElementById("jointMuscularPain").value = data.jointMuscularPain;
								document.getElementById("excessiveSweating").value = data.excessiveSweating;
								document.getElementById("sleepProblems").value = data.sleepProblems;
								document.getElementById("feelingTired").value = data.feelingTired;
								document.getElementById("irritability").value = data.irritability;	
								document.getElementById("nervousness").value = data.nervousness;
								document.getElementById("anxiety").value = data.anxiety;
								document.getElementById("physicalExhaustion").value = data.physicalExhaustion;
								document.getElementById("muscularStrength").value = data.muscularStrength;
								document.getElementById("depressiveMood").value = data.depressiveMood;
								document.getElementById("feelingPeak").value = data.feelingPeak;
								document.getElementById("feelingBurntOut").value = data.feelingBurntOut;
						        document.getElementById("beardGrowth").value = data.beardGrowth;
						        document.getElementById("decreaseInAbility").value = data.decreaseInAbility;
								document.getElementById("morningErections").value = data.morningErections;
								document.getElementById("sexualDesire").value = data.sexualDesire;
								document.getElementById("otherSymptomsFlag").value = data.otherSymptomsFlag;
								document.getElementById("otherSymptomsDescription").value = data.otherSymptomsDescription;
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
								//disableAllFields();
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
				if(document.getElementById("generalWellBeingTask").value!=""){
					s1	=	document.getElementById("generalWellBeingTask").value;
				}
				if(document.getElementById("jointMuscularPainTask").value!=""){
					s2	=	document.getElementById("jointMuscularPainTask").value;
				}
				if(document.getElementById("excessiveSweatingTask").value!=""){
					s3	=	document.getElementById("excessiveSweatingTask").value;
				}
				if(document.getElementById("sleepProblemsTask").value!=""){
					s4	=	document.getElementById("sleepProblemsTask").value;
				}
				if(document.getElementById("feelingTiredTask").value!=""){
					s5	=	document.getElementById("feelingTiredTask").value;
				}
				if(document.getElementById("irritabilityTask").value!=""){
					s6	=	document.getElementById("irritabilityTask").value;
				}
				if(document.getElementById("nervousnessTask").value!=""){
					s7	=	document.getElementById("nervousnessTask").value;
				}
				if(document.getElementById("anxietyTask").value!=""){
					s8	=	document.getElementById("anxietyTask").value;
				}
				if(document.getElementById("physicalExhaustionTask").value!=""){
					s9	=	document.getElementById("physicalExhaustionTask").value;
				}
				if(document.getElementById("muscularStrengthTask").value!=""){
					s10	=	document.getElementById("muscularStrengthTask").value;
				}
				if(document.getElementById("depressiveMoodTask").value!=""){
					s11	=	document.getElementById("depressiveMoodTask").value;
				}
				if(document.getElementById("feelingPeakTask").value!=""){
					s12	=	document.getElementById("feelingPeakTask").value;
				}
				if(document.getElementById("feelingBurntOutTask").value!=""){
					s13	=	document.getElementById("feelingBurntOutTask").value;
				}
				 if(document.getElementById("beardGrowthTask").value!=""){
					s14	=	document.getElementById("beardGrowthTask").value;
				} 
				 if(document.getElementById("decreaseInAbilityTask").value!=""){
						s15	=	document.getElementById("decreaseInAbilityTask").value;
					}
					if(document.getElementById("morningErectionsTask").value!=""){
						s16	=	document.getElementById("morningErectionsTask").value;
					}
					if(document.getElementById("sexualDesireTask").value!=""){
						s17	=	document.getElementById("sexualDesireTask").value;
					}
					if(document.getElementById("otherSymptomsFlagTask").value!=""){
						s18	=	document.getElementById("otherSymptomsFlagTask").value;
					}
				document.getElementById("total").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10)+parseInt(s11)+parseInt(s12)+parseInt(s13)+parseInt(s14)+parseInt(s15)+parseInt(s16)+parseInt(s17)+parseInt(s18);
				
			}
		function disableAllFields(){
			//alert("disable method");
			document.getElementById("generalWellBeingTask").disabled = true;
			document.getElementById("jointMuscularPainTask").disabled = true;
			document.getElementById("excessiveSweatingTask").disabled = true;
			document.getElementById("sleepProblemsTask").disabled = true;
			document.getElementById("feelingTiredTask").disabled = true;
			document.getElementById("irritabilityTask").disabled = true;
			document.getElementById("nervousnessTask").disabled = true;
			document.getElementById("anxietyTask").disabled = true;
			document.getElementById("physicalExhaustionTask").disabled = true;
			document.getElementById("muscularStrengthTask").disabled = true;
			document.getElementById("depressiveMoodTask").disabled = true;
			document.getElementById("feelingPeakTask").disabled = true;
			document.getElementById("feelingBurntOutTask").disabled = true;
			document.getElementById("beardGrowthTask").disabled = true;
			document.getElementById("decreaseInAbilityTask").disabled = true;
			document.getElementById("morningErectionsTask").disabled = true;
			document.getElementById("sexualDesireTask").disabled = true;
			document.getElementById("otherSymptomsFlagTask").disabled = true;
			document.getElementById("otherSymptomsDescription").disabled = true;
			document.getElementById("total").readOnly = true;
			
			document.getElementById("generalWellBeingTask").readOnly = true;
			document.getElementById("jointMuscularPainTask").readOnly = true;
			document.getElementById("excessiveSweatingTask").readOnly = true;
			document.getElementById("sleepProblemsTask").readOnly = true;
			document.getElementById("feelingTiredTask").readOnly = true;
			document.getElementById("irritabilityTask").readOnly = true;	
			document.getElementById("nervousnessTask").readOnly = true;
			document.getElementById("anxietyTask").readOnly = true;
			document.getElementById("physicalExhaustionTask").readOnly = true;
			document.getElementById("muscularStrengthTask").readOnly = true;
			document.getElementById("depressiveMoodTask").readOnly = true;
			document.getElementById("feelingPeakTask").readOnly = true;
			document.getElementById("feelingBurntOutTask").readOnly = true;
	        document.getElementById("beardGrowthTask").readOnly = true;
	        document.getElementById("decreaseInAbilityTask").readOnly = true;
			document.getElementById("morningErectionsTask").readOnly = true;
			document.getElementById("sexualDesireTask").readOnly = true;
			document.getElementById("otherSymptomsFlagTask").readOnly = true;
			document.getElementById("otherSymptomsDescription").readOnly = true;
			$('#preview').show()
		}
		function openPrintPage(){
	
			window.open('ageingMaleSymptomsQuestionnairePrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="ageingMaleSymptomsQuestionnaireForm" name="ageingMaleSymptomsQuestionnaireForm" action="ageingMaleSymptomsQuestionnaireAction.do" method="POST">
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
									<tr align="center"><b><h2><u>Ageing Male's Symptoms (AMS) Questionnaire</u><br></b></h2>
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
				<div style="text-align: left;"><h3>Which of The following symptoms apply to you at this time?Please mark the appropriate box for each symptom <br>For symptoms that do not apply, please mark "none"<h3></div>
				<div style="text-align: left;"><h3>0= None,1=Mild,2=Moderate,3=Severe,4=Extremely severe </h3><div>
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
						<tr bgcolor="orange"><td>Symptoms</td><td><td></td></td></tr>
							<td><b>1.Decline in your feeling of general well being</b>(general state of health,subjective feeling) </td>
							<td>
								<select name="generalWellBeingTask" id="generalWellBeingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'generalWellBeing','generalWellBeing1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
																
						</select>
							</td>
							<td>
								<input type="text" id="generalWellBeing" name="generalWellBeing" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>2.Joint pain and muscular ache</b>(lower back pain,joint pain,pain in a limb,general backache)</td>
							<td>
								<select name="jointMuscularPainTask" id="jointMuscularPainTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'jointMuscularPain','jointMuscularPain1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="jointMuscularPain" name="jointMuscularPain" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>3.Excessive sweating</b> (unexpected/sudden episodes of sweating,hot flushes independent of strain</td>
							<td>
								<select name="excessiveSweatingTask" id="excessiveSweatingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'excessiveSweating','excessiveSweating1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="excessiveSweating" name="excessiveSweating" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>4.Sleep problems</b>(difficulty in falling asleeep,difficulty in sleeping through,waking up early and feeling tired,poor sleep,sleeplessness)</td>
							<td>
								<select name="sleepProblemsTask" id="sleepProblemsTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'sleepProblems','sleepProblems1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="sleepProblems" name="sleepProblems" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>5.Increased need for sleep,often feeling tired</b></td>
							<td>
								<select name="feelingTiredTask" id="feelingTiredTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'feelingTired','feelingTired1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="feelingTired" name="feelingTired" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>6.Irritability </b>(feeling aggressive,easily upset about little things,moody)</td>
							<td>
								<select name="irritabilityTask" id="irritabilityTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'irritability','irritability1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="irritability" name="irritability" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
						<td><b>7.Nervousness</b> (inner tension,restlessness,feeling fidgety)</td>
							<td>
								<select name="nervousnessTask" id="nervousnessTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'nervousness','nervousness1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="nervousness" name="nervousness" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>8.Anxiety </b>(feeling panicky)</td>
							<td>
								<select name="anxietyTask" id="anxietyTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'anxiety','anxiety1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="anxiety" name="anxiety" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>9.Physical exhaustion/lacking vitality</b>(general decrease in performance,reduced activity,lacking interest in leisure activities,feeling of getting less done, of achieving less of having to force oneself to undertake activities)</td>
							<td>
								<select name="physicalExhaustionTask" id="physicalExhaustionTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'physicalExhaustion','physicalExhaustion1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="physicalExhaustion" name="physicalExhaustion" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>10.Decrease in Muscular strength</b>(feeling of weakness) </td>
							<td>
								<select name="muscularStrengthTask" id="muscularStrengthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'muscularStrength','muscularStrength1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="muscularStrength" name="muscularStrength" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>11.Depressive mood</b> (feeling down,sad,on the verge of tears,lack of drive,mood swings,feeling nothing is of any use) </td>
							<td>
								<select name="depressiveMoodTask" id="depressiveMoodTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'depressiveMood','depressiveMood1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="depressiveMood" name="depressiveMood" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>12.Feeling that you have passed your peak</b></td>
							<td>
								<select name="feelingPeakTask" id="feelingPeakTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'feelingPeak','feelingPeak1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="feelingPeak" name="feelingPeak" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>13.Feeling burnt out,having hit rock-bottom</b></td>
							<td>
								<select name="feelingBurntOutTask" id="feelingBurntOutTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'feelingBurntOut','feelingBurntOut1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="feelingBurntOut" name="feelingBurntOut" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>14.Decrease in beard growth</b></td>
							<td>
								<select name="beardGrowthTask" id="beardGrowthTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'beardGrowth','beardGrowth1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="beardGrowth" name="beardGrowth" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>15.Decrease in ability/frequency to perform sexually</b></td>
							<td>
								<select name="decreaseInAbilityTask" id="decreaseInAbilityTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'decreaseInAbility','decreaseInAbility1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="decreaseInAbility" name="decreaseInAbility" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>16.Decrease in the number of morning erections</b></td>
							<td>
								<select name="morningErectionsTask" id="morningErectionsTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'morningErections','morningErections1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="morningErections" name="morningErections" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>17.Decrease in sexual desire/libido</b>(lacking pleasure in sex,lacking desire for sexual intercourse)</td>
							<td>
								<select name="sexualDesireTask" id="sexualDesireTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'sexualDesire','sexualDesire1')">	
									<option  value="">Select</option>
									<option  value="0">None</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate</option>
									<option  value="3">Severe</option>
									<option  value="4">Extremely severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="sexualDesire" name="sexualDesire" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Have you got any other symptoms?</td>
							<td>
								<select name="otherSymptomsFlagTask" id="otherSymptomsFlagTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'otherSymptomsFlag','otherSymptomsFlag1')">	
									<option  value="">Select</option>
									<option  value="1">Yes</option>
									<option  value="0">No</option>
									
								</select>
							</td>
							<td>
								<input type="text" id="otherSymptomsFlag" name="otherSymptomsFlag" class="input_field_medium" readOnly />
							</td>
						</tr>							
					
						<!--<tr>
							<td>
							
							<colspan="3"><textarea  class="input_field_default"  name="eighteenTaskScore" id="eighteenTaskScore" rows="3" cols="50"></textarea>
							
							</td>
						</tr>	-->	
							<tr>
							
							<td >
								If yes, Please describe</td>
												
						
							<td>
								<textarea placeholder="Please Enter your description" type="textarea" id="otherSymptomsDescription" name="otherSymptomsDescription" class="input_field_large"> </textarea>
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
								<input type="hidden" name="ageingSymptomsId" id="ageingSymptomsId"/> 
								<input type="hidden" name="generalWellBeing1" id="generalWellBeing1"/>
								<input type="hidden" name="jointMuscularPain1" id="jointMuscularPain1"/>
								<input type="hidden" name="excessiveSweating1" id="excessiveSweating1"/>
								<input type="hidden" name="sleepProblems1" id="sleepProblems1"/>
								<input type="hidden" name="feelingTired1" id="feelingTired1"/>
								<input type="hidden" name="genBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
								<input type="hidden" name="irritability1" id="irritability1"/>
								<input type="hidden" name="nervousness1" id="nervousness1"/>
								<input type="hidden" name="anxiety1" id="anxiety1"/>
								<input type="hidden" name="physicalExhaustion1" id="physicalExhaustion1"/>
								<input type="hidden" name="muscularStrength1" id="muscularStrength1"/>
								<input type="hidden" name="depressiveMood1" id="depressiveMood1"/>
								<input type="hidden" name="feelingPeak1" id="feelingPeak1"/>
								<input type="hidden" name="feelingBurntOut" id="feelingBurntOut"/>
								<input type="hidden" name="beardGrowth1" id="beardGrowth1"/>
								<input type="hidden" name="decreaseInAbility1" id="decreaseInAbility1"/>
								<input type="hidden" name="morningErections1" id="morningErections1"/>
								<input type="hidden" name="sexualDesire1" id="sexualDesire1"/>
								<input type="hidden" name="otherSymptomsFlag1" id="otherSymptomsFlag1"/>
								<input type="hidden" name="ageingSymptomsId" id="ageingSymptomsId"/>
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
</html>.
