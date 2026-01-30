<%@page import="com.cgsl.neura.hrBean.MasterHrEducationTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<jsp:useBean id="form" class="com.cgsl.neura.hrBean.MasterHrEducationTypeTbl" scope="page" />
	<head>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
									
			function loadValues() {
				<%		if(request.getAttribute("formBean") != null) {
							form 	=	(MasterHrEducationTypeTbl) request.getAttribute("formBean");
						} if(form.getEduCode() != null) { %>
							$("#eduCode").val('<%=form.getEduCode()%>');
				<%		} if(form.getEduDesc() != null) { %>	
							$("#eduDesc").val('<%=form.getEduDesc()%>');
				<%		} if(request.getAttribute("buttonText") != null) {	
							if(request.getAttribute("buttonText").equals("update")) {	%>	
								document.getElementById("eduCode").readOnly	= 	true;
								$("#eduTypeId").val('<%=form.getEduId()%>');
				<%		}
					} %>
		 }
			
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Education Type', 
			            message:  '<%=status%>', 
			            timeout:   3000 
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
					<h3>Education Type</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveEducationTypeAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td align="right">Education Type Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="eduCode" name="eduCode" class="input_field_medium validate[required,custom[onlyLetterSp]]" maxlength="10"/></td>
						</tr>
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="eduDesc" name="eduDesc" class="input_field_medium validate[required,custom[onlyLetterSp]]" maxlength="50"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
										
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save');" />
									
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="eduTypeId" name="eduTypeId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>