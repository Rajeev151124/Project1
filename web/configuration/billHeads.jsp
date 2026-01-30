<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterBillHeadsTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterBillHeadsTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.saveForm.dispatch.value	=	target;	
			}
			
			function viewHistory() {
				var value=document.getElementById('billHeadsCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Bill Head Code&id='+value+'&tbl=master_bill_heads_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterBillHeadsTbl) request.getAttribute("formBean");
				} if(form.getBillHeadsCode() != null) { %>
					$("#billHeadsCode").val('<%=form.getBillHeadsCode()%>');
		<%		} if(form.getBillHeadsDesc() != null) { %>	
					$("#billHeadsDesc").val('<%=form.getBillHeadsDesc()%>');
		<%		} if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {	%>	
						document.getElementById("billHeadsCode").readOnly= 	true;
						$("#billHeadsId").val('<%=form.getBillHeadsId()%>');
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
			            title:    'Bill Heads', 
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
					<h3>Bill Heads</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveBillHeadsAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Bill Heads Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="billHeadsCode" name="billHeadsCode" style="text-transform:uppercase" onkeyup="this.value = this.value.replace(/[^[a-zA-Z0-9]/, '')" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[2],maxSize[4]]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="billHeadsDesc" name="billHeadsDesc" style="text-transform:uppercase" onkeyup="this.value = this.value.replace(/[^[a-zA-Z0-9, ]/, '')" class="input_field_medium validate[required]" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="set('update')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="billHeadsId" name="billHeadsId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>