<%@page import="com.cgsl.neura.finance.PaymentDAO"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.PaymentDetailsTbl" %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.MaterialGroupAmountVO" %>
<%@ page import="java.util.Date" %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%Utility util = Utility.getInstance();
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");%>
<jsp:useBean id="form" class="com.cgsl.neura.bean.PaymentDetailsTbl" scope="page" />
<head>
	<script language="javaScript" type="text/javascript" src="js/generic.js"></script>
	<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>	
	<script>	
		//<![CDATA[ 
		$(function(){
			$(function() {
			   $('#date').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
			});
		});//]]>
		//<![CDATA[ 
		$(function(){
			$(function() {
			   $('#cdate').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
			});
		});//]]>
		function MM_openBrWindow(theURL,winName,features) { //v2.0
			targetWin = window.open(theURL,winName,features);
			targetWin.focus();
		}
	<%
		TokenProcessor tp		=	TokenProcessor.getInstance();
		tp.saveToken(request);
	%>

		function set(target) { 
			document.corporate.dispatch.value=target; 
			if(target=='search') {
				$("#corporate")[0].submit();//Submit without validating
			}
		}	
		
		$(function() {
				$('#amtRecviDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
			});
		
		window.onload = function() {
		<%	 if(request.getAttribute("payerId")!=null && !request.getAttribute("payerId").equals("")){
		%>
					document.getElementById("payerPlanId").value	=	'<%=request.getAttribute("payerId").toString()%>'
					
		<%	}if(request.getAttribute("corporateGrp")!=null && !request.getAttribute("corporateGrp").equals("")){%>
					document.getElementById("corporateGroup").value	=	'<%=request.getAttribute("corporateGrp").toString()%>'
		<%	}
			if(request.getAttribute("patIId")!=null && !request.getAttribute("patIId").equals("")){%>
				document.getElementById("patientId").value	=	'<%=request.getAttribute("patIId").toString()%>'
		<%	}		
			String msg = "";
			if (request.getAttribute("status") != null) {
				msg = request.getAttribute("status").toString();%>
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Corporate', 
					message:  '<%=msg%>', 
					timeout:   2000 
				});
	<%		}%>
			$("#corporate").validationEngine({autoHidePrompt:true, autoHidePromptDelay:1000});
		}
		
		function addAmount(i){
			var amount	=	parseFloat(document.getElementById("amount").value);
			if(document.getElementById("pay"+i).checked){
				document.getElementById('disallowance'+i).readOnly = true;
				document.getElementById('discount'+i).readOnly = true;
				document.getElementById('tds'+i).readOnly = true;
				document.getElementById('amt1'+i).readOnly = true;
				var totAmt = amount	+ parseFloat(document.getElementById("payingAmount"+i).value);
				document.getElementById("amount").value		=	totAmt.toFixed(2);
			}else{
				document.getElementById('disallowance'+i).readOnly = false;
				document.getElementById('discount'+i).readOnly = false;
				document.getElementById('tds'+i).readOnly = false;
				document.getElementById('amt1'+i).readOnly = false;
				var totAmt = amount	- parseFloat(document.getElementById("payingAmount"+i).value);
				document.getElementById("amount").value		=	totAmt.toFixed(2);
			}
		}
		function check(){
			var	amount		=	parseFloat(document.getElementById("amount").value);
			var payAmount	=	parseFloat(document.getElementById("payAmount").value);
			if(amount <= 0.00){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Corporate Payment', 
					message:  'Amount should be more than zero', 
					timeout:   2000 
				});
				return false;
			}

			if(payAmount <	amount || payAmount >	amount){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Corporate Payment', 
					message:  'Sum of patients Amount must be equal to paying amount', 
					timeout:   2000 
				});
				return false;
			}
			return true;
		}
		function amountBalance(i){
			var disallowance=0.00;
			var discount=0.00;
			var deductions = 0.00;
			var tds = 0.00;
			var remainAmt = 0.00;
			var total = 0.00;
			var tot = 0.00;
			
			remainAmt = parseFloat(document.getElementById('remainAmt'+i).value);
			
			if(parseFloat(document.getElementById('disallowance'+i).value) >0){
				disallowance	=	parseFloat(document.getElementById('disallowance'+i).value);
			}
			if(parseFloat(document.getElementById('discount'+i).value)>0){
				discount = parseFloat(document.getElementById('discount'+i).value);
			}
			if(parseFloat(document.getElementById('tds'+i).value)>0){
				tds = parseFloat(document.getElementById('tds'+i).value);
			}
			if(parseFloat(document.getElementById('deductions'+i).value)>0){
				deductions = parseFloat(document.getElementById('deductions'+i).value);
			}
			tot = disallowance + discount + tds+deductions;
			total = parseFloat(remainAmt-tot);
			document.getElementById('amt1'+i).value =total;
			document.getElementById('payingAmount'+i).value=total;
		}
		function amountEnter(i){
			var amt = parseFloat(document.getElementById('amt1'+i).value);
			document.getElementById('payingAmount'+i).value=amt;
		}
		function resetForm(){
			$('#payerPlanId').val('');
			$('#corporateGroup').val('');
			$('#patList').empty();
			$('#amtRecviDate').val('');
			$('#paymentMode').val('');
			$('#bank').val('');
			$('#referenceNo').val('');
			$('#payAmount').val('');
			$('#optReferenceNo1').val('');
			$('#optReferenceNo2').val('');
		}
		
		
		function displayPartialPayment(result){
			var url="corporatePay.do?dispatch=partialPayment&invoiceNo="+result;
			var targetWin;
			if(getMobileOperatingSystem() === 'Android')
				targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:900; dialogHeight:650;');
			else
				targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:900; dialogHeight:650;');
			
		}
		
		
		$(function() {
			var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
			previousValue = "";
			$( "#patientId" ).autocomplete({
				minLength: 3,
				source: "ajaxAction.do?dispatch=searchIpdOPDEpisode",
				open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},		
				select: function( event, ui ) {
					$(" #patientId ").val( ui.item.id );
					document.getElementById("patientId").readOnly=true;
					return false;
				},
				change: function( event, ui ) {
					if(ui.item==null){
						document.getElementById("patientId").value='';
						document.getElementById("episodeId").value='';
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
					this.value = previousValue;
				} else {
					previousValue = this.value;
				}
			}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
				return $( "<li>" )
				.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+ "-" +item.episode+ "-" +item.openDate+ "-" +item.billNo+ "</a>" )
				.appendTo( ul );
				
			};
			changeStyle();
		//	exportExcel();
		});
		
		function resetPatientValues(){
			document.getElementById("patientId").value='';
			document.getElementById("patientId").readOnly=false;
		}
	
	function changeStyle()
	{
		$("#patList").dataTable({
			"columnDefs": [
		        {
		            "type" : "html",
		            "targets": ['no-sort'],
		            "orderable": false,
		        },
		    ],
			"oTableTools" : {
				"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
				"aButtons" : [ {
					"sExtends" : "xls",
					"sTitle" : "Corporate Payments",
					"bShowAll" : false
				} ]
			},					
			"bJQueryUI": true,
			"sDom": 'T<"clear">lfrtip',
			"sPaginationType": "full_numbers",
			"aoColumns": [	
				{ "sName": "S.No"  },
				{ "sName": "Patient Name"  },																	
				{ "sName": "Patient Id"  },																								
				{ "sName": "Pre Auth"  },	
				{ "sName": "Episode Id" },
				{ "sName": "Admission Date" },
				{ "sName": "Discharge Date" },
				{ "sName": "Bill No" },
				{ "sName": "Disc NO" },
				{ "sName": "Total Bill Amount" },
				{ "sName": "Patient Paid Amount" },
				{ "sName": "Credit Amount" },
				{ "sName": "Net Amount" },
				{ "sName": "co_payer_disc_amt" },
				{ "sName": "Paying Amount" },
				{ "sName": "TDS"},
				{ "sName": "Discount"},
				{ "sName": "Disallowance"},
				{ "sName": "Deductions"},
				{ "sName": "Remarks"},
				{ "sName": "Pay"}				
			]	
		});
	}	
	</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Corporate Payment</h3>    
				</div>
			<FORM name="corporate" id="corporate" action="corporatePay.do" method="post">
				<table width="100%" border="0">
					<tr>
						<td colspan="2">
							<table width="100%" border="0">
								<tr>
									<td width="50%" align="right">Corporate Group<span class="mandatory">*</span></td>
									<td width="50%" align="left">
										<select name="corporateGroup" id="corporateGroup" class="input_field_mdropdown validate[required]" onchange="getPayerPlan(this.value,'payerPlanId')">
											<option value=""> Select</option>
					<%	 					try{
												Hashtable ht		= 	util.getMsCustomerAccGroupList();
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String  id			=	"";
												String desc			=	"";
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();
														if(!id.equals("Z010")){%>
														<option value="<%=id%>" > <%=desc%></option>
													<%}
													}
												}
											} catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select> 
									</td>
								</tr>
								<tr>
									<td width="50%" align="right">Payer Name<span class="mandatory">*</span></td>
									<td width="10%" align="left">
										<select name="payerPlanId" id="payerPlanId" class="input_field_mdropdown validate[required]">
											<option value=""> Select</option>
					<%	 					try{
												Hashtable ht		= 	util.getCustomerListforAllTypes();
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String  id			=	"";
												String desc			=	"";
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();
														if(!id.equals("0110000006")){%>
														<option value="<%=id%>" > <%=desc%></option>
													<%}
													}
												}
											} catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select> 
										
									</td>
								</tr>
								<tr>
									<td width="50%" align="right">Patient ID</td>
									<td>
										<input type="text" class="input_field_medium validate[optional,custom[onlyLetterNumber]]" id="patientId" maxlength="14" size="20" name="patientId" value="" />
										<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetPatientValues()"/>
										<input 	name="fetch" type="submit" 	value="Search" id="fetch" onclick="set('search');" />
									</td>
								
								</tr>
							</table>
							<!--<input type="button" name="EXCEL" id="btnExport" value="Excel Export" align="right" style="text-align: right;float:right;"/>-->
							<div id="titletxt">
								<h3>Corporate Payments</h3>    
							</div>
							<table width="100%" border="0" id="patList" class="display">	
								<%if(request.getAttribute("list")!=null){
									ArrayList	al		= 	new ArrayList();
									al					=	(ArrayList)request.getAttribute("list");
									%>						
									<thead>
									<tr class="hder">
										<th>S.No</th>
										<th>Patient Name</th>
										<th>Patient ID</th>
										<th>Ref No</th>
										<th>Episode ID</th>
										<th>Admission Date</th>
										<th>Discharge Date</th>
										<th>Bill No</th>
										<th>Total Bill Amount</th>
										<th>Discount Amount</th>
										<th>Net Bill Amount</th>
										<th>Patient Paid Amount</th>
										<th>Credit Amount Payable</th>
										<th>Co Payer Discount</th>											
										<th>Paying Amount</th>
										<th>TDS</th>
										<th>Corporate Discount</th>
										<th>Disallowance</th>
										<th>Deductions</th>
										<th>Remarks</th>		
										<th>Pay</th>
										<!-- <th>Partial Payment Details</th> -->
									</tr>
								</thead>
								<tbody>
								<%
									if(al.size()!=0){
										for(int i=1;i<=al.size();i++){
											PaymentDetailsTbl	bean = new PaymentDetailsTbl();
											bean	=	(PaymentDetailsTbl)al.get(i-1);
											if(bean!=null){
												String disDate	=	"";
												String preAutho	=	"";
												Date dischargeDate = null;
												if(bean.getPatientDetailsTbl()!=null && bean.getEpisodeDetailsTbl()!=null){
																				
													disDate	=	(String)util.getSingleColumnFromTblWithTwoConditions("generatedDate","FinancialDischargeTbl","patientDetailsTbl.patientId",bean.getPatientDetailsTbl().getPatientId(),"episodeDetailsTbl.episodeId",bean.getEpisodeDetailsTbl().getEpisodeId());
													if(disDate!=null && !disDate.equals("")){
														dischargeDate = formatter.parse(disDate);
													}
													preAutho	=	util.getActivePayerPlanForPatientRank(bean.getPatientDetailsTbl().getPatientId(),bean.getEpisodeDetailsTbl().getEpisodeId());
													if(preAutho!=null){
													
													}else{
														preAutho	=	"";
													}
												}%>
												 
												<tr>
													<td  align="center"><%=i%></td>
													<%if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getFirstName()!=null && !bean.getPatientDetailsTbl().getFirstName().equals("")){ %>
														<td  align="center"><%=bean.getPatientDetailsTbl().getFirstName()%></td>
													<%}else{%>
														<td  align="center"></td>
													<%} %>
													<%if(bean.getPatientDetailsTbl()!=null && bean.getPatientDetailsTbl().getPatientId()!=null && !bean.getPatientDetailsTbl().getPatientId().equals("")){ %>
														<td  align="center"><%=bean.getPatientDetailsTbl().getPatientId()%></td>
														<input type="hidden" name="length" id="length" value="<%=al.size()%>">
														<input type="hidden" id="patientId<%=i%>" name="patientId<%=i%>" value="<%=bean.getPatientDetailsTbl().getPatientId()%>"/>
													<%} %>
													<!--pre Auth-->
													<td  align="right" id="preauth<%=i%>"><%=preAutho%></td>
													<%if(bean.getEpisodeDetailsTbl()!=null && bean.getEpisodeDetailsTbl().getEpisodeId()!=null && !bean.getEpisodeDetailsTbl().getEpisodeId().equals("")){ %>
														<td  align="center"><%=bean.getEpisodeDetailsTbl().getEpisodeId()%></td>
														<!-- Admission Date -->
														<td  align="center"><%=sdf.format(bean.getEpisodeDetailsTbl().getGeneratedDate())%></td>
														<!--Discharge Date-->
													<%if(dischargeDate != null){ %>
													<td  align="right" id="disdate<%=i%>"><%=sdf.format(dischargeDate)%></td>
													<%} else { %>
													<td></td>
													<%} %>
														<input type="hidden" id="episodeId<%=i%>" name="episodeId<%=i%>" value="<%=bean.getEpisodeDetailsTbl().getEpisodeId()%>"/>
													<%} %>
													<%if(bean.getReceiptId()!=null ){ %>
													<!-- Bill No -->
														<td  align="center"><%=bean.getReceiptId()%></td>														
													<%}else{%>
														<td  align="center"></td>
													<%} %>
													<!--<td  align="right" id="paid<!--%=i%>"><!--%=bean.getPartialPaidAmt()%></td>--><!--partial paid Amount -->
													<%if(bean.getTotalBillAmount()!=null ){ %>
													<!-- Total Bill Amount -->
														<td  align="right" id="totalBillAmount<%=i%>"><%=bean.getTotalBillAmount()%></td>
													<%}else{%>
														<td  align="right"></td>
													<%} %>
													<%if(bean.getDiscountAmount() != null ){ %>
													<!-- discount Bill Amount -->
														<td  align="right" id="discountAmt<%=i%>"><%=bean.getDiscountAmount()%></td>
													<%}else{%>
														<td  align="right"></td>
													<%} %>
													<!-- Net Amount -->
													<%if(bean.getDiscountAmount() != null ){ %>
													<td align="right" id="remain<%=i%>"><%=bean.getTotalAmount() - bean.getDiscountAmount()%></td>
													<%}else{%>
														<td  align="right"></td>
													<%} %>
													<%if(bean.getPatientPaidAmount()!=null ){ %>
													<!-- Patient Paid Amount -->
														<td  align="right" id="patientPaidAmount<%=i%>"><%=bean.getPatientPaidAmount()%></td>
													<%}else{%>
														<td  align="right"></td>
													<%} %>
													<!--Credit amount -->
													<td align="right" id="credit<%=i%>"><%=bean.getTotalAmount()%></td>
													<td align="right" id="coPayerDiscAmt<%=i%>"><%=bean.getTotalDiscount()%></td>
													
													<!--paying Amount-->
													<%-- <td align="center"><input type="text" id="amt1<%=i%>" name="amt1<%=i%>"  size="10%" class="input_field_small validate[custom[amount]]" style="direction:RTL;" value="<%=bean.getTotalAmount() - bean.getPartialPaidAmt()%>" onBlur="amountEnter(<%=i%>)"/></td>
													<input type="hidden" id="payingAmount<%=i%>" name="payingAmount<%=i%>" value="<%=df.format(bean.getTotalAmount() - bean.getPartialPaidAmt())%>"/> --%>
													<!--  added code -->
													<td align="center"><input type="text" id="amt1<%=i%>" name="amt1<%=i%>"  size="10%" class="input_field_small validate[custom[amount]]" style="direction:RTL;" value="<%=bean.getTotalAmount()-bean.getTotalDiscount()%>" onBlur="amountEnter(<%=i%>)"/></td>
													<input type="hidden" id="payingAmount<%=i%>" name="payingAmount<%=i%>" value="<%=bean.getTotalAmount()-bean.getTotalDiscount()%>"/>
													<!--TDS-->
													<td align="center"><input type="text" size="10%" id="tds<%=i%>" name="tds<%=i%>" class="input_field_medium validate[custom[amount]]" onBlur="amountBalance(<%=i%>)" /></td>
													<!-- Discount-->
													<td align="center"><input type="text" size="10%" id="discount<%=i%>" class="input_field_medium validate[custom[amount]]" name="discount<%=i%>" onBlur="amountBalance(<%=i%>)" /></td>
													<!--DisAllowance-->
													<td align="center"><input type="text" size="10%"id="disallowance<%=i%>" class="input_field_medium validate[custom[amount]]" name="disallowance<%=i%>" onBlur="amountBalance(<%=i%>)"/></td>
													
													<!--Deductions-->
													<td  align="center"><input type="text" size="10%"id="deductions<%=i%>" class="input_field_medium validate[custom[amount]]" name="deductions<%=i%>" onBlur="amountBalance(<%=i%>)"/></td>
													<!--Remarks-->
													<td align="center"><textarea id="remark<%=i%>" class="input_field_medium" name="remark<%=i%>" rows="3" cols="40"></textarea></td>
													
													<!--<td  align="center" id="amt1<%=i%>"><%=bean.getTotalAmount()%></td>-->
														<!--display paying amount  -->							
													<input type="hidden" id="creditAmt<%=i%>" name="creditAmt<%=i%>" value="<%=bean.getTotalAmount()-bean.getTotalDiscount()%>"/>
													<%-- <input type="hidden" id="paidAmt<%=i%>" name="paidAmt<%=i%>" value="<%=df.format(bean.getPartialPaidAmt())%>"/> --%>
													<!--  added code -->
													<input type="hidden" id="paidAmt<%=i%>" name="paidAmt<%=i%>" value="<%=bean.getTotalAmount()-bean.getTotalDiscount()%>"/>
													<%-- <input type="hidden" id="remainAmt<%=i%>" name="remainAmt<%=i%>" value="<%=df.format(bean.getTotalAmount() - bean.getPartialPaidAmt())%>"/> --%>
													<!--  added code -->
													<input type="hidden" id="remainAmt<%=i%>" name="remainAmt<%=i%>" value="<%=bean.getTotalAmount()-bean.getTotalDiscount()%>"/>
													<input type="hidden" id="receiptId<%=i%>" name="receiptId<%=i%>" value="<%=bean.getReceiptId()%>"/>
													<td align="center"><input type="checkbox" id="pay<%=i%>" name="pay<%=i%>" onclick="addAmount(<%=i%>)"/>
													
													<input type="text" id="invoice<%=i%>" name="invoice<%=i%>" value="<%=bean.getInvoiceSpNo()%>" readonly/> </td>
												</tr>
												 
											<%} 
										}
									}%>
									</tbody>
									<tfoot>
									<tr>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td width="20%">Total Amount</td>
									<td><input type="text" id="amount" name="amount"  readonly="readonly" class="input_field_small" size="15" value="0.00"/></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									</tr>
									</tfoot>
							</table>
							<br></br>
							<div id="titletxt">
								<h3>Payment Details</h3>    
							</div>
							<table width="100%" border="0" id="paymentTbl" class="display">
								<thead>	
									<tr class="hder">
										<td>Amount Received Date<span class="mandatory">*</span></td>
										<td>Payment Mode<span class="mandatory">*</span></td>
										<td>Bank Name<span class="mandatory">*</span></td>
										<td>Reference Number<span class="mandatory">*</span></td>
										<td>Amount<span class="mandatory">*</span></td>
										<td>Optional Reference 1</td>
										<td>Optional Reference 2</td>
									</tr>
								</thead>
								<tbody>
									<tr>
									<td><input type="text" id="amtRecviDate" name="amtRecviDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" value=""/></td>
									<td align="center">
										<select name="paymentMode" id="paymentMode" class="input_field_mdropdown validate[required]">
											<option  value="" >Select</option>
											<option value="cheque">Cheque</option>
											<option value="onlineTrn">Online Transcation</option>
										</select>
									</td>
									<td align="center">
										<select id="bank" name="bank" class="input_field_mdropdown validate[required]">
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
													<%}
													} catch (Exception ex) {
														ex.printStackTrace();
											}%>
										</select>
									</td>
									<td><input type="text" id="referenceNo" name="referenceNo" class="input_field_medium validate[required]" value=""/></td>
									<td><input type="text" id="payAmount" name="payAmount" class="input_field_medium validate[required,custom[amount]]" value=""/></td>
									<td><input type="text" id="optReferenceNo1" name="optReferenceNo1" class="input_field_medium validate[optional,custom[amount]]" style="direction:RTL;" value=""/></td>
									<td><input type="text" id="optReferenceNo2" name="optReferenceNo2" class="input_field_medium validate[optional,custom[amount]]" style="direction:RTL;" value=""/></td>
									</tr>
								</tbody>
							</table>		
							<% }%>
							
							<table width="100%" border="0">
							<tr>
										<td colSpan="15" align="right">											
											<!--  <input type="submit" id="save" name="save" value="Save" onclick="set('save'); return check();">  -->
											<!--  saveCorporatePayment -->
											<input type="submit" id="save" name="save" value="Save" onclick="set('saveCorporatePayment'); return check();">
											<!-- <input type="submit" id="reset" name="reset" onclick="set('reset');" value="Reset" /> -->
											<input 	type="button" id="reset" name="reset" onclick="resetForm();" value="Reset" />
										</td>
									</tr>
							</table>
							<table width="100%" border="0">			
								<tr>
									<input type="hidden" id="dispatch" name="dispatch">
									<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								</tr>
							</table>
						</td>
					</tr>		
				</table>			
			</form>
		</div>
		</div>
	</body>