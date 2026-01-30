<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterAccountGroupAssignmentTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%!@SuppressWarnings("unchecked")%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterAccountGroupAssignmentTbl" scope="page" />
	<head>	
		<script>
		
			function set(target) {
				document.insertForm.dispatch.value	=	target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function removeAssignValidations() {
				$('#AccountgroupId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#AccountgroupId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#generalLedgerId').removeClass('validate[required]');
				$('#AccountgroupId').removeClass('validate[required]');
			}
	
			$(document).ready(function(){
			// binds form submission and fields to the validation engine
			$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("AccountGroupAssignBean")!=null) {
					bean = (MasterAccountGroupAssignmentTbl)request.getAttribute("AccountGroupAssignBean");
				}
		 		Vector listOfParamVec 		= 	new Vector();
				try {
					if(request.getAttribute("listOfParameters")!=null) {
						String str 			= 	request.getAttribute("listOfParameters").toString();
						StringTokenizer st 	= 	new StringTokenizer(str,",");
						while(st.hasMoreTokens()) {
							listOfParamVec.add(st.nextToken());
						}
					} 
				}catch(Exception e) {
					e.printStackTrace();
				}
				if(request.getAttribute("message")!=null) {
					String message 	=	(String)request.getAttribute("message");   %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'ACCOUNT GROUP TO GL', 
						message:  '<%=message%>', 
						timeout:   2000 
					});
		<%		} 	%>
			});
			
			function viewHistory(){
				//var value=$("#AccountgroupId option:selected").text();
				 var value = document.getElementById("accountGroupAssignmentIdHidden").value;
				window.open('changeHistory.jsp?name=COA&id='+value+'&tableName=master_acct_grp_assgmnt_tbl','127','width=500,height=300')
			}

            function resetFormAndPreventSubmit() {
                 document.getElementById('assignForm').reset();
                       removeAssignValidations();
            }
			
		</script>
	</head>	
	<body onload="displayStatus()">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Account Groups to Chart Of Accounts</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="accountGroupToGLAssignmentAction.do" method="post">
					<table width="100%">								
						<tr >
							<td align="right">Chart Of Accounts <span class="mandatory">*</span></td>
							<td>
								<select id="generalLedgerId" name="generalLedgerId" class="input_field_mdropdown validate[required]">
									<option value=""></option>
<% 									try {
											Hashtable ht		= 	util.getCOAList();
											ArrayList listOfIds =	(ArrayList)ht.get("Ids");
											Integer id=0; String desc=""; Integer glId=0;
											if(bean.getChartOfAccountsTbl()!=null){
												glId  = bean.getChartOfAccountsTbl().getChartOfAccountsId();
											}
											if(listOfIds!=null){
												for(int i=0;i<listOfIds.size();i++) {
													id 			= Integer.parseInt(listOfIds.get(i).toString());
													desc 		= 	ht.get(id).toString();
													if(glId.equals(id)) {	%>
														<option value="<%=id%>" selected><%=desc%></option>
	<%												}else {	%>
														<option value="<%=id%>"><%=desc%></option>
	<%												}
												} 
											}
									}catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
								<input type="submit" name="search" value="Search" id="search" onclick="removeAssignValidations();set('searchAccountGroupsToGLAssign');"/>
							</td>
						</tr>
						<tr >
							<td width="35%" align="right">Account Groups <span class="mandatory">*</span> </td>
							<%	 try {
										Hashtable ht			=	 util.getAccountGroupList();
										ArrayList listOfIds 	=	(ArrayList)ht.get("Ids"); %>
									<td width="65%"><select id="AccountgroupId"  name="AccountgroupId" multiple="multiple" size="<%=listOfIds.size()%>" class="input_field_mdropdown validate[required]">  
<%	 		  							String id=""; String desc="";
										for(int i=0;i<listOfIds.size();i++) {
											id 					= 	listOfIds.get(i).toString();
											desc 				= 	ht.get(Integer.parseInt(id)).toString();
											if(listOfParamVec.contains(id)) { %>
												<option value="<%=id%>" selected> <%=desc%></option>
<%											}else {	%>
												<option value="<%=id%>" > <%=desc%></option>
<%											}   	
										}
									}catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>[use Ctrl to select multiple Options]
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
<% 								if(request.getAttribute("buttonText")!=null){
									if(request.getAttribute("buttonText").equals("update")){	%>  
										<input name="update" type="submit" id="update" value="Update"  onclick="addAssignValidations();set('updateAccountGroupsToGLAssign');"/>
										<input type="button" value="View History" onClick="viewHistory()" />
<%									}	
								}else {	%>
									<input name="save" type="submit" id="save" value="Save" onclick="addAssignValidations();set('saveAccountGroupsToGLAssign');"/>
<%								}	%>
								<input type="reset" id="reset" name="reset" value="Reset" onclick="resetFormAndPreventSubmit();"/>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" id="accountGroupAssignmentIdHidden" value="<%=bean.getAccountGroupAssignmentId() %>" />

								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>