<%@page import="org.apache.struts.Globals"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterPayerInsuranceTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%	Utility util = Utility.getInstance();%>
	
	
	
<jsp:useBean id="payerInsuranceBean" class="com.cgsl.neura.bean.MasterPayerInsuranceTbl" scope="page" />
	<head>
	   <script>
	   <%	TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);	%>
	
		<%	SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy"); %>
		
			function set(target) {
				document.saveForm.dispatch.value=target;
			}
			
			function loadValues() {
				<% 		if(request.getAttribute("msCustomerSpBean") != null && request.getAttribute("msCustomerSpBean") != "") {
					payerInsuranceBean 	=	(MasterPayerInsuranceTbl)request.getAttribute("msCustomerSpBean");  %>
							$("#payerInsuranceCode").val('<%=payerInsuranceBean.getPayerInsuranceCode()%>') ;				
							$("#payerInsuranceDesc").val('<%=payerInsuranceBean.getPayerInsuranceDesc()%>');
							$("#companyName").val('<%=payerInsuranceBean.getaddress()%>');
				<%  	} if(request.getAttribute("buttonText") != null) {	
							if(request.getAttribute("buttonText").equals("update")) {   	%> 
								document.getElementById("payerInsuranceCode").readOnly	= 	true;
								$('#payerInsuranceCode').removeClass('validate[required,custom[onlyLetterNumber],ajax[ajaxCodeCheckingCall],minSize[4],maxSize[4]]');
				<%   	  	}
						}	%>
					}
			$(document).ready(function() {
				
				
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Customer/Payer/Corporate', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <%} %>	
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
					<h3>MS Customer</h3>    
				</div>
				<form  id="saveForm" name="saveForm" action="saveMsCustomerSpAction.do" method="post">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Customer Code <span class="mandatory">*</span></td>
							<td><input type="text" id="payerInsuranceCode" name="payerInsuranceCode"   style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[10]]" maxlength="20"  /></td>
						</tr>  
						<tr>
							<td width="50%" align="right">Customer Description <span class="mandatory">*</span></td>
							<td><input type="text" id="payerInsuranceDesc"  name="payerInsuranceDesc"  style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace]">  </td>
						</tr>
						 <tr>
							<td width="50%" align="right"> Company Name/Address <span class="mandatory">*</span></td>
							<td><input type="text" id="companyName"  name="companyName"   style="text-transform:uppercase" class="input_field_medium validate[required]" onkeypress="return checkQuote();"> </td>
						</tr>
						<!--<tr>
							<td  width="50%" align="right"> Dummy Address <span class="mandatory">*</span></td>
							<td  width="50%" ><input type="text" id="dummyaddress" name="dummyaddress" style="text-transform:capitalize;"  class="input_field_medium validate[required]" /> </td>
							</tr>
						<tr>
							<td  width="50%" align="right"> Address2 <span class="mandatory">*</span></td>
							<td  width="50%" ><input type="text" id="address2" name="address2" style="text-transform:capitalize;"  class="input_field_medium validate[required]" maxlength="40" /> </td>
							</tr>
							<tr>
							<td  width="50%"align="right"> Address3 <span class="mandatory">*</span></td>
							<td  width="50%" ><input type="text" id="address3" name="address3" style="text-transform:capitalize;"  class="input_field_medium validate[required]" maxlength="40" /> </td>
						</tr>	
						<tr><td width="50%" align="right" > Address4 </td>
						<td ><input type="text" id="address4" name="address4" class="input_field_medium validate[optional]"  maxlength="40"/></td>
						</tr>
						<tr>
						<td width="50%" align="right"> Address5 </td>
						<td ><input type="text" id="address5" name="address5" class="input_field_medium validate[optional]"  maxlength="40"/></td>
						</tr> -->
								
					<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input name="update" type="submit" value="Update" id="update" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			</div>
		</div>
	</body>