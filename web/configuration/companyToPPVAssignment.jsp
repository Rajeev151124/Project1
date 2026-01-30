<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.ServiceEntityFiscalPostingVariantTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.ServiceEntityFiscalPostingVariantTbl" scope="page" />
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>		
		<script>
			function set(target){
				document.assignForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function removeAssignValidations() {
				$('#postingVariantID').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#postingVariantID').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#serviceEntityID').removeClass('validate[required]');
				$('#locationId').removeClass('validate[required]');
				$('#fiscalYearVariantId').removeClass('validate[required]');
				$('#postingVariantID').removeClass('validate[required]');
			}
			
			function viewHistory() {
				var value	=	document.getElementById('serviceEntityID').value;				
				targetWin = window.open('changeViewAssignHistory.jsp?name=Service Entity Name&id='+value+'&tbl=PostingPeriodVarientName','127','width=500,height=300');
				targetWin.focus();
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#assignForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		<%		if(request.getAttribute("pVAssignBean")!=null){
					bean = (ServiceEntityFiscalPostingVariantTbl)request.getAttribute("pVAssignBean");%>
					document.getElementById('serviceEntityFiscalPostingVariantId').value='<%=bean.getServiceEntityFiscalPostingVariantId()%>';
		<%		}
				if(request.getAttribute("Success")!=null){
					String msg = request.getAttribute("Success").toString();
					String id="";
					if(request.getAttribute("ServiceEntityID")!=null){
						id = request.getAttribute("ServiceEntityID").toString();	
					}	%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'COMPANY TO POSTING VARIANT ASSIGNMENT', 
						message:  '<%=msg%>'+" "+'<%=id%>', 
						timeout:   2000 
					});
		<% 		}	%>
			});
			function resetFormAndPreventSubmit() {
                 document.getElementById('assignForm').reset();
                       removeAssignValidations();
            }
			
		</script>
	</head>	
	<body onload="onLoadFunction()">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Company to Posting Period Variant Assignment</h3>    
				</div>
				<form name="assignForm" id="assignForm" action="ppVAssignmentAction.do" method="post">
					<table width="100%">
						<tr >
							<td width="50%" align="right">Company <span class="mandatory">*</span></td>
							<td>
								<select id="serviceEntityID" name="serviceEntityID" class="input_field_medium validate[required]" onchange="getLocationFromServiceEntity(this.value,'locationId')">
									<option value="" >Select</option>
				<% 					try{
										Hashtable ht= util.getServiceEntityList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										int id=0; String desc="";int compId=0;
										if(bean.getMasterServiceEntityTbl()!=null){
											compId=bean.getMasterServiceEntityTbl().getServiceEntityId();
										}
										if(listOfIds!=null){
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(compId==id){	  %>
													<option value="<%=id%>" selected> <%=desc%></option>
				<%								}else{	%>
													<option value="<%=id%>" > <%=desc%></option>
				<%								}
											} 
										}
									}catch(Exception ex){
										ex.printStackTrace();
									}		%>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Location <span class="mandatory">*</span></td>
					<% 			int sid=0;
								if(bean.getMasterServiceEntityTbl()!=null){
									sid=bean.getMasterServiceEntityTbl().getServiceEntityId();
								}
								Hashtable lht			= 	util.getLocationsListByServiceEntity(sid);
								ArrayList listOfIds 	=	(ArrayList) lht.get("Ids");
								int listSize			=	0;
								if(listOfIds != null) {
									listSize			=	listOfIds.size();
								}	%> 	
							<td align="left"><select class="input_field_mdropdown validate[required]" id="locationId" name="locationId" onchange="getFiscalVariantServiceEntity(document.getElementById('serviceEntityID').value,'fiscalYearVariantId')"/>
								<option value="" >Select</option>
					<% 			try{
									int id				=	0;
									String desc			=	"";
									int locId			=	0;
									if(bean.getMasterLocationTbl() != null) {
										locId =  bean.getMasterLocationTbl().getLocationId();
									}
									for(int i=0;i<listOfIds.size();i++) {
										id 				= 	Integer.parseInt(listOfIds.get(i).toString());
										desc 			= 	lht.get(id).toString();
										if(locId==id) { %>					
											<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%					} else {	%>
											<option value="<%=id%>"><%=desc%></option>
					<%					}				
									}
								} catch (Exception e) {
									e.printStackTrace();
								} 	%>
							</select>
							</td>
						</tr>
						<tr>
							<td align=right>Fiscal Year Variant <span class="mandatory">*</span> </td>
							<td><select name="fiscalYearVariantId" id="fiscalYearVariantId" class="input_field_medium validate[required]">
							<option value="" >Select</option>
							<% try {	  
								Hashtable ht		= 	util.getFiscalVariantServiceEntity(sid);
								ArrayList flistOfIds =	(ArrayList)ht.get("Ids");
								Integer id	=	0;String desc	=	"";Integer varId = 0;
								for(int i=0;i<flistOfIds.size();i++) {
									id 		= 	Integer.parseInt(flistOfIds.get(i).toString());
									desc 	= 	ht.get(id).toString();
									if(bean.getMasterFyVariantTbl() != null) {
										varId =  bean.getMasterFyVariantTbl().getFyVariantId();
									}
									if(varId.equals(id)) { %>
										<option value="<%=id%>" selected > <%=desc%></option>
									<%}else { %> 
										<option value="<%=id%>" > <%=desc%></option>
									<%}
								} 
							}catch(Exception ex) {ex.printStackTrace();} %>
							</select>  
							<input type="submit" name="search" value=Search id="search" onclick="removeAssignValidations();set('searchAssignment');"/></td>
						</tr>
						<tr >
							<td align="right">Posting Period Variant<span class="mandatory">*</span> </td>
				<% 				Hashtable pht			= util.getPostingPeriodVarientList();
								ArrayList plistOfIds 	=	(ArrayList) pht.get("Ids");
								int plistSize			=	0;
								if(plistOfIds != null ){
									plistSize			=	plistOfIds.size();
								}		%> 	
							<td>
								<select id="postingVariantID" name="postingVariantID" class="input_field_medium validate[required]">	
									<option value="" >Select</option>
				<% 					try{
										int id=0; String desc="";int ppId=0;
										if(bean.getMasterPostingPeriodVariantTbl() != null) {
											ppId =  bean.getMasterPostingPeriodVariantTbl().getPostingPeriodVariantId();
										}
										for(int i=0;i<plistOfIds.size();i++){
											id = Integer.parseInt(plistOfIds.get(i).toString());
											desc = pht.get(id).toString();
											if(ppId==id){ 	%>
												<option value="<%=id%>" selected> <%=desc%></option>
				<%							}else{	%>
												<option value="<%=id%>" > <%=desc%></option>
				<%							}   	
										}
									}catch(Exception ex){
										ex.printStackTrace();
									} 	%>
								</select>
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
				<% 				if(request.getAttribute("update")!=null){
									if(request.getAttribute("update").equals("update")){%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" id="update" value="Update"  onclick="addAssignValidations();set('updateAssignment');"/>
				<%					}
								} else{	%>
									<input name="save" type="submit" id="save" value="Save" onclick="addAssignValidations();set('saveAssignment');"/>	
				<%				}	%>
								<input type="reset" id="reset" name="reset" value="Reset" onclick="resetFormAndPreventSubmit();"/>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="serviceEntityFiscalPostingVariantId" id="serviceEntityFiscalPostingVariantId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>	
	</body>