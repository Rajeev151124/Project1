<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.AssignCostComponentValuationClassTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<%  TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);	%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.AssignCostComponentValuationClassTbl" scope="page" />
	<head>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value					=	target;
			}
			
			function getValGlvalue(value1,val2){
				if(val2=="update"){
					document.getElementById('valGlAcCode').value = value1;
				}else{
					document.getElementById('valGlAcCode'+val2).value = value1;
				}
			}
			
			function getCostGlvalue(value1,val2){
				if(val2=="update"){
					document.getElementById('costGlAcCode').value = value1;
				}else{
					document.getElementById('costGlAcCode'+val2).value = value1;
				}
			}
			
			function addRowToPTable(){
				var mlastRow=document.getElementById('cctoValTbl').rows.length-1;
				var tbl = document.getElementById('cctoValTbl');
				var lastRow = tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration = lastRow-1;
				var row = tbl.insertRow(lastRow);
				//alert(iteration);
				//create cell0 for index------0
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode(iteration+1);
				cell0.appendChild(textNode);
				//create cell--------------------1 
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('input');
				el1.type = 'checkbox';
				el1.name = 'txtRow' + iteration;
				el1.id = 'txtRow' + iteration;
				el1.className	=	"validate[minCheckbox[1]] checkbox";
				el1.value=iteration;
				cell1.appendChild(el1);
				//create cell------------------------2
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('SELECT') ;
				el2.className	=	"input_field_mdropdown validate[required]";
				el2.name = 'valuationClassId' + iteration;
				el2.id = 'valuationClassId' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el2.options.add(objOption) 
				<% try{
						Hashtable ht= util.getValuationClassList();
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						Integer id=0; String desc=""; Integer groupId=0;
						if(listOfIds!=null){
							for(int i=0;i<listOfIds.size();i++){
								id = Integer.parseInt(listOfIds.get(i).toString());
								desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el2.options.add(objOption1)
				<% } }}catch(Exception ex){ex.printStackTrace();} %> 
				cell2.appendChild(el2); 
				//create cell-------------------------3
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('SELECT') ;
				el3.name = 'valGlAcId' + iteration;
				el3.id = 'valGlAcId' + iteration;
				el3.className	=	"input_field_mdropdown validate[required]";	
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				objOption.rel="";
				el3.options.add(objOption) 
				<% try{
						Hashtable ht= util.getValuationGlAccount();
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						Integer id=0; String desc=""; 
						if(listOfIds!=null){
							for(int i=0;i<listOfIds.size();i++){
								id = Integer.parseInt(listOfIds.get(i).toString());
								desc = ht.get(id).toString();
								String code[]=desc.split(":");%>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=code[1]%>";
				//objOption1.setAttribute('rel','<%=code[0]%>');
				objOption1.value="<%=id%>";
				el3.options.add(objOption1)
				 el3.onchange=function(){getValGlvalue('<%=code[0]%>',iteration)} 
				<% } }}catch(Exception ex){ex.printStackTrace();} %> 
				cell3.appendChild(el3); 
				//create cell-------------------------4
				var cell4 = row.insertCell(4);
				var el4 = document.createElement('input');
				el4.type = 'text';
				el4.name = 'valGlAcCode' + iteration;
				el4.id = 'valGlAcCode' + iteration;
				el4.className	=	'input_field_medium';
				//  el4.onchange=function(){getIdvalue(el4.value,iteration)} 
				cell4.appendChild(el4); 
				//create cell---------5
				var cell5 = row.insertCell(5);
				var el5 = document.createElement('SELECT') ;
				el5.name = 'costCompId' + iteration;
				el5.id = 'costCompId' + iteration;
				el5.className	=	"input_field_mdropdown validate[required]";	
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el5.options.add(objOption) 
				<% try{
						Hashtable ht= util.getCostComponentList();
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						int id=0; String desc="";
						if(listOfIds!=null){
							for(int i=0;i<listOfIds.size();i++){
								id = Integer.parseInt(listOfIds.get(i).toString());
								desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el5.options.add(objOption1)
				<% } }}catch(Exception ex){ex.printStackTrace();} %> 
				cell5.appendChild(el5); 
				//create cell------------------------6
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('SELECT') ;
				el6.name = 'costGlAcId' + iteration;
				el6.id = 'costGlAcId' + iteration;			
				el6.className	=	"input_field_mdropdown validate[required]";	
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el6.options.add(objOption) 
				cell6.appendChild(el6); 
				//create cell------------------------7
				var cell7 = row.insertCell(7);
				var el7 = document.createElement('input');
				el7.type = 'text';
				el7.name = 'costGlAcCode' + iteration;
				el7.id = 'costGlAcCode' + iteration;
				el7.className	=	'input_field_medium';
				cell7.appendChild(el7);
				el5.onchange=function(){getGlAccountsFromCostComponent(this.value,'costGlAcId'+iteration)}
				el6.onchange=function(){getCostGlvalue(document.getElementById('costGlAcId'+iteration).options[document.getElementById('costGlAcId'+iteration).selectedIndex].label,iteration)} 
				document.saveForm.acDtTablelength.value=lastRow; 
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Account Determination', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} %>
				loadValues();
			});
			
			function loadValues() {
			<%	if(request.getAttribute("formBean") !=null){ 
					bean=(AssignCostComponentValuationClassTbl)request.getAttribute("formBean");%>
					$("select[name='valuationClassId'] option[value='<%=bean.getMasterValuationClassTbl().getValuationClassId()%>']").attr("selected", true);
					$("select[name='valGlAcId'] option[value='<%=bean.getMasterGlAccountTblByValuationGlAccountId().getGlAccountId()%>']").attr("selected", true);
					$("#valGlAcCode").val('<%=bean.getMasterGlAccountTblByValuationGlAccountId().getGlAccountCode()%>') ;
					$("select[name='costCompId'] option[value='<%=bean.getMasterCostComponentTbl().getCostComponentId()%>']").attr("selected", true);
					$("select[name='costGlAcId'] option[value='<%=bean.getMasterGlAccountTblByCostComponentGlAccountId().getGlAccountId()%>']").attr("selected", true);
					$("#costGlAcCode").val('<%=bean.getMasterGlAccountTblByCostComponentGlAccountId().getGlAccountCode()%>') ;
			<%	}
				if(request.getAttribute("buttonText")!=null){%>
					document.getElementById('btnAdd').style.display='none';
			<%	}else{%>
					addRowToPTable();
			<%	}%>	
			}
			
			function viewHistory(){
				var value=document.getElementById('assignCostComponentValuationId').value;;
				window.open('changeHistory.jsp?name=Cost Component to Valuation Class&id='+value+'&tableName=assign_cost_component_valuation_class_tbl','127','width=500,height=300')
			}
			
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>COST COMPONENT TO VALUATION CLASS</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="costCompToValClassAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td colspan="2">
								<div style="width:100%; height:150px; overflow:scroll; border:1px solid">    
									<table class="odd" id="cctoValTbl" name="cctoValTbl" border="0" width="100%">
										<tr class="hder">
										<%	if(request.getAttribute("buttonText")==null){%>
											<th>S No</th>
											<th>&nbsp;</th>
										<%}%>	
											<th>Valuation Class</th>
											<th>GL Account Description</th>
											<th>GL Account Code</th>
											<th>Cost Component</th>
											<th>GL Account Description</th>
											<th>GL Account Code</th>
										</tr>
			<%							if(request.getAttribute("formBean")!=null){%>
										<input type="hidden" name="assignCostComponentValuationId" id="assignCostComponentValuationId" value="<%=bean.getAssignCostComponentValuationId()%>"/>
										<tr>
											<td>
												<select id="valuationClassId" name="valuationClassId" class="input_field_medium validate[required]" >
													<option value="" >Select</option>
								<% 					try{
														Hashtable ht= util.getValuationClassList();
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";int valId=0;
														if(bean.getMasterValuationClassTbl()!=null){
															valId=bean.getMasterValuationClassTbl().getValuationClassId();
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(id==valId){%>
																	<option value="<%=id%>" selected> <%=desc%></option>
									<%							}else{%>
																	<option value="<%=id%>" > <%=desc%></option>
								<%							} }
														}
													}catch(Exception ex){
														ex.printStackTrace();
													}		%>
												</select>
											</td>
											<td>
												<select name="valGlAcId" id="valGlAcId"  class="input_field_medium validate[required]" onChange="getValGlvalue(document.getElementById('valGlAcId').options[document.getElementById('valGlAcId').selectedIndex].label,'update');"> 
													<option value="" >Select</option>
								<% 					try{
														Hashtable ht= util.getValuationGlAccount();
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";long glId=0;
														if(bean.getMasterGlAccountTblByValuationGlAccountId()!=null){
															glId=bean.getMasterGlAccountTblByValuationGlAccountId().getGlAccountId();
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																String code[]=desc.split(":");
																if(id==glId){%>
																	<option value="<%=id%>" label="<%=code[0]%>" selected> <%=code[1]%></option>
									<%							}else{%>
																	<option value="<%=id%>" label="<%=code[0]%>"> <%=code[1]%></option>
								<%								}
															}
														}
													}catch(Exception ex){
														ex.printStackTrace();
													}		%>
												</select>
											</td>
											<td>
											<%	String glCode="";
												if(bean.getMasterGlAccountTblByValuationGlAccountId()!=null){
													glCode=bean.getMasterGlAccountTblByValuationGlAccountId().getGlAccountCode();
												}%>
												<input type="text" name="valGlAcCode" id="valGlAcCode" readonly value="<%=glCode%>" class="input_field_medium"/>
											</td>
											<td>
												<select id="costCompId" name="costCompId" class="input_field_medium validate[required]" onChange="getGlAccountsFromCostComponent(this.value,'costGlAcId')">
													<option value="" >Select</option>
								<% 					try{
														Hashtable ht= util.getCostComponentList();
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";int movId=0;
														if(bean.getMasterCostComponentTbl()!=null){
															movId=bean.getMasterCostComponentTbl().getCostComponentId();
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(id==movId){%>
																	<option value="<%=id%>" selected> <%=desc%></option>
									<%							}else{%>
																	<option value="<%=id%>" > <%=desc%></option>
								<%							} } 
														}
													}catch(Exception ex){
														ex.printStackTrace();
													}		%>
												</select>
											</td>
											<td>
												<select name="costGlAcId" id="costGlAcId"  class="input_field_medium validate[required]" onChange="getCostGlvalue(document.getElementById('costGlAcId').options[document.getElementById('costGlAcId').selectedIndex].label,'update');"> 
													<option value="" >Select</option>														
								<%						try{
														Hashtable ht= util.getCostComponentCreditGlAccount();
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";long glId=0;
														if(bean.getMasterGlAccountTblByCostComponentGlAccountId()!=null){
															glId=bean.getMasterGlAccountTblByCostComponentGlAccountId().getGlAccountId();
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																String code[]=desc.split(":");
																if(id==glId){%>
																	<option value="<%=id%>" label="<%=code[0]%>" selected> <%=code[1]%></option>
									<%							}else{%>
																	<option value="<%=id%>" label="<%=code[0]%>"> <%=code[1]%></option>
								<%								}
															}
														}
													}catch(Exception ex){
														ex.printStackTrace();
													}		%>													
												</select>
											</td>
											<td>
											<%	String cglCode="";
												if(bean.getMasterGlAccountTblByCostComponentGlAccountId()!=null){
													cglCode=bean.getMasterGlAccountTblByCostComponentGlAccountId().getGlAccountCode();
												}%>
												<input type="text" name="costGlAcCode" id="costGlAcCode" readonly value="<%=cglCode%>" class="input_field_medium"/>
											</td>
										</tr>
			<%							}%>
										<input type="hidden" id="acDtTablelength" name="acDtTablelength" value=""/>  
									</table>
								</div>
							</td>
						</tr>
						<tr>
							<th align="right" colspan="2">
								<input id="btnAdd" type="button" onClick="addRowToPTable();" value="Add Row" />
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateCostToValAssign');" />
										<input type="button" name="reset" id="reset" value="Reset" onclick="loadValues();" />
										<input type="button" value="View History" onClick="viewHistory()" />
				<%					}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('saveCostToValAssign');" />
									<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#saveForm').validationEngine('hide');" >
				<% 				}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>