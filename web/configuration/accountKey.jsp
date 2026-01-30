<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterAccountKeyTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterAccountKeyTbl" scope="page" />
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
				document.saveForm.dispatch.value		=	target;
			}
			
			function viewHistory(){
				var value=document.getElementById('accountKeyCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Account Key Code&id='+value+'&tbl=master_account_key_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			function loadValues(){
			<%	if(request.getAttribute("akform")!=null) {
					bean 	=	(MasterAccountKeyTbl)request.getAttribute("akform");
					if(bean.getAccountKeyCode() !=null){     %>	
						$("#accountKeyId").val('<%=bean.getAccountKeyId()%>');
						$("#accountKeyCode").val('<%=bean.getAccountKeyCode()%>');
			<%	    } if(bean.getAccountKeyDesc()!=null){    %>	
						$("#accountKeyDesc").val('<%=bean.getAccountKeyDesc()%>');
			<%		} if(request.getAttribute("buttonText")!=null){	
						if(request.getAttribute("buttonText").equals("update")){            	%>	
							document.getElementById("accountKeyCode").readOnly	= true;
			<%          }
					}
				}	%>
			}
			
			$(document).ready(function(){
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<% 	if(request.getAttribute("status")!=null) {
					String status =	(String)request.getAttribute("status");%>	
					jQuery.blockUI( { 
						theme:     true, 
						title:    'ACCOUNT KEY', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
			<% 	}	%>
				loadValues();	
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Account Key</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="accountkeyAction.do" method="post">
					<table width="100%">
						<tr >
							<td width="50%" align="right">Account Key Code <span class="mandatory">*</span></td>
							<td align="left">
								<input type="text" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" id="accountKeyCode" maxlength="4" name="accountKeyCode" value="" />
							</td>
						</tr>
						<tr >
							<td align="right">Account Key Description <span class="mandatory">*</span></td>
							<td align="left"><input type="text" style="text-transform:uppercase" class="input_field_large validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" id="accountKeyDesc" maxlength="40" name="accountKeyDesc" value=""/></td>
						</tr>
						<tr>
							<td colspan="2" align="right">
<%								if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {%>
										<INPUT type="button" value="View History" onClick="viewHistory()">
										<input name="update" type="submit" id="update"  value="Update" class="addPointerEvents" onClick="set('updateAccountKey');" />
										<input type="button" value="Reset" name="reset" id="reset" onclick="loadValues();" />
<%									}
								}else {	%>
									<input name="save" type="submit" id="save"  value="Save" class="addPointerEvents" onClick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
<% 								}  	%>
								<input type="hidden" name="dispatch" id="dispatch"/>  
								<input type="hidden" id="accountKeyId" name="accountKeyId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</td>
						</tr>
					</table>
				</form>	
			</div>
		</div>
	</body>