<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.StoreAssignmentTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.StoreAssignmentTbl" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
                               
				              document.locForm.dispatch.value=target;
							   $('#locForm').trigger('submit');
					
			} 
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory() {
				var value	=	document.getElementById('locid').value;				
				targetWin = window.open('changeViewAssignHistory.jsp?name=Location Name&id='+value+'&tbl=StoreName','127','width=500,height=300');
				targetWin.focus();
			}			
			
			function removeAssignValidations() {
				$('#locid').addClass('validate[required]');
				$('#storeid').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#storeid').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#locid').removeClass('validate[required]');
				$('#storeid').removeClass('validate[required]');
				location.reload();
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#locForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
	 <%			if(request.getAttribute("divisionAssignBean")!=null){
					bean = (StoreAssignmentTbl)request.getAttribute("divisionAssignBean");
				}	
				if(request.getAttribute("Success")!=null){
					String msg = request.getAttribute("Success").toString();
					String id="";
				if(request.getAttribute("locationId")!=null)
					id = request.getAttribute("locationId").toString();	%>
					jQuery.blockUI({ 
			            theme:     true, 
			            title:    'STORE ASSIGN TO LOCATION', 
			            message:  '<%=msg%>'+" "+'<%=id%>', 
			            timeout:   2000 
			        });
			 <% }%>
			});
			function checkLocation(){
				var loc =document.getElementById("locid").value;
				if(loc === ""){
					jQuery.blockUI({ 
			            theme:     true, 
			            title:    'STORE ASSIGN TO LOCATION', 
			            message:  'Please Select Valid Location', 
			            timeout:   2000 
			        });
				}else{
					set('updatestore');
				}
			}
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div id="titletxt" style="">
				   <h3>Store Assign to Location</h3>    
				</div>
				<form name="locForm" id="locForm" action="assignstoreandlocation.do" method="post">  
		<% 			Vector listOfParamVec = new Vector();
					try {
					 	if(request.getAttribute("ListOfDivisions")!=null){
					   		String str = request.getAttribute("ListOfDivisions").toString();
					   		StringTokenizer st = new StringTokenizer(str,",");
					   		while(st.hasMoreTokens()){
								listOfParamVec.add(st.nextToken());							
					   		}
						} 
					}catch(Exception e){}%> 
					<table width="100%" border="0">
						<tr >
							<td width="45%" align=right>Location  <span class="mandatory">*</span> </td>
							<td><select id="locid" name="locid" >
								 <option value="" style="text-transform:uppercase">Select</option>
							   <% try{
									 Hashtable ht= util.getLocationList();
									 ArrayList listOfIds =(ArrayList)ht.get("Ids");
									 String id=""; String desc="";String locId ="";
									 for(int i=0;i<listOfIds.size();i++){
										id = listOfIds.get(i).toString();
										desc = ht.get(Integer.parseInt(id)).toString();
										if(bean.getMasterLocationTbl()!=null){
											locId = new java.lang.Integer(bean.getMasterLocationTbl().getLocationId()).toString();
										}
											if(locId.equals(id)){%>
										  <option value="<%=id%>" selected > <%=desc%></option>
										 <%}else{ %> 
											<option value="<%=id%>" > <%=desc%></option>
										 <%   	
										 } } }catch(Exception ex){ex.printStackTrace();} %>
									</select>
									<input type="submit" name="searchstore" value="Search" id="searchstore"  onclick="removeAssignValidations();set('searchstore');"/>
							</td>				
						</tr>
						<tr >
							<td align=right>Store Id <span class="mandatory">*</span> </td>
	<% 								Hashtable ht			= util.getStoresList();
									ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
									int listSize			=	0;
									if(listOfIds != null ){
										listSize			=	listOfIds.size();
									}		%>
							<td><select id="storeid"  multiple="multiple"  name="storeId" style="text-transform:uppercase" size='<%=listSize%>'>
									 <% try{
											String id=""; String desc="";		
											if(listOfIds!=null){
												for(int i=0;i<listOfIds.size();i++){
													id = listOfIds.get(i).toString();
													System.out.println(".....SUB....STORE..ID......"+id);
													desc = ht.get(Integer.parseInt(id)).toString();
													if(listOfParamVec.contains(id)){ %>
													<option value="<%=id%>" selected > <%=desc%></option>
												<% }else{%>	
													<option value="<%=id%>" > <%=desc%></option>
											   <%} }
										   }}catch(Exception ex){ex.printStackTrace();} %>
								   </select>[use Ctrl to select multiple Options]
							</td>  
						</tr>
						<tr>
							<th class=tblFooters align=right colSpan=2>
							<% if(request.getAttribute("update")!=null){
								if(request.getAttribute("update").equals("update")){%>
									<input type="button" value="View History" onClick="viewHistory()" />
									<input name="updatestore" type="button" id="updatestore" value="Update"  class="addPointerEvents" onclick="addAssignValidations();checkLocation();"/>
							<%}}else{%>
									<input name="savestore" type="button" id="savestore" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('savestore');"/>
							<%}%>
								<input name="resetstore" type="button" value="Reset" id="resetstore" onclick="resetAssignValidations();"/>
								<input type="hidden" name="dispatch" id="dispatch"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>  
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>