<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterControlAssgnmtTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@page import="com.cgsl.neura.utility.Utility;"%>
<% Utility util = Utility.getInstance(); %>
<%!@SuppressWarnings("unchecked")%>
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>
	<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterControlAssgnmtTbl" scope="page" />
	<jsp:useBean id="masterCAtbl" class="com.cgsl.neura.bean.MasterControlAreaTbl" scope="page" />
	<head>
		<script>
			function set(target) {
				document.insertForm.dispatch.value	=	target;
			}
			
			function removeAssignValidations() {
				$('#ServiceEntityId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#ServiceEntityId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#controlAreaId').removeClass('validate[required]');
				$('#ServiceEntityId').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("SetoCAAssignBean")!=null) {
					bean 		= 	(MasterControlAssgnmtTbl)request.getAttribute("SetoCAAssignBean");
				}
				Vector listOfParamVec 		= 	new Vector();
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
				}	
				if(request.getAttribute("status")!=null) {
					String status 	=	(String)request.getAttribute("status"); %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'SERVICE ENTITY TO CONTROLLING AREA', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<%		} 	%>
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Controlling Area to service Entity </h3>    
				</div>
				<form name="insertForm" id="insertForm" action="serviceEntityContAreaAssignmentAction.do" method="post">
					<table width="100%">
						<tr>
							<td width="45%" align="right">Controlling Area <span class="mandatory">*</span></td>
							<td>
								<select id="controlAreaId" name="controlAreaId" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
<% 									try {
										Hashtable ht		= 	util.getContAreaList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";int controlAreaId=0;
										if(bean.getMasterControlAreaTbl()  != null) {
											controlAreaId=bean.getMasterControlAreaTbl().getControlAreaId(); 
										}
										if(listOfIds!=null) {
											for(int i=0;i<listOfIds.size();i++) {
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(controlAreaId==id) {	%>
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
								<input type="submit" name="searchCaSeAssign" value="Search" id="searchCaSeAssign" onclick="removeAssignValidations();set('searchCaSeAssign');"/>
							</td>
						</tr>
						<tr>
							<td align="right">Service Entity's <span class="mandatory">*</span> </td>
							<td>
								<select id="ServiceEntityId" multiple="multiple" size="5" name="ServiceEntityId" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
<% 									
									try {
										Hashtable ht			= 	util.getServiceEntityList();
										ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
										String id=""; String desc="";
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
										<input name="updateCaSeAssign" type="submit" id="updateCaSeAssign" value="Update"  onclick="addAssignValidations();set('updateCaSeAssign');"/>
<%									}
								}else {	%>
									<input name="saverCaSeAssign" type="submit" id="saverCaSeAssign" value="Save" onclick="addAssignValidations();set('saverCaSeAssign');"/>
<%										
								}%>
								<input name="resetCaSeAssign" type="submit" value="Reset" id="resetCaSeAssign" onclick="resetAssignValidations();set('resetCaSeAssign');"/>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>	
	</body>