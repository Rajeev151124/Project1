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
<%@ page import="com.cgsl.neura.operations.GoodsDAO"%>
<% Utility util = Utility.getInstance(); 
GoodsDAO goodsDao = new GoodsDAO();
DecimalFormat df     	= 	new DecimalFormat("#0.00");
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request);
SimpleDateFormat sdfdate	=	new SimpleDateFormat("dd/MM/yyyy");
//HttpSession session		=	request.getSession(false);
UserProfilesTbl user	=	(UserProfilesTbl)session.getAttribute("LoginDetails");
Integer loginUserLocationId =  user.getMasterLocationTbl().getLocationId();
Hashtable cgstHt = util.getGstTaxList("CGST");
Hashtable sgstHt = util.getGstTaxList("SGST");
Hashtable igstHt = util.getGstTaxList("IGST");
Hashtable locationHt = util.getLocationList();
Hashtable storeHt = util.getStroesByLocation(loginUserLocationId);
Hashtable vendorHt = util.getVenderList();
Hashtable vendorHt1 = util.getVenderListForPharmacy(loginUserLocationId);
ArrayList movementTypeList = goodsDao.getmovementTypeList("Goods Receive");%>
<head>
<style>
.pointerEvents{pointer-events:none !important;}
</style>
<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
<SCRIPT LANGUAGE="JavaScript" type="text/javascript" SRC="js/timepicker.js"></SCRIPT>
<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
<script>
	$(document).ready(function() {
		   $('#goodsinventory').on('keydown', function(e) {
				if (e.key === 'Enter') { 
					if ($('#save').is(':focus')) {
						e.preventDefault(); 
						check('saveGoodsReceiveOthersForStockUpdate');
					}else if ($('#save1').is(':focus')) {
                        e.preventDefault();
                       check('saveGoodsReceiveOthersForStockUpdate');
                    } else {
						e.preventDefault();
					}
				}
			});
		var stamp = new Date();
		var prodate = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());				
		if(document.getElementById("dateofpro1")!=null)
		document.getElementById("dateofpro1").value=prodate;
     <%	Integer usernamee			=	0;	
	      	Integer usernamee2			=	0;	
		HttpSession userses		=	request.getSession(false);
		UserProfilesTbl userr	=	(UserProfilesTbl)userses.getAttribute("LoginDetails");
		if(userr != null && userr.getMasterLocationTbl()!=null && userr.getMasterLocationTbl().getLocationId()!=null) {
			usernamee 			=	userr.getMasterLocationTbl().getLocationId();
		}if(userr != null && userr.getMasterStoreTbl()!=null && userr.getMasterStoreTbl().getStoreId()!=null) {
			usernamee2 			=	userr.getMasterStoreTbl().getStoreId(); 
		}if(usernamee!= null && usernamee>0) { %>	
			$("#locationIdForExcel").val('<%=usernamee%>');
			$("#locationIdForExcel option[value='"+document.getElementById("locationIdForExcel").value+"']").attr("selected","selected");
			$("#locationIdForExcel option[value!='"+document.getElementById("locationIdForExcel").value+"']").attr("disabled","disabled");
              $("#locationidnew1").val('<%=usernamee%>');
    <%	}%>
	});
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
		function dynCalendar(num) {		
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
		function checkReturnQuantity(retQty,qtyOrdered,freeQty,alreadyRetnQty,pack,i,delQty,batchNo,expDate,materialId){
			var totQty	="";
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
				}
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
				var k=0;var aa=0;var count=0;var count1=0;var locstore=uom[2].split(",");
				
				while(k<locstore.length)
				{
					if(document.getElementById('recotherstoreid'+iteration).value!="")
					{
						aa=1;	
						if(document.getElementById('recotherstoreid'+iteration).value==locstore[k]){
							count1++;
							break;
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
			if(document.getElementById('reason4return').value==""){
				alert('Please Enter Reason for Return');
				return true;
			}
			if(document.getElementById('movementTypeId').value==""){
				alert('please Enter Movement Type ');
				return true;
			}
			if(document.getElementById('returnrec_qty1').value==""){
				alert('please Enter return Qty');
				return ture;
			}else{
				document.goodsinventory.dispatch.value=x;
				document.goodsinventory.submit();
			}
		}
			// goods transfer validations
		function checkTransfer(x){
			if(document.getElementById('movementTypeId').value==""){
				alert('Please Enter movement Type');
				return false;
			}
			if(document.getElementById('deliveryno').value=="" || document.getElementById('deliveryno').value=="0"){
				alert('Please Enter Invoice No');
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
			var matid=str;//	fieldName = name;//	fieldName1 = name1;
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
			var matid=str;//	fieldName = name;//	fieldName1 = name1;
			iteration=itn;// alert(matid);
			xmlHttp=GetXmlHttpObject();
			if (xmlHttp==null){
				alert ("Your browser does not support AJAX!");
				return;
			} 
			else{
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
			window.open(url,'_blank','width=850,height=650')
		}
		function getbatchno(val,mat,loc,store)	{
			var matidval = document.getElementById(mat).value;
			
			var fromLoc = document.getElementById(loc).value;
			
			var fromStore = document.getElementById(store).value;
			
			var url="inventoryBatchSearch.jsp?lno='"+val+"'&matidval='"+matidval+"'&fromLocation='"+fromLoc+"'&fromStore='"+fromStore+"'";
			window.open(url,'_blank','width=850,height=650')
		}
		
		function getbatchnoIssue(val,mat,loc,store){
			var matidval = document.getElementById(mat).value;
			var location = document.getElementById(loc).value;
			var store = document.getElementById(store).value;
			var url="inventoryBatchSearch.jsp?lno='"+val+"'&matidval='"+matidval+"'&issue=issue&fromLocation='"+location+"'&fromStore='"+store+"'";
			window.open(url,'_blank','width=850,height=650')
		}
		function dateFormat2(value){
							if(value.length==2){
								document.getElementById("expirydate1").value=value+"/";
								}else if(value.length==5){
						       document.getElementById("expirydate1").value=value+"/";
										}
                              }
		function dateFormat3(value,value2){
			 if(value.length==2){
				  document.getElementById(value2).value=value+"/";
				}else if(value.length==5){
		         document.getElementById(value2).value=value+"/";
				} 
	    }
		
		function getMaterialIdFromMaterialSFS(val,fieldname,name,center,profit,amount,hsnCode,sgstPer,cgstPer,igstPer)
		{	
			document.getElementById("materialid"+fieldname).value=val;
			document.getElementById("materialid"+fieldname).readOnly = true;
			document.getElementById("materialname"+fieldname).value=name;
			document.getElementById("materialname"+fieldname).readOnly = true;
			document.getElementById("costcenter"+fieldname).value=center;
			document.getElementById("costprofit"+fieldname).value=profit;
			document.getElementById("costamount"+fieldname).value=amount;
			document.getElementById("materialname"+fieldname).focus();
			getUom(val,fieldname);	
			document.getElementById("hsnCode"+fieldname).value = hsnCode;
			document.getElementById("sgstId"+fieldname).value = sgstPer;
			document.getElementById("cgstId"+fieldname).value = cgstPer;
			document.getElementById("igstId"+fieldname).value = igstPer;
		}
		
		function getMatLocation(val,iteration){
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
			
		function addRowToGReceive(){
			var mlastRow=document.getElementById('goodreceiveothers').rows.length-1;
			var tbl = document.getElementById('goodreceiveothers');
			var lastRow = tbl.rows.length-1;
			// if there's no header row in the table, then iteration = lastRow + 1
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			
			// create a new cell  --0
			var cell0 = row.insertCell(0);
			var el0 = document.createElement('input');
			el0.type = 'checkbox';
			el0.name = 'grnoother' + iteration;
			el0.id = 'grnoother' + iteration;
			el0.checked =true;
			el0.onclick	= function(){removeMandatoryField(document.getElementById('grnoother' + iteration).checked,iteration);getCalculationForGRNOthers(iteration); }; 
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
			el1_1.size = 21;  
			el1_1.style.width='227px';
			var el1_2 = document.createElement('input');
			el1_2.type = 'button';
			el1_2.value="...";
			el1_2.onclick=function(){getmaterial(iteration)};
			cell1.appendChild(el1); 
			cell1.appendChild(el1_2); 
			cell1.appendChild(el1_1); 
			
			var cell10 = row.insertCell(2);
			var el10 = document.createElement('input');
			el10.type = 'number';
			//el10.size = 8;
			el10.style.width='65px';
			el10.name = 'pack' + iteration;
			el10.id = 'pack' + iteration;
			el10.setAttribute("oninput","validity.valid ||(value='')");
			el10.setAttribute('class','input_field_medium validate[required]');
			el10.onchange=function (){performCalculations(iteration)};
			el10.addEventListener('keypress', function(event){
				if(this.value.length >=10){
					event.preventDefault();
					return false;
				}		
			});
			cell10.appendChild(el10);

			var cell8 = row.insertCell(3);
			var el8 = document.createElement('input');
			el8.type = 'number';
			el8.size = 8;
			el8.name = 'qtyreceived' + iteration;
			el8.id = 'qtyreceived' + iteration;
			el8.style.width='65px';
			el8.setAttribute("oninput","validity.valid ||(value='')");
			el8.onchange=function (){performCalculations(iteration)};
			el8.addEventListener('keypress', function(event){
				if(this.value.length >=10){
					event.preventDefault();
					return false;
				}
					
			});
			el8.setAttribute('class','input_field_medium validate[required]');
			cell8.appendChild(el8); 
			
			var cell13 = row.insertCell(4);
			var el13 = document.createElement('input');
			el13.type = 'number';
			el13.size = 8;
			el13.step = 0.01;
			el13.style.width='65px';
			el13.name = 'saleRate' + iteration;
			el13.id = 'saleRate' + iteration;
			el13.onchange=function (){getSalePriceBySaleRate(iteration)};
			el13.addEventListener('keypress', function(event){
				if(this.value.length >=10){
					event.preventDefault();
					return false;
				}
			});
			el13.setAttribute("oninput","validateInput(this)");
			el13.setAttribute('class','input_field_medium validate[required]');
			cell13.appendChild(el13);
			
			var cell12 = row.insertCell(5);
			var el12 = document.createElement('input');
			el12.type = 'number';
			el12.size = 8;
			el12.step = 0.01;
			el12.name = 'purchaseRate' + iteration;
			el12.id = 'purchaseRate' + iteration;
			el12.style.width='65px';
			el12.onchange=function (){getPurcPriceByPurcRate(iteration);checkPurchaseRate(this.value,iteration)};
			el12.addEventListener('keypress', function(event){
				if(this.value.length >=10){
					event.preventDefault();
					return false;
				}	});
			el12.setAttribute("oninput","validateInput(this)");
			el12.setAttribute('class','input_field_medium validate[required]');
			cell12.appendChild(el12);
			
			var cell18 = row.insertCell(6);
			var el18 = document.createElement('input');
			el18.type = 'text';
			el18.name = 'batchNo' + iteration;
			el18.id = 'batchNo' + iteration;
			el18.setAttribute('class','input_field_medium validate[required]');
			el18.setAttribute('maxlength',30);
			el18.size = 11;  
			el18.onblur=function (){checkDuplicateBatchNo(this.value,this.id,iteration)};
			cell18.appendChild(el18);
			
			var cell9 = row.insertCell(7);
			var el9 = document.createElement('input');
			el9.type = 'number';
			//el9.size = 8;
			el9.name = 'freeQuantity' + iteration;
			el9.id = 'freeQuantity' + iteration;
			el9.style.width='65px';
			el9.setAttribute("oninput","validity.valid ||(value='')");
			el9.onchange=function (){performCalculations(iteration)};
			el9.addEventListener('keypress', function(event){
				//alert("hi"+this.value.length);
				if(this.value.length >=10){
					event.preventDefault();
					return false;
				}
					
			});
			cell9.appendChild(el9);
			
			var cell17 = row.insertCell(8);
			var el17 = document.createElement('input');
			el17.type = 'text';
			el17.name = 'expirydate' + iteration;
			el17.id = 'expirydate' + iteration;
			el17.setAttribute('class','input_field_medium validate[required,custom[custdate],future[now]]');
			el17.onblur="$('#expirydate'"+iteration+").validationEngine('validate');"
			el17.setAttribute("oninput","dateFormat3(this.value,this.id)");
			el17.size = 11; 
			cell17.appendChild(el17); 
			
			var cell16 = row.insertCell(9);
			var el16 = document.createElement('input');
			el16.type = 'number';
			el16.size = 8;
			el16.step = 0.01;
			el16.name = 'mrp' + iteration;
			el16.id = 'mrp' + iteration;
			el16.style.width='65px';
			el16.setAttribute("oninput","validity.valid ||(value='')");
			el16.setAttribute('class','input_field_medium validate[required]');
			el16.addEventListener('keypress', function(event){
				if(this.value.length >=10){
					event.preventDefault();
					return false;
				}
			});
			cell16.appendChild(el16);
			
			var cell22 = row.insertCell(10);
			var e303 = document.createElement('select');
			e303.type = 'text';
			e303.name = 'cgstId' + iteration;
			e303.id = 'cgstId' + iteration;
			var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			objOption.value="";
			e303.style.width='65px';
			e303.options.add(objOption) 
			e303.className='input_field_mdropdown';
			e303.onchange=function (){getGstPercentage(iteration)};
			<% 	try{
				ArrayList listOfIds =(ArrayList)cgstHt.get("Ids");
				int id=0; double desc= 0.00;
				for(int i=0;i<listOfIds.size();i++){
					id = Integer.parseInt(listOfIds.get(i).toString());
					desc = Double.parseDouble(cgstHt.get(id).toString()); %>
					var objOption1 = document.createElement('option') ;  
					objOption1.text="<%=df.format(desc)%>"; 
					objOption1.value="<%=id%>";
					e303.options.add(objOption1)
		 <% 	} }catch(Exception ex){ex.printStackTrace();} %> 
			cell22.appendChild(e303);
			
			var cell23 = row.insertCell(11);
			var e304 = document.createElement('input');
			e304.type = 'text';
			e304.step = 0.01;
			e304.name = 'cgstAmt' + iteration;
			e304.id = 'cgstAmt' + iteration;
			e304.readOnly="true";
			e304.style.width='65px';
			e304.className='input_field_small';
			cell23.appendChild(e304);
			
			var cell24 = row.insertCell(12);
			var e301 = document.createElement('select');
			e301.type = 'text';
			e301.name = 'sgstId' + iteration;
			e301.id = 'sgstId' + iteration;
			var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			objOption.value="";
			e301.style.width='65px';
			e301.options.add(objOption) 
			e301.className='input_field_mdropdown';
			e301.onchange=function (){getGstPercentage(iteration)};
			<% 	try{
				ArrayList listOfIds =(ArrayList)sgstHt.get("Ids");
				int id=0; double desc= 0.00;
				for(int i=0;i<listOfIds.size();i++){
					id = Integer.parseInt(listOfIds.get(i).toString());
					desc = Double.parseDouble(sgstHt.get(id).toString()); %>
					var objOption1 = document.createElement('option') ;  
					objOption1.text="<%=df.format(desc)%>"; 
					objOption1.value="<%=id%>";
					e301.options.add(objOption1)
		 <% 	} }catch(Exception ex){ex.printStackTrace();} %> 
			cell24.appendChild(e301);
							
			var cell25 = row.insertCell(13);
			var e302 = document.createElement('input');
			e302.type = 'text';
			e302.name = 'sgstAmt' + iteration;
			e302.id = 'sgstAmt' + iteration;
			e302.readOnly="true";
			e302.style.width='65px';
			e302.className='input_field_small';
			cell25.appendChild(e302);
			
			
			var cell6 = row.insertCell(14);
			var el6 = document.createElement('SELECT') ;
			el6.name = 'locationidnew' + iteration;
			el6.id = 'locationidnew' + iteration;
			el6.setAttribute("tabindex","-1");
			el6.setAttribute('class','input_field_mdropdown validate[required]');
			el6.onchange=function(){getStores(this.value,'recotherstoreid'+iteration)};
			
			<% 	try {
			ArrayList listOfIds =(ArrayList)locationHt.get("Ids");
			int id=0; String desc="";
			for(int i=0;i<listOfIds.size();i++){
			id = Integer.parseInt(listOfIds.get(i).toString());
			desc = locationHt.get(id).toString();%>
			var objOption1 = document.createElement('option') ; 
			
			objOption1.text="<%=desc%>"; 
			objOption1.value="<%=id%>";

			<%if(id==loginUserLocationId){%>
				objOption1.selected=true;
				el6.options.add(objOption1)
			<%}%>
			
			<% 		} 
			}catch(Exception ex){ex.printStackTrace();}   %>
			cell6.appendChild(el6); 
			getStoresandSelect(document.getElementById('locationidnew'+iteration).value,'recotherstoreid'+iteration,$('#recotherstoreid1').val());
			
			var cell7 = row.insertCell(15);
			var el7 = document.createElement('SELECT') ;
			el7.name = 'recotherstoreid' + iteration;
            el7.setAttribute("tabindex","-1");
			el7.id = 'recotherstoreid' + iteration;
			el7.setAttribute('class','input_field_mdropdown validate[required]');
			el7.onchange=function(){getStoreCheck2(document.getElementById('materialid'+iteration).value, iteration)};
			var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			objOption.value="";
			el7.options.add(objOption) ;
			cell7.appendChild(el7); 
		
			var cell3 = row.insertCell(16);
			var el3 = document.createElement('input');
			el3.type = 'text';
	    	el3.setAttribute("tabindex","-1");
			el3.name = 'uomdesc' + iteration;
			el3.id = 'uomdesc' + iteration;
			el3.size = 11;
			el3.readOnly	=	true;
			var el31 = document.createElement('input');
			el31.type = 'hidden';
			el31.name = 'uomid' + iteration;
			el31.id = 'uomid' + iteration;
			cell3.appendChild(el3);
			cell3.appendChild(el31);
			
			var cell4 = row.insertCell(17);
			var el4 = document.createElement('input');
			el4.type = 'text';
			el4.setAttribute("tabindex","-1");
			el4.name = 'matgrpdesc' + iteration;
			el4.id = 'matgrpdesc' + iteration;
			el4.readOnly	=	true;
			el4.size = 11;  
			var el4_1 = document.createElement('input');
			el4_1.type = 'hidden';
			el4_1.name = 'matgrpid' + iteration;
			el4_1.id = 'matgrpid' + iteration;
			el4_1.size = 11;  
			cell4.appendChild(el4_1); 
			cell4.appendChild(el4); 
			
			var cell5 = row.insertCell(18);
			var el5 = document.createElement('input');
			el5.type = 'text';
			el5.setAttribute("tabindex","-1");
			el5.name = 'hsnCode' + iteration;
			el5.id = 'hsnCode' + iteration;
			el5.readOnly	=	true;
			cell5.appendChild(el5); 
			
				
			var cell11 = row.insertCell(19);
			var el11 = document.createElement('input');
			el11.type = 'number';
			//el11.size = 8;
			el11.setAttribute("tabindex","-1");
			el11.name = 'totQtyWithFreeQty' + iteration;
			el11.id = 'totQtyWithFreeQty' + iteration;
			el11.setAttribute("oninput","validity.valid ||(value='')");
			el11.setAttribute('class','input_field validate[required]');
			el11.readOnly	=	true;
			cell11.appendChild(el11);
			
				
			var cell14 = row.insertCell(20);
			var el14 = document.createElement('input');
			el14.type = 'number';
			el14.size = 8;
			el14.setAttribute("tabindex","-1");
			el14.step = 0.01;
			el14.name = 'qtyPrice' + iteration;
			el14.id = 'qtyPrice' + iteration;
			el14.setAttribute("oninput","validity.valid ||(value='')");
			el14.setAttribute('class','input_field_medium validate[required]');
			el14.addEventListener('keypress', function(event){
				if(this.value.length >=10){
					event.preventDefault();
					return false;
				}
			});
			cell14.appendChild(el14);
			
			var cell15 = row.insertCell(21);
			var el15 = document.createElement('input');
			el15.type = 'number';
			el15.size = 8;
			el15.setAttribute("tabindex","-1");
			el15.step = 0.01;
			el15.name = 'salePrice' + iteration;
			el15.id = 'salePrice' + iteration;
			el15.setAttribute("oninput","validity.valid ||(value='')");
			el15.setAttribute('class','input_field_medium validate[required]');
			el15.addEventListener('keypress', function(event){
				if(this.value.length >=10){
					event.preventDefault();
					return false;
				}
			});
			cell15.appendChild(el15);
			
		   var cell19 = row.insertCell(22);
			var el19 = document.createElement('input');
			el19.type = 'text';
			el19.setAttribute("tabindex","-1");
			el19.name = 'dateofpro' + iteration;
			el19.id = 'dateofpro' + iteration;
			el19.onblur="$('#dateofpro'"+iteration+").validationEngine('validate');"
			var stamp = new Date();
			el19.value = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
			el19.setAttribute('class','input_field_medium validate[required,custom[custdate],past[now]]');
			el19.size = 11; 
			cell19.appendChild(el19); 
			
			var cell20 = row.insertCell(23);
			var el20 = document.createElement('input');
			el20.type = 'number';
			//el20.size = 8;
			el20.setAttribute("tabindex","-1");
			el20.step = 0.01;
			el20.name = 'dicountPercentage' + iteration;
			el20.id = 'dicountPercentage' + iteration;
			el20.setAttribute("oninput","validity.valid ||(value='')");
			el20.onchange=function (){getDiscountAmt(iteration)};
			el20.addEventListener('keypress', function(event){
				if(this.value.length >=10){
					event.preventDefault();
					return false;
				}
			});
			cell20.appendChild(el20);
			
			var cell21 = row.insertCell(24);
			var el21 = document.createElement('input');
			el21.type = 'number';
			//el21.size = 8;
			el21.step = 0.01;
			el21.setAttribute("tabindex","-1");
			el21.name = 'discount' + iteration;
			el21.id = 'discount' + iteration;
			el21.setAttribute("oninput","validity.valid ||(value='')");
			el21.onchange=function (){getDiscountPercentage(iteration)};
			el21.addEventListener('keypress', function(event){
				if(this.value.length >=10){
					event.preventDefault();
					return false;
				}
			});
			cell21.appendChild(el21);
			
			
			
			var cell26 = row.insertCell(25);
			var e305 = document.createElement('select');
			e305.type = 'text';
			e305.name = 'igstId' + iteration;
			e305.id = 'igstId' + iteration;
			var objOption = document.createElement('option') ;  
			objOption.text="Select"; 
			e305.setAttribute("tabindex","-1");
			objOption.value="";
			e305.options.add(objOption) 
			e305.className='input_field_mdropdown';
			e305.onchange=function (){getGstPercentage(iteration)};
			<% 	try{
				ArrayList listOfIds =(ArrayList)igstHt.get("Ids");
				int id=0; double desc= 0.00;
				for(int i=0;i<listOfIds.size();i++){
					id = Integer.parseInt(listOfIds.get(i).toString());
					desc = Double.parseDouble(igstHt.get(id).toString()); %>
					var objOption1 = document.createElement('option') ;  
					objOption1.text="<%=df.format(desc)%>"; 
					objOption1.value="<%=id%>";
					e305.options.add(objOption1)
		 <% 	} }catch(Exception ex){ex.printStackTrace();} %> 
			cell26.appendChild(e305);
			
			var cell27 = row.insertCell(26);
			var e306 = document.createElement('input');
			e306.type = 'text';
			e306.setAttribute("tabindex","-1");
			e306.name = 'igstAmt' + iteration;
			e306.id = 'igstAmt' + iteration;
			e306.readOnly="true";
			e306.className='input_field_small';
			cell27.appendChild(e306);  
			
			var cell28 = row.insertCell(27);
			var e307 = document.createElement('input');
			e307.type = 'text';
			e307.setAttribute("tabindex","-1");
			e307.name = 'serviceGstTot' + iteration;
			e307.id = 'serviceGstTot' + iteration;
			e307.size = 16;
			e307.readOnly="true";
			cell28.appendChild(e307);
			
			var cell28 = row.insertCell(28);
			var e32 = document.createElement('input');
			e32.type = 'button';
			e32.name = 'add' + iteration;
			e32.id = 'add' + iteration;
			e32.value = 'AddRow'; 
			e32.setAttribute("tabindex","-1");
			e32.className='input_field_small';	
			e32.onclick=function(){addRowToGReceive()};
			
			var el14 = document.createElement('input');
			el14.type = 'hidden';
			el14.name = 'costcenter' + iteration;
			el14.id = 'costcenter' + iteration;
			
			var el15 = document.createElement('input');
			el15.type = 'hidden';
			el15.name = 'costprofit' + iteration;
			el15.id = 'costprofit' + iteration;
			
			var el16 = document.createElement('input');
			el16.type = 'hidden';
			el16.name = 'costamount' + iteration;
			el16.id = 'costamount' + iteration;
			
			//cell28.appendChild(e32);
			cell28.appendChild(el14);
			cell28.appendChild(el15);
			cell28.appendChild(el16);
			
			document.getElementById('goodreceiveotherslen').value=iteration;
			dynCalendar(iteration);
			$("#goodsinventory").validationEngine();
		}
		//
		function addRowToGIssue(){
			var mlastRow=document.getElementById('gissueothertable').rows.length-1;
			var tbl = document.getElementById('gissueothertable');
			var lastRow = tbl.rows.length;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow-1);
			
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
			
			var cell3 = row.insertCell(2);
			var el3 = document.createElement('input');
			el3.type = 'text';
			el3.name = 'uomdesc' + iteration;
			el3.id = 'uomdesc' + iteration;
			el3.size = 11;  
			cell3.appendChild(el3);  
			 
			var cell5 = row.insertCell(3);
			var el5 = document.createElement('SELECT') ;
			el5.name = 'locationidnew' + iteration;
			el5.id = 'locationidnew' + iteration;
			el5.onchange=function(){getStores(this.value,'recotherstoreid'+iteration)};
			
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
		
			var el15 = document.createElement('input');
			el15.type = 'hidden';
			el15.name = 'costprofit' + iteration;
			el15.id = 'costprofit' + iteration;
			
			var el16 = document.createElement('input');
			el16.type = 'hidden';
			el16.name = 'costamount' + iteration;
			el16.id = 'costamount' + iteration;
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
		function addRowToTransfer(){
			var mlastRow=document.getElementById('goodreceiveothers').rows.length-1;
			var tbl = document.getElementById('goodreceiveothers');
			var lastRow = tbl.rows.length-1;
			var iteration = lastRow;
			var row = tbl.insertRow(lastRow);
			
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
			el1_1.onblur	= function(){getMatLocation(document.getElementById('materialid' + iteration).value,iteration) }; 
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
			el7.name = 'recvendorid12' + iteration;
			el7.id = 'recvendorid12' + iteration;
			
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
			var el14 = document.createElement('input');
			el14.type = 'hidden';
			el14.name = 'costcenter' + iteration;
			el14.id = 'costcenter' + iteration;
			
			var el15 = document.createElement('input');
			el15.type = 'hidden';
			el15.name = 'costprofit' + iteration;
			el15.id = 'costprofit' + iteration;
			
			var el16 = document.createElement('input');
			el16.type = 'hidden';
			el16.name = 'costamount' + iteration;
			el16.id = 'costamount' + iteration;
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
		
			$clone.find('td').each(function(){
				var el = $(this).find(':first-child');
				var id = el.attr('id')|| null;
			    if(id) {
					var i=maxLineNumOfTable;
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
					if(prefix=="qtyreceived"){
						 
					   var v1="qtyDelivered"+j;
					   var qty=document.getElementById(v1).value;
					   var v2="qtyreceived"+j;
					   var qtyrcv=document.getElementById(v2).value;
				
					   if(qtyrcv==""){
						  qtyrcv=0.0; 
					   }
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
						
						
						var lineid=(+i+1);
						
						el.attr('onblur',"getTotQty("+(+i+1)+");checkqty(this.value,"+qty+", this.id"+","+qtyrcv+");changeAmtBasedOnRecvQty(this.value,"+qty+","+dis+","+lineid+","+Sgstamount+","+Cgstamount+","+Igstamount+");");
					}
					if(prefix=="batchNo"){
							el.attr('onblur',"checkDuplicateBatchNo(this.value,this.id"+","+(+i+1)+")");
					}
						
					if(prefix=="addRowButto"){
						el.attr('value',"Delete");
						var lineid=(+i+1);
						el.attr('onClick',"deleteDuplicateRows(this.id,"+lineid+")");
					}
				}
			});
			$clone.find('input:text').val();
			
			if(nextRowMat=="" && nextRowPurRate==""){
				$tr.after($clone);
			}
			else{			 
				$("#"+lastMatNumber).closest( "tr" ).after($clone);
			}
			
			$('#qtyreceived'+(+maxLineNumOfTable+1)).val('');
			$('#batchNo'+(+maxLineNumOfTable+1)).val(''); 
			$('#totQtyWithFreeQty'+(+maxLineNumOfTable+1)).val('');
			$('#freeQuantity'+(+maxLineNumOfTable+1)).val('');
			$('#pack'+(+maxLineNumOfTable+1)).val('');
		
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
					message:  'Sale Rate should not be less than PurchaseRate', 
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
		$('#goodreceiveothers tr').each(function() {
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
		var matDesc = document.getElementById("materialname"+(id.match(/\d+/))).value;
		var currenLineId=id.match(/\d+/);
		for(var i=minLineNumberOfTable;i<=maxLineNumOfTable;i++){
			var tmpMatdesc=document.getElementById("materialname"+i).value; //iterated no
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
			
	function addRowToGIssue(){
		var mlastRow=document.getElementById('gissueothertable').rows.length-1;
		var tbl = document.getElementById('gissueothertable');
		var lastRow = tbl.rows.length;
		
		// if there's no header row in the table, then iteration = lastRow + 1
		var iteration = lastRow;
		var row = tbl.insertRow(lastRow-1);
		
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
		
		var cell3 = row.insertCell(2);
		var el3 = document.createElement('input');
		el3.type = 'text';
		el3.name = 'uomdesc' + iteration;
		el3.id = 'uomdesc' + iteration;
		el3.size = 11;  
		cell3.appendChild(el3);  
		 
		var cell5 = row.insertCell(3);
		var el5 = document.createElement('SELECT') ;
		el5.name = 'locationidnew' + iteration;
		el5.id = 'locationidnew' + iteration;
		el5.onchange=function(){getStores(this.value,'recotherstoreid'+iteration)};
		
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
		var el16 = document.createElement('input');
		el16.type = 'hidden';
		el16.name = 'costamount' + iteration;
		el16.id = 'costamount' + iteration;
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
	function removeMandatoryField(checked,i){
		if(checked){
			//alert("checked");
			$('#locationidnew'+i).addClass('validate[required]');
			$('#recotherstoreid'+i).addClass('validate[required]');
			$('#qtyreceived'+i).addClass('validate[required]');
			$('#totQtyWithFreeQty'+i).addClass('validate[required]');
			$('#purchaseRate'+i).addClass('validate[required]');
			$('#saleRate'+i).addClass('validate[required]');
			$('#qtyPrice'+i).addClass('validate[required]');
			$('#salePrice'+i).addClass('validate[required]');
			$('#mrp'+i).addClass('validate[required]');
			$('#expirydate'+i).addClass('validate[required,custom[custdate],future[now]]');
			$('#dateofpro'+i).addClass('validate[required,custom[custdate],past[now]]');
			$('#batchNo'+i).addClass('validate[required]');
			$('#qtyPrice'+i).addClass('validate[required]');
			$('#salePrice'+i).addClass('validate[required]');
			$('#pack'+i).addClass('validate[required]');
		
		}else{
			
			$('#qtyreceived'+i).removeClass('validate[required]');
			$('#locationidnew'+i).removeClass('validate[required]');
			$('#recotherstoreid'+i).removeClass('validate[required]');
			$('#qtyreceived'+i).removeClass('validate[required]');
			$('#totQtyWithFreeQty'+i).removeClass('validate[required]');
			$('#purchaseRate'+i).removeClass('validate[required]');
			$('#saleRate'+i).removeClass('validate[required]');
			$('#qtyPrice'+i).removeClass('validate[required]');
			$('#salePrice'+i).removeClass('validate[required]');
			$('#mrp'+i).removeClass('validate[required]');
			$('#expirydate'+i).removeClass('validate[required,custom[custdate],future[now]]');
			$('#batchNo'+i).removeClass('validate[required]');
			$('#qtyPrice'+i).removeClass('validate[required]');
			$('#salePrice'+i).removeClass('validate[required]');
			$('#pack'+i).removeClass('validate[required]');
			$('#dateofpro'+i).removeClass('validate[required,custom[custdate],past[now]]');
		}
		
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
		
	
	function getUom(str,lineid){
		var materialid	=	str;
		xmlHttp=GetXmlHttpObject();
		if (xmlHttp==null)
		{
			alert ("Your browser does not support AJAX!");
			return;
			
		}else{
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
		var flag =$("#goodsinventory").validationEngine('validate');
		if(flag){
			if(document.goodsinventory.movementTypeId.value==""){
				alert("Please  select movement type");
				return false;
			}if(document.goodsinventory.recvendorid.value==""){
				alert("Please  select Vendor");
					document.getElementById('recvendorid').focus();
				return false;
			}if(document.goodsinventory.deliveryno.value=="0" || document.goodsinventory.deliveryno.value==""){
				alert("Please Enter Invoice No");
					document.getElementById('deliveryno').focus();
				return false;
			}if(document.goodsinventory.documentdate.value==''){
				alert("Please  Enter document date ");
				return false;
			}if(document.goodsinventory.postingdate.value==''){
				alert("Please  Enter postingdate date ");
				return false;
			}if(document.goodsinventory.invoiceDate.value=='Date'){
				alert("Please  Enter Invoice Date");
				 return false;
			}
			if(document.getElementById('transaction').value=='Goods Receive'){
				if(document.getElementById('refDocType').value=='Others'){  
					if(target=='saveGoodsReceiveOthersForStockUpdate'){
						var lineIdArray=[];
						$('#goodreceiveothers tr').each(function() {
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
						if(lineIdArray.length==0){
							alert("Please select atleast one item to Save");
							return false;
						}else{
							
							$('.addPointerEvents').addClass('pointerEvents');
				              setTimeout(function () {
                             $('.addPointerEvents').removeClass('pointerEvents');
		 	                   }, 6000);
							document.goodsinventory.dispatch.value=target;
							document.goodsinventory.submit();
						}
					}else if(target=='saveGoodsReceiveApproveOthers' || target=='saveGoodsReceiveDisApproveothers'){
						var a=document.getElementById('goodreceiveotherslen').value;
						var b;
						var j=0;
						for(b=1; b <= a;b++){
							if(document.getElementById('lineNo'+b) && document.getElementById('lineNo'+b).checked){
								j++;
								break;
							}
						}
						if(j>0){
							$('.addPointerEvents').addClass('pointerEvents');
				      setTimeout(function () {
                      $('.addPointerEvents').removeClass('pointerEvents');
		 	          }, 6000);
							document.goodsinventory.dispatch.value=target;
							document.goodsinventory.submit();
						}else{
							alert("Please select atleast one item to Approve/DisApprove");
							return false;
						}
					}else{
						$('.addPointerEvents').addClass('pointerEvents');
				   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
		 	          }, 6000);
						document.goodsinventory.dispatch.value=target;
						document.goodsinventory.submit();
					}
					}else {
				   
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
	function setSave(target) {
		document.goodsinventory.dispatch.value=target;
	}
	function validateAndSave(target){
        $('.addPointerEvents').addClass('pointerEvents');
						   setTimeout(function () {
		  $('.addPointerEvents').removeClass('pointerEvents');
		   }, 3000)
		fileName = $('#file').val();
		if (fileName != "") {
			var flag =$("#goodsinventory").validationEngine('validate');
			if(flag){
				if(document.goodsinventory.locationIdForExcel.value==""){
					alert("Please  select Location");
					return false;
				}if(document.goodsinventory.storeIdForExcel.value==""){
					alert("Please  select Store");
					return false;
				}
				if(document.goodsinventory.movementTypeId.value==""){
					alert("Please  select movement type");
					return false;
				}if(document.goodsinventory.recvendorid.value==""){
					alert("Please  select Vendor");
					return false;
				}if(document.goodsinventory.deliveryno.value=="0"){
					alert("Please Enter Invoice No");
					return false;
				}if(document.goodsinventory.documentdate.value==''){
					alert("Please  Enter document date ");
					return false;
				}if(document.goodsinventory.postingdate.value==''){
					alert("Please  Enter postingdate date ");
					return false;
				}
				document.goodsinventory.dispatch.value=target;
			}
		}else{
			jQuery.blockUI( { 
				theme:     true, 
				title:    'Goods Receive', 
				message:  'Please select a file', 
				timeout:   2000 
			});
			return false;
		}
		return true;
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
		
								
	}
	function resetInventory(target){
		document.goodsinventory.dispatch.value='resetInventory';
	}
	
	function showlist(){
		if((document.goodsinventory.transaction.value=='Cancellation')){
			document.getElementById("movement").style.display='none';
			document.getElementById("ddate").style.display='none';
			document.getElementById("pdate").style.display='none';
			document.getElementById("searchfooter").style.display='none';
			document.getElementById("savefooter").style.display='table-row';
			document.getElementById("savefooter2").style.display='none';
			document.getElementById("enterno").style.display='table-row';
			document.getElementById("savefooter3").style.display='none';
			document.getElementById('grnOthersExcelFooter').style.display='none';
			document.getElementById('uploadExcelTr').style.display='none';
			document.getElementById('excelLocationRow').style.display='none';
			document.getElementById('excelStoreRow').style.display='none';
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
			document.getElementById('grnOthersExcelFooter').style.display='none';
			document.getElementById('uploadExcelTr').style.display='none';
			document.getElementById('excelLocationRow').style.display='none';
			document.getElementById('excelStoreRow').style.display='none';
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
			document.getElementById('grnOthersExcelFooter').style.display='none';
		}
		else
		{
			document.getElementById("movement").style.display='table-row';
			document.getElementById("ddate").style.display='table-row';
			document.getElementById("pdate").style.display='table-row';
			document.getElementById("searchfooter").style.display='table-row';
			document.getElementById("savefooter").style.display='none';
			document.getElementById("savefooter2").style.display='none';
			document.getElementById("savefooter3").style.display='none';
			document.getElementById("enterno").style.display='none';
			document.getElementById('grnOthersExcelFooter').style.display='none';
			document.getElementById('uploadExcelTr').style.display='none';
			document.getElementById('excelLocationRow').style.display='none';
			document.getElementById('excelStoreRow').style.display='none';
			if(document.goodsinventory.refDocType.value!="Purchase Order")
				clearVendorAndMovementType();
		}
	}
	function showTable(ss){
		showlist();
		if(document.getElementById('refDocType').value=='Others'){
			document.getElementById("enterno").style.display='none';
			document.getElementById("checkBoxLbl").style.display = "inline";
		}else{
			document.getElementById("enterno").style.display='table-row';
			document.getElementById("checkBoxLbl").style.display = "none";
			document.getElementById('uploadToExcel').checked=false;
			document.getElementById('uploadExcelTr').style.display='none';
			document.getElementById('excelLocationRow').style.display='none';
			document.getElementById('excelStoreRow').style.display='none';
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
	<%	String refdoctype="";
		String isWithPo="";
		String s1="";
		String s2="selected";
		if(session.getAttribute("refdoctype")!=null) {
			refdoctype=session.getAttribute("refdoctype").toString();
			if(request.getAttribute("isWithPo")!=null){
				isWithPo=request.getAttribute("isWithPo").toString();
			}
			if(refdoctype.equals("Purchase Order") || refdoctype.equals("Reservation")) {
				s1="selected";
				s2="";
				if(isWithPo!=null && isWithPo.equals("N")){
					s2="selected";
					s1="";
				}
			}
		}
		if(refdoctype.equals("Purchase Order")){
			out.println("selected=true");
		}	%>
		if(listitem=='') {
			document.getElementById('listitem').innerHTML="<select name='refDocType' id='refDocType'  onchange='showTable(this.value)'></select>";
			document.getElementById("poFetch").style.display="table-cell";
			document.getElementById("reservationFetch").style.display="none";
			document.getElementById("matDocFetch").style.display="none";
			showlist();
		} else if(listitem=='Goods Receive' || listitem=='Goods ReceiveOthers') {
			document.getElementById('listitem').innerHTML="<select name='refDocType' id='refDocType'  onchange='showTable(this.value)'><option value='Others' <%=s2%>>OTHERS</option></select><label id='checkBoxLbl' class=''><input type='checkbox' id='uploadToExcel' name='uploadToExcel' onclick ='closeNoramlProcedure()'>Excel</label>";
			document.getElementById("poFetch").style.display="table-cell";
			document.getElementById("recvendoridRow").style.display="table-row";
			document.getElementById("reservationFetch").style.display="none";
			document.getElementById("matDocFetch").style.display="none";
			showlist();
		} else if(listitem=='Goods Issue') {
			document.getElementById('listitem').innerHTML="<select name='refDocType' id='refDocType'  onchange='showTable(this.value)'><option value='Others' <%=s2%>>OTHERS</option> </select>";
			document.getElementById("poFetch").style.display="none";
			document.getElementById("recvendoridRow").style.display="table-row";
			document.getElementById("reservationFetch").style.display="table-cell";
			document.getElementById("matDocFetch").style.display="none";
			document.getElementById('uploadExcelTr').style.display='none';
			document.getElementById('excelLocationRow').style.display='none';
			document.getElementById('excelStoreRow').style.display='none';
			showlist();
		} else if(listitem=='Transfer Posting') {
			document.getElementById('listitem').innerHTML="<select name='refDocType' id='refDocType'  onchange='showTable(this.value)'><option value='Others'  <%=s2%> >OTHERS</option> </select>";
			document.getElementById("poFetch").style.display="none";
			document.getElementById("recvendoridRow").style.display="table-row";
			document.getElementById("reservationFetch").style.display="table-cell";
			document.getElementById("matDocFetch").style.display="none";
			document.getElementById('uploadExcelTr').style.display='none';
			document.getElementById('excelLocationRow').style.display='none';
			document.getElementById('excelStoreRow').style.display='none';
			showlist();
		} else if(listitem=='Return Delivery'){
			document.getElementById('listitem').innerHTML="<select name='refDocType' id='refDocType'  onchange='showTable(this.value)'><option value='Others' <%=s2%>>OTHERS</option><option value='Purchase Order' <%=s1%> >PURCHASE ORDER</option> </select>";
			document.getElementById("poFetch").style.display="none";
			document.getElementById("reservationFetch").style.display="none";
			document.getElementById("matDocFetch").style.display="table-cell";
			populateVendorAndMovementTypesData1();
		}else{
			document.getElementById('listitem').innerHTML="<select name='refDocType' id='refDocType'><option value='Material Document'>Material Document</option> </select>";
			document.getElementById("poFetch").style.display="none";
			document.getElementById("recvendoridRow").style.display="table-row";
			document.getElementById("reservationFetch").style.display="none";
			document.getElementById("matDocFetch").style.display="table-cell";
			document.getElementById('uploadExcelTr').style.display='none';
			document.getElementById('excelLocationRow').style.display='none';
			document.getElementById('excelStoreRow').style.display='none';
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
						timeout:   5000 
					});
		<%		}
			String transtype			=	"";
			String transSpecification   =	"";
			if(session.getAttribute("transactionspecification")!=null)
			{
				transtype				=	session.getAttribute("transactionspecification").toString();
				transSpecification = session.getAttribute("transactionspecification").toString();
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
		<%if(transSpecification.equals("Goods ReceiveOthers") || transSpecification.equals("Goods Receive")){%>
			document.getElementById("checkBoxLbl").style.display = "none";
			
		<%}%>
		populateVendorAndMovementTypesData1();
	};
	
	function resetValidations() {
		
		$('#movementTypeId').removeClass('validate[required]');
		$('#paymentMode').removeClass('validate[required]');
		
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
		String recId	=	request.getAttribute("grnothersreceiptId").toString();
		String[] args= recId.split("-"); 
		String randomNo = args[0];
		String grnrecId  = args[1];%>
		printFile1('<%=grnrecId%>','<%=randomNo%>');
	<%}%>
	function printFile(receiptId){
		wind = window.open("Prints/GRPurchaseOrder"+receiptId+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
		wind.window.focus();
	}
	function printFile1(receiptId,randomNo){
		wind = window.open("Prints/"+randomNo+"GROthers"+receiptId+".pdf","Report2","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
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
				
				if(document.getElementById('saleRate'+line).value!=null){
					totMrpRate(document.getElementById('saleRate'+line).value,line);
				}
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
				if($('#transaction').val()=="Goods Receive" && $('#refDocType').val()=="Others")
					getCalculationForGRNOthers(line);
				else
					getCalculation(line);
			}
		}
	}
									
	function getCalculation(line) {
		var valid;	
		if(document.getElementById('lineNo'+line).checked){
			valid="on";
		}else{
			valid="off";
		}
		if(valid=="off"){
			document.getElementById("qtyreceived"+line).readOnly = true;
			document.getElementById("freeQuantity"+line).readOnly = true;
			document.getElementById("pack"+line).readOnly = true;
			document.getElementById("rate"+line).readOnly = true;
			document.getElementById("expirydate"+line).readOnly = true;
			document.getElementById("batchNo"+line).readOnly = true;
			document.getElementById("dateofpro"+line).readOnly = true;
			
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
			document.getElementById("qtyreceived"+line).readOnly = true;
			document.getElementById("freeQuantity"+line).readOnly = true;
			document.getElementById("pack"+line).readOnly = true;
			document.getElementById("rate"+line).readOnly = true;
			document.getElementById("expirydate"+line).readOnly = true;
			document.getElementById("batchNo"+line).readOnly = true;
			document.getElementById("dateofpro"+line).readOnly = true;
			
			$('#qtyreceived'+line).addClass("input_field_medium validate[required]");
			$('#pack'+line).addClass("input_field_medium validate[required]");
			$('#rate'+line).addClass("input_field_medium validate[required]");
			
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
			
			
			
		}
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
		var selectedSize = 0;
		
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
					 selectedSize++;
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
		if((size-1)!=selectedSize)
			document.getElementById('totAmt').value   = n2.toFixed(2); 
		else{
			var handlingCharges = 0;
			var frieght = 0;
			if(document.getElementById('handlingCharges').value!="")
				handlingCharges = document.getElementById('handlingCharges').value;
			if(document.getElementById('others').value!="")
				frieght = document.getElementById('others').value;
			document.getElementById('totAmt').value   = (parseFloat(n2)+parseFloat(handlingCharges)+parseFloat(frieght)).toFixed(2);
		}
	}
	function getCalculationForGRNOthers(line) {
		var valid;	
			
		if(document.getElementById('goodreceiveothers')!=null){
			var size 		=	document.getElementById('goodreceiveothers').rows.length-1;
			var totalAmount =	0;
			var discountAmt =	0;
			var vat 		=	0;
			var amount 		=	0;
			var serviceVat	=	0;
			var totAfterDisc=	0;
			var sgst        =   0;
			var cgst        =   0;
			var igst        =   0; 
			var lineIdArray=[];
			$('#goodreceiveothers tr').each(function() {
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
				if(document.getElementById('grnoother'+i)!=null && document.getElementById('grnoother'+i).checked){
					if(document.getElementById('saleRate'+i).value != "") {
				
						if(document.getElementById('qtyreceived'+i).value!="" && document.getElementById('purchaseRate'+i).value!="" && document.getElementById('purchaseRate'+i).value!=null){
							amount	=	parseFloat(document.getElementById('qtyreceived'+i).value)*parseFloat(document.getElementById('purchaseRate'+i).value);
						}
						totalAmount	=	parseFloat(totalAmount)+parseFloat(amount);
						if(document.getElementById('discount'+i).value!=""){
							discountAmt    = parseFloat(discountAmt)+parseFloat(document.getElementById('discount'+i).value);
						}
						//added grn
						if(document.getElementById('sgstAmt'+i).value!=""){
							sgst    = parseFloat(sgst)+parseFloat(document.getElementById('sgstAmt'+i).value);
						}
						if(document.getElementById('cgstAmt'+i).value!=""){
							cgst    = parseFloat(cgst)+parseFloat(document.getElementById('cgstAmt'+i).value);
						}
						if(document.getElementById('igstAmt'+i).value!=""){
							igst    = parseFloat(igst)+parseFloat(document.getElementById('igstAmt'+i).value);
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
	}
	function performCalculations(line){
		getTotQty(line);
		getPurcPriceByPurcRate(line);
		getSalePriceBySaleRate(line);
	}
	function getPurcPriceByPurcRate(line){
		var decimal=  /^[-+]?[0-9]+\.[0-9]+$/;  
		var integer =  /^[0-9\ ]+$/;
		var purcRate = document.getElementById('purchaseRate'+line).value;
		if(purcRate!=""){
			if(purcRate.match(decimal) || purcRate.match(integer)){ 
				var qtyreceived = document.getElementById('qtyreceived'+line).value;
				if(qtyreceived != "" && purcRate != "") {
					var purcPrice	=	parseFloat(qtyreceived)*parseFloat(purcRate);
					document.getElementById('qtyPrice'+line).value=purcPrice.toFixed(2);
					document.getElementById('qtyPrice'+line).readOnly=true;
					if(document.getElementById('discount'+line).value !="" || document.getElementById('dicountPercentage'+line).value != ""){
						document.getElementById('discount'+line).value = "";
						document.getElementById('dicountPercentage'+line).value = "";
					}
					getGstPercentage(line);
					getCalculationForGRNOthers(line);
				}else{
					alert('Please enter Qty/Purc. rate');
					document.getElementById('purchaseRate'+line).value = "";
				}
			}else{   
				alert('Wrong Format')  
				return false; 
			}
		}
	}
	function getSalePriceBySaleRate(line){
		var decimal=  /^[-+]?[0-9]+\.[0-9]+$/;  
		var integer =  /^[0-9\ ]+$/;
		var saleRate = document.getElementById('saleRate'+line).value;
		if(saleRate!=""){
			if(saleRate.match(decimal) || saleRate.match(integer)){ 
				var qtyreceived = document.getElementById('qtyreceived'+line).value;
				var freeQty = 0;
				if(document.getElementById('freeQuantity'+line).value != "")
					freeQty = document.getElementById('freeQuantity'+line).value;
				if(qtyreceived != "" && saleRate != "") {
					var totalQtyPlusFreeQty = (parseFloat(qtyreceived)+parseFloat(freeQty));
					var salePrice	=	totalQtyPlusFreeQty*parseFloat(saleRate);
					var totalQty = document.getElementById('totQtyWithFreeQty'+line).value
					document.getElementById('salePrice'+line).value=salePrice.toFixed(2);
					document.getElementById('salePrice'+line).readOnly=true;
					var mrp = salePrice/totalQty;
					document.getElementById('mrp'+line).value = mrp.toFixed(2);
					document.getElementById('mrp'+line).readOnly=true;
					getCalculationForGRNOthers(line);
				}else{
					alert('Please enter Qty/Sale rate');
					document.getElementById('saleRate'+line).value="";
				}
			}else{   
				alert('Wrong Format')  
				return false; 
			}
		}
	}
	function getGstPercentage(line){
		if(document.getElementById("cgstId"+line).value!="" && document.getElementById("sgstId"+line).value!=""){
			var cgstSkillsSelect = document.getElementById("cgstId"+line);
			var cgstSelectedText = cgstSkillsSelect.options[cgstSkillsSelect.selectedIndex].text;
			var sgstSkillsSelect = document.getElementById("sgstId"+line);
			var sgstSelectedText = sgstSkillsSelect.options[sgstSkillsSelect.selectedIndex].text;
			if(cgstSelectedText!=sgstSelectedText){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'GRN', 
					message:  'CGST & SGST are not same !!! Please take a look.', 
					timeout:   2000 
				});
			}
		}
		var skillsSelect; 
		var selectedText;
		var sgstAmt;
		var cgstAmt;
		var igstAmt;
		var amount = document.getElementById('qtyPrice'+line).value;
		var discAmt = 0;
		if(document.getElementById('discount'+line).value != ""){
			discAmt = document.getElementById('discount'+line).value;
			amount = parseFloat(amount)-parseFloat(discAmt);
        }else{
			amount = parseFloat(amount);
		}
		var serviceGstTot=amount;
		if(document.getElementById("cgstId"+line).value!="" ){
			 skillsSelect = document.getElementById("cgstId"+line);
			 selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
			cgstAmt= (parseFloat(amount)*parseFloat(selectedText))/100;
			document.getElementById("cgstAmt"+line).value=cgstAmt.toFixed(2);
			serviceGstTot =parseFloat(serviceGstTot)+parseFloat(cgstAmt);
			document.getElementById("serviceGstTot"+line).value=serviceGstTot.toFixed(2);
			document.getElementById('igstId'+line).value="";
			document.getElementById('igstId'+line).disabled=true;
		}else{
			document.getElementById("cgstAmt"+line).value="";
			document.getElementById('igstId'+line).disabled=false;
			serviceGstTot =parseFloat(serviceGstTot);
			document.getElementById("serviceGstTot"+line).value=serviceGstTot.toFixed(2);
		}
		if(document.getElementById("sgstId"+line).value!=""){
			skillsSelect = document.getElementById("sgstId"+line);
			selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
			sgstAmt= (parseFloat(amount)*parseFloat(selectedText))/100;
			document.getElementById("sgstAmt"+line).value=sgstAmt.toFixed(2);
			serviceGstTot =parseFloat(serviceGstTot)+parseFloat(sgstAmt);
			document.getElementById("serviceGstTot"+line).value=serviceGstTot.toFixed(2);
			document.getElementById('igstId'+line).value="";
			document.getElementById('igstId'+line).disabled=true;
		}else{
			document.getElementById("sgstAmt"+line).value="";
			document.getElementById('igstId'+line).disabled=false;
             serviceGstTot =parseFloat(serviceGstTot);
			document.getElementById("serviceGstTot"+line).value=serviceGstTot.toFixed(2);
		}
		if(document.getElementById("igstId"+line).value!="" ){
			skillsSelect = document.getElementById("igstId"+line);
			selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
			igstAmt= (parseFloat(amount)*parseFloat(selectedText))/100;
			document.getElementById("igstAmt"+line).value=igstAmt.toFixed(2);
			serviceGstTot =parseFloat(serviceGstTot)+parseFloat(igstAmt);
			document.getElementById("serviceGstTot"+line).value=serviceGstTot.toFixed(2);
			
			document.getElementById("sgstId"+line).value="";
			document.getElementById("cgstId"+line).value="";
			document.getElementById('sgstId'+line).disabled=true;
			document.getElementById('cgstId'+line).disabled=true;
			document.getElementById("sgstAmt"+line).value="";
			document.getElementById("cgstAmt"+line).value="";
		}else{
			document.getElementById("igstAmt"+line).value="";
			document.getElementById('sgstId'+line).disabled=false;
			document.getElementById('cgstId'+line).disabled=false;
			serviceGstTot =parseFloat(serviceGstTot);
			document.getElementById("serviceGstTot"+line).value=serviceGstTot.toFixed(2);
		}
		getCalculationForGRNOthers(line);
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
			}
		}
	} 
	function getDiscountAmt(line){
		var discountamt=0;
		var n = document.getElementById('qtyPrice'+line).value;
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
            getGstPercentage(line);
			getCalculationForGRNOthers(line);
			
		}
	}
	function getDiscountPercentage(line){
		var discountPer=0;
		var n = document.getElementById('qtyPrice'+line).value;
		var discountAmt=document.getElementById('discount'+line).value;
		if(discountAmt!=""){
			if(discountAmt<=parseFloat(n)){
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
	function closeNoramlProcedure(){
		if(document.getElementById('uploadToExcel').checked){
			document.getElementById('uploadExcelTr').style.display='table-row';
			document.getElementById('excelLocationRow').style.display='table-row';
			document.getElementById('excelStoreRow').style.display='table-row';
			document.getElementById('grnOthersExcelFooter').style.display='table-row';
			document.getElementById('savefooter3').style.display='none';
		}else{
			document.getElementById('uploadExcelTr').style.display='none';
			document.getElementById('excelLocationRow').style.display='none';
			document.getElementById('excelStoreRow').style.display='none';
			document.getElementById('grnOthersExcelFooter').style.display='none';
			document.getElementById('savefooter3').style.display='table-row';
		}
		populateVendorAndMovementTypesData1();
	}
	function clearVendorAndMovementType(){
		var vendorCombo=document.getElementById("recvendorid");
		vendorCombo.options.length=0;
		vendorCombo.options[0] = new Option('Select','');
		var mmtCombo=document.getElementById("movementTypeId");
		mmtCombo.options.length=0;
		mmtCombo.options[0] = new Option('Select','');
	}
	function populateVendorAndMovementTypesData1(){
		var vendorCombo=document.getElementById("recvendorid");
		vendorCombo.options.length=0;
		vendorCombo.options[0] = new Option('Select','');
		var mmtCombo=document.getElementById("movementTypeId");
		mmtCombo.options.length=0;
		mmtCombo.options[0] = new Option('Select','');
		
			<% 	try {
				String 	vendId="";
			    if(request.getAttribute("vendId")!=null){
					vendId=(String)request.getAttribute("vendId");         
				}	
				 if(vendorHt!=null){
					Hashtable ht = util.getVendorListForOthers();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					String id=""; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = listOfIds.get(i).toString();
						desc = ht.get(id).toString();%>
						var objOption1 = document.createElement('option') ;  
						objOption1.text="<%=desc%>"; 
						objOption1.value="<%=id%>";
						<%	if(id.equals(vendId)){%>
						   objOption1.selected=true;
						<%}%>
						vendorCombo.options.add(objOption1);
					<% 	}} 
				}catch(Exception ex){ex.printStackTrace();}   %>
			<% 	try {
					if(movementTypeList!=null && movementTypeList.size()>0){
						String id=""; String desc="";
						Iterator it = movementTypeList.iterator();
						while(it.hasNext()){
							GoodsInventoryReceivedInputVO viVO1=(GoodsInventoryReceivedInputVO)it.next();
							id = viVO1.getMovementTypeId();
							desc = viVO1.getMovementTypeDesc();%>
							var objOption1 = document.createElement('option') ;  
							objOption1.text="<%=desc%>"; 
							objOption1.value="<%=id%>";
							<%if(id.equals("1039")){%>
								objOption1.selected=true;
							<%}%>
							mmtCombo.options.add(objOption1);
			<%}}}catch(Exception ex){ex.printStackTrace();}   %>
		
		
				
	}
	function populateVendorAndMovementTypesData(){
		var vendorCombo=document.getElementById("recvendorid");
		vendorCombo.options.length=0;
		vendorCombo.options[0] = new Option('Select','');
		var mmtCombo=document.getElementById("movementTypeId");
		mmtCombo.options.length=0;
		mmtCombo.options[0] = new Option('Select','');
		if(document.getElementById('uploadToExcel').checked){
			<% 	try {
					if(vendorHt!=null){
					ArrayList listOfIds =(ArrayList)vendorHt.get("Ids");
					String id=""; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = listOfIds.get(i).toString();
						desc = vendorHt.get(id).toString();%>
						var objOption1 = document.createElement('option') ;  
						objOption1.text="<%=desc%>"; 
						objOption1.value="<%=id%>";
						vendorCombo.options.add(objOption1);
					<% 	}} 
				}catch(Exception ex){ex.printStackTrace();}   %>
			<% 	try {
					if(movementTypeList!=null && movementTypeList.size()>0){
						String id=""; String desc="";
						Iterator it = movementTypeList.iterator();
						while(it.hasNext()){
							GoodsInventoryReceivedInputVO viVO1=(GoodsInventoryReceivedInputVO)it.next();
							id = viVO1.getMovementTypeId();
							desc = viVO1.getMovementTypeDesc();%>
							var objOption1 = document.createElement('option') ;  
							objOption1.text="<%=desc%>"; 
							objOption1.value="<%=id%>";
							<%if(id.equals("1039")){%>
								objOption1.selected=true;
							<%}%>
							mmtCombo.options.add(objOption1);
			<%}}}catch(Exception ex){ex.printStackTrace();}   %>
		}
		
				
	}
	function validator(file){
		var ext = file.split(".").pop();
		switch(ext)
		{
			case 'xls':
				break;
			case 'xlsx':
				break;
			default:
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Goods Receive', 
					message:  'This is not an allowed file type.', 
					timeout:   2500 
				});
				$('#file').val('');
		}
	}
	function downloadSampleTemplate(target){
		document.goodsinventory.dispatch.value=target;
		document.goodsinventory.submit();
	}
	function toggleCheckBox(){
		var a=document.getElementById('goodreceiveotherslen').value;
		var b;
		if(document.getElementById('checkAll').checked){
			for(b=1; b <= a;b++){
				if(document.getElementById('lineNo'+b)){
					document.getElementById('lineNo'+b).checked = true;
					getCalculation(b);
				}
			}
		}else{
			for(b=1; b <= a;b++){
				if(document.getElementById('lineNo'+b)){
					document.getElementById('lineNo'+b).checked = false;
					getCalculation(b);
				}
			}
		}
	}
	function checkPurchaseRate(purchaseValue,line){
		 if(purchaseValue!=""){
			 var salePrice = document.getElementById("saleRate"+line).value;
			  if(salePrice!="" && (parseFloat(salePrice)<parseFloat(purchaseValue))){
			    jQuery.blockUI( { 
					theme:     true, 
					title:    'goods Receive', 
					message:  'purchase rate should be less than or equal to sale rate', 
					timeout:   3000 
				}); 
				document.getElementById("purchaseRate"+line).value = "";
			  }	 
		 }
	}
	function checkAllForGRNOthers(){
		var grnOthersTblLen=document.getElementById('goodreceiveotherslen').value;
		var b;
		if(document.getElementById('checkAllForOthers').checked){
			for(b=1; b <=grnOthersTblLen;b++){
				if(document.getElementById('grnoother'+b)){
					document.getElementById('grnoother'+b).checked = true;
					getCalculationForGRNOthers(b);
					removeMandatoryField(document.getElementById('grnoother'+b).checked,b);
				}
			}
		}else{
			for(b=1; b <= grnOthersTblLen;b++){
				if(document.getElementById('grnoother'+b)){
					document.getElementById('grnoother'+b).checked = false;
					getCalculationForGRNOthers(b);
					removeMandatoryField(document.getElementById('grnoother'+b).checked,b);
				}
			}
		}
	}
	$(document).ready(function(){
		$("#goodsinventory").validationEngine();
	});

	function checkMaterialWithSamePrice(price,matId,id){
		
			var lineIdArray=[];
			$('#goodreceiveothers tr').each(function() {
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
			var orgMatId = document.getElementById("materialid"+id).value;
			var orgPrice = document.getElementById("purchaseRate"+id).value;
			var currentRow = id;
			for(var i=maxLineNumOfTable;i>=minLineNumberOfTable;i--){
				if(document.getElementById("materialid"+i).value!=null &&document.getElementById("purchaseRate"+i).value!=null){
					var tmpMatId = document.getElementById("materialid"+i).value;
					var tmpPrice = document.getElementById("purchaseRate"+i).value;
					if(currentRow!=i && tmpMatId!=null && tmpMatId!="" &&tmpPrice!=null && tmpPrice!="" && (orgMatId==tmpMatId && orgPrice==tmpPrice)){
						alert("Same material with same price already exists");
						document.getElementById("purchaseRate"+currentRow).value="";
						break;
					}
				}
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
</head>
<body >
<div id="content">            
<div id="wrapper">
<div id="titletxt" style="">
<h3>Inventory</h3>    
</div> 
<form name="goodsinventory" id="goodsinventory" action="goodsreceivedExcel.do" method="post" enctype="multipart/form-data">
<div id='xxx' style="" height="500"  width="400">
<table width=100%>
<div style=" border:solid;border-width:thin;border-color:#99B8CA">
<input type="hidden" name="dispatch" id="dispatch" />
<%	if(request.getAttribute("grnNo")!=null){%>
		<input type="hidden" name="materialdocid" id="materialdocid" value='<%=request.getAttribute("grnNo")%>' />
<%	}if(request.getAttribute("transactionId")!=null){%>
		<input type="hidden" name="transactionId" id="transactionId" value='<%=request.getAttribute("transactionId")%>' />
<%	}%>
							
<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />	
<table width=100%>												
<TBODY>


<tr>
	<td align="right">Transaction <span class="mandatory">*</span></td>
	<td width="50%">
		<label>
			<select name="transaction" id="transaction" onchange="changelist(this.value)" class="input_field_mdropdown validate[required]" >
				<option value="">SELECT</option>
			<!--	<option value="Cancellation" <%if(transtype.equals("Cancellation")){out.println("selected");}%>>CANCELLATION</option>
				<option value="Display" <%if(transtype.equals("Display")){out.println("selected");}%>>DISPLAY</option> 
				<option value="Goods Issue" <%if(transtype.equals("Goods Issue")){out.println("selected");}%>>GOODS ISSUE</option> -->
				<option value="Goods Receive" <%if(transtype.equals("Goods Receive")){out.println("selected");}%>>GOODS RECIEVE</option>
				<!--<option value="Return Delivery" <%if(transtype.equals("Return Delivery")){out.println("selected");}%>>RETURN DELIVERY</option>
				<option value="Transfer Posting" <%if(transtype.equals("Transfer Posting")){out.println("selected");}%>>TRANSFER POSTING</option> -->
				
			</select>
		</label>
		
	</td>
</tr>


<tr>
	<td align="right">Ref. Doc Type</td>
	<td id='listitem' name='listitem'>
		<label><select name="refDocType" id="refDocType">
			<option >Select </option>
		</select></label>
		<input type="checkbox" id="uploadToExcel" name="uploadToExcel" onclick ="closeNoramlProcedure()">Excel
	</td>
</tr>
<tr id="uploadExcelTr" name="uploadExcelTr" style="display:none;">
		<td align="right">
			<span id="id_excel" >Excel<span class="mandatory">*</span></span>
		</td>
		<td class="fileUpload btn">
			<input type="file" name="file" id="file" onchange='validator(this.value)'/>
			<a href="#" onclick="downloadSampleTemplate('downloadSampleExcelTemplate')">Sample Template</a>
		</td>
</tr>
<tr id="excelLocationRow" style="display:none;">
	<td align="right">Location<span class="mandatory">*</span></td>
	<td width="69" align="left">
		<select name="locationIdForExcel" id="locationIdForExcel" class="input_field_ldropdown validate[required]" onchange="getStores(this.value,'storeIdForExcel')">
			<option value="" >Select</option>
		 <%	try {
										Hashtable ht		= 	util.getLocationList();
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										Integer id			=	0;
										String desc			=	"";
										if(listOfIds != null && listOfIds.size()>0){
											int listOfIdsSize	=	listOfIds.size();
											for(int i=0;i<listOfIdsSize;i++) {
												id 			= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 		= 	ht.get(id).toString();	%>
												<option value="<%=id%>"> <%=desc%></option>					 
							<%				}
										}ht.clear();
									}catch(Exception ex) {
										ex.printStackTrace();
									} 	%>									
		</select>
	</td>
	
</tr>
<tr id="excelStoreRow" style="display:none;">
	<td align="right">Store<span class="mandatory">*</span></td>
	<td width="69" align="left">
		<select name="storeIdForExcel" id="storeIdForExcel" class="input_field_mdropdown validate[required] " style="width:55%">
			
			 <%try {
			ArrayList listOfIds =(ArrayList)storeHt.get("Ids");
			int id=0; String desc="";
			for(int i=0;i<listOfIds.size();i++){
				id = Integer.parseInt(listOfIds.get(i).toString());
				desc = storeHt.get(id).toString();
				if(id!=0){%>
				<option value='<%=id%>' selected><%=desc%></option>
				
				<% 	}} 
			}catch(Exception ex){ex.printStackTrace();}		%>
		</select>
	</td>
</tr>
<tr  id='enterno' name='enterno'>
	<td align="right">Enter No.</td>
	<td>
		<input type="text" name="poid" id="poid" readOnly class="input_field_medium validate[required]"  value="<%=invoiceid%>" maxlength='14'  />
		&nbsp;&nbsp;<input type='button' id="poFetch" name="poFetch"  value="PO Fetch"  onclick="window.open('purchaseOrderSearch.jsp','_blank','width=850,height=650')" />
		&nbsp;&nbsp;<input type='button' id="reservationFetch" name="reservationFetch" value="Reservation Fetch"  onclick="window.open('reservationSearch.jsp','_blank','width=850,height=650')" />
		&nbsp;&nbsp;<input type='button' id="matDocFetch" name="matDocFetch" value="Mat Doc id Fetch"  onclick="window.open('materialDocumentIDSearch.jsp','_blank','width=850,height=650')" />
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
				{ moveid=request.getAttribute("resmovementtypeid").toString(); }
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
				<% 	}else if(transSpecification.equals("Goods ReceiveOthers") && viVO1.getMovementTypeId().equals("1039")){%>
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

		<% try{
			Hashtable ht= util.getVendorListForOthers();
			ArrayList listOfIds =(ArrayList)ht.get("Ids");
			String id=""; String desc="";
				//System.out.println("lll-->"+listOfIds.size());
			for(int i=0;i<listOfIds.size();i++)
			{
				id = listOfIds.get(i).toString();
				desc = ht.get(id).toString();%>
				<option value="<%=id%>" ><%=desc%></option> 
			
			<% 	}
			}catch(Exception ex){ex.printStackTrace();} %>

		</select>
	</td>   
</tr>
<tr  id='ddate' name='ddate' style='display:table-row'>
	<td align="right" >Document Date<span class="mandatory">*</span></td>
	<td>
		<label>
			<% 
				SimpleDateFormat sdf  = new SimpleDateFormat("dd/MM/yyyy");
				Date d = new Date();
				String today = sdf.format(d);
			%>
			<input name="documentdate" type="text" id="documentdate"   size="15" readOnly value="<%=today%>"    />&nbsp;
		</label>
	</td>
</tr>
<tr  id='pdate' name='pdate' style='display:table-row'>
	<td  align="right">Posting Date<span class="mandatory">*</span></td>
	<td><input name="postingdate" type="text" size="15"   id="postingdate" readOnly value="<%=today%>"/>&nbsp;</td>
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
				deliveryno= "0";     
			}%>
	<td><input Type='text' name='deliveryno' id='deliveryno' size='10'  maxlength='30' onblur="checkIsInvoiceNoExist(this.value)" value="<%=deliveryno%>" ></td> 	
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
	<td><textarea name='remarks' id='remarks'><%=fremarks%></textarea></td>
</tr>
<tr>
	<td align="right">Payment Mode<span class="mandatory">*</span></td>
	<td><SELECT id="paymentMode" name="paymentMode" class="input_field_mdropdown validate[required]">
		<option  value="">Select</option>
		<option value="CASH"> Cash</option>
		<option value="CREDIT" selected="true" >Credit</option>
		<option value="CONSIGNMENT">Consignment</option>
		</SELECT></td>
</tr>
<tr id='searchfooter' name='searchfooter' style="display:table-row">
	<TH class=tblFooters align=right 	  colSpan=2>
		
		<input name="save" type=submit value=Search onclick=" set('fetchGoodsReceived');return resetValidations();"/> &nbsp;
		<input id="reset" name="reset" type="submit" value="Reset" style="display:none" onclick="setReset('reset');return resetValidation();" />&nbsp;
		<html:hidden property="dispatch" value=""/>
	</TH>
</tr>

<tr id='savefooter' name='savefooter'>
	<td style="display:none" class=tblFooters align="right"  colspan=2 > 
		<input name="Search" type="submit" value="Execute" onclick="return set('fetchGoodsReceived');" /> &nbsp;
		<input id="reset" name="reset" type="submit" value="Reset" style="display:none" onclick="setReset('reset');return resetValidation();" />&nbsp;  
	</td>
</tr>

<tr id='savefooter2' name='savefooter2' style="display:none">
	<TH class=tblFooters align=right colSpan=2> 
		<input name="Search" type=submit value=Search onclick="return set('fetchGoodsReceived');"/> &nbsp;
		<input id="reset" name="reset" type="submit" value="Reset" style="display:none" onclick="setReset('reset');return resetValidation();" />&nbsp; 
	</TH>
</tr>
<tr id='savefooter3' name='savefooter3' style="display:none">
	<td class=tblFooters align=center   colSpan=2> 
	    <%if(request.getAttribute("directgrnapproval")!=null){%>
		&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input name="Search" align=right type="submit" style="display:none" value="Execute" onclick=" set('fetchGoodsReceived');"/> &nbsp;
		<!--<input id="reset" name="reset" type="submit" value="Reset"  style="display:none" onclick="setReset('reset');return resetValidation();" />&nbsp;  -->
		<%}else{%>
		  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<input name="Search" align=right type="submit" value="Execute" onclick=" set('fetchGoodsReceived');"/> &nbsp;
		
		<%}%>
	</td>
</tr>
<tr id='grnOthersExcelFooter' name='grnOthersExcelFooter' style="display:none">
	<td class="tblFooters" align="right"   colSpan=2> 
		<input name="importExcel" id="importExcel" type="submit" class="addPointerEvents" value="Import" onclick="return validateAndSave('saveGROthersExcelData');"/> 
	</td>
</tr>
</tr>
<tr>
	<td colspan="2">
	<%	if(session.getAttribute("transactionspecification")!=null)
		if(session.getAttribute("transactionspecification").equals("Goods ReceiveOthers"))
		if(session.getAttribute("transactionitem")!=null)
		if(session.getAttribute("transactionitem").equals("Goods Receive")){%>
		<div style="width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
				<table width="100%" style="border:solid;border-width:thin;" id='goodreceiveothers' name='goodreceiveothers'>
					<tr class="hder">
						<th width="15" height="25"><input type="checkbox" id="checkAllForOthers" name="checkAllForOthers" onclick ="checkAllForGRNOthers()" /></th>
						<th width="88" align="center"><p>Material Desc</p></th>
						<th width="40" align="center">Pack Size<span class="mandatory">*</span></th>
						<th width="50" align="center">Quantity<span class="mandatory">*</span></th>
						<th width="71" align="center">Sale Rate(MRP)<span class="mandatory">*</span></th>
						<th width="71" align="center">Purc. Rate<span class="mandatory">*</span></th>
						<th width="31" align="center">Batch No.<span class="mandatory">*</span></th>
						<th width="50" align="center">Free Qty</th>
						<th width="31" align="center">Expiry Date<span class="mandatory">*</span></th>
						<th width="76" align="center">MRP Amt.(Unit Cost)<span class="mandatory">*</span></th>
						<th width="76" align="center">CGST(%)</th>
						<th width="76" align="center">CGST Amt</th>
						<th width="76" align="center">SGST(%)</th>
						<th width="76" align="center">SGST Amt</th>
						<th width="69" align="center"  >Location</th>
						<th width="49" align="center" >Store</th>
						<th width="70" align="center" >UOM</th>
						<th width="70" align="center" >Material Group</th>
						<th width="70" align="center" >HSN Code</th>
						<th width="71" align="center" >Total Qty</th>
						<th width="71" align="center" >Purc. Price<span class="mandatory">*</span></th>
						<th width="71" align="center" >Sale Price<span class="mandatory">*</span></th>
						<th width="31" align="center" >Date of Production<span class="mandatory">*</span></th>
						<th width="76" align="center" >Discount in %</th>
						<th width="76" align="center" >Discount Amt.</th>
						<th width="76" align="center" >IGST(%)</th>
						<th width="76" align="center" >IGST Amt</th>
						<th width="93" align="center" >Service with GST</th>
						<th style="display:none;">Add</th>
					</tr>
					<tbody >
						<%	try {
								HttpSession session2=request.getSession(false);
								ArrayList al11=new ArrayList();%>
								<tr>
									<td width="15" height="25">
										<input type="checkbox" id="grnoother1" name="grnoother1" checked="true" onclick="removeMandatoryField(document.getElementById('grnoother1').checked,1);getCalculationForGRNOthers(1);"/>
										<input type='hidden' id='goodreceiveotherslen' name='goodreceiveotherslen' value="1"/>
										<input type='hidden' id='goodsReceiveOthersTblLen' name='goodsReceiveOthersTblLen' value="1"/>
									</td>
									<td  width="112" align="center">
										<table>
											<tr>
												<td><input type='button'  value="..."  onclick="getmaterial('1');" /></td>
												<td><input type='text' id='materialname1' name='materialname1' style="width:225"  readonly /></td>
												<input type='hidden' id='materialid1' name='materialid1'/>
												<input type='hidden' name='materialdesc1' id='materialdesc1'/>
											</tr>
										</table>
									</td>
									<td width="50" align="center"><input type="number"  min="1"  id="pack1" name="pack1" onblur="performCalculations(1)"  style="width:60"  onKeyPress="if(this.value.length==10) return false;" oninput="validity.valid ||(value='');" class='input_field_medium validate[required]' /></td>
									<td width="50" align="center"><input type="number"  onKeyPress="if(this.value.length==10) return false;" size="8" min="1"  id="qtyreceived1" name="qtyreceived1"  maxlength="4" style="width:60" oninput="validity.valid ||(value='');" onblur="performCalculations(1)" class='input_field_medium validate[required]'/></td>
									<td width="50" align="center"><input type="number"  onKeyPress="if(this.value.length==10) return false;" min="0" step="0.01" id="saleRate1" name="saleRate1"  style="width:60" oninput="validateInput(this)" onblur="getSalePriceBySaleRate(1)" size="8" maxlength="8" class='input_field_medium validate[required]'/></td>
									<td width="50" align="center"><input type="number" onKeyPress="if(this.value.length==10) return false;" min="0" step="0.01" id="purchaseRate1" name="purchaseRate1" oninput="validateInput(this)" onblur="getPurcPriceByPurcRate(1);checkPurchaseRate(this.value,1);" style="width:60" size="8" maxlength="8" class='input_field_medium validate[required]' /></td>
									<td width="10" align="center"><input type="text"  id="batchNo1" name="batchNo1" maxLength="30" class='input_field_medium validate[required]' onBlur="checkDuplicateBatchNo(this.value,this.id,1)"/></td>
									<td width="50" align="center"><input type="number" onKeyPress="if(this.value.length==10) return false;"  min="1" style="width:60"  id="freeQuantity1" name="freeQuantity1"  maxlength="8" oninput="validity.valid ||(value='');" onblur="performCalculations(1)" /></td>
									<td><input name="expirydate1" type="text" id="expirydate1" class="term input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker" size="10" value="" onBlur="$('#expirydate1').validationEngine('validate');" oninput="dateFormat2(this.value)"/></td>
									<td width="50" align="center"><input type="number" onKeyPress="if(this.value.length==10) return false;" min="0" step="0.01" size="8" id="mrp1" name="mrp1"  oninput="validity.valid ||(value='');" style="width:60" maxlength="8" class='input_field_medium validate[required]'/></td>
									<td width="30" align="center">
									<select name="cgstId1" id="cgstId1" style="width:60" class="input_field_mdropdown" onChange="getGstPercentage(1)">
												<option value="">Select</option>
										<% try{
												ArrayList listOfIds =(ArrayList)cgstHt.get("Ids");
												int id=0; double desc=0.00;
												for(int j=0;j<listOfIds.size();j++){
													id = Integer.parseInt(listOfIds.get(j).toString());
													desc = Double.parseDouble(cgstHt.get(id).toString());%>
													<option value="<%=id%>"> <%=df.format(desc)%> </option>
												
												<%}}catch(Exception ex){ex.printStackTrace();} %>	
											</select>
									</td>
									<td><input type="text"  id="cgstAmt1" style="width:60" class="input_field_small" name="cgstAmt1" readonly value="" /></td>
									<td width="30" align="center">
											<select name="sgstId1" id="sgstId1" style="width:60" class="input_field_mdropdown" onChange="getGstPercentage(1)">
											<option value="">Select</option>
										<% 	try{
												ArrayList listOfIds =(ArrayList)sgstHt.get("Ids");
												int id=0; double desc=0.00;
												for(int j=0;j<listOfIds.size();j++){
													id = Integer.parseInt(listOfIds.get(j).toString());
													desc = Double.parseDouble(sgstHt.get(id).toString());%>
													<option value="<%=id%>"  > <%=df.format(desc)%> </option>
												
												<%}}catch(Exception ex){ex.printStackTrace();} %>	
											</select>
									</td>
									<td><input type="text" class="input_field_small" style="width:60" id="sgstAmt1" name="sgstAmt1" readonly value="" /></td>
									<td width="69" align="center" >
										<select  name="locationidnew1" id="locationidnew1" class="input_field_mdropdown validate[required]" tabindex="-1" onchange="getStoresGrGoods(this.value,'recotherstoreid1')">
											<option value="" >Select</option>
										  <% 
										 ArrayList al1loc=new ArrayList();
										  if(session.getAttribute("InventoryLocationList")!=null)
										  {	
											al1loc=(ArrayList)session.getAttribute("InventoryLocationList");  
											if(al1loc.size()>0 && al1loc!=null){
												Iterator it3 = al1loc.iterator();
												while(it3.hasNext()){
													GoodsInventoryReceivedInputVO viVO14=(GoodsInventoryReceivedInputVO)it3.next(); 
													if(Integer.parseInt(viVO14.getLocationid())==loginUserLocationId){%>
														<option value="<%=viVO14.getLocationid()%>" selected><%=viVO14.getLocation()%></option>
												<%	}else{%>
														<option value="<%=viVO14.getLocationid()%>"><%=viVO14.getLocation()%></option>

												<% }} } }  %>											
										</select>
									</td>
									<td width="53" align="center" >
										<select  name="recotherstoreid1" tabindex="-1" id="recotherstoreid1" class="input_field_mdropdown validate[required]" onchange="getStoreCheck2(document.getElementById('materialid1').value,1)">
											<option value="">Select</option>
										</select>
									</td>
									<td width="67" align="center"  >
										<input type='text' id='uomdesc1' tabindex="-1" name='uomdesc1' size='11' readonly/>
										<input type='hidden' name='uomid1' id='uomid1'/> 
									</td>
									<td width="71" align="center" >
										<input  type='text' id='matgrpdesc1' tabindex="-1" name='matgrpdesc1' size='11' readonly />
										<input type='hidden' id='matgrpid1' name='matgrpid1' />
									</td>
									<td width="71" align="center">
										<input tabindex="-1" type='text' id='hsnCode1' name='hsnCode1' readonly/>
									</td>
									<td width="50" align="center"><input tabindex="-1"  type="number" onKeyPress="if(this.value.length==10) return false;"  min="1" id="totQtyWithFreeQty1" name="totQtyWithFreeQty1"  readOnly  oninput="validity.valid ||(value='');" maxlength="8" class='input_field validate[required]' /></td>
									<td width="50" align="center"><input  type="number"  onKeyPress="if(this.value.length==10) return false;" tabindex="-1" min="0" step="0.01" id="qtyPrice1" name="qtyPrice1" size="7" oninput="validity.valid ||(value='');" maxlength="8" class='input_field_medium validate[required]'/></td>
									<td width="50" align="center"><input  type="number" onKeyPress="if(this.value.length==10) return false;" tabindex="-1"  min="0" step="0.01" id="salePrice1" name="salePrice1" size="7" oninput="validity.valid ||(value='');" maxlength="8" class='input_field_medium validate[required]'/></td>
									<td width="40" align="center"><input  name="dateofpro1" tabindex="-1" type="text" id="dateofpro1" class="term input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" size="10" value="" onBlur="$('#dateofpro1').validationEngine('validate');" /></td>
									<td width="25" align="center"><input  type="number" onKeyPress="if(this.value.length==10) return false;" tabindex="-1" min="0" step="0.01" size="6" id="dicountPercentage1" name="dicountPercentage1"  oninput="validity.valid ||(value='');" onblur="getDiscountAmt(1)" /></td>
									<td width="25" align="center" ><input type="number" onKeyPress="if(this.value.length==10) return false;" tabindex="-1" min="0" step="0.01" size="6" id="discount1" name="discount1"  oninput="validity.valid ||(value='');" onblur="getDiscountPercentage(1)" value="" /></td>
									<td width="30" align="center" >
											<select  name="igstId1" id="igstId1" tabindex="-1" class="input_field_mdropdown" onChange="getGstPercentage(1)">
											<option value="">Select</option>
										<% 	try{
												ArrayList listOfIds =(ArrayList)igstHt.get("Ids");
												int id=0; double desc=0.00;
												for(int j=0;j<listOfIds.size();j++){
													id = Integer.parseInt(listOfIds.get(j).toString());
													desc = Double.parseDouble(igstHt.get(id).toString());%>
													<option value="<%=id%>"  > <%=df.format(desc)%> </option>
												
												<%}}catch(Exception ex){ex.printStackTrace();} %>	
											</select>
									</td>
									<td><input  type="text" class="input_field_small" tabindex="-1" id="igstAmt1" name="igstAmt1" readonly value="" /></td>
									<td><input  type="text" size="16" maxlength="8" tabindex="-1" id="serviceGstTot1" name="serviceGstTot1"  readonly value="" /></td>
										<input type="hidden" size="10" id="costcenter1" name="costcenter1" />
										<input type="hidden" size="10" id="costamount1" name="costamount1" />
										<input type="hidden" size="10" id="costprofit1" name="costprofit1" />
									</td>
								</tr>
					<%		}catch(Exception e){
								e.printStackTrace();
							}%>
							<tr>
								<TH class="tblFooters" align="center"  colSpan='15' >
								   <input  name="save" style="background: #ebd9a5d4;" type="button" value="Add Row" onclick="addRowToGReceive()"/> 
									<input  align='20' style="background: #51fd26d4;" name="save" id="save" type="button" value="Save" class="addPointerEvents"   onclick="check('saveGoodsReceiveOthersForStockUpdate');"/>
									&nbsp;&nbsp;
								</TH>
							</tr>
					</tbody>
				</table>
				<table id="goodsReceiveOthersTotal" align="left" style="width: 2000;">
					<tr>										
						<td align="right">Grand Total</td>
						<td align="left"><input type="text" id="grandTot" name="grandTot" value="" readonly /></td>										
					</tr>
					<tr>										
						<td align="right">Dis Amt</td>
						<td align="left"><input type="text" id="disTot" name="disTot" value="" readonly /></td>										
					</tr>
					<tr>										
						<td align="right">Tot After Dis</td>
						<td align="left"><input type="text" id="totAfterDisc" name="totAfterDisc" value="" readonly /></td>										
					</tr>
					<tr>										
						<td align="right">CGST Amt</td>
						<td align="left"><input type="text" id="cgstTot" name="cgstTot" value="" readonly /></td>										
					</tr>
					<tr>										
						<td align="right">Sgst_Amt</td>
						<td align="left"><input type="text" id="sgstTot" name="sgstTot" value="" readonly /></td>									
					</tr>
					<tr>										
						<td align="right">Igst_Amt</td>
						<td align="left"><input type="text" id="igstTot" name="igstTot" value="" readonly /></td>										
					</tr>
					<tr>										
						<td align="right">Handling Charges</td>
						<td align="left"><input type="number" step="0.01" id="handlingCharges" name="handlingCharges" value="0.00" oninput="validity.valid ||(value='');" onChange="getHandChar()" /></td>
					</tr>
					<tr>										
						<td align="right">Frieght</td>
						<td align="left"><input type="number" step="0.01" id="others" name="others" value="" oninput="validity.valid ||(value='');" onChange="getOthers()"/></td>
					</tr>
					<tr>										
						<td align="right">Net Amount</td>
						<td align="left"><input type="text" id="totAmt" name="totAmt" value="" readonly />
					</tr>
					<tr>										
						<td align="right"></td>
						<td align="left"><input  align='20' style="background: #51fd26d4;" name="save1" id="save1" type="button" value="Save" class="addPointerEvents"   onclick="check('saveGoodsReceiveOthersForStockUpdate');"/>
					</tr>
				</table>
			</div>
			<script>getStoresGrGoods(document.getElementById('locationidnew1').value,'recotherstoreid1');</script>
<%    			}%>
	</td>
</tr>
<tr>
<td colspan="2"><!-- goods received-->
<%	if(session.getAttribute("transactionspecification")!=null)
	if(session.getAttribute("transactionspecification").equals("Goods Receive"))
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Goods Receive") && session.getAttribute("grnApproval")==null){%>
		<div style="height:1500px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
			<table width="100%" style=" height:35px;border:solid;border-width:thin;" id="grnTableLength" name="grnTableLength" >
				<tr class="hder">
					<th width="15" height="25">&nbsp;</th>
					<th width="88" align="center"><p>Material Desc</p>	  </th>
					<th width="70" align="center">UOM</th>
					<th width="70" align="center">Material Group</th>
					<th width="70" align="center">HSN Code</th>
					<th width="69" align="center">Location</th>
					<th width="49" align="center">Store</th>
					<th width="131" align="center" style="display:none"><p>Stocking Unit Quantity</p>      </th>
					<th width="50" align="center">PO Due Qty</th>
					<th width="50" align="center">Qty Received</th>
					<th width="50" align="center">Free Qty</th>
					<th width="40" align="center">Pack</th>
					<th width="71" align="center">Tot Qty Received</th>
					<th width="71" align="center">Purc.Rate</th>
					<th width="71" align="center">Sale Rate</th>
					<th width="71" align="center">Purc.Price</th>
					<th width="71" align="center">Sale Price</th>
					<th width="76" align="center">MRP Amt.</th>
					<th width="31" align="center">Expiry Date</th>
					<th width="31" align="center" Style="display:none" id="selfexp1">Shelf Life Exp Date</th>
					<th width="31" align="center">Batch No.</th>
					<th width="31" align="center">Date of Production</th>
				     <th width="76" align="center">Discount in %</th>
				   <th width="76" align="center">Discount Amt.</th>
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
									<!--<td width="72" align="center"><%=viVO1.getQuantityOrdered()%>	  </td>-->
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
									<td width="50" align="center"><input type="text" readOnly size="10" id="qtyDelivered<%=viVO1.getLineId()%>" name="qtyDelivered<%=viVO1.getLineId()%>" value="<%=remqty%>"/>
									</td>
									<td width="50" align="center">
										<input name="qtyreceived<%=viVO1.getLineId()%>" type="text" id="qtyreceived<%=viVO1.getLineId()%>" size="10" class="validate[custom[amount]]" onblur="getTotQty(<%=viVO1.getLineId()%>);checkqty(this.value,<%=viVO1.getQuantityOrdered()%>,this.id,<%=viVO1.getQtyReceived()%>);changeAmtBasedOnRecvQty(this.value,<%=viVO1.getQuantityOrdered()%>,<%=viVO1.getDiscountAmt()%>,<%=viVO1.getLineId()%>,<%=viVO1.getSgstamount()%>,<%=viVO1.getCgstamount()%>,<%=viVO1.getIgstamount()%>);"    />
									</td>
									 <td width="40" align="center">
										<input name="freeQuantity<%=viVO1.getLineId()%>" type="text" id="freeQuantity<%=viVO1.getLineId()%>" size="10" class="validate[custom[amount]]" onblur="getTotQty(<%=viVO1.getLineId()%>)"/>
									</td>
									<td width="40" align="center">
										<input name="pack<%=viVO1.getLineId()%>" type="text" id="pack<%=viVO1.getLineId()%>"  onblur="getTotQty(<%=viVO1.getLineId()%>)"/>
									</td>
									<td width="71" align="center">
										<input name="totQtyWithFreeQty<%=viVO1.getLineId()%>" type="text" readOnly id="totQtyWithFreeQty<%=viVO1.getLineId()%>"/>
									</td>
							 <%if(viVO1.getPurchasePrice()!=null){%>
										<td width="71" align="center"><%=viVO1.getPurchasePrice()%></td>
									<%}else{%>
										<td width="71" align="center">0.00</td>
									<%}%> 
									<%if(viVO1.getPurchasePrice()!=null){%>
									   <td style="display:none;">
										<input type="hidden"	id="purcRate<%=viVO1.getLineId()%>"	name="purcRate<%=viVO1.getLineId()%>" value="<%=viVO1.getPurchasePrice()%>" style="display:none;"/>
										</td>
									<%}else{%>
									   <td style="display:none;">
										<input type="hidden"	id="purcRate<%=viVO1.getLineId()%>"	name="purcRate<%=viVO1.getLineId()%>" value='0.00'style="display:none;"/>
										</td>
									<%}%>
									<td width="71" align="center">
										<!--<label> -->
											<input name="rate<%=viVO1.getLineId()%>" type="text" id="rate<%=df.format(viVO1.getLineId())%>"  onblur="totMrpRate(this.value,<%=viVO1.getLineId()%>);checkSalePrice(this.value,<%=viVO1.getLineId()%>);"/>
										<!--</label> -->
									</td>
									<% if(viVO1.getPoAmount()!=null){%>
										<td width="50" align="center"><input type="text" readOnly id="poAmount<%=viVO1.getLineId()%>" name="poAmount<%=viVO1.getLineId()%>" value="<%=df.format(viVO1.getPoAmount())%>"/></td>
									<%} else { %>
										<td width="50" align="center"><input type="text" readOnly id="poAmount<%=viVO1.getLineId()%>" name="poAmount<%=viVO1.getLineId()%>" value="0"/></td>
									<%}%>
									<td width="71" align="center">
										<input type="text" size="10" readonly id="qtyPrice<%=viVO1.getLineId()%>" name="qtyPrice<%=viVO1.getLineId()%>" class='input_field_medium validate[required]' value=''/>
										<!--<input type="hidden" size="10" id="costAmount<%=viVO1.getLineId()%>" name="costAmount<%=viVO1.getLineId()%>"  value='<%=df.format(viVO1.getAmount())%>'/>-->
									</td>
									<td width="76" align="center">
										<input type="text" size="10" readonly id="mrp<%=viVO1.getLineId()%>" name="mrp<%=viVO1.getLineId()%>" class='input_field_medium validate[required]' value='<%=viVO1.getMrp()%>'/>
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
									  <input name="expirydate<%=viVO1.getLineId()%>" class=" term input_field_medium validate[required,custom[custdate],future[now]]text-input datepicker" type="text" id="expirydate<%=viVO1.getLineId()%>" size="10" value="" />
									</td>
									<td width="31" align="center" Style="display:none" id="selfexp2<%=viVO1.getLineId()%>"><input type=text size="10" value="" readonly name="selfexp2value<%=viVO1.getLineId()%>" id="selfexp2value<%=viVO1.getLineId()%>"  />
									</td>
									<td width="31" align="center">
										<input type="text" size="10" maxlength="30" id="batchNo<%=viVO1.getLineId()%>"  class="input_field_medium validate[required]" name="batchNo<%=viVO1.getLineId()%>"  onblur="checkDuplicateBatchNo(this.value,this.id,<%=viVO1.getLineId()%>);"/>
									</td>
									<td> 
										<input name="dateofpro<%=viVO1.getLineId()%>"  class=" term input_field_medium validate[required,custom[custdate],past[now]]text-input datepicker" type="text" id="dateofpro<%=viVO1.getLineId()%>" size="10" value="<%=sdfdate.format(viVO1.getDateOfProduction())%>" />	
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
											<input type=text size="10" id="discount<%=viVO1.getLineId()%>" name="discount<%=viVO1.getLineId()%>"  readOnly="true" value='<%=df.format(viVO1.getDiscountAmt())%>' />
											<input type=hidden size="10" id="origdiscount<%=viVO1.getLineId()%>" name="discount<%=viVO1.getLineId()%>"  display='none' readOnly="true" value='<%=df.format(viVO1.getDiscountAmt())%>'  />
										</td>
								<%	}else{%>
										<td width="64" align="center">
											<input type=text size="10" id="discount<%=viVO1.getLineId()%>" name="discount<%=viVO1.getLineId()%>"  readOnly="true" value="" />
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
									<input name=save type=button value=Save onclick="check('saveGoodsReceive');"/>&nbsp;&nbsp;
								</TH>
							</tr>
					</tbody>
					<input type="hidden" id="grnTotalPrice" name="grnTotalPrice"/>
					<input type="hidden" id="minLineNo" name="minLineNo"/>
					<input type="hidden" id="maxLineNo" name="maxLineNo"/>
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
					<th width="69" align="center">Location</th>
					<th width="49" align="center">Store</th>
					<th width="131" align="center"><p>Stocking Unit Quantity</p> </th>
					<th width="75" align="center">Qty Issued</th>
					<th width="71" align="center">Total Quantity</th>
					<th width="31" align="center">Stock Type</th>
					<th width="31" align="center">Batch No.</th>
					<th width="31" align="center">Batch Qty</th>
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
												<td width="69" align="center"><%=viVO1.getLocation()%>
												</td>
												<td width="49" align="center"><%=viVO1.getStore()%>
												</td>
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
					<th width="131" align="center">Batch No.      </th>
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
						<th width="70" align="center">Unit of Measure</th>
						<th width="70" align="center">Material Group</th>
						<th width="69" align="center">Location</th>
						<th width="49" align="center">Store</th>
						<th width="61" align="center">Vendor</th>
						<th width="131" align="center"><p>Stocking Unit Quantity</p>      </th>
						<th width="75" align="center">Qty Delivered</th>
						<!--<th width="71" align="center">Qty Received</th>-->
						<th width="31" align="center">Stock Type</th>
						<th width="31" align="center">Batch No.</th>
					   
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
														
														<td width="31" align="center"> <%=viVO1.getStocktypeDesc()%></td>
														<td width="31" align="center"><%=viVO1.getBatchNo()%></td>
													   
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
						<th width="70" align="center">Unit of Measure</th>
						
						<th width="69" align="center">Location</th>
						<th width="49" align="center">Store</th>
						
						<th width="131" align="center"><p>Stocking Unit Quantity</p>      </th>
						<th width="75" align="center">Qty Issued</th>
						<th width="71" align="center">Qty Received</th>
						<th width="31" align="center">Stock Type</th>
						<th width="31" align="center">Batch No.</th>
						
						<th width="64" align="center">Profit Center</th>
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
									
									<td width="69" align="center"><%=viVO1.getLocation()%></td>
									<td width="49" align="center"><%=viVO1.getStore()%></td>
									
									<td width="131" align="center"><%=viVO1.getQtyUoE()%></td>
									<td width="75" align="center"><%=viVO1.getQtyDelivered()%></td>
									<td width="71" align="center"><%=viVO1.getQtyReceived()%></td>
									<td width="31" align="center"><%=viVO1.getStocktypeDesc()%>
									</td>
									<td width="31" align="center"><%=viVO1.getBatchNo()%></td>
								  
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
						<th width="70" align="center">Unit of Measure</th>
						
						<th width="69" align="center">Location</th>
						<th width="49" align="center">Store</th>
						
						<th width="31" align="center">Batch No.</th>
					 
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
		<div style="height:1000px;width:100%;overflow:auto; border:solid;border-width:thin;border-color:#99B8CA">
			<table width="100%" style="border:solid;border-width:thin;">
				<tr class="hder" >
					<th width="15" height="25">&nbsp;</th>
					<th width="88" align="center"><p>Material Description</p></th>
					<th width="31" align="center">Batch No.</th>
					<th width="72" align="center"><p>Quantity Ordered</p></th>
					<th width="72" align="center"><p>Free Quantity</p></th>
					<th width="72" align="center"><p>Pack</p></th>
					<th width="70" align="center">Unit of Measure</th>
					<th width="70" align="center">Material Group</th>
					<th width="69" align="center">Location</th>
					<th width="49" align="center">Store</th>
					<th width="61" align="center">Vendor</th>
					<th width="131" align="center">Return Qty</th>
					<th width="75" align="center">Already Return Qty</th>
					<!--<th width="75" align="center">Qty Delivered</th>-->
					<th width="71" align="center">Qty Received</th>
					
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
								GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();
								//String batQty = "util.getBatchQtyFromInventory(viVO1.getMaterialdocid(),viVO1.getMaterialId(),viVO1.getLocationid(),viVO1.getStoreid(),viVO1.getBatchNo(),viVO1.getStocktype())";%>
								<tr>
									<td width="15" height="25" ><input type='checkbox' id='returnreceived<%=i%>' name='returnreceived<%=i%>' checked="checked" /></td>
									<td width="88" align="center"><%=viVO1.getMaterialDesc()%></td>
									<td width="31" align="center"><%=viVO1.getBatchNo()%></td>
									<td width="72" align="center"><%=viVO1.getQuantityOrdered()%></td>
									<td width="72" align="center"><%=viVO1.getFreeQuantity()%></td>
									<td width="72" align="center"><%=viVO1.getPack()%></td>
									<td width="70" align="center"><%=viVO1.getUomdesc()%></td>
									<td width="70" align="center"><%=viVO1.getMaterialGroupDesc()%></td>
									<td width="69" align="center"><%=viVO1.getLocation()%></td>
									<td width="49" align="center"><%=viVO1.getStore()%></td>
									<td width="61" align="center"><%=viVO1.getVendor()%></td>
									<td width="131" align="center">
										<input type='text' id='returnrec_qty<%=i%>' name='returnrec_qty<%=i%>' maxlength="10" size=8   
											onblur="checkReturnQuantity(this.value,document.goodsinventory.qtyOrdered<%=i%>.value,document.goodsinventory.freeQty<%=i%>.value,document.goodsinventory.alreadyRetnQty<%=i%>.value,document.goodsinventory.pack<%=i%>.value,<%=i%>,<%=viVO1.getQtyReceived()%>,<%=viVO1.getBatchNo()%>,'<%=viVO1.getExpDate()%>','<%=viVO1.getMaterialId()%>')"/>
										
										<input type='hidden' id='qtyOrdered<%=i%>' name='qtyOrdered<%=i%>' value="<%=viVO1.getQuantityOrdered()%>"/>
										<input type='hidden' id='freeQty<%=i%>' name='freeQty<%=i%>' value="<%=viVO1.getFreeQuantity()%>"/>
										<input type='hidden' id='alreadyRetnQty<%=i%>' name='alreadyRetnQty<%=i%>' value="<%=viVO1.getAlreadyReturnQty()%>"  />
										<input type='hidden' id='pack<%=i%>' name='pack<%=i%>' value="<%=viVO1.getPack()%>"/>
										
										
									</td>
									<td width="75" align="center"><%=viVO1.getAlreadyReturnQty()%></td>
									<!--<td width="75" align="center"><%=viVO1.getQtyDelivered()%></td>-->
									<td width="71" align="center"><%=viVO1.getQtyReceived()%></td>
									
								</tr>
			<%					i++;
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
						<input name=save type=button value=Save onclick="checkreason('saveReturnDelivery');"/>&nbsp;&nbsp;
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
					Reference No.</b></td>
					<td><input Type='text' name='deliveryno' id='deliveryno' size='10' maxlength='14' value="0"  />
					</td>
				</tr>
			</table>
			<table width="100%" name="gissueothertable" id='gissueothertable' style="border:solid;border-width:thin;">
				<tr>
					<th width="15" height="25">&nbsp;</th>
					<th width="88" align="center"><p>Material Description</p>	  </th>
					<th width="70" align="center">Unit of Measure</th>
					<th width="69" align="center">Location</th>
					<th width="49" align="center">Store</th>
					<th width="131" align="center"><p>Stocking Unit Quantity</p>      </th>
					<th width="31" align="center">Stock Type</th>
					<th width="31" align="center">Batch No.</th>
					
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
									
									<td width="70" align="center" >
										<input type='text' id='uomdesc1' name='uomdesc1' size='11' readonly/>
									</td>
										<input type='hidden' id='matgrpdesc1' name='matgrpdesc1'/> 
										<input type='hidden' id='uomid1' name='uomid1'/>
									</td>
									
									<td width="69" align="center">
										<select name="locationidnew1" id="locationidnew1" onchange="getStoresGrGoods(this.value,'recotherstoreid1')">										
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
								<input name=save type=button value="Add Row"  onclick="addRowToGIssue()"/>&nbsp;&nbsp;</TH>
						</tr>
				</tbody>
			</table>
		</div>
		<script>getStoresGrGoods(document.getElementById("locationidnew1").value,'recotherstoreid1');</script>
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
							<td><b>Reference No.</b></td>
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
							<th width="67" align="center">Unit of Measure</th>
							<th width="71" align="center">Material Group</th>
							<th width="69" align="center">From Location</th>
							<th width="53" align="center">From Store</th>
							<th width="53" align="center">From Stock Type</th>
							<th width="60" align="center">Vendor</th>
							<th width="110" align="center">Batch</th>
							<th width="76" align="center">Quantity</th>
							<th width="73" align="center">To Location</th>
							<th width="51" align="center">To Store</th>
							<th width="53" align="center">To Stock Type</th>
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
															<input type='text' id='materialname1' name='materialname1' size='11' onblur="getMatLocation(goodsinventory.materialid1.value,'1');" readonly/>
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
														<select name="locationidnew1" id="locationidnew1" onchange="getStoresGrGoods(this.value,'recotherstoreid1')">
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
												  Hashtable ht= util.getVendorListForOthers();
													ArrayList al1ven =(ArrayList)ht.get("Ids");
											  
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
									   
									  
									</tr>

<%
							}
							catch(Exception e){e.printStackTrace();}
%>
									<tr>
										<TH class="tblFooters" align="right" 
										  colSpan="15"><input name="save" type="button" value="Add Row" onclick="addRowToTransfer()"/>&nbsp;&nbsp;&nbsp;&nbsp;
											<input name="save" type="button" value="Save" onclick="checkTransfer('saveTransferPostOther'); "/>&nbsp;&nbsp;</TH>
									</tr>
					</tbody>
				</table>
			</div>
<%
		}catch(Exception e){e.printStackTrace();} %>
		<script> getStoresGrGoods(document.getElementById("locationidnew1").value,'recotherstoreid1');</script> 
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
				<th width="71" align="center">Qty Received</th>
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
			<td width="50%" align='right'><b>Reason for Cancellation</b>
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
<% }%>
		<!-- end of Return Delivery display --></td>
									</tr>
									<tr>
									<td colspan="2"><!--Callellation goods issue display-->
<% if(session.getAttribute("gdsissueddisplay")!=null)
	if(session.getAttribute("transactionitem")!=null)
	if(session.getAttribute("transactionitem").equals("Cancellation"))
	{%>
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
<%        try {
					  HttpSession session2=request.getSession(false);
					  ArrayList al11=new ArrayList();

						   if(session2.getAttribute("gdsissueddisplay")!=null) {
							  al11=(ArrayList)session2.getAttribute("gdsissueddisplay");         
						    }if(al11.size()>0 && al11!=null){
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
										  <!--  <td width="64" align="center"> </td>-->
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
					<td width="50%" align='right'><b>Reason for Cancellation</b>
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
								<table width="100%" style=" height:35px;border:solid;border-width:thin;" id="grnTableLength" name="grnTableLength" >
									<tr class="hder">
										<th width="15" height="25"><input type="checkbox" id="checkAll" name="checkAll" onchange="toggleCheckBox()" /></th>
										<th style="width:225%" align="center"><p >Material Desc</p>	  </th>
										
										<th width="70" align="center" style="display:none;">Material Group</th>
								     	<th width="20" align="center">Pack Size<span class="mandatory">*</span></th>
										<th width="50" align="center">Quantity<span class="mandatory">*</span></th>
										<th width="71" align="center">Sale Rate(MRP)<span class="mandatory">*</span></th>
										<th width="71" align="center" >Purc.Rate<span class="mandatory">*</span></th>
										<th width="31" align="center">Batch No.<span class="mandatory">*</span></th>
										<th width="40" align="center" >Free Qty</th>
										<th width="31" align="center">Expiry Date<span class="mandatory">*</span></th>
										<th width="76" align="center" >MRP Amt.(Unit Cost)<span class="mandatory">*</span></th>
										<th width="76" align="center" >CGST(%)</th>
				                       <th width="76" align="center" >CGST Amt</th>
				                       <th width="76" align="center" >SGST(%)</th>
				                     <th width="76" align="center" >SGST Amt</th>
										<th width="69" align="center" style="display:none;" >Location</th>
										<th width="49" align="center" style="display:none;">Store</th>
										<th width="131" align="center" style="display:none"><p>Stocking Unit Quantity</p>      </th>
										<th width="50" align="center" style="display:none;">PO Due Qty</th>
										<th width="71" align="center">Tot Qty Received</th>
										<th width="71" align="center">Sale Price</th>
										<th width="71" align="center" style="display:none;" >Purc.Price</th>
										<th width="71" align="center" style="display:none;">Sale Price</th>
										<th width="31" align="center">Date Of Production</th>
										<th width="70" align="center">UOM</th>
										<th width="70" align="center">HSN CODE</th>
									    <th width="76" align="center" style="display:none;">Discount in %</th>
										<th width="76" align="center" style="display:none;">Discount Amt.</th>
				                        <th width="76" align="center" style="display:none;">IGST(%)</th>
				                        <th width="76" align="center" style="display:none;">IGST Amt</th>
				 					</tr>
									<tbody>
								<%	try {
										HttpSession session2=request.getSession(false);
										ArrayList al11=new ArrayList();
										Integer actualCount = 0;
										if(session2.getAttribute("grnApproval")!=null){
											al11=(ArrayList)session2.getAttribute("grnApproval");         
										}
										if(session2.getAttribute("actualGRNCount")!=null){
											Long count=(Long)session2.getAttribute("actualGRNCount");         
											actualCount = count.intValue();
										}
										if(al11!=null && al11.size()>0){
											int i=1;															
											Iterator it = al11.iterator();
											while(it.hasNext()){
												GoodsInventoryReceivedInputVO viVO1=( GoodsInventoryReceivedInputVO)it.next();%>																										
												<tr>
													<input type='hidden' id='goodreceiveotherslen' name='goodreceiveotherslen' value="<%=actualCount%>" />
													<input type='hidden' id='lineItemNo<%=i%>' name='lineItemNo<%=i%>' value="<%=viVO1.getLineId()%>"/>
													<td width="15" height="25"><input type="checkbox" name="lineNo<%=i%>" id="lineNo<%=i%>"  value="on" checked onchange="getCalculation(<%=i%>)" /></td>
													<td style="display:none;">
														<input type="hidden"	id="itr<%=i%>"	name="itr<%=i%>" value="<%=i%>" style="display:none;"/>
													</td>
													<td style="width:225" align="center"><p style="width:225"><%=viVO1.getMaterialDesc()%></p>	  </td>
													<td style="display:none;">
														<input type="hidden"	id="matdesc<%=i%>"	name="matdesc<%=i%>" value="<%=viVO1.getMaterialDesc()%>" style="display:none;"/>
													</td>
													
													<td width="70" align="center" style="display:none;"><%=viVO1.getMaterialGroupDesc()%></td>
													<td style="display:none;">
														<input type="hidden"	id="materialGroup<%=i%>"	name="materialGroup<%=i%>" value="<%=viVO1.getMaterialGroup()%>" style="display:none;"/>
													</td>
													
													<td width="69" align="center" style="display:none;"><%=viVO1.getLocation()%></td>
													<td style="display:none;">
														<input type="hidden"	id="locationid<%=i%>"	name="locationid<%=i%>" value="<%=viVO1.getLocationid()%>" style="display:none;"/>
													</td>
													<td width="49" align="center" style="display:none;"><%=viVO1.getStore()%></td>
													<td style="display:none;">
														<input type="hidden"	id="storeId<%=i%>"	name="storeId<%=i%>" value="<%=viVO1.getStoreid()%>" style="display:none;"/>
													</td>
													<td style="display:none" width="61" align="center"><%=viVO1.getVendor()%></td>
												    <td style="display:none;">
														<input type="hidden"	id="vendorId<%=i%>"	name="vendorId<%=i%>" value="<%=viVO1.getVendorid()%>" style="display:none;"/>
													</td>
												<%	double remqty=0.00;
													remqty=viVO1.getQuantityOrdered();%>	
													<td width="131" align="center" style="display:none">
														<input type=text  size="10" id="<%=i%>" name="qtyUoE<%=i%>" value="0" />
													</td>
													
													<td width="50" align="center" style="display:none">
														<input type="hidden" readOnly size="10" id="qtyDelivered<%=i%>" name="qtyDelivered<%=i%>" value="<%=remqty%>"/>
													</td>
													<td width="40" align="center">
														<label>
															<input name="pack<%=i%>" style="width:55" type="text" id="pack<%=i%>" value="<%=viVO1.getPack()%>"  readOnly onblur="getTotQty(<%=i%>)"/>
														</label>
													</td>
													<td width="50" align="center">
														<label>
															<input name="qtyreceived<%=i%>" type="text" style="width:65" id="qtyreceived<%=i%>" size="10" readOnly value="<%=viVO1.getQtyReceived()%>" onblur="getTotQty(<%=i%>);changeAmtBasedOnRecvQty(this.value,<%=viVO1.getQuantityOrdered()%>,<%=viVO1.getDiscountAmt()%>,<%=i%>,<%=viVO1.getSgstamount()%>,<%=viVO1.getCgstamount()%>,<%=viVO1.getIgstamount()%>);"/>
															
														</label>
													</td>
													<td width="71" align="center">
														<label>
															<input name="rate<%=i%>" type="text" id="rate<%=i%>" style="width:65" value="<%=df.format(viVO1.getSaleRate())%>" readOnly onblur="totMrpRate(this.value,<%=i%>)"/>
														</label>
													</td>
										
													<td>
													<%if(viVO1.getPurcRate()!=null){%>
														<input  readonly 	id="purcRate<%=i%>"	name="purcRate<%=i%>" style="width:65"  type="text" value="<%=df.format(viVO1.getPurcRate())%>"/>
													<%}else{%>
														<input  type=hidden readonly id="purcRate<%=i%>"	name="purcRate<%=i%>" value="0.00"/>
													<%}%>
													</td>
													<td width="31" align="center">
														<input type="text" size="10" id="batchNo<%=i%>"  class="input_field_medium validate[required]" readOnly name="batchNo<%=i%>" value='<%=viVO1.getBatchNo()%>'  />
													</td>
													<td width="40" align="center">
														<label>
															<input name="freeQuantity<%=i%>" type="text" style="width:65" id="freeQuantity<%=i%>" size="10" value="<%=viVO1.getFreeQty()%>" readOnly onblur="getTotQty(<%=i%>)"/>
														</label>
													</td>
													<td> 
														<input name="expirydate<%=i%>" readOnly class=" term input_field_medium validate[required,custom[custdate],future[now]]text-input datepicker" style="width:85" type="text" id="expirydate<%=i%>" size="10" value="<%=sdfdate.format(viVO1.getGrnExpireDate())%>" />
													</td>
													<td width="76" align="center" >
														<input size="10" readonly id="mrp<%=i%>" style="width:65" type="text" name="mrp<%=i%>" class='input_field_medium validate[required]' value='<%=df.format(viVO1.getSaleMrp())%>'/>
													</td>
													<%if(viVO1.getCgstpercentage()!=null){%>
									<td width="64" align="center" >
									<input   size="10" style="width:65" type="text"  id="Cgstpercentage<%=i%>" name="Cgstpercentage<%=i%>"  readOnly="true" value='<%=viVO1.getCgstpercentage()%>' />
									
								</td>
								<td style="display:none;">
								<input type=hidden size="10" id="cgstid<%=i%>" name="cgstid<%=i%>"  display='none' readOnly="true" value='<%=viVO1.getCgstid()%>' />
								</td>
						<%	}else{%>
								<td width="64" align="center"  >
									<input   size="10" style="width:65" type="text"  id="Cgstpercentage<%=i%>" name="Cgstpercentage<%=i%>"  readOnly="true" value="" />
								</td>
						 <%	}if(viVO1.getCgstamount()!=null){%>
							<td width="64" align="center" >
							<input   size="10" id="Cgstamount<%=i%>" name="Cgstamount<%=i%>"  style="width:65" type="text"  readOnly="true" value='<%=df.format(viVO1.getCgstamount())%>'/>
							<input type=hidden size="10" id="origCgstprice<%=i%>" name="Cgstamount<%=i%>"  readOnly="true" value='<%=df.format(viVO1.getCgstamount())%>'/>
						</td>
				 <%}else{%>
						<td width="64" align="center" >
							<input   size="10" id="Cgstamount<%=i%>" style="width:65" type="text"  name="Cgstamount<%=i%>"  readOnly="true" value="" />
						</td>
				 <%}if(viVO1.getSgstpercentage()!=null){%>
					<td width="64" align="center" >
					<input  size="10" id="Sgstpercentage<%=i%>" style="width:65" type="text"  name=" Sgstpercentage<%=i%>"  readOnly="true" value='<%=viVO1.getSgstpercentage()%>' />
					
				</td>
				<td style="display:none;">
				<input type=hidden size="10" id="sgstid<%=i%>" name="sgstid<%=i%>"  display='none' readOnly="true" value='<%=viVO1.getSgstid()%>' />
				</td>
		<%	}else{%>
				<td width="64" align="center" >
					<input  size="10" id="Sgstpercentage<%=i%>" style="width:65" type="text"  name="Sgstpercentage<%=i%>"  readOnly="true" value="" />
				</td>
		 <%	}if(viVO1.getSgstamount()!=null){%>
			<td width="64" align="center" >
			<input   size="10" id="Sgstamount<%=i%>" style="width:65" type="text"  name="Sgstamount<%=i%>"  readOnly="true" value='<%=df.format(viVO1.getSgstamount())%>'/>
			<input type=hidden size="10" id="origSgstprice<%=i%>" name="Sgstamount<%=i%>"  readOnly="true" value='<%=df.format(viVO1.getSgstamount())%>'/>
		</td>
 <%}else{%>
		<td width="64" align="center" >
			<input  size="10" style="width:65" type="text"  id="Sgstamount<%=i%>" name="Sgstamount<%=i%>"  readOnly="true" value="" />
		</td>
 <%}%>
													
													<td width="71" align="center" >
														<label>
															<input name="totQtyWithFreeQty<%=i%>" type="text"  readOnly id="totQtyWithFreeQty<%=i%>" value="<%=viVO1.getTotalQtyRec()%>"/>
														</label>
													</td>
													
													
													<% if(viVO1.getPoAmount()!=null){%>
														<td width="50" align="center" style="display:none;"><input type="hidden" readOnly id="poAmount<%=i%>" name="poAmount<%=i%>" value="<%=Math.round(viVO1.getPoAmount())%>"/></td>
													<%} else { %>
														<td width="50" align="center" style="display:none;"><input type="hidden" readOnly id="poAmount<%=i%>" name="poAmount<%=i%>" value="0"/></td>
													<%}%>
													<td width="71" align="center">
														<input type="text" size="10" readonly id="qtyPrice<%=i%>" name="qtyPrice<%=i%>" class='input_field_medium validate[required]' value='<%=df.format(viVO1.getQtyReceived()*viVO1.getSaleRate())%>'/>
													</td>
													
													<td style="display:none" width="31" align="center">
														<select name="stockid<%=i%>" id="stockid<%=i%>">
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
													
													<td width="31" align="center" Style="display:none" id="selfexp2<%=i%>">
														<input type=text size="10" value="" readonly name="selfexp2value<%=i%>" id="selfexp2value<%=i%>"  />
													</td>
													
													<td> 
														<input name="dateofpro<%=i%>" style="width:85" readOnly class=" term input_field_medium validate[required,custom[custdate],past[now]]text-input datepicker" type="text" id="dateofpro<%=i%>" size="10" value="<%=sdfdate.format(viVO1.getDateOfProduction())%>" />	
													</td>
													
													<td width="70" align="center"><%=viVO1.getUomdesc()%></td>
													<td style="display:none;">
														<input type="hidden"	id="uom<%=i%>"	name="uom<%=i%>" value="<%=viVO1.getUom()%>" style="display:none;"/>
													</td>
													<%if(viVO1.getHsnCode()!=null){%>
														<td width="70" align="center"><%=viVO1.getHsnCode()%></td>
													<%}else{%>
													   <td width="70" align="center"></td>
													<%}%>
													<td style="display:none;">
														<input type="hidden"	id="HsnCode<%=i%>"	name="HsnCode<%=i%>" value="<%=viVO1.getHsnCode()%>" style="display:none;"/>
													</td>
													
												   	<input type="hidden" size="10" readonly id="profitcenter<%=i%>" name="profitcenter<%=i%>"  value='<%=viVO1.getProfitCenterDesc()%>'  />
												<%	if(viVO1.getDiscountPercentage()!=null){%>
														<td width="54" align="center" style="display:none;">
															<input  type=hidden size="8" id="dicountPercentage<%=i%>" name="dicountPercentage<%=i%>" readOnly="true"  value='<%=viVO1.getDiscountPercentage()%>' />
														</td>
												<%	}else{%>
														<td width="54" align="center" style="display:none;">
															<input  type=hidden size="8" id="dicountPercentage<%=i%>" name="dicountPercentage<%=i%>" readOnly="true"  value="0.00" />
														</td>
												<%	}if(viVO1.getDiscountAmt()!=null){%>
														<td width="64" align="center" style="display:none;">
															<input  type=hidden size="10" id="discount<%=i%>" name="discount<%=i%>" readOnly="true"  value='<%=viVO1.getDiscountAmt()%>' />
														</td>
												<%	}else{%>
														<td width="64" align="center" style="display:none;" >
															<input  type=hidden size="10" id="discount<%=i%>" name="discount<%=i%>" readOnly="true"  value="0.00" />
														</td>
											 
												 <% }if(viVO1.getIgstpercentage()!=null){%>
									<td width="64" align="center" style="display:none">
									<input type=hidden  size="10" id="Igstpercentage<%=i%>" name="Igstpercentage<%=i%>"  readOnly="true" value= '<%=viVO1.getIgstpercentage()%>'/>
									
								</td>
								<td style="display:none;">
								<input type=hidden size="10" id="igstid<%=i%>" name="igstid<%=i%>"  display='none' readOnly="true" value='<%=viVO1.getIgstid()%>' />
								</td>
						<%	}else{%>
								<td width="64" align="center" style="display:none">
									<input type=hidden  size="10" id="Igstpercentage<%=i%>" name="Igstpercentage<%=i%>"  readOnly="true" value="" />
								</td>
						 <%	}if(viVO1.getIgstamount()!=null){%>
							<td width="64" align="center" style="display:none">
							<input type=hidden  size="10" id="Igstamount<%=i%>" name="Igstamount<%=i%>"  readOnly="true" value='<%=df.format(viVO1.getIgstamount())%>'/>
							<input  type=hidden size="10" id="origIgstprice<%=i%>" name="Igstamount<%=i%>"  readOnly="true" value='<%=df.format(viVO1.getIgstamount())%>'/>
						</td>
				 <%}else{%>
						<td width="64" align="center" style="display:none">
							<input  type=hidden  size="10" id="Igstamount<%=i%>" name="Igstamount<%=i%>"  readOnly="true" value="" />
						</td>
				 <%}%>
												</tr>
												<script>
													$('#movementTypeId').val(<%=moveid%>).attr("selected", "selected");
													//document.getElementById('paymentMode').value  = '<%=viVO1.getModeOfPayment()%>';
													$('#paymentMode').val('<%=viVO1.getModeOfPayment()%>').attr("selected", "selected");
													dynCalendarDisplay('<%=i%>');	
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
                                                   <%i=i+1;%> 
									<%		}
										}
									}catch(Exception e){
										e.printStackTrace();
									}%>
									<tr>
										<TH class=tblFooters align=right colSpan=6>
										<td width="11" align="right">
										 <input  name=approve type=button class="addPointerEvents" value=Approve onclick="check('saveGoodsReceiveApproveOthers');"/>&nbsp;
										</td>
										<td>
											<input name=disApprove type=button class="addPointerEvents" value=DisApprove onclick="check('saveGoodsReceiveDisApproveothers');"/>
										</td>
										<td colSpan=6></td>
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
													Grand Total
												</td>
												<td width="5%">
													<input type="text" id="grandTot" name="grandTot" value="<%=grht.getGrossAmount()%>" readOnly />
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
													<input type="text" id="disTot" name="disTot" value="<%=grht.getTotdisAmt()%>"  readOnly />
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
													<input type="text" id="totAfterDisc" name="totAfterDisc" value="<%=grht.getGrossAmount()-grht.getTotdisAmt()%>" readOnly />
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
								<input type="text" id="cgstTot" name="cgstTot" value="<%= grht.getTotalCgstAmt()%>"readonly />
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
								<input type="text" id="sgstTot" name="sgstTot" value="<%= grht.getTotalSgstAmt()%>"readonly />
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
								<input type="text" id="igstTot" name="igstTot" value="<%= grht.getTotalIgstAmt()%>"readonly />
							</td>
							<td width="2%"></td>										
						</tr>
											<tr>										
												<td width="10%"></td>
												<td width="10%"></td>
												<td>Handling Charges</td>
												<td>
													<input type="text" id="handlingCharges" name="handlingCharges" value="<%=grht.getHandlingCharges()%>" onChange="getHandChar()" />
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
														<input type="text" id="others" name="others" value="<%=grht.getFreight()%>" onChange="getOthers()"/>
													</td>
											<%	}else{%>
													<td>
														<input type="text" id="others" name="others" value="0.00" onChange="getOthers()"/>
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
													<input readOnly type="text" id="totAmt" name="totAmt" value="<%=grht.getNetAmt()%>" />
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
