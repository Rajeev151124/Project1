<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.CostCenterAssignmentTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.CostCenterAssignmentTbl" scope="page" />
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
			$('#costCenterId').removeClass('validate[required]');
		}
		
		function addAssignValidations() {
			$('#costCenterId').addClass('validate[required]');
		}
		
		function resetAssignValidations() {
			$('#costCenterHeirarchyId').removeClass('validate[required]');
			$('#costCenterGroupId').removeClass('validate[required]');
			$('#serviceEntity').removeClass('validate[required]');
			$('#location').removeClass('validate[required]');		
			$('#costCenterId').removeClass('validate[required]');
		}
		
		$(document).ready(function(){
		<%   if(request.getAttribute("CostCenterAssignBean")!=null){
				 bean = (CostCenterAssignmentTbl)request.getAttribute("CostCenterAssignBean");
				 if(request.getAttribute("ListOfCostCenters")!=null){%>
				$("#costCenterHeirarchyId option[value!='<%=bean.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyId()%>']").attr("disabled","disabled");
				$("#serviceEntity option[value!='<%=bean.getMasterServiceEntityTbl().getServiceEntityId()%>']").attr("disabled","disabled");
			<%}
			}
			Vector listOfParamVec = new Vector();
			try{
		 		if(request.getAttribute("ListOfCostCenters")!=null){
		   			String str = request.getAttribute("ListOfCostCenters").toString();
		   			StringTokenizer st = new StringTokenizer(str,",");
		   			while(st.hasMoreTokens()){
						listOfParamVec.add(st.nextToken());			
		   			}
				}
		 	}catch(Exception e){}
			if(request.getAttribute("status")!=null){
				String msg = request.getAttribute("status").toString();
				String id="";
				if(request.getAttribute("LocationID")!=null)
					 id = request.getAttribute("LocationID").toString();%> 
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Assign Cost Ceter to Cost Center Group', 
					message:  '<%=msg%>', 
					timeout:   2000 
				});
		 <% }%>
			$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		
		});
					
			function resetFormAndPreventSubmit() {
                 document.getElementById('assignForm').reset();
                       removeAssignValidations();  
                              set('searchPcgToPchAssign'); 
            }
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div id="titletxt" style="">
					<h3>Assign Cost Center to Cost Center Group</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="assignmentCostCenterAction.do" method="post">
					<table width="100%">
						<tr>
							<TD align="right">Cost Center Hierarchy Description <span class="mandatory">*</span></TD>
							<TD align="left">
								 <select name="costCenterHeirarchyId" id="costCenterHeirarchyId" style="text-transform:uppercase" onChange="getCostCenterGroupsByCostHierarchy(this.value,'costCenterGroupId')" class="input_field_mdropdown validate[required]">
								 <option>Select</option> 
									<% try{
										Hashtable ht= util.getCchList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										int id=0; String desc="";int coHiId=0;
										if(bean.getMasterCostCenterHierarchyTbl()!=null){
											coHiId=bean.getMasterCostCenterHierarchyTbl().getCostCenterHierarchyId();
										}
										if(listOfIds!=null){
											for(int i=0;i< listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString(); 
												if(coHiId==id){ %>
													<option value="<%=id%>" selected> <%=desc%></option>
											 <%	}else{ %>
													<option value="<%=id%>" ><%=desc%></option>
								<% 				}
											}
										}}catch(Exception ex){}%>
								</select>
							</TD>
						</tr>	
						<tr>
							<TD align=right>Cost Center Group Description <span class="mandatory">*</span></TD>
							<TD align="left">
								<select name="costCenterGroupId" id="costCenterGroupId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]" onChange="getServiceEntityByCostHierarchy(document.getElementById('costCenterHeirarchyId').value,'serviceEntity')">
							<%	int coGId=0; String groupdesc="";
								if(bean.getMasterCostCenterGroupTbl()!=null){
								   coGId=bean.getMasterCostCenterGroupTbl().getCostCenterGroupId();
								   groupdesc=bean.getMasterCostCenterGroupTbl().getCostCenterGroupDesc();
								}  %>
								<option  selected="true" value="<%=coGId%>" > <%=groupdesc%></option>
								</select>	
							</TD> 
						</tr> 			
						<tr>
							<TD align=right>Service Entity <span class="mandatory">*</span></TD>
							<TD><select id="serviceEntity" name="serviceEntity" onchange="getLocationName(this.value,'location')" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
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
						</tr>   
						<tr>
							<td align=right>Location<span class="mandatory">*</span></td>
							<td>  <select id="location" name="location" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
					<%			String locationdes=""; int locId = 0;
								if(bean.getMasterLocationTbl()!=null){
									locId = bean.getMasterLocationTbl().getLocationId();
									locationdes= bean.getMasterLocationTbl().getLocationDesc();
								}	%>
								<option  selected="true" value="<%=locId%>" > <%=locationdes%></option>
								</select>   
								<input type="submit" name="search" value="Search" id="search" onclick="removeAssignValidations();set('searchCostCenterToCcGroupgAssign');"/>   
							</td>
						</tr>
						<tr>
							<td width="50%" align="right">Cost Center <span class="mandatory">*</span></td>
							<td width="50%">
								<select id="costCenterId" name="costCenterId" multiple="multiple" size="5" style="text-transform:uppercase"  class="input_field_mdropdown validate[required]" >
								<option value="">Select</option>    
							<% 	try{
									Hashtable ht= util.getCostCenterList();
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
						</tr>
						<tr>
							<th class="tblFooters" align="right"  colSpan="2">
  <% 							if(request.getAttribute("buttonText")!=null){
									if(request.getAttribute("buttonText").equals("update")){%>
								<input name="update" type="submit" id="update" value="Update"  class="addPointerEvents" onclick="addAssignValidations();set('updateCostCenterAssignment');"/>
  <%								}
								}else{%>
								<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('saveCostCenterAssignment');"/>
   <%							}%>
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