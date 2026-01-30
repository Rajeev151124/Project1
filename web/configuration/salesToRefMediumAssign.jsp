<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.SalesorgRefmediumAssgmntTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<% Utility util = Utility.getInstance(); %>
<%!@SuppressWarnings("unchecked")%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.SalesorgRefmediumAssgmntTbl" scope="page" />
<jsp:useBean id="mastergltbl" class="com.cgsl.neura.bean.SalesOrganizationTbl" scope="page" />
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
				$('#referenceId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#referenceId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#salesOrganizationId').removeClass('validate[required]');
				$('#referenceId').removeClass('validate[required]');
			}

			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%    if(request.getAttribute("OrgRefAsgnBean")!=null) {
					bean 		= 	(SalesorgRefmediumAssgmntTbl)(request.getAttribute("OrgRefAsgnBean"));
				}	 
				if(request.getAttribute("status")!=null) {
					String status 	=	(String)request.getAttribute("status"); %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'SALES ORGANIGATION TO REFERENCE MEDIUM', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<%		} 	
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
				}	%>
			});	
			function resetFormAndPreventSubmit() {
                 document.getElementById('assignForm').reset();
                       removeAssignValidations();
            }
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Sales Organigation to Reference Medium Assignment</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="salesToRefMedAssignAction.do" method="post">
					<table width="100%">
						<tr>
							<td width="45%" align="right">Sales Organigation <span class="mandatory">*</span></td>
							<td>
								<select id="salesOrganizationId" name="salesOrganizationId" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
	<% 									try {
										Hashtable ht		= 	util.getDivList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";int coa_Id=0;
										if(bean.getSalesOrganizationTbl() != null) {
											coa_Id=bean.getSalesOrganizationTbl().getSalesOrganizationId(); 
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
								<input type="submit" name="searchOrgRefAssign" value="Search" id="searchOrgRefAssign" onclick="removeAssignValidations();set('searchOrgRefAssign');"/>
							</td>
						</tr>
						<tr >
							<td align="right">Reference Medium <span class="mandatory">*</span> </td>
							<td>
		<%								Hashtable ht			= 	util.getRefMedEntityList();
										ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
										int listSize			=	0;
										if(listOfIds != null ){
													listSize			=	listOfIds.size();
									   }		%> 
								<select id="referenceId" multiple="multiple" size="<%=listSize%>" name="referenceId" class="input_field_mdropdown validate[required]">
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
								</select> [use Ctrl to select multiple Options]
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
	<%                              if(request.getAttribute("buttonText")!=null){
									if(request.getAttribute("buttonText").equals("update")) { %>
										<input name="updateOrgRefSeAssign" type="submit" id="updateOrgRefSeAssign" value="Update"  onclick="addAssignValidations();set('updateOrgRefSeAssign');"/>
	<%									}}else {	%>
										<input name="saverSalesRefAssign" type="submit" id="saverSalesRefAssign" value="save" onclick="addAssignValidations();set('saverSalesRefAssign');"/>
	<%								}	%>
								<input type="reset" id="reset" name="reset" value="Reset" onclick="resetFormAndPreventSubmit();"/>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>