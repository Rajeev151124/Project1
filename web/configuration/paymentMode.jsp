<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.MasterPaymentModeTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util=Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterPaymentModeTbl" scope="page" />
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
				var value=document.getElementById('paymentModeCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Payment Mode Code&id='+value+'&tbl=master_payment_mode_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
		<%		if(request.getAttribute("formBean") != null) {
					form 	=	(MasterPaymentModeTbl) request.getAttribute("formBean");
				} if(form.getPaymentModeCode() != null) { %>
					$("#paymentModeCode").val('<%=form.getPaymentModeCode()%>');
		<%		} if(form.getPaymentModeDesc() != null) { %>	
					$("#paymentModeDesc").val('<%=form.getPaymentModeDesc()%>');
		<%		} if(request.getAttribute("buttonText") != null) {	
					if(request.getAttribute("buttonText").equals("update")) {	%>	
						document.getElementById("paymentModeCode").readOnly	= 	true;
						$("#paymentModeId").val('<%=form.getPaymentModeId()%>');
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
			            title:    'Payment Mode', 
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
					<h3>Payment Mode</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="savePaymentModeAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Payment Mode Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="paymentModeCode" name="paymentModeCode" class="input_field_medium validate[required]" maxlength="10"/></td>
						</tr>
						<tr>
							<td align="right">Description<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="paymentModeDesc" name="paymentModeDesc" class="input_field_medium validate[required]" maxlength="40"/></td>
						</tr>
						<tr>
							<td align="right">GL Account<span class="mandatory">*</span></td>
							<td align="left">
								<select id="glAccountSpDesc" name="glAccountSpDesc" class="input_field_mdropdown validate[required]">
									<option  value="">Select</option>
										<% try{
												 Hashtable ht			=	util.getGlAccountSp() ;
												 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
												 Integer id=0; String desc="";
												 int glId=0;
												 if(form.getMsGlAccountSpTbl() != null) {
													glId		=	form.getMsGlAccountSpTbl().getGlAccountSpId(); 
												 }
											 	for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(id==glId ){%>
														<option selected="true" value="<%=id%>"> <%=desc%></option>
											   <%  	}else {  %>
														<option value="<%=id%>"> <%=desc%></option>
											  <%    }	
										  		} 
										 	}catch(Exception ex){
										 		ex.printStackTrace();
									 		} %>	
								</select>
							</td>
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
								<input type="hidden" id="paymentModeId" name="paymentModeId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>