<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%  Utility util = Utility.getInstance(); 
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
%>
<jsp:useBean id="searchVO" class="com.cgsl.neura.bean.IncomingInvoiceHeaderTbl" scope="request" />
<jsp:useBean id="header" class="com.cgsl.neura.bean.IncomingInvoiceHeaderTbl" scope="request" /> 
	<HEAD>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Invoice Verification ::..</title>
		
		<LINK href="css/tab.webfx.css " type=text/css rel=stylesheet>
		<script language="javaScript" type="text/javaScript" src="js/webfxlayout.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/webfxapi.js"></script>
		<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
		<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
		<script>
			$(function(){
				$(function() {
				  $('#invDate').datepicker({ 
					 	minDate: 0,
						dateFormat: 'dd/mm/yy',
						
				   });
				   $('#postDate').datepicker({ 
						minDate: 0,
						dateFormat: 'dd/mm/yy',
				   });
				   $('#baseDate').datepicker({ 
						minDate: 0,
						dateFormat: 'dd/mm/yy',
				   });
				   $('#dueDate').datepicker({ 
						minDate: 0,
						dateFormat: 'dd/mm/yy',
				   });
				});
			})
			function set(target){	
				document.invoiceForm.dispatch.value=target;		
			}
			function checkDateValue(fieldName){
				var basedate=document.getElementById("baseDate").value; 
				var postdate=document.getElementById("postDate").value;
				var selectDate = fieldName.value;
				var cDate1 = new Date()
				if(selectDate!=""){
					var cDate = new Date();
					var ffDate = new Date();
					var dateArr = selectDate.split("/");
					ffDate.setFullYear(dateArr[2],dateArr[1]-1,dateArr[0]);
					if(ffDate.getTime() > cDate.getTime()){
						alert("Date should not be a future date");
						fieldName.value = "";
						fieldName.focus();
						return false;
					}else{
						var zdate=document.getElementById("postDate").value;
						document.getElementById("baseDate").value= zdate;
						return false;
					}
				} 
				return true;
			}  
			function amountMinus(value){
				var balance=document.getElementById("totalPayble").value;
				var amount=document.getElementById("payAmount").value;
				var total=0;
				total=parseInt(balance)-parseInt(amount);
				document.getElementById("balance").value=total;
			}
			function getSaveValidation(){
				var purchaseoid=document.getElementById("poID").value;
				var transaction=document.getElementById("transaction").value;
				var invDate=document.getElementById("invDate").value;
				var postDate=document.getElementById("postDate").value;
				var baselinedate=document.getElementById("baseDate").value;
				var dueondate=document.getElementById("dueDate").value;
				var paymentmethod=document.getElementById("paymentMethod").value;
				var disType=document.getElementById("discountType").value;
				var payamount=document.getElementById("payAmount").value;
				var payblock=document.getElementById("paymentBlock").value;
				var glaccount=document.getElementById("gl").value;
				var currency=document.getElementById("currency").value;
				var balance=document.getElementById("balance").value;
				now=new Date();
				var ss=now.getDate()+"/"+(now.getMonth()+1)+"/"+now.getYear();
				var fdate = new Date();
				var frmArr = invDate.split("/");
				var fDate = new Date();
				var toArr = postDate.split("/");
				fDate.setFullYear(toArr[2],toArr[1]-1,toArr[0]);
				var frmArr = baselinedate.split("/");
				fdate.setFullYear(frmArr[2],frmArr[1]-1,frmArr[0]);
				var tDate = new Date();
				var toArr = dueondate.split("/");
				tDate.setFullYear(toArr[2],toArr[1]-1,toArr[0]);
				if(purchaseoid==0){
					alert("Provide Purchase Order ID");
					document.getElementById("PoID").focus();
					return false;
				}else if(transaction==""){
					alert("Select Transaction name:");
					document.getElementById("transaction").focus();
					return false;
				}else if(invDate==""){
					alert("Enter Invoice Date");	
					return false;
				}else if(postDate==""){
					alert("Enter posting date");
					return false;
				}else if(document.getElementById("invDate").value>ss){
					alert('Please Enter Correct Invoice Date');
					return false;
				}else if(document.getElementById("postDate").value>ss){
					alert('Please Enter Correct Posting Date');
					return false;
				}else if(fDate.getTime() < fdate.getTime()){
					alert("Posting Date should be greater than Invoice date");
					return false;
				}else if(baselinedate==""){
					alert("Please Provide BaseLine Date:");
					return false;
				}else if(dueondate==""){
					alert("Please Provide Due On Date:");
					return false;
				}else if(fDate.getTime() < fdate.getTime()){
					alert("Posting Date should be greater than Invoice date");
					return false;
				}else if(tDate.getTime() < fdate.getTime()){
					alert("Due On Date must be greater than BaseLine Date:");
					return false;
				}else if(payblock==""){
					alert("Please Select Payment Block:");
					return false;
				}else if(glaccount==""){
					alert("Please Select GL Account:");
					return false;
				}else if(payamount==""){
					alert("Please Provide Pay Amount:");
					document.getElementById("payAmount").focus();
					return false;
				}else if(currency==""){
					alert("Please Select Currency");
					document.getElementById("currency").focus();
					return false;
				}else if(balance!=0){
					alert("The Pay Balance Must be Clear");
					document.getElementById("payAmount").focus();
					return false;
				}else if(document.getElementById("totalPayble").value==0){
					alert("Total should not be Zero");
					return false;
				}
				return true;
			}
			function getFetchValidation(){
				var pid=document.getElementById("poID").value;
				if(pid==0){
					alert("Provide Purchase Order No");
					document.getElementById("poID").focus();
					return false;
				}
				return true;
			}
			function showInvoiceTransaction(){
				var flag=getSaveValidation();
				if(flag){ 
					document.getElementById('DrGLAmount').value=document.getElementById('payAmount').value;
					document.getElementById('GLDrCurrency').value=document.getElementById('currency').value;
					document.getElementById('GLDrPurchaseNo').value=document.getElementById('poID').value;
					document.getElementById('GLDrTaxCode').value='';
					document.getElementById('CrGLAmount').value=document.getElementById('payAmount').value;
					document.getElementById('GLCrCurrency').value=document.getElementById('currency').value;
					document.getElementById('GLCrPurchaseNo').value=document.getElementById('poID').value;
					document.getElementById('GLCrTaxCode').value='';
					document.getElementById('invoiceVerify').style.display="none";
					document.getElementById('invoiceTransaction').style.display	=	"table";
				}
			}
			function showInvoiceVerification(){
				document.getElementById('invoiceVerify').style.display="inline";
				document.getElementById('invoiceTransaction').style.display="none";
			}
			function calCheckTaxAmount(){
				var j=document.getElementById("checkcal").value;
				var bal=document.getElementById("balance").value;
				var sum=document.getElementById("balance").value;
				var bal1=0;
				var tablelen=document.getElementById("tablelength").value;
				var totamt=0;
				if(document.getElementById("calculatetax").checked==true){
					for(var i=1;i < tablelen; i++){
						var amount=document.getElementById('AmountX'+i).value;
						var tax=document.getElementById('taxcode'+i).value;
						if(tax==4){
							var cal=(amount * tax)/ 100;
							totamt+=cal;
						}else{
							var cal=(amount * tax)/ 100;
							totamt+=cal;
						}
					}
					document.getElementById("taxAmount").value=totamt;
					bal1=parseInt(bal)+totamt;
					document.getElementById("balance").value=bal1;
				}else{
					var bal1=document.getElementById("balance").value;
					var taxamount=document.getElementById("taxAmount").value;
					var bal2=bal1-taxamount;
					document.getElementById("balance").value= bal2;
					document.getElementById("taxAmount").value="";
				}
				return true;
			}
			function GetPONoFromChild(myValue){
				document.getElementById('poID').value=myValue;
				document.getElementById('poID').focus();
			}
			function GetValueFromChild(myValue){
				document.getElementById('poID').value=myValue;
				document.getElementById('poID').focus();
			}
			function GetValueFromChildSES(myValue){
				document.getElementById('poID').value=myValue;
				document.getElementById('poID').focus();
			}
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			} 
			function GetValueFromTransaction(myValue){
				document.getElementById("save").click(); 
			}
			function message(obj){
				var t=document.getElementById("transaction").value;
				if(t==""){
					alert("Please Select Transaction Type");
					document.getElementById("search").value="";
					document.getElementById("search").focus();
				}else if(t != ""){
					var message=obj;
					if(message=="PurchaseOrder"){
						document.getElementById("pobutton").style.display="table-row";
						document.getElementById("sebutton").style.display="none";
						document.getElementById("dcbutton").style.display="none";
					}else if(message=="DeliveryChallana"){
						document.getElementById("pobutton").style.display="none";
						document.getElementById("sebutton").style.display="table-row";
						document.getElementById("dcbutton").style.display="none";
					}else if(message=="ServiceEntrySheet"){
						document.getElementById("pobutton").style.display="none";
						document.getElementById("sebutton").style.display="none";
						document.getElementById("dcbutton").style.display="table-row";
					}
				}
			}
			function compareNetPrice(line){
				if(document.getElementById('netprice'+line).value==""){
					document.getElementById('netprice'+line).value=0;
				}
				if(parseInt(document.getElementById('netprice'+line).value)>parseInt(document.getElementById('netpriceOld'+line).value)){
					alert("Price cannot be greater that Old Price("+document.getElementById('netpriceOld'+line).value+")");
					document.getElementById('netprice'+line).value=0;
					return false;
				}
				if(document.getElementById('nar'+line).checked){
					document.getElementById('balance').value=parseInt(document.getElementById('balance').value)-parseInt(document.getElementById('AmountX'+line).value);
					document.getElementById('totalPayble').value=parseInt(document.getElementById('totalPayble').value)-parseInt(document.getElementById('AmountX'+line).value);
					document.getElementById('AmountX'+line).value=parseInt(document.getElementById('netprice'+line).value)*parseInt(document.getElementById('qty'+line).value);
					document.getElementById('balance').value=parseInt(document.getElementById('balance').value)+parseInt(document.getElementById('AmountX'+line).value);
					document.getElementById('totalPayble').value=parseInt(document.getElementById('totalPayble').value)+parseInt(document.getElementById('AmountX'+line).value);
				}else{
					document.getElementById('AmountX'+line).value=parseInt(document.getElementById('netprice'+line).value)*parseInt(document.getElementById('qty'+line).value);
				}
			}
			function calculate(){
				if(document.getElementById('taxAmount').value==""){
					document.getElementById('taxAmount').value=0;
				}
				if(document.getElementById('discountAmount').value==""){
					document.getElementById('discountAmount').value=0;
				}
				if(document.getElementById('payAmount').value==""){
					document.getElementById('payAmount').value=0;
				}
				var length=document.getElementById('tablelength').value;
				document.getElementById('totalPayble').value=0;
				document.getElementById('balance').value=0;
				var taxAmt=0.00;
				var disAmt=0.00;
				for(var line=1;line<=length;line++){
					if(document.getElementById('nar'+line).checked){
						document.getElementById('totalPayble').value=parseFloat(document.getElementById('totalPayble').value)+parseFloat(document.getElementById('AmountX'+line).value);
						document.getElementById('balance').value=parseFloat(document.getElementById('balance').value)+ parseFloat(document.getElementById('AmountX'+line).value);
						taxAmt=parseFloat(document.getElementById('taxcode'+line).value);
						disAmt=parseFloat(document.getElementById('disAmt'+line).value);
					}
				}
				document.getElementById('taxAmount').value=taxAmt;
				document.getElementById('discountAmount').value=disAmt;
				//Commented partially for maven by anil bcz in net price is inclusive of tax in PO
				//document.getElementById('totalPayble').value=parseFloat(document.getElementById('totalPayble').value)+parseFloat(document.getElementById('taxAmount').value)-parseFloat(document.getElementById('discountAmount').value)-parseFloat(document.getElementById('payAmount').value);
				//document.getElementById('balance').value=parseFloat(document.getElementById('balance').value)+parseFloat(document.getElementById('taxAmount').value)-parseFloat(document.getElementById('discountAmount').value)-parseFloat(document.getElementById('payAmount').value);
				document.getElementById('totalPayble').value=parseFloat(document.getElementById('totalPayble').value)-parseFloat(document.getElementById('payAmount').value);
				document.getElementById('balance').value=parseFloat(document.getElementById('balance').value)-parseFloat(document.getElementById('payAmount').value);
			}
			function calculateForCreditNote(){
				var length=document.getElementById('tablelength').value;
				document.getElementById('totalPayble').value=0;
				document.getElementById('payAmount').value=0;
				document.getElementById('balance').value=0;
				for(var line=1;line<=length;line++){
					if(document.getElementById('nar'+line).checked){
						if(document.getElementById('returnQty'+line).value!=""){
							var price=parseInt(document.getElementById('netprice'+line).value)*parseInt(document.getElementById('returnQty'+line).value)
							document.getElementById('totalPayble').value=parseInt(document.getElementById('totalPayble').value)+price;
							document.getElementById('balance').value=parseInt(document.getElementById('balance').value)+ price;
						}else{
							alert("Please Enter Goods Return Quantity");
							document.getElementById('returnQty'+line).focus();
							document.getElementById('nar'+line).checked=false;
						}
					}
				}
				//document.getElementById('totalPayble').value=parseInt(document.getElementById('totalPayble').value)+parseInt(document.getElementById('taxAmount').value)-parseInt(document.getElementById('discountAmount').value)-parseInt(document.getElementById('payAmount').value);
				document.getElementById('balance').value=parseInt(document.getElementById('balance').value)+parseInt(document.getElementById('taxAmount').value)-parseInt(document.getElementById('discountAmount').value)-parseInt(document.getElementById('payAmount').value);
			}
			function displayErrMsg(msg){
				alert(msg);
			}
			$(document).ready(function () {
		<%		if(request.getAttribute("status")!=null){
					String msg=(String)request.getAttribute("status");%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Invoice Verification', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
		<%		}
				SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
				String vendorId="";
				String docId="";
				if(request.getAttribute("Invoicebean")!=null){
					searchVO =(IncomingInvoiceHeaderTbl)request.getAttribute("Invoicebean");
					if(searchVO.getMasterVendorTbl()!=null){
						vendorId=searchVO.getMasterVendorTbl().getVendorId();
					}
					docId=searchVO.getDocumentId();
					if(searchVO.getSearch().equals("PurchaseOrder")){%>
						document.getElementById("pobutton").style.display="table-row";
		<%			}else if(searchVO.getSearch().equals("DeliveryChallana")){%>
						document.getElementById("sebutton").style.display="table-row";
		<%			}else if(searchVO.getSearch().equals("ServiceEntrySheet")){%>
						document.getElementById("dcbutton").style.display="table-row";
		<%			}
				}
				String pDate="";
				String dDate="";
				String iDate="";
				String bDate="";
				double amt=0.00;
				String text="";
				double payAmt=0.00;
				double discAmt=0.00;
				double unPlannedCost=0.00;
				String readonly="";
				if(request.getAttribute("InvoiceHeaderDetails")!=null){
					header =(IncomingInvoiceHeaderTbl)request.getAttribute("InvoiceHeaderDetails");
					readonly="readonly";
					iDate=sdf.format(header.getInvoiceDate());
					dDate=sdf.format(header.getDueOnDate());
					bDate=sdf.format(header.getBaseLineDate());
					pDate=sdf.format(header.getPostingDate());
					header.getPaymentBlock();
					header.getBalance();
					if(header.getTaxAmount()!=null){
						amt=header.getTaxAmount();
					}
					if(header.getText()!=null){
						text=header.getText();
					}
					if(header.getPayAmount()!=null){
						payAmt=header.getPayAmount();
					}
					if(header.getDiscountAmount()!=null){
						discAmt=header.getDiscountAmount();
					}
					if(header.getUnplannedDeliveryCost()!=null){
						unPlannedCost=header.getUnplannedDeliveryCost();
					}
				}
				if(request.getAttribute("InvoiceStatus")!=null){
					String InvoiceStatus1 =(String)request.getAttribute("InvoiceStatus");
				}
				HttpSession session2=request.getSession(false);
				ArrayList al=new ArrayList();
				if(request.getAttribute("InvoiceList")!=null){
					al=(ArrayList)request.getAttribute("InvoiceList");
				}%>
			});
		</script>  
		<script type="text/javascript">
			var articleMenu= new WebFXMenu;
			articleMenu.left  = 100;
			articleMenu.top   = 100;
			articleMenu.width = 100;
			articleMenu.add(new WebFXMenuItem("Tab Pane", "javascript:showArticleTab( \"main\" )"));
			articleMenu.add(new WebFXMenuItem("Usage", "javascript:showArticleTab( \"usage\" )"));
			articleMenu.add(new WebFXMenuItem("API", "javascript:showArticleTab( \"api\" )"));
			articleMenu.add(new WebFXMenuItem("Implementation", "javascript:showArticleTab( \"implementation\" )"));
			articleMenu.add(new WebFXMenuItem("Look &amp; Feel", "javascript:showArticleTab( \"looknfeel\" )"));
			articleMenu.add(new WebFXMenuItem("Payment Details", "javascript:showArticleTab( \"paymentdetails\" )"));
			articleMenu.add(new WebFXMenuItem("Demo", "demo.html"));
			articleMenu.add(new WebFXMenuSeparator);
			articleMenu.add(new WebFXMenuItem("Download", "http://webfx.eae.net/download/tabpane102.zip"));
			webfxMenuBar.add(new WebFXMenuButton("Article Menu", null, null, articleMenu));
			//webfxLayout.writeTitle("Tab Pane");
			webfxLayout.writeMenu();
			webfxLayout.writeDesignedByEdger();
			//var ksn=document.invoiceForm.payAmount.value;
		</script>
	</HEAD>
	<body>
		<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3> Save Invoice</h3>    
            </div>
		<form name="invoiceForm" action="invoiceVerfication.do" method=post>
			<div id="invoiceVerify" name="invoiceVerify">
				<table width="100%">
					<tr >
						<td width="25%"><strong>Transaction</strong><span class="mandatory">*</span></td>
						<td width="24%">
							<select id="transaction" name="transaction" class="input_field_mdropdown">
								<option value="">Select...</option>
						<% 		try{
									Hashtable ht= util.getTransactionTypeListForInvoice();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int transId=0;;
									 if(searchVO.getMasterTransactionTypesTbl()!=null){
										transId=searchVO.getMasterTransactionTypesTbl().getTransactionTypeId();
									 }
									if(listOfIds!=null){
										for(int i=0;i < listOfIds.size();i++){
											id = Integer.parseInt(listOfIds.get(i).toString());
											desc = ht.get(id).toString();		   
											if(id==transId){ %>
												<option value="<%=id%>" selected> <%=desc%></option>
						<%					}else{     %>
												<option value="<%=id%>" > <%=desc%></option>
						<%					}
										}
									}  
								} catch(Exception ex){ex.printStackTrace(); }  	%>  
							</select>
						</td>
						<td width="16%"><strong>Total</strong></td>
						<td width="44%"><input type="text" id="totalPayble" class="input_field_small" name="totalPayble" maxlength="12" size="16" readonly="readonly" onkeypress=" return noChars(event)" value="0"  /></td>
					</tr> 
					<tr >
						<td width="24%">
							<select id="search" name="search" onchange="message(this.value)" class="input_field_mdropdown">
								<option value="">Select...</option>
							<% if(searchVO.getSearch().equals("PurchaseOrder")) {%>
								<option selected value="PurchaseOrder">Purchase Order</option>
								<option value="DeliveryChallana">Delivery Challan</option>
								<option value="ServiceEntrySheet">Service Entry Sheet</option>
							<%} else if(searchVO.getSearch().equals("DeliveryChallana")) {%>
								<option value="PurchaseOrder">Purchase Order</option>
								<option selected value="DeliveryChallana">Delivery Challan</option>
								<option value="ServiceEntrySheet">Service Entry Sheet</option>
							<%} else if(searchVO.getSearch().equals("ServiceEntrySheet")) {%>
								<option value="PurchaseOrder">Purchase Order</option>
								<option value="DeliveryChallana">Delivery Challan</option>
								<option selected value="ServiceEntrySheet">Service Entry Sheet</option>
							<% } else {%>
								<option value="PurchaseOrder">Purchase Order</option>
								<option value="DeliveryChallana">Delivery Challan</option>
								<option value="ServiceEntrySheet">Service Entry Sheet</option>
							<% } %>
							</select>    &nbsp; 
							<INPUT type="button" id="pobutton" name="pobutton" style="display:none" value="...." onclick="MM_openBrWindow('purchaseOrderSearch.jsp','123','width=850,height=650')"/>
							<INPUT type="button" id="sebutton" name="sebutton" style="display:none" value="...."   onclick="MM_openBrWindow('deliveryChallanSearch.jsp','123','width=850,height=650')"/>
							<INPUT type="button" id="dcbutton" name="dcbutton" style="display:none" value="...." onclick="MM_openBrWindow('serviceEntrySheetSearch.jsp','123','width=850,height=650')"/>
						</td>
						<td width="22%">
							<input type="hidden" id="incomingInvoice" name="incomingInvoice" value=""  />
							<input type="hidden" id="amount" name="amount" value="" />
							<input type="text" id="poID" name="poID" maxlength=14 size="16" class="input_field_medium" value="<%=docId%>" />
							<input name="fetch" type="submit" id="fetch" value="Fetch.." onclick="set('fetch');return getFetchValidation();" />
						</td>
					  <td><strong>Balance</strong></td>
					  <td><input type="text" id="balance" name="balance" maxlength="12" class="input_field_small" size="16" readonly value="0" /></td>
					</tr> 
				</table>
		<%		if(al.size()>0){
				int transactioId=0;%>
				<table width="100%">
					<tr >
						<td><strong>Service Entity</strong></td>
						<td><%=searchVO.getServiceEntity()%>
							<input type="hidden" id="serviceEntity" name="serviceEntity" size="16" maxsize="10" readonly="readonly" value="<%=searchVO.getServiceEntity()%>" /></td>
						<td width="11%"><strong>Vendor</strong></td>
						<td width="44%"><%=vendorId%><input type="hidden" id="vendorID" name="vendorID" readonly="readonly" value="<%=vendorId%>" /></td>
					</tr>
				</table>
				<div style="width:100%; height:400px; overflow:scroll; border:1px solid">
					<table width="100%" name="surya" id="surya" border=2>
						<tr class="hder">
							<Th align="center">S.No</Th>
							<Th  align="center">Check</Th>
							<Th align=left>Material&nbsp;Description</Th>
							<Th align=left>PO Quantity</Th>
							<Th align=left>Order Unit</Th>	
							<Th align=left>Net Price</Th>
							<Th align=left>GR Quantity</Th>
							 <%if(searchVO.getMasterTransactionTypesTbl()!=null){
								transactioId=searchVO.getMasterTransactionTypesTbl().getTransactionTypeId();
								if(transactioId==1067){%>
							<Th align=left>Returning Goods</Th>		
						<%			} }%>
							<Th align=left>Amount</Th>
							<Th align=left>Tax Amount</Th>	
							<Th align=left>Location</Th>			
						</tr>
		<%		int j=1;
				long glAcc=0;
				Iterator it=al.iterator();
				
				while(it.hasNext()){	
					double tAmt=0.00;
					double dAmt=0.00;
					IncomingInvoiceHeaderTbl ivibean=(IncomingInvoiceHeaderTbl)it.next();
					if(ivibean.getTaxAmount()!=null){
						tAmt=ivibean.getTaxAmount();
					}
					if(ivibean.getDiscountAmount()!=null){
						dAmt=ivibean.getDiscountAmount();
					}
					double discountAmt=ivibean.getPOQunatity()*dAmt;
					double taxAmt=ivibean.getPOQunatity()*tAmt;
					glAcc=ivibean.getGl();
					System.out.println("mat Docid----"+ivibean.getMaterialDocID());%>
						<tr>
							<td><input type="hidden" id="sno" name="sno" size="3" value="<%=j%>"><%=j%></td>	
							<%if(searchVO.getMasterTransactionTypesTbl()!=null){
								transactioId=searchVO.getMasterTransactionTypesTbl().getTransactionTypeId();
								if(transactioId==1067){%>
							<td><input type="checkbox" id="nar<%=j%>" name="nar<%=j%>" onclick="calculateForCreditNote()" /></td>	
						<%			}else if(transactioId==1068){%>
							<td><input type="checkbox" id="nar<%=j%>" name="nar<%=j%>" onclick="calculate()" /></td>
						<%		}	}%>
							
							<td><%=ivibean.getMaterial()%></td>
							<td><%=ivibean.getPOQunatity()%></td>
							<td><%=ivibean.getOrderUnit()%></td>
							<td><input type="text" id="netprice<%=j%>" class="input_field_small" readOnly name="netprice<%=j%>" size=10  value="<%=ivibean.getPrice()%>" onblur="compareNetPrice(<%=j%>)" />
							<input type="hidden" id="netpriceOld<%=j%>" name="netpriceOld<%=j%>" size=10  value="<%=ivibean.getPrice()%>" /></td>
							<!--	<td><input type="checkbox" id="check" name="check" size="5" /></td>  -->
							<td><%=ivibean.getGoodsReceive()%></td><input type="hidden" id="qty<%=j%>" name="qty<%=j%>" value="<%=ivibean.getGoodsReceive()%>"/>
							<%if(searchVO.getMasterTransactionTypesTbl()!=null){
								transactioId=searchVO.getMasterTransactionTypesTbl().getTransactionTypeId();
								if(transactioId==1067){%>
							<td align=left><input type="text" id="returnQty<%=j%>" maxlength="10" class="input_field_small" name="returnQty<%=j%>" /></td>		
						<%			} }%>
							<td><input type="text" id="AmountX<%=j%>" name="AmountX<%=j%>" class="input_field_small" readonly maxlength="10" size=10 value="<%=ivibean.getAmount()%>" /></td>
							<td>
								<input type="text" id="taxcode<%=j%>" name="taxcode<%=j%>" class="input_field_small" readonly maxlength="10" size=10 value="<%=taxAmt%>" />
								<input type="hidden" id="disAmt<%=j%>" name="disAmt<%=j%>" class="input_field_small" readonly maxlength="10" size=10 value="<%=Math.abs(discountAmt)%>" /></td>
							<td><%=ivibean.getLocation()%></td>
							<input type="hidden" id="checkcal" name="checkcal" value="<%=j%>" />
							<input type="hidden" id="lineItemNo<%=j%>" name="lineItemNo<%=j%>" value="<%=ivibean.getLineItemNo()%>" />
							<input type="hidden" id="materialDocumentID<%=j%>" name="materialDocumentID<%=j%>" value="<%=ivibean.getMaterialDocID()%>" />
							<input type="hidden" id="incomingInvoiceID<%=j%>" name="incomingInvoiceID<%=j%>" value="<%=ivibean.getIncomingInvoiceId()%>" />
						</tr>
		<%			 j++; 
				}%>
					</table>
					<input type="hidden" id="tablelength" name="tablelength"  value="<%=al.size()%>"/>
					<div class="webfx-main-body" style="width:97%;">
					<!-- end WebFX Layout Includes -->
					<!-- begin tab pane -->
					<div class="tab-pane" id="article-tab">
					<script type="text/javascript">
						tabPane = new WebFXTabPane( document.getElementById( "article-tab" ), true );
					</script>
					<!-- begin Basic Data page -->
					<div class="tab-page" id="usage-page">
						<h2 class="tab">Basic Data</h2>
						<script type="text/javascript">
							tabPane.addTabPage( document.getElementById( "usage-page" ) );
						</script>
						<table width="100%">
							<tbody>
								<tr >
									<td width="8%" align=left>Invoice Date<span class="mandatory">*</span></td>
									<td width="25%"><input type="text" id="invDate"  <%=readonly%> size="14" class="input_field_small" value="<%=iDate%>" maxlength=10 name="invDate" />	
									</td>
								</tr>  
								<tr >
									<td align=left>Posting Date<span class="mandatory">*</span></td>
									<td ><input type="text" id="postDate" size="14" <%=readonly%> maxlength=10 name="postDate" class="input_field_small" value="<%=pDate%>" onBlur="return checkDateValue(this)" />
									</td>
								</tr>  
								<tr >
									<td align=left> Tax Amount</td>
									<td ><INPUT type="text" id="taxAmount" <%=readonly%> maxlength=8 size=8 class="input_field_small" name="taxAmount" onblur="calculate()" value="<%=amt%>" />	
									</td>
								</tr>
								<tr >
									<td align=left>Text </td>
									<td ><textarea name="text" style="overflow:auto" <%=readonly%> rows="2" cols="20" ><%=text%></textarea> </td>
								</tr>
							</tbody>
						</table>
					</div>
					<!-- end Basic Data tab -->
					<!-- begin Payment tab -->
					<div class="tab-page" id="api-page">
						<h2 class="tab">Payment</h2>
						<script type="text/javascript">
							tabPane.addTabPage( document.getElementById( "api-page" ) );
						</script>
						<table width="100%">
							<tbody>
								<tr >
									<td width="24%" align=left>Baseline Date<span class="mandatory">*</span></td>
									<td width="25%" ><input type="text" id="baseDate" size="14" maxlength=10 class="input_field_small" name="baseDate" value="<%=bDate%>" />
									</td>
									<td></td><td></td>
								</tr>  
								<tr >
									<td align=left>Due On<span class="mandatory">*</span></td>
									<td ><input type="text" id="dueDate" size="14" maxlength=10 name="dueDate" value="<%=dDate%>" class="input_field_small"/>
									</td>
									<td>Pay Terms<span class="mandatory">*</span></td>
									 <td>
										<select id="paymentTerms" name="paymentTerms" onchange="getPayTerms(this.value);" class="input_field_mdropdown">
											<option value="">Select...</option>
										 <% try{
												Hashtable ht= util.getPayTerms();
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												int id=0; String desc="";
												if(listOfIds!=null){
													for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString(); %>
															<option value="<%=id%>"> <%=desc%></option>
										<%		  	} 
												}
											}catch(Exception ex){ ex.printStackTrace();}  %>  
										</select> <br/><br/>&nbsp;<input type="text" id="paydays" name="paydays" value="" class="input_field_small" size="3" maxlength="2"> Days
										<input type="text" id="paypercentage" name="paypercentage" value="" size="3" maxlength="3" class="input_field_small" /> %
									</td>  	
								</tr>  
								<tr >
									<td align=left>Discount</td>
									<td ><input type="text" id="discountAmount" size="8" maxlength=8 name="discountAmount" class="input_field_small" onblur="calculate()" value="<%=discAmt%>" /></td>
									<td>Discount Type</td>
									<td>
										<select id="discountType" name="discountType" class="input_field_mdropdown">
											<option value="">Select...</option>
									<!--<option>Percentage</option>-->
								<%	if(header.getDiscountType()!=null ){ 
										if(header.getDiscountType().equals("Amount")){%>
											<option value="Amount" selected>Amount</option>
								<%	}}else{ %>
											<option value="Amount">Amount</option>
								<%	} %>
										</select>
									</td>
								</tr>
								<tr >
									<td align=left> Pmt Method<span class="mandatory">*</span></td>
									<td >
										<select id="paymentMethod" name="paymentMethod" class="input_field_mdropdown">
											<option value="Cash">Cash</option>
											<option value="Cheque">Cheque</option>
											<option value="BankTransfer">BankTransfer</option>
										</select>
									</td>
									<td>Pmt Block </td><td>
										<select id="paymentBlock" name="paymentBlock" class="input_field_mdropdown">
											<option value="">Select...</option>
								<%	System.out.println("pay block----"+header.getPaymentBlock());
									if(header.getPaymentBlock()!=null ){
									if(header.getPaymentBlock().equals("Free for Payment")){ %>
											<option value="Free for Payment" selected>Free for Payment</option>
								<%	}else{ %>
											<option value="Block for Payment" selected>Block for Payment</option>
								<%	} }else{ %>
											<option value="Block for Payment" selected>Block for Payment</option>
								<%	}%>
										</select>
									</td>
								</tr>
								<tr >
									<td align=left>Un Planned Delivery Cost</td>
									<td ><input class="textfield" id="unPlannedDeliveryCost" size="14" class="input_field_small" maxlength=12 name="unPlannedDeliveryCost" readonly  value="<%=unPlannedCost%>" />
									</td>
									<td>G/L </td>
									<td><input type="text" id="gl" readonly="readonly" size="18" name="gl" value="<%=glAcc%>" class="input_field_medium" /></td> 
								</tr>  	
							</tbody>
						</table>
					</div>
					<!-- end Payment tab -->
					<table width="100%">
						<tbody>
							<tr >
								<td width="20%" align=left>Pay Amount<span class="mandatory">*</span></td>
								<td width="20%" ><input type="text" id="payAmount" size="8" value="<%=payAmt%>" class="input_field_small" name="payAmount" maxlength="8" onblur="return amountMinus(value)" /><input type="hidden" id="pamount" name="pamount" value="<%//header.getPayAmount()%>" /></td>
								<td width="13%">Currency<span class="mandatory">*</span></td>
								<td width="29%">
									<select id="currency" name="currency" class="input_field_mdropdown">
										<option value="">Select...</option>
								<% 		try{
											Hashtable ht= util.getCurrencyList();
											ArrayList listOfIds =(ArrayList)ht.get("Ids");
											int id=0; String desc="";
											if(listOfIds!=null){
												for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString(); %>
								<% 					if(id==1001){%>
														<option value="<%=id%>" selected> <%=desc%></option>
								<%					} else { %>
														<option value="<%=id%>"> <%=desc%></option>
								<%					}
												} 
											}
										} catch(Exception ex){ex.printStackTrace();}  %>  
									</select>
								</td>	
							</tr>
							<tr>
								<Td>
									<input type="hidden" id="genDate" name="genDate" />
									<input type="hidden" id="generatedBy" name="generatedBy"  />
									<input type="hidden" id="genTime" name="genTime" />
								</td>
							</tr>
							<tr align="left">
								<TH height="27" colspan="3" align="right"><input type="reset" id="reset" name="reset" value="Reset"/>
									<input type="button" id="simulate" name="simulate" value="Simulate" onClick="showInvoiceTransaction()"/>
								</TH> 
					
							</tr> 
						</tbody>
					</table>
				</div>
				</div>
				</div>
	<%			}%>
			</div>
			<div style="width:100%; display:none; height:200px;  overflow:scroll; border:0px solid" id="invoiceTransaction" name="invoiceTransaction">
				<input type="hidden" id="transactionValue" name="transactionValue"  />
				<table width="100%" border="0">
					<tr class="hder">
						<td width="8%"><b><font size="2">Position</font></b></td>
						<td width="10%"><b><font size="2">A/C Type</font></b></td>
						<td width="12%"><b><font size="2">G/L A/C No.</font></b></td>
						<td width="10%"><b><font size="2">Description</font></b></td>
						<td width="10%"><b><font size="2">Posting Key</font></b></td>
						<td width="10%"><b><font size="2">Amount</font></b></td>
						<td width="10%"><b><font size="2">Currency</font></b></td>
						<td width="10%"><b><font size="2">Purchasing Doc.No.</font></b></td>
						<td width="10%"><b><font size="2">Tax Code</font></b></td>
					</tr>
		<%			ArrayList transactionlist=new ArrayList();
					if(request.getAttribute("transactionlist")!=null){
						transactionlist=(ArrayList)request.getAttribute("transactionlist");
						int loop=0;	
						Iterator transactionlistIT=transactionlist.iterator();
						while(transactionlistIT.hasNext()){
							MasterMmfiIntegrationTbl tBean=(MasterMmfiIntegrationTbl)transactionlistIT.next();	
							loop++;	%>
					<tr>
						<input type="hidden" readonly name="debitPostingKey" id="debitPostingKey" value="<%=tBean.getDebitPostingKey()%>" />
						<input type="hidden" readonly name="creditPostingKey" id="creditPostingKey" value="<%=tBean.getCreditPostingKey()%>" />
						<input type="hidden" readonly name="debitGLAccountID" id="debitGLAccountID" value="<%=tBean.getMasterGlAccountTblByDebitGlAccountId().getGlAccountId()%>" />
						<input type="hidden" readonly name="creditGLAccountID" id="creditGLAccountID" value="<%=tBean.getMasterGlAccountTblByCreditGlAccountId().getGlAccountId()%>" />
						<input type="hidden" readonly name="accountType" id="accountType" value="<%=tBean.getMasterGlAccountTblByDebitGlAccountId().getAccountType()%>" />
						<input type="hidden" readonly name="debitGLAccountDesc" id="debitGLAccountDesc" value="<%=tBean.getMasterGlAccountTblByDebitGlAccountId().getGlAccountShortDesc()%>" />
						<input type="hidden" readonly name="creditGLAccountDesc" id="creditGLAccountDesc" value="<%=tBean.getMasterGlAccountTblByCreditGlAccountId().getGlAccountShortDesc()%>" />
						<td><%=loop%></td>
						<td><%=tBean.getMasterGlAccountTblByDebitGlAccountId().getAccountType()%></td>
						<td><%=tBean.getMasterGlAccountTblByDebitGlAccountId().getGlAccountId()%></td>
						<td><%=tBean.getMasterGlAccountTblByDebitGlAccountId().getGlAccountShortDesc()%></td>
						<td><%=tBean.getDebitPostingKey()%>
						</td> 
						<td><input type="text" readonly name="DrGLAmount" id="DrGLAmount" size="5" class="input_field_small"/></td>
						<td><input type="text" readonly name="GLDrCurrency" id="GLDrCurrency" size="5" class="input_field_small"/></td>
						<td><input type="text" readonly name="GLDrPurchaseNo" id="GLDrPurchaseNo" size="15" class="input_field_medium"/></td>
						<td><input type="text" readonly name="GLDrTaxCode" id="GLDrTaxCode" size="5" class="input_field_small"/></td>
					</tr>
					<tr>
						<td><%=++loop%></td>
						<td><%=tBean.getMasterGlAccountTblByCreditGlAccountId().getAccountType()%></td>
						<td><%=tBean.getMasterGlAccountTblByCreditGlAccountId().getGlAccountId()%></td>
						<td><%=tBean.getMasterGlAccountTblByCreditGlAccountId().getGlAccountShortDesc()%></td>
						<td><%=tBean.getCreditPostingKey()%>
						</td>  
						<td><input type="text" readonly name="CrGLAmount" id="CrGLAmount" size="5" class="input_field_small"/></td>
						<td><input type="text" readonly name="GLCrCurrency" id="GLCrCurrency" size="5" class="input_field_small"/></td>
						<td><input type="text" readonly name="GLCrPurchaseNo" id="GLCrPurchaseNo" size="15" class="input_field_medium"/></td>
						<td><input type="text" readonly name="GLCrTaxCode" id="GLCrTaxCode" size="5" class="input_field_small"/></td>
					</tr>
		<%				}
					}%>  
				</table>
				<table width="100%" border="0">
					<tr>
						<td align="right"><input type="button" id="back" name="back" value="Back" onclick="showInvoiceVerification()"/>
							<input type="submit" id="post" name="post" value="Post" onclick="set('save');" />
						</td>
					</tr>
				</table>
			</div>
			<input type="hidden" name="dispatch" id="dispatch"/> 
			<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
		</form>
		</div>
		</div>
	</body>