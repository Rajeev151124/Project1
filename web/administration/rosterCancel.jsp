<%@ page import="com.cgsl.neura.bean.RosterDetailedTbl" %>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="org.apache.struts.Globals"%>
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
		
			<%	TokenProcessor tp		=	TokenProcessor.getInstance();
				tp.saveToken(request);	%>
		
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
			});
			$(function() {
				$('#fromDate1').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "0:+100"
				});
				$('#toDate1').datepicker({ 
				 	minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "0:+100"
				});
			});
			function set(target){	
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				  if(target=='reset'){
					   hideFields('Full Day');
				  }
				  document.rosterLeave.dispatch.value	=	target;
				  //var formStatus = $('#rosterLeave').validationEngine('validate');
				 // if(formStatus) {
					//document.rosterLeave.submit();
				 // }	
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
				document.getElementById("fullTimeRow").style="display:none";
			}	
			
			
			function getEmpTypeByDept(deptID,doctorfield)
		{ 
				if(deptID==""){ 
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
				//alert(str);
				var str3 ="select";
			   if(str=="" || str.toLowerCase() === str3.toLowerCase() || str==null){ //Added condition for select option in Speciality dropdown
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
			//added by varshini
			function hideFields(val,pos){
				//alert("hi"+val);
				if(val=='Full Day'){
					document.getElementById("fullTimeRow").style="display:none";
					document.getElementById("partialDateRow").style="display:none";
					document.getElementById("fullDateRow").style="table-row";
					document.getElementById("fromDate1").value="";
					document.getElementById("toDate1").value="";
					document.getElementById("fromHour").value="";
				}else{
					document.getElementById("fullTimeRow").style="display:none";
					document.getElementById("partialDateRow").style="table-row";
					document.getElementById("fullDateRow").style="display:none";
					document.getElementById("fromDate").value="";
					document.getElementById("toDate").value="";
				}
			}
			function showScheduleTime(){
				var rescheduleFlag = true;
				var p=document.getElementById("fromDate1").value;
				
				document.getElementById("toDate1").value=p;
				var empId = document.getElementById("resource").value;
				if(empId==null || empId==""){
					alert("Plz Selcet Resource Name");
					document.getElementById("fromDate1").value="";
					return false;
				}
				document.getElementById("fullTimeRow").style="table-row";
				var frmhour = document.getElementById("fromHour");
				frmhour.innerHTML='<option value="">Select</option>';
				//document.getElementById("fromHour").style.display =	"none";
				if(p!="null" || p!="") {
					$.ajax({
								type: "POST",
								url: "clinicalRecordAjaxAction.do?dispatch=getRosteredDoctorTimeSlots&fromDate="+p+"&toDate="+p+"&empId="+empId,
								dataType:"json", 
								success: function(data){ 
									if(data.Messages.length){  
										$.each(data.Messages, function(i,data){
										  var  fromTime = document.getElementById('fromHour');
										  var csv = data.scheDetailID;
										  var schedData=csv.split(',');
										  schedData.forEach(function(value){
											  const option = document.createElement('option');
											  option.text = value.trim();
											  option.value = value.trim();
											  fromTime.add(option);
										  });
										  
										});
									}else{
										jQuery.blockUI( { 
											theme:     true, 
											title:    'Cancel Roster ', 
											message:  'Roster is not created for the employee', 
											timeout:   1000 
										});		
									}
								}
							});
				}
					
			}
			function changeDateSlot(){
				document.getElementById("fromDate1").value="";
				document.getElementById("fullTimeRow").style="display:none";
			}
			function validateDateRange() {
    var fromDate = document.getElementById("fromDate").value;
    var toDate = document.getElementById("toDate").value;

    function parseDate(str) {
        var parts = str.split('/');
        return new Date(parts[2], parts[1] - 1, parts[0]);
    }

    if (fromDate && toDate) {
        var from = parseDate(fromDate);
        var to = parseDate(toDate);

        if (from > to) {
            alert("From Date cannot be later than To Date.");
            document.getElementById("fromDate").value = "";
        } else if (to < from) {
            alert("To Date cannot be earlier than From Date.");
            document.getElementById("toDate").value = "";
        }
    }
}
		</script>
	</head>	
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Roster Cancellation</h3>    
				</div>
				<form name="rosterLeave" id="rosterLeave" action="cancelRosterAction.do" method="post" >
				    <table width="100%">
						<tr>
							<td width="37%" align="right">
								<input name="condition" type="radio" id="condition1" value="Full Day" onchange="hideFields(this.value)" checked="true"/>Full Day
							</td>
							<td width="51%" align="left">
								<input name="condition" type="radio" id="condition2" value="Partial" onchange="hideFields(this.value)"/>Partial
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
									<select id="resource" name="resource" class="input_field_mdropdown validate[required]" onchange="changeDateSlot();">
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
							<tr id="fullDateRow" >
								<td align=right>Date [From <span class="mandatory">*</span> - To <span class="mandatory">*</span> ]</td>
								<td>
									<input type="text" class="input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" id="fromDate" name="fromDate" onChange="validateDateRange()" value="" maxlength="10" readOnly="true" />
									&nbsp;- &nbsp;			  
									<input type="text" class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker" id="toDate" name="toDate" onChange="validateDateRange()" value="" maxlength="10" readOnly="true" /> 
								</td>
							</tr>
							<tr id="partialDateRow" style="display:none">
								<td align=right>Date <span class="mandatory">*</span> </td>
								<td>
									<input type="text" class="input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" id="fromDate1" name="fromDate1" value="" maxlength="10" readOnly="true" onchange="showScheduleTime()"/>
									<input style="display:none" type="text" class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker" id="toDate1" name="toDate1" value="" maxlength="10" readOnly="true" /> 
								</td>
							</tr>
							<tr id="fullTimeRow" >
								<td align=right width="37%" >Time <span class="mandatory">*</span></td>
								<td width="51%" >
								<select style="width:23%" id="fromHour" name="fromHour" class="input_field_color validate[required]" >
								  <option value="">Select</option>
								</select>
					            </td>
							</tr>
							<tr>
								<td class=tblFooters align=right colSpan=5>
									<input type="submit" class="addPointerEvents" onClick="set('cancelRoster');" value="Cancel Roster" size="8"/> 
									<input type="reset" id="reset" name ="reset" value="Reset" onclick="$('#rosterLeave').validationEngine('hideAll');set('reset')"/>
									<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
									<input type="hidden" id="dispatch" name="dispatch"/>	
								</td>
							</tr>
						</table>
					</div>	
				</FORM>
			</div>
		</div>
	</body>