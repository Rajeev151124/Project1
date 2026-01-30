<%@ page import="com.cgsl.neura.bean.MasterRateTypeTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.MasterBuildingTbl" %>
<%@page import="java.text.SimpleDateFormat"%>
<% Utility util = Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterBuildingTbl" scope="page" />

<html>
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Building  ::..</title>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
	    <script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
			SimpleDateFormat sdft	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
			SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
		%>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 6000)
				document.saveForm.dispatch.value=target;
			}
			
			function loadValues() {
				<%	  if(request.getAttribute("buildingTypeCodeFormBean") != null) {
						form =(MasterBuildingTbl)request.getAttribute("buildingTypeCodeFormBean"); %>
				<%    	if(form.getBuildingCode()!=null)	{%>
							document.getElementById('buildingCode').value='<%=form.getBuildingCode()%>';
							document.getElementById('buildingCode').readOnly=true;
				<%		}%>
				<%	  	if(form.getBuildingDesc()!=null)	{%>
							document.getElementById('buildingDesc').value='<%=form.getBuildingDesc()%>'; 
				<%		} if(form.getMasterServiceEntityTbl().getServiceEntityId()!=null){%>
				             document.getElementById('serviceEntityId').value='<%=form.getMasterServiceEntityTbl().getServiceEntityId()%>'; 
				<%} if(form.getMasterLocationTbl().getLocationId()!=null){%>
				             document.getElementById('locationId').value='<%=form.getMasterLocationTbl().getLocationId()%>'; 
				<%}%>
						document.getElementById('buildingId').value='<%=form.getBuildingId()%>';
					       document.getElementById("genDate").value		=	'<%=sdf.format(form.getGeneratedDate())%>';
					       document.getElementById("genTime").value		=	'<%=sdft.format(form.getGeneratedTime())%>';
					<%	   if(form.getGeneratedBy()!=null && !form.getGeneratedBy().equals("")){ %>
						        document.getElementById("genBy").value=	'<%=form.getGeneratedBy()%>';
			         <%    }else{ %>
						              document.getElementById("genBy").value='';
			           <%  } %>
				<%   }	 %>					
				} 
				
				function viewHistory() {
					var value=document.getElementById('buildingCode').value;
					targetWin = window.open('changeViewHistory.jsp?name=Building Type Code ID&id='+value+'&tbl=master_building_tbl','127','width=500,height=300')
					targetWin.focus();
				}
				
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Building Code', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <%} %>
				loadValues();
			});
			function checkQuote() {
                    if(event.keyCode == 34) {//double quotes
                    event.keyCode = 0;
                    return false;
                    }
                    if(event.keyCode == 39) {//single quotes
                    event.keyCode = 0;
                    return false;
                    }
					if (event.keyCode === 60 || event.keyCode === 62) {//<,> symbols
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 92 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 96 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 124 ) {
				    event.keyCode = 0;
					return false;
                    }
					if (event.keyCode === 126  ) {
				    event.keyCode = 0;
					return false;
                    }
					
		}
		</script>
	</head>
	
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Building  Details</h3> 
				</div>
				<form  id="saveForm" name="saveForm" action="saveBuildingAction.do" method="post">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Building Code <span class="mandatory">*</span></td>
							<td><input type="text" id="buildingCode" name="buildingCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[4]]" maxlength="4" /></td>
						<tr>  
							<td align="right" >Building Description <span class="mandatory">*</span></td>
							<td ><input type="text" id="buildingDesc" name="buildingDesc" style="text-transform:uppercase" onkeypress="return checkQuote();" onkeyup="this.value = this.value.replace(/[^0-9,a-z,A-Z ,_,/,-]/, '')" class="input_field_medium validate[required],maxSize[40]]"  maxlength="40"/></td>
						</tr>
						<TR >
							<TD align=right width="35%">Service Entity <span class="mandatory">*</span></TD>
							<TD><select id="serviceEntityId" name="serviceEntityId" onchange="getLocationName(this.value,'locationId')" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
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
											if(form.getMasterServiceEntityTbl()!=null){
												serviceEntityId=form.getMasterServiceEntityTbl().getServiceEntityId();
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
								<select id="locationId" name="locationId" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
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
								<input type="hidden" name="buildingId" id="buildingId"/> 
								<input type="hidden" name="genBy" id="genBy"/>
								<input type="hidden" name="genDate" id="genDate"/>
								<input type="hidden" name="genTime" id="genTime"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			</div>
		</div>
	</body>
</html>