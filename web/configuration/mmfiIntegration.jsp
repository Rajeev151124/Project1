<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.bean.MasterMmfiIntegrationTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.MasterMmfiIntegrationTbl" scope="page" />
	<head>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.saveForm.dispatch.value					=	target;
			}
			function addRowToPTable(){
				var mlastRow=document.getElementById('tblMmfi').rows.length-1;
				var tbl = document.getElementById('tblMmfi');
				var lastRow = tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration = lastRow-2;
				var row = tbl.insertRow(lastRow);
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
				el2.name = 'groupId' + iteration;
				el2.id = 'groupId' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el2.options.add(objOption) 
				<% try{
						Hashtable ht= util.getGroupList();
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
				el3.name = 'serviceEntityId' + iteration;
				el3.id = 'serviceEntityId' + iteration;				
				el3.className	=	"input_field_mdropdown validate[required]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el3.options.add(objOption) 
				cell3.appendChild(el3); 
				//create cell-------------------------4
				var cell4 = row.insertCell(4);
				var el4 = document.createElement('SELECT') ;
				el4.name = 'locationId' + iteration;
				el4.id = 'locationId' + iteration;				
				el4.className	=	"input_field_mdropdown validate[required]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el4.options.add(objOption) 
				//el4.onchange=function(){getDesc(this.value,'generalledger'+iteration)};
				cell4.appendChild(el4); 
				//create cell---------5
				var cell5 = row.insertCell(5);
				var el5 = document.createElement('SELECT') ;
				el5.name = 'valuationClassId' + iteration;
				el5.id = 'valuationClassId' + iteration;
				el5.className	=	"input_field_mdropdown validate[required]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el5.options.add(objOption) 
				<% try{
						Hashtable ht= util.getValuationClassList();
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						int id=0; String desc="";int compId=0;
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
				el6.name = 'movementTypeId' + iteration;
				el6.id = 'movementTypeId' + iteration;
				el6.className	=	"input_field_mdropdown validate[required]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el6.options.add(objOption) 
				<% 	try{
						Hashtable ht= util.getMovementTypeList();
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						int id=0; String desc="";int compId=0;
						if(listOfIds!=null){
							for(int i=0;i<listOfIds.size();i++){
								id = Integer.parseInt(listOfIds.get(i).toString());
								desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el6.options.add(objOption1)
				<% } }}catch(Exception ex){ex.printStackTrace();} %> 
				cell6.appendChild(el6); 
				//create cell------------------------7
				var cell7 = row.insertCell(7);
				var el7 = document.createElement('SELECT') ;
				el7.name = 'accountKeyId' + iteration;
				el7.id = 'accountKeyId' + iteration;
				el7.className	=	"input_field_mdropdown validate[required]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el7.options.add(objOption) 
				<% 	try{
						Hashtable ht= util.getAccountKeyList();
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						int id=0; String desc="";int compId=0;
						if(listOfIds!=null){
							for(int i=0;i<listOfIds.size();i++){
								id = Integer.parseInt(listOfIds.get(i).toString());
								desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el7.options.add(objOption1)
				<% } }}catch(Exception ex){ex.printStackTrace();} %> 
				cell7.appendChild(el7); 
				//create cell------------------------8
				var cell8 = row.insertCell(8);
				var el8 = document.createElement('SELECT') ;
				el8.name = 'transactionTypeId' + iteration;
				el8.id = 'transactionTypeId' + iteration;
				el8.className	=	"input_field_mdropdown validate[required]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el8.options.add(objOption) 
				<% 	try{
						Hashtable ht= util.getTransactionTypeList();
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						int id=0; String desc="";int compId=0;
						if(listOfIds!=null){
							for(int i=0;i<listOfIds.size();i++){
								id = Integer.parseInt(listOfIds.get(i).toString());
								desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el8.options.add(objOption1)
				<% } }}catch(Exception ex){ex.printStackTrace();} %> 
				cell8.appendChild(el8); 
				//create cell-------------------------9
				var cell9 = row.insertCell(9);
				var el9 = document.createElement('SELECT') ;
				el9.name = 'credit' + iteration;
				el9.id = 'credit' + iteration;
				el9.className	=	"input_field_mdropdown validate[required]";
				var objOption = document.createElement('option') ;  
				var objOption1 = document.createElement('option') ;  
				objOption.text="credit"; 
				objOption.value="credit";
				el9.options.add(objOption)
				cell9.appendChild(el9); 
				//create cell-------------------------10
				var cell10=row.insertCell(10);
				var el10= document.createElement('SELECT') ;
				el10.name = 'creditacc' + iteration;
				el10.id = 'creditacc' + iteration;
				el10.className	=	"input_field_mdropdown validate[required]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el10.options.add(objOption) 
				cell10.appendChild(el10); 
				//create cell-----------------------11
				var cell11= row.insertCell(11);
				var el11= document.createElement('SELECT') ;
				el11.name = 'debit' + iteration;
				el11.id = 'debit' + iteration;
				el11.className	=	"input_field_mdropdown validate[required]";
				var objOption = document.createElement('option') ;  
				var objOption1 = document.createElement('option') ;
				objOption.text="debit"; 
				objOption.value="debit";
				el11.options.add(objOption)
				cell11.appendChild(el11); 
				//create cell-----------------------12
				var cell12= row.insertCell(12);
				var el12= document.createElement('SELECT') ;
				el12.name = 'debitacc' + iteration;
				el12.id = 'debitacc' + iteration;
				el12.className	=	"input_field_mdropdown validate[required]";
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el12.options.add(objOption) 
				cell12.appendChild(el12); 
				el2.onchange=function(){getServiceEntityListByGroup(this.value,'serviceEntityId'+iteration)}
				el3.onchange=function(){getLocationFromServiceEntity(this.value,'locationId'+iteration)}
				el6.onchange=function(){getCreditGlAccountByServiceEntity(document.getElementById('serviceEntityId'+iteration).value,'creditacc'+iteration)}
				el7.onchange=function(){getCreditGlAccountByServiceEntity(document.getElementById('serviceEntityId'+iteration).value,'debitacc'+iteration)}   
				document.saveForm.mmfiTablelength.value=lastRow-1; 
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'MMFI Integration', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} %>
				loadValues();
			});
			
			function loadValues(){
			<%	if(request.getAttribute("formBean") !=null){ 
					bean=(MasterMmfiIntegrationTbl)request.getAttribute("formBean");%>
					$("#groupId option[value!='<%=bean.getMasterGroupTbl().getGroupId()%>']").attr("disabled","disabled");
					$("#serviceEntityId option[value!='<%=bean.getMasterServiceEntityTbl().getServiceEntityId()%>']").attr("disabled","disabled");
					$("#locationId option[value!='<%=bean.getMasterLocationTbl().getLocationId()%>']").attr("disabled","disabled");
					$("#valuationClassId option[value!='<%=bean.getMasterValuationClassTbl().getValuationClassId()%>']").attr("disabled","disabled");
					$("#movementTypeId option[value!='<%=bean.getMasterMovementTypeTbl().getMovementTypeId()%>']").attr("disabled","disabled");
					$("#accountKeyId option[value!='<%=bean.getMasterAccountKeyTbl().getAccountKeyId()%>']").attr("disabled","disabled");
					$("#transactionTypeId option[value!='<%=bean.getMasterTransactionTypesTbl().getTransactionTypeId()%>']").attr("disabled","disabled");
					$("#credit option[value='<%=bean.getCreditPostingKey()%>']").attr("selected","selected");
					$("#creditacc option[value='<%=bean.getMasterGlAccountTblByCreditGlAccountId().getGlAccountId()%>']").attr("selected","selected");
					$("#debit option[value='<%=bean.getDebitPostingKey()%>']").attr("selected","selected");
					$("#debitacc option[value='<%=bean.getMasterGlAccountTblByDebitGlAccountId().getGlAccountId()%>']").attr("selected","selected");
			<%	}
				if(request.getAttribute("buttonText")!=null){%>
					document.getElementById('btnAdd').style.display='none';
			<%	}else{%>
					addRowToPTable();
			<%	}%>	
			}	
			
			function viewHistory(){
				var value=document.getElementById('mmfiIntegrationId').value;
				window.open('changeHistory.jsp?name=MMFI Integration ID&id='+value+'&tableName=master_mmfi_integration_tbl','127','width=500,height=300')
			}
			
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>MMFI INTEGRATION</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="mmfiIntegrationAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td colspan="2">
								<div style="width:100%; height:100%; overflow:scroll; border:1px solid">    
									<table class="odd" id="tblMmfi" name="tblMmfi" border="0" width="100%">
										<tr class="hder">
										<%	if(request.getAttribute("buttonText")==null){%>
											<th>S No</th>
											<th>&nbsp;</th>
										<%}%>	
											<th>Group</th>
											<th>Service Entity</th>
											<th>Location</th>
											<th>Valuation Class</th>
											<th>Movement Type</th>
											<th>Account Key</th>        
											<th>Transaction Types</th>
											<th colspan="2">Credit Posting Key</th>      
											<th colspan="2">Debit Posting Key</th>
										</tr>
										<tr class="hder">
										<%	if(request.getAttribute("buttonText")==null){%>
											<th></th>
											<th>&nbsp;</th>
										<%}%>
											<th></th>
											<th></th>
											<th></th>
											<th></th>
											<th></th>
											<th></th>
											<th></th>
											<th>&nbsp;</th>        
											<th>Gl A/C</th>
											<th>&nbsp;</th>      
											<th>Gl A/C</th>
										</tr>
			<%							if(request.getAttribute("formBean")!=null){%>
										<input type="hidden" name="mmfiIntegrationId" id="mmfiIntegrationId" value="<%=bean.getMmfiIntegrationId()%>"/>
										<tr>
											<td>
												<select id="groupId" name="groupId" class="input_field_medium validate[required]" onchange="getServiceEntityListByGroup(this.value,'serviceEntityId')">
													<option value="">Select</option> 
									<% 				try{
														Hashtable ht= util.getGroupList();
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc=""; Integer groupId=0;
														if(bean.getMasterGroupTbl()!=null){
															groupId=bean.getMasterGroupTbl().getGroupId();
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(id==groupId){%>
																	<option value="<%=id%>" selected> <%=desc%></option>
									<%							}else{%>
																	<option value="<%=id%>" > <%=desc%></option>
													
									<%				  		} }
														}
													}catch(Exception ex){ex.printStackTrace();} %>  
												</select>
											</td>
											<td>
												<select id="serviceEntityId" name="serviceEntityId" class="input_field_medium validate[required]" onchange="getLocationFromServiceEntity(this.value,'locationId')">
													<option value="" >Select</option>
								<% 					try{
														int grId=0;
														if(bean.getMasterGroupTbl()!=null){
															grId=bean.getMasterGroupTbl().getGroupId();
														}
														Hashtable ht= util.getServiceEntityListByGroup(grId);
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";int compId=0;
														if(bean.getMasterServiceEntityTbl()!=null){
															compId=bean.getMasterServiceEntityTbl().getServiceEntityId();
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(id==compId){%>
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
												<select id="locationId" name="locationId" class="input_field_medium validate[required]" >
													<option value="" >Select</option>
								<% 					try{
														int serId=0;
														if(bean.getMasterServiceEntityTbl()!=null){
															serId=bean.getMasterServiceEntityTbl().getServiceEntityId();
														}
														Hashtable ht= util.getLocationsListByServiceEntity(serId);
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";int locId=0;
														if(bean.getMasterLocationTbl()!=null){
															locId=bean.getMasterLocationTbl().getLocationId();
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(id==locId){%>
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
												<select id="movementTypeId" name="movementTypeId" class="input_field_medium validate[required]" onchange="getCreditGlAccountByServiceEntity(document.getElementById('serviceEntityId').value,'creditacc')">
													<option value="" >Select</option>
								<% 					try{
														Hashtable ht= util.getMovementTypeList();
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";int movId=0;
														if(bean.getMasterMovementTypeTbl()!=null){
															movId=bean.getMasterMovementTypeTbl().getMovementTypeId();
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
												<select id="accountKeyId" name="accountKeyId" class="input_field_medium validate[required]" onchange="getCreditGlAccountByServiceEntity(document.getElementById('serviceEntityId').value,'debitacc')">
													<option value="" >Select</option>
								<% 					try{
														Hashtable ht= util.getAccountKeyList();
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";int ackId=0;
														if(bean.getMasterAccountKeyTbl()!=null){
															ackId=bean.getMasterAccountKeyTbl().getAccountKeyId();
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(id==ackId){%>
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
												<select id="transactionTypeId" name="transactionTypeId" class="input_field_medium validate[required]" >
													<option value="" >Select</option>
								<% 					try{
														Hashtable ht= util.getTransactionTypeList();
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";int tranId=0;
														if(bean.getMasterTransactionTypesTbl()!=null){
															tranId=bean.getMasterTransactionTypesTbl().getTransactionTypeId();
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(id==tranId){%>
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
												<select name="credit" id="credit" value="credit" class="input_field_small validate[required]"> 
													<option value="" >Select</option>
													<option value="credit">credit</option>
												</select>
											</td>        
											<td>
												<select name="creditacc" id="creditacc" name="creditacc" class="input_field_medium validate[required]"> 
													<option value="" >Select</option>
								<% 					try{
														int serId=0;
														if(bean.getMasterServiceEntityTbl()!=null){
															serId=bean.getMasterServiceEntityTbl().getServiceEntityId();
														}
														Hashtable ht= util.getCreditGlAccountByServiceEntity(serId);
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";long glId=0;
														if(bean.getMasterGlAccountTblByCreditGlAccountId()!=null){
															glId=bean.getMasterGlAccountTblByCreditGlAccountId().getGlAccountId();
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(id==glId){%>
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
												<select name="debit" id="debit"  value="debit" class="input_field_small validate[required]"> 
													<option value="" >Select</option>
													<option value="debit">debit</option>
												</select>
											</td>      
											<td>
												<select name="debitacc" id="debitacc" class="input_field_medium validate[required]"> 
													<option value="" >Select</option>
								<% 					try{
														int serId=0;
														if(bean.getMasterServiceEntityTbl()!=null){
															serId=bean.getMasterServiceEntityTbl().getServiceEntityId();
														}
														Hashtable ht= util.getCreditGlAccountByServiceEntity(serId);
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";long dglId=0;
														if(bean.getMasterGlAccountTblByDebitGlAccountId()!=null){
															dglId=bean.getMasterGlAccountTblByDebitGlAccountId().getGlAccountId();
														}
														if(listOfIds!=null){
															for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(id==dglId){%>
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
										</tr>
			<%							}%>
										<input type="hidden" id="mmfiTablelength" name="mmfiTablelength" value=""/>  
									</table>
								</div>
							</td>
						</tr>
						<tr>
							<th align="right" colspan="2">
								<input id="btnAdd" type="button" onClick="addRowToPTable();" value="Add Row" />
				<%				if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="submit" id="update" name="update" value="Update" onclick="set('updateMMFIIntegration');" />
										<input type="button" name="reset" id="reset" value="Reset" onclick="loadValues();" >
										<input type="button" value="View History" onClick="viewHistory()" >
				<%					}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('saveMMFIIntegration');" />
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