<%@page import="com.cgsl.neura.bean.MasterCanteenCustomerTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterCanteenCustomerTbl" scope="page" />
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
							form 	=	(MasterCanteenCustomerTbl) request.getAttribute("formBean");
						} if(form.getCustomerCode() != null) { %>
							$("#customerCode").val('<%=form.getCustomerCode()%>');
				<%		} if(form.getCustmorName() != null) { %>	
							$("#custmorName").val('<%=form.getCustmorName()%>');
				<% 		} if(form.getMobileNumber() != null) { %>	
							$("#mobileNumber").val('<%=form.getMobileNumber()%>');
				<%		} if(form.getEmailId() != null) { %>	
							$("#emailId").val('<%=form.getEmailId()%>');
				<%		} if(form.getAddress() != null) { %>	
							$("#address").val('<%=form.getAddress()%>');
				<%		}if(form.getIsActive()!=null && form.getIsActive()==1){%> 
                			document.getElementById("isActive").checked = true;
       			<%      }else{%>
           				   	document.getElementById("isActive").checked = false;
    		    <%       } 
				
				if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {	%>	
						document.getElementById("customerCode").readOnly	= 	false;
						$("#customerId").val('<%=form.getCustomerId()%>');
					<%		}
						} %>
			 }
			
			$(document).ready(function() {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Customer Canteen Creation', 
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
					<h3>Canteen Customer Creation</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="saveCanteenCustomerAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td align="right">Customer Code<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="customerCode" name="customerCode" class="input_field_medium validate[required]" maxlength="4"/>
						          &nbsp&nbsp
							<label>Active</label>
							<input  type="checkbox" id="isActive" name="isActive"  value="checked" checked /></td>
									</tr>
						</tr>
						<tr>
							<td align="right">Customer Name <span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="custmorName" name="custmorName" class="input_field_medium validate[required]" maxlength="20"/></td>
						</tr>
						
						<tr>
							<td align="right">Mobile<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="mobileNumber" name="mobileNumber" class="input_field_medium validate[required,custom[integer],minSize[10]]" maxlength="10"/></td>
						</tr>
						<tr>
							<td align="right">Email ID<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="emailId" name="emailId"   class="input_field_medium validate[custom[email]]"  maxlength="20" /></td>
						</tr>
						<tr>
							<td align="right">Address<span class="mandatory">*</span></td>
							<td colspan="3"><textarea style="border: outset;overflow:auto; " class="input_field_medium "   name="address" id="address" rows="3" cols="20"></textarea></td>
						</tr>
						<tr>
							<th class="tblFooters" align="center" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('update')" />
										
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" align="center" value="Save" onclick="set('save');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch" />
								<input type="hidden" id="customerId" name="customerId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>