<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.GoodsInventoryReceivedInputVO" %>
<%@ page import="com.cgsl.neura.bean.GoodsReceiveHeaderTbl" %>
<%@ page import="com.cgsl.neura.bean.GoodsReceiveItemTbl" %>

<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.HashMap"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.DecimalFormat"%>
<jsp:useBean id="pbean" class="com.cgsl.neura.bean.GoodsReceiveHeaderTbl" scope="page" />
<% Utility util = Utility.getInstance(); 
DecimalFormat df     	= 	new DecimalFormat("#0.00");%>	
<%
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request);
SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
SimpleDateFormat tsdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
HttpSession grnlist=request.getSession();
ArrayList al=null; 
int totalLines=0;
if(request.getAttribute("GRNList")!=null){
	al=(ArrayList)request.getAttribute("GRNList");
	totalLines=al.size();
	grnlist.setAttribute("GRNList",al);
}
%>

<SCRIPT LANGUAGE="JavaScript" type="text/javascript" SRC="js/timepicker.js"></SCRIPT>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
<script>
		<%if(request.getAttribute("mess")!=null) {      %>
				alert("<%=request.getAttribute("mess")%>");
		<% 	} 	%>
		<%if(request.getAttribute("grnreceiptId")!=null && !request.getAttribute("grnreceiptId").equals("")){
			String recId	=	request.getAttribute("grnreceiptId").toString();%>
			printFile('<%=recId%>');
		<%}%>
		function printFile(receiptId){
			wind = window.open("Prints/GRPurchaseOrder"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind.window.focus();
		}
		$(document).ready(function () {
			    $('#goodsinventory').on('keydown', function(e) {
				if (e.key === 'Enter') { 
					e.preventDefault(); // Prevent form submission
					return false; // Optional: Stop further event propagation
				}
			});
			<%	HttpSession userses1=request.getSession(false);	
				String grnId="";
				if(request.getAttribute("grnbean")!=null){
					pbean = (GoodsReceiveHeaderTbl)request.getAttribute("grnbean");%>
					$("#documentdate").val('<%=sdf.format(pbean.getDocumentDate())%>');
					$("#postingdate").val('<%=sdf.format(pbean.getPostingDate())%>');
					$("#deliveryno").val(`<%=pbean.getChallanNo()%>`);
					$("#movementType").val('<%=pbean.getMasterMovementTypeTbl().getMovementTypeDesc()%>');
					$("#grnid").val('<%=pbean.getMaterialDocumentId()%>');
					$("#genDate").val('<%=sdf.format(pbean.getGeneratedDate())%>');
					$("#genTime").val('<%=tsdf.format(pbean.getGeneratedTime())%>');
					$("#genBy").val('<%=pbean.getGeneratedBy()%>');
					$("#grandTot").val('<%=pbean.getGrossAmount()%>');
					$("#disTot").val('<%=pbean.getTotdisAmt()%>');
					$("#totAfterDisc").val('<%=(pbean.getGrossAmount()-pbean.getTotdisAmt())%>');
					 $("#sgstTot").val('<%=pbean.getTotalSgstAmt()%>');
					 $("#cgstTot").val('<%=pbean.getTotalCgstAmt()%>');
					 $("#igstTot").val('<%=pbean.getTotalIgstAmt()%>');
					<%-- $("#vatTot").val('<%=pbean.getTotVatAmt()%>');
					$("#serviceTot").val('<%=pbean.getTotServiceAmt()%>'); --%>
					$("#handlingCharges").val('<%=pbean.getHandlingCharges()%>');
					$("#poId").val('<%=pbean.getDocumentId()%>');
					$("#paymentMode").val('<%=pbean.getPaymentMode()%>');
					//alert("====="+"<%=pbean.getApprovalFlag()%>");
					//Added by srikar
                    if("<%=pbean.getApprovalFlag()%>"==1){
						document.getElementById("update").style.display="none";
						document.getElementById("paymentMode").style.pointerEvents = "none";
                       
                    }else{
						document.getElementById("paymentMode").style.pointerEvents = "unset";					   
					}
					//End here
					<%if(pbean.getFreight()!=null){%>
						$("#others").val('<%=pbean.getFreight()%>');
					<%}%>
					$("#totAmt").val('<%=pbean.getNetAmt()%>');
					<%	if(pbean.getRemarks()!=null){  %>
							$("#remarks").val('<%=pbean.getRemarks()%>');
					<%  }if(pbean.getMaterialDocumentId()!=null){
								grnId=pbean.getMaterialDocumentId();
					}%>
			<%	} if(request.getAttribute("GRNList")!=null){%>
						document.getElementById('grnid').readOnly=true;
			<%	}%>
		});
		function GetGRNNoFromChild(id){
			document.getElementById('grnid').value=id;
		}
		function set(target){
			
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000)
			document.goodsinventory.dispatch.value=target;
		}
		function dynCalendar(num) {		
			$('#dateofpro'+num).datepicker({ 
				/*maxDate: new Date,
				dateFormat: 'dd/mm/yy',*/
				dateFormat: 'dd/mm/yy',
				maxDate: new Date,
				changeMonth: true,
				changeYear: true,
				yearRange: "-100:+0",
			});
			$('#expirydate'+num).datepicker({ 
				/*minDate: new Date,
				dateFormat: 'dd/mm/yy',*/
				dateFormat: 'dd/mm/yy',
				minDate: new Date,
				changeMonth: true,
				changeYear: true,
				yearRange: "-100:+5",
			});
		}
		function getCalculation(line) {
				//alert("getCalculation");
				var size 		=	document.getElementById('grnTableLength').rows.length-1;
				var totalAmount =	0;
				var discountAmt =	0;
				var vat 		=	0;
				var sgst         =0;
                var  cgst        =0;   
                 var    igst	=0;			 
				var amount 		=	0;
				var serviceVat	=	0;
				var totAfterDisc=	0;
				//var grnTotalPrice=	0;
				
				var lineIdArray=[];
				$('#grnTableLength tr').each(function() {
				var columns = $(this).find('td');
				columns.each(function() {
				var lineNumberbox = $(this).find('input:checkbox');
						if(lineNumberbox.is(":checked"))
						{
							 var lineId=lineNumberbox.attr('id');
							 var lineNumber=lineId.match(/\d+/);
							 lineIdArray.push(lineNumber);
						}
				   });
				});
				
				var maxLineNumOfTable    = Math.max.apply(Math,lineIdArray);
				var minLineNumberOfTable = Math.min.apply(Math,lineIdArray);
				
				for(var i=minLineNumberOfTable;i<=maxLineNumOfTable;i++) {
					if(document.getElementById('lineNo'+i)!=null && document.getElementById('lineNo'+i).checked){
						if(document.getElementById('rate'+i).value != "") {
					
							if(document.getElementById('qtyreceived'+i).value!="" && document.getElementById('purcRate'+i).value!="" && document.getElementById('purcRate'+i).value!=null){
								amount	=	parseFloat(document.getElementById('qtyreceived'+i).value)*parseFloat(document.getElementById('purcRate'+i).value);
							}
							totalAmount	=	parseFloat(totalAmount)+parseFloat(amount);
							if(document.getElementById('discount'+i).value!=""){
								discountAmt    = parseFloat(discountAmt)+parseFloat(document.getElementById('discount'+i).value);
							}
							/* if(document.getElementById('vatPrice'+i).value!=""){
								vat    = parseFloat(vat)+parseFloat(document.getElementById('vatPrice'+i).value);
							}
							if(document.getElementById('serviceTaxAmt'+i).value!=""){
								serviceVat    = parseFloat(serviceVat)+parseFloat(document.getElementById('serviceTaxAmt'+i).value);		
							} */
							if(document.getElementById('Sgstamount'+i).value!=""){
								sgst    = parseFloat(sgst)+parseFloat(document.getElementById('Sgstamount'+i).value);
							}
							if(document.getElementById('Cgstamount'+i).value!=""){
								cgst    = parseFloat(cgst)+parseFloat(document.getElementById('Cgstamount'+i).value);
							}
							if(document.getElementById('Igstamount'+i).value!=""){
								igst    = parseFloat(igst)+parseFloat(document.getElementById('Igstamount'+i).value);
							}
						}
					}
				}
				totAfterDisc	=	parseFloat(totalAmount)-parseFloat(discountAmt);
				document.getElementById('grandTot').value 		=	totalAmount.toFixed(2);
				document.getElementById('disTot').value   		=	discountAmt.toFixed(2);
				document.getElementById('totAfterDisc').value 	=	totAfterDisc.toFixed(2);
				document.getElementById('sgstTot').value   		=	sgst.toFixed(2);
				document.getElementById('cgstTot').value   		=	cgst.toFixed(2);
				document.getElementById('igstTot').value   		=	igst.toFixed(2);
				//document.getElementById('vatTot').value   		=	vat.toFixed(2);
				//document.getElementById('serviceTot').value 	=	serviceVat.toFixed(2);
				//document.getElementById('grnTotalPrice').value 	=	grnTotalPrice.toFixed(2);
				var n = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value);
				var n1 =  n + parseFloat(document.getElementById('cgstTot').value);
			    var n2=  n1	+parseFloat(document.getElementById('igstTot').value);
				document.getElementById('totAmt').value   = n2.toFixed(2); 
		}
		var iteration;
		function checkqty(qty,poqty,id,tqty){
				var lineIdArray=[];
				$('#grnTableLength tr').each(function() {
				var columns = $(this).find('td');
				columns.each(function() {
				var lineNumberbox = $(this).find('input:checkbox');
						if(lineNumberbox.is(":checked"))
						{
							 var lineId=lineNumberbox.attr('id');
							 var lineNumber=lineId.match(/\d+/);
							 lineIdArray.push(lineNumber);
						}
				   });
				});
		
				var maxLineNumOfTable=Math.max.apply(Math,lineIdArray);
				var minLineNumberOfTable=Math.min.apply(Math,lineIdArray);
				
				var matDesc = document.getElementById("materialdesc"+(id.match(/\d+/))).innerHTML;
				var purcRate = document.getElementById("purcRate"+(id.match(/\d+/))).value;
				var qtyDelivered;//poqty
				var qtyreceived;
				var tqty1=0.0;//totalqty
				var prevousqty;
				
				for(var i=minLineNumberOfTable;i<=maxLineNumOfTable;i++){
					if(document.getElementById("materialdesc"+i)!=null && document.getElementById("materialdesc"+i).innerHTML!="undefined" && document.getElementById("materialdesc"+i).innerHTML!=null && document.getElementById("materialdesc"+i).innerHTML!="NaN" &&
						document.getElementById("purcRate"+i)!=null && document.getElementById("purcRate"+i).innerHTML!="undefined" && document.getElementById("purcRate"+i).innerHTML!=null && document.getElementById("purcRate"+i).innerHTML!="NaN"){
					   var tmpMatdesc = document.getElementById("materialdesc"+i).innerHTML;
					   var tmppurcRate = document.getElementById("purcRate"+i).value;
					   if(tmpMatdesc==matDesc && tmppurcRate==purcRate){
							if(document.getElementById("qtyreceived"+i)!=null && document.getElementById("qtyreceived"+i).value!="NaN" && document.getElementById("qtyreceived"+i).value!=""){  
								qtyreceived=document.getElementById("qtyreceived"+i).value;	
							}else{
								qtyreceived=0.0;
							}
							if(document.getElementById("qtyDelivered"+i)!=null){
								qtyDelivered=document.getElementById("qtyDelivered"+i).value;
							}
							tqty1=parseInt(tqty1)+parseInt(qtyreceived);
						}
					}
					
				}
				if(parseInt(tqty1) > parseInt(qtyDelivered)){
					alert("GR Qty Exceeds PO Qty by "+(parseInt(tqty1)-parseInt(qtyDelivered)));
					document.getElementById("qtyreceived"+(id.match(/\d+/))).value="";
					document.getElementById("totQtyWithFreeQty"+(id.match(/\d+/))).value="";
					document.getElementById("qtyreceived"+(id.match(/\d+/))).focus();
				}  
					
		}
		function changeAmtBasedOnRecvQty(recevQty,poOrderedQty,totalDiscAmt,iteration,totalSgstAmt,totalCgstAmt,totalIgstAmt){
         
			if(totalDiscAmt!="" && recevQty!="" && parseFloat(totalDiscAmt)>0 ){
				var purrate =document.getElementById('purcRate'+iteration).value;
				var discper =document.getElementById('dicountPercentage'+iteration).value;
				discAmt = (((parseFloat(recevQty)*parseFloat(purrate))*discper))/100;
				document.getElementById('discount'+iteration).value = discAmt.toFixed(2);
			}else{
				document.getElementById('discount'+iteration).value = "";
			}
			//ADDED FOR GRN
			
			if(totalSgstAmt!="" && recevQty!="" && parseFloat(totalSgstAmt)>0){
				var purrate =document.getElementById('purcRate'+iteration).value;
				var sgstper =document.getElementById('Sgstpercentage'+iteration).value;
				var   discAmt =document.getElementById('discount'+iteration).value; 
			sgstAmt = (((parseFloat(recevQty)*parseFloat(purrate))-discAmt)*sgstper)/100;
				document.getElementById('Sgstamount'+iteration).value = sgstAmt.toFixed(2);
			}else{
				document.getElementById('Sgstamount'+iteration).value = "";
			}
			
			if(totalCgstAmt!="" && recevQty!="" && parseFloat(totalCgstAmt)>0){
				var purrate =document.getElementById('purcRate'+iteration).value;
					var cgstper =document.getElementById('Cgstpercentage'+iteration).value;
					var   discAmt =document.getElementById('discount'+iteration).value; 
					cgstAmt = (((parseFloat(recevQty)*parseFloat(purrate))-discAmt)*cgstper)/100;
						document.getElementById('Cgstamount'+iteration).value = cgstAmt.toFixed(2);
					}else{
						document.getElementById('Cgstamount'+iteration).value = "";
					}
				if(totalIgstAmt!="" && recevQty!="" && parseFloat(totalIgstAmt)>0){
				  var purrate =document.getElementById('purcRate'+iteration).value;
					var igstper =document.getElementById('Igstpercentage'+iteration).value;
					var   discAmt =document.getElementById('discount'+iteration).value; 
					igstAmt = (((parseFloat(recevQty)*parseFloat(purrate))-discAmt)*igstper)/100;
						document.getElementById('Igstamount'+iteration).value = igstAmt.toFixed(2);
					}else{
						document.getElementById('Igstamount'+iteration).value = "";
					}
			/* if(totalVatAmt!="" && recevQty!="" && parseFloat(totalVatAmt)>0){
				vatAmt = (parseFloat(recevQty)*parseFloat(totalVatAmt))/parseFloat(poOrderedQty);
				document.getElementById('vatPrice'+iteration).value = vatAmt.toFixed(2);
			}else{
				document.getElementById('vatPrice'+iteration).value = "";
			}
			if(totalServTaxAmt!="" && recevQty!="" && parseFloat(totalServTaxAmt)>0){
				vatAmt = (parseFloat(recevQty)*parseFloat(totalServTaxAmt))/parseFloat(poOrderedQty);
				document.getElementById('serviceTaxAmt'+iteration).value = vatAmt.toFixed(2);
			}else{
				document.getElementById('serviceTaxAmt'+iteration).value = "";
			} */
			getCalculation(iteration);
		}
		
		
	
	function getTotQty(line) {
		var decimal=  /^[-+]?[0-9]+\.[0-9]+$/;  
		var integer =  /^[0-9\ ]+$/;
		var freeQty	=	0;
		var totalQty	=	0;
		if(document.getElementById('pack'+line).value!=""){
			if(document.getElementById('pack'+line).value.match(integer)){ 
				var qtyreceived = document.getElementById('qtyreceived'+line).value;
				if(document.getElementById('freeQuantity'+line).value!=""){
					freeQty = document.getElementById('freeQuantity'+line).value;	
				}	
				if(qtyreceived != "") {
					totalQty	=	parseFloat(qtyreceived)+parseFloat(freeQty);
					var n = totalQty * document.getElementById('pack'+line).value;
					document.getElementById('totQtyWithFreeQty'+line).value=n.toFixed();
				}
				totMrpRate(document.getElementById('rate'+line).value,line);
			}else{   
				alert('Wrong Format')  
				return false; 
			}
		}
	}
	
	function totMrpRate(value,line){
		if(value!=""){
			if(document.getElementById("totQtyWithFreeQty"+line).value!=""){
				var freeQuantity	=	0;
				var qtyreceived		=	0;
				if(document.getElementById("qtyreceived"+line).value!=""){
					qtyreceived	=	parseFloat(document.getElementById("qtyreceived"+line).value);
				}
				if(document.getElementById("freeQuantity"+line).value!=""){
					freeQuantity=	parseFloat(document.getElementById("freeQuantity"+line).value);
				}
				var totPrice=	(qtyreceived+freeQuantity)*parseFloat(value);
				document.getElementById("qtyPrice"+line).value=totPrice.toFixed(2);
				var mrp		=	parseFloat(totPrice)/parseFloat(document.getElementById("totQtyWithFreeQty"+line).value);
				document.getElementById("mrp"+line).value=mrp.toFixed(2);
				getCalculation(line);
			}
		}
	}
	function checkSalePrice(value,line){	
	   if(value!=""){
			if(document.getElementById("purcRate"+line).value!=""){
				var purchaseRate = document.getElementById("purcRate"+line).value;
				if(parseFloat(value)<parseFloat(purchaseRate)){
                     jQuery.blockUI( { 
					theme:     true, 
					title:    'goods Receive', 
					message:  'Sale Rate should not be less than PurchaseRate', 
					timeout:   3000 
				}); 
					 document.getElementById("rate"+line).value ="";
					 $("#rate"+line).focus();
					 document.getElementById("qtyPrice"+line).value ="";
					 document.getElementById("mrp"+line).value ="";
					 
				}
				
			}
		}
	}
	function gettingMinMaxLineNo(){
		var minLineNumber;
		var maxLineNumber;
		var lineIdArray=[];
		$('#grnTableLength tr').each(function() {
		var columns = $(this).find('td');
		columns.each(function() {
			var lineNumberbox = $(this).find('input:checkbox');
			if(lineNumberbox.is(":checked"))
			{
				var lineId=lineNumberbox.attr('id');
				var lineNumber=lineId.match(/\d+/);
				lineIdArray.push(lineNumber);
			}
			});
		});
		maxLineNumber  	=	Math.max.apply(Math,lineIdArray); 
		minLineNumber	=	Math.min.apply(Math,lineIdArray); 
		document.getElementById('minLineNo').value	=	minLineNumber;
		document.getElementById('maxLineNo').value	=	maxLineNumber;
	}
	function checkDuplicateBatchNo(val,id,line){
		var lineIdArray=[];
		$('#grnTableLength tr').each(function() {
		var columns = $(this).find('td');
		columns.each(function() {
				var lineNumberbox = $(this).find('input:checkbox');
				if(lineNumberbox.is(":checked")){
					 var lineId=lineNumberbox.attr('id');
					 var lineNumber=lineId.match(/\d+/);
					 lineIdArray.push(lineNumber);
				}
			});
		});
		var maxLineNumOfTable	 = Math.max.apply(Math,lineIdArray);
		var minLineNumberOfTable = Math.min.apply(Math,lineIdArray);
		var batchNo = document.getElementById("batchNo"+(id.match(/\d+/))).value;//current row no
		var matDesc = document.getElementById("materialdesc"+(id.match(/\d+/))).innerHTML;
		var currenLineId=id.match(/\d+/);
		
		for(var i=minLineNumberOfTable;i<=maxLineNumOfTable;i++){
			var tmpMatdesc=document.getElementById("materialdesc"+i).innerHTML; //iterated no
			var tmpbatchNo = document.getElementById("batchNo"+i).value;
			if(tmpMatdesc==matDesc){
				if(currenLineId!=i && batchNo==tmpbatchNo){
					alert("Same batch Number exists for this item");
					document.getElementById("batchNo"+(id.match(/\d+/))).value="";
					break;
				}
				
			}
		} 
	}
	
	function checkIsInvoiceNoExist(){
		if(document.getElementById('transaction').value=='Goods Receive'){
			var venId = document.getElementById('recvendorid').value;
			var val = document.getElementById('deliveryno').value;
			var jqxhr = $.post("grUpdate.do?dispatch=checkIsInvoiceNoExist", {type: "data", id:val,vendorId:venId,success: function (data){} })
			.done(function(responseText) { 
				if(responseText != "" && responseText!="0") {
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Goods Receive', 
						message:  'Invoice No For this vendor Already Exist.', 
						timeout:   2500 
					});
					document.getElementById('deliveryno').value = "0";
					
				}
			})
		}
	}
	
	function check(target) {
		// binds form submission and fields to the validation engine
		$("#goodsinventory").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		$('.addPointerEvents').addClass('pointerEvents');
							   setTimeout(function () {
				$('.addPointerEvents').removeClass('pointerEvents');
							}, 3000);
		var flag =$("#goodsinventory").validationEngine('validate');
		
		if(flag){
			if(document.goodsinventory.movementTypeId.value==""){
				alert("Please  select movement type");
				return false;
			}if(document.goodsinventory.recvendorid.value==""){
				alert("Please  select Vendor");
				 return false;
			}if(document.goodsinventory.deliveryno.value=="0"){
				alert("Please Enter Invoice No");
				return false;
			}if(document.goodsinventory.documentdate.value=='Date'){
				alert("Please  Enter document date ");
				return false;
			}if(document.goodsinventory.postingdate.value=='Date'){
				alert("Please  Enter postingdate date ");
				return false;
			}
			if(document.getElementById('transaction').value=='Goods Receive'){
				if(document.getElementById('refDocType').value=='Others'){  
					if (document.getElementById('goodreceiveotherslen').value >=0)	{
						var a=document.getElementById('goodreceiveotherslen').value;
						//alert("a value---"+a);
						var b;
						var j=0;
						for(b=1; b <= a;b++){
							if(b!=2){
								if(document.getElementById('grnoother'+b).checked ==true){
								j++;
							}
							}
						}if(j>0){
								document.goodsinventory.dispatch.value=target;
								document.goodsinventory.submit();
						}else{
							alert("please select check box");
							return false;
						}	
					}
				}else {
						gettingMinMaxLineNo();
						document.goodsinventory.dispatch.value=target;
						document.goodsinventory.submit();
					
				}
			}else {
				document.goodsinventory.dispatch.value=target;
				document.goodsinventory.submit();
			  }
		}else{
		  return false;
		}								
	}
	function isNumberKey(evt){
				var charCode = (evt.which) ? evt.which : evt.keyCode;
				if (charCode != 46 && charCode > 31 && (charCode < 48 || charCode > 57))
				return false;
				return true;
			}	
</script>
<body >
<div id="content">            
	<div id="wrapper">
		<div id="titletxt" style="">
			<h3>Update Inventory</h3>    
		</div> 
		<form name="goodsinventory" id="goodsinventory" action="grUpdate.do" method=post>
		<div id='xxx' style="" height="500"  width="400">
		<table width=100%>
		<div style=" border:solid;border-width:thin;border-color:#99B8CA">
		<input type="hidden" name="dispatch" id="dispatch" />
		<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />	
		<table width=100%>												
		<TBODY>
		<tr>
			<td align="right">Transaction <span class="mandatory">*</span></td>
			<td width="50%">
				<label>
					<select name="transaction" id="transaction"  class="input_field_mdropdown validate[required]" >
						<option value="">Select</option>
						<option value="Goods Receive" selected="true">Goods Receive</option>
					</select>
				</label>
			</td>
		</tr>
		<tr>
			<td align="right">Ref. Doc Type</td>
			<td id='listitem' name='listitem'>
				<select name="refDocType" id="refDocType">
					<option >Select </option>
					<option value="Purchase Order" selected="true">Purchase Order</option>
					<option value="Others" >Others</option>
				</select>
			</td>
		</tr>
		<tr  id='enterno' name='enterno'>
			<td align="right">Enter No.</td>
			<td>
				<input type="text" name="grnid" id="grnid"  class="input_field_medium validate[required]"  value="" maxlength='14'  />
				&nbsp;&nbsp;<input type='button' id="grnFetch" name="grnFetch"  value="GRN Fetch"  onclick="window.open('grnSearch.jsp','123','width=850,height=650')" />
		    	<input type="hidden" name="genTime" id="genTime" />
				<input type="hidden" name="genDate" id="genDate" />
				<input type="hidden" name="genBy" id="genBy" />
			</td>
		</tr>
		<tr  id='movement' name='movement' style='display:table-row' >
			 <td align="right"> Movement Type<span class="mandatory">*</span></td>
			<!-- <td  name="movement" id="movement"  >
				<input name="movementType" type="text" size="40"   id="movementType" value=""/>&nbsp;
			</td> -->
			<td>
				<select name="movementTypeId" id="movementTypeId" style="width: 250px">
					<option  value="">Select</option>		
						<% 		try{
									Hashtable ht= util.getMovementTypeListUpdate();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int movId=0;
									if(pbean.getMasterMovementTypeTbl()!=null && pbean.getMasterMovementTypeTbl().getBlocked()!=1){
										movId=pbean.getMasterMovementTypeTbl().getMovementTypeId();
									}
									 if(listOfIds!=null){
											for(int i=0;i<listOfIds.size();i++){
												id = Integer.parseInt(listOfIds.get(i).toString());
												desc = ht.get(id).toString();
												if(id==movId && movId!=0){%>
													<option value="<%=id%>" selected> <%=desc%></option>
									<%  		}else{%>
													 <option value="<%=id%>" > <%=desc%></option>
									<%		} } 
										}
									}catch(Exception ex){
											ex.printStackTrace();
									}		%>
				</select>

			</td>   
		</tr>
		<tr id='recvendoridRow' name='recvendoridRow' style='display:table-row'>	
			<td align="right"> Vendor<span class="mandatory">*</span></td>
			<td>
				<select name="recvendorid" id="recvendorid" onChange="checkIsInvoiceNoExist();" class='validate[required]'>
					<option  value="">Select</option>		
							<% 		try{
										Hashtable ht= util.getVendorListForOthers();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										String id=""; String desc="";String vendId="";
										if(pbean.getMasterVendorTbl()!=null){
											vendId=pbean.getMasterVendorTbl().getVendorId();
										}
										for(int i=0;i<listOfIds.size();i++){
											id = listOfIds.get(i).toString();
											desc = ht.get(id).toString();
											if(id.equals(vendId)){%>
												<option value="<%=id%>"  selected> <%=desc%></option>
							<%				}else{%>
												<option value="<%=id%>"  > <%=desc%></option>
							<% 				}
										}}catch(Exception ex){ex.printStackTrace();} %>	
				</select>

			</td>   
		</tr>
		<tr  id='ddate' name='ddate' style='display:table-row'>
			<td align="right" >Document Date</td>
			<td>
				<label>
					<input name="documentdate" type="text" id="documentdate"   size="15" value=""    />&nbsp;
				</label>
			</td>
		</tr>
		<tr  id='pdate' name='pdate' style='display:table-row'>
			<td  align="right">Posting Date</td>
			<td><input name="postingdate" type="text" size="15"   id="postingdate" value=""/>&nbsp;</td>
		</tr>
		<tr>
			<td align="right">Invoice No.<span class="mandatory">*</span></td>
			<td><input Type='text' name='deliveryno' id='deliveryno' size='10'  maxlength='14'   onblur="checkIsInvoiceNoExist()" class='input_field_medium validate[required]' value=""  ></td>
		</tr>
		<tr>
			<td align="right">Remarks</td>
			<td><textarea name='remarks' id='remarks' value=""></textarea></td>
		</tr>
		<tr>
			<td align="right">Payment Mode<span class="mandatory">*</span></td>
			<td><SELECT id="paymentMode" name="paymentMode" class="input_field_mdropdown validate[required]">
				<option  value="">Select</option>
				<option value="CASH"> Cash</option>
				<option value="CREDIT" >Credit</option>
				<option value="CONSIGNMENT">Consignment</option>
				</SELECT></td>
		</tr>
		<tr id='searchfooter' name='searchfooter' style="display:table-row">
			<TH class=tblFooters align=right 	  colSpan=2>
				
				<input name="save" type=submit value=Search onclick=" set('fetchGRN');return resetValidations();"/> &nbsp;
				<input id="reset" name="reset" type="submit" value="Reset" style="display:none" onclick="setReset('reset');return resetValidation();" />&nbsp;
				<html:hidden property="dispatch" value=""/>
			</TH>
		</tr>
		<tr>
		<%	if(request.getAttribute("abc")!=null){%>	
						<tr>
							<td colspan="5">
								<div style="width:100%;overflow:scroll; border:1px solid">
									<table width="100%" id="grnTableLength" name="grnTableLength"   border="0" style="">
										<tr class="hder">   
											<th width="15" height="25">&nbsp;</th>
											<th width="88" align="center"><p>Material Desc</p>	  </th>
											<th width="70" align="center">UOM</th>
											<th width="70" align="center">Material Group</th>
											<th width="69" align="center">Location</th>
											<th width="49" align="center">Store</th>    
											<th width="50" align="center">PO Due Qty</th>
											<th width="50" align="center">Qty Received</th>
											<th width="40" align="center">Free Qty</th>
											<th width="40" align="center">Pack</th>
											<th width="71" align="center">Tot Qty Received</th>
											<th width="71" align="center">Purc.Rate</th>
											<th width="71" align="center">Sale Rate</th>
											<th width="71" align="center">Purc.Price</th>
											<th width="71" align="center">Sale Price</th>
											<th width="76" align="center">MRP Amt.</th>
											<th width="31" align="center">Expiry Date</th>
											<th width="31" align="center">Batch No.</th>
											<th width="31" align="center">Date of Production</th>
											<th width="76" align="center">Discount in %</th>
											<th width="76" align="center">Discount Amt.</th>
											<th width="76" align="center">CGST(%)</th>
											<th width="76" align="center">CGST Amt</th>
											<th width="76" align="center">SGST(%)</th>
											<th width="76" align="center">SGST Amt</th>'
											<th width="76" align="center">IGST(%)</th>
											<th width="76" align="center">IGST Amt</th>
										 </tr>
									<% 	int k1=1;
										if(request.getAttribute("GRNList")!=null){
											al=(ArrayList)request.getAttribute("GRNList");
											grnlist.setAttribute("GRNList",al);
										}
										String disabled="";
										String readOnly="";
										if(al!=null){
											Iterator it=al.iterator();
											while(it.hasNext()){	%>
										<tr>
										<%		GoodsReceiveItemTbl gritem=(GoodsReceiveItemTbl)it.next();%>
													<input type='hidden' id='goodreceivelength' name='goodreceivelength' value="0"/>
													<td width="15" height="25"><input type="checkbox" name="lineNo<%=gritem.getLineItemNo()%>" id="lineNo<%=gritem.getLineItemNo()%>" checked ="true" onchange="getCalculation(<%=gritem.getLineItemNo()%>)" style="display:none" /></td>
													<td style="display:none;">
														<input type="hidden"	id="itr<%=gritem.getLineItemNo()%>"	name="itr<%=gritem.getLineItemNo()%>" value="<%=gritem.getLineItemNo()%>" style="display:none;"/>
													</td>
													<td width="88" align="center"><p id="materialdesc<%=gritem.getLineItemNo()%>"><%=gritem.getMsMatServiceHeaderSpTbl().getMaterialDesc()%></p>	 </td>
													<td style="display:none;">
														<input type="hidden"	id="materialdesc<%=gritem.getLineItemNo()%>"	name="materialdesc<%=gritem.getLineItemNo()%>" value="<%=gritem.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>" style="display:none;"/>
													</td>
													<% String  uomdesc = ""; if(gritem.getMasterUomTbl()!=null && gritem.getMasterUomTbl().getUomDesc()!=null){
														 uomdesc = gritem.getMasterUomTbl().getUomDesc();
													}%>
													<td width="70" align="center"/><%=uomdesc%></td>
													<td style="display:none;">
													<% int uomid = 0; if(gritem.getMasterUomTbl()!=null && gritem.getMasterUomTbl().getUomId()!=null){
														 uomid = gritem.getMasterUomTbl().getUomId();
													}%>
														<input type="hidden"	id="uom<%=gritem.getLineItemNo()%>"	name="uom<%=gritem.getLineItemNo()%>" value="<%=uomid%>" style="display:none;"/>
													</td>
													<td width="70" align="center"><%=gritem.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%></td>
													<td style="display:none;">
														<input type="hidden"	id="materialGroup<%=gritem.getLineItemNo()%>"	name="materialGroup<%=gritem.getLineItemNo()%>" value="<%=gritem.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>" style="display:none;"/>
													</td>
													<td width="69" align="center"><%=gritem.getMasterLocationTbl().getLocationDesc()%></td>
													<td style="display:none;">
														<input type="hidden"	id="locationid<%=gritem.getLineItemNo()%>"	name="locationid<%=gritem.getLineItemNo()%>" value="<%=gritem.getMasterLocationTbl().getLocationId()%>" style="display:none;"/>
													</td>
													<td width="49" align="center"><%=gritem.getMasterStoreTbl().getStoreDesc()%></td>
													<td style="display:none;">
														<input type="hidden"	id="storeId<%=gritem.getLineItemNo()%>"	name="storeId<%=gritem.getLineItemNo()%>" value="<%=gritem.getMasterStoreTbl().getStoreId()%>" style="display:none;"/>
													</td>
													<td style="display:none" width="61" align="center"><%=gritem.getMasterVendorTbl().getVendorId()%></td>
													<td style="display:none;">
														<input type="hidden"	id="vendorId<%=gritem.getLineItemNo()%>"	name="vendorId<%=gritem.getLineItemNo()%>" value="<%=gritem.getMasterVendorTbl().getVendorId()%>" style="display:none;"/>
													</td>
													<td width="131" align="center" style="display:none">
														<input type=text  size="10" id="qtyUoE<%=gritem.getLineItemNo()%>" name="qtyUoE<%=gritem.getLineItemNo()%>" value="0" /></td>
														
													<td style="display:none;">
														<input type="hidden"	id="valuationClassId<%=gritem.getLineItemNo()%>"	name="valuationClassId<%=gritem.getLineItemNo()%>" value="" style="display:none;"/>
													</td>
											        
													<td style="display:none;">
														<input type="hidden"	id="matId<%=gritem.getLineItemNo()%>"	name="matId<%=gritem.getLineItemNo()%>" value="<%=gritem.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>" style="display:none;"/>
													</td>
													<td style="display:none;">
														<input type="hidden"	id="profitcenter<%=gritem.getLineItemNo()%>"	name="profitcenter<%=gritem.getLineItemNo()%>" value="" style="display:none;"/>
													</td>
													<td width="131" align="center" style="display:none">
														<input type=text  size="10" id="qtyUoE<%=gritem.getLineItemNo()%>" name="qtyUoE<%=gritem.getLineItemNo()%>" value="0" />
													</td>
													<td width="50" align="center" style="display:none;">
														<input type="hidden" readOnly size="10" id="quantityOrdered<%=gritem.getLineItemNo()%>" name="quantityOrdered<%=gritem.getLineItemNo()%>" value="<%=gritem.getPoQuantity()%>"/>
													</td>
													
													<%	double remqty=0.00;
													if(gritem.getPoQuantity()==null){
														gritem.setPoQuantity(0.00);
													}
														remqty=gritem.getPoQuantity()-gritem.getAcctualQty();%>	
													
													<td width="50" align="center" >
														<input type="text" readOnly size="10" id="qtyDelivered<%=gritem.getLineItemNo()%>" name="qtyDelivered<%=gritem.getLineItemNo()%>" value="<%=gritem.getPoQuantity()%>"/>
													</td>
													<td width="50" align="center">
														<input name="qtyreceived<%=gritem.getLineItemNo()%>" readOnly type="text" id="qtyreceived<%=gritem.getLineItemNo()%>" size="10" class="validate[custom[amount]]"  value="<%=gritem.getAcctualQty()%>"  onblur="getTotQty(<%=gritem.getLineItemNo()%>);checkqty(this.value,<%=gritem.getPoQuantity()%>,this.id,<%=gritem.getQtyReceived()%>);changeAmtBasedOnRecvQty(this.value,<%=gritem.getPoQuantity()%>,<%=gritem.getDiscountAmt()%>,<%=gritem.getLineItemNo()%>,<%=gritem.getSgstamount()%>,<%=gritem.getCgstamount()%>,<%=gritem.getIgstamount()%>);"   />   
													</td>
													<td width="40" align="center">
														<input name="freeQuantity<%=gritem.getLineItemNo()%>" readOnly type="text" id="freeQuantity<%=gritem.getLineItemNo()%>" size="10" class="validate[custom[amount]]"  value="<%=gritem.getFreeQuantity()%>" onblur="getTotQty(<%=gritem.getLineItemNo()%>)" />    
													</td>
													<td width="40" align="center">
														<input name="pack<%=gritem.getLineItemNo()%>" type="text" id="pack<%=gritem.getLineItemNo()%>" readonly="readonly" value="<%=gritem.getPack()%>"  onblur="getTotQty(<%=gritem.getLineItemNo()%>)" />  
													</td>
													
													<td width="40" align="center">
														<input name="totQtyWithFreeQty<%=gritem.getLineItemNo()%>" type="text" readonly id="totQtyWithFreeQty<%=gritem.getLineItemNo()%>"  value="<%=gritem.getTotQtyReceived()%>"  />
													</td>
													
													<%if(gritem.getPurcRate()!=null){%>
														<td width="71" align="center"><%=df.format(gritem.getPurcRate())%></td>
													<%}else{%>
														<td width="71" align="center">0.00</td>
													<%}%>
													<%if(gritem.getPurcRate()!=null){%>
													   <td style="display:none;">
														<input type="hidden"	id="purcRate<%=gritem.getLineItemNo()%>"	name="purcRate<%=gritem.getLineItemNo()%>" value="<%=df.format(gritem.getPurcRate())%>" style="display:none;"/>
														</td>
													<%}else{%>
													   <td style="display:none;">
														<input type="hidden"	id="purcRate<%=gritem.getLineItemNo()%>"	name="purcRate<%=gritem.getLineItemNo()%>" value='0.00'style="display:none;"/>
														</td>
													<%}%>
													<td width="71" align="center">
														<input name="rate<%=gritem.getLineItemNo()%>" type="text" id="rate<%=gritem.getLineItemNo()%>" onkeypress="return isNumberKey(event)" class='input_field_medium validate[required]' value="<%=df.format(gritem.getSaleRate())%>"  onblur="totMrpRate(this.value,<%=gritem.getLineItemNo()%>);checkSalePrice(this.value,<%=gritem.getLineItemNo()%>);" /> 
													</td>
													<% if(gritem.getPoAmount()!=null){%>
														<td width="50" align="center"><input type="text" readOnly id="poAmount<%=gritem.getLineItemNo()%>" name="poAmount<%=gritem.getLineItemNo()%>" value="<%=df.format(gritem.getPoAmount())%>"/></td>
													<%} else { %>
														<td width="50" align="center"><input type="text" readOnly id="poAmount<%=gritem.getLineItemNo()%>" name="poAmount<%=gritem.getLineItemNo()%>" value="0"/></td>
													<%}%>
													<td width="71" align="center">
														<input type="text" size="10" readonly id="qtyPrice<%=gritem.getLineItemNo()%>" name="qtyPrice<%=gritem.getLineItemNo()%>" class='input_field_medium validate[required]' value="<%=((gritem.getAcctualQty()+gritem.getFreeQuantity())*gritem.getSaleRate())%>"/>
													</td>
													<td width="76" align="center">
														<input type="text" size="10" readonly id="mrp<%=gritem.getLineItemNo()%>" name="mrp<%=gritem.getLineItemNo()%>" class='input_field_medium validate[required]' value='<%=gritem.getMrp()%>'/>
													    <input type="hidden" size="10" readonly id="hmrp<%=gritem.getLineItemNo()%>" name="hmrp<%=gritem.getLineItemNo()%>" class='input_field_medium validate[required]' value="<%=gritem.getMrp()%>"/>
													
													</td>
													
													<td  style="display:none" width="31" align="center">
														<input type="hidden" size="10" readonly id="stockid<%=gritem.getLineItemNo()%>" name="stockid<%=gritem.getLineItemNo()%>" class='input_field_medium validate[required]' value="<%=gritem.getMasterStockTypeTbl().getStockTypeId()%>"/>
													</td>
													<td style="display:none">
														<input type="hidden" id="valuationClassId<%=gritem.getLineItemNo()%>"	name="valuationClassId<%=gritem.getLineItemNo()%>" value="" />
													</td>
													<td> 
													  <input name="expirydate<%=gritem.getLineItemNo()%>" class="input_field_medium validate[required,custom[custdate],future[now]]text-input datepicker" type="text" id="expirydate<%=gritem.getLineItemNo()%>" size="10" value="<%=sdf.format(gritem.getExpiryDate())%>" />
													   <input name="hexpirydate<%=gritem.getLineItemNo()%>" class="input_field_medium validate[required,custom[custdate],future[now]]text-input datepicker" type="hidden" id="hexpirydate<%=gritem.getLineItemNo()%>" size="10" value="<%=sdf.format(gritem.getExpiryDate())%>" />
													
													</td>
													<td width="31" align="center">
														<input type="text" size="10" id="batchNo<%=gritem.getLineItemNo()%>"  class="input_field_medium validate[required]" name="batchNo<%=gritem.getLineItemNo()%>"   value="<%=gritem.getBatchNo()%>" onblur="checkDuplicateBatchNo(this.value,this.id,<%=gritem.getLineItemNo()%>);" /> 
													    <input type="hidden" size="10" id="hbatchNo<%=gritem.getLineItemNo()%>"  class="input_field_medium validate[required]" name="hbatchNo<%=gritem.getLineItemNo()%>"   value="<%=gritem.getBatchNo()%>"  /> 
													</td>
													<td> 
														<input name="dateofpro<%=gritem.getLineItemNo()%>"  class="input_field_medium validate[required,custom[custdate],past[now]]text-input datepicker" type="text" id="dateofpro<%=gritem.getLineItemNo()%>" size="10" value="<%=sdf.format(gritem.getDateOfProduction())%>" />	
													</td>
													<%	if(gritem.getDiscountPercentage()!=null){%>
															<td width="64" align="center">
																<input type="text" size="10" id="dicountPercentage<%=gritem.getLineItemNo()%>" name="dicountPercentage<%=gritem.getLineItemNo()%>"  readOnly="true" value='<%=gritem.getDiscountPercentage()%>' />
															</td>
													<%	}else{%>
															<td width="64" align="center">
																<input type="text" size="10" id="dicountPercentage<%=gritem.getLineItemNo()%>" name="dicountPercentage<%=gritem.getLineItemNo()%>"  readOnly="true" value="" />
															</td>
													<%	}if(gritem.getDiscountAmt()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="discount<%=gritem.getLineItemNo()%>" name="discount<%=gritem.getLineItemNo()%>"  readOnly="true" value='<%=df.format(gritem.getDiscountAmt())%>' />
																<input type=hidden size="10" id="origdiscount<%=gritem.getLineItemNo()%>" name="discount<%=gritem.getLineItemNo()%>"  display='none' readOnly="true" value='<%=df.format(gritem.getDiscountAmt())%>'  />
															</td>
													<%	}else{%>
															<td width="64" align="center">
																<input type=text size="10" id="discount<%=gritem.getLineItemNo()%>" name="discount<%=gritem.getLineItemNo()%>"  readOnly="true" value="" />
															</td>
													
													 <%	}if(gritem.getCgstpercentage()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="Cgstpercentage<%=gritem.getLineItemNo()%>" name="Cgstpercentage<%=gritem.getLineItemNo()%>"  readOnly="true" value='<%=gritem.getCgstpercentage().getTaxRate()%>' />
																</td>
																<td style="display:none;">
																<input type=hidden size="10" id="cgstid<%=gritem.getLineItemNo()%>" name="cgstid<%=gritem.getLineItemNo()%>"  readOnly="true" value='<%=gritem.getCgstpercentage().getGstTaxId()%>' />
															</td>
													<%	}else{%>
															<td width="64" align="center">
																<input type=text size="10" id="Cgstpercentage<%=gritem.getLineItemNo()%>" name="Cgstpercentage<%=gritem.getLineItemNo()%>"  readOnly="true" value="" />
																
															</td>
													 <%	}if(gritem.getCgstamount()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="Cgstamount<%=gritem.getLineItemNo()%>" name="Cgstamount<%=gritem.getLineItemNo()%>"  readOnly="true" value='<%=df.format(gritem.getCgstamount())%>'/>
																
															</td>
													 <%}else{%>
															<td width="64" align="center">
																<input type=text size="10" id="Cgstamount<%=gritem.getLineItemNo()%>" name="Cgstamount<%=gritem.getLineItemNo()%>"  readOnly="true" value="" />
															</td>
													 <%}if(gritem.getSgstpercentage()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="Sgstpercentage<%=gritem.getLineItemNo()%>" name="Sgstpercentage<%=gritem.getLineItemNo()%>"  readOnly="true" value='<%=gritem.getSgstpercentage().getTaxRate()%>' />
																</td>
																<td style="display:none;">
																<input type=hidden size="10" id="sgstid<%=gritem.getLineItemNo()%>" name="sgstid<%=gritem.getLineItemNo()%>"  readOnly="true" value='<%=gritem.getSgstpercentage().getGstTaxId()%>' />
															</td>
													<%	}else{%>
															<td width="64" align="center">
																<input type=text size="10" id="Sgstpercentage<%=gritem.getLineItemNo()%>" name="Sgstpercentage<%=gritem.getLineItemNo()%>"  readOnly="true" value="" />
																
															</td>
													 <%	}if(gritem.getSgstamount()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="Sgstamount<%=gritem.getLineItemNo()%>" name="Sgstamount<%=gritem.getLineItemNo()%>"  readOnly="true" value='<%=df.format(gritem.getSgstamount())%>'/>
																
															</td>
													 <%}else{%>
															<td width="64" align="center">
																<input type=text size="10" id="Sgstamount<%=gritem.getLineItemNo()%>" name="Sgstamount<%=gritem.getLineItemNo()%>"  readOnly="true" value="" />
															</td>
													 <%}if(gritem.getIgstpercentage()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="Igstpercentage<%=gritem.getLineItemNo()%>" name="Igstpercentage<%=gritem.getLineItemNo()%>"  readOnly="true" value='<%=gritem.getIgstpercentage().getTaxRate()%>' />
																</td>
																<td style="display:none;">
																<input type=hidden size="10" id="igstid<%=gritem.getLineItemNo()%>" name="igstid<%=gritem.getLineItemNo()%>"  readOnly="true" value='<%=gritem.getIgstpercentage().getGstTaxId()%>' />
															</td>
													<%	}else{%>
															<td width="64" align="center">
																<input type=text size="10" id="Igstpercentage<%=gritem.getLineItemNo()%>" name="Igstpercentage<%=gritem.getLineItemNo()%>"  readOnly="true" value="" />
																
															</td>
													 <%	}if(gritem.getIgstamount()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="Igstamount<%=gritem.getLineItemNo()%>" name="Igstamount<%=gritem.getLineItemNo()%>"  readOnly="true" value='<%=df.format(gritem.getIgstamount())%>'/>
																
															</td>
													 <%}else{%>
															<td width="64" align="center">
																<input type=text size="10" id="Igstamount<%=gritem.getLineItemNo()%>" name="Igstamount<%=gritem.getLineItemNo()%>"  readOnly="true" value="" />
															</td>
													 <%}%>
													 <script>
															dynCalendarDisplay('<%=gritem.getLineItemNo()%>');	
															function dynCalendarDisplay(num) {		
																$('#dateofpro'+num).datepicker({  
																	dateFormat: 'dd/mm/yy',
																	maxDate: new Date,
																	changeMonth: true,
																	changeYear: true,
																	yearRange: "-100:+0",
																});
																$('#expirydate'+num).datepicker({  
																	dateFormat: 'dd/mm/yy',
																	minDate: new Date,
																	changeMonth: true,
																	changeYear: true,
																	yearRange: "-100:+5",
																});
															}
													</script>
											</tr>							
										<%		k1=k1+1; 
											  }  //while
												
										}else{%>
												<tr>
													<td colspan="5">No Match Found</td>
												</tr>
										<%}%>  
										<input type="hidden" id="minLineNo" name="minLineNo"/>
										<input type="hidden" id="maxLineNo" name="maxLineNo"/>
							</table>
								</div>
							</td>
						</tr>
		<% }%>	
		<%	if(al!=null){%>
		<table id="goodsReceiveTotals" align="center">
			<tr>
				<td>
					<table align="right">
						<tr>										
							<td width="40%"></td>
							<td width="48%"></td>
							<td width="5%">
								Grand Total
							</td>
							<td width="5%">
								<input type="text" id="grandTot" name="grandTot" value="" readonly />
							</td>
							<td width="2%"></td>
							<td width="2%"></td>							
						</tr>
						
						<tr>										
							<td width="40%"></td>
							<td width="48%"></td>
							<td width="5%">
								Dis Amt
							</td>
							<td width="5%">
								<input type="text" id="disTot" name="disTot" value="" readonly />
							</td>
							<td width="2%"></td>
							<td width="2%"></td>										
						</tr>
						
						<tr>										
							<td width="40%"></td>
							<td width="48%"></td>
							<td width="5%">
								Tot After Dis
							</td>
							<td width="5%">
								<input type="text" id="totAfterDisc" name="totAfterDisc" value="" readonly />
							</td>
							<td width="2%"></td>
							<td width="2%"></td>							
						</tr>
						<tr>										
							<td width="10%"></td>
							<td width="10%"></td>
							<td width="10%" style="font-size:12px">
								Cgst Amt
							</td>
							<td>
								<input type="text" id="cgstTot" name="cgstTot" value="" readonly />
							</td>
							<td width="2%"></td>										
						</tr>
						<tr>										
							<td width="10%"></td>
							<td width="10%"></td>
						<td width="10%" style="font-size:12px">
								Sgst Amt
							</td>
							<td>
								<input type="text" id="sgstTot" name="sgstTot" value="" readonly />
							</td>
							<td width="2%"></td>										
						</tr>
						<tr>										
							<td width="10%"></td>
							<td width="10%"></td>
							<td width="10%" style="font-size:12px">
								Igst Amt
							</td>
							<td>
							<input type="text" id="igstTot" name="igstTot" value="" readonly />
							</td>
							<td width="2%"></td>										
						</tr>
						<tr>										
							<td width="10%"></td>
							<td width="10%"></td>
							<td>Handling Charges</td>
							<td>
								<input type="text" id="handlingCharges" name="handlingCharges"  readonly value="0.00" onChange="getHandChar()" />
							</td>
							<td width="2%"></td>
							<td width="2%"></td>
						</tr>
						<tr>										
							<td width="10%"></td>
							<td width="10%"></td>
							<td>
								Frieght
							</td>
							<td>
								<input type="text" id="others" name="others" readonly value="" onChange="getOthers()"/>
							</td>
							<td width="2%"></td>
							<td width="2%"></td>
						</tr>
						<tr>										
							<td width="10%"></td>
							<td width="10%"></td>
							<td>
								Net Amount
							</td>
							<td>
								<input type="text" id="totAmt" name="totAmt" value="" readonly />
							</td>
							<td width="2%"></td>
							<td width="2%"><input type="submit" id="update" class="addPointerEvents" name="update" value="Update" onclick="check('updateGoodsReceive')"/></td>
							
							<input type="hidden" id="poId" name="poId"/>
						</tr>
					</table>
				</td>
			</tr>
		</table>
				<%	}%>	
</table>
</div>
</FORM>
</div>

 <style>
/*#paymentMode{
pointer-events:none;
}*/
</style> 
</div>
</body>