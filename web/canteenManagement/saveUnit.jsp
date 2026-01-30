<%@page import="com.cgsl.neura.bean.MasterUnitTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterUnitTbl" scope="page" />
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>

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
							form 	=	(MasterUnitTbl) request.getAttribute("formBean");
						} if(form.getUnitCode() != null) { %>
							$("#unitCode").val('<%=form.getUnitCode()%>');
				<%		} if(form.getUnitDesc() != null) { %>	
							$("#unitDesc").val('<%=form.getUnitDesc()%>');
				<%		} if(request.getAttribute("buttonText") != null) {	
							if(request.getAttribute("buttonText").equals("update")) {	%>	
								document.getElementById("unitCode").readOnly	= 	false;
								$("#unitId").val('<%=form.getUnitId()%>');
				<%		}
					} %>
		 }
			
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Units', 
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
					<h3>Unit Type</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveUnitAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td align="right">Unit Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="unitCode" name="unitCode" class="input_field_medium validate[required,minSize[4]]"  maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right"> Unit Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="unitDesc" name="unitDesc" class="input_field_medium validate[required]" /></td>
						</tr>
						<tr>
								<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
										
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
									
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="unitId" name="unitId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>