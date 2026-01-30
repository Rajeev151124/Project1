<%@page import="java.util.Date"%>
<%@page import="com.cgsl.neura.administration.PatientRegistrationDAO"%>
<%@page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="com.cgsl.neura.bean.MealPlanTbl"%>
<%@ page import="com.cgsl.neura.clinical.EpisodeDAO" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance();%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<jsp:useBean id="hamiltonAnxietyTblBean" class="com.cgsl.neura.bean.HamiltonAnxietyTbl" scope="page" />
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
			String genDate="";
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
				getHamiltonAnxietyNoteWhileLoad();
				var emrIDD = '<%=request.getParameter("emrID")%>';
				if(emrIDD=='one' ){
					document.getElementById('record').disabled=true;
					document.getElementById('signOffBtn').disabled=true;
					$('#record').hide();
					$('#signOffBtn').hide();
					disableAllFields();

					$('#preview').show();
				getHamiltonAnxietyNoteWhileLoad();
			}
			});
		function savePage(){
			document.getElementById('record').disabled=true;
			document.getElementById('signOffBtn').disabled=true;
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			//alert("Aravind before save page()");
			 var jqxhr = $.post("clinicalHamiltonAnxietyAction.do?dispatch=saveHamiltonAnxiety&patientId="+patId+"&episodeId="+epdId, $( "#clinicalHamiltonlForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Hamilton Anxiety Note', 
						message:  responseText, 
						timeout:   3000 
					});
					//alert("Aravind");
					getHamiltonAnxietyNoteWhileLoad();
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
			var disId=document.getElementById('hamiltonAnxietyId').value;
			var jqxhr = $.post("clinicalHamiltonAnxietyAction.do?dispatch=saveHamiltonAnxiety&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&hamiltonAnxietyId="+disId, $( "#clinicalHamiltonlForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#clinicalHamiltonlForm')[0].reset();
					getHamiltonAnxietyNoteWhileLoad();
					//alert("Aravind signOffPage()");
					disableAllFields();
					//alert("Aravind signOffPage() before print button");
					$('#preview').show();
				}) 
			//}
		}
		function getHamiltonAnxietyNoteWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "clinicalHamiltonAnxietyAction.do?dispatch=getHamiltonAnxietyNote&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.hamiltonAnxietyNote.length){
						$.each(data.hamiltonAnxietyNote, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("hamiltonAnxietyId").value = data.hamiltonId;
								document.getElementById("activityTask").value = data.anxiousScore;
								document.getElementById("respirationTask").value = data.tensionScore;
								document.getElementById("circulationTask").value = data.fearScore;
								document.getElementById("consciousnessTask").value = data.insomniaScore;
								document.getElementById("o2SatTask").value = data.intellectualScore;
								document.getElementById("depressed").value = data.depressedScore;
								document.getElementById("somatic").value = data.somaticMuscularScore;
								document.getElementById("sensory").value = data.somaticSensoryScore;
								document.getElementById("cardiovascular").value = data.cardiovascularScore;
								document.getElementById("respiratory").value = data.respiratoryScore;
								document.getElementById("gastointestinal").value = data.gastointestinalScore;
								document.getElementById("gentiourinary").value = data.genitourinary;
								document.getElementById("automatic").value = data.automaticSymptomScore;
								document.getElementById("behavior").value = data.behaviorScore;
								
								document.getElementById("activityScore").value = data.anxiousScore;
								document.getElementById("respirationScore").value = data.tensionScore;
								document.getElementById("circulationScore").value = data.fearScore;
								document.getElementById("consciousnessScore").value = data.insomniaScore;
								document.getElementById("o2SatScore").value = data.intellectualScore;
								document.getElementById("depressedScore").value = data.depressedScore;
								document.getElementById("somaticScore").value = data.somaticMuscularScore;
								document.getElementById("sensoryScore").value = data.somaticSensoryScore;
								document.getElementById("cardiovascularScore").value = data.cardiovascularScore;
								document.getElementById("respiratoryScore").value = data.respiratoryScore;
								document.getElementById("gastointestinalScore").value = data.gastointestinalScore;
								document.getElementById("gentiourinaryScore").value = data.genitourinary;
								document.getElementById("automaticScore").value = data.automaticSymptomScore;
								document.getElementById("behaviorScore").value = data.behaviorScore;
								document.getElementById("totalScore").value = data.totalScore;
								document.getElementById("generatedBy").value = data.genetaredBy;
								//alert("date "+document.getElementById("generatedBy").value );
								genBy1 = document.getElementById("generatedBy").value;
									document.getElementById("geneBy").innerHTML = genBy1;
								document.getElementById("generatedDate1").value = data.genetaredDateTime;
								genDate=document.getElementById("generatedDate1").value
								document.getElementById("generatedDate").innerHTML = genDate;
								document.getElementById("generatedDate").value = genDate;
								//Aravind
								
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
				if(document.getElementById("activityTask").value!=""){
					s1	=	document.getElementById("activityTask").value;
				}
				if(document.getElementById("respirationTask").value!=""){
					s2	=	document.getElementById("respirationTask").value;
				}
				if(document.getElementById("circulationTask").value!=""){
					s3	=	document.getElementById("circulationTask").value;
				}
				if(document.getElementById("consciousnessTask").value!=""){
					s4	=	document.getElementById("consciousnessTask").value;
				}
				if(document.getElementById("o2SatTask").value!=""){
					s5	=	document.getElementById("o2SatTask").value;
				}
				if(document.getElementById("depressed").value!=""){
					s6	=	document.getElementById("depressed").value;
				}
				if(document.getElementById("somatic").value!=""){
					s7	=	document.getElementById("somatic").value;
				}
				if(document.getElementById("sensory").value!=""){
					s8	=	document.getElementById("sensory").value;
				}
				if(document.getElementById("cardiovascular").value!=""){
					s9	=	document.getElementById("cardiovascular").value;
				}
				if(document.getElementById("respiratory").value!=""){
					s10	=	document.getElementById("respiratory").value;
				}
				if(document.getElementById("gastointestinal").value!=""){
					s11	=	document.getElementById("gastointestinal").value;
				}
				if(document.getElementById("gentiourinary").value!=""){
					s12	=	document.getElementById("gentiourinary").value;
				}
				if(document.getElementById("automatic").value!=""){
					s13	=	document.getElementById("automatic").value;
				}
				 if(document.getElementById("behavior").value!=""){
					s14	=	document.getElementById("behavior").value;
				} 
				document.getElementById("totalScore").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10)+parseInt(s11)+parseInt(s12)+parseInt(s13)+parseInt(s14);
				
			}
		function disableAllFields(){
			document.getElementById("activityTask").disabled = true;
			document.getElementById("respirationTask").disabled = true;
			document.getElementById("circulationTask").disabled = true;
			document.getElementById("consciousnessTask").disabled = true;
			document.getElementById("o2SatTask").disabled = true;
			document.getElementById("depressed").disabled = true;
			document.getElementById("somatic").disabled = true;
			document.getElementById("sensory").disabled = true;
			document.getElementById("cardiovascular").disabled = true;
			document.getElementById("respiratory").disabled = true;
			document.getElementById("gastointestinal").disabled = true;
			document.getElementById("gentiourinary").disabled = true;
			document.getElementById("automatic").disabled = true;
			document.getElementById("behavior").disabled = true;
			document.getElementById("totalScore").readOnly = true;
			document.getElementById("activityScore").readOnly = true;
			document.getElementById("respirationScore").readOnly = true;
			document.getElementById("circulationScore").readOnly = true;
			document.getElementById("consciousnessScore").readOnly = true;
			document.getElementById("o2SatScore").readOnly = true;
			document.getElementById("depressedScore").readOnly = true;	
			document.getElementById("somaticScore").readOnly = true;
			document.getElementById("sensoryScore").readOnly = true;
			document.getElementById("cardiovascularScore").readOnly = true;
			document.getElementById("respiratoryScore").readOnly = true;
			document.getElementById("gastointestinalScore").readOnly = true;
			document.getElementById("gentiourinaryScore").readOnly = true;
			document.getElementById("automaticScore").readOnly = true;
	        document.getElementById("behaviorScore").readOnly = true;
			$('#preview').show()
		}
		function openPrintPage(){
			window.open('hamiltonRatingScalePrint.jsp','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');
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
			 <form id="clinicalHamiltonlForm" name="clinicalHamiltonlForm" method="POST">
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
									<tr align="center"><b><h2><u>Hamilton Anxiety Rating Scale(HAM-A)</u><br></b></h2>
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
				<div style="text-align: left;"><h3>0=Not Present,1=Mild,2=Moderate,3=Severe,4=Very Severe</h3><div>
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
							<td>1.Anxious Mood-Worries,anticipation of the worst ,fearful,anticipation,irritability</td>
							<td>
								<select name="activityTask" id="activityTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'activityScore','activity')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="activityScore" name="activityScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>2.Tension feelings of tension,fatigability,startle response,moved to teard easily,trembling,feeling of resetlessness,inablility to relax</td>
							<td>
								<select name="respirationTask" id="respirationTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'respirationScore','respiration')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="respirationScore" name="respirationScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>3.Fear-Of dark,of strangers,of being left alone,of animals,of traffic,of Crowds</td>
							<td>
								<select name="circulationTask" id="circulationTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'circulationScore','circulation')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="circulationScore" name="circulationScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>4.Insomia-Difficulty in falling asleep,broken sleep,unsatisfying sleep and fatigue on walking,dreams,nightmares,night terrors</td>
							<td>
								<select name="consciousnessTask" id="consciousnessTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'consciousnessScore','consciousness')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="consciousnessScore" name="consciousnessScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>5.Intellectual-Difficulty in Concentration,poor memory</td>
							<td>
								<select name="o2SatTask" id="o2SatTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'o2SatScore','o2Sat')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="o2SatScore" name="o2SatScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>6.Depressed Mood-Loss of interest,lack of pleasure in hobbies,depression,early waking,diurnal swing</td>
							<td>
								<select name="depressed" id="depressed" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'depressedScore','sixth')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="depressedScore" name="depressedScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>7.Somatic(muscular)-Pains and aches,twitching,stiffness,myoclonic jerks,grinding of teeth,unsteady voice,increased muscular tone</td>
							<td>
								<select name="somatic" id="somatic" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'somaticScore','seventh')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="somaticScore" name="somaticScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>8.Somatic(sensory)-Tinnitus,blurring of vision,hot and cold flushes,feeling of weakness pricking sensation</td>
							<td>
								<select name="sensory" id="sensory" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'sensoryScore','eigth')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="sensoryScore" name="sensoryScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>9.Cardiovascular symptoms-Tachycardia,palpatations,pain in chest,throbbing of vessels,fainting</td>
							<td>
								<select name="cardiovascular" id="cardiovascular" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'cardiovascularScore','ninth')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="cardiovascularScore" name="cardiovascularScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>10.Respiratory symptoms-Pressure or construction in chest,chocking feelings,sighing,dyspnea </td>
							<td>
								<select name="respiratory" id="respiratory" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'respiratoryScore','tenth')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="respiratoryScore" name="respiratoryScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>11.Gastointestinal symptoms-Difficulty in swallowing,wind abdominal pain,burning sensation,abdominal fullness,nausea,vomiting,borborygmi,looseness of bowls,loss of weight,constipation </td>
							<td>
								<select name="gastointestinal" id="gastointestinal" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'gastointestinalScore','eleven')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="gastointestinalScore" name="gastointestinalScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>12.Gentiourinary symptoms-Frequency of mlcturition,urgency of micturition, amenorrhea,menorrhagia,development of frigidity.pressure ejaculation,loss of libido,impotence</td>
							<td>
								<select name="gentiourinary" id="gentiourinary" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'gentiourinaryScore','twele')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="gentiourinaryScore" name="gentiourinaryScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>13.Automatic symptoms-Dry mouth,flushing,pallor,tendency to sweat,giddiness,tension headache,raising of hair </td>
							<td>
								<select name="automatic" id="automatic" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'automaticScore','thirteen')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="automaticScore" name="automaticScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>14.Behavior at interview-Fidgeting,restlessness or pacing,tremor of hands,furrowed brow,strained face,sighing or rapid respiration,facial pallor,swallowing,etc </td>
							<td>
								<select name="behavior" id="behavior" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'behaviorScore','fourteen')">	
									<option  value="">Select</option>
									<option  value="4">Very Severe</option>
									<option  value="3">Severe</option>
									<option  value="2">Moderate</option>
									<option  value="1">Mild</option>
									<option  value="0">Not Present</option>
								</select>
							</td>
							<td>
								<input type="text" id="behaviorScore" name="behaviorScore" class="input_field_medium" readOnly />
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
						
					<!--	<tr>
							<th class="tblFooters" align="right" colSpan="5">-->
							</table>
							<br><br>
							<table width="100%" border="0" cellspacing="0" cellpadding="0" style="font-size: 15px;">
							<tr> <td align="right" colSpan="2"><label id="geneBy" name="geneBy" /></td></tr>
							<tr><td align="right" colSpan="2"><label id="generatedDate" name="generatedDate" /></td></tr>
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
								<input type="hidden" name="activity" id="activity"/>
								<input type="hidden" name="respiration" id="respiration"/>
								<input type="hidden" name="circulation" id="circulation"/>
								<input type="hidden" name="consciousness" id="consciousness"/>
								<input type="hidden" name="o2Sat" id="o2Sat"/>
								<input type="hidden" name="generatedBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
								<input type="hidden" name="sixth" id="sixth"/>
								<input type="hidden" name="seventh" id="seventh"/>
								<input type="hidden" name="eigth" id="eigth"/>
								<input type="hidden" name="ninth" id="ninth"/>
								<input type="hidden" name="tenth" id="tenth"/>
								<input type="hidden" name="eleven" id="eleven"/>
								<input type="hidden" name="twele" id="twele"/>
								<input type="hidden" name="thirteen" id="thirteen"/>
								<input type="hidden" name="fourteen" id="fourteen"/>
								<input type="hidden" name="hamiltonAnxietyId" id="hamiltonAnxietyId"/>
							   <input type="hidden" name="signOff" id="signOff" />
							   <input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
							   <input type="hidden" maxlength="10" name="episodeID" id="episodeID" value="<%=epdId%>" />
							   <input type="hidden" name="generatedBy" id="generatedBy" />
								 <input type="hidden" name="empIDD" id="empIDD" />
							   <input type="hidden" name="generatedDate1" id="generatedDate1" />
						<!--	</th>
						</tr>-->
					</table>
				<br>
				
			</form>
					
			</div>
		</div>
	</body>
</html>