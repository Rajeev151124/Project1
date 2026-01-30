<%@ page import="com.cgsl.neura.bean.RosterDetailedTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%! @SuppressWarnings("rawtypes") %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.RosterDetailedTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			$(function() {
				$('#fromDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "0:+100"
				});
				$('#toDate').datepicker({ 
				 	minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "0:+100"
				});
				$('#partialFromDate').datepicker({ 
				 	minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "0:+100"
				});
			});
			
			function checkTimes(target)  {
				// toDay Date
				var date 		= 	new Date();
				var cur_date 	= 	date.getDate();
				var cur_month 	= 	date.getMonth();
				cur_month 		= 	cur_month + 1;
				if(cur_month < 10) {
					cur_month	=	"0"+cur_month;
				}
				var cur_year 	= 	date.getFullYear();
				var curDate		= 	cur_date + '/'+ cur_month + '/'+ cur_year;
				// current times
				var curHour		=	date.getHours();
				var curMin		=	date.getMinutes();
				// from time : to time
				var fromDate 	=	document.getElementById("fromDate").value;
				var fromHour	= 	document.getElementById("fromHour").value;
				var fromMin		= 	document.getElementById("fromMin").value;
				var toHour		= 	document.getElementById("toHour").value;
				var toMin		= 	document.getElementById("toMin").value;	
				if(fromDate == curDate) {
					if(fromHour <= curHour) {
						if(fromHour == curHour) {
							if(fromMin < curMin) {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Roaster Creation', 
									message:  'From Minute must be Greater than Current Minute', 
									timeout:   2000 
								});
								return false;
							}
						} else {
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Roaster Creation', 
								message:  'From Hour must be Greater than Current Hour', 
								timeout:   2000 
							});
							return false;
						}
					}
					if(toHour <= fromHour) {
						if(toHour == fromHour) {
							if(toMin < fromMin) {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Roaster Creation', 
									message:  'To Minute must be Greater than From Minute', 
									timeout:   2000 
								});
								return false;
							} else if(toMin == fromMin) {
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Roaster Creation', 
									message:  'From Time and To Time should not be Equal', 
									timeout:   2000 
								});
								return false;
							}
						} else {
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Roaster Creation', 
								message:  'To Hour must be Greater than From Hour', 
								timeout:   2000 
							});
							return false;
						}
					}
				}
				set(target);
			}

		  	function set(target){		
					$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				  document.rosterLeave.dispatch.value	=	target;
				  var formStatus = $('#rosterLeave').validationEngine('validate');
				  if(formStatus) {
					document.rosterLeave.submit();
				  }	
			}
			
			$(document).ready(function(){
				$("#department option[value='1525']").hide();
				$("#rosterLeave").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
		<%		if(request.getAttribute("status")!=null) {
					String status 	=	(String)request.getAttribute("status");   %>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Roster', 
						message:  '<%=status%>', 
						timeout:   2500 
					});
		<%		}	%>
				loadValues();
			});

			function loadValues(){
			<%	if(request.getAttribute("formBean")!=null){
					form	=	(RosterDetailedTbl)request.getAttribute("formBean");
					SimpleDateFormat sdf = 	new SimpleDateFormat("dd/MM/yyyy");
					if(form.getRosterHeaderTbl()!=null && form.getRosterHeaderTbl().getFromDate()!=null ){%>
						document.getElementById("fromDate").value='<%=sdf.format(form.getRosterHeaderTbl().getFromDate())%>';
				<%	}
					if(form.getRosterHeaderTbl()!=null && form.getRosterHeaderTbl().getToDate()!=null ){%>
						document.getElementById("toDate").value='<%=sdf.format(form.getRosterHeaderTbl().getToDate())%>';
				<%	}	
				}%>
			
			<%	if(request.getAttribute("leaveType")!=null){
					SimpleDateFormat sdf = 	new SimpleDateFormat("dd/MM/yyyy");
					String leaveType=(String)request.getAttribute("leaveType");
					if(leaveType.equalsIgnoreCase("Full Day")){%>
						document.getElementById("condition1").checked="true";
				<%	}else{	%>
						document.getElementById("condition2").checked="true";
					<%	if(form.getRosterHeaderTbl()!=null && form.getRosterHeaderTbl().getFromDate()!=null){%>
							document.getElementById("partialFromDate").value='<%=sdf.format(form.getRosterHeaderTbl().getFromDate())%>';
					<%	}%>
						
				<%	}%>
					hideFields('<%=leaveType%>',"load");
			<%	}%>
			}	
			
			function checkDate(){
				var fromHour	=	document.getElementById('fromHour').value;
				var toHour		=	document.getElementById('toHour').value;
				var fromTime	=	document.getElementById('fromMin').value;
				var toTime		=	document.getElementById('toMin').value;
				if(parseInt(fromHour)>parseInt(toHour)){
					alert("From Hour should be less than To Hour");
					document.getElementById('toHour').value="";
				}else if(parseInt(fromHour)==parseInt(toHour)){
					if(parseInt(fromTime)>parseInt(toTime)){
						alert("From Minutes should be less than To Minutes");
						document.getElementById('toMin').value="";
					}
				}
			}
			
			function checkIntervalGap( breakTime ){
				var fromHour	=	document.getElementById('fromHour').value;
				var toHour		=	document.getElementById('toHour').value;
				var fromTime	=	document.getElementById('fromMin').value;
				var toTime		=	document.getElementById('toMin').value;
				
				var bfromHour	=	document.getElementById(breakTime+'FromHour').value;
				var btoHour		=	document.getElementById(breakTime+'ToHour').value;
				var bfromMin	=	document.getElementById(breakTime+'FromMin').value;
				var btoMin		=	document.getElementById(breakTime+'ToMin').value;
				var slotDiff	=	document.getElementById('maxPatients').value;
				var flag		=	"false";
				if(bfromHour!=''){
					$('#'+breakTime+'FromHour').addClass("validate[required]");
					$('#'+breakTime+'ToHour').addClass("validate[required]");
				}
				
				//Checking between Break Times
				if(parseInt(bfromHour)>parseInt(btoHour)){
					alert("Break From Hour should be less than Break To Hour");
					document.getElementById(breakTime+'ToHour').value="";
					flag		=	"true";
					return;
				}else if(parseInt(bfromHour)==parseInt(btoHour)){
					if(parseInt(bfromMin)>=parseInt(btoMin)){
						alert("Break From Minutes should be less than Break To Minutes");
						document.getElementById(breakTime+'ToMin').value="";
						flag	=	"true";
						return;
					}
				}
				//Checking between Break From Time and Main From time
				if(parseInt(bfromHour)<parseInt(fromHour)){
					alert("Break From Hour should be Greater than Main Hour");
					document.getElementById(breakTime+'FromHour').value="";
					flag	=	"true";
					return;
				}else if(parseInt(bfromHour)==parseInt(fromHour)){
					if(parseInt(bfromMin)<parseInt(fromTime)){
						alert("Break From Minutes should be Greater than Main From Minutes");
						document.getElementById(breakTime+'FromMin').value="";
						flag	=	"true";
						return;
					}
				}
				//checking between Break To Time and Main To Time
				if(parseInt(btoHour)>parseInt(toHour)){
					alert("Break To Hour should be Less than Main To Hour");
					document.getElementById(breakTime+'ToHour').value="";
					flag	=	"true";
					return;
				}else if(parseInt(btoHour)==parseInt(toHour)){
					if(parseInt(btoMin)>parseInt(toTime)){
						alert("Break To Minutes should be Lesser than Main To Minutes");
						document.getElementById(breakTime+'ToMin').value="";
						flag	=	"true";
						return;
					}
				}
				//Checking between Break From time and Main to Time
				if(parseInt(bfromHour)>parseInt(toHour)){
					alert("Break From Hour should be Less than Main To Hour");
					document.getElementById(breakTime+'FromHour').value="";
					flag	=	"true";
					return;
				}else if(parseInt(bfromHour)==parseInt(toHour)){
					if(parseInt(bfromMin)>parseInt(toTime)){
						alert("Break From Minutes should be Less than Main To Minutes");
						document.getElementById(breakTime+'FromMin').value="";
						flag	=	"true";
						return;
					}
				}
				
				if(flag=="false"){
					var mainFrmMin	=	(parseInt(fromHour)*60)+parseInt(fromTime);
					var mainToMin	=	(parseInt(toHour)*60)+parseInt(toTime);
					
					var fmin	=	(parseInt(bfromHour)*60)+parseInt(bfromMin);
					var tmin	=	(parseInt(btoHour)*60)+parseInt(btoMin);
					
					var mainDiff	=	(parseInt(fmin)-parseInt(mainFrmMin))%parseInt(slotDiff);
					var betwnDiff	=	(parseInt(tmin)-parseInt(fmin))%parseInt(slotDiff);
					
					if(parseInt(mainDiff)>0 || parseInt(betwnDiff)>0){
						alert('Difference should be in multiple');
						document.getElementById(breakTime+'ToHour').value="";
						document.getElementById(breakTime+'ToMin').value="";
					}
					//console.log("----mainDiff----"+mainDiff);
					//console.log("----betwnDiff----"+betwnDiff);
				}
			}
			
			function hideFields(val,pos){
				if(val=='Full Day'){
					document.getElementById("timeRow").style="display:none";
					document.getElementById("singleDateRow").style="display:none";
					document.getElementById("reasonRow").style="display:none";
					document.getElementById("fullDateRow").style="table-row";
					
					document.getElementById("fromHour").value="";
					document.getElementById("fromMin").value="";
					document.getElementById("toHour").value="";
					document.getElementById("toMin").value="";
					document.getElementById("blckReason").value="";
					document.getElementById("partialFromDate").value="";
					if(pos!="load"){
						document.getElementById("department").value="";
					}
				}else{
					document.getElementById("timeRow").style="table-row";
					document.getElementById("singleDateRow").style="table-row";
					document.getElementById("reasonRow").style="table-row";
					document.getElementById("fullDateRow").style="display:none";
					document.getElementById("fromDate").value="";
					document.getElementById("toDate").value="";
					if(pos!="load"){
						document.getElementById("department").value="";
					}
				}
			}
			
					function getEmpTypeByDept(deptID,doctorfield)
		{ 
				if(deptID==""){ //Added condition for select option in Speciality dropdown
			alert("Please Select valid Speciality Type");
			return false;
			}
				var deptID 		=	deptID;
				fieldName 		=	doctorfield;
				xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
				{
					var url        =   "ajaxAction.do?dispatch=getEmpTypeByDept&deptID="+deptID;
					xmlHttp.onreadystatechange=stateChanged;
						xmlHttp.open("GET",url,true);
						xmlHttp.send(null);
						jQuery.blockUI({ css: { 
					border: 'none', 
					padding: '10px', 
					backgroundColor: '#000', 
					'-webkit-border-radius': '10px', 
					'-moz-border-radius': '10px', 
					opacity: .5, 
					color: '#fff'
					} });
				}
		}

		function getRoaster(str,str1,name)
			{
			   if(str==""){ //Added condition for select option in Speciality dropdown
			alert("Please Select valid Resource Type");
			return false;
			}
				var roaster	=	str;
				var deptID	=	str1;
				fieldName 	=	name;
				xmlHttp		=	GetXmlHttpObject();
				if (xmlHttp==null)
				{
					alert ("Your browser does not support AJAX!");
					return;
				} 
				else{
					var url = "ajaxAction.do?dispatch=getRoaster1&deptID="+deptID+"&resourceType="+roaster;
					xmlHttp.onreadystatechange=stateChanged;
					xmlHttp.open("GET",url,true);
					xmlHttp.send(null);
					jQuery.blockUI({ css: { 
					border: 'none', 
					padding: '10px', 
					backgroundColor: '#000', 
					'-webkit-border-radius': '10px', 
					'-moz-border-radius': '10px', 
					opacity: .5, 
					color: '#fff'
					} });
				}	
					
			}

		</script>
	</head>	
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Leave Creation</h3>    
				</div>
				<form name="rosterLeave" id="rosterLeave" action="leaveCreation.do" method="post">
					<table width="100%">
						<tr>
							<td width="37%" align="right">
								<input name="condition" type="radio" id="condition1" value="Full Day" onchange="hideFields(this.value,'frm')" checked="true"/>Full Day
							</td>
							<td width="51%" align="left">
								<input name="condition" type="radio" id="condition2" value="Partial" onchange="hideFields(this.value,'frm')"/>Partial
							</td>
						</tr>
					</table>
					<div id="items">
						<table width="100%">	
							<tr id="deptRow">
								<td align=right width="37%" >Speciality <span class="mandatory">*</span></td>
								<td  width="51%" >
									<select id="department" name="department" onChange="getEmpTypeByDept(this.value,'resourceType')" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
							<% 			try{
											Hashtable ht		= 	util.getDepartmentListByCondition();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											int id			=	0;
											String desc			=	"";
											int deptId 			= 	0;											
											if(form.getRosterHeaderTbl() != null && form.getRosterHeaderTbl().getEmpDetailsTbl()!=null && form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!=null) {
												deptId			=	form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDeptId();
											} 
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(id).toString();
													if(deptId == id) { %>
														<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%						} else {  %>
														<option value="<%=id%>" > <%=desc%></option>
							<%						}
												} 
											}
										} catch (Exception e) {
											e.printStackTrace();
										}	%>
									</select> 
								</td>
							</tr>
							<tr id="resTypeRow">
								<td width="37%" align="right">Resource Type <span class="mandatory">*</span></td>
								<td width="51%">
									<select id="resourceType" name="resourceType" onChange="getRoaster(this.value,document.rosterLeave.department.value,'resource')" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
							<% 			try{
											Hashtable ht		= 	util.getEmpTypeList();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											Integer id			=	0;
											String desc			=	"";
											int empTypeID 			= 	0;											
											if(form.getRosterHeaderTbl() != null && form.getRosterHeaderTbl().getEmpDetailsTbl()!=null && form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl()!=null ) {
												empTypeID		=	form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId(); 
											} 
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(id).toString();
													if(empTypeID == id) {  %>
														<option value="<%=id%>" selected="selected"> <%=desc%></option>
								<%					} else {  %>
														<option value="<%=id%>" > <%=desc%></option>
								<%					}
												} 
											}
										} catch (Exception e) {
											e.printStackTrace();
										}	%>
									</select>
								</td>
							</tr>
							<tr>
								<td align=right>Resource Name <span class="mandatory">*</span></td>
								<td>
									<select id="resource" name="resource" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
									<%	long	empID	=	0;
										if(form.getRosterHeaderTbl() != null && form.getRosterHeaderTbl().getEmpDetailsTbl()!=null ) {
											empID		=	form.getRosterHeaderTbl().getEmpDetailsTbl().getEmployeeId(); 
											String resourceName	=	util.getEmpNameFromEmpId(empID);%>
											<option value="<%=empID%>" selected="selected"><%=resourceName%></option>
									<%	} 	%>
									</select>
								</td>	
							</tr>
							<tr id="fullDateRow">
								<td align=right>Date [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
								<td>
									<input type="text" class="input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" id="fromDate" name="fromDate" value="" maxlength="10" />
									&nbsp;- &nbsp;			  
									<input type="text" class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker" id="toDate" name="toDate" value="" maxlength="10" /> 
								</td>
							</tr>
							<tr id="singleDateRow" style="display:none">
								<td align=right>Date <span class="mandatory">*</span></td>
								<td>
									<input type="text" class="input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" id="partialFromDate" name="partialFromDate" value="" maxlength="10" />
								</td>
							</tr>
							<tr id="timeRow" style="display:none">
								<td align=right width="37%" >Time [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
								<td width="51%" >
						<%			int hours = 0, mins =0; 
									if(form.getFTime() != null && !form.getFTime().equals("")) {
										String time =  form.getFTime();
										String t[] = time.split(":");
										//System.out.println("t[]:"+t[0]+":"+t[1]);
										hours = Integer.parseInt(t[0]);
										mins = Integer.parseInt(t[1]);
									}	%>
									<select id="fromHour" name="fromHour" class="input_field_color validate[required]" onChange="checkDate();">
										<option value=""></option>
						<%				for(int hh=1;hh<=24;hh++){
											if(hh==hours){			  %>
												<option selected value="<%=hh%>"><%=hh%></option>
						<%					}else{	%>
												<option value="<%=hh%>"><%=hh%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="fromMin" name="fromMin" class="input_field_color validate[required]" onChange="checkDate();">
										<option value=""></option>
						<%				for(int ss=0;ss<=59;ss++){
											if(ss==mins){	%>
												<option selected value="<%=ss%>"><%=ss%></option>
						<%					}else{	%>
												<option value="<%=ss%>"><%=ss%></option>
						<%					}
										}	%>
									</select>&nbsp; (mm)&nbsp;&nbsp;/
						<%			int hours1 = 0, mins1 =0; 
									if(form.getTTime() != null && !form.getTTime().equals("")) {				
										String time1 = form.getTTime();
										String t1[] = time1.split(":");
										//System.out.println("t[]:"+t[0]+":"+t[1]);
										hours1 = Integer.parseInt(t1[0]);
										mins1 = Integer.parseInt(t1[1]);
									}  %>
									<select id="toHour" name="toHour" class="input_field_color validate[required]" onChange="checkDate();">
										<option value=""></option>
						<%				for(int hh=1;hh<=24;hh++){						
											if(hh==hours1){	  %>
												<option selected value="<%=hh%>"><%=hh%></option>
						<%					}else{	%>
												<option value="<%=hh%>"><%=hh%></option>
						<%					}
										}	%>
									</select> &nbsp;(hh)&nbsp;
									<select id="toMin" name="toMin" class="input_field_color validate[required]" onChange="checkDate();">
										<option value=""></option>
						<%				for(int ss=0;ss<=59;ss++){		  
											if(ss==mins1) {%>
												<option selected value="<%=ss%>"><%=ss%></option>
						<%					}else{	%>
												<option value="<%=ss%>"><%=ss%></option>
						<%					}
										}	%>
									</select> &nbsp; (mm) </td>
							</tr>
							<tr id="reasonRow" style="display:none">
								<td width="37%" align="right">Reason For Blocking <span class="mandatory">*</span></td>
								<td width="51%">
									<select id="blckReason" name="blckReason" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
							<% 			try{
											Hashtable ht		= 	util.getReasonForBlockingRosterList();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											Integer id			=	0;
											String desc			=	"";
											int reasnID 			= 	0;											
											if(form.getRsnCancelSchDocTbl() != null) {
												reasnID		=	form.getRsnCancelSchDocTbl().getRsnCancelSchDocId(); 
											} 
											if(listOfIds != null) {
												for(int i=0;i<listOfIds.size();i++) {
													id 			= 	Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(id).toString();
													if(reasnID == id) {  %>
														<option value="<%=id%>" selected="selected"> <%=desc%></option>
								<%					} else {  %>
														<option value="<%=id%>" > <%=desc%></option>
								<%					}
												} 
											}
										} catch (Exception e) {
											e.printStackTrace();
										}	%>
									</select>
								</td>
							</tr>
							<tr>
								<td class=tblFooters align=right colSpan=5>
						<%			if(request.getAttribute("buttonText") != null) {	
										if(request.getAttribute("buttonText").equals("update")) {	%>
											<input type="submit" name="update" id="update" value="Update" class="addPointerEvents"  onclick="return addRow('updateRoster');">
											<input type="reset" id="reset" name ="reset" value="Reset"/>	
						<%				}
									} else {	%>
										<input type="submit" class="addPointerEvents"  onClick="set('createLeaveSlots');" value="Save" size="8"/> 
										<input type="reset" id="reset" name ="reset" value="Reset" onclick="$('#rosterLeave').validationEngine('hideAll');set('reset')"/>
						<%			}	%>
									<input type="hidden" id="dispatch" name="dispatch"/>	
								</td>
							</tr>
						</table>
					</div>	
				</FORM>
			</div>
		</div>
	</body>