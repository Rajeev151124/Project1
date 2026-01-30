<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.CcGroupHierarchyAssignmentTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.CcGroupHierarchyAssignmentTbl" scope="page" />
	<head>
		<script>
		
			function set(target) {
				document.assignForm.dispatch.value	=	target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function removeAssignValidations() {
				$('#costCenterGroupId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#costCenterGroupId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#costCenterHierarchyId').removeClass('validate[required]');
				$('#costCenterGroupId').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#assignForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Cost Center Group To Cost Center Hierarchy Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		} if(request.getAttribute("formBean") != null) {
					form 					= 	(CcGroupHierarchyAssignmentTbl) request.getAttribute("formBean");
				}	
				Vector listofCcgs 			= 	new Vector();
				try {
					if(request.getAttribute("listOfCcgs") != null) {
						String str 			= 	request.getAttribute("listOfCcgs").toString();
						StringTokenizer st	= 	new StringTokenizer(str,",");
						while(st.hasMoreTokens()) {
							listofCcgs.add(st.nextToken());			
						}
					} 
				} catch (Exception e) {
					e.printStackTrace();
				}	%>
			});
			
			function viewHistory(){
				var value=$("#costCenterHierarchyId option:selected").text();
				window.open('changeHistory.jsp?name=Cost Center Hierarchy&id='+value+'&tableName=cc_group_hierarchy_assignment_tbl','127','width=500,height=300')
			}
			function resetFormAndPreventSubmit() {
                 document.getElementById('assignForm').reset();
                       removeAssignValidations();  
                              
            }
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Cost Center Group To Cost Center Hierarchy</h3>    
				</div>
				<form id="assignForm" name="assignForm" method="post" action="ccgToCchAssignAction.do">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Cost Center Hierarchy  <span class="mandatory">*</span></td>
							<td width="50%" align="left"><select id="costCenterHierarchyId" name="costCenterHierarchyId" class="input_field_ldropdown validate[required]"/>            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getCchList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int cchId			=	0;
									if(form.getMasterCostCenterHierarchyTbl()  != null) {
										cchId			=	form.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(cchId == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							<input type="submit" id="search" name="search" value="search" onclick="removeAssignValidations();set('searchCcgToCchAssign');"/> </td>
						</tr>
						<tr>
							<td align="right">Cost Center Group <span class="mandatory">*</span></td>
					<% 			Hashtable ht			= 	util.getCcgList();
								ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
								int listSize			=	0;
								if(listOfIds != null) {
									listSize			=	listOfIds.size();
								}	%> 	
							<td align="left"><select class="input_field_ldropdown" id="costCenterGroupId" name="costCenterGroupId" multiple="multiple" size="<%=listSize%>" />
					<% 			try{
									String id			=	"";
									String desc			=	"";
									for(int i=0;i<listOfIds.size();i++){
										id 				= 	listOfIds.get(i).toString();
										desc 			= 	ht.get(Integer.parseInt(id)).toString();
										if(listofCcgs.contains(id)) { 	%>					
											<option value="<%=id%>" selected="selected"><%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>"><%=desc%></option>
					<%					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>          
										<input type="submit" id="update" name="update" value="Update" onclick="addAssignValidations();set('updateCcgToCchAssign');"/>
										<input type="button" value="View History" onClick="viewHistory()" />
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="addAssignValidations();set('saveCcgToCchAssign')"/>
					<% 			}	  %>
								<input type="reset" id="reset" name="reset" value="Reset" onclick="resetFormAndPreventSubmit();"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>