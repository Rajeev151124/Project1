<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="com.cgsl.neura.utility.*" %>
<%@ page import="java.util.HashMap"%>
<% Utility util = Utility.getInstance(); %>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="com.cgsl.neura.bean.autoPoIndentVO" %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%HttpSession polist=request.getSession();
	ArrayList al=null; 
	int listSize=0;
	if(request.getAttribute("list")!=null){
		al=(ArrayList)request.getAttribute("list");
		polist.setAttribute("polist",al);
		listSize=al.size();
	}
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
	/*UserProfilesTbl user	     =	(UserProfilesTbl)session.getAttribute("LoginDetails");
	String genBy				 =	user.getUserName()+"-";
	Integer storeIdforloginuser  =  user.getMasterStoreTbl().getStoreId(); */
	int servEntityVal=0;
	
	if(request.getAttribute("autoListOfPoItems")!=null){
		  ArrayList<autoPoIndentVO> autoPoList = (ArrayList<autoPoIndentVO>) request.getAttribute("autoListOfPoItems");
			//System.out.println("*************autoList*varsssss***************"+autoPoList.size());
	}
	
  
%>
<jsp:useBean id="pbean" class="com.cgsl.neura.bean.PurchaseOrderTbl" scope="page" />
<!DOCTYPE html PUBLIC "-//W3C//DTD XHTML 1.0 Transitional//EN" "http://www.w3.org/tr/xhtml1/DTD/xhtml1-transitional.dtd">
<html xmlns="http://www.w3.org/1999/xhtml">
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1" />
		<title>..:: Neura - Purchase Order ::..</title>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		
		<!-- change default styles, set control size and position -->
		<style type="text/css">
			#myGrid {height: 200px; width: 500px;}
			#myGrid .aw-row-selector {text-align: center}

			#myGrid .aw-column-0 {width:  80px;}
			#myGrid .aw-column-1 {width: 200px;}
			#myGrid .aw-column-2 {text-align: right;}
			#myGrid .aw-column-3 {text-align: right;}
			#myGrid .aw-column-4 {text-align: right;}

			#myGrid .aw-grid-row {border-bottom: 1px solid threedlightshadow;}
			#myGrid .aw-grid-cell {border-right: 1px solid threedlightshadow;}

			/* box model fix for strict doctypes, safari */
			.aw-strict #myGrid .aw-grid-cell {padding-right: 3px;}
			.aw-strict #myGrid .aw-grid-row {padding-bottom: 3px;}

		</style>
		<style>
			.c{background-color:lightgray;}
			body
			{
			font-size:small;
			}

			.tab_head
			{
			position:absolute;
			cursor:hand;
			top:0px;
			height:25px;
			width:90px;
			text-align:center;
			border:2px solid gray;
			background-color:LightGrey;
			}
			.tab_body{
			display:inline;
			padding:5px;
			position:absolute;
			top:27px;
			left:0px;
			width:100%;
			border-top:2px solid Gray;
			}
		</style>
		<script>
		var wind=""; 
			function printFile(poId,randomNo){
				// patientReport is process related Name this name should be same as given in controller print method also
				wind = window.open("Prints/"+randomNo+"PO"+poId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			$(document).ready(function () {
				$("#purchaseOrder").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				 // Prevent form submission when "Enter" key is pressed
					$('#purchaseOrder').on('keydown', function(e) {
						if (e.key === 'Enter') { 
							if ($('#add3').is(':focus')) {
									e.preventDefault(); 
									setValue('savePO'); 
								} else {
									e.preventDefault();
								}
						}
					});
				$("#docDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
		<%		if(request.getAttribute("printPoId")!=null){
				String id = request.getAttribute("printPoId").toString();
				String[] args= id.split("-"); 
				String randomNo = args[0];
				String porecId  = args[1];%>
				printFile('<%=porecId%>','<%=randomNo%>');
					
		<% 		}   %>
		<%		int totalLines=0;
				if(request.getAttribute("totalpoLength")!=null){
					String a12=request.getAttribute("totalpoLength").toString();
					totalLines=Integer.parseInt(a12);
				}
				ArrayList htPO=null;
				if(request.getAttribute("htPOItems")!=null){%>
					document.getElementById('orderDetails').style.display='table-row'
			
		<%			htPO=(ArrayList)request.getAttribute("htPOItems");	
					int poDirect=htPO.size();
					for(int k=2;k<poDirect;k++){%>
						addID('<%=htPO.get(k)%>','<%=htPO.get(k+1)%>');
		<%				k++;
					}
					for(int k=0;k<poDirect;k++){
						if(((htPO.get(k)).toString()).equals("Direct")){%>		
							addRowToPTable();
		<%				}
					}
				}
				if(request.getAttribute("purchaseOrderId")!=null){
					String patId=(String)request.getAttribute("purchaseOrderId");%>
					document.getElementById("tempId").value='<%=patId%>';
		<%		}
				if(request.getAttribute("status")!=null){
					String status=(String)request.getAttribute("status");
					if(request.getAttribute("purchaseOrderId")!=null){%>
						$('<div></div>').appendTo('body')
							.html('<div><h6><%=status%> <br> Do you want to print details?</h6></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									No: function () {
										$(this).dialog("close");
									},
									Yes: function () {
										document.purchaseOrder.dispatch.value	=	'printPO';
										$("#purchaseOrder")[0].submit();
										//document.getElementById("print").click();
										$(this).dialog("close");
									}
								},
								close: function (event, ui) {
									$(this).remove();
								}
							});
		<%			}else{%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Purchase Order', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
		<%			}
				}%>
			});
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			function accountItemValidation(line){
				var accountID=document.getElementById('acctAssgn'+line).value;
				var itemCatID=document.getElementById('itemCat'+line).value;
				if(itemCatID=="" || accountID==""){
					document.getElementById('itemCat'+line).disabled=false;
					document.getElementById('acctAssgn'+line).disabled=false;
				}
				if(itemCatID==1001){
					document.getElementById('acctAssgn'+line).value="";
					document.getElementById('acctAssgn'+line).disabled=true;
					document.getElementById('itemCat'+line).disabled=false;
				}
				if(accountID==1002){
					document.getElementById('itemCat'+line).value="";
					document.getElementById('acctAssgn'+line).disabled=false;
					//document.getElementById('itemCat'+line).disabled=true;
				}
				if(accountID=="" || itemCatID==1001){
					document.getElementById('tab_head2').style.display="none";
					document.getElementById('conditionTab'+line).style.display="inline";
		<%			for(int k=1;k<=totalLines;k++){%>
						document.getElementById('conditionAccountTab<%=k%>').style.display="none";
		<%			}%>
				}else{
					//document.getElementById('tab_head2').style.display="inline";
				}

			}
			function getPrice(line) {
				var decimal=  /^[-+]?[0-9]+\.[0-9]+$/;  
				var integer =  /^[0-9\ ]+$/;
				document.getElementById('discount'+line).value="";
				document.getElementById('discountAmt'+line).value="";
				/* document.getElementById('taxId'+line).value="";
				document.getElementById('vatPrice'+line).value="";
				document.getElementById('subTotal'+line).value="";
				document.getElementById('serviceTaxId'+line).value="";
				document.getElementById('serviceVatPrice'+line).value="";
				document.getElementById('serviceSubTotal'+line).value=""; */
				if(document.getElementById('quantity'+line).value.match(integer) || document.getElementById('quantity'+line).value.match(decimal) || document.getElementById('netPrice'+line).value.match(integer)){ 
				    var netPrice = document.getElementById('netPrice'+line).value;					
					if(netPrice != "") {
						//if(netPrice.match(decimal)) {					
						//document.getElementById('condTypeAmount'+line).value=netPrice;
						//document.getElementById('condTypeValue'+line).value=netPrice;
						//document.getElementById('condNetPrice'+line).value=netPrice;
						//document.getElementById('quantityID'+line).value=document.getElementById('quantity'+line).value;
						//document.getElementById('condAmount'+line).value=netPrice;
						//document.getElementById('condNetAmount'+line).value=netPrice * document.getElementById('quantity'+line).value;
						var n = netPrice * document.getElementById('quantity'+line).value;
						document.getElementById('amount'+line).value=n.toFixed(2);
						getTotQty(line);
						//alert("*********"+document.getElementById('taxId'+line).value);
						/* if(document.getElementById('taxId'+line).value != "") {
							getTaxPercentage(document.getElementById('taxId'+line).value,'vatPrice','subTotal',document.getElementById('amount'+line).value,line);
						}else {
							getCalculation(line);
						}
						if(document.getElementById('serviceTaxId'+line).value != "") {
							getServiceTaxPercentage(document.getElementById('taxId'+line).value,line);
						}else {
							getCalculation(line);
						} */
						
					}else{
						getTotQty(line);
					}
				}else{   
					alert('Wrong Format')  
					return false; 
				}
				//Divya
				getGstPercentage(document.getElementById('amount'+line).value,line);
			}
			//added by ramu
			function getTotQty(line) {
				var decimal=  /^[-+]?[0-9]+\.[0-9]+$/;  
				var integer =  /^[0-9\ ]+$/;
				//document.getElementById('vatPrice'+line).value="";
				document.getElementById('discount'+line).value="";
				document.getElementById('discountAmt'+line).value="";
				//document.getElementById('taxId'+line).value="";
				//document.getElementById('subTotal'+line).value="";
				if(document.getElementById('pack'+line).value!=""){
					if(document.getElementById('pack'+line).value.match(integer) || document.getElementById('discount'+line).value.match(integer) ){ 
						var quantity = document.getElementById('quantity'+line).value;					
						if(quantity != "") {
							//if(netPrice.match(decimal)) {					
							//document.getElementById('condTypeAmount'+line).value=netPrice;
							//document.getElementById('condTypeValue'+line).value=netPrice;
							//document.getElementById('condNetPrice'+line).value=netPrice;
							//document.getElementById('quantityID'+line).value=document.getElementById('quantity'+line).value;
							//document.getElementById('condAmount'+line).value=netPrice;
							//document.getElementById('condNetAmount'+line).value=netPrice * document.getElementById('quantity'+line).value;
							var n = parseFloat(quantity) * document.getElementById('pack'+line).value;
							document.getElementById('totQty'+line).value=n.toFixed(2);
							//alert("*********"+document.getElementById('taxId'+line).value);
							//if(document.getElementById('taxId'+line).value != "") {
							//	getTaxPercentage(document.getElementById('taxId'+line).value,'vatPrice','subTotal',document.getElementById('amount'+line).value,line);
							//}else {
							//	getCalculation(line);
							//}
						}else{
						getTotQty(line);
					}
					}else{   
						alert('Wrong Format')  
						return false; 
					}
				}
			}
				
			function getCalculation(line) {
				//alert("getcalc");
				var size 		=	document.getElementById('prTableLength').rows.length-1;
				var totalAmount =	0;
				var discountAmt =	0;
				var vat 		=	0;
				var amount 		=	0;
				var serviceVat	=	0;
				var totAfterDisc	=	0;
				//Divya
				var sgstTot	=	0;
				var cgstTot	=	0;
				var igstTot	=	0;
				for(var i=1;i<=size;i++) {
					if(document.getElementById('line'+i).checked){
						//if(document.getElementById('amount'+i).value != "" || document.getElementById('vatPrice'+i).value != "" || document.getElementById('serviceVatPrice'+i).value!="") {
						if(document.getElementById('amount'+i).value != "" ) {
							if(document.getElementById('discountAmt'+i).value==""){
								document.getElementById('discountAmt'+i).value = 0;
							}
							discountAmt    = parseFloat(discountAmt)+parseFloat(document.getElementById('discountAmt'+i).value);
							if(document.getElementById('netPrice'+i).value!="" && document.getElementById('quantity'+i).value!=""){
								amount=	parseFloat(document.getElementById('netPrice'+i).value)*parseFloat(document.getElementById('quantity'+i).value);
							}
							//totalAmount= parseFloat(totalAmount)+parseFloat(document.getElementById('amount'+i).value)+parseFloat(discountAmt);
							totalAmount= parseFloat(totalAmount)+parseFloat(amount);
							//amount = parseFloat(amount)+parseFloat(document.getElementById('amount'+i).value-parseFloat(document.getElementById('discountAmt'+i).value));
							/* if(document.getElementById('vatPrice'+i).value==""){
								//alert("**1111**"+document.getElementById('vatPrice'+i).value);
								document.getElementById('vatPrice'+i).value = 0;
							}
							vat    = parseFloat(vat)+parseFloat(document.getElementById('vatPrice'+i).value);
							if(document.getElementById('serviceVatPrice'+i).value==""){
								//alert("**===service===**"+document.getElementById('serviceVatPrice'+i).value);
								document.getElementById('serviceVatPrice'+i).value = 0;	
							}
							serviceVat    = parseFloat(serviceVat)+parseFloat(document.getElementById('serviceVatPrice'+i).value);
							 */
							//Divya
							
							if(document.getElementById('sgstAmt'+i).value==""){
								//alert("**sgst**"+document.getElementById('sgstAmt'+i).value);
								document.getElementById('sgstAmt'+i).value = 0;
							}
							sgstTot    = parseFloat(sgstTot)+parseFloat(document.getElementById('sgstAmt'+i).value);
							
							if(document.getElementById('cgstAmt'+i).value==""){
								//alert("**cgst**"+document.getElementById('cgstAmt'+i).value);
								document.getElementById('cgstAmt'+i).value = 0;
							}
							cgstTot    = parseFloat(cgstTot)+parseFloat(document.getElementById('cgstAmt'+i).value);
							
							if(document.getElementById('igstAmt'+i).value==""){
								//alert("**igst**"+document.getElementById('igstAmt'+i).value);
								document.getElementById('igstAmt'+i).value = 0;
							}
							igstTot    = parseFloat(igstTot)+parseFloat(document.getElementById('igstAmt'+i).value);
						}	
					}
				}
				totAfterDisc	=	parseFloat(totalAmount)-parseFloat(discountAmt);
				document.getElementById('handlingCharges').value= "";	
				document.getElementById('others').value= "";
				document.getElementById('grandTot').value 		=	totalAmount.toFixed(2);
				document.getElementById('disTot').value   		=	discountAmt.toFixed(2);
				document.getElementById('totAfterDisc').value 	=	totAfterDisc.toFixed(2);
				//document.getElementById('vatTot').value   		=	vat.toFixed(2);
				//document.getElementById('serviceTot').value 	=	serviceVat.toFixed(2);  
				document.getElementById('sgstTot').value 	=	sgstTot.toFixed(2);  
				document.getElementById('cgstTot').value 	=	cgstTot.toFixed(2);  
				document.getElementById('igstTot').value 	=	igstTot.toFixed(2);  
				//var n = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('vatTot').value);
				//var n1 =  n + parseFloat(document.getElementById('serviceTot').value);
				var n1 =parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value)+ parseFloat(document.getElementById('cgstTot').value)+ parseFloat(document.getElementById('igstTot').value);
				document.getElementById('totAmt').value   = n1.toFixed(2); 
            }
			function getOthers() {
				if(document.getElementById('handlingCharges').value==""){
						document.getElementById('handlingCharges').value=0.00;
				}
			     //if(document.getElementById('totAfterDisc').value!="" && document.getElementById('vatTot').value!="" && document.getElementById('others').value!="" && document.getElementById('handlingCharges').value!=""){	 
			     if(document.getElementById('totAfterDisc').value!=""  && document.getElementById('others').value!="" && document.getElementById('sgstTot').value!=""  && document.getElementById('cgstTot').value!=""  && document.getElementById('igstTot').value!="" && document.getElementById('handlingCharges').value!=""){	 
				       //var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('vatTot').value)+parseFloat(document.getElementById('serviceTot').value)+parseFloat(document.getElementById('others').value)+parseFloat(document.getElementById('handlingCharges').value);
				       var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value)+parseFloat(document.getElementById('cgstTot').value)+parseFloat(document.getElementById('igstTot').value)+parseFloat(document.getElementById('others').value)+parseFloat(document.getElementById('handlingCharges').value);
					   document.getElementById('totAmt').value   = n.toFixed(2);
				   }
				 if(document.getElementById('others').value==""){
				     //var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('vatTot').value)+parseFloat(document.getElementById('serviceTot').value)+parseFloat(document.getElementById('handlingCharges').value);
				     var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value)+parseFloat(document.getElementById('cgstTot').value)+parseFloat(document.getElementById('igstTot').value)+parseFloat(document.getElementById('handlingCharges').value);
				     document.getElementById('totAmt').value   = n.toFixed(2);
				}		
			}
			function getHandChar(){
				if(!isNaN(document.getElementById('handlingCharges').value)){
					if(document.getElementById('others').value==""){
						document.getElementById('others').value=0.00;
					}
					//if(document.getElementById('totAfterDisc').value!="" && document.getElementById('vatTot').value!="" && document.getElementById('handlingCharges').value!="" && document.getElementById('serviceTot').value!="" && document.getElementById('others').value!="" ){	 
					if(document.getElementById('totAfterDisc').value!=""  && document.getElementById('sgstTot').value!=""  && document.getElementById('cgstTot').value!=""  && document.getElementById('igstTot').value!=""  && document.getElementById('handlingCharges').value!="" && document.getElementById('others').value!="" ){	 
						//var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('vatTot').value)+parseFloat(document.getElementById('handlingCharges').value)+parseFloat(document.getElementById('serviceTot').value)+parseFloat(document.getElementById('others').value);
						var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value)+parseFloat(document.getElementById('cgstTot').value)+parseFloat(document.getElementById('igstTot').value)+parseFloat(document.getElementById('handlingCharges').value)+parseFloat(document.getElementById('others').value);
					  	  document.getElementById('totAmt').value   = n.toFixed(2);
					}
					if(document.getElementById('handlingCharges').value==""){
						//var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('vatTot').value)+parseFloat(document.getElementById('serviceTot').value)+parseFloat(document.getElementById('others').value);
						var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value)+parseFloat(document.getElementById('cgstTot').value)+parseFloat(document.getElementById('igstTot').value)+parseFloat(document.getElementById('others').value);
					    getOthers();
						//document.getElementById('totAmt').value   = n.toFixed(2);
					}
				}
			}
			var acctAssgn="";
			var itemCat="";
			function conditionCheck(line){
				var netPrice=document.getElementById('netPrice'+line).value;
				var quantity=document.getElementById('quantity'+line).value;
				var purUnit=document.getElementById('purUnit').value;
				var service=document.getElementById('serviceEntity').value;
				
				if(purUnit==''){
					alert("Select Purcase Unit");
					document.getElementById('purUnit').focus();
					document.getElementById('conCheck'+line).checked=false;
					return false;
				}
				if(service==''){
					alert("Select Service Entity");
					document.getElementById('serviceEntity').focus();
					document.getElementById('conCheck'+line).checked=false;
					return false;
				}
				if(netPrice=='0.0' || netPrice==""){
					alert("Enter Price");
					document.getElementById('netPrice'+line).focus();
					document.getElementById('conCheck'+line).checked=false;
					return false;
				}
				if(quantity==""||quantity=='0'){
					alert("Enter Quantity");
					document.getElementById('conCheck'+line).checked=false;
					document.getElementById('quantity'+line).focus();
					return false;
				}
				
				document.getElementById("tab_body1").style.display="table";
				//document.getElementById("tab_body2").style.display="none";
				document.getElementById("tab_head2").style.display="table";
				document.getElementById("tab_head1").style.display="table";
				acctAssgn=document.getElementById('acctAssgn'+line).value;
				itemCat=document.getElementById('itemCat'+line).value;
				if(acctAssgn==1001 && itemCat!=1002){
					document.getElementById("costCenterTab"+line).style.display="table";
					document.getElementById("costExternalTab"+line).style.display="none";
					document.getElementById("accountAssetTab"+line).style.display="none";
				}
				if(acctAssgn==1001 && itemCat==1002){
					document.getElementById("costExternalTab"+line).style.display="table";
					document.getElementById("costCenterTab"+line).style.display="table";
					document.getElementById("accountAssetTab"+line).style.display="none";
				}
				if(acctAssgn==1002){
				/*	document.getElementById("accountAssetTab"+line).style.display="table";
					document.getElementById("costExternalTab"+line).style.display="none";
					document.getElementById("costCenterTab"+line).style.display="none";*/
					document.getElementById("tab_head2").style.display="none";
				}
				if(itemCat==1001){
				/*	document.getElementById("accountAssetTab"+line).style.display="table";
					document.getElementById("costExternalTab"+line).style.display="none";
					document.getElementById("costCenterTab"+line).style.display="none";*/
					document.getElementById("tab_head2").style.display="none";
				}
				if(acctAssgn=="" && itemCat==""){
					document.getElementById('tab_body2').style.display="none";
					document.getElementById('tab_head2').style.display="none";
				}
		<%		for(int k=1;k<=totalLines;k++){	%>
					if('conditionTab'+line != 'conditionTab<%=k%>'){
						document.getElementById('conditionTab<%=k%>').style.display="none";
					}
					if('conditionAccountTab'+line != 'conditionAccountTab<%=k%>'){
						document.getElementById('conditionAccountTab<%=k%>').style.display="none";
						document.getElementById('costCenterTab<%=k%>').style.display="none";
						document.getElementById('costExternalTab<%=k%>').style.display="none";
					}	
		<%		}%>
				document.getElementById('conditionTab'+line).style.display="table";
				document.getElementById('conditionAccountTab'+line).style.display="table";
			}
			function tabClick(i){
				var n=i.substring(i.length-1,i.length);
				n*=1;
				for(var j=1;j<=2;j++){
					if(n!=j){	
						document.getElementById("tab_head"+j).style.backgroundColor="lightgrey";
						document.getElementById("tab_head"+j).style.borderBottomColor="gray";
						document.getElementById("tab_head"+j).style.cursor="hand";
						document.getElementById("tab_body"+j).style.display="none";
					}else{
						document.getElementById("tab_head"+j).style.backgroundColor="pink";
						document.getElementById("tab_head"+j).style.borderBottomColor="gray";
						document.getElementById("tab_head"+j).style.cursor="hand";
						document.getElementById("tab_body"+j).style.display="table";
					}
				}
				var tabmsg="";
				if(n==1){
					tabmsg="Conditions";
				}
				if(n==2){
					tabmsg="AccountAssignment";
				}
			}
			function mandatory(){
				var size 		=	$("#prTableLength tbody tr").length-1;
				var vendor=document.getElementById('vendor').value;
				var docDate=document.getElementById('docDate').value;
				var buying=document.getElementById('buyGrp').value;
				var purUnit=document.getElementById('purUnit').value;
				var serviceEntity=document.getElementById('serviceEntity').value;
								
				if(vendor==""){
					alert("Select Vendor");
					return false;
				}
				if(docDate==""){
					alert("Select Document Date");
					return false;
				}
				if(purUnit==""){
					alert("Select Purchase Unit");
					return false;
				}
				if(buying==""){
					alert("Select Buying Group");
					return false;
				}
				if(serviceEntity==""){
					alert("Select Service Entity");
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
							if(document.getElementById('netPrice'+k).value==''){
								alert("Enter Price");
								document.getElementById('netPrice'+k).focus();
								return false;
							}
							if(document.getElementById('store'+k).value==''){
								alert("Enter Store");
								document.getElementById('store'+k).focus();
								return false;
							}
							//Divya
							 if(document.getElementById('quantity'+k).value=='' || document.getElementById('quantity'+k).value==0){
								alert("Enter quantity");
								document.getElementById('quantity'+k).focus();
								return false;
							} 
							if(document.getElementById('pack'+k).value=='' || document.getElementById('pack'+k).value==0){
								alert("Enter Pack");
								document.getElementById('pack'+k).focus();
								return false;
							} 
							if(document.getElementById('netPrice'+k).value=='' || document.getElementById('netPrice'+k).value<=0){
								alert("Enter Rate");
								document.getElementById('netPrice'+k).focus();
								return false;
							} 
							if(document.getElementById('igstId'+k).value==""){
								if(document.getElementById('cgstId'+k).value=="" && document.getElementById('sgstId'+k).value==""){
									alert("Select CGST & SGST  Percentage/ Select IGST Percentage ");
									document.getElementById('igstId'+k).focus();
									return false;
								}
								if(document.getElementById('cgstId'+k).value!="" && document.getElementById('sgstId'+k).value==""){
									alert("Select SGST  Percentage ");
									document.getElementById('sgstId'+k).focus();
									return false;
								}
								if(document.getElementById('sgstId'+k).value!="" && document.getElementById('cgstId'+k).value==""){
									alert("Select CGST  Percentage ");
									document.getElementById('cgstId'+k).focus();
									return false;
								}
							}
						flag=1;
						}
					}
				}
				if(flag==0){
					alert("please select at least row");
					return false;
				}
				//setValue('savePO');
				return true;
			}
			function validateIntegerFields(e){
				var keynum;
				var keychar;
				var numcheck;
				if(window.event){
					keynum=e.keyCode;
				}else if(e.which){
					keynum=e.which;
				}
				if(e.keyCode==37)
					return true;
				keychar=String.fromCharCode(keynum);
				numcheck=/\d/;
				return numcheck.test(keychar);
			}

			function setValue(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.purchaseOrder.dispatch.value=target;
				$('#purchaseOrder').trigger('submit');
			}
			function MM_openBrWindow3(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			function GetValueFromChild(myValue, myVal){
				document.getElementById('matId'+myVal).value=myValue;
				document.getElementById('matId'+myVal).focus();
			}
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				var lineno=theURL.split('@');
				var line=lineno[1];
				var vendor=document.getElementById('vendor').value;
				var docDate=document.getElementById('docDate').value;
				var buying=document.getElementById('buyGrp').value;
				var purUnit=document.getElementById('purUnit').value;
				var serviceEntity=document.getElementById('serviceEntity').value;
				if(vendor==""){
					alert("Select Vendor");
					return false;
				}else if(docDate==""){
					alert("Select Document Date");
					return false;
				}else if(purUnit==""){
					alert("Select Purchase Unit");
					return false;
				}else if(buying==""){
					alert("Select Buying Group");
					return false;
				}else if(serviceEntity==""){
					alert("Select Service Entity");
					return false;
				}else{
					var se=document.getElementById('serviceEntity').value;
					var pu=document.getElementById('purUnit').value;
					document.purchaseOrder.serviceDesc.value=se;
					var len=document.getElementById('tablen').value;
					//  alert(line);
					// var i=0;
					var id=0;
					//	for(i=1;i<len;i++){
					if(document.getElementById('netPrice'+line).value!=""){
						id=''+document.getElementById('netPrice'+line).value;
					}
					//alert(theURL);
					targetWin = window.open(theURL+'@'+id+'&se='+se+'&pu='+pu,winName,features);
					targetWin.focus();
				}
			}
			function GetValue(effective, lineno){
				//alert(effective+lineno);
				document.getElementById('netPrice'+lineno).value=effective;
			}
			function MM_openBrWindow1(theURL,winName,features) { //v2.0
				var desc1=document.getElementById('acctAssgn').value+","+document.getElementById('itemCat').value;
				var acc= 0;
				var itemcat=0;
				var s=winName.split('123');
				var tlen=0;
				tlen=document.getElementById('tablelength').value;
				var i=0;
				var price=0;
				var qty=0;
				if(s[1]==1){
					price=document.getElementById('netPrice1').value;
					qty=document.getElementById('quantity').value;
					acc=document.getElementById('acctAssgn').value;
					itemcat=document.getElementById('itemCat').value;
				}else{
					for(i=2;i<=tlen;i++){
						alert(document.getElementById('netPrice'+i).value);
						price=document.getElementById('netPrice'+i).value;
						qty=document.getElementById('quantity'+i).value;
						acc=document.getElementById('acctAssgn'+i).value;
						itemcat=document.getElementById('itemCat'+i).value;
						alert(qty);
					}
				}
				alert(theURL+'@'+qty+'@'+price+'@'+acc+'@'+itemcat+"&desc="+desc1);
				targetWin = window.open(theURL+'@'+qty+'@'+price+'@'+acc+'@'+itemcat+"&desc="+desc1,winName,features);
				targetWin.focus();
			}
			function displayErrorMessage(msg) {
				if(msg=="ER1"){
					alert(" Combination Doesn't Exit");
				}else if(msg=="ER2"){
					alert(" combination Doesn't exist");
				}else if(msg=="ER3"){
					alert(" Combination Doesn't Exit");
				}else if(msg=="ER4"){
					alert(" combination Doesn't exit");
				}
				if(msg=="ER5")
					alert("PurchaseUnit Doesn't Exist");
			}
			function searchValidation()	{
				var patid=document.getElementById("poID").value;
				if(patid==""){
					alert("Please Provide poID:");
					document.getElementById("poID").focus();
					return false;
				}
				return true;
			}
			function conditionTable(lineNo){
				if(parseInt(document.getElementById('conditionTable'+lineNo).value)!=4){
					var purUnit=document.getElementById('purUnit').value;
					var serviceEntity=document.getElementById('serviceEntity').value;
					var mlastRow=document.getElementById('condItemTable'+lineNo).rows.length-1;
					// set the textbox as readonly ...
					var tbl = document.getElementById('condItemTable'+lineNo);
					var lastRow = tbl.rows.length;
					// if there's no header row in the table, then iteration = lastRow + 1
					var iteration = lastRow;
					var row = tbl.insertRow(lastRow);
					// create a new cell  --0 or Index
					var cell0 = row.insertCell(0);
					var el1 = document.createElement('input') ;
					el1.type="checkbox";
					el1.name = 'condCheck'+lineNo+iteration;
					el1.id = 'condCheck'+lineNo+iteration;
					var textNode = document.createTextNode(' ' +iteration);
					cell0.appendChild(el1);
					cell0.appendChild(textNode);
					el1.checked=true;
					// create a new cell --1
					// create a new cell  --2
					var cell2 = row.insertCell(1);
					var el2 = document.createElement('select') ;
					el2.name = 'condType'+lineNo+iteration;
					el2.id = 'condType'+lineNo+iteration;
					var objOption = document.createElement('option') ;  
					//objOption.text="Select"; 
					//objOption.value="";
					//el2.options.add(objOption) 
			<% 		try{
						Hashtable ht= util.getConditionTypePurchaseList();
						ArrayList listOfIds =(ArrayList)ht.get("Ids");
						int id=0; String desc="";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc = ht.get(id).toString(); 
							if(id!=1006 && id!=1007){ //Added this condition for temporaraly by Anil%>
					var objOption1 = document.createElement('option') ;  
					objOption1.text="<%=desc%>"; 
					objOption1.value="<%=id%>";
					if(iteration==2 && '<%=id%>'==1009) {
						objOption1.selected=true;
						el2.options.add(objOption1)
					}
					if(iteration==3 && '<%=id%>'==1010) {
						objOption1.selected=true;
						el2.options.add(objOption1)
					}
					if(iteration==4 && '<%=id%>'==1008) {
						objOption1.selected=true;
						el2.options.add(objOption1)
					}
					
			<% 		}} }catch(Exception ex){ex.printStackTrace();} %>
					el2.onchange=function (){return calculation(lineNo, iteration)};
					cell2.appendChild(el2); 
					// create a new cell   --3
					var cell3 = row.insertCell(2);
					var el3 = document.createElement('input');
					el3.type = 'text';
					el3.name = 'condTypeAmount'+ lineNo+iteration;
					el3.id = 'condTypeAmount'+lineNo+iteration;
					el3.size = 8;
					el3.maxLength=8;
					el3.onblur=function (){return calculation(lineNo, iteration)};
					cell3.appendChild(el3); 
					// create a new cell   --4
					var cell4 = row.insertCell(3);
					var el4 = document.createElement('input');
					el4.type = 'text';
					el4.name = 'condTypeValue'+lineNo+iteration;
					el4.id = 'condTypeValue'+lineNo+iteration;
					el4.readonly='readonly';
					el4.size = 8;
					el4.maxLength=8;
					cell4.appendChild(el4); 
					// create a new cell --1
					var cell5 = row.insertCell(4);
					var el5 = document.createElement('input');
					el5.type = 'text';
					el5.name = 'curr1'+iteration;
					el5.id = 'curr1'+iteration;
					if(iteration == 4){
						el5.value = 'INR/-';
					}else{
						el5.value = '%';
					}
					el5.size = 6;
					el5.readOnly=true;
					cell5.appendChild(el5);
					document.getElementById('conditionTable'+lineNo).value=lastRow;
				}else{
					alert("No More Charges to Add");
				}
			}
			function calculation(lineNo, it){
				var len= document.getElementById('conditionTable'+lineNo).value;//document.purchaseOrder.tablelength.value;
				var amt=document.getElementById('condTypeAmount'+lineNo+it).value;
				var gp=document.getElementById('condTypeAmount'+lineNo).value;
				var net=document.getElementById('condNetPrice'+lineNo).value;
				var conid=document.getElementById('condType'+lineNo+it).value;
				var qty=document.getElementById('quantityID'+lineNo).value;
				var tax=0;    
				var disc=0;
				var fr=0;
				var discount=0;
				if(conid==1009){
						val= gp*(parseFloat(amt)/100);
						discount=-val;
						document.getElementById('condTypeValue'+lineNo+it).value=-val;
				}
				if(conid==1010){
						var tot=parseFloat(document.getElementById('condNetPrice'+lineNo).value);
						val= tot*(parseFloat(amt)/100);
						document.getElementById('condTypeValue'+lineNo+it).value=val;
				}
				if(conid==1008){
						document.getElementById('condTypeValue'+lineNo+it).value=amt;
					
				}
				var netPrice=gp;
				var effPrice=gp;
				for(var a=2;a<=len;a++){
					if(document.getElementById('condType'+lineNo+a).value!=1008){
						netPrice=parseFloat(netPrice)+parseFloat(document.getElementById('condTypeValue'+lineNo+a).value);
						document.getElementById('condNetPrice'+lineNo).value=netPrice;
						document.getElementById('condAmount'+lineNo).value=netPrice;
						document.getElementById('netPrice'+lineNo).value=netPrice;
						document.getElementById('condEffPrice'+lineNo).value=0;
						document.getElementById('condNetAmount'+lineNo).value=parseFloat(document.getElementById('condNetPrice'+lineNo).value)*parseFloat(document.getElementById('quantityID'+lineNo).value);
						document.getElementById('amount'+lineNo).value=parseFloat(document.getElementById('condNetPrice'+lineNo).value)*parseFloat(document.getElementById('quantityID'+lineNo).value);
					}
				} 
				for(var a=2;a<=len;a++){
					if(document.getElementById('condType'+lineNo+a).value==1008){
						effPrice=parseFloat(netPrice)+parseFloat(document.getElementById('condTypeValue'+lineNo+a).value);
						document.getElementById('condAmount'+lineNo).value=effPrice;
						document.getElementById('condEffPrice'+lineNo).value=effPrice;
						document.getElementById('netPrice'+lineNo).value=effPrice;			
						document.getElementById('condNetAmount'+lineNo).value=parseFloat(document.getElementById('condAmount'+lineNo).value)*parseFloat(document.getElementById('quantityID'+lineNo).value);
					}
				}
			}
			//var sgstPer="";
			function getMaterialIdFromMaterialSFS(id,lineNo,name,center,profit,amount,hsnCode,sgstPer,cgstPer,igstPer) {
					document.getElementById('matId'+lineNo).value 	   = id;
					document.getElementById('matDesc'+lineNo).value    = name;
					document.getElementById("costcenter"+lineNo).value = center;
					document.getElementById("costprofit"+lineNo).value = profit;
					document.getElementById("costamount"+lineNo).value = amount;
					//Divya start
					//$('select[name=sgstId'+lineNo+'] option[value='+sgstPer+']').attr("selected", true);
					//alert("sgst= "+sgstPer+"cgst= "+cgstPer+"igst= "+igstPer);
					document.getElementById("hsnCode"+lineNo).value = hsnCode;
					document.getElementById("sgstId"+lineNo).value = sgstPer;
					document.getElementById("cgstId"+lineNo).value = cgstPer;
					document.getElementById("igstId"+lineNo).value = igstPer;
					//getGstPercentage("",amount,lineNo);
					//Divya end
					document.getElementById('matId'+lineNo).focus();
					//teja
				var tbl	=	document.getElementById('prTableLength').rows.length-1;
				//alert("---tbl---"+tbl);
				if(tbl!=null && tbl !=1){
					//alert("djfl");
					var stId = document.getElementById('store1').value;
					document.getElementById('store'+lineNo).value=stId;
					getStoreCheck(id,lineNo,'matGrp'+lineNo);
					
				}
				
			}
			function addRowToPTable(){
				var currDate=currDateNTime();
				var mlastRow=document.getElementById('prTableLength').rows.length-1;
				var tbl = document.getElementById('prTableLength');
				var lastRow = tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var checkItem = document.createElement('input');
				checkItem.type='checkbox';
				checkItem.checked='true';
				checkItem.name='line'+iteration;
				checkItem.id='line'+iteration;
				cell0.appendChild(checkItem);
				var textNode = document.createTextNode(' '+iteration);
				cell0.appendChild(textNode);
				checkItem.checked=true;
				checkItem.onclick=function (){getCalculation(iteration) };
				// create a new cell --1
/* 				var cell1 = row.insertCell(1);
				var el1 = document.createElement('input');
				el1.type = 'button';
				el1.value="..";
				el1.name = 'con';
				el1.id = 'conCheck' + iteration;
				el1.onclick=function (){conditionCheck(iteration) };
				cell1.appendChild(el1); */
				// create a new cell  --2
				/*var cell2 = row.insertCell(1);
				var el2 = document.createElement('select') ;
				el2.name = 'acctAssgn' + iteration;
				el2.id = 'acctAssgn' + iteration;
				el2.className='input_field_mdropdown';
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el2.options.add(objOption) 
				el2.onchange=function(){accountItemValidation(iteration)};
		<% 	try{
				Hashtable ht= util.getAccountAssingmentList();
				ArrayList listOfIds =(ArrayList)ht.get("Ids");
				int id=0; String desc="";
				for(int i=0;i<listOfIds.size();i++){
					id = Integer.parseInt(listOfIds.get(i).toString());
					desc = ht.get(id).toString();
					if(id==1001){%>
						var objOption1 = document.createElement('option') ;  
						objOption1.text="<%=desc%>"; 
						objOption1.value="<%=id%>";
						objOption1.selected=true;
						el2.options.add(objOption1);
						cell2.appendChild(el2);
				<%	}else{%>
						var objOption1 = document.createElement('option') ;  
						objOption1.text="<%=desc%>"; 
						objOption1.value="<%=id%>";
						el2.options.add(objOption1);
						cell2.appendChild(el2);
				<%	}
				} }catch(Exception ex){ex.printStackTrace();} %>
				 
				// create a new cell   --3
				var cell3 = row.insertCell(2);
				var el3 = document.createElement('select') ;
				el3.name = 'itemCat' + iteration;
				el3.id = 'itemCat' + iteration;
				el3.className='input_field_mdropdown';
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el3.options.add(objOption) 
				el3.onchange=function(){accountItemValidation(iteration)};
			<% 	try{
					Hashtable ht= util.getItemCatgList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString();
						if(id==1002){%>
							var objOption1 = document.createElement('option') ;  
							objOption1.text="<%=desc%>"; 
							objOption1.value="<%=id%>";
							objOption1.selected=true;
							el3.options.add(objOption1)
							cell3.appendChild(el3);
					<%	}else{%>
							var objOption1 = document.createElement('option') ;  
							objOption1.text="<%=desc%>"; 
							objOption1.value="<%=id%>";
							el3.options.add(objOption1)
							cell3.appendChild(el3);
					<%	}
					} 
				}catch(Exception ex){
					ex.printStackTrace();
				} %>*/
				//added by varshini
				var cell4 = row.insertCell(1);
				var el41 = document.createElement('input');
				el41.type = 'button';
				el41.name	= 'matbutton'+iteration;
				el41.id = 'matbutton'+iteration;
				//el41.setAttribute();
				el41.value= '....'
				el41.onclick= function(){MM_openBrWindow3('materialSFS.jsp?lno='+iteration,'123','width=800,height=400')};
				cell4.appendChild(el41); 
							
				// create a new cell   --3
				var cel1l4 = row.insertCell(2);
				var e1l4 = document.createElement('input') ;
				e1l4.type="text";
				e1l4.name = 'matId' + iteration;
				e1l4.id = 'matId' + iteration;
				e1l4.className='input_field_small';
				e1l4.readOnly	=	true;
				e1l4.onblur=function(){getMaterialStoreCheck(this.value, iteration, 'matGrp'+iteration);getUOM(this.value,iteration, 'matGrp'+iteration,'po');geLocation(this.value, iteration, 'matGrp'+iteration)};
				/*var el41 = document.createElement('input') ;
				el41.type="button";
				el41.name = 'materialSearch' + iteration;
				el41.id = 'materialSearch' + iteration;
				el41.value="...";
				cel1l4.appendChild(el41);
				el41.onclick=function(){MM_openBrWindow3('materialSFS.jsp?lno='+iteration,'123','width=800,height=400')};
				*/
				cel1l4.appendChild(e1l4); 

				var cell44 = row.insertCell(3);
				var el42 = document.createElement('input') ;
				el42.type="text";
				el42.name = 'matDesc' + iteration;
				el42.id = 'matDesc' + iteration;
				el42.className='input_field_medium';
				el42.readOnly	=	true;
				cell44.appendChild(el42); 
				// create a new cell   --6
				//Divya
				var cell308 = row.insertCell(4);
				var e308 = document.createElement('input');
				e308.type = 'text';
				e308.name = 'hsnCode' + iteration;
				e308.id = 'hsnCode' + iteration;
				e308.readOnly="true";
				e308.className='input_field_small';	
				cell308.appendChild(e308);
				
				var cell7 = row.insertCell(5);
				var el7 = document.createElement('input') ;
				el7.type="text";
				el7.name = 'quantityUomDesc' + iteration;
				el7.id = 'quantityUomDesc' + iteration;
				el7.className='input_field_small';
				el7.readOnly	=	true;
				cell7.appendChild(el7); 
				var el71 = document.createElement('input') ;
				el71.type="hidden";
				el71.name = 'unitOfMeas' + iteration;
				el71.id = 'unitOfMeas' + iteration;
				cell7.appendChild(el71); 
				//Quantity
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('input');
				el6.type = 'text';
				el6.name = 'quantity' + iteration;
				el6.id = 'quantity' + iteration;
				el6.maxLength=10;
				el6.setAttribute("onkeypress","return isNumberKey(event)");
				el6.className='input_field_small validate[custom[amount]]';
				el6.onblur=function (){getPrice(iteration)};
				cell6.appendChild(el6);
				//Free Qty
				var cell91 = row.insertCell(7);
				var el91 = document.createElement('input');
				el91.type = 'text';
				el91.name = 'Freequantity' + iteration;
				el91.id = 'Freequantity' + iteration;
				el91.maxLength=10;
                el91.setAttribute("onkeypress","return isNumberKey(event)");
				el91.className='input_field_small validate[custom[amount]]';
				cell91.appendChild(el91); 
				//Pack
				var cell92 = row.insertCell(8);
				var el92= document.createElement('input');
				el92.type = 'text';
				el92.name = 'pack' + iteration;
				el92.id = 'pack' + iteration;
				el92.maxLength=10;
                el92.setAttribute("onkeypress","return isNumberKey(event)");
				el92.className='input_field_small validate[custom[integer]]';
				el92.onblur=function (){getTotQty(iteration)};
				cell92.appendChild(el92);
				//Total Qty
				var cell93 = row.insertCell(9);
				var el93 = document.createElement('input');
				el93.type = 'text';
				el93.name = 'totQty' + iteration;
				el93.id = 'totQty' + iteration;
				el93.className='input_field_small';
				el93.readOnly="true";
				cell93.appendChild(el93);
				//Rate
				var cell9 = row.insertCell(10);
				var el9 = document.createElement('input');
				el9.type = 'text';
				el9.name = 'netPrice' + iteration;
				el9.id = 'netPrice' + iteration;
				el9.maxLength=10;
                el9.setAttribute("onkeypress","return isNumberKey(event)");
				el9.className='input_field_small validate';
				el9.onblur=function (){getPrice(iteration);checkMaterialWithSamePrice(this.value,document.getElementById('matId'+iteration).value,iteration)};
				//el9.onkeypress=function (){return validateIntegerFields(event)};
				cell9.appendChild(el9);
				
				//Previous Rate
				var cell33 = row.insertCell(11);
				var el33 = document.createElement('input');
				el33.type = 'button';
				el33.name	= 'ratebutton'+iteration;
				el33.id = 'ratebutton'+iteration;
				//el41.setAttribute();
				el33.value= 'Prev Cost'
				el33.onclick= function(){MM_openBrWindow3('previousDrugRateSFS.jsp?lno='+iteration+"&materialId="+document.getElementById('matId'+iteration).value,'123','width=800,height=400')};
				cell33.appendChild(el33); 
				
				//Amount
				var cell20 = row.insertCell(12);
				var e20 = document.createElement('input');
				e20.type = 'text';
				e20.name = 'amount' + iteration;
				e20.id = 'amount' + iteration;
				e20.readOnly="true";
				e20.className='input_field_small';
				cell20.appendChild(e20);
				//added by rajababu
				var cell61 = row.insertCell(13);
				var el61 = document.createElement('input');
				el61.type = 'text';
				el61.name = 'discount' + iteration;
				el61.id = 'discount' + iteration;
                el61.setAttribute("onkeypress","return isNumberKey(event)");
				el61.className='input_field_small validate';
				el61.value="0";
				el61.onchange=function (){getDiscount(iteration)};
				cell61.appendChild(el61);
				//end by rajababu
				/* var cell21 = row.insertCell(13);
				var e21 = document.createElement('select');
				e21.type = 'text';
				e21.name = 'taxId' + iteration;
				e21.id = 'taxId' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				e21.options.add(objOption) 
				e21.className='input_field_mdropdown';	
				e21.onchange=function(){getTaxPercentage1(this.value,'vatPrice','subTotal',document.getElementById('amount'+iteration).value,iteration)};
			<% 	try{
					Hashtable ht= util.getTaxList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; double desc= 0.00;
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = Double.parseDouble(ht.get(id).toString()); %>
					var objOption1 = document.createElement('option') ;  
					objOption1.text="<%=df.format(desc)%>"; 
					objOption1.value="<%=id%>";
					e21.options.add(objOption1)
			 <% 	} }catch(Exception ex){ex.printStackTrace();} %>
				cell21.appendChild(e21); */
				
				var cell201 = row.insertCell(14);
				var e201 = document.createElement('input');
				e201.type = 'text';
				e201.name = 'discountAmt' + iteration;
				e201.id = 'discountAmt' + iteration;
				//e201.readOnly="readOnly";
                e201.setAttribute("onkeypress","return isNumberKey(event)");
				e201.className='input_field_small validate';
				e201.onchange=function (){getDiscountPercentage(iteration)};
				cell201.appendChild(e201);
				
				/* var cell22 = row.insertCell(15);
				var e22 = document.createElement('input');
				e22.type = 'text';
				e22.name = 'vatPrice' + iteration;
				e22.id = 'vatPrice' + iteration;
				e22.readOnly="true";
				e22.className='input_field_small';	
				cell22.appendChild(e22);
				
				var cell30 = row.insertCell(16);
				var e30 = document.createElement('input');
				e30.type = 'text';
				e30.name = 'subTotal' + iteration;
				e30.id = 'subTotal' + iteration;
				e30.readOnly="true";
				e30.className='input_field_small';	
				cell30.appendChild(e30);	
                //added by varshini
				var cell31 = row.insertCell(17);
				var e31 = document.createElement('select');
				e31.type = 'text';
				e31.name = 'serviceTaxId' + iteration;
				e31.id = 'serviceTaxId' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				e31.options.add(objOption) 
				e31.className='input_field_mdropdown';
				e31.onchange=function(){getServiceTaxPercentage(this.value,iteration)};
				<% 	try{
					Hashtable ht= util.getServiceTaxList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; double desc= 0.00;
					for(int i=0;i<listOfIds.size();i++){
						id   = Integer.parseInt(listOfIds.get(i).toString());
						desc = Double.parseDouble(ht.get(id).toString()); %>
					var objOption1 = document.createElement('option') ;  
					objOption1.text="<%=df.format(desc)%>"; 
					objOption1.value="<%=id%>";
					e31.options.add(objOption1)
				<% 	} }catch(Exception ex){ex.printStackTrace();} %>
				cell31.appendChild(e31);
				
				var cell22 = row.insertCell(18);
				var e22 = document.createElement('input');
				e22.type = 'text';
				e22.name = 'serviceVatPrice' + iteration;
				e22.id = 'serviceVatPrice' + iteration;
				e22.readOnly="true";
				e22.className='input_field_small';	
				cell22.appendChild(e22);
				
				var cell32 = row.insertCell(19);
				var e32 = document.createElement('input');
				e32.type = 'text';
				e32.name = 'serviceSubTotal' + iteration;
				e32.id = 'serviceSubTotal' + iteration;
				e32.readOnly="true";
				e32.className='input_field_small';	
				cell32.appendChild(e32); */
				
				//end of varshini
				
				//Divya
				
				var cell303 = row.insertCell(15);
				var e303 = document.createElement('select');
				e303.type = 'text';
				e303.name = 'cgstId' + iteration;
				e303.id = 'cgstId' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				e303.options.add(objOption) 
				e303.className='input_field_mdropdown';
				e303.onchange=function (){getGstPercentage(document.getElementById('amount'+iteration).value,iteration)};
				<% 	try{
					Hashtable ht= util.getGstTaxList("CGST");
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; double desc= 0.00;
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = Double.parseDouble(ht.get(id).toString()); %>
					var objOption1 = document.createElement('option') ;  
					objOption1.text="<%=df.format(desc)%>"; 
					objOption1.value="<%=id%>";
					e303.options.add(objOption1)
			 <% 	} }catch(Exception ex){ex.printStackTrace();} %> 
				cell303.appendChild(e303);
				
				var cell304 = row.insertCell(16);
				var e304 = document.createElement('input');
				e304.type = 'text';
				e304.name = 'cgstAmt' + iteration;
				e304.id = 'cgstAmt' + iteration;
				e304.readOnly="true";
				e304.className='input_field_small';
                e304.onchange=function (){getGstPercentage(document.getElementById('amount'+iteration).value,iteration)};
				cell304.appendChild(e304);
				var cell301 = row.insertCell(17);
				var e301 = document.createElement('select');
				e301.type = 'text';
				e301.name = 'sgstId' + iteration;
				e301.id = 'sgstId' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				e301.options.add(objOption) 
				e301.className='input_field_mdropdown';
				e301.onchange=function (){getGstPercentage(document.getElementById('amount'+iteration).value,iteration)};
				<% 	try{
					Hashtable ht= util.getGstTaxList("SGST");
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; double desc= 0.00;
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = Double.parseDouble(ht.get(id).toString()); %>
					var objOption1 = document.createElement('option') ;  
					objOption1.text="<%=df.format(desc)%>"; 
					objOption1.value="<%=id%>";
					e301.options.add(objOption1)
			 <% 	} }catch(Exception ex){ex.printStackTrace();} %> 
				cell301.appendChild(e301);
								
				var cell302 = row.insertCell(18);
				var e302 = document.createElement('input');
				e302.type = 'text';
				e302.name = 'sgstAmt' + iteration;
				e302.id = 'sgstAmt' + iteration;
				e302.readOnly="true";
				e302.className='input_field_small';
				cell302.appendChild(e302);
				
				var cell305 = row.insertCell(19);
				var e305 = document.createElement('select');
				e305.type = 'text';
				e305.name = 'igstId' + iteration;
				e305.id = 'igstId' + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				e305.options.add(objOption) 
				e305.className='input_field_mdropdown';
				e305.onchange=function (){getGstPercentage(document.getElementById('amount'+iteration).value,iteration)};
				<% 	try{
					Hashtable ht= util.getGstTaxList("IGST");
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; double desc= 0.00;
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = Double.parseDouble(ht.get(id).toString()); %>
					var objOption1 = document.createElement('option') ;  
					objOption1.text="<%=df.format(desc)%>"; 
					objOption1.value="<%=id%>";
					e305.options.add(objOption1)
			 <% 	} }catch(Exception ex){ex.printStackTrace();} %> 
				cell305.appendChild(e305);
				
				var cell306 = row.insertCell(20);
				var e306 = document.createElement('input');
				e306.type = 'text';
				e306.name = 'igstAmt' + iteration;
				e306.id = 'igstAmt' + iteration;
				e306.readOnly="true";
				e306.className='input_field_small';
				cell306.appendChild(e306);  
				
				var cell307 = row.insertCell(21);
				var e307 = document.createElement('input');
				e307.type = 'text';
				e307.name = 'serviceGstTot' + iteration;
				e307.id = 'serviceGstTot' + iteration;
				e307.readOnly="true";
				e307.className='input_field_small';	
				cell307.appendChild(e307);
				
				
			//Divya end
			
				var cell8 = row.insertCell(22);
				var el8 = document.createElement('input');
				el8.type = 'text';
				el8.name = 'delDate' + iteration;
				el8.id = 'delDate' + iteration;
				el8.className='input_field_small';
				el8.readOnly= 'true';
				el8.className='input_field_small validate[custom[custdate],future[now]] text-input datepicker';
				//$("#delDate"+iteration).val(dateFormat(new Date(), "DD/MM/YYYY"));
				el8.value=dateFormat(new Date(), "DD/MM/YYYY");
				cell8.appendChild(el8);
				// create a new cell   --7
				
				// create a new cell   --6
				var cell13 = row.insertCell(23);								
				var e23 = document.createElement('select') ;
				e23.name = 'matGrp' + iteration;
				e23.id = 'matGrp' + iteration;
				e23.className='input_field_mdropdown';
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				e23.options.add(objOption) 
		<% 	try{
				//Hashtable ht= util.getServiceMaterialGroupList();
				Hashtable ht= util.getMasterMaterialGroupList();
				ArrayList listOfIds =(ArrayList)ht.get("Ids");
				int id=0; String desc="";
				for(int i=0;i<listOfIds.size();i++){
					id = Integer.parseInt(listOfIds.get(i).toString());
					desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				e23.options.add(objOption1)
		 <% 	} }catch(Exception ex){ex.printStackTrace();} %>
				cell13.appendChild(e23); 
				var cell15 = row.insertCell(24);
				var e25 = document.createElement('select') ;
				e25.name = 'location' + iteration;
				e25.id = 'location' + iteration;
				e25.className='input_field_mdropdown';
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				e25.options.add(objOption) 
		<% 	try{
				Hashtable ht= util.getLocationList();
				ArrayList listOfIds =(ArrayList)ht.get("Ids");
				int id=0; String desc="";
				for(int i=0;i<listOfIds.size();i++){
					id = Integer.parseInt(listOfIds.get(i).toString());
					desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				e25.options.add(objOption1)
		<% 		} }catch(Exception ex){ex.printStackTrace();} %>
				e25.onchange=function(){getServiceWithLocation(e25.value,'location',iteration,document.getElementById('purUnit').value)};
				cell15.appendChild(e25);
				// create a new cell   --6
				var cell16 = row.insertCell(25);
				var e26 = document.createElement('select') ;
				e26.name = 'store' + iteration;
				e26.id = 'store' + iteration;
				e26.className='input_field_mdropdown';
				var objOption = document.createElement('option') ;  
				objOption.text=""; 
				objOption.value="";
				e26.options.add(objOption) 
		<% 	try{
                int locationId=0;
				Hashtable ht= util.getStroesByLocation(locationId);
				ArrayList listOfIds =(ArrayList)ht.get("Ids");
				int id=0; String desc="";
				for(int i=0;i<listOfIds.size();i++){
					id = Integer.parseInt(listOfIds.get(i).toString());
					desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				e26.options.add(objOption1)
		<% 		} }catch(Exception ex){ex.printStackTrace();} %>
				e26.onchange=function(){getStoreCheck(document.getElementById('matId'+iteration).value, iteration, 'matGrp'+iteration);policyDisable(document.getElementById('matId'+iteration).value, iteration, 'matGrp'+iteration);};
				cell16.appendChild(e26); 
				
				//added by rajababu for profit center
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
				cell16.appendChild(el16);
				cell16.appendChild(el15);
				cell16.appendChild(el14);
				
				//end by rajababu		
				var cell123 = row.insertCell(26);
				var textNode = document.createTextNode('Direct');
				cell123.appendChild(textNode);
				document.purchaseOrder.tablelength.value=lastRow;
				var e_desc = document.createElement('input');
				e_desc.type = 'hidden';
				e_desc.name = 'desc' + iteration;
				e_desc.id = 'desc' + iteration;
				e_desc.size = 11;
				e_desc.value='Direct';
				cell123.appendChild(e_desc);
				
				//added by varshini
				/*var cell32 = row.insertCell(27);
				var e32 = document.createElement('input');
				e32.type = 'button';
				e32.name = 'add' + iteration;
				e32.id = 'add' + iteration;
				e32.value = 'AddRow'; 
				e32.className='input_field_small';	
				cell32.appendChild(e32);
				e32.onclick=function(){addRowToPTable(iteration+1)};
				dynCalendar(iteration);
				$("#purchaseOrder").validationEngine();*/
			}
			function dynCalendar(num) {				
				$('#delDate'+num).datepicker({ 
					 	minDate:0,
						dateFormat: 'dd/mm/yy',
				   });
			}
			function addExternalTab(line){
				var mlastRow=document.getElementById('exterTable'+line).rows.length-2;
				var tbl = document.getElementById('exterTable'+line);
				var lastRow = tbl.rows.length-1;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var checkItem = document.createTextNode(' '+iteration);
				var el10 = document.createElement('input') ;
				el10.type="checkbox";
				el10.name = 'condAccCheck'+line+iteration;
				el10.id =  'condAccCheck'+line+iteration;
				cell0.appendChild(el10);
				cell0.appendChild(checkItem);
				//el10.checked=true;
				// create a new cell  --2
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('select') ;
				el1.name = 'txtRow' + line+iteration;
				el1.id =  'txtRow' + line+iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el1.options.add(objOption) 
				el1.onchange=function(){getExternalServiceUOM(el1.value, line+''+iteration)};
		<% 		try{
					Hashtable ht= util.getServiceMaterialForExternal();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString();%>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el1.options.add(objOption1)
		<% 		} }catch(Exception ex){ex.printStackTrace();} %>
				cell1.appendChild(el1); 
				// create a new cell   --3
				var cel1l4 = row.insertCell(2);
				var e1l4 = document.createElement('input') ;
				e1l4.type="text";
				e1l4.name = 'costExtSerQuantity' +line+ iteration;
				e1l4.id = 'costExtSerQuantity' + line+iteration;
				e1l4.size="8";
				e1l4.maxLength=8;
				cel1l4.appendChild(e1l4); 
				var cell2 = row.insertCell(3);
				var el3 = document.createElement('select') ;
				el3.name = 'uuom' + line+iteration;
				el3.id =  'uuom' + line+iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el3.options.add(objOption) 
		<% 		try{
					Hashtable ht= util.getUOMList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString();%>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el3.options.add(objOption1)
		<% 		} }catch(Exception ex){ex.printStackTrace();} %>
				cell2.appendChild(el3); 
				var cell44 = row.insertCell(4);
				var el42 = document.createElement('input') ;
				el42.type="text";
				el42.name = 'grossPrice' + line+iteration;
				el42.id = 'grossPrice' +line+ iteration;
				el42.size="8";
				el42.maxLength=8;
				//el42.setAttribute();
				cell44.appendChild(el42); 
				// create a new cell   --6
				var cell6 = row.insertCell(5);
				var el6 = document.createElement('input');
				el6.type = 'text';
				el6.size = 5;
				el6.value='INR/-';
				cell6.appendChild(el6);
				document.getElementById('externalTblLength'+line).value=lastRow;
			}
			function getServiceEntity(){
				if(document.getElementById('serviceEntity').value==""){
					alert("Select Service Entity");
					return false;
				}else{
					var se=document.getElementById('serviceEntity').value;
					document.purchaseOrder.serviceDesc.value=se;
					return true;
				}
				return true;
			}
			var tabs=4;
			function mouseOverTab(i){
				var n=i.substring(i.length-1,i.length);
				var tab_body_display=document.getElementById("tab_body"+n).style.display;
				if(tab_body_display=="none"){
					document.getElementById(i).style.borderBottomColor="white";
				}
			}
			function mouseOutTab(i)	{
				var n=i.substring(i.length-1,i.length);
				var tab_body_display=document.getElementById("tab_body"+n).style.display;
				if(tab_body_display=="none"){
					document.getElementById(i).style.borderBottomColor="gray";
				}
			}
			function getUOMAjax(val,uomName,mGrpName,textBox){
				if (val=="")
					document.getElementById(textBox).style.visibility="visible";
				else
					document.getElementById(textBox).style.visibility="hidden";
				getUOM(val,uomName,mGrpName);
			}
			function an(){
				if(document.getElementById("check1").value=="PR"){
					document.getElementById("rfqItem").style.display="none";	
					document.getElementById("prItem").style.display="inline";
					document.getElementById("prTableLength").style.display="inline";
					document.getElementById("contractItem").style.display="none";
					document.getElementById("Direct1").style.display="none";
					document.getElementById("Direct").style.display="none";
				}
				if(document.getElementById("check1").value=="RFQ"){
					document.getElementById("rfqItem").style.display="inline";
					document.getElementById("prItem").style.display="inline";
					document.getElementById("prTableLength").style.display="none";
					document.getElementById("contractItem").style.display="none";
					document.getElementById("Direct1").style.display="none";
					document.getElementById("Direct").style.display="none";
				}
				if(document.getElementById("check1").value=="Contract"){
					document.getElementById("rfqItem").style.display="none";
					document.getElementById("prItem").style.display="inline";
					document.getElementById("prTableLength").style.display="none";
					document.getElementById("contractItem").style.display="inline";
					document.getElementById("Direct1").style.display="none";
					document.getElementById("Direct").style.display="none";
				}
				if(document.getElementById("check1").value=="Direct"){
					document.getElementById("rfqItem").style.display="none";
					document.getElementById("prItem").style.display="none";
					document.getElementById("prTableLength").style.display="none";
					document.getElementById("contractItem").style.display="none";
					document.getElementById("Direct1").style.display="inline";
					document.getElementById("Direct").style.display="inline";
				}
			}
			function addID(desc, id){
				var mlastRow=document.getElementById('mytable').rows.length;
				var tbl = document.getElementById('mytable');
				var lastRow = tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration = lastRow-2;
				var row = tbl.insertRow(lastRow);
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var el11 = document.createTextNode("Create PO W.R.To:  ") ;
				cell0.appendChild(el11); 
				var el2 = document.createElement('select') ;
				el2.name = 'check1' + iteration;
				el2.id = 'check1' + iteration;
				var line='1'+iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				el2.options.add(objOption) 
				var objOption1 = document.createElement('option') ;  
				objOption1.text="PR"; 
				objOption1.value="PR";
				el2.options.add(objOption1) 
				var objOption2 = document.createElement('option') ;  
				objOption2.text="RFQ"; 
				objOption2.value="RFQ";
				el2.options.add(objOption2) 
				var objOption3 = document.createElement('option') ;  
				objOption3.text="Contract"; 
				objOption3.value="Contract";
				el2.options.add(objOption3) 
				var objOption4 = document.createElement('option') ;  
				objOption4.text="Direct"; 
				objOption4.value="Direct";
				el2.options.add(objOption4) 
				el2.onchange=function(){selectbutton(line)};
				cell0.appendChild(el2); 
				// create a new cell   --2
				var cell1 = row.insertCell(1);
				var el12 = document.createTextNode("#No ") ;
				cell1.appendChild(el12); 
				cell1.appendChild(el12); 
				var el1 = document.createElement('input') ;
				el1.type='text';
				el1.name = 'prfID' + iteration;
				el1.id = 'prfID' + iteration;
				el1.size=15;
				el1.maxLength=15;
				if(id!='')
					el1.value=id;
				cell1.appendChild(el1);
				var cell3 = row.insertCell(2);
				var el13 = document.createTextNode("") ;
				cell3.appendChild(el13);
				if(desc=='PR')
					objOption1.selected="selected";
				if(desc=='RFQ')
					objOption2.selected="selected";
				if(desc=='Contract')
					objOption3.selected="selected";
				if(desc=='Direct')
					objOption4.selected="selected";
				var e12a = document.createElement('input');
				e12a.type='button';
				e12a.name='prsearch1'+ iteration;
				e12a.id='prsearch1'+ iteration;
				e12a.value="...";
				e12a.onclick=function(){MM_openBrWindow2('purchaseRequisitionSearch.jsp?lno=0','123','width=750,height=450','pr',iteration)};
				e12a.style.display='none';
				cell1.appendChild(e12a);
				var e12a = document.createElement('input');
				e12a.type='button';
				e12a.name='contractSearch1'+ iteration;
				e12a.id='contractSearch1'+ iteration;
				e12a.onclick=function(){MM_openBrWindow2('contractSearch.jsp','123','width=750,height=450','contract',iteration)};
				e12a.style.display='none';
				e12a.value="...";
				cell1.appendChild(e12a);
				var e12a = document.createElement('input');
				e12a.type='button';
				e12a.name='rfqsearch1'+ iteration;
				e12a.id='rfqsearch1'+ iteration;
				e12a.onclick=function(){MM_openBrWindow2('rfqSearch.jsp?lno=0','123','width=750,height=450','rfq',iteration)};
				e12a.style.display='none';
				e12a.value="...";
				cell1.appendChild(e12a);
				document.purchaseOrder.tablelength.value=lastRow;
			}
			function op(){
				if(document.getElementById("check").value=="PR"){
					document.getElementById("prTableLength").style.display="inline";
					document.getElementById("Direct1").style.display="none";
					document.getElementById("Direct").style.display="none";
				}
				if(document.getElementById("check").value=="RFQ"){			
					document.getElementById("rfqItem").style.display="inline";
					document.getElementById("prItem").style.display="inline";
					document.getElementById("prTableLength").style.display="none";
					document.getElementById("contractItem").style.display="none";
					document.getElementById("Direct1").style.display="none";
					document.getElementById("Direct").style.display="none";
				}
				if(document.getElementById("check").value=="Contract"){
					document.getElementById("rfqItem").style.display="none";
					document.getElementById("prItem").style.display="inline";
					document.getElementById("prTableLength").style.display="none";
					document.getElementById("contractItem").style.display="inline";
					document.getElementById("Direct1").style.display="none";
					document.getElementById("Direct").style.display="none";
				}
				if(document.getElementById("check").value=="Direct"){
					document.getElementById("prTableLength").style.display="none";
					document.getElementById("Direct1").style.display="inline";
					document.getElementById("Direct").style.display="inline";
				}
		  
			}
			function checkVendor(detail){
				if(detail=='serviceEntity'){
					if(document.getElementById('vendor').value==""){
						alert("First select Vendor");
						document.getElementById('serviceEntity').value="";
					}else{
						if(document.getElementById('serviceEntity').value!="")
							getServiceWithLocation(document.getElementById('serviceEntity').value,'service','',document.getElementById('purUnit').value);
					}
				}
				if(detail=='purUnit'){
					if(document.getElementById('vendor').value==""){
						alert("First select Vendor");
						document.getElementById('purUnit').value="";
						return false;
					}
					if(document.getElementById('serviceEntity').value==""){
						alert("First select Service Entity");
						document.getElementById('purUnit').value="";
						return false;
					}
					if(document.getElementById('purUnit').value!="")
						getLocFromPUandSE(document.getElementById('serviceEntity').value, document.getElementById('purUnit').value,'');	
				}
			}
			function getContractQuantity(value,desc,id,line){
				if(desc=='Contract' || desc=='RFQ'){
					//getContractQty(value,desc,id,line);
				}
			}
			function currDateNTime(){
				var currMonth = new Date().getMonth();
				var currYear = new Date().getFullYear();
				var currDay = new Date().getDate();
				//document.getElementById("docDate").value = currDay+"/"+(currMonth+1)+"/"+currYear ;
				return currDay+"/"+(currMonth+1)+"/"+currYear;
			}
			function selectbutton(line){
				if(document.getElementById('check'+line).value=='PR'){
					document.getElementById('prsearch'+line).style.display="inline";
					document.getElementById('rfqsearch'+line).style.display="none";
					document.getElementById('contractSearch'+line).style.display="none";
				}
				if(document.getElementById('check'+line).value=='RFQ'){
					document.getElementById('prsearch'+line).style.display="none";
					document.getElementById('rfqsearch'+line).style.display="inline";
					document.getElementById('contractSearch'+line).style.display="none";
				}
				if(document.getElementById('check'+line).value=='Contract'){
					document.getElementById('prsearch'+line).style.display="none";
					document.getElementById('rfqsearch'+line).style.display="none";
					document.getElementById('contractSearch'+line).style.display="inline";
				}
				if(document.getElementById('check'+line).value=='Direct' || document.getElementById('check'+line).value==''){
					document.getElementById('prsearch'+line).style.display="none";
					document.getElementById('rfqsearch'+line).style.display="none";
					document.getElementById('contractSearch'+line).style.display="none";
					//document.getElementById('Direct').style.display="table";
					//addRowToPTable();
				}
			}
			var detail="";
			var line;
			function MM_openBrWindow2(theURL,winName,features,det,li) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
				detail=det;
				line=li;
			}
			function GetValueFromChild2(myValue){
				document.getElementById('prfID'+line).value = myValue;
				document.getElementById('prfID'+line).focus();
			}
			function GetValueFromChild21(myValue){
				document.getElementById('prfID').value = myValue;
				document.getElementById('prfID').focus();
				//Divya
				//document.getElementById('hsnCode'+line).value = hsnCode;
			}
			function getDiscount(line){
				//alert("getdiscount");
				var discountamt=0;
			    var n = document.getElementById('netPrice'+line).value * document.getElementById('quantity'+line).value;
			    document.getElementById('amount'+line).value=n.toFixed(2);
			    var amountval=document.getElementById('amount'+line).value;
			    var quantity=document.getElementById('quantity'+line).value;
			    var price=document.getElementById('netPrice'+line).value;
				var discountper=document.getElementById('discount'+line).value;
				//added by varshini
				if(discountper!="" && discountper>0){
				//	alert("getdiscount-- if");
					if(discountper<=100){
						discountamt=(parseFloat(quantity)*parseFloat(price)*parseFloat(discountper))/100;
						document.getElementById('discountAmt'+line).value=discountamt.toFixed(2);
						/* document.getElementById("taxId"+line).value				=	"";
						document.getElementById("vatPrice"+line).value			=	"";
						document.getElementById("subTotal"+line).value			=	"";
						document.getElementById("serviceTaxId"+line).value		=	"";
						document.getElementById("serviceVatPrice"+line).value	=	"";
						document.getElementById("serviceSubTotal"+line).value	=	""; */
						getCalculation(line);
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
					/* document.getElementById("taxId"+line).value				=	"";
					document.getElementById("vatPrice"+line).value			=	"";
					document.getElementById("subTotal"+line).value			=	"";
					document.getElementById("serviceTaxId"+line).value		=	"";
					document.getElementById("serviceVatPrice"+line).value	=	"";
					document.getElementById("serviceSubTotal"+line).value	=	"";*/
					document.getElementById('discountAmt'+line).value=""; 
					//getCalculation(line);
					
				}
				if(document.getElementById('discountAmt'+line).value!=""){
					var amountAfterDis=parseFloat(amountval)-parseFloat(discountamt);
			        document.getElementById('amount'+line).value=amountAfterDis.toFixed(2);
				}else{
					document.getElementById('amount'+line).value=amountval;
				}
				getGstPercentage(document.getElementById('amount'+line).value,line);
				getCalculation(line);
			}
			function getGstPercentage(amount,line){
				//alert("gstper type  "+type+" subtot "+subtotal);
				var skillsSelect; 
				var selectedText;
				var sgstAmt;
				var cgstAmt;
				var igstAmt;
				var serviceGstTot=amount;
				if(document.getElementById("cgstId"+line).value!="" ){
					//alert("cgst="+document.getElementById("cgstId"+line).value)
					 skillsSelect = document.getElementById("cgstId"+line);
					 selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					cgstAmt= (parseFloat(amount)*parseFloat(selectedText))/100;
					document.getElementById("cgstAmt"+line).value=cgstAmt.toFixed(2);
					serviceGstTot =parseFloat(serviceGstTot)+parseFloat(cgstAmt);
				    document.getElementById("serviceGstTot"+line).value=serviceGstTot.toFixed(2);
					document.getElementById('igstId'+line).disabled=true;
					//alert("cgst= "+cgstAmt+" serviceGstTot= "+serviceGstTot);
					//getCalculation(line);
				}else{
				  	document.getElementById("cgstAmt"+line).value="";
					document.getElementById('igstId'+line).disabled=false;
				  	//document.getElementById("serviceGstTot"+line).value="";
				}
			    if(document.getElementById("sgstId"+line).value!=""){
					//alert("sgst="+document.getElementById("sgstId"+line).value)
			         skillsSelect = document.getElementById("sgstId"+line);
				     selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					sgstAmt= (parseFloat(amount)*parseFloat(selectedText))/100;
					document.getElementById("sgstAmt"+line).value=sgstAmt.toFixed(2);
					//alert("sgst= "+sgstAmt);
					serviceGstTot =parseFloat(serviceGstTot)+parseFloat(sgstAmt);
				    document.getElementById("serviceGstTot"+line).value=serviceGstTot.toFixed(2);
					document.getElementById('igstId'+line).disabled=true;
					//alert(" serviceGstTot= "+serviceGstTot);
					//getCalculation(line);
				}else{
				  	document.getElementById("sgstAmt"+line).value="";
					document.getElementById('igstId'+line).disabled=false;
				  	//document.getElementById("serviceGstTot"+line).value="";
					
				}
				
				if(document.getElementById("igstId"+line).value!="" ){
					//alert("igst="+document.getElementById("igstId"+line).value)
					 skillsSelect = document.getElementById("igstId"+line);
					 selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
					igstAmt= (parseFloat(amount)*parseFloat(selectedText))/100;
					document.getElementById("igstAmt"+line).value=igstAmt.toFixed(2);
					serviceGstTot =parseFloat(serviceGstTot)+parseFloat(igstAmt);
				    document.getElementById("serviceGstTot"+line).value=serviceGstTot.toFixed(2);
					document.getElementById('sgstId'+line).disabled=true;
					document.getElementById('cgstId'+line).disabled=true;
					document.getElementById("sgstId"+line).value="";
					document.getElementById("cgstId"+line).value="";
					document.getElementById("sgstAmt"+line).value="";
					document.getElementById("cgstAmt"+line).value="";
					//alert("igst= "+igstAmt+" serviceGstTot= "+serviceGstTot);
					//getCalculation(line);
				}else{
				  	document.getElementById("igstAmt"+line).value="";
					document.getElementById('sgstId'+line).disabled=false;
					document.getElementById('cgstId'+line).disabled=false;
				  	//document.getElementById("serviceGstTot"+line).value="";
				}
                
                 //Added condition for CGST & SGST should same by srikar
				/* if(document.getElementById("cgstId"+line).value == 1001){				
                   document.getElementById("sgstId"+line).value=1006;
                }else if(document.getElementById("cgstId"+line).value == 1002){
                   document.getElementById("sgstId"+line).value=1007;
                }else if(document.getElementById("cgstId"+line).value == 1003){
                  document.getElementById("sgstId"+line).value=1008;
                }else if(document.getElementById("cgstId"+line).value == 1004){
                  document.getElementById("sgstId"+line).value=1009;
                }else if(document.getElementById("cgstId"+line).value == 1005){
                  document.getElementById("sgstId"+line).value=1010;
                }else if(document.getElementById("cgstId"+line).value == ""){
                  document.getElementById("sgstId"+line).value="";
                }        */    
              //Added condition for CGST & SGST should same by srikar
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
				// end here
                
				getCalculation(line);
				
			}
			/* function getTaxPercentage1(taxper,vatprice,subtotal,amount,line){
			    if(document.getElementById("taxId"+line).value!=""){
			        var skillsSelect = document.getElementById("taxId"+line);
				    var selectedText = skillsSelect.options[skillsSelect.selectedIndex].text;
				    var vatAmt= (parseFloat(amount)*parseFloat(selectedText))/100;
			        document.getElementById("vatPrice"+line).value=vatAmt.toFixed(2);
			        var subTotal=parseFloat(vatAmt)+parseFloat(amount);
				    document.getElementById("subTotal"+line).value=subTotal.toFixed(2);
				    //added by varshini
				    document.getElementById("serviceTaxId"+line).value="";
					document.getElementById("serviceSubTotal"+line).value="";
					document.getElementById("serviceVatPrice"+line).value ="";
					getCalculation(line);
				}else{
				  	document.getElementById("vatPrice"+line).value="";
			        document.getElementById("subTotal"+line).value="";
					//added by varshini
				    document.getElementById("serviceTaxId"+line).value="";
					document.getElementById("serviceSubTotal"+line).value="";
					document.getElementById("serviceVatPrice"+line).value ="";
					getCalculation(line);
					//document.getElementById("totAmt").value =amount;
				}  
			} */
			//added by varshini
			/* function getServiceTaxPercentage(taxper,line){
				if(document.getElementById("subTotal"+line).value!=""){
					if(document.getElementById("serviceTaxId"+line).value!=""){
						var serviceTaxPer 		=  	document.getElementById("serviceTaxId"+line);
						var serviceText    		=  	serviceTaxPer.options[serviceTaxPer.selectedIndex].text;
						var subTotal       		=	document.getElementById("subTotal"+line).value;
						var serviceAmt			= 	(parseFloat(subTotal)*parseFloat(serviceText))/100;
						document.getElementById("serviceVatPrice"+line).value 	= 	serviceAmt.toFixed(2);
						var serviceTaxPerAmt	=	(parseFloat(subTotal)*parseFloat(serviceText))/100;
						var serviceTaxTotal		=	parseFloat(subTotal)+parseFloat(serviceTaxPerAmt);
						document.getElementById("serviceSubTotal"+line).value	=	serviceTaxTotal.toFixed(2);
						getCalculation(line);
					}else{
						document.getElementById("serviceVatPrice"+line).value	=	"";
						document.getElementById("serviceSubTotal"+line).value	=	"";
						getCalculation(line);
					}
				}else{
					if(document.getElementById("serviceTaxId"+line).value!=""){
						var serviceTaxPer 		=  	document.getElementById("serviceTaxId"+line);
						var serviceText    		=  	serviceTaxPer.options[serviceTaxPer.selectedIndex].text;
						var amount       		=	document.getElementById("amount"+line).value;
						var serviceAmt			= 	(parseFloat(amount)*parseFloat(serviceText))/100;
						document.getElementById("serviceVatPrice"+line).value 	= 	serviceAmt.toFixed(2);
						var serviceTaxPerAmt	=	(parseFloat(amount)*parseFloat(serviceText))/100;
						var serviceTaxTotal		=	parseFloat(amount)+parseFloat(serviceTaxPerAmt);
						document.getElementById("serviceSubTotal"+line).value	=	serviceTaxTotal.toFixed(2);
						getCalculation(line);
					}else{						
						document.getElementById("serviceVatPrice"+line).value	=	"";
						document.getElementById("serviceSubTotal"+line).value	=	"";
						getCalculation(line);
					}
				}
			} */
			function getDiscountPercentage(line){
				var n = document.getElementById('netPrice'+line).value * document.getElementById('quantity'+line).value;
				document.getElementById('amount'+line).value=n.toFixed(2);
				var amountval	=	document.getElementById('amount'+line).value;
				var quantity	=	document.getElementById('quantity'+line).value;
				var price		=	document.getElementById('netPrice'+line).value;
				var discountamt	=	document.getElementById('discountAmt'+line).value;
				if(discountamt!=""){
					if(discountamt<=parseFloat(amountval)){
					  var  discountPer=parseFloat(discountamt)/(parseFloat(quantity)*parseFloat(price))*100;
					  document.getElementById("discount"+line).value	=	discountPer.toFixed(2);
					}else{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'purchase order', 
							message:  'Discount Amount should not be greater than Total Amount', 
							timeout:   3000 
						}); 
						document.getElementById("discountAmt"+line).value	="";
						document.getElementById("discount"+line).value	="";
					}
				}else{
					document.getElementById("discount"+line).value	="";
				}
				if(document.getElementById('discountAmt'+line).value!=""){
					var amountAfterDis=parseFloat(amountval)-parseFloat(discountamt);
			        document.getElementById('amount'+line).value=amountAfterDis.toFixed(2);
				}else{
					document.getElementById('amount'+line).value=amountval;
				}
				getCalculation(line);
				/* document.getElementById("taxId"+line).value				=	"";
				document.getElementById("vatPrice"+line).value			=	"";
				document.getElementById("subTotal"+line).value			=	"";
				document.getElementById("serviceTaxId"+line).value		=	"";
				document.getElementById("serviceVatPrice"+line).value	=	"";
				document.getElementById("serviceSubTotal"+line).value	=	""; */
			}
			function geLocation(matid,iteration,matdesc){
				if(matid!=null&& matdesc !=null){ 
				   document.getElementById("location"+iteration).value=1001;
				}
			}
			function getDiscountAmtFromPerc(val){
				var totAmnt =document.getElementById("totAmt").value;
				if(val<=100){
					var discAmnt = (parseFloat(totAmnt)*parseFloat(val))/100;
					document.getElementById("disAmt").value=discAmnt.toFixed(2);
					document.getElementById("amtAfterDisc").value=(totAmnt-discAmnt).toFixed(2);
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'purchase order', 
						message:  'Discount % should not be greater than 100', 
						timeout:   3000 
					}); 
					document.getElementById("disPerc").value="";
					document.getElementById("disAmt").value="";
					document.getElementById("amtAfterDisc").value="";
				}
			}
			function getDiscountPercFromAmt(val){
				var totAmnt =document.getElementById("totAmt").value;
				if(val>0 && val<=parseFloat(totAmnt)){
					var discPerc = (val/totAmnt)*100;
					document.getElementById("disPerc").value = discPerc.toFixed(0);
					document.getElementById("amtAfterDisc").value =(totAmnt-val).toFixed(2);
				}else{
					jQuery.blockUI( { 
						theme:     true, 
						title:    'purchase order', 
						message:  'Discount Amount should not be greater than Total Amount', 
						timeout:   3000 
					}); 
					document.getElementById("disPerc").value="";
					document.getElementById("disAmt").value="";
					document.getElementById("amtAfterDisc").value="";
				}
			}
			function checkMaterialWithSamePrice(price,matId,id){
				var lineIdArray=[];
				$('#prTableLength tr').each(function() {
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
				var orgMatId = document.getElementById("matId"+id).value;
				var orgPrice = document.getElementById("netPrice"+id).value;
				var currentRow = id;
				for(var i=maxLineNumOfTable;i>=minLineNumberOfTable;i--){
					if(document.getElementById("matId"+i).value!=null &&document.getElementById("netPrice"+i).value!=null){
						var tmpMatId = document.getElementById("matId"+i).value;
					    var tmpPrice = document.getElementById("netPrice"+i).value;
						if(currentRow!=i && tmpMatId!=null && tmpMatId!="" &&tmpPrice!=null && tmpPrice!="" && (orgMatId==tmpMatId && orgPrice==tmpPrice)){
							alert("Same material with same price already exists");
							document.getElementById("netPrice"+currentRow).value="";
							break;
						}
					}
				}
				
			}//end of varshini
			//Divya 
			function getPreviousDrugRateSFS(iteration){
				MM_openBrWindow3('previousDrugRateSFS.jsp?lno='+iteration+"&materialId="+document.getElementById('matId'+iteration).value,'123','width=800,height=400');
			} 
//Added by srikar for numbere validations
          function isNumberKey(evt){
				var charCode = (evt.which) ? evt.which : evt.keyCode;
				if (charCode != 46 && charCode > 31 && (charCode < 48 || charCode > 57))
				return false;
				return true;
			}
//End here
         function resetTable() {
			    document.getElementById('vendor').value='';
				document.getElementById('serviceEntity').value='1001';
				document.getElementById('buyGrp').value='1024';
				document.getElementById('purUnit').value='1003';
				document.getElementById('acctAssgn').value='1001';
				document.getElementById('itemCat').value='1002';
				//document.getElementById('docDate').value='';
				$("#docDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				document.getElementById('matId1').value='';
				document.getElementById('matDesc1').value='';
				document.getElementById('hsnCode1').value='';
				document.getElementById('quantityUomDesc1').value='';
				document.getElementById('quantity1').value='';
				document.getElementById('Freequantity1').value='';
				document.getElementById('pack1').value='';
				document.getElementById('totQty1').value='';
				document.getElementById('netPrice1').value='';
				//document.getElementById('vendor').value='';
				document.getElementById('amount1').value='';
				document.getElementById('discount1').value='';
				document.getElementById('discountAmt1').value='';
				document.getElementById('cgstId1').value='';
				document.getElementById('cgstAmt1').value='';
				document.getElementById('sgstId1').value='';
				document.getElementById('sgstAmt1').value='';
				document.getElementById('igstId1').value='';
				document.getElementById('igstAmt1').value='';
				document.getElementById('serviceGstTot1').value='';
				document.getElementById('delDate1').value='';
				document.getElementById('matGrp1').value='';
				document.getElementById('location1').value='';
				document.getElementById('store1').value='';
				document.getElementById('desc1').value='';
				document.getElementById('costamount1').value='';
				document.getElementById('costprofit1').value='';
				document.getElementById('costcenter1').value='';
				
				document.getElementById('grandTot').value='';
				document.getElementById('disTot').value='';
				document.getElementById('totAfterDisc').value='';
				document.getElementById('cgstTot').value='';
				document.getElementById('sgstTot').value='';
				document.getElementById('igstTot').value='';
				document.getElementById('handlingCharges').value='0.0';
				document.getElementById('others').value='';
				document.getElementById('totAmt').value='';
				
				
				var table = document.getElementById("prTableLength");
				var rows = table.getElementsByTagName("tr");
				/*for (var i = 2; i < rows.length; i++) { 
					var cells = rows[i].getElementsByTagName("td");
					for (var j = 0; j < cells.length; j++) {
						cells[j].innerHTML = ''; 
					}
				}*/
				for (var i = rows.length - 1; i >= 2; i--) {
					table.deleteRow(i); // Delete each new row
				}
			}
			function displayAutoPODetils(){
				document.getElementById('orderDetails').style.display='table-row';
				
			}
		</script>
	</head>
	<%	HttpSession userses1=request.getSession(false);	
		if(request.getAttribute("pbean")!=null){
			pbean = (PurchaseOrderTbl)request.getAttribute("pbean");		
		} %>
	<body>
		<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3> Create Purchase Order</h3>    
            </div>
				<FORM name="purchaseOrder" id="purchaseOrder" action="purchaseOrderAction.do" method="post">
					<table>
						<tr>
							<td>
								<table width="100%" id="mytable" style="border:0px solid; border-color:#2A3F00" align="left">
									<tr>
										<td align=center width="250">Create PO W.R.To:<span class="mandatory">*</span> &nbsp;
											<select id="check" name="check" onchange="selectbutton('')">
												<option value="">select</option>
												<option value="PR" <% if(request.getAttribute("htPOItems")!=null) {if(htPO.get(0).equals("PR")) out.print("selected"); }%>>PR</option>
												<option value="Contract" style="display:none" <% if(request.getAttribute("htPOItems")!=null) {if(htPO.get(0).equals("Contract")) out.print("selected"); }%> >Contract</option>
												<option value="Direct" <% if(request.getAttribute("htPOItems")!=null) {if(htPO.get(0).equals("Direct")) out.print("selected");} %> selected>Direct</option>
											</select>
										</td>
										<td width="220">#No&nbsp;<input type="text" id="prfID" readOnly name="prfID" size="15" value="<%if(request.getAttribute("htPOItems")!=null) { out.print(htPO.get(1));}%>" maxlength="15"  />&nbsp;
																<input type="button" name="prsearch" id="prsearch" value="...." onclick="MM_openBrWindow2('purchaseRequisitionSearch.jsp?lno=0','123','width=850,height=650','pr','')" style="display:none"/>
																<input type="button" name="rfqsearch" id="rfqsearch" value="...." onclick="MM_openBrWindow2('rfqSearch.jsp?lno=0','123','width=850,height=650','rfq','')" style="display:none"/> 
																<input type="button"  name="contractSearch" id="contractSearch" value="...." onclick="MM_openBrWindow2('contractSearch.jsp','123','width=850,height=650','contract','')" style="display:none"/>
										</td>
										<td align="left" colspan="2"><!-- <input type="button" id="add2" name="add2" value="Add" onclick="addID(' ',' ')" />-->
											<input name="reset" type="button" value="Reset" id="reset" onClick="resetTable();"/>
										<%if(request.getAttribute("autoListOfPoItems")!=null){%>
											  <input type="button" value="Fetch Details" onclick="displayAutoPODetils();" />
										<%}else{%>
												<input type="submit" value="Fetch Details" onclick="setValue('search');" />
										<%}%>
										</td>
									</tr>
									<tr>
										<td colspan="4" align="right">
											<input name="print" type="submit" id="print" value="Print" onclick="setValue('printPO');" style="display:none">
											<input type="hidden" name="dispatch" id="dispatch" />
											<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
										</td>
									</tr> 
								</table>
							</td>
						</tr>
						<!--Direct-->
						<tr id="orderDetails" style="display:none;" >
							<td>
								<table width="100%">
									<tr align="left">
										<td align="right" width="10%">Vendor<span class="mandatory">*</span></td>
										<td width="10%"><select id="vendor" name="vendor" class="input_field_mdropdown" ">	
											<option  value="">Select</option>		
										<% 		try{
													  Hashtable ht= util.getVendorListForOthers();
													//Hashtable ht= util.getVenderListBasedonLoginUser(storeIdforloginuser);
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
										<td align="right" width="10%">Document Date</td>
										<td align="left" width="10%"><input type="text" id="docDate" size="11"  name="docDate" />											
										</td>
										<td width="60%"></td> 
									</tr> 
									<tr >
										<td align="right">Payment Terms </td>
										<td align="left">
											<select id="payment" name="payment" class="input_field_mdropdown" disabled>
												<option value="">Select</option>
										<% 	try{
												Hashtable ht= util.getPayTermsLineItems();
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												int id=0; String desc="";
												for(int i=0;i < listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();%>
													<option value="<%=id%>"> <%=desc%> </option>
										<% 		}
											}catch(Exception ex){ex.printStackTrace();} %>
											</select>
										</td>
										<td align=right>Service Entity<span class="mandatory">*</span></td>
										<td>
											<select id="serviceEntity" name="serviceEntity" class="input_field_mdropdown" >
									<% 			try{
													Hashtable ht= util.getServiceEntityList();
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													int id=0; String desc="";int serId=0;
													if(pbean.getMasterServiceEntityTbl()!=null){
														serId=pbean.getMasterServiceEntityTbl().getServiceEntityId();

													}
													for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if(id==serId){%>
															<option value="<%=id%>"  selected> <%=desc%></option>
									<%					}else{%>
															<option value="<%=id%>"  > <%=desc%></option>
									<% 					}
													}}catch(Exception ex){ex.printStackTrace();} %>	
													
											</select>
										</td>
										<td></td> 
									</tr>
									<tr>
										<td align=right>Buying Group<span class="mandatory">*</span></td>
										<td> <select id="buyGrp" name="buyGrp" class="input_field_mdropdown">	
									<% 			try{
													Hashtable ht= util.getBuyingGroupList();
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													int id=0; String desc="";int buyGroupId=0;
													if(pbean.getMasterBuyingGroupTbl()!=null){
														buyGroupId=pbean.getMasterBuyingGroupTbl().getBuyingGroupId();
													}
													for(int i=0;i<listOfIds.size();i++){
													id = Integer.parseInt(listOfIds.get(i).toString());
													desc = ht.get(id).toString();
													if(id==buyGroupId){%>
														<option value="<%=id%>"  selected> <%=desc%></option>
								<%					}else{%>
														<option value="<%=id%>"  > <%=desc%></option>
								<% 					}
												}}catch(Exception ex){ex.printStackTrace();} %>	
											</select>
										</td>
										<td align=right>Purchasing Unit<span class="mandatory">*</span></td>
										<td>
											<select id="purUnit" name="purUnit" class="input_field_mdropdown" >	
									<% 			try{
													Hashtable ht= util.getPurchaseUnitList();
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													int id=0; String desc="";int purId=0;
													if(pbean.getMasterPurchaseUnitTbl()!=null){
														purId=pbean.getMasterPurchaseUnitTbl().getPurchaseUnitId();
													}
													for(int i=0;i<listOfIds.size();i++){
														id = Integer.parseInt(listOfIds.get(i).toString());
														desc = ht.get(id).toString();
														if(id==purId){%>
															<option value="<%=id%>"  selected> <%=desc%></option>
									<%					}else{%>
															<option value="<%=id%>"  > <%=desc%></option>
									<% 					}
												}}catch(Exception ex){ex.printStackTrace();} %>	
											</select>
										</td>
										<td></td> 
									</tr>
									<!-- Added By Ramu Sunkari-->
									<tr>
										<td align=right>Account Assignment<span class="mandatory">*</span></td>
										<td>
											<select name="acctAssgn" id="acctAssgn" class="input_field_mdropdown">
												<option  value="">Select</option>
												<% try{
														Hashtable ht= util.getAccountAssingmentList();
														ArrayList listOfIds =(ArrayList)ht.get("Ids");
														int id=0; String desc="";int accAssId=0;
														if(pbean.getMasterAccountAssignmentTbl()!=null){
															accAssId=pbean.getMasterAccountAssignmentTbl().getAccountAssignmentId();
														}
														for(int i1=0;i1<listOfIds.size();i1++){
															id = Integer.parseInt(listOfIds.get(i1).toString());
															desc = ht.get(id).toString();
															if(id==accAssId){%>
																<option value="<%=id%>"  selected> <%=desc%></option>
												<% 			}if(id==1001){%>
																<option value="<%=id%>"  selected> <%=desc%></option>
												<% 			}else{%>
																<option value="<%=id%>"  > <%=desc%></option>
												<% 			}
														}}catch(Exception ex){ex.printStackTrace();} %>	
											</select>	
										</td>
										<td align=right>Item Category<span class="mandatory">*</span></td>
										<td>
											<select name="itemCat" id="itemCat" class="input_field_mdropdown">
											<option  value="">Select</option>
										<% 	try{
												Hashtable ht= util.getItemCatgList();
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												int id=0; String desc="";int itemCatId=0;
												if(pbean.getMasterItemCategoryTbl()!=null){
													itemCatId=pbean.getMasterItemCategoryTbl().getItemCategoryId();
												}
												for(int j=0;j<listOfIds.size();j++){
													id = Integer.parseInt(listOfIds.get(j).toString());
													desc = ht.get(id).toString();
												if(id==itemCatId){%>
													<option value="<%=id%>"  selected> <%=desc%></option>
										<% 		}else if(id==1002){%>
													<option value="<%=id%>"  selected> <%=desc%></option>
										<% 		}else{%>
													<option value="<%=id%>"  > <%=desc%></option>
										<% 		}
											}}catch(Exception ex){ex.printStackTrace();} %>	
											</select>
										</td>
										<td></td> 
									</tr>
									<!--End of Ramu Sunkari code-->	
							<%  if(request.getAttribute("abc")!=null){ %>
									<tr align="center">
										<td colspan="5" width="100%" align="left"><fieldset class="step"><legend>Purchase Order Details</legend></fieldset></td>
									</tr>
									<tr>
										<td colspan="5">
											<div style="width:100%; height:auto;overflow:scroll; border:1px solid">
												<table width="100%" id="prTableLength" name="prTableLength"   border="0" style="">
													<tr class="hder">   
														<th id="i">S.No.</th>
														<!--<th id="i">Account Assignment</th>-->
														<!--<th id="i">Item Category</th>-->
														<td>&nbsp;</td>
														<th id="md">Material Id </th>
														<th id="md">Material Description </th>
														<th id="i">HSN Code</th>
														<th id="i">UOM</th>
														<th id="i">Qty Received </th>
														<th id="i" >Free Qty</th>
														<th id="i">Pack </th>
														<th id="i">Total Qty</th>
														<th id="i">Rate</th>
														<th id="i">Previous Cost</th>
														<th id="i">Amount</th>	
														<th id="i">Discount(%)</th>	
														<!-- <th id="i">Vat Tax(%)</th>	-->
														<th id="i">Discount Amt</th>	
														<!-- <th id="i">VAT Amt</th>	
														<th id="i">Value With VAT</th>	
														<th id="i">Service Tax(%)</th>	
														<th id="i">Service Tax Amt</th>	
														<th id="i">Service Tax Value With VAT</th> -->
														<th id="i">CGST (%)</th>
														<th id="i">CGST Amt</th>
														<th id="i">SGST (%)</th>
														<th id="i">SGST Amt</th>
														<th id="i">IGST (%)</th>
														<th id="i">IGST Amt</th>
														<th id="i">Service with GST</th>	
														<th id="i">&nbsp;Delivery &nbsp;Date &nbsp;</th>
														<th id="i">Material Group</th>
														<th id="i">Location</th>
														<th id="i">Store</th>
														<th>Description</th>
														<td>&nbsp;&nbsp;</td>
														
														
													</tr>
											<% 		
													int k1=1;
													if(request.getAttribute("POList")!=null){
														al=(ArrayList)request.getAttribute("POList");
														polist.setAttribute("polist",al);
													}
													if(al!=null){
														Iterator it=al.iterator();
														SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
														while(it.hasNext()){	
															PurchaseOrderItemTbl pBean=(PurchaseOrderItemTbl)it.next();%>	
													<tr>
														<input type="hidden" name="prID<%=k1%>" value="<%=pBean.getDocumentId()%>"/>
														<input type="hidden" name="lineNo<%=k1%>" value="<%=k1%>"/>
														<input type="hidden" name="desc<%=k1%>" value="<%=pBean.getTransactionId()%>" />
														<td>
															<%=k1%>&nbsp;<input type="checkbox"  checked name="line<%=k1%>" value="yes" id="line<%=k1%>" />
														</td>
														<%String  matId="";String matDesc="";String hsCd="";int sgstVal=0;int cgstVal=0;int igstVal=0;
														  HsnGstMappingTbl hsnGst=null;
														if(pBean.getMsMatServiceHeaderSpTbl() != null){
															matId= pBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
															matDesc=pBean.getMsMatServiceHeaderSpTbl().getMaterialDesc();
															if(pBean.getMsMatServiceHeaderSpTbl().getHsnCode()!=null){
																hsCd = pBean.getMsMatServiceHeaderSpTbl().getHsnCode();
															}
															if(pBean.getMsMatServiceHeaderSpTbl()!=null && pBean.getMsMatServiceHeaderSpTbl().getMasterHsnGroupTbl()!=null ){//hsnGrpId-8
																pBean.getMsMatServiceHeaderSpTbl().getMasterHsnGroupTbl().getHsnGrpId();
																int hsnGpId= Integer.parseInt(pBean.getMsMatServiceHeaderSpTbl().getMasterHsnGroupTbl().getHsnGrpId().toString());
																hsnGst= (HsnGstMappingTbl)util.getObject("HsnGstMappingTbl", "masterHsnGroupTbl.hsnGrpId", "", hsnGpId, 0l);
																System.out.println("-----------------------hsnGpId---------------------- "+hsnGpId);
															}
															
														  }
															%>
															<td></td>
														<td><%=matId%><input type="hidden" readonly  name="matId<%=k1%>" id="matId<%=k1%>" size="10" onblur="getMaterialStoreCheck(this.value, <%=k1%>, 'matGrp<%=k1%>');getUOM(this.value, <%=k1%>, 'matGrp<%=k1%>'); geLocation(this.value, <%=k1%>, 'matGrp<%=k1%>');" value="<%=matId%>"/>
														</td>
														<td><%=matDesc%><input type="hidden" name="matDesc<%=k1%>" id="matDesc<%=k1%>" readonly value="<%=matDesc%>"/></td>
														<!-- Divya -->
														<td><input type="text" size="8" maxlength="8" id="hsnCode<%=k1%>" name="hsnCode<%=k1%>"  value="<%=hsCd%>" readonly /></td>
														<td><input type="hidden" name="unitOfMeas<%=k1%>" id="unitOfMeas<%=k1%>" value="<%=pBean.getMasterUomTbl().getUomId()%>" size="5" readonly  />
															<input type="text" name="quantityUomDesc<%=k1%>" id="quantityUomDesc<%=k1%>" value="<%=pBean.getMasterUomTbl().getUomDesc()%>" readonly size="5"   />
														</td>
														<td><input type="text"  id="quantity<%=k1%>" name="quantity<%=k1%>" value="<%=pBean.getQuantity()%>"  maxlength="5" size="5" onblur="getPrice(<%=k1%>); getContractQuantity(this.value, '<%=pBean.getTransactionId()%>','<%=pBean.getDocumentId()%>', <%=k1%>)" /></td>
														<%	double netPrice=0.00;double amount=0.00;
															if(pBean.getPrice()!=null){
																netPrice=pBean.getPrice();
															}if(pBean.getAmount()!=null){
																amount=pBean.getAmount();
															}%>
														<td><input type="text" size="8" maxlength="8" id="Freequantity<%=k1%>" name="Freequantity<%=k1%>"   value="0" /></td>	
														<td><input type="text" size="8" maxlength="8" id="pack<%=k1%>" name="pack<%=k1%>"  value="<%=pBean.getPack()%>" onblur="getTotQty(<%=k1%>)"/></td>	
														<td><input type="text" size="8"  class='numberOnly' maxlength="8" id="totQty<%=k1%>" name="totQty<%=k1%>" value="<%=pBean.getTotQty()%>"/></td>
														<td><input type="text" size="8" maxlength="8" id="netPrice<%=k1%>" name="netPrice<%=k1%>"  onblur="getPrice(<%=k1%>);checkMaterialWithSamePrice(this.value,<%=k1%>,document.getElementById('matId').value)" value="<%=df.format(netPrice)%>" /></td>
														<td><input type="button" id="ratebutton<%=k1%>" name="ratebutton<%=k1%>" value="Prev Cost" onclick="getPreviousDrugRateSFS(<%=k1%>)"></td>
														<!-- <td><input type="button" id="ratebutton<%=k1%>" name="ratebutton<%=k1%>" value="Prev Cost" onclick="MM_openBrWindow3('previousDrugRateSFS.jsp?lno=<%=k1%>',document.getElementById('matId<%=k1%>').value,'123','width=800,height=400')"></td> -->
														<td><input type="text" size="8" maxlength="8" id="amount<%=k1%>" name="amount<%=k1%>" readonly value="<%=df.format(amount)%>" /></td>
														<td><input type="text" size="8" maxlength="8" id="discount<%=k1%>" name="discount<%=k1%>"  onblur="getDiscount(<%=k1%>)" /></td>
														
														<%-- <td>
															<select name="taxId<%=k1%>" id="taxId<%=k1%>" class="input_field_mdropdown"  onChange="getTaxPercentage1(this.value,'vatPrice','subTotal',document.purchaseOrder.amount<%=k1%>.value,<%=k1%>)">
															<option value="">Select</option>
														<% 	try{
																Hashtable ht= util.getTaxList();
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; double desc=0.00;int itemCatId=0;
																if(pBean.getMasterTaxTbl()!=null){
																	itemCatId=pBean.getMasterTaxTbl().getTaxId();
																}
																for(int j=0;j<listOfIds.size();j++){
																	id = Integer.parseInt(listOfIds.get(j).toString());
																	desc = Double.parseDouble(ht.get(id).toString());
																	
																if(id==itemCatId){%>
																	<option value="<%=id%>"  selected> <%=df.format(desc)%></option>
														<%		}else{%>
																	<option value="<%=id%>"  > <%=df.format(desc)%> </option>
														<% 		}
															}}catch(Exception ex){ex.printStackTrace();} %>	
															</select>
														</td> --%>
														<!-- -->
														<td><input type="text" size="8" maxlength="8" id="discountAmt<%=k1%>" name="discountAmt<%=k1%>"  onblur="getDiscountPercentage(<%=k1%>)"/></td>
														<%-- <td><input type="text" size="8" maxlength="8" id="vatPrice<%=k1%>" name="vatPrice<%=k1%>"  value="" /></td>
														<td><input type="text" size="8" maxlength="8" id="subTotal<%=k1%>" name="subTotal<%=k1%>"  value="" /></td>
														
														<!-- varshini -->
														<td>
															<select name="serviceTaxId<%=k1%>" id="serviceTaxId<%=k1%>" class="input_field_mdropdown" onChange="getServiceTaxPercentage(this.value,<%=k1%>)">
															<option value="">Select</option>
														<% 	try{
																Hashtable ht= util.getServiceTaxList();
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; double desc=0.00;int serviceCatId=0;
																if(pBean.getMasterServiceTaxTbl()!=null){
																	serviceCatId=pBean.getMasterServiceTaxTbl().getServiceTaxId();
																}
																for(int j=0;j<listOfIds.size();j++){
																	id = Integer.parseInt(listOfIds.get(j).toString());
																	desc = Double.parseDouble(ht.get(id).toString());
																	
																if(id==serviceCatId){%>
																	<option value="<%=id%>"  selected> <%=df.format(desc)%></option>
														<%		}else{%>
																	<option value="<%=id%>"  > <%=df.format(desc)%> </option>
														<% 		}
															}}catch(Exception ex){ex.printStackTrace();} %>	
															</select>
														</td>
														<td><input type="text" size="8" maxlength="8" id="serviceVatPrice<%=k1%>" name="serviceVatPrice<%=k1%>"  value="" /></td>
														<td><input type="text" size="8" maxlength="8" id="serviceSubTotal<%=k1%>" name="serviceSubTotal<%=k1%>"  value="" /></td> --%>
														<!-- end of varshini -->
														<!-- Divya-->
														<td>
															<select name="cgstId<%=k1%>" id="cgstId<%=k1%>" class="input_field_mdropdown" onChange="getGstPercentage(document.getElementById('amount<%=k1%>').value,<%=k1%>)">
															<option value="">Select</option>
														<% 	try{
																Hashtable ht= util.getGstTaxList("CGST");
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; double desc=0.00;int serviceCatId=0;
																if(hsnGst!=null && hsnGst.getMasterCgstTaxTbl()!=null){//Cgst
																	cgstVal = Integer.parseInt(hsnGst.getMasterCgstTaxTbl().getGstTaxId().toString());
																}
																System.out.println("---------------------cgst------------------------ "+cgstVal);
																for(int j=0;j<listOfIds.size();j++){
																	id = Integer.parseInt(listOfIds.get(j).toString());
																	desc = Double.parseDouble(ht.get(id).toString());
																	
																if(id==cgstVal){%>
																	<option value="<%=id%>"  selected> <%=df.format(desc)%></option>
														<%		}else{%>
																	<option value="<%=id%>"  > <%=df.format(desc)%> </option>
														<% 		}
															}}catch(Exception ex){ex.printStackTrace();} %>	
															</select>
														</td>
														<td><input type="text" size="8" maxlength="8" id="cgstAmt<%=k1%>" name="cgstAmt<%=k1%>" readonly value="" /></td>
														<td>
															<select name="sgstId<%=k1%>" id="sgstId<%=k1%>" class="input_field_mdropdown" onChange="getGstPercentage(document.getElementById('amount<%=k1%>').value,<%=k1%>)">
															<option value="">Select</option>
														<% 	try{
																Hashtable ht= util.getGstTaxList("SGST");
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; double desc=0.00;int serviceCatId=0;
																if(hsnGst!=null && hsnGst.getMasterSgstTaxTbl()!=null){//Sgst
																	sgstVal = Integer.parseInt(hsnGst.getMasterSgstTaxTbl().getGstTaxId().toString());
																}System.out.println("-----------------------sgst---------------------- "+sgstVal);
																for(int j=0;j<listOfIds.size();j++){
																	id = Integer.parseInt(listOfIds.get(j).toString());
																	desc = Double.parseDouble(ht.get(id).toString());
																	
																if(id==sgstVal){%>
																	<option value="<%=id%>"  selected> <%=df.format(desc)%></option>
														<%		}else{%>
																	<option value="<%=id%>"  > <%=df.format(desc)%> </option>
														<% 		}
															}}catch(Exception ex){ex.printStackTrace();} %>	
															</select>
														</td>
														<td><input type="text" size="8" maxlength="8" id="sgstAmt<%=k1%>" name="sgstAmt<%=k1%>" readonly value="" /></td>
														
														<td>
															<select name="igstId<%=k1%>" id="igstId<%=k1%>" class="input_field_mdropdown" onChange="getGstPercentage(document.getElementById('amount<%=k1%>').value,<%=k1%>)">
															<option value="">Select</option>
														<% 	try{
																Hashtable ht= util.getGstTaxList("IGST");
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; double desc=0.00;int serviceCatId=0;
																if(hsnGst!=null && hsnGst.getMasterIgstTaxTbl()!=null){//Igst
																	igstVal = Integer.parseInt(hsnGst.getMasterIgstTaxTbl().getGstTaxId().toString());
																}System.out.println("------------------igst--------------------------- "+igstVal);
																for(int j=0;j<listOfIds.size();j++){
																	id = Integer.parseInt(listOfIds.get(j).toString());
																	desc = Double.parseDouble(ht.get(id).toString());
																	
																if(id==igstVal){%>
																	<option value="<%=id%>"  selected> <%=df.format(desc)%></option>
														<%		}else{%>
																	<option value="<%=id%>"  > <%=df.format(desc)%> </option>
														<% 		}
															}}catch(Exception ex){ex.printStackTrace();} %>	
															</select>
														</td>
														<td><input type="text" size="8" maxlength="8" id="igstAmt<%=k1%>" name="igstAmt<%=k1%>" readonly value="" /></td>
														<td><input type="text" size="8" maxlength="8" id="serviceGstTot<%=k1%>" name="serviceGstTot<%=k1%>"  readonly value="" /></td>
														<!-- Divya end-->
														<td><input type="text" name="delDate<%=k1%>" maxlength="10" size="10" value="<%=sdf.format(pBean.getDeliveryDate())%>" readonly /></td>
														<td>
															<select name="matGrp<%=k1%>" id="matGrp<%=k1%>" class="input_field_mdropdown">
														<% 	try{
																//Hashtable ht= util.getServiceMaterialGroupList();
																Hashtable ht= util.getMasterMaterialGroupList();
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; String desc=""; long serMatGrp=0;
																if(pBean.getMasterMaterialGroupSpTbl() !=null){
																	serMatGrp=pBean.getMasterMaterialGroupSpTbl().getMaterialGroupSpId();
																}
																for(int i4=0;i4<listOfIds.size();i4++){
																id = Integer.parseInt(listOfIds.get(i4).toString());
																desc = ht.get(id).toString();
																if(id==serMatGrp){%>
																	<option value="<%=id%>"  selected> <%=desc%></option>
														<%		}}}catch(Exception ex){ex.printStackTrace();} %>	
															</select>
														</td>
														<td>
															<select id="location<%=k1%>" name="location<%=k1%>" class="input_field_mdropdown" onchange="getServiceWithLocation(this.value,'location',<%=k1%>,document.getElementById('purUnit').value);">	
																<option  value=""></option>>
																<% 		try{
																	Hashtable ht= util.getLocationList();
																	ArrayList listOfIds =(ArrayList)ht.get("Ids");
																	int id=0; String desc="";int locId=0;
																	if(pBean.getMasterLocationTbl()!=null){
																		locId=pBean.getMasterLocationTbl().getLocationId();
																	}
																	for(int i5=0;i5<listOfIds.size();i5++){
																	id = Integer.parseInt(listOfIds.get(i5).toString());
																	desc = ht.get(id).toString();
																	if(id==locId){%>
																		<option value="<%=id%>"  selected> <%=desc%></option>
														<%			}else{%>
																		<option value="<%=id%>"  > <%=desc%></option>
														<% 			}
																}}catch(Exception ex){ex.printStackTrace();} %>	
															</select>
														</td>
														<td>
															<select name="store<%=k1%>"  id="store<%=k1%>" class="input_field_mdropdown" onchange="getStoreCheck(document.getElementById('matId<%=k1%>').value, <%=k1%>, 'matGrp<%=k1%>');policyDisable(document.getElementById('matId<%=k1%>').value, <%=k1%>, 'matGrp<%=k1%>');" >	
																<option  value="">Select...</option>		
														<% 		try{
																	int locationId=0;
																	if(pBean.getMasterLocationTbl()!=null){
																		locationId=pBean.getMasterLocationTbl().getLocationId();
																	}
																	Hashtable ht= util.getStroesByLocation(locationId);
																	ArrayList listOfIds =(ArrayList)ht.get("Ids");
																	int id=0; String desc="";int storeId=0;
																	if(pBean.getMasterStoreTbl()!=null){
																		storeId=pBean.getMasterStoreTbl().getStoreId();
																	}
																	for(int i6=0;i6<listOfIds.size();i6++){
																		id = Integer.parseInt(listOfIds.get(i6).toString());
																		desc = ht.get(id).toString();
																		if(id==storeId){%>
																			<option value="<%=id%>"  selected> <%=desc%></option>
															<%			}else{%>
																			<option value="<%=id%>"  > <%=desc%></option>
															<% 			}
																	}
																}catch(Exception ex){ex.printStackTrace();} %>	
															</select>
															<input type="hidden" size="10" id="costcenter<%=k1%>" name="costcenter<%=k1%>" />
														    <input type="hidden" size="10" id="costamount<%=k1%>" name="costamount<%=k1%>" />
														    <input type="hidden" size="10" id="costprofit<%=k1%>" name="costprofit<%=k1%>" />
														</td>
														
													</tr>
													<script>	
														if(document.getElementById('cgstId<%=k1%>').value!="" && document.getElementById('sgstId<%=k1%>').value!="" ){
															document.getElementById('igstId<%=k1%>').disabled=true;
														}
														if(document.getElementById('igstId<%=k1%>').value!=""){
															document.getElementById('cgstId<%=k1%>').disabled=true;
															document.getElementById('sgstId<%=k1%>').disabled=true;
														}
													</script>	
											<%  			  k1=k1+1; 	
													}%>
													<input name="tablen" type="hidden" id="tablen" value="<%=al.size()%>"/>
										<% 		}else{%>
													<tr>
														<td colspan="5">No Match Found</td>
													</tr>
										<%		}%>  
												</table>
											</div>
											<div style="text-align: left;">
												<input name="add" value="Add" onclick="addRowToPTable();" style="width: auto !important;" type="button">	
											</div>
										</td>
									</tr>									
						<%		}%>	
                           <!--auto po start --> 
						   <%  
							// Retrieve list from request
							ArrayList<autoPoIndentVO> autoPoList = (ArrayList<autoPoIndentVO>) request.getAttribute("autoListOfPoItems");

							if (autoPoList != null && !autoPoList.isEmpty()) { 
						%>
							<tr>    
								<td colspan="5">
									<div style="width:100%; height:auto; overflow:scroll; border:1px solid">
										<table width="100%" id="prTableLength" name="prTableLength" border="0">
											<tr class="hder">   
												<th>S.No.</th> <th>Material Id</th> <th>Material Description</th> <th>HSN Code</th> <th>UOM</th> 
												<th>Qty Received</th> <th>Free Qty</th> <th>Pack</th>  <th>Total Qty</th> <th>Rate</th> 
												<th>Previous Cost</th> <th>Amount</th> <th>Discount(%)</th> <th>Discount Amt</th> 
												<th>CGST (%)</th>  <th>CGST Amt</th> <th>SGST (%)</th> <th>SGST Amt</th> <th>IGST (%)</th> 
												<th>IGST Amt</th> <th>Service with GST</th> <th>Delivery Date</th> <th>Material Group</th>  
												<th>Location</th> <th>Store</th> <th>Description</th>
											</tr>
											<%
											int serialNo = 1;
												int i = 1; // 
												for (autoPoIndentVO item : autoPoList) { 
													int locationId = Integer.parseInt(item.getLocationId());
													int storeId = Integer.parseInt(item.getStoreId());
													long matGrpSpid =Long.parseLong(item.getMaterialGroupSpId());
											%>
												<tr>
													<td><%=i%><input type="checkbox"  checked name="line<%=i%>" value="yes" id="line<%=i%>"></input></td>
													<td><input type="text"  id="matId<%= i %>" name="matId<%= i %>" value="<%= item.getMaterialServiceSpId() %>" readonly /></td> 
													<td><input type="text" id="matDesc<%= i %>" name="matDesc<%= i %>" value="<%= item.getMaterialDesc() %>" readonly /></td>
													<td><input type="text" size="8" maxlength="8"  id="hsnCode<%= i %>" name="hsnCode<%= i %>" value="" /></td> <!-- Editable HSN Code -->
													<td><input type="hidden" size="5"  id="unitOfMeas<%= i %>" name="unitOfMeas<%= i %>" value="" />
															<input type="text" name="quantityUomDesc<%=i%>" id="quantityUomDesc<%=i%>" value="<%=item.getUomDesc()%>" readonly size="5"   /></td> 
													<td><input type="text" size="8" maxlength="8" id="quantity<%= i %>" name="quantity<%= i %>" value="<%=item.getTotInventoryQty()%>" onblur="getPrice(<%=i%>);" /></td> <!-- Editable Qty Received -->
													<td><input type="text" size="8" maxlength="8" id="Freequantity<%= i %>" name="Freequantity<%= i %>" value="0" /></td> <!-- Editable Free Qty -->
													<td><input type="text" size="8" maxlength="8"  id="pack<%= i %>"  name="pack<%= i %>" value="" onblur="getTotQty(<%=i%>)" /></td> <!-- Editable Pack -->
													<td><input type="text" size="8" maxlength="8" id="totQty<%= i %>"  name="totQty<%= i %>" value="" /></td> <!-- Editable Total Qty -->
													<td><input type="text" size="8" maxlength="8" id="netPrice<%= i %>" name="netPrice<%= i %>"  onblur="getPrice(<%=i%>);checkMaterialWithSamePrice(this.value,<%=i%>,document.getElementById('matId').value)" value="" /></td> <!-- Editable Rate --> 
													<td><input type="button" id="ratebutton<%= i %>" name="ratebutton<%= i %>" value="Prev Cost" onclick="getPreviousDrugRateSFS(<%=i%>)" /></td> <!-- Editable Previous Cost -->
													<td><input type="text" size="8" maxlength="8" id="amount<%= i %>" name="amount<%= i %>" value="" /></td> <!-- Editable Amount --> 
													<td><input type="text" size="8" maxlength="8" id="discount<%= i %>" name="discount<%= i %>" onblur="getDiscount(<%=i%>)" value="" /></td> <!-- Editable Discount (%) --> 
													<td><input type="text" size="8" maxlength="8" id="discountAmt<%=i%>" name="discountAmt<%=i%>"  onblur="getDiscountPercentage(<%=i%>)" value="" /></td> <!-- Editable Discount Amt -->
													<td><select name="cgstId<%=i%>" id="cgstId<%=i%>" class="input_field_mdropdown" onChange="getGstPercentage(document.getElementById('amount<%=i%>').value,<%=i%>)">
																<option value="">Select</option>
																	<% try {
																	Hashtable ht = util.getGstTaxList("CGST");
																	ArrayList listOfIds = (ArrayList) ht.get("Ids");
																	if (listOfIds != null && !listOfIds.isEmpty()) {
																		for (int j = 0; j < listOfIds.size(); j++) { // Use 'j' instead of 'i'
																			int id = Integer.parseInt(listOfIds.get(j).toString());
																			String desc = ht.get(id).toString();	%>
																			<option value="<%= id %>"><%= desc %></option>
																<%      }
																	} } catch (Exception ex) {
																	ex.printStackTrace();} 
																%>
															</select>
													</td>
													<td><input type="text" size="8" maxlength="8" id="cgstAmt<%= i %>"  name="cgstAmt<%= i %>" value="" /></td> <!-- Editable CGST Amt --> 
													<td><select name="sgstId<%=i%>" id="sgstId<%=i%>" class="input_field_mdropdown" onChange="getGstPercentage(document.getElementById('amount<%=i%>').value,<%=i%>)">
															<option value="">Select</option>
																<% try {
																	Hashtable ht = util.getGstTaxList("SGST");
																	ArrayList listOfIds = (ArrayList) ht.get("Ids");
																	if (listOfIds != null && !listOfIds.isEmpty()) {
																		for (int j = 0; j < listOfIds.size(); j++) { // Use 'j' instead of 'i'
																			int id = Integer.parseInt(listOfIds.get(j).toString());
																			String desc = ht.get(id).toString();	%>
																			<option value="<%= id %>"><%= desc %></option>
																<%      }
																	} } catch (Exception ex) {
																	ex.printStackTrace();} 
																%></select></td> <!-- Editable SGST (%) -->
													<td><input type="text"  size="8" maxlength="8" id="sgstAmt<%= i %>" name="sgstAmt<%= i %>" value="" /></td> <!-- Editable SGST Amt --> 
													<td><select name="igstId<%=i%>" id="igstId<%=i%>" class="input_field_mdropdown" onChange="getGstPercentage(document.getElementById('amount<%=i%>').value,<%=i%>)">
															<option value="">Select</option>
															<% try {
																	Hashtable ht = util.getGstTaxList("IGST");
																	ArrayList listOfIds = (ArrayList) ht.get("Ids");
																	if (listOfIds != null && !listOfIds.isEmpty()) {
																		for (int j = 0; j < listOfIds.size(); j++) { // Use 'j' instead of 'i'
																			int id = Integer.parseInt(listOfIds.get(j).toString());
																			String desc = ht.get(id).toString();	%>
																			<option value="<%= id %>"><%= desc %></option>
																<%      }
																	} } catch (Exception ex) {
																	ex.printStackTrace();} 
																%>
															</select></td> <!-- Editable IGST (%) --> 
													<td><input type="text" size="8" maxlength="8"   id="igstAmt<%= i %>" name="igstAmt<%= i %>" value="" /></td> <!-- Editable IGST Amt -->
													<td><input type="text" size="8" maxlength="8" id="serviceGstTot<%= i %>" name="serviceGstTot<%= i %>" value="" /></td> <!-- Editable Service with GST --> 
													<td><input type="text"  size="8" maxlength="8"  id="delDate<%= i %>" name="delDate<%= i %>" value="" /></td> <!-- Editable Delivery Date --> 
													<td><select name="matGrp<%=i%>" id="matGrp<%=i%>" class="input_field_mdropdown">
													<% try {
																	Hashtable ht = util.getMasterMaterialGroupList();
																	
																	ArrayList listOfIds = (ArrayList) ht.get("Ids");
																	if (listOfIds != null && !listOfIds.isEmpty()) {
																		for (int j = 0; j < listOfIds.size(); j++) { // Use 'j' instead of 'i'
																			int id = Integer.parseInt(listOfIds.get(j).toString());
																			String desc = ht.get(id).toString();	
																			if(id==matGrpSpid){%>
																				<option value="<%=id%>"  selected> <%=desc%></option>
																<%			}else{%>
																				<option value="<%=id%>"  > <%=desc%></option>
																<% 			}
																     }
																	} } catch (Exception ex) {
																	ex.printStackTrace();} 
																%></select></td> <!-- Editable Material Group -->
													<td><select id="location<%=i%>" name="location<%=i%>" class="input_field_mdropdown" onchange="getServiceWithLocation(this.value,'location',<%=i%>,document.getElementById('purUnit').value);">	
																<option  value=""></option>
																<% try {
																	Hashtable ht = util.getLocationList();
																	ArrayList listOfIds = (ArrayList) ht.get("Ids");
																	if (listOfIds != null && !listOfIds.isEmpty()) {
																		for (int j = 0; j < listOfIds.size(); j++) { // Use 'j' instead of 'i'
																			int id = Integer.parseInt(listOfIds.get(j).toString());
																			String desc = ht.get(id).toString();	
																			if(id==locationId){%>
																				<option value="<%=id%>"  selected> <%=desc%></option>
																<%			}else{%>
																				<option value="<%=id%>"  > <%=desc%></option>
																<% 			}
																	}
																	} } catch (Exception ex) {
																	ex.printStackTrace();} 
																%></select></td> <!-- Editable Location --> 
													<td><select name="store<%=i%>"  id="store<%=i%>" class="input_field_mdropdown" onchange="getStoreCheck(document.getElementById('matId<%=i%>').value, <%=i%>, 'matGrp<%=i%>');policyDisable(document.getElementById('matId<%=i%>').value, <%=i%>, 'matGrp<%=i%>');" >	
																<option  value="">Select</option>
																<% try {
																	Hashtable ht = util.getStroesByLocation(locationId);
																	ArrayList listOfIds = (ArrayList) ht.get("Ids");
																	if (listOfIds != null && !listOfIds.isEmpty()) {
																		for (int j = 0; j < listOfIds.size(); j++) { // Use 'j' instead of 'i'
																			int id = Integer.parseInt(listOfIds.get(j).toString());
																			String desc = ht.get(id).toString();	
																			if(id==storeId){%>
																				<option value="<%=id%>"  selected> <%=desc%></option>
																<%			}else{%>
																				<option value="<%=id%>"  > <%=desc%></option>
																<% 			}
																	}
																	} } catch (Exception ex) {
																	ex.printStackTrace();} 
																%></select>	</td> <!-- Editable Store -->
													<td><input type="text"  size="8" maxlength="8" name="description<%= i %>" value="" /></td> <!-- Editable Description -->
												</tr>
											<%  i++;  } %>
											<input name="tablelength" type="hidden" id="tablelength" value="<%=autoPoList.size()%>"/>
										</table>
									</div>
								</td>
							</tr>
						<% } else { %>
							<tr>
								<td colspan="26" style="text-align: center;">No items available.</td>
							</tr>
						<% } %>


						   <!--auto po end -->					
									<tr>
										<td colspan="5">
											<div style="left:1x;width:90%;height:100%;">
												<div style="border:solid 0px red;top:30px;left:2px;">
													<div id="tab_head1" style="left:10px;display:none;"	onclick="tabClick(this.id);">	Conditions	</div>
													<div id="tab_head2"	style="left:120px;display:none;"	onclick="tabClick(this.id);">	AccountAssignment	</div>
												</div>
											</div>
										</td>
									</tr>						
									<tr>
										<td colspan="5" id="tab_body1" style="display:none;">
											<div>
										<%	 if(al!=null && al.size()>0){
												Iterator it1=al.iterator();
												int i=0;
												while(it1.hasNext()){	
													PurchaseOrderItemTbl pBean1=(PurchaseOrderItemTbl)it1.next();
												i++;%>
												<input type="hidden" name="conditionTable<%=i%>" id="conditionTable<%=i%>" value="1" />
												<div id="conditionTab<%=i%>"  style="display:none;">
													<table width="100%" border="1">
														<tr>
															<th align="left"> Condition for Line Item &nbsp;<%=i%>
															</th>
														</tr>
														<%double amt=0.00;
														if(pBean1.getQuantity()!=null && pBean1.getPrice()!=null){
															amt=pBean1.getQuantity()*pBean1.getPrice();															
														}
														double nPrice=0.00;
														if(pBean1.getPrice()!=null){
															nPrice=pBean1.getPrice();
														}%>
														<tr align="center">
															<td>
																Qty
																<input type="text" id="quantityID<%=i%>"  size="8" readonly name="quantityID<%=i%>" value="<%=pBean1.getQuantity()%>" />
																&nbsp;&nbsp; x &nbsp;&nbsp; Price &nbsp; 
																<input type="text" id="condAmount<%=i%>" name="condAmount<%=i%>" size="8" readonly value="<%=df.format(nPrice)%>"/>
																&nbsp;&nbsp; = &nbsp;&nbsp; Net Amount 
																
																<input class="hidden" id="condNetAmount<%=i%>"  size="8" name="condNetAmount<%=i%>" readonly value="<%=df.format(amt)%>"/>&nbsp;INR/-
															</td>
														</tr>
														<tr>
															<TH align="left">Pricing Elements</TH>
														</tr>
													</table>
													<table border="1" id="condItemTable<%=i%>" name="condItemTable<%=i%>">
														<tr>
															<TH width="9%" id=th2>SNO </TH>
															<TH width="14%" id=th3>ConditionType</TH>
															<TH width="14%" id=th5>Amount</TH>
															<TH width="14%" id=th6>ConditionValue </TH>
															<TH width="12%" id=th7>Curr</TH>
														</tr>
														<tr >
															<td><input type="checkbox" disabled name="condCheck<%=i%>" id="condCheck<%=i%>" checked /> &nbsp;1</td>
															<td><input type="text" name="condType<%=i%>" id="condType<%=i%>" value="s" readonly/>  </td>
															<td><input type="text" id="condTypeAmount<%=i%>" name="condTypeAmount<%=i%>" size="11" value="<%=nPrice%>"/></td>
															<td><input type="text" id="condTypeValue<%=i%>"  readonly size="8" name="condTypeValue<%=i%>" value="<%=nPrice%>"/></td>
															<td><input type="text" id="curr1" name="curr1" readonly value="INR/-" size="6" /></td>
														</tr>
													</table>
													<table  width="100%" border="1">
														<tr>
															<td colspan="2" align="right"><input id="btnAdd10" type="button" onClick="conditionTable(<%=i%>);" value="Add" /></td>
														</tr>
														<tr>
															<th>  Net Price :   		<input type="text" id="condNetPrice<%=i%>" name="condNetPrice<%=i%>" readonly size="8" value="<%=pBean1.getPrice()%>" /> </th>
															<th>  Effective Price :    <input type="text"  id="condEffPrice<%=i%>" name="condEffPrice<%=i%>" readonly size="8" id="condEffPrice<%=i%>" value="0"/></th>
														</tr>
													</table>
												</div>
										<%		}
											}
											if(al!=null && al.size()<totalLines){
												for(int i=1;i<=totalLines;i++){%>
												<input type="hidden" name="conditionTable<%=i%>" id="conditionTable<%=i%>" value="1" />
												<div id="conditionTab<%=i%>" style="display:none;">
													<table width="100%" border="1">
														<tr>
															<th align="left"> Condition for Line Item &nbsp;<%=i%>
															</th>
														</tr>
														<tr align="center">
															<td>
																Qty
																<input type="text" id="quantityID<%=i%>"  size="8" readonly name="quantityID<%=i%>"  />
																&nbsp;&nbsp; x &nbsp;&nbsp; Price &nbsp; 
																<input type="text" id="condAmount<%=i%>" name="condAmount<%=i%>" size="8" readonly />
																&nbsp;&nbsp; = &nbsp;&nbsp; Net Amount 
																<input class="hidden" id="condNetAmount<%=i%>"  size="8" name="condNetAmount<%=i%>" readonly />&nbsp;INR/-
															</td>
														</tr>
														<tr>
															<TH align="left">Pricing Elements</TH>
															</tr>
													</table>
													<table border="1" id="condItemTable<%=i%>" name="condItemTable<%=i%>">
														<tr class="hder">
															<TH width="9%" id=th2>SNO </TH>
															<TH width="14%" id=th3>ConditionType</TH>
															<TH width="14%" id=th5>Amount</TH>
															<TH width="14%" id=th6>ConditionValue </TH>
															<TH width="12%" id=th7>Curr</TH>
														 </tr>
														<tr >
															<td><input type="checkbox" disabled name="condCheck<%=i%>" id="condCheck<%=i%>" checked /> &nbsp;1</td>
															<td><input type="text" name="condType<%=i%>" id="condType<%=i%>" value="Gross Price" readonly/>  </td>
															<td><input type="text" id="condTypeAmount<%=i%>" name="condTypeAmount<%=i%>" size="11" onkeypress="return validateIntegerFields(event);"/></td>
															<td><input type="text" id="condTypeValue<%=i%>"  readonly size="8" name="condTypeValue<%=i%>" onkeypress="return validateIntegerFields(event);" /></td>
															<td><input type="text" id="curr1" name="curr1" readonly value="INR/-" size="6" /></td>
														</tr>
													</table>
													<table  width="100%" border="1">
														<tr class="odd">
															<td colspan="2" align="right"><input id="btnAdd10" type="button" onClick="conditionTable(<%=i%>);" value="Add" /></td>
														</tr>
														<tr class="odd">
															<th>  Net Price :   		<input type="text" id="condNetPrice<%=i%>" name="condNetPrice<%=i%>" readonly size="8"  /> </th>
															<th>  Effective Price :    <input type="text" name="condEffPrice<%=i%>" readonly size="8" id="condEffPrice<%=i%>" value="0"/></th>
														</tr>
													</table>
												</div>
												<%			}
													}%>
											</div>
										</td>
									</tr>
									<tr>
										<td colspan="5" id="tab_body2"  style="display:none;">							
										<% 	for(int lineNo=1;lineNo<=totalLines;lineNo++){%>													
											<div id="conditionAccountTab<%=lineNo%>" style="display:none;">
												<table rel="credit" width="100%">
													<tr>
														<th align="left" colspan="2"> Condition for Line Item &nbsp;<%=lineNo%>
														</th>
													</tr>
													<tr >
														<td align=right>G/L Account </td>
														<td>
															<select id="glAccount<%=lineNo%>" name="glAccount<%=lineNo%>">
																<option value="">Select...</option>
														<% 	try{
																Hashtable ht= util.getGlAccountList();
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; String desc="";
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();%>
																		<option value="<%=id%>"> <%=desc%></option>
														<% 	} }catch(Exception ex){ex.printStackTrace();} %>
															</select>       
														</td>
													</tr>
												</table>
											</div>
											<div id="costCenterTab<%=lineNo%>" style="display:none">	
												<table width="100%">
													<tr >
														<td align=right>Cost Center
														</td>
														<td>
															<select id="costID<%=lineNo%>" name="costID<%=lineNo%>">
																<option value="">Select...</option>
														<% 	try{
																Hashtable ht= util.getCostCenterList();
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; String desc="";
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();%>
																		<option value="<%=id%>"> <%=desc%></option>
														<% 	} }catch(Exception ex){ex.printStackTrace();} %>
															</select>
														</td>
													</tr>
													<tr  style="display:none">
														<td align="right">CO Area</td>
														<td><input type="text" id="coarea<%=lineNo%>" name="coarea<%=lineNo%>" size="15" value="" maxlength="15"/>    </td>
													</tr>
												</table>
										   </div>
											<div id="accountAssetTab<%=lineNo%>" style="display:none">		
												<table width="100%">
													<tr class="odd">
														<td align="right">Quantity</td>
														<td><input type="text" id="assetQuantity<%=lineNo%>" name="assetQuantity<%=lineNo%>" size="8" maxlength="8"  onkeypress="return validateIntegerFields(event);"/>    </td>
													</tr>
												</table>
											</div>
											<table id="costExternalTab<%=lineNo%>" style="display:none"><tr><td>	
												<table  width="100%" id="exterTable<%=lineNo%>" name="exterTable<%=lineNo%>" border="1">																	
													<tr class="hder">
														<TH>S.No. </TH>
														<TH>Short Text</th>
														<TH>Quantity</TH>
														<TH>UOM</TH>
														<TH>Gross Price</TH>
														<TH>Currency</TH>
													</tr>
													<tr >
														<td><input type="checkbox" name="condAccCheck<%=lineNo%>1" id="condAccCheck<%=lineNo%>1" /> &nbsp;1</td>
														<td>
															<select id="txtRow<%=lineNo%>1" name="txtRow<%=lineNo%>1" onchange="getExternalServiceUOM(this.value, <%=lineNo%>1)">
																<option value="">Select...</option>
														<% 	try{
																Hashtable ht= util.getServiceMaterialForExternal();
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; String desc="";
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();%>
																	<option value="<%=id%>"> <%=desc%></option>
														<% 	} }catch(Exception ex){ex.printStackTrace();} %>
															</select>
														</td>
														<td><input type="text" id="costExtSerQuantity<%=lineNo%>1" name="costExtSerQuantity<%=lineNo%>1" size="8" maxlength="8" value="0" onkeypress="return validateIntegerFields(event);"/></td>
														<td>
															<select id="uuom<%=lineNo%>1" name="uuom<%=lineNo%>1">
																<option value="">Select</option>
														<% 	try{
																Hashtable ht= util.getUOMList();
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; String desc="";
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();	%>
																	<option value="<%=id%>"><%=desc%></option>
														<%	}}catch(Exception e){e.printStackTrace();}%>
															</select>             
														</td>
														<td><input type="text" id="grossPrice<%=lineNo%>1" name="grossPrice<%=lineNo%>1" size="8" value="0" maxlength="8" onkeypress="return validateIntegerFields(event);"/></td> 
														<td><input type="text" id="inr" name="inr" size="3" readonly value="INR/-"/></td> 
														<input type="hidden" id="externalTblLength<%=lineNo%>" name="externalTblLength<%=lineNo%>" value="1"/>
													</tr>
													<tr>
														<th colspan="6" align="right"> <input type="button" value="Add"  onclick="addExternalTab(<%=lineNo%>)"/>
														</th>
													</tr>
												</table></td></tr>
											</table>		
										<%	}	%>
										</td>
									</tr>
									<tr align="left">
									<td colspan="4">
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
											<!-- <tr><td width="10%"></td><td width="10%"></td><td> Vat Amt</td><td><input type="text" id="vatTot" name="vatTot" value="" readonly /></td><td width="2%"></td>
											</tr><tr>										
												<td width="10%"></td><td width="10%"></td><td>Service Amt</td><td><input type="text" id="serviceTot" name="serviceTot" value="" readonly /></td><td width="2%"></td>
											</tr> -->
											<tr>										
												<td width="10%"></td>
												<td width="10%"></td>
												<td>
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
												<td>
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
												<td>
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
													<input type="text" id="handlingCharges" name="handlingCharges" value="0.00"  class="validate[custom[number]]" onChange="getHandChar()" />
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
													<input type="text" id="others" name="others" value="" class="validate[custom[number]]" onChange="getOthers()"/>
												</td>
												<td width="2%"></td>
											</tr>
											<tr>										
												<td width="10%"></td>
												<td width="10%"></td>
												<td>
													Total Amount
												</td>
												<td>
													<input type="text" id="totAmt" name="totAmt" value="" readonly />
												</td>
												<td width="2%"></td>
											</tr>
										</table>
									</td>
									<td colspan="2">
									    <table width="100%">
											<tr  rowspan="4" align="left"> <b> Terms & Conditions </b> 
												<textarea  rows="6" cols="6" style="width: 626px; height: 245px; text-align: left;" id="termsConditions"  name="termsConditions" class="input_field_medium validate[optional,maxSize[4000]]"></textarea>
										</table>
									</td>
							<%  if(request.getAttribute("abc")!=null || request.getAttribute("autoListOfPoItems")!=null){ %>
									<tr>
										<td colspan="4">
											<table width="98%">
												<tr>	  
													<th align="right">
														<!--<input id="btnAdd1" type="button" onClick="addRowToPTable();" value="AddRow" />-->
														<input name="add3" type="button" id="add3" value="Save" class="addPointerEvents"  onclick="if(mandatory()){console.log('add3 true');setValue('savePO');document.getElementById('add3').disabled=true}else{console.log('add3 false');document.getElementById('add3').disabled=false;return false;}"
														></th>
												</tr>
											</table>
										</td>
									</tr>
									<tr>
										<td colspan="5">
											<table id="Direct" name="Direct" width="100%" style="display:none" > 
												<tr>	  
													<td align="left">
														<!--<input id="btnAdd1" type="button" onClick="addRowToPTable();" value="AddRow" style="display:none" />-->
														<INPUT name="add" type="submit" id="add" value="Save" class="addPointerEvents" onclick="setValue('save1');" >
													</td>
												</tr>
											</table>
										</td>
									</tr>
							<%	}	%>		
								</table>
							</td>
						</tr>
					</table>
					<input type="hidden" name="tablelength" id="tablelength" value="0"/>
					<input type="hidden" id="tempId" name="tempId" />
				</form>
			</div>	
		</div>
	</body>
</html>