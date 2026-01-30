<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterCoaSeAssignmentTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<% Utility util = Utility.getInstance(); %>
<%!@SuppressWarnings("unchecked")%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterCoaSeAssignmentTbl" scope="page" />
<jsp:useBean id="mastergltbl" class="com.cgsl.neura.bean.ChartOfAccountsTbl" scope="page" />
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
				$('#ServiceEntityId').removeClass('validate[required]');
			}

			function addAssignValidations() {
				$('#ServiceEntityId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#chartOfAccountsId').removeClass('validate[required]');
				$('#ServiceEntityId').removeClass('validate[required]');
			}
			
			$(document).ready(function(){
				// binds form submission and fields to the validation engine
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("SetoGLAssignBean")!=null) {
					bean 		= 	(MasterCoaSeAssignmentTbl)request.getAttribute("SetoGLAssignBean");
				}	 
				if(request.getAttribute("status")!=null) {
					String status 	=	(String)request.getAttribute("status"); %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'SERVICE ENTITY TO CHART OF ACCOUNTS', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<%		} 	Vector listOfParamVec 		= 	new Vector();
					try {
					  if(request.getAttribute("listOfParameters")!=null) {
						  String str 			= 	request.getAttribute("listOfParameters").toString();
						  StringTokenizer st 	=	new StringTokenizer(str,",");
								while(st.hasMoreTokens()) {
									listOfParamVec.add(st.nextToken());
									}
						} 
					}catch(Exception e) {
							e.printStackTrace();
					 }	%>
					 <%			Vector listOfParamVec2 		= 	new Vector();
						try {
						  if(request.getAttribute("listOfParametersId")!=null) {
							  String str1 			= 	request.getAttribute("listOfParametersId").toString();
							  StringTokenizer st1 	=	new StringTokenizer(str1,",");
									while(st1.hasMoreTokens()) {
										listOfParamVec2.add(st1.nextToken());
										}
							} 
						}catch(Exception e) {
								e.printStackTrace();
						 }	%>
				});
				
				function viewHistory(){
					var value = "<%= listOfParamVec2 %>";  
					
					window.open('changeHistory.jsp?name=COA&id='+value+'&tableName=master_coa_se_assignment_tbl','127','width=500,height=300')
				}

			
		</script>
	</head>
	<body onload="displayStatus()">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Chart Of Accounts to Service Entity </h3>    
				</div>
				<form name="insertForm" id="insertForm" action="serviceEntityCOAssignmentAction.do" method="post">			
					<table width="100%">								
						<tr>
							<td width="45%" align="right">Chart Of Accounts <span class="mandatory">*</span></td>
							<td>
								<select id="chartOfAccountsId" name="chartOfAccountsId" class="input_field_mdropdown validate[required]">
									<option value=""></option>
<% 									try {
										Hashtable ht		= 	util.getCOAList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";int coa_Id=0;
										if(bean.getChartOfAccountsTbl()  != null) {
											coa_Id=bean.getChartOfAccountsTbl().getChartOfAccountsId(); 
										}
										if(listOfIds!=null) {
											for(int i=0;i<listOfIds.size();i++) {
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(coa_Id==id) {	%>
													<option value="<%=id%>" selected><%=desc%></option>
<%												}else {	%>
													<option value="<%=id%>"><%=desc%></option>
<%												}
											}	 
										}
									}catch(Exception ex) {
										ex.printStackTrace();
									}  %>
								</select>
								<input type="submit" name="searchCoaSeAssign" value="Search" id="searchCoaSeAssign" onclick="removeAssignValidations();set('searchCoaSeAssign');"/>
							</td>
						</tr>
						<tr>
							<td align="right">Service Entity's <span class="mandatory">*</span> </td>
							<td>
		<%								Hashtable ht			= 	util.getServiceEntityList();
										ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
										int listSize			=	0;
										if(listOfIds != null ){
													listSize			=	listOfIds.size();
									   }		%> 
								<select id="ServiceEntityId" multiple="multiple" size="<%=listSize%>" name="ServiceEntityId" class="input_field_mdropdown validate[required]">
		<%						try {	String id=""; String desc="";
										for(int i=0;i<listOfIds.size();i++) {
											id 					= 	listOfIds.get(i).toString();
											desc = ht.get(Integer.parseInt(id)).toString();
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
<%                              if(request.getAttribute("buttonText")!=null){
									if(request.getAttribute("buttonText").equals("update")) { %>
										<input name="updateCoaSeAssign" type="submit" id="updateCoaSeAssign" value="Update"  onclick="addAssignValidations();set('updateCoaSeAssign');"/>
										<input type="button" value="View History" onClick="viewHistory()" />
<%									}}else {	%>
										<input name="saverCoaSeAssign" type="submit" id="saverCoaSeAssign" value="Save" onclick="addAssignValidations();set('saverCoaSeAssign');"/>
<%									}	%>
								<input name="resetCoaSeAssign" type="submit" value="Reset" id="resetCoaSeAssign" onclick="removeAssignValidations();set('searchCoaSeAssign');"/>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>