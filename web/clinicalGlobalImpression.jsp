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
<jsp:useBean id="barnessAkathisiaTblBean" class="com.cgsl.neura.bean.BarnessAkathisiaTbl" scope="page" />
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
						getClinicalGlobal();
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
			 var jqxhr = $.post("clinicalGlobalAction.do?dispatch=saveClinicalGlobalImpression&patientId="+patId+"&episodeId="+epdId, $( "#clinicalGlobalForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Clinical Global Impression (CGI)', 
						message:  responseText, 
						timeout:   3000 
					});
					
					getClinicalGlobal();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		} 
	 	
		
		function signOffPage(){
			
		//	if(flag){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			//alert("signoff"+document.getElementById('patientID').value);
			var epdId=document.getElementById('episodeID').value;
			//alert("episodeId"+ document.getElementById('patientID').value);
			var clinicalId=document.getElementById('clinicalId').value;
			var jqxhr = $.post("clinicalGlobalAction.do?dispatch=saveClinicalGlobalImpression&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&clinicalId="+clinicalId, $( "#clinicalGlobalForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#clinicalGlobalForm')[0].reset();
					getClinicalGlobal();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		};
		function getClinicalGlobal(){
			//alert("aa"+document.getElementById('patientID').value);

			var patId=document.getElementById('patientID').value;
		//alert("patId    asdsad"+patId);
			var epdId=document.getElementById('episodeID').value;
			//alert("epdId    asdsad"+epdId);
			$.ajax({
				type: "GET",
				url: "clinicalGlobalAction.do?dispatch=getClinicalGlobalImpression&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){


					if(data.ClinicalGlobal.length){
                      
						$.each(data.ClinicalGlobal, function(i,data){

							//if(data.signOff=="" || data.signOff=="0"){
								//alert("signoff"+data.signOff);
								document.getElementById("clinicalId").value = data.clinicalId;
								
								document.getElementById("severityIllnessTask").value = data.severityIllness;
								document.getElementById("globalImproveTask").value = data.globalImprove;
								document.getElementById("markedTask").value = data.marked;
								document.getElementById("moderateTask").value = data.moderate;
								document.getElementById("minimalTask").value = data.minimal;
								document.getElementById("unchangedWorseTask").value = data.unchangedWorse;	
								
								
								document.getElementById("severityIllness").value = data.severityIllness;
								document.getElementById("globalImprove").value = data.globalImprove;
								document.getElementById("marked").value = data.marked;
								document.getElementById("moderate").value = data.moderate;
								document.getElementById("minimal").value = data.minimal;
								document.getElementById("unchangedWorse").value = data.unchangedWorse;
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
				
				var s1=0,s2=0,s3=0,s4=0,s5=0,s6=0;
				if(document.getElementById("severityIllnessTask").value!=""){
					s1	=	document.getElementById("severityIllnessTask").value;
				}
				if(document.getElementById("globalImproveTask").value!=""){
					s2	=	document.getElementById("globalImproveTask").value;
				}
				if(document.getElementById("markedTask").value!=""){
					s3	=	document.getElementById("markedTask").value;
				}
				if(document.getElementById("moderateTask").value!=""){
					s4	=	document.getElementById("moderateTask").value;
				}
				if(document.getElementById("minimalTask").value!=""){
					s5	=	document.getElementById("minimalTask").value;
				}
				if(document.getElementById("unchangedWorseTask").value!=""){
					s6	=	document.getElementById("unchangedWorseTask").value;
				}
				document.getElementById("total").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5)+parseInt(s6);
				
			}
		function disableAllFields(){
			//alert("disable method");
			document.getElementById("severityIllnessTask").disabled = true;
			document.getElementById("globalImproveTask").disabled = true;
			document.getElementById("markedTask").disabled = true;
			document.getElementById("moderateTask").disabled = true;
			document.getElementById("minimalTask").disabled = true;
			document.getElementById("unchangedWorseTask").disabled = true;
			document.getElementById("total").readOnly = true;
			
			document.getElementById("severityIllnessTask").readOnly = true;
			document.getElementById("globalImproveTask").readOnly = true;
			document.getElementById("markedTask").readOnly = true;
			document.getElementById("moderateTask").readOnly = true;
			document.getElementById("minimalTask").readOnly = true;
			document.getElementById("unchangedWorseTask").readOnly = true;
			$('#preview').show()
		}
		function openPrintPage(){
	
			window.open('clinicalGlobalImpressionPrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="clinicalGlobalForm" name="clinicalGlobalForm" action="clinicalGlobalAction.do" method="POST">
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
									<tr align="center"><b><h2><u>Clinical Global Impression (CGI)</u><br></b></h2>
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
				
				
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
							<td>1. Severity of illness </td>
							<td>
								<select name="severityIllnessTask" id="severityIllnessTask" class="input_field_mdropdown validate[onlyNumbers]" onchange="getScore(this.id,'severityIllness','severityIllness1')">	
									<option  value="">Select</option>
									<option  value="0">Not assessed</option>
									<option  value="1">Normal, not at all ill</option>
									<option  value="2">Borderline mentally ill</option>
									<option  value="3">Mildly ill</option>
									<option  value="4">Moderately ill</option>
									<option  value="5">Markedly ill</option>
									<option  value="6">Severely ill</option>
									<option  value="7">Among the most extremely ill patients</option>
								</select>
							</td>
							<td>
								<input type="text" id="severityIllness" name="severityIllness" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>2. Global improvement:</b> Rate total improvement whether or not, in your judgement, it is due entirely to drug treatment.Compared to his condition at admission to the project, how much has he changed?</td>
							<td>
								<select name="globalImproveTask" id="globalImproveTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'globalImprove','globalImprove1')">	
									<option  value="">Select</option>
									<option  value="0">Not assessed</option>
									<option  value="1">Very much improved</option>
									<option  value="2">Much improved</option>
									<option  value="3">Minimally improved</option>
									<option  value="4">No change</option>
									<option  value="5">Minimally worse</option>
									<option  value="6">Much worse</option>
									<option  value="7">Very much worse</option>
									
								</select>
							</td>
							<td>
								<input type="text" id="globalImprove" name="globalImprove" class="input_field_medium" readOnly />
							</td>
						</tr>
					</table>
						<div style="text-align: left;"><h3>3.Efficacy index: </b>Rate this item on the basis of drug effect only.Select the terms which best describe the degrees of therapeutic effect and side effects and record the number in the box where the two items intersect.<br><b>EXAMPLE:</b> Therapeutic effect is rated as 'Moderate' and side effects are judged 'Do not significantly interfere with patient's functioning'.<br><h3></div>
						<tr>
						
						<table width="100%" border="1">
						<tr class="hder" >
							<th>Therapeutic effect</th>
							<th>Side effects</th>
							<th>Score</th>
							
							<tr>
							<td><b>Marked</b> &nbsp Vast improvement. Complete or nearly complete remission of all symptoms</td>
							<td>
								<select name="markedTask" id="markedTask" class="input_field_mdropdown validate[onlyNumbers]" onchange="getScore(this.id,'marked','marked1')">	
									<option  value="">Select</option>
									<option  value="1">None</option>
									<option  value="2">Do not significantly interfere with patientâ€™s functioning</option>
									<option  value="3">Significantly interferes with patient's functioning</option>
									<option  value="4">Outweighs therapeutic effect</option>
								</select>
							</td>
							<td>
								<input type="text" id="marked" name="marked" class="input_field_medium" readOnly />
							</td>
						</tr>
						
						<tr>
							<td><b>Moderate</b> &nbsp Decided improvement. Partial remission of symptoms</td>
							<td>
								<select name="moderateTask" id="moderateTask" class="input_field_mdropdown validate[onlyNumbers]" onchange="getScore(this.id,'moderate','moderate1')">	
									<option  value="">Select</option>
									<option  value="5">None</option>
									<option  value="6">Do not significantly interfere with patient's functioning</option>
									<option  value="7">Significantly interferes with patient's functioning</option>
									<option  value="8">Outweighs therapeutic effect</option>
								</select>
							</td>
							<td>
								<input type="text" id="moderate" name="moderate" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td><b>Minimal</b> &nbsp Slight improvement which doesn't alter status of care of patient</td>
							<td>
								<select name="minimalTask" id="minimalTask" class="input_field_mdropdown validate[onlyNumbers]" onchange="getScore(this.id,'minimal','minimal1')">	
									<option  value="">Select</option>
									<option  value="9">None</option>
									<option  value="10">Do not significantly interfere with patient's functioning</option>
									<option  value="11">Significantly interferes with patient's functioning</option>
									<option  value="12">Outweighs therapeutic effect</option>
								</select>
							</td>
							<td>
								<input type="text" id="minimal" name="minimal" class="input_field_medium" readOnly />
							</td>
						</tr>
						
						<tr>
							<td>Unchanged or worse</td>
							<td>
								<select name="unchangedWorseTask" id="unchangedWorseTask" class="input_field_mdropdown validate[onlyNumbers]" onchange="getScore(this.id,'unchangedWorse','unchangedWorse1')">	
									<option  value="">Select</option>
									<option  value="13">None</option>
									<option  value="14">Do not significantly interfere with patientâ€™s functioning</option>
									<option  value="15">Significantly interferes with patient's functioning</option>
									<option  value="16">Outweighs therapeutic effect</option>
								</select>
							</td>
							<td>
								<input type="text" id="unchangedWorse" name="unchangedWorse" class="input_field_medium" readOnly />
							</td>
						</tr>
						</tr>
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
						</table>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="signOff" id="signOff" value="0"/>
								<input type="hidden" name="clinicalId" id="clinicalId"/> 
								<input type="hidden" name="severityIllness1" id="severityIllness1"/>
								<input type="hidden" name="globalImprove1" id="globalImprove1"/>
								<input type="hidden" name="marked1" id="marked1"/>
								<input type="hidden" name="moderate1" id="moderate1"/>
								<input type="hidden" name="minimal1" id="minimal1"/>
								<input type="hidden" name="unchangedWorse1" id="unchangedWorse1"/>
								<input type="hidden" name="genBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
								<input type="hidden" name="signOff" id="signOff" />
								<input type="hidden" name="patientID" id="patientID" value="<%=patId%>" />
								<input type="hidden" name="episodeID" id="episodeID" value="<%=epdId%>" />
								<input type="hidden" name="generatedDateTime1" id="generatedDateTime1" />
								<input type="hidden" name="empIDD" id="empIDD" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%=session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					
				<br>
				</table>
			</form>
					
			</div>
		</div>
	</body>
</html>
