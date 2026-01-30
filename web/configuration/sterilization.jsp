<%@page import="com.cgsl.neura.bean.MasterSterilizationTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterSterilizationTbl" scope="page" />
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
				var value=document.getElementById('sterlCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=sterilization Code ID&id='+value+'&tbl=master_sterilization_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterSterilizationTbl)request.getAttribute("formBean");
				} if(form.getSterlCode() != null) { %>
					$("#sterlCode").val('<%=form.getSterlCode()%>');
		<%		} if(form.getSterlDesc() != null) { %>	
					$("#sterlDesc").val('<%=form.getSterlDesc()%>');
		<%		} if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {	%>	
						document.getElementById("sterlCode").readOnly= 	true;
						$("#sterilizationId").val('<%=form.getSterlId()%>');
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
			            title:    'Sterilization', 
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
					<h3>Sterilization</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveSterilizationAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Sterilization Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="sterlCode" name="sterlCode" class="input_field_medium validate[required]" maxlength="10"/></td>
						</tr>
						<tr>
							<td align="right">Sterilization Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="sterlDesc" name="sterlDesc" class="input_field_medium validate[required]" maxlength="40"/></td>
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
								<input type="hidden" id="sterilizationId" name="sterilizationId" value=""/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>