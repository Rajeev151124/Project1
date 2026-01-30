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
<jsp:useBean id="yaleBrownBean" class="com.cgsl.neura.bean.YaleBrownObsessionCompulsiveTbl" scope="page" />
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
				getYaleBrownNoteWhileLoad();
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
			 var jqxhr = $.post("yaleBrownObsCompAction.do?dispatch=saveYaleBrown&patientId="+patId+"&episodeId="+epdId, $( "#yaleBrownForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Yale brown', 
						message:  responseText, 
						timeout:   3000 
					});
					getYaleBrownNoteWhileLoad();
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
			var yaleBrownId=document.getElementById('yaleBrownId').value;
			var jqxhr = $.post("yaleBrownObsCompAction.do?dispatch=saveYaleBrown&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&yaleBrownId="+yaleBrownId, $( "#yaleBrownForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#yaleBrownForm')[0].reset();
					getYaleBrownNoteWhileLoad();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		 }
  function getYaleBrownNoteWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "yaleBrownObsCompAction.do?dispatch=getYaleBrown&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					if(data.yaleBrownScale.length){
						$.each(data.yaleBrownScale, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("yaleBrownId").value = data.yaleBrownId;
								document.getElementById("timeOccupiedTask").value = data.timeOccupiedTask;
								document.getElementById("interferenceTask").value = data.interferenceTask;
								document.getElementById("distressObsessiveTask").value = data.distressObsessiveTask;
								document.getElementById("resistanceTask").value = data.resistanceTask;
								document.getElementById("degreeObsTask").value = data.degreeObsTask;
								document.getElementById("timeSpentTask").value = data.timeSpentTask;
								document.getElementById("compulsiveTask").value = data.compulsiveTask;
								document.getElementById("distressCompulsiveTask").value = data.distressCompulsiveTask;
								document.getElementById("resistanceCompulsionsTask").value = data.resistanceCompulsionsTask;
								document.getElementById("degreeControlTask").value = data.degreeControlTask;
								
								
								//
					          	document.getElementById("yaleBrownId").value = data.yaleBrownId;
								document.getElementById("timeOccupied").value = data.timeOccupiedTask;
								document.getElementById("interferenceObsessive").value = data.interferenceTask;
								document.getElementById("distressObsessive").value = data.distressObsessiveTask;
								document.getElementById("resistanceObsessions").value = data.resistanceTask;
								document.getElementById("degreeControlObsessive").value = data.degreeObsTask;
								document.getElementById("timeSpentPerforming").value = data.timeSpentTask;
								document.getElementById("interferenceCompulsive").value = data.compulsiveTask;
								document.getElementById("distressCompulsive").value = data.distressCompulsiveTask;
								document.getElementById("resistanceCompulsions").value = data.resistanceCompulsionsTask;
								document.getElementById("degreeControlCompulsive").value = data.degreeControlTask;
								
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
				if(document.getElementById("timeOccupiedTask").value!=""){
					s1	=	document.getElementById("timeOccupiedTask").value;
				}
				if(document.getElementById("interferenceTask").value!=""){
					s2	=	document.getElementById("interferenceTask").value;
				}
				if(document.getElementById("distressObsessiveTask").value!=""){
					s3	=	document.getElementById("distressObsessiveTask").value;
				}
				if(document.getElementById("resistanceTask").value!=""){
					s4	=	document.getElementById("resistanceTask").value;
				}
				if(document.getElementById("degreeObsTask").value!=""){
					s5	=	document.getElementById("degreeObsTask").value;
				}
				if(document.getElementById("timeSpentTask").value!=""){
					s6	=	document.getElementById("timeSpentTask").value;
				}
				if(document.getElementById("compulsiveTask").value!=""){
					s7	=	document.getElementById("compulsiveTask").value;
				}
				if(document.getElementById("distressCompulsiveTask").value!=""){
					s8	=	document.getElementById("distressCompulsiveTask").value;
				}
				if(document.getElementById("resistanceCompulsionsTask").value!=""){
					s9	=	document.getElementById("resistanceCompulsionsTask").value;
				}
				if(document.getElementById("degreeControlTask").value!=""){
					s10	=	document.getElementById("degreeControlTask").value;
				}
				document.getElementById("totalScore").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6)+parseInt(s7)+parseInt(s8)+parseInt(s9)+parseInt(s10);
				
			}
		  function disableAllFields(){
			document.getElementById("timeOccupiedTask").disabled = true;
			document.getElementById("interferenceTask").disabled = true;
			document.getElementById("distressObsessiveTask").disabled = true;
			document.getElementById("resistanceTask").disabled = true;
			document.getElementById("degreeObsTask").disabled = true;
			document.getElementById("timeSpentTask").disabled = true;
			document.getElementById("compulsiveTask").disabled = true;
			document.getElementById("distressCompulsiveTask").disabled = true;
			document.getElementById("resistanceCompulsionsTask").disabled = true;
			document.getElementById("degreeControlTask").disabled = true;
			document.getElementById("totalScore").readOnly = true;
			
			document.getElementById("timeOccupiedTask").readOnly = true;
			document.getElementById("interferenceTask").readOnly = true;
			document.getElementById("distressObsessiveTask").readOnly = true;
			document.getElementById("resistanceTask").readOnly = true;
			document.getElementById("degreeObsTask").readOnly = true;
			document.getElementById("timeSpentTask").readOnly = true;	
			document.getElementById("compulsiveTask").readOnly = true;
			document.getElementById("distressCompulsiveTask").readOnly = true;
			document.getElementById("resistanceCompulsionsTask").readOnly = true;
			document.getElementById("degreeControlTask").readOnly = true;
			
			
			$('#preview').show()
		}  
		 function openPrintPage(){
	        window.open('yaleBrownObsessionCompulsivePrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="yaleBrownForm" name="yaleBrownForm" method="POST">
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
									<tr align="center"><b><h2><u>YALE-BROWN OBSESSIVE COMPULSIVE SCALE (Y-BOCS)</u><br></b></h2>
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
				<div style="text-align: left;"><h3><u>Questions 1 to 5 are about your obsessive thoughts</u><h3></div>
				<div style="text-align: left;"><h3>Obsessions are unwanted ideas, images or impulses that intrude on thinking against your wishes and efforts to resist them. They usually involve themes of harm, risk and danger. Common obsessions are excessive fears of
               contamination; recurring doubts about danger, extreme concern with order, symmetry, or exactness; fear of losing
               important things.</h3></div>
				<table width="100%" border="1">
				   
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
							<td>1.TIME OCCUPIED BY OBSESSIVE THOUGHTS<br>
							<p>How much of your time is occupied by obsessive thoughts?</p></td>
							<td>
								<select name="timeOccupiedTask" id="timeOccupiedTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'timeOccupied','time')">	
									<option  value="">Select</option>
									<option  value="0">None.</option>
									<option  value="1">Less than 1 hr/day or occasional occurrence</option>
									<option  value="2">1 to 3 hrs/day or frequent</option>
									<option  value="3">Greater than 3 and up to 8 hrs/day or very frequent occurrence</option>
									<option  value="4">Greater than 8 hrs/day or nearly constant occurrence</option>
								</select>
							</td>
							<td>
								<input type="text" id="timeOccupied" name="timeOccupied" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>2.INTERFERENCE DUE TO OBSESSIVE THOUGHTS<br>
							<p>How much do your obsessive thoughts interfere with your work, school, social, or other important role
                               functioning? Is there anything that you don't do because of them?</p></td>
							<td>
								<select name="interferenceTask" id="interferenceTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'interferenceObsessive','interference')">	
									<option  value="">Select</option>
									<option  value="0">None.</option>
									<option  value="1">Slight interference with social or other activities, but overall performance not impaired</option>
									<option  value="2">Definite interference with social or occupational performance,but still manageable</option>
									<option  value="3">Causes substantial impairment in social or occupational performance</option>
									<option  value="4">Incapacitating</option>
								</select>
							</td>
							<td>
								<input type="text" id="interferenceObsessive" name="interferenceObsessive" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>3.DISTRESS ASSOCIATED WITH OBSESSIVE THOUGHTS<br>
							<p>How much distress do your obsessive thoughts cause you?</p></td>
							<td>
								<select name="distressObsessiveTask" id="distressObsessiveTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'distressObsessive','distress')">	
									<option  value="">Select</option>
									<option  value="0">None.</option>
									<option  value="1">Not too disturbing</option>
									<option  value="2">Disturbing, but still manageable</option>
									<option  value="3">Very disturbing</option>
									<option  value="4">Near constant and disabling distress</option>
								</select>
							</td>
							<td>
								<input type="text" id="distressObsessive" name="distressObsessive" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>4.RESISTANCE AGAINST OBSESSIONS<br>
							<p>How much of an effort do you make to resist the obsessive thoughts? How often do you try to disregard or turn your attention away from these thoughts as they enter your mind?</p></td>
							<td>
								<select name="resistanceTask" id="resistanceTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'resistanceObsessions','resistance')">	
									<option  value="">Select</option>
									<option  value="0">Try to resist all the time</option>
									<option  value="1">Try to resist most of the time</option>
									<option  value="2">Make some effort to resist</option>
									<option  value="3">Yield to all obsessions without attempting to control them, but with some reluctance</option>
									<option  value="4">Completely and willingly yield to all obsessions</option>
								</select>
							</td>
							<td>
								<input type="text" id="resistanceObsessions" name="resistanceObsessions" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>5.DEGREE OF CONTROL OVER OBSESSIVE THOUGHTS<br>
							<p>How much control do you have over your obsessive thoughts? How successful are you in stopping or diverting your obsessive thinking? Can you dismiss them?</p></td>
							<td>
								<select name="degreeObsTask" id="degreeObsTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'degreeControlObsessive','degreeObs')">	
									<option  value="">Select</option>
									<option  value="0">Complete control</option>
									<option  value="1">Usually able to stop or divert obsessions with some effort and concentration</option>
									<option  value="2">Sometimes able to stop or divert obsessions</option>
									<option  value="3">Rarely successful in stopping or dismissing obsessions, can only divert attention with difficulty</option>
									<option  value="4">Obsessions are completely involuntary, rarely able to even momentarily alter obsessive thinking</option>
								</select>
							</td>
							
							<td>
								<input type="text" id="degreeControlObsessive" name="degreeControlObsessive" class="input_field_medium" readOnly />
							</td>
						</tr>
					</table>
	            <div style="text-align: left;"><h3><u>The next several questions are about your compulsive behaviors.</u><h3></div>
				<div style="text-align: left;"><h3>The next several questions are about your compulsive behaviors.</b></p>
							<p><b>Compulsions are urges that people have to do something to lessen feelings of anxiety or other discomfort. Often
							they do repetitive, purposeful, intentional behaviors called rituals. The behavior itself may seem appropriate but it
							becomes a ritual when done to excess. Washing, checking, repeating, straightening, hoarding and many other
							behaviors can be rituals. Some rituals are mental. For example, thinking or saying things over and over under your
							breath.</h3></div>	
						<table width="100%" border="1">
						<tr>
							<td>6.TIME SPENT PERFORMING COMPULSIVE BEHAVIORS<br>
							<p>How much time do you spend performing compulsive behaviors? How much longer than most people does it take to complete routine activities because of your rituals? How frequently do you do rituals?</p></td>
							<td>
								<select name="timeSpentTask" id="timeSpentTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'timeSpentPerforming','timeSpent')">	
									<option  value="">Select</option>
									<option  value="0">None.</option>
									<option  value="1">Less than 1 hr/day or occasional performance of compulsive behaviors</option>
									<option  value="2">From 1 to 3 hrs/day, or frequent performance of compulsive behaviors</option>
									<option  value="3">More than 3 and up to 8 hrs/day, or very frequent performance of compulsive behaviors</option>
									<option  value="4">More than 8 hrs/day, or near constant performance of compulsive behaviors (too numerous to count)</option>
								</select>
							</td>
							<td>
								<input type="text" id="timeSpentPerforming" name="timeSpentPerforming" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>7.INTERFERENCE DUE TO COMPULSIVE BEHAVIORS <br>
							<p>How much do your compulsive behaviors interfere with your work, school, social, or other important role functioning? Is there anything that you don't do because of the compulsions?</p></td>
							<td>
								<select name="compulsiveTask" id="compulsiveTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'interferenceCompulsive','compulsive')">	
									<option  value="">Select</option>
									<option  value="0">None.</option>
									<option  value="1">Slight interference with social or other activities, but overall performancenot impaired</option>
									<option  value="2">Definite interference with social or occupational performance, but stillmanageable</option>
									<option  value="3">Causes substantial impairment in social or occupational performance</option>
									<option  value="4">Incapacitating</option>
								</select>
							</td>
							<td>
								<input type="text" id="interferenceCompulsive" name="interferenceCompulsive" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>8.DISTRESS ASSOCIATED WITH COMPULSIVE BEHAVIOR<br>
							<p>How would you feel if prevented from performing your compulsion(s)? How anxious would you become?</p></td>
							<td>
								<select name="distressCompulsiveTask" id="distressCompulsiveTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'distressCompulsive','distressComp1')">	
									<option  value="">Select</option>
									<option  value="0">None.</option>
									<option  value="1">Only slightly anxious if compulsions prevented/option>
									<option  value="2">Anxiety would mount but remain manageable if compulsions prevented</option>
									<option  value="3">Prominent and very disturbing increase in anxiety if compulsions interrupted</option>
									<option  value="4">Incapacitating anxiety from any intervention aimed at modifying activity</option>
								</select>
							</td>
							<td>
								<input type="text" id="distressCompulsive" name="distressCompulsive" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>9.RESISTANCE AGAINST COMPULSIONS<br>
							<p>How much of an effort do you make to resist the compulsions?</p></td>
							<td>
								<select name="resistanceCompulsionsTask" id="resistanceCompulsionsTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'resistanceCompulsions','resistanceComp')">	
									<option  value="">Select</option>
									<option  value="0">Always try to resist</option>
									<option  value="1">Try to resist most of the time</option>
									<option  value="2">Make some effort to resist</option>
									<option  value="3">Yield to almost all compulsions without attempting to control them, but with some reluctance</option>
									<option  value="4">Completely and willingly yield to all compulsions</option>
								</select>
							</td>
							<td>
								<input type="text" id="resistanceCompulsions" name="resistanceCompulsions" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>10.DEGREE OF CONTROL OVER COMPULSIVE BEHAVIOR<br>
							<p>How strong is the drive to perform the compulsive behavior? How much control do you have over the compulsions?</p></td>
							<td>
								<select name="degreeControlTask" id="degreeControlTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'degreeControlCompulsive','degreeCon')">	
									<option  value="">Select</option>
									<option  value="0">Complete control</option>
									<option  value="1">Pressure to perform the behavior but usually able to exercise voluntary control over it</option>
									<option  value="2">Strong pressure to perform behavior, can control it only with difficulty</option>
									<option  value="3">Very strong drive to perform behavior, must be carried to completion, can only delay with difficulty</option>
									<option  value="4">Drive to perform behavior experienced as completely involuntary and overpowering, rarely able to even momentarily </option>
								</select>
							</td>
							<td>
								<input type="text" id="degreeControlCompulsive" name="degreeControlCompulsive" class="input_field_medium" readOnly />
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
								<input type="hidden" name="yaleBrownId" id="yaleBrownId"/> 
								<input type="hidden" name="time" id="time"/>
								<input type="hidden" name="interference" id="interference"/>
								<input type="hidden" name="distress" id="distress"/>
								<input type="hidden" name="resistance" id="resistance"/>
								<input type="hidden" name="degreeObs" id="degreeObs"/>
								<input type="hidden" name="timeSpent" id="timeSpent"/>
								<input type="hidden" name="compulsive" id="compulsive"/>
								<input type="hidden" name="distressComp1" id="distressComp1"/>
								<input type="hidden" name="resistanceComp" id="resistanceComp"/>
								<input type="hidden" name="degreeCon" id="degreeCon"/>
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

				
			</form>
					
			</div>
		</div>
	</body>
</html>