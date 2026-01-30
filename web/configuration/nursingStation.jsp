<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.MasterNursingStationTbl" %>
<% Utility util = Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.MasterNursingStationTbl" scope="page" />

<html>
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
		<title>..:: Neura - Nursing Station ::..</title>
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
				<%	  if(request.getAttribute("nurseCodeFormBean") != null) {
						form =(MasterNursingStationTbl)request.getAttribute("nurseCodeFormBean"); %>
				<%    	if(form.getNursingStationCode()!=null)	{%>
							document.getElementById('nursingStationCode').value='<%=form.getNursingStationCode()%>';
							document.getElementById('nursingStationCode').readOnly=true;
				<%		}%>
				<%	  	if(form.getNursingStationDesc()!=null)	{%>
							document.getElementById('nursingStationDesc').value='<%=form.getNursingStationDesc()%>'; 
				<%		}%>
				<%	  	if(form.getMasterFloorTbl()!=null)	{%>
							document.getElementById('floorId').value='<%=form.getMasterFloorTbl().getFloorId()%>'; 
				<%		}%>
						document.getElementById('nursingStationId').value='<%=form.getNursingStationId()%>';
				<%   }	 %>					
			} 

			function viewHistory() {
				var value=document.getElementById('nursingStationCode').value;
				targetWin = window.open('changeViewHistory.jsp?name=Nursing Station Code ID&id='+value+'&tbl=master_nursing_station_tbl','127','width=500,height=300')
				targetWin.focus();
			}
			
			$(document).ready(function() {
				
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
			  <%if(request.getAttribute("status") != null) {
						String status 	=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Nurse Station', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			 <% } %>
				loadValues();
			});
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Nursing Station Details</h3> 
				</div>
				<form  id="saveForm" name="saveForm" action="saveNursingStationAction.do" method="post">
					<table width="100%">
						<tr>
							<td width="50%" align="right">Nursing Station Code <span class="mandatory">*</span></td>
							<td><input type="text" id="nursingStationCode" name="nursingStationCode" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLetterNumber],minSize[4],maxSize[8]]" maxlength="8" /></td>
						<tr>  
							<td align="right" >Nursing Station Description <span class="mandatory">*</span></td>
							<td ><input type="text" id="nursingStationDesc" name="nursingStationDesc" style="text-transform:uppercase" class="input_field_medium validate[required,custom[onlyLettersNumbersSpace],maxSize[40]]"  maxlength="40"/></td>
						</tr>
						<tr>
							<td width="50%" align="right">Floor <span class="mandatory">*</span></td>
							<td width="50%" align="left"><select style="text-transform:uppercase" class="input_field_mdropdown validate[required]" id="floorId" name="floorId"  />            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	util.getFloorList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int floorId			=	0;
									if(form.getMasterFloorTbl() != null) {
										floorId			=	form.getMasterFloorTbl().getFloorId(); 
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
						</tr>
						<tr>
							<th class="tblFooters" align="right" colSpan="2">
		<%						if(request.getAttribute("buttonText")!=null) {	
									if(request.getAttribute("buttonText").equals("update")) {   	%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('update');"/>
										<input type="button" id="reset" name="reset" value="Reset" onclick="loadValues();"/>
		<%							}
								}else {   	%>
									<input name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('save');"/>
									<input type="reset" id="reset" name="reset" value="Reset" onclick="$('#saveForm').validationEngine('hideAll');"/>
		<% 						}  %>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="nursingStationId" id="nursingStationId"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>	 
			    	</table>
				</form>
			</div>
		</div>
	</body>
</html>