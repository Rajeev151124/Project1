<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.GoodsInventoryReceivedInputVO" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.utility.Utility" %> 
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.HashMap"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.bean.GoodsReceiveHeaderTbl"%>
<% Utility util = Utility.getInstance(); 
DecimalFormat df     	= 	new DecimalFormat("#0.00");
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request);
SimpleDateFormat sdfdate	=	new SimpleDateFormat("dd/MM/yyyy");
UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
Integer loginUserLocationId =  user.getMasterLocationTbl().getLocationId();
%>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
<SCRIPT LANGUAGE="JavaScript" type="text/javascript" SRC="js/timepicker.js"></SCRIPT>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
<script>
	$(document).ready(function() {
		 // Prevent form submission when "Enter" key is pressed
			$('#goodsinventory').on('keydown', function(e) {
				if (e.key === 'Enter') { 
					if ($('#save').is(':focus')) {
						e.preventDefault(); 
						check('saveGoodsReceive');
					} else if ($('#saveReturn').is(':focus')) {
                        e.preventDefault();
                       setReturnDel('saveReturnDelivery');
                    } else {
						e.preventDefault();
					}
				}
			});
		var stamp = new Date();
		var prodate = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());				
		if(document.getElementById("dateofpro1")!=null)
		document.getElementById("dateofpro1").value=prodate;
	});

	function test1(visibl) {
				if(visibl=="hide") {
					/*var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '34px,*'); */
					setElementVisibility(document.getElementById('main'),false,false);	
					setElementVisibility(document.getElementById('sub'),true,true);	
					$("#content_left_panel").css("width","3.5%");   
					$("#content").css("width","98.2%"); 
					$(".copyright").css("padding-left","2.5%");
				}else if(visibl=="show") {
				/*	var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '178px,*'); */
					setElementVisibility(document.getElementById('sub'),false,false);	
					setElementVisibility(document.getElementById('main'),true,true);
					$("#content_left_panel").css("width","15%");
					$("#content").css("width","initial"); 
					$(".copyright").css("padding-left","15px");
				}
			}

		$(function() {
			var date = new Date();
			var currentMonth = date.getMonth();
			var currentDate = date.getDate();
			var currentYear = date.getFullYear();
			$('#dateofpro1').datepicker({ 
				//beforeShowDay: $.datepicker.noWeekends,
				/* beforeShowDay: function(day) {
				var day = day.getDay();
				if (day == 2 || day == 1) {
				return [false, "somecssclass"]
				} else {
				return [true, "someothercssclass"]
				}
				},
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',*/
				dateFormat: 'dd/mm/yy',
				maxDate: new Date,
				changeMonth: true,
				changeYear: true,
				yearRange: "-100:+0",
			
			});
			$('#expirydate1').datepicker({ 
				/*minDate: new Date,
				dateFormat: 'dd/mm/yy',*/
				dateFormat: 'dd/mm/yy',
				minDate: new Date,
				changeMonth: true,
				changeYear: true,
				yearRange: "-100:+25",
			
			});
            $('#invoiceDate').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true
			});
		});
		//});//]]> 
		function isNumberKey(evt){
				var charCode = (evt.which) ? evt.which : evt.keyCode;
				if (charCode != 46 && charCode > 31 && (charCode < 48 || charCode > 57))
				return false;
				return true;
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
				yearRange: "-100:+25",
			});
		}
		var iteration;
		function checkqty(qty,poqty,id,tqty){
			   // alert("checkqty")
				//commented old code==> below
				//var //qtyrec;	
				 //alert("qty==>"+qty+"poqty====>"+poqty+"====>"+tqty);
				// qtyrec=parseInt(qty)+parseInt(tqty);
				// if(parseInt(qtyrec) > parseInt(poqty)){
				// alert("GR Qty Exceeds PO Qty by "+(parseInt(qtyrec)-parseInt(poqty)));
				// document.getElementById(id).value="";
				// document.getElementById(id).focus();
				// }
				console.log("id"+id);
				var qtyreceived = document.getElementById("qtyreceived"+(id.match(/\d+/))).value;
				if(parseInt(qtyreceived)<=0){ 
						//document.getElementById("qtyreceived"+(id.match(/\d+/))).removeEventListener('blur', checkqty);
						document.getElementById("qtyreceived"+(id.match(/\d+/))).focus();
						document.getElementById("qtyreceived"+(id.match(/\d+/))).value="";
						alert("Qty Received should not be zero/empty");	
						
						
				}
				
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
				/*var matDesc = "";
				if(id.length<=12){
					matDesc=document.getElementById("matdesc"+(id.substr(id.length-1))).innerHTML;
				}else{
					matDesc=document.getElementById("matdesc"+(id.substr(id.length-2))).innerHTML;
				}*/
				var matDesc = document.getElementById("matdesc"+(id.match(/\d+/))).innerHTML;
				var purcRate = document.getElementById("purcRate"+(id.match(/\d+/))).value;
				var qtyDelivered;//poqty
				var qtyreceived;
				var tqty1=0.0;//totalqty
				var prevousqty;
				
				for(var i=minLineNumberOfTable;i<=maxLineNumOfTable;i++){
					if(document.getElementById("matdesc"+i)!=null && document.getElementById("matdesc"+i).innerHTML!="undefined" && document.getElementById("matdesc"+i).innerHTML!=null && document.getElementById("matdesc"+i).innerHTML!="NaN" &&
						document.getElementById("purcRate"+i)!=null && document.getElementById("purcRate"+i).innerHTML!="undefined" && document.getElementById("purcRate"+i).innerHTML!=null && document.getElementById("purcRate"+i).innerHTML!="NaN"){
					   var tmpMatdesc = document.getElementById("matdesc"+i).innerHTML;
					   var tmppurcRate = document.getElementById("purcRate"+i).value;
					  
					   if(tmpMatdesc==matDesc && tmppurcRate==purcRate){
							if(document.getElementById("lineNo"+i).checked==true && document.getElementById("qtyreceived"+i)!=null && document.getElementById("qtyreceived"+i).value!="NaN" && document.getElementById("qtyreceived"+i).value!=""){  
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
				//alert("tqty1***"+tqty1);
				if(parseInt(tqty1) > parseInt(qtyDelivered)){
					console.log("===PO"+id);
						let message = "GR Qty Exceeds PO Qty by "+(parseInt(tqty1)-parseInt(qtyDelivered));
						document.getElementById("qtyreceived"+(id.match(/\d+/))).value="";
						document.getElementById("totQtyWithFreeQty"+(id.match(/\d+/))).value="";
						document.getElementById("qtyreceived"+(id.match(/\d+/))).focus();
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Good Receive', 
							message:  message, 
							timeout:   3000 
						});
						return false;
				}
			
		}
		function changeAmtBasedOnRecvQty(recevQty,poOrderedQty,totalDiscAmt,iteration,totalSgstAmt,totalCgstAmt,totalIgstAmt){
              //alert("recQty==>"+recevQty);
            //alert("PoOrderqty==>"+poOrderedQty);
			//alert("totalDiscAmt==>"+totalDiscAmt);
			//alert("totalVatAmt===>"+totalVatAmt);
			if(totalDiscAmt!="" && recevQty!="" && parseFloat(totalDiscAmt)>0 ){
				var purrate =document.getElementById('purcRate'+iteration).value;
				var discper =document.getElementById('dicountPercentage'+iteration).value;
				discAmt = (((parseFloat(recevQty)*parseFloat(purrate))*discper))/100;
				document.getElementById('discount'+iteration).value = discAmt.toFixed(2);
			}else{
				document.getElementById('discount'+iteration).value = "";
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
				
			getCalculation(iteration);
		}
		
		function checkTransferPostingQty(val,iteration){
			if(val!="")
			{
				var batQty = "";
				if(iteration==1)
					batQty = document.getElementById("batchQty1").value;
				else
					batQty = document.getElementById("batchQty"+iteration).value;
				if(parseInt(val)>parseInt(batQty)){
					alert("Quantity exceeds Batch Quantity by "+(parseInt(val)-parseInt(batQty)));
					document.getElementById("qtyDelivered1").value = "";    
				}
			}
		}
		
		function checkReturnQuantity(retQty,qtyOrdered,freeQty,alreadyRetnQty,pack,i,delQty,batchNo,expDate,materialId,currentAvailStock,qtyReceived){
			var totQty="";
			var totalRetQty = parseInt(retQty)*parseInt(pack);
			if(parseInt(totalRetQty)>parseInt(currentAvailStock)){	
				alert("Return quantity exceeds current quantity");
				document.getElementById("returnrec_qty"+i).value="";
			}
			totQty =parseInt(totalRetQty)+parseInt(alreadyRetnQty);
			if(parseInt(totQty)>parseInt(qtyReceived)){
				if(parseInt(alreadyRetnQty)>0){
					alert("You already returned"+ alreadyRetnQty+ " , so you can return only " +(qtyReceived-alreadyRetnQty));
				}else{
					alert("Return Quantity exceeds Delivered Quantity");
				}
				document.getElementById("returnrec_qty"+i).value="";
			}
			/*var totQty	="";
			var totalRetQty	   =	parseInt(retQty)+parseInt(alreadyRetnQty); 
			retQty	=	retQty*pack;
			if(retQty!=""){
				$.ajax({
						type: "GET",
						url: "goodsreceived.do?dispatch=getBalanceQuantity&batchNo="+batchNo+"&expDate="+expDate+"&materialId="+materialId,
						dataType:"json",
						success: function(data){
							if(data.balanceQty.length){
								$.each(data.balanceQty, function(i,data){
									document.getElementById("balQuantity").value = data.quantity;
								 });
							}
						}
				});		
				var totReturnQty = parseInt(retQty)*parseInt(pack); 
				if(totReturnQty<=document.getElementById("balQuantity").value){
					alert("Return Quantity exceeds Physical Quantity");
					document.getElementById("returnrec_qty"+i).value="";
				}
				if(parseInt(retQty)>parseInt(delQty)){
					alert("Return Quantity exceeds Delivered Quantity by "+(parseInt(retQty)-parseInt(delQty)));
					document.getElementById("returnrec_qty"+i).value="";
				}else if(parseInt(totalRetQty)>parseInt(qtyOrdered)){
					alert("Return Quantity exceeds Quantity  ordered");
				}
				else{
					if(parseInt(retQty)>parseInt(batQty)){
						alert("Deficit of "+(parseInt(retQty)-parseInt(batQty))+" quantity");			
					}			
				}
				
			}*/
		}
		
		function getStoreCheck2(str,itn){
			var matid=str;
			iteration=itn;
			xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else{
				//var url="js/uomDesc.jsp?matid="+matid;
				var url        =   "ajaxAction.do?dispatch=getUOMCheckByMaterial&matId="+str+"";
				xmlHttp.onreadystatechange=storeCheckChange; 
				xmlHttp.open("GET",url,true);
				xmlHttp.send(null);
			}
		}
		
		function storeCheckChange(){ 
			if (xmlHttp.readyState==4)
			{
				var length=0;
				if(document.getElementById('goodreceiveothers').value!="" && document.getElementById('goodreceiveothers').value!="0"){
					length=document.getElementById('goodreceiveothers').value;			
				}
				var result=xmlHttp.responseText;
				var uom=result.split("-");
				var k=0;
				var aa=0;
				var count=0;
				var count1=0;
				var locstore=uom[2].split(",");
				while(k<locstore.length)
				{
					if(document.getElementById('recotherstoreid'+iteration).value!="")
					{
						aa=1;				
						k++;
						if(document.getElementById('recotherstoreid'+iteration).value==locstore[k]){
							count1++;
						}
					}
					k++;	
				}
				if(count1!=1 && aa==1)
				{
					alert("Material not assigned to Store");
					document.getElementById('recotherstoreid'+iteration).value="";
					return "false";
				}			
			}
		}
		// check reason for return
		function checkreason(x){
			var flag=false;
			for(var i=1; i<=document.getElementById('rowLength').value; i++){
				if(document.getElementById("returnreceived"+i).checked==true){
					if(document.getElementById("returnrec_qty"+i).value==''){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Return Delivery', 
							message:  'Please enter Quantity', 
							timeout:   2000 
						});
						return false;
					}	
					flag=true;
				}else{	
				document.getElementById("returnrec_qty"+i).value='';	
					}
				}
				if(flag){
					if(document.getElementById('reason4return').value==""){
				alert('Please Enter Reason for Return');
				return false;
			}
			if(document.getElementById('movementTypeId').value==""){
				alert('please Enter Movement Type ');
				return false;
			}
			if(document.getElementById('deliveryno').value==""){
				alert('please Enter Invoice No ');
				return false;
			}
			else{
				//document.goodsinventory.dispatch.value=x;
				//document.goodsinventory.submit();
				return true;
		       }
			}else{
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Return Delivery', 
				message:  'Please Select Atleast One', 
				timeout:   2000 
			});
			return false;
		}
		
		}
		function setReturnDel(x){
			document.goodsinventory.dispatch.value=x;
			document.goodsinventory.submit();
		}
			// goods transfer validations
		function checkTransfer(x){
			if(document.getElementById('movementTypeId').value==""){
				alert('Please Enter movement Type');
				return false;
			}
			if(document.getElementById('transaction').value=='Transfer Posting'){
				if(document.getElementById('refDocType').value=='Others'){  
					if (document.getElementById('transferotherlen').value >=0)	{
						var a=document.getElementById('transferotherlen').value;
						var b;
						var j=0;
						for(b=1; b <= a;b++){
							if(document.getElementById('grnoother'+b).checked ==true){
								j++;
								//	return true;
							}
						}
						if(j>0){
							document.goodsinventory.dispatch.value=x;
							document.goodsinventory.submit();
						}else{
							alert("please select check box");
							return false;
						}		
					}
				}else{
					if(document.getElementById('grnoother1').checked ==false){
						alert("please select check box");
						return false;
					}
					else{
						document.goodsinventory.dispatch.value=x;
						document.goodsinventory.submit();
					}	
				}
			}
			else{
			document.goodsinventory.dispatch.value=x;
			document.goodsinventory.submit();
			}
		}	
		//for goods issue
		function getStoreCheck3(str,itn){
		var matid=str;
		iteration=itn;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null)
		{
		alert ("Your browser does not support AJAX!");
		return;
		} 
		else
		{
		//var url="js/uomDesc.jsp?matid="+matid;
		var url        =   "ajaxAction.do?dispatch=getUOMCheckByMaterial&matId="+str+"";
		xmlHttp.onreadystatechange=storeCheckChange3; 
		xmlHttp.open("GET",url,true);
		xmlHttp.send(null);
		}
		}
		function setReset(target){
			document.goodsinventory.dispatch.value=target;
			
		}
		function storeCheckChange3(){ 
			if (xmlHttp.readyState==4){
				var length=0;
				if(document.getElementById('gissueothertable').value!="" && document.getElementById('gissueothertable').value!="0")
				{
					length=document.getElementById('gissueothertable').value;			
				}
				var result=xmlHttp.responseText;
				var uom=result.split("-");
				var k=0;
				var aa=0;
				var count=0;
				var count1=0;
				var locstore=uom[2].split(",");
				while(k<locstore.length)
				{
					if(document.getElementById('recotherstoreid'+iteration).value!=""){
						aa=1;				
						k++;
						if(document.getElementById('recotherstoreid'+iteration).value==locstore[k])
						{
							count1++;
						}	
					}
					k++;	
				}
				if(count1!=1 && aa==1)
				{
				alert("Material not assigned to Store");
				document.getElementById('recotherstoreid'+iteration).value="";
				return "false";
				}			
			}
		}
		// end
		// start of transfer material chk
		function getStoreCheck4(str,itn){
			var matid=str;
			//	fieldName = name;
			//	fieldName1 = name1;
			iteration=itn;
			// alert(matid);
			xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
			{
				//var url="js/uomDesc.jsp?matid="+matid;
				var url        =   "ajaxAction.do?dispatch=getUOMCheckByMaterial&matId="+str+"";
				xmlHttp.onreadystatechange=storeCheckChange4;
				xmlHttp.open("GET",url,true);
				xmlHttp.send(null);
			}
		}
		function storeCheckChange4(){ 
			if (xmlHttp.readyState==4){
				var length=0;
				if(document.getElementById('goodreceiveothers').value!="" && document.getElementById('goodreceiveothers').value!="0"){
					length=document.getElementById('goodreceiveothers').value;			
				}
				var result=xmlHttp.responseText;
				var uom=result.split("-");
				var k=0;
				var aa=0;
				var count=0;
				var count1=0;
				var locstore=uom[2].split(",");
				while(k<locstore.length)
				{
					  if(document.getElementById('recotherstoreid'+iteration).value!=""){
							aa=1;				
							k++;
						if(document.getElementById('recotherstoreid'+iteration).value==locstore[k]){
							count1++;
						}	
				  	  }
					  k++;	
				}
				if(count1!=1 && aa==1)
				{
				alert("Material not assigned to Store");
				document.getElementById('recotherstoreid'+iteration).value="";
				return "false";
				}			
			}
		}
		function getStoreCheck5(str,itn){
			var matid=str;
			//	fieldName = name;
			//	fieldName1 = name1;
			iteration=itn;
			// alert(matid);
			xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null){
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else{
				//var url="js/uomDesc.jsp?matid="+matid;
				var url        =   "ajaxAction.do?dispatch=getUOMCheckByMaterial&matId="+str+"";
				xmlHttp.onreadystatechange=storeCheckChange5;
				xmlHttp.open("GET",url,true);
				xmlHttp.send(null);
			}
		}
		function storeCheckChange5(){ 
			if (xmlHttp.readyState==4)	{
				var length=0;
				if(document.getElementById('goodreceiveothers').value!="" && document.getElementById('goodreceiveothers').value!="0")
				{
					length=document.getElementById('goodreceiveothers').value;			
				}
				var result=xmlHttp.responseText;
				var uom=result.split("-");
				var k=0;
				var aa=0;
				var count=0;
				var count1=0;
				var locstore=uom[2].split(",");
				while(k<locstore.length)
				{
					if(document.getElementById('tostore'+iteration).value!="")
				{
				aa=1;				
				k++;
				if(document.getElementById('tostore'+iteration).value==locstore[k])
				{
					count1++;
				}	
				}
				k++;	
				}
				if(count1!=1 && aa==1)
				{
					alert("Material not assigned to Store");
					document.getElementById('tostore'+iteration).value="";
					return "false";
				}			
			}
		}
		// end of 
		function GetValueFromChildRer(id){
			document.getElementById('poid').value=id;
		}
		function GetPONoFromChild(id){
			document.getElementById('poid').value=id;
		}
		
		function GetMaterialDocumentIDFromChild(id,challonNo){
			document.getElementById('poid').value=id;
			document.getElementById('deliveryno').value=challonNo;
		}
		
		function GetValueFromChild(id){
			document.getElementById('poid').value=id;
		}
		
		function GetDocNoFromChild(id){
			document.getElementById('poid').value=id;
		}
		
		function getmaterial(val){
			var url="materialSFS.jsp?lno="+val+"";
			window.open(url,'123','width=850,height=650')
		}
		
		function getbatchno(val,mat,loc,store)	{
			var matidval = document.getElementById(mat).value;
			
			var fromLoc = document.getElementById(loc).value;
			
			var fromStore = document.getElementById(store).value;
			
			var url="inventoryBatchSearch.jsp?lno='"+val+"'&matidval='"+matidval+"'&fromLocation='"+fromLoc+"'&fromStore='"+fromStore+"'";
			window.open(url,'123','width=850,height=650')
		}
		
		function getbatchnoIssue(val,mat,loc,store){
			var matidval = document.getElementById(mat).value;
			var location = document.getElementById(loc).value;
			var store = document.getElementById(store).value;
			var url="inventoryBatchSearch.jsp?lno='"+val+"'&matidval='"+matidval+"'&issue=issue&fromLocation='"+location+"'&fromStore='"+store+"'";
			window.open(url,'123','width=850,height=650')
		}
		
		function getMaterialIdFromMaterialSFS(val,fieldname,name,center,profit,amount)
		{	
			document.getElementById("materialid"+fieldname).value=val;
			document.getElementById("materialname"+fieldname).value=name;
			document.getElementById("costcenter"+fieldname).value=center;
			document.getElementById("costprofit"+fieldname).value=profit;
			document.getElementById("costamount"+fieldname).value=amount;
			document.getElementById("materialname"+fieldname).focus();
			getUom(val,fieldname);	
			//getMaterialLocation(val,"locationidnew"+fieldname);
			//getMaterialToLocation(val,"tolocation"+fieldname);
		}
		
		function test(val,iteration){
			getMaterialLocation(val,"locationidnew"+iteration);
			getMaterialToLocation(val,"tolocation"+iteration);
		}
		function GetValueFromChild(batch,qty,lineno,materialDocumentId)
		{
			document.getElementById("batchno"+lineno).value=batch;
			if(lineno==1){
				document.getElementById("batchQty1").value=qty;
				document.getElementById("materialDocumentID1").value=materialDocumentId;
			}	
			else
				document.getElementById("batchQty"+lineno).value=qty;
				document.getElementById("materialDocumentID"+lineno).value=materialDocumentId;
			}
		function GetValueFromIssue(batch,qty,lineno,materialDocumentId){
				document.getElementById("batchNo"+lineno).value=batch;
				document.getElementById("materialDocumentID"+lineno).value=materialDocumentId;
		}
			//to get Uom 
		function getUom(str,fieldname){
			alert("uom");
			var materialid=str;
			xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
			{
				//var url="getUom.jsp?materialid="+materialid;
				var url        =   "ajaxAction.do?dispatch=getUom&materialid="+materialid;
				xmlHttp.onreadystatechange=function(){MateChanged(fieldname)};
				xmlHttp.open("GET",url,true);
				xmlHttp.send(null);
			}
		}
		function MateChanged(fieldname) 
			{ 
			alert("MateChanged");
			if (xmlHttp.readyState==4)
			{ 
				var result=xmlHttp.responseTEXT;
				var disp=result.split(",");
				if(document.getElementById("unitOfEntry"+fieldname))
				{
					document.getElementById("unitOfEntry"+fieldname).value=disp[2];
					document.getElementById("uomDesc"+fieldname).value=disp[3];
				}
				//	document.getElementById("location").innerHTML="<select name='locationid' id='locationid'>"+xmlHttp.responseTEXT+"</select>";
			}
		}
		//end of UOM
		//start of addrow
		function addRowToGReceive(){
			//var count =document.getElementById("itemCount").value;
			var mlastRow=document.getElementById('goodreceiveothers').rows.length-1;
			// if(aRow1.value !='')
			//	{
			// set the textbox as readonly ...
			var tbl = document.getElementById('goodreceiveothers');
			var lastRow = tbl.rows.length-1;
			// if there's no header row in the table, then iteration = lastRow + 1
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			
			// create a new cell  --0 or Index
			// var cell0 = row.insertCell(0);
			//var textNode = document.createTextNode(Sancks);
			//var el0=document.createElement('LABLE');
			//el0.type='lable';
			//el0.name='amsnacks'+iteration;
			//el0.id='amsnacks'+iteration;
			
			//cell0.appendChild(el0);
			
			// create a new cell  --0
			var cell0 = row.insertCell(0);
			var el0 = document.createElement('input');
			el0.type = 'checkbox';
			el0.name = 'grnoother' + iteration;
			el0.id = 'grnoother' + iteration;
			el0.checked =true;
			el0.onclick	= function(){removeMandatoryField(document.getElementById('grnoother' + iteration).checked,iteration) }; 
			cell0.appendChild(el0); 
			
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1 = document.createElement('input');
			el1.type = 'hidden';
			el1.name = 'materialid' + iteration;
			el1.id = 'materialid' + iteration;
			el1.size = 6;
			var el1_1 = document.createElement('input');
			el1_1.type = 'text';
			el1_1.name = 'materialname' + iteration;
			el1_1.id = 'materialname' + iteration;
			el1_1.size = 11;  
			var el1_2 = document.createElement('input');
			el1_2.type = 'button';
			el1_2.value="....";
			el1_2.onclick=function(){getmaterial(iteration)};
			
			cell1.appendChild(el1); 
			cell1.appendChild(el1_1); 
			cell1.appendChild(el1_2); 
			/* var cell2 = row.insertCell(2);
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'qtyordered' + iteration;
			el2.id = 'qtyordered' + iteration;
			el2.size = 11;  
			cell2.appendChild(el2); */
			var cell3 = row.insertCell(2);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'uomdesc' + iteration;
			el3.id = 'uomdesc' + iteration;
			el3.size = 11;  
			cell3.appendChild(el3);  
			var cell4 = row.insertCell(3);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'matgrpdesc' + iteration;
			el4.id = 'matgrpdesc' + iteration;
			el4.size = 11;  
			var el4_1 = document.createElement('input');
			el4_1.type = 'hidden';
			el4_1.name = 'matgrpid' + iteration;
			el4_1.id = 'matgrpid' + iteration;
			el4_1.size = 11;  
			cell4.appendChild(el4_1); 
			cell4.appendChild(el4);    
			var cell5 = row.insertCell(4);
			var el5 = document.createElement('SELECT') ;
			el5.name = 'locationidnew' + iteration;
			el5.id = 'locationidnew' + iteration;
			el5.onchange=function(){getStores(this.value,'recotherstoreid'+iteration)};
			/* var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			objOption.value="";
			el5.options.add(objOption) */
			<% 	try {
			Hashtable ht= util.getLocationList();
			ArrayList listOfIds =(ArrayList)ht.get("Ids");
			int id=0; String desc="";
			for(int i=0;i<listOfIds.size();i++){
			id = Integer.parseInt(listOfIds.get(i).toString());
			desc = ht.get(id).toString();%>
			var objOption1 = document.createElement('option') ;  
			objOption1.text="<%=desc%>"; 
			objOption1.value="<%=id%>";
			<%if(id==loginUserLocationId){%>
				objOption1.selected=true;
				el5.options.add(objOption1)
			<%}%>
			
			<% 		} 
			}catch(Exception ex){ex.printStackTrace();}   %>
			cell5.appendChild(el5); 
			getStores(document.getElementById('locationidnew'+iteration).value,'recotherstoreid'+iteration);
			
			var cell6 = row.insertCell(5);
			var el6 = document.createElement('SELECT') ;
			el6.name = 'recotherstoreid' + iteration;
			el6.id = 'recotherstoreid' + iteration;
			el6.onchange=function(){getStoreCheck2(document.getElementById('materialid'+iteration).value, iteration)};
			var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			objOption.value="";
			el6.options.add(objOption) ;
			cell6.appendChild(el6);  
			
			var cell8 = row.insertCell(6);
			var el8 = document.createElement('input');
			el8.type = 'text';
			el8.name = 'qtyDelivered' + iteration;
			el8.id = 'qtyDelivered' + iteration;
			el8.size = 11;  
			cell8.appendChild(el8); 
			/*var cell9 = row.insertCell(8);
			var el9 = document.createElement('input');
			el9.type = 'text';
			el9.name = 'uomdesc' + iteration;
			el9.id = 'uomdesc' + iteration;
			el9.size = 11;  
			cell9.appendChild(el9);    */ 
			var cell10 = row.insertCell(7);
			cell10.id='selfexp2'+iteration;
			var el10 = document.createElement('input');
			el10.type = 'text';
			el10.name = 'dateofpro' + iteration;
			el10.id = 'dateofpro' + iteration;
			var stamp = new Date();
			el10.value = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
			el10.setAttribute('class','input_field_medium validate[required,custom[custdate],past[now]]');
			el10.size = 11; 
			//el10.readOnly = true; 
			//var el1_1 = document.createElement('input');
			//el1_1.type = 'button';
			//el1_1.value ='Calc Shelf Life';
			//el1_1.onclick=function (){checkdatenew(document.getElementById('dateofpro'+iteration).value,'',iteration,document.getElementById('recotherstoreid' + iteration).value,document.getElementById('materialid' + iteration).value)};
			cell10.appendChild(el10); 
			//cell10.appendChild(el1_1); 
			
			var cell1011 = row.insertCell(8);
			var el1011 = document.createElement('input');
			el1011.type = 'text';
			el1011.name = 'expirydate' + iteration;
			el1011.id = 'expirydate' + iteration;
			el1011.setAttribute('class','input_field_medium validate[required,custom[custdate],future[now]]');
			el1011.size = 11; 
			//el1011.readOnly = true; 
			cell1011.appendChild(el1011); 
			
			
			/*var cell11 = row.insertCell(9);
			var el11 = document.createElement('SELECT') ;
			el11.name = 'stockid' + iteration;
			el11.id = 'stockid' + iteration;
			<% 
			try {
			ArrayList a21=new ArrayList();
			if(session.getAttribute("StockTypeList")!=null)
			{
			a21=(ArrayList)session.getAttribute("StockTypeList");         
			} 
			if(a21.size()>0 && a21!=null)
			{
			Iterator it12 = a21.iterator();
			while(it12.hasNext())
			{
			GoodsInventoryReceivedInputVO viVO2=(GoodsInventoryReceivedInputVO)it12.next(); 
			%>
			var objOption1 = document.createElement('option') ;  
			objOption1.text="<%=viVO2.getStocktypeDesc()%>"; 
			objOption1.value="<%=viVO2.getStocktype()%>";
			el11.options.add(objOption1);
			
			<% 				}
			}
			}catch(Exception ex){ex.printStackTrace();}
			
			%> 
			cell11.appendChild(el11);*/   
			var cell12 = row.insertCell(9);
			var el12 = document.createElement('input');
			el12.type = 'text';
			el12.name = 'batchNo' + iteration;
			el12.id = 'batchNo' + iteration;
			el12.setAttribute('class','input_field_medium validate[required]');
			el12.setAttribute('maxlength',30);			
			el12.size = 11;  
			cell12.appendChild(el12);
			
			var cell13 = row.insertCell(10);
			var el13 = document.createElement('input');
			el13.type = 'text';
			el13.name = 'mrp' + iteration;
			el13.id = 'mrp' + iteration;
			el13.setAttribute('class','input_field_medium validate[required]');
			el13.size = 11;  
			cell13.appendChild(el13);
			
			//var cell14 = row.insertCell(12);
			var el14 = document.createElement('input');
			el14.type = 'hidden';
			el14.name = 'costcenter' + iteration;
			el14.id = 'costcenter' + iteration;
			//cell14.appendChild(el14);
			
			//var cell15 = row.insertCell(13);
			var el15 = document.createElement('input');
			el15.type = 'hidden';
			el15.name = 'costprofit' + iteration;
			el15.id = 'costprofit' + iteration;
			//cell15.appendChild(el15);
			
			//var cell16 = row.insertCell(14);
			var el16 = document.createElement('input');
			el16.type = 'hidden';
			el16.name = 'costamount' + iteration;
			el16.id = 'costamount' + iteration;
			//cell16.appendChild(el16);
			cell13.appendChild(el14);
			cell13.appendChild(el15);
			cell13.appendChild(el16);
			document.getElementById('goodreceiveotherslen').value=iteration;
			dynCalendar(iteration);
			$("#goodsinventory").validationEngine();
		}
		//
		function addRowToGIssue(){
			//var count =document.getElementById("itemCount").value;
			var mlastRow=document.getElementById('gissueothertable').rows.length-1;
			// if(aRow1.value !='')
			//	{
			// set the textbox as readonly ...
			
			var tbl = document.getElementById('gissueothertable');
			var lastRow = tbl.rows.length;
			
			// if there's no header row in the table, then iteration = lastRow + 1
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow-1);
			// create a new cell  --0 or Index
			// var cell0 = row.insertCell(0);
			//var textNode = document.createTextNode(Sancks);
			//var el0=document.createElement('LABLE');
			//el0.type='lable';
			//el0.name='amsnacks'+iteration;
			//el0.id='amsnacks'+iteration;
			//cell0.appendChild(el0);
			// create a new cell  --0
			var cell0 = row.insertCell(0);
			var el0 = document.createElement('input');
			el0.type = 'checkbox';
			el0.checked ="true";
			el0.name = 'ginoother' + iteration;
			el0.id = 'ginoother' + iteration;
			cell0.appendChild(el0); 
										  
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1 = document.createElement('input');
			el1.type = 'hidden';
			el1.name = 'materialid' + iteration;
			el1.id = 'materialid' + iteration;
			el1.size = 6;
			var el1_1 = document.createElement('input');
			el1_1.type = 'text';
			el1_1.name = 'materialname' + iteration;
			el1_1.id = 'materialname' + iteration;
			el1_1.size = 11;  
			var el1_2 = document.createElement('input');
			el1_2.type = 'button';
			el1_2.value="....";
			el1_2.onclick=function(){getmaterial(iteration)};
									  
			cell1.appendChild(el1); 
			cell1.appendChild(el1_1); 
			cell1.appendChild(el1_2); 
			/* var cell2 = row.insertCell(2);
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'qtyordered' + iteration;
			el2.id = 'qtyordered' + iteration;
			el2.size = 11;  
			cell2.appendChild(el2); */
			var cell3 = row.insertCell(2);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'uomdesc' + iteration;
			el3.id = 'uomdesc' + iteration;
			el3.size = 11;  
			cell3.appendChild(el3);  
			/*var cell4 = row.insertCell(3);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'matgrpdesc' + iteration;
			el4.id = 'matgrpdesc' + iteration;
			el4.size = 11;  
			cell4.appendChild(el4);  */  
			var cell5 = row.insertCell(3);
			var el5 = document.createElement('SELECT') ;
			el5.name = 'locationidnew' + iteration;
			el5.id = 'locationidnew' + iteration;
			el5.onchange=function(){getStores(this.value,'recotherstoreid'+iteration)};
			/*var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			objOption.value="";
			el5.options.add(objOption) */
			<% 	try	{
			Hashtable ht= util.getLocationList();
			ArrayList listOfIds =(ArrayList)ht.get("Ids");
			int id=0; String desc="";
			for(int i=0;i<listOfIds.size();i++)
			{
			id = Integer.parseInt(listOfIds.get(i).toString());
			desc = ht.get(id).toString();%>
			var objOption1 = document.createElement('option') ;  
			objOption1.text="<%=desc%>"; 
			objOption1.value="<%=id%>";
			el5.options.add(objOption1)
			<% 				}
			}catch(Exception ex){ex.printStackTrace();} %>
			
			cell5.appendChild(el5);
			getStores(document.getElementById('locationidnew' + iteration).value,'recotherstoreid'+iteration);
			
			var cell6 = row.insertCell(4);
			var el6 = document.createElement('SELECT') ;
			el6.name = 'recotherstoreid' + iteration;
			el6.id = 'recotherstoreid' + iteration;
			el6.onchange=function(){getStoreCheck3(document.getElementById('materialid'+iteration).value, iteration)};
			var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			objOption.value="";
			el6.options.add(objOption) 
			cell6.appendChild(el6);   
			
			var cell8 = row.insertCell(5);
			var el8 = document.createElement('input');
			el8.type = 'text';
			el8.name = 'qtyDelivered' + iteration;
			el8.id = 'qtyDelivered' + iteration;
			el8.size = 11;  
			cell8.appendChild(el8); 
			var cell9 = row.insertCell(6);
			var el11 = document.createElement('SELECT') ;
			el11.name = 'stockid' + iteration;
			el11.id = 'stockid' + iteration;
			<% 		try {
			ArrayList a21=new ArrayList();
			if(session.getAttribute("StockTypeList")!=null){
			a21=(ArrayList)session.getAttribute("StockTypeList");         
			}if(a21.size()>0 && a21!=null){
			Iterator it12 = a21.iterator();
			while(it12.hasNext()){
				GoodsInventoryReceivedInputVO viVO2=(GoodsInventoryReceivedInputVO)it12.next();%>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=viVO2.getStocktypeDesc()%>"; 
				objOption1.value="<%=viVO2.getStocktype()%>";
				el11.options.add(objOption1)
			<% 				}
			}
			}catch(Exception ex){ex.printStackTrace();}%> 
			cell9.appendChild(el11);     
			var cell12 = row.insertCell(7);
			var el12 = document.createElement('input');
			el12.type = 'text';
			el12.name = 'batchNo' + iteration;
			el12.id = 'batchNo' + iteration;
			el12.setAttribute('class','input_field_medium validate[required]');
			el12.size = 11; 
			var el31 = document.createElement('input');
			el31.type = 'hidden';
			el31.name = 'materialDocumentID'+iteration;
			el31.id = 'materialDocumentID'+iteration;
			cell12.appendChild(el31);
			cell12.appendChild(el12);
			document.getElementById('gissueothertablelen').value=iteration;
			
			
			//var cell14 = row.insertCell(13);
			var el14 = document.createElement('input');
			el14.type = 'hidden';
			el14.name = 'costcenter' + iteration;
			el14.id = 'costcenter' + iteration;
			//cell14.appendChild(el14);
			
			//var cell15 = row.insertCell(14);
			var el15 = document.createElement('input');
			el15.type = 'hidden';
			el15.name = 'costprofit' + iteration;
			el15.id = 'costprofit' + iteration;
			//cell15.appendChild(el15);
			
			//var cell16 = row.insertCell(15);
			var el16 = document.createElement('input');
			el16.type = 'hidden';
			el16.name = 'costamount' + iteration;
			el16.id = 'costamount' + iteration;
			//cell16.appendChild(el16);
			cell12.appendChild(el14);
			cell12.appendChild(el15);
			cell12.appendChild(el16);
			
			var cellrm1 = row.insertCell(8);
			var cellrm = document.createElement('input');
			cellrm.type = 'button';
			cellrm.value='...';
			cellrm.size = 11;  
			cellrm.onclick=function(){getbatchnoIssue(iteration,'materialid'+iteration,'locationidnew'+iteration,'recotherstoreid'+iteration)};
			cellrm1.appendChild(cellrm); 
		}
		//
		function addRowToTransfer(){
			//var count =document.getElementById("itemCount").value;
			var mlastRow=document.getElementById('goodreceiveothers').rows.length-1;
			// if(aRow1.value !='')
			//	{
			// set the textbox as readonly ...
			var tbl = document.getElementById('goodreceiveothers');
			var lastRow = tbl.rows.length-1;
			
			// if there's no header row in the table, then iteration = lastRow + 1
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			// create a new cell  --0 or Index
			// var cell0 = row.insertCell(0);
			//var textNode = document.createTextNode(Sancks);
			//var el0=document.createElement('LABLE');
			//el0.type='lable';
			//el0.name='amsnacks'+iteration;
			//el0.id='amsnacks'+iteration;
			
			//cell0.appendChild(el0);
			// create a new cell  --0
			var cell0 = row.insertCell(0);
			var el0 = document.createElement('input');
			el0.type = 'checkbox';
			el0.checked =true;
			el0.name = 'grnoother' + iteration;
			el0.id = 'grnoother' + iteration;
			cell0.appendChild(el0); 
			// create a new cell  --1
			var cell1 = row.insertCell(1);
			var el1 = document.createElement('input');
			el1.type = 'hidden';
			el1.name = 'materialid' + iteration;
			el1.id = 'materialid' + iteration;
			el1.size = 6;
			var el1_1 = document.createElement('input');
			el1_1.type = 'text';
			el1_1.name = 'materialname' + iteration;
			el1_1.id = 'materialname' + iteration;
			el1_1.size = 11;  
			//el1_1.focus(); 
			el1_1.onblur	= function(){test(document.getElementById('materialid' + iteration).value,iteration) }; 
			var el1_2 = document.createElement('input');
			el1_2.type = 'button';
			el1_2.value='...';
			el1_2.onclick=function(){getmaterial(iteration)};
			var el1_3 = document.createElement('input');
			el1_3.type = 'hidden';
			el1_3.name = 'materialDesc' + iteration;
			el1_3.id = 'materialDesc' + iteration;
			el1_3.size = 6;
								  
			cell1.appendChild(el1); 
			cell1.appendChild(el1_1); 
			cell1.appendChild(el1_2); 
			cell1.appendChild(el1_3); 
			/* var cell2 = row.insertCell(2);
			var el2 = document.createElement('input');
			el2.type = 'text';
			el2.name = 'qtyordered' + iteration;
			el2.id = 'qtyordered' + iteration;
			el2.size = 11;  
			cell2.appendChild(el2); */
			var cell3 = row.insertCell(2);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'uomdesc' + iteration;
			el3.id = 'uomdesc' + iteration;
			el3.size = 11;
			var el3e = document.createElement('input');
			el3e.type = 'hidden';
			el3e.name = 'uomid' + iteration;
			el3e.id = 'uomid' + iteration;
			
			cell3.appendChild(el3);  
			cell3.appendChild(el3e);
			var cell4 = row.insertCell(3);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.name = 'matgrpdesc' + iteration;
			el4.id = 'matgrpdesc' + iteration;
			el4.size = 11;
			var el4a = document.createElement('input');
			el4a.type = 'hidden';
			el4a.name = 'matgrpid' + iteration;
			el4a.id = 'matgrpid' + iteration;
			el4a.size = 11;       
			cell4.appendChild(el4);  
			cell4.appendChild(el4a);   
			var cell5 = row.insertCell(4);
			var el5 = document.createElement('SELECT') ;
			el5.name = 'locationidnew' + iteration;
			el5.id = 'locationidnew' + iteration;
			
			el5.onchange=function(){getStores(this.value,'recotherstoreid'+iteration)};
			/*var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			objOption.value="";
			el5.options.add(objOption) ;*/
			<% 			try	{
			Hashtable ht= util.getLocationList();
			ArrayList listOfIds =(ArrayList)ht.get("Ids");
			int  id=0; String desc="";
			for(int i=0;i<listOfIds.size();i++){
			id = Integer.parseInt(listOfIds.get(i).toString());
			desc = ht.get(id).toString();%>
			var objOption1 = document.createElement('option') ;  
			objOption1.text="<%=desc%>"; 
			objOption1.value="<%=id%>";
			el5.options.add(objOption1)
			<% 				}
			}catch(Exception ex){ex.printStackTrace();} %>
			cell5.appendChild(el5);  
			getStores(document.getElementById('locationidnew' + iteration).value,'recotherstoreid'+iteration);
			var cell6 = row.insertCell(5);
			var el6 = document.createElement('SELECT') ;
			el6.name = 'recotherstoreid' + iteration;
			el6.id = 'recotherstoreid' + iteration;
			el6.onchange=function(){getStoreCheck4(document.getElementById('materialid'+iteration).value, iteration)};
			var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			objOption.value="";
			el6.options.add(objOption) ;
			cell6.appendChild(el6); 
			var cell112 = row.insertCell(6);
			var el112 = document.createElement('SELECT') ;
			el112.name = 'Fromstockid' + iteration;
			el112.id = 'Fromstockid' + iteration;
			<% 
			try {
			ArrayList a212=new ArrayList();
			if(session.getAttribute("StockTypeList")!=null)
			{
			a212=(ArrayList)session.getAttribute("StockTypeList");         
			} 
			if(a212.size()>0 && a212!=null)
			{
			Iterator it12 = a212.iterator();
			while(it12.hasNext())
			{
			GoodsInventoryReceivedInputVO viVO2=(GoodsInventoryReceivedInputVO)it12.next(); 
			%>
			var objOption1 = document.createElement('option') ;  
			objOption1.text="<%=viVO2.getStocktypeDesc()%>"; 
			objOption1.value="<%=viVO2.getStocktype()%>";
			el112.options.add(objOption1)
			
			<% 					}
			}
			}catch(Exception ex){ex.printStackTrace();}
			%> 
			cell112.appendChild(el112);     
			var cell7 = row.insertCell(7);
			var el7 = document.createElement('SELECT') ;
			el7.name = 'recvendorid' + iteration;
			el7.id = 'recvendorid' + iteration;
			
			var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			objOption.value="";
			el7.options.add(objOption) 
			<% 		try	{
			
			Hashtable ht= util.getVendorListForOthers();//  getVendorList();
			ArrayList listOfIds =(ArrayList)ht.get("Ids");
			String id=""; String desc="";
			for(int i=0;i<listOfIds.size();i++)
			{
			id = listOfIds.get(i).toString();
			desc = ht.get(id).toString();%>
			var objOption1 = document.createElement('option') ;  
			objOption1.text="<%=desc%>"; 
			objOption1.value="<%=id%>";
			el7.options.add(objOption1)
			<% 			} 
			}catch(Exception ex){ex.printStackTrace();} %>
			cell7.appendChild(el7);  
			var cell8 = row.insertCell(8);
			var el8 = document.createElement('input');
			el8.type = 'text';
			el8.name = 'batchno' + iteration;
			el8.id = 'batchno' + iteration;
			el8.size = 11;  
			var el8_1 = document.createElement('input');
			el8_1.type = 'button';
			el8_1.value='...';
			el8_1.onclick=function(){getbatchno(iteration,'materialid'+iteration,'locationidnew'+iteration,'recotherstoreid'+iteration)};
			var el8_2 = document.createElement('input');
			el8_2.type = 'text';
			el8_2.name = 'materialDocumentID' + iteration;
			el8_2.id = 'materialDocumentID' + iteration;
			cell8.appendChild(el8); 
			cell8.appendChild(el8_1); 
			cell8.appendChild(el8_2);
			var cell9 = row.insertCell(9);
			var el9 = document.createElement('input');
			el9.type = 'text';
			el9.name = 'qtyDelivered' + iteration;
			el9.id = 'qtyDelivered' + iteration;
			el9.size = 11; 
			var el9a = document.createElement('input');
			el9a.type = 'hidden';
			el9a.name = 'batchQty' + iteration;
			el9a.id = 'batchQty' + iteration;   
			cell9.appendChild(el9);    
			cell9.appendChild(el9a);  
			el9.onblur = function(){checkTransferPostingQty(el9.value,iteration)};
			//var cell14 = row.insertCell(13);
			var el14 = document.createElement('input');
			el14.type = 'hidden';
			el14.name = 'costcenter' + iteration;
			el14.id = 'costcenter' + iteration;
			//cell14.appendChild(el14);
			
			//var cell15 = row.insertCell(14);
			var el15 = document.createElement('input');
			el15.type = 'hidden';
			el15.name = 'costprofit' + iteration;
			el15.id = 'costprofit' + iteration;
			//cell15.appendChild(el15);
			
			//var cell16 = row.insertCell(15);
			var el16 = document.createElement('input');
			el16.type = 'hidden';
			el16.name = 'costamount' + iteration;
			el16.id = 'costamount' + iteration;
			//cell16.appendChild(el16);
			cell8.appendChild(el14);
			cell8.appendChild(el15);
			cell8.appendChild(el16);
				
			var cell10 = row.insertCell(10);
			var el5a = document.createElement('SELECT');
			el5a.name = 'tolocation' + iteration;
			el5a.id = 'tolocation' + iteration;
			
			el5a.onchange=function(){getStores(this.value,'tostore'+iteration)};
			var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			objOption.value="";
			el5a.options.add(objOption)
			<% 		try {
			Hashtable ht= util.getLocationList();
			ArrayList listOfIds =(ArrayList)ht.get("Ids");
			int id=0; String desc="";
			for(int i=0;i<listOfIds.size();i++)
			{
			id = Integer.parseInt(listOfIds.get(i).toString());
			desc = ht.get(id).toString();%>
			var objOption1 = document.createElement('option') ;  
			objOption1.text="<%=desc%>"; 
			objOption1.value="<%=id%>";
			el5a.options.add(objOption1)
			<% 			} 
			}catch(Exception ex){ex.printStackTrace();} %>
			cell10.appendChild(el5a);
			var cell6a = row.insertCell(11);
			var el6a = document.createElement('SELECT') ;
			el6a.name = 'tostore' + iteration;
			el6a.id = 'tostore' + iteration;
			el6a.onchange=function(){getStoreCheck5(document.getElementById('materialid'+iteration).value, iteration)};
			var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			objOption.value="";
			el6a.options.add(objOption) 
			cell6a.appendChild(el6a); 
			var cell11 = row.insertCell(12);
			var el11 = document.createElement('SELECT') ;
			el11.name = 'tostockid' + iteration;
			el11.id = 'tostockid' + iteration;
			<% 		try {   
			ArrayList a21=new ArrayList();
			if(session.getAttribute("StockTypeList")!=null)
			{
			a21=(ArrayList)session.getAttribute("StockTypeList");         
			} 
			if(a21.size()>0 && a21!=null)
			{
			Iterator it12 = a21.iterator();
			while(it12.hasNext())
			{
				GoodsInventoryReceivedInputVO viVO2=(GoodsInventoryReceivedInputVO)it12.next();%>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=viVO2.getStocktypeDesc()%>"; 
				objOption1.value="<%=viVO2.getStocktype()%>";
				el11.options.add(objOption1)
			<% 				} 
			}
			}catch(Exception ex){ex.printStackTrace();}%> 
			cell11.appendChild(el11);   
			document.getElementById('transferotherlen').value=iteration;
		}
		//end of add row


	//added by varshini for omega
	$("input#addRowButton").live('click', function() {
		
			$('.datepicker').datepicker('destroy');
			var $tr    = $(this).closest('#grClone');
			//alert("current row Index==>"+$tr.index());
			var $originalrow=$tr.index();
			var matdescMain=$tr.find("p:first").text();
			var purcRateMain=$tr.find('td:eq(26)').text();
			var lastMatNumber;  
			var lineIdArray=[];
			$('#grnTableLength tr').each(function() {
				var columns = $(this).find('td');
				var tempMatdesc=$(this).find("p:first").text();
				var tempPurcRate=$(this).find('td:eq(26)').text();
				columns.each(function() {
				var lineNumberbox = $(this).find('input:checkbox');
					if(lineNumberbox.is(":checked"))
					{
						 var lineId=lineNumberbox.attr('id');
						 var lineNumber=lineId.match(/\d+/);
						lineIdArray.push(lineNumber);
						 if(tempMatdesc==matdescMain && tempPurcRate==purcRateMain){
							lastMatNumber=lineId;
						  }
				   }
				  
				});
			});			
	
			var maxLineNumOfTable=Math.max.apply(Math,lineIdArray); 
			var $nextRow = $tr.next();
			var $prevRow =$tr.prev();
			var nextRowMat= $nextRow.find("p:first").text();
			var nextRowPurRate = $nextRow.find('td:eq(26)').text();
			var $clone = $tr.clone();
		    var tdcounter =0;
			$clone.find('td').each(function(){
				var el = $(this).find(':first-child');
				var id = el.attr('id')|| null;
			    if(id) {
					var i=maxLineNumOfTable;
					//var prefix = id.substr(0, (id.length-1));
					var j=id.match(/\d+/);
					var prefix;
					if(j<=9){
					    prefix = id.substr(0, (id.length-1));
					}else{
						prefix = id.substr(0, (id.length-2));
					}
					el.attr('id', prefix+(+i+1));
					el.attr('name', prefix+(+i+1));
					if(prefix=="purcRate"){
					}
					if(prefix=="lineNo"){
						 el.attr('onchange',"getCalculation("+(+i+1)+")");
					}
					if(prefix=="pack"){
					  el.attr('onblur',"getTotQty("+(+i+1)+")");
					}
					if(prefix=="rate"){
					 el.attr('onblur',"totMrpRate(this.value,"+(+i+1)+");checkSalePrice(this.value,"+(+i+1)+");");
					}
					if(prefix=="freeQuantity"){
					  el.attr('onblur',"getTotQty("+(+i+1)+")");
					}
					if(prefix=="qtyreceived"){
						 
					   var v1="qtyDelivered"+j;
					   var qty=document.getElementById(v1).value;
					   var v2="qtyreceived"+j;
					   var qtyrcv=document.getElementById(v2).value;
				
					   if(qtyrcv==""){
						  qtyrcv=0.0; 
					   }
					   //alert("Original Row==>"+$originalrow);
						var v3="discount"+j;
						var originalDisc="origdiscount"+j;
						var dis=document.getElementById(v3).value;
						var dis1=document.getElementById(originalDisc).value;
						dis=dis1;
												
						if(dis=="" || dis==null){
							dis=0.0;
						}
						
						var v4="Cgstamount"+j;
						var origCgstprice="origCgstprice"+j;
						var Cgstamount=document.getElementById(v4).value;
						if(document.getElementById(origCgstprice)!=null){
							var origCgstAmt=document.getElementById(origCgstprice).value;
							Cgstamount=origCgstAmt;
						}else{
							Cgstamount=0.0;
						} 
						var v5="Sgstamount"+j;
						var origSgstprice="origSgstprice"+j;
						var Sgstamount=document.getElementById(v5).value;
						if(document.getElementById(origSgstprice)!=null){
							var origSgstAmt=document.getElementById(origSgstprice).value;
							Sgstamount=origSgstAmt;
						}else{
							Sgstamount=0.0;
						} 
						var v6="Igstamount"+j;
						var origIgstprice="origIgstprice"+j;
						var Igstamount=document.getElementById(v6).value;
						if(document.getElementById(origIgstprice)!=null){
							var origIgstAmt=document.getElementById(origIgstprice).value;
							Igstamount=origIgstAmt;
						}else{
							Igstamount=0.0;
						} 
						
						/* var v4="vatPrice"+j;
						var origVatPrice="origvatPrice"+j;
						var vatprice=document.getElementById(v4).value;
						if(document.getElementById(origserviceTax)!=null){
							var origVatPriceAmt=document.getElementById(origVatPrice).value;
							vatprice=origVatPriceAmt;
						}else{
							vatprice=0.0;
						} */
						
						
						/* var v5="serviceTaxAmt"+j;
						var origserviceTax="origserviceTaxAmt"+j;
						var servctax=document.getElementById(v5).value;
						if(document.getElementById(origserviceTax)!=null){
							var origTaxAmt=document.getElementById(origserviceTax).value;
							servctax=origTaxAmt;
						}else{
							servctax=0.0;
						} */
						//var origTaxAmt=document.getElementById(origserviceTax).value;
						//servctax=origTaxAmt;
						//if(servctax=="" || servctax==null){
							//servctax=0.0;
						//}
						var lineid=(+i+1);
						el.attr('onblur',"getTotQty("+(+i+1)+");checkqty(this.value,"+qty+", this.id"+","+qtyrcv+");changeAmtBasedOnRecvQty(this.value,"+qty+","+dis+","+lineid+","+Sgstamount+","+Cgstamount+","+Igstamount+");");
					}
					if(prefix=="batchNo"){
							el.attr('onblur',"checkDuplicateBatchNo(this.value,this.id"+","+(+i+1)+")");
					}
					/*if(prefix=="dateofpro"){
						el.attr('onblur',"addvalidation(this.id)");
					}*/
						
					if(prefix=="addRowButto"){
						el.attr('value',"Delete");
						var lineid=(+i+1);
						el.attr('onClick',"deleteDuplicateRows(this.id,"+lineid+")");
					}
				}
			});
			$clone.find('input:text').val();
			//$tr.closest('table').append($clone);
			//$clone.find(':text').val();
			//var $currRow;
			if(nextRowMat=="" && nextRowPurRate==""){
				$tr.after($clone);
			}
			else{			 
				$("#"+lastMatNumber).closest( "tr" ).after($clone);
			}
			// $tr.last($clone);
			// $tr.prev('tr').after($clone);
			//alert("maxtable"+maxLineNumOfTable);
			$('#qtyreceived'+(+maxLineNumOfTable+1)).val('');
			$('#batchNo'+(+maxLineNumOfTable+1)).val(''); 
			$('#totQtyWithFreeQty'+(+maxLineNumOfTable+1)).val('');
			$('#freeQuantity'+(+maxLineNumOfTable+1)).val('');
             //var valese= document.getElementById(packes).value;
			 //$('#pack'+(+maxLineNumOfTable+1)).val(valese); 
             //el.attr('pack').removeclass
               
			
				
			$('.datepicker').each(function () {
				var id=$(this).attr('id');
				var i=id.match(/\d+/);
				var prefix=id.match(/\D+/);
				if(prefix=="dateofpro"){
					$(this).attr("id",'dateofpro' + i).datepicker({dateFormat:'dd/mm/yy',maxDate: new Date,
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0", }
					);
		
				}
                if(prefix=="invoiceDate"){
					$(this).attr("id",'invoiceDate').datepicker({dateFormat:'dd/mm/yy',maxDate: new Date,
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+0", }
					);
				}
				if(prefix=="expirydate"){
					$(this).attr("id",'expirydate' + i).datepicker({dateFormat:'dd/mm/yy',
					minDate: new Date,
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+25",
					});
				}
		
			});
	
	});


	function checkSalePrice(value,line){	
	    if(value!=""){
			if(document.getElementById("purcRate"+line).value!=""){
				var purchaseRate = document.getElementById("purcRate"+line).value;
				 if(parseFloat(value)<parseFloat(purchaseRate)){
                     jQuery.blockUI( { 
					theme:     true, 
					title:    'goods Receive', 
					message:  'sale rate should be greater than or equal to purchase rate', //Sale Rate should not be less than PurchaseRate
					timeout:   3000 
				}); 
				
					 document.getElementById("rate"+line).value ="";
					 document.getElementById("qtyPrice"+line).value ="";
					 document.getElementById("mrp"+line).value ="";
					 
				} 
				
			}
		}
	}
	function deleteDuplicateRows(id,lineid){	
		$("#"+id).closest('tr').remove();
		getCalculation(lineid);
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
		var matDesc = document.getElementById("matdesc"+(id.match(/\d+/))).innerHTML;
		var currenLineId=id.match(/\d+/);
		for(var i=minLineNumberOfTable;i<=maxLineNumOfTable;i++){
			var tmpMatdesc=document.getElementById("matdesc"+i).innerHTML; //iterated no
			var tmpbatchNo = document.getElementById("batchNo"+i).value;
			if(tmpMatdesc==matDesc){
				if(currenLineId!=i && batchNo==tmpbatchNo){
					alert("Same batch Number exists for this item");
					document.getElementById("batchNo"+(id.match(/\d+/))).value="";
					break;
				}
				
			}
		} 
	}// end of varshini
		function check(target) {
			$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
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
			}if(document.goodsinventory.invoiceDate.value=='Date'){
				alert("Please  Enter Invoice Date");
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
					  /* if(document.getElementById('lineNo1').checked ==false){
							alert("please select check box");
							return false;
						}else {*/
							document.goodsinventory.dispatch.value=target;
							document.goodsinventory.submit();
						//}	
				}
			}else {
				document.goodsinventory.dispatch.value=target;
				document.goodsinventory.submit();
			  }
			}else{
			  return false;
			}								
		}
			
	function addRowToGIssue(){
		//var count =document.getElementById("itemCount").value;
		var mlastRow=document.getElementById('gissueothertable').rows.length-1;
		// if(aRow1.value !='')
		//	{
		// set the textbox as readonly ...
		
		var tbl = document.getElementById('gissueothertable');
		var lastRow = tbl.rows.length;
		
		// if there's no header row in the table, then iteration = lastRow + 1
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow-1);
		// create a new cell  --0 or Index
		// var cell0 = row.insertCell(0);
		//var textNode = document.createTextNode(Sancks);
		//var el0=document.createElement('LABLE');
		//el0.type='lable';
		//el0.name='amsnacks'+iteration;
		//el0.id='amsnacks'+iteration;
		//cell0.appendChild(el0);
		// create a new cell  --0
		var cell0 = row.insertCell(0);
		var el0 = document.createElement('input');
		el0.type = 'checkbox';
		el0.checked ="true";
		el0.name = 'ginoother' + iteration;
		el0.id = 'ginoother' + iteration;
		cell0.appendChild(el0); 
									  
		// create a new cell  --1
		var cell1 = row.insertCell(1);
		var el1 = document.createElement('input');
		el1.type = 'hidden';
		el1.name = 'materialid' + iteration;
		el1.id = 'materialid' + iteration;
		el1.size = 6;
		var el1_1 = document.createElement('input');
		el1_1.type = 'text';
		el1_1.name = 'materialname' + iteration;
		el1_1.id = 'materialname' + iteration;
		el1_1.size = 11;  
		var el1_2 = document.createElement('input');
		el1_2.type = 'button';
		el1_2.value="....";
		el1_2.onclick=function(){getmaterial(iteration)};
								  
		cell1.appendChild(el1); 
		cell1.appendChild(el1_1); 
		cell1.appendChild(el1_2); 
		/* var cell2 = row.insertCell(2);
		var el2 = document.createElement('input');
		el2.type = 'text';
		el2.name = 'qtyordered' + iteration;
		el2.id = 'qtyordered' + iteration;
		el2.size = 11;  
		cell2.appendChild(el2); */
		var cell3 = row.insertCell(2);
		var el3 = document.createElement('input');
		el3.type = 'text';
		el3.name = 'uomdesc' + iteration;
		el3.id = 'uomdesc' + iteration;
		el3.size = 11;  
		cell3.appendChild(el3);  
		/*var cell4 = row.insertCell(3);
		var el4 = document.createElement('input');
		el4.type = 'text';
		el4.name = 'matgrpdesc' + iteration;
		el4.id = 'matgrpdesc' + iteration;
		el4.size = 11;  
		cell4.appendChild(el4);  */  
		var cell5 = row.insertCell(3);
		var el5 = document.createElement('SELECT') ;
		el5.name = 'locationidnew' + iteration;
		el5.id = 'locationidnew' + iteration;
		el5.onchange=function(){getStores(this.value,'recotherstoreid'+iteration)};
		/*var objOption = document.createElement('option') ;  
		objOption.text="Select"; 
		objOption.value="";
		el5.options.add(objOption) */
		<% 	try	{
		Hashtable ht= util.getLocationList();
		ArrayList listOfIds =(ArrayList)ht.get("Ids");
		int id=0; String desc="";
		for(int i=0;i<listOfIds.size();i++)
		{
		id = Integer.parseInt(listOfIds.get(i).toString());
		desc = ht.get(id).toString();%>
		var objOption1 = document.createElement('option') ;  
		objOption1.text="<%=desc%>"; 
		objOption1.value="<%=id%>";
		el5.options.add(objOption1)
		<% 				}
		}catch(Exception ex){ex.printStackTrace();} %>
		
		cell5.appendChild(el5);
		getStores(document.getElementById('locationidnew' + iteration).value,'recotherstoreid'+iteration);
		
		var cell6 = row.insertCell(4);
		var el6 = document.createElement('SELECT') ;
		el6.name = 'recotherstoreid' + iteration;
		el6.id = 'recotherstoreid' + iteration;
		el6.onchange=function(){getStoreCheck3(document.getElementById('materialid'+iteration).value, iteration)};
		var objOption = document.createElement('option') ;  
		objOption.text="Select"; 
		objOption.value="";
		el6.options.add(objOption) 
		cell6.appendChild(el6);   
		
		var cell8 = row.insertCell(5);
		var el8 = document.createElement('input');
		el8.type = 'text';
		el8.name = 'qtyDelivered' + iteration;
		el8.id = 'qtyDelivered' + iteration;
		el8.size = 11;  
		cell8.appendChild(el8); 
		var cell9 = row.insertCell(6);
		var el11 = document.createElement('SELECT') ;
		el11.name = 'stockid' + iteration;
		el11.id = 'stockid' + iteration;
		<% 		try {
		ArrayList a21=new ArrayList();
		if(session.getAttribute("StockTypeList")!=null){
		a21=(ArrayList)session.getAttribute("StockTypeList");         
		}if(a21.size()>0 && a21!=null){
		Iterator it12 = a21.iterator();
		while(it12.hasNext()){
			GoodsInventoryReceivedInputVO viVO2=(GoodsInventoryReceivedInputVO)it12.next();%>
			var objOption1 = document.createElement('option') ;  
			objOption1.text="<%=viVO2.getStocktypeDesc()%>"; 
			objOption1.value="<%=viVO2.getStocktype()%>";
			el11.options.add(objOption1)
		<% 				}
		}
		}catch(Exception ex){ex.printStackTrace();}%> 
		cell9.appendChild(el11);     
		var cell12 = row.insertCell(7);
		var el12 = document.createElement('input');
		el12.type = 'text';
		el12.name = 'batchNo' + iteration;
		el12.id = 'batchNo' + iteration;
		el12.setAttribute('class','input_field_medium validate[required]');
		el12.size = 11; 
		var el31 = document.createElement('input');
		el31.type = 'hidden';
		el31.name = 'materialDocumentID'+iteration;
		el31.id = 'materialDocumentID'+iteration;
		cell12.appendChild(el31);
		cell12.appendChild(el12);
		document.getElementById('gissueothertablelen').value=iteration;
		
		
		//var cell14 = row.insertCell(13);
		var el14 = document.createElement('input');
		el14.type = 'hidden';
		el14.name = 'costcenter' + iteration;
		el14.id = 'costcenter' + iteration;
		//cell14.appendChild(el14);
		
		//var cell15 = row.insertCell(14);
		var el15 = document.createElement('input');
		el15.type = 'hidden';
		el15.name = 'costprofit' + iteration;
		el15.id = 'costprofit' + iteration;
		//cell15.appendChild(el15);
		
		//var cell16 = row.insertCell(15);
		var el16 = document.createElement('input');
		el16.type = 'hidden';
		el16.name = 'costamount' + iteration;
		el16.id = 'costamount' + iteration;
		//cell16.appendChild(el16);
		cell12.appendChild(el14);
		cell12.appendChild(el15);
		cell12.appendChild(el16);
		
		var cellrm1 = row.insertCell(8);
		var cellrm = document.createElement('input');
		cellrm.type = 'button';
		cellrm.value='...';
		cellrm.size = 11;  
		cellrm.onclick=function(){getbatchnoIssue(iteration,'materialid'+iteration,'locationidnew'+iteration,'recotherstoreid'+iteration)};
		cellrm1.appendChild(cellrm); 
	}
	//alphanumaric validation 
	function alphanumaric(e){
		var validchars='abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789/-_';
		var keynum;
		var keychar;
		var numcheck;
		if(window.event)
		{
			keynum=e.keyCode;
		}
		else if(e.which)
		{
			keynum=e.which;
		}
		keychar=String.fromCharCode(keynum);
		if(validchars.indexOf(keychar)==-1){
			return false;
		}
		else{
			return true;
		}
	}
	function removeMandatoryField(check,line){
		if(check==false){
			for(var i=1; i<=parseInt(line);i++){
				$('#dateofpro'+i).removeClass('validate[required,custom[custdate],past[now]]');
				$('#expirydate'+i).removeClass('validate[required,custom[custdate],future[now]]');
				$('#batchNo'+i).removeClass('validate[required]');
				$('#mrp'+i).removeClass('validate[required]');
				$('#qtyreceived'+i).removeClass();
				
			}
		}else{
			for(var i=1; i<=parseInt(line);i++){
				$('#dateofpro'+i).addClass('validate[required,custom[custdate],past[now]]');
				$('#expirydate'+i).addClass('validate[required,custom[custdate],future[now]]');
				$('#batchNo'+i).addClass('validate[required]');
				$('#mrp'+i).addClass('validate[required]');
				//$('#qtyreceived'+i).addClass('validate[required],custom[amount]');
			}
		}
	}
	
	function removeValidationForUncheck(check,line){
		//alert(check);
		if(check===false){
			//for(var i=1; i<=parseInt(line);i++){
				$('#dateofpro'+line).removeClass();
				$('#expirydate'+line).removeClass();
				$('#batchNo'+line).removeClass('');
				$('#mrp'+line).removeClass();
				$('#qtyreceived'+line).removeClass();
				
			//}
		}else{
				$('#qtyreceived'+line).removeClass();
				$('#qtyreceived'+line).addClass('validate[required],custom[amount]');
		}
		var lineId = " "+line;
		checkqty('','',lineId,'');
	}
	
	function validateIntegerFields(e){
		var keynum;
		var keychar;
		var numcheck;
		if(window.event)
		{
			keynum=e.keyCode;
		}
		else if(e.which)
		{
			keynum=e.which;
		}
		keychar=String.fromCharCode(keynum);
		numcheck=/\d/;
		return numcheck.test(keychar);
	}
	//end of alphanumaric validation
	function MateChanged(lineid) {    
		if (xmlHttp.readyState==4)
		{ 
			var result	=	xmlHttp.responseText;
			var disp=result.split(",");
		
			if(document.getElementById("uomid"+lineid)){
				document.getElementById("uomid"+lineid).value=disp[2];
			}
			if(document.getElementById("uomdesc"+lineid)){
				document.getElementById("uomdesc"+lineid).value=disp[3];
			}
			if(document.getElementById("matgrpid"+lineid)){
				document.getElementById("matgrpid"+lineid).value=disp[0];
			}
			if(document.getElementById("matgrpdesc"+lineid)){
				document.getElementById("matgrpdesc"+lineid).value=disp[1];
			}								
		//	document.getElementById("location").innerHTML="<select name='locationid' id='locationid'>"+xmlHttp.responseTEXT+"</select>";
		}
	}
	function MateChanged2(lineid) { 
		if (xmlHttp.readyState==4){ 
			var result=xmlHttp.responseText;
			var arr = result.toString().split("/");
			//console.log(result);
			if(arr.length==3){
				if(document.getElementById("selfexp2"+lineid)){
				//alert(result);
					document.getElementById("selfexp1").style.display="inline";
					document.getElementById("selfexp2"+lineid).style.display="inline";
					//document.getElementById("selfexp1"+lineid).style.display="inline";
					document.getElementById("selfexp2value"+lineid).value=result;
					document.getElementById("selfexp2value"+lineid).value=result;
					document.getElementById("selfexp2"+lineid).innerHTMl=result;
				}
			}else{
				document.getElementById("selfexp2value"+lineid).value="";
				alert(result);
			}
		}
	}
		/*	var disp=result.split(",");
		if(document.getElementById("uomid"))
		{
		document.getElementById("uomid").value=disp[2];
		}
		if(document.getElementById("uomdesc"))
		{	
		document.getElementById("uomdesc").innerHTML=disp[3];
		}
		if(document.getElementById("matgrpid"))
		{
		document.getElementById("matgrpid").value=disp[0];
		}
		if(document.getElementById("matgrpdesc"))
		{
		document.getElementById("matgrpdesc").innerHTML=disp[1];
		}
			
		//	document.getElementById("location").innerHTML="<select name='locationid' id='locationid'>"+xmlHttp.responseTEXT+"</select>";
		}*/
	
	function getUom(str,lineid){
		var materialid	=	str;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null)
		{
			alert ("Your browser does not support AJAX!");
			return;
			
		}else{
			//var url="getUom.jsp?materialid="+materialid;
			var url        =   "ajaxAction.do?dispatch=getUomData&materialid="+materialid;
			xmlHttp.onreadystatechange=function(){MateChanged(lineid)};
			xmlHttp.open("GET",url,true);
			xmlHttp.send(null);
		}
	}
	// to get Date of Exp 
	function getDateofExp(str,idno,lineid,storeid,docDate,msID){
			var dop=str;
			xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null)
			{
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else
			{
				//var url="js/getDateofExp.jsp?dop="+dop+"&lineid="+lineid+"&storeid="+storeid+"&idno="+idno+"&docDate="+docDate;
				var url="ajaxAction.do?dispatch=getDateofExp&dop="+dop+"&lineid="+lineid+"&storeid="+storeid+"&idno="+idno+"&docDate="+docDate+"&msID="+msID;
				xmlHttp.onreadystatechange=function(){MateChanged2(lineid)};
				xmlHttp.open("GET",url,true);
				xmlHttp.send(null);
			}
	}
	// end 
	function checkdatenew(datenew,v1,v2,v3,msId) {
		now=new Date();
		var ss=now.getDate()+"/"+(now.getMonth()+1)+"/"+now.getYear();
		if(document.getElementById("documentdate").value>ss) {
			alert('Please Enter Correct Document Date');
			document.getElementById("dateimg1").focus();
			return;
		}
		if(document.getElementById("postingdate").value>ss) {
			alert('Please Enter Correct Posting Date');
			document.getElementById("dateimg2").focus();
		}
		getDateofExp(datenew,v1,v2,v3,document.getElementById("documentdate").value,msId);
	}
	function checkdate() {
	now=new Date();
	var ss=now.getDate()+"/"+(now.getMonth()+1)+"/"+now.getYear();
	if(document.getElementById("documentdate").value>ss) {
	alert('Please Enter Correct Document Date');
	document.getElementById("dateimg1").focus();
	return;
	}
	if(document.getElementById("postingdate").value>ss)	{
	alert('Please Enter Correct Posting Date');
	document.getElementById("dateimg2").focus();
	}
	}
	var ControlToSet;
	var theForm = document.frm;
	var CalWidth=180;
	var StartYear = "";
	var EndYear = "";
	var FormatAs;
	var NN4 = (navigator.appName.indexOf("Netscape")>=0 && !document.getElementById)? true : false;
	var NN6 = (document.getElementById && navigator.appName.indexOf("Netscape")>=0 )? true: false;
	var TOP;
	var LEFT;
	
	if(NN4)document.captureEvents(Event.MOUSEMOVE);
	document.onmousemove = LogPosition;
	
	function LogPosition(evt) {
		if (NN4||NN6) {
			LEFT=evt.screenX;
			TOP=evt.screenY-10;
		}else{
			LEFT=event.screenX;
			TOP=event.screenY-10;
		}
	}
	function ShowCalendar(CONTROL,START_YEAR,END_YEAR,FORMAT) {
		ControlToSet = eval(CONTROL);
		StartYear = START_YEAR;
		EndYear = END_YEAR;
		FormatAs = FORMAT;
		var strFeatures = "width=" + CalWidth + ",height=140" + ",left=" + LEFT + ",top=" + TOP;
		var CalWindow = window.open("img/HTMLCalendar.htm","Calendar", strFeatures)
		CalWindow.focus();
	} //End Function
	function SetDate(DATE) {
		if(ControlToSet) {
			ControlToSet.value = DATE; 
		}
		ControlToSet = null;
		StartYear = null;
		EndYear = null;
		FormatAs = null;
	}
	function check(target) {
		$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000);
		let isOneChecked = true;
		if(target==="saveGoodsReceive"){
			let tabLen = document.getElementById('grnTableLength');
			let tbodyRowCount = tabLen.tBodies[0].rows.length; // 3
			//alert("  "+tbodyRowCount);
			let tableRows = tbodyRowCount - 2;
			//let counter = 1;
			gettingMinMaxLineNumber();
			let minLineNumber = document.getElementById("minLineNumber").value;
			let maxLineNumber = document.getElementById("maxLineNumber").value;
			//alert(minLineNumber + "   "+tableRows);
			//alert("max--"+maxLineNumber);
			if(minLineNumber > tableRows){
			 tableRows=minLineNumber;
			}
			//alert("min and max"+minLineNumber+" "+maxLineNumber);
			if(minLineNumber===maxLineNumber){
				//alert("Please Check at least one  record to save");
				for(let counter=minLineNumber;counter<=maxLineNumber;counter++){
					if(document.getElementById('lineNo'+counter)!=undefined){
						if(document.getElementById('lineNo'+counter).checked ==false){
							$('#mrp'+counter).removeClass('validate[required]');
							$('#batchNo'+counter).removeClass('validate[required]');
							$('#expirydate'+counter).removeClass('validate[required,custom[custdate],future[now]]');
							$('#qtyPrice'+counter).removeClass('validate[required]');
							    $('#pack').removeClass('readonly');
								
						}
						
						if(document.getElementById('lineNo'+counter).checked == true){
							isOneChecked = false;
						}
						
				}
			 }
			} else{
				//alert("***");
				  for(let counter=minLineNumber;counter<=maxLineNumber;counter++){
						if(document.getElementById('lineNo'+counter)!=undefined){
							if(document.getElementById('lineNo'+counter).checked ==false){
								$('#mrp'+counter).removeClass('validate[required]');
								$('#batchNo'+counter).removeClass('validate[required]');
								$('#expirydate'+counter).removeClass('validate[required,custom[custdate],future[now]]');
								$('#qtyPrice'+counter).removeClass('validate[required]');
								$('#rate'+counter).removeClass('validate[required]');
								$('#pack'+counter).removeClass('validate[required]');
								$('#qtyreceived'+counter).removeClass();
								
							}else{
								if(document.getElementById('lineNo'+counter).checked ==true){
									$('#mrp'+counter).addClass('validate[required]');
									$('#batchNo'+counter).addClass('validate[required]');
									$('#expirydate'+counter).addClass('validate[required,custom[custdate],future[now]]');
									$('#qtyPrice'+counter).addClass('validate[required]');
									$('#rate'+counter).addClass('validate[required]');
									$('#pack'+counter).addClass('validate[required]');
									//$('#qtyreceived'+counter).addClass('validate[required],custom[amount]');
								}	
							}
							if(document.getElementById('lineNo'+counter).checked == true){
								isOneChecked = false;
							}
						}
					
					
				}
			
			}
			//alert(isOneChecked);
			if(isOneChecked){
				alert("Please Check At least One Row");
				return false;
			}
			
			
		}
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
					
						var b;
						var j=0;
						for(b=1; b <= a;b++){
							if(b!=2){
								if(document.getElementById('grnoother'+b).checked ==true){
								j++;
							}
							}
						}if(j>0){
							    $('.addPointerEvents').addClass('pointerEvents');
												   setTimeout(function () {
								  $('.addPointerEvents').removeClass('pointerEvents');
								   }, 3000);
								document.goodsinventory.dispatch.value=target;
								document.goodsinventory.submit();
						}else{
							alert("please select check box");
							return false;
						}	
					}
				}else {
				   /* if(document.getElementById('lineNo1').checked ==false){
						alert("please select check box");
						return false;
					}else { 
						gettingMinMaxLineNo();
						document.goodsinventory.dispatch.value=target;
						document.goodsinventory.submit();
					}	*/
					if(target=='saveGoodsReceive'){
						gettingMinMaxLineNo();
						document.goodsinventory.dispatch.value=target;
						document.goodsinventory.submit();
					}else{
						document.goodsinventory.dispatch.value=target;
						document.goodsinventory.submit();
					}
				}
			}else {
				document.goodsinventory.dispatch.value=target;
				document.goodsinventory.submit();
			}
		}else{
			return false;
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
	function gettingMinMaxLineNumber(){
		var minLineNumber;
		var maxLineNumber;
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
			 
			 if ($(this).is(':not(:checked)')){
				var lineId1=lineNumberbox.attr('id');
				console.log(lineId1);
				if(lineId1 !== undefined){
					var lineNumber=lineId1.match(/\d+/);
					lineIdArray.push(lineNumber);
				}
			 }
			
			});
		});
		maxLineNumber  	=	Math.max.apply(Math,lineIdArray); 
		minLineNumber	=	Math.min.apply(Math,lineIdArray); 
		document.getElementById('minLineNumber').value	=	minLineNumber;
       document.getElementById('maxLineNumber').value	=	maxLineNumber;
	}
	
	function setSave(target) {
		//alert("targer value==>"+target);
		document.goodsinventory.dispatch.value=target;
		//alert("targer value==>"+document.goodsinventory.dispatch.value);
	}
	function set(target) {
		if(document.goodsinventory.transaction.value=='Goods Receive'){
			if(document.getElementById('refDocType').value=='Others'){
				document.goodsinventory.dispatch.value='fetchGROthers'; 
				return true;
			}else{
				var poid = document.goodsinventory.poid.value;
				if(poid==""){
				alert("Enter No");
				document.goodsinventory.poid.focus();
				return false;
				}
				document.goodsinventory.dispatch.value='fetchGoodsReceived';
				return true;
			}
		}
		if(document.goodsinventory.transaction.value=='Goods Issue'){
			if(document.getElementById('refDocType').value=='Others'){
				document.goodsinventory.dispatch.value='fetchGoodsIssuedOthers';
				return true;
			}
			else{
				var poid = document.goodsinventory.poid.value;
				if(poid==""){
				alert("Enter No");
				document.goodsinventory.poid.focus();
				return false;
				}
				document.goodsinventory.dispatch.value='fetchGoodsIssued';
				return true;
			}
			
		}
		if(document.goodsinventory.transaction.value=='Transfer Posting'){
			if(document.getElementById('refDocType').value=='Others'){
				document.goodsinventory.dispatch.value='fetchGoodsTransferPostingOthers';
				return true;
			}else{
				var poid = document.goodsinventory.poid.value;
				if(poid==""){
				alert("Enter No");
				document.goodsinventory.poid.focus();
				return false;
				}
				document.goodsinventory.dispatch.value='fetchGoodsTransferPosting';
				return true;
			}
		}
		if(document.goodsinventory.transaction.value=='Cancellation'){
			var poid = document.goodsinventory.poid.value;
			if(poid==""){
				alert("Enter No");
				document.goodsinventory.poid.focus();
				return false;
			}
			document.goodsinventory.dispatch.value='cancelDocument';
			return true;
		}
		if(document.goodsinventory.transaction.value=='Display'){
			var poid = document.goodsinventory.poid.value;
			if(poid==""){
				alert("Enter No");
				document.goodsinventory.poid.focus();
				return false;
			}
			document.goodsinventory.dispatch.value='displayDocument';
			return true;
		}
		if(document.goodsinventory.transaction.value=='Return Delivery'){
			
			var poid = document.goodsinventory.poid.value;
			if(poid==""){
			alert("Enter No");
			document.goodsinventory.poid.focus();
			return false;
			}
			document.goodsinventory.dispatch.value='returnDelivery';
			return true;
		}
		/*	if(target=="resetInventory"){
		document.goodsinventory.dispatch.value='resetInventory';
		return true;
		}*/
								
	}
	function resetInventory(target){
		document.goodsinventory.dispatch.value='resetInventory';
	}
	
	function showlist(){
		
		if(document.goodsinventory.transaction.value=='Return Delivery'){
			document.getElementById("location").style.display='table-row';
			document.getElementById("vend").style.display='table-row';
			document.getElementById("recvendoridRow").style.display='none';
			document.getElementById("savefooter3").style.display='table-row';
			
		}else{
			document.getElementById("location").style.display='none';
			document.getElementById("vend").style.display='none';
			
		}
		if((document.goodsinventory.transaction.value=='Cancellation')){
			document.getElementById("movement").style.display='none';
			document.getElementById("ddate").style.display='none';
			document.getElementById("pdate").style.display='none';
			document.getElementById("searchfooter").style.display='none';
			document.getElementById("savefooter").style.display='table-row';
			document.getElementById("savefooter2").style.display='none';
			document.getElementById("enterno").style.display='table-row';
			document.getElementById("savefooter3").style.display='none';
		}
		else if(document.goodsinventory.transaction.value=='Display')
		{
			document.getElementById("movement").style.display='none';
			document.getElementById("ddate").style.display='none';
			document.getElementById("pdate").style.display='none';
			document.getElementById("searchfooter").style.display='none';
			document.getElementById("savefooter2").style.display='table-row';
			document.getElementById("savefooter").style.display='none';
			document.getElementById("enterno").style.display='table-row';
			document.getElementById("savefooter3").style.display='none';
		}
		else if(document.goodsinventory.refDocType.value=='Others')
		{
			document.getElementById("movement").style.display='table-row';
			document.getElementById("ddate").style.display='table-row';
			document.getElementById("pdate").style.display='table-row';
			document.getElementById("searchfooter").style.display='none';
			document.getElementById("savefooter").style.display='none';
			document.getElementById("savefooter2").style.display='none';
			document.getElementById("enterno").style.display='none';
			document.getElementById("savefooter3").style.display='table-row';
		}
		else
		{
			document.getElementById("movement").style.display='table-row';
			document.getElementById("ddate").style.display='table-row';
			document.getElementById("pdate").style.display='table-row';
			document.getElementById("searchfooter").style.display='table-row';
			document.getElementById("savefooter").style.display='none';
			document.getElementById("savefooter2").style.display='none';
			document.getElementById("savefooter3").style.display='table-row';
			document.getElementById("enterno").style.display='table-row';
		}
	}
	function showTable(ss){
		showlist();
		if(document.getElementById('refDocType').value=='Others'){
		document.getElementById("enterno").style.display='none';
		}
		else{
			document.getElementById("enterno").style.display='table-row';
			document.getElementById("poid").value = "";
		}
	}
	function mess()	{
	<%
		if(request.getAttribute("mess")!=null) {      %>
				alert("<%=request.getAttribute("mess")%>");
	<% 					} 					%>
	<%
		if(request.getAttribute("message")!=null) {%>
			alert("Cancellatoin id "+<%=request.getAttribute("message")%>+" for materialdocumentno "+<%=request.getAttribute("matdocumentid")%>);
	<% 					} 					%>
	}
	function changelist(listitem)	{
	<%					String refdoctype="";
		String s1="";
		String s2="";
		if(session.getAttribute("refdoctype")!=null) {
			refdoctype=session.getAttribute("refdoctype").toString();
			if(refdoctype.equals("Purchase Order") || refdoctype.equals("Reservation")) {
				s1="selected";
			} else {
				s2="selected";
			}
		}
		if(refdoctype.equals("Purchase Order")){
			out.println("selected=true");
		}	%>
		if(listitem=='') {
			document.getElementById('listitem').innerHTML="<select name='refDocType' id='refDocType'  onchange='showTable(this.value)'></select>";
			document.getElementById("poFetch").style.display="table-cell";
			document.getElementById("reservationFetch").style.display="table-cell";
			document.getElementById("matDocFetch").style.display="table-cell";
			showlist();
		} else if(listitem=='Goods Receive') {
			document.getElementById('listitem').innerHTML="<select name='refDocType' id='refDocType'  onchange='showTable(this.value)'><option value='Purchase Order' <%=s1%> >Purchase Order</option><option value='Others' <%=s2%>>Others</option> </select>";
			document.getElementById("poFetch").style.display="table-cell";
			//document.getElementById("recvendorid").style.display="table-row";
			document.getElementById("recvendoridRow").style.display="table-row";
			document.getElementById("reservationFetch").style.display="none";
			document.getElementById("matDocFetch").style.display="none";
			showlist();
		} else if(listitem=='Goods Issue') {
			document.getElementById('listitem').innerHTML="<select name='refDocType' id='refDocType'  onchange='showTable(this.value)'><option value='Others' <%=s2%>>Others</option> </select>";
			document.getElementById("poFetch").style.display="none";
			//document.getElementById("recvendorid").style.display="none";
			document.getElementById("recvendoridRow").style.display="table-row";
			document.getElementById("reservationFetch").style.display="table-cell";
			document.getElementById("matDocFetch").style.display="none";
			showlist();
		} else if(listitem=='Transfer Posting') {
			document.getElementById('listitem').innerHTML="<select name='refDocType' id='refDocType'  onchange='showTable(this.value)'><option value='Others'  <%=s2%> >Others</option> </select>";
			document.getElementById("poFetch").style.display="none";
			//document.getElementById("recvendorid").style.display="none";
			document.getElementById("recvendoridRow").style.display="table-row";
			document.getElementById("reservationFetch").style.display="table-cell";
			document.getElementById("matDocFetch").style.display="none";
			showlist();
		} else {
			document.getElementById('listitem').innerHTML="<select name='refDocType' id='refDocType'><option value='Material Document'>Material Document</option> </select>";
			document.getElementById("poFetch").style.display="none";
			//document.getElementById("recvendorid").style.display="none";
			document.getElementById("recvendoridRow").style.display="table-row";
			document.getElementById("reservationFetch").style.display="none";
			document.getElementById("matDocFetch").style.display="table-cell";
			showlist();
		}
	}
	
	window.onload = function() 
	{	$('#goodsinventory').validationEngine();	
	<%		if(request.getAttribute("message")!=null) { %>
			alert("Cancellatoin id "+<%=request.getAttribute("message")%>+" for materialdocumentno "+<%=request.getAttribute("matdocumentid")%>);
	<% 		} 					%>
		
		 <%		if(request.getAttribute("mess") != null) {
					String status 	=	(String) request.getAttribute("mess");   	%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Inventory', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<%		}
			String transtype			=	"";
			if(session.getAttribute("transactionspecification")!=null)
			{
				transtype				=	session.getAttribute("transactionspecification").toString();
			}
			if(session.getAttribute("transactionitem")!=null)
			{
				transtype				=	session.getAttribute("transactionitem").toString();
			}
			String invoiceid			=	"";
			if(session.getAttribute("invoiceno")!=null) {
				invoiceid=	session.getAttribute("invoiceno").toString();
			}	%>	
		changelist('<%=transtype%>');
	}
	
	function resetValidations() {
		//$('#fromDate').removeClass("validate[required,custom[custdate],future[now],past[#toDate]]");
	//	$('#toDate').removeClass("validate[required,custom[custdate],future[now]]");
	//	$('#departmentID').removeClass('validate[required]');
	//	$('#doctorID').removeClass('validate[required]');
		$('#movementTypeId').removeClass('validate[required]');
		$('#paymentMode').removeClass('validate[required]');
		$('#returnrec_qty').removeClass('validate[required,custom[number]');
		$('#deliveryno').removeClass('validate[required]');

		//$('#goodreceiveothers').removeClass('validate[required]');
		var lengthitem =document.getElementById("goodreceiveotherslen").value;
		if(parseInt(lengthitem)>1){
		   for(var i=1; i<=parseInt(lengthitem);i++){
			$('#dateofpro'+i).removeClass('validate[required,custom[custdate],past[now]]');
			$('#expirydate'+i).removeClass('validate[required,custom[custdate],future[now]]');
			$('#batchNo'+i).removeClass('validate[required]');
			$('#mrp'+i).removeClass('validate[required]');
		   }
		}else{		
			$('#dateofpro1').removeClass('validate[required,custom[custdate],past[now]]');
			$('#expirydate1').removeClass('validate[required,custom[custdate],future[now]]');
			$('#batchNo1').removeClass('validate[required]');
			$('#mrp1').removeClass('validate[required]');
		}
		//$('#mrp1').removeClass('validate[required,,custom[onlyNumbers]]');
	//	$('#movementTypeId').removeClass('validate[required]');
		if(document.getElementById("transaction").value ==""){
			alert("Select Transaction");
			return false;
		}
	}
	function resetValidation(){
		$('#goodsinventory')[0].submit();
	}
	<%if(request.getAttribute("grnreceiptId")!=null && !request.getAttribute("grnreceiptId").equals("")){
		String recId	=	request.getAttribute("grnreceiptId").toString();%>
		printFile('<%=recId%>');
	<%} if(request.getAttribute("grnothersreceiptId")!=null && !request.getAttribute("grnothersreceiptId").equals("")){
		String recId	=	request.getAttribute("grnothersreceiptId").toString();%>
		printFile1('<%=recId%>');
	<%}%>
	function printFile(receiptId){
		wind = window.open("Prints/"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		wind.window.focus();
	}
	function printFile1(receiptId){
		wind = window.open("Prints/GROthers"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		wind.window.focus();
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
		//alert("----value---"+value);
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
									
	function getCalculation(line) {
		//alert("hai");
		//alert(document.getElementById('lineNo'+line).checked);
		removeValidationForUncheck(document.getElementById('lineNo'+line).checked, line);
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
		//document.getElementById('vatTot').value   		=	vat.toFixed(2);
		//document.getElementById('serviceTot').value 	=	serviceVat.toFixed(2);
		document.getElementById('sgstTot').value   		=	sgst.toFixed(2);
		document.getElementById('cgstTot').value   		=	cgst.toFixed(2);
		document.getElementById('igstTot').value   		=	igst.toFixed(2);
		//document.getElementById('grnTotalPrice').value 	=	grnTotalPrice.toFixed(2);
		var n = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value);
		var n1 =  n + parseFloat(document.getElementById('cgstTot').value);
	    var n2=  n1	+parseFloat(document.getElementById('igstTot').value);
		document.getElementById('totAmt').value   = n2.toFixed(2); 
	}
	//newly added handling charges
	function getOthers() {
		if(document.getElementById('handlingCharges').value==""){
				document.getElementById('handlingCharges').value=0.00;
		}
		 if(document.getElementById('totAfterDisc').value!="" && document.getElementById('sgstTot').value!="" && document.getElementById('cgstTot').value!="" &&document.getElementById('igstTot').value!="" && document.getElementById('handlingCharges').value!=""){	 
			   var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value)+parseFloat(document.getElementById('cgstTot').value)+parseFloat(document.getElementById('igstTot').value)+parseFloat(document.getElementById('others').value)+parseFloat(document.getElementById('handlingCharges').value);
			   document.getElementById('totAmt').value   = n.toFixed(2);
		   }
		 if(document.getElementById('others').value==""){
			 var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value)+parseFloat(document.getElementById('cgstTot').value)+parseFloat(document.getElementById('igstTot').value)+parseFloat(document.getElementById('handlingCharges').value);
			 document.getElementById('totAmt').value   = n.toFixed(2);
		}		
	}
	function getHandChar(){
		if(!isNaN(document.getElementById('handlingCharges').value)){
			if(document.getElementById('others').value==""){
				document.getElementById('others').value=0.00;
			}
			if(document.getElementById('totAfterDisc').value!="" && document.getElementById('sgstTot').value!="" && document.getElementById('cgstTot').value!="" && document.getElementById('igstTot').value!=""&& document.getElementById('handlingCharges').value!=""  && document.getElementById('others').value!="" ){	 
				var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value)+parseFloat(document.getElementById('cgstTot').value)+parseFloat(document.getElementById('igstTot').value)+parseFloat(document.getElementById('handlingCharges').value)+parseFloat(document.getElementById('others').value);
				  document.getElementById('totAmt').value   = n.toFixed(2);
			}
			if(document.getElementById('handlingCharges').value==""){
				var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value)+parseFloat(document.getElementById('cgstTot').value)+parseFloat(document.getElementById('igstTot').value)+parseFloat(document.getElementById('others').value);
				getOthers();
				//document.getElementById('totAmt').value   = n.toFixed(2);
			}
		}
	} 
	
	/* function getOthers() {
		if(document.getElementById('handlingCharges').value==""){
				document.getElementById('handlingCharges').value=0.00;
		}
		 if(document.getElementById('totAfterDisc').value!="" && document.getElementById('vatTot').value!="" && document.getElementById('others').value!="" && document.getElementById('handlingCharges').value!=""){	 
			   var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('vatTot').value)+parseFloat(document.getElementById('serviceTot').value)+parseFloat(document.getElementById('others').value)+parseFloat(document.getElementById('handlingCharges').value);
			   document.getElementById('totAmt').value   = n.toFixed(2);
		   }
		 if(document.getElementById('others').value==""){
			 var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('vatTot').value)+parseFloat(document.getElementById('serviceTot').value)+parseFloat(document.getElementById('handlingCharges').value);
			 document.getElementById('totAmt').value   = n.toFixed(2);
		}		
	} */
	/* function getHandChar(){
		if(!isNaN(document.getElementById('handlingCharges').value)){
			if(document.getElementById('others').value==""){
				document.getElementById('others').value=0.00;
			}
			if(document.getElementById('totAfterDisc').value!="" && document.getElementById('vatTot').value!="" && document.getElementById('handlingCharges').value!="" && document.getElementById('serviceTot').value!="" && document.getElementById('others').value!="" ){	 
				var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('vatTot').value)+parseFloat(document.getElementById('handlingCharges').value)+parseFloat(document.getElementById('serviceTot').value)+parseFloat(document.getElementById('others').value);
				  document.getElementById('totAmt').value   = n.toFixed(2);
			}
			if(document.getElementById('handlingCharges').value==""){
				var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('vatTot').value)+parseFloat(document.getElementById('serviceTot').value)+parseFloat(document.getElementById('others').value);
				getOthers();
				//document.getElementById('totAmt').value   = n.toFixed(2);
			}
		}
	} */
	function getDiscountAmt(line){
		var discountamt=0;
		var n = document.getElementById('qtyPrice'+line).value;
		var discountper=document.getElementById('dicountPercentage'+line).value;
		//added by varshini
		if(discountper!=""){
			if(discountper<=100){
				discountamt=(parseFloat(n)*parseFloat(discountper))/100;
				document.getElementById('discount'+line).value=discountamt.toFixed(2);
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'purchase order', 
					message:  'Discount % should not be greater than 100', 
					timeout:   3000 
				}); 
				document.getElementById('discount'+line).value="";
			}
		}else{
			document.getElementById('discount'+line).value="";
		}
		
	}
	function getTaxAmt(line){
		var taxAmt	=	0;
		var discountAmt=0;
		var n = document.getElementById('qtyPrice'+line).value;
		if(document.getElementById('discount'+line).value!=""){
			discountAmt=document.getElementById('discount'+line).value;
		}
		var vatPercentage=document.getElementById('vatPercentage'+line).value;
		if(vatPercentage!=""){
			if(vatPercentage<=100){
				taxAmt=((parseFloat(n)-parseFloat(discountAmt))*parseFloat(vatPercentage))/100;
				document.getElementById('vatPrice'+line).value=taxAmt.toFixed(2);
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'purchase order', 
					message:  'vat percentage % should not be greater than 100', 
					timeout:   3000 
				}); 
				document.getElementById('vatPrice'+line).value="";
			}
		}else{
			document.getElementById('vatPrice'+line).value="";
		}
	
	}
	//added for grn
	function getTaxAmt(line){
		var taxAmt	=	0;
		var discountAmt=0;
		var n = document.getElementById('qtyPrice'+line).value;
		if(document.getElementById('discount'+line).value!=""){
			discountAmt=document.getElementById('discount'+line).value;
		}
		var Sgstpercentage=document.getElementById('Sgstpercentage'+line).value;
		if(Sgstpercentage!=""){
			if(Sgstpercentage<=100){
				taxAmt=((parseFloat(n)-parseFloat(discountAmt))*parseFloat(Sgstpercentage))/100;
				document.getElementById('Sgstamount'+line).value=taxAmt.toFixed(2);
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'purchase order', 
					message:  'sgst percentage % should not be greater than 100', 
					timeout:   3000 
				}); 
				document.getElementById('Sgstamount'+line).value="";
			}
		}else{
			document.getElementById('Sgstamount'+line).value="";
		}
	
	}
	//cvgst
	function getTaxAmt(line){
		var taxAmt	=	0;
		var discountAmt=0;
		var n = document.getElementById('qtyPrice'+line).value;
		if(document.getElementById('discount'+line).value!=""){
			discountAmt=document.getElementById('discount'+line).value;
		}
		var Cgstpercentage=document.getElementById('Cgstpercentage'+line).value;
		if(Cgstpercentage!=""){
			if(Cgstpercentage<=100){
				taxAmt=((parseFloat(n)-parseFloat(discountAmt))*parseFloat(Cgstpercentage))/100;
				document.getElementById('Cgstamount'+line).value=taxAmt.toFixed(2);
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'purchase order', 
					message:  'Cgst percentage % should not be greater than 100', 
					timeout:   3000 
				}); 
				document.getElementById('Cgstamount'+line).value="";
			}
		}else{
			document.getElementById('Cgstamount'+line).value="";
		}
	
	}
	//igst
	function getTaxAmt(line){
		var taxAmt	=	0;
		var discountAmt=0;
		var n = document.getElementById('qtyPrice'+line).value;
		if(document.getElementById('discount'+line).value!=""){
			discountAmt=document.getElementById('discount'+line).value;
		}
		var Igstpercentage=document.getElementById('Igstpercentage'+line).value;
		if(Igstpercentage!=""){
			if(Igstpercentage<=100){
				taxAmt=((parseFloat(n)-parseFloat(discountAmt))*parseFloat(Igstpercentage))/100;
				document.getElementById('Igstamount'+line).value=taxAmt.toFixed(2);
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'purchase order', 
					message:  'Cgst percentage % should not be greater than 100', 
					timeout:   3000 
				}); 
				document.getElementById('Igstamount'+line).value="";
			}
		}else{
			document.getElementById('Igstamount'+line).value="";
		}
	
	}
	function getServiceAmt(line){
		var serviceAmt	=	0;
		var taxAmt		=	0;
		var discountAmt	=	0;
		var n = document.getElementById('qtyPrice'+line).value;
		if(document.getElementById('discount'+line).value!=""){
			discountAmt=document.getElementById('discount'+line).value;
		}
		if(document.getElementById('vatPrice'+line).value!=""){
			taxAmt=document.getElementById('vatPrice'+line).value;
		}
		var servicePercentage=document.getElementById('serviceTaxPercentage'+line).value;
		if(servicePercentage!=""){
			if(servicePercentage<=100){
				serviceAmt=(parseFloat(n)-parseFloat(discountAmt)-parseFloat(taxAmt))*parseFloat(servicePercentage)/100;
				document.getElementById('serviceTaxAmt'+line).value=serviceAmt.toFixed(2);
			}else{
				jQuery.blockUI( { 
					theme:     true, 
					title:    'purchase order', 
					message:  'service percentage % should not be greater than 100', 
					timeout:   3000 
				}); 
				document.getElementById('serviceTaxAmt'+line).value="";
			}
		}else{
			document.getElementById('serviceTaxAmt'+line).value="";
		}
		
	}
	
	function checkIsInvoiceNoExist(val){
			if(document.getElementById('transaction').value=='Goods Receive'){
				var venId = document.getElementById('recvendorid').value;
				var jqxhr = $.post("goodsreceived.do?dispatch=checkIsInvoiceNoExist", {type: "data", id:val,vendorId:venId,success: function (data){} })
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
	function clearInvoiceNumber(){
		document.getElementById('deliveryno').value = "0";
	}
//Added for numbere validations
  function isNumberKey(evt){
				var charCode = (evt.which) ? evt.which : evt.keyCode;
				if (charCode != 46 && charCode > 31 && (charCode < 48 || charCode > 57))
				return false;
				return true;
			}
//end here

</script>	

</head>
<body >
<div id="content">            
<div id="wrapper">
<div id="titletxt" style="">
<h3>Inventory</h3>    
</div> 
<form name="goodsinventory" id="goodsinventory" action="goodsreceived.do" method=post>
<div id='xxx' style="" height="500"  width="400">
<table width=100%>
<div style=" border:solid;border-width:thin;border-color:#99B8CA">
<input type="hidden" name="dispatch" id="dispatch" />

<%	if(request.getAttribute("grnNo")!=null){%>
		<input type="hidden" name="materialdocid" id="materialdocid" value='<%=request.getAttribute("grnNo")%>' />
<%	}%>
							
<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />	
<table width=100%>												
<TBODY>
<tr>
	<td align="right">Transaction <span class="mandatory">*</span></td>
	<td width="50%">
		<label>
			<select name="transaction" id="transaction" onchange="changelist(this.value)" class="input_field_mdropdown validate[required]" >
				<option value="">Select</option>
				<option value="Goods Receive" <%if(transtype.equals("Goods Receive")){out.println("selected");}%>>Goods Receive</option>
			<!--	<option value="Goods Issue" <%if(transtype.equals("Goods Issue")){out.println("selected");}%>>Goods Issue</option>
				<option value="Transfer Posting" <%if(transtype.equals("Transfer Posting")){out.println("selected");}%>>Transfer Posting</option> -->
				<option value="Return Delivery" <%if(transtype.equals("Return Delivery")){out.println("selected");}%>>Return Delivery</option>
			<!--	<option value="Cancellation" <%if(transtype.equals("Cancellation")){out.println("selected");}%>>Cancellation</option>
				<option value="Display" <%if(transtype.equals("Display")){out.println("selected");}%>>Display</option> -->
			</select>
		</label>
	</td>
</tr>
<tr>
	<td align="right">Ref. Doc Type</td>
	<td id='listitem' name='listitem'>
		<select name="refDocType" id="refDocType">
			<option >Select </option>
		</select>
	</td>
</tr>
<tr  id='enterno' name='enterno'>
	<td align="right">Enter No.</td>
	<td>
		<input type="text" name="poid" id="poid"  class="input_field_medium validate[required]" readOnly value="<%=invoiceid%>" maxlength='14'  />
		&nbsp;&nbsp;<input type='button' id="poFetch" name="poFetch"  value="PO Fetch"  onclick="window.open('purchaseOrderSearch.jsp','123','width=850,height=650')" class="disableAdd"/>
		&nbsp;&nbsp;<input type='button' id="reservationFetch" name="reservationFetch" value="Reservation Fetch"  onclick="window.open('reservationSearch.jsp','123','width=850,height=650')" />
		&nbsp;&nbsp;<input type='button' id="matDocFetch" name="matDocFetch" value="Mat Doc id Fetch"  onclick="window.open('materialDocumentIDSearch.jsp','123','width=850,height=650')" />
		<input name="save" type=submit value=Search onclick=" set('fetchGoodsReceived');return resetValidations();" class="disableAdd"/> &nbsp;
		<input id="reset" name="reset" type="submit" value="Reset" style="display:none" onclick="setReset('reset');return resetValidation();" />&nbsp;
		<html:hidden property="dispatch" value=""/>
	</td>
</tr>
<tr  id='movement' name='movement' style='display:table-row' >
	 <td align="right"> Movement Type<span class="mandatory">*</span></td>
	 <td  name="movement" id="movement"  >
		<select name="movementTypeId" id="movementTypeId" >
			<option value ="" >Select </option>
<% 			ArrayList al=new ArrayList();
			String moveid="";
			if(session.getAttribute("MovementTypeList")!=null){
				GoodsInventoryReceivedInputVO serviceVO=(GoodsInventoryReceivedInputVO)request.getAttribute("ServiceSearchForm");
				al=(ArrayList)session.getAttribute("MovementTypeList"); 
				if(request.getAttribute("resmovementtypeid")!=null)     
				{ 
					moveid=request.getAttribute("resmovementtypeid").toString();
				}
			} 
			if(al.size()>0 && al!=null){
				int i=1;
				Iterator it = al.iterator();
				while(it.hasNext()){
					GoodsInventoryReceivedInputVO viVO1=(GoodsInventoryReceivedInputVO)it.next(); 
					if(viVO1.getMovementTypeId().equals(moveid)){%>
						<option selected value='<%=viVO1.getMovementTypeId()%>' ><%=viVO1.getMovementTypeDesc()%></option> 
				<% 	}else if(!invoiceid.equals("") && viVO1.getMovementTypeId().equals("1076")){%>
						<option selected value='<%=viVO1.getMovementTypeId()%>' ><%=viVO1.getMovementTypeDesc()%></option> 
				<% 	}else{%>
						<option value='<%=viVO1.getMovementTypeId()%>' ><%=viVO1.getMovementTypeDesc()%></option> 
				<% 	}
				}
			}				%>
		</select>
	</td>
</tr>
<tr id='recvendoridRow' name='recvendoridRow' style='display:table-row'>	
	<td align="right"> Vendor<span class="mandatory">*</span></td>
	<td>
		<select name="recvendorid" id="recvendorid" onChange="clearInvoiceNumber();">
			<option value="">select</option>
		<% 		try{
										Hashtable ht= util.getVendorListForOthers();
										ArrayList listOfIds =(ArrayList)ht.get("Ids");
										String id=""; String desc="";String vendId="";
										if(request.getAttribute("vendId")!=null){
											vendId=(String)request.getAttribute("vendId");         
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


<tr id='vend' name='vend' style='display:none' >
	<td   align="right">Vendor</td>
	<td><input name="vendr" type="text" size="40"   id="vendr" readOnly="true" />&nbsp;</td>
</tr>

<tr id='location' name='location' style='display:none' >
	<td   align="right">Location</td>
	<td><input name="locat" type="text" size="40"   id="locat" readOnly="true" />&nbsp;</td>
</tr>
<tr  id='ddate' name='ddate' style='display:table-row'>
	<td align="right" >Document Date</td>
	<td>
		<label>
			<% 
				SimpleDateFormat sdf  = new SimpleDateFormat("dd/MM/yyyy");
				 Date d = new Date();
				String docudate=sdf.format(d);
					String postdate=sdf.format(d);
			%>
			<input name="documentdate" type="text" id="documentdate"   size="15" value="<%=docudate%>"  readOnly  />&nbsp;
		</label>
	</td>
</tr>
<tr  id='pdate' name='pdate' style='display:table-row'>
	<td  align="right">Posting Date</td>
	<td><input name="postingdate" type="text" size="15"   id="postingdate" value="<%=postdate%>" readOnly />&nbsp;</td>
</tr>
<tr  id='invdate' name='invdate' style='display:table-row'>
	<td  align="right">Invoice Date<span class="mandatory">*</span></td>
	<% String 	invoiceDate1="";
			if(request.getAttribute("invoiceDate")!=null){
				invoiceDate1 = (String)request.getAttribute("invoiceDate");
			}else{
				invoiceDate1= sdf.format(d);     
			}
			%>
	<td><input name="invoiceDate" type="text" size="15"   id="invoiceDate" value="<%=invoiceDate1%>" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>&nbsp;</td>
</tr>
<tr>
	<td align="right">Invoice No.<span class="mandatory">*</span></td>
	<% String 	deliveryno="";
			if(request.getAttribute("challanNo")!=null){
				deliveryno=(String)request.getAttribute("challanNo");         
			}else{
				deliveryno= "";     
			}
			%>
	<td><input Type='text' name='deliveryno' id='deliveryno'   class="input_field_medium validate[required]" size='10'  maxlength='14' onblur="checkIsInvoiceNoExist(this.value)" value="<%=deliveryno%>" ></td>
    	
</tr>
<tr>
	<td align="right">Remarks</td>
	<% String 	fremarks="";
		if(request.getAttribute("remarks")!=null){
			fremarks=(String)request.getAttribute("remarks");         
		}else{
			fremarks= "";     
		}
	%>
	<td><textarea name='remarks' id='remarks' onkeyup="this.value=this.value.replace(/[^a-zA-Z0-9]/g, '')"
	 ><%=fremarks%></textarea></td>
</tr>
<tr>
	<td align="right">Payment Mode<span class="mandatory">*</span></td>
	<td><SELECT id="paymentMode" name="paymentMode" class="input_field_mdropdown validate[required]">
		<option  value="">Select</option>
		<option value="CASH" selected="true"> Cash</option>
		<option value="CREDIT" >Credit</option>
		<option value="CONSIGNMENT" >Consignment</option>
		</SELECT></td>
</tr>
<tr id='searchfooter' name='searchfooter' style="display:table-row">
	<TH class=tblFooters align=right 	style="display:none"  colSpan=2>
		
		<input name="save" type=submit value=Search onclick=" set('fetchGoodsReceived');return resetValidations();"/> &nbsp;
		<input id="reset" name="reset" type="submit" value="Reset" style="display:none" onclick="setReset('reset');return resetValidation();" />&nbsp;
		<html:hidden property="dispatch" value=""/>
	</TH>
</tr>
<tr id='savefooter' name='savefooter' style="display:none">
	<td class=tblFooters align="right"  colspan=2> 
	  <input name="Search" type=hidden value="Execute" onclick="return set('fetchGoodsReceived');"/> &nbsp;
	<input id="reset" name="reset" type="submit" value="Reset" style="display:none" onclick="setReset('reset');return resetValidation();" />&nbsp;  
	</td>
</tr>
<tr id='savefooter2' name='savefooter2' style="display:none">
	<TH class=tblFooters align=right style="display:none" colSpan=2> 
		<input name="Search" type=submit value=Search onclick="return set('fetchGoodsReceived');"/> &nbsp;
		<input id="reset" name="reset" type="submit" value="Reset" style="display:none" onclick="setReset('reset');return resetValidation();" />&nbsp; 
	</TH>
</tr>
<tr id='savefooter3' name='savefooter3' style="display:none">
	<td class=tblFooters align=right   colSpan=2> 
		
		<input name="Search" type=submit value=Execute onclick=" set('fetchGoodsReceived');resetValidations();"/> &nbsp;
		<input id="reset" name="reset" type="submit" value="Reset"  style="display:none" onclick="setReset('reset');return resetValidation();" />&nbsp;  
	</td>
</tr>
<tr>
	<td colspan="2">
	<%	if(session.getAttribute("transactionspecification")!=null)
		if(session.getAttribute("transactionspecification").equals("Goods ReceiveOthers"))
		if(session.getAttribute("transactionitem")!=null)
		if(session.getAttribute("transactionitem").equals("Goods Receive")){%>
			<div style="height:175px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
				<table width="100%" style="border:solid;border-width:thin;" id='goodreceiveothers' name='goodreceiveothers'>
					<tr class="hder" >
						<th width="15" height="25">&nbsp;</th>
						<th width="112" align="center"><p>Material Description..</p>	  </th>
						<!--<th width="72" align="center"><p>Quantity Ordered</p>	  </th>-->
						<th width="67" align="center">Unit of Measure</th>
						<th width="71" align="center">Material Group</th>
						<th width="69" align="center">Location</th>
						<th width="53" align="center">Store</th>	
						<th width="110" align="center"><p>Stocking Unit Quantity</p>      </th>
					   <!-- <th width="76" align="center">Qty Delivered</th>-->
						<th width="73" align="center">Date of Production</th>
						<th width="73" align="center">Expiry Date</th>
						 <th width="31" align="center" Style="display:none" id="selfexp1">Shelf Life Exp Date</th>
						<!-- <th width="51" align="center">Stock Type</th> -->
						<th width="10" align="center">Batch No.</th>
						<th width="10" align="center">Mrp</th>
						<!--<th width="31" align="center">Valuation Type</th>-->
					</tr>
					<tbody >
						<%	try {
								HttpSession session2=request.getSession(false);
								ArrayList al11=new ArrayList();%>
								<tr>
									<input type='hidden' id='goodreceiveotherslen' name='goodreceiveotherslen' value="1"/>
									<td width="15" height="25"><input type="checkbox" id="grnoother1" name="grnoother1" checked="true" onclick="removeMandatoryField(document.getElementById('grnoother1').checked,1);"/></td>
									<td  width="112" align="center">
										<table>
											<tr>
												<td>
													<input type='text' id='materialname1' name='materialname1' size='11' readonly/>
												</td>
												<td>
													<input type='button'  value="..."  onclick="getmaterial('1');" />
												</td>
											</tr>
										</table>
										<input type='hidden' id='materialid1' name='materialid1'/>
										<input type='hidden' name='materialDesc' id='materialDesc'/>
									</td>
									<!-- <td width="72" align="center"><input type='text'size=5 name='qtyordered' id='qtyordered'></input></td>-->
									<input type='hidden' name='uomid1' id='uomid1'/>  
									<td width="67" align="center" >
										<input type='text' id='uomdesc1' name='uomdesc1' size='11' readonly/>
									</td>
									<td width="71" align="center">
										<input type='text' id='matgrpdesc1' name='matgrpdesc1' size='11' readonly/>
										<input type='hidden' id='matgrpid1' name='matgrpid1' />
									</td>
									<td width="69" align="center">
										<select name="locationidnew1" id="locationidnew1" onchange="getStores(this.value,'recotherstoreid1')">
											<!-- <option value="" >select</option> -->
										  <% 
										 ArrayList al1loc=new ArrayList();
										  if(session.getAttribute("InventoryLocationList")!=null)
										  {
											
											
											al1loc=(ArrayList)session.getAttribute("InventoryLocationList");         
										   
										  } 
									  
											if(al1loc.size()>0 && al1loc!=null){
												   
													   Iterator it3 = al1loc.iterator();
													   while(it3.hasNext()){
												 
														GoodsInventoryReceivedInputVO viVO14=(GoodsInventoryReceivedInputVO)it3.next(); 
										  %>
										  <option value="<%=viVO14.getLocationid()%>" ><%=viVO14.getLocation()%></option> 

										  <% } }%>
										</select>
									</td>
									<td width="53" align="center">
										<select name="recotherstoreid1" id="recotherstoreid1" onchange="getStoreCheck2(document.getElementById('materialid1').value,1)">
											<option value="">select</option>
										</select>
									</td>
									<td width="110" align="center"><input type=text size="8" id="qtyDelivered1" name="qtyDelivered1" class='input_field_medium validate[required,custom[amount]]' /></td>
									<!-- <td width="76" align="center"><input type=text size="10" id="qtyDelivered" name="qtyDelivered"/></td>-->
									<td width="73" align="center">
										<table>
											<tr>
												<td>
													<input name="dateofpro1" type="text" id="dateofpro1" class="term input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" size="10" value="" /></td><td>
													<!-- <input type='button' value="Calc Shelf Life" onclick="checkdatenew(document.getElementById('dateofpro1value,'<%=invoiceid%>','<%=1%>',document.getElementById('recotherstoreid1').value,document.getElementById('materialid1').value)"/>-->
												</td>
											</tr>
										</table>
										<!--<input name="qtyreceived2" type="text" id="qtyreceived2" size="10" readonly value=''/>-->
									</td>
									<td>
										<input name="expirydate1" type="text" id="expirydate1" class="term input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" size="10" value="" />
									</td>
									<td style="display:none" width="51" align="center">
										<select name="stockid1" id="stockid1">
										<%	ArrayList a2=new ArrayList();
											if(session.getAttribute("StockTypeList")!=null){
												a2=(ArrayList)session.getAttribute("StockTypeList");         
											} 
											if(a2.size()>0 && a2!=null){
												Iterator it1 = a2.iterator();
												while(it1.hasNext()){
													GoodsInventoryReceivedInputVO viVO2=(GoodsInventoryReceivedInputVO)it1.next();%>
													<option value="<%=viVO2.getStocktype()%>" ><%=viVO2.getStocktypeDesc()%></option> 
										  <% 	}
											}%>
										</select>
									</td>
									<td width="10" align="center"><input type=text size="10" id="batchNo1" name="batchNo1"  class='input_field_medium validate[required]'/></td>
									<td width="10" align="center">
										<input type=text size="10" id="mrp1" name="mrp1" class='input_field_medium validate[required,custom[amount]]'/>
										<input type="hidden" size="10" id="costcenter1" name="costcenter1" />
										<input type="hidden" size="10" id="costamount1" name="costamount1" />
										<input type="hidden" size="10" id="costprofit1" name="costprofit1" />
									</td>
									<!-- <td width="31" align="center"><input type=text size="10" id="valuationclass" name="valuationclass"/>
									</td>-->
								</tr>
					<%		}catch(Exception e){
								e.printStackTrace();
							}%>
							<tr>
								<TH class=tblFooters align=right 
								  colSpan=15>
									<input name=save type=button value=AddRow onclick="addRowToGReceive()"/>&nbsp;&nbsp;&nbsp;&nbsp;
									<input name=save type=button value=Save class="addPointerEvents" onclick="check('saveGoodsReceiveOthers');"/>
									<!--<input name=save type=submit value=Save onclick="setSave('saveGoodsReceiveOthers');"/>-->&nbsp;&nbsp;
								</TH>
							</tr>
					</tbody>
				</table>
			</div>
			<script>getStores(document.getElementById("locationidnew1").value,'recotherstoreid1');</script>
<%    			}%>
	</td>
</tr>
<tr>
<td colspan="2"><!-- goods received-->
<%	if(session.getAttribute("transactionspecification")!=null)
	if(session.getAttribute("transactionspecification").equals("Goods Receive"))
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Goods Receive")){%>
		<div style="height:1500px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
			<table width="100%" style=" height:375px;border:solid;border-width:thin;" id="grnTableLength" name="grnTableLength" >
				<tr class="hder">
					<th width="15" height="25">&nbsp;</th>
					<th width="88" align="center"><p>Material Desc</p>	  </th>
					<!--<th width="72" align="center"><p>PO Quantity</p>	  </th>-->
					<th width="70" align="center">UOM</th>
					<th width="70" align="center">Material Group</th>
					<th width="70" align="center">HSN Code</th>
					<th width="69" align="center">Location</th>
					<th width="49" align="center">Store</th>
					<!-- <th width="61" align="center">Vendor</th> -->
					<th width="131" align="center" style="display:none"><p>Stocking Unit Quantity</p>      </th>
					<th width="50" align="center">PO Due Qty</th>
					<th width="50" align="center">Qty Received </th>
					<th width="50" align="center">Free Qty</th>
					<th width="40" align="center">Pack</th>
					<th width="71" align="center">Tot Qty Received</th>
					<th width="71" align="center">Purc.Rate</th>
					<th width="71" align="center">Sale Rate</th>
					<th width="71" align="center">Purc.Price</th>
					<th width="71" align="center">Sale Price</th>
					<th width="76" align="center">MRP Amt.</th>
					<!-- <th width="31" align="center">Stock Type</th> -->
					<th width="31" align="center">Expiry Date</th>
					<th width="31" align="center" Style="display:none" id="selfexp1">Shelf Life Exp Date</th>
					<th width="31" align="center">Batch No.</th>
					<th width="31" align="center">Date of Production</th>
				   <!-- <th width="31" align="center">Valuation Type</th>
					<th width="64" align="center">Profit Center</th>-->
				   <th width="76" align="center">Discount in %</th>
				   <th width="76" align="center">Discount Amt.</th>
				   <!-- th width="76" align="center" Style="display:none">Vat in %</th>
				   <th width="76" align="center" Style="display:none">Tax Amt.</th>
				   <th width="76" align="center" Style="display:none">service Tax in %</th>
				   <th width="76" align="center" Style="display:none">Service Tax Amt.</th> -->
				   <th width="76" align="center">CGST(%)</th>
				   <th width="76" align="center">CGST Amt</th>
				   <th width="76" align="center">SGST(%)</th>
				   <th width="76" align="center">SGST Amt</th>
				    <th width="76" align="center">IGST(%)</th>
				   <th width="76" align="center">IGST Amt</th>
				   <th width="76" ></th>
				</tr>
				<tbody>
		<%			try {
						HttpSession session2=request.getSession(false);
						ArrayList al11=new ArrayList();
						if(session2.getAttribute("gdsreceived")!=null){
							al11=(ArrayList)session2.getAttribute("gdsreceived");         
						}
						if(al11.size()>0 && al11!=null){
							int i=1;															
							Iterator it = al11.iterator();
							while(it.hasNext()){
								GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();%>																										
								<tr id="grClone">
									<input type='hidden' id='goodreceiveotherslen' name='goodreceiveotherslen' value="0"/>
									<td width="15" height="25"><input type="checkbox" name="lineNo<%=viVO1.getLineId()%>" id="lineNo<%=viVO1.getLineId()%>" checked ="true" onchange="getCalculation(<%=viVO1.getLineId()%>)"/></td>
									<td style="display:none;">
										<input type="hidden"	id="itr<%=viVO1.getLineId()%>"	name="itr<%=viVO1.getLineId()%>" value="<%=viVO1.getLineId()%>" style="display:none;"/>
									</td>
									<td width="88" align="center"><p id="matdesc<%=viVO1.getLineId()%>"><%=viVO1.getMaterialDesc()%></p>	 </td>
									<td style="display:none;">
										<input type="hidden"	id="matdesc<%=viVO1.getLineId()%>"	name="matdesc<%=viVO1.getLineId()%>" value="<%=viVO1.getPurchasePrice()%>" style="display:none;"/>
									</td>
									<!-- <td width="72" align="center"><%=viVO1.getQuantityOrdered()%>	  </td>-->
									<td width="70" align="center"><%=viVO1.getUomdesc()%></td>
									<td style="display:none;">
										<input type="hidden"	id="uom<%=viVO1.getLineId()%>"	name="uom<%=viVO1.getLineId()%>" value="<%=viVO1.getUom()%>" style="display:none;"/>
									</td>
									<td width="70" align="center"><%=viVO1.getMaterialGroupDesc()%></td>
									
									<td style="display:none;">
										<input type="hidden"	id="materialGroup<%=viVO1.getLineId()%>"	name="materialGroup<%=viVO1.getLineId()%>" value="<%=viVO1.getMaterialGroup()%>" style="display:none;"/>
									</td>
									<td width="70" align="center"><%=viVO1.getHsnCode()%></td>
									<td style="display:none;">
										<input type="hidden"	id="HsnCode<%=viVO1.getLineId()%>"	name="HsnCode<%=viVO1.getLineId()%>" value="<%=viVO1.getHsnCode()%>" style="display:none;"/>
									</td>
									<td width="69" align="center"><%=viVO1.getLocation()%></td>
									<td style="display:none;">
										<input type="hidden"	id="locationid<%=viVO1.getLineId()%>"	name="locationid<%=viVO1.getLineId()%>" value="<%=viVO1.getLocationid()%>" style="display:none;"/>
									</td>
									<td width="49" align="center"><%=viVO1.getStore()%></td>
									<td style="display:none;">
										<input type="hidden"	id="storeId<%=viVO1.getLineId()%>"	name="storeId<%=viVO1.getLineId()%>" value="<%=viVO1.getStoreid()%>" style="display:none;"/>
									</td>
									<td style="display:none" width="61" align="center"><%=viVO1.getVendor()%></td>
									<td style="display:none;">
										<input type="hidden"	id="vendorId<%=viVO1.getLineId()%>"	name="vendorId<%=viVO1.getLineId()%>" value="<%=viVO1.getVendorid()%>" style="display:none;"/>
									</td>
									<td style="display:none;">
										<input type="hidden"	id="materialdesc<%=viVO1.getLineId()%>"	name="materialdesc<%=viVO1.getLineId()%>" value="<%=viVO1.getMaterialDesc()%>" style="display:none;"/>
									</td>
									<td style="display:none;">
										<input type="hidden"	id="quantityOrdered<%=viVO1.getLineId()%>"	name="quantityOrdered<%=viVO1.getLineId()%>" value="<%=viVO1.getQuantityOrdered()%>" style="display:none;"/>
									</td>
									<td style="display:none;">
										<input type="hidden"	id="valuationClassId<%=viVO1.getLineId()%>"	name="valuationClassId<%=viVO1.getLineId()%>" value="<%=viVO1.getValuationClassId()%>" style="display:none;"/>
									</td>
									<td style="display:none;">
										<input type="hidden"	id="poId<%=viVO1.getLineId()%>"	name="poId<%=viVO1.getLineId()%>" value="<%=viVO1.getPoid()%>" style="display:none;"/>
									</td>
									<td style="display:none;">
										<input type="hidden"	id="matId<%=viVO1.getLineId()%>"	name="matId<%=viVO1.getLineId()%>" value="<%=viVO1.getMaterialId()%>" style="display:none;"/>
									</td>
									<td style="display:none;">
										<input type="hidden"	id="profitcenter<%=viVO1.getLineId()%>"	name="profitcenter<%=viVO1.getLineId()%>" value="<%=viVO1.getProfitCenterDesc()%>" style="display:none;"/>
									</td>
									
								<%	double remqty=0.00;
									remqty=viVO1.getQuantityOrdered()-viVO1.getQtyReceived();%>	
									<td width="131" align="center" style="display:none">
										<input type=text  size="10" id="qtyUoE<%=viVO1.getLineId()%>" name="qtyUoE<%=viVO1.getLineId()%>" value="0" />
									</td>
									<td width="50" align="center"><input type="text" readOnly size="8" id="qtyDelivered<%=viVO1.getLineId()%>" name="qtyDelivered<%=viVO1.getLineId()%>" value="<%=remqty%>"/>
									</td>
									<td width="50" align="center">
										<!--  <label>-->
											<input name="qtyreceived<%=viVO1.getLineId()%>" onkeypress="return isNumberKey(event)" type="text" id="qtyreceived<%=viVO1.getLineId()%>" size="8" maxlength="8"  class="validate[required,custom[amount]]" onblur="getTotQty(<%=viVO1.getLineId()%>);changeAmtBasedOnRecvQty(this.value,<%=viVO1.getQuantityOrdered()%>,<%=viVO1.getDiscountAmt()%>,<%=viVO1.getLineId()%>,<%=viVO1.getSgstamount()%>,<%=viVO1.getCgstamount()%>,<%=viVO1.getIgstamount()%>);checkqty(this.value,<%=viVO1.getQuantityOrdered()%>,this.id,<%=viVO1.getQtyReceived()%>);"  value="<%=viVO1.getQuantityOrdered()%>"    />
										<!-- </label> -->
									</td>
									 
									<td width="50" align="center">
										<!--  <label>-->
											<input name="freeQuantity<%=viVO1.getLineId()%>" onkeypress="return isNumberKey(event)" type="text" id="freeQuantity<%=viVO1.getLineId()%>" size="8" class="validate[custom[amount]]"  value="<%=viVO1.getFreeQty()%>"   onblur="getTotQty(<%=viVO1.getLineId()%>)"   />
										<!-- </label> -->
									</td>
									<td width="50" align="center">
										<!-- <label>-->
											<input name="pack<%=viVO1.getLineId()%>" type="text" class='validate[required]' onkeypress="return isNumberKey(event)"  size="8" maxlength="8" id="pack<%=viVO1.getLineId()%>" value="<%=viVO1.getPack()%>"  onblur="getTotQty(<%=viVO1.getLineId()%>)"  />
										<input type="hidden" id="packes" name="packes" value="<%=viVO1.getPack()%>" style="display:none;">
										<!-- </label> -->
									</td>
										<%	double totqty=0.00;
									        totqty= (viVO1.getQuantityOrdered()+viVO1.getFreeQty())*viVO1.getPack();
									%>	
										
									<td width="50" align="center">
										<!-- <label>-->
											<input name="totQtyWithFreeQty<%=viVO1.getLineId()%>" type="text" readOnly size="8" maxlength="8"  id="totQtyWithFreeQty<%=viVO1.getLineId()%>"  value="<%=df.format(totqty)%>"/>
										<!-- </label> -->
									</td>
							 <%if(viVO1.getPurchasePrice()!=null){%>
										<td width="71" align="center"><%=df.format(viVO1.getPurchasePrice())%></td>
									<%}else{%>
										<td width="71" align="center">0.00</td>
									<%}%> 
									<%if(viVO1.getPurchasePrice()!=null){%>
									   <td style="display:none;">
										<input type="hidden"	id="purcRate<%=viVO1.getLineId()%>"	name="purcRate<%=viVO1.getLineId()%>" value="<%=df.format(viVO1.getPurchasePrice())%>" style="display:none;"/>
										</td>
									<%}else{%>
									   <td style="display:none;">
										<input type="hidden"	id="purcRate<%=viVO1.getLineId()%>"	name="purcRate<%=viVO1.getLineId()%>" value='0.00'style="display:none;"/>
										</td>
									<%}%>
									<td width="71" align="center">
										<!-- <label> -->
											<input name="rate<%=viVO1.getLineId()%>" class='validate[required]'  type="text" size="5" maxlength="8" id="rate<%=viVO1.getLineId()%>"  class="this.value.replace(/[^1-9,.0]/, '')" " onkeyup="this.value = this.value.replace(/[^1-9,.0]/, '')" onblur="totMrpRate(this.value,<%=viVO1.getLineId()%>);checkSalePrice(this.value,<%=viVO1.getLineId()%>);"/>
										<!--</label> -->
									</td>
									<% if(viVO1.getPoAmount()!=null){%>
										<td width="50" align="center"><input type="text" size="8" maxlength="8" readOnly id="poAmount<%=viVO1.getLineId()%>" name="poAmount<%=viVO1.getLineId()%>" value="<%=df.format(viVO1.getPoAmount())%>"/></td>
									<%} else { %>
										<td width="50" align="center"><input type="text" size="8" maxlength="8" readOnly id="poAmount<%=viVO1.getLineId()%>" name="poAmount<%=viVO1.getLineId()%>" value="0"/></td>
									<%}%>
									<td width="71" align="center">
										<input type="text" style="width:85px" readonly id="qtyPrice<%=viVO1.getLineId()%>" name="qtyPrice<%=viVO1.getLineId()%>" class='input_field_medium validate[required]' value=''/>
										<!--<input type="hidden" size="10" id="costAmount<%=viVO1.getLineId()%>" name="costAmount<%=viVO1.getLineId()%>"  value='<%=df.format(viVO1.getAmount())%>'/>-->
									</td>
									<td width="76" align="center">
										<input type="text" style="width:85px" readonly id="mrp<%=viVO1.getLineId()%>" name="mrp<%=viVO1.getLineId()%>" class='input_field_medium validate[required]' value='<%=viVO1.getMrp()%>'/>
										<!--<input type="hidden" size="10" id="costAmount<%=viVO1.getLineId()%>" name="costAmount<%=viVO1.getLineId()%>"  value='<%=df.format(viVO1.getAmount())%>'/>-->
									</td>
																										
									<td style="display:none" width="31" align="center">
										<select name="stockid<%=viVO1.getLineId()%>" id="stockid<%=viVO1.getLineId()%>">
									<% 	ArrayList a2=new ArrayList();
										if(session.getAttribute("StockTypeList")!=null)
										{
											a2=(ArrayList)session.getAttribute("StockTypeList");         
										} 
										if(a2.size()>0 && a2!=null)
										{
											Iterator it1 = a2.iterator();
											while(it1.hasNext())
											{
												GoodsInventoryReceivedInputVO viVO2=(GoodsInventoryReceivedInputVO)it1.next();%>
												<option value="<%=viVO2.getStocktype()%>" ><%=viVO2.getStocktypeDesc()%></option> 
									<%		}
										}%>
										</select>
									</td>
				
									<td> 
									  <input name="expirydate<%=viVO1.getLineId()%>" class=" term input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" type="text" style="width:85px" id="expirydate<%=viVO1.getLineId()%>" size="10" value="" />
									</td>
									<td width="31" align="center" Style="display:none" id="selfexp2<%=viVO1.getLineId()%>"><input type=text size="10" value="" readonly name="selfexp2value<%=viVO1.getLineId()%>" id="selfexp2value<%=viVO1.getLineId()%>"  />
									</td>
									<td width="31" align="center">
										<input type="text" style="width:85px" id="batchNo<%=viVO1.getLineId()%>"  class="input_field_medium validate[required]" name="batchNo<%=viVO1.getLineId()%>"  onblur="checkDuplicateBatchNo(this.value,this.id,<%=viVO1.getLineId()%>);"/>
									</td>
									<td> 
										<input name="dateofpro<%=viVO1.getLineId()%>"  class=" term input_field_medium validate[required,custom[custdate],past[now]]text-input datepicker" type="text" id="dateofpro<%=viVO1.getLineId()%>" style="width:85px" value="<%=sdfdate.format(viVO1.getDateOfProduction())%>" />	
									</td>
								   <!-- <td width="31" align="center"><input type=text size="10" id="valuationclass<%=viVO1.getLineId()%>" name="valuationclass<%=viVO1.getLineId()%>"/>
										<input type="hidden" id="profitcenter<%=viVO1.getLineId()%>"  name="profitcenter<%=viVO1.getLineId()%>"  value='<%=viVO1.getProfitCenterDesc()%>' size="10" readonly />-->
									
								<%	if(viVO1.getDiscountPercentage()!=null){%>
										<td width="64" align="center">
											<input type="text" size="10" id="dicountPercentage<%=viVO1.getLineId()%>" name="dicountPercentage<%=viVO1.getLineId()%>"  readOnly="true" value='<%=viVO1.getDiscountPercentage()%>' />
										</td>
								<%	}else{%>
										<td width="64" align="center">
											<input type="text" size="10" id="dicountPercentage<%=viVO1.getLineId()%>" name="dicountPercentage<%=viVO1.getLineId()%>"  readOnly="true" value="" />
										</td>
								<%	}if(viVO1.getDiscountAmt()!=null){%>
										<td width="64" align="center">
											<input type=text size="8" id="discount<%=viVO1.getLineId()%>" name="discount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getDiscountAmt())%>' />
											<input type=hidden size="10" id="origdiscount<%=viVO1.getLineId()%>" name="discount<%=viVO1.getLineId()%>"  display='none' readOnly="true" value='<%=df.format(viVO1.getDiscountAmt())%>'  />
										</td>
								<%	}else{%>
										<td width="64" align="center">
											<input type=text size="8" id="discount<%=viVO1.getLineId()%>" name="discount<%=viVO1.getLineId()%>"  readOnly="true" value="" />
										</td>
								
								 <% }if(viVO1.getCgstpercentage()!=null){%>
									<td width="64" align="center">
									<input type=text size="8" id="Cgstpercentage<%=viVO1.getLineId()%>" name="Cgstpercentage<%=viVO1.getLineId()%>"  readOnly="true" value='<%=viVO1.getCgstpercentage()%>' />
									
								</td>
								<td style="display:none;">
									<input type=hidden size="8" id="cgstid<%=viVO1.getLineId()%>" name="cgstid<%=viVO1.getLineId()%>"  display='none' readOnly="true" value='<%=viVO1.getCgstid()%>' />
								</td>
						<%	}else{%>
								<td width="64" align="center">
									<input type=text size="8" id="Cgstpercentage<%=viVO1.getLineId()%>" name="Cgstpercentage<%=viVO1.getLineId()%>"  readOnly="true" value="" />
								</td>
						 <%	}if(viVO1.getCgstamount()!=null){%>
							<td width="64" align="center">
							<input type=text size="8" id="Cgstamount<%=viVO1.getLineId()%>" name="Cgstamount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getCgstamount())%>'/>
							<input type=hidden size="8" id="origCgstprice<%=viVO1.getLineId()%>" name="Cgstamount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getCgstamount())%>'/>
						</td>
				 <%}else{%>
						<td width="64" align="center">
							<input type=text size="8" id="Cgstamount<%=viVO1.getLineId()%>" name="Cgstamount<%=viVO1.getLineId()%>"  readOnly="true" value="" />
						</td>
				 <%}if(viVO1.getSgstpercentage()!=null){%>
					<td width="64" align="center">
					<input type=text size="8" id="Sgstpercentage<%=viVO1.getLineId()%>" name=" Sgstpercentage<%=viVO1.getLineId()%>"  readOnly="true" value='<%=viVO1.getSgstpercentage()%>' />
					
				</td>
				<td style="display:none;">
					<input type=hidden size="8" id="sgstid<%=viVO1.getLineId()%>" name="sgstid<%=viVO1.getLineId()%>"  display='none' readOnly="true" value='<%=viVO1.getSgstid()%>' />
				</td>
		<%	}else{%>
				<td width="64" align="center">
					<input type=text size="8" id="Sgstpercentage<%=viVO1.getLineId()%>" name="Sgstpercentage<%=viVO1.getLineId()%>"  readOnly="true" value="" />
				</td>
		 <%	}if(viVO1.getSgstamount()!=null){%>
			<td width="64" align="center">
			<input type=text size="8" id="Sgstamount<%=viVO1.getLineId()%>" name="Sgstamount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getSgstamount())%>'/>
			<input type=hidden size="8" id="origSgstprice<%=viVO1.getLineId()%>" name="Sgstamount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getSgstamount())%>'/>
		</td>
 <%}else{%>
		<td width="64" align="center">
			<input type=text size="8" id="Sgstamount<%=viVO1.getLineId()%>" name="Sgstamount<%=viVO1.getLineId()%>"  readOnly="true" value="" />
		</td>
 <%}if(viVO1.getIgstpercentage()!=null){%>
									<td width="64" align="center">
									
									<input type=text size="8" id="Igstpercentage<%=viVO1.getLineId()%>" name="Igstpercentage<%=viVO1.getLineId()%>"  readOnly="true" value= '<%=viVO1.getIgstpercentage()%>'/>
								</td>
								<td style="display:none;">
									<input type=hidden size="8" id="igstid<%=viVO1.getLineId()%>" name="igstid<%=viVO1.getLineId()%>"  display='none' readOnly="true" value='<%=viVO1.getIgstid()%>' />
								</td>
						<%	}else{%>
								<td width="64" align="center">
									<input type=text size="8" id="Igstpercentage<%=viVO1.getLineId()%>" name="Igstpercentage<%=viVO1.getLineId()%>"  readOnly="true" value="" />
								</td>
						 <%	}if(viVO1.getIgstamount()!=null){%>
							<td width="64" align="center">
							<input type=text size="8" id="Igstamount<%=viVO1.getLineId()%>" name="Igstamount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getIgstamount())%>'/>
							<input type=hidden size="8" id="origIgstprice<%=viVO1.getLineId()%>" name="Igstamount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getIgstamount())%>'/>
						</td>
				 <%}else{%>
						<td width="64" align="center">
							<input type=text size="8" id="Igstamount<%=viVO1.getLineId()%>" name="Igstamount<%=viVO1.getLineId()%>"  readOnly="true" value="" />
						</td>
				 <%}%>
										<td width="64" align="center">
												<input type="button" id="addRowButton" name="addRowButton" value="Add Row" >
										</td>
								</tr>
								<script>
									dynCalendarDisplay('<%=viVO1.getLineId()%>');	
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
											yearRange: "-100:+25",
										});
									}
								</script>

					<%		}
						}
					}catch(Exception e){
						e.printStackTrace();
					}%>
							<tr>
								<TH class=tblFooters align=right 
								  colSpan=15>&nbsp;&nbsp;
									<input name=save  id=save type=button value=Save class="addPointerEvents" onclick="check('saveGoodsReceive');"/>&nbsp;&nbsp;
								</TH>
							</tr>
					</tbody>
					<input type="hidden" id="grnTotalPrice" name="grnTotalPrice"/>
					<input type="hidden" id="minLineNo" name="minLineNo"/>
					<input type="hidden" id="minLineNumber" name="minLineNumber"/>
					<input type="hidden" id="maxLineNo" name="maxLineNo"/>
					<input type="hidden" id="maxLineNumber" name="maxLineNumber"/>
			</table>
		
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
						</tr>
						<tr>										
							<td width="10%"></td>
							<td width="10%"></td>
							<td width="10%" style="font-size:12px">
							   CGST Amt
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
								SGST Amt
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
								IGST Amt
							</td>
							<td>
									<input type="text" id="igstTot" name="igstTot" value="" readonly />
							</td>
							<td width="2%"></td>										
						</tr>
						<!-- <tr>										
							<td width="10%"></td>
							<td width="10%"></td>
							<td>
								 Vat Amt
							</td>
							<td>
								<input type="text" id="vatTot" name="vatTot" value="" readonly />
							</td>
							<td width="2%"></td>
						</tr>
						<tr>										
							<td width="10%"></td>
							<td width="10%"></td>
							<td>
								Service Amt
							</td>
							<td>
								<input type="text" id="serviceTot" name="serviceTot" value="" readonly />
							</td>
							<td width="2%"></td>
						</tr> -->
						<tr>										
							<td width="10%"></td>
							<td width="10%"></td>
							<td>Handling Charges</td>
							<td>
								<input type="text" id="handlingCharges" name="handlingCharges" value="0.00" onChange="getHandChar()" />
							</td>
							<td width="2%"></td>
						</tr>
						<tr>										
							<td width="10%"></td>
							<td width="10%"></td>
							<td>
								Frieght
							</td>
							<td>
								<input type="text" id="others" name="others" value="" onChange="getOthers()"/>
							</td>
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
						</tr>
					</table>
				</td>
			</tr>
		</table>
<%			}%></div>


<!-- goodsissue table start--></td>
									</tr>
									</tr>
									<tr>
									<td colspan="2"><%
	if(session.getAttribute("transactionspecification")!=null)
	if(session.getAttribute("transactionspecification").equals("Goods Issue"))
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Goods Issue"))
	{
%>
		<div style="height:175px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
			<table width="100%" style="border:solid;border-width:thin;">
				<tr class="hder">
					<th width="15" height="25">&nbsp;</th>
					<th width="100" align="center"><p>Material Description</p>	  </th>
					<th width="72" align="center"><p>Reservation Quantity</p>	  </th>
					<th width="70" align="center">Unit of Measure</th>
					<!--<th width="70" align="center">Material Group</th>-->
					<th width="69" align="center">Location</th>
					<th width="49" align="center">Store</th>
					<!--<th width="61" align="center">Vendor</th>-->
					<th width="131" align="center"><p>Stocking Unit Quantity</p> </th>
					<th width="75" align="center">Qty Issued</th>
					<th width="71" align="center">Total Quantity</th>
					<th width="31" align="center">Stock Type</th>
					<th width="31" align="center">Batch No.</th>
					<th width="31" align="center">Batch Qty</th>
					<!--<th width="64" align="center">Profit Center</th>-->
					<!--<th width="64" align="center">Gl Account</th>-->
					<th width="64" align="center">Cost Center</th>
				</tr>
				<tbody>
<%
					try {
							HttpSession session2=request.getSession(false);
							ArrayList al11=new ArrayList();
							if(session2.getAttribute("gdsissued")!=null) 
							{
								al11=(ArrayList)session2.getAttribute("gdsissued");         
							}
							if(al11.size()>0 && al11!=null)
							{
								int i=1;
							   Iterator it = al11.iterator();
							   while(it.hasNext())
								{
									GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();
									//viVO1.setLineId(i);
%>
											<tr >
												<td width="15" height="25">
													<input type="checkbox" checked name="lineissue<%=i%>" id="lineNo<%=i%>"/>
												</td>
												<td width="88" align="center"><p><%=viVO1.getMaterialDesc()%></p>	
												</td>
												<td width="72" align="center"><%=viVO1.getQuantityOrdered()%>	 
												</td>
												<td width="70" align="center"><%=viVO1.getUomdesc()%>
												</td>
												<!--<td width="70" align="center"><%=viVO1.getMaterialGroupDesc()%></td>-->
												<td width="69" align="center"><%=viVO1.getLocation()%>
												</td>
												<td width="49" align="center"><%=viVO1.getStore()%>
												</td>
												<!--<td width="61" align="center"><%=viVO1.getVendor()%></td>-->
												<td width="131" align="center">
														<input type=text size="10"  id="qtyissueUoE<%=i%>" name="qtyissueUoE<%=i%>"/>
												</td>
												<td width="75" align="center"><input type=text size="10"  id="qtyissueDelivered<%=i%>" name="qtyissueDelivered<%=i%>"/>
												</td>
												<td width="71" align="center">
													<label>
														<input name="qtyissuereceived<%=i%>" type="text" id="qtyissuereceived<%=i%>" size="10" readonly value='<%=viVO1.getQtyReceived()%>'/>
													</label>
												</td>
												<td width="31" align="center">
													<select name="issuestockid<%=i%>" id="issuestockid<%=i%>">
<% 
													ArrayList a2=new ArrayList();
													if(session.getAttribute("StockTypeList")!=null)
													{
														a2=(ArrayList)session.getAttribute("StockTypeList");         
													} 

													if(a2.size()>0 && a2!=null)
													{
													   Iterator it1 = a2.iterator();
														while(it1.hasNext())
														{
															GoodsInventoryReceivedInputVO viVO2=(GoodsInventoryReceivedInputVO)it1.next(); 
%>
															<option value="<%=viVO2.getStocktype()%>" ><%=viVO2.getStocktypeDesc()%></option> 
<% 																} 
													}
%>
													</select>
												</td>
												<td width="31" align="center"><input type=text size="10" readonly id="batchissueNo<%=i%>" name="batchissueNo<%=i%>"  value="<%=viVO1.getBatchNo()%>"/></td>
												<td width="31" align="center"><input type=text size="10" readonly id="issuevaluationclass<%=i%>" name="issuevaluationclass<%=i%>"  value="<%=viVO1.getBatchQty()%>"/>
												</td>
												 <!--  <td width="64" align="center">
												</td>-->
												<!--<td width="64" align="center">
												 <input type=text size="10" readonly id="glaccountList<%=i%>" name="glaccountList<%=i%>"  value='<%=viVO1.getGlaccoungdesc()%>'  />
												</td>-->
													<td width="64" align="center">
														<input type=text size="10" readonly id="costcenterList<%=i%>" name="costcenterList<%=i%>"  value='<%=viVO1.getCostcenterdesc()%>'  />
													</td>
											</tr>
<%
													i++;
								}// end of while
%>
											<tr>
												<TH class=tblFooters align=right 
												  colSpan=17>&nbsp;&nbsp;
													<input name=save type=submit value=Save onclick="setSave('saveGoodsissue');"/>&nbsp;&nbsp;
												</TH>
											</tr> 
<%
							} // end of if
										else	
										{
%>
											<tr>
												<Td  align=center 
												  colSpan=17>No Results Found
												</Td>
											</tr>
<%
										}
						}catch(Exception e){e.printStackTrace();}
%>
				</tbody>
			</table>
		</div>
		
<%
	}
%>
<!-- goods issue table end--></td>
</tr>
</tr>
<tr>
<td colspan="2"><!-- TransferPosting table Start-->
<%
	if(session.getAttribute("transactionspecification")!=null)
	if(session.getAttribute("transactionspecification").equals("Transfer Posting"))
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Transfer Posting"))
	{
%>
		<div style="height:175px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
			<table  style="border:solid;border-width:thin;" width="100%">
				<tr class="hder" >
					<th width="15" height="25">&nbsp;</th>
					<th width="88" align="center"><p>Material Description</p>	  </th>
					<th width="72" align="center"><p>Reservation Quantity</p>	  </th>
					<th width="70" align="center">Unit of Measure</th>
					<!--<th width="70" align="center">Material Group</th>-->
					<th width="69" align="center">Location</th>
					<th width="49" align="center">Store</th>
					<!--<th width="61" align="center">Vendor</th>-->
					<th width="131" align="center">Batch No. </th>
					<th width="75" align="center">Batch Qty</th>
					<th width="31" align="center">Destination Location</th>
					<th width="31" align="center">Destination Store</th>
					<th width="31" align="center">Destination Batch No.</th>
					 <th width="71" align="center">Transfer Quantity</th>
				   <!--<th width="64" align="center">Valuation Type</th>-->
				</tr>
				<tbody>
<%
						try {
								HttpSession session2=request.getSession(false);
								ArrayList al11=new ArrayList();
								if(session2.getAttribute("transpost")!=null) 
								{
									 al11=(ArrayList)session2.getAttribute("transpost");         
								}
								
								if(al11.size()>0 && al11!=null)
								{
									int i=1;
									Iterator it = al11.iterator();
									while(it.hasNext())
									{
										GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();
										
%>
										<tr class="odd">
											<td width="15" height="25">
												<input type="checkbox" name="transferline<%=i%>" id="transerline<%=i%>" />
											</td>
											<td width="88" align="center"><p><%=viVO1.getMaterialDesc()%></p>	 
											</td>
											<td width="72" align="center"><%=viVO1.getQuantityOrdered()%>
											</td>
											<td width="70" align="center"><%=viVO1.getUomdesc()%></td>
											<!--<td width="70" align="center"><%=viVO1.getMaterialGroupDesc()%></td>-->
											<td width="69" align="center">
													<input type='text' name='sourceLocation<%=i%>' id='sourceLocation<%=i%>' value="<%=viVO1.getLocation()%>" readonly  />
											</td>
											<td width="49" align="center">
												<input type='text' name='fromstore<%=i%>' id='fromstore<%=i%>' value="<%=viVO1.getStore()%>" readonly  />
											</td>
											<!--<td width="61" align="center"><%=viVO1.getVendor()%></td>-->
											<td width="31" align="center"><input type=text size="10" readonly id="batchissueNo<%=i%>" name="batchissueNo<%=i%>"  value="<%=viVO1.getBatchNo()%>"/></td>
											<td width="31" align="center"><input type=text size="10" readonly id="issuevaluationclass<%=i%>" name="issuevaluationclass<%=i%>"  value="<%=viVO1.getBatchQty()%>"/>
											</td>
											<td width="131" align="center">
												<input type='text' name='dLocation<%=i%>' id='dLocation<%=i%>' value="<%=viVO1.getRec_location()%>" readonly  />
											</td>
											<td width="75" align="center">
												<input type='text' name='recstoreid<%=i%>' id='recstoreid<%=i%>' value="<%= viVO1.getRec_store()%>" readonly  />
											</td>
											<td width="31" align="center"><input type=text size="10"  id="destbatchNo<%=i%>" name="destbatchNo<%=i%>"  value="<%=viVO1.getBatchNo()%>"/>
											</td>
											<td width="31" align="center"><input type=text size="10"   id="transquantity<%=i%>" name="transquantity<%=i%>"  value="<%=viVO1.getQuantityOrdered()%>"/>
											</td>
										 <!--<td>
												  <input type="text" name="valuationtype<%=i%>" id="valuationtype<%=i%>"  value=""/>
														</td>-->
										</tr>
<%
										i++;
									}
								}
							}catch(Exception e){e.printStackTrace();}
%>
								<tr>
									<TH class=tblFooters align=right 
										  colSpan=17>&nbsp;&nbsp;
											<input name=save type=submit value=Save onclick="setSave('saveTransferPost');"/>&nbsp;&nbsp;
									</TH>
								</tr>
				</tbody>
			</table>
<%
	}
%>
<!-- Transfer Posting table end-->
	
		 </div></td>
									</tr>
									</tr>
									<tr>
									<td colspan="2">
									
	<% if(session.getAttribute("transactionspecification")!=null)
	if(session.getAttribute("transactionspecification").equals("Transfer Posting"))
	if(request.getAttribute("transpostitemno")!=null)
	{
		try {
				HttpSession session3=request.getSession(false);
				ArrayList a22=new ArrayList();
				if(session3.getAttribute("transpost")!=null) {
				  a22=(ArrayList)session3.getAttribute("transpost");         
				}
				if(a22.size()>0 && a22!=null)
				{
					int i=1;
				   Iterator it2 = a22.iterator();
				   while(it2.hasNext())
				   {
					GoodsInventoryReceivedInputVO viVO12=( GoodsInventoryReceivedInputVO)it2.next();
					if(viVO12.getLineId()== Long.parseLong(request.getAttribute("transpostitemno").toString()))
					{
						System.out.println("lll-->"+request.getAttribute("transpostitemno").toString());
						
%>
						<table width="100%" style="border:solid;border-width:thin;">
							<tr align="left">
								<th height="27" colspan="3" align="left">Transfer Posting</th>
							</tr>
							<tr align="left">
								<th height="27" colspan="2" align="left">From</th>
								<th width="284" height="27" align="left">Destination</th>
								<input type="hidden" name="dispatch2" id="dispatch2" />
								<input type="hidden" name="transfetlineitemno" id="transfetlineitemno" value="<%=viVO12.getLineId()%>"/>
							 </tr>
								<tbody>
									<tr>
										<td height="26" align="right">Material</td>
										<td>
										  <input type="text" name="Material" id="Material" value="<%=viVO12.getMaterialDesc()%>" />
										</td>
										<td>
										  <input type="text" name="dmaterial" id="dmaterial" value="<%=viVO12.getMaterialDesc()%>" />
										</td>
									</tr>
									<tr>
										<td height="23" align="right">Location</td>
										<td>
											<input type="text" name="Location" readonly id="Location" value="<%=viVO12.getLocation()%>"/>
										</td>
										<td> 
											<input type="text" name="dLocation" id="dLocation" readonly value="<%=viVO12.getLocation()%>"/>
										</td>
									</tr>
									<tr>
										<td height="27" align="right">Store</td>
										<td>
										   <input type="text" name="Store" id="Store" value="<%=viVO12.getStore()%>"/>
										</td>
										<td>
											<select name="recstoreid" id="recstoreid">
										  <% 
												ArrayList al14=new ArrayList();
												if(session.getAttribute("transferStoreList")!=null)
												{																					
													al14=(ArrayList)session.getAttribute("transferStoreList");         
												} 
												if(al14.size()>0 && al14!=null)
												{
												   Iterator it3 = al14.iterator();
													while(it3.hasNext())
													{
														GoodsInventoryReceivedInputVO viVO14=(GoodsInventoryReceivedInputVO)it3.next(); 
										%>
												<option value="<%=viVO14.getStoreid()%>" <%  if(viVO14.getStoreid()==	viVO12.getRec_store_id()){out.println("selected");} %>><%=viVO14.getStore()%>
												</option> 
										  <% } }%>
										  </select>    
										</td>
									</tr>
									<tr>
										<td height="35" align="right">Batch</td>
										<td>
										  <input type="text" name="Batch" id="Batch" value="<%=viVO12.getBatchNo()%>"/>
										</td>
										<td>
											<input type="text" name="dbatch" id="dbatch" value="<%=viVO12.getBatchNo()%>"/>
										</td>
									</tr>
									<tr>
										<td height="35" align="right">Valuation Type</td>
										<td>
											<input type="text" name="valuationtype" id="valuationtype"  value="<%=viVO12.getBatchNo()%>"/>
										</td>
										<td>
											<input type="text" name="dvaluationtype" id="dvaluationtype" value="<%=viVO12.getBatchNo()%>"/>
										</td>
									</tr>
									<tr>
										<td width="158" height="35" align="right">Quantity</td>
										<td width="172">
											<input type="text" name="transquantity" id="transquantity"  value="<%=viVO12.getQuantityOrdered() %>"/>
										</td>
										<td>   </td>
									</tr>
									<tr>
									  <th height="48" 
									  colspan="3" align="right" class="tblFooters">&nbsp;&nbsp;&nbsp;&nbsp;
										<input name=save type=submit value=Save onclick="setSave('saveTransferPost');"/>&nbsp;&nbsp;
										<html:hidden property="dispatch" value=""/></th>
									</tr>
								</tbody>
							</table>
<%
					}
				}
			}
		}catch(Exception e){e.printStackTrace();}
	}
%>
<!-- goods received display--></td>
									</tr>
									</tr>
									<tr>
									<td colspan="2">
<% 
	if(session.getAttribute("gdsreceiveddisplay")!=null)
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Display"))
	{
%>
		<div style="height:150px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
			<table style="border:solid;border-width:thin;" width="100%">
				<tr>
					<td>
						<b>Movement Type:</b>
					</td>
					<td>
				<% 	if(session.getAttribute("movementTypeDesc")!=null)
					{
						out.println(session.getAttribute("movementTypeDesc").toString());
%>

<% 							} 	
%>
					</b>
					</td>
				</tr>
			</table>
				<table width="100%" style="border:solid;border-width:thin;">
					<tr class="hder">
						<th width="15" height="25">&nbsp;</th>
						<th width="88" align="center"><p>Material Description</p>	  </th>
						<th width="72" align="center"><p>Quantity Ordered</p>	  </th>
						<th width="70" align="center">Unit Of measure</th>
						<th width="70" align="center">Material Group</th>
						<th width="69" align="center">Location</th>
						<th width="49" align="center">Store</th>
						<th width="61" align="center">Vendor</th>
						<th width="131" align="center"><p>Stocking Unit Quantity</p>      </th>
						<th width="75" align="center">Qty Delivered</th>
						<!--<th width="71" align="center">Qty Received</th>-->
						<th width="31" align="center">Stock Type</th>
						<th width="31" align="center">Batch No.</th>
					   <!-- <th width="31" align="center">Valuation Type</th>-->
						<!--<th width="64" align="center">Profit Center</th>-->
					</tr>
						<tbody>
<%
							try {
									HttpSession session2=request.getSession(false);
									ArrayList al11=new ArrayList();
									if(session2.getAttribute("gdsreceiveddisplay")!=null) 
									{
										al11=(ArrayList)session2.getAttribute("gdsreceiveddisplay");         
									}
									
									if(al11.size()>0 && al11!=null)
									{
										int i=1;
										Iterator it = al11.iterator();
										while(it.hasNext())
										{
											GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();
%>
													 <tr >
														<td width="15" height="25" ></td>
														<td width="88" align="center"><%=viVO1.getMaterialDesc()%>	  </td>
														<td width="72" align="center"><%=viVO1.getQuantityOrdered()%>	  </td>
														<td width="70" align="center"><%=viVO1.getUomdesc()%></td>
														<td width="70" align="center"><%=viVO1.getMaterialGroupDesc()%></td>
														<td width="69" align="center"><%=viVO1.getLocation()%></td>
														<td width="49" align="center"><%=viVO1.getStore()%></td>
														<td width="61" align="center"><%=viVO1.getVendor()%></td>
														<td width="131" align="center"><%=viVO1.getQtyReceived()%></td>
														<td width="75" align="center"><%=viVO1.getQtyDelivered()%></td>
														<!--<td width="71" align="center"><%=viVO1.getQtyReceived()%></td>-->
														<td width="31" align="center"> <%=viVO1.getStocktypeDesc()%></td>
														<td width="31" align="center"><%=viVO1.getBatchNo()%></td>
													   <!-- <td width="31" align="center"><%=viVO1.getBatchNo()%>   </td>-->
													   <!-- <td width="64" align="center"><%=viVO1.getProfitCenterDesc()%>  </td>-->
													</tr>

<%
										}
									}
								}catch(Exception e){e.printStackTrace();}
%>
								<tr style="display:none">
									<TH class=tblFooters align=right 
									  colSpan=15>&nbsp;&nbsp;
										<input name=save type=submit value=Save onclick="setSave('saveGoodsReceive');"/>&nbsp;&nbsp;
									</TH>
								</tr>
								<tr>
									<TH class=tblFooters align=right 
									  colSpan=14>&nbsp;
									</TH>
								</tr>
						</tbody>
				</table>
		</div>
<%
	}
%>
<!--  goodsissue display --> </td>
									</tr>
									</tr>
									<tr>
									<td colspan="2"><%
	if(session.getAttribute("gdsissueddisplay")!=null)
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Display"))
	{
%>
		<div style="height:150px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
			<table style="border:solid;border-width:thin;" width="100%">
				<tr>
					<td>
					<b>Movement Type:</td>
					<td>
<% 									if(session.getAttribute("movementTypeDesc")!=null)
						{
									out.println(session.getAttribute("movementTypeDesc").toString());
%>
<% 									}			 %>

						</b>
					</td>
				</tr>
			</table>
				<table width="887" style="border:solid;border-width:thin;border-color:#66CCFF">
					<tr class="hder" >
						<th width="15" height="25">&nbsp;</th>
						<th width="88" align="center"><p>Material Description</p>	  </th>
						<th width="72" align="center"><p>Quantity Ordered</p>	  </th>
						<th width="70" align="center">Unit Of measure</th>
						<!--<th width="70" align="center">Material Group</th>-->
						<th width="69" align="center">Location</th>
						<th width="49" align="center">Store</th>
						<!--<th width="61" align="center">Vendor</th>-->
						<th width="131" align="center"><p>Stocking Unit Quantity</p>      </th>
						<th width="75" align="center">Qty Issued</th>
						<th width="71" align="center">No.of pack recived </th>
						<th width="31" align="center">Stock Type</th>
						<th width="31" align="center">Batch No.</th>
						<!--<th width="31" align="center">Valuation Type</th>-->
						<th width="64" align="center">Profit Center</th>
						<th width="64" align="center">Gl Account</th>
						<th width="64" align="center">Cost Center</th>
					</tr>
				<tbody>
<%
					try {
							HttpSession session2=request.getSession(false);
							ArrayList al11=new ArrayList();
							if(session2.getAttribute("gdsissueddisplay")!=null) {
									al11=(ArrayList)session2.getAttribute("gdsissueddisplay");         
							}
							if(al11.size()>0 && al11!=null)
							{
								int i=1;
								Iterator it = al11.iterator();
								while(it.hasNext())
								{
									GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();

%>
								 <tr >
									<td width="15" height="25" ></td>
									<td width="88" align="center"><p><%=viVO1.getMaterialDesc()%></p>	  </td>
									<td width="72" align="center"><%=viVO1.getQuantityOrdered()%>	  </td>
									<td width="70" align="center"><%=viVO1.getUomdesc()%></td>
									<!--<td width="70" align="center"><%=viVO1.getMaterialGroupDesc()%></td>-->
									<td width="69" align="center"><%=viVO1.getLocation()%></td>
									<td width="49" align="center"><%=viVO1.getStore()%></td>
									<!--<td width="61" align="center"><%=viVO1.getVendor()%></td>-->
									<td width="131" align="center"><%=viVO1.getQtyUoE()%></td>
									<td width="75" align="center"><%=viVO1.getQtyDelivered()%></td>
									<td width="71" align="center"><%=viVO1.getQtyReceived()%></td>
									<td width="31" align="center"><%=viVO1.getStocktypeDesc()%>
									</td>
									<td width="31" align="center"><%=viVO1.getBatchNo()%></td>
								  <!--  <td width="31" align="center"><%=viVO1.getBatchNo()%></td>-->
									<td width="64" align="center"><%=viVO1.getProfitCenterDesc()%>
									</td>
									 <td width="64" align="center"><%=viVO1.getGlaccoungdesc()%>
									 </td>
									<td width="64" align="center"><%=viVO1.getCostcenterdesc()%>
									</td>
								</tr>

<%
								}
							}
						}catch(Exception e){e.printStackTrace();}
%>
								<tr style="display:none">
									<TH class=tblFooters align=right 
									  colSpan=17>&nbsp;&nbsp;
										<input name=save type=submit value=Save onclick="setSave('saveGoodsissue');"/>&nbsp;&nbsp;
									</TH>
								</tr>
				</tbody>
			</table>
		</div>
<%
	}
%>
<!--  transferpost display --> </td>
									</tr>
									<tr>
									<td colspan="2"><%
	if(session.getAttribute("transpostdisplay")!=null)
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Display"))
	{
%>
		<div style="height:150px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
			<table style="border:solid;border-width:thin;" width="100%">
				<tr>
					<td>
						<b>Movement Type:</td>
					<td>
						<% if(session.getAttribute("movementTypeDesc")!=null)
						{
							out.println(session.getAttribute("movementTypeDesc").toString());
						%>

							<% } %>

						</b>
					</td>
				</tr>
			</table>
				<table width="887" style="border:solid;border-width:thin;">
					<tr class="hder">
						<th width="15" height="25">&nbsp;</th>
						<th width="88" align="center"><p>Material Description</p>	  </th>
						<th width="72" align="center"><p>Quantity Ordered</p>	  </th>
						<th width="70" align="center">Unit Of measure</th>
						<!--<th width="70" align="center">Material Group</th>-->
						<th width="69" align="center">Location</th>
						<th width="49" align="center">Store</th>
						<!--<th width="61" align="center">Vendor</th>-->
						<!--<th width="131" align="center"><p>Qty in UoE/SKU/ DeliveryNote</p>      </th>
						<th width="75" align="center">Qty Issued</th>
						<th width="71" align="center">Qty Received</th>
						<th width="31" align="center">Stock Type</th>-->
						<th width="31" align="center">Batch No.</th>
					 <!--   <th width="31" align="center">Valuation Type</th>
						<th width="64" align="center">Profit Center</th>
						<th width="64" align="center">Gl Account</th>
						<th width="64" align="center">Cost Center</th>-->
					</tr>
				<tbody>
<%
					try {
							HttpSession session2=request.getSession(false);
							ArrayList al11=new ArrayList();
							if(session2.getAttribute("transpostdisplay")!=null) 
							{
								al11=(ArrayList)session2.getAttribute("transpostdisplay");         
							}
							if(al11.size()>0 && al11!=null)
							{
								int i=1;
								Iterator it = al11.iterator();
								while(it.hasNext())
								{
									GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();
%>
										 <tr >																														<td width="15" height="25" ></td>
											<td width="88" align="center"><p><%=viVO1.getMaterialDesc()%></p>	  </td>
											<td width="72" align="center"><%=viVO1.getQtyDelivered()%>	  </td>
											<td width="70" align="center"><%=viVO1.getUomdesc()%></td>
											<!--<td width="70" align="center"><%=viVO1.getMaterialGroupDesc()%></td>-->
											<td width="69" align="center"><%=viVO1.getLocation()%></td>
											<td width="49" align="center"><%=viVO1.getStore()%></td>
											<!--<td width="61" align="center"><%=viVO1.getVendor()%></td>-->
										   <!-- <td width="131" align="center"><%=viVO1.getQtyUoE()%></td>
											<td width="75" align="center"><%=viVO1.getQtyDelivered()%></td>
											<td width="71" align="center"><%=viVO1.getQtyReceived()%></td>
											<td width="31" align="center"><%=viVO1.getStocktypeDesc()%>
											</td>
											<td width="31" align="center"><%=viVO1.getBatchNo()%></td>-->
											<td width="31" align="center"><%=viVO1.getBatchNo()%></td>
										</tr>

<%
								}
							}
						}catch(Exception e){e.printStackTrace();}
%>
										<tr style="display:none">
											<TH class=tblFooters align=right 
											  colSpan=17>&nbsp;&nbsp;
												<input name=save type=submit value=Save onclick="setSave('saveGoodsissue');"/>&nbsp;&nbsp;</TH>
										</tr>

					</tbody>
				</table>
		</div>
<%
	} %>
</td>
</tr>
<!--return delivery goods received display-->
<tr>
<td colspan="2">
<%		if(session.getAttribute("gdsreceiveddisplay")!=null)
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Return Delivery")){%>
		<div style="width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
			<table width="100%" style="border:solid;border-width:thin;">
				<tr class="hder" >
					<th width="15" height="25">&nbsp;</th>
					<th width="88" align="center"><p>Material Description</p></th>
					<th width="31" align="center">Batch No.</th>
					<th width="72" align="center"><p>Quantity Ordered</p></th>
					<th width="72" align="center"><p>Free Quantity</p></th>
					<th width="72" align="center"><p>Qty in Pack</p></th>
					<th width="70" align="center">Unit of Measure</th>
					<th width="70" align="center">Material Group</th>
					<!--<th width="69" align="center">Location</th>-->
					<th width="49" align="center">Store</th>
					<!--<th width="61" align="center">Vendor</th>-->
					<th width="131" align="center">Current Qty</th>
					<th width="131" align="center">Return Qty(In Packs)</th>
					<th width="75" align="center">Already Return Qty</th>
					<!--<th width="75" align="center">Qty Delivered</th>-->
					<th width="71" align="center">No.of Pack Recived </th>
					
				 <!--   <th width="31" align="center">Valuation Type</th>   -->
				</tr>
				<tbody>
			<%	try {
						HttpSession session2=request.getSession(false);
						ArrayList al11=null;
						if(session2.getAttribute("gdsreceiveddisplay")!=null) {
							al11=(ArrayList)session2.getAttribute("gdsreceiveddisplay");         
						}
						if(al11.size()>0 && al11!=null){
							int i=1;
							Iterator it = al11.iterator();
							while(it.hasNext()){
								GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();%>
								<script>
								document.getElementById('locat').value='<%=viVO1.getLocation()%>';
								document.getElementById('vendr').value='<%=viVO1.getVendor()%>';
								document.getElementById('deliveryno').value='<%=viVO1.getChallanNo()%>';
								</script>
								<%//String batQty = "util.getBatchQtyFromInventory(viVO1.getMaterialdocid(),viVO1.getMaterialId(),viVO1.getLocationid(),viVO1.getStoreid(),viVO1.getBatchNo(),viVO1.getStocktype())";%>
								<tr>
									<td width="15" height="25" ><input type='checkbox' id='returnreceived<%=i%>' name='returnreceived<%=i%>' checked="checked" /></td>
									<td width="88" align="center"><%=viVO1.getMaterialDesc()%></td>
									<td width="31" align="center"><%=viVO1.getBatchNo()%></td>
									<td width="72" align="center"><%=viVO1.getQuantityOrdered()%></td>
									<td width="72" align="center"><%=viVO1.getFreeQuantity()%></td>
									<td width="72" align="center"><%=viVO1.getPack()%></td>
									<td width="70" align="center"><%=viVO1.getUomdesc()%></td>
									<td width="70" align="center"><%=viVO1.getMaterialGroupDesc()%></td>
									<!--<td width="69" align="center"><%=viVO1.getLocation()%></td>-->
									<td width="49" align="center"><%=viVO1.getStore()%></td>
									<!--<td width="61" align="center"><%=viVO1.getVendor()%></td>-->
									<td width="70" align="center"><%=viVO1.getCurrentAvailStock()%></td>
									<td width="131" align="center">
										<input type='text' id='returnrec_qty<%=i%>' name='returnrec_qty<%=i%>' maxlength="10" size=8  class='numberOnly'  
											onblur="checkReturnQuantity(this.value,document.goodsinventory.qtyOrdered<%=i%>.value,document.goodsinventory.freeQty<%=i%>.value,document.goodsinventory.alreadyRetnQty<%=i%>.value,document.goodsinventory.pack<%=i%>.value,<%=i%>,<%=viVO1.getQtyReceived()%>,'<%=viVO1.getBatchNo()%>','<%=viVO1.getExpDate()%>','<%=viVO1.getMaterialId()%>','<%=viVO1.getCurrentAvailStock()%>','<%=viVO1.getQtyReceived()%>')"/>
										<!--<input type='hidden' id='test<%=i%>' name='test<%=i%>' value="<%=viVO1.getQtyReceived()-viVO1.getAlreadyReturnQty()%>"  />-->
										<input type='hidden' id='qtyOrdered<%=i%>' name='qtyOrdered<%=i%>' value="<%=viVO1.getQuantityOrdered()%>"/>
										<input type='hidden' id='freeQty<%=i%>' name='freeQty<%=i%>' value="<%=viVO1.getFreeQuantity()%>"/>
										<input type='hidden' id='alreadyRetnQty<%=i%>' name='alreadyRetnQty<%=i%>' value="<%=viVO1.getAlreadyReturnQty()%>"  />
										<input type='hidden' id='pack<%=i%>' name='pack<%=i%>' value="<%=viVO1.getPack()%>"/>
										<input type="hidden" id="rowLength" value="<%=al11.size()%>">
										
									</td>
									<td width="75" align="center"><%=viVO1.getAlreadyReturnQty()%></td>
									<!--<td width="75" align="center"><%=viVO1.getQtyDelivered()%></td>-->
									<td width="71" align="center"><%=viVO1.getQtyReceived()%></td>
									
								</tr>
								<script>
								const input<%=i%> = document.getElementById('returnrec_qty<%=i%>');

									input<%=i%>.oninput = (e) => {  
									const cursorPosition<%=i%> = input<%=i%>.selectionStart - 1;
									const hasInvalidCharacters<%=i%> = input<%=i%>.value.match(/[^0-9/]/);

									if (!hasInvalidCharacters<%=i%>) return;
  
									// Replace all non-digits:
									input<%=i%>.value = input<%=i%>.value.replace(/[^0-9/]/g, '');
  
									// Keep cursor position:
									input<%=i%>.setSelectionRange(cursorPosition<%=i%>, cursorPosition<%=i%>);
									};</script>
			                <%i++;
							}al11.clear();
						}
					}catch(Exception e){e.printStackTrace();}%>
					<tr>
						<TH class=tblFooters align=right colspan=16  >&nbsp;&nbsp;&nbsp;&nbsp;</TH>
					</tr>
				</tbody>
			</table>
		</div>
		<table width="100%" >
			<tbody>
				  <tr>
					<td width="50%" align='right'><b><span class='mandatory'>*</span>Reason For Return Delivery</b>
						</Td><td width="50%" align='left' ><textarea rows=3 cols=25 name='reason4return' id='reason4return' style="overflow:auto"></textarea>
						</td>
					</tr>
					<tr width=100%>
						<TH class=tblFooters align=right colspan='2' >&nbsp;&nbsp;
						<input name="saveReturn" id="saveReturn" type=button value=Save  onclick="if(checkreason()){console.log('checkreason true');setReturnDel('saveReturnDelivery');document.getElementById('save').disabled=true}else{console.log('checkreason false');document.getElementById('save').disabled=false;return false;}"/>&nbsp;&nbsp;
						</TH>
					</tr>
			</tbody>
		</table>
<%			}%>
</td>
</tr>
<!-- end of Return Delivery display -->
<tr>
<td colspan="2"><!--return delivery goods Issue display-->
<%
	if(session.getAttribute("gdsissueddisplay")!=null)
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Return Delivery"))
	{
%>
		<div style="height:150px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
			<table width="100%" >
				<tr class="hder" >
					<th width="15" height="25">&nbsp;</th>
					<th width="88" align="center"><p>Material Description</p>	  </th>
					<th width="72" align="center"><p>Reservation Quantity</p>	  </th>
					<th width="70" align="center">Unit of Measure</th>
					<!--<th width="70" align="center">Material Group</th>-->
					<th width="69" align="center">Location</th>
					<th width="49" align="center">Store</th>
					<!--<th width="61" align="center">Vendor</th>-->
					<th width="131" align="center"><p>Stocking Unit Quantity</p>      </th>
					<th width="75" align="center">Qty Issued</th>
					<th width="71" align="center">Total Quantity</th>
					<th width="31" align="center">Stock Type</th>
					<th width="31" align="center">Batch No.</th>
					<th width="31" align="center">Batch Qty</th>
					<!--<th width="64" align="center">Profit Center</th>-->
					<th width="64" align="center">G/L Account</th>
					<th width="64" align="center">Cost Center</th>
				</tr>
				<tbody>
<%
					try {
						  HttpSession session2=request.getSession(false);
						  ArrayList al11=new ArrayList();

							if(session2.getAttribute("gdsissueddisplay")!=null) {
								  al11=(ArrayList)session2.getAttribute("gdsissueddisplay");         
							}
							if(al11.size()>0 && al11!=null){
							   int i=1;
								   Iterator it = al11.iterator();
								   while(it.hasNext()){
									GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();
										   //viVO1.setLineId(i);
%>
															  
<%
										i++;
									}
								}
						}
						catch(Exception e){e.printStackTrace();}
%>
				</tbody>
			</table>
		</div>
		<table width="100%" >
			<tbody>
				  <tr>
					<td width="50%" align='right'><b>Reason For Return Delivery</b>
						</Td><td width="50%" align='left' ><textarea rows=3 cols=25 name='reason4return' id='reason4return' style="overflow:auto"></textarea>
						</td>
				</tr>
				<tr width=100%>
					<TH class=tblFooters align=right colspan='2' >&nbsp;&nbsp;
						<input name=save type=submit value=Save onclick="setSave('saveReturnDelivery');"/>&nbsp;&nbsp;</TH>
				</tr>
			</tbody>
		</table>
<%
	}
%>

<!-- end of Return Issue Delivery display --></td>
									</tr>
									<tr>
									<td colspan="2"><!-- goodsissue wrt other table start-->
<%
	if(session.getAttribute("transactionspecification")!=null)
	if(session.getAttribute("transactionspecification").equals("Goods IssueOthers"))
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Goods Issue"))
	{
%>
		<div style="height:175px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
			<table style="border:solid;border-width:thin;">
				<tr><td><b>
					Reference No</b></td>
					<td><input Type='text' name='deliveryno' id='deliveryno' size='10' maxlength='14' value="0"  />
					</td>
				</tr>
			</table>
			<table width="100%" name="gissueothertable" id='gissueothertable' style="border:solid;border-width:thin;">
				<tr>
					<th width="15" height="25">&nbsp;</th>
					<th width="88" align="center"><p>Material Description</p>	  </th>
					<!--<th width="72" align="center"><p>Quantity Ordered</p>	  </th>-->
					<th width="70" align="center">Unit of Measure</th>
					<!--<th width="70" align="center">Material Group</th>-->
					<th width="69" align="center">Location</th>
					<th width="49" align="center">Store</th>
					<!--<th width="61" align="center">Vendor</th>-->
					<th width="131" align="center"><p>Stocking Unit Quantity</p>      </th>
					<!--<th width="75" align="center">Qty Issued</th>
					<th width="71" align="center">No.of pack recived </th>-->
					<th width="31" align="center">Stock Type</th>
					<th width="31" align="center">Batch No.</th>
					<!--<th width="31" align="center">Valuation Type</th>
					<th width="64" align="center">Profit Center</th>
					<th width="64" align="center">Gl Account</th>
					<th width="64" align="center">Cost Center</th>-->
				</tr>
				<tbody  >
<%
					try {
							HttpSession session2=request.getSession(false);
					  
%>
							 <tr >
									<input type=hidden id="goodreceiveotherslen" name="goodreceiveotherslen" value="1"/>
									<input type=hidden id="gissueothertablelen" name=gissueothertablelen value="1"/>
									<td width="15" height="25">
										<input type='checkbox' id='ginoother1' name='ginoother1' checked ="true"/>
									</td>
									<td width="88" align="center">
										 <input type='hidden' id='materialid1' name='materialid1' size='11' />
										 
											<table>
												<tr>
													<td>
														<input type='text' id='materialname1' name='materialname1' size='11' readonly/>
													</td>
													<td> 
														<input type='button'  value="..."  onclick="getmaterial('1');" />
													</td>
												</tr>
											</table>
											<input type='hidden' name='materialDesc1' id='materialDesc1'/>  
									</td>
									<!--<td width="72" align="center"><input type='text'size=5 name='qtyordered' id='qtyordered'></input>	  </td>-->
									<td width="70" align="center" >
										<input type='text' id='uomdesc1' name='uomdesc1' size='11' readonly/>
									</td>
										<input type='hidden' id='matgrpdesc1' name='matgrpdesc1'/> 
										<input type='hidden' id='uomid1' name='uomid1'/>
									</td>
									<!--<td width="70" align="center" id='matgrpdesc' name='matgrpdesc'></td>-->
									<td width="69" align="center">
										<select name="locationidnew1" id="locationidnew1" onchange="getStores(this.value,'recotherstoreid1')">
											<!-- <option value="">Select</option> -->
<% 
											 ArrayList al1loc=new ArrayList();
											  if(session.getAttribute("InventoryLocationList")!=null)
											  {					
												al1loc=(ArrayList)session.getAttribute("InventoryLocationList");         
											   
											  } 
											  if(al1loc.size()>0 && al1loc!=null){
													Iterator it3 = al1loc.iterator();
													 while(it3.hasNext()){
														GoodsInventoryReceivedInputVO viVO14=(GoodsInventoryReceivedInputVO)it3.next(); 
%>
											  <option value="<%=viVO14.getLocationid()%>" ><%=viVO14.getLocation()%></option> 
											  <% 		}
													}		%>
										</select>
									</td>
									<td width="49" align="center">
										<select name="recotherstoreid1" id="recotherstoreid1" onchange="getStoreCheck3(document.getElementById('materialid1').value,1)">
											<option value="">Select</option>
										  </select>
									</td>
									<td width="75" align="center"><input type=text size="10" id="qtyDelivered1" name="qtyDelivered1" />
									</td>
									<td width="31" align="center">
										<select name="stockid1" id="stockid1">
										  <% 
											ArrayList a2=new ArrayList();
										  if(session.getAttribute("StockTypeList")!=null)
										  {																	
											a2=(ArrayList)session.getAttribute("StockTypeList");         
										  } 
										 
											if(a2.size()>0 && a2!=null){
											   Iterator it1 = a2.iterator();
													   while(it1.hasNext())
													   {
															GoodsInventoryReceivedInputVO viVO2=(GoodsInventoryReceivedInputVO)it1.next(); 
										  %>
										  <option value="<%=viVO2.getStocktype()%>" ><%=viVO2.getStocktypeDesc()%></option> 
										  <% 			} }%>
										  </select>
									</td>
									<td width="31" align="center"><input type=text size="10" id="batchNo1" class='input_field_medium validate[required]' name="batchNo1"  readonly />
									<input type="hidden"  id="materialDocumentID1" name="materialDocumentID1"  readonly />
									<input type="hidden" size="10" id="costcenter1" name="costcenter1" />
									<input type="hidden" size="10" id="costamount1" name="costamount1" />
									<input type="hidden" size="10" id="costprofit1" name="costprofit1" />
									</td>
									<td width="31" >
										<input type='button'  value="..."  onclick="getbatchnoIssue('1','materialid1','locationidnew1','recotherstoreid1');" />
									</td>
									
							</tr>

<%
						}
						catch(Exception e){e.printStackTrace();}
%>
						<tr>
							<TH class=tblFooters align=right 
							  colSpan=17>&nbsp;&nbsp;
								<input name=save type=submit value=Save onclick="setSave('saveGoodsissueOthers');"/>&nbsp;&nbsp;&nbsp;&nbsp;
								<input name=save type=button value=AddRow onclick="addRowToGIssue()"/>&nbsp;&nbsp;</TH>
						</tr>
				</tbody>
			</table>
		</div>
		<script>getStores(document.getElementById("locationidnew1").value,'recotherstoreid1');</script>
<%
	}
%>
	<!-- goods issue wrt other table end--></td>
									</tr>
									<tr>
									<td colspan="2"><!-- Transfer Posting wrt Other -->
<%
	
	if(session.getAttribute("transactionspecification")!=null)
	if(session.getAttribute("transactionspecification").equals("Transfer PostingOthers"))
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Transfer Posting"))
	{
		try {
			  HttpSession session3=request.getSession(false);
			  ArrayList a22=new ArrayList();
			 

%>
				<div style="height:175px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
					<table style="border:solid;border-width:thin;">
						<tr>
							<td><b>Reference No</b></td>
							<td>
								<input Type='text' name='deliveryno' id='deliveryno' size='10' maxlength='14' value="0"  />
							</td>
						</tr>
					</table>
					<table width="100%" style="border:solid;border-width:thin;" id='goodreceiveothers' name='goodreceiveothers'>
						<tr class="hder" >
							<th width="15" height="25">&nbsp;</th>
							<th width="112" align="center"><p>Material Description</p>	  </th>
							<!--<th width="72" align="center"><p>Quantity Ordered</p>	  </th>-->
							<th width="67" align="center">Unit Of measure</th>
							<th width="71" align="center">Material Group</th>
							<th width="69" align="center">From Location</th>
							<th width="53" align="center">From Store</th>
							<th width="53" align="center">From StockType</th>
							<th width="60" align="center">Vendor</th>
							<th width="110" align="center">Batch</th>
							<th width="76" align="center">Quantity</th>
							<th width="73" align="center">To Location</th>
							<th width="51" align="center">To Store</th>
							<th width="53" align="center">TO StockType</th>
							<!--<th width="31" align="center">Valuation Type</th>-->
						</tr>
					<tbody >
<%
							try {
							  HttpSession session2=request.getSession(false);
							  ArrayList al11=new ArrayList();
%>
									 <tr >
										<input type='hidden' id='transferotherlen' name='transferotherlen' value='1' />
											<td width="15" height="25">
												<input type="checkbox" id="grnoother1" name="grnoother1" checked ="true" />
											</td>
											<td  width="112" align="center">
												<table>
													<tr>
														<td>
															<input type='text' id='materialname1' name='materialname1' size='11' onblur="test(goodsinventory.materialid1.value,'1');" readonly/>
														</td>
														<td>
															<input type='button'  value="..."  onclick="getmaterial('1');" />
														</td>
													</tr>
												</table>
													<input type='hidden' id='materialid1' name='materialid1'  />
													<input type='hidden' id='fromLocationID' name='fromLocationID'  />
													<input type='hidden' id='fromStoreID' name='fromStoreID'  />
													<input type='hidden' name='materialDesc' id='materialDesc'/>  
											</td>
													<!--<td width="72" align="center"><input type='text'size=5 name='qtyordered' id='qtyordered'></input></td>-->
													<input type='hidden' name='uomid1' id='uomid1'/>  
													<td width="67" align="center" >
															<input type='text' id='uomdesc1' name='uomdesc1' size='11' readonly/>	
													</td>
													<td width="71" align="center" >
														<input type='text' id='matgrpdesc1' name='matgrpdesc1' size='11' readonly/>
														<input type='hidden' id='matgrpid1' name='matgrpid1' size='11' readonly/>
													</td>
													<td width="69" align="center">
														<select name="locationidnew1" id="locationidnew1" onchange="getStores(this.value,'recotherstoreid1')">
															<!-- <option value="" >select</option> -->
														  <% 
														 ArrayList al1loc=new ArrayList();
														  if(session.getAttribute("InventoryLocationList")!=null)
														  {																		
															al1loc=(ArrayList)session.getAttribute("InventoryLocationList");         
														  } 
														if(al1loc.size()>0 && al1loc!=null){
															Iterator it3 = al1loc.iterator();
															 while(it3.hasNext())
															 {
																	GoodsInventoryReceivedInputVO viVO14=(GoodsInventoryReceivedInputVO)it3.next(); 
														  %>
														  <option value="<%=viVO14.getLocationid()%>" ><%=viVO14.getLocation()%></option> 

													 <% 	} 
																}		%>
														</select>
													</td>
											<td width="53" align="center">
												<select name="recotherstoreid1" id="recotherstoreid1"  onchange="getStoreCheck4(document.getElementById('materialid1').value,1)">
													<option value="">select</option>
												</select>
											</td>
											<td width="53" align="center">
												<select name="Fromstockid1" id="Fromstockid1">
												  <% 
													ArrayList a2=new ArrayList();
												  if(session.getAttribute("StockTypeList")!=null)
												  {																		
													a2=(ArrayList)session.getAttribute("StockTypeList");         
												  } 
												  System.out.println("-->"+a2.size());
												   if(a2.size()>0 && a2!=null){
														Iterator it1 = a2.iterator();
														 while(it1.hasNext()){
																GoodsInventoryReceivedInputVO viVO2=(GoodsInventoryReceivedInputVO)it1.next(); 
												  %>
												  <option value="<%=viVO2.getStocktype()%>" ><%=viVO2.getStocktypeDesc()%></option> 
												  <% 		}
														}			%>
												  </select>
											</td>
											<td width="60" align="center">
												<select name="recvendorid1" id="recvendorid1">
												 <option value="">select</option>
												  <% 
												 ArrayList al1ven=new ArrayList();
												  if(session.getAttribute("InventoryVendorList")!=null)
												  {
													
													
													al1ven=(ArrayList)session.getAttribute("InventoryVendorList");         
												   
												  } 
											  
													if(al1ven.size()>0 && al1ven!=null){
														   
															   Iterator it3 = al1ven.iterator();
															   while(it3.hasNext()){
														 
																GoodsInventoryReceivedInputVO viVO14=(GoodsInventoryReceivedInputVO)it3.next(); 
												  %>
												  <option value="<%=viVO14.getVendorid()%>" ><%=viVO14.getVendor()%></option> 
												  <% } }%>
												  </select>
											</td>
											<td width="110" align="center">
											<table>
												<tr>
													<td>
														<input type=text size="10" id="batchno1" name="batchno1"  readonly />
													</td>
													<td>
														<input type='button'  value="..."  onclick="getbatchno('1','materialid1','locationidnew1', 'recotherstoreid1');"  />
													</td>
												</tr>
											</table>
											</td>
											<td width="76" align="center">
												<input type="hidden" id="batchQty1" name="batchQty1"/>
												<input type="hidden" id="materialDocumentID1" name="materialDocumentID1"/>
												<input type="hidden" size="10" id="costcenter1" name="costcenter1" />
												<input type="hidden" size="10" id="costamount1" name="costamount1" />
												<input type="hidden" size="10" id="costprofit1" name="costprofit1" />
												<input type=text size="10" id="qtyDelivered1" name="qtyDelivered1"  onblur="checkTransferPostingQty(this.value,'1')"/></td>
											<td width="73" align="center">
												<select name="tolocation1" id="tolocation1" onchange="getStores(this.value,'tostore1')">
													 <option value="" >select</option> 
												<% 
													ArrayList al1loc1=new ArrayList();
													if(session.getAttribute("InventoryLocationList")!=null)
													{
														al1loc1=(ArrayList)session.getAttribute("InventoryLocationList");         
													}
													if(al1loc1.size()>0 && al1loc1!=null)
													{
													   Iterator it31 = al1loc.iterator();
													   while(it31.hasNext())
													   {
															GoodsInventoryReceivedInputVO viVO14=(GoodsInventoryReceivedInputVO)it31.next(); 
										  %>
												<option value="<%=viVO14.getLocationid()%>" ><%=viVO14.getLocation()%></option> 

										  <% 			}
													}	%>
												</select>
													<!--<input name="qtyreceived2" type="text" id="qtyreceived2" size="10" readonly value=''/>-->
											</td>
										<td width="51" align="center">
												<select name="tostore1" id="tostore1" onchange="getStoreCheck5(document.getElementById('materialid1').value,1)">
												<option value="">select</option>
												</select>  
										</td>
										<td width="53" align="center">
												<select name="tostockid1" id="tostockid1">
										  <% 
									ArrayList a22q=new ArrayList();
										  if(session.getAttribute("StockTypeList")!=null)
										  {
											
											
											a22q=(ArrayList)session.getAttribute("StockTypeList");         
										   
										  } 
												  System.out.println("-->"+a22.size());
											if(a22q.size()>0 && a22q!=null){
												   
													   Iterator it11 = a22q.iterator();
													   while(it11.hasNext()){
													
														GoodsInventoryReceivedInputVO viVO22=(GoodsInventoryReceivedInputVO)it11.next(); 
										  %>
										  <option value="<%=viVO22.getStocktype()%>" ><%=viVO22.getStocktypeDesc()%></option> 
										  <% } }%>
										  </select>
										</td>
									   
									   <!-- <td width="31" align="center"><input type=text size="10" id="valuationclass" name="valuationclass"/>
									 
										
										</td>-->
										
									</tr>

<%
							}
							catch(Exception e){e.printStackTrace();}
%>
									<tr>
										<TH class="tblFooters" align="right" 
										  colSpan="15"><input name="save" type="button" value="AddRow" onclick="addRowToTransfer()"/>&nbsp;&nbsp;&nbsp;&nbsp;
											<input name="save" type="button" value="Save" onclick="checkTransfer('saveTransferPostOther'); "/>&nbsp;&nbsp;</TH>
									</tr>
					</tbody>
				</table>
			</div>
<%
		}catch(Exception e){e.printStackTrace();} %>
		<script> getStores(document.getElementById("locationidnew1").value,'recotherstoreid1');</script> 
<%				}
%></td>
									</tr>
									<tr>
									<td colspan="2"><!--Callellation goods received display-->
<%
	if(session.getAttribute("gdsreceiveddisplay")!=null)
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Cancellation"))
	{
%>
		<div style="width:100%;border:solid;border-width:thin;border-color:#99B8CA">
		<div style="height:150px;width:100%;overflow:auto; ">
		<table width="100%" style="border:solid;border-width:thin;">
			<tr class="hder" >
				<th width="15" height="25">&nbsp;</th>
				<th width="88" align="center"><p>Material Description</p>	  </th>
				<th width="72" align="center"><p>Quantity Ordered</p>	  </th>
				<th width="70" align="center">Unit of Measure</th>
				<th width="70" align="center">Material Group</th>
				<th width="69" align="center">Location</th>
				<th width="49" align="center">Store</th>
				<th width="61" align="center">Vendor</th>
				<!--<th width="131" align="center">Return Qty </th>-->
				<th width="75" align="center">Qty Delivered</th>
				<th width="71" align="center">No.of Pack Recived </th>
				<th width="31" align="center">Stock Type</th>
				<th width="31" align="center">Batch No.</th>
			<!--    <th width="31" align="center">Valuation Type</th>   -->
				<th width="64" align="center">Profit Center</th>
			</tr>
			<tbody>
<%
		try {
				HttpSession session2=request.getSession(false);
				ArrayList al11=new ArrayList();
				if(session2.getAttribute("gdsreceiveddisplay")!=null) {
					al11=(ArrayList)session2.getAttribute("gdsreceiveddisplay");         
				}
				System.out.println("size"+al11.size());
				if(al11.size()>0 && al11!=null){
					int i=1;
				   Iterator it = al11.iterator();
				   while(it.hasNext())
					{
						GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();
%>
						 <tr >
							<td width="15" height="25" ><input type='checkbox' id='returnreceived<%=i%>' name='returnreceived<%=i%>' checked="checked" /> </td>
							<td width="88" align="center"><%=viVO1.getMaterialDesc()%>	  </td>
							<td width="72" align="center"><%=viVO1.getQuantityOrdered()%>	  </td>
							<td width="70" align="center"><%=viVO1.getUomdesc()%></td>
							<td width="70" align="center"><%=viVO1.getMaterialGroupDesc()%></td>
							<td width="69" align="center"><%=viVO1.getLocation()%></td>
							<td width="49" align="center"><%=viVO1.getStore()%></td>
							<td width="61" align="center"><%=viVO1.getVendor()%></td>
						   <!-- <td width="131" align="center"><input type='text' id='returnrec_qty<%=i%>' name='returnrec_qty<%=i%>' maxlength="10" size=8  /></td>-->
							<td width="75" align="center"><%=viVO1.getQtyDelivered()%></td>
							<td width="71" align="center"><%=viVO1.getQtyReceived()%></td>
							<td width="31" align="center"> <%=viVO1.getStocktypeDesc()%></td>
							<td width="31" align="center"><%=viVO1.getBatchNo()%></td>
						<!--    <td width="31" align="center"><%=viVO1.getBatchNo()%>   </td>	-->
							<td width="64" align="center"><%=viVO1.getProfitCenterDesc()%>  </td>
						</tr>

<%
					i++;
					}
				}
			}catch(Exception e){e.printStackTrace();}
%>
					  <tr>
						<TH class=tblFooters align=right colspan=16 
						  >&nbsp;&nbsp;
							&nbsp;&nbsp;
						</TH>
					</tr>
		</tbody>
	</table>
</div>
<table width="100%" >
	<tbody>
		  <tr>
			<td width="50%" align='right'><b>Reason For Cancellation</b>
				</Td><td width="50%" align='left' ><textarea rows=3 cols=25 name='reason4return' id='reason4return' style="overflow:auto"></textarea>
				</td>
		</tr>
		<tr width=100%>
			<TH class=tblFooters align=right colspan='2' >&nbsp;&nbsp;
				<input name=save type=submit value=Save onclick="setSave('saveCancellation');"/>&nbsp;&nbsp;</TH>
		</tr>
	</tbody>
</table>
</div>
<%
	}
%>
		<!-- end of Return Delivery display --></td>
									</tr>
									<tr>
									<td colspan="2"><!--Callellation goods issue display-->
<%
	System.out.println("sssfs"+session.getAttribute("transactionitem"));
	if(session.getAttribute("gdsissueddisplay")!=null)
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Cancellation"))
	{
%>
		<div style="width:100%;border:solid;border-width:thin;border-color:#99B8CA">
		<div style="height:150px;width:100%;overflow:auto; ">
			<table width="100%" style="border:solid;border-width:thin;">
				<tr class="hder">
					<th width="15" height="25">&nbsp;</th>
					<th width="88" align="center"><p>Material Description</p>	  </th>
					<th width="72" align="center"><p>Reservation Quantity</p>	  </th>
					<th width="70" align="center">Unit of Measure</th>
					<!--<th width="70" align="center">Material Group</th>-->
					<th width="69" align="center">Location</th>
					<th width="49" align="center">Store</th>
					<!--<th width="61" align="center">Vendor</th>-->
					<th width="131" align="center"><p>Stocking Unit Quantity</p>  </th>
					<th width="75" align="center">Qty Issued</th>
					<th width="71" align="center">Total Quantity</th>
					<th width="31" align="center">Stock Type</th>
					<th width="31" align="center">Batch No.</th>
					<!--<th width="31" align="center">Batch Qty</th>-->
					<!--<th width="64" align="center">Profit Center</th>-->
					<th width="64" align="center">G/L Account</th>
					<th width="64" align="center">Cost Center</th>
				</tr>
				<tbody>
<%
					try {
					  HttpSession session2=request.getSession(false);
					  ArrayList al11=new ArrayList();

						   if(session2.getAttribute("gdsissueddisplay")!=null) {
							  al11=(ArrayList)session2.getAttribute("gdsissueddisplay");         
						   
							   }
					  
							if(al11.size()>0 && al11!=null){
									int i=1;
							   Iterator it = al11.iterator();
							   while(it.hasNext()){
								GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();
									   //viVO1.setLineId(i);
%>
										 <tr >
											<td width="15" height="25"><input type="checkbox" name="lineissueCan<%=i%>" id="lineissueCan<%=i%>" checked="checked"/></td>
											<td width="88" align="center"><p><%=viVO1.getMaterialDesc()%></p>	  </td>
											<td width="72" align="center"><%=viVO1.getQuantityOrdered()%>	  </td>
											<td width="70" align="center"><%=viVO1.getUomdesc()%></td>
											<!--<td width="70" align="center"><%=viVO1.getMaterialGroupDesc()%></td>-->
											<td width="69" align="center"><%=viVO1.getLocation()%></td>
											<td width="49" align="center"><%=viVO1.getStore()%></td>
											<!--<td width="61" align="center"><%=viVO1.getVendor()%></td>-->
											<td width="131" align="center"><%= viVO1.getQtyDelivered()%></td>
											<td width="75" align="center"><%= viVO1.getQtyDelivered()%></td>
											<td width="71" align="center"><%=viVO1.getQtyReceived()%>
											  </td>
											<td width="31" align="center"><%=viVO1.getStocktypeDesc()%>
											</td>
											<td width="31" align="center"><%=viVO1.getBatchNo()%></td>
											<!--<td width="31" align="center"><input type=text size="10" readonly id="issuevaluationclass<%=i%>" name="issuevaluationclass<%=i%>"  value="<%=viVO1.getBatchQty()%>"/>
											
											
											</td>-->
										  <!--  <td width="64" align="center">
											
											 </td>-->
											 <td width="64" align="center"><%=viVO1.getGlaccoungdesc()%>
											  </td>
											  <td width="64" align="center"><%=viVO1.getCostcenterdesc()%>
											</td>
										</tr>

<%
									i++;
								}
							}
						}catch(Exception e){e.printStackTrace();}
%>

				</tbody>
			</table>
		</div>
		<table width="100%" >
			<tbody>
				<tr >
					<td width="50%" align='right'><b>Reason For Cancellation</b>
					</Td>
					<td width="50%" align='left' >
						<textarea rows=3 cols=25 name='reason4return' id='reason4return' style="overflow:auto"></textarea>
					</td>
				</tr>
				<tr width=100%>
					<TH class=tblFooters align=right colspan='2' >&nbsp;&nbsp;
						<input name=save type=submit value=Save onclick="setSave('saveCancellation');"/>&nbsp;&nbsp;</TH>
				</tr>
			</tbody>
		</table>  
	</div>
<%
	}
%>
<!-- end of cancellation issue display --></td>
									</tr>
									<tr>
									<td colspan="2"><!--Callellation Transferpost display-->
<%

	if(session.getAttribute("transpostdisplay")!=null)
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Cancellation"))
	{
%>
		<div style="width:100%;border:solid;border-width:thin;border-color:#99B8CA">
		<div style="height:150px;width:100%;overflow:auto;" >
		<table  style="border:solid;border-width:thin;" width="100%">
			<tr class="hder" >
				<th width="15" height="25">&nbsp;</th>
				<th width="88" align="center"><p>Material Description</p>	  </th>
				<!--<th width="72" align="center"><p>Reservation Quantity</p>	  </th>-->
				<th width="70" align="center">Unit of Measure</th>
				<!--<th width="70" align="center">Material Group</th>-->
				<th width="69" align="center">Location</th>
				<th width="49" align="center">Store</th>
				<!--<th width="61" align="center">Vendor</th>-->
				<th width="131" align="center">Batch No.      </th>
				<!--<th width="75" align="center">Batch Qty</th>-->
				<th width="31" align="center">Destination Location</th>
				<th width="31" align="center">Destination Store</th>
				<th width="31" align="center">Destination Batch No.</th>
				 <th width="71" align="center">Transfer Quantity</th>
			  <!-- <th width="64" align="center">Valuation Type</th>-->
			</tr>
				<tbody>
<%
					try {
							HttpSession session2=request.getSession(false);
							ArrayList al11=new ArrayList();
							if(session2.getAttribute("transpostdisplay")!=null) {
							  al11=(ArrayList)session2.getAttribute("transpostdisplay");         
							}
							System.out.println("size"+al11.size());
							if(al11.size()>0 && al11!=null){
								int i=1;
								Iterator it = al11.iterator();
								while(it.hasNext())
								{
									GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();
								
%>
										<tr class="odd">
											<td width="15" height="25"><input type="checkbox" name="transferline<%=i%>" id="transerline<%=i%>" checked="checked" /></td>
											<td width="88" align="center"><p><%=viVO1.getMaterialDesc()%></p>	  </td>
											<!--<td width="72" align="center"><%=viVO1.getQuantityOrdered()%>	  </td>-->
											<td width="70" align="center"><%=viVO1.getUomdesc()%></td>
											<!--<td width="70" align="center"><%=viVO1.getMaterialGroupDesc()%></td>-->
											<td width="69" align="center"><%=viVO1.getLocation()%>
											
											 
											</td>
											<td width="49" align="center"><%=viVO1.getStore()%>
											
											</td>
											<!--<td width="61" align="center"><%=viVO1.getVendor()%></td>-->
											<td width="31" align="center"><%=viVO1.getBatchNo()%></td>

											
											
										
											<!--<td width="31" align="center"><%=viVO1.getBatchQty()%>   </td>-->
											<td width="131" align="center"><%=viVO1.getRec_location()%>
												</td>
											<td width="75" align="center"><%= viVO1.getRec_store()%>
											</td>
											<td width="75" align="center"><%=viVO1.getBatchNo()%>
											</td>
											 <td width="31" align="center"><%=viVO1.getQtyDelivered()%></td>
											<!--<td width="31" align="center"><%=viVO1.getBatchQty()%>
											 </td>-->
										 <!--<td><%=viVO1.getBatchQty()%>        </td>-->
										</tr>
<%
										i++;
								}
							}
						}catch(Exception e){e.printStackTrace();}
%>
				</tbody>
			</table>
		</div>
		 <table width="100%" valign='top' >
			<tbody>
			  <tr >
				<td width="50%" align='right'><b>Reason For Cancellation</b>
					</Td><td width="50%" align='left' ><textarea rows=3 cols=25 name='reason4return' id='reason4return' style="overflow:auto"></textarea>
				</td>
				</tr>
				<tr width=100%>
					<TH class=tblFooters align=right colspan='2' >&nbsp;&nbsp;
						<input name=save type=submit value=Save onclick="setSave('saveCancellation');"/>&nbsp;&nbsp;</TH>
				</tr>
			</tbody>
		</table>  
	</div>
<%}%>
</td>
</tr>	
<input type='hidden' id='balQuantity' name='balQuantity' value=""/>	
<!--GRN Approval start-->
					<tr>
					<td colspan="2">
					<%	if(request.getAttribute("gdrv")!=null && request.getAttribute("gdrv").equals("Goods Approval")){%>
							<div style="height:1500px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
								<table width="100%" style=" height:375px;border:solid;border-width:thin;" id="grnTableLength" name="grnTableLength" >
									<tr class="hder">
										<th width="15" height="25">&nbsp;</th>
										<th width="88" align="center"><p>Material Desc</p>	  </th>
										<th width="70" align="center">UOM</th>
										<th width="70" align="center">Material Group</th>
										<th width="70" align="center">HSN CODE</th>
										<th width="69" align="center">Location</th>
										<th width="49" align="center">Store</th>
										<th width="131" align="center" style="display:none"><p>Stocking Unit Quantity</p>      </th>
										<th width="50" align="center">PO Due Qty</th>
										<th width="50" align="center">Qty Received </th>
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
										<th width="31" align="center">Date Of Production</th>
									    <th width="76" align="center">Discount in %</th>
										<th width="76" align="center">Discount Amt.</th>
				                           <th width="76" align="center">CGST(%)</th>
				                       <th width="76" align="center">CGST Amt</th>
				                       <th width="76" align="center">SGST(%)</th>
				                     <th width="76" align="center">SGST Amt</th>
				                            <th width="76" align="center">IGST(%)</th>
				                          <th width="76" align="center">IGST Amt</th>
				 					</tr>
									<tbody>
								<%	try {
										HttpSession session2=request.getSession(false);
										ArrayList al11=new ArrayList();
										if(session2.getAttribute("grnApproval")!=null){
											al11=(ArrayList)session2.getAttribute("grnApproval");         
										}
										if(al11!=null && al11.size()>0){
											int i=1;															
											Iterator it = al11.iterator();
											while(it.hasNext()){
												GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();
//System.out.println("5459888888888888888888888888888"+viVO1.getModeOfPayment());
%>														
<script>$('#paymentMode').val("<%=viVO1.getModeOfPayment()%>")</script>												
												<tr>
													<input type='hidden' id='goodreceiveotherslen' name='goodreceiveotherslen' value="0"/>
													<td width="15" height="25"><input type="checkbox" name="lineNo<%=viVO1.getLineId()%>" id="lineNo<%=viVO1.getLineId()%>" checked ="true" onchange="getCalculation(<%=viVO1.getLineId()%>)" style="display:none"/></td>
													<td style="display:none;">
														<input type="hidden"	id="itr<%=viVO1.getLineId()%>"	name="itr<%=viVO1.getLineId()%>" value="<%=viVO1.getLineId()%>" style="display:none;"/>
													</td>
													<td width="88" align="center"><p id="matdesc<%=viVO1.getLineId()%>"><%=viVO1.getMaterialDesc()%></p>	  </td>
													<td style="display:none;">
														<input type="hidden"	id="matdesc<%=viVO1.getLineId()%>"	name="matdesc<%=viVO1.getLineId()%>" value="<%=viVO1.getPurchasePrice()%>" style="display:none;"/>
													</td>
													<td width="70" align="center"><%=viVO1.getUomdesc()%></td>
													<td style="display:none;">
														<input type="hidden"	id="uom<%=viVO1.getLineId()%>"	name="uom<%=viVO1.getLineId()%>" value="<%=viVO1.getUom()%>" style="display:none;"/>
													</td>
													<td width="70" align="center"><%=viVO1.getMaterialGroupDesc()%></td>
													<td style="display:none;">
														<input type="hidden"	id="materialGroup<%=viVO1.getLineId()%>"	name="materialGroup<%=viVO1.getLineId()%>" value="<%=viVO1.getMaterialGroup()%>" style="display:none;"/>
													</td>
													<td width="70" align="center"><%=viVO1.getHsnCode()%></td>
									    <td style="display:none;">
										    <input type="hidden"	id="HsnCode<%=viVO1.getLineId()%>"	name="HsnCode<%=viVO1.getLineId()%>" value="<%=viVO1.getHsnCode()%>" style="display:none;"/>
								        	</td>
													<td width="69" align="center"><%=viVO1.getLocation()%></td>
													<td style="display:none;">
														<input type="hidden"	id="locationid<%=viVO1.getLineId()%>"	name="locationid<%=viVO1.getLineId()%>" value="<%=viVO1.getLocationid()%>" style="display:none;"/>
													</td>
													<td width="49" align="center"><%=viVO1.getStore()%></td>
													<td style="display:none;">
														<input type="hidden"	id="storeId<%=viVO1.getLineId()%>"	name="storeId<%=viVO1.getLineId()%>" value="<%=viVO1.getStoreid()%>" style="display:none;"/>
													</td>
													<td style="display:none" width="61" align="center"><%=viVO1.getVendor()%></td>
												    <td style="display:none;">
														<input type="hidden"	id="vendorId<%=viVO1.getLineId()%>"	name="vendorId<%=viVO1.getLineId()%>" value="<%=viVO1.getVendorid()%>" style="display:none;"/>
													</td>
												<%	double remqty=0.00;
													remqty=viVO1.getQuantityOrdered();%>	
													<td width="131" align="center" style="display:none">
														<input type=text  size="8" id="<%=viVO1.getLineId()%>" name="qtyUoE<%=viVO1.getLineId()%>" value="0" />
													</td>
													<td width="50" align="center">
														<input type="text" readOnly size="8" id="qtyDelivered<%=viVO1.getLineId()%>" size="8" maxlength="8" name="qtyDelivered<%=viVO1.getLineId()%>" value="<%=remqty%>"/>
													</td>
													<td width="50" align="center">
														<label>
															<input name="qtyreceived<%=viVO1.getLineId()%>" type="text" id="qtyreceived<%=viVO1.getLineId()%>" size="8" value="<%=viVO1.getQtyReceived()%>" onblur="getTotQty(<%=viVO1.getLineId()%>);checkqty(this.value,<%=viVO1.getQuantityOrdered()%>,this.id,0);changeAmtBasedOnRecvQty(this.value,<%=viVO1.getQuantityOrdered()%>,<%=viVO1.getDiscountAmt()%>,<%=viVO1.getLineId()%>,<%=viVO1.getSgstamount()%>,<%=viVO1.getCgstamount()%>,<%=viVO1.getIgstamount()%>);"/>
															
														</label>
													</td>
													<td width="40" align="center">
														<label>
															<input name="freeQuantity<%=viVO1.getLineId()%>" type="text" id="freeQuantity<%=viVO1.getLineId()%>" size="8" value="<%=viVO1.getFreeQty()%>" onblur="getTotQty(<%=viVO1.getLineId()%>)"    />
														</label>
													</td>
													<td width="50" align="center">
														<label>
															<input name="pack<%=viVO1.getLineId()%>" class='validate[required]' type="text" id="pack<%=viVO1.getLineId()%>" value="<%=viVO1.getPack()%>"  onblur="getTotQty(<%=viVO1.getLineId()%>)"/>
														</label>
													</td>
													<td width="71" align="center">
														<label>
															<input name="totQtyWithFreeQty<%=viVO1.getLineId()%>" readOnly type="text" size="8" maxlength="8"  id="totQtyWithFreeQty<%=viVO1.getLineId()%>" value="<%=viVO1.getTotalQtyRec()%>"/>
														</label>
													</td>
													<td>
													<%if(viVO1.getPurcRate()!=null){%>
														<input type="text" readonly	id="purcRate<%=viVO1.getLineId()%>"	name="purcRate<%=viVO1.getLineId()%>" value="<%=df.format(viVO1.getPurcRate())%>"/>
													<%}else{%>
														<input type="text" readonly id="purcRate<%=viVO1.getLineId()%>"	name="purcRate<%=viVO1.getLineId()%>" value="0"/>
													<%}%>
													</td>
													<td width="71" align="center">
														<label>

															<!--<input name="rate<%=viVO1.getLineId()%>" type="text"size="5" maxlength="8" class="input_field_medium validate[required]"  id="rate<%=viVO1.getLineId()%>" value="<%=viVO1.getSaleRate()%>" class="this.value.replace(/[^1-9,.0]/, '')" " onkeyup="this.value = this.value.replace(/[^1-9,.0]/, '')" onblur="totMrpRate(this.value,<%=viVO1.getLineId()%>)"/> -->	
														<input name="rate<%=viVO1.getLineId()%>" class='validate[required]' type="text"size="5" maxlength="8"  id="rate<%=viVO1.getLineId()%>" value="<%=viVO1.getSaleRate()%>" class="this.value.replace(/[^1-9,.0]/, '')" " onkeyup="this.value = this.value.replace(/[^1-9,.0]/, '')" onblur="totMrpRate(this.value,<%=viVO1.getLineId()%>);checkSalePrice(this.value,<%=viVO1.getLineId()%>);"/>
													</label>
													</td>
													<% if(viVO1.getPoAmount()!=null){%>
														<td width="50" size="8" maxlength="8" align="center"><input type="text" readOnly id="poAmount<%=viVO1.getLineId()%>" name="poAmount<%=viVO1.getLineId()%>" value="<%=Math.round(viVO1.getPoAmount())%>"/></td>
													<%} else { %>
														<td width="50" align="center"><input type="text" readOnly id="poAmount<%=viVO1.getLineId()%>" name="poAmount<%=viVO1.getLineId()%>" value="0"/></td>
													<%}%>
													<td width="71" align="center">
														<input type="text" size="8" readonly id="qtyPrice<%=viVO1.getLineId()%>" name="qtyPrice<%=viVO1.getLineId()%>" class="this.value.replace(/[^1-9,.0]/, '')" <%if(viVO1.getQtyReceived()!=null && viVO1.getSaleRate()!=null){%> value='<%=viVO1.getQtyReceived()*viVO1.getSaleRate()%>' <%}%> />
													</td>
													<td width="76" align="center">
														<input type="text" style="width:85px" readonly id="mrp<%=viVO1.getLineId()%>" name="mrp<%=viVO1.getLineId()%>" class='input_field_medium validate[required]' value='<%=viVO1.getSaleMrp()%>'/>
													</td>
													<td style="display:none" width="31" align="center">
														<select name="stockid<%=viVO1.getLineId()%>" id="stockid<%=viVO1.getLineId()%>">
														<% 	ArrayList a2=new ArrayList();
															if(session.getAttribute("StockTypeList")!=null){
																a2=(ArrayList)session.getAttribute("StockTypeList");         
															} 
															if(a2.size()>0 && a2!=null){
																Iterator it1 = a2.iterator();
																while(it1.hasNext()){
																	GoodsInventoryReceivedInputVO viVO2=(GoodsInventoryReceivedInputVO)it1.next();%>
																	<option value="<%=viVO2.getStocktype()%>" ><%=viVO2.getStocktypeDesc()%></option> 
														<%		}
															}%>
														</select>
													</td>
													<td> 
														<input name="expirydate<%=viVO1.getLineId()%>" class=" term input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" type="text" id="expirydate<%=viVO1.getLineId()%>" style="width:85px" value="<%=sdfdate.format(viVO1.getGrnExpireDate())%>" />
													</td>
													<td width="31" align="center" Style="display:none" id="selfexp2<%=viVO1.getLineId()%>">
														<input type=text size="10" value="" readonly name="selfexp2value<%=viVO1.getLineId()%>" id="selfexp2value<%=viVO1.getLineId()%>"  />
													</td>
													<td width="31" align="center">
														<input type="text" style="width:85px" maxlength='30' id="batchNo<%=viVO1.getLineId()%>"  class="input_field_medium validate[required]" name="batchNo<%=viVO1.getLineId()%>" value='<%=viVO1.getBatchNo()%>'  />
													</td>
													<td> 
														<input name="dateofpro<%=viVO1.getLineId()%>"  class=" term input_field_medium validate[required,custom[custdate],past[now]]text-input datepicker" type="text" id="dateofpro<%=viVO1.getLineId()%>" style="width:85px" value="<%=sdfdate.format(viVO1.getDateOfProduction())%>" />	
													</td>
												   	<input type="hidden" size="10" readonly id="profitcenter<%=viVO1.getLineId()%>" name="profitcenter<%=viVO1.getLineId()%>"  value='<%=viVO1.getProfitCenterDesc()%>'  />
												<%	if(viVO1.getDiscountPercentage()!=null){%>
														<td width="64" align="center">
															<input type="text" size="8" id="dicountPercentage<%=viVO1.getLineId()%>" name="dicountPercentage<%=viVO1.getLineId()%>" readOnly="true"  value='<%=viVO1.getDiscountPercentage()%>' />
														</td>
												<%	}else{%>
														<td width="64" align="center">
															<input type="text" size="8" id="dicountPercentage<%=viVO1.getLineId()%>" name="dicountPercentage<%=viVO1.getLineId()%>" readOnly="true"  value="0.00" />
														</td>
												<%	}if(viVO1.getDiscountAmt()!=null){%>
														<td width="64" align="center">
															<input type=text size="10" id="discount<%=viVO1.getLineId()%>" name="discount<%=viVO1.getLineId()%>" readOnly="true"  value='<%=viVO1.getDiscountAmt()%>' />
														</td>
												<%	}else{%>
														<td width="64" align="center">
															<input type=text size="10" id="discount<%=viVO1.getLineId()%>" name="discount<%=viVO1.getLineId()%>" readOnly="true"  value="0.00" />
														</td>
											 
												 <% }if(viVO1.getCgstpercentage()!=null){%>
									<td width="64" align="center">
									<input type=text size="10" id="Cgstpercentage<%=viVO1.getLineId()%>" name="Cgstpercentage<%=viVO1.getLineId()%>"  readOnly="true" value='<%=viVO1.getCgstpercentage()%>' />
									
								</td>
								<td style="display:none;">
								<input type=hidden size="10" id="cgstid<%=viVO1.getLineId()%>" name="cgstid<%=viVO1.getLineId()%>"  display='none' readOnly="true" value='<%=viVO1.getCgstid()%>' />
								</td>
						<%	}else{%>
								<td width="64" align="center">
									<input type=text size="10" id="Cgstpercentage<%=viVO1.getLineId()%>" name="Cgstpercentage<%=viVO1.getLineId()%>"  readOnly="true" value="" />
								</td>
						 <%	}if(viVO1.getCgstamount()!=null){%>
							<td width="64" align="center">
							<input type=text size="10" id="Cgstamount<%=viVO1.getLineId()%>" name="Cgstamount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getCgstamount())%>'/>
							<input type=hidden size="10" id="origCgstprice<%=viVO1.getLineId()%>" name="Cgstamount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getCgstamount())%>'/>
						</td>
				 <%}else{%>
						<td width="64" align="center">
							<input type=text size="10" id="Cgstamount<%=viVO1.getLineId()%>" name="Cgstamount<%=viVO1.getLineId()%>"  readOnly="true" value="" />
						</td>
				 <%}if(viVO1.getSgstpercentage()!=null){%>
					<td width="64" align="center">
					<input type=text size="10" id="Sgstpercentage<%=viVO1.getLineId()%>" name=" Sgstpercentage<%=viVO1.getLineId()%>"  readOnly="true" value='<%=viVO1.getSgstpercentage()%>' />
					
				</td>
				<td style="display:none;">
				<input type=hidden size="10" id="sgstid<%=viVO1.getLineId()%>" name="sgstid<%=viVO1.getLineId()%>"  display='none' readOnly="true" value='<%=viVO1.getSgstid()%>' />
				</td>
		<%	}else{%>
				<td width="64" align="center">
					<input type=text size="10" id="Sgstpercentage<%=viVO1.getLineId()%>" name="Sgstpercentage<%=viVO1.getLineId()%>"  readOnly="true" value="" />
				</td>
		 <%	}if(viVO1.getSgstamount()!=null){%>
			<td width="64" align="center">
			<input type=text size="10" id="Sgstamount<%=viVO1.getLineId()%>" name="Sgstamount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getSgstamount())%>'/>
			<input type=hidden size="10" id="origSgstprice<%=viVO1.getLineId()%>" name="Sgstamount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getSgstamount())%>'/>
		</td>
 <%}else{%>
		<td width="64" align="center">
			<input type=text size="10" id="Sgstamount<%=viVO1.getLineId()%>" name="Sgstamount<%=viVO1.getLineId()%>"  readOnly="true" value="" />
		</td>
 <%}if(viVO1.getIgstpercentage()!=null){%>
									<td width="64" align="center">
									<input type=text size="10" id="Igstpercentage<%=viVO1.getLineId()%>" name="Igstpercentage<%=viVO1.getLineId()%>"  readOnly="true" value= '<%=viVO1.getIgstpercentage()%>'/>
									
								</td>
								<td style="display:none;">
								<input type=hidden size="10" id="igstid<%=viVO1.getLineId()%>" name="igstid<%=viVO1.getLineId()%>"  display='none' readOnly="true" value='<%=viVO1.getIgstid()%>' />
								</td>
						<%	}else{%>
								<td width="64" align="center">
									<input type=text size="10" id="Igstpercentage<%=viVO1.getLineId()%>" name="Igstpercentage<%=viVO1.getLineId()%>"  readOnly="true" value="" />
								</td>
						 <%	}if(viVO1.getIgstamount()!=null){%>
							<td width="64" align="center">
							<input type=text size="10" id="Igstamount<%=viVO1.getLineId()%>" name="Igstamount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getIgstamount())%>'/>
							<input type=hidden size="10" id="origIgstprice<%=viVO1.getLineId()%>" name="Igstamount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getIgstamount())%>'/>
						</td>
				 <%}else{%>
						<td width="64" align="center">
							<input type=text size="10" id="Igstamount<%=viVO1.getLineId()%>" name="Igstamount<%=viVO1.getLineId()%>"  readOnly="true" value="" />
						</td>
				 <%}%>
												</tr>
												<script>
													dynCalendarDisplay('<%=viVO1.getLineId()%>');	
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
															yearRange: "-100:+25",
														});
													}
												</script>

									<%		}
										}
									}catch(Exception e){
										e.printStackTrace();
									}%>
									<tr>
										<TH class=tblFooters align=right colSpan=15>&nbsp;&nbsp;
										<td>
											<input name=approve type=button value=Approve class="addPointerEvents" onclick="check('saveGoodsReceiveApprove');"/>&nbsp;&nbsp;

										</td>
										<td>
											<input name=disApprove type=button value=DisApprove class="addPointerEvents" onclick="check('saveGoodsReceiveDisApprove');"/>&nbsp;&nbsp;
										</td>
										</TH>
									</tr>
								</tbody>
								<input type="hidden" id="grnTotalPrice" name="grnTotalPrice"/>
							</table>
							<%GoodsReceiveHeaderTbl grht=	(GoodsReceiveHeaderTbl)util.getObject("GoodsReceiveHeaderTbl","materialDocumentId", request.getAttribute("grnNo").toString(), 0, 0);%>
							<table id="goodsReceiveTotals" align="center">
								<tr>
									<td>
										<table align="right">
											<tr>										
												<td width="40%"></td>
												<td width="48%"></td>
												<td width="5%">
													Grand total
												</td>
												<td width="5%">
													<input type="text" id="grandTot" name="grandTot" value="<%=grht.getGrossAmount()%>" readonly  />
												</td>
												<td width="2%"></td>										
											</tr>
											
											<tr>										
												<td width="40%"></td>
												<td width="48%"></td>
												<td width="5%">
													Dis Amt
												</td>
												<td width="5%">
													<input type="text" id="disTot" name="disTot" value="<%=grht.getTotdisAmt()%>"  readonly />
												</td>
												<td width="2%"></td>										
											</tr>
											
											<tr>										
												<td width="40%"></td>
												<td width="48%"></td>
												<td width="5%">
													Tot After Dis
												</td>
												<td width="5%">
												 <%
												 if(grht!=null && !grht.equals("") && grht.getGrossAmount()!=null && grht.getTotdisAmt()!=null){
												 %>
													<input type="text" id="totAfterDisc" name="totAfterDisc" value="<%=grht.getGrossAmount()-grht.getTotdisAmt()%>" readonly />
													<%}else{%>
												<input type="text" id="totAfterDisc" name="totAfterDisc" value="" readonly />
												<%}%>
												</td>
												<td width="2%"></td>										
											</tr>
						<tr>										
							<td width="10%"></td>
							<td width="10%"></td>
							<td width="10%" style="font-size:12px">
								Cgst_Amt
							</td>
							<td>
								<input type="text" id="cgstTot" name="cgstTot" value="<%= grht.getTotalCgstAmt()%>" readonly />
							</td>
							<td width="2%"></td>										
						</tr>
						<tr>										
							<td width="10%"></td>
							<td width="10%"></td>
							<td width="10%" style="font-size:12px">
								Sgst_Amt
							</td>
							<td>
								<input type="text" id="sgstTot" name="sgstTot" value="<%= grht.getTotalSgstAmt()%>"readonly />
							</td>
							<td width="2%"></td>										
						</tr>
						<tr>										
							<td width="10%"></td>
							<td width="10%"></td>
							<td width="10%" style="font-size:12px">
								Igst_Amt
							</td>
							<td>
								<input type="text" id="igstTot" name="igstTot" value="<%= grht.getTotalIgstAmt()%>"readonly />
							</td>
							<td width="2%"></td>										
						</tr>
											<tr>										
												<td width="10%"></td>
												<td width="10%"></td>
												<td>Handling Charges</td>
												<td>
													<input type="text" id="handlingCharges" name="handlingCharges" value="<%=grht.getHandlingCharges()%>" onChange="getHandChar()"  />
												</td>
												<td width="2%"></td>
											</tr>
											<tr>										
												<td width="10%"></td>
												<td width="10%"></td>
												<td>
													Frieght
												</td>
											<%	if(grht.getFreight()!=null){%>
													<td>
														<input type="text" id="others" name="others" value="<%=grht.getFreight()%>" onChange="getOthers()"  />
													</td>
											<%	}else{%>
													<td>
														<input type="text" id="others" name="others" value="0.00" onChange="getOthers()"  />
													</td>
											<%	}%>
												
												<td width="2%"></td>
											</tr>
											<tr>										
												<td width="10%"></td>
												<td width="10%"></td>
												<td>
													Net Amount
												</td>
												<td>
													<input type="text" id="totAmt" name="totAmt" value="<%=grht.getNetAmt()%>" readonly />
												</td>
												<td width="2%"></td>
											</tr>
										</table>
									</td>
								</tr>
								<input type="hidden" id="grnId" name="grnId" value="<%=grht.getMaterialDocumentId()%>"/>
							</table>
							<%			}%>
					</div>
					</td>
					</tr>
					<!--GRN Approval END-->																	
</TBODY>
</table>
</div>
<html:hidden property="dispatch" value=""/></th>
	<input type="hidden" id="testParamId"  size="20" name="testParamId" value=""/>
</FORM>
</div>
</div>

</body>
</body>
</body>
<!-- Added by srikar  -->
<script>
if(document.getElementById("materialdocid")!=null && document.getElementById("materialdocid").value != null && document.getElementById("materialdocid").value  != ""){
	//alert(123);
	$(".disableAdd").attr('disabled','disabled');
}else{
	
}
</script>
<!-- end here -->
</body>