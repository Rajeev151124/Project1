<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterCheckoutTypeTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterCheckoutTypeTbl" scope="page" />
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
				var value=document.getElementById('checkoutTypeCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=CheckOutType ID&id='+value+'&tbl=master_checkout_type_tbl','127','width=500,height=300');
				targetWin.focus();
			}
	
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterCheckoutTypeTbl) request.getAttribute("formBean");
				} if(form.getCheckoutTypeId() != null) { %>
					$("#Id").val('<%=form.getCheckoutTypeId()%>');
		<%		}if(form.getCheckoutTypeCode() != null) { %>
					$("#checkoutTypeCode").val('<%=form.getCheckoutTypeCode()%>');
		<%		}if(form.getCheckoutTypeDesc() != null) { %>	
					$("#checkoutTypeDesc").val('<%=form.getCheckoutTypeDesc()%>');
		<%		} if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {	%>	
					document.getElementById("checkoutTypeCode").readOnly= 	true;
						$("#checkoutTypeId").val('<%=form.getCheckoutTypeId()%>');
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
			            title:    'CheckOutType', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>		
				loadValues();
			});
            function checkQuote() {
                    if(event.keyCode == 34) {//double quotes
                    event.keyCode = 0;
                    return false;
                    }
                    if(event.keyCode == 39) {//single quotes
                    event.keyCode = 0;
                    return false;
                    }
			}
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Save Checkout Type</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveCheckOutType.do" method="post">			
					<table width="100%">
						<tr>
							<td width="50%" align="right">Checkout Type Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="checkoutTypeCode" name="checkoutTypeCode" style="text-transform: uppercase;" class="input_field_medium validate[required]" onkeypress="return checkQuote();" maxlength="10"/></td>
						</tr>								
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="checkoutTypeDesc" name="checkoutTypeDesc" style="text-transform: uppercase;" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[256]]" onkeypress="return checkQuote();" maxlength="40"/></td>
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
								<input type="hidden" id="checkoutTypeId" name="checkoutTypeId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>