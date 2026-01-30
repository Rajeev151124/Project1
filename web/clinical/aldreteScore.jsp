<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.AldreteScoreOtTbl" %>
<%@ page import="com.cgsl.neura.bean.OtWorklistTbl" %>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="java.text.DateFormat"%>
<% Utility util = Utility.getInstance(); 
String ipaddress	=	request.getServerName();
int port			=	request.getLocalPort();


%>
<jsp:useBean id="otForm" class="com.cgsl.neura.bean.OtWorklistTbl" scope="page" /> 
<jsp:useBean id="surBean" class="com.cgsl.neura.bean.AldreteScoreOtTbl" scope="page" /> 

<html>
	<head>
	<style>
	 	.pointerEvents{
			pointer-events:none !important;
			}
		</style>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Aldrete Score ::..</title>
		<script language ="javaScript" src="js/timepicker.js"></script>
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">	
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		
		<script>
			window.moveTo(0,0); 
			window.resizeTo(screen.availWidth ,screen.availHeight);
			var patientIdValue ='';
			function loadValues() {
			/* ----------------------------Patient Banner -----------------------------*/
			<%	SimpleDateFormat sdfDate1 = new SimpleDateFormat("dd/MM/yyyy HH:mm");
				if(request.getAttribute("otBean")!=null){
					otForm 	=	(OtWorklistTbl) request.getAttribute("otBean");
					if(otForm.getOtWorklistId()!=null){ %>
						document.getElementById("otWorklistId").value			=	'<%= otForm.getOtWorklistId()%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()!=null){	 %>
						document.getElementById("patientId").innerHTML		=	'<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()%>';
						patientIdValue ='<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()%>';
				<%	}
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null){%>	
						document.getElementById("patName").innerHTML		=	'<%=util.getPatientFullName(otForm.getOtShedulingTbl().getPatientDetailsTbl())%>';
				<%	}
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getDob()!=null){
						SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	
						String completeAge = util.convertDatetoAge(sdfDate2.format(otForm.getOtShedulingTbl().getPatientDetailsTbl().getDob()));
						String yearsAge = "";
						String[] splited = completeAge.split("\\s+");//Split the string by Spaces
						if(splited.length>=2){
							yearsAge = splited[0]+" "+splited[1];
						}else {
							yearsAge = "0 Years";
						}%>		
						document.getElementById("years").innerHTML		=	'<%=yearsAge%>';
				<%	}if(otForm.getFinanceDischargeDate()!=null){%>
						document.getElementById("dischargeDate").innerHTML	 =	'<%=sdfDate1.format(otForm.getFinanceDischargeDate())%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){%>
						document.getElementById("gender").innerHTML		=	'<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getEpisodeDetailsTbl()!=null && otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId()!=null){%>
						document.getElementById("visit").innerHTML		=	'<%=otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId()%>';
						document.getElementById("attendingDoctor").innerHTML =	'<%=util.getDoctorFullName(otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEmpDetailsTbl())%>';
						document.getElementById("admittingDoctor").innerHTML =	'<%=util.getDoctorFullName(otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEmpDetailsTblAdmitingDoctor())%>';
						document.getElementById("speciality").innerHTML		 =	'<%=otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getMasterDepartmentTbl().getDepartmentDesc()%>';
						document.getElementById("admissionDate").innerHTML	 =	'<%=sdfDate1.format(otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getGeneratedTime())%>';
				<%	}
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getOtShedulingId()!=null ){%>
						document.getElementById("doctor").innerHTML		=	'<%=otForm.getOtShedulingTbl().getOtShedulingId()%>';
				<%	}
					String bedDetails	=	util.getBedDetailsForDietitianWL(otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId(), otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId());	
					if(bedDetails!=null && !bedDetails.equals("")){%>
						var bed				=	'<%=bedDetails%>';
						var temp			=	bed.split(",");
						document.getElementById("room").innerHTML			=	temp[0];
						document.getElementById("nurseStation").innerHTML	=	temp[1];
				<%	}	%>
				<%	if(otForm.getOtShedulingTbl().getPatientDetailsTbl().getPhotoIdCard() != null) {
						byte[] patIdCardImage;
						patIdCardImage=Base64.encodeBase64(otForm.getOtShedulingTbl().getPatientDetailsTbl().getPhotoIdCard());%>
						document.getElementById('photoCard').style.display='block';
						//createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
				<%	}else{
						if(otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
							//document.getElementById("pic").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
							photoCard.setAttribute("src", "images/femaleImage.jpeg");
					<%	} else {%>
							photoCard.setAttribute("src", "images/maleImage.jpeg");
					<%	}
					}	%>	
			<%	}	%>
			/* -------------------------------Loading values into Form------------------------- */
			<%	if(request.getAttribute("formBean")!=null){
					surBean 	=	(AldreteScoreOtTbl) request.getAttribute("formBean");
					if(surBean.getActivityScore()!=null){%>
						$("select[name='activityTask'] option[value='<%=surBean.getActivityScore()%>']").attr("selected", true);
						document.getElementById("activityScore").value = '<%=surBean.getActivityScore()%>';
				<%	}if(surBean.getRespirationScore()!=null){%>
						$("select[name='respirationTask'] option[value='<%=surBean.getRespirationScore()%>']").attr("selected", true);
						document.getElementById("respirationScore").value = '<%=surBean.getRespirationScore()%>';
				<%	}if(surBean.getCirculationScore()!=null){%>
						$("select[name='circulationTask'] option[value='<%=surBean.getCirculationScore()%>']").attr("selected", true);
						document.getElementById("circulationScore").value = '<%=surBean.getCirculationScore()%>';
				<%	}if(surBean.getConsciousnessScore()!=null){%>
						$("select[name='consciousnessTask'] option[value='<%=surBean.getConsciousnessScore()%>']").attr("selected", true);
						document.getElementById("consciousnessScore").value = '<%=surBean.getConsciousnessScore()%>';
				<%	}if(surBean.getO2SaturationScore()!=null){%>
						$("select[name='o2SatTask'] option[value='<%=surBean.getO2SaturationScore()%>']").attr("selected", true);
						document.getElementById("o2SatScore").value = '<%=surBean.getO2SaturationScore()%>';
				<%	}if(surBean.getTotalScore()!=null){%>
						document.getElementById("totalScore").value = '<%=surBean.getTotalScore()%>';
				<%	}if(surBean.getGeneratedBy()!=null){  %>
						document.getElementById("generatedBy").value	=	'<%=surBean.getGeneratedBy()%>';
				<%	}if(surBean.getGeneratedDate()!=null) {	%>
						document.getElementById("generatedDate").value	=	'<%=sdfDate1.format(surBean.getGeneratedDate())%>';
				<%	}
					if(surBean.getSignOff()!=null && surBean.getSignOff().equals("1")){%>
						disableFields();
				<%	}	%>
			<%	}	%>	
			var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg', true);
			     request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  
			            document.getElementById('pic').style.display='block';
						document.getElementById("pic").innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg" alt="Photo" height="75" width="80">';
				 } else {
				 
				}
			  }
			} 	
			
			function disableFields(){
				//document.getElementById("activityTask").disabled 		= true;
				//document.getElementById("respirationTask").disabled 	= true;
				//document.getElementById("circulationTask").disabled 	= true;
				//document.getElementById("consciousnessTask").disabled	= true;
				//document.getElementById("o2SatTask").disabled			= true;
				$("#activityTask option[value='"+document.getElementById("activityTask").value+"']").attr("selected",true);
				$("#activityTask option[value!='"+document.getElementById("activityTask").value+"']").attr("disabled","disabled");
				$("#respirationTask option[value='"+document.getElementById("respirationTask").value+"']").attr("selected",true);
				$("#respirationTask option[value!='"+document.getElementById("respirationTask").value+"']").attr("disabled","disabled");
				$("#circulationTask option[value='"+document.getElementById("circulationTask").value+"']").attr("selected",true);
				$("#circulationTask option[value!='"+document.getElementById("circulationTask").value+"']").attr("disabled","disabled");
				$("#consciousnessTask option[value='"+document.getElementById("consciousnessTask").value+"']").attr("selected",true);
				$("#consciousnessTask option[value!='"+document.getElementById("consciousnessTask").value+"']").attr("disabled","disabled");
				$("#o2SatTask option[value='"+document.getElementById("o2SatTask").value+"']").attr("selected",true);
				$("#o2SatTask option[value!='"+document.getElementById("o2SatTask").value+"']").attr("disabled","disabled");
				document.getElementById("activityScore").readOnly 		= true;
				document.getElementById("respirationScore").readOnly 	= true;
				document.getElementById("circulationScore").readOnly 	= true;
				document.getElementById("consciousnessScore").readOnly 	= true;
				document.getElementById("o2SatScore").readOnly 			= true;
				document.getElementById("totalScore").readOnly 			= true;
			}
			
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				//document.getElementById('generatedBy').value='<%=request.getParameter("generatedBy")%>';
			//	document.getElementById('generatedDate').value='<%=request.getParameter("date")%>';
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						alert('<%=status%>');
						/*jQuery.blockUI( { 
							theme:     true, 
							title:    'Aldrete Score', 
							message:  '<%=status%>', 
							timeout:   2000 
						});*/
						self.close();
					//	window.opener.location.reload();
						
				<%	}	%>
				loadValues();
			});
			
			function closeForm(){
			//	window.opener.location.reload();
				self.close();
			}
			function printForm(){
				var queryString 	= 	"";	
				var receiptNo		=	"";
				MM_openBrWindow('otNotesPrint.jsp','','width=750,height=900');
			}
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			function getScore(id,note,hidField){
				var e = document.getElementById(id);
				var val = e.options[e.selectedIndex].value;
				var val1 = e.options[e.selectedIndex].text;
				document.getElementById(note).value	=	val;
				document.getElementById(hidField).value	=	val1;
				
				var s1=0,s2=0,s3=0,s4=0,s5=0;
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
				document.getElementById("totalScore").value	=	parseInt(s1)+parseInt(s2)+parseInt(s3)+parseInt(s4)+parseInt(s5);
				
			}
			function set(target){
				document.saveForm.dispatch.value=target;
				var flag = $("#saveForm").validationEngine('validate');								
				if(flag){
					//document.getElementById("add").disabled		=	true;
				    //document.getElementById("add1").disabled	=	true;		
					$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
		 	    }, 6000);
				}	
			}  
			
			function signOff1(target){
				document.getElementById("signOff").value	=	"1";
				set(target);
			}
			
			
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3 id="titletxt1">Aldrete Score</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="otNurseWorkListAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td> 
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
									<tr>
										<td width="10%">Patient Name</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
										<td width="10%">Encounter ID</td>
										<td width="20%">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="visit" name="visit" value=""></label></strong></td>
										<td width="20%" rowspan="5" align="right"><div id="pic"><img id="photoCard" width="80" height="80"></div></td>
									</tr>
									<tr>
										<td>Age</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
										<td>Gender </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
										<td>OT Scheduling Id</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="doctor" name="doctor" value=""></label></strong></td>
									</tr>
									<tr>
										<td>Speciality </td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="speciality" name="speciality" value=""></label></strong></td>
										<td>Attending Doctor</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="attendingDoctor" name="attendingDoctor" value=""></label></strong></td>
										<td>Admitting Doctor</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="admittingDoctor" name="attendingDoctor" value=""></label></strong></td>
									</tr>
									<tr>
										<td>Admission Date</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="admissionDate" name="admissionDate" value=""></label></strong></td>
										<td>Discharge Date</td>
										<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="dischargeDate" name="dischargeDate" value=""></label></strong></td>
										<td align="left" width="12%">Nursing Station/Bed </td>
										<td align="left">:&nbsp;&nbsp;<strong><label id="nurseStation" name="nurseStation" value=""></label>/<label id="room" name="room" value=""></label></strong></td>
									</tr>
								</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table >
					<table width="100%" border="1">
						<tr class="hder" >
							<th>Measures</th>
							<th>Task</th>
							<th>Past Recovery</th>
						</tr>
						<tr>
							<td>Activity <span class="mandatory">*</span></td>
							<td>
								<select name="activityTask" id="activityTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'activityScore','activity')">	
									<option  value="">Select</option>
									<option  value="2">Able to move 4 extremities voluntarily or on command</option>
									<option  value="1">Able to move 2 extremities voluntarily or on command</option>
									<option  value="0">Unable to move extremities voluntarily or on command</option>
								</select>
							</td>
							<td>
								<input type="text" id="activityScore" name="activityScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Respiration <span class="mandatory">*</span></td>
							<td>
								<select name="respirationTask" id="respirationTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'respirationScore','respiration')">	
									<option  value="">Select</option>
									<option  value="2">Able to breath deeply and cough freely</option>
									<option  value="1">Dyspnea,shallow or limited breathing</option>
									<option  value="0">apnoea</option>
								</select>
							</td>
							<td>
								<input type="text" id="respirationScore" name="respirationScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Circulation <span class="mandatory">*</span></td>
							<td>
								<select name="circulationTask" id="circulationTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'circulationScore','circulation')">	
									<option  value="">Select</option>
									<option  value="2">Blood Pressure within 20mm Hg of PreOprative Level</option>
									<option  value="1">Blood Pressure within 20-50mm Hg of PrePprative Level</option>
									<option  value="0">Blood Pressure +50mm Hg of PreOprative Level</option>
								</select>
							</td>
							<td>
								<input type="text" id="circulationScore" name="circulationScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>Consciousness <span class="mandatory">*</span></td>
							<td>
								<select name="consciousnessTask" id="consciousnessTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'consciousnessScore','consciousness')">	
									<option  value="">Select</option>
									<option  value="2">Fully awake</option>
									<option  value="1">Arousable on calling</option>
									<option  value="0">Unresponsive</option>
								</select>
							</td>
							<td>
								<input type="text" id="consciousnessScore" name="consciousnessScore" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr>
							<td>02 Saturation <span class="mandatory">*</span></td>
							<td>
								<select name="o2SatTask" id="o2SatTask" class="input_field_mdropdown validate[required]" onchange="getScore(this.id,'o2SatScore','o2Sat')">	
									<option  value="">Select</option>
									<option  value="2">saturation > 92%</option>
									<option  value="1">Needs oxygen to maintain Saturation > 90%</option>
									<option  value="0">Saturation > 90% with oxygen</option>
								</select>
							</td>
							<td>
								<input type="text" id="o2SatScore" name="o2SatScore" class="input_field_medium" readOnly />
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
				<%			if(request.getAttribute("buttonText")!=null && request.getAttribute("buttonText").equals("close")){ %>
								<input name="print" type="button" value="Print" id="print" onclick="printForm()"/>
								<input name="close" type="button" value="Close" id="close" onclick="closeForm()"/>
				<%			}else {	%>
								<input name="add" type="submit" id="add" value="Record" class="addPointerEvents" onclick="set('saveAldreteScore');"/>
								<input name="add1" type="submit" id="add1" value="Sign Off" class="addPointerEvents" onclick="signOff1('saveAldreteScore');"/>
				<%			}  %>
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
							</th>
						</tr>
					</table>
				</form>
			</div>
	    </div>
	</body>
	
</html>
