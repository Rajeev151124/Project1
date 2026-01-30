<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.MovementTypeAssignmentTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MovementTypeAssignmentTbl" scope="page" />
	<head>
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
                                }, 3000)
				document.movementType.dispatch.value=target;
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>	
			function viewHistory() {
				var value=document.getElementById('movementID').value;
				targetWin = window.open('changeViewAssignHistory.jsp?name=Movement Type Code&id='+value+'&tbl=movementType','127','width=500,height=300')
				targetWin.focus();
			}
			
			function resetAssignValidations() {
				$('#serviceEntity').removeClass('validate[required]');
				$('#accountKey').removeClass('validate[required]');
				$('#movementID').removeClass('validate[required]');
			}
			
			$(document).ready(function() {
			 	$("#movementType").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
		    <%	String locStatus = "";
				if(request.getAttribute("message")!=null){
					locStatus =(String)request.getAttribute("message"); 
				} if(!locStatus.equals("")) {%>
					jQuery.blockUI( { 
										theme:     true, 
										title:    'MOVEMENT TYPE ASSIGN', 
										message:  '<%=locStatus%>', 
										timeout:   2000 
									});
		     <%		} %>
				loadValues();
			});
			
			function loadValues(){
			   <%	int tempserviceEntity	=	0;
			        if(request.getAttribute("FormBean")!=null){
						bean =(MovementTypeAssignmentTbl)request.getAttribute("FormBean");
						if(bean.getMasterAccountKeyTbl()!=null && bean.getMasterAccountKeyTbl().getAccountKeyId()!=null){ %>
							document.getElementById("accountKey").value ='<%=bean.getMasterAccountKeyTbl().getAccountKeyId()%>';
					<%  }if(bean.getMasterMovementTypeTbl()!=null && bean.getMasterMovementTypeTbl().getMovementTypeId()!=null){ %>
							document.getElementById("movementID").value ='<%=bean.getMasterMovementTypeTbl().getMovementTypeId()%>';
					<%  }if(bean.getMasterServiceEntityTbl()!=null){
							tempserviceEntity =bean.getMasterServiceEntityTbl().getServiceEntityId();	%>
							document.getElementById("serviceEntity").disabled=true;
							document.getElementById("movementTypeAssignmentId").value  ='<%=bean.getMovementTypeAssignmentId()%>';
					<%	}	 %>			
						 document.getElementById("tempServiceEntity").value='<%=tempserviceEntity%>';
			<%		}%>
	        }
			
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Assign Movement Type</h3>    
				</div>
				<FORM name="movementType" id="movementType" action="MovementTypeAssignAction.do" method="post">
					<TABLE width="100%">
						<TR >
							  <TD align=right>Service Entity <span class="mandatory">*</span></TD>
							  <TD><select id="serviceEntity" name="serviceEntity" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
							   <option value="">select</option>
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
											if(serviceEntityID.equals(id))	{  %>
												<option selected value="<%=id%>"> <%=desc%></option>
					<%						} else { %>
												<option value="<%=id%>" > <%=desc%></option>
					<%						}
										}
									}
								}catch(Exception ex){ex.printStackTrace();} %>	
							</select></TD> 
						</TR>
						<TR >
							<TD align=right><span class="odd">Account Key</span><span class="mandatory"> *</span></TD>
							 <TD ><select id="accountKey" name="accountKey" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
							  <option value="">Select</option>
								<% try{
										Hashtable ht= util.getAccountKeyList();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										Integer id=0; String desc="";Integer accountKeyId=0;
										if(listOfIds!=null){
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(bean.getMasterAccountKeyTbl()!=null){
													  accountKeyId=bean.getMasterAccountKeyTbl().getAccountKeyId();
												} if(accountKeyId.equals(id)){  %>
													<option selected value="<%=id%>"> <%=desc%></option>
								<%				} else {	%>
													<option value="<%=id%>" > <%=desc%></option>
								<%				}
											}
										}
									} catch(Exception ex){ex.printStackTrace();} %>	
								</select>
							</TD>
						</TR>
						<TR >
							<TD width="50%" align=right>Movement Type Description<span class="mandatory">*</span></TD>
							<TD><select id="movementID" name="movementID" style="text-transform:uppercase" class="input_field_mdropdown validate[required]">
							<option value="">Select</option>
							<% try{
									Hashtable ht= util.getMovementTypeList();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									Integer id=0; String desc="";Integer movementID=0;
									if(listOfIds!=null){
										for(int i=0;i<listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();
											if(bean.getMasterMovementTypeTbl()!=null){
												  movementID=bean. getMasterMovementTypeTbl().getMovementTypeId();
											}if(movementID.equals(id)) {  %>
												<option selected value="<%=id%>"> <%=desc%></option>
							<%				} else {%>
												<option value="<%=id%>" > <%=desc%></option>
							<%				}
										}
									}
								} catch(Exception ex){ex.printStackTrace();} %>	
							</select></TD>
						</TR> 
						 <input type="hidden" name="dispatch" id="dispatch"/>
						 <input type="hidden" name="tempServiceEntity" id="tempServiceEntity"/> 
						 <input type="hidden" name="movementTypeAssignmentId" id="movementTypeAssignmentId"/> 
						<TR>
							<TH class=tblFooters align=right colSpan=2>
					<%			if(request.getAttribute("buttonText")!=null){	
									if(request.getAttribute("buttonText").equals("update")){	%>
										<INPUT type="button" value="View History" onClick="viewHistory()">
										<input name="update" type="submit" value="Update" id="update" class="addPointerEvents" onclick="set('updateMovementTypeAssign');"/>
					                    <input name="reset" type="button" value="Reset" id="reset" onclick="loadValues();set('reset');"/>
					<%				}
								} else { %>
									<INPUT name="save" type="submit" id="save" value="Save" class="addPointerEvents" onclick="set('saveMovementTypeAssign');"/>
					<% 			}  %>
								<!-- <input name="reset" type="submit" value="Reset" id="reset" onclick="resetAssignValidations();set('reset');"/>-->
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</TH>
						</TR>
					</TABLE>			  
				</FORM>
			</div>
		</div>
	</body>