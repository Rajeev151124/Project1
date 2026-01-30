<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.ActivityAreaWardAssignmentTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.ActivityAreaWardAssignmentTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.assignForm.dispatch.value 	= 	target;
			}
			
			function removeAssignValidations() {
				$('#activityAreaId').removeClass('validate[required]');
			}

			function addAssignValidations() {
				$('#activityAreaId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#serviceEntityId').removeClass('validate[required]');
				$('#locationId').removeClass('validate[required]');
				$('#divisionId').removeClass('validate[required]');
				$('#departmentId').removeClass('validate[required]');
				$('#wardId').removeClass('validate[required]');
				$('#activityAreaId').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#assignForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Activity Area To Ward Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		} if(request.getAttribute("formBean") != null) {
					form 					= 	(ActivityAreaWardAssignmentTbl) request.getAttribute("formBean");
				}
				Vector listOfActivityAreas 	= 	new Vector();
				try {
					if(request.getAttribute("listOfActivityAreas") != null) {
						int serId			=	0;
						int locId			=	0;
						int divId			=	0;
						int depId			=	0;
						int wrdId			=	0;
						if(form.getMasterServiceEntityTbl() != null) {
							serId			=	form.getMasterServiceEntityTbl().getServiceEntityId();
						} if(form.getMasterLocationTbl() != null) {
							locId			=	form.getMasterLocationTbl().getLocationId();
						} if(form.getMasterDivisionTbl() != null) {
							divId			=	form.getMasterDivisionTbl().getDivisionId();
						} if(form.getMasterDepartmentTbl() != null) {
							depId			=	form.getMasterDepartmentTbl().getDeptId();
						} if(form.getMasterWardTbl() != null){
							wrdId			=	form.getMasterWardTbl().getWardId();
						}	%>
						document.getElementById("serviceEntityId").disabled	=	true;
						document.getElementById("locationId").disabled		=	true;
						document.getElementById("divisionId").disabled		=	true;
						document.getElementById("departmentId").disabled	=	true;
						document.getElementById("wardId").disabled			=	true;
						document.getElementById("search").disabled			=	true;
						document.getElementById("tempServiceEntityId").value=	'<%=serId%>';
						document.getElementById("tempLocationId").value		=	'<%=locId%>';
						document.getElementById("tempDivisionId").value		=	'<%=divId%>';
						document.getElementById("tempDepartmentId").value	=	'<%=depId%>';
						document.getElementById("tempWardId").value			=	'<%=wrdId%>';
		<%				String str 			= 	request.getAttribute("listOfActivityAreas").toString();
						StringTokenizer st	= 	new StringTokenizer(str,",");
						while(st.hasMoreTokens()) {
							listOfActivityAreas.add(st.nextToken());			
						}
					} 
				} catch (Exception e) {
					e.printStackTrace();
				}	%>
			});
			
			function validateSearchForm() {
    var fields = [
        { id: "serviceEntityId", name: "Service Entity" },
        { id: "locationId", name: "Location" },
        { id: "divisionId", name: "Division" },
        { id: "departmentId", name: "Department" },
        { id: "wardId", name: "Ward" }
    ];

    for (var i = 0; i < fields.length; i++) {
        var elem = document.getElementById(fields[i].id);
        if (!elem || elem.value === "" || elem.value.toLowerCase() === "select") {
            alert("Please select  " + fields[i].name + " ");
            elem.focus();
            return false; 
        }
    }
    return true;
}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Assign Activity Area to Ward</h3>    
				</div>
				<form name="assignForm" id="assignForm" action="activityAreaToWardAssignAction.do" method="post">
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Service Entity <span class="mandatory">*</span></td>
							<td width="50%"><select class="input_field_mdropdown validate[required]" id="serviceEntityId" name="serviceEntityId" onchange="getLocationName(this.value,'locationId')">
								<option value="">Select</option>
					<% 			try {
									Hashtable ht		= 	util.getServiceEntityList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int serviceEntityId	=	0;
									if(form.getMasterServiceEntityTbl()  != null) {
										serviceEntityId	=	form.getMasterServiceEntityTbl().getServiceEntityId(); 
									}
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();
											if(serviceEntityId == id) {	 %>
															<option value="<%=id%>"  selected="selected"> <%=desc%></option>
					<% 						} else {	%>
															<option value="<%=id%>"> <%=desc%></option>
					<%						}
										} 
									}
								} catch(Exception e) {
									e.printStackTrace();
								}    %>
							</select></td>
						</tr>
						<tr>
							<td align="right">Location <span class="mandatory">*</span></td>
							<td><select class="input_field_mdropdown validate[required]" id="locationId" name="locationId" onchange="getDivisionName(this.value,'divisionId')" >
								<option value="">Select</option>
					<%			if(form.getMasterLocationTbl() != null) {	
									String locDesc		=	util.getLocationNameFromLocationId(form.getMasterLocationTbl().getLocationId());	%>
									<option value="<%=form.getMasterLocationTbl().getLocationId()%>" selected="selected"><%=locDesc%></option>
					<%			} else { %>						
									<option value=""></option>
					<%			}	%>					
							</select></td>
						</tr>
						<tr>
							<td align="right">Division <span class="mandatory">*</span></td>
							<td><select class="input_field_mdropdown validate[required]" id="divisionId" name="divisionId" onchange="getDepartment(this.value,assignForm.serviceEntityId.value,assignForm.locationId.value, 'departmentId')"/>
								<option value="">Select</option>
					<%			if(form.getMasterDivisionTbl() != null) {	
									String divDesc		=	util.getDivisionNameFromDivisionId(form.getMasterDivisionTbl().getDivisionId());%>
									<option value="<%=form.getMasterDivisionTbl().getDivisionId()%>"  selected="selected"><%=divDesc%></option>
					<% 			} else { 	%>						
									<option value=""></option>
					<%			}	 %>
							</select></td>
						</tr>
						<tr>
							<td align="right">Department <span class="mandatory">*</span></td>
							<td><select class="input_field_mdropdown validate[required]" id="departmentId" name="departmentId" onchange="getWardName(this.value,'wardId')" >
								<option value="">Select</option>
					<%			if(form.getMasterDepartmentTbl()  != null) {	
									String deptDesc		=	util.getDepartmentNameFromDepartmentId(form.getMasterDepartmentTbl().getDeptId());%>
									<option value="<%=form.getMasterDepartmentTbl().getDeptId()%>" selected="selected"><%=deptDesc%></option>
					<%			} else {	%>						
									<option value=""></option>
					<%			} 	%>
							</select></td>
						</tr>								
						<tr>
							<td align="right">Ward <span class="mandatory">*</span></td>
							<td>
								<select class="input_field_mdropdown validate[required]" id="wardId" name="wardId" >
									<option value="">Select</option>
					<%				if(form.getMasterWardTbl()  != null) {
										String wardDesc	=	util.getWardDescFromWardId(form.getMasterWardTbl().getWardId());	%>
										<option value="<%=form.getMasterWardTbl().getWardId()%>" selected="selected"><%=wardDesc%></option>
					<% 				} else {	%>						
										<option value=""></option>
					<%				} 	%>
								</select>
								<input type="submit" name="search" id="search" value="Search" 
								onclick="if(validateSearchForm()){ removeAssignValidations(); set('searchAaToWardAssign'); } else { return false; }"/>
							</td>
						</tr>
						<tr>
							<td align="right">Activity Area <span class="mandatory">*</span></td>
					<%		Hashtable ht				= 	util.getActivityAreaList();
							ArrayList listOfIds 		=	(ArrayList) ht.get("Ids");
							int listSize				=	0;
							if(listOfIds != null) {
								listSize				=	listOfIds.size();
							}	%>
							<td><select class="input_field_mdropdown" id="activityAreaId" name="activityAreaId" multiple="multiple" size="20">
					<%			try {
									String id			=	"";
									String desc			=	"";
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	listOfIds.get(i).toString();
											desc 		= 	ht.get(Integer.parseInt(id)).toString();
											if(listOfActivityAreas.contains(id)) { %>
												<option value="<%=id%>" selected="selected" ><%=desc%></option>
					<%						} else {	%>
												<option value="<%=id%>" > <%=desc%></option>
					<%						}   	
										}
									}	
								} catch(Exception e) {
									e.printStackTrace();
								} 	%>
							</select></td>
						</tr>
						<tr>
							<th align="right" class="tblFooters" colspan="2"> 
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {%>
										<input type="submit" id="update" name="update" value="Update" onclick="addAssignValidations();set('updateAaToWardAssign')"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="addAssignValidations();set('saveAaToWardAssign')" />
					<%			}	%>
								<input type="submit" id="reset" name="reset" value="Reset" onclick="resetAssignValidations();set('searchAaToWardAssign');"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="tempServiceEntityId" name="tempServiceEntityId"/>
								<input type="hidden" id="tempLocationId" name="tempLocationId"/>
								<input type="hidden" id="tempDivisionId" name="tempDivisionId"/>
								<input type="hidden" id="tempDepartmentId" name="tempDepartmentId"/>
								<input type="hidden" id="tempWardId" name="tempWardId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>