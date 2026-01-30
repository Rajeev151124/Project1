<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.OtRequestDetailsTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.*" %>  
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="vo" class="com.cgsl.neura.bean.OtRequestDetailsTbl" scope="page" />
<%  SimpleDateFormat formatter 	 		= 	new SimpleDateFormat("dd/MM/yyyy");
	%>
	<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
	%>
	<head>
		<style>
		html, body {
                overflow-y: auto;
                }
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script LANGUAGE="JavaScript" SRC="js/timepicker.js"></script>
		<script>
	
			$(function() {
				$('#procedureDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					constrainInput: true						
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
				var value2=document.getElementById('patientId').value;
				targetWin = window.open('changeHistory.jsp?name=OT Request ID&id='+value+'&id2='+value2+'&tableName=ot_request_details_tbl','127','width=500,height=300');
				targetWin.focus();
			}
		//Added by Ashok for check timings based on dates	
	function checkTimes(save) {
			if (save == "") { 
				if ($('#hour').val() != "") {
				$("select[name='hour'] option[value='']").attr("selected", true);
				$("select[name='min'] option[value='0']").attr("selected", true);
				}
			}

		var date = new Date();
		var cur_date = date.getDate();
		var cur_month = date.getMonth() + 1;
		var cur_year = date.getFullYear();
    
		cur_month = cur_month < 10 ? "0" + cur_month : cur_month;
		cur_date = cur_date < 10 ? "0" + cur_date : cur_date;

		var curDate = cur_date + '/' + cur_month + '/' + cur_year;

		var selectedDate = document.getElementById("procedureDate").value;

		if (selectedDate == curDate) {
      
        var curHour = date.getHours();
        var curMin = date.getMinutes();
        var time1 = document.getElementById("timepicker1").value;
        
				if (time1) {
				var timeParts = time1.split(" ");
				var selectedTime = timeParts[0].split(":");
				var selectedHour = parseInt(selectedTime[0]);
				var selectedMinute = parseInt(selectedTime[1]);
				var ampm = timeParts[1];

           
					if (ampm === "am" && selectedHour === 12) {
					selectedHour = 0; 
					} else if (ampm === "pm" && selectedHour !== 12) {
					selectedHour += 12; 
					}

           
					if (selectedHour < curHour || (selectedHour === curHour && selectedMinute < curMin)) {
					showAlert('Select current/Future Time');
					document.getElementById("timepicker1").value = "";
					return false;
					}
				}
		} else if (new Date(selectedDate.split('/').reverse().join('-')) > new Date()) {
      
       
        return true;  
		} else if (new Date(selectedDate.split('/').reverse().join('-')) < new Date()) {
        
     //   showAlert('Cannot select past dates');
        document.getElementById("timepicker1").value = "";
        return false;
		}

		return true; 
	}

function showAlert(message) {
    jQuery.blockUI({
        theme: true,
        title: 'OT Request Form',
        message: message,
        timeout: 2000
    });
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
				<%	}else{	%>
						getOTStatus(actId,procDate,strtTime,endTime,"");
				<%	}	%>
					
				}else{//If some fields empty make this also empty
					$("select[name='hour'] option[value='']").attr("selected", true);
					$("select[name='min'] option[value='0']").attr("selected", true);
				}
			}
			
			function getOTStatus(actId,procDate,strtTime,endTime,patId){
				var jqxhr = $.post("ajaxAction.do?dispatch=checkPreviousOTBlockedSlots", {type: "data", activityArea1:actId,date1:procDate,frmTime1:strtTime,toTime1:endTime,patId1:patId,success: function (data){} })
								.done(function(responseText) { 
									if(responseText == "true") {
										jQuery.blockUI({ 
											theme:     true, 
											title:    'OT Request Form', 
											message:  'Prodedure Is Already Scheduled In This Time Frame', 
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
			
			function ResetPage(){
				location.reload();
			}
			
			function set(target) { 
					$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.createRequestForm.dispatch.value=target;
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
			
			function loadValues(){
			<% 	if(request.getAttribute("requestVO") != null) {
					vo = (OtRequestDetailsTbl)request.getAttribute("requestVO");
					SimpleDateFormat format = new SimpleDateFormat("HH:mm:ss");	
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
					$("#timepicker1").val('<%=strtTime%>');
					$("#endTime").val('<%=endTime1%>');
			<%	}					
				String readonly ="";
				if(request.getAttribute("saveDisable")!=null) {
					readonly = "readonly";
				}	%>
			}
		
			$(document).ready(function (){
				$("#department option[value='1525']").hide();
				$("#createRequestForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%  String msg = "";
					if(request.getAttribute("status")!=null){				 
					  msg = request.getAttribute("status").toString();%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'OT Request Form', 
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
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForOT",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
						if(ui.item.packageName!=""){
							document.getElementById("patIPDPackage").innerHTML=ui.item.packageName;	
						}
						//alert("package-----"+ui.item.packageName);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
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
			}
			 
			 window.onload = function(){
				 var comments = document.getElementById("comments");
				  var specialInstruments = document.getElementById("specialInstruments");
				 comments.onkeyup = function(evt){
					 enterEventHandler(evt);
				 };
				 
				 specialInstruments.onkeyup = function(evt){
					 enterEventHandler(evt);
				 };
			 };
			 
			 function enterEventHandler(evt){
				 evt = evt ||nwindow.event;
					 if(evt.keyCode == 13){
						 evt.preventDefault();
						 const textArea1 = evt.target;
						 const start = textArea1.selectionStart;
						 const end = textArea1.selectionEnd;
						 const text = textArea1.value;
						 textArea1.value = text.substring(0, start)+ "" + text.substring(end);
						 textArea1.selectionStart = textArea1.selectionEnd = start +1;
					 }
			 }
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div id="titletxt" style="">
					<h3>OT Request Form</h3>    
				</div>
				<FORM name="createRequestForm" id="createRequestForm" action="requestForm.do" method="post">
					<TABLE width="100%">
						<TR >
							<TD align=left width='20%'>Package Name</TD>
							<TD>
								:<label id="patIPDPackage" name="patIPDPackage">-</label>
							</td>
							<TD></td>
							<TD></td>
						</tr>
						<TR >
							<TD align=left width='20%'>Patient ID<span class="mandatory">*</span></TD>
							<TD ><input type="hidden" id="status" name="status" value="<%=vo.getStatus()%>"/>
								<input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]" value="<%if(request.getAttribute("requestVO") != null) { %><%=vo.getPatientDetailsTbl().getPatientId()%><%} %>" maxlength="14" <%=readonly%>/>
		<%						if(readonly.equals("")) {%>
									<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
		<%						}	%>
								<input type="hidden" id="otRequestId" name="otRequestId" value="<%=vo.getOtRequestId()%>" ></td>
							<TD>Booking Type <span class="mandatory">*</span></td>
							<TD><%if(request.getAttribute("requestVO") == null) { %>
									<SELECT id="bookingType" name="bookingType" class="input_field_mdropdown validate[required]">
										<OPTION value="">Select</OPTION>       
										<option value="DayCare">Day Care</option>
										<option value="Emergency">Emergency</option>
										<option value="Planned">Planned</option>
									</select>
		<% 						}else { %>
									<input type="text" name="bookingType" id="bookingType" value="<%=vo.getBookingType()%>" <%=readonly%>/>
		<%  					}	%>
							</td>
						</tr>
						<TR >
							<TD width="13%" align=left>Requested Speciality <span class="mandatory">*</span></TD>
							<TD width="26%" >
		<%						if(vo.getMasterDepartmentTblByReqDepartmentId() == null) { %>
									<SELECT id="requestedDepartment" name="requestedDepartment" class="input_field_mdropdown validate[required]">
										<OPTION value="">Select</OPTION>       
        <%								try {
											Hashtable ht		=	util.getDepartmentListByCondition();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											Integer id = 0; String desc="";
											for(int i=0;i<listOfIds.size();i++) {
												id   = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();  %>
												<option value="<%=id%>"><%=desc%></option>
        <% 							 		}
										}catch(Exception ex){out.println("");}%>
									</select>
		<%						}else{	%>
									<input type="hidden" name="requestedDepartment" id="requestedDepartment" value="<%=vo.getMasterDepartmentTblByReqDepartmentId().getDeptId()%>" />
									<input type="text" name="Input" id="Input" value="<%=vo.getMasterDepartmentTblByReqDepartmentId().getDepartmentDesc()%>" <%=readonly%>/>
		<% 		 				}	  %>
							</TD>
							<TD width="18%" >Service Group <span class="mandatory">*</span></TD>
							<TD width="36%" >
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
							</TD>
						</tr>	
						<TR >
							<TD align=left>Speciality <span class="mandatory">*</span></TD>
							<TD align="left" >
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
							</TD>
							<TD align="left" >Procedure <span class="mandatory">*</span></TD>
							<TD align="left" >
		<%						if(vo.getMsMatServiceHeaderSpTbl() == null){ %>
									<SELECT id="service" name="service" class="input_field_mdropdown validate[required]"  >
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
							</TD>
						</tr>
						<TR >
							<TD align=left>Main Surgeon <span class="mandatory">*</span></TD>
							<TD >
								<SELECT id="surgeonName" name="surgeonName" class="input_field_mdropdown validate[required]" >
									<OPTION value="">Select</OPTION>     
		<% 							long empId  = 0;
									if( vo.getEmpDetailsTbl() != null) {
										empId = vo.getEmpDetailsTbl().getEmployeeId();
									}
									int deptId			=	0;	
									if(vo.getMasterDepartmentTblByDepartmentId() != null) {
										deptId			=	vo.getMasterDepartmentTblByDepartmentId().getDeptId();
									}
									try{
										Hashtable ht= util.getSurgeonListForOT();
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
							</TD>
							<TD align=left>Anesthesiologist</TD>
							<TD >
								<SELECT id="anesthetist" name="anesthetist" class="input_field_mdropdown" >
									<OPTION value="">Select</OPTION>     
		<% 							long empId1  = 0;
									if( vo.getEmpDetailsTblByAnesthesiologistId() != null) {
										empId1 = vo.getEmpDetailsTblByAnesthesiologistId().getEmployeeId();
									}
									int deptId1			=	0;	
									if(vo.getMasterDepartmentTblByDepartmentId() != null) {
										//deptId1			=	vo.getMasterDepartmentTblByDepartmentId().getDeptId();
									}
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
							</TD>
						</TR>
						<TR>	
							<TD>OT Room<span class="mandatory">*</span></TD>
							<TD>
								<SELECT id="activityArea" name="activityArea" class="input_field_mdropdown validate[required]">
									<OPTION value="">Select</OPTION>     
		<%							Integer roomId  = 0;
									if( vo.getMasterActivityAreaTbl() != null) {
										roomId = vo.getMasterActivityAreaTbl().getActivityAreaId();
									}
									try {
										Hashtable ht= util.getActivityAreaListForOT();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";
										for(int i=0;i<listOfIds.size();i++) {
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(roomId.equals(id)) {  %>		
												<option value="<%=id%>" selected> <%=desc%></option>
		<%									}else {      %>
												<option value="<%=id%>"><%=desc%></option>
		<%									}
										}
									}catch(Exception ex){out.println("");}%>     
								</SELECT>
							</TD>
							<TD align=left>Diagnosis<span class="mandatory"></span></TD>
							<%String diag="";
							if(vo!=null && vo.getDiagnosis()!=null && !vo.getDiagnosis().equals("null")){
								diag=vo.getDiagnosis();
							}%>
							<TD ><textarea id="diagnosis" name="diagnosis" cols="30" rows="1"  style=" height: 44px; width:158px; " align='left'><%=diag%></textarea></TD>
						</TR>
		<%				String DATE_FORMAT      =   "dd/MM/yyyy";
						java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat(DATE_FORMAT);
						String procDate = "";
						if(vo.getReqDate() != null) {
							procDate = sdf.format(vo.getReqDate());					
						}	 %>
						<TR >
							<TD align=left>Procedure Date<span class="mandatory">*</span> </td>	
							<TD><input type="text" class="input_field_medium validate[required , custom[custdate]] text-input datepicker" id="procedureDate" size="11" name="procedureDate" value="<%=procDate%>" readonly="readonly"/></td>
							<TD>Anesthesia Method<span class="mandatory">*</span></td>
							<TD>
								<select id="anesthesiaMethod" name="anesthesiaMethod" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
		<% 							Integer anestiaMethod  = 0;
									if(request.getAttribute("requestVO") != null) { 
										if(vo.getAnesthesiaMethodId() != "" && !vo.getAnesthesiaMethodId().equals("")) {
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
						<TR >
							<TD >Procedure Start Time<span class="mandatory">*</span></TD>
							<TD ><input type="text" class="input_field_medium validate[required]" id="timepicker1" size=11 maxlength=8 ONBLUR="validateDatePicker(this);checkTimes('')" name="procedureTime" value="<% if(request.getAttribute("requestVO") != null) { %> <%=vo.getReqTime()%> <%} %>" readonly="readonly"/>
								<IMG src="images/timepicker2.gif" ALT="Pick a Time!" width="30" height="20" BORDER="0" STYLE="cursor:hand" onClick="selectTime(this,timepicker1)" valign="absmiddle"></TD>
							<TD align=left>Estimated Time <span class="mandatory">*</span></TD>
							<TD >
								<SELECT id="hour" name="hour" class="input_field_dropdown  validate[required]" onchange="checkPreviousBookedTime()">
									<OPTION VALUE=""></OPTION>
        <%							for(int hh=0;hh<=23;hh++){%>
										<OPTION value="<%=hh%>"><%=hh%></OPTION>
        <%							}%>
								</select>&nbsp;(hh)&nbsp;
								<SELECT id="min" name="min" class="input_field_dropdown validate[required]" onchange="checkPreviousBookedTime()">
									<OPTION VALUE="0"></OPTION>
		<%							for(int ss=1;ss<=59;ss++){%>
										<OPTION value="<%=ss%>"><%=ss%></OPTION>
		<%							}	%>
								</select>&nbsp; (mm)
							</TD>
						</TR>
						<TR >
							<TD align=left>Comments<span class="mandatory"></span></TD>
							<TD ><textarea id="comments" name="comments" cols="30" rows="3" textarea style="overflow:auto" align='left' ><%if(request.getAttribute("requestVO") != null){%><%=vo.getComments()%><%}%></textarea></TD>
							<TD >Special Instruments</TD>
							<%String spInst="";
							if(vo!=null && vo.getSpecialInstrumentRequired()!=null && !vo.getSpecialInstrumentRequired().equals("null")){
								spInst=vo.getSpecialInstrumentRequired();
							}%>
							<TD ><textarea id="specialInstruments" name="specialInstruments" cols="30" rows="3"  textarea style="overflow:auto"><%=spInst%></textarea></TD>
						</TR>
						<TH class=tblFooters align=right colSpan="4">  
		<%					String savedis="";
							if(request.getAttribute("saveDisable")!=null){
								savedis = (String)request.getAttribute("saveDisable");
								if(request.getAttribute("disableUpdate")==null){%>  
									<input type="submit" value="Update" class="addPointerEvents" onClick="checkTimes('final');set('updateOTRequest');" /> 
									<input type="reset" id="reset" name="reset" value="Reset" onclick="ResetPage();"/>
									<input type="button" value="View History" onClick="viewHistory()"/>
		<%						}
							} else {%>  
								<input type="submit" value="Save" class="addPointerEvents" onclick="checkTimes('final');set('saveOTRequest');" /> 
								<input type="reset" id="reset" name="reset" value="Reset" onclick="ResetPage();"/>
		<% 					} 	%>
						</TH>
						<input type="hidden" name="endTime" id="endTime" />	
						<input type="hidden" name="dispatch" id="dispatch" />
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					</TABLE>
				</FORM>
			</div>
		</div>
	</BODY>