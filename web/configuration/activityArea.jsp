<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterActivityAreaTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterActivityAreaTbl" scope="page" />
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
				var value			=	document.getElementById('activityAreaId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Activity Area Code&id='+value+'&tableName=master_activity_area_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterActivityAreaTbl) request.getAttribute("formBean");
				} if(form.getActivityAreaCode() != null) { %>
					$("#activityAreaCode").val('<%=form.getActivityAreaCode()%>');
		<%		} if(form.getActivityAreaDesc() != null) { %>	
					$("#activityAreaDesc").val('<%=form.getActivityAreaDesc()%>');
		<%		} if(form.getFlag() != null) { %>	
					$("select[name='flag'] option[value='<%=form.getFlag()%>']").attr("selected", true);		
		<%		} if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {	%>	
						document.getElementById("activityAreaCode").readOnly= 	true;
						$("#activityAreaId").val('<%=form.getActivityAreaId()%>');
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
			            title:    'Activity Area', 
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
					<h3>Activity Area</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="activityAreaAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Activity Area Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="activityAreaCode" name="activityAreaCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Activity Area Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="activityAreaDesc" name="activityAreaDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40"/></td>
						</tr>
						<tr>
							<td align="right">Activity Area type<span class="mandatory">*</span></td>
							<td align="left">
								<select id="flag" name="flag" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
									<option value="Clinical">Clinical</option>
									<option value="OT">OT</option>
									<option value="Ward">Ward</option>
									<option value="CT">CT</option>
									<option value="ED">ED</option>
								</select>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateActivityArea')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('saveActivityArea');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="activityAreaId" name="activityAreaId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>