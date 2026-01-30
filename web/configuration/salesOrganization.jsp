<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.SalesOrganizationTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance(); %>
<%! @SuppressWarnings("rawtypes") %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.SalesOrganizationTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
			function viewHistory() {
				var value			=	document.getElementById('salesOrganizationCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Sales Organization Code&id='+value+'&tbl=sales_organization_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function loadValues() {
			<%	if(request.getAttribute("formBean") != null) {
					form 			=	(SalesOrganizationTbl) request.getAttribute("formBean");
					if(form.getSalesOrganizationCode() != null) { %>
						document.getElementById("salesOrganizationCode").value	=	'<%=form.getSalesOrganizationCode()%>';
			<%		} if(form.getSalesOrganizationDesc() != null) { %>	
						document.getElementById("salesOrganizationDesc").value	=	'<%=form.getSalesOrganizationDesc()%>';
			<%		} if(form.getAddress() != null) { %>	
						document.getElementById("address").value				=	'<%=form.getAddress()%>';
			<%	   }  if(form.getGeneratedBy()!=null && !form.getGeneratedBy().equals("")){ %>
				        document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
	         <%    }else{ %>
				        document.getElementById("genBy").value='';
	         <%   } %>
	                    document.getElementById("genDate").value		=	'<%=sdf.format(form.getGeneratedDate())%>';
		                document.getElementById("genTime").value		=	'<%=sdft.format(form.getGeneratedTime())%>';
			 <%	  if(request.getAttribute("buttonText") != null) {	
						if(request.getAttribute("buttonText").equals("update")) {   	%>	
							document.getElementById("salesOrganizationCode").readOnly	= 	true;
							document.getElementById("salesOrganizationId").value		= 	'<%=form.getSalesOrganizationId()%>';
			  <%}if(form.getMasterCurrencyTbl().getCurrencyId()!=null){ %>		
					  document.getElementById("currencyId").value='<%=form.getMasterCurrencyTbl().getCurrencyId()%>';
		     <%			}
					} 					 
				}	%>	
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Sales Organization', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} %>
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
					<h3>Sales Organization</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="salesAction.do" method="post">
					<table width="100%">															
						<tr>
							<td width="50%" align="right">Sales Organization Code<span class="mandatory">*</span> </td>
							<td><input type="text" id="salesOrganizationCode" name="salesOrganizationCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber]]" maxlength="4" /></td>
						</tr>
						<tr>
							<td align="right">Sales Organization Description<span class="mandatory">*</span></td>
							<td><input type="text" id="salesOrganizationDesc" name="salesOrganizationDesc" maxlength="40" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace]]"/></td>
						</tr>
						<tr>
							<td align="right">Currency <span class="mandatory">*</span></td>
							<td><select id="currencyId" name="currencyId" class="input_field_medium validate[required]">
									<option value="">Select</option>
<%	 								try {
										Hashtable ht		= 	util.getCurrencyList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";Integer currencyID = 0;
										if(form.getMasterCurrencyTbl() != null) {
											 currencyID	=	form.getMasterCurrencyTbl().getCurrencyId(); 
										}
										if(listOfIds!=null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(currencyID.equals(id)) {  %>
													<option value="<%=id%>" selected><%=desc%></option>
<%												}else {     %>
													<option value="<%=id%>" ><%=desc%></option>
<%												}
											}
										} 	
									}catch(Exception ex) {
										ex.printStackTrace();
									} %>
							</select></td>
						</tr>
						<tr>
							<td align="right">Address </td>
							<td><input type="text" id="address" name="address" class="input_field_medium validate[optional,custom[onlyAddress],maxSize[40]]" onkeypress="return checkQuote();" maxlength="40"/></td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2"> 
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onclick="viewHistory()" />
										<input type="submit" id="update" name="update" value="Update" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
					<%		    	}
								} else {   %>
									<input type="submit" id="save" name="save" value="Save" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
					<% 			}	%>
								<input type="hidden" id="dispatch" name="dispatch"/> 
								<input type="hidden" id="salesOrganizationId" name="salesOrganizationId"/>
								<input type="hidden" name="genBy" id="genBy"/>
								<input type="hidden" name="genDate" id="genDate"/>
								<input type="hidden" name="genTime" id="genTime"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>	
				</form>
			</div>
		</div>
	</body>