<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.CcGlAccountAssignmentTbl"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.Hashtable"%>
<% Utility ut=Utility.getInstance();%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.CcGlAccountAssignmentTbl" scope="page" />
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory() {
				var value	=	document.getElementById('costComp').value;				
				targetWin = window.open('changeViewAssignHistory.jsp?name=Cost Component&id='+value+'&tbl=cc_gl_account_assignment_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function resetAssignValidations() {
				$('#serviceEntity').removeClass('validate[required]');
				$('#glAccount').removeClass('validate[required]');
				$('#costComp').removeClass('validate[required]');
			}

			function loadValues(){
	<%  		if(request.getAttribute("formBean")!=null){
					bean=(CcGlAccountAssignmentTbl)request.getAttribute("formBean");%>
					$("#ccGlAccountAssignmentId").val('<%=bean.getCcGlAccountAssignmentId()%>');
					document.getElementById('serviceEntity').disabled=true;
					document.getElementById('glAccount').disabled=true;
					$('#serviceEntityId').val('<%=bean.getMasterServiceEntityTbl().getServiceEntityId()%>');					
					$('#glAccountId').val('<%=bean.getMasterGlAccountTbl().getGlAccountId()%>');
					$("select[name='serviceEntity'] option[value='<%=bean.getMasterServiceEntityTbl().getServiceEntityId()%>']").attr("selected", true);
					$("select[name='glAccount'] option[value='<%=bean.getMasterGlAccountTbl().getGlAccountId()%>']").attr("selected", true);
					$("select[name='costComp'] option[value='<%=bean.getMasterCostComponentTbl().getCostComponentId()%>']").attr("selected", true);
	<%			} %>
			}
			
			$(document).ready(function(){
				$('#saveForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
	<%			String msg="";
				if(request.getAttribute("message")!=null){
					msg=request.getAttribute("message").toString();
				}
				if(!msg.equals("")){%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'ASSIGN COST COMPONENT TO GL ACCOUNT', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
	<%			}	%>
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign GL Account</h3>    
				</div>
				<form name="saveForm" id="saveForm"  method="post" action="assign.do">
					<table width="100%">					
						<tr>
							<td width="50%" align=right>Service Entity <span class="mandatory">*</span></td>
							<td>
								<select id="serviceEntity" name="serviceEntity" class="input_field_mdropdown validate[required]"  onChange="getGLAccountByServiceEntity(this.value,'glAccount')">
								<option  value=""></option>>		
			<% 					try{
									Hashtable ht=ut.getServiceEntityList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int serviceEntityId=0;
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(bean.getMasterServiceEntityTbl()!=null){
											serviceEntityId=bean.getMasterServiceEntityTbl().getServiceEntityId();
										}
										if(serviceEntityId==id){%>
											<option selected value="<%=id%>" > <%=desc%></option>
			<%							}else{%>
											<option value="<%=id%>" > <%=desc%></option>
			<%							}
									}
								}catch(Exception ex){ex.printStackTrace();} %>	
								</select>
							</td>
						</tr>
						<tr>
							<td align=right>GL Account <span class="mandatory">*</span></td>
							<td><select id="glAccount" name="glAccount" class="input_field_mdropdown validate[required]">
								<option  value=""></option>>		
			<%					 try{
									Hashtable ht=ut.getGLAccountList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";long glAccId=0L;
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(bean.getMasterGlAccountTbl()!=null){
											glAccId=bean.getMasterGlAccountTbl().getGlAccountId();
										}
										if(glAccId==id){%>
											<option selected value="<%=id%>" > <%=desc%></option>
			<%							}else{%>
											<option value="<%=id%>" > <%=desc%></option>
			<%							}
				 
									}
								}catch(Exception ex){ex.printStackTrace();} %>	
								</select>
							</td>
						</tr> 
						<tr>
							<td align=right>Cost Component <span class="mandatory">*</span></td>
							<td ><select id="costComp" name="costComp" class="input_field_mdropdown validate[required]">
								<option  value=""></option>>	
			<% 					try{
									Hashtable ht= ut.getCostComponentList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int ccompId=0;
									for(int i=0;i<listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(bean.getMasterCostComponentTbl()!=null){
											ccompId=bean.getMasterCostComponentTbl().getCostComponentId();
										}
										if(ccompId==id){%>
											<option selected value="<%=id%>" > <%=desc%></option>
			<%							}else{%>
											<option value="<%=id%>" > <%=desc%></option>
			<%							}
									}
								}catch(Exception ex){ex.printStackTrace();} %>	
								</select>
							</td>
						</tr> 
						<tr>
							<th class="tblFooters" align="right" colSpan="2">							
			<%				if(request.getAttribute("buttonText")!=null){	
								if(request.getAttribute("buttonText").equals("update")){%>
									<!--<input type="button" value="View History" onClick="viewHistory()">-->
									<input name="update" type="submit" value="Update" id="update" onclick="set('updateCostCompToGLAccAssign');"/>
									<input name="reset" type="button" value="Reset" id="reset" onclick="loadValues();"/>
			<%					}
							}else{%>
								<input name="save" type="submit" id="save" value="Save" onclick="set('saveCostCompToGLAccAssign');"/>
								<input name="reset" type="submit" value="Reset" id="reset" onclick="resetAssignValidations();set('reset');"/>
			<% 				}  %>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="ccGlAccountAssignmentId" id="ccGlAccountAssignmentId"/>
								<input type="hidden" name="serviceEntityId" id="serviceEntityId"/>
								<input type="hidden" name="glAccountId" id="glAccountId"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>			
				</form>
			</div>
		</div>
	</body>