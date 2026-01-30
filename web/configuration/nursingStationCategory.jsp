<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.NursingCategoryAssgnTbl" %>
<% Utility util = Utility.getInstance();%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.NursingCategoryAssgnTbl" scope="page" />
<html>
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Assign Rate Type To Nursing Station ::..</title>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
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
				document.saveForm.dispatch.value=target;
			}
			
			function loadValues() {
				<%	 if(request.getAttribute("assignNurseToRateBean") != null) {
						bean =(NursingCategoryAssgnTbl)request.getAttribute("assignNurseToRateBean"); %>
							document.getElementById('nursingCategoryAssgnId').value='<%=bean.getNursingCategoryAssgnId()%>';
				<%   if(bean.getMasterLocationTbl() != null && bean.getMasterLocationTbl().getLocationId() !=null){%>		
							document.getElementById('locationId').value='<%=bean.getMasterLocationTbl().getLocationId()%>';
				<%  }if(bean.getMasterBuildingTbl()!=null && bean.getMasterBuildingTbl().getBuildingId() != null) {%>		
							document.getElementById('buildingId').value='<%=bean.getMasterBuildingTbl().getBuildingId()%>';
				<%  }if(bean.getMasterFloorTbl()!=null && bean.getMasterFloorTbl().getFloorId() !=null){%>
							document.getElementById('floorId').value='<%=bean.getMasterFloorTbl().getFloorId()%>';
				<%  }if(bean.getMasterNursingStationTbl()!=null && bean.getMasterNursingStationTbl().getNursingStationId()!=null){%>
							document.getElementById('nursingStationId').value='<%=bean.getMasterNursingStationTbl().getNursingStationId()%>';
				<%  }if(bean.getMasterRateTypeTbl()!=null && bean.getMasterRateTypeTbl().getRateTypeId()!=null){%>
							document.getElementById('rateTypeId').value='<%=bean.getMasterRateTypeTbl().getRateTypeId()%>';			
				<% }  }%>		
			} 

			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'NursingStationCategoryAssignment', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <%} %>
				loadValues();
			});
		</script>
	</head>
	
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Rate Type To Nursing Station Details</h3> 
				</div>
				<form  id="saveForm" name="saveForm" action="assgnNurseStationRateTypeAction.do" method="post">
					<table width="100%">
						<TR >
							<TD align=right width="35%">Service Entity <span class="mandatory">*</span></TD>
							<TD><select id="serviceEntityId" name="serviceEntityId" style="text-transform:uppercase" onchange="getLocationName(this.value,'locationId')" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
						<%		try{
									Hashtable ht= util.getServiceEntityList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";
									int serviceEntityId=0;
									if(listOfIds!=null){
										for(int i=0;i<listOfIds.size();i++){
											id		=	Integer.parseInt(listOfIds.get(i).toString());
											desc 	=	ht.get(id).toString();
											if(bean.getMasterServiceEntityTbl()!=null){
												serviceEntityId=bean.getMasterServiceEntityTbl().getServiceEntityId();
											}
											if(id	==	serviceEntityId){%>
												<option  selected="true" value="<%=id%>" > <%=desc%></option>
						<% 					}else {%>
												<option value="<%=id%>" > <%=desc%></option>
						<%					}
										} 
									}
								} catch(Exception e){ e.printStackTrace();}    %>  
								</select>
							</td>
						</TR>  
						<TR>
							<td align=right>Location<span class="mandatory">*</span></td>
							<td>  
								<select id="locationId" name="locationId" onchange="getBuildingName(this.value,'buildingId')" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getLocationList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int locationId		=	0;
									if(bean.getMasterLocationTbl() != null) {
										locationId		=	bean.getMasterLocationTbl().getLocationId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(locationId	==	id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							</td>
						</TR>
						<TR>
							<td align=right>Building<span class="mandatory">*</span></td>
							<td>  
								<select id="buildingId" name="buildingId" onchange="getFloorName(this.value,'floorId')" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getBuildingList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int buildingId		=	0;
									if(bean.getMasterBuildingTbl() != null) {
										buildingId		=	bean.getMasterBuildingTbl().getBuildingId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(buildingId	==	id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							</td>
						</TR>
						<TR>
							<td align=right>Floor<span class="mandatory">*</span></td>
							<td>  
								<select id="floorId" name="floorId" onchange="getNursingName(this.value,'nursingStationId')" style="text-transform:uppercase" sclass="input_field_mdropdown validate[required]">
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getFloorList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int floorId			=	0;
									if(bean.getMasterFloorTbl() != null) {
										floorId		=	bean.getMasterFloorTbl().getFloorId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(floorId	==	id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							</td>
						</TR>
						<TR>
							<td align=right>Nursing Station<span class="mandatory">*</span></td>
							<td>  
								<select id="nursingStationId" name="nursingStationId"  style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
						<% 			try {	    
									Hashtable ht		= 	util.getNursingStationList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int nursingStationId			=	0;
									if(bean.getMasterNursingStationTbl() != null) {
										nursingStationId		=	bean.getMasterNursingStationTbl().getNursingStationId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(nursingStationId == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							</td>
						</TR>
						<tr>
							<td width="50%" align="right">Rate Type <span class="mandatory">*</span></td>
							<td width="50%" align="left"><select style="text-transform:uppercase" class="input_field_mdropdown validate[required]" id="rateTypeId" name="rateTypeId"  />            
								<option value="">Select</option>
							<% 	try {
									Hashtable ht		=	util.getRateTypeListForIpd();
									ArrayList listOfIds =	(ArrayList)ht.get("Ids");
									Integer id			=	0;
									String desc			=	"";
									int rateTypeId		=	0;
									if(bean.getMasterRateTypeTbl() != null) {
											rateTypeId		=	bean.getMasterRateTypeTbl().getRateTypeId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(rateTypeId	==	id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%			} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
							<% 			}				
									}
									} catch (Exception e) {
										e.printStackTrace();
									} 	%>
								</select>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<!--  <input type="button" value="View History" onClick="viewHistory()" /> -->
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="nursingCategoryAssgnId" id="nursingCategoryAssgnId"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			</div>
		</div>
	</body>
</html>