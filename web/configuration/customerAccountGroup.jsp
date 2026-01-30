<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterCustomerAccountGroupTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterCustomerAccountGroupTbl" scope="page" />
	<head>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value		=	target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory() {
				var value			=	document.getElementById('cagId').value;
				targetWin = window.open('changeViewHistory.jsp?name=CustomerAccountCode&id='+value+'&tbl=master_customer_account_group_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function checkNumberRange(target) {
				if(document.getElementById("fromNo").value != null && document.getElementById("fromNo").value != "" ) {
					if(document.getElementById("toNo").value != null && document.getElementById("toNo").value != "" ) {
						if(parseInt(document.getElementById("toNo").value) < parseInt(document.getElementById("fromNo").value)) {
							jQuery.blockUI( { 
								theme:     true, 
								title:    'CUSTOMER ACCOUNT GROUP', 
								message:  'To No Should be greater Than From No', 
								timeout:   2000 
							});
							return false;
						} else {
							set(target);
							return true;
						}
					}
				}
			}

			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 			=	(MasterCustomerAccountGroupTbl) request.getAttribute("formBean");
					if(form.getCagCode() != null) { %>
						$("#cagCode").val('<%=form.getCagCode()%>') ;	
		<%			} if(form.getCagDesc() != null) { %>
						$("#cagDesc").val('<%=form.getCagDesc()%>') ;	
		<%			} if(form.getPrefix() != null) { %>	
						$("#prefix").val('<%=form.getPrefix()%>') ;	
		<%			} if(form.getFromNo() != null) { %>	
						$("#fromNo").val('<%=form.getFromNo()%>') ;
		<%			} if(form.getToNo() != null) { %>
						$("#toNo").val('<%=form.getToNo()%>') ;		
		<%			} if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {   %>
							document.getElementById("cagCode").readOnly	= 	true;
							$('#cagCode').removeClass('validate[required,custom[onlyLetterNumber],maxSize[40]]');
							document.getElementById("cagId").value		= 	'<%=form.getCagId()%>';
							document.getElementById("currentNum").value	= 	'<%=form.getCurrentNo()%>';
		<%				}
					} 
				}	%>	
			}
			
			$(document).ready(function () {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");  %>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'CUSTOMER ACCOUNT GROUP', 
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
					<h3>Customer Account Group</h3>    
				</div>
				<form name="saveForm" id="saveForm" action="customerAccountGroupAction.do" method="post">
					<table width="100%">
						<tr>
							<td align="right">Customer Account Group Code <span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="cagCode" name="cagCode" style="text-transform:uppercase" class="input_field_large validate[required,custom[onlyLetterNumber],maxSize[40]]"/></td>
						</tr>
						<tr>
							<td align="right">Customer Account Group Name <span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="cagDesc" name="cagDesc"style="text-transform:uppercase"  class="input_field_large validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]"/></td>
						</tr>
						<tr>
							<td align="right">Prefix <span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="prefix" name="prefix" class="input_field_medium validate[required,custom[onlyLetterSp],minSize[4],maxSize[4]]"/></td>
						</tr>
						<tr>
							<td align="right">Customer Account Group Number Range (From-To) <span class="mandatory">*</span></td>
							<td>
								<input type="text" id="fromNo" name="fromNo" class="input_field_medium validate[required,custom[onlyNumbers],minSize[10],maxSize[10]]" maxlength="10" /> - 
								<input type="text" id="toNo" name="toNo" class="input_field_medium validate[required,custom[onlyNumbers],minSize[10],maxSize[10]]" maxlength="10" />
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2"> 
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onclick="viewHistory()" />
										<input type="submit" id="update" name="update" value="Update" onclick="return checkNumberRange('updateCustomerAccountGroup');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%		    	}
								} else {   %>
									<input type="submit" id="save" name="save" value="Save" onclick="return checkNumberRange('saveCustomerAccountGroup');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}	%>
								<input type="hidden" id="dispatch" name="dispatch"/> 
								<input type="hidden" id="cagId" name="cagId"/>
								<input type="hidden" id="currentNum" name="currentNum"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>			
	</body>