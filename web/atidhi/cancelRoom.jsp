<%@page import="org.apache.struts.Globals"%>
<%@page import="com.google.gson.JsonArray"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PharmacyStockIssueItemTbl"%>
<%@ page import="com.cgsl.neura.bean.DrugsVo"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<% Utility util = Utility.getInstance(); 
%>
<html>
<head>
<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
<script>     
 $(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForAtidhiCancel",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 400
					});					
					},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						$(" #patientName ").val( ui.item.name );
						$( "#attendantName" ).val( ui.item.attendantName );
						$( "#generatedTime" ).val( ui.item.genTime );
						$( "#bookingId" ).val( ui.item.bookingId );
						$( "#bedName" ).val( ui.item.bedName );
						$( "#bedId" ).val( ui.item.bedId );
						$( "#roomCharge" ).val( ui.item.roomCharge );
						$( "#keyCharge" ).val( ui.item.keyCharge );
						$( "#noOfDays" ).val( ui.item.noOfDays );
						$( "#totalAmount" ).val( ui.item.totalAmount );
						$( "#amt2" ).val( ui.item.totalAmount );
						$( "#atidhiDetailsId" ).val( ui.item.atidhiDetailsId );
						document.getElementById("patientId").readOnly=true;
						document.getElementById("patientName").readOnly=true;
						document.getElementById("attendantName").readOnly=true;
						document.getElementById("generatedTime").readOnly=true;
						document.getElementById("bookingId").readOnly=true;
						document.getElementById("bedName").readOnly=true;
						document.getElementById("roomCharge").readOnly=true;
						document.getElementById("keyCharge").readOnly=true;
						document.getElementById("noOfDays").readOnly=true;
						document.getElementById("totalAmount").readOnly=true;
						document.getElementById("amt2").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("patientName").value='';
							document.getElementById("attendantName").value='';
							document.getElementById("generatedTime").value='';
							document.getElementById("bookingId").value='';
							document.getElementById("bedName").value='';
							document.getElementById("bedId").value='';
							document.getElementById("roomCharge").value='';
							document.getElementById("keyCharge").value='';
							document.getElementById("noOfDays").value='';
							document.getElementById("totalAmount").value='';
							document.getElementById("atidhiDetailsId").value='';
							return false;
						}
					}
				}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (validOptions[i]==(this.value.slice(-1))) {
							isValid = true;
						}
					}
					if (isValid) {
						this.value = previousValue
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.attendantName + "-" + item.totalAmount+"</a>" )
					.appendTo( ul );
					
				};	
				$('#rst2').click(function(){
						document.getElementById('patientId').readOnly=false;
						$('#cancelForm')[0].reset();
					});
						
			
				
			});
			$(document).ready(function () {
				$("#cancelForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%	if(request.getAttribute("status") != null) {
						String status 			=	(String) request.getAttribute("status");   	%>
						jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Atidhi Booking', 
				            message:  '<%=status%>', 
				            timeout:   2000 
				        });
				<%	} 	
					if(request.getAttribute("pdfAtidhiReturnedId") != null){	
						String id = request.getAttribute("pdfAtidhiReturnedId").toString(); %>
						printBill('<%=id%>');
			<%		}%>
			});  
			function printBill(printAtidhiId){
				wind = window.open("Prints/AtidhiRefundBill"+printAtidhiId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function checkCancel()	{
	            var patientId = document.getElementById('patientId').value;
					if(patientId==""){
			          alert("please Enter Patient Id");
			          return false;
			        }
	        }	
			function set(target){
				var formStatus=$('#cancelForm').validationEngine('validate');	
				if(formStatus){
		           document.cancelForm.dispatch.value = target;  
				}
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
</script>
</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Athidhi & Dormitory</h3>    
				</div>
				<form id="cancelForm" name="cancelForm" action="atidhiCancelBookingAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td  align="right">MR/TR/CL No<span class="mandatory">*</span></td>
							<td align="left"><input type="text" id="patientId" name="patientId" class="input_field_medium validate[required]"></td>
							<td  align="right">Name</td>
							<td align="left"><input type="text" id="patientName" name="patientName"></td>
						</tr>
						<tr>
							<td width="25%" align="right">Attendant Name</td>
							<td width="25%" align="left"><input type="text" id="attendantName" name="attendantName"></td> 
							<td  width="25%" align="right">Booking Time</td>
							<td width="25%" align="left"><input type="text" id="generatedTime" name="generatedTime"></td> 
						</tr>
						<tr>
							<td  align="right">Booking Id</td>
							<td align="left"><input type="text" id="bookingId" name="bookingId"></td>
							<td  align="right">Bed Name</td>
							<td align="left"><input type="text" id="bedName" name="bedName"></td>
						</tr>
						<tr>
							<td  align="right">Room Charges</td>
							<td align="left"><input type="text" id="roomCharge" name="roomCharge" ></td> 
							<td  align="right">Key Charges</td>
							<td align="left"><input type="text" id="keyCharge" name="keyCharge"></td> 
						</tr>
						<tr >
							<td  align="right">No. of Days to Stay</td>
							<td align="left"><input type="text" id="noOfDays" name="noOfDays" ></td> 
							<td  align="right">Total Amount</td>
							<td align="left"><input type="text" id="totalAmount" name="totalAmount"></td> 
						</tr>  
						<tr>
							<td  align="right">Cancelled Reason<span class="mandatory">*</span></td>
							<td align="left"><textarea id="cancelledReason" name="cancelledReason" rows="3" cols="30" class="input_field validate[required]" ></textarea></td> 
							<td></td>
							<td></td>
						</tr> 
						<tr id="PaymentDetailsTblRow" >
						   <td colspan="4">
								<table width="100%" border="0" id="paymentTbl">
									<tr align="center">
										<td colspan="13" align="left"><fieldset class="step"><legend>Refund Details</legend></fieldset></td>
									</tr>
									<tr class="hder">
										<td width="12%">Payment Mode<span class="mandatory">*</span></td>
										<td width="5%">Amount<span class="mandatory">*</span></td>
										<td width="12%">Card Holder Name</td>
										<td width="12%">Card Number<span class="mandatory">*</span></td>
										<td width="8%">Bank<span class="mandatory">*</span></td>
										<td width="8%">Card Type<span class="mandatory" >*</span></td>
										<td width="8%">Batch Number</td>
										<td width="8%">Approval No.</td>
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
										<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;" class="input_field_small validate[required,custom[amount]]" value="" style="display:table"/></td>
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
										<td align="center"><input type="text" name="chequeDate" id="chequeDate" placeholder="DD/MM/YYYY" size="7" class="input_field_medium validate[optional, text-input datepicker]" readOnly> </td>												<td align="center"><input type="text" name="chequeNeftRno2" id="chequeNeftRno2" class="input_field_medium validate[required]" type="String" style="display:none"/></td>
										<td align="center"><input type="text" name="remarks2" id="remarks2" class="input_field_medium validate[required]" style="display:none"/></td>
										<td align="center"></td>
									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<td colspan="4" align="right"><input type="button" name="rst2" id="rst2" value="Reset"/></td>
						    <td colspan="4" align="right"><input type="submit" id="cancel" name="cancel" value="Save" onclick="set('cancel');return checkCancel();"/></td>
						</tr>
						<tr>
							<td>
								<input type="hidden" name="dispatch" id="dispatch"/>
								<input type="hidden" name="bedId" id="bedId"/>
								<input type="hidden" name="atidhiDetailsId" id="atidhiDetailsId"/>
								<input type="hidden" id="paymentTblLength" name="paymentTblLength" value="2">
							</td>
						</tr>
					</table>
			    </form>
			</div>
		</div>
	</body>
					  
</html>