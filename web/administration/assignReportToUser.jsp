<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.ReportsUserAssgnTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.ReportsUserAssgnTbl" scope="page" />
	<head>	
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
		function set(target) {
			$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
			document.insertForm.dispatch.value	=	target;
		}
		
		function removeAssignValidations() {
			$('#reportCode').removeClass('validate[required]');
		}
		
		function addAssignValidations() {
			$('#reportCode').addClass('validate[required]');
		}
			
		function resetAssignValidations() {
			$('#userId').removeClass('validate[required]');
			$('#reportCode').removeClass('validate[required]');
		}
		
		$(document).ready(function() {
			$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%	if(request.getAttribute("status") != null) {
				String status 			=	(String) request.getAttribute("status");   	%>
				jQuery.blockUI( { 
		            theme:     true, 
		            title:    'Report Assignment', 
		            message:  '<%=status%>', 
		            timeout:   2000 
		        });
		<%	} if(request.getAttribute("formBean") != null) {
				form 					= 	(ReportsUserAssgnTbl) request.getAttribute("formBean");
			}	
			Vector listOfReports 		= 	new Vector();
			try {
				if(request.getAttribute("listOfReports") != null) {
					String str 			= 	request.getAttribute("listOfReports").toString();
					StringTokenizer st	= 	new StringTokenizer(str,",");
					while(st.hasMoreTokens()) {
						listOfReports.add(st.nextToken());			
					}
				} 
			} catch (Exception e) {
				e.printStackTrace();
			}	%>	
		});
			function resetFormAndPreventSubmit() {
                 document.getElementById('insertForm').reset();
                       removeAssignValidations();
            }
			
			
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">			
				   <h3>Report Assign</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="roleAction.do" method="post">		
					<table width="100%" border="0">
						<tr>
							<td width="50%" align="right">User <span class="mandatory">*</span></td>
							<td width="50%" align="left"><select class="input_field_mdropdown validate[required]" id="userId" name="userId"/>            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getUsersList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int userId	=	0;
									if(form.getUserProfilesTbl()!=null && form.getUserProfilesTbl().getUserId() != null) {
										userId	=	form.getUserProfilesTbl().getUserId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(userId == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							<input type="submit" id="search" name="search" value="search" onclick="removeAssignValidations();set('searchReportToUserAssign')"/> </td>
						</tr>
						<tr>
							<td align="right">Reports <span class="mandatory">*</span></td>
					<% 			Hashtable ht			= 	util.getReportsList();
								ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
								int listSize			=	0;
								if(listOfIds != null) {
									listSize			=	listOfIds.size();
								}	%> 	
							<td align="left">
								<select class="validate[required]" id="reportCode" name="reportCode" multiple="multiple" size="25"/>
									<option value="">Select</option>
						<% 			try{
										String id			=	"";
										String desc			=	"";
										for(int i=0;i<listOfIds.size();i++) {
											id 				= 	listOfIds.get(i).toString();
											desc 			= 	ht.get(id).toString();
											if(listOfReports.contains(id)) { %>					
												<option value="<%=id%>" selected="selected"> <%=desc%></option>
						<%					} else {	%>
												<option value="<%=id%>"><%=desc%></option>
						<%					}				
										}
									} catch (Exception e) {
										e.printStackTrace();
									} 	%>
								</select>
								<script>
								$(document).ready(function() {


$("#reportCode option[value='SetRejectionReport']").hide();
$("#reportCode option[value='SterilizationCycles']").hide();
$("#reportCode option[value='WardWiseIssueReport']").hide();
});
								</script>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null && request.getAttribute("buttonText").equals("update")) {	%>
									<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="addAssignValidations();set('updateReportToUserAssign');"/>
					<%			} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('saveReportToUserAssign')"/>
					<% 			}	  %>
								<input type="reset" id="reset" name="reset" value="Reset" onclick="resetFormAndPreventSubmit();"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="reqFrom" name="reqFrom" value="assignReportToUser"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>	
	</body>