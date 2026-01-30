<%@ page import="org.apache.struts.Globals"%>
<%@ page import="org.apache.struts.util.TokenProcessor"%>
<%@ page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.EndoscopyRequestDetailsTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.*" %>  
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="vo" class="com.cgsl.neura.bean.EndoscopyRequestDetailsTbl" scope="page" />
<%  		SimpleDateFormat formatter 	 	= 	new SimpleDateFormat("dd/MM/yyyy");
			SimpleDateFormat sdfdob	 		= 	new SimpleDateFormat(util.getDateFormat());
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
%>
	<head>
		<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script LANGUAGE="JavaScript" SRC="js/timepicker.js"></script>
		<script>
			
			$(function() {
				
			   
				$('#procedureDate').datepicker({ 
					minDate: new Date,
					changeMonth: true,
					changeYear: true,
					yearRange: "-0:+100",
					dateFormat: 'dd/mm/yy',
				});
			});
				
			function test() {	
				var fromDate	=	document.getElementById("procedureDate").value;
				var time		=	document.getElementById("hour").value;	  
				if(fromDate==""){
					alert("Enter Procedure date");			
					document.getElementById("procedureDate").focus();
					return false;
				}	
				if(time=="") {
					alert("Select Estimated Time");			
					document.getElementById("hour").focus();
					return false;
				}								
				return true;	   
			}
			function viewHistory() {
				var value=document.getElementById('otRequestId').value;
				window.open('changeHistory.jsp?name=OT Request ID&id='+value,'_blank','width=500,height=300');
			}
			
			function checkTimes(save)  {
				 var formStatus = $('#createRequestForm').validationEngine('validate');
				var flagCheck= true;
				if(save==""){//Will not call this when clicking on save or update button
					if($('#hour').val()!=""){//If suppose estimated Time Selected make it empty to call ajax.
						$("select[name='hour'] option[value='']").attr("selected", true);
						$("select[name='min'] option[value='0']").attr("selected", true);
					}
				}	
				var date 		= 	new Date();
				var cur_date 	= 	date.getDate();
				var cur_month 	= 	date.getMonth();
				cur_month 		= 	cur_month + 1;
				if(cur_date < 10) {
					cur_date	=	"0"+cur_date;
				}
				if(cur_month < 10) {
					cur_month	=	"0"+cur_month;
				}
				var cur_year 	= 	date.getFullYear();
				var curDate		= 	cur_date + '/'+ cur_month + '/'+ cur_year;
				//alert("curDate.. n"+curDate);
				var hour 		= 	document.getElementById("hour");
				var estHr		= 	hour.options[hour.selectedIndex].value;
				var min 		= 	document.getElementById("min");
				var estMin		= 	min.options[min.selectedIndex].value;
				if(document.getElementById("procedureDate").value == curDate){
					// current times
					var date 		= 	new Date();
					var curHour		=	date.getHours();
					var curMin		=	date.getMinutes();
					var time1		=   document.getElementById("timepicker1").value.split(" ");
					var time2		=	time1[0].split(":");
					if(curHour>12 && time1[1]=="am") {
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Endoscopy Request Form', 
							message:  'Select current/Future Time ', 
							timeout:   2000 
						});
						document.getElementById("timepicker1").value="";
						return false;
					} else if(curHour<12 && time1[1]=="am") {
						if(time2[0]==12){
							time2[0]	=	time2[0]-12;
						}
						if(time2[0]<=curHour) {
							if(time2[0] == curHour) {
								if(time2[1] < curMin) {
									jQuery.blockUI({ 
										theme:     true, 
										title:    'Endoscopy Request Form', 
										message:  'Select current/Future Time ', 
										timeout:   2000 
									});
									document.getElementById("timepicker1").value="";
									return false;
								}						
							} else {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Endoscopy Request Form', 
									message:  'Select current/Future Time ', 
									timeout:   2000 
								});
								document.getElementById("timepicker1").value="";
								return false;
							}
						} else if(estHr==0){
							flagCheck = checkZeroHour();
							if(flagCheck){
								return true;
							}
						}
					} else if(curHour>12 && time1[1]=="pm") {
						if(time2[0] == 12){
							time2[0] = 0;
						}
						if((parseInt(time2[0])+12) <= curHour) {
							if((parseInt(time2[0])+12) == curHour) {
								if(time2[1] < curMin) {
									jQuery.blockUI({ 
										theme:     true, 
										title:    'Endoscopy Request Form', 
										message:  'Select current/Future Time ', 
										timeout:   2000 
									});
									document.getElementById("timepicker1").value="";
									return false;
								}						
							} else {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Endoscopy Request Form', 
									message:  'Select current/Future Time ', 
									timeout:   2000 
								});
								document.getElementById("timepicker1").value="";
								return false;
							}
						}else if(estHr==0 || estHr!=""){
							flagCheck = checkZeroHour();
							if(flagCheck){
								return true;
							}
						}
						
					}else if(estHr==0){
						flagCheck = checkZeroHour();
						if(flagCheck){
							return true;
						}
					}else{
						return true;
					}
					
				}else{
					if( estHr!=null && (estHr==0 || estHr!="")){
						if(estMin!=null && estMin==""){
							jQuery.blockUI({ 
										theme:     true, 
										title:    'Endoscopy Request Form', 
										message:  'Minutes Should not be Emplty ', 
										timeout:   2000 
									});
							return false;
						}
					}
					if(formStatus){
						return true;
					}else{
						return false;
					}
				}
			}
			
			function checkPreviousBookedTime(){
				var formStatus = $('#createRequestForm').validationEngine('validate');
				if(formStatus) {	
					var time1		=   document.getElementById("timepicker1").value.split(" ");
					var time2		=	time1[0].split(":");
					var hour 		= 	document.getElementById("hour");
					var estHr		= 	hour.options[hour.selectedIndex].value;
					var min 		= 	document.getElementById("min");
					var estMin		= 	min.options[min.selectedIndex].value;
					var strtTime	=	"";
					var endTime		=	"";
					
					if(estHr==""){
						estHr	=	0;
					}
					if(estMin==""){
						estMin	=	0;
					}
					if(time1[1]=="pm"){
						if(parseInt(time2[0])!=12){
							time2[0]	=	parseInt(time2[0])+12;
						}else{
							if(parseInt(time2[0])<10){
								time2[0]	=	"0"+parseInt(time2[0]);
							}		
						}
					}
					if(time1[1]=="am"){
						if(parseInt(time2[0])==12){
							time2[0]	=	parseInt(time2[0])-12;
							time2[0]	= "0"+parseInt(time2[0]);
						}else{
							if(parseInt(time2[0])<10){
								time2[0]	=	"0"+parseInt(time2[0]);
							}		
						}
					}
					strtTime		=	time2[0]+":"+time2[1]+":00";//start time
					if((parseInt(time2[1])+parseInt(estMin))>=60){
						var extraHr	=	Math.floor((parseInt(time2[1])+parseInt(estMin))/60);
						if(extraHr>0){
							var addMin		=	(parseInt(time2[1])+parseInt(estMin))-(60*parseInt(extraHr));
							var hourTime	=	parseInt(time2[0])+parseInt(estHr)+parseInt(extraHr);
							if(parseInt(hourTime)<10){
								hourTime	=	"0"+hourTime;
							}
							if(parseInt(addMin)<10){
								endTime		=	hourTime+":"+"0"+(parseInt(addMin))+":00";
							}else{
								endTime		=	hourTime+":"+(parseInt(addMin))+":00";
							}
							
						}
					}else{
						var minTime		=	parseInt(time2[1])+parseInt(estMin);
						if(parseInt(minTime)<10){
							minTime		=	"0"+minTime;
						}
						var hourTime	=	parseInt(time2[0])+parseInt(estHr);
						if(parseInt(hourTime)<10){
							hourTime	=	"0"+hourTime;
						}
						endTime		=	hourTime+":"+minTime+":00";
					}
					document.getElementById("endTime").value	=	endTime;//End Time
					
					var actAr 		= 	document.getElementById("activityArea");
					var actId		= 	actAr.options[actAr.selectedIndex].value;
					var procDate	=	document.getElementById("procedureDate").value;
					var patId		=	document.getElementById("patientId").value;
				<% 	if(request.getAttribute("requestVO") != null) {	%>
				
						getOTStatus(actId,procDate,strtTime,endTime,patId);
						getOTStatus1(actId,procDate,strtTime,endTime,patId);
				<%	}else{	%>
						//alert("else");
						getOTStatus(actId,procDate,strtTime,endTime,"");
				<%	}	%>
					
				}else{//If some fields empty make this also empty
				   //alert(actId);
					//$("select[name='hour'] option[value='']").attr("selected", true);
					//$("select[name='min'] option[value='']").attr("selected", true);
				}
			}
			
			function getOTStatus(actId,procDate,strtTime,endTime,patId){
				var jqxhr = $.post("ajaxAction.do?dispatch=checkPreviousEndoBlockedSlots", {type: "data", activityArea1:actId,date1:procDate,frmTime1:strtTime,toTime1:endTime,patId1:patId,success: function (data){} })
								.done(function(responseText) { 
									if(responseText == "true") {
										jQuery.blockUI({ 
											theme:     true, 
											title:    'EndoScopy Request Form', 
											message:  'Endoscopy Is Already Scheduled In This Time Frame', 
											timeout:   2000 
										});
										document.getElementById("timepicker1").value="";
										$("select[name='hour'] option[value='']").attr("selected", true);
										$("select[name='min'] option[value='0']").attr("selected", true);
										return false;
									}else{
										//set('saveOTRequest');
									}	
								})	
				
			}
			function getOTStatus1(actId,procDate,strtTime,endTime,patId){
				var jqxhr = $.post("ajaxAction.do?dispatch=checkPreviousEndoBlockedSlotsWithSameDay", {type: "data", activityArea1:actId,date1:procDate,frmTime1:strtTime,toTime1:endTime,patId1:patId,success: function (data){} })
								.done(function(responseText) { 
									if(responseText == "true") {
										$('<div></div>').appendTo('body')
												.html('<div><h6><br> Endoscopy Is Already Scheduled In This Day. Do you want to add it Again?</h6></div>')
												.dialog({
													modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
													width: 'auto', resizable: false,position:"top",
													buttons: {
														Yes: function () {
															$(this).remove();
															
														},
														No: function () {
															$(this).dialog("close");
															resetValues();
														}
													},
													close: function (event, ui) {
														$(this).remove();
														resetValues();
													}
												});
									}	
								})	
			}
			function set(target) { 
				document.createRequestForm.dispatch.value=target;
				$('#createRequestForm').trigger('submit');
			}
			
			function GetValueFromChild(myVal) {
				document.getElementById("patientId").value=myVal;
			}
			
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL		=	""+pageURL+"?criteria="+criteria;
				var left 		= 	(screen.width/2)-(w/2)+85;
				var top 		= 	(screen.height/2)-(h/2)-32;
				var targetWin 	= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			function getServiceDesc(){
				var skillsSelect = document.getElementById("service");
				document.getElementById('serviceDesc').value =  skillsSelect.options[skillsSelect.selectedIndex].text;
			}
			function loadValues(){
				
			<% 	if(request.getAttribute("requestVO") != null) {
					vo = (EndoscopyRequestDetailsTbl)request.getAttribute("requestVO");
					if(vo!=null && vo.getPatientDetailsTbl()!=null){ %>
						document.getElementById("patientId").value='<%=vo.getPatientDetailsTbl().getPatientId()%>';
					<%	if(vo.getPatientDetailsTbl().getMasterGenderTbl()!=null){ %>
							document.getElementById("gender").value='<%=vo.getPatientDetailsTbl().getMasterGenderTbl().getGenderDesc()%>';
					<%	}if(vo.getPatientDetailsTbl().getDob()!=null){
							String agecovt = util.convertDatetoAge(sdfdob.format(vo.getPatientDetailsTbl().getDob())); %>
							document.getElementById("age").value='<%=agecovt%>';
					<%  }if(vo.getEmpDetailsTbl()!=null){ %>
						 $("select[name='surgeonName'] option[value='<%=vo.getEmpDetailsTbl().getEmployeeId()%>']").attr("selected", true);
					       //document.getElementById("surgeonName").value='<%=vo.getEmpDetailsTbl().getEmployeeId()%>';
					<%  }if(vo.getEmpDetailsTblByAnesthesiologistId()!=null){  %>
						 $("select[name='anesthetist'] option[value='<%=vo.getEmpDetailsTblByAnesthesiologistId().getEmployeeId()%>']").attr("selected", true);
					<%	 }else{%>
						$("select[name='anesthetist'] option[value='']").attr("selected", true);
					<%  }if(vo.getEmpDetailsTblAddSurgeon1()!=null ){  %>
						 $("select[name='surgeonNameS1'] option[value='<%=vo.getEmpDetailsTblAddSurgeon1().getEmployeeId()%>']").attr("selected", true);
				    <%	 }else{%>
						$("select[name='surgeonNameS1'] option[value='']").attr("selected", true);
					<%  }if(vo.getEmpDetailsTblAddSurgeon2()!=null){  %>
						 $("select[name='surgeonNameS2'] option[value='<%=vo.getEmpDetailsTblAddSurgeon2().getEmployeeId()%>']").attr("selected", true);
				    <%	 }else{%>
						$("select[name='surgeonNameS2'] option[value='']").attr("selected", true);
					<%  }if(vo.getMasterActivityAreaTbl()!=null){  %>
						 $("select[name='activityArea'] option[value='<%=vo.getMasterActivityAreaTbl().getActivityAreaId()%>']").attr("selected", true);
				    <%	 }else{%>
						$("select[name='activityArea'] option[value='']").attr("selected", true);
					<%  }if(vo.getAnesthesiaMethodId()!=null && vo.getAnesthesiaMethodId() != "" && !vo.getAnesthesiaMethodId().equals("")){  %>
						 $("select[name='anesthesiaMethod'] option[value='<%=Integer.parseInt(vo.getAnesthesiaMethodId())%>']").attr("selected", true);
				    <%	 }else{%>
						$("select[name='anesthesiaMethod'] option[value='']").attr("selected", true);
					<%	} }
					SimpleDateFormat format = new SimpleDateFormat("HH:mm:ss");	
					String DATE_FORMAT      =   "dd/MM/yyyy";
					java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);
					String procDate1 = "";
					if(vo.getReqDate() != null) {
						procDate1 = sdf.format(vo.getReqDate());					
					}
					
					String strtTime	=	"";
					String endTime1	=	"";
					if(vo.getReqTime()!=null){
						strtTime	=	vo.getReqTime();	
					}
					if(vo.getEstimatedTime()!=null){
						endTime1	=	vo.getEstimatedTime();	
					}
					Date d1 = format.parse(strtTime);
					Date d2 = format.parse(endTime1);
					long diff = d2.getTime() - d1.getTime();
					long diffMinutes = diff / (60 * 1000) % 60;
					long diffHours = diff / (60 * 60 * 1000) % 24;%>
					$("select[name='hour'] option[value='<%=diffHours%>']").attr("selected", true);
					$("select[name='min'] option[value='<%=diffMinutes%>']").attr("selected", true);
			<%		String timeArr[]  = strtTime.split(":");
					if(Integer.parseInt(timeArr[0])>=12) {
						if(Integer.parseInt(timeArr[0])>12){
							int strtHr	=	Integer.parseInt(timeArr[0])-12;
							strtTime	=	strtHr+":"+timeArr[1]+" pm";
						}else{
							strtTime	=	timeArr[0]+":"+timeArr[1]+" pm";	
						}
					}else{
						strtTime	=	timeArr[0]+":"+timeArr[1]+" am";
					}%>	
					$("#procedureDate").val('<%=procDate1%>');
					$("#timepicker1").val('<%=strtTime%>');
					$("#endTime").val('<%=endTime1%>');
				
				<%	String diag=""; String comments="";String specialcomm=""; if(vo.getDiagnosis() != null) { 	
					 diag=vo.getDiagnosis().replaceAll("[\r]", "").replaceAll("[\n]", "").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
					%>
					var diagsVar= '<%=diag%>';
					var ss2="'";							
					while(diagsVar.indexOf('>>111>>') != -1){
						diagsVar = diagsVar.replace('>>111>>',ss2 );
					}
					document.getElementById("diagnosis").value = diagsVar;
				<%	}else{%>
				         $('#diagnosis').val('');
				<% }if(vo.getComments() != null) { 	
					 comments=vo.getComments().replaceAll("[\r]", "").replaceAll("[\n]", "").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
					var commentsVar= '<%=comments%>';
					var ss2="'";							
					while(commentsVar.indexOf('>>111>>') != -1){
						commentsVar = commentsVar.replace('>>111>>',ss2 );
					}
					document.getElementById("comments").value = commentsVar;
				<%	}else{%>
				            $('#comments').val('');
				<% }if(vo.getSpecialInstrumentRequired() != null) { 	
					 specialcomm=vo.getSpecialInstrumentRequired().replaceAll("[\r]", "").replaceAll("[\n]", "").replaceAll("&nbsp;", " ").replaceAll("&lt;", "<").replaceAll("&gt;", ">").replaceAll("'", ">>111>>");
						%>
					var specialcommVar= '<%=specialcomm%>';
					var ss2="'";							
					while(specialcommVar.indexOf('>>111>>') != -1){
						specialcommVar = specialcommVar.replace('>>111>>',ss2 );
					}
					document.getElementById("specialInstruments").value = specialcommVar;
				<%	}else{%>
				          $('#specialInstruments').val('');
				<%}%>
				
				document.getElementById("surgeonName").onfocus=false;
					
			<%	}					
				String readonly ="";
				if(request.getAttribute("saveDisable")!=null) {
					readonly = "readonly";
				}	%>
			}
		
			$(document).ready(function (){
				$("#createRequestForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%  String msg = "";
					if(request.getAttribute("status")!=null){				 
					  msg = request.getAttribute("status").toString();%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Endoscopy Schedule Form', 
							message:  '<%=msg%>', 
							timeout:   2000 
						});
			<%		}%>
					loadValues();
			});
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 5,
					source: "ajaxAction.do?dispatch=searchPatientForOT",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
						$(" #age ").val( ui.item.age );
						$(" #gender ").val( ui.item.gender );
						$(" #episodeID ").val( ui.item.episodeID );
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("age").value='';
							document.getElementById("gender").value='';
							document.getElementById("episodeID").value='';
							document.getElementById("patIPDPackage").innerHTML='-';
							return false;
						}
					}
				}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (validOptions[i]==(this.value.slice(-1))) {
							isValid = true;
						}
					}
					if (isValid) {
						this.value = previousValue
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile + "-" +item.episodeID+ "</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
			function resetServiceValues(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("patIPDPackage").innerHTML='-';
				document.getElementById("age").value='';
				document.getElementById("gender").value='';
				document.getElementById("episodeID").value='';
			}
			function resetValues(){
				loadValues();
			}
			function checkZeroHour(){
				var hour 		= 	document.getElementById("hour");
				var estHr		= 	hour.options[hour.selectedIndex].value;
				var min 		= 	document.getElementById("min");
				var estMin		= 	min.options[min.selectedIndex].value;
				if( estHr!=null &&  estHr!=""){
					   if(estMin!=null && estMin==""){
							jQuery.blockUI({ 
										theme:     true, 
										title:    'Endoscopy Schedule Form', 
										message:  'Minutes Should not be Empty', 
										timeout:   2000 
							});
								return false;
						}else if(estHr!=null &&  estHr!="" && estHr==0 && estMin==0){
							 jQuery.blockUI({ 
										theme:     true, 
										title:    'Endoscopy Schedule Form', 
										message:  'Minutes Should not be Zero', 
										timeout:   2000 
							});
							document.getElementById("min").value="";
							return false;
					   }else{
						   return true;
						}
						
				}else{
					return false;
				}
						
			}
			function changeTimes(){
				$("#timepicker1").val('');
				$("#hour").val('');
				$("#min").val('');
			}
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div id="titletxt" style="">
					<h3>Endoscopy Schedule Form</h3>    
				</div>
				<FORM name="createRequestForm" id="createRequestForm" action="endorequestForm.do" method="post">
					<TABLE width="100%">
						<tr style="display:none">
							<td align="left" width='20%'>Package Name</td>
							<td>
								:<label id="patIPDPackage" name="patIPDPackage">-</label>
							</td>
							<td></td>
							<td></td>
						</tr>
						<tr>
							<td align="left" width='20%'>Patient ID<span class="mandatory">*</span></td>
							<td><input type="hidden" id="status" name="status" value="<%=vo.getStatus()%>"/>
								<input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" value="<%if(request.getAttribute("requestVO") != null) { %><%=vo.getPatientDetailsTbl().getPatientId()%><%} %>" maxlength="14" <%=readonly%>/>
		<%						if(readonly.equals("")) {%>
									<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
		<%						}	%>
								<input type="hidden" id="otRequestId" name="otRequestId" value="<%=vo.getEndoRequestId()%>" >
							</td>
							<td>Episode ID</td>
							<td><input type="text" readOnly="true" id="episodeID" name="episodeID" class="input_field_medium validate[optional]" value="<%if(request.getAttribute("requestVO") != null && vo.getEpisodeDetailsTbl()!=null) { %><%=vo.getEpisodeDetailsTbl().getEpisodeId()%><%} %>" maxlength="14" <%=readonly%>/></td>
						</tr>
						<tr>
							<td align="left" width='20%'>Age</td>
							<td><input type="text" id="age" name="age" readOnly="true"/></td>
							<td>Gender</td>
							<td><input type="text" id="gender" name="gender" readOnly="true"/></td>
						</tr>
						<tr>
							<td>Booking Type <span class="mandatory">*</span></td>
							<td><%if(request.getAttribute("requestVO") == null) { %>
									<SELECT id="bookingType" name="bookingType" class="input_field_mdropdown validate[required]">
										<OPTION value="">Select</OPTION> 
										<option value="Emergency">Emergency</option>
										<option value="Planned">Elective</option>
									</select>
		<% 						}else { %>
									<input type="text" name="bookingType" id="bookingType" value="<%=vo.getBookingType()%>" <%=readonly%>/>
		<%  					}	%>
							</td>
							<td width="18%" >Service Group <span class="mandatory">*</span></td>
							<td width="36%" >
		<%						if(vo.getMasterBillHeadsTbl() == null) { %>
									<select name="serviceGroup" id="serviceGroup" onChange="getDepartmentFromSpServiceGroup('Z4','department')" class="input_field_mdropdown validate[required]">
										<OPTION value="">Select</OPTION>       
		<%								try	{
											Hashtable ht	= util.getServiceMaterialGroupListForOT();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											int id=0; String desc="";
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();		 %>
												<option value="<%=id%>"><%=desc%></option>
        <% 									}
										}catch(Exception ex){out.println("");}%>
									</select>
		<%						} else {	%>
									<input type="hidden" name="serviceGroup" id="serviceGroup" value="<%=vo.getMasterBillHeadsTbl().getBillHeadsId()%>" />
									<input type="text" name="Input2" id="Input2" value="<%=vo.getMasterBillHeadsTbl().getBillHeadsDesc()%>" <%=readonly%>/>
		<%						}	%>
							</td>
						</tr>	
						<tr>
							<td align="left">Speciality <span class="mandatory">*</span></td>
							<td align="left" >
		<%						if(vo.getMasterDepartmentTblByDepartmentId() == null){ %>
									<select id="department" name="department" onChange="getProcedure(this.value,'Z4','service')" class="input_field_mdropdown validate[required]">
										<OPTION value="">Select</OPTION>
		<%								try {
											Hashtable ht		=	util.getDepartmentListByCondition();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											Integer id=0; String desc="";
											for(int i=0;i<listOfIds.size();i++) {
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();  %>
												<option value="<%=id%>"><%=desc%></option>
        <%  								}
										}catch(Exception ex){out.println("");}%>
										<OPTION value=""></OPTION>
									</SELECT>
		<%						}else{	%>
								  <input type="hidden" name="department" id="department" value="<%=vo.getMasterDepartmentTblByDepartmentId().getDeptId()%>" />
								  <input type="text" name="Input3" id="Input3" value="<%=vo.getMasterDepartmentTblByDepartmentId().getDepartmentDesc()%>" <%=readonly%>/>
		<%						}	%>
							</td>
							<td align="left" >Procedure <span class="mandatory">*</span></td>
							<td align="left">
		<%						if(vo.getMsMatServiceHeaderSpTbl() == null){ %>
									<SELECT id="service" name="service" class="input_field_mdropdown validate[required]" onChange="getServiceDesc()" >
										<OPTION value="">Select</OPTION>
        <% 								try{
											if(vo.getMsMatServiceHeaderSpTbl() == null) {
												Hashtable ht1= util.getServiceMaterialList();
												ArrayList listOfId =(ArrayList)ht1.get("Ids");
												Integer id1=0; String desc1="";
												for(int ii=0;ii<listOfId.size();ii++){
													id1 = Integer.parseInt(listOfId.get(ii).toString());
													desc1 = ht1.get(id1).toString();	  %>
													<option value="<%=id1%>"><%=desc1%></option>
        <% 										}
											}
										}catch(Exception ex){out.println("");}%>
										<OPTION value=""></OPTION>
									</SELECT>
		<%						}else{	%>
									<input type="hidden" name="service" id="service" value="<%=vo.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>" />
									<input type="text" name="Input4" id="Input4" value="<%=vo.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>" <%=readonly%>/>
		<%						}		%>
							</td>
						</tr>
						<tr >
							<td align="left">Physician Name <span class="mandatory">*</span></td>
							<td>
								<SELECT id="surgeonName" name="surgeonName" class="input_field_mdropdown validate[required]"  onfocus="getDoctorListForDept(document.getElementById('department').value,'surgeonName')">
									<OPTION value="">Select</OPTION>     
		<% 							long empId  = 0;
									if( vo.getEmpDetailsTbl() != null) {
										empId = vo.getEmpDetailsTbl().getEmployeeId();
									}
									///int deptId			=	0;	
									//if(vo.getMasterDepartmentTblByDepartmentId() != null) {
									//	deptId			=	vo.getMasterDepartmentTblByDepartmentId().getDeptId();
									//}
									try{
										Hashtable ht= util.getEmpEndoCathLab();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString(); 
											if(empId== id) {  %>		
												<option value="<%=id%>" selected> <%=desc%></option>
		<%									}else {     %>
												<option value="<%=id%>"><%=desc%></option>
		<% 									}
										}
									}catch(Exception ex){out.println("");}%>
								</select>
							</td>
							<td align="left">Anesthesiologist</td>
							<td>
								<SELECT id="anesthetist" name="anesthetist" class="input_field_mdropdown validate[optional]" >
									<OPTION value="">Select</OPTION>     
		<% 							long empId1  = 0;
									if( vo.getEmpDetailsTblByAnesthesiologistId() != null) {
										empId1 = vo.getEmpDetailsTblByAnesthesiologistId().getEmployeeId();
									}
									//int deptId1			=	0;	
									//if(vo.getMasterDepartmentTblByDepartmentId() != null) {
										//deptId1			=	vo.getMasterDepartmentTblByDepartmentId().getDeptId();
									//}
									try{
										Hashtable ht= util.getAnesthesiologistListForOT();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString(); 
											if(empId1== id) {  %>		
												<option value="<%=id%>" selected> <%=desc%></option>
		<%									}else {     %>
												<option value="<%=id%>"><%=desc%></option>
		<% 									}
										}
									}catch(Exception ex){out.println("");}%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="left">Additional Physician Name-1</td>
							<td>
								<SELECT id="surgeonNameS1" name="surgeonNameS1" class="input_field_mdropdown validate[optional]" >
									<OPTION value="">Select</OPTION>     
		<% 							long empId11  = 0;
									if( vo.getEmpDetailsTblAddSurgeon1() != null) {
										empId11 = vo.getEmpDetailsTblAddSurgeon1().getEmployeeId();
									}
									try{
										Hashtable ht= util.getEmpEndoCathLab();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString(); 
											if(empId11== id) {  %>		
												<option value="<%=id%>" selected> <%=desc%></option>
		<%									}else {     %>
												<option value="<%=id%>"><%=desc%></option>
		<% 									}
										}
									}catch(Exception ex){out.println("");}%>
								</select>
							</td>
							<td align="left">Additional Physician Name-2</td>
							<td>
								<SELECT id="surgeonNameS2" name="surgeonNameS2" class="input_field_mdropdown validate[optional]" >
									<OPTION value="">Select</OPTION>     
		<% 							long empId12  = 0;
									if( vo.getEmpDetailsTblAddSurgeon2() != null) {
										empId12 = vo.getEmpDetailsTblAddSurgeon2().getEmployeeId();
									}
									try{
										Hashtable ht= util.getEmpEndoCathLab();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString(); 
											if(empId12== id) {  %>		
												<option value="<%=id%>" selected> <%=desc%></option>
		<%									}else {     %>
												<option value="<%=id%>"><%=desc%></option>
		<% 									}
										}
									}catch(Exception ex){out.println("");}%>
								</select>
							</td>
						</tr>
						<tr>	
							<td>Endoscopy Room<span class="mandatory">*</span></td>
							<td>
								<SELECT id="activityArea" name="activityArea" class="input_field_mdropdown validate[required]">
									<OPTION value="">Select</OPTION>     
		<%							Integer roomId  = 0;
									if( vo.getMasterActivityAreaTbl() != null) {
										roomId = vo.getMasterActivityAreaTbl().getActivityAreaId();
									}
									try {
										Hashtable ht= util.getActivityAreaListForED();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";
										for(int i=0;i<listOfIds.size();i++) {
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString(); %>	
									       <option value="<%=id%>" <%=roomId.equals(id) ? "selected" : "" %>><%=desc.toUpperCase()%></option>
									<%	}
									}catch(Exception ex){out.println("");}%>     
								</SELECT>
							</td>
							<td align="left">Diagnosis<span class="mandatory"></span></td>
							<%String diag="";
							if(vo!=null && vo.getDiagnosis()!=null && !vo.getDiagnosis().equals("null")){
								diag=vo.getDiagnosis();
							}%>
							<td ><textarea maxlength="200" id="diagnosis" maxlength="200"name="diagnosis" cols="30" rows="1	" textarea style="overflow:auto" align='left'><%=diag%></textarea></td>
						</tr>
							<%				String DATE_FORMAT      =   "dd/MM/yyyy";
											java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);
											String procDate = "";
											if(vo.getReqDate() != null) {
												procDate = sdf.format(vo.getReqDate());					
											}else{
												Date d= new Date();
													procDate=sdf.format(d);
											}	 %>
						<tr >
							<td align=left>Procedure Date<span class="mandatory">*</span> </td>	
							<td><input type="text"  id="procedureDate" size="11" name="procedureDate" class="term input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker"  value="<%=procDate%>" onChange="changeTimes();"/></td>
							<td>Anesthesia Method</td>
							<td>
								<select id="anesthesiaMethod" name="anesthesiaMethod" class="input_field_mdropdown validate[optional]">
									<option value="">Select</option>
		<% 							Integer anestiaMethod  = 0;
									if(request.getAttribute("requestVO") != null) { 
										if(vo.getAnesthesiaMethodId()!=null && vo.getAnesthesiaMethodId() != "" && !vo.getAnesthesiaMethodId().equals("")) {
											anestiaMethod = Integer.parseInt(vo.getAnesthesiaMethodId());
										}
									}
									try {
										Hashtable ht= util.getAnesthesiaMethodList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";
										for(int i=0;i<listOfIds.size();i++) {
											id 		= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 	= 	ht.get(id).toString();
											if(anestiaMethod.equals(id)) {  %>		
												<option value="<%=id%>" selected> <%=desc%></option>
		<%									}else {     %>
												<option value="<%=id%>"><%=desc%></option>
		<%									} 
										} 
									}catch(Exception ex){out.println("");}%>
								</select>	
							</td>
						</tr> 
						<tr >
							<td >Procedure Start Time<span class="mandatory">*</span></td>
							<td ><input type="text" class="input_field_medium validate[required]" id="timepicker1" size=11 maxlength=8 ONBLUR="validateDatePicker(this);checkTimes('')" name="procedureTime" value="<% if(request.getAttribute("requestVO") != null) { %> <%=vo.getReqTime()%> <%} %>" readonly="readonly"/>
								<IMG src="images/timepicker2.gif" ALT="Pick a Time!" width="30" height="20" BORDER="0" STYLE="cursor:hand" onClick="selectTime(this,timepicker1)" valign="absmiddle"></td>
							<td align=left>Estimated Time <span class="mandatory">*</span></td>
							<td >
								<SELECT id="hour" name="hour" class="input_field_dropdown  validate[required]" onchange="checkPreviousBookedTime()">
									<OPTION VALUE=""></OPTION>
        <%							for(int hh=0;hh<=23;hh++){%>
										<OPTION value="<%=hh%>"><%=hh%></OPTION>
        <%							}%>
								</select>&nbsp;(hh)&nbsp;
								<SELECT id="min" name="min" class="input_field_dropdown validate[required]" onBlur="checkPreviousBookedTime();checkZeroHour();">
									<OPTION VALUE=""></OPTION>
		<%							for(int ss=0;ss<=59;ss++){%>
										<OPTION value="<%=ss%>"><%=ss%></OPTION>
		<%							}	%>
								</select>&nbsp; (mm)
							</td>
						</tr>
						<tr >
							<td align=left>Comments<span class="mandatory"></span></td>
							<td ><textarea  id="comments" name="comments" cols="30" rows="3" maxlength="200" textarea style="overflow:auto" align='left'><%if(request.getAttribute("requestVO") != null && vo.getComments()!=null){%><%=vo.getComments()%><%}%></textarea></td>
							<td >Special Instruments</td>
							<td ><textarea  maxlength="200" id="specialInstruments" name="specialInstruments" cols="30" rows="3"  textarea style="overflow:auto"><%if(request.getAttribute("requestVO") != null && vo.getSpecialInstrumentRequired()!=null){%><%=vo.getSpecialInstrumentRequired()%><%}%></textarea></td>
						</tr>
						<TH class="tblFooters" align="right" colSpan="4">  
		<%					String savedis="";
							if(request.getAttribute("saveDisable")!=null){
								savedis = (String)request.getAttribute("saveDisable");
								if(request.getAttribute("disableUpdate")==null){%>  
									<input type="button" value="Update" onClick="checkTimes('final');set('updateEndoRequest');" /> 
									<input type="button" id="reset" name="reset" value="Reset" onclick="resetValues();"/>
									
		<%						}
							} else {%>  
								<input type="button" value="Save"  id="save" name="save"
onclick="if(checkTimes('final')){console.log('checkTimes true');set('saveEndoRequest');document.getElementById('save').disabled=true}else{ console.log('checkTimes false');document.getElementById('save').disabled=false;return false;}" 								/> 
								<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#createRequestForm').validationEngine('hideAll');"/>
		<% 					} 	%>
						</TH>
						<input type="hidden" name="endTime" id="endTime" />	
						<input type="hidden" name="dispatch" id="dispatch" />
						<input type="hidden" name="serviceDesc" id="serviceDesc" />
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					</TABLE>
				</FORM>
			</div>
		</div>
	</BODY>