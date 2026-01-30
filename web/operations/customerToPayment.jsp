<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.HashMap"%>
<% Utility util	=	Utility.getInstance();%>

<html>
	<head>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Customer Payment ::..</title>
		<script  type="text/javascript" src="js/ajax.js"></script>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			$(function(){
				$(function() {
				  $('#docDate').datepicker({ 
					 	//minDate: 0,
						dateFormat: 'dd/mm/yy',
						
				   });
				   $('#postDate').datepicker({ 
						//minDate: 0,
						dateFormat: 'dd/mm/yy',
				   });
				   $('#valDate').datepicker({ 
						minDate: 0,
						dateFormat: 'dd/mm/yy',
				   });
				   $('#documentDateFrom').datepicker({ 
						//minDate: 0,
						dateFormat: 'dd/mm/yy',
				   });
				   $('#documentDateTo').datepicker({ 
						//minDate: 0,
						dateFormat: 'dd/mm/yy',
				   });
				});
			})
			function displayScreen(val){
				if(val=="first"){
					document.getElementById('first').style.display="inline";
					document.getElementById('second').style.display="none";
					document.getElementById('third').style.display="none";
				}
				if(val=="second"){
					if(document.getElementById('docDate').value==""){
						alert("Enter Document Date");
						return false;
					}
					if(document.getElementById('serviceEntityId').value==""){
						alert("Select Service Entity");
						return false;
					}
					if(document.getElementById('transactionTypeID').value==""){
						alert("Select Transaction Type");
						return false;
					}
					if(document.getElementById('postDate').value==""){
						alert("Enter Posting Date");
						return false;
					}
					if(document.getElementById('currencyId').value==""){
						alert("Select Currency");
						return false;
					}
					if(document.getElementById('bankAmount').value==""){
						alert("Enter Amount");
						return false;
					}
					if(document.getElementById('bankAccount').value==""){
						alert("Select Bank Account");
						return false;
					}
					/*if(document.getElementById('costCenter').value==""){
						alert("Select Cost Center");
						return false;
					}*/
					if(document.getElementById('customerAccount').value==""){
						alert("Select Vendor Account");
						return false;
					}
					document.getElementById('first').style.display="none";
					var a=parseInt(document.getElementById('postDetailTableLen').value); 
					if(a==0) {
						var from="";
						var to="";
						var detail="";
						if(document.getElementById('searchAmountFrom').value!="" && document.getElementById('searchAmountTo').value!=""){
							from=document.getElementById('searchAmountFrom').value;
							to=document.getElementById('searchAmountTo').value;
							detail='Amount';
						}
						if(document.getElementById('documentNumberFrom').value!="" && document.getElementById('documentNumberTo').value!=""){
							from=document.getElementById('documentNumberFrom').value;
							to=document.getElementById('documentNumberTo').value;
							detail='DocumentNumber';
						}
						if(document.getElementById('documentDateFrom').value!="" && document.getElementById('documentDateTo').value!=""){
							from=document.getElementById('documentDateFrom').value;
							to=document.getElementById('documentDateTo').value;
							detail='DocumentDate';
						}
						//alert("******"+document.getElementById('specialGlInd').value);
						getCustomerProcessItems(document.getElementById('customerAccount').value,from,to,detail,document.getElementById('specialGlInd').value);	
					}
					document.getElementById('second').style.display="inline";
					document.getElementById('third').style.display="none";
					document.getElementById('amountEntered').value=parseInt(document.getElementById('bankAmount').value)+parseInt(document.getElementById('bankCharges').value);
					document.getElementById('amountNotAssigned').value=parseInt(document.getElementById('bankAmount').value)+parseInt(document.getElementById('bankCharges').value)-parseInt(document.getElementById('amountAssigned').value);
					if(document.getElementById('searchAmountFrom').value=="" && document.getElementById('searchAmountTo').value!=""){
						alert("Enter From Amount also");
						return false;
					}
					if(document.getElementById('searchAmountFrom').value!="" && document.getElementById('searchAmountTo').value==""){
						alert("Enter To Amount also");
						return false;
					}
					if(document.getElementById('documentNumberFrom').value=="" && document.getElementById('documentNumberTo').value!=""){
						alert("Enter Document number From");
					}
					if(document.getElementById('documentNumberFrom').value!="" && document.getElementById('documentNumberTo').value==""){
						alert("Enter Document number To");
						return false;
					}
					if(document.getElementById('documentDateFrom').value=="" && document.getElementById('documentDateTo').value!=""){
						alert("Enter Document Date From");
						return false;
					}
					if(document.getElementById('documentDateFrom').value!="" && document.getElementById('documentDateTo').value==""){
						alert("Enter Document Date To");
						return false;
					}
				}
				if(val=="third"){
					if(document.getElementById('totalPay').value=="0"){
						alert("Please Select any invoice");
						return false;
					}
					if(document.getElementById('bankAccount').value!=""){
						var dr=(document.getElementById('bankAccount').value).split(",");
					}
					if(document.getElementById('customerAccount').value!=""){
						var cr=(document.getElementById('customerAccount').value).split(",");
					}
					getBankDetailsCustomer(cr[0],dr[0]);
					document.getElementById('first').style.display="none";
					document.getElementById('second').style.display="none";
					document.getElementById('third').style.display="inline";
					var desc=document.getElementById('currencyName').value;
					document.getElementById('display_Currency').value=desc;
					document.getElementById('display_Period').value=document.getElementById('period').value;
					document.getElementById('display_PostingDate').value=document.getElementById('postDate').value;
					desc=document.getElementById('serEntity').value;
					document.getElementById('display_ServiceEntity').value=desc;
					desc=document.getElementById('costCenter').value.split("@");
					if(desc!=""){
						document.getElementById('postCostCenterDr').value=desc[1];
						document.getElementById('postCostCenterCr').value=desc[1];
					}else{
						document.getElementById('postCostCenterDr').value="";
						document.getElementById('postCostCenterCr').value="";
					}
					document.getElementById('display_DocDate').value=document.getElementById('docDate').value;
					document.getElementById('creditAccount').value=document.getElementById('totalPay').value;	
					document.getElementById('postAmountCr').value=document.getElementById('totalPay').value;	
					if(document.getElementById('bankAmount').value==""){
						document.getElementById('bankAmount').value=0;
					}
					if(document.getElementById('bankCharges').value==""){
						document.getElementById('bankCharges').value=0;
					}
					document.getElementById('debitAccount').value=document.getElementById('amountEntered').value;
					document.getElementById('postAmountDr').value=document.getElementById('amountEntered').value;
					
					//document.getElementById('debitAccount').value=parseInt(document.getElementById('bankAmount').value)+parseInt(document.getElementById('bankCharges').value);
					//document.getElementById('postAmountDr').value=parseInt(document.getElementById('bankAmount').value)+parseInt(document.getElementById('bankCharges').value);
					document.getElementById('balanceAmount').value=parseInt(document.getElementById('postAmountDr').value)-parseInt(document.getElementById('postAmountCr').value)
				}
			}
			
			function assignSPLGL(){
			  document.getElementById('specialGlInd').value= 'A';
			}
			
			function addAccounting(){
				var tbl = document.getElementById('accountingTable');
				var lastRow = tbl.rows.length-3;
				var iteration = lastRow-1;
				var row = tbl.insertRow(lastRow);
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode(result[1]);
				cell0.appendChild(textNode);
				document.getElementById('accountingTableLen').value=iteration;
			}
			
			function calculate(net,it){				
				document.getElementById('payAmount'+it).value=net;				
				var reTotal=0;
				var payTotal=0;
				var invc=0;
				var resinvc=0;
				for(var a=1;a<=document.getElementById('postDetailTableLen').value;a++){
					if(document.getElementById('check'+a).checked) {
						payTotal=parseInt(document.getElementById('payAmount'+a).value)+payTotal;	
					}
				}			
				document.getElementById('totalPay').value = payTotal;
				//document.getElementById('amountEntered').value=document.getElementById('totalPay').value;
				document.getElementById('amountAssigned').value=document.getElementById('totalPay').value;
				document.getElementById('amountNotAssigned').value=parseInt(document.getElementById('amountEntered').value)-parseInt(document.getElementById('amountAssigned').value);
			}
			
			var totalInvAmt = 0;
			var totalAdvAmt = 0;
			var	totalNet	= 0;
			function addPostItems(items) {
				var result=items.split("#");
				//alert("++++++"+result[0]+"______"+result[1]+"+++++++++"+result[2]);
				var trans='';				
				var traType = result[0].substring(0,4)
				/*if(traType == 'INVP' || traType == 'INVC')
					trans='Customer Verification';*/
				if(traType=='CUIN')
					trans='Customer Invoice';
				if(traType=='CUAD')
					trans='Customer Advance';
				var tbl = document.getElementById('postDetailTable');
				var lastRow = tbl.rows.length-2;
				var iteration = lastRow-1;
				var row = tbl.insertRow(lastRow);
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var textNode = document.createElement('input');
				textNode.type='checkbox';
				textNode.name='check'+iteration;
				textNode.id='check'+iteration;
				textNode.onclick=function(){calculate(result[1],iteration)};
				cell0.appendChild(textNode);
				//textNode.checked=true;
				var cell01 = row.insertCell(1);
				var textNode1 = document.createTextNode(result[0]);
				cell01.appendChild(textNode1);
				var e12 = document.createElement('input');
				e12.type='hidden';
				e12.name='invoiceID'+iteration;
				e12.id='invoiceID'+iteration;
				e12.value=result[0];
				cell01.appendChild(e12);
				var cell1 = row.insertCell(2);
				var e1 = document.createTextNode(trans);
				var e121 = document.createElement('input');
				e121.type='hidden';
				e121.name='transacID'+iteration;
				e121.id='transacID'+iteration;
				e121.value=result[0];
				cell1.appendChild(e121);
				cell1.appendChild(e1);
				var cell2 = row.insertCell(3);
				var e2 = document.createTextNode(result[2]);
				cell2.appendChild(e2);
				var cell3 = row.insertCell(4);
				var e3 = document.createTextNode(' ');
				cell3.appendChild(e3);
				var cell7 = row.insertCell(5);
				var e7 = document.createTextNode(result[1]);
				cell7.appendChild(e7);
				/* var cell8 = row.insertCell(6);
				var e8 = document.createElement('input');
				e8.type='hidden';
				e8.name='residualAmt'+iteration;
				e8.id='residualAmt'+iteration;
				e8.size='8';
				e8.value='0';
				e8.onblur=function(){calculate(parseInt(result[1]),this.value, iteration)};
				e8.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[1]]]";				
				cell8.appendChild(e8); */
				var cell9 = row.insertCell(6);
				var e9 = document.createElement('input');
				e9.type='hidden';
				e9.name='payAmount'+iteration;
				e9.id='payAmount'+iteration;
				e9.size='8';
				e9.value=parseInt(result[1]);
				//e9.className	=	"input_field_text validate[required,custom[onlyNumbers,minSize[1]]]";		
				cell9.appendChild(e9);
				var cell10 = row.insertCell(7);
				var e10 = document.createTextNode(' ');
				cell10.appendChild(e10);  
				
				if(traType!='CUAD'){
					//alert("if___________++traType+++++"+traType+"__________"+totalNet);
					totalInvAmt	=	parseInt(totalInvAmt)+parseInt(result[1]);
				}else{
					//alert("else___________++traType+++++"+traType+"__________"+totalNet);
					totalAdvAmt	=	parseInt(totalAdvAmt)+parseInt(result[1]);
				}
				
				totalNet	=	totalInvAmt-totalAdvAmt;
				//alert("__________totalInvNet-totalAdvNet_______"+totalNet);
				document.getElementById('totalNet').value = totalNet;
				
				//document.getElementById('totalNet').value = totalNet;
				//document.getElementById('totalPay').value=parseInt(document.getElementById('totalPay').value)+parseInt(result[3])-parseInt(e8.value);
				document.saveForm.postDetailTableLen.value=iteration;
			}
			
			$(document).ready(function () {
				$("#saveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			<%		if(request.getAttribute("status")!=null){
						String msg=(String)request.getAttribute("status");%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Post Out Going Payment', 
							message:  '<%=msg%>', 
							timeout:   2000 
						});
			<%		}
					String username="";
					HttpSession userSession=request.getSession(false);	
					int userId=0;
					UserProfilesTbl user					=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
					if(user!=null){
						userId=user.getUserId();%>
						$("#serviceEntity").val('<%=user.getMasterServiceEntityTbl().getServiceEntityId()%>') ;
						$("#serEntity").val('<%=user.getMasterServiceEntityTbl().getServiceEntityDesc()%>') ;
						$("#currencyID").val('<%=user.getMasterServiceEntityTbl().getMasterCurrencyTbl().getCurrencyId()%>') ;
						$("#currencyName").val('<%=user.getMasterServiceEntityTbl().getMasterCurrencyTbl().getCurrencyDesc()%>') ;
						
			<%		}
					%>
			});
			function set(target){
				if(document.getElementById('balanceAmount').value!=0){
					alert("Balance should be Zero");
					return false;
				}
				document.saveForm.dispatch.value=target;
			}
			function searchCriteria(val){
				if(val=='none'){
					document.getElementById('amtNoFrom').style.display="none";
					document.getElementById('amtNoTo').style.display="none";
					document.getElementById('docNoFrom').style.display="none";
					document.getElementById('docNoTo').style.display="none";
					document.getElementById('dateNoFrom').style.display="none";
					document.getElementById('dateNoTo').style.display="none";
					document.getElementById('searchAmountFrom').value="";
					document.getElementById('searchAmountTo').value="";
					document.getElementById('documentNumberFrom').value="";
					document.getElementById('documentNumberTo').value="";
					document.getElementById('documentDateFrom').value="";
					document.getElementById('documentDateTo').value="";
				}
				if(val=='amount'){
					document.getElementById('amtNoFrom').style.display="table-cell";
					document.getElementById('amtNoTo').style.display="table-cell";
					document.getElementById('docNoFrom').style.display="none";
					document.getElementById('docNoTo').style.display="none";
					document.getElementById('dateNoFrom').style.display="none";
					document.getElementById('dateNoTo').style.display="none";
					document.getElementById('documentNumberFrom').value="";
					document.getElementById('documentNumberTo').value="";
					document.getElementById('documentDateFrom').value="";
					document.getElementById('documentDateTo').value="";
				}
				if(val=='documentNumber'){
					document.getElementById('docNoFrom').style.display="table-cell";
					document.getElementById('docNoTo').style.display="table-cell";
					document.getElementById('dateNoFrom').style.display="none";
					document.getElementById('dateNoTo').style.display="none";
					document.getElementById('amtNoFrom').style.display="none";
					document.getElementById('amtNoTo').style.display="none";
					document.getElementById('searchAmountFrom').value="";
					document.getElementById('searchAmountTo').value="";
					document.getElementById('documentDateFrom').value="";
					document.getElementById('documentDateTo').value="";
				}
				if(val=='docDate'){
					document.getElementById('dateNoFrom').style.display="table-cell";
					document.getElementById('dateNoTo').style.display="table-cell";
					document.getElementById('docNoFrom').style.display="none";
					document.getElementById('docNoTo').style.display="none";
					document.getElementById('amtNoFrom').style.display="none";
					document.getElementById('amtNoTo').style.display="none";
					document.getElementById('searchAmountFrom').value="";
					document.getElementById('searchAmountTo').value="";
					document.getElementById('documentNumberFrom').value="";
					document.getElementById('documentNumberTo').value="";
				}
			}
			
			function getNotAssignZero(amt){
			//alert(amt);
			document.getElementById('amountNotAssigned').value=amt-document.getElementById('amountAssigned').value;
				
			}
		</script>
	</head>
	<body >
		<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3> Customer Payments</h3>    
            </div>
		<form name="saveForm" id="saveForm" method="post" action="custPayAction.do">
			<table width="100%">
				<tr>
					<td>
						<input type="hidden" name="postDetailTableLen" id="postDetailTableLen" value="0"/>
						<input type="hidden" name="accountingTableLen" id="accountingTableLen" value="0"/>
						<input type="hidden" name="dispatch" id="dispatch"  />
						<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
						<div id="first" name="first">
							<input type="hidden" id="pmrPatient" name="pmrPatient" />
							<input type="hidden" id="pmrEpisode" name="pmrEpisode"  />
							<table width="100%" >
								<tbody >
									<tr>
										<td align="right">Document Date</td> 	
										<td>
											<input type="text" id="docDate" class="input_field_small validate[optional,custom[custdate]] text-input datepicker" name="docDate" size="10" maxlength="10"/>
										</td>
										<td align="right">Company Code<span class="mandatory">*</span></td> 	
										<td>
											<input type="hidden" name="serEntity" readOnly id="serEntity" class="input_field_medium"/>
											<input type="hidden" name="serviceEntity" id="serviceEntity"/>
											<input type="hidden" name="currencyName" id="currencyName" class="input_field_medium" readonly/>
											<input type="hidden" name="currencyID" id="currencyID"/>
											<select class="input_field_mdropdown validate[required]" id="serviceEntityId" name="serviceEntityId" onchange="getCurrency(this.value)" />            
												<option value="">Select</option>
									<% 			try {	    
													Hashtable ht		= 	util.getServiceEntityList();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													Integer id			=	0; 
													String desc			=	"";
													int serviceEntityId	=	0;
													/* if(form.getInvoiceHeaderTbl()  != null) {
														serviceEntityId	=	form.getInvoiceHeaderTbl().getMasterServiceEntityTbl().getServiceEntityId(); 
													} */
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
										</td>
										<td align="right">Transaction Type </td> 	
										<td><select name="transactionTypeID" id="transactionTypeID" class="input_field_mdropdown">
										  		<option value="">Select</option>
									<% 			try {	    
													Hashtable ht		= 	util.getTransactionTypeList();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													Integer id			=	0; 
													String desc			=	"";
													int transId			=	0;
													/*if(form.getMasterTransactionTypesTbl() != null) {
														transId	=	form.getMasterTransactionTypesTbl().getTransactionTypeId(); 
													}*/
													for(int i=0;i<listOfIds.size();i++) {
														id 				= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 			= 	ht.get(id).toString();
														if(transId == id) {	%>
															<option value="<%=id%>" selected="selected"> <%=desc%></option>
									<%					} else {	%>
															<option value="<%=id%>" > <%=desc%></option>
									<% 					}				
													}
												} catch (Exception e) {
													e.printStackTrace();
												} 	%>
										</select></td>
									</tr>
									<tr>
										<td align="right">Posting Date</td> 	
										<td><input type="text" id="postDate" name="postDate" class="input_field_small validate[optional,custom[custdate]] text-input datepicker" size="10" maxLength="10" onchange="getPeriodFiscalInvoice(document.getElementById('postDate').value)" />
										<!--	<input type="button" id="post" name="post" value="Get Fiscal Year" onchange="getPeriodFiscalInvoice(document.getElementById('postDate').value)"> --> </td>
										<td align="right">Period</td> 	
										<td><input type="text" id="period" name="period" maxLength="2" size="2" class="input_field_small" readonly /> &nbsp;&nbsp;Fiscal Year &nbsp;<input type="text" id="fiscalyear" class="input_field_small" readonly name="fiscalyear" maxLength="4" size="4"/>		</td>
										<td align="right">Currency<span class="mandatory">*</span></td> 	
										<td>										
											 <select class="input_field_mdropdown validate[required]" id="currencyId" name="currencyId" />            
												<option value="">Select</option>
									<% 			try {	    
													Hashtable ht		= 	util.getCurrencyList();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													Integer id			=	0; 
													String desc			=	"";
													int currId	=	0;
													/* if(form.getInvoiceHeaderTbl()  != null) {
														currId	=	form.getInvoiceHeaderTbl().getMasterCurrencyTbl().getCurrencyId(); 
													} */
													for(int i=0;i<listOfIds.size();i++) {
														id 				= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 			= 	ht.get(id).toString();
														if(currId == id) {	%>
															<option value="<%=id%>" selected="selected"> <%=desc%></option>
									<%					} else {	%>
															<option value="<%=id%>" > <%=desc%></option>
									<% 					}				
													}
												} catch (Exception e) {
													e.printStackTrace();
												} 	%>
											</select>	
										</td>
									</tr>
									<tr>
										<td colspan="6">
											<fieldset><legend>Bank Data</legend>
												<table width="100%">
													<tr>
														<td align="right">&nbsp;</td>
														<td>&nbsp;</td>
														<td align="right">Amount</td>
														<td><input type="text" id="bankAmount" name="bankAmount" class="input_field_small validate[optional,custom[amount]]" maxlength="10" size="10" value="0" /></td>
													</tr>
													<tr>
														<td align="right">Account</td>
														<td><select name="bankAccount" id="bankAccount" class="input_field_mdropdown">
															<option value="">Select...</option>
													<% try{ 
															//Hashtable ht= util.getGlAccountByAccountType(1010);
															Hashtable ht= util.getGlAccountByAccountType(1013);
															ArrayList listOfIds =(ArrayList)ht.get("Ids");
															int id=0; String desc="";
															if(listOfIds!=null){
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();%>
																<option value="<%=id%>,<%=desc%>"> <%=desc%></option>
													<%}}}catch(Exception ex){ex.printStackTrace();} %>
														   </select></td>
														<td align="right">Value Date</td>
														<td><input type="text" id="valDate" name="valDate" size="10" class="input_field_small" readonly maxlength="10"/></td>
													</tr>
													<tr>
														<td align="right">Bank Charges</td>
														<td><input type="text" id="bankCharges" name="bankCharges" class="input_field_small validate[optional,custom[amount]] " maxlength="10" size="10" value="0" /></td>
														<td align="right">Cost Center</td>
														<td><select name="costCenter" id="costCenter" class="input_field_mdropdown">
															<option value="">Select...</option>
														<%  try {
																Hashtable ht= util.getCostCenterFromUser(userId);
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; String desc="";
																if(listOfIds!=null){
																for(int i=0;i<listOfIds.size();i++){
																   id = Integer.parseInt(listOfIds.get(i).toString());
																   desc = ht.get(id).toString();%>
																	<option value="<%=id%>@<%=desc%>"> <%=desc%></option>
															 <% }}
															}catch(Exception ex){ex.printStackTrace();} %>
															</select>
														</td>
													</tr>
												</table>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table width="100%">
								<tbody>
									<tr>
										<td width="40%">
											<fieldset ><legend>Open Item Collection</legend>
												<table width="100%">
													<tr>
														<td align="right">Account</td> 	
														<td><select name="customerAccount" id="customerAccount" class="input_field_mdropdown">
															<option value="">Select...</option>
													<% 	try{
															Hashtable ht= util.getCustomerList();
															ArrayList listOfIds =(ArrayList)ht.get("Ids");
															String id=""; String desc="";
															if(listOfIds!=null){
																for(int i=0;i<listOfIds.size();i++){
																	id = listOfIds.get(i).toString();
																	desc = ht.get(id).toString();%>
																	<option value="<%=id%>"> <%=desc%></option>
													<%	}}}catch(Exception ex){ex.printStackTrace();} %>
														  </select>
														</td>
													</tr>
													<tr><td colspan="2">&nbsp;</td></tr>
													<tr>
														<td align="right">Account Type</td> 	
														<td><select name="AccountType" id="AccountType" class="input_field_mdropdown">
															<option value="">Select...</option>
															<% try{ Hashtable ht= util.getAccountTypeListFromCode("D");
															ArrayList listOfIds =(ArrayList)ht.get("Ids");
															int id=0; String desc="";
															if(listOfIds!=null){
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();%>
																<option value="<%=id%>,<%=desc%>"> <%=desc%></option>
													         <%}}}catch(Exception ex){ex.printStackTrace();} %>															
															 </select>
													     </td>
													</tr>
													<tr><td colspan="2">&nbsp;</td></tr>
													<tr>
														<td align="right">Special G/L Ind</td> 	
														<td> <input type="checkbox" name="specialGlInd" id="specialGlInd" value="" onclick="assignSPLGL()"  /> </td>
													</tr>
												</table>
											</fieldset>
										</td>
										<td width="60%" style="display:none" >
											<fieldset><legend>Addition Selections</legend>
												<table width="100%">
													<tr>
														<td width="6%"><input type="radio" checked="checked"  name="additional" onclick="searchCriteria('none')"  /></td> 	
														<td width="28%"> None</td>
														<td width="30%">&nbsp;</td>
														<td width="36%">&nbsp;</td>
													</tr>
													<tr>
														<td><input type="radio" name="additional" value="amount" onclick="searchCriteria('amount')" /></td> 	
														<td>Amount</td>
														<td id="amtNoFrom" style="display:none">From &nbsp;<input type="text" name="searchAmountFrom" size="8" class="input_field_small  validate[optional,custom[amount]]" id="searchAmountFrom" maxlength="8" /></td>
														<td id="amtNoTo" style="display:none" >To &nbsp;<input type="text" name="searchAmountTo" id="searchAmountTo" size="8" class="input_field_small  validate[optional,custom[amount]]" maxlength="8" /></td>
													</tr>
													<tr>
														<td><input type="radio"  name="additional" value="documentNumber" onclick="searchCriteria('documentNumber')"/></td> 	
														<td>Document Number</td>
														<td id="docNoFrom" style="display:none" >From &nbsp;<input type="text" class="input_field_small" size="8" name="documentNumberFrom" id="documentNumberFrom" maxlength="14"/></td>
														<td id="docNoTo" style="display:none" >To &nbsp;<input type="text"  class="input_field_small" size="8" name="documentNumberTo" id="documentNumberTo" maxlength="14" /></td>

													</tr>
													<tr>
														<td><input type="radio" name="additional" value="docDate" onclick="searchCriteria('docDate')" /></td> 	
														<td>Document Date</td>
														<td id="dateNoFrom" style="display:none" >From &nbsp;<input type="text" class="input_field_small validate[optional,custom[custdate]] text-input datepicker" size="10" name="documentDateFrom"  id="documentDateFrom" /></td>
														<td id="dateNoTo" style="display:none" >To &nbsp;<input type="text"  class="input_field_small validate[optional,custom[custdate]] text-input datepicker" size="10" name="documentDateTo"  id="documentDateTo" /> </td>
													</tr>
												</table>
											</fieldset>
										</td>
									</tr>
									<tr><th colspan="6" align="right"><input type="button" value="Process Open Items" onclick="displayScreen('second');"/>
										</th>
									</tr>
								</tbody>
							</table>
						</div>
					</td>
				</tr>
				<tr>
					<td>
						<div id="second" name="second" style="display:none">
							<table width="100%" border="0" id="postDetailTable" name="postDetailTable">
								<tbody>
									<tr>
										<th colspan="12" align="left">Post Outgoing Details </th>
									</tr>
									<tr class="hder">
										<th>&nbsp;</th>
										<th>Document No.</th>
										<th>Document Type</th>
										<th>Document Date</th>
										<th>Days in Arrears</th>
										<th>Net Amount</th>
										<!-- <th>Residual Amount</th> 
										<th>Payment Amount</th>
										<!-- <th>Withholding Tax</th> -->
									</tr>
									<tr>
										<td colspan="5" align="right"> Total</td>
										<td><input type="text" id="totalNet" name="totalNet" class="input_field_small" size="8" readonly value="0" /></td>
										<!-- <td><input type="text" id="totalResidual" name="totalResidual" class="input_field_small" size="8" readonly value="0" /></td> -->
										<td><input type="hidden" id="totalPay" name="totalPay" size="8" class="input_field_small" readonly value="0" /></td>
										<td>&nbsp;</td>
									</tr>
									<tr><th colspan="12" align="right">
									<input type="button" value="Back" onclick="displayScreen('first');" />
								<!-- 	<input type="submit"  value="Post" onclick="return set('post');" /> -->
									 <input type="button" value="Simulate" onclick="displayScreen('third');" /> 
									</th></tr>
								</tbody>
							</table>
							<br />
							<table width="40%" border="0">
								<tbody class="odd">
									<tr>
										<td>Amount Entered</td>
										<td><input type="text" id="amountEntered" name="amountEntered" class="input_field_small" size="8" value="0" onchange="getNotAssignZero(document.getElementById('amountEntered').value);" /></td>
									</tr>
									<tr>
										<td>Assigned</td>
										<td><input type="text" id="amountAssigned" name="amountAssigned" class="input_field_small" size="8" readonly value="0" /></td>
									</tr>
									<tr>
										<td>Not Assigned</td>
										<td><input type="text" id="amountNotAssigned" name="amountNotAssigned" class="input_field_small" size="8" readonly value="0" /></td>
									</tr>
								</tbody>
							</table>
						</div>
					</td>
				</tr>
				<tr>
					<td>
						<div id="third" name="third" style="display:none">
							<table width="100%" border="0" >
								<tbody>
									<tr  >
										<th colspan="6" align="left">Post Outgoing Payments : Display </th>
									</tr>
									<tr>
										<td align="right">Document Date</td> 	
										<td><input type="text" id="display_DocDate" class="input_field_small" name="display_DocDate" size="10" maxlength="10" readonly /></td>
										<!--<td align="right">Document  Type</td> 	
										<td><input type="text" id="display_DocType" class="input_field_small" name="display_DocType" maxLength="10" readonly/>		</td>-->
										<td align="right">Service Entity</td> 	
										<td><input type="text" id="display_ServiceEntity" name="display_ServiceEntity" class="input_field_medium" maxLength="10" readonly/>		</td>
										<td align="right">Posting Date</td> 	
										<td><input type="text" id="display_PostingDate" name="display_PostingDate" class="input_field_small" size="10" maxLength="10" readonly/></td>
									</tr>
									<tr>
										<td align="right">Period</td> 	
										<td><input type="text" id="display_Period" name="display_Period" size="2" class="input_field_small" readonly/>		</td>
										<td align="right">Currency</td> 	
										<td><input type="text" id="display_Currency" name="display_Currency" class="input_field_medium" maxLength="10" readonly/>		</td>
									</tr>
								</tbody>
							</table>
							<table width="100%" border="0" id="accountingTable" name="accountingTable">
								<tbody>
									<tr class="hder">
										<th>Posting Key</th> 	
										<th>G.L. Account</th>
										<th>Cost Center</th> 	
										<th>Amount</th>
									<!--	<th>Tax</th> 	-->
										<th>Text</th>
									</tr>
									<tr >
										<td>Debit</td>
										<td><input type="text" name="postGLAccountDr" id="postGLAccountDr" class="input_field_medium" readonly />
										<input type="hidden" name="postGLAccountDrID" id="postGLAccountDrID" readonly /></td>
										<td><input type="text" name="postCostCenterDr" id="postCostCenterDr" class="input_field_medium" readonly /></td>
										<td><input type="text" name="postAmountDr" id="postAmountDr" size="8" class="input_field_samll" readonly /></td>
									<!--	<td><input type="text" name="postTaxDr" id="postTaxDr" size="5" value="0" maxlength="5" class="input_field_samll" /></td>-->
										<td><textarea name="postTextDr" id="postTextDr" style="overflow:auto" ></textarea></td>
									</tr>
									<tr >
										<td>Credit</td>
										<td><input type="text" name="postGLAccountCr" id="postGLAccountCr" readonly  class="input_field_medium"/>
										<input type="hidden" name="postGLAccountCrID" id="postGLAccountCrID" readonly /></td>
										<td><input type="text" name="postCostCenterCr" id="postCostCenterCr" readonly class="input_field_medium"/></td>
										<td><input type="text" name="postAmountCr" id="postAmountCr" size="8" readonly class="input_field_samll"/></td>
										<!--<td><input type="text" name="postTaxCr" id="postTaxCr" size="5"  value="0" maxlength="5" class="input_field_samll"/></td>-->
										<td><textarea name="postTextCr" id="postTextCr" style="overflow:auto" ></textarea></td>
									</tr>
									<tr >
										<td colspan="6">&nbsp; </td>
									</tr>
									<tr >
										<td align="right">Dr</td>
										<td><input type="text" name="debitAccount" id="debitAccount" class="input_field_samll" readonly /></td>
										<td align="right">Cr</td>
										<td><input type="text"  name="creditAccount" id="creditAccount" class="input_field_samll" readonly /></td>
										<td align="right">Balance</td>
										<td><input type="text"  name="balanceAmount" id="balanceAmount" class="input_field_samll " readonly /></td>
									</tr>
									<tr><th colspan="6" align="right"><input type="button" value="Back" onclick="displayScreen('second');" />
									<input type="submit"  value="Post" onclick="return set('post');" />
										</th>
									</tr>
								</tbody>
							</table>
						</div>
					</td>
				</tr>
			</table>
		</form>
		</div>
		</div>
	</body>
</html>