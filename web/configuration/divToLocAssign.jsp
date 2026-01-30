<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="com.cgsl.neura.bean.DivisionLocationAssignmentTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance();%>
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.DivisionLocationAssignmentTbl" scope="page" />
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
                                }, 6000)
				document.assignForm.dispatch.value 	= 	target;
			}

			function removeAssignValidations() {
				$('#divisionId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#divisionId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#locationId').removeClass('validate[required]');
				$('#divisionId').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#assignForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Division To Location Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} if(request.getAttribute("formBean") != null) {
					form 					= 	(DivisionLocationAssignmentTbl) request.getAttribute("formBean");
				}				
				Vector listOfDivisions	 	= 	new Vector();
				try {
					if(request.getAttribute("listOfDivisions") != null) {
						String str 			= 	request.getAttribute("listOfDivisions").toString();
						StringTokenizer st 	= 	new StringTokenizer(str,",");
						while(st.hasMoreTokens()) {
							listOfDivisions.add(st.nextToken());			
						}
					} 
				} catch (Exception e) {
					e.printStackTrace();
				}	%> 	
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Divisions To Location</h3>    
				</div>
				<form name="assignForm" id="assignForm" method="post" action="divToLocAssignAction.do">			
					<table width="100%">
						<tr>
							<td width="50%" align="right">Location <span class="mandatory">*</span></td>
							<td width="50%" align="left"><select style="text-transform:uppercase" class="input_field_mdropdown validate[required]" id="locationId" name="locationId"  />            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getLocationList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int locationId		=	0;
									if(form.getMasterLocationTbl() != null) {
										locationId		=	form.getMasterLocationTbl().getLocationId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(locationId == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							<input type="submit" id="search" name="search" value="Search" onclick="removeAssignValidations();set('searchDivToLocAssign')"/> </TD>
						</tr>
						<tr>
							<td align="right">Division <span class="mandatory">*</span></td>
					<% 			Hashtable ht			= 	util.getDivisionList();
								ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
								int listSize			=	0;
								if(listOfIds != null) {
									listSize			=	listOfIds.size();
								}	%>			
							<td align="left"><select style="text-transform:uppercase" class="input_field_mdropdown validate[required]" id="divisionId" name="divisionId" multiple="multiple" size="<%=listSize%>"/>           
					<% 			try{
									String id			=	""; 
									String desc			=	"";
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	listOfIds.get(i).toString();
										desc 			= 	ht.get(Integer.parseInt(id)).toString();
										if(listOfDivisions.contains(id)) { %>					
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
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="addAssignValidations();set('updateDivToLocAssign');"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('saveDivToLocAssign')"/>
					<% 			}	  %>
								<input type="submit" id="reset" name="reset" value="Reset" onclick="resetAssignValidations();set('searchDivToLocAssign')"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>