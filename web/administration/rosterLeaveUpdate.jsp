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
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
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
				  document.rosterLeave.dispatch.value	=	target;
				  var formStatus = $('#rosterLeave').validationEngine('validate');
				  if(formStatus) {
					document.rosterLeave.submit();
				  }	
			}
			
			$(document).ready(function(){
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
			<%	if(request.getAttribute("roster")!=null){
					form	=	(RosterDetailedTbl)request.getAttribute("roster");
					SimpleDateFormat sdf = 	new SimpleDateFormat("dd/MM/yyyy");
					if(form.getRosterHeaderTbl() != null && form.getRosterHeaderTbl().getEmpDetailsTbl()!=null && form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId()!=null) {%>
						document.getElementById("department").value='<%=form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterDepartmentTblByDeptId().getDepartmentDesc()%>';
				<%	}
					if(form.getRosterHeaderTbl() != null && form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl()!=null) {%>
						document.getElementById("resourceType").value='<%=form.getRosterHeaderTbl().getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpDesc()%>';
				<%	}
					if(form.getRosterHeaderTbl() != null && form.getRosterHeaderTbl().getEmpDetailsTbl()!=null) {%>
						document.getElementById("resource").value='<%=form.getRosterHeaderTbl().getEmpDetailsTbl().getFirstName()%>';
				<%	}	
					if(form.getDate()!=null ){%>
						document.getElementById("fromDate").value='<%=sdf.format(form.getDate())%>';
				<%	}
					if(form.getFullLeave()!=null && form.getFullLeave().equals("1")){%>
						document.getElementById("fullLeave").checked=true;
						document.getElementById("fullLeaveRow").style="table-row";
				<%	}else{	%>
						document.getElementById("timeRow").style="table-row";
						document.getElementById("reasonRow").style="table-row";
				<%	}	%>
					document.getElementById("rosterHeaderId").value	=	'<%=form.getRosterHeaderTbl().getRosterId()%>'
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
			
		</script>
	</head>	
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Leave Updation</h3>    
				</div>
				<form name="rosterLeave" id="rosterLeave" action="leaveUpdation.do" method="post">
					<div id="items">
						<table width="100%">	
							<tr id="deptRow">
								<td align=right width="37%" >Department <span class="mandatory">*</span></td>
								<td  width="51%" >
									<input type="text" name="department" id="department" class="input_field_medium" readOnly="true"/>
								</td>
							</tr>
							<tr id="resTypeRow">
								<td width="37%" align="right">Resource Type <span class="mandatory">*</span></td>
								<td width="51%">
									<input type="text" name="resourceType" id="resourceType" class="input_field_medium" readOnly="true"/>
								</td>
							</tr>
							<tr>
								<td align=right>Resource Name <span class="mandatory">*</span></td>
								<td>
									<input type="text" name="resource" id="resource" class="input_field_medium" readOnly="true"/>
								</td>	
							</tr>
							<tr id="fullDateRow">
								<td align=right>Date <span class="mandatory">*</span></td>
								<td>
									<input type="text" class="input_field_medium " id="fromDate" name="fromDate" readOnly="true" />
								</td>
							</tr>
							<tr id="fullLeaveRow" style="display:none">
								<td align=right>Full Leave</td>
								<td>
									<input type="checkbox" id="fullLeave" name="fullLeave" />
								</td>
							</tr>
							<tr id="timeRow" style="display:none">
								<td align=right width="37%" >Time [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
								<td width="51%" >
						<%			int hours = 0, mins =0; 
									if(form.getPlFromTime() != null && !form.getPlFromTime().equals("")) {
										String time =  form.getPlFromTime();
										if(!time.equals("") && time!=null){
											String t[] = time.split(":");
											
											hours = Integer.parseInt(t[0]);
											mins = Integer.parseInt(t[1]);
										}	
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
									if(form.getPlToTime() != null && !form.getPlToTime().equals("")) {				
										String time1 = form.getPlToTime();
										if(!time1.equals("") && time1!=null ){
											String t1[] = time1.split(":");
											
											hours1 = Integer.parseInt(t1[0]);
											mins1 = Integer.parseInt(t1[1]);
										}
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
											<input type="submit" name="update" id="update" value="Update" onclick="return set('updateLeaveRoster');">
											<input type="reset" id="reset" name ="reset" value="Reset"/>	
						<%				}
									} %>
									<input type="hidden" id="dispatch" name="dispatch"/>
									<input type="hidden" id="rosterHeaderId" name="rosterHeaderId"/>	
								</td>
							</tr>
						</table>
					</div>	
				</FORM>
			</div>
		</div>
	</body>