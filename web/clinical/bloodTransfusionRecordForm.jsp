<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.BldTransRecFrmOtTbl" %>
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
<jsp:useBean id="surBean" class="com.cgsl.neura.bean.BldTransRecFrmOtTbl" scope="page" /> 
	<head>
		<script language ="javaScript" src="js/timepicker.js"></script>
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/themes/base/jquery-ui.css" media="all"/>
        <link type="text/css" rel="stylesheet" href="grid/media/themes/smoothness/jquery-ui-1.7.2.custom.css" media="all"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">	
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		
		<script>
			window.moveTo(0,0); 
			window.resizeTo(screen.availWidth ,screen.availHeight);
			
			function set(target) {
				document.saveForm.dispatch.value					=	target;
			}
			
			function loadValues() {
				/* ----------------------------Patient Banner -----------------------------*/
			<%	if(request.getAttribute("otBean")!=null){
					otForm 	=	(OtWorklistTbl) request.getAttribute("otBean");
					if(otForm.getOtWorklistId()!=null){ %>
						document.getElementById("otWorklistId").value			=	'<%= otForm.getOtWorklistId()%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()!=null){	 %>
						document.getElementById("patientId").innerHTML		=	'<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()%>';
						var patientIdValue ='<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getPatientId()%>';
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
				<%	}
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getFirstName()!=null ){%>	
						document.getElementById("patName").innerHTML		=	'<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getFirstName()+"  "+otForm.getOtShedulingTbl().getPatientDetailsTbl().getLastName()%>';
				<%	}
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getDob()!=null){
						SimpleDateFormat sdfDate1 = new SimpleDateFormat("dd/MM/yyyy");
						SimpleDateFormat sdfDate2 = new SimpleDateFormat(util.getDateFormat());	%>		
						document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdfDate2.format(otForm.getOtShedulingTbl().getPatientDetailsTbl().getDob()))%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()!=null){%>
						document.getElementById("gender").innerHTML		=	'<%=otForm.getOtShedulingTbl().getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%	}	
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getEpisodeDetailsTbl()!=null && otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId()!=null){%>
						document.getElementById("visit").innerHTML		=	'<%=otForm.getOtShedulingTbl().getEpisodeDetailsTbl().getEpisodeId()%>';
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
						createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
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
					SimpleDateFormat sdf						=	new SimpleDateFormat("dd/MM/yyyy");
					surBean 	=	(BldTransRecFrmOtTbl) request.getAttribute("formBean");
					if(surBean.getBldTransRecFrmOtId()!=null){ %>
						document.getElementById("bldTransRecId").value			=	'<%= surBean.getBldTransRecFrmOtId()%>';
				<%	}
					if(surBean.getOtWorklistTbl()!=null && surBean.getOtWorklistTbl().getOtWorklistId()!=null){ %>
						document.getElementById("otWorklistId").value			=	'<%= surBean.getOtWorklistTbl().getOtWorklistId()%>';
				<%	}	
					if(surBean.getBloodBagNo()!=null ){	 %>
						document.getElementById("bloodBag").value		=	'<%=surBean.getBloodBagNo()%>';
						document.getElementById("bloodBag").readOnly = true;
				<%	}
					if(surBean.getBldgrpRdhType()!=null){%>	
						document.getElementById("blGrp").value		=	'<%=surBean.getBldgrpRdhType()%>';
						document.getElementById("blGrp").readOnly = true;
				<%	}
					if(surBean.getQtyBlood()!=null){	%>		
						document.getElementById("quantity").value		=	'<%=surBean.getQtyBlood()%>';
						document.getElementById("quantity").readOnly= true;
				<%	}	
					if(surBean.getInfusedVol()!=null){%>
						document.getElementById("volume").value		=	'<%=surBean.getInfusedVol()%>';
						document.getElementById("volume").readOnly = true;
				<%	}	
					if(surBean.getExpiryDate()!=null){%>
						document.getElementById("expDate").value		=	'<%=sdf.format(surBean.getExpiryDate())%>';
						$('#expDate').datepicker("destroy");
						document.getElementById("expDate").readOnly = true;
				<%	}
					if(surBean.getPreTransfusion()!=null){%>
						document.getElementById("preTransfusion").value		=	'<%=surBean.getPreTransfusion()%>';
						document.getElementById("preTransfusion").readOnly = true;
				<%	}
					if(surBean.getStartDate()!=null){%>
						document.getElementById("startDate").value		=	'<%=sdf.format(surBean.getStartDate())%>';
						$('#startDate').datepicker("destroy");
						document.getElementById("startDate").readOnly = true;
				<%	}
					if(surBean.getStartTime()!=null){%>
						var stTime = "<%=surBean.getStartTime()%>";
						var time   =  stTime.split(":");	 	 	
						document.getElementById("startHH").value = time[0];
						document.getElementById("startMM").value = time[1];
						document.getElementById("startHH").readOnly = true;
						document.getElementById("startMM").readOnly = true;
				<%	}
					if(surBean.getTemperature()!=null){%>
						document.getElementById("temp").value		=	'<%=surBean.getTemperature()%>';
						document.getElementById("temp").readOnly = true;
				<%	}
					if(surBean.getHr()!=null){%>
						document.getElementById("hr").value		=	'<%=surBean.getHr()%>';
						document.getElementById("hr").readOnly = true;
				<%	}
					if(surBean.getRr()!=null){%>
						document.getElementById("rr").value		=	'<%=surBean.getRr()%>';
						document.getElementById("rr").readOnly = true;
				<%	}
					if(surBean.getBpSbp()!=null){%>
						document.getElementById("bpSbp").value		=	'<%=surBean.getBpSbp()%>';
						document.getElementById("bpSbp").readOnly = true;
						document.getElementById("bpDbp").readOnly = true;
				<%	}
					if(surBean.getBpDbp()!=null){%>
						document.getElementById("bpDbp").value		=	'<%=surBean.getBpDbp()%>';
						document.getElementById("bpDbp").readOnly = true;
						document.getElementById("bpSbp").readOnly = true;
				<%	}
					if(surBean.getSpo2()!=null){%>
						document.getElementById("spO2").value		=	'<%=surBean.getSpo2()%>';
						document.getElementById("spO2").readOnly = true;
				<%	}
					if(surBean.getRemarks()!=null){%>
						document.getElementById("remarks").value		=	'<%=surBean.getRemarks()%>';
						document.getElementById("remarks").readOnly = true;
				<%	}
					if(surBean.getSymptomTime()!=null){%>
						document.getElementById("time").value		=	'<%=surBean.getSymptomTime()%>';
						document.getElementById("time").readOnly = true;
				<%	}
					if(surBean.getSymptomsSigns()!=null){%>
						$("#signsSymp option[value='<%=surBean.getSymptomsSigns()%>']").attr("selected","selected");
						$("#signsSymp option[value!='<%=surBean.getSymptomsSigns()%>']").attr("disabled","disabled");
				<%	}
					if(surBean.getSymptomRemarks()!=null){%>
						document.getElementById("signRemarks").value		=	'<%=surBean.getSymptomRemarks()%>';
						document.getElementById("signRemarks").readOnly = true;
				<%	}
					if(surBean.getDateCompletion()!=null){%>
						document.getElementById("endDate").value		=	'<%=sdf.format(surBean.getDateCompletion())%>';
						$('#endDate').datepicker("destroy");
						document.getElementById("endDate").readOnly = true;
				<%	}
					if(surBean.getTimeCompeltion()!=null){%>
						var stTime1 = "<%=surBean.getTimeCompeltion()%>";
						var time1   =  stTime1.split(":");	
						document.getElementById("endHH").value		=	time1[0];
						document.getElementById("endMM").value		=	time1[1];
						document.getElementById("endHH").readOnly = true;
						document.getElementById("endMM").readOnly = true;
				<%	}
					if(surBean.getFinalRemarks()!=null){
						String comment="";
						comment=surBean.getFinalRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note = "<%=comment%>";
						while(note.indexOf('<br/>') != -1 ||note.indexOf('<br>') != -1) {
							note = note.replace('<br/>', '\n');
						}
						document.getElementById("endRemarks").value		=	note;
						document.getElementById("endRemarks").readOnly = true;
				<%	}
					if(surBean.getStaffNurseName()!=null){%>
						document.getElementById("nurseName").value		=	'<%=surBean.getStaffNurseName()%>';
						document.getElementById("nurseName").readOnly = true;
				<%	}
					if(surBean.getDoctorsName()!=null){%>
						document.getElementById("docName").value		=	'<%=surBean.getDoctorsName()%>';
						document.getElementById("docName").readOnly = true;
				<%	}
				}	%>	
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					alert('<%=status%>');
					/*jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Blood Transfusion Form', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });*/
					self.close();
					window.opener.location.reload();
					
			<%	} 	%>	
				loadValues();
			});
			
			$(function() {
				$('#expDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
			   });
			   $('#startDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
			   });
			   $('#endDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
			   });
			});
			
			function removeSaveValidations() {
				$('#endDate').removeClass('validate[required,custom[custdate]]');
				$('#endHH').removeClass('validate[required,custom[onlyNumbers,minSize[2], maxSize[2]]]');
				$('#endMM').removeClass('validate[required,custom[onlyNumbers,minSize[2], maxSize[2]]]');
				$('#endRemarks').removeClass('validate[required]');
			}
			
			function addUpdateValidations() {
				var formStatus = $('#saveForm').validationEngine('validate');
				if(formStatus){
					$('#endDate').addClass('validate[required,custom[custdate]]');
					$('#endHH').addClass('validate[required,custom[onlyNumbers,minSize[2], maxSize[2]]]');
					$('#endMM').addClass('validate[required,custom[onlyNumbers,minSize[2], maxSize[2]]]');
					$('#endRemarks').addClass('validate[required]');
				}
			}
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper1">
				<div style="" id="titletxt">
				   <h3>Blood Transfusion Record Form</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="otNurseWorkListAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td> 
								<div id="patientBanner" class="patientBanner">
									<table width="100%" border="0" cellspacing="0" cellpadding="0" class="ptBannerTxtClr">
										<tr>
											<td width="15%">Patient Name</td>
											<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
											<td width="15%">Patient ID</td>
											<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
											<td width="20%" rowspan="5" align="right"><div id="pic"><img id="photoCard" width="80" height="80"></div></td>
										</tr>
										<tr>
											<td>Age</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="years" name="years" value=""></label></strong></td>
											<td>Encounter ID</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="visit" name="visit" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Gender </td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="gender" name="gender" value=""></label></strong></td>
											<td>OT Scheduling Id</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="doctor" name="doctor" value=""></label></strong></td>
										</tr>
										<tr>
											<td>Nursing Station </td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="nurseStation" name="nurseStation" value=""></label></strong></td>
											<td>Bed No:</td>
											<td align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="room" name="room" value=""></label></strong></td>
										</tr>
									</table>
								</div>
								<div id="patientbannerRight" class="patientbannerRight"></div>
							</td>
						</tr>
					</table >
					<table width="100%" border="0">
						<tr>
							<td align="right" width="50%">Blood Bag No <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" name="bloodBag" id="bloodBag" class="input_field_medium validate[required]"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Bl. Grp & Rh(D) Type <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" name="blGrp" id="blGrp" class="input_field_medium validate[required]"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Quantity Of Blood <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" name="quantity" id="quantity" class="input_field_medium validate[required]"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Volume To Be Infused <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" name="volume" id="volume" class="input_field_medium validate[required]"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Expiry Date/Time <span class="mandatory">*</span></td>
							<td width="50%">
								<input  type="text" id="expDate" name="expDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" />  
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Pre-Transfusion <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" name="preTransfusion" id="preTransfusion" class="input_field_medium validate[required]"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Start Date/Time <span class="mandatory">*</span></td>
							<td width="50%">
								<input  type="text" id="startDate" name="startDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" />/ 
								<input type="text" name="startHH" id="startHH" size="2" maxlength="2"  class="input_field_medium validate[required,custom[onlyNumbers,minSize[2], maxSize[2]]]"/>:
								<input type="text" name="startMM" id="startMM" size="2" maxlength="2"  class="input_field_medium validate[required,custom[onlyNumbers,minSize[2], maxSize[2]]]"/>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>Vitals</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Temp <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" name="temp" id="temp" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[3]]"/>Degree Celsius	
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">HR <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" name="hr" id="hr" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[3]]"/>beats / Min
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">RR <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" name="rr" id="rr" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[3]]"/>breaths / Min
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">BP <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" name="bpSbp" id="bpSbp" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[7]]"/>/
								<input type="text" name="bpDbp" id="bpDbp" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[7]]"/>mmHg
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">SpO2 <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" name="spO2" id="spO2" class="input_field_medium validate[required,custom[onlyNumbers],minSize[1],maxSize[3]]"/>%
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Remarks <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" name="remarks" id="remarks" class="input_field_medium validate[required]"/>
							</td>
						</tr>
						
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>Record of Signs & Symptom of Transfusion Reaction</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Time(in min)</td>
							<td width="50%">
								<input type="text" id="time" name="time" class="input_field_medium validate[custom[onlyNumbers],minSize[1],maxSize[3]]" />
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Signs & Symptoms</td>
							<td width="50%">
								<select id="signsSymp" name="signsSymp" class="input_field_mdropdown ">
									<option value="">Select</option>
									<option value="Urticaria">Urticaria</option>
									<option value="Itching">Itching</option>
									<option value="Increase of pulse">Increase of pulse</option>
									<option value="Chills">Chills</option>
									<option value="Elevated Temp">Elevated Temp</option>
									<option value="Flushing">Flushing</option>
									<option value="Muscle Ache">Muscle Ache</option>
									<option value="Chest Pain">Chest Pain</option>
									<option value="Back Pain">Back Pain</option>
									<option value="Dark or red Urine">Dark or red Urine</option>
									<option value="Decreased Urine">Decreased Urine</option>
									<option value="Petichae">Petichae</option>
									<option value="Failure to clot">Failure to clot</option>
									<option value="Pain at infusion site">Pain at infusion site</option>
									<option value="Nausea">Nausea</option>
									<option value="Severe Headache">Severe Headache</option>
									<option value="Hypotension">Hypotension</option>
									<option value="Dyspnea">Dyspnea</option>
									<option value="Cyanosis">Cyanosis</option>
									<option value="Cough">Cough</option>
									<option value="Vomiting">Vomiting</option>
									<option value="Diarrhoea">Diarrhoea</option>
									<option value="Shock">Shock</option>
									<option value="Abdominal Cramps">Abdominal Cramps</option>
									<option value="Others">Others</option>
								</select>	
							</td>
						</tr>
						<tr>
							<td  width="50%" align="right">Remarks <span class="mandatory">*</span></td>
							<td>
								<input type="text" name="signRemarks" id="signRemarks" class="input_field_medium validate[required]"></input>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Date/Time Completion <span class="mandatory">*</span></td>
							<td width="50%">
								<input  type="text" id="endDate" name="endDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" />/ 
								<input type="text" name="endHH" id="endHH" size="2" maxlength="2"  class="input_field_medium validate[required,custom[onlyNumbers,minSize[2], maxSize[2]]]"/>:
								<input type="text" name="endMM" id="endMM" size="2" maxlength="2" class="input_field_medium validate[required,custom[onlyNumbers,minSize[2], maxSize[2]]]"/>
							</td>
						</tr>
						<tr>
							<td  width="50%" align="right">Remarks <span class="mandatory">*</span></td>
							<td>
								<textarea name="endRemarks" id="endRemarks" class="input_field_medium validate[required]" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Staff Nurse Name <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" id="nurseName" name="nurseName" class="input_field_medium validate[required]" />
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Doctors Name <span class="mandatory">*</span></td>
							<td width="50%">
								<input type="text" id="docName" name="docName" class="input_field_medium validate[required]" />
							</td>
						</tr>
						
						<tr>
							<th align="right" colspan="5">
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="removeSaveValidations();set('updateBloodTransfusionForm')" />
				<%					}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="addUpdateValidations(),set('saveBloodTransfusionForm')" />
				<% 				}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="otWorklistId" name="otWorklistId"/>
								<input type="hidden" id="bldTransRecId" name="bldTransRecId"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>