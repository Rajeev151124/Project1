<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.PreOpNurNotesOtTbl" %>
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
<jsp:useBean id="surBean" class="com.cgsl.neura.bean.PreOpNurNotesOtTbl" scope="page" /> 

    <head>	
	   <style>
	 	.pointerEvents{
			pointer-events:none !important;
			}
			#patientBannerTable{
					color:#000;
					background:#f3acac;
				}
		</style>
		<script src="js/aw.js" type="text/javascript"></script>
		<link href="css/aw.css" rel="stylesheet">
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>	
		<script type="text/javascript" src="js/cgslJquery.js" ></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			window.moveTo(0,0); 
			window.resizeTo(screen.availWidth ,screen.availHeight);
			
			<%
				Date now = new Date();
				SimpleDateFormat hourFormat = new SimpleDateFormat("HH");
				SimpleDateFormat minuteFormat = new SimpleDateFormat("mm");
				String currentHour = hourFormat.format(now);
				String currentMinute = minuteFormat.format(now);
			%>
			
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
					if(otForm.getOtShedulingTbl()!=null && otForm.getOtShedulingTbl().getPatientDetailsTbl()!=null ){%>	
						document.getElementById("patName").innerHTML		=	'<%=util.getPatientFullName(otForm.getOtShedulingTbl().getPatientDetailsTbl())%>';
						updatePatientName(document.getElementById('patName').innerHTML,'patName',30);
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
						updatePatientName(document.getElementById('doctor').innerHTML,'doctor',30);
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
					surBean 	=	(PreOpNurNotesOtTbl) request.getAttribute("formBean");
					if(surBean.getOtWorklistTbl()!=null && surBean.getOtWorklistTbl().getOtWorklistId()!=null){ %>
						document.getElementById("otWorklistId").value			=	'<%= surBean.getOtWorklistTbl().getOtWorklistId()%>';
				<%	}	
					if(surBean.getHeartRate()!=null ){	 %>
						document.getElementById("heartRate").value		=	'<%=surBean.getHeartRate()%>';
				<%	}
					if(surBean.getSpo2()!=null){%>	
						document.getElementById("spo2").value		=	'<%=surBean.getSpo2()%>';
				<%	}
					if(surBean.getRespiratoryRate()!=null){%>
						document.getElementById("respiration").value		=	'<%=surBean.getRespiratoryRate()%>';
				<%	}	
					if(surBean.getBpSbp()!=null){%>
						document.getElementById("bloodPressureSBP").value		=	'<%=surBean.getBpSbp()%>';
				<%	}
					if(surBean.getBpDbp()!=null){%>
						document.getElementById("bloodPressureDBP").value		=	'<%=surBean.getBpDbp()%>';
				<%	}
					if(surBean.getTemperatureCel()!=null){%>
						document.getElementById("temperatureC").value		=	'<%=surBean.getTemperatureCel()%>';
						celtofarenhiet();
				<%	}
					if(surBean.getComments()!=null){
						String comment="";
						comment=surBean.getComments().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");	%>
						var note = "<%=comment%>";
						while(note.indexOf('<br/>') != -1 || note.indexOf('<br>') != -1) {
							note = note.replace('<br/>', '\n');
						}
						document.getElementById("comments").value = note;
				<%	}
					if(surBean.getVitalHours()!=null){%>
						var time	=	'<%=surBean.getVitalHours()%>';
						if(time<10){
							time	=	"0"+time;
						}
						$("select[name='hh'] option[value='"+time+"']").attr("selected", true);
				<%	}
					if(surBean.getVitalMins()!=null){%>
						var time1	=	'<%=surBean.getVitalMins()%>';
						if(time1<10){
							time1	=	"0"+time1;
						}
						$("select[name='mm'] option[value='"+time1+"']").attr("selected", true);
				<%	}
					if(surBean.getGeneratedDate()!=null){
						SimpleDateFormat sdf2 = new SimpleDateFormat("dd/MM/yyyy");%>
						document.getElementById("date").value		=	'<%=sdf2.format(surBean.getGeneratedDate())%>';
				<%	}if(surBean.getGeneratedBy()!=null){  %>
						document.getElementById("generatedBy").value	=	'<%=surBean.getGeneratedBy()%>';
				<%	}if(surBean.getGeneratedDate()!=null) {	%>
						document.getElementById("generatedDate").value	=	'<%=sdfDate1.format(surBean.getGeneratedDate())%>';
				<%	}
					if(surBean.getSignOff()!=null && surBean.getSignOff().equals("1")){%>
						disableFields();
				<%	}
				}	%>	
				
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
				document.getElementById("heartRate").readOnly = true;
				document.getElementById("spo2").readOnly = true;
				document.getElementById("respiration").readOnly = true;
				document.getElementById("bloodPressureSBP").readOnly = true;
				document.getElementById("bloodPressureDBP").readOnly = true;
				document.getElementById("temperatureC").readOnly = true;
				document.getElementById("temperatureF").readOnly = true;
				document.getElementById("comments").readOnly = true;
				//document.getElementById("hh").readOnly = true;
				//document.getElementById("mm").readOnly = true;
				$("#hh option[value='"+document.getElementById("hh").value+"']").attr("selected",true);
				$("#hh option[value!='"+document.getElementById("hh").value+"']").attr("disabled","disabled");
				$("#mm option[value='"+document.getElementById("mm").value+"']").attr("selected",true);
				$("#mm option[value!='"+document.getElementById("mm").value+"']").attr("disabled","disabled");
				document.getElementById("date").readOnly = true;
			}	
			
			$(document).ready(function(){
				$("#saveForm").validationEngine();
				//document.getElementById('generatedBy').value='<%=request.getParameter("generatedBy")%>';
				//document.getElementById('generatedDate').value='<%=request.getParameter("date")%>';
				<%	if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");  %>
						alert('<%=status%>');
						/*jQuery.blockUI( { 
							theme:     true, 
							title:    'Pre Operative Nursing Notes', 
							message:  '<%=status%>', 
							timeout:   2000 
						});*/
						self.close();
						
				<%	}	%>
				loadValues();
			});
			
			function fetchValidation(){
				$("#heartRate").removeClass("validate[custom[onlyNumbers],maxSize[3]]");
				//$("#pulse").removeClass("validate[custom[onlyNumbers],maxSize[3]]");
				$("#spo2").removeClass("validate[custom[onlyNumbers],maxSize[3]]");
				$("#respiration").removeClass("validate[custom[onlyNumbers],maxSize[2]]");
				$("#bloodPressureSBP").removeClass("validate[custom[onlyNumbers],maxSize[3]]");
				$("#temperatureC").removeClass("validate[custom[onlyNumbers],maxSize[3]]");
				$("#bloodPressureDBP").removeClass("validate[custom[onlyNumbers],maxSize[3]]");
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
		
			function GetValueFromChild(myValue){
				document.getElementById('patientId').value=myValue;
				document.getElementById('patientId').focus(); 
			}

			function celtofarenhiet() {
				var xx	=	document.getElementById("temperatureC").value*1.8+32;
				document.getElementById("temperatureF").value=Math.round(xx, 3);
			}
				
			function farenhiettocell() {
				var x=(document.getElementById("temperatureF").value-32)*5/9;
				document.getElementById("temperatureC").value=Math.round(x, 3);
			}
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
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			
			function updatePatientName(name,fieldName,charLength) {
     		   const patNameLabel = document.getElementById(fieldName);
      		   if (name.length > charLength) {
           	   patNameLabel.textContent = name.substring(0, charLength) + '...';
               patNameLabel.setAttribute('title', name);
               } else {
               patNameLabel.textContent = name;
               patNameLabel.setAttribute('title', name);
               }
            }

			
		</script>
	</head>
	<body>
		<div id="content">            
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3 id="titletxt1">Pre Operative Nursing Notes</h3>    
			</div>
			
			<form name="saveForm"  id="saveForm" action="otNurseWorkListAction.do" method="post"> 
				<table width="100%" border="0">
					<tr>
						<td> 
							<div id="patientBanner">
								<table width="100%" border="0" cellspacing="0" cellpadding="0" id="patientBannerTable">
									<tr>
										<td width="10%">Patient Name</td>
										<td width="25%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patName" name="patName" value=""></label></strong></td>
										<td width="10%">Patient ID</td>
										<td width="20%" align="left">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="patientId" name="patientId"value=""></label></strong></td>
										<td width="10%">Encounter ID</td>
										<td width="20%">:&nbsp;&nbsp;&nbsp;&nbsp;<strong><label id="visit" name="visit" value=""></label></strong></td>
										<td width="20%" rowspan="30" align="right"><div id="pic"><img id="photoCard" width="60" height="60"></div></td>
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
						</td>
					</tr>
				</table >
				<table width="100%" border="1">
					<tr>
						<td width="25%" align="right" >Date </td>
						<% 	Date d= new Date();
							SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
							String currDate=sdf1.format(d);%>
						<td ><input type="text" id="date" size="11" maxlength="3" name="date" value="<%=currDate%>"/></td>
						<td width="15%" align="right">Time</td>
						<td>
							<select name="hh" id="hh">
								<% for(int i = 0; i < 24; i++) {
									String val = String.format("%02d", i);
									String selected = val.equals(currentHour) ? "selected" : "";
								%>
									<option value="<%= val %>" <%= selected %>><%= val %></option>
								<% } %>
							</select>(hrs.)

							<select name="mm" id="mm">
								<% for(int i = 0; i < 60; i++) {
									String val = String.format("%02d", i);
									String selected = val.equals(currentMinute) ? "selected" : "";
								%>
									<option value="<%= val %>" <%= selected %>><%= val %></option>
								<% } %>
							</select>(mins.)
						</td>
					</tr>
					<tr>
						<td width="25%" align="right" >Heart Rate </td>
						<td>
							<input type="text" id="heartRate" size="11" maxlength="3" name="heartRate" class="input_field_medium validate[custom[onlyNumbers],maxSize[3]]"/>beats / Min
						</td>
						<td  width="15%" align="right" >Temperature</td>
						<td >
							<input type="text" id="temperatureC" size="6" maxlength="6" name="temperatureC" class="input_field_medium validate[custom[amount],maxSize[6]]" onblur="celtofarenhiet();"/>Degree Celsius &nbsp
							&nbsp;<input type="text" id="temperatureF" size="6" maxlength="6" name="temperatureF"  class="input_field_medium validate[custom[amount],maxSize[6]]"  onblur="farenhiettocell();"/>Farenheit 
						</td>
					</tr>
					<tr>
						<!--<td width="25%" align="right" >Pulse </td>
						<td>
							<input type="text" id="pulse" size="11" maxlength="3" name="pulse" class="input_field_medium validate[required,custom[onlyNumbers],maxSize[3]]"/> beats / Min 
						</td>-->
						<td align="right" >Respiration Rate</td>
						<td>
							<input type="text" id="respiration" size="11" maxlength="2" name="respiration" class="input_field_medium validate[custom[onlyNumbers],maxSize[2]]"/> breaths / Min 
						</td>
						<td width="15%" align="right" >Spo2 </td>
						<td width="42%">
							<input type="text" id="spo2" size="11" name="spo2" maxlength="3" class="input_field_medium validate[custom[onlyNumbers],maxSize[3]]"/>  % 
						</td>
					</tr>
					<tr>
						<!--<td align="right" >Respiration Rate</td>
						<td>
							<input type="text" id="respiration" size="11" maxlength="2" name="respiration" class="input_field_medium validate[required,custom[onlyNumbers],maxSize[2]]"/> breaths / Min 
						</td>-->
						<td align=right>Blood Pressure</td>
						<td>
							<input type="text" id="bloodPressureSBP" size="2" maxlength="3" name="bloodPressureSBP" class="input_field_medium validate[custom[onlyNumbers],maxSize[3]]"/>SBP - mmHg / 
							<input type="text" id="bloodPressureDBP" size="2" name="bloodPressureDBP" maxlength="3" class="input_field_medium validate[custom[onlyNumbers],maxSize[3]]"/>DBP - mmHg
						</td>
					</tr>
					<tr>
						<td  align="right" valign="top">Pre Operative Nursing Notes <span class="mandatory">*</span></td>
						<td colspan="3">
							<textarea cols="110" rows="13" id="comments" name="comments"  style="overflow:auto" class="validate[required]"></textarea>   
						</td>
						
					</tr>
				</table>
			    <table width="100%">
					<tr>
						<th class="tblFooters" align="right"  colSpan="5">
					   <%	if(request.getAttribute("buttonText")!=null){	
								if(request.getAttribute("buttonText").equals("close")){ %>
									<input name="print" type="button" value="Print" id="print" onclick="printForm()"/>
									<input name="close" type="button" value="Close" id="close" onclick="closeForm()"/>
							<%	}
							} else{	%>
								<input name="add" type="submit" id="add" class="addPointerEvents" value="Record" onclick="set('savePreOPNursingNotes');"/>
								<input name="add1" type="submit" id="add1" class="addPointerEvents" value="Sign Off" onclick="signOff1('savePreOPNursingNotes');"/>
							 <%  }  %>
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="signOff" id="signOff" value="0"/>	
							<input type="hidden" name="otWorklistId" id="otWorklistId"/> 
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
