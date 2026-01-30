<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterCostCenterHierarchyTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterCostCenterHierarchyTbl" scope="page" />
	<head>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory() {
				var value			=	document.getElementById('costCenterHierarchyCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Cost Center Hierarchy Code&id='+value+'&tbl=master_cost_center_hierarchy_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterCostCenterHierarchyTbl) request.getAttribute("formBean");
				 	if(form.getCostCenterHierarchyCode() != null) { %>
						$("#costCenterHierarchyCode").val('<%=form.getCostCenterHierarchyCode()%>');
		<%			} if(form.getCostCenterHierarchyDesc() != null) { %>	
						$("#costCenterHierarchyDesc").val('<%=form.getCostCenterHierarchyDesc()%>');
		<%			} if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {	%>	
							document.getElementById("costCenterHierarchyCode").readOnly	= 	true;
							$("#costCenterHierarchyId").val('<%=form.getCostCenterHierarchyId()%>');
		<%				}
					}
				}	%>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Cost Center Hierarchy', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Cost Center Hierarchy</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="costCenterHierarchyAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Cost Center Hierarchy Code <span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="costCenterHierarchyCode" name="costCenterHierarchyCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4],ajax[ajaxCodeCheckingCall]]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Cost Center Hierarchy Description <span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="costCenterHierarchyDesc" name="costCenterHierarchyDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40],ajax[ajaxDescCheckingCall]]" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateCostCenterHierarchy')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('saveCostCenterHierarchy');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="costCenterHierarchyId" name="costCenterHierarchyId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>