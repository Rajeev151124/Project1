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
						getBarnessAkathisia();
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
			 var jqxhr = $.post("barnessAkathisiaAction.do?dispatch=saveBarnessAkathisia&patientId="+patId+"&episodeId="+epdId, $( "#BarnessAkathisiaForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Barnes Akathisia Rating Scale (BAS)', 
						message:  responseText, 
						timeout:   3000 
					});
					
					getBarnessAkathisia();
					$('#preview').show();
					document.getElementById('record').disabled=false;
					document.getElementById('signOffBtn').disabled=false;
				})
		} 
	 	
		
		function signOffPage(){
			//var flag = $("#BarnessAkathisiaForm").validationEngine('validate');
		//	if(flag){
			document.getElementById('record').style.display='none';
			document.getElementById('signOffBtn').style.display='none';
			var patId=document.getElementById('patientID').value;
			//alert("signoff"+document.getElementById('patientID').value);
			var epdId=document.getElementById('episodeID').value;
			//alert("episodeId"+ document.getElementById('patientID').value);
			var barnesId=document.getElementById('barnesId').value;
			var jqxhr = $.post("barnessAkathisiaAction.do?dispatch=saveBarnessAkathisia&patientId="+patId+"&episodeId="+epdId+"&signOff=yes&barnesId="+barnesId, $( "#BarnessAkathisiaForm" ).serialize(),{type: "data",success: function (data) {	}	})
				.done(function(responseText) { 
					$('#BarnessAkathisiaForm')[0].reset();
					getBarnessAkathisia();
					disableAllFields();
					$('#preview').show();
				}) 
			//}
		};
		function getBarnessAkathisia(){
			//alert("aa"+document.getElementById('patientID').value);

			var patId=document.getElementById('patientID').value;
		//alert("patId    asdsad"+patId);
			var epdId=document.getElementById('episodeID').value;
			//alert("epdId    asdsad"+epdId);
			$.ajax({
				type: "GET",
				url: "barnessAkathisiaAction.do?dispatch=getBarnessAkathisia&episodeId="+epdId+"&patientId="+patId,
				dataType:"json",
				success: function(data){


					if(data.BarnessAkathisia.length){
                      
						$.each(data.BarnessAkathisia, function(i,data){

							//if(data.signOff=="" || data.signOff=="0"){
								//alert("signoff"+data.signOff);
								document.getElementById("barnesId").value = data.barnesId;
								
								document.getElementById("objectiveTask").value = data.objective;
								document.getElementById("subjectiveTask").value = data.subjective;
								document.getElementById("distressRelatedTask").value = data.distressRelated;
								document.getElementById("globalClinicalTask").value = data.globalClinical;								
								
								document.getElementById("objective").value = data.objective;
								document.getElementById("subjective").value = data.subjective;
								document.getElementById("distressRelated").value = data.distressRelated;
								document.getElementById("globalClinical").value = data.globalClinical;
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
				
				var s1=0,s2=0,s3=0,s4=0;
				if(document.getElementById("objectiveTask").value!=""){
					s1	=	document.getElementById("objectiveTask").value;
				}
				if(document.getElementById("subjectiveTask").value!=""){
					s2	=	document.getElementById("subjectiveTask").value;
				}
				if(document.getElementById("distressRelatedTask").value!=""){
					s3	=	document.getElementById("distressRelatedTask").value;
				}
				if(document.getElementById("globalClinicalTask").value!=""){
					s4	=	document.getElementById("globalClinicalTask").value;
				}
				document.getElementById("total").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4);
				
			}
		function disableAllFields(){
			//alert("disable method");
			document.getElementById("objectiveTask").disabled = true;
			document.getElementById("subjectiveTask").disabled = true;
			document.getElementById("distressRelatedTask").disabled = true;
			document.getElementById("globalClinicalTask").disabled = true;
			document.getElementById("total").readOnly = true;
			
			document.getElementById("objectiveTask").readOnly = true;
			document.getElementById("subjectiveTask").readOnly = true;
			document.getElementById("distressRelatedTask").readOnly = true;
			document.getElementById("globalClinicalTask").readOnly = true;
			$('#preview').show()
		}
		function openPrintPage(){
	
			window.open('barnessAkathisiaPrint.jsp?','','width=900,height=900,status=no,directories=no,menubar=no,toolbar=no,scrollbars=yes,location=no,resizable=no,titlebar=no');	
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
			 <form id="BarnessAkathisiaForm" name="BarnessAkathisiaForm" action="barnessAkathisiaAction.do" method="POST">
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
									<tr align="center"><b><h2><u>Barnes Akathisia Rating Scale (BAS)</u><br></b></h2>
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
				<div style="text-align: left;"><h3><b>Instructions:</b> Patient should be observed while they are seated, and then standing while engaged in neutral conversation (for a minimum of two minutes in each position). Symptoms observed in other situations, for example while engaged in activity on the ward, may also be rated.  Subsequently, the subjective phenomna should be elicited by direct questioning.<h3></div>
				<!--<div style="text-align: left;"><h3>0= None,1=Mild,2=Moderate,3=Severe,4=Extremely severe </h3><div>-->
				<table width="100%" border="1">
						<tr class="hder" >
							<th>Description</th>
							<th>Response</th>
							<th>Score</th>
						</tr>
						<tr>
						<!--<tr bgcolor="orange"><td>Symptoms</td><td><td></td></td></tr>-->
							<td>Objective </td>
							<td>
								<select name="objectiveTask" id="objectiveTask" class="input_field_mdropdown validate[onlyNumbers]" onchange="getScore(this.id,'objective','objective1')">	
									<option  value="">Select</option>
									<option  value="0">Normal, occasional fidgety movements</option>
									<option  value="1"><p>Presence of characteristic restless movements:<br>
									<p>shuffling or tramping movements of the legs/feet,or swinging of one leg while sitting,	</p>
									 and/or rocking from foot to foot or "walking on the spot" when standing,
									 but movements present for less than half the time observed</p></option>
									<option  value="2">Observed phenomena, as described in (1) above, which are present for at least half the observation period</option>
									<option  value="3">Patient is constantly engaged in characteristic restless movements, and/or has the inability to remain seated or standing without walking or pacing, during the time observed</option>
								</select>
							</td>
							<td>
								<input type="text" id="objective" name="objective" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Subjective</td>
							<td>
								<select name="subjectiveTask" id="subjectiveTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'subjective','subjective1')">	
									<option  value="">Select</option>
									<option  value="0">Absence of inner restlessness</option>
									<option  value="1">Non-specific sense of inner restlessness</option>
									<option  value="2">The patient is aware of an inability to keep the legs still, or a desire to move the legs, and/or complains of inner restlessness aggravated specifically by being required to stand still</option>
									<option  value="3">Awareness of intense compulsion to move most of the time and/or reports strong desire to walk or pace most of the time</option>
									
								</select>
							</td>
							<td>
								<input type="text" id="subjective" name="subjective" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Distress related to restlessness</td>
							<td>
								<select name="distressRelatedTask" id="distressRelatedTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'distressRelated','distressRelated1')">	
									<option  value="">Select</option>
									<option  value="0">No distress</option>
									<option  value="1">Mild</option>
									<option  value="2">Moderate </option>
									<option  value="3">Severe</option>
								</select>
							</td>
							<td>
								<input type="text" id="distressRelated" name="distressRelated" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Global Clinical Assessment of Akathisia</td>
							<td>
								<select name="globalClinicalTask" id="globalClinicalTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'globalClinical','globalClinical1')">	
									<option  value="">Select</option>
									<option  value="0">Absent</option>
									<option  value="1">Questionable</option>
									<option  value="2">Mild akathisia.</option>
									<option  value="3">Moderate akathisia.</option>
									<option  value="4">Marked akathisia.</option>
									<option  value="5">Severe akathisia.</option>
								</select>
							</td>
							<td>
								<input type="text" id="globalClinical" name="globalClinical" class="input_field_medium" readOnly />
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
								<input type="hidden" name="barnesId" id="barnesId"/> 
								<input type="hidden" name="objective1" id="objective1"/>
								<input type="hidden" name="subjective1" id="subjective1"/>
								<input type="hidden" name="distressRelated1" id="distressRelated1"/>
								<input type="hidden" name="globalClinical1" id="globalClinical1"/>
								<input type="hidden" name="genBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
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
