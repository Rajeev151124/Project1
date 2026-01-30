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
<jsp:useBean id="cognitiveBean" class="com.cgsl.neura.bean.CognitiveFabAtBedsideTbl" scope="page" />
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
				getcognitiveNoteWhileLoad();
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
			 var jqxhr = $.post("cognitiveFabAtBedsideAction.do?dispatch=saveCognitiveFab&patientId="+patId+"&episodeId="+epdId, $( "#cognitiveFabForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Coginitive fab', 
						message:  responseText, 
						timeout:   3000 
					});
					getcognitiveNoteWhileLoad();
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
			var cognitiveId=document.getElementById('cognitiveId').value;
			var jqxhr = $.post("cognitiveFabAtBedsideAction.do?dispatch=saveCognitiveFab&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&cognitiveId="+cognitiveId, $( "#cognitiveFabForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#cognitiveFabForm')[0].reset();
					getcognitiveNoteWhileLoad();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		}  
 function getcognitiveNoteWhileLoad(){
			var patId=document.getElementById('patientID').value;
			var epdId=document.getElementById('episodeID').value;
			$.ajax({
				type: "GET",
				url: "cognitiveFabAtBedsideAction.do?dispatch=getCognitiveFab&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){
					//alert("---"+data);
					if(data.cognitiveFabScale.length){
						$.each(data.cognitiveFabScale, function(i,data){
							//if(data.signOff=="" || data.signOff=="0"){
								document.getElementById("cognitiveId").value = data.cognitiveId;
								document.getElementById("similaritiesTask").value = data.similaritiesTask;
								document.getElementById("lexicalTask").value = data.lexicalTask;
								document.getElementById("motorSeriesTask").value = data.motorSeriesTask;
								document.getElementById("conflictingTask").value = data.conflictingTask;
								document.getElementById("goNoGoTask").value = data.goNoGoTask;
								document.getElementById("prehensionTask").value = data.prehensionTask;
								
								//
					          	document.getElementById("cognitiveId").value = data.cognitiveId;
								document.getElementById("similaritiesScore").value = data.similaritiesTask;
								document.getElementById("lexicalFluency").value = data.lexicalTask;
								document.getElementById("motorSeries").value = data.motorSeriesTask;
								document.getElementById("conflictingInstructions").value = data.conflictingTask;
								document.getElementById("goNoGo").value = data.goNoGoTask;
								document.getElementById("prehensionBehaviour").value = data.prehensionTask;
								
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
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;
				if(document.getElementById("similaritiesTask").value!=""){
					s1	=	document.getElementById("similaritiesTask").value;
				}
				if(document.getElementById("lexicalTask").value!=""){
					s2	=	document.getElementById("lexicalTask").value;
				}
				if(document.getElementById("motorSeriesTask").value!=""){
					s3	=	document.getElementById("motorSeriesTask").value;
				}
				if(document.getElementById("conflictingTask").value!=""){
					s4	=	document.getElementById("conflictingTask").value;
				}
				if(document.getElementById("goNoGoTask").value!=""){
					s5	=	document.getElementById("goNoGoTask").value;
				}
				if(document.getElementById("prehensionTask").value!=""){
					s6	=	document.getElementById("prehensionTask").value;
				}
				
				document.getElementById("totalScore").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6);
				
			}
		function disableAllFields(){
			document.getElementById("similaritiesTask").disabled = true;
			document.getElementById("lexicalTask").disabled = true;
			document.getElementById("motorSeriesTask").disabled = true;
			document.getElementById("conflictingTask").disabled = true;
			document.getElementById("goNoGoTask").disabled = true;
			document.getElementById("prehensionTask").disabled = true;
			document.getElementById("totalScore").readOnly = true;
			
			
			document.getElementById("similaritiesTask").readOnly = true;
			document.getElementById("lexicalTask").readOnly = true;
			document.getElementById("motorSeriesTask").readOnly = true;
			document.getElementById("conflictingTask").readOnly = true;
			document.getElementById("goNoGoTask").readOnly = true;
			document.getElementById("prehensionTask").readOnly = true;	
			
			
			$('#preview').show()
		} 
      function openPrintPage(){
	        window.open('cognitiveFabAtBedsidePrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="cognitiveFabForm" name="cognitiveFabForm"  method="POST">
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
									<tr align="center"><b><h2><u>Cognitive Fab A Frontal Assessment Battery at Bedside</u><br></b></h2>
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
				<div style="text-align: left;"><h3></p>
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
							<td><h3><b>1. Similarities (conceptualization)</b></h3>
							<p><i>"In what way are they alike?"</i></p>
							<p>A banana and an orange (In the event of total failure: "they are
							not alike" or partial failure: "both have peel," help the patient by
							saying: "both a banana and an orange are...; 
							but credit 0 for the item; do not help the patient for the two following items)</p>
							<i>A table and a chair</i><br>
                           <i>A tulip, a rose and a daisy</i><br>
						   <p>Score (only category responses [fruits, furniture, flowers] are considered correct)</p>
                         </td>
							<td>
								<select name="similaritiesTask" id="similaritiesTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'similaritiesScore','similarities')">	
									<option  value="">Select</option>
									<option  value="3">Three correct</option>
									<option  value="2">Two correct</option>
									<option  value="1">One correct</option>
									<option  value="0">None correct</option>
								</select>
							</td>
							<td>
								<input type="text" id="similaritiesScore" name="similaritiesScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><h3><b>2.Lexical fluency (mental flexibility)</b></h3>
							<p>"Say as many words as you can beginning with the letter 'S,' any words except surnames or proper nouns."</p>
							<p>If the patient gives no response during the first 5 seconds, say:<br>"for instance, snake." If the patient pauses 10 seconds, stimulate him by saying:
							"any word beginning with the letter 'S.' The time allowed is 60 seconds.</p>
						   <b>Score</b>(word repetitions or variations [shoe, shoemaker], surnames, or proper nouns are not counted as correct responses)</p>
                         </td>
							<td>
								<select name="lexicalTask" id="lexicalTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'lexicalFluency','lexical')">	
									<option  value="">Select</option>
									<option  value="3">More than nine words</option>
									<option  value="2">Six to nine words</option>
									<option  value="1">Three to five words</option>
									<option  value="0">Less than three words</option>
								</select>
							</td>
							<td>
								<input type="text" id="lexicalFluency" name="lexicalFluency" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><h3><b>3. Motor series (programming)</b></h3>
							<p>"Look carefully at what I'm doing."</p>
							<p>"The examiner, seated in front of the patient, performs alone
							three times with his left hand the series of Luria "fist-edge-
							palm." "Now, with your right hand do the same series, first with
							me, then alone." The examiner performs the series three times
							with the patient, then says to him/her: "Now, do it on your own."</p>
                         </td>
						 <td>
							<select name="motorSeriesTask" id="motorSeriesTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'motorSeries','motor')">	
								<option  value="">Select</option>
								<option  value="3">Patient performs six correct consecutive series alone</option>
								<option  value="2">Patient performs at least three correct consecutive series alone</option>
								<option  value="1">Patient fails alone, but performs three correct consecutive series with the examiner</option>
								<option  value="0">Patient cannot perform three correct consecutive series even with the examiner</option>
							</select>
							</td>
							<td>
								<input type="text" id="motorSeries" name="motorSeries" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><h3><b>4.Conflicting instructions (sensitivity to interference)</b></h3>
							<p>"Tap twice when I tap once."</p>
							<p>To be sure that the patient has understood the instruction, a
							series of three trials is run: 1-1-1. "Tap once when I tap twice." To
							be sure that the patient has understood the instruction, a series of
							three trials is run: 2-2-2. The examiner performs the following
							series: 1-1-2-1-2-2-2-1-1-2.</p></td>
							<td>
								<select name="conflictingTask" id="conflictingTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'conflictingInstructions','conflicting')">	
									<option  value="">Select</option>
									<option  value="3">No error</option>
									<option  value="2">One or two errors</option>
									<option  value="1">More than two errors</option>
									<option  value="0">More than two errors</option>
								</select>
							</td>
							<td>
								<input type="text" id="conflictingInstructions" name="conflictingInstructions" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><h3><b>5. Go-No Go (inhibitory control)</b></h3>
							<p>"Tap once when I tap once."</p>
							<p>To be sure that the patient has understood the instruction, a
							series of three trials is run: 1-1-1. "Do not tap when I tap twice."
							To be sure that the patient has understood the instruction, a
							series of three trials is run: 2-2-2. The examiner performs the
							following series: 1-1-2-1-2-2-2-1-1-2.</p></td>
							<td>
								<select name="goNoGoTask" id="goNoGoTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'goNoGo','goNoGo1')">	
									<option  value="">Select</option>
									<option  value="3">No error</option>
									<option  value="2">One or two errors</option>
									<option  value="1">More than two errors</option>
									<option  value="0">Patient taps like the examiner at least four consecutive times</option>
								</select>
							</td>
							<td>
								<input type="text" id="goNoGo" name="goNoGo" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><h3><b>6. Prehension behavior (environmental autonomy)</b></h3>
							<p>"Do not take my hands"</p>
							<p>The examiner is seated in front of the patient. Place the patient's
								hands palm up on his/her knees. Without saying anything
								or looking at the patient, the examiner brings his/her hands close
								to the patient's hands and touches the palms of both the patient's
								hands, to see if he/she will spontaneously take them. If the patient
								takes the hands, the examiner will try again after asking him/her:</p>
								<p>"Now, do not take my hands."</p></td>
							<td>
								<select name="prehensionTask" id="prehensionTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'prehensionBehaviour','prehension')">	
									<option  value="">Select</option>
									<option  value="3">Patient does not take the examiner's hands</option>
									<option  value="2">Patient hesitates and asks what he/she has to do</option>
									<option  value="1">Patient takes the hands without hesitation</option>
									<option  value="0">Patient takes the examiner's hand even after he/she has been told not to do so</option>
								</select>
							</td>
							<td>
								<input type="text" id="prehensionBehaviour" name="prehensionBehaviour" class="input_field_medium" readOnly />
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
								<input type="hidden" name="cognitiveId" id="cognitiveId"/> 
								<input type="hidden" name="similarities" id="similarities"/>
								<input type="hidden" name="lexical" id="lexical"/>
								<input type="hidden" name="motor" id="motor"/>
								<input type="hidden" name="conflicting" id="conflicting"/>
								<input type="hidden" name="goNoGo1" id="goNoGo1"/>
								<input type="hidden" name="prehension" id="prehension"/>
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