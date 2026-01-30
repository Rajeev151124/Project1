<%@page import="org.apache.struts.Globals"%>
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
<%@ page import="java.text.DecimalFormat"%>

<% Utility util = Utility.getInstance(); %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%HttpSession polist=request.getSession();
	ArrayList al=null; 
	int totalLines=0;
	SimpleDateFormat sdf=new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat tsdf	=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	if(request.getAttribute("POList")!=null){
		al=(ArrayList)request.getAttribute("POList");
		totalLines=al.size();
		polist.setAttribute("poList",al);
	}
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
	%>
<jsp:useBean id="pbean" class="com.cgsl.neura.bean.PurchaseOrderTbl" scope="page" />

<html>
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<title>..:: Neura - Purchase Order ::..</title>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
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
		/*width:90px;*/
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
		 //var discountAMT="";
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
					document.getElementById('itemCat'+line).disabled=true;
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
			function getPrice(line)	{
				var netPrice=document.getElementById('netPrice'+line).value;
				document.getElementById('condTypeAmount'+line+'1').value=netPrice;
				document.getElementById('condTypeValue'+line+'1').value=netPrice;
				document.getElementById('condNetPrice'+line).value=netPrice;
				document.getElementById('quantityID'+line).value=document.getElementById('quantity'+line).value;
				document.getElementById('condAmount'+line).value=netPrice;
				document.getElementById('condNetAmount'+line).value=netPrice * document.getElementById('quantity'+line).value;
			}
			function getCalculation(line) {
				//alert("getc");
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
						if(document.getElementById('amount'+i).value != "" || document.getElementById('vatPrice'+i).value != "") {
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
							/* if(document.getElementById('vatPrice'+i).value!=""){
								vat    = parseFloat(vat)+parseFloat(document.getElementById('vatPrice'+i).value);
							}
							if(document.getElementById('serviceVatPrice'+i).value!=""){
								serviceVat    = parseFloat(serviceVat)+parseFloat(document.getElementById('serviceVatPrice'+i).value);		
							} */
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
						document.getElementById('line'+i).value="yes";
					}
					else{
						document.getElementById('line'+i).value="no";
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
				//checkDrugs(line);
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
				    // var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('vatTot').value)+parseFloat(document.getElementById('serviceTot').value)+parseFloat(document.getElementById('handlingCharges').value);
					var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value)+parseFloat(document.getElementById('cgstTot').value)+parseFloat(document.getElementById('igstTot').value)+parseFloat(document.getElementById('handlingCharges').value);
				     document.getElementById('totAmt').value   = n.toFixed(2);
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
				if(quantity==""){
					alert("Enter Quantity");
					document.getElementById('conCheck'+line).checked=false;
					document.getElementById('quantity'+line).focus();
					return false;
				}
				//	document.getElementById('condTypeAmount'+line).value=netPrice;
				//	document.getElementById('condNetPrice'+line).value=netPrice;
				//	document.getElementById('quantityID'+line).value=document.getElementById('quantity'+line).value;
				//	document.getElementById('condAmount'+line).value=netPrice;
				//	document.getElementById('condTypeValue'+line).value=netPrice;
				//	document.getElementById('condNetAmount'+line).value=netPrice * document.getElementById('quantity'+line).value;
				document.getElementById("tab_body1").style.display="inline";
				//document.getElementById("tab_body2").style.display="none";
				document.getElementById("tab_head2").style.display="inline";
				document.getElementById("tab_head1").style.display="inline";
				acctAssgn=document.getElementById('acctAssgn'+line).value;
				itemCat=document.getElementById('itemCat'+line).value;
				if(acctAssgn==1001 && itemCat!=1002){
					document.getElementById("costCenterTab"+line).style.display="inline";
					document.getElementById("costExternalTab"+line).style.display="none";
					document.getElementById("accountAssetTab"+line).style.display="none";
				}
				if(acctAssgn==1001 && itemCat==1002){
				<%	if(request.getAttribute("poAccountList")!=null){
					ArrayList tempList=new ArrayList();
					tempList=(ArrayList)request.getAttribute("poAccountList");
					if(tempList.size()>0){%>
					document.getElementById("costExternalTab"+line).style.display="inline";
					document.getElementById("costCenterTab"+line).style.display="inline";
					document.getElementById("accountAssetTab"+line).style.display="none";
				<%	}}%>
				}
				if(acctAssgn==1002){
					/*	document.getElementById("accountAssetTab"+line).style.display="inline";
					document.getElementById("costExternalTab"+line).style.display="none";
					document.getElementById("costCenterTab"+line).style.display="none";*/
					document.getElementById("tab_head2").style.display="none";
				}
				if(itemCat==1001){
					/*	document.getElementById("accountAssetTab"+line).style.display="inline";
					document.getElementById("costExternalTab"+line).style.display="none";
					document.getElementById("costCenterTab"+line).style.display="none";*/
					document.getElementById("tab_head2").style.display="none";
				}
				if(acctAssgn=="" && itemCat==""){
					document.getElementById('tab_body2').style.display="none";
					document.getElementById('tab_head2').style.display="none";
				}
				function getCheckValidateFreeQty(line){
		        var decimal=  /^[-+]?[0-9]+\.[0-9]+$/;  
			var integer =  /^[0-9\ ]+$/;
			if(document.getElementById('Freequantity'+line).value.match(integer))   
			{ 
			   return true;
			
			}else{
			  alert('Wrong Format')  
		          return false;
				}
		
			}
			
			
		<%		for(int k=1;k<=totalLines;k++){%>
					if('conditionTab'+line != 'conditionTab<%=k%>')	{
						document.getElementById('conditionTab<%=k%>').style.display="none";
					}
					if('conditionAccountTab'+line != 'conditionAccountTab<%=k%>'){
						document.getElementById('conditionAccountTab<%=k%>').style.display="none";
					}	
		<%		}%>
				document.getElementById('conditionTab'+line).style.display="inline";
				<%	if(request.getAttribute("poAccountList")!=null){
					ArrayList tempList=new ArrayList();
					tempList=(ArrayList)request.getAttribute("poAccountList");
					if(tempList.size()>0){%>
				document.getElementById('conditionAccountTab'+line).style.display="inline";
				<%	}}%>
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
						document.getElementById("tab_body"+j).style.display="inline";
					}
				}
				var tabmsg="";
				if(n==1){
					tabmsg="Conditions";
				}if(n==2){
					tabmsg="AccountAssignment";
				}
			}
			function mandatory(){
				
		<%		for(int k=1;k<=totalLines;k++){%>
					if(document.getElementById('line<%=k%>').checked){
						if(document.getElementById('matId<%=k%>').value=='0.0'){
							alert("Enter Price Value");
							document.getElementById('netPrice<%=k%>').focus();
							return false;
						}
						if(document.getElementById('quantity<%=k%>').value=='' || document.getElementById('quantity<%=k%>').value==0){
							alert("Enter Quantity");
							document.getElementById('quantity<%=k%>').focus();
							return false;
						}
						if(document.getElementById('pack<%=k%>').value=='' || document.getElementById('pack<%=k%>').value==0){
							alert("Enter pack");
							document.getElementById('pack<%=k%>').focus();
							return false;
						}
						if(document.getElementById('netPrice<%=k%>').value==''){
							alert("Enter Price");
							document.getElementById('netPrice<%=k%>').focus();
							return false;
						}
						if(document.getElementById('delDate<%=k%>').value==''){
							alert("Enter Delivery Date");
							document.getElementById('delDate<%=k%>').focus();
							return false;
						}
						if(document.getElementById('unitOfMeas<%=k%>').value==''){
							alert("Enter UOM");
							document.getElementById('unitOfMeas<%=k%>').focus();
							return false;
						}
						if(document.getElementById('matGrp<%=k%>').value==''){
							alert("Enter Material Group");
							document.getElementById('matGrp<%=k%>').focus();
							return false;
						}
						if(document.getElementById('location<%=k%>').value==''){
							alert("Enter Location");
							document.getElementById('location<%=k%>').focus();
							return false;
						}
						if(document.getElementById('store<%=k%>').value==''){
							alert("Enter Store");
							document.getElementById('store<%=k%>').focus();
							return false;
						}
						if(document.getElementById('igstId<%=k%>').value==""){
								if(document.getElementById('cgstId<%=k%>').value=="" && document.getElementById('sgstId<%=k%>').value==""){
									alert("Select CGST & SGST  Percentage/ Select IGST Percentage ");
									document.getElementById('igstId<%=k%>').focus();
									return false;
								}
								if(document.getElementById('cgstId<%=k%>').value!="" && document.getElementById('sgstId<%=k%>').value==""){
									alert("Select SGST  Percentage ");
									document.getElementById('sgstId<%=k%>').focus();
									return false;
								}
								if(document.getElementById('sgstId<%=k%>').value!="" && document.getElementById('cgstId<%=k%>').value==""){
									alert("Select CGST  Percentage ");
									document.getElementById('cgstId<%=k%>').focus();
									return false;
								}
							}
						//$('#cancelReason'+iteration).removeClass("validate[required]");
						
					}else{
					   if(document.getElementById('cancelReason<%=k%>').value==''){
							alert("Enter Reason for cancel");
							document.getElementById('cancelReason<%=k%>').focus();
						    return false;
					   }else{
						  var myString = document.getElementById('cancelReason<%=k%>').value;
							if (myString.indexOf("\"") != -1 || myString.indexOf("'") != -1){
								jQuery.blockUI( { 
									theme:     true, 
									title:    'Purchase Order', 
									message:  'Invalid Quotes', 
									timeout:   2000 
								});
								return false;
							}
					  }
					}
		<%		}%>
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
					/*var formStatus = $('#purchaseOrder1').validationEngine('validate');
					if(!formStatus) {
						alert("if");
						return false;
					}else{
						alert("else");*/
						setValue('updatePO');
					//}
				}
			}
			function setValue(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.purchaseOrder1.dispatch.value=target;
			}
			function quantityCheckWithGR(poquant,grquant,actquant,quantId){
				if(parseInt(poquant)<parseInt(grquant)){
					alert("Goods Receive already done for quantity "+grquant+" \n Please check your entry");
					document.getElementById(quantId).value = actquant;
				}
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
					alert(" **  "+price);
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
			function displayErrorMessage(msg){
				if(msg=="ER1"){
					alert(" Combination Doesn't Exit");
				}else if(msg=="ER2"){
					alert(" combination Doesn't exist");
				}else if(msg=="ER3"){
					alert(" Combination Doesn't Exit");
				}else if(msg=="ER4"){
					alert(" combination Doesn't exit");
				}if(msg=="ER5")
					alert("PurchaseUnit Doesn't Exist");
			}
			function searchValidation(){
				var poID=document.getElementById("poID").value;
				if(poID==""){
					alert("Please provide PO ID");
					document.getElementById("poID").focus();
					return false;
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
						var n  = parseFloat(document.getElementById('totAfterDisc').value)+parseFloat(document.getElementById('sgstTot').value)+parseFloat(document.getElementById('cgstTot').value)+parseFloat(document.getElementById('igstTot').value)+parseFloat(document.getElementById('handlingCharges').value)+parseFloat(document.getElementById('others').value);
					    getOthers();
						//document.getElementById('totAmt').value   = n.toFixed(2);
					}
				}
			}
			function checkCharacterForField(itr){
				//alert("checkCharacterForField"+itr);
				var myString = document.getElementById('cancelReason'+itr).value;
				if (myString.indexOf("\"") != -1 || myString.indexOf("'") != -1){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Purchase Order', 
						message:  'Invalid Quotes', 
						timeout:   2000 
					});
					
				}
		   }
			function conditionTable(lineNo,val){
				var purUnit=document.getElementById('purUnit').value;
				var serviceEntity=document.getElementById('serviceEntity').value;
				var mlastRow=document.getElementById('condItemTable'+lineNo).rows.length-1;
				{
				// set the textbox as readonly ...
				var tbl = document.getElementById('condItemTable'+lineNo);
				var lastRow = tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				// create a new cell  --0 or Index
				var cell0 = row.insertCell(0);
				var textNode = document.createTextNode(iteration);
				cell0.appendChild(textNode);
				// create a new cell --1
				// create a new cell  --2
				var cell2 = row.insertCell(1);
				var el2 = document.createElement('select') ;
				el2.name = 'condType' + lineNo + iteration;
				el2.id = 'condType' + lineNo + iteration;
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="Select";
				el2.options.add(objOption) 
			<% 		try{
					Hashtable ht= util.getConditionTypePurchaseList();
					ArrayList listOfIds =(ArrayList)ht.get("Ids");
					int id=0; String desc="";
					for(int i=0;i<listOfIds.size();i++){
						id = Integer.parseInt(listOfIds.get(i).toString());
						desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el2.options.add(objOption1)
			<% 	} }catch(Exception ex){ex.printStackTrace();} %>
				el2.onchange=function (){return calculation(lineNo, iteration)};
				cell2.appendChild(el2); 
				// create a new cell   --3
				var cell3 = row.insertCell(2);
				var el3 = document.createElement('input');
				el3.type = 'text';
				el3.name = 'condTypeAmount' + lineNo + iteration;
				el3.id = 'condTypeAmount' + lineNo + iteration;
				el3.size = 11;
				el3.value="0";
				el3.onblur=function (){return calculation(lineNo, iteration)};
				cell3.appendChild(el3); 
				// create a new cell   --4
				var cell4 = row.insertCell(3);
				var el4 = document.createElement('input');
				el4.type = 'text';
				el4.name = 'condTypeValue' + lineNo + iteration;
				el4.id = 'condTypeValue' + lineNo + iteration;
				el4.readonly='readonly';
				el4.value="0";
				el4.size = 8;
				cell4.appendChild(el4); 
				// create a new cell --1
				var cell5 = row.insertCell(4);
				var el5 = document.createElement('input');
				el5.type = 'text';
				el5.name = 'curr1' + iteration;
				el5.id = 'curr1' + iteration;
				el5.value = 'INR/-';
				el5.size = 6;
				el5.readonly='readonly';
				cell5.appendChild(el5);
				}
				document.getElementById('conditionTableLength'+lineNo).value=parseInt(document.getElementById('conditionTableLength'+lineNo).value)+1;
			}
			function calculation(lineNo, it){
				var len= document.getElementById('conditionTableLength'+lineNo).value;//document.purchaseOrder.tablelength.value;
				len=len-1;
				var amt=document.getElementById('condTypeAmount'+lineNo+it).value;
				var gp=document.getElementById('condTypeAmount'+lineNo+'1').value;
				var net=document.getElementById('condNetPrice'+lineNo).value;
				var conid=document.getElementById('condType'+lineNo+it).value;
				var qty=document.getElementById('quantity'+lineNo).value;
				var tax=0;    
				var disc=0;
				var fr=0;
				var temp=amt.split('%');
				if(conid==1008){
					if(temp[1]==""){
						val= gp*(temp[0]/100);
						document.getElementById('condTypeValue'+lineNo+it).value=val;
					}else{
						document.getElementById('condTypeValue'+lineNo+it).value=temp[0];
					}
				}
				if(conid==1010){
					if(temp[1]==""){
						val= gp*(temp[0]/100);
						document.getElementById('condTypeValue'+lineNo+it).value=val;
					}else{
						document.getElementById('condTypeValue'+lineNo+it).value=temp[0];
					}
				}
				var discount=0;
				if(conid==1009){
					if(temp[1]==""){
						val= gp*(temp[0]/100);
						discount=-val;
						document.getElementById('condTypeValue'+lineNo+it).value=-val;
					}else{
						discount=-temp[0];
						document.getElementById('condTypeValue'+lineNo+it).value=-temp[0];
					}
				}   
				var netPrice=gp;
				var effPrice=gp;
				for(var a=2;a<=len;a++){
					if(document.getElementById('condType'+lineNo+a).value!=1008){
						//alert(document.getElementById('netID1'+a).value);
						netPrice=parseInt(netPrice)+parseInt(document.getElementById('condTypeValue'+lineNo+a).value);
						document.getElementById('condNetPrice'+lineNo).value=netPrice;
						document.getElementById('condAmount'+lineNo).value=netPrice;
						document.getElementById('netPrice'+lineNo).value=netPrice;
						document.getElementById('condEffPrice'+lineNo).value=0;
						document.getElementById('condNetAmount'+lineNo).value=parseInt(document.getElementById('condNetPrice'+lineNo).value)*parseInt(document.getElementById('quantity'+lineNo).value);
					}
				} 
				for(var a=2;a<=len;a++){
					if(document.getElementById('condType'+lineNo+a).value==1008){
						//	alert(document.getElementById('netID1'+a).value);
						effPrice=parseInt(netPrice)+parseInt(document.getElementById('condTypeValue'+lineNo+a).value);
						//alert(effPrice);
						document.getElementById('condAmount'+lineNo).value=effPrice;
						document.getElementById('condEffPrice'+lineNo).value=effPrice;
						document.getElementById('netPrice'+lineNo).value=effPrice;			
						document.getElementById('condNetAmount'+lineNo).value=parseInt(document.getElementById('condAmount'+lineNo).value)*parseInt(document.getElementById('quantity'+lineNo).value);
					}
				}
			}
			
			function addRowToPTable(){
				//alert('addRowToPTable');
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
				checkItem.onclick=function (){getCalculation(iteration)};
				/*// create a new cell --1
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('input');
				el1.type = 'button';
				el1.value="..";
				el1.name = 'con';
				el1.id = 'conCheck' + iteration;
				el1.onclick=function (){conditionCheck(iteration) };
				cell1.appendChild(el1);
				// create a new cell  --2
				var cell2 = row.insertCell(2);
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
					desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el2.options.add(objOption1)
		<% 		} }catch(Exception ex){ex.printStackTrace();} %>
				cell2.appendChild(el2); 
				// create a new cell   --3
				var cell3 = row.insertCell(3);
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
					desc = ht.get(id).toString(); %>
				var objOption1 = document.createElement('option') ;  
				objOption1.text="<%=desc%>"; 
				objOption1.value="<%=id%>";
				el3.options.add(objOption1)
		<% 		} }catch(Exception ex){ex.printStackTrace();} %>
				cell3.appendChild(el3);*/

			    var cel1114 = row.insertCell(1);
			    var el41 = document.createElement('input') ;
				el41.type="button";
				el41.name = 'materialSearch' + iteration;
				el41.id = 'materialSearch' + iteration;
				el41.value="...";
				el41.onclick=function(){MM_openBrWindow3('materialSFS.jsp?lno='+iteration,'123','width=800,height=400')};
				cel1114.appendChild(el41);
				
				// create a new cell   --3
				var cel1l4 = row.insertCell(2);
				var e1l4 = document.createElement('input') ;
				e1l4.type="text";
				e1l4.name = 'matId' + iteration;
				e1l4.id = 'matId' + iteration;
				e1l4.className='input_field_medium';
				e1l4.onblur=function(){getMaterialStoreCheck(this.value, iteration, 'matGrp'+iteration);getUOM(this.value,iteration, 'matGrp'+iteration,'po')};
				/*var el41 = document.createElement('input') ;
				el41.type="button";
				el41.name = 'materialSearch' + iteration;
				el41.id = 'materialSearch' + iteration;
				el41.value="...";
				el41.onclick=function(){MM_openBrWindow3('materialSFS.jsp?lno='+iteration,'123','width=800,height=400')};
               */cel1l4.appendChild(e1l4); 
				
				
				var cell44 = row.insertCell(3);
				var el42 = document.createElement('input') ;
				el42.type="text";
				el42.name = 'matDesc' + iteration;
				el42.id = 'matDesc' + iteration;
				el42.className='input_field_medium';
				el42.readOnly=true;
				cell44.appendChild(el42); 
				// create a new cell   --6
				var cell6 = row.insertCell(4);
				var el6 = document.createElement('input');
				el6.type = 'text';
				el6.name = 'quantity' + iteration;
				el6.id = 'quantity' + iteration;
				//el6.readOnly=true;
				el6.setAttribute("onkeypress","return isNumberKey(event)");
				el6.className='input_field_small validate[custom[integer]]';
				el6.onblur=function (){getPrice(iteration)};
				//el6.onblur=function (){getPrice(iteration);getOrderUnit(document.getElementById('matId'+iteration).value,iteration,this.value)};
				cell6.appendChild(el6);
				
				//sreevidya start
				var cell88 = row.insertCell(5);
				var el88 = document.createElement('input');
				el88.type = 'text';
				el88.name = 'Freequantity' + iteration;
				el88.id = 'Freequantity' + iteration;
				//el88.readOnly=true;
				el88.className='input_field_small validate[custom[integer]]';
				el88.setAttribute("onkeypress","return isNumberKey(event)");
				el88.onblur=function (){getCheckValidateFreeQty(iteration)};
				cell88.appendChild(el88);
				
				//var cell9 = row.insertCell(8);
				
				//var cell9 = row.insertCell(7);
				//Pack
				var cell92 = row.insertCell(6);
				var el92= document.createElement('input');
				el92.type = 'text';
				el92.name = 'pack' + iteration;
				el92.id = 'pack' + iteration;
				el92.className='input_field_small validate[custom[integer]]';
				el92.setAttribute("onkeypress","return isNumberKey(event)");
				el92.onblur=function (){getTotQty(iteration)};
				cell92.appendChild(el92);
				//Total Qty
				var cell93 = row.insertCell(7);
				var el93 = document.createElement('input');
				el93.type = 'text';
				el93.name = 'totQty' + iteration;
				el93.id = 'totQty' + iteration;
				el93.className='input_field_small';
				el93.readOnly=true;
				cell93.appendChild(el93);
				
				var cell9 = row.insertCell(8);
				var el9 = document.createElement('input');
				el9.type = 'text';
				el9.name = 'netPrice' + iteration;
				el9.id = 'netPrice' + iteration;
				el9.className='input_field_small';
				//el9.readOnly=true;
				el9.onblur=function (){getPrice(iteration)};
				el9.setAttribute("onkeypress","return isNumberKey(event)");
				//el9.onkeypress=function (){return validateIntegerFields(event)};
				cell9.appendChild(el9);
				
				//
				var cell20 = row.insertCell(9);
				var e20 = document.createElement('input');
				e20.type = 'text';
				e20.name = 'amount' + iteration;
				e20.id = 'amount' + iteration;
				e20.readOnly=true;
				e20.className='input_field_small';
				cell20.appendChild(e20);
				//added by rajababu
				var cell61 = row.insertCell(10);
				var el61 = document.createElement('input');
				el61.type = 'text';
				el61.name = 'discount' + iteration;
				el61.id = 'discount' + iteration;
				//el61.readOnly=true;
				el61.className='input_field_small';
				el61.setAttribute("onkeypress","return isNumberKey(event)");
				el61.onchange=function (){getDiscount(iteration)};
				cell61.appendChild(el61);
				
				
				
				//end by sreevidya/rajababu code
				var cell21 = row.insertCell(11);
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
				cell21.appendChild(e21);
				
				var cell201 = row.insertCell(12);
				var e201 = document.createElement('input');
				e201.type = 'text';
				e201.name = 'discountAmt' + iteration;
				e201.id = 'discountAmt' + iteration;
				//e201.readOnly=true;
				e201.className='input_field_small';
				e201.setAttribute("onkeypress","return isNumberKey(event)");
				cell201.appendChild(e201);
				
				var cell22 = row.insertCell(13);
				var e22 = document.createElement('input');
				e22.type = 'text';
				e22.name = 'vatPrice' + iteration;
				e22.id = 'vatPrice' + iteration;
				e22.readOnly=true;
				e22.className='input_field_small';	
				cell22.appendChild(e22);
				
				var cell30 = row.insertCell(14);
				var e30 = document.createElement('input');
				e30.type = 'text';
				e30.name = 'subTotal' + iteration;
				e30.id = 'subTotal' + iteration;
				e30.readOnly=true;
				e30.className='input_field_small';	
				cell30.appendChild(e30);	
				  //added by varshini
				var cell31 = row.insertCell(15);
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
				
				var cell22 = row.insertCell(16);
				var e22 = document.createElement('input');
				e22.type = 'text';
				e22.name = 'serviceVatPrice' + iteration;
				e22.id = 'serviceVatPrice' + iteration;
				e22.readOnly=true;
				e22.className='input_field_small';	
				cell22.appendChild(e22);
				
				var cell32 = row.insertCell(17);
				var e32 = document.createElement('input');
				e32.type = 'text';
				e32.name = 'serviceSubTotal' + iteration;
				e32.id = 'serviceSubTotal' + iteration;
				e32.readOnly=true;
				e32.className='input_field_small';	
				cell32.appendChild(e32);
				
				//end of varshini
				//sreevidya complete
				var cell8 = row.insertCell(18);
				var el8 = document.createElement('input');
				el8.type = 'text';
				el8.name = 'delDate' + iteration;
				el8.id = 'delDate' + iteration;
				//el8.className='input_field_small';
				el8.readOnly= 'true';
				el8.className='input_field_small validate[required,custom[custdate],future[now]] text-input datepicker';
				//$("#delDate"+iteration).val(dateFormat(new Date(), "DD/MM/YYYY"));
				el8.value=dateFormat(new Date(), "DD/MM/YYYY");
				cell8.appendChild(el8);
				
				//varshini
				var cell66 = row.insertCell(19);
				var e226    = document.createElement('input');
				e226.type = 'text';
				e226.name = 'cancelReason' + iteration;
				e226.id   = 'cancelReason' + iteration;
				e226.readOnly=true;
				e226.className='input_field_medium validate[required]';	
				cell66.appendChild(e226);
				e226.onblur		=	function(){checkCharacterForField(iteration)};
				
				
				
				// create a new cell   --7
				var cell7 = row.insertCell(20);
				var el7 = document.createElement('input') ;
				el7.type="text";
				el7.name = 'quantityUomDesc' + iteration;
				el7.id = 'quantityUomDesc' + iteration;
				el7.className='input_field_small';
				cell7.appendChild(el7); 
				var el71 = document.createElement('input') ;
				el71.type="hidden";
				el71.name = 'unitOfMeas' + iteration;
				el71.id = 'unitOfMeas' + iteration;
				cell7.appendChild(el71); 
				
				// create a new cell   --6
				var cell13 = row.insertCell(21);
				var e23 = document.createElement('select') ;
				e23.name = 'matGrp' + iteration;
				e23.id = 'matGrp' + iteration;
				e23.className='input_field_mdropdown';
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				e23.options.add(objOption) 
		<% 	try{
				Hashtable ht= util.getServiceMaterialGroupList();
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
				var cell15 = row.insertCell(22);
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
				var cell16 = row.insertCell(23);
				var e26 = document.createElement('select') ;
				e26.name = 'store' + iteration;
				e26.id = 'store' + iteration;
				e26.className='input_field_mdropdown';
				var objOption = document.createElement('option') ;  
				objOption.text="Select"; 
				objOption.value="";
				e26.options.add(objOption) 
		<% 	try{
				Hashtable ht= util.getStoresList();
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
				
				var cell123 = row.insertCell(24);
				var textNode = document.createTextNode('Direct');
				cell123.appendChild(textNode);
				
				document.purchaseOrder1.tablelength.value=lastRow;
				var e_desc = document.createElement('input');
				e_desc.type = 'hidden';
				e_desc.name = 'desc' + iteration;
				e_desc.id = 'desc' + iteration;
				e_desc.size = 11;
				e_desc.value='Direct';
				cell123.appendChild(e_desc);
			}
			var tabs=2;
			function mouseOverTab(i){
				var n=i.substring(i.length-1,i.length);
				var tab_body_display=document.getElementById("tab_body"+n).style.display;
				if(tab_body_display=="none"){
					document.getElementById(i).style.borderBottomColor="white";
				}
			}
			function mouseOutTab(i){
				var n=i.substring(i.length-1,i.length);
				var tab_body_display=document.getElementById("tab_body"+n).style.display;
				if(tab_body_display=="none"){
					document.getElementById(i).style.borderBottomColor="gray";
				}
			}
			function getUOMAjax(val,name,textBox){
				if (val=="")
					document.getElementById(textBox).style.visibility="visible";
				else
					document.getElementById(textBox).style.visibility="hidden";
				getUOM(val,name);
			}
			function currDateNTime(){
				var currMonth = new Date().getMonth();
				var currYear = new Date().getFullYear();
				var currDay = new Date().getDate();
				document.getElementById("docDate").value = currDay+"/"+(currMonth+1)+"/"+currYear ;
				return currDay+"/"+(currMonth+1)+"/"+currYear;
			}
			function viewHistory(){
				var value=document.getElementById('poID').value;
				targetWin = window.open('changeHistory.jsp?name=Purchase Order ID&id='+value,'127','width=500,height=300')
				targetWin.focus();
			}
			function checkVendor(detail){
				if(detail=='serviceEntity'){
					if(document.getElementById('vendor').value==""){
						alert("First select Vendor");
						document.getElementById('vendor').value="";
					}else{
						if(document.getElementById('serviceEntity').value!="")
						//	alert(document.getElementById('purchaseUnitID').value);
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
			function MM_openBrWindow3(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			function getMaterialIdFromMaterialSFS(id,lineNo,name) {
				document.getElementById('matId'+lineNo).value 	=	id;
				document.getElementById('matDesc'+lineNo).value=name;
				document.getElementById('matId'+lineNo).focus();
				
				var tbl	=	document.getElementById('prTableLength').rows.length-1;
				if(tbl!=null && tbl !=1){
					var stId = document.getElementById('store1').value;
					document.getElementById('store'+lineNo).value=stId;
					getStoreCheck(id,lineNo,'matGrp'+lineNo);
					
				}
			}
			function getContractQuantity(value,desc,id,line){
				if(desc=='Contract' || desc=='RFQ'){
					getContractQty(value,desc,id,line);
				}
			}
			function GetPONoFromChild(myValue){
				document.getElementById('poID').value=myValue;
				document.getElementById('poID').focus();
			}
			var wind=""; 
			function printFile(poId,randomNo){
				// patientReport is process related Name this name should be same as given in controller print method also
				wind = window.open("Prints/"+randomNo+"PO"+poId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			function isNumberKey(evt){
				var charCode = (evt.which) ? evt.which : evt.keyCode;
				if (charCode != 46 && charCode > 31 && (charCode < 48 || charCode > 57))
				return false;
				return true;
			}
			$(document).ready(function () {
				$("#purchaseOrder1").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	 if(request.getAttribute("printPoId")!=null){
					String id = request.getAttribute("printPoId").toString(); 
					String[] args= id.split("-"); 
				String randomNo = args[0];
				String porecId  = args[1];%>
					printFile('<%=porecId%>','<%=randomNo%>');
			<% 	}
				String msg="";
				if(request.getAttribute("status")!=null){
					msg=request.getAttribute("status").toString();
				}
				if(!msg.equals("")){%>
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Purchase Order', 
						message:  '<%=msg%>', 
						timeout:   2000 
					});
			<%	}
				HttpSession userses1=request.getSession(false);	
				String poId="";
				if(request.getAttribute("pbean")!=null){
					pbean = (PurchaseOrderTbl)request.getAttribute("pbean");%>
					$("#docDate").val('<%=sdf.format(pbean.getDocumentDate())%>');
					$("#genDate").val('<%=sdf.format(pbean.getGeneratedDate())%>');
					$("#genTime").val('<%=tsdf.format(pbean.getGeneratedTime())%>');
					$("#genBy").val('<%=pbean.getGeneratedBy()%>');
					
			<%		if(pbean.getPoId()!=null){
						poId=pbean.getPoId();
					}
				} if(request.getAttribute("POList")!=null){%>
					document.getElementById('poID').readOnly=true;
					document.getElementById('prsearch').style.display='none';
			<%	}%>
			});
			function MM_openBrWindow2(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			function GetValueFromChild2(myValue,a,b){
				document.getElementById('poID').value = myValue;
				document.getElementById('poID').focus();
			}
			function dynCalendar(num) {				
				$('#delDate'+num).datepicker({ 
					 	minDate:0,
						dateFormat: 'dd/mm/yy',
				   });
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
					//alert("getdiscount-- if");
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
			//Divya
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
					document.getElementById("igstId"+line).value="";
					document.getElementById("igstAmt"+line).value="";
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
					document.getElementById("igstId"+line).value="";
					document.getElementById("igstAmt"+line).value="";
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
			
			function getTaxPercentage1(taxper,vatprice,subtotal,amount,line){
				//alert("---getTaxPercentage1---"+document.getElementById("taxId"+line).value);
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
					//alert("---get tax else");
				  	document.getElementById("vatPrice"+line).value="";
			        document.getElementById("subTotal"+line).value="";
					//added by varshini
				    document.getElementById("serviceTaxId"+line).value="";
					document.getElementById("serviceSubTotal"+line).value="";
					document.getElementById("serviceVatPrice"+line).value ="";
					getCalculation(line);		
				  }  
			}
			
			//added by varshini
			/*function checkDrugs(iteration){
				alert("checkDrugs"+iteration);
				if(document.getElementById('line'+iteration).checked){
					alert("check drugs if");
					//document.getElementById('line'+iteration).checked=false;
					$('#cancelReason'+iteration).removeClass('validate[required]');
				}else{
					alert("check drugs else");
					//document.getElementById('line'+iteration).checked=true;
					$('#cancelReason'+iteration).addClass('validate[required]');
				}
			}*/
			function getServiceTaxPercentage(taxper,line){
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
					}
					else{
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
			     
			}
			var discountamt	="";
			 var  discountPer="";
			function getDiscountPercentage(line){
				var n = document.getElementById('netPrice'+line).value * document.getElementById('quantity'+line).value;
				document.getElementById('amount'+line).value=n.toFixed(2);
				var amountval	=	document.getElementById('amount'+line).value;
				var quantity	=	document.getElementById('quantity'+line).value;
				var price		=	document.getElementById('netPrice'+line).value;
			  discountamt	=	document.getElementById('discountAmt'+line).value;
				if(discountamt!=""){
					if(discountamt<=parseFloat(amountval)){
					    discountPer=parseFloat(discountamt)/(parseFloat(quantity)*parseFloat(price))*100;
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
			function getTotQty(line) {
				// alert("df ");
				//alert("==="+discountAMT); 
				var disAmount=  document.getElementById('discountAMT'+line).value;
				var disAmount1=  document.getElementById('discountAMT1'+line).value;
				//alert("==disAmount="+disAmount); 
				 //	 alert("==disAmount1===="+disAmount1); 
				var decimal=  /^[-+]?[0-9]+\.[0-9]+$/;  
				var integer =  /^[0-9\ ]+$/;
				//document.getElementById('vatPrice'+line).value="";
				//document.getElementById('discount'+line).value=disAmount;
				//document.getElementById('discountAmt'+line).value=disAmount1;
				document.getElementById('discount'+line).value=0;
				document.getElementById('discountAmt'+line).value=0;
				//document.getElementById('taxId'+line).value="";
				//document.getElementById('subTotal'+line).value="";
				if(document.getElementById('pack'+line).value!=""){
					if(document.getElementById('pack'+line).value.match(integer)){ 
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
						}
					}else{   
						alert('Wrong Format')  
						return false; 
					}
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
				if(document.getElementById('quantity'+line).value.match(integer) || document.getElementById('quantity'+line).value.match(decimal) ){ 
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
				//end of varshini
	</script>
	</head>
	
	<body>
		<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3> Update Purchase Order</h3>    
            </div>
				<form name="purchaseOrder1" id="purchaseOrder1" action="purchaseOrderUpdateAction.do" method="post">
					<table width="100%">
						<tr>
							<td colspan="4" align="center">PO #
								<input type="text" id="poID" size="15" maxlength="15" value="<%=poId%>" name="poID" readOnly /> &nbsp;<input type="button" name="prsearch" id="prsearch" value="...." onclick="MM_openBrWindow2('purchaseOrderSearch.jsp','123','width=850,height=650')"/>
								<input name="submit" type="submit" onclick="setValue('poIDSearch');return searchValidation();" value="Fetch Details"/>
								<input type="hidden" name="serviceDesc" id="serviceDesc" />
								<input type="hidden" name="genTime" id="genTime" />
								<input type="hidden" name="genDate" id="genDate" />
								<input type="hidden" name="genBy" id="genBy" />
							</td>
						</tr>  
						<tr >
							<td align=right>Vendor<span class="mandatory">*</span></td>
							<td ><select id="vendor" name="vendor" class="input_field_mdropdown" onchange="getServiceEntityAndPayTermsFromVendor(this.value,'serviceEntity')">	
									<option  value="">Select...</option>		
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
							<td width="14%" align="right">Document Date</td>
							<td width="39%" align="left"><input type="text" id="docDate"  class="input_field_small" readonly name="docDate" />
								
							</td>
						</tr>	
						<tr >
							<td width="31%" align="right">Payment Terms </td>
							<td width="16%" align="left">
								<select id="payment" name="payment" class="input_field_mdropdown" disabled>
									<option value="">Select...</option>
							<% 	try{
									Hashtable ht= util.getPayTermsLineItems();
									ArrayList listOfIds =(ArrayList)ht.get("Ids");
									int id=0; String desc="";int payid=0;
									if(pbean.getMasterPaymentTermsHeaderTbl()!=null){
										payid=pbean.getMasterPaymentTermsHeaderTbl().getPaymentTermsId();
									}
									for(int i=0;i < listOfIds.size();i++){
										id = Integer.parseInt(listOfIds.get(i).toString());
										desc = ht.get(id).toString();
										if(id==payid){%>
											<option value="<%=id%>"  selected> <%=desc%></option>
					<%					}else{%>
											<option value="<%=id%>"  > <%=desc%></option>
					<% 					}
									}
								}catch(Exception ex){ex.printStackTrace();} %>
								</select>
							</td>
							<td align=right >Service Entity<span class="mandatory">*</span></td>
							<td>
								<select id="serviceEntity" name="serviceEntity" class="input_field_mdropdown" onchange="checkVendor('serviceEntity');" >
									<option  value="">Select...</option>			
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
						</tr>
						<tr >
							<td align=right >Buying Group<span class="mandatory">*</span></td>
							<td > <select id="buyGrp" name="buyGrp" class="input_field_mdropdown">	
									<option  value="">Select...</option>		
					<% 				try{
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
							<td align=right >Purchasing Unit<span class="mandatory">*</span></td>
							<td>
								<select id="purUnit" name="purUnit" class="input_field_mdropdown" onchange="checkVendor('purUnit');">	
								<option  value="">Select...</option>			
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
						</tr>
							<tr>
							<td align=right>Account Assignment<span class="mandatory">*</span></td>
							<td>
								<select name="acctAssgn" id="acctAssgn" class="input_field_mdropdown">
									<option  value="">Select..</option>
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
									<% 			}else{%>
													<option value="<%=id%>"  > <%=desc%></option>
									<% 			}
											}}catch(Exception ex){ex.printStackTrace();} %>	
								</select>	
							</td>
							<td align=right>Item Category<span class="mandatory">*</span></td>
							<td>
								<select name="itemCat" id="itemCat" class="input_field_mdropdown">
								<option  value="">Select..</option>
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
							<% 		}else{%>
										<option value="<%=id%>"  > <%=desc%></option>
							<% 		}
								}}catch(Exception ex){ex.printStackTrace();} %>	
								</select>
							</td>
							<td></td> 
						</tr>
					<%	if(request.getAttribute("abc")!=null){%>	
						<tr>
							<td colspan="5">
								<div style="width:100%;overflow:scroll; border:1px solid">
									<table width="100%" id="prTableLength" name="prTableLength"   border="0" style="">
										<tr class="hder">   
											<th id="i">S.No.</th>
											<!-- <th id="i">Condition Details</th>
											<th id="i">Account Assignment</th>
											<th id="i">Item Category</th> -->
											<th>&nbsp;</th>
											<th id="md">Material Id</th>
											<th id="md">Material Description </th>
											<th id="i">HSN Code</th>
											<th id="i"> Qty Received </th>
											<th id="i">Free Quantity</th>
											<th id="i"> Pack </th>
											<th id="i">Total Qty</th>
											<th id="i">Rate</th>
											<th id="i">Amount</th>	
											<th id="i">Discount(%)</th>	
											<!-- <th id="i">Vat Tax</th>	-->
											<th id="i">Discount Amt</th>
											<!-- <th id="i">Vat Amt</th>	
											<th id="i">Value With Vat</th>
											<th id="i">Service Tax</th>	
											<th id="i">Service Tax Amt</th>	
											<th id="i">Service Tax Value With Vat</th> -->
											<th id="i">CGST (%)</th>
											<th id="i">CGST Amt</th>
											<th id="i">SGST (%)</th>
											<th id="i">SGST Amt</th>
											<th id="i">IGST (%)</th>
											<th id="i">IGST Amt</th>
											<th id="i">Service with GST</th>	
											<th id="i">&nbsp;Delivery &nbsp;Date &nbsp;</th>
											<th id="i">Reason For cancel </th>
											<th id="i">UOM</th>
											<th id="i">Material Group</th>
											<th id="i">Location</th>
											<th id="i">Store</th>
											
											<th>Description</th>
										</tr>
									<% 	int k1=1;
										if(request.getAttribute("POList")!=null){
											al=(ArrayList)request.getAttribute("POList");
											polist.setAttribute("polist",al);
										}
										String disabled="";
										String readOnly="";
										if(al!=null){
											Iterator it=al.iterator();
											while(it.hasNext()){	
												PurchaseOrderItemTbl pBean=(PurchaseOrderItemTbl)it.next();%>
										<tr >
											<input type="hidden" name="prID<%=k1%>" value="<%=pBean.getDocumentId()%>"/>
											<input type="hidden" name="lineNo<%=k1%>" value="<%=pBean.getLineItemNo()%>"/>
											<input type="hidden" name="poID<%=k1%>" value="<%=pBean.getPurchaseOrderTbl().getPoId()%>"/>
											<input type="hidden" name="desc<%=k1%>" value="<%=pBean.getTransactionId()%>" />
											<%-- <input type="hidden" name="grRecieve<%=k1%>" value="<%=pBean.isIsGrReceived()%>" /> --%>
											<!---->
											<input type="hidden" name="grRecieve<%=k1%>" value="<%=pBean.getIsGrReceived()%>" />
											<td>
										<% 	if(pBean.getIsGrReceived()){
												disabled="disabled";
												readOnly="readOnly";
											}else{
												disabled="";
												readOnly="";
											}
											String check = "";
											if(pBean.getQuantity()>0 && pBean.getPrice()>0){
												check="checked";
											}%>
												<input type="checkbox"  <%=disabled%> <%=check%> name="line<%=k1%>" value="yes" id="line<%=k1%>" onclick="getCalculation(<%=k1%>)" />
											<%=k1%>&nbsp;	</td>
											<td align="center" style="display:none">
												<input type="button" <%=disabled%>  name="con"  id="conCheck<%=k1%>" onclick="conditionCheck(<%=k1%>)"/>
											</td>
											<td style="display:none">
												<select name="acctAssgn<%=k1%>" id="acctAssgn<%=k1%>" <%=disabled%> class="input_field_mdropdown" onchange="accountItemValidation(<%=k1%>);">
													<option  value="">Select</option>
													<% try{
															Hashtable ht= util.getAccountAssingmentList();
															ArrayList listOfIds =(ArrayList)ht.get("Ids");
															int id=0; String desc="";int accAssignId=0;
															if(pBean.getMasterAccountAssignmentTbl()!=null){
																accAssignId=pBean.getMasterAccountAssignmentTbl().getAccountAssignmentId();
															}
															for(int i1=0;i1<listOfIds.size();i1++){
																id = Integer.parseInt(listOfIds.get(i1).toString());
																desc = ht.get(id).toString();
																if(id==accAssignId){%>
																	<option value="<%=id%>"  selected> <%=desc%></option>
													<%			}else{%>
																	<option value="<%=id%>"  > <%=desc%></option>
													<% 			}
															}}catch(Exception ex){ex.printStackTrace();} %>	
												</select>	
											</td>
											<td style="display:none">
												<select name="itemCat<%=k1%>" id="itemCat<%=k1%>" class="input_field_mdropdown" onchange="accountItemValidation(<%=k1%>);">
												<option  value="">Select</option>
											<% 	try{
													Hashtable ht= util.getItemCatgList();
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													int id=0; String desc="";int itemCatId=0;
													if(pBean.getMasterItemCategoryTbl()!=null){
														itemCatId=pBean.getMasterItemCategoryTbl().getItemCategoryId();
													}
													for(int j=0;j<listOfIds.size();j++){
														id = Integer.parseInt(listOfIds.get(j).toString());
														desc = ht.get(id).toString();
													if(id==itemCatId){%>
														<option value="<%=id%>"  selected> <%=desc%></option>
											<%		}else{%>
														<option value="<%=id%>"  > <%=desc%></option>
											<% 		}
												}}catch(Exception ex){ex.printStackTrace();} %>	
												</select>
											</td> 
											<td><input type="button"  <%=disabled%> value="..." onclick="MM_openBrWindow3('materialSFS.jsp?lno=<%=k1%>','123','width=800,height=400')"/></td>
											<%	String matId="";String matDesc = "";String hsCd="";
												String prID="";
												HsnGstMappingTbl hsnGst=null;
												if(pBean.getDocumentId()!=null){
													prID=pBean.getDocumentId();
												}
												if(pBean.getMsMatServiceHeaderSpTbl()!=null){
									    			matId=pBean.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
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
												}	%>	
											
											<td>
											<% if(!prID.equals("")){%>
												<%=matId%><input type="hidden" name="matId<%=k1%>" id="matId<%=k1%>" <%=readOnly%>  class="input_field_medium" size="10"  onblur="getMaterialStoreCheck(this.value, <%=k1%>, 'matGrp<%=k1%>');getUOM(this.value, <%=k1%>, 'matGrp<%=k1%>');" value="<%=matId%>"/>
											<%}else{%>
												<input type="text" name="matId<%=k1%>" id="matId<%=k1%>" size="10"  readOnly  class="input_field_medium"  onblur="getMaterialStoreCheck(this.value, <%=k1%>, 'matGrp<%=k1%>');getUOM(this.value, <%=k1%>, 'matGrp<%=k1%>');" value="<%=matId%>"/>
												<%}%>	
											</td>
											<td>
											<% if(!prID.equals("")){%>
												<%=matDesc%><input type="hidden" name="matDesc<%=k1%>"  readOnly id="matDesc<%=k1%>" class="input_field_medium" readonly value="<%=matDesc%>"/>
												<%}else{%>
												<input type="text" name="matDesc<%=k1%>" id="matDesc<%=k1%>"  readOnly class="input_field_medium" readonly value="<%=matDesc%>"/>
												<%}%>
											</td>
											<!-- Divya -->
											<td><input type="text" size="8" maxlength="8" id="hsnCode<%=k1%>" name="hsnCode<%=k1%>"  readonly value="<%=hsCd%>" /></td>
														
											<%	int grquant = 0;
											if(!matId.equals("")){
													grquant=util.getGRQuantityByPOID(matId,pBean.getPurchaseOrderTbl().getPoId());
												}%>	
											<td><input type="text" <%=disabled%>   maxlength="10" id="quantity<%=k1%>"  name="quantity<%=k1%>" onkeypress="return isNumberKey(event)"  class="input_field_small validate[custom[amount]]"" value="<%=pBean.getQuantity()%>"  size="5" onChange="quantityCheckWithGR(this.value,'<%=grquant%>','<%=pBean.getQuantity()%>','quantity<%=k1%>');getPrice(<%=k1%>); getContractQuantity(this.value, '<%=pBean.getTransactionId()%>','<%=pBean.getDocumentId()%>', <%=k1%>)" /></td>
											<td><input type="text" maxlength="10" id="Freequantity<%=k1%>" name="Freequantity<%=k1%>" onkeypress="return isNumberKey(event)" value="<%=pBean.getFreeQuantity()%>" class="validate[custom[amount]]"  size="5"></td>
											<%	double netPrice=0.00;double amount=0.00;
															if(pBean.getPrice()!=null){
																netPrice=pBean.getPrice();
															}if(pBean.getAmount()!=null){
																amount=pBean.getAmount();
															}%>
											<%int pack=0; double totQty=0.00;
											  if(pBean.getPack()!=null){
											     pack = pBean.getPack(); 
											  } if(pBean.getTotQty()!=null){
											     totQty = pBean.getTotQty(); 
											  }
												  
											%>
											<td><input type="text" size="8" maxlength="8" id="pack<%=k1%>" name="pack<%=k1%>" value="<%=pack%>" onkeypress="return isNumberKey(event)" class="validate[custom[amount]]" onChange="getTotQty(<%=k1%>)"/></td>	
											<td><input type="text" size="8" maxlength="8" id="totQty<%=k1%>" name="totQty<%=k1%>" onkeypress="return isNumberKey(event)" readOnly value="<%=totQty%>"/></td>
											<td><input type="text" size="8" maxlength="8" <%=disabled%> id="netPrice<%=k1%>" onkeypress="return isNumberKey(event)" class="input_field_small" name="netPrice<%=k1%>"   value="<%=df.format(pBean.getPrice())%>"  /></td>
											
											<td><input type="text" size="8" maxlength="8" id="amount<%=k1%>" name="amount<%=k1%>" readonly value="<%=df.format(amount)%>" /></td>
											            <%double discamt=0.0;
														  if(pBean.getDiscountPercentage()!=null){
															  discamt = pBean.getDiscountPercentage();
														  }
														 %>
														
														 <input type="hidden" name="discountAMT<%=k1%>" onkeypress="return isNumberKey(event)"  readOnly id="discountAMT<%=k1%>"  value="<%=discamt%>"/>
														<td><input type="text" size="8" maxlength="8" id="discount<%=k1%>" onkeypress="return isNumberKey(event)" name="discount<%=k1%>" value="<%=discamt%>" onblur="getDiscount(<%=k1%>)"  /></td>
														
														
													<%--	<td>
															<select name="taxId<%=k1%>" id="taxId<%=k1%>" class="input_field_mdropdown" onChange="getTaxPercentage1(this.value,'vatPrice','subTotal',document.purchaseOrder1.amount<%=k1%>.value,<%=k1%>)">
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
														<%double discTotalamt=0.0;
														  double vatamt=0.0;
														  double vattotal=0.0;
														  double sgstAmt=0.0;
														  double cgstAmt=0.0;
														  double igstAmt=0.0;
														  double serviceGstTot=0.0;
														  int sgstVal=0;int cgstVal=0;int igstVal=0;
														  
														  if(pBean.getDiscountAmount()!=null){
															  discTotalamt = pBean.getDiscountAmount();
														  }
														  if(pBean.getVatPrice()!=null){
															  vatamt = pBean.getVatPrice();
														  }
														  if(pBean.getSubTotal()!=null){
															  vattotal = pBean.getSubTotal();
														  }
														  if(pBean.getSgstServiceAmt()!=null){
															  sgstAmt = pBean.getSgstServiceAmt();
														   }
														  if(pBean.getCgstServiceAmt()!=null){
															  cgstAmt = pBean.getCgstServiceAmt();
															  System.out.println("---------------------cgstAmt------------------------ "+pBean.getCgstServiceAmt());
														   }
														  if(pBean.getIgstServiceAmt()!=null){
															  igstAmt = pBean.getIgstServiceAmt();
														   }
														   if(pBean.getServiceSubTotal()!=null){
															  serviceGstTot = pBean.getServiceSubTotal();
														   }
														   if(pBean.getSgstTaxId()!=null && pBean.getSgstTaxId().getGstTaxId()!=null){
																sgstVal 	= 	Integer.parseInt(pBean.getSgstTaxId().getGstTaxId().toString());
															}
															if(pBean.getCgstTaxId()!=null && pBean.getCgstTaxId().getGstTaxId()!=null){
																cgstVal 	= 	Integer.parseInt(pBean.getCgstTaxId().getGstTaxId().toString());
															}
															if(pBean.getIgstTaxId()!=null && pBean.getIgstTaxId().getGstTaxId()!=null){
																igstVal 	= 	Integer.parseInt(pBean.getIgstTaxId().getGstTaxId().toString());
															}
															
															
															  //serviceGstTot = sgstAmt+cgstAmt+igstAmt;
														     %>
														<td><input type="text" size="8" maxlength="8" id="discountAmt<%=k1%>" value="<%=discTotalamt%>" onkeypress="return isNumberKey(event)"  name="discountAmt<%=k1%>"  onblur="getDiscountPercentage(<%=k1%>)" /></td>
														<input type="hidden" name="discountAMT1<%=k1%>"  readOnly id="discountAMT1<%=k1%>" onkeypress="return isNumberKey(event)"  value="<%=discTotalamt%>"/>
														<!--<td><input type="text" size="8" maxlength="8" id="vatPrice<%=k1%>" value="<%=vatamt%>" readonly name="vatPrice<%=k1%>"   /></td>
														<td><input type="text" size="8" maxlength="8" id="subTotal<%=k1%>" name="subTotal<%=k1%>"  readonly value="<%=vattotal%>" /></td>-->
														<!-- varshini -->
														<%--<td>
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
														<%double servicevat=0.0;
														  double serPer=0.0;
														  if(pBean.getServiceVatPrice()!= null){
															 servicevat	=	pBean.getServiceVatPrice(); 
														  }
														   if(pBean.getServiceSubTotal()!= null){
															 serPer	=	pBean.getServiceSubTotal(); 
														  }
														%>
														<td><input type="text" size="8" maxlength="8" id="serviceVatPrice<%=k1%>" name="serviceVatPrice<%=k1%>"  readonly value="<%=servicevat%>" /></td>
														<td><input type="text" size="8" maxlength="8" id="serviceSubTotal<%=k1%>" name="serviceSubTotal<%=k1%>"  readonly value="<%=serPer%>"  /></td>--%>
														<!-- end of varshini -->
											<!-- Divya -->
											
											<td>
												<select name="cgstId<%=k1%>" id="cgstId<%=k1%>" class="input_field_mdropdown" onChange="getGstPercentage(document.getElementById('amount<%=k1%>').value,<%=k1%>)">
												<option value="">Select</option>
											<% 	try{
													Hashtable ht= util.getGstTaxList("CGST");
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													int id=0; double desc=0.00;int serviceCatId=0;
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
											<td><input type="text" size="8" maxlength="8" id="cgstAmt<%=k1%>" name="cgstAmt<%=k1%>" readonly value="<%=cgstAmt%>" /></td>
											<td>
												<select name="sgstId<%=k1%>" id="sgstId<%=k1%>" class="input_field_mdropdown" onChange="getGstPercentage(document.getElementById('amount<%=k1%>').value,<%=k1%>)">
												<option value="">Select</option>
											<% 	try{
													Hashtable ht= util.getGstTaxList("SGST");
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													int id=0; double desc=0.00;int serviceCatId=0;
													System.out.println("-----------------------sgst---------------------- "+sgstVal);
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
											<td><input type="text" size="8" maxlength="8" id="sgstAmt<%=k1%>" name="sgstAmt<%=k1%>" readonly value="<%=sgstAmt%>" /></td>
											<td>
												<select name="igstId<%=k1%>" id="igstId<%=k1%>" class="input_field_mdropdown" onChange="getGstPercentage(document.getElementById('amount<%=k1%>').value,<%=k1%>)">
												<option value="">Select</option>
											<% 	try{
													Hashtable ht= util.getGstTaxList("IGST");
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													int id=0; double desc=0.00;int serviceCatId=0;
													System.out.println("------------------igst--------------------------- "+igstVal);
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
											<td><input type="text" size="8" maxlength="8" id="igstAmt<%=k1%>" name="igstAmt<%=k1%>" readonly value="<%=igstAmt%>" /></td>
											<td><input type="text" size="8" maxlength="8" id="serviceGstTot<%=k1%>" name="serviceGstTot<%=k1%>" readonly value="<%=serviceGstTot%>" /></td>
											<!-- Divya end-->
											<td><input type="text" id="delDate<%=k1%>" name="delDate<%=k1%>" <%=disabled%> maxlength="10" size="10" class="input_field_small" value="<%=sdf.format(pBean.getDeliveryDate())%>" readonly /></td>
											<td><input type="text" id="cancelReason<%=k1%>" name="cancelReason<%=k1%>"  onBlur="checkCharacterForField<%=k1%>" class="input_field_medium validate[optional,maxSize[45]]" maxlength="30"/></td>
											<td>
											<%if(pBean.getMasterUomTbl()!=null && pBean.getMasterUomTbl().getUomId()!=null){%>
												<input type="hidden" name="unitOfMeas<%=k1%>" id="unitOfMeas<%=k1%>"  value="<%=pBean.getMasterUomTbl().getUomId()%>" />
											<%}else{%>
												<input type="hidden" name="unitOfMeas<%=k1%>" id="unitOfMeas<%=k1%>"  value="" />
										  <%	}%>
										 <% if(pBean.getMasterUomTbl()!=null && pBean.getMasterUomTbl().getUomDesc()!=null){%>
											<input type="text" name="uomDesc<%=k1%>" id="uomDesc<%=k1%>" readonly size="5" class="input_field_small" value="<%=pBean.getMasterUomTbl().getUomDesc()%>" />
										<% }else{%>
											<input type="text" name="uomDesc<%=k1%>" id="uomDesc<%=k1%>" readonly size="5" class="input_field_small" value="" />
										<%}%>
											</td>
											<td>
												<select name="matGrp<%=k1%>" id="matGrp<%=k1%>" <%=disabled%> class="input_field_mdropdown">
											<% 	try{
													//Hashtable ht= util.getServiceMaterialGroupList();
													Hashtable ht= util.getMasterServiceMaterialGroupList();
													ArrayList listOfIds =(ArrayList)ht.get("Ids");
													int id=0; String desc="";
													long serMatGrp=0;
													if(pBean.getMasterMaterialGroupSpTbl()!=null){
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
												<select id="location<%=k1%>" name="location<%=k1%>" <%=disabled%> class="input_field_mdropdown" onchange="getServiceWithLocation(this.value,'location',<%=k1%>,document.getElementById('purUnit').value);">	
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
												<select name="store<%=k1%>"  id="store<%=k1%>" <%=disabled%> class="input_field_mdropdown" onchange="getStoreCheck(document.getElementById('matId<%=k1%>').value, <%=k1%>, 'matGrp<%=k1%>');policyDisable(document.getElementById('matId<%=k1%>').value, <%=k1%>, 'matGrp<%=k1%>');" >	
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
											</td>
											<td><%=pBean.getTransactionId()%>&nbsp;<%=prID%> </td>
											<input name="tablen" type="hidden" value="<%=k1%>"/>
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
												
									<%  		k1=k1+1; 	
									}%>
										<input name="tablen" type="hidden" id="tablen" value="<%=al.size()%>"/>
								<% 		}else{%>
										<tr>
											<td colspan="5">No Match Found</td>
										</tr>
								<%		}%>  
									</table>
								</div>
							</td>
						</tr>
					<%		}%>  	 
			
					<%	if(al!=null){%>
							<tr id="termsAndConditionsRow" >
								
								<td>
									<table align="right">
											<tr>										
												<td width="40%"></td>
												<td width="48%"></td>
												<td width="5%">
													Grand Total
												</td>
												<td width="5%">
													<input type="text" id="grandTot" name="grandTot" value="<%=pbean.getGrandTotal()%>" readonly />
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
													<input type="text" id="disTot" name="disTot" value="<%=pbean.getDisAmt()%>" readonly />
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
													<input type="text" id="totAfterDisc" name="totAfterDisc" value="<%=pbean.getTotalAmount()%>" readonly />
												</td>
												<td width="2%"></td>										
											</tr>
											
											<%-- <tr>										
												<td width="10%"></td>
												<td width="10%"></td>
												<td>
													 Vat Amt
												</td>
												<%double vatTot=0.00;
												  if(pbean.getVatAmount()!=null){
													  vatTot = pbean.getVatAmount();
												  }%>
												<td>
													<input type="text" id="vatTot" name="vatTot" value="<%=pbean.getVatAmount()%>" readonly />
												</td>
												<td width="2%"></td>
											</tr>
											<tr>										
												<td width="10%"></td>
												<td width="10%"></td>
												<td>
													Service Amt
												</td>
												<%double serTot=0.00;
												  if(pbean.getServiceAmount()!=null){
													  serTot = pbean.getServiceAmount();
												  }%>
												<td>
													<input type="text" id="serviceTot" name="serviceTot" value="<%=serTot%>" readonly />
												</td>
												<td width="2%"></td>
											</tr> --%>
											<!-- -->
											
											<tr>										
												<td width="10%"></td>
												<td width="10%"></td>
												<td>
													 CGST Amt
												</td>
												<%double cgstTot=0.00;
												  if(pbean.getCgSTAmt()!=null){
													  cgstTot = pbean.getCgSTAmt();
												  }%>
												<td>
													<input type="text" id="cgstTot" name="cgstTot" value="<%=cgstTot %>" readonly />
												</td>
												<td width="2%"></td>
											</tr>
											<tr>										
												<td width="10%"></td>
												<td width="10%"></td>
												<td>
													 SGST Amt
												</td>
												<%double sgstTot=0.00;
												  if(pbean.getSgSTAmt()!=null){
													  sgstTot = pbean.getSgSTAmt();
												  }%>
												<td>
													<input type="text" id="sgstTot" name="sgstTot" value="<%=sgstTot%>" readonly />
												</td>
												<td width="2%"></td>
											</tr>
											<tr>										
												<td width="10%"></td>
												<td width="10%"></td>
												<td>
													 IGST Amt
												</td>
												<%double igstTot=0.00;
												  if(pbean.getIgSTAmt()!=null){
													  igstTot = pbean.getIgSTAmt();
												  }%>
												<td>
													<input type="text" id="igstTot" name="igstTot" value="<%=igstTot %>" readonly />
												</td>
												<td width="2%"></td>
											</tr>
											<tr>										
												<td width="10%"></td>
												<td width="10%"></td>
												<td>Handling Charges</td>
												<td>
													<input type="text" id="handlingCharges" name="handlingCharges" value="<%=pbean.getHandlingCharges()%>" class="validate[custom[number]]" onChange="getHandChar()" />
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
													<input type="text" id="others" name="others" value="<%=pbean.getOtherCharges()%>" class="validate[custom[number]]" onChange="getOthers()"/>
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
													<input type="text" id="totAmt" name="totAmt" value="<%=pbean.getAmount()%>" readonly />
												</td>
												<td width="2%"></td>
											</tr>
										</table>
									</td>
									<td colspan="2">
									<table width="100%">
										<tr  rowspan="4" align="left"> <b> Terms & Conditions </b> 
									<%	if(pbean.getTermsAndConditions()!=null){%>
											<textarea  rows="6" cols="6" style="width: 626px; height: 245px; text-align: left;" id="termsConditions"  name="termsConditions" class="input_field_medium validate[optional,maxSize[4000]]"  value="" ><%=pbean.getTermsAndConditions() %></textarea>
									<%	}else{%>
											<textarea  rows="6" cols="6" style="width: 626px; height: 245px; text-align: left;" id="termsConditions"  name="termsConditions" class="input_field_medium validate[optional,maxSize[4000]]"  value="" ></textarea>
									<%	}%>	
									    </tr>	
									</table>
								</td>
							</tr>
					<%	}%>
						<tr>
							<td colspan="5">
								<div style="position:absolute;left:1px;width:90%;">
									<span style="width:100%;position:absolute;border:solid 0px red;top:30px;left:2px;">
										<span id="tab_body1"  style="display:none;">
						<% 				ArrayList poCondList=new ArrayList();
										ArrayList poCondList1=new ArrayList();
										if(request.getAttribute("poCondList")!=null){
											poCondList=(ArrayList)request.getAttribute("poCondList");
											poCondList1=(ArrayList)request.getAttribute("poCondList");
										}
										int condLine=1;
										double tot=0.0;
										int condLineCheck=-1;
										if(poCondList!=null){
											Iterator poCondListIterator=poCondList.iterator();
											while(poCondListIterator.hasNext()){
												tot=0;	
												PoitemConditionTbl poCondVO=(PoitemConditionTbl)poCondListIterator.next();
												if(condLineCheck!=poCondVO.getLineItemNo()){
													condLineCheck=poCondVO.getLineItemNo();
													tot=tot+poCondVO.getAmount();%>
											<input type="hidden" name="lineItemCond<%=condLine%>" value="<%=poCondVO.getLineItemNo()%>" />
											<span id="conditionTab<%=condLine%>"  class="tab_body" style="display:none;">
												<table width="100%" border="0">
													<tr>
														<th align="left" colspan="2"> Condition for Line Item &nbsp;<%=condLine%>
														</th>
													</tr>
													<tr align="center">
														<td>Qty
															<input type="text" id="quantityID<%=condLine%>"  size="8" readonly name="quantityID<%=condLine%>" value="<%=poCondVO.getQuantity()%>" />
															&nbsp;&nbsp; x &nbsp;&nbsp; Price &nbsp; 
															<input type="text" id="condAmount<%=condLine%>" name="condAmount<%=condLine%>" size="8" readonly  value="<%=tot%>"/>
															&nbsp;&nbsp; = &nbsp;&nbsp; Net Amount 
															<input class="hidden" id="condNetAmount<%=condLine%>"  size="8" name="condNetAmount<%=condLine%>" readonly value="<%= (tot*poCondVO.getQuantity())%>"/>&nbsp;INR/-
														</td>
													</tr>
													<tr>
														<th align="left">Pricing Elements</th>
													</tr>
												</table>
												<table border="0" id="condItemTable<%=condLine%>" name="condItemTable<%=condLine%>">
													<tbody class="odd">
														<tr class="hder">
															<th width="9%" id=th2>SNO </th>
															<th width="14%" id=th3>ConditionType</th>
															<th width="14%" id=th5>Amount</th>
															<th width="14%" id=th6>ConditionValue </th>
															<th width="12%" id=th7>Curr</th>
														</tr>
											  <% 		int innerLine=1;
														Iterator poCondListIterator1=poCondList1.iterator();
														while(poCondListIterator1.hasNext()){	
															PoitemConditionTbl poCondVO1=(PoitemConditionTbl)poCondListIterator1.next();
															if(poCondVO.getLineItemNo()==poCondVO1.getLineItemNo()){%>
														<input type="hidden" name="conditionID<%=condLine%><%=innerLine%>" value="<%= poCondVO1.getPoitemConditionId()%>" />
														<tr >
															<TD><%=innerLine%></TD>
															<td>
																<select name="condType<%=condLine%><%=innerLine%>" id="condType<%=condLine%><%=innerLine%>">
												<% 				try{
																	Hashtable ht= util.getConditionTypePurchaseList();
																	ArrayList listOfIds =(ArrayList)ht.get("Ids");
																	int id=0; String desc="";int conId=0;
																	if(poCondVO1.getMasterConditionTypesTbl()!=null){
																		conId=poCondVO1.getMasterConditionTypesTbl().getConditionTypesId();
																	}
																	for(int i=0;i<listOfIds.size();i++){
																		id = Integer.parseInt(listOfIds.get(i).toString());
																		desc = ht.get(id).toString(); 
																	if(id==conId)	{%>
																		<option selected value="<%=id%>"><%=desc%></option>
																	<%}else{%>
																		<option value="<%=id%>"><%=desc%></option>
												<%					}}}catch (Exception e){} %>
															  
																</select>
															</td>
															<TD><input type="text" id="condTypeAmount<%=condLine%><%=innerLine%>" name="condTypeAmount<%=condLine%><%=innerLine%>" size="11" value="<%=poCondVO1.getAmount()%>" onblur="calculation(<%=condLine%>,<%=innerLine%>)" /></TD>
															<TD><input type="text" id="condTypeValue<%=condLine%><%=innerLine%>"   size="8" name="condTypeValue<%=condLine%><%=innerLine%>" value="<%=poCondVO1.getConditionValue()%>"/></TD>
															<TD><input type="text" id="curr1" name="curr1" readonly value="INR/-" size="6" /></TD>
														</tr>
	
													<%innerLine++;
															}
														}%>
														<input type="hidden" name="conditionTableLength<%=condLine%>" value="<%=innerLine%>" id="conditionTableLength<%=condLine%>"  />
													</tbody>
												</table>
												<table  width="100%" border="0">
													<tr>
														<td colspan="2" align="right"><input id="btnAdd10" type="button" onClick="conditionTable(<%=condLine%>,<%=innerLine%>);" value="Add" /></td>
													</tr>
													<tr>
														<th>  Net Price :   		<input type="text" id="condNetPrice<%=condLine%>" name="condNetPrice<%=condLine%>" readonly size="8"  value="<%=tot%>"/> </th>
														<th>    Effective Price :    <input type="text" id="condEffPrice<%=condLine%>" name="condEffPrice<%=condLine%>" readonly size="8" id="condEffPrice<%=condLine%>" value="0"/></th>
													</tr>
											<%	condLine++;%>	
												</table>
											</span>
										<%		}
											}
										}%>
										</span>
										<span id="tab_body2"  style="display:none;">
									<% 	ArrayList poAccountList=new ArrayList();
										if(request.getAttribute("poAccountList")!=null){
											poAccountList=(ArrayList)request.getAttribute("poAccountList");
											
										}
										int lineNo=1;
										if(poAccountList!=null){
											Iterator poAccountListIterator=poAccountList.iterator();
											while(poAccountListIterator.hasNext()){	
												PoitemAccountAssignmentTbl poAcctVO=(PoitemAccountAssignmentTbl)poAccountListIterator.next();%>
											<span id="conditionAccountTab<%=lineNo%>" class="tab_body" style="display:none;">
												<input type="hidden" name="lineItemAccount<%=lineNo%>" value="<%=poAcctVO.getPoLine()%>" />
									<%			if(poAcctVO.getPoLine()!=poAcctVO.getLineItemNo()){	%>
												<input type="hidden" name="accountAssgnID<%=lineNo%>" value="0" />
												<table rel="credit" width="100%">
													<tr>
														<th align="left" colspan="2"> Condition for Line Item &nbsp;<%=lineNo%>
														</th>
													</tr>
													<tr >
														<td align=right>G/L Account </td>
														<td>
															<select id="glAccount<%=lineNo%>" name="glAccount<%=lineNo%>">
																<option value="0">Select...</option>
														<% 	try{
																Hashtable ht= util.getGlAccountList();
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; String desc="";
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();%>
																	<option value="<%=id%>"> <%=desc%></option>
														<% 			} }catch(Exception ex){ex.printStackTrace();} %>
															</select>   
														</td>
													</tr>
												</table>
												<span id="costCenterTab<%=lineNo%>" style="display:none">	
													<table width="100%">
														<tr >
															<td align=right>Cost Center	</td>
															<td>
																<select id="costID<%=lineNo%>" name="costID<%=lineNo%>">
																	<option value="0">Select...</option>
														<% 	try{
																Hashtable ht= util.getCostCenterList();
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; String desc="";
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();%>
																		<option value="<%=id%>"> <%=desc%></option>
														<% 			} }catch(Exception ex){ex.printStackTrace();} %>
																</select>
															</td>
														</tr>
														<tr class="odd">
															<td align="right">CO Area</td>
															<td><input type="text" id="coarea<%=lineNo%>" name="coarea<%=lineNo%>" size="15" value="" maxlength="15"/>    </td>
														</tr>
													</table>
												</span>
												<span id="accountAssetTab<%=lineNo%>" style="display:none">		
													<table width="100%">
														<tr class="odd">
															<td align="right">Quantity</td>
															<td><input type="text" id="assetQuantity<%=lineNo%>" name="assetQuantity<%=lineNo%>" size="8" maxlength="8" value="0"/>    </td>
														</tr>
													</table>
												</span>
												<span id="costExternalTab<%=lineNo%>" style="display:none">	
													<table  width="100%" rel="credit1" id="combo" name="combo" border="1">
														<tr class="hder">
															<th>S.No. </th>
															<th>Short Text</th>
															<th>Quantity</th>
															<th>UOM</th>
															<th>Gross Price</th>
															<th>Currency</th>
														</tr>
														<tr >
															<td>1</td>
															<td>
																<select id="txtRow1<%=lineNo%>" name="txtRow1<%=lineNo%>">
																	<option value="0">Select...</option>
														<% 	try{
																Hashtable ht= util.getServiceMaterialForExternal();
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; String desc="";
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();%>
																	<option value="<%=id%>"> <%=desc%></option>
														<% 			} }catch(Exception ex){ex.printStackTrace();} %>
																</select>
															</td>
															<td><input type="text" id="costExtSerQuantity<%=lineNo%>" name="costExtSerQuantity<%=lineNo%>" size="8" maxlength="8" value="0" /></td>
															<td>
																<select id="uuom<%=lineNo%>" name="uuom<%=lineNo%>">
																	<option value="0">Select</option>
														<% 	try{
																Hashtable ht= util.getUOMList();
																ArrayList listOfIds =(ArrayList)ht.get("Ids");
																int id=0; String desc="";
																for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();	%>
																		<option value="<%=id%>"><%=desc%></option>
																	<%}}catch(Exception e){e.printStackTrace();}%>
																</select>             
															</td>
															<td><input type="text" id="grossPrice<%=lineNo%>" name="grossPrice<%=lineNo%>" size="8" value="0" maxlength="8" /></td> 
															<td><input type="text" id="" name="" size="3" readonly value="INR/-"/></td> 
												  
														</tr>
													</table>
												</span>
										<%		}else{
													int quantity=0;
													double price=0.00;
													if(poAcctVO.getQuantity()!=null){
														quantity=poAcctVO.getQuantity();
													}
													if(poAcctVO.getGrossPrice()!=null){
														price=poAcctVO.getGrossPrice();
													}%>
												<input type="hidden" name="accountAssgnID<%=lineNo%>" value="<%= poAcctVO.getPoitemAccountAssignmentId()%>" />
												<table rel="credit" width="100%">
													<tr >
														<td align=right>G/L Account </td>
														<td>
															<select id="glAccount<%=lineNo%>" name="glAccount<%=lineNo%>">
																<option value="">Select...</option>
														<% 		try{
																	Hashtable ht= util.getGlAccountList();
																	ArrayList listOfIds =(ArrayList)ht.get("Ids");
																	int id=0; String desc="";long gId=0;
																	if(poAcctVO.getMasterGlAccountTbl()!=null){
																		gId=poAcctVO.getMasterGlAccountTbl().getGlAccountId();
																	}
																	for(int i=0;i<listOfIds.size();i++){
																		id = Integer.parseInt(listOfIds.get(i).toString());
																		desc = ht.get(id).toString();
																		if(id==gId){%>
																			<option selected value="<%=id%>"> <%=desc%></option>
																		<%}else{%>
																			<option value="<%=id%>"> <%=desc%></option>
														<%				}
																	} }catch(Exception ex){ex.printStackTrace();} %>
															</select>       
														</td>
													</tr>
												</table>
												<span id="costCenterTab<%=lineNo%>" style="display:none">	
													<table width="100%">
														<tr >
															<td align=right>Cost Center</td>
															<td>
																<select id="costID<%=lineNo%>" name="costID<%=lineNo%>">
																	<option value="">Select...</option>
														<% 			try{
																		Hashtable ht= util.getCostCenterList();
																		ArrayList listOfIds =(ArrayList)ht.get("Ids");
																		int id=0; String desc="";int coId=0;
																		if(poAcctVO.getMasterCostCenterTbl()!=null){
																			coId=poAcctVO.getMasterCostCenterTbl().getCostCenterId();
																		}
																		for(int i=0;i<listOfIds.size();i++){
																			id = Integer.parseInt(listOfIds.get(i).toString());
																			desc = ht.get(id).toString();
																			if(id==coId){%>
																				<option selected value="<%=id%>"> <%=desc%></option>
														<%					}else{%>
																				<option value="<%=id%>"> <%=desc%></option>
														<%					}
																	} }catch(Exception ex){ex.printStackTrace();} %>
																</select> 
															</td>
														</tr>
														<tr   style="display:none">
															<td align="right">CO Area</td>
															<td><input type="text" id="coarea<%=lineNo%>" name="coarea<%=lineNo%>" size="15" value="<%=poAcctVO.getCoArea()%>" maxlength="15"/>    </td>
															</tr></table>
												</span>
												<span id="accountAssetTab<%=lineNo%>" style="display:none">		
													<table width="100%">
														<tr class="odd">
															<td align="right">Quantity</td>
															<td><input type="text" id="assetQuantity<%=lineNo%>" value="<%=quantity%>" name="assetQuantity<%=lineNo%>" size="8" maxlength="8" />    </td>
														</tr>
													</table>
												</span>
												<span id="costExternalTab<%=lineNo%>" style="display:none">	
													<table  width="100%" rel="credit1" id="combo" name="combo" border="1">
														<tr class="hder">
															<th>S.No. </th>
															<th>Short Text</th>
															<th>Quantity</th>
															<th>UOM</th>
															<th>Gross Price</th>
															<th>Currency</th>
														</tr>
														<tr >
															<td>1</td>
															<td> 
																<select id="txtRow1<%=lineNo%>" name="txtRow1<%=lineNo%>"  onchange="getExternalServiceUOM(this.value, 1<%=lineNo%>)">
																	<option value="">Select...</option>
														<% 			try{
																		Hashtable ht= util.getServiceMaterialForExternal();
																		ArrayList listOfIds =(ArrayList)ht.get("Ids");
																		String id =""; String desc="";String matId="";
																		if(poAcctVO.getMsMatServiceHeaderSpTbl()!=null){
																			matId=poAcctVO.getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
																		}
																		for(int i=0;i<listOfIds.size();i++){
																			id = listOfIds.get(i).toString();
																			desc = ht.get(id).toString();
																			if(id.equals(matId)){%>
																				<option selected value="<%=id%>"> <%=desc%></option>
														<%				}	else{%>
																				<option value="<%=id%>"> <%=desc%></option>
														<%				}
																	} }catch(Exception ex){ex.printStackTrace();} %>
																</select> 
															</td>
															<td><input type="text" id="costExtSerQuantity<%=lineNo%>" name="costExtSerQuantity<%=lineNo%>" size="8" maxlength="8" value="<%= quantity%>" /></td>
															<td>
																<select id="uuom<%=lineNo%>" name="uuom<%=lineNo%>">
																	<option value="">Select</option>
														<% 			try{
																		Hashtable ht= util.getUOMList();
																		ArrayList listOfIds =(ArrayList)ht.get("Ids");
																		int id=0; String desc="";int uId=0;
																		if(poAcctVO.getMasterUomTbl()!=null){
																			uId=poAcctVO.getMasterUomTbl().getUomId();
																		}
																		for(int i=0;i<listOfIds.size();i++){
																			id = Integer.parseInt(listOfIds.get(i).toString());
																			desc = ht.get(id).toString();	
																			if(id==uId){%>
																				<option selected value="<%=id%>"> <%=desc%></option>
														<%					}else{%>
																				<option value="<%=id%>"> <%=desc%></option>
														<%					}
																	} }catch(Exception ex){ex.printStackTrace();} %>
																</select>           
															</td>
															<td><input type="text" id="grossPrice<%=lineNo%>" name="grossPrice<%=lineNo%>" size="8" maxlength="8"  value="<%= price%>"/></td> 
															<td><input type="text" id="" name="" size="3" readonly value="INR/-"/></td> 
														</tr>
													</table>
												</span>
										<%		}
											lineNo++;%>
											</span>
										<%	}
										}%>
										
										</span>
										<span id="tab_head1" class='tab_head' style="left:10px;display:none;" onclick="tabClick(this.id);">Conditions</span>
										<span id="tab_head2" class='tab_head' style="left:120px;display:none;" onclick="tabClick(this.id);">AccountAssignment</span></span></div>
									</span>
								</div>			
							</td>
						</tr>
												
					</table>
					<table align="right" >
						<%if(request.getAttribute("abc")!=null){%>
						<tr>	  
							<th align="right">
								<input type="hidden" id="tempId" name="tempId" value="<%=pbean.getPoId()%>"/>
								<input id="btnAdd1" type="button" onClick="addRowToPTable();" value="AddRow" style="display:none"/>
								<input name="add3" type="submit" id="add3" value="Update" class="addPointerEvents" onclick="return mandatory()">
								<input type="submit" value="Print" name="print" id="print" onClick="setValue('printPO')">
								<input type="submit" value="Reset" name="reset" id="reset" onClick="setValue('reset')" style="display:none">
								<input type="button" value="View History" onClick="viewHistory()" style="display:none">
							</th>
						</tr>
						<%}%>
					</table>
					<input type="hidden" name="dispatch" id="dispatch"  />
					<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
					<input type="hidden" name="tablelength" id="tablelength" value="" />
				</form>
			</div>
		</div>
	</body>
</html>