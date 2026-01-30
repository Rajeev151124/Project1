<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterAccountGroupTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterAccountGroupTbl" scope="page" />
	<head>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value	=	target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function compare() {
				if($("#toNo").val()<$("#fromNo").val()){
					alert("To Number should be greater than From Number");
					document.getElementById("toNo").value		=	"";
					return false;
				}
			}
			
			function viewHistory() {
				var value	=	document.getElementById('accountGroupId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Account Group Code&id='+value+'&tableName=master_account_group_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			function loadValues() {
				
		<%		if(request.getAttribute("AccountForm")!=null) {
					bean			=	(MasterAccountGroupTbl)request.getAttribute("AccountForm");
					if(bean.getAccountGroupCode()!=null) { 	%>
						$("#accountGroupCode").val('<%=bean.getAccountGroupCode()%>');
						$("#accountGroupId").val('<%=bean.getAccountGroupId()%>');
		<%			} if(bean.getAccountGroupDesc()!=null) { %>	
						$("#accountGroupDesc").val('<%=bean.getAccountGroupDesc()%>');
		<%			} if(bean.getFromNo()!=null) { %>	
						$("#fromNo").val('<%=bean.getFromNo()%>');
		<%			} if(bean.getToNo()!=null){	%>		
						$("#toNo").val('<%=bean.getToNo()%>');
		<%			} if(bean.getAccountType()!=null && bean.getAccountType().equalsIgnoreCase("Profit and Loss")){	%>
						document.getElementById("accountRadio1").checked = true;
						document.getElementById("accountRadio2").checked = false;
        <%			}else if(bean.getAccountType()!=null && bean.getAccountType().equalsIgnoreCase("Balance Sheet")){ %>
						document.getElementById("accountRadio2").checked = true;
						document.getElementById("accountRadio1").checked = false;
		<%			}
		         if(request.getAttribute("buttonText")!=null){	
						if(request.getAttribute("buttonText").equals("update")){ %>	
							document.getElementById("accountGroupCode").readOnly	= true;
		<%				}
					}
							
				}%>					
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null) {
					String status 	=	(String)request.getAttribute("status");   %>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'ACCOUNT GROUP', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<%		}				%>
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Account Group</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="accountGroupAction.do" method="post">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Account Group Code <span class="mandatory">*</span></td>
							<td><input type="text" id="accountGroupCode" name="accountGroupCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4"/></td>
						</tr>
						<tr>
							<td align="right">Account Group Name <span class="mandatory">*</span></td>
							<td><input type="text" id="accountGroupDesc" name="accountGroupDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40" /></td>
						</tr>
						<tr>
							<td align="right">Account Group Number Range (From-To) <span class="mandatory">*</span></td>
							<td>
								<input type="text" id="fromNo" name="fromNo" class="input_field_medium validate[required,custom[onlyNumbers],minSize[10],maxSize[10]]" maxlength="10" value="" /> - 
								<input type="text" id="toNo" name="toNo" class="input_field_medium validate[required,custom[onlyNumbers],minSize[10],maxSize[10]]" maxlength="10" value="" />
							</td>
						</tr>
						<tr>
							<td align="right">Account Type <span class="mandatory">*</span></td>
							<td>
	<%							if(request.getAttribute("BalanceSheet")!=null && request.getAttribute("BalanceSheet").equals("Balance Sheet")) {%>
										<input id="accountRadio1" name="accountType" type="radio" value="Profit and Loss"/><span title="Profit & Loss Statement Account">P&amp;L  Statement Account </span>&nbsp
										<input id="accountRadio2" name="accountType" type="radio" value="Balance Sheet" checked />Balance Sheet Account
	<%							} else {	%>
									<input id="accountRadio1" name="accountType" type="radio" value="Profit and Loss" checked /><span title="Profit & Loss Statement Account">P&amp;L  Statement Account </span>&nbsp
									<input id="accountRadio2" name="accountType" type="radio" value="Balance Sheet" />Balance Sheet Account
	<%							}	%>	
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2"> 
	<%							if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input name="update" type="submit" value="Update" id="update" onclick="set('updateAccountGroup');compare()"/>
										<input id="reset" name="reset" type="Button" value="Reset" onclick="loadValues();"/>
	<%					     		}
								}else {	  %>
									<input name="save" type="submit" id="save" value="Save" onclick="set('saveAccountGroup');compare()"/>
									<input id="reset" name="reset" type="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
	<%	 						}  	%>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" id="accountGroupId" name="accountGroupId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>	
				</form>
			</div>
		</div>
	</body>