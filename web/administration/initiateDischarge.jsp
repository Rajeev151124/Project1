<%@page import="org.apache.struts.Globals"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.MedicalDischargeDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeDetailsTbl"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Calendar"%>
<%@ page import="java.util.Date"%>
<% Utility util = Utility.getInstance();

String ipaddress	=	request.getServerName();
int port			=	request.getLocalPort();

 %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MedicalDischargeDetailsTbl" scope="page" />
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
		<link type="text/css" rel="stylesheet" href="css/clinicalBeds.css"/>
		<link type="text/css" rel="stylesheet" href="css/style.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
		<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script src="autocompleteManager/cgslJquery.js"></script>    
		<script src="autocompleteManager/jquery-ui.js"></script>
		<script src="js/jquery.ui.timepicker.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
		<script type="text/javascript" src="webcam_files/jquery.js"></script>
		<script type="text/javascript" src="webcam_files/prettify.js"></script>
		<script src="webcam_files/default.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script language ="JavaScript" SRC="js/timepicker.js"></script>
		<script>
		
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
		/* $(document).ready(function () {
		    $("#searchForm").submit(function () {
		        $(".cancelSubmitBtn").attr("disabled", true);
		        return true;
		    });
		}); */
			function set(target){
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus){
					 $("#searchForm").submit(function () {
					        $(".cancelSubmitBtn").attr("disabled", true);
					        return true;
					    });
				}else{
					$(".cancelSubmitBtn").attr("disabled", false);
				}
				document.getElementById("deathDate1").disabled = false;
					$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.searchForm.dispatch.value=target;
			}
			function enable(value){
				if(value=="Death"){
					document.getElementById("deathDateAndTimeRow").style.display="table-row";
					document.getElementById("causeOfDeathRow").style.display="table-row";
				}else{
					document.getElementById("deathDateAndTimeRow").style.display="none";
					document.getElementById("causeOfDeathRow").style.display="none";
				}
			}
			$(document).ready(function(){
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%  if(request.getAttribute("dischargeid")!=null){
					String disID=(String)request.getAttribute("dischargeid");%>
					document.getElementById("dischargeId").value		=	  '<%=disID%>';
			<%	}	
				if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status");%>	
						$('<div></div>').appendTo('body')
							.html('<div><h6><%=status%> <br></h6></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									Close: function () {
										window.opener.getInitiateDischargePatients();
										window.close();
										$(this).dialog("close");
									}
								},
								close: function (event, ui) {
									window.opener.getInitiateDischargePatients();
									window.close();
									$(this).remove();
								}
							});
			 <% }  
				if(request.getAttribute("searchmedicalbean")!=null){
					SimpleDateFormat sdf 	= 	new SimpleDateFormat(util.getDateFormat());
					SimpleDateFormat sdfv 	= 	new SimpleDateFormat("dd/MM/yyyy");
					bean =(MedicalDischargeDetailsTbl)request.getAttribute("searchmedicalbean"); %>
						document.getElementById("dischargeId").value		=	  '<%=bean.getDischargeId()%>';
				<%	if(bean.getEpisodeDetailsTbl()!=null){
						EpisodeDetailsTbl epForm=bean.getEpisodeDetailsTbl();%>
						document.getElementById("visit").innerHTML				=	'<%=epForm.getEpisodeId()%>';
						document.getElementById("episodeId").value					=	'<%=epForm.getEpisodeId()%>';
						//document.getElementById("episodeType").value					=	'<%=epForm.getEpisodeType()%>';	
				<%		if(epForm.getMasterBedTbl()!=null){%>
							document.getElementById("bedId").value = '<%=epForm.getMasterBedTbl().getBedId()%>';
				<%		}
						if(epForm.getPatientDetailsTbl()!=null) {
							String imagePath=	epForm.getPatientDetailsTbl().getPatientImagePath();
							String patFullName ="";
							patFullName = util.getPatientFullName(epForm.getPatientDetailsTbl());%>
							document.getElementById("patId").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patientId").value				=	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
							var patientIdValue =	'<%=epForm.getPatientDetailsTbl().getPatientId()%>';
							document.getElementById("patName").innerHTML		=	'<%=patFullName%>';
				<%			if(epForm.getPatientDetailsTbl().getDob() != null) { %>
								document.getElementById("years").innerHTML		=	'<%=util.convertDatetoAge(sdf.format(epForm.getPatientDetailsTbl().getDob()))%>';
				<%			}
							String admittingDoctorFullName = "";
							if(epForm.getEmpDetailsTblAdmitingDoctor() != null) { 
								admittingDoctorFullName = util.getDoctorFullName(epForm.getEmpDetailsTblAdmitingDoctor());%>
								//document.getElementById("admittingDoctor").innerHTML		=	'<%=admittingDoctorFullName%>';
				<%			}
							if(epForm.getGeneratedDate()!= null) { %>
								document.getElementById("dateOfAdmission").innerHTML		=	'<%=sdfv.format(epForm.getGeneratedDate())%>';
								document.getElementById("admDate").value				=	'<%=sdfv.format(epForm.getGeneratedDate())%>';
				<%			}	%>
							document.getElementById("gender").innerHTML			=	'<%=epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
				<%			
							if(epForm.getPatientDetailsTbl().getMasterBloodGroupTbl() != null){%>
								document.getElementById("bloodGroup").innerHTML		=	'<%=epForm.getPatientDetailsTbl().getMasterBloodGroupTbl().getBloodGroupDesc()%>';
				<%			}if(epForm.getPatientDetailsTbl().getPhotoIdCard() != null) {
								byte[] patIdCardImage;
								patIdCardImage=Base64.encodeBase64(epForm.getPatientDetailsTbl().getPhotoIdCard());%>
								document.getElementById('photoCard1').style.display='block';
								createThumbNailForPhoto('<%=new String(patIdCardImage)%>')
				<%			}else{
								if(epForm.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc().equalsIgnoreCase("Female")) {  %>
									document.getElementById("photoCard1").innerHTML	=	'<img src="images/femaleImage.jpeg" alt="Photo" width="60" height="60" />';
									photoCard1.setAttribute("src", "images/femaleImage.jpeg");
				<%				} else {%>
									photoCard1.setAttribute("src", "images/maleImage.jpeg");
				<%				}
							}
							String doctorFullName = "";
							if(epForm.getEmpDetailsTbl()!=null){
								doctorFullName = util.getDoctorFullName(epForm.getEmpDetailsTbl());%>
								document.getElementById("doctor").innerHTML				=	'<%=doctorFullName%>';
								document.getElementById("consDoctorId").value			=	'<%=epForm.getEmpDetailsTbl().getEmployeeId()%>'
								document.getElementById("consDoctorName").value			=	'<%=doctorFullName%>';
				<%			}
							if(epForm.getMasterDepartmentTbl()!=null){%>
								document.getElementById("speciality").innerHTML				=	'<%=epForm.getMasterDepartmentTbl().getDepartmentDesc()%>';		
				<%			}
							if(epForm!=null && epForm.getEpisodeType()!=null){%>
								document.getElementById("bedNameView").innerHTML			=	'<%=epForm.getBedName()%>';
								document.getElementById("nursingStationView").innerHTML		=	'<%=epForm.getNursingStationName()%>';
						<%	}	
						}
					}if(request.getAttribute("buttonText")!=null && !request.getAttribute("buttonText").equals("")){
						if(bean.getDischargeType()!=null){%>
							$("select[name='dischargeType'] option[value='<%=bean.getDischargeType()%>']").attr("selected", true);
							$("select[name='dischargeType'] option[value!='<%=bean.getDischargeType()%>']").attr("disabled", true);
				<%		}if(bean.getDischargeStatus()!=null){%>
							$("select[name='dischargeStatus'] option[value='<%=bean.getDischargeStatus()%>']").attr("selected", true);
							$("select[name='dischargeStatus'] option[value!='<%=bean.getDischargeStatus()%>']").attr("disabled", true);
				<%		}%>
						document.getElementById('cancel').style.display='table-row'
						document.getElementById('reason').style.display='table-row'
				<%	}
					if(bean!=null && bean.getDeathDate()!=null){%>
						document.getElementById("deathDate1").value = '<%=sdfv.format(bean.getDeathDate())%>';
						document.getElementById('deathDateAndTimeRow').style.display='table-row';
						document.getElementById("deathDate1").disabled = true;
				<%	}
					if(bean!=null && bean.getDeathTime()!=null){%>
						document.getElementById("fromMin").value = '<%=new SimpleDateFormat("HH:mm").format(bean.getDeathTime())%>';
                             var formattedTime = '<%=new SimpleDateFormat("HH:mm").format(bean.getDeathTime())%>';
                              var timeParts = formattedTime.split(':');
								var hours = timeParts[0];
								var minutes = timeParts[1]; //alert(hours+""+minutes);
                                document.getElementById('fromHour').value = hours;
								document.getElementById('fromMin').value = minutes;

						document.getElementById('deathDateAndTimeRow').style.display='table-row';
						document.getElementById("fromMin").disabled = true;
						document.getElementById("fromHour").disabled = true;
				<%	}
					if(bean!=null && bean.getCauseOfDeath()!=null){
						String causeOfDeath	=	"";
						causeOfDeath = bean.getCauseOfDeath().replaceAll("[\r]", "").replaceAll("[\n]", "<br/>");%>
						var causeOfDeath1 = "<%=causeOfDeath%>";
						//while(causeOfDeath1.contains('br/>')) {
						while(causeOfDeath1.indexOf('<br/>') != -1) {	
							causeOfDeath1 = causeOfDeath1.replace('<br/>', '\n');
						}
						document.getElementById("causeOfDeath").value = causeOfDeath1;
						document.getElementById("causeOfDeath").disabled = true;
						document.getElementById('causeOfDeathRow').style.display='table-row';
				<%	}
				} %>
				var request1 = new XMLHttpRequest();
			      request1.open("GET", 'https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg', true);
			    request1.send();
			    request1.onload = function() {
				status = request1.status;
				if (request1.status == 200) 
				{  //id="photoCard"
			            document.getElementById('photoCard1').style.display='block';
						document.getElementById("photoCard1").innerHTML                =        '<img src="https://<%=ipaddress%>:<%=port%>/Patientimages/'+patientIdValue+'.jpg" alt="Photo" height="75" width="80">';
				 } else {
				 
				}
			  }
			}); 
			var Deathdate = null;
			$(function() {
				var dateToday = document.getElementById("admDate").value;
				$('#deathDate1').datepicker({ 
					maxDate: new Date,
					minDate: dateToday,
					changeMonth: true,
					changeYear: true,
					dateFormat: 'dd/mm/yy'
				});
				$('#deathTime1').timepicker();
			});
			function deathHoursValidation(val){
				var d = new Date();
				if(val < d.getHours()){
					for(var jj=00 ;jj<=59 ; jj++){
						$("#fromMin option[value="+jj+"]").attr("disabled",false);
					}
				}else{
					<%
					Calendar calendarh = Calendar.getInstance();
					int mmh		=	calendarh.get(Calendar.MINUTE);
					for(int j=00 ;j<=59 ; j++){
						if(j==mmh){%>
							$("#fromMin option[value='<%=j%>']").attr("selected",true);
						<%}
						if(j>mmh){%>
							$("#fromMin option[value='<%=j%>']").attr("disabled",true);
					<%	}else {%>
							$("#fromMin option[value='<%=j%>']").attr("disabled",false);	
					<%	}
					}%>
				}
			}
			function deathDateValidation(val){
				if(val != null && val != ""){
					var timePart = val.split('/');
					var deathDate = timePart[0];
					var deathMonth = timePart[1];
					var deathYear = timePart[2];
					var d = new Date();
					var cur_month 	= 	d.getMonth();
					cur_month 		= 	cur_month + 1;
					if(cur_month < 10) {
						cur_month	=	"0"+cur_month;
					}
					var cur_date 	= 	d.getDate();
					if(cur_date < 10) {
						cur_date	=	"0"+cur_date;
					}
					if(deathDate < cur_date || deathMonth < cur_month || deathYear < d.getFullYear()){
						for(var ii=00 ;ii<=23 ; ii++){
							$("#fromHour option[value="+ii+"]").attr("disabled",false);
						}
						for(var jj=00 ;jj<=59 ; jj++){
							$("#fromMin option[value="+jj+"]").attr("disabled",false);
						}
					}else{
						<%  
					    Date 	dd	=	new Date(System.currentTimeMillis());
						Calendar calendar = Calendar.getInstance();
						calendar.setTime(dd);
						int hours   = 	calendar.get(Calendar.HOUR_OF_DAY);
						int mm		=	calendar.get(Calendar.MINUTE);
							for(int i=00 ;i<=23 ; i++){
								if(i==hours){%>
									$("#fromHour option[value='<%=i%>']").attr("selected",true);
								<%}
								if(i>hours){%>
									$("#fromHour option[value='<%=i%>']").attr("disabled",true);
							<%	}else {%>
									$("#fromHour option[value='<%=i%>']").attr("disabled",false);	
							<%	}
							}%>
							<%for(int j=00 ;j<=59 ; j++){
								if(j==mm){%>
									$("#fromMin option[value='<%=j%>']").attr("selected",true);
								<%}
								if(j>mm){%>
									$("#fromMin option[value='<%=j%>']").attr("disabled",true);
							<%	}else {%>
									$("#fromMin option[value='<%=j%>']").attr("disabled",false);	
							<%	}
							}%>
					}
				}
			}
			function createThumbNailForPhoto(imag){
				imag = 'data:image/png;base64,'+imag;
				photoCard.setAttribute("src", imag);
			}
			function refresh(){
				window.location.reload();
			    return false;
			}
			
			function checkQuote() {
				if(event.keyCode == 39) {//single quotes
	                event.keyCode = 0;
	                return false;
                }
                if(event.keyCode == 34) {//double quotes
	                event.keyCode = 0;
	                return false;
                }
                if(event.keyCode === 92) {//back slash
                    event.keyCode = 0;
                    return false;
                }
            }
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Prepare Discharge Advice</h3>    
				</div>
				<form name="searchForm" id="searchForm" action="initiateDisAction.do" method="post">
					<table width="100%">
						<tr>
							<td>
								<div id="patientBanner" >
									<table width="100%" id="patientBannerTable" border="0" cellspacing="0" cellpadding="0" >
										<tr>
											<td width="10%">Patient Name</td>
											<td width="25%">:&nbsp;&nbsp;<strong><label id="patName" value=""></label></strong></td>
											<td width="10%">Patient ID</td>
											<td width="20%">:&nbsp;&nbsp;<strong><label id="patId" value=""></label></strong></td>
											<td width="10%">Encounter ID</td>
											<td width="25%">:&nbsp;&nbsp;<strong><label id="visit" value=""></label></strong></td>
											<td width="20%" rowspan="5" align="right"><div id="photoCard1" ><img id="photoCard" width="80" height="80"></div></td>
										</tr>
										<tr>
											<td>Age</td>
											<td>:&nbsp;&nbsp;<strong><label id="years" value=""></label></strong></td>
											<td>Gender </td>
											<td>:&nbsp;&nbsp;<strong><label id="gender" value=""></label></strong></td>
											<td>Blood Group</td>
											<td>:&nbsp;&nbsp;<strong><label id="bloodGroup" value=""></label></strong></td>
											<td></td>
										</tr>
										<tr>
											<td>Speciality</td>
											<td>:&nbsp;&nbsp;<strong><label id="speciality" value=""></label></strong></td>
											<td>Attending Doctor</td>
											<td>:&nbsp;&nbsp;<strong><label id="doctor" value=""></label></strong></td>
											<!--<td>Admitting Doctor</td>
											<td>:&nbsp;&nbsp;<strong><label id="admittingDoctor" value=""></label></strong></td>
											<td></td>-->
											<td>Bed</td>
											<td>:&nbsp;&nbsp;<strong><label id="bedNameView" value=""></label></strong></td>
											<td></td>
										</tr>
										<tr>
											<td>Date of Admission</td>
											<td>:&nbsp;&nbsp;<strong><label id="dateOfAdmission" value=""></label></strong></td>
											<td>Nursing Station</td>
											<td>:&nbsp;&nbsp;<strong><label id="nursingStationView" value=""></label></strong></td>
										</tr>
									</table>
								</div>
								<!-- <div id="patientbannerRight" class="patientbannerRight"></div> -->
							</td>
						</tr>
					</table>
					<table width="100%" border=0>
						<input type="hidden" name="patientId" id="patientId"/>
						<input type="hidden" id="episodeId"  name="episodeId" />	
						<input type="hidden" id="bedId" name="bedId"/>
						<input type="hidden" id="dischargeId" name="dischargeId"/>
						<input type="hidden" id="admDate"  name="admDate" />
						<tr>
							<td align="right">Authorizing Practitioner<span class="mandatory">*</span></td>
							<td align="left"><input type="text" readOnly name="consDoctorName" id="consDoctorName"/>
								<input type="hidden" readOnly name="consDoctorId" id="consDoctorId"/>
							</td>
						</tr>
						<tr>
							<td align="right">Discharge Type<span class="mandatory">*</span></td>
							<td align="left">
								<select name="dischargeType" id="dischargeType"   class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
									<option value="CompleteRecovery">Complete Recovery</option>
									<option value="LAMA">LAMA</option>
									<option value="DAMA">DAMA</option>
									<option value="Absconding">Absconded</option>
									<option value="Deceased">Deceased</option>
									<option value="Stable">Stable</option>
									<option value="TransferNote">Transfer Note</option>
									<option value="DischargeOnRequest">Discharge on request</option>
								<!-- 	<option value="DORB">DORB</option> -->
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Discharge Status<span class="mandatory">*</span></td>
							<td align="left">
								<select name="dischargeStatus" id="dischargeStatus"   class="input_field_mdropdown validate[required]" onChange="enable(this.value)" >
									<option value="">Select</option>
									<option value="Discharge">Discharge</option>
									<option value="DcDischarge">DC Discharge</option>
									<option value="Death">Death</option>
								</select>
							</td>
						</tr>
						<tr id="deathDateAndTimeRow" style="display:none">
							<td align="right" ><label>Date & Time of Death</label><span class="mandatory">*</span></td>
							<td align="left"><input type="text" class="input_field_medium validate[required, custom[custdate]]" id="deathDate1" maxlength="10" name="deathDate1" onChange="deathDateValidation(this.value)" readOnly/>
								- <!--<input type="text" class="input_field_medium validate[required]" id="deathTime1" maxlength="5" name="deathTime1" onChange="deathTimeValidation()" /> -->
								<select id="fromHour" name="fromHour" class="input_field_color validate[required]" onChange="deathHoursValidation(this.value)">
										<option value=""></option>
										<%		for(int hh=0;hh<=23;hh++){
												String st =String.valueOf(hh);
												if(st.length()>1){
												}else{
												 st	="0"+st;
										}%>
												<option  value="<%=st%>"><%=st%></option>
										<%	}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="fromMin" name="fromMin" class="input_field_color validate[required]">
										<option value=""></option>
									<%	for(int ss=0;ss<=59;ss++){
											String st =String.valueOf(ss);
											if(st.length()>1){
											}else{
											st	="0"+st;
											}%>
												<option  value="<%=st%>"><%=st%></option>
									<%	}	%>
									</select>&nbsp;(mm)&nbsp;
							</td>
						</tr>
						<tr id="causeOfDeathRow" style="display:none">
							<td align="right"><label>Cause of Death</label></td>
							<td align="left" ><textarea id="causeOfDeath" class="validate[optional]" name="causeOfDeath" onkeypress="return checkQuote();" rows="3" cols="40"></textarea></td>
						</tr>
						<tr id="cancel" style="display:none;">
							<td align="right">Do you want to Cancel?<span class="mandatory">*</span></td>
							<td align="left"><input type="checkbox" name="cancel" id="cancel" class="validate[required]"/>
							</td>
						</tr>
						<tr id="reason" style="display:none;">
							<td align="right">Reason For Cancel<span class="mandatory">*</span></td>
							<td align="left">
								<select name="reasonForCancellation" id="reasonForCancellation"   class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
									<option value="Unstable Patient">Unstable Patient</option>
									<option value="Patient Request">Patient Request</option>
									<option value="Hospital Administration">Hospital Administration</option>
									<option value="Insurance">Insurance</option>
								</select>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right">
								&nbsp;&nbsp;&nbsp; &nbsp;&nbsp;&nbsp;
								<%	if(request.getAttribute("buttonText") != null) {	
										if(request.getAttribute("buttonText").equals("update")) {	%>
											<input type="submit" name="update" id="update" value="Cancel" class="cancelSubmitBtn" onClick="set('calcelInitiateDischarge');"> 
								<%		}
									} else {	%>
								<input type="submit" name="save" id="save" value="Save" class="addPointerEvents" onClick="set('saveInitiateDischarge');">
								<input type="Reset" name="reset" id="reset" value="Reset" onclick="refresh();">
								<%	}%>										
							</th>
						</tr>
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					</table>
				</form>
			</div>
		</div>
	</body>
	</body>