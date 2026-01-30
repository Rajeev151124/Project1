<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="com.cgsl.neura.bean.SeGroupAssignmentTbl"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Vector"%>
<%@ page import="java.util.StringTokenizer"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>
 <jsp:useBean id="bean" class="com.cgsl.neura.bean.SeGroupAssignmentTbl" scope="page" />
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
                                }, 6000)
				document.assignForm.dispatch.value=target;
			}
			
			function removeAssignValidations() {
				$('#serviceEntity').removeClass('validate[required]');
			}
			
			function addAssignValidations() {
				$('#serviceEntity').addClass('validate[required]');
			}
			
			function resetAssignValidations() {
				$('#groupId').removeClass('validate[required]');
				$('#serviceEntity').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#assignForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			 <%	if(request.getAttribute("SeToGroupAssignBean")!=null){
						bean = (SeGroupAssignmentTbl)request.getAttribute("SeToGroupAssignBean");
				   }
				Vector listOfParamVec = new Vector();
				try{
					 if(request.getAttribute("ListOfDivisions")!=null){
					   String str = request.getAttribute("ListOfDivisions").toString();
					   StringTokenizer st = new StringTokenizer(str,",");
					   while(st.hasMoreTokens()){
						listOfParamVec.add(st.nextToken());
					   }
					   System.out.println("=======ListOfDivisions===="+listOfParamVec);
					} 
				}catch(Exception e){}
				if(request.getAttribute("message")!=null){
					String statusMsg="";
					String msg = request.getAttribute("message").toString();
					String id="";
					if(request.getAttribute("LocationID")!=null)
					  id = request.getAttribute("LocationID").toString();
					statusMsg=msg+" "+id;	%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'SERVICE ENTITY ASSIGNMENT', 
						message:  '<%=statusMsg%>', 
						timeout:   2000 
					});
			 <% }		%>
			});
			
			/* function viewHistory() {
				var val		=	document.getElementById('groupId').value;
				var column	=	document.getElementById('divisionID');
				var stateValue ="";
				for(var i=0;i< column.options.length;i++) {
					if(column.options[i].selected) {
						coulmnValue 	= 	column.options[i].text;
					}
				}
				targetWin = window.open('changeViewAssignHistory.jsp?name=Group Name&id='+val+'&tbl=ServiceEntityName','127','width=500,height=300');
				targetWin.focus();
				// here tbl value is from Java Action class  statement : assign.setAssigmentDesc("DepartmentName");
			} */
			/*function viewHistory() {
				var val		=	document.getElementById('seGroupAssignmentId').value;
				//var val		=	document.getElementById('groupId').value;
				targetWin = window.open('changeViewAssignHistory.jsp?name=Group Name&id='+val+'&tbl=se_group_assignment_tbl','127','width=500,height=300');
				targetWin.focus();
				// here tbl value is from Java Action class  statement : assign.setAssigmentDesc("DepartmentName");
			}*/
			function viewHistory(){
				 var value = document.getElementById("seGroupAssignmentId").value;
				window.open('changeHistory.jsp?name=Group Id&id='+value+'&tableName=se_group_assignment_tbl','127','width=500,height=300')
			}
			
		</script>
	</head>
	<body onload="onLoadFunction()">
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Service Entity Assignment to Group</h3>    
				</div>
				<FORM name="assignForm" id="assignForm" action="seToGroupAssignAction.do" method="post">
					<TABLE width="100%">
						<tr >
							<td align=right>Group  <span class="mandatory">*</span></td>
							<td><select id="groupId" name="groupId" class="input_field_mdropdown validate[required]">
									<option value=""></option> 
								<% 	try{
										Hashtable ht= util.getGroupList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0; String desc=""; Integer groupId=0;
										if(bean.getMasterGroupTbl() != null) {
											groupId=bean.getMasterGroupTbl().getGroupId(); 
										}
										if(listOfIds!=null){
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(groupId.equals(id)){	  %>
													<option value="<%=id%>" selected> <%=desc%></option>
											<%	} else{  %>
												  <option value="<%=id%>" > <%=desc%></option>
											<%	}
											} 
										}
									} catch(Exception ex){ex.printStackTrace();}  %>  
							</select><input type="submit" name=search value=Search id=search onclick="removeAssignValidations();set('searchServiceEntityToGroup');"/> 
							</td>
						</tr>
						<tr >
							<td width="35%" align=right>Companies  <span class="mandatory">*</span> </td>
							<% try{
									Hashtable ht= util.getServiceEntityList();
									 ArrayList listOfIds =(ArrayList)ht.get("Ids"); %>
							<td width="65%" ><select id="serviceEntity" name="serviceEntity" multiple="multiple" size="<%=listOfIds.size()%>" class="input_field_mdropdown validate[required]" >
							<% 	String id=""; String desc="";
									 for(int i=0;i<listOfIds.size();i++){
											id = listOfIds.get(i).toString();
											desc = ht.get(Integer.parseInt(id)).toString();
											if(listOfParamVec.contains(id)){ %>
											  <option value="<%=id%>" selected> <%=desc%></option>
											 <%}else{%>					   
											  <option value="<%=id%>" > <%=desc%></option>
											 <%}   	
									 }}catch(Exception ex){ex.printStackTrace();} %>
							   </select>[use Ctrl to select multiple Options]
							</td>
						</tr>
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){	%>          
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="addAssignValidations();set('updateServiceEntityToGroup');"/>
										<input type="button" value="View History" onClick="viewHistory()" />
					<%				}
								}else{		%>
									 <INPUT name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="addAssignValidations();set('saveServiceEntityToGroup');"/>
					<% 			}	  %>
								<input name="reset" type="submit" value="Reset" id="reset" onclick="removeAssignValidations();set('searchServiceEntityToGroup');"/>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" id="seGroupAssignmentId" value="<%= bean.getSeGroupAssignmentId() %>"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</TABLE>
				</FORM>
			</div>
		</div>
	</body>