<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.MasterErDisasterTypeTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterErDisasterTypeTbl" scope="page" />
	<head>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
			
			function viewHistory() {
				var value=document.getElementById('erDisasterTypeDesc').value;
				targetWin = window.open('changeViewHistory.jsp?name=DISASTER ID&id='+value+'&tbl=master_er_disaster_type_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
				<%		if(request.getAttribute("formBean") != null) {
							form 	=	(MasterErDisasterTypeTbl) request.getAttribute("formBean");
						} if(form.getErDisasterTypeCode() != null) { %>
							$("#erDisasterTypeCode").val('<%=form.getErDisasterTypeCode()%>');
				<%		} if(form.getErDisasterTypeDesc() != null) { %>	
							$("#erDisasterTypeDesc").val('<%=form.getErDisasterTypeDesc()%>');
				<%		} if(request.getAttribute("buttonText") != null) {	
							if(request.getAttribute("buttonText").equals("update")) {	%>	
								document.getElementById("erDisasterTypeCode").readOnly= 	true;
								$("#erDisasterTypeId").val('<%=form.getErDisasterTypeId()%>');
				<%			}
						} %>
					}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Disaster', 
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
					<h3>Save Disaster Type</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveDisasterType.do" method="post">			
					<table width="100%">
						<tr>
							<td align="right">Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="erDisasterTypeCode" name="erDisasterTypeCode" style="text-transform: uppercase;" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[256]]" maxlength="10"/></td>
						</tr>
														
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="erDisasterTypeDesc" name="erDisasterTypeDesc" style="text-transform: uppercase;" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[256]]" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="erDisasterTypeId" name="erDisasterTypeId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>