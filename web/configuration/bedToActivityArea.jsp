<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.BedActivityAreaAssignmentTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="java.util.Vector"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.BedActivityAreaAssignmentTbl" scope="page" />
<% Utility util = Utility.getInstance(); %>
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
				document.bedToActivityForm.dispatch.value=target;
			}

			function viewHistory() {
				var value	=	document.getElementById('actiArea').value;				
				targetWin = window.open('changeViewAssignHistory.jsp?name=Activity Area &id='+value+'&tbl=BedName','127','width=500,height=300');
				targetWin.focus();
			}
			
			function removeAssignValidations() {
				$('#bedId').removeClass('validate[required]');
			}
				
			function addAssignValidations() {
				$('#bedId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#serviceEntity').removeClass('validate[required]');
				$('#location').removeClass('validate[required]');
				$('#division').removeClass('validate[required]');
				$('#department').removeClass('validate[required]');
				$('#wardId').removeClass('validate[required]');
				$('#actiArea').removeClass('validate[required]');
				$('#bedId').removeClass('validate[required]');
			}
			
			$(document).ready(function(){
				// binds form submission and fields to the validation engine
				$("#bedToActivityForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});;
		<%		String msg="";
				if(request.getAttribute("Message")!=null){
					msg=request.getAttribute("Message").toString();
				}
				if(!msg.equals("")){                               %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'BED TO ACTIVITY AREA', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%	    } 
				if(request.getAttribute("searchCriteria")!=null){
					bean =(BedActivityAreaAssignmentTbl)request.getAttribute("searchCriteria");
				}
				if(bean.getMasterBedTbl()!=null){        %>	
					document.getElementById("tempBedId").value='<%=bean.getMasterBedTbl().getBedId() %>';
		<%		} if(request.getAttribute("buttonText")!=null){	
					if(request.getAttribute("buttonText").equals("update")){    %>	
						document.getElementById("serviceEntity").readOnly	= true;
		<%			}
				} 	
				Vector listOfParamVec = new Vector();
				try{
					if(request.getAttribute("listOfParameters")!=null){   %>
						document.getElementById("serviceEntity");
						document.getElementById("location");
						document.getElementById("division");
						document.getElementById("department");
						document.getElementById("wardId");
						document.getElementById("actiArea");
						document.getElementById("search");
		<%				int tempserviceEntity	=	0;
						int tempLoaction 		=	0;
						int tempDepartment  	= 	0;
						int tempDivision   		=	0;
						int tempActiArea        =	0;
						int tempWard    		=	0;
						if(bean.getMasterServiceEntityTbl()!=null){
							tempserviceEntity =bean.getMasterServiceEntityTbl().getServiceEntityId();
						} if(bean.getMasterLocationTbl()!=null){
							tempLoaction     = bean.getMasterLocationTbl().getLocationId();
						} if(bean.getMasterDepartmentTbl()!=null){
							tempDepartment  = bean.getMasterDepartmentTbl().getDeptId();
						} if(bean.getMasterDivisionTbl()!=null){
							tempDivision   =bean.getMasterDivisionTbl().getDivisionId();
						} if(bean.getMasterActivityAreaTbl()!=null){
							tempActiArea = bean.getMasterActivityAreaTbl().getActivityAreaId();
						} if(bean.getMasterWardTbl()!=null){
							tempWard =bean.getMasterWardTbl().getWardId();
						}
						String str = request.getAttribute("listOfParameters").toString();
						StringTokenizer st = new StringTokenizer(str,",");
						while(st.hasMoreTokens()){
							listOfParamVec.add(st.nextToken());
						}                                                         %>
						document.getElementById("tempServiceEntity").value='<%=tempserviceEntity%>';
						document.getElementById("templocation").value='<%=tempLoaction%>';
						document.getElementById("tempDepartment").value='<%=tempDepartment%>';
						document.getElementById("tempDivision").value='<%=tempDivision%>';
						document.getElementById("tempWardId").value='<%=tempWard%>';
						document.getElementById("tempActiArea").value='<%=tempActiArea%>';
		<%			}	
				}catch(Exception e){ 
					e.printStackTrace();
				}    %>
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Assign Bed To Activity Area</h3>    
            </div>
			<form name="bedToActivityForm" id="bedToActivityForm" method="post" action="bedToActivityAssignAction.do" id="xxx">
				<table width="100%">
					<tr>
						<td colspan="2"> 
							<TABLE width="100%">
								<TBODY>
									<TR >
										<%  if(bean.getMasterActivityAreaTbl()!=null){ %>
											<input type="hidden" name="actiArea1"  id="actiArea1" value="<%=bean.getBedActivityAreaAssignmentId()%>"/>
										<%	 }%>
									</TR>
									<TR >
									   <td width="50%" align="right">Service Entity <span class="mandatory">*</span></td>
										<td width="35%" align="left">
											  <select id="serviceEntity" name="serviceEntity" onChange="getLocationName(this.value,'location')" style="text-transform:uppercase" class="input_field_mdropdown validate[required]"/>	
												<option  value=""></option>>		
											<% try{
														Hashtable ht= util.getServiceEntityList();
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														Integer id=0; String desc="";Integer serviceEntityID=0;
														if(listOfIds!=null){
														for(int i=0;i<listOfIds.size();i++){
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();
															if(bean.getMasterServiceEntityTbl()!=null){
																  serviceEntityID=bean.getMasterServiceEntityTbl().getServiceEntityId();
															}
															if(serviceEntityID.equals(id))
																	{  %>
																			<option selected value="<%=id%>"> <%=desc%></option>
																	<%}
																	else
																	{
																		%>
																			<option value="<%=id%>" > <%=desc%></option>
																		<%
																	}
														}
														}
												}catch(Exception ex){ex.printStackTrace();} %>	
											 </select>
									</TR>
									<TR >
										<td width="50%" height="28" align="right">Location <span class="mandatory">*</span></td>
										<td width="50%">
											<select id="location" name="location" onchange="getDivisionName(this.value,'division')" style="text-transform:uppercase" class="input_field_mdropdown validate[required]"/>
											<% String locationdes="";
											 if(bean.getMasterLocationTbl()!=null){
											 locationdes=util.getLocationNameFromLocationId(bean.getMasterLocationTbl().getLocationId()); %>
											 <option  selected="true" value="<%=bean.getMasterLocationTbl().getLocationId()%>" > <%=locationdes%></option>
											<% }%>	
											
											<option  value=""></option>>		
												</select>
										</td>
									</TR>
									<TR >
										<td width="50%" align="right">Division <span class="mandatory">*</span></td>
										<td width="50%">
											  <select id="division" name="division" style="text-transform:uppercase" onchange="getDepartment(this.value,bedToActivityForm.serviceEntity.value,bedToActivityForm.location.value, 'department')" class="input_field_mdropdown validate[required]"/>
												  <%   String divisiondes="";
												 if(bean.getMasterDivisionTbl()!=null){ 
													 divisiondes=util.getDivisionNameFromDivisionId(bean.getMasterDivisionTbl().getDivisionId()) ; %>
													  <option  selected="true" value="<%=bean.getMasterDivisionTbl().getDivisionId()%>" > <%=divisiondes%></option>
												<% }  %>	
												  <option value=""></option>
												</select>
										</td>
									</TR>
									<TR >
										<td width="50%" align="right">Department <span class="mandatory">*</span></td>
										<td width="50%">
										   <select id="department" name="department" style="text-transform:uppercase" onchange="getWardName(this.value,'wardId')" class="input_field_mdropdown validate[required]"/>
											<%   String departmentdes="";
													 if(bean.getMasterDepartmentTbl()!=null){ 
													  departmentdes=util.getDepartmentNameFromDepartmentId(bean.getMasterDepartmentTbl().getDeptId());%>
													   <option  selected="true" value="<%=bean.getMasterDepartmentTbl().getDeptId()%>"> <%=departmentdes%></option>
											<% } %>
											<option  value=""></option>>		
											 </select>
										</td>
									</TR>
									<TR >
										<td width="50%" align="right">Ward <span class="mandatory">*</span></td>
										<td width="50%">
											  <select id="wardId" name="wardId" style="text-transform:uppercase" onchange="getActivityAreaName(this.value,'actiArea')" class="input_field_mdropdown validate[required]"/>
											  <%  String warddes="";
												 if(bean.getMasterWardTbl()!=null){
												warddes=util.getWardNameFromWardId(bean.getMasterWardTbl().getWardId());%>
												<option  selected="true" value="<%=bean.getMasterWardTbl().getWardId()%>"> <%=warddes%></option>
											  <%  } %>
												
												<option value=""></option>
												</select>
										</td>
									</TR>
									<TR >
										<td width="50%" align="right">Activity Area <span class="mandatory">*</span></td>
										<td width="50%"><select id="actiArea" name="actiArea" style="text-transform:uppercase" class="input_field_mdropdown validate[required]"/>	
										   <%    String actiAreaDesc="";
											 if(bean.getBedActivityAreaAssignmentId()!=null){ 
													actiAreaDesc=util.getActivityAreaNameFromActivityAreaId(bean.getMasterActivityAreaTbl().getActivityAreaId());%>
												<option  selected="true" value="<%=bean.getMasterActivityAreaTbl().getActivityAreaId() %>"> <%=actiAreaDesc%></option>
											<% }else{ %>  
											
											<% }%>
											<option value=""></option>>
											<% try{
														Hashtable ht= util.getActivityAreaList();   
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														Integer id=0; String desc="";Integer activityID=0;
														if(bean.getMasterActivityAreaTbl()!=null){
															activityID=bean.getMasterActivityAreaTbl().getActivityAreaId();
														}
														if(listOfIds!=null){
														for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if(activityID.equals(id))
																{%>
																		<option selected value="<%=id%>" > <%=desc%></option>
																<%}
																else
																{
																 %>
																		<option value="<%=id%>" > <%=desc%></option>
																<%
																}
															}
												 }}catch(Exception ex){ex.printStackTrace();} %>	
												 <input type="submit" name="search" value="Search" id="search" onclick="set('searchBedToActiveAssign'); removeAssignValidations();"/>
											</select>
										</td>
									</TR>
									<TR >
									  <td width="50%" align="right">Bed <span class="mandatory">*</span></td>
									  <input type="hidden" name="bedNumber" id="bedNumber" value=""/>
									   <td width="50%"><select id="bedId" name="bedId" multiple="multiple" size="5" style="text-transform:uppercase" class="input_field_mdropdown validate[required]"/>	
										<option  value=""></option>>
										<% try{
												
													Hashtable ht= util.getBedList();
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													String  id=""; String desc="";
													if(listOfIds!=null){
													for(int i=0;i<listOfIds.size();i++){
														id = listOfIds.get(i).toString()   ;
														desc = ht.get(Integer.parseInt(id)).toString();;
														if(listOfParamVec.contains(id))	{    %>
															<option selected value="<%=id%>"> <%=desc%></option>
												<%		} else	{																%>
															<option value="<%=id%>" > <%=desc%></option>
												<%		}
													}
											 }}catch(Exception ex){ex.printStackTrace();} %>	
											 </select>[use Ctrl to select multiple Options]
									</TR>		
									<TR>
										<TH class=tblFooters align=right colSpan="2">
											 <%	if(request.getAttribute("buttonText")!=null){	
													if(request.getAttribute("buttonText").equals("update")){	%>
													<INPUT type="button" value="View History" onClick="viewHistory()">	
													<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="addAssignValidations();set('updateBedToActivity');"/>
											<%	}}else{					%>
											<INPUT name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('saveBedToActivityAssign');"/>
											<% }  %>
											 <input type="submit" id="reset" name="reset" value="Reset" onclick="set('searchBedToActiveAssign'); removeAssignValidations();"/>
											<input type="hidden" name="dispatch" id="dispatch"/>
											<input type="hidden" name="tempBedId" id="tempBedId"/>
											<input type="hidden" name="tempServiceEntity" id="tempServiceEntity"/> 
											<input type="hidden" name="templocation" id="templocation"/> 
											<input type="hidden" name="tempDepartment" id="tempDepartment"/> 
											<input type="hidden" name="tempDivision" id="tempDivision"/>
											<input type="hidden" name="tempWardId" id="tempWardId"/>
											<input type="hidden" name="tempActiArea" id="tempActiArea"/>
											<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
										</TH>
									</TR>
								</TBODY>
							</TABLE>
						</td>
					</tr>
				</table>
			</FORM>		
			</div>
		</div>
	</body>