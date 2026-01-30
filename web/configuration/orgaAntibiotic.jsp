<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="com.cgsl.neura.bean.OrgmsAntibioticsCnfgTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance();%>
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.OrgmsAntibioticsCnfgTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		
			function set(target) {
				<%	if(request.getAttribute("search") != null && !request.getAttribute("search").equals("")) {%>
					document.assignForm.search.value 	= 	"Y";
						if(target == 'reset' && document.getElementById('organismId')!=null && document.getElementById('organismId').value!=""){
							target = 'searchOrgToAntiAssign';
						}
				<%	}	%> 	
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.assignForm.dispatch.value 	= 	target;
			}

			function removeAssignValidations() {
				$('#antibioticsId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#antibioticsId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#organismId').removeClass('validate[required]');
				$('#antibioticsId').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#assignForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Organism To Antibiotic Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} if(request.getAttribute("formBean") != null) {
					form 					= 	(OrgmsAntibioticsCnfgTbl) request.getAttribute("formBean");//*****
				}				
				Vector listOfAntibiotics	 	= 	new Vector();
				try {
					if(request.getAttribute("listOfDivisions") != null) {
						String str 			= 	request.getAttribute("listOfDivisions").toString();
						StringTokenizer st 	= 	new StringTokenizer(str,",");
						while(st.hasMoreTokens()) {
							listOfAntibiotics.add(st.nextToken());			
						}
					} 
				} catch (Exception e) {
					e.printStackTrace();
				}	%> 	
				if(document.getElementById('antibioticsId') == null || document.getElementById('antibioticsId').value == "")
					document.getElementById('organismId').value = "";
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Organism to Antibiotics</h3>    
				</div>
				<form name="assignForm" id="assignForm" method="post" action="orgaAntibioticAction.do">			
					<table width="100%">
						<tr>
							<td width="50%" align="right">Organism <span class="mandatory">*</span></td>
							<td width="50%" align="left"><select style="text-transform:uppercase" class="input_field_mdropdown validate[required]" id="organismId" name="organismId"  />            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getOrganismList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									int id			    =	0; 
									String desc			=	"";
									Long organismId		=	0L;
									if(form.getMasterOrganismTbl() != null) {
										organismId			=	form.getMasterOrganismTbl().getOrganismId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(organismId	 == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							<input type="submit" id="search" name="search" value="search" onclick="removeAssignValidations();set('searchOrgToAntiAssign')"/> </TD>
						</tr>
						<tr>
							<td align="right">Antibiotics <span class="mandatory">*</span></td>
					<% 			Hashtable ht			= 	util.getAntibioticList();
								ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
								int listSize			=	0;
								if(listOfIds != null) {
									listSize			=	listOfIds.size();
								}	%>			
							<td align="left"><select style="text-transform:uppercase" class="input_field_mdropdown validate[required]" id="antibioticsId" name="antibioticsId" multiple="multiple" size="20"/>           
					<% 			try{
									String id			=	""; 
									String desc			=	"";
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	listOfIds.get(i).toString();
										desc 			= 	ht.get(Integer.parseInt(id)).toString();
										if(listOfAntibiotics.contains(id)) { %>					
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
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="addAssignValidations();set('updateOrgToAntiAssign');"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('saveOrgToAntiAssign')"/>
					<% 			}	  %>
								<input type="submit" id="reset" name="reset" value="Reset" onclick="resetAssignValidations();set('reset');"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="search" name="search"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>