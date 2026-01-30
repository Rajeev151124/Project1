<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.ProfitCenterGroupAssignmentTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.ProfitCenterGroupAssignmentTbl" scope="page" />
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
				$('#profitCenterGroupId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#profitCenterGroupId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#profitCenterHierarchyId').removeClass('validate[required]');
				$('#profitCenterGroupId').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#assignForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});// for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Profit Center Group To Profit Center Hierarchy Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		} if(request.getAttribute("formBean") != null) {
					form 					= 	(ProfitCenterGroupAssignmentTbl) request.getAttribute("formBean");
				}	
				Vector listofPcgs 			= 	new Vector();
				try {
					if(request.getAttribute("listOfPcgs") != null) {
						String str 			= 	request.getAttribute("listOfPcgs").toString();
						StringTokenizer st	= 	new StringTokenizer(str,",");
						while(st.hasMoreTokens()) {
							listofPcgs.add(st.nextToken());			
						}
					} 
				} catch (Exception e) {
					e.printStackTrace();
				}	%>	
			});

            function resetFormAndPreventSubmit() {
                 document.getElementById('assignForm').reset();
                       removeAssignValidations();  
                              set('searchPcgToPchAssign'); 
            }

			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Profit Center Group To Profit Center Hierarchy</h3>    
				</div>
				<form id="assignForm" name="assignForm" method="post" action="pcgToPchAssignAction.do">			
					<table width="100%">
						<tr>
							<td width="50%" align="right">Profit Center Hierarchy <span class="mandatory">*</span></td>
							<td width="50%" align="left"><select id="profitCenterHierarchyId" name="profitCenterHierarchyId" class="input_field_ldropdown validate[required]"/>            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getPchList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int pchId			=	0;
									if(form.getMasterProfitCenterHierarchyTbl()  != null) {
										pchId			=	form.getMasterProfitCenterHierarchyTbl().getProfitCenterHierarchyId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(pchId == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							<input type="submit" id="search" name="search" value="Search" onclick="removeAssignValidations();set('searchPcgToPchAssign');"/> </td>
						</tr>
						<tr>
							<td align="right">Profit Center Group <span class="mandatory">*</span></td>
					<% 			Hashtable ht			= 	util.getPcgList();
								ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
								int listSize			=	0;
								if(listOfIds != null) {
									listSize			=	listOfIds.size();
								}	%> 	
							<td align="left"><select class="input_field_ldropdown validate[required]" id="profitCenterGroupId" name="profitCenterGroupId" multiple="multiple" size="<%=listSize%>" />
					<% 			try{
									String id			=	"";
									String desc			=	"";
									for(int i=0;i<listOfIds.size();i++){
										id 				= 	listOfIds.get(i).toString();
										desc 			= 	ht.get(Integer.parseInt(id)).toString();
										if(listofPcgs.contains(id)) { 	%>					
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
										<input type="submit" id="update" name="update" value="Update" onclick="addAssignValidations();set('updatePcgToPchAssign');"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="addAssignValidations();set('savePcgToPchAssign')"/>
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