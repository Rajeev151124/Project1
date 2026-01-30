<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.bean.GoodsInventoryReceivedInputVO" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.util.HashMap"%>
<%@page import="java.text.SimpleDateFormat"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<% Utility util = Utility.getInstance(); 
DecimalFormat df     	= 	new DecimalFormat("#0.00");%>	
<%
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request);
SimpleDateFormat sdfdate	=	new SimpleDateFormat("dd/MM/yyyy");
int storeIdforloginuser = 0;
UserProfilesTbl user	     =	(UserProfilesTbl)session.getAttribute("LoginDetails");
storeIdforloginuser  =  user.getMasterStoreTbl().getStoreId(); 
%>
<SCRIPT LANGUAGE="JavaScript" type="text/javascript" SRC="js/timepicker.js"></SCRIPT>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
<script type="text/javascript" src="js/validations.js"></script>
<script type="text/javascript" src="js/window.open.js"></script>
<script>
	   
	 
		$(document).ready(function() {
			document.getElementById("storeId").value = <%=storeIdforloginuser%>;
			 <%		if(request.getAttribute("mess") != null) {
					String status 	=	(String) request.getAttribute("mess");   	%>
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Item Wise Return', 
						message:  '<%=status%>', 
						timeout:   2000 
					});
		<%		} %>
		});

		function test1(visibl) {
				if(visibl=="hide") {
					/*var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '34px,*'); */
					setElementVisibility(document.getElementById('main'),false,false);	
					setElementVisibility(document.getElementById('sub'),true,true);	
					$("#content_left_panel").css("width","3.5%");   
					$("#content").css("width","95.2%"); 
				}else if(visibl=="show") {
				/*	var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '178px,*'); */
					setElementVisibility(document.getElementById('sub'),false,false);	
					setElementVisibility(document.getElementById('main'),true,true);
					$("#content_left_panel").css("width","15%");
					$("#content").css("width","initial"); 
				}
			}

		function validation() { 
			var size 		=	$("#grnTableLength tbody tr").length-1;
			var vendorid=document.getElementById("recvendorid").value; 
			var pmode=document.getElementById("paymentMode").value; 
			if(vendorid=="") { 
				alert("Please select vendor"); 
				document.getElementById("recvendorid").focus(); 
				return false;
			}
			else if(pmode=="") {
				alert("Select payment mode"); 
				document.getElementById("paymentMode").focus(); 
				return false; 
			} else if(document.getElementById("reasonForReturn").value=="") { 
				alert("Please enter reason for return"); 
				document.getElementById("reasonForReturn").focus(); 
				return false; 
			}
			var flag	=	0;
			for(var k=1;k<=size;k++){
				if(document.getElementById('line'+k)!=null){
					if(document.getElementById('line'+k).checked){
						if(document.getElementById('matId'+k).value==''){
							alert("select Material");
							document.getElementById('matbutton'+k).focus();
							return false;
						}
						if(document.getElementById('returnedQty'+k).value==''){
							alert("Enter returned Quantity");
							document.getElementById('returnedQty'+k).focus();
							return false;
						}
						/*if(document.getElementById('invoiceNo'+k).value==''){
							alert("Enter Invoice No");
							document.getElementById('invoiceNo'+k).focus();
							return false;
						}*/
						flag=1;
					}
				}
			}
			if(flag==0){
				alert("please select at least row");
				return false;
			}
			setValue('returnItems');
		}
		function setValue(target){
			gettingMinMaxLineNo();
			document.goodsinventory.dispatch.value=target;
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
	   <%if(request.getAttribute("grnReturnId")!=null && !request.getAttribute("grnReturnId").equals("")){
			String recId	=	request.getAttribute("grnReturnId").toString();%>
			printFile('<%=recId%>');
		<%} %> 
		function printFile(receiptId){
			wind = window.open("Prints/GRReturn"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind.window.focus();
		} 
		function addRowToPTable(){
				//var currDate 	=	currDateNTime();
				var mlastRow	=	document.getElementById('grnTableLength').rows.length-1;
				var tbl 		= 	document.getElementById('grnTableLength');
				var lastRow 	= 	tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration   = 	lastRow;
				var row 		=   tbl.insertRow(lastRow);
		
				// create a new cell  --0 or Index
				var cell0 		= row.insertCell(0);
				var checkItem = document.createElement('input');
				checkItem.type='checkbox';
				checkItem.checked='true';
				checkItem.name='line'+iteration;
				checkItem.id='line'+iteration;
				var textNode    = document.createTextNode(' '+iteration);
				cell0.appendChild(textNode);
				cell0.appendChild(checkItem);
				
				
				var cell1 		= row.insertCell(1);
				var e1	 		= document.createElement('input');
				e1.type 		= 'button';
				e1.name 		= 'matbutton'+iteration;
				e1.id   		= 'matbutton'+iteration;
				e1.value		= '...'
				e1.onclick		= function(){getMaterialDescription(iteration)};
				cell1.appendChild(e1); 
				
                var cell2 		= row.insertCell(2);
				var e2   		= document.createElement('input') ;
				e2.type			= "text";
				e2.name 		= 'matId' + iteration;
				e2.id 			= 'matId' + iteration;
				e2.className	= 'input_field_small';
				e2.readOnly		=	true;
				cell2.appendChild(e2); 
				
				var cell3 		= row.insertCell(3);
				var e3   		= document.createElement('input') ;
				e3.type			= "text";
				e3.name 		= 'matDesc' + iteration;
				e3.id 			= 'matDesc' + iteration;
				e3.className	= 'input_field_medium';
				e3.readOnly		=	true;
				cell3.appendChild(e3); 
				
				
				var cell4 		= row.insertCell(4);
				var e4 			= document.createElement('input') ;
				e4.type 		= 'text';
				e4.name 		= 'acctualQty' + iteration;
				e4.id 			= 'acctualQty' + iteration;
				e4.className	= 'input_field_small';
				e4.readOnly	=	true;
				cell4.appendChild(e4); 
				
				//returned Quantity
				var cell5 		= row.insertCell(5);
				var e5  		= document.createElement('input') ;
				e5.type			= "text";
				e5.name 		= 'returnedQty' + iteration;
				e5.id 		    = 'returnedQty' + iteration;
				e5.className	= 'input_field_small validate[custom[amount]]';
				e5.onblur		= function(){getReturnedAmount(this.value,iteration)};
				cell5.appendChild(e5); 
			
				//purchase rate
				var cell6 		= row.insertCell(6);
				var e6 			= document.createElement('input');
				e6.type 		= 'text';
				e6.name 		= 'purchaseRate' + iteration;
				e6.id 			= 'purchaseRate' + iteration;
				e6.className	= 'input_field_small validate[custom[amount]]';
				e6.readOnly	=	true;
				cell6.appendChild(e6);
				
				//returned Amount
				var cell13 		= row.insertCell(7);
				var e13 			= document.createElement('input');
				e13.type 		= 'text';
				e13.name 		= 'returnedAmount' + iteration;
				e13.id 			= 'returnedAmount' + iteration;
				e13.className	= 'input_field_small validate[custom[amount]]';
				e13.readOnly	=	true;
				cell13.appendChild(e13);
				
				//vat tax%
				var cell14 		= row.insertCell(8);
				var e14 		= document.createElement('input');
				e14.type 		= 'text';
				e14.name 		= 'vatTax' + iteration;
				e14.id 			= 'vatTax' + iteration;
				e14.className	= 'input_field_small';
				e14.readOnly		=	true;
				cell14.appendChild(e14);
				
				//vat amount
				var cell15 		= row.insertCell(9);
				var e15 		= document.createElement('input');
				e15.type 		= 'text';
				e15.name 		= 'vatAmount' + iteration;
				e15.id 			= 'vatAmount' + iteration;
				e15.className	= 'input_field_small validate[custom[amount]]';
				e15.readOnly	=	true;
				cell15.appendChild(e15);
				
				//mrp
				var cell7 		= row.insertCell(10);
				var e7			= document.createElement('input');
				e7.type 		= 'text';
				e7.name 		= 'mrp' + iteration;
				e7.id 			= 'mrp' + iteration;
				e7.className    = 'input_field_small validate[custom[integer]]';
				cell7.appendChild(e7);
				
				//invoice no
				var cell8 		= row.insertCell(11);
				var e8 			= document.createElement('input');
				e8.type 		= 'text';
				e8.name 		= 'invoiceNo' + iteration;
				e8.id 			= 'invoiceNo' + iteration;
				e8.className	= 'input_field_small';
				cell8.appendChild(e8);
				
				//batch No
				var cell9   	= row.insertCell(12);
				var e9		    = document.createElement('input');
				e9.type 		= 'text';
				e9.name 		= 'batchNo' + iteration;
				e9.id 			= 'batchNo' + iteration;
				e9.setAttribute('class','input_field_small');
				e9.readOnly	=	true;
				cell9.appendChild(e9);
				
				//expiryDate
				var cell10   	= row.insertCell(13);
				var e10			= document.createElement('input');
				e10.type 		= 'text';
				e10.name 		= 'expiryDate' + iteration;
				e10.id 			= 'expiryDate' + iteration;
				e10.setAttribute('class','input_field_medium');
				e10.readOnly	=	true;
				cell10.appendChild(e10);
				
				
				var cell11 		= row.insertCell(14);
				var e11 			= document.createElement('input') ;
				e11.type 		= 'text';
				e11.name 		= 'store' + iteration;
				e11.id 			= 'store' + iteration;
				e11.className	= 'input_field_medium';
				e11.readOnly	=	true;
				cell11.appendChild(e11); 
				
				//added by varshini
				var cell12 		= row.insertCell(15);
				var e12 		= document.createElement('input');
				e12.type 		= 'button';
				e12.name 		= 'addRow' + iteration;
				e12.id 			= 'addRow' + iteration;
				e12.value 		= 'AddRow'; 
				e12.className	= 'input_field_small';	
				cell12.appendChild(e12);
				e12.onclick		= function(){addRowToPTable(iteration+1)};
		        
				//dynCalendar(iteration);
				//$("#purchaseOrder").validationEngine();
			}
		function getMaterialDescription(val){
			var url="goodsSFS.jsp?lno="+val+"";
			window.open(url,'123','width=850,height=650')
		}
		
		function getMaterialIdFromMaterialSFS(id,lineNo,name,quantity,batNo,expiryDate,store,purchaseRate,mrp,taxPerc,taxAmount) {
			//alert("***"+batNo);
			document.getElementById('matId'+lineNo).value 	 		 	=	id;
			document.getElementById('matDesc'+lineNo).value			    =	name;
			document.getElementById('acctualQty'+lineNo).value			=	quantity;
			document.getElementById('expiryDate'+lineNo).value			=	expiryDate;
			document.getElementById('store'+lineNo).value				=	store;
			document.getElementById('purchaseRate'+lineNo).value		=	purchaseRate;
			document.getElementById('mrp'+lineNo).value					=	mrp;
			document.getElementById('batchNo'+lineNo).value			    =	batNo;
		    if(taxPerc!=null && taxAmount !="taxPerc"){
					document.getElementById('vatTax'+lineNo).value			 =	taxPerc;
			}else{
				document.getElementById('vatTax'+lineNo).value		 ="";
			}
			if(taxAmount!=null && taxAmount !="undefined"){
					document.getElementById('vatAmount'+lineNo).value			 =	taxAmount;
			}else{
				document.getElementById('vatAmount'+lineNo).value	="";
			}
			document.getElementById('matId'+lineNo).focus();
		}
		
		function getReturnedAmount(returnedQty,line){
			var purchaseRate;
			var returnedAmt;
			var totalAmt;
			
			if(parseInt(returnedQty)	>	parseInt(document.getElementById('acctualQty'+line).value) ){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Vendor Return', 
							message:  'Total Returned Quantity should not be greater than Quantity',
							timeout:   3000 
						});
						document.getElementById("returnedQty"+line).value = '';
						
						document.getElementById("returnedQty"+line).focus();
						return false;
					}
			
			if(document.getElementById('purchaseRate'+line).value!=null){
				purchaseRate = document.getElementById('purchaseRate'+line).value;
				returnedAmt  = returnedQty*purchaseRate;
				document.getElementById('returnedAmount'+line).value = returnedAmt;
			}
			getTotalAmount(line);
		}
		function getTotalAmount(line){
			var tblLength = document.getElementById('grnTableLength').rows.length-1;
			var totalAmount    = 0;
			var returnedAmount = 0;
			var vatAmount	   = 0;
			var totalReturnAmt = 0;
			for(var i=1;i<=tblLength;i++) { 
				if(document.getElementById('purchaseRate'+i).value!=null && document.getElementById('purchaseRate'+i).value!=0){
					if(document.getElementById('returnedAmount'+i).value!=null){
						totalAmount = parseFloat(totalAmount)+parseFloat(document.getElementById('returnedAmount'+i).value);
					}
					if(document.getElementById('vatAmount'+i).value!=null && document.getElementById("vatAmount"+i).value!=""){
						vatAmount	   = parseFloat(vatAmount)+parseFloat(document.getElementById('vatAmount'+i).value);
					}
					totalReturnAmt = parseFloat(totalAmount)+parseFloat(vatAmount);
				}
			}
			document.getElementById('totalAmt').value 			= totalAmount;
			document.getElementById('totalVatAmt').value 		= vatAmount;
			document.getElementById('totalReturnAmount').value  = totalReturnAmt;
		}
		
		 <%		if(request.getAttribute("mess") != null) {
				String status 	=	(String) request.getAttribute("mess");   	%>
				jQuery.blockUI( { 
					theme:     true, 
					title:    'Inventory', 
					message:  '<%=status%>', 
					timeout:   2000 
				});
		<%	} %>
	
	//Added for restriction of .(dot) for returnedQty by srikar 
    function restrictDot(event) {
    var keyCode = event.keyCode || event.which;
    var character = String.fromCharCode(keyCode);
    if (character === '.') {
        event.preventDefault();
        return false;
    }
    return true;
}
//End 
</script>			
</head>
<body >
<div id="content">            
<div id="wrapper">
<div id="titletxt" style="">
<h3>Goods Item Wise Return</h3>    
</div> 
<form name="goodsinventory" id="goodsinventory" action="itemWiseVendorReturnsAction.do" method=post>
<div id='xxx' style="" height="500"  width="400">
<table width=100%>
<div style=" border:solid;border-width:thin;border-color:#99B8CA">
<input type="hidden" name="dispatch" id="dispatch" />
<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />	
<table width=100%>												
<tbody>
<tr id='recvendoridRow' name='recvendoridRow' style='display:table-row'>	
	<td align="right"> Vendor<span class="mandatory">*</span></td>
	<td>
		<select name="recvendorid" id="recvendorid" style="width:150px">
			<option value="">select</option>
			<%
					try {
						Hashtable ht = util.getVenderList();
						ArrayList listOfIds = (ArrayList) ht.get("Ids");
						String id = "";
						String desc = "";
						for (int i = 0; i < listOfIds.size(); i++) {
							id   = listOfIds.get(i).toString();
							desc = ht.get(id).toString();%>
						<option  value="<%=id%>"><%=desc%></option>
			<%			}
					} catch (Exception ex) {
						ex.printStackTrace();
					}%>
		</select>
	</td>   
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
			<input name="documentdate" type="text" id="documentdate"   class="input_field_medium" value="<%=docudate%>" />&nbsp;
		</label>
	</td>
</tr>
<tr  id='pdate' name='pdate' style='display:table-row'>
	<td  align="right">Posting Date</td>
	<td><input name="postingdate" type="text" class="input_field_medium"   id="postingdate" value="<%=postdate%>"/>&nbsp;</td>
</tr>
<tr>
	<td align="right">Payment Mode<span class="mandatory">*</span></td>
	<td><select id="paymentMode" name="paymentMode" class="input_field_mdropdown validate[required]">
			<option  value="">Select</option>
			<option value="CASH"> Cash</option>
			<option value="CREDIT" selected="true" >Credit</option>
			<option value="CONSIGNMENT">Consignment</option>
		</select>
	</td>
</tr>
<tr>
	<td align="right">Reason for Return<span class="mandatory">*</span></td>
	<td><textarea name='reasonForReturn' id='reasonForReturn' onkeyup="this.value=this.value.replace(/[^a-zA-Z0-9]/g, '')" style="width: 150px;" value="" class="validate[required]"></textarea></td>
</tr>
<tr><td></td></tr>
<tr><td></td></tr>
<tr align="center">
			<td colspan="5" width="100%" align="left"><fieldset class="step"><legend>Goods Item Details</legend></fieldset></td>
		</tr>
		<tr>
			<td colspan="5">
				<div style="width:100%; height:1500px;overflow:scroll; border:1px solid">
					<table width="100%" id="grnTableLength" name="grnTableLength"   border="0" style="">
						<tr class="hder">   
							<th id="i">S.No</th>
							<td>&nbsp;</td>
							<th id="md">Material Id</th>
							<th id="md">Material Description </th>
							<th id="i">Quantity</th>
							<th id="i">Returned Quantity</th>
							<th id="i">Purchase Rate</th>
							<th id="i">Returned Amount</th>
							<th id="i">VAT Tax(%)</th>
							<th id="i">VAT Amount</th>
							<th id="i">MRP</th>
							<th id="i">Invoice No.</th>	
							<th id="i">Batch No.</th>	
							<th id="i">Expiry Date</th>	
							<th id="i">Store</th>
							<td>&nbsp;&nbsp;</td>
						</tr>
					<% 	int k1=1; %>	
						<tr>
							<td>
								<%=k1%>&nbsp;<input type="checkbox"  checked name="line<%=k1%>"  id="line<%=k1%>" />
							</td>
							<td><input type="button" size="2"  id="matbutton<%=k1%>" name="matbutton<%=k1%>" value="..." onClick="getMaterialDescription('1')"/></td>
							<td><input type="text" class="input_field_small" name="matId<%=k1%>" id="matId<%=k1%>" readonly /></td>
							<td><input type="text" class="input_field_medium" name="matDesc<%=k1%>" id="matDesc<%=k1%>" readonly /></td>
							<td><input type="text" class="input_field_small" readOnly id="acctualQty<%=k1%>" name="acctualQty<%=k1%>"/></td>	
							<td><input type="text" class="input_field_small" id="returnedQty<%=k1%>" name="returnedQty<%=k1%>" onkeypress="return restrictDot(event)" onBlur="getReturnedAmount(this.value,'1');"/></td>	
							<td><input type="text" class="input_field_small"  id="purchaseRate<%=k1%>" name="purchaseRate<%=k1%>" readonly /></td>	
							<td><input type="text" class="input_field_small"  id="returnedAmount<%=k1%>" name="returnedAmount<%=k1%>" readonly /></td>	
							<td><input type="text" class="input_field_small"  id="vatTax<%=k1%>" name="vatTax<%=k1%>" readonly /></td>	
							<td><input type="text" class="input_field_small"  id="vatAmount<%=k1%>" name="vatAmount<%=k1%>" readonly /></td>	
							<td><input type="text" class="input_field_small"  id="mrp<%=k1%>" name="mrp<%=k1%>" readonly /></td>
							<td><input type="text" class="input_field_small"  id="invoiceNo<%=k1%>" name="invoiceNo<%=k1%>"/></td>
							<td><input type="text"  id="batchNo<%=k1%>" name="batchNo<%=k1%>" class="input_field_small" readOnly /></td>
							<td><input type="text"  id="expiryDate<%=k1%>" name="expiryDate<%=k1%>" class="input_field_medium" readonly /></td>
							<td><input type="text" class="input_field_medium"  id="store<%=k1%>" name="store<%=k1%>" readonly /></td>
							<td><input type="button" class="input_field_small" maxlength="8" id="addRow<%=k1%>" name="addRow<%=k1%>" value="Add Row" onclick="addRowToPTable()"/></td>
						
						</tr>
					<%  k1=k1+1; %>
					</table>
					
					<br><br><br><br>
					<table width="100%">
						<tr><td  align="right">Grand Total</td><td><input type="text" class="input_field_medium" maxlength="8" id="totalAmt" name="totalAmt" readonly value="" "/> </td> </tr>
					    <tr><td  align="right">Vat Amount</td><td><input type="text" class="input_field_medium" maxlength="8" id="totalVatAmt" name="totalVatAmt" readonly value="" "/> </td> </tr>
					    <tr><td  align="right">Total Return Amount</td><td><input type="text" class="input_field_medium" maxlength="8" id="totalReturnAmount" name="totalReturnAmount" readonly value="" "/> </td> </tr>
					
					</table>
					<table width="100%">
						<tr><td colspan="10" align="center"><input type="submit" class="input_field_small" maxlength="8" id="return" name="return" value="Return" onclick="return validation();"/></td></tr>
					</table>
				</div>
			</td>
		</tr>																		
</tbody>
</table>
<input type="hidden" id="minLineNo" name="minLineNo"/>
<input type="hidden" id="maxLineNo" name="maxLineNo"/>
<input type="hidden" id="storeId" name="storeId"/>
<html:hidden property="dispatch" value=""/></th>
</FORM>

</body>