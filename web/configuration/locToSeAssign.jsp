<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="com.cgsl.neura.bean.LocationSeAssignmentTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance();%>
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>
<%
    LocationSeAssignmentTbl form = new LocationSeAssignmentTbl();
    if(request.getAttribute("formBean") != null) {
        form = (LocationSeAssignmentTbl) request.getAttribute("formBean");
    }
%>
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.assignForm.dispatch.value	=	target;
			}
			
			function removeAssignValidations() {
				$('#locationId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#locationId').addClass('validate[required]');
			}
				
			function resetAssignValidations() {
				$('#serviceEntityId').removeClass('validate[required]');
				$('#locationId').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#assignForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Location To Service Entity Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} if(request.getAttribute("formBean") != null) {
					form 					= 	(LocationSeAssignmentTbl) request.getAttribute("formBean");
				}	
				Vector listOfLocations 		= 	new Vector();
				try {
					if(request.getAttribute("listOfLocations") != null) {%>
						//document.getElementById("serviceEntityId").disabled		=	true;
					<%	String str 			= 	request.getAttribute("listOfLocations").toString();
						StringTokenizer st	= 	new StringTokenizer(str,",");
						while(st.hasMoreTokens()) {
							listOfLocations.add(st.nextToken());			
						}
						
					} 
				} catch (Exception e) {
					e.printStackTrace();
				}	%>	
			});
			
			function viewHistory(){
				//var value=$("#locationId option:selected").text();
				var value			=	document.getElementById('locationSeAssignmentId').value;
				window.open('changeHistory.jsp?name=location Id&id='+value+'&tableName=location_se_assignment_tbl','127','width=500,height=300')
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Location To Service Entity</h3>    
				</div>
				<form name="assignForm" id="assignForm" method="post" action="locToSeAssignAction.do">			
					<table width="100%">
						<tr>
							<td width="50%" align="right">Service Entity <span class="mandatory">*</span></td>
							<td width="50%" align="left"><select class="input_field_mdropdown validate[required]" style="text-transform:uppercase" id="serviceEntityId" name="serviceEntityId"/>            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getServiceEntityList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int serviceEntityId	=	0;
									if(form.getMasterServiceEntityTbl() != null) {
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
							<input type="submit" id="search" name="search" value="Search" onclick="removeAssignValidations();set('searchLocToSeAssign')"/> </td>
						</tr>
						<tr>
							<td align="right">Location <span class="mandatory">*</span></td>
					<% 			Hashtable ht			= 	util.getLocationList();
								ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
								int listSize			=	0;
								if(listOfIds != null) {
									listSize			=	listOfIds.size();
								}	%> 	
							<td align="left"><select class="input_field_mdropdown validate[required]" id="locationId" name="locationId" style="text-transform:uppercase" multiple="multiple" size="<%=listSize%>"/>
					<% 			try{
									String id			=	"";
									String desc			=	"";
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	listOfIds.get(i).toString();
										desc 			= 	ht.get(Integer.parseInt(id)).toString();
										if(listOfLocations.contains(id)) { %>					
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>"><%=desc%></option>
					<%					}				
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
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="addAssignValidations();set('updateLocToSeAssign');"/>
										<input type="button" value="View History" onClick="viewHistory()" />
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('saveLocToSeAssign')"/>
					<% 			}	  %>
								<input type="submit" id="reset" name="reset" value="Reset" onclick="resetAssignValidations();set('searchLocToSeAssign');"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="locationSeAssignmentId"
								value="<%= form.getLocationSeAssignmentId() != null ? form.getLocationSeAssignmentId() : "" %>"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>			
				</form>
			</div>
		</div>	
	</body>