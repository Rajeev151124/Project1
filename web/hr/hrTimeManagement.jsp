<%@page import="com.google.gson.JsonArray"%>
<%@ page import="org.apache.commons.codec.binary.Base64" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl" %>
<%@ page import="com.cgsl.neura.bean.EpisodeDetailsTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import=" java.lang.Math" %>
<%@page import="com.cgsl.neura.bean.IndentVO"%>
<%@ page import="com.cgsl.neura.hrBean.EmpShiftDetailsTimingsTbl" %>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<%@ page import="com.cgsl.neura.hrBean.EmpMonthAttendanceTbl" %>
<jsp:useBean id="shiftForm" class="com.cgsl.neura.hrBean.EmpShiftDetailsTimingsTbl" scope="page" />
<jsp:useBean id="levForm" class="com.cgsl.neura.hrBean.EmpMonthAttendanceTbl" scope="page" />

<% HrUtility util = HrUtility.getInstance(); 
   UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");

   
      ArrayList list	=	new ArrayList();
   System.out.println("--------------"+request.getAttribute("holidayList"));
   if(request.getAttribute("holidayList")!=null){
	   list	=	(ArrayList)request.getAttribute("holidayList");
	}   


   SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");

   %>
   <style>
 .holidayColor{
		width:70%; 
		border-collapse:collapse; 
	}
	.holidayColor{
		align: centre;
	}
	.holidayColor td{ 
		padding:7px; border:#4e95f4 1px solid;
	}
	/* provide some minimal visual accomodation for IE8 and below */
	.holidayColor tr{
		background: #b8d1f3;
	}
	/*  Define the background color for all the ODD background rows  */
	.holidayColor tr:nth-child(odd){ 
		background: #b8d1f3;
	}
	/*  Define the background color for all the EVEN background rows  */
	.holidayColor tr:nth-child(even){
		background: #dae5f4;
	}
   </style>

<html>
	<head>
		<link href="css/tab.webfx.css " type="text/css" rel="stylesheet">
		<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
		<style>
			A:link {color:black;}
			A:visited {color:black;}
			A:active {color:black;}
			A:hover {color: red;}
		</style>
		<script>
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				
				$("#shiftperForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				getShiftDts();

				
				$("#holidayForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});				
				holidayData();// for non ajax calls

				$("#levperForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
				getLevDts();

			});
			function set(target){
				document.saveForm.dispatch.value	=	target;
			}
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Time Management</h3>
				</div> 
				<form name="shiftperForm" id="shiftperForm"  method="post" action="timeManagementAction.do">
					<div class="webfx-main-body">
						<!-- begin tab pane -->
						<div class="tab-pane" id="article-tab">
							<script type="text/javascript">
								tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
							</script>
							<!--  BEGIN OF Shift Timings  -->
							<div class="tab-page" id="usage-page" >
								<h2 id="tab1" class="tab">Shift Timings</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "usage-page" ) );
								</script>
								<script>
									$(function() {
										$('#startDate').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
									   
									   $('#endDate').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
								   });
								</script>
								
								
								<script>		
									
									$(function() {
												var date = new Date();
												var currentMonth = date.getMonth();
												var currentDate = date.getDate();
												var currentYear = date.getFullYear();
											   $('#shiftStartDate').datepicker({ 
													maxDate: new Date,
													dateFormat: 'dd/mm/yy',
													changeMonth: true,
													changeYear: true,
													yearRange: "-100:+0",
													onClose: function(dateText, inst) {
														$(this).focus();
													}
											   });

											   
											});
									$(function() {
										   $('#shiftEndDate').datepicker({ 
												minDate:0,
												dateFormat: 'dd/mm/yy',
												
										   });

										 });
											$(function() {
												var date = new Date();
												var currentMonth = date.getMonth();
												var currentDate = date.getDate();
												var currentYear = date.getFullYear();
											   $('#dOB1').datepicker({ 
													maxDate: new Date,
													dateFormat: 'dd/mm/yy',
													changeMonth: true,
													changeYear: true,
													yearRange: "-100:+0",
													onClose: function(dateText, inst) {
														$(this).focus();
													}
											   });
											   
											});
									$(function() {
												var date = new Date();
												var currentMonth = date.getMonth();
												var currentDate = date.getDate();
												var currentYear = date.getFullYear();
											   $('#actualDateofBirth').datepicker({ 
													maxDate: new Date,
													dateFormat: 'dd/mm/yy',
													changeMonth: true,
													changeYear: true,
													yearRange: "-100:+0",
													onClose: function(dateText, inst) {
														$(this).focus();
													}
											   });
											   
											});
										$(function() {
												var date = new Date();
												var currentMonth = date.getMonth();
												var currentDate = date.getDate();
												var currentYear = date.getFullYear();
											   $('#examinationDate').datepicker({ 
													maxDate: new Date,
													dateFormat: 'dd/mm/yy',
													changeMonth: true,
													changeYear: true,
													yearRange: "-100:+0",
													onClose: function(dateText, inst) {
														$(this).focus();
													}
											   });
											   
											});	
										$(function() {
												var date = new Date();
												var currentMonth = date.getMonth();
												var currentDate = date.getDate();
												var currentYear = date.getFullYear();
											   $('#lastExamination').datepicker({ 
													maxDate: new Date,
													dateFormat: 'dd/mm/yy',
													changeMonth: true,
													changeYear: true,
													yearRange: "-100:+0",
													onClose: function(dateText, inst) {
														$(this).focus();
													}
											   });
											   
											});	
										
									function dynamicCal(iteration) {
										$('#dOB'+iteration).datepicker({ 
											minDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true
										});
										
									}
									$(function() {
										var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
										previousValue = "";
										$( "#shiftEmpId" ).autocomplete({
											minLength: 3,
											source: "hrAjaxAction.do?dispatch=searchEmployeeDetails",
											open: function(event, ui) {
											$(this).autocomplete("widget").css({
												"width": 600
											});					
											},
											select: function( event, ui ) {
												$(" #shiftEmpId ").val( ui.item.id );												
												document.getElementById("shiftEmpId").readOnly=true;
												$( "#shiftEmpName" ).val( ui.item.name );
												document.getElementById("shiftEmpName").readOnly=true;
												
												return false;
											},
											change: function( event, ui ) {
												if(ui.item==null){
													document.getElementById("shiftEmpId").value='';
													document.getElementById("shiftEmpName").value='';
													
													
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
											.append( "<a>" + item.id + "-" + item.name + "</a>" )
											.appendTo( ul );
											
										};	
										
									});
							function getShiftDts(){
									
									<%			
											    if (request.getAttribute("empperBean")!= null) { 
											    	shiftForm =	(EmpShiftDetailsTimingsTbl)request.getAttribute("empperBean");
													if(shiftForm.getEmployeeProfDetailsTbl().getEmployeeId()!=null){%>
														document.getElementById("shiftEmpId").value='<%=shiftForm.getEmployeeProfDetailsTbl().getEmployeeId()%>'
											<%		}else{%>
														document.getElementById("shiftEmpId").value='';
											<%		} %>
											<%		String fullName	=	"";
													fullName = util.getEmpFullName(shiftForm.getEmployeeProfDetailsTbl());
														  %>
														  document.getElementById("shiftEmpName").value	=	'<%=fullName%>';
											<%		if(shiftForm.getMasterHrDepartmentTbl()!=null){%>
														$("select[name='shiftDepartment'] option[value='<%=shiftForm.getMasterHrDepartmentTbl().getDeptHrId()%>']").attr("selected", true);
											<%		}else{%>
														$("select[name='shiftDepartment'] option[value='']").attr("selected", true);
											<%		}if(shiftForm.getMasterPositionTbl()!=null){%>
														$("select[name='shiftPosition'] option[value='<%=shiftForm.getMasterPositionTbl().getPositionId()%>']").attr("selected", true);
											<%		}else{%>
														$("select[name='shiftPosition'] option[value='']").attr("selected", true);
											<%		}if(shiftForm.getShiftStartDate()!=null){%>
														document.getElementById("shiftStartDate").value='<%=sdf.format(shiftForm.getShiftStartDate())%>'
											<%		}else{%>
														document.getElementById("shiftStartDate").value=''
											<%		}if(shiftForm.getShiftEndDate()!=null){%>
														document.getElementById("shiftEndDate").value='<%=sdf.format(shiftForm.getShiftEndDate())%>'
											<%		}else{%>
														document.getElementById("shiftEndDate").value=''
											<%		}if(shiftForm.getMasterShiftTimingTbl()!=null){%>
														$("select[name='shiftid'] option[value='<%=shiftForm.getMasterShiftTimingTbl()%>']").attr("selected", true);
											<%		}else {%>
														$("select[name='shiftid'] option[value='']").attr("selected", true);
											<%		}if(shiftForm.getWeeklyWorkingDays()!=null){%>
														document.getElementById("weeklyWorkDays").value='<%=shiftForm.getWeeklyWorkingDays()%>'
											<%		}else{%>
														document.getElementById("weeklyWorkDays").value='';
											<%		}if(shiftForm.getDailyWorkingHours()!=null){%>
														document.getElementById("dailyWorkHrs").value='<%=shiftForm.getDailyWorkingHours()%>'
											<%		}else{%>
														document.getElementById("dailyWorkHrs").value='';
											<%		}if(shiftForm.getWeeklyWorkingHours()!=null){%>
														document.getElementById("weeklyWorkHrs").value='<%=shiftForm.getWeeklyWorkingHours()%>'
											<%		}else{%>
														document.getElementById("weeklyWorkHrs").value='';
											<%		}if(shiftForm.getMonthlyWorkingHours()!=null){%>
														document.getElementById("monthlyWorkHrs").value='<%=shiftForm.getMonthlyWorkingHours()%>'
											<%		}else{%>
														document.getElementById("monthlyWorkHrs").value='';
											<%		}if(shiftForm.getMonthlyWorkingDays()!=null){%>
														document.getElementById("monthlyWorkDays").value='<%=shiftForm.getMonthlyWorkingDays()%>'
											<%		}else{%>
														document.getElementById("monthlyWorkDays").value='';
											<%		}if(shiftForm.getEmpShiftDetailsId()!=null){%>
														document.getElementById("timeshiftEmpId").value='<%=shiftForm.getEmpShiftDetailsId()%>'
											<%		}else{%>
														document.getElementById("timeshiftEmpId").value=''
											<%		} %>
														document.getElementById("shiftSave").disabled	=	true;
											<%	 } else{%>
														document.getElementById("shiftUpdate").disabled	=	true;
													<%	}%>
									}
						
					
								
							   function setShiftDts(target){
											
												if(document.getElementById("shiftEmpId").value==''){
													
														jQuery.blockUI( { 
															theme:     true, 
															title:    'Personal Details', 
															message:  'Please Select Employee Id', 
															timeout:   2000 
														});
														return false;
													}
												
										   
										   if(document.getElementById("shiftEmpId").value){
											
											  document.shiftperForm.dispatch.value=target;
											  document.shiftperForm.submit();
														 }else{
											  return false;
										  }
													
												
												} 
								

								function getCalculation() {
								
										var dailyWorkHrs = document.getElementById('dailyWorkHrs').value;
										var weeklyWorkDays = document.getElementById('weeklyWorkDays').value;
										var monthlyWorkDays = document.getElementById('monthlyWorkDays').value;
										
											if(document.getElementById('dailyWorkHrs').value != "" || document.getElementById('weeklyWorkDays').value != "" || document.getElementById('monthlyWorkDays').value != "") {
												tot = dailyWorkHrs*(weeklyWorkDays);
												total =dailyWorkHrs*(monthlyWorkDays);
												
												
											
										}
										document.getElementById('weeklyWorkHrs').value = tot;
										document.getElementById('monthlyWorkHrs').value = total;
													
									}
									$(document).ready(function(){
									<% if(request.getAttribute("status")!=null){
											String status =(String)request.getAttribute("status");%>
											jQuery.blockUI( { 
									            theme:     true, 
									            title:    'Employee', 
									            message:  '<%=status%>', 
									            timeout:   2000 
									        });
									<%  } %>
							 });
								</script>
									<table width="100%" border="0">
										<tr>
											<td colspan="11"> 
												<table width="100%">
													<tbody>
														<tr align="left">
															<td>										
															<fieldset class="step">
															<legend>Shift Timings</legend>
															</fieldset>
															</td>
														</tr>
													</tbody>
												</table> 
												
												<table width="100%" border="0">
													<tr>
														<td  width="25%" align="right">Employee Id<span class="mandatory">*</span></td>
														<td><input type="text" id="shiftEmpId" name="shiftEmpId">
														<input type="button" width="10" id="persearch" name="persearch" value="Search" onClick="setShiftDts('searchShiftTimings');"></td>
														<td  width="25%" align="right">Employee Name </td>
														<td><input type="text" id="shiftEmpName" name="shiftEmpName"></td>
													</tr>	
																									
													<tr>
														<td width="25%" align="right">Department</td>
														<td><select  id="shiftDepartment" name="shiftDepartment" class="input_field_mdropdown validate[required]" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getDepartmentType();
												                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												                              int id				=	0; 
												                              String desc			=	"";
												                              if(listOfIds != null) {
													                             for(int i=0;i<listOfIds.size();i++) {
														                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														                             desc 		    = 	ht.get(id).toString();	%>
														                            <option value="<%=id%>"> <%=desc%></option>					 
									                              <%		}}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>
													     </td>	
														<td width="25%" align="right">Position</td>
														<td><select  id="shiftPosition" name="shiftPosition" class="input_field_mdropdown validate[required]" >
											              <option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getPositionType();
												                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												                              int id				=	0; 
												                              String desc			=	"";
												                              if(listOfIds != null) {
													                             for(int i=0;i<listOfIds.size();i++) {
														                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														                             desc 		    = 	ht.get(id).toString();	%>
														                            <option value="<%=id%>"> <%=desc%></option>					 
									                              <%		}}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>
													     </td>														
													</tr>													
													<tr> 
														<td  width="25%" align="right">Start Date</td>
														<td  width="25%" ><input type="text" id="shiftStartDate" name="shiftStartDate"/></td>
														<td  width="25%" align="right">End Date</td>
														<td  width="25%" ><input  class="input_field_medium validate[custom[custdate],future[#shiftEndDate]] text-input datepicker" type="text" id="shiftEndDate" name="shiftEndDate"  / >  
														</td>
													</tr>
													<tr>
														<td></td>
														<td align="right">Employee Shift Schedule</span></td>
														<td><select id="shiftSch"  name="shiftSch" class="input_field_mdropdown validate[optional]" >
															<option value="">Select</option>
									                              <%try {
												                              Hashtable ht		= 	util.getShiftSchedule();
												                              ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												                              int id				=	0; 
												                              String desc			=	"";
												                              if(listOfIds != null) {
													                             for(int i=0;i<listOfIds.size();i++) {
														                             id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														                             desc 		    = 	ht.get(id).toString();	%>
														                            <option value="<%=id%>"> <%=desc%></option>					 
									                              <%		}}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>
													     </td>													
													</tr>
													<tr>
														<td></td>
														<td align="right">Daily Working Hours</td>
														<td><input type="text" id="dailyWorkHrs" name="dailyWorkHrs"/></td>	
																										
													</tr>
													<tr>
														<td></td>
														<td align="right">Weekly Work Days<span class="mandatory">*</span></td>
														<td><input type="text" id="weeklyWorkDays" name="weeklyWorkDays"/></td>														
													</tr>
													<tr>
														<td></td>
														<td align="right">Monthly Working Days</td>
														<td><input type="text" id="monthlyWorkDays" name="monthlyWorkDays"/></td>														
													</tr>
													<tr>
														<td></td>
														<td align="right">Weekly Working Hours</td>
														<td><input type="text" id="weeklyWorkHrs" name="weeklyWorkHrs" onclick="getCalculation();"/></td>														
													</tr>
													
													<tr>
														<td></td>
														<td align="right">Monthly Working Hours</td>
														<td><input type="text" id="monthlyWorkHrs" name="monthlyWorkHrs"/></td>														
													</tr>
													<tr>
														<td colspan="100" align="right">
															<input type="button" id="shiftSave" value="SAVE" name="shiftSave" class="input_field_medium" onclick="setShiftDts('saveShiftTimings');"  />
															<input type="button" id="shiftUpdate" value="UPDATE" name="shiftUpdate" class="input_field_medium" onclick="setShiftDts('updateShiftTimings');" />
															 <input type="hidden" name="ShiftTimeId" id="ShiftTimeId"/>
														</td>
													</tr>
												</table>
											</td>
										</tr>										
									</table>
									<input type="hidden" id="timeshiftEmpId" name="timeshiftEmpId" />
									<input type="hidden" id="dispatch" name="dispatch" />
								</form>								
							</div>
							<!--  End Of Shift Timings Tab    -->
							<!--  Begin Of Holiday Calender  -->
							<div class="tab-page" id="api-page">
								<h2 id="tab2" class="tab">Holiday Calender</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "api-page" ) );
								</script>
								<form name="holidayForm" id="holidayForm"  method="post" action="timeManagementAction.do">
									<script>
								function holidayData(){
									$.ajax({
										type: "POST",
										url: "timeManagementAction.do?dispatch=getHolidayList",
										dataType:"json",
										success: function(data){
											if(data.Messages.length){												
												$.each(data.Messages, function(i,data){
													addRowToHolidaysTable(data);
												});
											}else{
												jQuery.blockUI( { 
													theme:     true, 
													title:    'Holiday Calander', 
													message:  'No Holidays', 
													timeout:   2000 
												});
											}
										}
									});
								}	
									
								
								function addRowToHolidaysTable(data) {
									var mlastRow=document.getElementById('holidaytbl').rows.length-1;
									var tbl = document.getElementById('holidaytbl');
									var lastRow = tbl.rows.length;
									var iteration = lastRow;
									var row = tbl.insertRow(lastRow);
									if(lastRow ==0)
									$(row).addClass('htbl'); 
									
									if(mlastRow==-1) {
										var cell0 = row.insertCell(0);
										var textNode = document.createTextNode('S.NO');
										cell0.appendChild(textNode);
										
										var cell1 = row.insertCell(1);
										var textNode = document.createTextNode(' Holiday Date');
										cell1.appendChild(textNode);
										
										var cell2 = row.insertCell(2);
										var textNode = document.createTextNode('Holiday Description');
										cell2.appendChild(textNode);
										
										var iteration = 1;
										var row = tbl.insertRow(1);
										mlastRow=0;
									}
									document.getElementById('HolidayTblLength').value=iteration;
									if(mlastRow>=0){
										// if there's no header row in the table, then iteration = lastRow + 1 
										// create a new cell  --0 or Index
										var cell0 = row.insertCell(0);
										var textNode = document.createTextNode(iteration);
										cell0.appendChild(textNode);
										
										var cell1 = row.insertCell(1);
										var textNode = document.createTextNode(data.holidaydt);
										cell1.appendChild(textNode);
										
										var cell2 = row.insertCell(2);
										var textNode = document.createTextNode(data.holidayDesc);
										cell2.appendChild(textNode);					
									}
								}
                        		</script>
									<table width="100%" >
										<tr>
											<td colspan="2">
												<table class="holidayColor" align="center" width="100%" id="holidaytbl">
												</table>
												<input type="hidden" name="HolidayTblLength" id="HolidayTblLength" value="0"/>
											</td>
										</tr>	
									</table>
									
									<input type="hidden" id="dispatch" name="dispatch" />
								</form>
							</div>
							<!--  END OF Consumption TAB  -->
							<form name="levperForm" id="levperForm"  method="post" action="timeManagementAction.do">			
							<div class="tab-page" id="apiemple-page">
								<h2 id="tab3" class="tab">Employee Leaves Earned</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "apiemple-page" ) );
								</script>
								<script>
								
								$(function() {
									var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
									previousValue = "";
									$( "#empLevId" ).autocomplete({
										minLength: 3,
										source: "employeeLeaveAction.do?dispatch=searchEmployeeLeaveDetails",
										open: function(event, ui) {
										$(this).autocomplete("widget").css({
											"width": 600
										});					
										},
										select: function( event, ui ) {
											$("#empLevId").val( ui.item.id );												
											document.getElementById("empLevId").readOnly=true;
											$("#empLevName").val( ui.item.name );
											document.getElementById("empLevName").readOnly=true;
											$("#casualLeave").val( ui.item.casualLeave );												
											document.getElementById("casualLeave").readOnly=true;
											$("#sickLeave").val( ui.item.sickLeave );
											document.getElementById("sickLeave").readOnly=true;
											$("#compOff").val( ui.item.compoff );
											document.getElementById("compOff").readOnly=false;						
											return false;
										},
										change: function( event, ui ) {
											if(ui.item==null){
												document.getElementById("empLevId").value='';
												document.getElementById("empLevName").value='';
											//	document.getElementById("empLevName").value='';   earnLeave
												document.getElementById("casualLeave").value='';
												document.getElementById("sickLeave").value='';
												document.getElementById("compOff").value='';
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
										.append( "<a>" + item.id + "-" + item.name +"</a>" )
										.appendTo( ul );
										
									};	
									
								});

									$(function() {
										$('#levStartDate').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
									   
									   $('#levEndDate').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
								   });
								   
									
							    function setLevDts(target){
											
												if(document.getElementById("empLevId").value==''){
														jQuery.blockUI( { 
															theme:     true, 
															title:    ' Leave Details', 
															message:  'Please Select Employee Id', 
															timeout:   2000 
														});
														return false;
												}
												   if(document.getElementById("empLevId").value){
													  document.levperForm.dispatch.value=target;
													  document.levperForm.submit();
													}else{
													  return false;
												    }
												} 
								
							   
									function getLevDts(){									
									<%			
											    if (request.getAttribute("empLevBean")!= null) { 
											    	levForm =	(EmpMonthAttendanceTbl)request.getAttribute("empLevBean");
													if(levForm.getEmployeeProfDetailsTbl().getEmployeeId()!=null){%>
														document.getElementById("empLevId").value='<%=levForm.getEmployeeProfDetailsTbl().getEmployeeId()%>'
											<%		}else{%>
														document.getElementById("empLevId").value='';
											<%		} %>
											<%		String fullName	=	"";
													fullName = util.getEmpFullName(levForm.getEmployeeProfDetailsTbl());
														  %>
													document.getElementById("empLevName").value	=	'<%=fullName%>';									
											<%		if(levForm.getSl()!=null){%>
														document.getElementById("sickLeave").value='<%=levForm.getSl()%>'
											<%		}else{%>
														document.getElementById("sickLeave").value='';
											<%		}if(levForm.getCl()!=null){%>
														document.getElementById("casualLeave").value='<%=levForm.getCl()%>'
											<%		}else{%>
														document.getElementById("casualLeave").value='';
											<%		}if(levForm.getEmpAttendanceId()!=null){%>
														document.getElementById("leaveEmpId").value='<%=levForm.getEmpAttendanceId()%>'
											<%		}else{%>
														document.getElementById("leaveEmpId").value=''
											<%		} %>
											
											<%	 } else{%>
									
													<%	}%>
									}
									
									function clearId(){
										document.getElementById("empLevId").value='';
										document.getElementById("empLevId").readOnly=false;
									}
						
								</script>
								
									<table width="100%" border="0">
										<tr>
											<td colspan="11"> 
												<table width="100%">
													<tbody>
														<tr align="left">
															<td>										
															<fieldset class="step">
															<legend>Employee Leaves Earned</legend>
															</fieldset>
															</td>
														</tr>
													</tbody>
												</table> 
												
												<table width="100%" border="0">
													<tr>
														<td width="25%" align="right">Employee Id<span class="mandatory">*</span></td>
														<td width="35%"><input type="text" id="empLevId" name="empLevId" size="15" >
														<input type="button" width="10" id="clear" name="clear" value="Clear" onClick="clearId();"></td>
														<td  width="25%" align="right">Employee Name </td>
														<td><input type="text" id="empLevName" name="empLevName" readOnly></td>
													</tr>		
																																					
													
													<tr> 
													<!--	<td  width="25%" align="right">Earned Leave</td>
														<td  width="15%" ><input type="text" size="5" id="earnedLeave" name="earnedLeave"/></td> -->
														<td width="5%" align="right">Comp-off</td>
														<td><input type="text" size="5" id="compOff" name="compOff" /></td>
													
														<td width="15%" align="right">Sick Leave</td>
														<td><input type="text" size="5" id="sickLeave" name="sickLeave" readOnly/></td>
														
														<td width="75%" align="right">Casual Leave</td>
														<td ><input type="text" size="5" id="casualLeave" name="casualLeave" readOnly/></td>
													</tr>
													<tr>
														<td colspan="100" align="right">
															<input type="button" width="10" id="Update" name="Update" value="Update" onClick="setLevDts('updateLeavesOfEmployee');">
														</td>
													</tr>
												</table>
											</td>
										</tr>										
									</table>
									<input type="hidden" id="leaveEmpId" name="leaveEmpId" />
										<input type="hidden" id="dispatch" name="dispatch" />
								</form>
							</div>
							
							<div class="tab-page" id="apiEmpleave-page">
								<h2 id="tab4" class="tab">Employee Leave Application</h2>
								<script type="text/javascript">
									tabPane.addTabPage( document.getElementById( "apiEmpleave-page" ) );
								</script>
								<script>
									$(function() {
										$('#fromDate').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
									   
									   $('#toDate').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
									   $('#fromDate1').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
									   
									   $('#toDate1').datepicker({ 
											maxDate: new Date,
											dateFormat: 'dd/mm/yy',
											changeMonth: true,
											changeYear: true,
											yearRange: "-100:+0"
									   });
								   });
								</script>
								<form>
									<table width="100%" border="0">
										<tr>
											<td colspan="11"> 
												<table width="100%">
													<tbody>
														<tr align="left">
															<td>										
															<fieldset class="step">
															<legend>Employee Leave Application</legend>
															</fieldset>
															</td>
														</tr>
													</tbody>
												</table> 												
												<table width="100%" border="0">
													<tr>
														<td  width="25%" align="right">Employee Id<span class="mandatory">*</span></td>
														<td><input type="text" id="empId" name="empId"></td>
														<td  width="25%" align="right">Employee Name </td>
														<td><input type="text" id="empName" name="empName"></td>
													</tr>													
													<tr>
														<td width="25%" align="right">Department</td>
														<td><input type="text" id="department" name="department"></td>
														<td width="25%" align="right">Position</td>
														<td><input type="text" id="position" name="position"></td>														
													</tr>
													<tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr><tr></tr>
												</table>
												<div style="float: left; width:50%;">
													<table>
														<tr>										
															<fieldset class="step">
															<legend>Remaining Leave Quota for the Month</legend>
															</fieldset>
														</tr>
														<tr> 
															<td  width="25%" align="right">From Date<span class="mandatory">*</span></td>
															<td  width="25%" ><input type="text" id="fromDate" name="fromDate"/></td>
															<td  width="25%" align="right">To Date<span class="mandatory">*</span></td>
															<td  width="25%" ><input type="text" id="toDate" name="toDate"/></td>
														</tr>
														<tr>
															<tr>
																<td></td>
																<td align="right">Earned Leave</td>
																<td><input type="text" id="earnLeave" name="earnLeave"/></td>														
															</tr>
														</tr>
														<tr>
															<tr>
																<td></td>
																<td align="right">Sick Leave</td>
																<td><input type="text" id="earnLeave" name="earnLeave"/></td>														
															</tr>
														</tr>
														<tr>
															<tr>
																<td></td>
																<td align="right">Casual Leave</td>
																<td><input type="text" id="earnLeave" name="earnLeave"/></td>														
															</tr>
														</tr>
														<tr>
															<tr>
																<td></td>
																<td align="right">Comp-off</td>
																<td><input type="text" id="earnLeave" name="earnLeave"/></td>														
															</tr>
														</tr>
														<tr>
															<tr>
																<td></td>
																<td align="right">LOP</td>
																<td><input type="text" id="earnLeave" name="earnLeave"/></td>														
															</tr>
														</tr>
													</table>
												</div>
												
												<div style="float: left; width:50%;">
													<table>
														<tr>								
															<fieldset class="step">
															<legend>Leave Applied</legend>
															</fieldset>																	
														</tr>
														<tr> 
															<td  width="25%" align="right">From Date<span class="mandatory">*</span></td>
															<td  width="25%" ><input type="text" id="fromDate1" name="fromDate1"/></td>
															<td  width="25%" align="right">To Date<span class="mandatory">*</span></td>
															<td  width="25%" ><input type="text" id="toDate1" name="toDate1"/></td>
														</tr>
														<tr>
															<td></td>
															<td align="right">Leave Type</td>
															<td><input type="text" id="leaveType" name="leaveType"/>
															</td>
														</tr>
													</table>
												</div>
											</td>
										</tr>
										<tr>
											<td colspan="100" align="right">
												<input type="button" id="empLACreate" value="CREATE" name="empLACreate" class="input_field_medium" style="height:25px;width:85px" />
												<input type="button" id="empLAUpdate" value="UPDATE" name="empLAUpdate" class="input_field_medium" style="height:25px;width:85px" />
												<input type="button" id="empLASave" value="SAVE" name="empLASave" class="input_field_medium" style="height:25px;width:85px" />
												<input type="button" id="empLADelete" value="DELETE" name="empLADelete" class="input_field_medium" style="height:25px;width:85px" />
											</td>
										</tr>
									</table>
								</form>	
							</div>
						</div>
					</div>
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>" value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					<input type="hidden" id="dispatch" name="dispatch" />
				</form>
			</div>
		</div>
	</body>
</html>	