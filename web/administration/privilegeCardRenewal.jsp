<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PatientDetailsTbl"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<% Utility util = Utility.getInstance();
SimpleDateFormat  sdf  	=   new SimpleDateFormat(util.getDateFormat());	
SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy"); %>

<jsp:useBean id="bean" class="com.cgsl.neura.bean.PatientDetailsTbl" scope="page" />
	<head>	
		<script>
		<%
			TokenProcessor tp		=	TokenProcessor.getInstance();
			tp.saveToken(request);
		%>
			function set(target) {
				document.insertForm.dispatch.value	=	target;
			}			
			
			$(document).ready(function() {
				$("#insertForm").validationEngine();
		<% 		if(request.getAttribute("patientId") != null) {%>
					$("#patientId").val('<%=request.getAttribute("patientId").toString()%>') ;
		<%		}
				if(request.getAttribute("status") != null) {
					String message 	=	(String)request.getAttribute("status");   %>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Privilege Card Renewal', 
						message:  '<%=message%>', 
						timeout:   2000 
					});
					receipt();					
		<%		}%> 
		
				
				loadValues();
			});
			
			function loadValues() {
				
		<%		if(request.getAttribute("patbean") != null) {
					bean = (PatientDetailsTbl)request.getAttribute("patbean"); %>
					$("#patientId").val('<%=bean.getPatientId()%>') ;
					$("#patientName").val('<%=util.getPatientFullName(bean)%>') ;
					$("#age").val('<%=util.convertDatetoAgeForIDCard(sdf.format(bean.getDob()))%>') ;
					$("#gender").val('<%=bean.getMasterGenderTbl().getGenderDesc()%>') ;
					$("#mobile").val('<%=bean.getMobile()%>') ;
					<%if(bean.getCardValidUpto()!=null)%>
					$("#cardExpiry").val('<%=sdf1.format(bean.getCardValidUpto())%>') ;
					$("#validUpto1").val(dateFormat(new Date(), "DD/MM/YYYY"));
					//$("#renewalCharge").val('<%=util.getRegistrationAmount(bean.getMasterPatientcategoryTbl().getPatientCategoryId())%>') ;
					$("#renewalCharge").val(100.00);
					$("#amt2").val($("#renewalCharge").val());
		<%		}	%>
				var patid=document.getElementById("patientId").value;
				
			}
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear()+1);
				return format;
			}
			function paymentModeSelectInitial(){
				if(document.getElementById("paymentMode2").value=='1001'){
					document.getElementById("amt2").style.display="table";
					document.getElementById("holderName2").style.display="none";
					document.getElementById("cardNumber2").style.display="none";
					document.getElementById("bank2").style.display="none";
					document.getElementById("cardType2").style.display="none";
					document.getElementById("batchNo2").style.display="none";
					document.getElementById("approvalNo2").style.display="none";
					document.getElementById("tid2").style.display="none";
					document.getElementById("chequeDate").style.display="none";
					document.getElementById("chequeNeftRno2").style.display="none";
					document.getElementById("remarks2").style.display="table";
				}else if(document.getElementById("paymentMode2").value=='1002' || document.getElementById("paymentMode2").value=='1003'){
					document.getElementById("amt2").style.display="table";
					document.getElementById("holderName2").style.display="table";
					document.getElementById("cardNumber2").style.display="table";
					document.getElementById("bank2").style.display="table";
					document.getElementById("cardType2").style.display="table";
					document.getElementById("batchNo2").style.display="table";
					document.getElementById("approvalNo2").style.display="table";
					document.getElementById("tid2").style.display="table";
					document.getElementById("chequeDate").style.display="none";
					document.getElementById("chequeNeftRno2").style.display="none";
					document.getElementById("remarks2").style.display="table";
				}else if(document.getElementById("paymentMode2").value=='1004' || document.getElementById("paymentMode2").value=='1005'){
					document.getElementById("amt2").style.display="table";
					document.getElementById("holderName2").style.display="none";
					document.getElementById("cardNumber2").style.display="none";
					document.getElementById("bank2").style.display="table";
					document.getElementById("cardType2").style.display="none";
					document.getElementById("batchNo2").style.display="none";
					document.getElementById("approvalNo2").style.display="none";
					document.getElementById("tid2").style.display="none";
					document.getElementById("chequeDate").style.display="table";
					document.getElementById("chequeNeftRno2").style.display="table";
					document.getElementById("remarks2").style.display="table";
				}else if(document.getElementById("paymentMode2").value=='1006' ){
					document.getElementById("amt2").style.display="table";
					document.getElementById("holderName2").style.display="none";
					document.getElementById("cardNumber2").style.display="none";
					document.getElementById("bank2").style.display="table";
					document.getElementById("cardType2").style.display="none";
					document.getElementById("batchNo2").style.display="none";
					document.getElementById("approvalNo2").style.display="none";
					document.getElementById("tid2").style.display="table";
					document.getElementById("chequeDate").style.display="table";
					document.getElementById("chequeNeftRno2").style.display="none";
					document.getElementById("remarks2").style.display="table";
				}else{
					document.getElementById("amt2").style.display="none";
					document.getElementById("holderName2").style.display="none";
					document.getElementById("cardNumber2").style.display="none";
					document.getElementById("bank2").style.display="none";
					document.getElementById("cardType2").style.display="none";
					document.getElementById("batchNo2").style.display="none";
					document.getElementById("approvalNo2").style.display="none";
					document.getElementById("tid2").style.display="none";
					document.getElementById("chequeNeftRno2").style.display="none";
					document.getElementById("remarks2").style.display="none";
				}		
			}
			function changeMandotory(value){
				if(value==1002 || value==1006){			
					$('#remarks2').toggleClass("validate[required]");
				}else{
					$('#remarks2').addClass("validate[required]");
				}
				if(value==1006){
					//amt
					$('#amt2').toggleClass("validate[required,custom[amount]]");
					$('#holderName2').toggleClass("validate[required,custom[onlyLetterSp]]");
					$('#cardNumber2').toggleClass("validate[required, custom[onlyNumbers,maxSize[16]]]");
					$('#bank2').toggleClass("validate[required]");
					$('#cardType2').toggleClass("validate[required]");
					$('#batchNo2').toggleClass("validate[required]");
					$('#approvalNo2').toggleClass("validate[required]");
					$('#chequeDate').toggleClass("validate[optional, text-input datepicker]");
					$('#chequeNeftRno2').toggleClass("validate[required]");
				//	$('#tid2').addClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
				}else{
					//$('#amt').show();
					$('#amt2').addClass("validate[required,custom[amount]]");
					$('#holderName2').addClass("validate[required,custom[onlyLetterSp]]");
					$('#cardNumber2').addClass("validate[required, custom[onlyNumbers,maxSize[16]]]");
					$('#bank2').addClass("validate[required]");
					$('#cardType2').addClass("validate[required]");
					$('#batchNo2').addClass("validate[required]");
					$('#approvalNo2').addClass("validate[required]");
					$('#chequeDate').addClass("validate[optional, text-input datepicker]");
					$('#chequeNeftRno2').addClass("validate[required]");
					$('#remove').addClass("validate[required]");
					//$('#tid2').removeClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
				}
			}
			function assignRenewalChargeToMode(){
				$("#amt2").val($("#renewalCharge").val());
			}
			function assignModeToRenewalCharge(){
				$("#renewalCharge").val($("#amt2").val());
			}
			function checkValidations(){
				if(parseFloat($("#amt2").val())!=parseFloat($("#renewalCharge").val())){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Privilege Card Renewal', 
						message:  'Renewal Charge Amount and Payment Mode Amount should be match.', 
						timeout:   3000 
					});
					return false;
				}
				if(parseFloat($("#amt2").val())<=0){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Privilege Card Renewal', 
						message:  'Renewal Charge Amount should be greater than Zero.', 
						timeout:   3000 
					});
					return false;
				}
				return true;
			}
			
			function receipt() {
				var queryString 	= 	"";	
				var pid				= 	document.getElementById("patientId").value;	 
				queryString 		= 	queryString +"patientId="+pid;   
				MM_openBrWindow('privilegeCardRenewalReceipt.jsp?'+queryString,'','width=750,height=900');	 
				
			}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			} 
			 
		</script>
	</head>
	<body>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">			
				   <h3>Privilege Card Renewal</h3>    
				</div>
				<form name="insertForm" id="insertForm" action="privilegeCardRenewalAction.do" method="post">		
					<table width="80%" border="0">
						<tr>
							<td width="15%" align=right>Patient ID <span class="mandatory">*</span></td>
							<td width="10%" align="left"><input type="text" id="patientId" name="patientId" readonly class="input_field_large validate[required]"/></td>
							<td width="10%" align=right>Name <span class="mandatory">*</span></td>
							<td width="15%" align="left"><input type="text" id="patientName" name="patientName" readonly class="input_field_large validate[required]"/></td>
						</tr>
						<tr>
							<td width="15%" align=right>Age <span class="mandatory">*</span></td>
							<td width="10%" align="left"><input type="text" id="age" name="age" readonly class="input_field_large validate[required]"/></td>
							<td width="10%" align=right>Gender <span class="mandatory">*</span></td>
							<td width="15%" align="left"><input type="text" id="gender" name="gender" readonly class="input_field_large validate[required]"/></td>
						</tr>
						<tr>
							<td width="15%" align=right>Mobile No. <span class="mandatory">*</span></td>
							<td width="10%" align="left"><input type="text" id="mobile" name="mobile"  class="input_field_large validate[required]"/></td>
							<td width="10%" align=right>Card Expired On <span class="mandatory">*</span></td>
							<td width="15%" align="left"><input type="text" id="cardExpiry" name="cardExpiry" readonly class="input_field_large validate[required]"/></td>
						</tr>
						<tr>
							<td width="15%" align=right>Valid Upto <span class="mandatory">*</span></td>
							<td width="10%" align="left"><input type="text" id="validUpto1" name="validUpto1" readonly class="input_field_large validate[required]"/></td>
							<td width="10%" align=right>Renewal Charge <span class="mandatory">*</span></td>
							<td width="15%" align="left"><input type="text" id="renewalCharge" name="renewalCharge" onblur="assignRenewalChargeToMode();" class="input_field_large validate[required]"/></td>
						</tr>
					</table>
					<table width="100%">
						<tr id="PaymentDetailsTblRow" >
						   <td colspan="4">
							<table width="100%" border="0" id="paymentTbl">
										<tr align="center">
											<td colspan="13" align="left"><fieldset class="step"><legend>Payment Details</legend></fieldset></td>
										</tr>
										<tr class="hder">
											<td width="12%">Payment Mode<span class="mandatory">*</span></td>
											<td width="5%">Amount<span class="mandatory">*</span></td>
											<td width="12%">Card Holder Name</td>
											<td width="12%">Card Number<span class="mandatory">*</span></td>
											<td width="8%">Bank<span class="mandatory">*</span></td>
											<td width="8%">Card Type<span class="mandatory" >*</span></td>
											<td width="8%">Batch Number</td>
											<td width="8%">Approval No</td>
											<td width="8%" class="invoice">Invoice No/TID<span class="mandatory">*</span></td>
											<td width="8%" >Date</td>
											<td width="8%">Cheque/NEFT R.No<span class="mandatory">*</span></td>
											<td width="8%"class="amd">Remarks</td>
											<td width="8%">Delete</td>
										</tr>
										<tr>
											<td align="center">
												<select name="paymentMode2" id="paymentMode2" onChange="paymentModeSelectInitial();changeMandotory(this.value);" class="input_field_mdropdown validate[required]">
													<option  value="" >Select</option>
																												<% try{
															 Hashtable ht			=	util.getPaymentModeList() ;
															 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
															 Integer id				=	0;
															 String desc			=	"";
															 for(int i=0;i<listOfIds.size();i++){
																id = Integer.parseInt(listOfIds.get(i).toString());
																desc = ht.get(id).toString();
																if(desc.equalsIgnoreCase("cash")){%>
																	<option value="<%=id%>"  selected="selected"> <%=desc%></option>
																<%}//if(desc.equalsIgnoreCase("credit card") || desc.equalsIgnoreCase("debit card")){
																else{%>
																	<option value="<%=id%>" > <%=desc%></option>
																<%}
																%>
																	
														  <% }	
														}catch(Exception ex){
															ex.printStackTrace();
														} %>		
												</select>
											</td>
											<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;" onblur="assignModeToRenewalCharge();" class="input_field_small validate[required,custom[amount]]" value="" style="display:table"/></td>
											<td align="center"><input type="text" maxlength="10" name="holderName2" id="holderName2"  style="display:none"/></td>
											<td align="center"><input type="text" name="cardNumber2" id="cardNumber2" class="input_field_medium validate[required, custom[onlyNumbers,maxSize[16]]]" style="display:none"/></td>
											<td align="center"><select id="bank2" name="bank2" class="input_field_mdropdown validate[required]" style="display:none">
													<option value="" >Select</option>
													<%
													try {
														Hashtable ht = util.getBankList();
														ArrayList listOfIds = (ArrayList) ht.get("Ids");
														int id = 0;
														String desc = "";
														for (int i = 0; i < listOfIds.size(); i++) {
															id = Integer.parseInt(listOfIds.get(i).toString());
															desc = ht.get(id).toString();%>
														<option  value="<%=id%>"><%=desc%></option>
											<%			}
													} catch (Exception ex) {
														ex.printStackTrace();
													}%>
												</select>
											</td>
											<td align="center"><select id="cardType2" name="cardType2" class="input_field_mdropdown validate[required]" style="display:none">
													<option value="" >Select</option>
													<option value="VISA" >VISA</option>
													<option value="GoldCard" >Gold Card</option>
													<option value="Mastercard" >Master card</option>
												</select>
											</td>
											<td align="center"><input type="text" name="batchNo2" id="batchNo2"  style="display:none"/></td>
											<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" style="display:none"/></td>
											<td align="center"><input type="text" name="tid2" id="tid2" class="input_field_medium validate[required, custom[onlyNumbers,minSize[2]]]" style="display:none"/></td>
											<td align="center"><input type="text" name="chequeDate2" id="chequeDate2" placeholder="DD/MM/YYYY" size="7" class="input_field_medium validate[optional, text-input datepicker]" readOnly> </td>												<td align="center"><input type="text" name="chequeNeftRno2" id="chequeNeftRno2" class="input_field_medium validate[required]" type="String" style="display:none"/></td>
											<td align="center"><input type="text" name="remarks2" id="remarks2" class="input_field_medium validate[required]" style="display:none"/></td>
											<td align="center"></td>
										</tr>
									</table>
								</td>
						</tr>
					</table>
					<table width="100%" border="0">
						<tr>
							<th class="tblFooters" align="right" colSpan="4">
								<input name="privilegeSave" type="submit" id="privilegeSave" value="Save" onclick="set('savePrivilegeCardRenewal');return checkValidations();"/>
								
								<input name="reset" type="reset" value="Reset" id="reset" />
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" id="printPatientId" name="printPatientId" />
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />								
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>	
	</body>