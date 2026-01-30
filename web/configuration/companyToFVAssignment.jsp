<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterCompanyFyAssgnmtTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterCompanyFyAssgnmtTbl" scope="page" />
	<head>
		<script>
		
			function set(target){
				document.insertForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory() {
				var value	=	document.getElementById('serviceEntityID').value;				
				targetWin = window.open('changeViewAssignHistory.jsp?name=Service Entity Name&id='+value+'&tbl=FiscalVarientName','127','width=500,height=300');
				targetWin.focus();
			}
			
			function removeAssignValidations() {
				$('#fiscalVariantID').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#fiscalVariantID').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#serviceEntityID').removeClass('validate[required]');
				$('#fiscalVariantID').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#insertForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls	
		<%		if(request.getAttribute("FVAssignBean")!=null){
					bean = (MasterCompanyFyAssgnmtTbl)request.getAttribute("FVAssignBean");
				}
				if(request.getAttribute("Success")!=null){
					String msg = request.getAttribute("Success").toString();
					String id="";
					if(request.getAttribute("ServiceEntityID")!=null){
						id = request.getAttribute("ServiceEntityID").toString();	
					}	%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'COMPANY TO FISCAL VARIANT ASSIGNMENT', 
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
					<h3>Assign Company to Fiscal Variant Assignment</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="fVAssignmentAction.do" method="post">			
					<table width="100%" border="0">
        <% 		  		Vector listOfParamVec = new Vector();
						try{
							if(request.getAttribute("listOfParameters")!=null){
								String str = request.getAttribute("listOfParameters").toString();
								StringTokenizer st = new StringTokenizer(str,",");
								while(st.hasMoreTokens()){
									listOfParamVec.add(st.nextToken());
								}
							} 
						}catch(Exception e){
							e.printStackTrace();
						}	%>
						<tr>
							<td width="45%" align=right>Company <span class="mandatory">*</span></td>
							<td>
								<select id="serviceEntityID" name="serviceEntityID" class="input_field_mdropdown validate[required]">
									<option value="">select..</option>
		<% 							try{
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
						<%						}else{	%>
													<option value="<%=id%>" > <%=desc%></option>
						<%						}
											} 
										}
									}catch(Exception ex){
										ex.printStackTrace();
									}		%>
								</select>
								<input type="submit" name=search value=Search id=search onclick="removeAssignValidations();set('searchAssignment');"/>
							</td>
						</tr>
						<tr >
							<td align=right>Fiscal Year Variant <span class="mandatory">*</span> </td>
						<% 		Hashtable ht			= util.getFiscalYearVarientList();
								ArrayList listOfIds 	=	(ArrayList) ht.get("Ids");
								int listSize			=	0;
								if(listOfIds != null ){
									listSize			=	listOfIds.size();
								}		%>
							<td>
								<select id="fiscalVariantID" name="fiscalVariantID" class="input_field_mdropdown validate[required]">
									<option value="">select..</option>
						<% 			try{
										String id=""; String desc="";
										for(int i=0;i<listOfIds.size();i++){
											id = listOfIds.get(i).toString();
											desc = ht.get(Integer.parseInt(id)).toString();
											if(listOfParamVec.contains(id)){ 	%>
												<option value="<%=id%>" selected> <%=desc%></option>
						<%					}else{	%>
												<option value="<%=id%>" > <%=desc%></option>
						<%					}   	
										}
									}catch(Exception ex){
										ex.printStackTrace();
									} 	%>
								</select> [use Ctrl to select multiple Options]
							</td>
						</tr>
						<tr>
							<th class=tblFooters align=right colspan=2>
						<% 		if(request.getAttribute("update")!=null){
									if(request.getAttribute("update").equals("update")){%>
										<input type="button" value="View History" onClick="viewHistory()" />
										<input name="update" type="submit" id="update" value="Update" onclick="addAssignValidations();set('updateAssignment');"/>
						<%			}
								} else{	%>
									<input name="save" type="submit" id="save" value="Save" onclick="addAssignValidations();set('saveAssignment');"/>	
						<%		}	%>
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