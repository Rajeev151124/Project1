<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@page import="com.cgsl.neura.bean.MsMechanismOfInjTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MsMechanismOfInjTbl" scope="page" />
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
				var value=document.getElementById('mechanismOfInjDesc').value;
				targetWin = window.open('changeViewHistory.jsp?name=Injury ID&id='+value+'&tbl=ms_mechanism_of_inj_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
				<%		if(request.getAttribute("formBean") != null) {
							form 	=	(MsMechanismOfInjTbl) request.getAttribute("formBean");
						} if(form.getMechanismOfInjCode() != null) { %>
							$("#mechanismOfInjCode").val('<%=form.getMechanismOfInjCode()%>');
				<%		} if(form.getMechanismOfInjDesc() != null) { %>	
							$("#mechanismOfInjDesc").val('<%=form.getMechanismOfInjDesc()%>');
				<%		} if(request.getAttribute("buttonText") != null) {	
							if(request.getAttribute("buttonText").equals("update")) {	%>	
								document.getElementById("mechanismOfInjCode").readOnly= 	true;
								$("#mechanismOfInjId").val('<%=form.getMechanismOfInjId()%>');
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
			            title:    'Injury', 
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
					<h3>Save Mechanism Of Injury</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveMechanismInjury.do" method="post">			
					<table width="100%">
						<tr>
							<td align="right">Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="mechanismOfInjCode" name="mechanismOfInjCode" style="text-transform: uppercase;" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[256]]" maxlength="10"/></td>
						</tr>								
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="mechanismOfInjDesc" name="mechanismOfInjDesc" style="text-transform: uppercase;" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[256]]" maxlength="40"/></td>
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
								<input type="hidden" id="mechanismOfInjId" name="mechanismOfInjId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>