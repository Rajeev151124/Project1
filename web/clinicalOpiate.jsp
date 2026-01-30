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
<jsp:useBean id="clinicalOpiateTblBean" class="com.cgsl.neura.bean.ClinicalOpiateTbl" scope="page" />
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
						getClinicalOpiate();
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
			 var jqxhr = $.post("clinicalOpiateAction.do?dispatch=saveClinicalOpiate&patientId="+patId+"&episodeId="+epdId, $( "#clinicalOpiateForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'The Alcohol Use Disorders Identification Test: Self-Report Version', 
						message:  responseText, 
						timeout:   3000 
					});
					
					getClinicalOpiate();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		} 
	 	
		
		function signOffPage(){
			//var flag = $("#clinicalOpiateForm").validationEngine('validate');
		//	if(flag){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			//alert("signoff"+document.getElementById('patientID').value);
			var epdId=document.getElementById('episodeID').value;
			//alert("episodeId"+ document.getElementById('patientID').value);
			var clinicalOpiateId=document.getElementById('clinicalOpiateId').value;
			var jqxhr = $.post("clinicalOpiateAction.do?dispatch=saveClinicalOpiate&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&clinicalOpiateId="+clinicalOpiateId, $( "#clinicalOpiateForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#clinicalOpiateForm')[0].reset();
					getClinicalOpiate();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		};
		function getClinicalOpiate(){
			//alert("aa"+document.getElementById('patientID').value);

			var patId=document.getElementById('patientID').value;
		//alert("patId    asdsad"+patId);
			var epdId=document.getElementById('episodeID').value;
			//alert("epdId    asdsad"+epdId);
			$.ajax({
				type: "GET",
				url: "clinicalOpiateAction.do?dispatch=getClinicalOpiate&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){


					if(data.ClinicalOpiate.length){
                      //alert(data.AlcoholTestSelfReport.length);
						$.each(data.ClinicalOpiate, function(i,data){

							//if(data.signOff=="" || data.signOff=="0"){
								//alert("signoff"+data.signOff);
								document.getElementById("clinicalOpiateId").value = data.clinicalOpiateId;
								
								document.getElementById("restingPulseTask").value = data.restingPulse;
								document.getElementById("sweatingTask").value = data.sweating;
								document.getElementById("restlessnessTask").value = data.restlessness;
								document.getElementById("pupilSizeTask").value = data.pupilSize;
								document.getElementById("boneAchesTask").value = data.boneAches;
								document.getElementById("runnyNoseTask").value = data.runnyNose;
								document.getElementById("giUpsetTask").value = data.giUpset;
								document.getElementById("tremorTask").value = data.tremor;
								document.getElementById("yawningTask").value = data.yawning;
								document.getElementById("anxietyTask").value = data.anxiety;
								document.getElementById("gooseFleshSkinTask").value = data.gooseFleshSkin;
								
								
								document.getElementById("restingPulse").value = data.restingPulse;
								document.getElementById("sweating").value = data.sweating;
								document.getElementById("restlessness").value = data.restlessness;
								document.getElementById("pupilSize").value = data.pupilSize;
								document.getElementById("boneAches").value = data.boneAches;
								document.getElementById("runnyNose").value = data.runnyNose;	
								document.getElementById("giUpset").value = data.giUpset;
								document.getElementById("tremor").value = data.tremor;
								document.getElementById("yawning").value = data.yawning;
								document.getElementById("anxiety").value = data.anxiety;
								document.getElementById("gooseFleshSkin").value = data.gooseFleshSkin;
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
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;s7=0,s8=0,s9=0,s10=0,s11=0;
				if(document.getElementById("restingPulseTask").value!=""){
					s1	=	document.getElementById("restingPulseTask").value;
				}
				if(document.getElementById("sweatingTask").value!=""){
					s2	=	document.getElementById("sweatingTask").value;
				}
				if(document.getElementById("restlessnessTask").value!=""){
					s3	=	document.getElementById("restlessnessTask").value;
				}
				if(document.getElementById("pupilSizeTask").value!=""){
					s4	=	document.getElementById("pupilSizeTask").value;
				}
				if(document.getElementById("boneAchesTask").value!=""){
					s5	=	document.getElementById("boneAchesTask").value;
				}
				if(document.getElementById("runnyNoseTask").value!=""){
					s6	=	document.getElementById("runnyNoseTask").value;
				}
				if(document.getElementById("giUpsetTask").value!=""){
					s7	=	document.getElementById("giUpsetTask").value;
				}
				if(document.getElementById("tremorTask").value!=""){
					s8	=	document.getElementById("tremorTask").value;
				}
				if(document.getElementById("yawningTask").value!=""){
					s9	=	document.getElementById("yawningTask").value;
				}
				if(document.getElementById("anxietyTask").value!=""){
					s10	=	document.getElementById("anxietyTask").value;
				}
				if(document.getElementById("gooseFleshSkinTask").value!=""){
					s11	=	document.getElementById("gooseFleshSkinTask").value;
				}
				document.getElementById("total").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10)+parseInt(s11);
				
			}
		function disableAllFields(){
			//alert("disable method");
			document.getElementById("restingPulseTask").disabled = true;
			document.getElementById("sweatingTask").disabled = true;
			document.getElementById("restlessnessTask").disabled = true;
			document.getElementById("pupilSizeTask").disabled = true;
			document.getElementById("boneAchesTask").disabled = true;
			document.getElementById("runnyNoseTask").disabled = true;
			document.getElementById("giUpsetTask").disabled = true;
			document.getElementById("tremorTask").disabled = true;
			document.getElementById("yawningTask").disabled = true;
			document.getElementById("anxietyTask").disabled = true;
			document.getElementById("gooseFleshSkinTask").disabled = true;
			document.getElementById("total").readOnly = true;
			
			document.getElementById("restingPulseTask").readOnly = true;
			document.getElementById("sweatingTask").readOnly = true;
			document.getElementById("restlessnessTask").readOnly = true;
			document.getElementById("pupilSizeTask").readOnly = true;
			document.getElementById("boneAchesTask").readOnly = true;
			document.getElementById("runnyNoseTask").readOnly = true;	
			document.getElementById("giUpsetTask").readOnly = true;
			document.getElementById("tremorTask").readOnly = true;
			document.getElementById("yawningTask").readOnly = true;
			document.getElementById("anxietyTask").readOnly = true;
			document.getElementById("gooseFleshSkinTask").readOnly = true;
			$('#preview').show()
		}
		function openPrintPage(){
	
			window.open('clinicalOpiatePrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="clinicalOpiateForm" name="clinicalOpiateForm" action="clinicalOpiateAction.do" method="POST">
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
									<tr align="center"><b><h2><u>Clinical Opiate Withdrawal Scale </u><br></b></h2>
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
				<div style="text-align: left;"><h3>For each item, circle the number that best describes the patient's signs or symptom. Rate on just the apparent relationship to opiate withdrawal. For example, if heart rate is increased because the patient was jogging just prior to assessment, the increase pulse rate would not add to the score.<h3></div>
				<!--<div style="text-align: left;"><h3>0= None,1=Mild,2=Moderate,3=Severe,4=Extremely severe </h3><div>-->
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
						<!--<tr bgcolor="orange"><td>Symptoms</td><td><td></td></td></tr>-->
							<td>Resting Pulse Rate:</td>
							<td>
								<select name="restingPulseTask" id="restingPulseTask" class="input_field_mdropdown validate[onlyNumbers]" onchange="getScore(this.id,'restingPulse','restingPulse1')">	
									<option  value="">Select</option>
									<option  value="0">pulse rate 80 or below beats/minute</option>
									<option  value="1">pulse rate 81- 100 beats/minute</option>
									<option  value="2">pulse rate 101-120 beats/minute</option>
									<option  value="4">pulse rate greater than 120 beats/minute</option>
								</select>
							</td>
							<td>
								<input type="text" id="restingPulse" name="restingPulse" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>Sweating:</b><br>over past 1/2 hour not accounted for by room temperature or patient activity.</td>
							<td>
								<select name="sweatingTask" id="sweatingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'sweating','sweating1')">	
									<option  value="">Select</option>
									<option  value="0">no report of chills or flushing</option>
									<option  value="1">subjective report of chills or flushing</option>
									<option  value="2">flushed or observable moistness on face</option>
									<option  value="3">3 beads of sweat on brow or face</option>
									<option  value="4">sweat streaming off face</option>
								</select>
							</td>
							<td>
								<input type="text" id="sweating" name="sweating" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Restlessness Observation during assessment</td>
							<td>
								<select name="restlessnessTask" id="restlessnessTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'restlessness','restlessness1')">	
									<option  value="">Select</option>
									<option  value="0">able to sit still</option>
									<option  value="1">reports difficulty sitting still, but is able to do so</option>
									<option  value="3">frequent shifting or extraneous movements of legs/arms </option>
									<option  value="5">unable to sit still for more than a few seconds</option>
								</select>
							</td>
							<td>
								<input type="text" id="restlessness" name="restlessness" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Pupil size</td>
							<td>
								<select name="pupilSizeTask" id="pupilSizeTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'pupilSize','pupilSize1')">	
									<option  value="">Select</option>
									<option  value="0">pupils pinned or normal size for room light</option>
									<option  value="1">pupils possibly larger than normal for room light</option>
									<option  value="2">pupils moderately dilated</option>
									<option  value="5">pupils so dilated that only the rim of the iris is visible</option>
								</select>
							</td>
							<td>
								<input type="text" id="pupilSize" name="pupilSize" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Bone or Joint aches if patient was having pain previously, only the additional component attributed to opiates withdrawal is scored</td>
							<td>
								<select name="boneAchesTask" id="boneAchesTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'boneAches','boneAches1')">	
									<option  value="">Select</option>
									<option  value="0">not present</option>
									<option  value="1">mild diffuse discomfort</option>
									<option  value="2">patient reports severe diffuse aching of joints/muscles</option>
									<option  value="4">patient is rubbing joints or muscles and is unable to sit still because of discomfort</option>
								</select>
							</td>
							<td>
								<input type="text" id="boneAches" name="boneAches" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Runny nose or tearing Not accounted for by cold symptoms or allergies</td>
							<td>
								<select name="runnyNoseTask" id="runnyNoseTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'runnyNose','runnyNose1')">	
									<option  value="">Select</option>
									<option  value="0">not present</option>
									<option  value="1">nasal stuffiness or unusually moist eyes</option>
									<option  value="2">nose running or tearing</option>
									<option  value="4">nose constantly running or tears streaming down cheeks</option>
								</select>
							</td>
							<td>
								<input type="text" id="runnyNose" name="runnyNose" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
						<td><b>GI Upset:</b> over last 1/2 hour </td>
							<td>
								<select name="giUpsetTask" id="giUpsetTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'giUpset','giUpset1')">	
									<option  value="">Select</option>
									<option  value="0">no GI symptoms</option>
									<option  value="1">stomach cramps</option>
									<option  value="2">nausea or loose stool</option>
									<option  value="3">vomiting or diarrhea</option>
									<option  value="4">multiple episodes of diarrhea or vomiting</option>
								</select>
							</td>
							<td>
								<input type="text" id="giUpset" name="giUpset" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Tremor observation ofoutstretched hands</td>
							<td>
								<select name="tremorTask" id="tremorTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'tremor','tremor1')">	
									<option  value="">Select</option>
									<option  value="0">no tremor</option>
									<option  value="1">tremor can be felt, but not observed</option>
									<option  value="2">slight tremor observable</option>
									<option  value="4">gross tremor or muscle twitching</option>
								</select>
							</td>
							<td>
								<input type="text" id="tremor" name="tremor" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Yawning Observation during assessment</td>
							<td>
								<select name="yawningTask" id="yawningTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'yawning','yawning1')">	
									<option  value="">Select</option>
									<option  value="0">no yawning</option>
									<option  value="1">yawning once or twice during assessment</option>
									<option  value="2">yawning three or more times during assessment</option>

									<option  value="4">yawning several times/minute</option>
								</select>
							</td>
							<td>
								<input type="text" id="yawning" name="yawning" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Anxiety or Irritability</td>
							<td>
								<select name="anxietyTask" id="anxietyTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'anxiety','anxiety1')">	
									<option  value="">Select</option>
									<option  value="0">none</option>
									<option  value="1">patient reports increasing irritability or anxiousness</option>
									<option  value="2">patient obviously irritable or anxious</option>
									<option  value="4">patient so irritable or anxious that participation in the assessment is difficult </option>
								</select>
							</td>
							<td>
								<input type="text" id="anxiety" name="anxiety" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Gooseflesh skin</td>
							<td>
								<select name="gooseFleshSkinTask" id="gooseFleshSkinTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'gooseFleshSkin','gooseFleshSkin1')">	
									<option  value="">Select</option>
									<option  value="0">skin is smooth</option>
									<option  value="3">piloerrection of skin can be felt or hairs standing up on arms</option>
									<option  value="5">prominent piloerrection</option>
								</select>
							</td>
							<td>
								<input type="text" id="gooseFleshSkin" name="gooseFleshSkin" class="input_field_medium" readOnly />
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
								<input type="hidden" name="clinicalOpiateId" id="clinicalOpiateId"/> 
								<input type="hidden" name="restingPulse1" id="restingPulse1"/>
								<input type="hidden" name="sweating1" id="sweating1"/>
								<input type="hidden" name="restlessness1" id="restlessness1"/>
								<input type="hidden" name="pupilSize1" id="pupilSize1"/>
								<input type="hidden" name="boneAches1" id="boneAches1"/>
								<input type="hidden" name="genBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
								<input type="hidden" name="runnyNose1" id="runnyNose1"/>
								<input type="hidden" name="giUpset1" id="giUpset1"/>
								<input type="hidden" name="tremor1" id="tremor1"/>
								<input type="hidden" name="yawning1" id="yawning1"/>
								<input type="hidden" name="anxiety1" id="anxiety1"/>
								<input type="hidden" name="gooseFleshSkin1" id="gooseFleshSkin1"/>
								<input type="hidden" name="signOff" id="signOff" />
								<input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
								<input type="hidden" name="episodeID" id="episodeID" value="<%=epdId%>" />
								<!--<input type="hidden" name="genBy" id="generatedBy" />-->
								<input type="hidden" name="generatedDateTime1" id="generatedDateTime1" />
								<input type="hidden" name="empIDD" id="empIDD" />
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
