<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterDeptDocWardTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterDeptDocWardTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 6000)
				document.assignForm.dispatch.value 	= 	target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function removeAssignValidations() {
				$('#wardId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#wardId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#employeeId').removeClass('validate[required]');
				$('#departmentId').removeClass('validate[required]');
				$('#wardId').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#assignForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Employee To Ward Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		} if(request.getAttribute("formBean") != null) {
					form 					= 	(MasterDeptDocWardTbl) request.getAttribute("formBean");
				}
				Vector listOfWards 			= 	new Vector();
				try {
					if(request.getAttribute("listOfWards") != null) {
						long empId			=	0;
						int depId			=	0;
						if(form.getEmpDetailsTbl() != null) {
							empId			=	form.getEmpDetailsTbl().getEmployeeId();
						} if(form.getMasterDepartmentTbl() != null) {
							depId			=	form.getMasterDepartmentTbl().getDeptId();
						} 	%>
						document.getElementById("employeeId").disabled		=	true;
						document.getElementById("departmentId").disabled	=	true;
						document.getElementById("search").disabled			=	true;
						document.getElementById("tempEmployeeId").value		=	'<%=empId%>';
						document.getElementById("tempDepartmentId").value	=	'<%=depId%>';
		<%				String str 			= 	request.getAttribute("listOfWards").toString();
						StringTokenizer st	= 	new StringTokenizer(str,",");
						while(st.hasMoreTokens()) {
							listOfWards.add(st.nextToken());			
						}
					} 
				} catch (Exception e) {
					e.printStackTrace();
				}	%> 
			});
			
			function viewHistory(){
				var value=document.getElementById('employeeId').value;
				window.open('changeHistory.jsp?name=Doctor Id&id='+value+'&tableName=master_dept_doc_ward_tbl','127','width=500,height=300')
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Assign Employee to Ward</h3>    
				</div>
				<form name="assignForm" id="assignForm" action="employeeToWardAssignAction.do" method="post">
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Employee <span class="mandatory">*</span></td>
							<td width="50%"><select class="input_field_mdropdown validate[required]" id="employeeId" name="employeeId" onchange="getDepartmentFromEmployee(this.value,'departmentId')">
								<option value="">Select</option>
					<% 			try {
									Hashtable ht		= 	util.getEmployeeList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									int id				=	0; 
									String desc			=	"";
									Long empId			=	0L;
									if(form.getEmpDetailsTbl()  != null) {
										empId			=	form.getEmpDetailsTbl().getEmployeeId(); 
									}
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(id).toString();
											if(empId == id) {	 %>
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
							<td align="right">Department <span class="mandatory">*</span></td>
							<td><select class="input_field_mdropdown validate[required]" id="departmentId" name="departmentId" onchange="getWardName(this.value,'wardId')" >
								<option value="">Select</option>
					<%			if(form.getMasterDepartmentTbl()  != null) {	
									String deptDesc		=	util.getDepartmentNameFromDepartmentId(form.getMasterDepartmentTbl().getDeptId());%>
									<option value="<%=form.getMasterDepartmentTbl().getDeptId()%>" selected="selected"><%=deptDesc%></option>
					<%			} else {	%>						
									
					<%			} 	%>
							</select>
								<input type="submit" name="search" id="search" value="Search" onclick="removeAssignValidations();set('searchEmployeeToWardAssign');"/>
							</td>
						</tr>
						<tr>
							<td align="right">Ward <span class="mandatory">*</span></td>
					<%		int deptId=0;
							if(form.getMasterDepartmentTbl()  != null) {
								deptId					=	form.getMasterDepartmentTbl().getDeptId();
							}
							Hashtable ht				= 	util.getWardsByDepartmentId(deptId);
							ArrayList listOfIds 		=	(ArrayList) ht.get("Ids");
							int listSize				=	0;
							if(listOfIds != null) {
								listSize				=	listOfIds.size();
							}	%>
							<td><select class="input_field_mdropdown" id="wardId" name="wardId" multiple="multiple" size="20">
					<%			try {
									String id			=	"";
									String desc			=	"";
									if(listOfIds != null) {
										for(int i=0;i<listOfIds.size();i++) {
											id 			= 	listOfIds.get(i).toString();
											desc 		= 	ht.get(Integer.parseInt(id)).toString();
											if(listOfWards.contains(id)) { %>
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
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents"  onclick="addAssignValidations();set('updateEmployeeToWardAssign')"/>
										<input type="button" id="View History" value="View History" onClick="viewHistory()" />
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents"  onclick="addAssignValidations();set('saveEmployeeToWardAssign')" />
					<%			}	%>
								<input type="submit" id="reset" name="reset" value="Reset" onclick="removeAssignValidations();set('searchEmployeeToWardAssign');"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="tempEmployeeId" name="tempEmployeeId"/>
								<input type="hidden" id="tempDepartmentId" name="tempDepartmentId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>