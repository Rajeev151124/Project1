<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.ProfitCenterAssignmentTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.ProfitCenterAssignmentTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target){   
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
				document.insertForm.dispatch.value=target;
			}
			
			function removeAssignValidations() {
				$('#profitCenterId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#profitCenterId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#profitCenterHeirarchyId').removeClass('validate[required]');
				$('#profitCenterGroupId').removeClass('validate[required]');
				$('#serviceEntity').removeClass('validate[required]');
				$('#location').removeClass('validate[required]');		
				$('#profitCenterId').removeClass('validate[required]');
			}
	
			$(document).ready(function(){
			<%   if(request.getAttribute("ProfitCenterAssignBean")!=null){
					 bean = (ProfitCenterAssignmentTbl)request.getAttribute("ProfitCenterAssignBean");
					 if(request.getAttribute("ListOfProfitCenters")!=null){%>
					$("#profitCenterHeirarchyId option[value!='<%=bean.getMasterProfitCenterHierarchyTbl().getProfitCenterHierarchyId()%>']").attr("disabled","disabled");
					$("#serviceEntity option[value!='<%=bean.getMasterServiceEntityTbl().getServiceEntityId()%>']").attr("disabled","disabled");
				<%}
				}
				if(request.getAttribute("status")!=null){
					String msg = request.getAttribute("status").toString();
					String id="";
					if(request.getAttribute("LocationID")!=null)
						id = request.getAttribute("LocationID").toString();%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Assign Profit Ceter to Profit Center Group', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
			 <% }%>
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
	
			function viewHistory(){
				//var value=$("#profitCenterId option:selected").text();
				var value = document.getElementById('profitCenterAssignmentId').value;
				window.open('changeHistory.jsp?name=Profit Center Hierarchy&id='+value+'&tableName=profit_center_assignment_tbl','127','width=500,height=300')
			}
			 function resetFormAndPreventSubmit() {
                  window.location.reload();
            }
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div id="titletxt" style="">
					<h3>Assign Profit Center to Profit Center Group</h3>    
				</div>
				<FORM name="insertForm" id="insertForm" action="assignmentProfitCenterAction.do" method="post">
					<table width="100%">
			 <%	  	Vector listOfParamVec = new Vector();
					try{
						if(request.getAttribute("ListOfProfitCenters")!=null){
							String str = request.getAttribute("ListOfProfitCenters").toString();
							StringTokenizer st = new StringTokenizer(str,",");
							while(st.hasMoreTokens()){
								listOfParamVec.add(st.nextToken());			
							}
						}
					}catch(Exception e){}%> 
  						<TR>
							<TD width="40%" align=right>Profit Center Hierarchy Description <span class="mandatory">*</span></TD>
							<TD align="left">
								 <select name="profitCenterHeirarchyId" id="profitCenterHeirarchyId" onChange="getProfitCenterGroups(this.value,'profitCenterGroupId')" style="text-transform:uppercase" class="input_field_color validate[required]">
								 <option>select</option> 
									<% try{
										Hashtable ht= util.getProfitCenterHierarchyList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										int id=0; String desc="";int prHiId=0;
										if(bean.getMasterProfitCenterHierarchyTbl()!=null){
											prHiId=bean.getMasterProfitCenterHierarchyTbl().getProfitCenterHierarchyId();
										}
										if(listOfIds!=null){
											for(int i=0;i< listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString(); 
												if(prHiId==id){ %>
													<option value="<%=id%>" selected> <%=desc%></option>
											 <%	}else{ %>
													<option value="<%=id%>" ><%=desc%></option>
								<% 				}
											}
										}}catch(Exception ex){}%>
								</select>
							</TD>
						</TR>	
						<TR>
							<TD align=right>Profit Center Group Description <span class="mandatory">*</span></TD>
							<TD align="left">
								<select name="profitCenterGroupId" id="profitCenterGroupId" style="text-transform:uppercase" class="input_field_color validate[required]" onChange="getServiceEntityByProfitHierarchy(document.getElementById('profitCenterHeirarchyId').value,'serviceEntity')">
								 <option>select</option>
							<%	int prGId=0; String groupdesc="";
								if(bean.getMasterProfitCenterGroupTbl()!=null){
								   prGId=bean.getMasterProfitCenterGroupTbl().getProfitCenterGroupId();
								   groupdesc=bean.getMasterProfitCenterGroupTbl().getProfitCenterGroupDesc();
								}  %>
								<option  selected="true" value="<%=prGId%>" > <%=groupdesc%></option>
								</select>	
							</TD> 
						</TR> 			
						<TR>
							<TD align=right>Service Entity <span class="mandatory">*</span></TD>
							<TD><select id="serviceEntity" name="serviceEntity" onchange="getLocationName(this.value,'location')" style="text-transform:uppercase" class="input_field_color validate[required]">
							  <option value="">Select</option>
						 <% 	try{
									Hashtable ht= util.getServiceEntityList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int serId=0;
									if(bean.getMasterServiceEntityTbl() != null){
									   serId = bean.getMasterServiceEntityTbl().getServiceEntityId();
									}
									if(listOfIds!=null){
										for(int i=0;i<listOfIds.size();i++){
											id =Integer.parseInt(listOfIds.get(i).toString());		    			    	
											desc = ht.get(id).toString();
											if(serId == id){ %>
												<option value="<%=id%>" selected> <%=desc%></option>
						<% 					}else {%>
												<option value="<%=id%>" > <%=desc%></option>
						<%					}
										} 
								   }
							   }catch(Exception ex){}%>     
						  </select></td>
						</TR>   
						<TR>
							<td align=right>Location<span class="mandatory">*</span></td>
							<td>  <select id="location" name="location" style="text-transform:uppercase" class="input_field_color validate[required]">
								
					<%			String locationdes=""; int locId = 0;
								if(bean.getMasterLocationTbl()!=null){
									locId = bean.getMasterLocationTbl().getLocationId();
									locationdes= bean.getMasterLocationTbl().getLocationDesc();
								}	%>
								<option  selected="true" value="<%=locId%>" > <%=locationdes%></option>
								</select>   
								<input type="submit" name="search" value="Search" id="search" style="text-transform:uppercase" onclick="removeAssignValidations();set('searchPcToPcgAssign');"/>
								 
							</td>
						</TR>
						<TR>
							<td align="right">Profit Center <span class="mandatory">*</span></td>
							<td>
								<select id="profitCenterId" name="profitCenterId" multiple="multiple" size="5" style="text-transform:uppercase" class="input_field_color validate[required]" >
								<option value="">Select</option>    
							<% 	try{
									Hashtable ht= util.getProfitCenterList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									String id=""; String desc=""; 
									if(listOfIds!=null){
										for(int i=0;i<listOfIds.size();i++){
											id =listOfIds.get(i).toString();		    			    	
											desc = ht.get(Integer.parseInt(id)).toString();
											if(listOfParamVec.contains(id)){%>
												<option  selected="true" value="<%=id%>" > <%=desc%></option>
									 <% 	}else {%>
												<option value="<%=id%>" > <%=desc%></option>
									  <%	}
										} 
									}
								 }catch(Exception ex){}%>     
								</select> [use Ctrl to select multiple Options]</td>
						</TR>
						<TR>
							<TH class=tblFooters align=right colSpan=2>
  <% 							if(request.getAttribute("buttonText")!=null){
									if(request.getAttribute("buttonText").equals("update")){%>
								<INPUT name="update" type="submit" id="update" value="Update"  class="addPointerEvents" onclick="addAssignValidations();set('updateProfitCenterAssignment');"/>
								<input type="button" value="View History" onClick="viewHistory()" />
  <%								}
								}else{%>
								<INPUT name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('save');"/>
   <%							}%>
								<input type="reset" id="reset" name="reset" value="Reset" onclick="resetFormAndPreventSubmit();"/>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" id="profitCenterAssignmentId" value="<%= bean.getProfitCenterAssignmentId() %>"/>  
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />    
							</TH>  
						</TR>
					</table> 
				</FORM>
			</div>
		</div>
	</body>