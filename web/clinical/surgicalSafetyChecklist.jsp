<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.SurgerySafetyChecklistTbl" %>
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
<jsp:useBean id="surBean" class="com.cgsl.neura.bean.SurgerySafetyChecklistTbl" scope="page" /> 
	<head>
	    <style>
	 	.pointerEvents{
			pointer-events:none !important;
			}
		</style>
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
			
			function set(target) {
				document.saveForm.dispatch.value					=	target;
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
					surBean 	=	(SurgerySafetyChecklistTbl) request.getAttribute("formBean");
					if(surBean.getOtWorklistTbl()!=null && surBean.getOtWorklistTbl().getOtWorklistId()!=null){ %>
						document.getElementById("otWorklistId").value			=	'<%= surBean.getOtWorklistTbl().getOtWorklistId()%>';
				<%	}if(surBean.getPatientConfirmed()!=null){ %>
						$("select[name='patConfirm'] option[value='<%=surBean.getPatientConfirmed()%>']").attr("selected", true);
				<%	}if(surBean.getSiteMarked()!=null ){ %>
						$("select[name='siteMark'] option[value='<%=surBean.getSiteMarked()%>']").attr("selected", true);
				<%	}if(surBean.getAnesMachineMedChk()!=null ){ %>
						$("select[name='machineCheck'] option[value='<%=surBean.getAnesMachineMedChk()%>']").attr("selected", true);
				<%	}if(surBean.getIsPulseOximeter()!=null ){ %>
						$("select[name='pulse'] option[value='<%=surBean.getIsPulseOximeter()%>']").attr("selected", true);
				<%	}if(surBean.getKnownPatientAllergy()!=null ){ %>
						$("select[name='allergy'] option[value='<%=surBean.getKnownPatientAllergy()%>']").attr("selected", true);
				<%	}if(surBean.getAirwayRisk()!=null ){ %>
						$("select[name='airway'] option[value='<%=surBean.getAirwayRisk()%>']").attr("selected", true);
				<%	}if(surBean.getSkinIncisionTeamIntro()!=null ){ %>
						$("select[name='teamCnfrm'] option[value='<%=surBean.getSkinIncisionTeamIntro()%>']").attr("selected", true);
				<%	}if(surBean.getSkinIncisionPatConfirm()!=null ){ %>
						$("select[name='patCnfrm'] option[value='<%=surBean.getSkinIncisionPatConfirm()%>']").attr("selected", true);
				<%	}if(surBean.getAntibioticProphylaxisGiven()!=null ){ %>
						$("select[name='antibiotic'] option[value='<%=surBean.getAntibioticProphylaxisGiven()%>']").attr("selected", true);
				
				<%	}if(surBean.getAnesRemarks()!=null){ 
						String comment="";
						comment=surBean.getAnesRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note = "<%=comment%>";
						while(note.indexOf('<br/>') != -1|| note.indexOf('<br>') != -1) {
							note = note.replace('<br/>', '\n');
						}
						document.getElementById("remarks").value				=	note;
				<%	}if(surBean.getSkinIncisionRemarks()!=null){  
						String comment="";
						comment=surBean.getSkinIncisionRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note1 = "<%=comment%>";
						while(note1.indexOf('<br/>') != -1|| note1.indexOf('<br>') != -1) {
							note1 = note1.replace('<br/>', '\n');
						}
						document.getElementById("remarks1").value				=	note1;
				<%	}if(surBean.getCriticalRoutineSteps()!=null ){ %>
						document.getElementById("criticalStep").value			=	'<%=surBean.getCriticalRoutineSteps()%>';
				<%	}if(surBean.getCauseTimeTaken()!=null ){ %>
						document.getElementById("time").value					=	'<%=surBean.getCauseTimeTaken()%>';
				<%	}if(surBean.getAnticipatedBloodLoss()!=null ){ %>
						document.getElementById("bloodLoss").value				=	'<%=surBean.getAnticipatedBloodLoss()%>';
				<%	}if(surBean.getPatientSpecificConcerns()!=null ){ %>
						document.getElementById("patConcerns").value			=	'<%=surBean.getPatientSpecificConcerns()%>';
				<%	}if(surBean.getKeyConcernsRecovMgmnt()!=null){  
						String comment="";
						comment=surBean.getKeyConcernsRecovMgmnt().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note2 = "<%=comment%>";
						while(note2.indexOf('<br/>') != -1 || note2.indexOf('<br>') != -1) {
							note2 = note2.replace('<br/>', '\n');
						}
						document.getElementById("recoveryConcern").value		=	note2;
				<%	}if(surBean.getOrRemarks()!=null){  
						String comment="";
						comment=surBean.getOrRemarks().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note3 = "<%=comment%>";
						while(note3.indexOf('<br/>') != -1 || note3.indexOf('<br>') != -1) {
							note3 = note3.replace('<br/>', '\n');
						}
						document.getElementById("remarks2").value				=	note3;
				<%	}if(surBean.getGeneratedBy()!=null){  %>
						document.getElementById("generatedBy").value	=	'<%=surBean.getGeneratedBy()%>';
				<%	}if(surBean.getGeneratedDate()!=null) {	%>
						document.getElementById("generatedDate").value	=	'<%=sdfDate1.format(surBean.getGeneratedDate())%>';
				<%	}
					if(surBean.getSterilityConfirmed()!=null && surBean.getSterilityConfirmed().equals("1")) {	%>
						document.getElementById("sterility").click();	
				<%	} if(surBean.getEquipmentIssues()!=null && surBean.getEquipmentIssues().equals("1")) {	%>
						document.getElementById("equipIssue").click();	
				<%	} if(surBean.getEssentialMappingDisplayed()!=null && surBean.getEssentialMappingDisplayed().equals("1")) {	%>
						document.getElementById("imgDisp").click();	
				<%	} if(surBean.getProcedureName()!=null && surBean.getProcedureName().equals("1")) {	%>
						document.getElementById("name").click();	
				<%	} if(surBean.getCountsInstruments()!=null && surBean.getCountsInstruments().equals("1")) {	%>
						document.getElementById("count").click();	
				<%	} if(surBean.getSpecimenLabelling()!=null && surBean.getSpecimenLabelling().equals("1")) {	%>
						document.getElementById("specLabel").click();	
				<%	} if(surBean.getEquipmentPrblmsAddressed()!=null && surBean.getEquipmentPrblmsAddressed().equals("1")) {	%>
						document.getElementById("equiProblm").click();	
				<%	}if(surBean.getSignOff()!=null && surBean.getSignOff().equals("1")){%>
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
				//document.getElementById("patConfirm").readOnly	=true;
				//document.getElementById("siteMark").readOnly	=true;						
				//document.getElementById("machineCheck").readOnly=true;						
				//document.getElementById("pulse").readOnly		=true;						
				//document.getElementById("allergy").readOnly		=true;						
				//document.getElementById("airway").readOnly		=true;						
				//document.getElementById("teamCnfrm").readOnly	=true;						
				//document.getElementById("patCnfrm").readOnly	=true;						
				//document.getElementById("antibiotic").readOnly	=true;	
				$("#patConfirm option[value='"+document.getElementById("patConfirm").value+"']").attr("selected",true);
				$("#patConfirm option[value!='"+document.getElementById("patConfirm").value+"']").attr("disabled","disabled");
				$("#siteMark option[value='"+document.getElementById("siteMark").value+"']").attr("selected",true);
				$("#siteMark option[value!='"+document.getElementById("siteMark").value+"']").attr("disabled","disabled");
				$("#machineCheck option[value='"+document.getElementById("machineCheck").value+"']").attr("selected",true);
				$("#machineCheck option[value!='"+document.getElementById("machineCheck").value+"']").attr("disabled","disabled");
				$("#pulse option[value='"+document.getElementById("pulse").value+"']").attr("selected",true);
				$("#pulse option[value!='"+document.getElementById("pulse").value+"']").attr("disabled","disabled");
				$("#allergy option[value='"+document.getElementById("allergy").value+"']").attr("selected",true);
				$("#allergy option[value!='"+document.getElementById("allergy").value+"']").attr("disabled","disabled");
				$("#airway option[value='"+document.getElementById("airway").value+"']").attr("selected",true);
				$("#airway option[value!='"+document.getElementById("airway").value+"']").attr("disabled","disabled");
				$("#teamCnfrm option[value='"+document.getElementById("teamCnfrm").value+"']").attr("selected",true);
				$("#teamCnfrm option[value!='"+document.getElementById("teamCnfrm").value+"']").attr("disabled","disabled");
				$("#patCnfrm option[value='"+document.getElementById("patCnfrm").value+"']").attr("selected",true);
				$("#patCnfrm option[value!='"+document.getElementById("patCnfrm").value+"']").attr("disabled","disabled");
				$("#antibiotic option[value='"+document.getElementById("antibiotic").value+"']").attr("selected",true);
				$("#antibiotic option[value!='"+document.getElementById("antibiotic").value+"']").attr("disabled","disabled");
					
				document.getElementById("remarks").readOnly		=true;						
				document.getElementById("remarks1").readOnly	=true;						
				document.getElementById("criticalStep").readOnly=true;					
				document.getElementById("time").readOnly		=true;						
				document.getElementById("bloodLoss").readOnly	=true;					
				document.getElementById("patConcerns").readOnly	=true;				
				document.getElementById("recoveryConcern").readOnly=true;			
				document.getElementById("remarks2").readOnly	=true;
				document.getElementById("sterility").readOnly	=true;
				document.getElementById("equipIssue").readOnly	=true;
				document.getElementById("imgDisp").readOnly		=true;
				document.getElementById("name").readOnly		=true;
				document.getElementById("count").readOnly		=true;
				document.getElementById("specLabel").readOnly	=true;
				document.getElementById("equiProblm").readOnly	=true;
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					alert('<%=status%>');
					/*jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Surgical Safety CheckList', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });*/
					self.close();
				//	window.opener.location.reload();
					
			<%	} 	%>	
				loadValues();
			});
			
			function closeForm(){
			//	window.opener.location.reload();
				self.close();
			}
			function printForm(){
				var url='otNotesPrint.jsp';
				var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:700; dialogHeight:650;dialogLeft:150px; dialogTop:70px;');
			}
			
			
			
			
			/* function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			} */
			
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper1">
				<div style="" id="titletxt">
				   <h3 id="titletxt1">Surgical Safety CheckList</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="otNurseWorkListAction.do" method="post">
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
					</table>
					<table width="100%" border="0">
						
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>Before Induction of Anaesthesia</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Has the patient confirmed his/her identity,site,procedure and consent? <span class="mandatory">*</span></td>
							<td width="50%">
								<select id="patConfirm" name="patConfirm" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Is the site marked? <span class="mandatory">*</span></td>
							<td width="50%">
								<select id="siteMark" name="siteMark" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Is the anaesthesia machine and medication check complete? <span class="mandatory">*</span></td>
							<td width="50%">
								<select id="machineCheck" name="machineCheck" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Is the Pulse Oximeter on the patient and functioning? <span class="mandatory">*</span></td>
							<td width="50%">
								<select id="pulse" name="pulse" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Does the patient have Known Allergy? <span class="mandatory">*</span></td>
							<td width="50%">
								<select id="allergy" name="allergy" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Difficult airway or aspiration risk? <span class="mandatory">*</span></td>
							<td width="50%">
								<select id="airway" name="airway" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr>
							<td  width="50%" align="right">Remarks</td>
							<td>
								<textarea name="remarks" id="remarks" class="input_field_medium" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>Before Skin Incision</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Confirmed all team members have introduced themselves by name and role. <span class="mandatory">*</span></td>
							<td width="50%">
								<select id="teamCnfrm" name="teamCnfrm" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Confirmed the patients name, procedure and where the incision will be made. <span class="mandatory">*</span></td>
							<td width="50%">
								<select id="patCnfrm" name="patCnfrm" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Has antibiotic prophylaxis been given within the last 60min? <span class="mandatory">*</span></td>
							<td width="50%">
								<select id="antibiotic" name="antibiotic" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
									<option value="Yes">Yes</option>
									<option value="No">No</option>
								</select>
							</td>
						</tr>
						<tr>
							<td  width="50%" align="right">Remarks</td>
							<td>
								<textarea name="remarks1" id="remarks1" class="input_field_medium" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>Anticipated Critical Events </legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>1. To Surgeon:</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">What are the critical or non-routine steps?</td>
							<td width="50%">
								<input type="text" name="criticalStep" id="criticalStep"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">How long will the cause take?</td>
							<td width="50%">
								<input type="text" name="time" id="time"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">What is the anticipated blood loss?</td>
							<td width="50%">
								<input type="text" name="bloodLoss" id="bloodLoss"/>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>2. To Anaesthetist:</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Are there any patient-specific concerns?</td>
							<td width="50%">
								<input type="text" name="patConcerns" id="patConcerns"/>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>3. To Nursing Team:</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Has sterility (including indicator results) been confirmed?</td>
							<td width="50%">
								<input type="checkbox" name="sterility" id="sterility"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Are there equipment issues or any concerns?</td>
							<td width="50%">
								<input type="checkbox" name="equipIssue" id="equipIssue"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Is essential imaging displayed?</td>
							<td width="50%">
								<input type="checkbox" name="imgDisp" id="imgDisp"/>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>Before patient leaves Operating Room</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>Nurses verbally confirms:</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">The name of the procedure</td>
							<td width="50%">
								<input type="checkbox" name="name" id="name"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Completion of instrument, sponge and needle counts</td>
							<td width="50%">
								<input type="checkbox" name="count" id="count"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Specimen labelling (read specimen labels aloud,including patient name)</td>
							<td width="50%">
								<input type="checkbox" name="specLabel" id="specLabel"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Whether there are any equipment problems to be addressed</td>
							<td width="50%">
								<input type="checkbox" name="equiProblm" id="equiProblm"/>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<fieldset class="step">
									<legend>To Surgeon, Anaesthetist and Nurses:</legend>
								</fieldset>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">What are the key concerns for recovery and management of this patient?</td>
							<td width="50%">
								<textarea name="recoveryConcern" id="recoveryConcern" class="input_field_medium" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						<tr>
							<td align="right" width="50%">Remarks</td>
							<td width="50%">
								<textarea name="remarks2" id="remarks2" class="input_field_medium" style="overflow:auto" maxlength="1000" rows="3" cols="30"></textarea>
							</td>
						</tr>
						
						
						
						<tr>
							<th align="right" colspan="5">
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("close")) {	%>
										<input name="print" type="button" value="Print" id="print" onclick="printForm()"/>
										<input name="close" type="button" value="Close" id="close" onclick="closeForm()"/>
				<%					}
								} else {	%>
									<input type="submit" id="add" name="add" value="Record" class="addPointerEvents" onclick="set('saveSurgicalSafetyCheckList')" />
									<input name="add1" type="submit" id="add1" value="Sign Off" class="addPointerEvents" onclick="signOff1('saveSurgicalSafetyCheckList');"/>
				<% 				}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="signOff" id="signOff" value="0"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="otWorklistId" name="otWorklistId"/>
								<input type="hidden" name="generatedBy" id="generatedBy"/>
								<input type="hidden" name="generatedDate" id="generatedDate"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>