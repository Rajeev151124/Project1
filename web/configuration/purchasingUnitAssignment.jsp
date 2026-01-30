<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PurchaseUnitAssignmentTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility ut=Utility.getInstance();%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PurchaseUnitAssignmentTbl" scope="page" />
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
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
                                }, 6000)
				document.assignForm.dispatch.value	=	target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function removeAssignValidations() {
				$('#locationId').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#locationId').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#purchaseUnitId').removeClass('validate[required]');
				$('#serviceEntityId').removeClass('validate[required]');
				$('#locationId').removeClass('validate[required]');
			}

			$(document).ready(function(){
				$('#assignForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Location To Service Entity Assignment', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} if(request.getAttribute("formBean") != null) {
					form 					= 	(PurchaseUnitAssignmentTbl) request.getAttribute("formBean");%>
					document.getElementById('PId').value='<%=form.getPId()%>';
				<%	if(form.getMasterPurchaseUnitTbl()  != null){%>
						document.getElementById("tempPurchaseUnitId").value='<%=form.getMasterPurchaseUnitTbl().getPurchaseUnitId()%>';
			<%		}
					if(form.getMasterServiceEntityTbl()  != null){%>
						document.getElementById("tempServiceEntityId").value='<%=form.getMasterServiceEntityTbl().getServiceEntityId()%>';
			<%		}%>
					document.getElementById("purchaseUnitId").disabled=true;
					document.getElementById("serviceEntityId").disabled=true;
			<%	}	
				Vector listOfLocations 		= 	new Vector();
				try {
					if(request.getAttribute("listOfLocations") != null) {
						String str 			= 	request.getAttribute("listOfLocations").toString();
						StringTokenizer st	= 	new StringTokenizer(str,",");
						while(st.hasMoreTokens()) {
							listOfLocations.add(st.nextToken());			
						}
					} 
				} catch (Exception e) {
					e.printStackTrace();
				}	%>	
			});
			function viewHistory(){
			//	var value=$("#purchaseUnitId option:selected").text();
                 var value=document.getElementById('purchaseUnitId').value;
				window.open('changeHistory.jsp?name=Purchse Unit&id='+value+'&tableName=purchase_unit_assignment_tbl','127','width=500,height=300')
			}
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Purchase Unit To Service Entity </h3>    
				</div>
				<form name="assignForm" id="assignForm" method="post" action="PurchaseUnitToSeAssignAction.do">
					<table width="100%">
						<TR>
                             <TD width="45%" align=right>Purchase Unit <span class="mandatory">*</span>    </TD>
                             <TD>
								<select class="input_field_mdropdown validate[required]" id="purchaseUnitId" name="purchaseUnitId"/>            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	ut.getPurchaseUnitList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int serviceEntityId	=	0;
									if(form.getMasterPurchaseUnitTbl()  != null) {
										serviceEntityId	=	form.getMasterPurchaseUnitTbl().getPurchaseUnitId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(serviceEntityId == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							  </TD>
                        </TR>
						<tr>
							<td align="right">Service Entity <span class="mandatory">*</span></td>
							<td>
							<select class="input_field_mdropdown validate[required]" id="serviceEntityId" name="serviceEntityId" onChange="getLocationName(this.value,'locationId')"/>            
								<option value="">Select</option>
					<% 			try {	    
									Hashtable ht		= 	ut.getServiceEntityList();
									ArrayList listOfIds =	(ArrayList) ht.get("Ids");
									Integer id			=	0; 
									String desc			=	"";
									int serviceEntityId	=	0;
									if(form.getMasterServiceEntityTbl()  != null) {
										serviceEntityId	=	form.getMasterServiceEntityTbl().getServiceEntityId(); 
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	ht.get(id).toString();
										if(serviceEntityId == id) {	%>
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
					<% 					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							<input type="submit" name="search" value="Search" id="search" onclick="removeAssignValidations();set('searchPurUnitToSeAssign');"/> </td>
						</tr>
						<tr>
							<td align="right">Location <span class="mandatory">*</span></td>
					<% 			Hashtable ht			=null;
								if(form.getMasterServiceEntityTbl()  != null){
									ht			= 	ut.getLocationsListByServiceEntity(form.getMasterServiceEntityTbl().getServiceEntityId());
								}else{
									ht			= 	ut.getLocationList();
								}
								ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
								int listSize			=	0;
								if(listOfIds != null ){
									listSize			=	listOfIds.size();
								}		%> 	
							<td align="left"><select class="input_field_mdropdown validate[required]" id="locationId" name="locationId" multiple="multiple" size="<%=listSize%>"/>
					           <option value="">Select</option>
					<% 			try{
									String id			=	"";
									String desc			=	"";
									for(int i=0;i<listOfIds.size();i++){
										id 				= 	listOfIds.get(i).toString();
										desc 			= 	ht.get(Integer.parseInt(id)).toString();
										if(listOfLocations.contains(id)) { %>					
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>" > <%=desc%></option>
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
										<input type="submit" id="update" name="update" value="Update" class="addPointerEvents" onclick="addAssignValidations();set('updatePurUnitToSeAssign');"/>
										<input type="button" value="View History" onClick="viewHistory()" />
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('savePurUnitToSeAssign')"/>
					<% 			}	  %>
								<input type="submit" id="reset" name="reset" value="Reset" onclick="resetAssignValidations();set('reset');"/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="tempServiceEntityId" name="tempServiceEntityId"/>
								<input type="hidden" id="tempPurchaseUnitId" name="tempPurchaseUnitId"/>
								<input type="hidden" name="PId" id="PId"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>