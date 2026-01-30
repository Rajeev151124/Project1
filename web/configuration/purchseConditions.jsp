<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.ConditionRecordsPurchaseTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
<jsp:useBean id="form" class="com.cgsl.neura.bean.ConditionRecordsPurchaseTbl" scope="page" />
	<head>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		
			function set(target) {
				document.saveForm.dispatch.value	=	target;	
			}
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function viewHistory() {
				var value		=	document.getElementById('payerPlanId').value;
				targetWin = window.open('changeViewHistory.jsp?name=Payer Plan Id&id='+value+'&tbl=condition_records_purchase_tbl','127','width=500,height=300');
				targetWin.focus();
			}
			
			function addConditionRows(val) {
				if(document.getElementById("pricingTypeId").value == "") {
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Condition Records Purchase', 
			            message:  'select Pricing Type', 
			            timeout:   2000 
			        });
					return false;
				}
				var tbl 		= 	document.getElementById('priceTbl');
				var lastRow	 	= 	tbl.rows.length-1;
				var iteration	= 	lastRow;
				var row 		= 	tbl.insertRow(lastRow+1);
				var cell0 		= 	row.insertCell(0);
				var sno 		= 	iteration;
				var textNode	= 	document.createTextNode(sno);
				var el0    		= 	document.createElement("input");	
				el0.type		=	"hidden";
				el0.id    	 	= 	'conditionRecordsPurchaseId' + iteration;
				el0.name   		= 	'conditionRecordsPurchaseId' + iteration;									
				cell0.appendChild(el0);
				cell0.appendChild(textNode);
				var cell1 		= 	row.insertCell(1);
				var el1	 		= 	document.createElement('SELECT');
				el1.name 		= 	'conditionTypesId' + iteration;
				el1.id 			= 	'conditionTypesId' + iteration;
				el1.className	=	'input_field_mdropdown';
				var objOption	=	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"Select";
				el1.options.add(objOption);
			<% 	try {
					Hashtable ht		=	util.getConditionTypeList();
					ArrayList listOfIds =	(ArrayList)ht.get("Ids");
					Integer id			=	0;
					String desc			=	"";
					for(int i=0;i<listOfIds.size();i++) {
						id 				= 	Integer.parseInt(listOfIds.get(i).toString());
						desc 			= 	ht.get(id).toString();	  %>
						var objOption1 	= 	document.createElement('option') ;
						objOption1.text	=	"<%=desc%>"; 
						objOption1.value=	"<%=id%>";
						el1.options.add(objOption1) 
			<% 		}
				} catch (Exception e) {
					e.printStackTrace();
				} 	%>
				cell1.appendChild( el1); 
				var cell2 		= 	row.insertCell(2);
				var el2 		= 	document.createElement('input');
				el2.type		= 	'text';
				el2.name 		= 	'from' + iteration;
				el2.id 			= 	'from' + iteration;
				el2.value		=	0;
				el2.className	=	'input_field_small';
				cell2.appendChild(el2);
				var cell3 		=	row.insertCell(3);
				var el3 		= 	document.createElement('input');
				el3.type 		= 	'text';
				el3.name 		= 	'to' + iteration;
				el3.id 			= 	'to' + iteration;
				el3.value		=	0;
				el3.className	=	'input_field_small';
				cell3.appendChild(el3);
				if(val == 'save') {	
					getConditionTypes(document.getElementById("pricingTypeId").value,'conditionTypesId' + iteration);
				}	
				document.saveForm.purchaseTblLength.value	=	iteration;
			}
			
			function deleteRow() {
				while(document.getElementById("purchaseTblLength").value > 1) {
					var tbl			=	document.getElementById("priceTbl");
					tbl.deleteRow(3); 	// deleting table row 4
					var count 	= 	parseInt(document.getElementById("purchaseTblLength").value);
					count 		=	parseInt(count) - 1;
					document.getElementById("purchaseTblLength").value 	= 	count;
				}	
			}
			
			function loadValues() {
			<%	int conditionTypeId 			= 	0;
				int conditionTypeId1			=	0;
				if(request.getAttribute("purchaseConditionList") != null) {
					ArrayList priceList			= 	(ArrayList)request.getAttribute("purchaseConditionList");
					Iterator itr				=	priceList.iterator();
					int i 						= 	1;
					while(itr.hasNext()) {
						form					=	(ConditionRecordsPurchaseTbl)itr.next();
						if(i==1) { 
							conditionTypeId		=	form.getMasterConditionTypesTbl().getConditionTypesId(); %>
							document.getElementById("from1").value			=	'<%=form.getCFrom()%>';
							document.getElementById("to1").value			=	'<%=form.getCTo()%>';
							document.getElementById("conditionRecordsPurchaseId1").value		=	'<%=form.getConditionRecordsPurchaseId()%>';
							$("select[name='conditionTypesId1'] option[value='<%=conditionTypeId%>']").attr("selected", true);
			<%			} else {	
							conditionTypeId1	=	form.getMasterConditionTypesTbl().getConditionTypesId(); %>
							addConditionRows('update');
							document.getElementById("conditionRecordsPurchaseId<%=i%>").value=	'<%=form.getConditionRecordsPurchaseId()%>';
							document.getElementById("from<%=i%>").value		=	'<%=form.getCFrom()%>';
							document.getElementById("to<%=i%>").value		=	'<%=form.getCTo()%>';
							// condition Types selecting
							var obj 			= 	document.getElementById("conditionTypesId<%=i%>");
							for(var i=0;i< obj.options.length;i++) {
								if(obj.options[i].value == '<%=conditionTypeId1%>') {
									obj.options[i].selected 				= 	true;
								}
							}		
			<%			}
						i++;
					}
				}	%>
			}
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%	if(request.getAttribute("status") != null) {
					String status 				=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Condition Records service', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	}  %>
				loadValues();
			});
			
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Condition Records(Purchase) & Calculation Rules</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="purchaseConditionsAction.do" method="post">			
					<table width="100%">
						<tr>
							<td align="right">Pricing Type <span class="mandatory">*</span></td>
							<td align="left">
								<select id="pricingTypeId" name="pricingTypeId" class="input_field_mdropdown validate[required]" onchange="getPricingProcedure(this.value,'payerPlanId'); getConditionTypes(this.value,'conditionTypesId1');">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	util.getPurchasesPricingTypeList();
										ArrayList listOfIds =	(ArrayList) ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										int pricingTypeId 	= 	0;											
										if(form.getMasterPricingTypeTbl() != null) {
											pricingTypeId	=	form.getMasterPricingTypeTbl().getPricingTypeId(); 
										} 
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(pricingTypeId == id) {  %>
													<option value="<%=id%>" selected="selected"> <%=desc%></option>
					<%							} else {  %>
													<option value="<%=id%>" > <%=desc%></option>
					<%							}
											} 
										}
									} catch (Exception e) {
										e.printStackTrace();
									}	%>
							</select></td>
						</tr>
						<tr>
							<td align="right">Pricing Procedure <span class="mandatory">*</span></td>
							<td align="left">
								<select id="payerPlanId" name="payerPlanId" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
					<% 				try {
										Hashtable ht		= 	null;
										ArrayList listOfIds = 	null;
										int pricingTypeId 	= 	0;
										if(form.getMasterPricingTypeTbl() != null) {
											pricingTypeId	=	form.getMasterPricingTypeTbl().getPricingTypeId(); 
											ht				=	util.getPayerPlansByPricingType(pricingTypeId);
											listOfIds 		=	(ArrayList)ht.get("Ids");
										}
										Integer id			=	0; 
										String desc			=	"";
										int payerPlanId		=	0;
										if(form.getMasterPayerPlanTbl() != null) {
											payerPlanId		=	form.getMasterPayerPlanTbl().getPayerPlanId(); 
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();
												if(id == payerPlanId) {   %>
													<option value="<%=id%>" selected><%=desc%></option>
					<%							} else {   			%>
													<option value="<%=id%>"><%=desc%></option>
					<%					  		}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									}	%>
								</select>
							</td>
						</tr>
						<tr>
							<td colspan="2">
								<table width="100%" id="priceTbl" border="0">
									<tr align="left"><td colspan="8"  align="left"><fieldset class="step"><legend>Calculation Rules</legend></fieldset></td></tr>
									<tr class="hder">
										<th width="7%" align="center">Step</th>
										<th width="18%" align="center">Condition Types</th>
										<th width="11%" align="center">From</th>
										<th width="11%" align="center">To</th>
									</tr>		 
									<tr>
										<td>1</td>
										<td>
											<select name="conditionTypesId1" id="conditionTypesId1" class="input_field_mdropdown validate[required]" >
												<option value="">Select</option>
					<% 							try {
													Hashtable ht		= 	null;
													ArrayList listOfIds = 	null;
													int pricingTypeId 	= 	0;
													if(form.getMasterPricingTypeTbl() != null) {
														pricingTypeId	=	form.getMasterPricingTypeTbl().getPricingTypeId(); 
														ht				=	util.getConditionTypesByPricingType(pricingTypeId);
														listOfIds 		=	(ArrayList)ht.get("Ids");
													}
													Integer id			=	0; 
													String desc			=	"";
													if(listOfIds != null) {
														for(int i=0;i<listOfIds.size();i++) {
															id 			= 	Integer.parseInt(listOfIds.get(i).toString());
															desc 		= 	ht.get(id).toString();
															if(id == conditionTypeId) {   %>
																<option value="<%=id%>" selected><%=desc%></option>
					<%										} else {   			%>
																<option value="<%=id%>"><%=desc%></option>
					<%					  					}
														}
													}
												} catch(Exception ex) {
													ex.printStackTrace();
												}	%>							
											</select>
										</td>
										<td><input type="text" class="input_field_small validate[required]" id="from1" name="from1" value="0"/></td>
										<td><input type="text" class="input_field_small validate[required]" id="to1" name="to1" value="0"/></td>
									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="2" align="right">
								<input type="button" name="add" value="Add" onclick="addConditionRows('save');"/>
							</td>
						</tr>									
						<tr>
							<th class="tblFooters" align="right" colspan="2">
					<%			if(request.getAttribute("buttonText") != null) {	
									if(request.getAttribute("buttonText").equals("update")) {	%>
										<input type="button" value="View History" onclick="viewHistory()">
										<input type="submit" id="update" name="update" value="Update" onclick="set('updatePurchaseConditions')" />
										<input type="button" id="reset" name="reset" value="Reset" onclick="deleteRow();loadValues();"/>
					<%				}
								} else {	%>
									<input type="submit" id="save" name="save" value="Save" onclick="set('savePurchaseConditions');" />
									<input type="reset" id="reset" name="reset" value="Reset" onclick="deleteRow();$('#saveForm').validationEngine('hideAll');"/>
					<% 			}  	%>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="purchaseTblLength" name="purchaseTblLength" value="1"/>
								<input type="hidden" id="conditionRecordsPurchaseId1" name="conditionRecordsPurchaseId1"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>