<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterGlAccountTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<jsp:useBean id="gl" class="com.cgsl.neura.bean.MasterGlAccountTbl" scope="page" />
<% Utility util = Utility.getInstance(); %>
<%!@SuppressWarnings("unchecked")%>
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script type="text/javascript" src="js/ajax.js"></script>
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
			function setStatus() {
				if(document.insertForm.relevantCashflow.checked) {
					document.insertForm.relevantCashflow.value	=	true;
				}else {
					document.insertForm.relevantCashflow.value	=	false;
				}
			}
			
			function viewHistory() {
				var value	=	document.getElementById('glAccountCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=G/L Account Code&id='+value+'&tbl=master_gl_account_tbl','127','width=500,height=300')
				targetWin.focus();
			}

			function loadValues(){
		<%		if(request.getAttribute("glform")!=null) {
					gl	=	(MasterGlAccountTbl)request.getAttribute("glform");
					if(gl.getGlAccountCode()!= null && gl.getGlAccountCode()!="") {
						if(gl.getAccountType() != null ){%>
							$('#accountType').val('<%=gl.getAccountType()%>');
		<%				}else{%>
							document.getElementById('accountType1').checked=true;
		<%				}	%>
						$('#glAccountCode').val('<%=gl.getGlAccountCode()%>');
						$('#glAccountID').val('<%=gl.getGlAccountId()%>');
						document.getElementById('glAccountCode').readOnly=true;
						$('#glAccountShortDesc').val('<%=gl.getGlAccountShortDesc()%>');
						$('#glAccountLongDesc').val('<%=gl.getGlAccountLongDesc()%>');
	    <%	    	} if(gl.getMasterServiceEntityTbl()!= null) { %>
						document.getElementById("company").value			=	document.getElementById("serviceEntity").value;
						document.getElementById("serviceEntity").disabled	=	true;
		<%			} if(gl.getMasterAccountGroupTbl() !=null) {	%>
						document.getElementById("acctGrp").value			=	document.getElementById("accountGroup").value;
						document.getElementById("accountGroup").disabled	=	true;
        <%	}if(gl.getMasterTaxTbl()!=null && gl.getMasterTaxTbl().getTaxId()!=null){ %>		
					  document.getElementById("taxCode").value='<%=gl.getMasterTaxTbl().getTaxId()%>';
		<%	}if(gl.getMasterAccountTypeTbl()!=null && gl.getMasterAccountTypeTbl().getAccountTypeId()!=null){ %>		
					  document.getElementById("reconciliationAccount").value='<%=gl.getMasterAccountTypeTbl().getAccountTypeId()%>';
		<%			}
				}	%>
                      $('#reconciliationAccount').val(getAccountTypeId);
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("status")!=null) {%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'GL ACCOUNT', 
						message:  '<%=request.getAttribute("status")%>', 
						timeout:   2000 
					});
		<%		} 	%>
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>G/L Account</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="createglaccount.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="50%" align="right">Service Entity <span class="mandatory">*</span></td>
							<td><select id="serviceEntity" name="serviceEntity" style="text-transform:uppercase" class="input_field_mdropdown validate[required]" onChange="getTaxMasterFromServiceEntity(this.value,'taxCode')">
								<option value="">Select</option>
<% 								try {
									Hashtable ht		= 	util.getServiceEntityList();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									Integer  glid=0;String desc=""; int sid=0;
									if(gl.getMasterServiceEntityTbl()!= null) {
											sid=gl.getMasterServiceEntityTbl().getServiceEntityId(); 
										}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		= 	ht.get(glid).toString();	
											if(gl.getMasterServiceEntityTbl()!=null) {
												if(sid==glid) {		%>
													<option value="<%=glid%>" selected> <%=desc%></option>
<%												}	
											}else {		%>
												<option value="<%=glid%>" > <%=desc%></option>
<% 											}
										}
									}
								}catch(Exception ex) {
									ex.printStackTrace();
								}	%>
							</select></td>
						</tr>
						<tr>
							<td align="right">G/L Account code <span class="mandatory">*</span></td>
							<td>
								<input type="text" id="glAccountCode" name="glAccountCode"  style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyNumbers]]" />
							</td>
						</tr>
						<tr>
							<td align="right">G/L Account Short Name <span class="mandatory">*</span></td>
							<td><input type="text" name="glAccountShortDesc" id="glAccountShortDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],,maxSize[20]]" maxlength="20"/></td>
						</tr>
						<tr>
							<td align="right">G/L Account Long Name <span class="mandatory">*</span></td>
							<td><input type="text" name="glAccountLongDesc" id="glAccountLongDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]" maxlength="40"/></td>
						</tr>
						<tr>
							<td align="right">Account Group <span class="mandatory">*</span></td> 
							<td><select id="accountGroup" name="accountGroup" class="input_field_mdropdown validate[required]" style="text-transform:uppercase" onchange="getAcctTypeByGroup(this.value,'accountType')">
								<option value="">Select</option>
<% 								try {
									Hashtable ht		= 	util.getAccountGroupMasterList();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									String  glid="";String desc="";String glAcId="";
									if(gl.getMasterAccountGroupTbl()!=null) {
										glAcId=new java.lang.Long(gl.getMasterAccountGroupTbl().getAccountGroupId()).toString();
										System.out.println("glId : "+glAcId);	
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											glid 		= 	listOfIds.get(i).toString();
											desc 		=	ht.get(Integer.parseInt(glid)).toString();	 
												if(glid.equals(glAcId)) {		%>
													<option value="<%=glid%>" selected> <%=desc%></option>
<%												}
											else {	%>
												<option value="<%=glid%>"> <%=desc%></option>
<% 											 }
										}
									}
								}catch(Exception ex) {
									ex.printStackTrace();
								}	 %>
							</select></td>
						</tr>
						<tr>
							<td align="right">Account Type </td>
							<td><input type="text" id="accountType" name="accountType" style="text-transform:uppercase" class="input_field_medium validate[required]" readOnly /></td>
						</tr>
						<tr>
							<td align="right">Tax Code <span class="mandatory">*</span></td>
							<td><select id="taxCode" name="taxCode" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
<% 								int serId=0;
								if(gl.getMasterServiceEntityTbl()!=null){
									serId=gl.getMasterServiceEntityTbl().getServiceEntityId(); 
								}
								try {
									Hashtable ht		= 	util.getTaxMasterFromServiceEntity(serId);
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									int  glid=0;String desc="";int taxId=0;
									if(gl.getMasterTaxTbl()!=null) {
										taxId=gl.getMasterTaxTbl().getTaxId();
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		=	ht.get(glid).toString();	 
												if(glid==taxId) {		%>
													<option value="<%=glid%>" selected> <%=desc%></option>
<%												}
											else {	%>
												<option value="<%=glid%>"> <%=desc%></option>
<% 											 }
										}
									}
								}catch(Exception ex) {
									ex.printStackTrace();
								}	 %>	
							</select></td>
						</tr>
						<tr>
							<td align="right">Reconciliation Account <span class="mandatory">*</span></td>
							<td><select id="reconciliationAccount" name="reconciliationAccount" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
<% 								try {
									Hashtable ht		= 	util.getAccountTypeList();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									int  glid=0;String desc="";int accTypeId=0;
									if(gl.getMasterAccountTypeTbl()!=null) {
										accTypeId=gl.getMasterAccountTypeTbl().getAccountTypeId();
									}
									if(listOfIds!=null) {
										for(int i=0;i<listOfIds.size();i++) {
											glid 		= 	Integer.parseInt(listOfIds.get(i).toString());
											desc 		=	ht.get(glid).toString();	 
												if(glid==accTypeId) {		%>
													<option value="<%=glid%>" selected> <%=desc%></option>
<%												}
											else {	%>
												<option value="<%=glid%>"> <%=desc%></option>
<% 											 }
										}
									}
								}catch(Exception ex) {
									ex.printStackTrace();
								}	 %>
							</select></td>
						</tr>
						<tr>
							<td align="right">Relevant Cash Flow</td>
							<td>
<%				        		if(gl.getRelevantCashflow()!=null){
									if(gl.getRelevantCashflow()==1) {	%>
										<input type="checkbox" name="relevantCashflow" id="relevantCashflow" value="<%=gl.getRelevantCashflow()%>" checked="checked"/>
<%									}else{ %>
										<input type="checkbox" name="relevantCashflow" id="relevantCashflow" value="<%=gl.getRelevantCashflow()%>" />
<%									}
								}else {	%>
									<input type="checkbox" name="relevantCashflow" id="relevantCashflow" value="<%=gl.getRelevantCashflow()%>" onclick="setStatus()" />
<%								}	%>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2"> 
<%								if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
<%								    }
								}else {	  	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
<% 								}  	%>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="company" id="company"/>
								<input type="hidden" name="glAccountID" id="glAccountID"/>
								<input type="hidden" name="acctGrp" id="acctGrp"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>