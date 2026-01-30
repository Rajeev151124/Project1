<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.SeSalesorgAssgmntTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility ut=Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.SeSalesorgAssgmntTbl" scope="page" />
	<head>
		<script>
		
			function set(target) {
				document.assignForm.dispatch.value	=	target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function removeAssignValidations() {
				$('#salesOrgId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#salesOrgId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#serviceEntityId').removeClass('validate[required]');
				$('#locationId').removeClass('validate[required]');
				$('#salesOrgId').removeClass('validate[required]');
			}		
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#assignForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Service Entity To Sales Organization Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} if(request.getAttribute("formBean") != null) {
					form 					= 	(SeSalesorgAssgmntTbl) request.getAttribute("formBean");
					if(form.getSeSalesorgAssgmntId()!=null){%>
						document.getElementById('seSalesorgAssgmntId').value='<%=form.getSeSalesorgAssgmntId()%>'
			<%		}
				}	%>
			});	
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3> Assign Service Entity To Sales Organization</h3>    
				</div>
				<form name="assignForm" id="assignForm" method="post" action="salesToSeAssignAction.do">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Service Entity <span class="mandatory">*</span></td>
							<td width="50%" align="left"><select class="input_field_mdropdown validate[required]" id="serviceEntityId" name="serviceEntityId" onChange="getLocationFromServiceEntity(this.value,'locationId')"/>            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	ut.getServiceEntityList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int serviceEntityId	=	0;
									if(form.getMasterServiceEntityTbl()  != null) {
										serviceEntityId	=	form.getMasterServiceEntityTbl().getServiceEntityId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(serviceEntityId == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
						</tr>
						<tr>
							<td align="right">Location <span class="mandatory">*</span></td>
							<td><select class="input_field_mdropdown validate[required]" id="locationId" name="locationId"/>            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	ut.getLocationList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int locId			=	0;
									if(form.getMasterLocationTbl()  != null) {
										locId	=	form.getMasterLocationTbl().getLocationId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(locId == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							<input type="submit" id="search" name="search" value="Search" onclick="removeAssignValidations();set('searchSalesToSeAssign');"/> </td>
						</tr>
						<tr>
							<td align="right">Sales Organization <span class="mandatory">*</span></td>
							<td><select class="input_field_mdropdown validate[required]" id="salesOrgId" name="salesOrgId"/>            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	ut.getSalesOrgList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int salesId			=	0;
									if(form.getSalesOrganizationTbl()  != null) {
										salesId			=	form.getSalesOrganizationTbl().getSalesOrganizationId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(salesId == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>          
										<input type="submit" id="update" name="update" value="Update" onclick="addAssignValidations();set('updateSalesToSeAssign');"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="addAssignValidations();set('saveSalesToSeAssign')"/>
									<input type="submit" id="reset" name="reset" value="Reset" onclick="resetAssignValidations();set('reset');"/>
					<% 			}	  %>
								<input type="hidden" id="seSalesorgAssgmntId" name="seSalesorgAssgmntId"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>