<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterProfitCenterGroupTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterProfitCenterGroupTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory() {
				var value			=	document.getElementById('profitCenterGroupCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Profit Center Group Code&id='+value+'&tbl=master_profit_center_group_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterProfitCenterGroupTbl) request.getAttribute("formBean");
					if(form.getProfitCenterGroupCode() != null) { %>
						document.getElementById("profitCenterGroupCode").value		=	'<%=form.getProfitCenterGroupCode()%>';
		<%			} if(form.getProfitCenterGroupDesc() != null) { %>	
						document.getElementById("profitCenterGroupDesc").value		=	'<%=form.getProfitCenterGroupDesc()%>';
		<%			} if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {	%>	
							document.getElementById("profitCenterGroupCode").readOnly= 	true;
							document.getElementById("profitCenterGroupId").value	= 	'<%=form.getProfitCenterGroupId()%>';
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
			            title:    'Profit Center Group', 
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
					<h3>Profit Center Group </h3>    
				</div>
				<form id="saveForm" name="saveForm" action="profitCenterGroupAction.do" method="post">
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Profit Center Group Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="profitCenterGroupCode" name="profitCenterGroupCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Profit Center Group Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="profitCenterGroupDesc" name="profitCenterGroupDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]"  maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('updateProfitCenterGroup')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('saveProfitCenterGroup');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="profitCenterGroupId" name="profitCenterGroupId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>