<%@page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="java.util.Vector"%>
<%@page import="java.util.ArrayList"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.MasterItemDietTbl" %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterItemDietTbl" scope="page" />

<% Utility util = Utility.getInstance();
  	
  %>
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>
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
				document.assignForm.dispatch.value 	= 	target;
			}

			function removeAssignValidations() {
				$('#serviceMaterialId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#serviceMaterialId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#dietGrp').removeClass('validate[required]');
				$('#serviceMaterialId').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#assignForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Diet Item To Group Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} if(request.getAttribute("formBean") != null) {
					form 					= 	(MasterItemDietTbl) request.getAttribute("formBean");
				}				
				Vector listOfItems	 	= 	new Vector();
				try {
					if(request.getAttribute("listOfItems") != null) {
						String str 			= 	request.getAttribute("listOfItems").toString();
						
						StringTokenizer st 	= 	new StringTokenizer(str,",");
						
						while(st.hasMoreTokens()) {
							listOfItems.add(st.nextToken());
						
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
					<h3>Assign Diet Items To Food Group</h3>    
				</div>
				<form name="assignForm" id="assignForm" method="post" action="saveAssignDietItemsAction.do">			
					<table width="100%">
						<tr>
							<td width="50%" align="right">Food Group<span class="mandatory">*</span></td>
							<td width="50%" align="left">
								<select name="dietGrp" id="dietGrp" class="input_field_mdropdown validate[required]">	
									<option  value="">Select</option>
									<% try{
											Hashtable ht	=	util.getFoodGroup();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											Integer id=0;
											String desc="";
											int foodId=0;
											 if(form.getMasterDietGroupTbl() != null) {
												foodId		=	form.getMasterDietGroupTbl().getDietGrpId(); 
											}
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(id==foodId){ %>
												<option selected="true" value="<%=id%>" > <%=desc%></option>
											<%  	}	else {  %>
												   <option value="<%=id%>" > <%=desc%></option>
											 <%     }	
											} 
										}catch(Exception ex){ex.printStackTrace();} %>
								</select>
								<input type="submit" id="search" name="search" value="search" onclick="removeAssignValidations();set('search')"/>
							</td>
						</tr>
						<tr>
							<td align="right">Diet Items <span class="mandatory">*</span></td>
					<% 			Hashtable ht		=	util.getDietItems();
								ArrayList listOfIds =	(ArrayList)ht.get("Ids");
								int listSize=0;
								if(listOfIds	!=	null) {
									listSize		=	listOfIds.size();
								}	%>			
							<td align="left">
								<select class="input_field_mdropdown validate[required]" id="serviceMaterialId" name="serviceMaterialId" style='height:400px;width:250px' multiple="multiple" size="<%=listSize%>">           
					<% 			try{
											Integer id=0;
											String desc="";
											
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												
												if(listOfItems.contains(id.toString())){%>
												<option selected="true" value="<%=id%>" > <%=desc%></option>
											<%  	}	else {%>
												   <option value="<%=id%>" > <%=desc%></option>
											 <%     }	
											} 
										
					} catch (Exception e) {
									e.printStackTrace();
								} 	%>
								</select>
							</td>	
						</tr>          
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>          
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="addAssignValidations();set('update');"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('save')"/>
					<% 			}	  %>
								<input type="submit" id="reset" name="reset" value="Reset" onclick="resetAssignValidations();set('reset');"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>