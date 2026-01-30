<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import ="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% Utility util = Utility.getInstance(); %>
	<head>
		<title>..:: Neura - GL Account Posting ::..</title>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			$(function() {
				$(function() {
				  $('#docDate').datepicker({ 
					 	maxDate: new Date,
						dateFormat: 'dd/mm/yy',
				   });
				   $('#postDate').datepicker({ 
						minDate: new Date,
						maxDate: new Date,
						dateFormat: 'dd/mm/yy',
				   });
				});
			});
			
			function set(target) {
				document.saveForm.dispatch.value		=	target;
			}
			
			function addGLAcctPostingRows() {
				var mlastRow		=	document.getElementById('glAcctPostingTbl').rows.length-1;
				var aRow1 			= 	document.getElementById(('postingKey')+mlastRow);
				var aRow2 			= 	document.getElementById('glAccount'+mlastRow);
				var aRow3 			= 	document.getElementById('costCenter'+mlastRow);
				var aRow4 			= 	document.getElementById('amount'+mlastRow);
				if(aRow1.value != '' && aRow2.value != ''  && aRow4.value != '') {
					var tbl 		= 	document.getElementById('glAcctPostingTbl');
					var lastRow 	= 	tbl.rows.length;
					// if there's no header row in the table, then iteration = lastRow + 1
					var iteration 	= 	lastRow;
					var row 		= 	tbl.insertRow(lastRow);
					var cell0 		= 	row.insertCell(0);
					var textNode 	= 	document.createTextNode(iteration);
					cell0.appendChild(textNode);
					var cell1 		= 	row.insertCell(1);
					var el1 		= 	document.createElement('SELECT') ;
					el1.name 		= 	'postingKey' + iteration;
					el1.id 			= 	'postingKey' + iteration;
					el1.className	=	'input_field_mdropdown';
					var objOption 	= 	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el1.options.add(objOption);
					var objOption1 	=	document.createElement('option') ;  
					var objOption2 	=	document.createElement('option') ;  
					objOption1.text	=	"CR"; 
					objOption1.value=	"credit";
					el1.options.add(objOption1);
					objOption2.text	=	"DR"; 
					objOption2.value=	"debit";
					el1.options.add(objOption2);
					cell1.appendChild(el1);
					var cell2 		= 	row.insertCell(2);
					var el2 		= 	document.createElement('SELECT') ;
					el2.name 		= 	'glAccount' + iteration;
					el2.id 			= 	'glAccount' + iteration;
					el2.className	=	'input_field_mdropdown';
					var objOption 	= 	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el2.onchange	=	function() {return getCostCenterFromServiceEntity(document.getElementById("serviceEntity").value,'costCenter'+iteration)};
					el2.options.add(objOption);
					cell2.appendChild(el2);
					var cell3 		= 	row.insertCell(3);
					var el3 		= 	document.createElement('SELECT') ;
					el3.name 		= 	'costCenter' + iteration;
					el3.id 			= 	'costCenter' + iteration;
					el3.className	=	'input_field_mdropdown';
					var objOption 	= 	document.createElement('option') ;  
					objOption.text	=	"Select"; 
					objOption.value	=	"";
					el3.options.add(objOption);
					cell3.appendChild(el3);
					var cell4		= 	row.insertCell(4);
					var el4 		= 	document.createElement('input');
					el4.type 		= 	'text';
					el4.className	=	'input_field_medium';
					el4.name 		= 	'amount' + iteration;
					el4.id 			= 	'amount' + iteration;
					cell4.appendChild(el4);
					getGlAccountFromServiceEntity(document.getElementById("serviceEntity").value,'glAccount'+iteration);
					document.getElementById("glTblLength").value 	=	lastRow;
				} else {
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Enter Values in All Fields', 
			            timeout:   2000 
			        });
				}
				//calcualteBalance();
			}
			
			function calcualteBalance() {
				var noOfRows		=	document.getElementById("glTblLength").value;
				var debitTotal		=	0;
				var creditTotal 	= 	0;
				for (i=1;i<=noOfRows;i++) {
					var j			=	document.getElementById('amount'+i).value;
					var pkey1		=	document.getElementById('postingKey'+i).value;
					if(pkey1 == "debit") {
						debitTotal 	= 	parseInt(debitTotal)+ parseInt(j);
					}
					if(pkey1 == "credit") {
						creditTotal = 	parseInt(creditTotal)+ parseInt(j);
					}
					document.getElementById('creditTotal').value 	= 	creditTotal;
					document.getElementById('debitTotal').value 	= 	debitTotal;
					document.getElementById('balance').value 		= 	debitTotal - creditTotal;
				}
			}
			
			function addSaveValidations() {
				if(document.getElementById('docDate').value == "") {
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Select Document Date', 
			            timeout:   2000 
			        });
					return false;
				} if(document.getElementById('serviceEntity').value == "") {
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Select Service Entity', 
			            timeout:   2000 
			        });
					return false;
				} if(document.getElementById('docType').value == "") {
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Select Document Type', 
			            timeout:   2000 
			        });
					return false;
				} if(document.getElementById('postDate').value == "") {
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Select Posting Date', 
			            timeout:   2000 
			        });
					return false;
				} if(document.getElementById('period').value == "") {
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Get Period Value', 
			            timeout:   2000 
			        });
					return false;
				} if(document.getElementById('currency').value == "") {
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Select Currency', 
			            timeout:   2000 
			        });
					return false;
				} 
				var i		=	document.getElementById("glTblLength").value;
				if(document.getElementById(('postingKey')+i).value == ""){
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Select Posting Key', 
			            timeout:   2000 
			        });
					return false;
				} if(document.getElementById(('glAccount')+i).value == ""){
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Select GL Account', 
			            timeout:   2000 
			        });
					return false;
				} if(document.getElementById(('amount')+i).value == ""){
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Enter Amount', 
			            timeout:   2000 
			        });
					return false;
				} if(document.getElementById('balance').value == "" ){
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Please Calculate Balance', 
			            timeout:   2000 
			        });
					return false;
				} if(document.getElementById('balance').value != 0) {
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Posting is done only when balance is zero', 
			            timeout:   2000 
			        });
					return false;
				} if(document.getElementById('debitTotal').value == 0 && document.getElementById('creditTotal').value == 0 && document.getElementById('balance').value == 0) {
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Enter GL Account values', 
			            timeout:   2000 
			        });
					return false;
				} if(document.getElementById('period').value == "0") {
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  'Posting period is closed hence posting cannot be done', 
			            timeout:   2000 
			        });
					return false;
				}
				set('saveGLAccountPosting');
				return true;
			}
			
			$(document).ready(function () {
				$('#saveForm').validationEngine();
			<%	if(request.getAttribute("status") != null) {
					String status 			=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GL ACCOUNT POSTING',
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} 	
				HttpSession userSession=request.getSession(false);	
				UserProfilesTbl user					=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");	%>
			});
			
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>GL Account Posting</h3>    
				</div>
				<form id="saveForm" name="saveForm" action="glAccountPostingAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td align="right" width="18%">Document Date <span class="mandatory">*</span></td>
							<td width="35%"><input type="text" id="docDate" name="docDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker"/></td>
							<td align="right" width="15%">Service Entity<span class="mandatory">*</span></td>
							<td width="15%">
								<select class="input_field_mdropdown validate[required]" id="serviceEntity" name="serviceEntity" onchange="getCurrencyFromServiceEntity(this.value,'currency');getDocTypeFromServiceEntity(this.value,'docType');">           
									<option value="">Select</option>
				<%					if(user != null) { %>					
										<option value="<%=user.getMasterServiceEntityTbl().getServiceEntityId()%>" > <%=user.getMasterServiceEntityTbl().getServiceEntityDesc()%></option>
				<%					}	%>					
								</select>
							</td>
							<td align="right" width="15%">Doc Type <span class="mandatory">*</span></td>
							<td width="15%">
								<select name="docType" id="docType" class="input_field_mdropdown validate[required]" onchange="getGlAccountFromServiceEntity(document.getElementById('serviceEntity').value,'glAccount1');getDocNumberFromDocType(this.value,'documentNo');">
									<option  value="">Select</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Posting Date <span class="mandatory">*</span></td>
							<td><input type="text" id="postDate" name="postDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" />
								<input type="button" id="post" name="post" value="Get Period" onclick="getPostingPeriodFromDate(document.getElementById('postDate').value,document.getElementById('serviceEntity').value)">
							</td>
							<td align="right">Period <span class="mandatory">*</span></td>
							<td><input type="text" id="period" name="period" class="input_field_medium validate[required]" readOnly /></td>
							<td align="right">Currency <span class="mandatory">*</span></td>
							<td>
								<select name="currency" id="currency" class="input_field_mdropdown validate[required]">
									<option value="">Select</option>
								</select>
							</td>
						</tr>
						<tr>
							<td align="right">Document No.</td>
							<td><input id="documentNo" name="documentNo" class="input_field_medium" readOnly />
							<td align="right">Reference No.</td>
							<td colspan="3"><input id="referenceNo" name="referenceNo" class="input_field_medium" />
						</tr>
						<tr><td colspan="6">&nbsp;</td></tr>
						<tr>
							<td colspan="6">
								<div  style="width:98%; height:180px; overflow:scroll; border:1px solid">
									<table width="100%" id="glAcctPostingTbl" name="glAcctPostingTbl">
										<tr class="hder">
											<td>S.No</td>
											<td>Posting Key</td>
											<td>GL Account</td>
											<td>Cost Center</td>
											<td>Amount</td>
										</tr>
										<tr>
											<td>1</td>
											<td>
												<select name="postingKey1" id="postingKey1" class="input_field_mdropdown">
													<option  value="">Select</option>
													<option  value="credit">CR</option>
													<option  value="debit">DR</option>
												</select>
											</td>
											<td>
												<select name="glAccount1" id="glAccount1" class="input_field_mdropdown" onchange=" getCostCenterFromServiceEntity(document.getElementById('serviceEntity').value,'costCenter1');">
													<option  value="">Select</option>
												</select>
											</td>
											<td>
												<select name="costCenter1" id="costCenter1" class="input_field_mdropdown">
													<option  value="">Select</option>
												</select>
											</td>
											<td>
												<input type="text" id="amount1" name="amount1" class="input_field_medium"/>
											</td>
										</tr>
									</table>	
								</div>
							</td>
						</tr>
						<tr>
							<td align="right" colspan="6">
								<input name="add" type="button" id="add" onclick="addGLAcctPostingRows();" value="Add Row"/>
							</td>
						</tr>
						<tr>
							<td align="right" colspan="6">
								<input name="add" type="button" id="add" onclick="calcualteBalance();" value="Calculate Balance"/>
							</td>
						</tr>
						<tr><td colspan="6">&nbsp;</td></tr>
						<tr>
							<td align="right">Debit </td>
							<td>
								<input type="text" id="debitTotal" name="debitTotal" class="input_field_medium" readOnly />
							</td>
							<td align="right">Crebit </td>
							<td>
								<input type="text" id="creditTotal" name="creditTotal" class="input_field_medium" readOnly />
							</td>
							<td align="right">Balance </td>
							<td>
								<input type="text" id="balance" name="balance" class="input_field_medium" readOnly />
							</td>
						</tr>
						<tr><td colspan="6">&nbsp;</td></tr>
						<tr>
							<th align="right" colspan="6">
								<input type="submit" id="save" name="save" value="Save" onclick="return addSaveValidations();" />
								<input type="reset" name="reset" id="reset" value="Reset" onclick="$('#saveForm').validationEngine('hide');" >
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" id="fiscalYear" name="fiscalYear"/>
								<input type="hidden" id="captureFrom" name="captureFrom" value="External"/>
								<input type="hidden" id="glTblLength" name="glTblLength" value="1"/> 
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>