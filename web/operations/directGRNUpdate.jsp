<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.GoodsInventoryReceivedInputVO" %>
<%@ page import="com.cgsl.neura.bean.GoodsReceiveHeaderTbl" %>
<%@ page import="com.cgsl.neura.bean.GoodsReceiveItemTbl" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.HashMap"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.DecimalFormat"%>
<jsp:useBean id="pbean" class="com.cgsl.neura.bean.GoodsReceiveHeaderTbl" scope="page" />
<% Utility util = Utility.getInstance(); 
DecimalFormat df     	= 	new DecimalFormat("#0.00");
DecimalFormat df2 = new DecimalFormat("#.##");%>	
<%
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request);
UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
Integer locId =  user.getMasterLocationTbl().getLocationId();

SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
SimpleDateFormat tsdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
HttpSession grnlist=request.getSession();
ArrayList al=null; 
int totalLines=0;
Boolean updateBtnFlag = true;
if(request.getAttribute("GRNList")!=null){
	al=(ArrayList)request.getAttribute("GRNList");
	totalLines=al.size();
	grnlist.setAttribute("GRNList",al);
}
%>
<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
<SCRIPT LANGUAGE="JavaScript" type="text/javascript" SRC="js/timepicker.js"></SCRIPT>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
<SCRIPT LANGUAGE="JavaScript" type="text/javascript" SRC="js/timepicker.js"></SCRIPT>
<script>
		<%if(request.getAttribute("mess")!=null) {      %>
				alert("<%=request.getAttribute("mess")%>");
		<% 	} 	%>
		<%if(request.getAttribute("grnothersreceiptId")!=null && !request.getAttribute("grnothersreceiptId").equals("")){
			String recId	=	request.getAttribute("grnothersreceiptId").toString();
			String[] args= recId.split("-"); 
			String randomNo = args[0];
			String grnrecId  = args[1];%>
			printFile('<%=grnrecId%>','<%=randomNo%>');
			//printFile('<%=recId%>');
		<%}%>
		function printFile(receiptId,randomNo){
			wind = window.open("Prints/"+randomNo+"GROthers"+receiptId+".pdf","Report2","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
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
					$("#deliveryno").val('<%=pbean.getChallanNo()%>');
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
					
					$("#handlingCharges").val('<%=pbean.getHandlingCharges()%>');
					$("#poId").val('<%=pbean.getDocumentId()%>');
					$("#paymentMode").val('<%=pbean.getPaymentMode()%>');
					<%if(pbean.getTransactionId()!=null && pbean.getTransactionId().equalsIgnoreCase("PO")){%>
						$("#refDocType").val("PurchaseOrder");
					<%}else{%>
						$("#refDocType").val("Others");
					<%}%>
					<%if(pbean.getFreight()!=null){%>
						$("#others").val('<%=pbean.getFreight()%>');
					<%}%>
					$("#totAmt").val('<%=pbean.getNetAmt()%>');
					//alert($("#totAmt").val());
					<%	if(pbean.getRemarks()!=null){  %>
							$("#remarks").val('<%=pbean.getRemarks().replaceAll("\\r\\n|\\r|\\n", " ")%>');
					<%  }if(pbean.getMaterialDocumentId()!=null){
								grnId=pbean.getMaterialDocumentId();
					}
					if(pbean.getApprovalFlag()!=null && pbean.getApprovalFlag()==1){%>
						$("#updateBtnId").hide();
					<%}%>
			<%	} if(request.getAttribute("GRNList")!=null){%>
						document.getElementById('grnid').readOnly=true;
			<%	}%>
		});
		function GetGRNNoFromChild(id){
			document.getElementById('grnid').value=id;
		}
		function set(target){
			document.goodsinventory.dispatch.value=target;
		}
		function dynCalendar(num) {		
			$('#dateofpro'+num).datepicker({ 
				/*maxDate: new Date,
				dateFormat: 'dd/mm/yy',*/
				dateFormat: 'dd/mm/yy',
				maxDate: 0,
				changeMonth: true,
				changeYear: true,
				yearRange: "-100:+0",
			});
			$('#expirydate'+num).datepicker({ 
				/*minDate: new Date,
				dateFormat: 'dd/mm/yy',*/
				minDate: 0,
				dateFormat: 'dd/mm/yy',
				
				changeMonth: true,
				changeYear: true,
				yearRange: "-100:+25",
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
				//document.getElementById('totAmt').value   = n2.toFixed(2);
				var handlingCharges = 0;
				var frieght = 0;
				if(document.getElementById('handlingCharges').value!="")
					handlingCharges = document.getElementById('handlingCharges').value;
				if(document.getElementById('others').value!="")
					frieght = document.getElementById('others').value;
			//	alert("============"+parseFloat(n2)+"----"+parseFloat(handlingCharges)+"========"+parseFloat(frieght));
				document.getElementById('totAmt').value   = (parseFloat(n2)+parseFloat(handlingCharges)+parseFloat(frieght)).toFixed(2); 
				 
		}
		var iteration;
		function checkqty(qty,poqty,id,tqty,batchNo){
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
				var batchId = document.getElementById("batchNo"+(id.match(/\d+/))).value;
				var expDate = document.getElementById("expirydate"+(id.match(/\d+/))).value;
				var qtyDelivered;//poqty
				var qtyreceived;
				var tqty1=0.0;//totalqty
				var prevousqty;
				
				for(var i=minLineNumberOfTable;i<=maxLineNumOfTable;i++){
					if(document.getElementById("materialdesc"+i)!=null && document.getElementById("materialdesc"+i).innerHTML!="undefined" && document.getElementById("materialdesc"+i).innerHTML!=null && document.getElementById("materialdesc"+i).innerHTML!="NaN" &&
						document.getElementById("purcRate"+i)!=null && document.getElementById("purcRate"+i).innerHTML!="undefined" && document.getElementById("purcRate"+i).innerHTML!=null && document.getElementById("purcRate"+i).innerHTML!="NaN"){
					   var tmpMatdesc = document.getElementById("materialdesc"+i).innerHTML;
					   var tmppurcRate = document.getElementById("purcRate"+i).value;
						var tmpbatchNo = document.getElementById("batchNo"+i).value;
						var tmpexpirydate = document.getElementById("expirydate"+i).value;
						console.log(expDate+"=="+tmpexpirydate);
					   if(tmpMatdesc==matDesc && tmppurcRate==purcRate && tmpbatchNo==batchId && tmpexpirydate==expDate){
							if(document.getElementById("qtyreceived"+i)!=null && document.getElementById("qtyreceived"+i).value!="NaN" && document.getElementById("qtyreceived"+i).value!=""){  
								qtyreceived=document.getElementById("qtyreceived"+i).value;	
							}else{
								qtyreceived=0.0;
							}
							if(document.getElementById("qtyDelivered"+i)!=null){
								qtyDelivered=document.getElementById("qtyDelivered"+i).value;
							}
							//alert(qtyDelivered);
							tqty1=parseInt(tqty1)+parseInt(qtyreceived);
														//alert(tqty1);

						}
					}
					//break;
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
				//	alert("==pack=="+document.getElementById('pack'+line).value);
					
					totalQty	=	parseFloat(qtyreceived)+parseFloat(freeQty);
				//	alert("===totalQty="+totalQty);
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
	   var decimal=  /^[-+]?[0-9]+\.[0-9]+$/;  
		var integer =  /^[0-9\ ]+$/;
	    if(value!=""){
			if(value.match(decimal) || value.match(integer)){ 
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
					 document.getElementById("qtyPrice"+line).value ="";
					 document.getElementById("mrp"+line).value ="";
					 
				}
				
			}
		  }else{
			 	alert('Wrong Format')  
				return false;   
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
						message:  'Invoice No. For this vendor Already Exist.', 
						timeout:   2500 
					});
					document.getElementById('deliveryno').value = "0";
					
				}
			})
		}
	}
	
	function check() {//alert("======="+target)
	    $("#goodsinventory").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		var flag =$("#goodsinventory").validationEngine('validate');
		if(flag){
			if(document.goodsinventory.movementTypeId.value==""){
				alert("Please  select movement type");
				return false;
			}if(document.goodsinventory.recvendorid.value==""){
				alert("Please  select Vendor");
				 return false;
			}if(document.goodsinventory.deliveryno.value=="0"){
				alert("Please Enter Invoice No.");
				return false;
			}if(document.goodsinventory.documentdate.value=='Date'){
				alert("Please  Enter document date ");
				return false;
			}if(document.goodsinventory.postingdate.value=='Date'){
				alert("Please  Enter postingdate date ");
				return false;
			}
			if(document.getElementById('transaction').value=='Goods Receive'){//alert("==yes==");
				if(document.getElementById('refDocType').value=='Others'){  
					var a=document.getElementById('goodreceivelength').value;
					var b;
					var b1;
					var j=0;
					for(b=1; b <= a;b++){
						if(document.getElementById('lineNo'+b).checked){
							j++;
							break;
						}
					}//alert("==0000==");
					if(j>0){	
						//document.goodsinventory.dispatch.value=target;
						//document.goodsinventory.submit();
						//set(target);
						return true;
					}else{
						alert("Please select atleast one item to Update");
						return false;
					}
				}else {
						gettingMinMaxLineNo();
						//document.goodsinventory.dispatch.value=target;
						//document.goodsinventory.submit();
						//set(target);
						return true;
					
				}
			}else {
				//document.goodsinventory.dispatch.value=target;
				//document.goodsinventory.submit();
				//set(target);
				return true;
			}
		}else{
		  return false;
		}								
	}
	function set(target) {
			document.goodsinventory.dispatch.value				=	target;
			$('#goodsinventory').trigger('submit');
	}
	function toggleCheckBox(){
		/*if(document.getElementById('checkAll').checked){
			$('tbody tr td input[type="checkbox"]').each(function(){
				$(this).prop('checked', true);
			});
		}else{
			$('tbody tr td input[type="checkbox"]').each(function(){
				$(this).prop('checked', false);
			});
		}*/
		var a=document.getElementById('goodreceivelength').value;
		var b;
		if(document.getElementById('checkAll').checked){
			for(b=1; b <= a;b++){
				if(document.getElementById('lineNo'+b)){
					document.getElementById('lineNo'+b).checked = true;
					getCalculation(b);
					removeMandatoryField(b);
				}
			}
		}else{
			for(b=1; b <= a;b++){
				if(document.getElementById('lineNo'+b)){
					document.getElementById('lineNo'+b).checked = false;
					getCalculation(b);
					removeMandatoryField(b);
				}
			}
		}
	}
	function getPurcPriceByPurcRate(line){
		var decimal=  /^[-+]?[0-9]+\.[0-9]+$/;  
		var integer =  /^[0-9\ ]+$/;
		var purcRate = document.getElementById('purcRate'+line).value;
		if(purcRate!=""){
			if(purcRate.match(decimal) || purcRate.match(integer)){ 
				var qtyreceived = document.getElementById('qtyreceived'+line).value;
				if(qtyreceived != "" && purcRate != "") {
					var purcPrice	=	parseFloat(qtyreceived)*parseFloat(purcRate);
					document.getElementById('poAmount'+line).value=purcPrice.toFixed(2);
					document.getElementById('poAmount'+line).readOnly=true;
					//getDiscountAmt(line);
					if(document.getElementById('discount'+line).value !="" || document.getElementById('dicountPercentage'+line).value != ""){
						document.getElementById('discount'+line).value = "";
						document.getElementById('discount'+line).readOnly=false;
						document.getElementById('dicountPercentage'+line).value = "";
						document.getElementById('dicountPercentage'+line).readOnly=false;
					}
					getGstPercentage(line);
					getCalculationForGRNOthers(line);
				}else{
					alert('Please enter Qty/Purc. rate');
					document.getElementById('purcRate'+line).value = "";
				}
			}else{   
				alert('Wrong Format')  
				return false; 
			}
		}
	}
	
	function getGstPercentage(line){
		var skillsSelect; 
		var selectedText;
		var sgstAmt;
		var cgstAmt;
		var igstAmt;
		var amount = document.getElementById('poAmount'+line).value;
		var discAmt = 0;
		if(document.getElementById('discount'+line).value != "")
			discAmt = document.getElementById('discount'+line).value;
		amount = parseFloat(amount)-parseFloat(discAmt);
		var serviceGstTot=amount;
		if(document.getElementById("cgstid"+line).value!="" ){
			//alert("cgst="+document.getElementById("cgstId"+line).value)
			 //skillsSelect = document.getElementById("cgstid"+line);
			 //selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
			selectedText = document.getElementById("Cgstpercentage"+line).value;
			cgstAmt= (parseFloat(amount)*parseFloat(selectedText))/100;
			document.getElementById("Cgstamount"+line).value=cgstAmt.toFixed(2);
			//serviceGstTot =parseFloat(serviceGstTot)+parseFloat(cgstAmt);
			//document.getElementById("serviceGstTot"+line).value=serviceGstTot.toFixed(2);
			
			document.getElementById('igstid'+line).value="";
			document.getElementById('igstid'+line).disabled=true;
		}else{
			document.getElementById("Cgstamount"+line).value="";
			document.getElementById('igstid'+line).disabled=false;
		}
		if(document.getElementById("sgstid"+line).value!=""){
			//skillsSelect = document.getElementById("sgstId"+line);
			//selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
			selectedText = document.getElementById("Sgstpercentage"+line).value;
			sgstAmt= (parseFloat(amount)*parseFloat(selectedText))/100;
			document.getElementById("Sgstamount"+line).value=sgstAmt.toFixed(2);
			//serviceGstTot =parseFloat(serviceGstTot)+parseFloat(sgstAmt);
			//document.getElementById("serviceGstTot"+line).value=serviceGstTot.toFixed(2);
			
			document.getElementById('igstid'+line).value="";
			document.getElementById('igstid'+line).disabled=true;
		}else{
			document.getElementById("Sgstamount"+line).value="";
			document.getElementById('igstid'+line).disabled=false;
		}
		if(document.getElementById("igstid"+line).value!="" ){
			//skillsSelect = document.getElementById("igstid"+line);
			//selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
			selectedText = document.getElementById("Igstpercentage"+line).value;
			igstAmt= (parseFloat(amount)*parseFloat(selectedText))/100;
			document.getElementById("Igstamount"+line).value=igstAmt.toFixed(2);
			//serviceGstTot =parseFloat(serviceGstTot)+parseFloat(igstAmt);
			//document.getElementById("serviceGstTot"+line).value=serviceGstTot.toFixed(2);
			
			document.getElementById("sgstid"+line).value="";
			document.getElementById("cgstid"+line).value="";
			document.getElementById('sgstid'+line).disabled=true;
			document.getElementById('cgstid'+line).disabled=true;
			document.getElementById("Sgstamount"+line).value="";
			document.getElementById("Cgstamount"+line).value="";
		}else{
			document.getElementById("Igstamount"+line).value="";
			document.getElementById('sgstid'+line).disabled=false;
			document.getElementById('cgstid'+line).disabled=false;
		}
		
		
	}
	function getCalculationForGRNOthers(line) {
		/*var valid;	
		if(document.getElementById('grnoother'+line).checked){
			valid="on";
		}else{
			valid="off";
		}
		//alert(document.getElementById('lineNo'+line).value);
		if(valid=="off"){
			//alert("Came");
			$('#mrp'+line).removeClass("input_field_medium validate[required]");
			$('#mrp'+line).addClass("input_field_medium validate[optional]");
			$('#expirydate'+line).removeClass("term validate[required,custom[custdate],future[now]]text-input datepicker hasDatepicker input_field_medium validate[optional]");
			$('#expirydate'+line).addClass("term validate[optional,custom[custdate],future[now]]text-input datepicker hasDatepicker input_field_medium validate[optional]");
			$('#batchNo'+line).removeClass("input_field_medium validate[required]");
			$('#batchNo'+line).addClass("input_field_medium validate[optional]");
			$('#dateofpro'+line).removeClass("term input_field_medium validate[required,custom[custdate],past[now]]text-input datepicker hasDatepicker");
			$('#dateofpro'+line).addClass("term input_field_medium validate[optional,custom[custdate],past[now]]text-input datepicker hasDatepicker");
			$('#qtyPrice'+line).removeClass("input_field_medium validate[required]");
			$('#qtyPrice'+line).addClass("input_field_medium validate[optional]");
			
		}else{
			$('#mrp'+line).removeClass("input_field_medium validate[optional]");
			$('#mrp'+line).addClass("input_field_medium validate[required]");
			$('#expirydate'+line).removeClass("term validate[optional,custom[custdate],future[now]]text-input datepicker hasDatepicker input_field_medium validate[optional]");
			$('#expirydate'+line).addClass("term validate[required,custom[custdate],future[now]]text-input datepicker hasDatepicker input_field_medium validate[optional]");
			$('#batchNo'+line).removeClass("input_field_medium validate[optional]");
			$('#batchNo'+line).addClass("input_field_medium validate[required]");
			$('#dateofpro'+line).removeClass("term input_field_medium validate[optional,custom[custdate],past[now]]text-input datepicker hasDatepicker");
			$('#dateofpro'+line).addClass("term input_field_medium validate[required,custom[custdate],past[now]]text-input datepicker hasDatepicker");
			$('#qtyPrice'+line).removeClass("input_field_medium validate[optional]");
			$('#qtyPrice'+line).addClass("input_field_medium validate[required]");
			
			
			
		}*/
		var size 		=	document.getElementById('grnTableLength').rows.length-1;
		var totalAmount =	0;
		var discountAmt =	0;
		var vat 		=	0;
		var amount 		=	0;
		var serviceVat	=	0;
		var totAfterDisc=	0;
		var sgst        =   0;
		var cgst        =   0;
		var igst        =   0; 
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
		//alert("====minLineNumberOfTable===="+minLineNumberOfTable+"===maxLineNumOfTable===="+maxLineNumOfTable);
		
		for(var i=minLineNumberOfTable;i<=maxLineNumOfTable;i++) {
			if(document.getElementById('lineNo'+i)!=null && document.getElementById('lineNo'+i).checked){
				if(document.getElementById('rate'+i).value != "") {
			
					if(document.getElementById('qtyDelivered'+i).value!="" && document.getElementById('purcRate'+i).value!="" && document.getElementById('purcRate'+i).value!=null){
						amount	=	parseFloat(document.getElementById('qtyDelivered'+i).value)*parseFloat(document.getElementById('purcRate'+i).value);
					}
					totalAmount	=	parseFloat(totalAmount)+parseFloat(amount);
					if(document.getElementById('discount'+i).value!=""){
						discountAmt    = parseFloat(discountAmt)+parseFloat(document.getElementById('discount'+i).value);
					}
					//added grn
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
		var n = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value);
	
		var n1 =  n + parseFloat(document.getElementById('cgstTot').value);
	    var n2=  n1	+parseFloat(document.getElementById('igstTot').value);
		var handlingCharges = 0;
		var frieght = 0;
		if(document.getElementById('handlingCharges').value!="")
			handlingCharges = document.getElementById('handlingCharges').value;
		if(document.getElementById('others').value!="")
			frieght = document.getElementById('others').value;
		document.getElementById('totAmt').value   = (parseFloat(n2)+parseFloat(handlingCharges)+parseFloat(frieght)).toFixed(2); 
			
	}
	function getDiscountAmt(line){
		var discountamt=0;
		var n = document.getElementById('poAmount'+line).value;
		var discountper=document.getElementById('dicountPercentage'+line).value;
		if(discountper!=""){
			if(discountper<=100){
				discountamt=(parseFloat(n)*parseFloat(discountper))/100;
				document.getElementById('discount'+line).value=discountamt.toFixed(2);
				if( $('#transaction').val() == "Goods Receive" && $('#refDocType').val() == "Others"){
					getGstPercentage(line);
					getCalculationForGRNOthers(line);
				}
					
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Goods Receive', 
					message:  'Discount % should not be greater than 100', 
					timeout:   3000 
				}); 
				document.getElementById('discount'+line).value="";
			}
		}else{
			document.getElementById('discount'+line).value="";
		}
	}
	function getDiscountPercentage(line){
		var discountPer=0;
		var n = document.getElementById('poAmount'+line).value;
		var discountAmt=document.getElementById('discount'+line).value;
		if(discountAmt!=""){
			if(discountAmt<=parseFloat(n)){
				//discountPer=(parseFloat(n)*parseFloat(discountper))/100;
				discountPer = ( parseFloat(discountAmt) / parseFloat(n) )*100;
				document.getElementById('dicountPercentage'+line).value=discountPer.toFixed(2);
				if( $('#transaction').val() == "Goods Receive" && $('#refDocType').val() == "Others"){
					getGstPercentage(line);
					getCalculationForGRNOthers(line);
				}
					
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Goods Receive', 
					message:  'Discount Amount should not be greater than Total Amount', 
					timeout:   3000 
				}); 
				document.getElementById("dicountPercentage"+line).value	="";
				document.getElementById("discount"+line).value	="";
			}
		}else{
			document.getElementById('discount'+line).value="";
		}
	}
	function adjustQty(line){
		var integer =  /^[0-9\ ]+$/;
		var dueQty = 0;
		if(document.getElementById('qtyDelivered'+line).value!=""){
			dueQty = document.getElementById('qtyDelivered'+line).value;
			if(dueQty.match(integer)){
				document.getElementById('qtyreceived'+line).value = dueQty;
				var purcRate = document.getElementById('purcRate'+line).value;
				var purcPrice	=	parseFloat(dueQty)*parseFloat(purcRate);
				document.getElementById('poAmount'+line).value=purcPrice.toFixed(2);
				document.getElementById('poAmount'+line).readOnly=true;
				//document.getElementById('qtyreceived'+line).focus();
				//document.getElementById('qtyreceived'+line).blur();
				getCalculationForGRNOthers(line);
			}else{
				alert('Wrong Format in Due Qty');
				document.getElementById('qtyDelivered'+line).value = "";
			}
		}	
	}
    function removeMandatoryField(i){
		var valid;	
		if(document.getElementById('lineNo'+i).checked){
			valid="on";
		}else{
			valid="off";
		}
		//alert(document.getElementById('lineNo'+i).value);
		if(valid=="on"){
			    //alert("on");
				$('#pack'+i).addClass('validate[required]');
				$('#qtyDelivered'+i).addClass('validate[required]');
				$('#rate'+i).addClass('validate[required,custom[amount]]');
				$('#purcRate'+i).addClass('validate[required,custom[amount]]');
				$('#locationidnew'+i).addClass('validate[required]');
				$('#recotherstoreid'+i).addClass('validate[required]');
				$('#qtyreceived'+i).addClass('validate[required]');
				$('#totQtyWithFreeQty'+i).addClass('validate[required]');
				$('#qtyPrice'+i).addClass('validate[required]');
				$('#salePrice'+i).addClass('validate[required]');
				$('#mrp'+i).addClass('validate[required]');
				$('#expirydate'+i).addClass('validate[required,custom[custdate],future[now]]');
				$('#dateofpro'+i).addClass('validate[required,custom[custdate],past[now]]');
				$('#batchNo'+i).addClass('validate[required]');
				$('#salePrice'+i).addClass('validate[required]');
				
			}else{
				 //  alert("off");
				$('#pack'+i).removeClass('validate[required]');
				$('#qtyDelivered'+i).removeClass('validate[required]');	
				$('#rate'+i).removeClass('validate[required,custom[amount]]');
				$('#purcRate'+i).removeClass('validate[required,custom[amount]]');
				$('#qtyreceived'+i).removeClass('validate[required]');
				$('#locationidnew'+i).removeClass('validate[required]');
				$('#recotherstoreid'+i).removeClass('validate[required]');
				$('#totQtyWithFreeQty'+i).removeClass('validate[required]');
				$('#qtyPrice'+i).removeClass('validate[required]');
				$('#salePrice'+i).removeClass('validate[required]');
				$('#mrp'+i).removeClass('validate[required]');
				$('#expirydate'+i).removeClass('validate[required,custom[custdate],future[now]]');
				$('#batchNo'+i).removeClass('validate[required]');
				$('#salePrice'+i).removeClass('validate[required]');
			}	
	}	
    let lastValidValue="";
	function validateInput(input){
		const value=input.value;
		const validNumberPttern=/^-?\d*\.?\d{0,2}$/;
		if(validNumberPttern.test(value)){
			lastValidValue = value;
		}else{
			input.value = lastValidValue;
		}
		if(parseFloat(input.value)===0){
			input.value='';
			alert("Value cannot be zero");
		}
	}
</script>
<body >
<div id="content">            
	<div id="wrapper">
		<div id="titletxt" style="">
			<h3>Update Inventory</h3>    
		</div> 
		<form name="goodsinventory" id="goodsinventory" action="directGrUpdate.do" method="post">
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
					<option value="Others" >OTHERS</option>
					<!--<option value="PurchaseOrder" selected="true">PURCHASE ORDER</option> -->
				</select>
			</td>
		</tr>
		<tr  id='enterno' name='enterno'>
			<td align="right">Enter No.</td>
			<td>
				<input type="text" name="grnid" id="grnid" readOnly class="input_field_medium validate[required]"  value="" maxlength='14'  />
				&nbsp;&nbsp;<input type='button' id="grnFetch" name="grnFetch"  value="GRN Fetch"  onclick="window.open('directGRNSearch.jsp','_blank','width=850,height=650')" />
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
				<select name="recvendorid" id="recvendorid" onChange="checkIsInvoiceNoExist();" class=lass='validate[required]'>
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
					<input name="documentdate" type="text" id="documentdate"   size="15" value="" readOnly   />&nbsp;
				</label>
			</td>
		</tr>
		<tr  id='pdate' name='pdate' style='display:table-row'>
			<td  align="right">Posting Date</td>
			<td><input name="postingdate" type="text" size="15"   id="postingdate" value="" readOnly />&nbsp;</td>
		</tr>
		<tr>
			<td align="right">Invoice No.<span class="mandatory">*</span></td>
			<td><input Type='text' name='deliveryno' id='deliveryno' size='10'  maxlength='14'   onblur="checkIsInvoiceNoExist()" value="" ></td>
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
				
				<input name="save" type=submit value=Search onclick="set('fetchDirectGRN');"/> &nbsp;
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
											<th width="15" height="25"><input type="checkbox" checked id="checkAll" name="checkAll" onchange="toggleCheckBox();"></th>
											<th style="width:225%" align="center"><p>Material Desc</p>	  </th>
											<th width="40" align="center">Pack Size<span class="mandatory">*</span></th>
											<th width="71" align="center">Quantity<span class="mandatory">*</span></th>
											<th width="71" align="center">Sale Rate(MRP)<span class="mandatory">*</span></th>
											<th width="71" align="center">Purc.Rate<span class="mandatory">*</span></th>
											<th width="31" align="center">Batch No<span class="mandatory">*</span></th>
											<th width="40" align="center">Free Qty</th>
											<th width="31" align="center">Expiry Date<span class="mandatory">*</span></th>
											<th width="76" align="center">MRP Amt.(Unit Cost)<span class="mandatory">*</span></th>
											<th width="76" align="center">CGST(%)</th>
											<th width="76" align="center">CGST Amt</th>
											<th width="76" align="center">SGST(%)</th>
											<th width="76" align="center">SGST Amt</th>
											<th width="69" align="center">Location</th>
											<th width="49" align="center">Store</th>  
											<th width="70" align="center">UOM</th>
											<th width="70" align="center">Material Group</th>
											<th width="70" align="center">HSN Code</th>
											<th width="50" align="center">Total Qty</th>
											<th width="50" align="center" style="display:none">Qty Received<span class="mandatory">*</span></th>
											<th width="71" align="center">Purc.Price</th>
											<th width="71" align="center">Sale Price</th>
											<th width="31" align="center">Date Of Production</th>
											<th width="76" align="center">Discount in %</th>
											<th width="76" align="center">Discount Amt.</th>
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
											while(it.hasNext()){%>
										<tr>
										<%		GoodsReceiveItemTbl gritem=(GoodsReceiveItemTbl)it.next();%>
													<input type='hidden' id='lineItemNo<%=k1%>' name='lineItemNo<%=k1%>' value="<%=gritem.getLineItemNo()%>"/>
													<input type='hidden' id='goodreceivelength' name='goodreceivelength' value="<%=al.size()%>"/>
													<td width="15" height="25"><input type="checkbox" name="lineNo<%=k1%>" id="lineNo<%=k1%>" checked ="true" onchange="getCalculation(<%=k1%>);removeMandatoryField(<%=k1%>)"  /></td>
													<td style="display:none;">
														<input type="hidden"	id="itr<%=k1%>"	name="itr<%=k1%>" value="<%=k1%>" style="display:none;"/>
													</td>
													<td  style="width:225" align="center"><p style="width:225"  id="materialdesc<%=k1%>"><%=gritem.getMsMatServiceHeaderSpTbl().getMaterialDesc()%></p>	 </td>
													<td style="display:none;">
														<input type="hidden"	id="materialdesc<%=k1%>"	name="materialdesc<%=k1%>" value="<%=gritem.getMsMatServiceHeaderSpTbl().getMaterialDesc()%>" style="display:none;"/>
													</td>
													<td width="40" align="center">
														<input name="pack<%=k1%>" type="text" style="width:65" id="pack<%=k1%>"  class="validate[required]" size="10" value="<%=gritem.getPack()%>"  onblur="getTotQty(<%=k1%>)" />  
													</td>
													<td width="50" align="center" >
														<input type="text"  size="10" style="width:65" id="qtyDelivered<%=k1%>" name="qtyDelivered<%=k1%>" class="input_field_medium validate[required]" value="<%=Math.round(gritem.getAcctualQty())%>" onblur="adjustQty(<%=k1%>)" />
													</td>
													<td width="71" align="center">
														<input name="rate<%=k1%>" maxlength='10' style="width:65" onKeyPress="if(this.value.length==10) return false;" oninput="validateInput(this)" type="text" id="rate<%=k1%>"  class='input_field_small validate[required,custom[amount]]' value="<%=df.format(gritem.getSaleRate())%>"  onblur="totMrpRate(this.value,<%=k1%>);checkSalePrice(this.value,<%=k1%>);" /> 
													</td>
															<%if(gritem.getPurcRate()!=null){%>
													   <td >
														<input type="text"	id="purcRate<%=k1%>" maxlength='10' onKeyPress="if(this.value.length==10) return false;" oninput="validateInput(this)"  style="width:65" class='input_field_small validate[required,custom[amount]]' name="purcRate<%=k1%>" value="<%=df.format(gritem.getPurcRate())%>" onblur="getPurcPriceByPurcRate(<%=k1%>)" />
														</td>
													<%}else{%>
													   <td >
														<input type="text"	id="purcRate<%=k1%>" maxlength='10' onKeyPress="if(this.value.length==10) return false;" oninput="validateInput(this)"  style="width:65" class='input_field_small validate[required,custom[amount]]' name="purcRate<%=k1%>" value='0.00' onblur="getPurcPriceByPurcRate(<%=k1%>)" />
														</td>
													<%}%>
															<td width="31" align="center">
														<input type="text" size="10" maxlength='30' id="batchNo<%=k1%>"  class="input_field_medium validate[required]" name="batchNo<%=k1%>"   value="<%=gritem.getBatchNo()%>" onblur="checkDuplicateBatchNo(this.value,this.id,<%=k1%>);" /> 
													    <input type="hidden" size="10" id="hbatchNo<%=k1%>"  class="input_field_small validate[required]" name="hbatchNo<%=k1%>"   value="<%=gritem.getBatchNo()%>"  /> 
													</td>
													<td width="40" align="center">
														<input name="freeQuantity<%=k1%>" style="width:45"  type="text" id="freeQuantity<%=k1%>" size="10" class="validate[custom[amount]]"  value="<%=Math.round(gritem.getFreeQuantity())%>" onblur="getTotQty(<%=k1%>)" />    
													</td>
														<td> 
													  <input name="expirydate<%=k1%>" class=" term input_field_small validate[required,custom[custdate],future[now]] text-input datepicker" style="width:85" type="text" id="expirydate<%=k1%>" size="10" value="<%=sdf.format(gritem.getExpiryDate())%>" />
													   <input name="hexpirydate<%=k1%>" class=" term input_field_small validate[required,custom[custdate],future[now]] text-input datepicker" type="hidden" id="hexpirydate<%=k1%>" size="10" value="<%=sdf.format(gritem.getExpiryDate())%>" />
													
													</td>
												<td width="76" align="center">
														<input type="text" style="width:65"  readonly id="mrp<%=k1%>" name="mrp<%=k1%>" class='input_field_small validate[required]' value='<%=df.format(gritem.getMrp())%>'/>
													    <input type="hidden"  readonly id="hmrp<%=k1%>" name="hmrp<%=k1%>" class='input_field_small validate[required]' value="<%=df.format(gritem.getMrp())%>"/>
												</td>
														<%if(gritem.getCgstpercentage()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="Cgstpercentage<%=k1%>"style="width:65"  name="Cgstpercentage<%=k1%>"  readOnly="true" value='<%=gritem.getCgstpercentage().getTaxRate()%>' />
																</td>
																<td style="display:none;">
																<input type=hidden size="10" id="cgstid<%=k1%>" name="cgstid<%=k1%>"  readOnly="true" value='<%=gritem.getCgstpercentage().getGstTaxId()%>' />
															</td>
													<%	}else{%>
															<td width="64" align="center">
																<input type=text size="10" id="Cgstpercentage<%=k1%>" style="width:65" name="Cgstpercentage<%=k1%>"  readOnly="true" value="" />
																<input type="hidden" size="10" id="cgstid<%=k1%>" name="cgstid<%=k1%>"  />
															</td>
													 <%	}if(gritem.getCgstamount()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="Cgstamount<%=k1%>" style="width:65" name="Cgstamount<%=k1%>"  readOnly="true" value='<%=df.format(gritem.getCgstamount())%>'/>
																
															</td>
													 <%}else{%>
															<td width="64" align="center">
																<input type=text size="10" id="Cgstamount<%=k1%>" style="width:65" name="Cgstamount<%=k1%>"  readOnly="true" value="" />
															</td>
													 <%}if(gritem.getSgstpercentage()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="Sgstpercentage<%=k1%>"style="width:65"  name="Sgstpercentage<%=k1%>"  readOnly="true" value='<%=gritem.getSgstpercentage().getTaxRate()%>' />
																</td>
																<td style="display:none;">
																<input type=hidden size="10" id="sgstid<%=k1%>" name="sgstid<%=k1%>"  readOnly="true" value='<%=gritem.getSgstpercentage().getGstTaxId()%>' />
															</td>
													<%	}else{%>
															<td width="64" align="center">
																<input type=text size="10" id="Sgstpercentage<%=k1%>" style="width:65" name="Sgstpercentage<%=k1%>"  readOnly="true" value="" />
																<input type="hidden" size="10" id="sgstid<%=k1%>" name="sgstid<%=k1%>"   />
															</td>
													 <%	}if(gritem.getSgstamount()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="Sgstamount<%=k1%>" style="width:65" name="Sgstamount<%=k1%>"  readOnly="true" value='<%=df.format(gritem.getSgstamount())%>'/>
															</td>
													 <%}else{%>
															<td width="64" align="center">
																<input type=text size="10" id="Sgstamount<%=k1%>" style="width:65" name="Sgstamount<%=k1%>"  readOnly="true" value="" />
															</td>
													 <%}%>
													
													<td width="69" align="center"><%=gritem.getMasterLocationTbl().getLocationDesc()%></td>
													<td style="display:none;">
														<input type="hidden"	id="locationid<%=k1%>"	name="locationid<%=k1%>" value="<%=gritem.getMasterLocationTbl().getLocationId()%>" style="display:none;"/>
													</td>
													<td width="49" align="center"><%=gritem.getMasterStoreTbl().getStoreDesc()%></td>
													<td style="display:none;">
														<input type="hidden"	id="storeId<%=k1%>"	name="storeId<%=k1%>" value="<%=gritem.getMasterStoreTbl().getStoreId()%>" style="display:none;"/>
													</td>
													<td width="70" align="center"><%=gritem.getMasterUomTbl().getUomDesc()%></td>
													<td style="display:none;">
														<input type="hidden"	id="uom<%=k1%>"	name="uom<%=k1%>" value="<%=gritem.getMasterUomTbl().getUomId()%>" style="display:none;"/>
													</td>
													
													<td width="70" align="center"><%=gritem.getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc()%></td>
													<td style="display:none;">
														<input type="hidden"	id="materialGroup<%=k1%>"	name="materialGroup<%=k1%>" value="<%=gritem.getMasterMaterialGroupSpTbl().getMaterialGroupSpId()%>" style="display:none;"/>
													</td>
													<%if(gritem.getMsMatServiceHeaderSpTbl().getHsnCode()!=null){%>
														<td width="70" align="center"><%=gritem.getMsMatServiceHeaderSpTbl().getHsnCode()%></td>
													<%}else{%>
														<td width="70" align="center"></td>
													<%}%>
													<td style="display:none;">
														<input type="hidden"	id="hsnCode<%=k1%>"	name="hsnCode<%=k1%>" value="<%=gritem.getMsMatServiceHeaderSpTbl().getHsnCode()%>" style="display:none;"/>
													</td>
													<td style="display:none" width="61" align="center"><%=gritem.getMasterVendorTbl().getVendorId()%></td>
													<td style="display:none;">
														<input type="hidden"	id="vendorId<%=k1%>"	name="vendorId<%=k1%>" value="<%=gritem.getMasterVendorTbl().getVendorId()%>" style="display:none;"/>
													</td>
													<td width="131" align="center" style="display:none">
														<input type=text  size="10" id="qtyUoE<%=k1%>" name="qtyUoE<%=k1%>" value="0" /></td>
													<td style="display:none;">
														<input type="hidden"	id="valuationClassId<%=k1%>" name="valuationClassId<%=k1%>" value="" style="display:none;"/>
													</td>
											        <td style="display:none;">
														<input type="hidden"	id="matId<%=k1%>"	name="matId<%=k1%>" value="<%=gritem.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId()%>" style="display:none;"/>
													</td>
													<td style="display:none;">
														<input type="hidden"	id="profitcenter<%=k1%>"	name="profitcenter<%=k1%>" value="" style="display:none;"/>
													</td>
													<td width="131" align="center" style="display:none">
														<input type=text  size="10" id="qtyUoE<%=k1%>" name="qtyUoE<%=k1%>" value="0" />
													</td>
													<td width="50" align="center" style="display:none;">
														<input type="hidden" readOnly size="10" id="quantityOrdered<%=k1%>" name="quantityOrdered<%=k1%>" value="<%=gritem.getAcctualQty()%>"/>
													</td>
													<td width="50" align="center"  style="display:none;">
														<input name="qtyreceived<%=k1%>"  type="hidden" id="qtyreceived<%=k1%>" size="10" class="validate[required,custom[amount]]"  value="<%=Math.round(gritem.getAcctualQty())%>"  onblur="getTotQty(<%=k1%>);checkqty(this.value,<%=gritem.getPoQuantity()%>,this.id,<%=gritem.getQtyReceived()%>,'<%=gritem.getBatchNo()%>');changeAmtBasedOnRecvQty(this.value,<%=gritem.getPoQuantity()%>,<%=gritem.getDiscountAmt()%>,<%=k1%>,<%=gritem.getSgstamount()%>,<%=gritem.getCgstamount()%>,<%=gritem.getIgstamount()%>);"   />   
													</td>
													<td width="40" align="center">
														<input name="totQtyWithFreeQty<%=k1%>" type="text" id="totQtyWithFreeQty<%=k1%>"  size="10" readonly="readonly" value="<%=gritem.getTotQtyReceived()%>"  />
													</td>
													<% if(gritem.getPoAmount()!=null){%>
														<td width="50" align="center"><input type="text" readOnly id="poAmount<%=k1%>" class='input_field_small' name="poAmount<%=k1%>" value="<%=df.format(gritem.getPoAmount())%>"/></td>
													<%} else { %>
														<td width="50" align="center"><input type="text" readOnly id="poAmount<%=k1%>" class='input_field_small' name="poAmount<%=k1%>" value="0"/></td>
													<%}%>
													<td width="71" align="center">
														<input type="text"  readonly id="qtyPrice<%=k1%>" name="qtyPrice<%=k1%>" class='input_field_small validate[required]' value="<%=df.format(((gritem.getAcctualQty()+gritem.getFreeQuantity())*gritem.getSaleRate()))%>"/>
													</td>
													
													
													<td  style="display:none" width="31" align="center">
														<input type="hidden" size="10" readonly id="stockid<%=k1%>" name="stockid<%=k1%>" class='input_field_small validate[required]' value="<%=gritem.getMasterStockTypeTbl().getStockTypeId()%>"/>
													</td>
													<td style="display:none">
														<input type="hidden" id="valuationClassId<%=k1%>"	name="valuationClassId<%=k1%>" value="" />
													</td>
													
													
													<td> 
														<input name="dateofpro<%=k1%>" style="width:85" class=" term input_field_small validate[required,custom[custdate],past[now]] text-input datepicker" type="text" id="dateofpro<%=k1%>" size="10" value="<%=sdf.format(gritem.getDateOfProduction())%>" />	
													</td>
													<%	if(gritem.getDiscountPercentage()!=null){%>
															<td width="64" align="center">
																<input type="text" size="10" id="dicountPercentage<%=k1%>" name="dicountPercentage<%=k1%>"  onblur="getDiscountAmt(<%=k1%>)" readOnly="true" value='<%=gritem.getDiscountPercentage()%>' />
															</td>
													<%	}else{%>
															<td width="64" align="center">
																<input type="text" size="10" id="dicountPercentage<%=k1%>" name="dicountPercentage<%=k1%>"   onblur="getDiscountAmt(<%=k1%>)" readOnly="true" value="" />
															</td>
													<%	}if(gritem.getDiscountAmt()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="discount<%=k1%>" name="discount<%=k1%>"  readOnly="true" onblur="getDiscountPercentage(<%=k1%>)" value='<%=df.format(gritem.getDiscountAmt())%>' />
																<input type=hidden size="10" id="origdiscount<%=k1%>" name="discount<%=k1%>"  display='none' readOnly="true" value='<%=df.format(gritem.getDiscountAmt())%>'  />
															</td>
													<%	}else{%> 
															<td width="64" align="center">
																<input type=text size="10" id="discount<%=k1%>" name="discount<%=k1%>"  onblur="getDiscountPercentage(<%=k1%>)" readOnly="true" value="" />
															</td>
													
													 <%	}if(gritem.getIgstpercentage()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="Igstpercentage<%=k1%>" name="Igstpercentage<%=k1%>"  readOnly="true" value='<%=gritem.getIgstpercentage().getTaxRate()%>' />
																</td>
																<td style="display:none;">
																<input type=hidden size="10" id="igstid<%=k1%>" name="igstid<%=k1%>"  readOnly="true" value='<%=gritem.getIgstpercentage().getGstTaxId()%>' />
															</td>
													<%	}else{%>
															<td width="64" align="center">
																<input type=text size="10" id="Igstpercentage<%=k1%>" name="Igstpercentage<%=k1%>"  readOnly="true" value="" />
																<input type="hidden" size="10" id="igstid<%=k1%>" name="igstid<%=k1%>"   />
															</td>
													 <%	}if(gritem.getIgstamount()!=null){%>
															<td width="64" align="center">
																<input type=text size="10" id="Igstamount<%=k1%>" name="Igstamount<%=k1%>"  readOnly="true" value='<%=df.format(gritem.getIgstamount())%>'/>
																
															</td>
													 <%}else{%>
															<td width="64" align="center">
																<input type=text size="10" id="Igstamount<%=k1%>" name="Igstamount<%=k1%>"  readOnly="true" value="" />
															</td>
													 <%}if((gritem.getIsApproved()!=null && gritem.getIsApproved()==1) || (gritem.getIsDisApproved()!=null && gritem.getIsDisApproved()==1) ){
															updateBtnFlag = false;
													}%>
													 <script>
															
															dynCalendarDisplay('<%=k1%>');	
															function dynCalendarDisplay(num) {		
																$('#dateofpro'+num).datepicker({  
																	dateFormat: 'dd/mm/yy',
																	maxDate: 0,
																	changeMonth: true,
																	changeYear: true,
																	yearRange: "-100:+0",
																});
																$('#expirydate'+num).datepicker({  
																	
																	dateFormat: 'dd/mm/yy',
																	minDate: 0,
																	changeMonth: true,
																	changeYear: true,
																	yearRange: "-100:+25",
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
							<td width="20%">
								Grand total
							</td>
							<td width="5%">
								<input type="text" id="grandTot" name="grandTot" value="" readonly />
							</td>							
						</tr>
						
						<tr>										
							<td width="20%">
								Dis Amt
							</td>
							<td width="5%">
								<input type="text" id="disTot" name="disTot" value="" readonly />
							</td>										
						</tr>
						
						<tr>										
							<td width="20%">
								Tot After Dis
							</td>
							<td width="5%">
								<input type="text" id="totAfterDisc" name="totAfterDisc" value="" readonly />
							</td>							
						</tr>
						<tr>										
							<td width="20%" style="font-size:12px">
								Cgst_Amt
							</td>
							<td>
								<input type="text" id="cgstTot" name="cgstTot" value="" readonly />
							</td>									
						</tr>
						<tr>										
							<td width="20%" style="font-size:12px">
								Sgst_Amt
							</td>
							<td>
								<input type="text" id="sgstTot" name="sgstTot" value="" readonly />
							</td>										
						</tr>
						<tr>										
							<td width="20%" style="font-size:12px">
								Igst_Amt
							</td>
							<td>
							<input type="text" id="igstTot" name="igstTot" value="" readonly />
							</td>										
						</tr>
						<tr>										
							<td width="50%">Handling Charges</td>
							<td>
								<input type="text" id="handlingCharges" name="handlingCharges"  readonly value="0.00" onChange="getHandChar()" />
							</td>
						</tr>
						<tr>										
							<td width="20%">
								Frieght
							</td>
							<td>
								<input type="text" id="others" name="others" readonly value="" onChange="getOthers()"/>
							</td>
						</tr>
						<tr>										
							<td width="20%">
								Net Amount
							</td>
							<td>
								<input type="text" id="totAmt" name="totAmt" value="" readonly />
							</td>
						</tr>
						<tr>
							<td id="updateBtnId" width="20%"><input type="button" id="update" name="update" value="Update" 
							onclick="if(check()){console.log('checkblance true');set('updateGoodsReceiveForOthers');document.getElementById('update').disabled=true}else{console.log('checkblance false');document.getElementById('update').disabled=false;return false;}"
							/></td>
							<td><input type="hidden" id="poId" name="poId"/></td>
						</tr>
					</table>
				</td>
			</tr>
		</table>
				<%	}if(!updateBtnFlag){%>
						<script>$("#updateBtnId").hide();</script>
					<%}%>	
</table>
</div>
</FORM>
</div>
</div>
</body>
