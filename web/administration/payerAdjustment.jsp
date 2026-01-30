<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.*"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="com.cgsl.neura.bean.*"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.text.DecimalFormat"%>
<% DecimalFormat df = new DecimalFormat("#0.00"); %>

<% Utility util = Utility.getInstance(); 
double patConAmt=0.00;
double tpaCont1=0.00;

%>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.PatientPaymentApportionmentTbl" scope="page" />
<jsp:useBean id="form2" class="com.cgsl.neura.bean.PatientPaymentApportionmentTbl" scope="page" />
<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
%>		
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
		</style>
		<script>
		<%
		if(request.getAttribute("creditReceiptId")!= null && !request.getAttribute("creditReceiptId").equals("")){
			String recId	=	request.getAttribute("creditReceiptId").toString();%>
			printFile('<%=recId%>');
		<% } %>
		
		function printFile(receiptId){
			wind = window.open("Prints/OPCreditPayment"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
			wind.window.focus();
		}
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchIpdAndOpdOpenEpisode",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
					},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
						$(" #episodeId ").val( ui.item.episode );
						document.getElementById("episodeId").readOnly=true;
						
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
						this.value = previousValue
					} else {
						previousValue = this.value;
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+ "-" +item.episode+ "</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function resetPatientValues(){
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("episodeId").value='';
				document.getElementById("episodeId").readOnly=false;
			}
			
			function mandatory() {
				var patientId=document.getElementById("patientId").value;
				if(patientId==""){
					alert("Please select the  PatientId:");
					document.getElementById("patientId").focus();
					return false;
				}else								
					return true;
			}			
			function viewHistory(){
				var value=document.getElementById('patientId').value;
				window.open('changeHistory.jsp?name=Patient Id&id='+value+'&tableName=patient_payment_apportionment_tbl','127','width=500,height=300')
			}
			function calculation(colId){
				var tot=0;
				var tot1=0;
				var tot2=0;
				var tot3=0;
				var tbl=document.getElementById('tblSample');
				var lastrow=tbl.rows.length;
				var tbl=document.getElementById('tblSample1');
				var mlastRow=document.getElementById('tblSample1').rows.length;
				if(mlastRow==1){
					for(var j=1;j<=mlastRow;j++){
						var amt=document.getElementById('payer1CapAmount'+j).value;	 
						for(var i=1;i<lastrow;i++){
							var payer1amt=document.getElementById('payer1Amount'+i).value;
							if(colId=='p1'){
								if(payer1amt!=0){	
									if(parseFloat(payer1amt)<=parseFloat(amt)){
										document.getElementById('patient'+i).value= document.getElementById('mul'+i).value-document.getElementById('payer1Amount'+i).value;
										document.getElementById('payer2Amount'+i).value=0;
										document.getElementById('minPrice1'+i).value=(amt -document.getElementById('payer1Amount'+i).value);
										amt =document.getElementById('minPrice1'+i).value;
										tot1=document.getElementById('payer1Amount'+i).value;
										tot=parseFloat(tot)+parseFloat(tot1);
										document.getElementById('totPayer1').value=tot;
									}else{
										alert("please check the amount");
									}
								}
							}
						}
					}
				}
				if(mlastRow>1){
					for(var j=1;j<=mlastRow;j++){
						var amt=document.getElementById('payer1CapAmount'+j).value;	 
						var amt1=document.getElementById('payer1CapAmount'+(j+1)).value;
						for(var i=1;i<lastrow;i++){
							var payer1amt=document.getElementById('payer1Amount'+i).value;
							var mul=document.getElementById('mul'+i).value;
							var patient=document.getElementById('patient'+i).value;
							if(colId=='p1') {
								if(payer1amt!=0){	
									if(parseFloat(payer1amt)<=parseFloat(amt)){
										document.getElementById('patient'+i).value= document.getElementById('mul'+i).value-document.getElementById('payer1Amount'+i).value;
										document.getElementById('payer2Amount'+i).value=0;
										document.getElementById('minPrice1'+i).value=(amt -document.getElementById('payer1Amount'+i).value);
										amt =document.getElementById('minPrice1'+i).value;
										tot1=document.getElementById('payer1Amount'+i).value;
										tot=parseFloat(tot)+parseFloat(tot1);
										document.getElementById('totPayer1').value=tot;
										if(patient!=0){
											document.getElementById('payer1Amount'+i).value=0;	
											document.getElementById('payer2Amount'+i).value=0;	
										}
									}else{
										alert("please check the amount");
									}
								}
							}
							var payer2amt=document.getElementById('payer2Amount'+i).value;
							if(colId=='p1'){
								if(payer2amt!=0){
									if(parseFloat(payer2amt)<=parseFloat(amt1)){
										document.getElementById('patient'+i).value= document.getElementById('mul'+i).value-document.getElementById('payer2Amount'+i).value;
										document.getElementById('minPrice1'+i).value=(amt1-document.getElementById('payer2Amount'+i).value);
										amt1=document.getElementById('minPrice1'+i).value;
										document.getElementById('payer1Amount'+i).value=0;
										tot2=document.getElementById('payer2Amount'+i).value;
										tot3=parseFloat(tot3)+parseFloat(tot2);
										document.getElementById('totPayer2').value=tot3;
									}else{
										alert("please check the amount");
									}
								}
							}
						}
					}
				}
			}
			function ApportionmentCalculation(iter,focusvar,sergroup){
				var serPrice = 0;
				var payer1Amt = 0;
				var payer2Amt = 0;
				var payer3Amt = 0;
				var patAmt = 0;
				var p1flag = true;
				var p2flag = true;
				var p3flag = true;
				var p4flag = true;
				var patAmt = true;
				var capAmt = 0;
				var capsize = 0;
				var orderqty = 0;
				var tempPayer = 0;
				var tempPayer2 = 0;
				var tempPayer3 = 0;
				var calFlag = false;
				var calFlag2 = false;
				var calFlag3 = false;
				var qtyVal2 = 0;
				var qtyVal3 = 0;
				var patAmt = 0;
				var discAmt=0;
				capsize = document.getElementById('caphide').value;
				capAmt = new Array(3);
				for(var j = 1;j<=3 ;j++){
					if(document.getElementById('payer1CapAmount'+j)!=null){
						capAmt[j-1]=document.getElementById('payer1CapAmount'+j).value;
					}
				}
				var size =  document.getElementById('TotalRows').value; 
				serPrice = parseFloat(document.getElementById('servicePrice'+iter).value);
				payer1Amt= document.getElementById('payer1Amount'+iter).value;
				payer2Amt= document.getElementById('payer2Amount'+iter).value;
				payer3Amt= document.getElementById('payer3Amount'+iter).value;
				patAmt = document.getElementById('patient'+iter).value;
				discAmt=document.getElementById('minPrice'+iter).value;
				var qtyVal = 0;
				for(var k = 1; k<= size; k++){
					if(document.getElementById('qty'+k)!=null){
						orderqty = document.getElementById('qty'+k).value;	 
					}
					if(focusvar=="focus1"){
						if(document.getElementById('payer1Amount'+k)!=null){
							tempPayer = document.getElementById('payer1Amount'+k).value;
							qtyVal = parseFloat(qtyVal)+(orderqty * tempPayer);
						}
					}
					if(focusvar=="focus2"){
						if(document.getElementById('payer2Amount'+k)!=null){
							tempPayer2 = document.getElementById('payer2Amount'+k).value;
							qtyVal2 =parseFloat(qtyVal2)+(orderqty*tempPayer2);
						}
					}
					if(focusvar=="focus3"){
						if(document.getElementById('payer3Amount'+k)!=null){
							tempPayer3 = document.getElementById('payer3Amount'+k).value;
							qtyVal3 =parseFloat(qtyVal3)+(orderqty*tempPayer3);
						}
					}
				}
				for(var l = 0;l<capAmt.length; l++){
					if(focusvar=="focus1"){
						if(qtyVal<=capAmt[0]){
							calFlag = true;
						}
					}
					if(focusvar=="focus2"){
						if(qtyVal2<=capAmt[1]){
							calFlag = true;
						}
					}
					if(focusvar=="focus3"){
						if(qtyVal3<=capAmt[2]){
							calFlag = true;
						}
					} 
					if(focusvar=="patient"){
						calFlag = true;
					}
					if(focusvar=="focus0"){
						calFlag = true;
					} 
				}
				if(payer1Amt==0 ){
					p1flag = false;
				}
				if(payer2Amt==0){
					p2flag = false;
				}
				if(payer3Amt==0){ 
					p3flag = false;	  
				}
				if(patAmt==0){ 
					p4flag = false;	  
				}
				if(calFlag){
					if(sergroup=='PHARMACY'){
						if(focusvar=="focus1" ){
							if(payer1Amt<serPrice ){
								alert(" The price sharing is not allowed for pharmacy ");
								document.getElementById('payer1Amount'+iter).value=serPrice;
							}else{	
								document.getElementById('payer1Amount'+iter).value=serPrice;
								document.getElementById('patient'+iter).value=0;
								document.getElementById('payer2Amount'+iter).value=0;
								document.getElementById('payer3Amount'+iter).value=0;
								patAmt = false;
							}
						}
						if(focusvar=="focus2"  ){
							if(payer2Amt<serPrice){
								alert(" The price sharing is not allowed for pharmacy ");
							}else{
								document.getElementById('payer2Amount'+iter).value=serPrice;
								document.getElementById('patient'+iter).value=0;
								document.getElementById('payer1Amount'+iter).value=0;
								document.getElementById('payer3Amount'+iter).value=0;
								patAmt = false;
							}
						}
						if(focusvar=="focus3"){
							if(payer3Amt<serPrice ){
								alert(" The price sharing is not allowed for pharmacy ");
							}else{
								document.getElementById('payer3Amount'+iter).value=serPrice;
								document.getElementById('patient'+iter).value=0;
								document.getElementById('payer2Amount'+iter).value=0;
								document.getElementById('payer1Amount'+iter).value=0;
								patAmt = false;
							}
						}
						if(focusvar=="patient"){
							if(patAmt<serPrice){
								alert(" The price sharing is not allowed for pharmacy ");
								document.getElementById('patient'+iter).value=0;
							}else{
								document.getElementById('payer3Amount'+iter).value=0;
								document.getElementById('patient'+iter).value=serPrice;
								document.getElementById('payer2Amount'+iter).value=0;
								document.getElementById('payer1Amount'+iter).value=0;
							}
						}
					}else{
						if(p1flag || p2flag || p3flag || p4flag){
							if(focusvar=="focus0"){
								if(parseFloat(patAmt)<parseFloat(discAmt)){
									alert("Patient contribution should be equal or greater than discount amount");
									document.getElementById('payer1Amount'+iter).value=0.0;
									document.getElementById('payer2Amount'+iter).value=0.0;
									document.getElementById('payer3Amount'+iter).value=0.0;
									document.getElementById('patient'+iter).value=0.0;
									return false;
								}else{
									if(parseFloat(serPrice)<parseFloat(patAmt)){
										alert(" Check the Service Price");
										document.getElementById('patient'+iter).focus();
										document.getElementById('patient'+iter).value=0.0;
										document.getElementById('payer1Amount'+iter).value=0.0;
									}else{
										document.getElementById('payer1Amount'+iter).value=(serPrice-patAmt);
									}
									/*var totAmt=parseFloat(patAmt)+parseFloat(payer1Amt)+parseFloat(payer2Amt)+parseFloat(payer3Amt);
									if(serPrice<totAmt){
										alert(" Check the Service Price");
										document.getElementById('patient'+iter).focus();
										document.getElementById('patient'+iter).value=0.0;
									}*/
								}
							}
							if(focusvar=="focus1"){
								if(parseFloat(serPrice)<parseFloat(payer1Amt)){
									alert(" Check the Service Price");
									document.getElementById('payer1Amount'+iter).focus();
									document.getElementById('payer1Amount'+iter).value=0.0;
									document.getElementById('patient'+iter).value=0.0;
								}else{
									document.getElementById('patient'+iter).value=(serPrice-payer1Amt);
								}
								/*if(parseFloat(patAmt)>parseFloat(payer1Amt)){
									var pat1Amt=parseFloat(patAmt)-parseFloat(payer1Amt);
									if(parseFloat(pat1Amt)<parseFloat(discAmt)){
										alert("Patient contribution should be equal or greater than discount amount");
										document.getElementById('payer1Amount'+iter).value=0.0;
										document.getElementById('payer2Amount'+iter).value=0.0;
										document.getElementById('payer3Amount'+iter).value=0.0;
										document.getElementById('patient'+iter).value=0.0;
										return false;
									}else{
										if(serPrice<(parseFloat(pat1Amt)+parseFloat(payer1Amt)+parseFloat(payer2Amt)+parseFloat(payer3Amt))){
											alert(" Check the Service Price");
											document.getElementById('payer1Amount'+iter).focus();
											document.getElementById('payer1Amount'+iter).value=0;
										}else{
											document.getElementById('patient'+iter).value=pat1Amt;
										}
									}
								}else{
									if(serPrice<(parseFloat(patAmt)+parseFloat(payer1Amt)+parseFloat(payer2Amt)+parseFloat(payer3Amt))){
										var remPrice=serPrice-(parseFloat(patAmt)+parseFloat(payer2Amt)+parseFloat(payer3Amt))
										alert(" Check the Service Price");
										document.getElementById('payer1Amount'+iter).value=0;
									}else{
										var remPrice=serPrice-(parseFloat(payer1Amt)+parseFloat(payer2Amt)+parseFloat(payer3Amt));
										if(parseFloat(remPrice)<parseFloat(discAmt)){
											alert("Patient contribution should be equal or greater than discount amount");
											document.getElementById('payer1Amount'+iter).value=0.0;
											document.getElementById('payer2Amount'+iter).value=0.0;
											document.getElementById('payer3Amount'+iter).value=0.0;
											document.getElementById('patient'+iter).value=0.0;
											return false;
										}else{
											document.getElementById('patient'+iter).value=remPrice;
										}
									}
									
								}
								var val	=	document.getElementById('patient'+iter).value;
								document.getElementById('patient'+iter).value	=	parseFloat(val).toFixed(2);*/
							}
							if(focusvar=="focus2"){
								if(patAmt>payer2Amt){
									var pat1Amt=parseFloat(patAmt)-parseFloat(payer2Amt);
									if(parseFloat(pat1Amt)<parseFloat(discAmt)){
										alert("Patient contribution should be equal or greater than discount amount");
										document.getElementById('payer1Amount'+iter).value=0.0;
										document.getElementById('payer2Amount'+iter).value=0.0;
										document.getElementById('payer3Amount'+iter).value=0.0;
										document.getElementById('patient'+iter).value=0.0;
										return false;
									}else{
										if(serPrice<(parseFloat(pat1Amt)+parseFloat(payer1Amt)+parseFloat(payer2Amt)+parseFloat(payer3Amt))){
											alert(" Check the Service Price");
											document.getElementById('payer2Amount'+iter).focus();
											document.getElementById('payer2Amount'+iter).value=0;
										}else{
											document.getElementById('patient'+iter).value=pat1Amt;
										}
									}
								}else{
									if(serPrice<(parseFloat(patAmt)+parseFloat(payer1Amt)+parseFloat(payer2Amt)+parseFloat(payer3Amt))){
										var remPrice=serPrice-(parseFloat(patAmt)+parseFloat(payer1Amt)+parseFloat(payer3Amt));
										alert(" Check the Service Price");
										document.getElementById('payer2Amount'+iter).value=0;
									}else{
										var remPrice=serPrice-(parseFloat(payer1Amt)+parseFloat(payer2Amt)+parseFloat(payer3Amt));
										if(parseFloat(remPrice)<parseFloat(discAmt)){
											alert("Patient contribution should be equal or greater than discount amount");
											document.getElementById('payer1Amount'+iter).value=0.0;
											document.getElementById('payer2Amount'+iter).value=0.0;
											document.getElementById('payer3Amount'+iter).value=0.0;
											document.getElementById('patient'+iter).value=0.0;
											return false;
										}else{
											document.getElementById('patient'+iter).value=remPrice;
										}
									}
								}
							}
							if(focusvar=="focus3"){
								if(patAmt>payer3Amt){
									var pat1Amt=parseFloat(patAmt)-parseFloat(payer3Amt);
									if(parseFloat(pat1Amt)<parseFloat(discAmt)){
										alert("Patient contribution should be equal or greater than discount amount");
										document.getElementById('payer1Amount'+iter).value=0.0;
										document.getElementById('payer2Amount'+iter).value=0.0;
										document.getElementById('payer3Amount'+iter).value=0.0;
										document.getElementById('patient'+iter).value=0.0;
										return false;
									}else{
										if(serPrice<(parseFloat(pat1Amt)+parseFloat(payer1Amt)+parseFloat(payer2Amt)+parseFloat(payer3Amt))){
											alert(" Check the Service Price");
											document.getElementById('payer3Amount'+iter).focus();
											document.getElementById('payer3Amount'+iter).value=0;
										}else{
											document.getElementById('patient'+iter).value=pat1Amt;
										}
									}
								}else{
									if(serPrice<(parseFloat(patAmt)+parseFloat(payer1Amt)+parseFloat(payer2Amt)+parseFloat(payer3Amt))){
										var remPrice=serPrice-(parseFloat(patAmt)+parseFloat(payer1Amt)+parseFloat(payer2Amt))
										alert(" Check the Service Price");
										document.getElementById('payer3Amount'+iter).value=0;
									}else{
										var remPrice=serPrice-(parseFloat(payer1Amt)+parseFloat(payer2Amt)+parseFloat(payer3Amt));
										if(parseFloat(remPrice)<parseFloat(discAmt)){
											alert("Patient contribution should be equal or greater than discount amount");
											document.getElementById('payer1Amount'+iter).value=0.0;
											document.getElementById('payer2Amount'+iter).value=0.0;
											document.getElementById('payer3Amount'+iter).value=0.0;
											document.getElementById('patient'+iter).value=0.0;
											return false;
										}else{
											document.getElementById('patient'+iter).value=remPrice;
										}
									}
								}
							}
							/*if(payer1Amt<=serPrice && payer2Amt<=serPrice && payer3Amt<=serPrice && patAmt<=serPrice){
								if((parseFloat(patAmt)+parseFloat(payer1Amt)+parseFloat(payer2Amt)+parseFloat(payer3Amt))<=serPrice){
									if(payer1Amt!=0 || payer2Amt!=0 || payer3Amt!=0){
										patAmt = serPrice-(parseFloat(payer1Amt)+parseFloat(payer2Amt)+parseFloat(payer3Amt));
										document.getElementById('patient'+iter).value = patAmt;
									}else{
										payer1Amt = serPrice-(parseFloat(patAmt)+parseFloat(payer2Amt)+parseFloat(payer3Amt));
										document.getElementById('payer1Amount'+iter).value = payer1Amt;
										document.getElementById('payer2Amount'+iter).value =0;
										document.getElementById('payer3Amount'+iter).value =0
									}
								}else{
									alert(" Check the Service Price");
									if(focusvar=="focus0"){
										document.getElementById('patient'+iter).focus();
										document.getElementById('patient'+iter).value=0;
									}
									if(focusvar=="focus1"){
										document.getElementById('payer1Amount'+iter).focus();
										document.getElementById('payer1Amount'+iter).value=0;
									}
									if(focusvar=="focus2"){
										document.getElementById('payer2Amount'+iter).focus();
										document.getElementById('payer2Amount'+iter).value=0;
									}
									if(focusvar=="focus3"){
										document.getElementById('payer3Amount'+iter).focus();
										document.getElementById('payer3Amount'+iter).value=0;
									}
				  
								}//else closing   
							}else{ 
								alert(" Check the Service Price");
								if(focusvar=="focus0"){
									document.getElementById('patient'+iter).focus();
									document.getElementById('patient'+iter).value=0;
								}
								if(focusvar=="focus1"){
									document.getElementById('payer1Amount'+iter).focus();
									document.getElementById('payer1Amount'+iter).value=0;
								}
								if(focusvar=="focus2"){
									document.getElementById('payer2Amount'+iter).focus();
									document.getElementById('payer2Amount'+iter).value=0;
								}
								if(focusvar=="focus3"){
									document.getElementById('payer3Amount'+iter).focus();
									document.getElementById('payer3Amount'+iter).value=0;
								}
							}*///else closing
						}else{
							document.getElementById('payer3Amount'+iter).value=0;
						}//else closing
					}//else closing
				}else{
					alert(" Amount is exceeded ");
				}
				if((parseFloat(document.getElementById('payer1Amount'+iter).value)>0 && parseFloat(document.getElementById('patient'+iter).value)>0) || (document.getElementById('payer1Amount'+iter).value=="" && document.getElementById('patient'+iter).value=="") || (parseFloat(document.getElementById('payer1Amount'+iter).value)==0 && parseFloat(document.getElementById('patient'+iter).value)==0) ){
					document.getElementById('nonPayable'+iter).checked = false;
					document.getElementById('MRP'+iter).checked = false;
				}
				if(parseFloat(document.getElementById('payer1Amount'+iter).value)==serPrice){
					document.getElementById('nonPayable'+iter).checked = false;
					document.getElementById('MRP'+iter).checked = true;
				}
				if(parseFloat(document.getElementById('patient'+iter).value)==serPrice){
					document.getElementById('MRP'+iter).checked = false;
					document.getElementById('nonPayable'+iter).checked = true;
				}
				//alert("patient--->"+document.getElementById('patient'+iter).value);
				if(document.getElementById('patient'+iter).value != null && document.getElementById('patient'+iter).value!=""){
					document.getElementById('patient'+iter).value = round(document.getElementById('patient'+iter).value, 2);
					document.getElementById('payer1Amount'+iter).value = round(document.getElementById('payer1Amount'+iter).value, 2);
				}
			}
			function round(number,X){
				X = (!X ? 2 : X);
				return Math.round(number*Math.pow(10,X))/Math.pow(10,X);
			}
			function GetTable(){
				var length = document.getElementById('TotalRows').value;
				var count = 0;
				for(var i=1;i<length;i++){
					if(Math.round(document.getElementById('servicePrice'+i).value)!=Math.round(document.getElementById('patient'+i).value)+Math.round(document.getElementById('payer1Amount'+i).value) ){
						count++;
					}
				}
				if(count>0){
					alert('Please do the sharing for all services..!!');
				}else{
					var tblCount=document.getElementById("tblSample").rows.length-2;
					//var flag=false;
					var flag=true;
					for(i=1;i<=tblCount;i++){
						var totAmt = 0.00;
						var patAmt=document.getElementById('patient'+i).value;
						var pay1Amt=document.getElementById('payer1Amount'+i).value;
						var pay2Amt=document.getElementById('payer2Amount'+i).value;
						var pay3Amt=document.getElementById('payer3Amount'+i).value;
						//added code
						var discountAmount = document.getElementById('minPrice'+i).value;
						var actualPrice = document.getElementById('mul'+i).value;
						if(discountAmount == 0.00){
							totAmt = parseFloat(patAmt)+parseFloat(pay1Amt)+parseFloat(pay2Amt)+parseFloat(pay3Amt);	
						}else{
							totAmt=parseFloat(patAmt)+parseFloat(pay1Amt)+parseFloat(pay2Amt)+parseFloat(pay3Amt) + parseFloat(discountAmount);	
						}
						var serAmt=parseFloat(document.getElementById('servicePrice'+i).value);
						//alert("total amount---"+ totAmt +"--ser price--"+ serAmt);
	/* 					if(parseFloat(totAmt)==parseFloat(actualPrice)){
						//if(parseFloat(totAmt)==parseFloat(serAmt)){
							flag=true;
						}else{
							alert("Service Price should be equal to sum of patient amount and payers amount for line  "+i);
							return false;
						} */
					}	
					if(flag){
						var i=0;
						var tbl5=document.getElementById('tblSample2');
						var lastRow=tbl5.rows.length-1;
						for(i=lastRow;i>1;i--)
							tbl5.deleteRow(i);
						var rowCount=document.getElementById("tblSample").rows.length-1;
						var ary=new Array();
						for(k=1;k<=rowCount-1;k++){
							ary[k-1]=document.getElementById('serviceGrp'+k).value;
						}
						var aryCount=ary.length;
						for(j=0;j<=ary.length-1;j++){
							var t=j+1;
							var valrep=1;
							var val1=document.getElementById('serviceGrp'+t).value;
							//alert("===='serviceGrp'========"+val1);
							var val2=document.getElementById('servicePrice'+t).value;
							//alert("===='servicePrice'========"+val2);
							var val3=document.getElementById('patient'+t).value;
							//alert("===='patient'========"+val3);
							var val4=document.getElementById('payer1Amount'+t).value;
							//alert("===='payer1Amount'========"+val4);
							var val5=document.getElementById('payer2Amount'+t).value;
							//alert("===='payer2Amount'========"+val5);
							var val6=document.getElementById('payer3Amount'+t).value;
							//alert("===='payer3Amount'========"+val6);
							for(k=j+1;k<=ary.length;k++){
								//alert("=====ffff==jjjjjjjjjjj=====");
								if(ary[j]==ary[k]){
									if(ary[j]!="Repeated"){
										//alert("=====ffff=======");
										var p=k+1;
										val2=parseFloat(val2)+parseFloat(document.getElementById('servicePrice'+p).value);
										//alert("===='servicePrice' in loop========"+val2);
										val3=parseFloat(val3)+parseFloat(document.getElementById('patient'+p).value);
										//alert("====('patient' in ========"+val3);
										val4=parseFloat(val4)+parseFloat(document.getElementById('payer1Amount'+p).value);
										//alert("===='payer1Amount'88888========"+val4);

										val5=parseFloat(val5)+parseFloat(document.getElementById('payer2Amount'+p).value);
										//alert("===='payer2Amount'88888========"+val5);

										val6=parseFloat(val6)+parseFloat(document.getElementById('payer3Amount'+p).value);
										//alert("===='payer3Amount'88888========"+val6);


										valrep=valrep+1;
										ary[k]="Repeated";
									}
								}
							}
							/*if(parseFloat(val3)>0){
								var tot = new Number(0);
								tot = tot+parseFloat(val3);
								val3 = tot.toFixed(2);
							}
							if(parseFloat(val4)>0){
								var tot = new Number(0);
								tot = tot+parseFloat(val4);
								val4 = tot.toFixed(2);
							}*/
							if(ary[j]!="Repeated"){
								addRowToTable(ary[j],val2,valrep,val3,val4,val5,val6);
							}
						}
						var rowCount5=document.getElementById("tblSample2").rows.length;
						//alert("rowCount5   "+rowCount5);
						for(i=1;i<=rowCount5;i++){
							//alert("================");
							var val3=document.getElementById('patient'+t).value;
							//alert("=======patient========="+val3);
							var val4=document.getElementById('payer1Amount'+t).value;
							//alert("======payer1Amount========="+val4);
							val3=0;val4=0;val5=0;val6=0;
							var txtrow7 =0;
							var txtrow8 =0;
							var txtrow9 =0;
							if(document.getElementById('txtRow4'+k)!=null){
								txtrow7 = document.getElementById('txtRow4'+k).value;
							}
							if(document.getElementById('txtRow5'+k)!=null){
								txtrow8 = document.getElementById('txtRow4'+k).value;
							}
							/*if(document.getElementById('txtRow6'+k)!=null){
								txtrow9 = document.getElementById('txtRow4'+k).value;
							}*/
							val3=parseFloat(val3)+parseFloat(txtrow7);
							val4=parseFloat(val4)+parseFloat(txtrow8);
							val5=parseFloat(val5)+parseFloat(txtrow9);
						}
						document.getElementById("text1").value=val3;
						document.getElementById("text2").value=val4;
						document.getElementById("text3").value=val5;
						GetGrandTotal();
					}
				}
			}
			function addRowToTable(obj1,obj2,obj3,obj4,obj5,obj6,obj7){
				var tbl=document.getElementById('tblSample2');
				var lastRow=tbl.rows.length;
				var iteration=lastRow-1;
				var row=tbl.insertRow(lastRow);
				var cell0=row.insertCell(0);
				var textNode=document.createTextNode(iteration);
				cell0.appendChild(textNode);

				//cell----1
				var cell1=row.insertCell(1);
				var el1=document.createElement('input');
				el1.type='text';
				el1.name='txtRow1'+iteration;
				el1.id='txtRow1'+iteration;
				el1.readOnly=true;
				el1.size=15;
				
				el1.value=obj1;
				cell1.appendChild(el1);
				//cell----2

				var cell2=row.insertCell(2);
				var el2=document.createElement('input');
				el2.type='text';
				el2.name='txtRow2'+iteration;
				el2.id='txtRow2'+iteration;
				el2.readOnly=true;
				el2.size=15;
				el2.maxLength=2;
				el2.value=obj2;
				cell2.appendChild(el2);

				//cell------3
				var cell3=row.insertCell(3);
				var el3=document.createElement('input');
				el3.type='text';
				el3.name='txtRow3'+iteration;
				el3.id='txtRow3'+iteration;
				el3.readOnly=true;
				el3.size=10;
				el3.maxLength=2;
				el3.value=obj3;
				cell3.appendChild(el3);

				//cell---------4
				var cell4=row.insertCell(4);
				var el4=document.createElement('input');
				el4.type='text';
				el4.name='txtRow4'+iteration;
				el4.id='txtRow4'+iteration;
				el4.readOnly=true;
				el4.size=15;
				el4.value=obj4;
				cell4.appendChild(el4);

				//cell---------5
				var cell5=row.insertCell(5);
				var el5=document.createElement('input');
				el5.type='text';
				el5.name='txtRow5'+iteration;
				el5.id='txtRow5'+iteration;
				el5.readOnly=true;
				el5.size=15;
				el5.value=obj5;
				cell5.appendChild(el5);

				//cell---------6
				/*var cell6=row.insertCell(6);
				var el6=document.createElement('input');
				el6.type='hidden';
				el6.name='txtRow6'+iteration;
				el6.id='txtRow6'+iteration;
				el6.readOnly=true;
				el6.size=15;
				el6.value=obj6;
				cell6.appendChild(el6);

				//cell---------7
				var cell7=row.insertCell(7);
				var el7=document.createElement('input');
				el7.type='hidden';
				el7.name='txtRow7'+iteration;
				el7.id='txtRow7'+iteration;
				el7.readOnly=true;
				el7.size=15;
				el7.value=obj7;
				cell7.appendChild(el7);*/
			}
			function getCheckValue(obj){
				//alert(obj)
				document.getElementById("kkk").value=obj;
				/*if(obj!="" && obj!=null){
					var liitem=document.getElementById('paymentApportionId'+obj).value;
					document.getElementById("ptid").value=pid;
					document.getElementById("litem").value=liitem;
				}*/
			}
			function GetValueFromChild(myValue){
				document.getElementById('patientId').value=myValue;
				document.getElementById('patientId').focus();
			}
			function MM_openBrWindow(theURL,winName,features) { //v2.0
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			function GetGrandTotal(){
				var tbl=document.getElementById('tblSample');
				var mlastRow=document.getElementById('tblSample').rows.length-1;
				var newrow=mlastRow+1;
				var i;
				var tot=0;
				var tot1=0;
				var tot2=0;
				var tot3=0;
				var dtot=0;
				for (i=1;i<mlastRow;i++){
					var j=document.getElementById('patient'+i).value; 
					var j1=document.getElementById('payer1Amount'+i).value;
					var j2=document.getElementById('payer2Amount'+i).value;
					var j3=document.getElementById('payer3Amount'+i).value;
					//alert(j);
					tot=parseFloat(tot)+parseFloat(j);
					tot1=parseFloat(tot1)+parseFloat(j1);
					tot2=parseFloat(tot2)+parseFloat(j2);
					tot3 = parseFloat(tot3)+parseFloat(j3);
					// alert(tot);
				}
				document.getElementById('totpatient').value=tot.toFixed(2);
				//alert("tot----"+tot+"---tot1-----"+tot1+"----tot2----"+tot2+"-----tot3----"+tot3);
				document.getElementById('text1').value=tot.toFixed(2);
				document.getElementById('text2').value=tot1.toFixed(2);
				document.getElementById('text3').value=tot2;
				document.getElementById('text4').value=tot3;
				//alert("text1----"+document.getElementById('text1').value+"---text2-----"+document.getElementById('text2').value+"----text3----"+document.getElementById('text3').value+"-----text4----"+document.getElementById('text4').value);
				document.getElementById('totPayer1').value=tot1.toFixed(2);
				// alert("-----------------"+document.getElementById('totPayer1').value);
				document.getElementById('totPayer2').value=tot2;
				// alert("-----------------"+document.getElementById('totPayer2').value);
				document.getElementById('totPayer3').value=tot3;
				// alert("-----------------"+document.getElementById('totPayer3').value);
			}
			function set(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.PayerApportionmentForm.dispatch.value=target;
			}
			function displayErrorMessage(val){
				alert(val);
			}
			function displayStatus(status,ID){
				if(status=="C"){
					alert("Successfully Created\n ID "+ID);
				}else  if(status=="U"){
				  alert("Succesfully Updated \n ID "+ID);		
				}
			}
			function displayStatus1(status){
				if(status=="E"){
					alert("Payment Apportion already exists");
				}else if(status=="F"){
					alert("Failure");
				}
			}
			
			window.onload = function() {
				
			<%	
		 		if(request.getParameter("patientId") != null && request.getParameter("patientId") != "") { %>
					document.getElementById("patientId").value	=	'<%=request.getParameter("patientId")%>';
					<%	}if(request.getParameter("patientId") != null && request.getParameter("patientId") != "") { %>
						document.getElementById("episodeId").value	=	'<%=request.getParameter("episodeId")%>';
				<%}
				
				String payerstr1 = "";
				String payerstr2 = "";
				String payerstr3 = "";
				String msg ="";
				ArrayList payerList = new ArrayList();
					if(request.getAttribute("payerlist")!=null){	
						payerList=(ArrayList)request.getAttribute("payerlist");%>
						document.getElementById("patientId").readOnly=true;
						//document.getElementById("patClear").disabled=true;
			<%		}
					if(payerList.size()==0){
						payerstr1="disabled";
						payerstr2="disabled";
						payerstr3="disabled";
					}
					if(payerList.size()==1){
						payerstr2="disabled";
						payerstr3="disabled";
					}
					if(payerList.size()==2){
						payerstr3="disabled";
					}
					if(request.getAttribute("Message")!=null){
						msg = (String)request.getAttribute("Message");%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'PATIENT PAYMENT APPORTIONMENT', 
							message:  '<%=msg%>', 
							timeout:   2000 
						});
				<%	}
					String status="";
					if(request.getAttribute("status")!=null){
						String st = (String)request.getAttribute("status");
						String otId= "";
						if(st.equals("C")||st.equals("U")){
							if(request.getAttribute("statusId")!=null){
								otId = (String) request.getAttribute("statusId");								
								status = "onload = displayStatus('"+st+"','"+otId+"')";
							}
						}else if(st.equals("E")||st.equals("F")){
							status = "onload = displayStatus1('"+st+"')";
						}
					}
					double payer1=0,payer2=0,payer3=0;
					String patId="";
					String epdId="";
					String patName="";
					String cusspcode="";
					if(request.getAttribute("payerBean")!=null){
						form1 =(PatientPaymentApportionmentTbl)request.getAttribute("payerBean");
						
					}
					if(request.getAttribute("PayerNames")!=null){
						form2 =(PatientPaymentApportionmentTbl)request.getAttribute("PayerNames");
						if(form2.getPatientDetailsTbl()!=null){
							patId=form2.getPatientDetailsTbl().getPatientId();
							patName=form2.getPatientDetailsTbl().getFirstName()+" "+form2.getPatientDetailsTbl().getLastName();
						}
						if(form2.getEpisodeDetailsTbl()!=null){
							epdId=form2.getEpisodeDetailsTbl().getEpisodeId();
						} 
						if(form2.getEpisodeServiceRenderedTbl()!=null && form2.getEpisodeServiceRenderedTbl().getMsCustomerSpTbl()!=null ){
							cusspcode=form2.getEpisodeServiceRenderedTbl().getMsCustomerSpTbl().getCustomerSpCode();
							
						} 
					}
					String epitype = util.getSingleColumnFromTblWithTwoConditions("episodeType", "EpisodeDetailsTbl", "episodeId", epdId, "", "");
					
					%>
			}
			  
			function setMethod(target){
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                  $('.addPointerEvents').removeClass('pointerEvents');
                   }, 3000)
				document.PayerApportionmentForm.dispatch.value = target;
			}
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
			function saveValiddation(){
				if(document.getElementById('patientId').value==""){
					alert("Please Enter Patient Id");
					document.getElementById('patientId').focus();
					return false;
				}
				if(document.getElementById('text1').value==""){
					alert("Please Calculate any details for save");
					return false;
				}
				if(document.getElementById('text1').value=="0"){
					alert("Please Enter minimum one rupee in patient contribution for save");
					return false;
				}
				var length = document.getElementById('TotalRows').value;
				var count = 0;
				for(var i=1;i<length;i++){
					if(Math.round(document.getElementById('servicePrice'+i).value)!=Math.round(document.getElementById('patient'+i).value)+Math.round(document.getElementById('payer1Amount'+i).value) ){
						alert('Please do the sharing for all services..!!');
						return false;
					}
				}
			<%	int s=1;
				if(request.getAttribute("payerlist")!=null){
					ArrayList pList=new ArrayList();
					pList=(ArrayList)request.getAttribute("payerlist");
					Iterator pit=pList.iterator();
					while(pit.hasNext()){	
						PatientPaymentApportionmentTbl pBean1=(PatientPaymentApportionmentTbl)pit.next();%>	
						if('<%=s%>'==1){
							if(document.getElementById('payer1CapAmount<%=s%>').value==""){
								document.getElementById('payer1CapAmount<%=s%>').value = 0;
							}
							if(parseFloat(document.getElementById('payer1CapAmount<%=s%>').value)<parseFloat(document.getElementById('text2').value)){
								alert("Payer1 Amount should be less than Payer1Cap Amount ");
								document.getElementById('payer1CapAmount<%=s%>').focus();
								return false;
							}
						}
						if('<%=s%>'==2){
							if(parseFloat(document.getElementById('payer1CapAmount<%=s%>').value)<parseFloat(document.getElementById('text3').value)){
								alert("Payer2 Amount should be less than Payer2Cap Amount ");
								return false;
							}
						}
						if('<%=s%>'==3){
							if(parseFloat(document.getElementById('payer1CapAmount<%=s%>').value)<parseFloat(document.getElementById('text4').value)){
								alert("Payer3 Amount should be less than Payer3Cap Amount ");
								return false;
							}
						}
			<%			s=s+1; 
					}
				} %> 
				return true;
			}
			
			function nonPayableAmout(i){
				var flag	=	true;	
				if(document.getElementById('MRP'+i).checked){
					flag	=	false;
				}
				if(flag){
					if(document.getElementById('nonPayable'+i).checked){
						checkAllToSameService(i);
						var serviceAmt=parseFloat(document.getElementById('servicePrice'+i).value);
						document.getElementById('patient'+i).value	=	serviceAmt.toFixed(2);
						document.getElementById('payer1Amount'+i).value	=	0.00;
					}else{
						document.getElementById('patient'+i).value	=	0.00;
						document.getElementById('payer1Amount'+i).value	=	0.00;
					}
				}else{
					alert("Unable to Check...!");
					document.getElementById('nonPayable'+i).checked=false;
				}
			}
			function mrpAmout(i){
				var flag	=	true;	
				if(document.getElementById('nonPayable'+i).checked){
					flag	=	false;
				}
				if(flag){
					if(document.getElementById('MRP'+i).checked){
						checkAllToSameService1(i);
						var serviceAmt = parseFloat(document.getElementById('servicePrice'+i).value);
						//var disAMt	   = parseFloat(document.getElementById('minPrice'+i).value);
						//document.getElementById('patient'+i).value	=	disAMt;
						//document.getElementById('payer1Amount'+i).value	=	serviceAmt - disAMt;
						document.getElementById('payer1Amount'+i).value	=	serviceAmt.toFixed(2);
						document.getElementById('patient'+i).value	=	0.00;
					}else{
						document.getElementById('patient'+i).value	=	0.00;
						document.getElementById('payer1Amount'+i).value	=	0.00;
					}
				}else{
					alert("Unable to Check...!");
					document.getElementById('MRP'+i).checked=false;
				}
			}
			function checkAllToSameService(i){
				var length = document.getElementById('TotalRows').value;
				var matId = document.getElementById('serviceNameID'+i).value;
				var count = 0;
				for(var i=1;i<length;i++){
					if(document.getElementById('serviceNameID'+i).value==matId && !document.getElementById('nonPayable'+i).checked ){
						count++;
					}
				}
				if(count>0){
					$('<div></div>').appendTo('body').html('<div><h5>Do you want to proceed to all the remaining '+(count)+' services also??</h5></div>').dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							NO: function () {
								$(this).remove();
								window.close();
							},
							YES: function () {
								$(this).dialog("close");
								for(var i=1;i<length;i++){
									if(document.getElementById('serviceNameID'+i).value==matId && !document.getElementById('nonPayable'+i).checked ){
										if(document.getElementById('MRP'+i).checked){
											document.getElementById('MRP'+i).checked = false;
										}
										document.getElementById('nonPayable'+i).checked = true;
										var serviceAmt=parseFloat(document.getElementById('servicePrice'+i).value);
										document.getElementById('patient'+i).value	=	parseFloat(serviceAmt).toFixed(2);
										document.getElementById('payer1Amount'+i).value	=	0.00;
									}
								}
							}
						},
						close: function (event, ui) {
							$(this).remove();
							window.close();
						}
					});
				}
			}
			function checkAllToSameService1(i){
				var length = document.getElementById('TotalRows').value;
				var matId = document.getElementById('serviceNameID'+i).value;
				var count = 0;
				for(var i=1;i<length;i++){
					if(document.getElementById('serviceNameID'+i).value==matId && !document.getElementById('MRP'+i).checked ){
						count++;
					}
				}
				if(count>0){
					$('<div></div>').appendTo('body').html('<div><h5>Do you want to proceed to all the remaining '+(count)+' services also??</h5></div>').dialog({
						modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
						width: 'auto', resizable: false,
						buttons: {
							NO: function () {
								$(this).remove();
								window.close();
							},
							YES: function () {
								$(this).dialog("close");
								for(var i=1;i<length;i++){
									if(document.getElementById('serviceNameID'+i).value==matId && !document.getElementById('MRP'+i).checked ){
										if(document.getElementById('nonPayable'+i).checked){
											document.getElementById('nonPayable'+i).checked = false;
										}
										document.getElementById('MRP'+i).checked = true;
										var serviceAmt=parseFloat(document.getElementById('servicePrice'+i).value);
										document.getElementById('patient'+i).value	=	0.00;
										document.getElementById('payer1Amount'+i).value	=	parseFloat(serviceAmt).toFixed(2);
									}
								}
							}
						},
						close: function (event, ui) {
							$(this).remove();
							window.close();
						}
					});
				}
			}
			function calculatePer(){
				var roomPer		=	parseFloat(document.getElementById('patRoomPer').value);
				var copayerPer	=	parseFloat(document.getElementById('coPayerPer').value);
				var length		=	document.getElementById('TotalRows').value;
				//console.log("room per.."+roomPer+"copayer per.."+copayerPer+"-------"+length);
				if(roomPer>100){
					alert("Unable To Give More Than 100 Percentage.");
					document.getElementById('patRoomPer').value	=	'';
					document.getElementById('coPayerPer').value	=	'';
					return false;
				}
				if(copayerPer>100){
					alert("Unable To Give More Than 100 Percentage.");
					document.getElementById('patRoomPer').value	=	'';
					document.getElementById('coPayerPer').value	=	'';
					return false;
				}
				if(roomPer>0){//room percentage
					for(var i=1;i<length;i++){
						if(!(document.getElementById('MRP'+i).checked || document.getElementById('nonPayable'+i).checked)){
							//console.log(document.getElementById('servicePrice'+i).value+"---"+i);
							var serAmt		=	parseFloat(document.getElementById('servicePrice'+i).value);
							//var patientAmt	=	parseFloat((serAmt*roomPer)/100);
							//var payerAmt	=	serAmt	-	patientAmt;
							var payerAmt	=	parseFloat((serAmt*roomPer)/100).toFixed(2);
							var patientAmt	=	serAmt	-	payerAmt;
							document.getElementById('patient'+i).value	=	patientAmt.toFixed(2);
							document.getElementById('payer1Amount'+i).value	=	payerAmt.toFixed(2);
						}
					}
				}
				if(copayerPer>0){//copayer percentage
					if(roomPer>0){
						for(var i=1;i<length;i++){
							if(!(document.getElementById('MRP'+i).checked || document.getElementById('nonPayable'+i).checked)){
								var payerAmt	=	parseFloat(document.getElementById('payer1Amount'+i).value);
								var patientAmt	=	parseFloat(document.getElementById('patient'+i).value);
								var copayerAmt	=	parseFloat((payerAmt*copayerPer)/100);
								patientAmt		=	patientAmt	+ copayerAmt;
								payerAmt		=	payerAmt	-	copayerAmt;
								document.getElementById('patient'+i).value	=	patientAmt.toFixed(2);
								document.getElementById('payer1Amount'+i).value	=	payerAmt.toFixed(2);
							}
							if(document.getElementById('MRP'+i).checked){
								var serAmt		=	parseFloat(document.getElementById('servicePrice'+i).value);
								var patientAmt	=	parseFloat((serAmt*copayerPer)/100);
								var payerAmt	=	serAmt	-	patientAmt;
								document.getElementById('patient'+i).value		=	patientAmt.toFixed(2);
								document.getElementById('payer1Amount'+i).value	=	payerAmt.toFixed(2);
							}
						}
					}else{
						for(var i=1;i<length;i++){
							//if(!(document.getElementById('MRP'+i).checked || document.getElementById('nonPayable'+i).checked)){
							if(!document.getElementById('nonPayable'+i).checked){
								if(document.getElementById('serviceNameID'+i).value=='BEDC000001'){
									
								}else{
									var serAmt		=	parseFloat(document.getElementById('servicePrice'+i).value);
									var patientAmt	=	parseFloat((serAmt*copayerPer)/100).toFixed(2);
									var payerAmt	=	serAmt	-	patientAmt;
									document.getElementById('patient'+i).value	=	patientAmt;
									document.getElementById('payer1Amount'+i).value	=	payerAmt.toFixed(2);
								}
							}
						}
					}
				}
				if(!(copayerPer>0 || roomPer>0)){
					for(var i=1;i<length;i++){
						if(!(document.getElementById('MRP'+i).checked || document.getElementById('nonPayable'+i).checked)){
							if(document.getElementById('serviceNameID'+i).value=='BEDC000001'){
									
							}else{
								var serAmt		=	parseFloat(document.getElementById('servicePrice'+i).value);
								document.getElementById('payer1Amount'+i).value	=	serAmt.toFixed(2);
								document.getElementById('patient'+i).value	=	0.00;
							}
						}
					}	
				}
			}
			function checkAllRowsToNonPay(){
				var length = document.getElementById('TotalRows').value;
				if(length>1){
					var flag	=	true;	
					if(document.getElementById('checkAllForMrp').checked){
						flag	=	false;
					}
					if(flag){
						if(document.getElementById('checkAllForNonPay').checked){
							for(var i=1;i<length;i++){
								if(document.getElementById('serviceNameID'+i).value=='BEDC000001'){//Logic need not to apply Bed Charges
										
								}else{
									if(document.getElementById('nonPayable'+i).checked || document.getElementById('checkAllForNonPay').checked){
										if(document.getElementById('checkAllForNonPay').checked){
											document.getElementById('nonPayable'+i).checked = true;
											document.getElementById('MRP'+i).checked = false;
										}
										var serviceAmt=parseFloat(document.getElementById('servicePrice'+i).value);
										document.getElementById('patient'+i).value	=	serviceAmt.toFixed(2);
										document.getElementById('payer1Amount'+i).value	=	0.00;
									}else{
										document.getElementById('patient'+i).value	=	0.00;
										document.getElementById('payer1Amount'+i).value	=	0.00;
									}
								}
							}
						}else{//UnChecked
							for(var i=1;i<length;i++){
								if(document.getElementById('serviceNameID'+i).value=='BEDC000001'){//Logic need not to apply Bed Charges
										
								}else{
									document.getElementById('nonPayable'+i).checked = false;
									if(document.getElementById('nonPayable'+i).checked || document.getElementById('checkAllForNonPay').checked){
										if(document.getElementById('checkAllForNonPay').checked){
											document.getElementById('nonPayable'+i).checked = true;
										}
										var serviceAmt=parseFloat(document.getElementById('servicePrice'+i).value);
										document.getElementById('patient'+i).value	=	serviceAmt;
										document.getElementById('payer1Amount'+i).value	=	0.00;
									}else{
										document.getElementById('patient'+i).value	=	0.00;
										document.getElementById('payer1Amount'+i).value	=	0.00;
									}
								}
							}
						}
					}else{
						alert("Unable to Check...!");
						document.getElementById('checkAllForNonPay').checked=false;
					}
				}
			}
			function checkAllRowsToMrp(){
				var length = document.getElementById('TotalRows').value;
				if(length>1){
					var flag	=	true;	
					if(document.getElementById('checkAllForNonPay').checked){
						flag	=	false;
					}
					if(flag){
						if(document.getElementById('checkAllForMrp').checked){
							for(var i=1;i<length;i++){
								if(document.getElementById('serviceNameID'+i).value=='BEDC000001'){//Logic need not to apply Bed Charges
										
								}else{
									if(document.getElementById('MRP'+i).checked || document.getElementById('checkAllForMrp').checked){
										if(document.getElementById('checkAllForMrp').checked){
											document.getElementById('MRP'+i).checked = true;
											document.getElementById('nonPayable'+i).checked = false;
										}
										var serviceAmt = parseFloat(document.getElementById('servicePrice'+i).value);
										document.getElementById('payer1Amount'+i).value	=	serviceAmt.toFixed(2);
										document.getElementById('patient'+i).value	=	0.00;
									}else{
										document.getElementById('patient'+i).value	=	0.00;
										document.getElementById('payer1Amount'+i).value	=	0.00;
									}
								}
							}
						}else{//unchecked
							for(var i=1;i<length;i++){
								if(document.getElementById('serviceNameID'+i).value=='BEDC000001'){//Logic need not to apply Bed Charges
										
								}else{
									document.getElementById('MRP'+i).checked = false;
									if(document.getElementById('MRP'+i).checked || document.getElementById('checkAllForMrp').checked){
										if(document.getElementById('checkAllForMrp').checked){
											document.getElementById('MRP'+i).checked = true;
										}
										var serviceAmt = parseFloat(document.getElementById('servicePrice'+i).value);
										document.getElementById('payer1Amount'+i).value	=	serviceAmt;
										document.getElementById('patient'+i).value	=	0.00;
									}else{
										document.getElementById('patient'+i).value	=	0.00;
										document.getElementById('payer1Amount'+i).value	=	0.00;
									}
								}
							}
						}
					}else{
						alert("Unable to Check...!");
						document.getElementById('checkAllForMrp').checked=false;
					}
				}
			}
			
			function calnonmedical(){
				//alert("hello");
				var epid = document.getElementById('episodeId').value;
				//alert("episodeid"+epid);
				var spcode = document.getElementById('payerid').value;
				//alert("spcode"+spcode);
				$.ajax({
							type: "GET",
							url: "payerapportionment.do?dispatch=calnonmedical&episodeId="+epid+"&custSpCode="+spcode,
							dataType:"json",
							success: function(data){
								if(data.Messages.length>0){
									/*jQuery.blockUI({ 
										theme:     true, 
										title:    'Payment Apportionment', 
										message:  'Non medical services are not mapped for this payer', 
										timeout: 96000 
									});*/
									alert("Non medical services are not mapped for this payer");
								}
							}
					});
				window.setTimeout(function(){ document.location.reload(true); }, 1);
			}
			
			function validateInput(input) {
        const regex = /^\d+(\.\d{0,2})?$/;
        if (!regex.test(input.value)) {
            input.value = parseFloat(input.value).toFixed(2);
        }
    }
		</script>
	</head>
	<body>
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Payment Apportionment</h3>    
				</div>
				<form name="PayerApportionmentForm" action="payerapportionment.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td colspan="2">
								<table width="100%">
									<tbody>										
										<tr >
											<td width="50%" align=right>Patient ID</td>
											<td width="50%" >
												<input type="text" id="patientId"  size="15" name="patientId" maxlength="14" value="<%=patId%>" /> 
												<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetPatientValues()"/>
												<input type="submit" name="search" value="Search"  id="search" onclick="set('search');"/>
											</td>
										</tr>
										<tr >
											<td width="21%" align=right>Episode ID</td>
											<td width="15%" ><input type="text" id="episodeId" readonly="readonly"  name="episodeId"  size="15" value="<%=epdId%>"/>
											</td>
										</tr>
										<tr >
											<td align=right width="15%">Patient Name </td>
											<td width="15%"><input type="text" id="patientName" readonly="readonly"   size="20" name="patientName" value="<%=patName%>" /></td>
										</tr>
									</tbody>
								</table>
								<table width="100%" border="0" id="tblSample1" align="center">
						<% 		ArrayList a2=null; 
								int m=1;
								if(request.getAttribute("payerlist")!=null){	
									a2=(ArrayList)request.getAttribute("payerlist");									
									Iterator it1=a2.iterator();
									String payerOneName="";
									String payerOneId="";
									String custName="";
									while(it1.hasNext()){	
										PatientPaymentApportionmentTbl pBean1=(PatientPaymentApportionmentTbl)it1.next();
										if(pBean1.getMsCustomerSpTblByTpa1PayerPlanId()!=null){
											payerOneName=pBean1.getMsCustomerSpTblByTpa1PayerPlanId().getName1();
											payerOneId=pBean1.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode();
											
											custName=pBean1.getMsCustomerSpTblByTpa1PayerPlanId().getName1();
										}
										%>	
									<TR >
										<TD width="15%" align=right>Payer Name</TD>
										<TD width="1%">
											<input type="text" id="payer1Name<%=m%>" readonly="readonly" name="payer1Name<%=m%>"  size="25" value="<%=custName%>"/>
										</TD>
										<input type="hidden" id="payerid" value="<%=payerOneId%>">
											<input type="hidden" id="payerId1<%=m%>"  name="payerId1<%=m%>" readonly="readonly" size="10" value="<%=payerOneId%>"/>
											<input type="hidden" id="rank<%=m%>"  name="rank<%=m%>" readonly="readonly" size="10" value="<%=pBean1.getRank()%>"/>
										<TD width="20%" align=right>Plan/Eligibility</TD>
										<TD width="15%">
											<input type="text" id="eligibility<%=m%>"  name="eligibility<%=m%>" readonly size="25" value="<%=payerOneName+"/"+pBean1.getEligibility()%>"/></TD>
										<TD colspan="2" width="20%" align=right>Payer Cap Amount</TD>
										<!-- <TD width="15%"><input type="text" id="payer1CapAmount<%=m%>"  name="payer1CapAmount<%=m%>" readonly size="10" value="<%=pBean1.getPayer1CapAmount()%>"/></TD> -->
										<TD width="15%"><input type="text" id="payer1CapAmount<%=m%>"  name="payer1CapAmount<%=m%>"  size="10" value="<%=pBean1.getPayer1CapAmount()%>"/>
										<input type="hidden" id="payer1CapAmountHidden<%=m%>"  name="payer1CapAmountHidden<%=m%>"  readonly size="10" value="<%=pBean1.getPayer1CapAmount()%>"/></TD> 
									</TR> 
						<%		 m=m+1; 
									}%>
									<TR >
										<TD width="15%" align=right style="display:none">Patient Room Percentage</TD>
										<TD width="1%" style="display:none"><input type="text" id="patRoomPer"  name="patRoomPer"  size="10" value="" class="input_field_medium validate[max[100]]"/></TD>
										<td colspan="2" ></td>
										<td align="right" >Co-Payer Percentage</td>
										<td align="left"><input type="text" id="coPayerPer"  name="coPayerPer" size="10" value=""/>
										<input type="button" name="Apportion" id="Apportion" value="Apportion" disabled onclick="calculatePer()"/></td>
									</TR> 
							<%	} %> 
								</table>
								<div  style="width:100%; height:350px; overflow:scroll; border:1px solid">
									<table width="100%" border="0" id="tblSample" >
										<tr class="hder">
											<td width="3%"></td>
											<td width="5%">S.No</td>
											<td width="4%">Date</td>
											<td width="10%">Ser. Grp</td>
											<td width="10%">Dept</td>
											<td width="10%">Ser. Name</td>
											<td width="10%">Unit Price</td>
											<td width="3%">Qty</td>
											<!-- <td width="10">Discount Amt</td> -->
											<td width="10%">Shareable Amt</td>
											<td width="10%">Patient Amount</td>
											<td width="10%">Payer1 Amount</td>
											<td width="5%">Non Payable&nbsp;<input type="checkbox" id="checkAllForNonPay" onclick="checkAllRowsToNonPay()" /></td>
											<td width="5%">Payer&nbsp;<input type="checkbox" id="checkAllForMrp" onclick="checkAllRowsToMrp()" /></td>
											<!-- <td width="12%">Payer2 Amount</td>
											<td width="12%">Payer3 Amount</td> -->
											<td></td>
										</tr>
									<% 	ArrayList a1=null; 
										int k=1;
										if(request.getAttribute("servicesList")!=null){	
											a1=(ArrayList)request.getAttribute("servicesList");											
											Iterator it=a1.iterator();
											while(it.hasNext()){	
												String serGroupId="";
												String payerIdOne="";
												
												double tpaCont2=0.00;
												double tpaCont3=0.00;
												String serGroupName="";
												int epiSerRenderId=0;
												String serDate="";
												int deptId=0;
												String deptName="";
												int quantity=0;
												String serviceId="";
												String serviceName="";
												String episodeType="";
												double servicePrice=0.00;
												double minAmount=0.00;
												double discAmt=0.00;
												
												double totServicePrice=0.00;
												double luxuryTaxAmt=0.00;
												boolean isMrpFlag = false;
												PatientPaymentApportionmentTbl pBean=(PatientPaymentApportionmentTbl)it.next();	
												if(pBean.getPersonalrank()==1){
													payer1=pBean.getTpa1Contribution();
												}
												if(pBean.getPersonalrank()==2){
													payer2=pBean.getTpa2Contribution();
												}
												if(pBean.getPersonalrank()==3){
													payer3=pBean.getTpa3Contribution();
												}
												if(pBean.getMsCustomerSpTblByTpa1PayerPlanId()!=null){
													payerIdOne=pBean.getMsCustomerSpTblByTpa1PayerPlanId().getCustomerSpCode();
												}
												if(pBean.getPatientContribution()!=null){
													patConAmt=pBean.getPatientContribution();
												}
												if(pBean.getEpisodeServiceRenderedTbl()!=null){
													epiSerRenderId=pBean.getEpisodeServiceRenderedTbl().getServiceRenderedId();
													serDate=util.convertDateFormat(pBean.getEpisodeServiceRenderedTbl().getGeneratedDate());
													episodeType = pBean.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeType();
													//episodeType = pBean.getEpisodeServiceRenderedTbl().getEpisodeDetailsTbl().getEpisodeType();
													if(episodeType.equalsIgnoreCase("opd") || episodeType.equalsIgnoreCase("proc") ||episodeType.equalsIgnoreCase("hlck") ||episodeType.equalsIgnoreCase("diag")){
														quantity=pBean.getEpisodeServiceRenderedTbl().getQuantity();		
													}else{
														quantity=pBean.getEpisodeServiceRenderedTbl().getConfirmedQty();
													}
													servicePrice=pBean.getEpisodeServiceRenderedTbl().getServicePrice();
													discAmt=pBean.getDiscountAmount();
													totServicePrice=(quantity*servicePrice) - discAmt;
													if(pBean.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl()!=null){
														serGroupId=pBean.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpId().toString();
														serGroupName=pBean.getEpisodeServiceRenderedTbl().getMasterMaterialGroupSpTbl().getMaterialGroupSpDesc();
													}
													if(pBean.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl()!=null){
														deptId=pBean.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDeptId();
														deptName=pBean.getEpisodeServiceRenderedTbl().getMasterDepartmentTbl().getDepartmentDesc();
													}
													if(pBean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null){
														serviceId=pBean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId();
														serviceName=pBean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialDesc();
													}
												}
												if(pBean.getTpa1Contribution()!=null){
													tpaCont1=pBean.getTpa1Contribution();
												}
												if(pBean.getTpa2Contribution()!=null){
													tpaCont2=pBean.getTpa2Contribution();
												}
												if(pBean.getTpa3Contribution()!=null){
													tpaCont3=pBean.getTpa3Contribution();
												}
												if(pBean.getPaymentApportionmentId()!=null ){
												
												}else if(pBean.getEpisodeServiceRenderedTbl()!=null && pBean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl()!=null && pBean.getEpisodeServiceRenderedTbl().getMsMatServiceHeaderSpTbl().getMaterialServiceSpId().equalsIgnoreCase("BEDC000001") && pBean.getEpisodeServiceRenderedTbl().getMsServicePackRateTbl()!=null){
													if(pBean.getEpisodeServiceRenderedTbl().getMsServicePackRateTbl().getLuxuryTaxPercentage()!=null && pBean.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()!=null && pBean.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount()>0){
														luxuryTaxAmt = quantity*pBean.getEpisodeServiceRenderedTbl().getLuxuryTaxAmount();
													}
													patConAmt=luxuryTaxAmt;
													tpaCont1 = quantity*pBean.getEpisodeServiceRenderedTbl().getServicePrice()-luxuryTaxAmt;
													if(tpaCont1==totServicePrice){
														isMrpFlag = true;
													}
												}
												%>
										<TR id="row<%=k%>">
											<td><input type="hidden" name="paymentApportionId<%=k%>" id="paymentApportionId<%=k%>" value="<%=pBean.getPaymentApportionmentId()%>"></td>
											<TD><%=k%></TD>
											<td><input type="text" name="serviceDate" readOnly value="<%=serDate%>" size="8"></td>
											<TD><input type="text" name="serviceGrp<%=k%>" readOnly id="serviceGrp<%=k%>" value="<%=serGroupName%>" size="20"/>
											<input type="hidden" name="serviceGrpID<%=k%>" readOnly id="serviceGrpID<%=k%>" value="<%=serGroupId%>" />
											</TD>
											<TD><input type="text" name="department" readOnly value="<%=deptName%>" size="20"/>
											<input type="hidden" name="departmentID<%=k%>" id="departmentID<%=k%>" value="<%=deptId%>" /></TD>
											<TD><input type="text" name="serviceName" readOnly value="<%=serviceName%>" size="20"/>
											<input type="hidden" name="serviceNameID<%=k%>"  id="serviceNameID<%=k%>" value="<%=serviceId%>" size="20" />
											<input type="hidden" name="serviceRendID<%=k%>"  value="<%=epiSerRenderId%>" size="20"/></TD>
											<TD><input type="text" name="mul<%=k%>" id="mul<%=k%>" readOnly size="8" value="<%=df.format(servicePrice)%>"/></TD>
											<TD><input type="text" name="qty<%=k%>" readOnly value="<%=quantity%>" size="2"/></TD>
											<TD style="display:none" ><input type="text" name="minPrice<%=k%>" readOnly id="minPrice<%=k%>" size="8" value="0"/></TD>
											<TD><input type="text" name="servicePrice<%=k%>" readOnly id="servicePrice<%=k%>"  value="<%=df.format(totServicePrice)%>" size="8"/></TD>
										<%  if(serviceId.equals("BEDC000001") || epitype.equals("dac")){%>
												<TD><input type="text" name="patient<%=k%>" id="patient<%=k%>" size="8"  onblur="validateInput(this); ApportionmentCalculation('<%=k%>','focus0','');" value="<%=df.format(patConAmt)%>" oninput="this.value = this.value.replace(/[^0-9.]/g, '').replace(/(\..*)\..*/g, '$1').replace(/(\..{2}).*/, '$1');" />
												</TD>
										<%	}else if(!serGroupName.equals("PHARMACY") && epitype.equals("dac")){%>
												<TD><input type="text" name="patient<%=k%>" id="patient<%=k%>" size="8"   onblur="ApportionmentCalculation('<%=k%>','focus0','');" value="<%=df.format(patConAmt)%>" />
												</TD>
										<%	}else if(!serGroupName.equals("PHARMACY") ){%>
										<TD><input type="text" name="patient<%=k%>" id="patient<%=k%>" size="8" readOnly  onblur="ApportionmentCalculation('<%=k%>','focus0','');" value="<%=df.format(patConAmt)%>" />
												</TD>
										<%}else if(epitype.equals("dac")){%>
												<TD><input type="text" name="patient<%=k%>" id="patient<%=k%>" size="8"  onblur="ApportionmentCalculation('<%=k%>','patient','');" value="<%=df.format(patConAmt)%>" />
												</TD>
										<%	}else {%>
												<TD><input type="text" name="patient<%=k%>" id="patient<%=k%>" size="8" readOnly onblur="ApportionmentCalculation('<%=k%>','patient','');" value="<%=df.format(patConAmt)%>" />
												</TD>
										<%	}%>
										<% 	if(payerstr1.equals("")){ %>
											<%	if(serviceId.equals("BEDC000001")|| epitype.equals("dac")){%>
													<TD><input type="text" name="payer1Amount<%=k%>" id="payer1Amount<%=k%>"  size="8" <% if(tpaCont1>0){%>value="<%=df.format(tpaCont1)%>" <% }else {%>value="0.00"<%} %> onblur="validateInput(this); ApportionmentCalculation('<%=k%>','focus1','<%=serGroupName%>')" oninput="this.value = this.value.replace(/[^0-9.]/g, '').replace(/(\..*)\..*/g, '$1').replace(/(\..{2}).*/, '$1');" /></TD>
											<%	}else if(!serGroupName.equals("PHARMACY") &&  epitype.equals("dac")){%>
													<TD><input type="text" name="payer1Amount<%=k%>" id="payer1Amount<%=k%>"   size="8" <% if(tpaCont1>0){%>value="<%=df.format(tpaCont1)%>" <% }else {%>value="0.00"<%} %> onblur="ApportionmentCalculation('<%=k%>','focus1','<%=serGroupName%>')" /></TD>
											<%	}else if(!serGroupName.equals("PHARMACY")){%>
													<TD><input type="text" name="payer1Amount<%=k%>" id="payer1Amount<%=k%>"  readOnly size="8" <% if(tpaCont1>0){%>value="<%=df.format(tpaCont1)%>" <% }else {%>value="0.00"<%} %> onblur="ApportionmentCalculation('<%=k%>','focus1','<%=serGroupName%>')" /></TD>
											<%	}else if(epitype.equals("dac")){%>
													<TD><input type="text" name="payer1Amount<%=k%>" id="payer1Amount<%=k%>"   size="8" <% if(tpaCont1>0){%> value="<%=df.format(tpaCont1)%>" <% }else {%>value="0.00"<%} %> onblur="ApportionmentCalculation('<%=k%>','focus1','<%=serGroupName%>')" /></TD>
											<%	}else {%>
													<TD><input type="text" name="payer1Amount<%=k%>" id="payer1Amount<%=k%>" readOnly  size="8" <% if(tpaCont1>0){%> value="<%=df.format(tpaCont1)%>" <% }else {%>value="0.00"<%} %> onblur="ApportionmentCalculation('<%=k%>','focus1','<%=serGroupName%>')" /></TD>
											<%	}%>
												
										<%	}else{%>
												<TD><input type="text" name="payer1Amount<%=k%>" id="payer1Amount<%=k%>"  size="8" <%=payerstr1%>  <% if(tpaCont1>0){%>value="<%=df.format(tpaCont1)%>" <% }else {%>value="0.00"<%} %> onblur="ApportionmentCalculation('<%=k%>','focus1','<%=serGroupName%>')" /></TD>
										<%	}%>
										<% /*if(payerstr2.equals("")){ %>
												<TD><input type="text" name="payer2Amount<%=k%>" id="payer2Amount<%=k%>" size="8" <% if(tpaCont2>0){%>value="<%=tpaCont2%>" <% }else {%>value="0"<%} %> onblur="ApportionmentCalculation('<%=k%>','focus2','<%=serGroupName%>')"  /></TD>
										<%	}else{%>
												<TD><input type="text" name="payer2Amount<%=k%>" id="payer2Amount<%=k%>" size="8" <%=payerstr2%>  <% if(tpaCont2>0){%>value="<%=tpaCont2%>" <% }else {%>value="0"<%} %> onblur="ApportionmentCalculation('<%=k%>','focus2','<%=serGroupName%>')"  /></TD>	
										<%	}%>
										<%	 if(payerstr3.equals("")){ %>
												<TD><input type="text" name="payer3Amount<%=k%>" id="payer3Amount<%=k%>" size="10" <% if(tpaCont3>0){%>value="<%=tpaCont3%>" <% }else {%>value="0"<%} %> onblur="ApportionmentCalculation('<%=k%>','focus3','<%=serGroupName%>')"  /></TD>
										<%	}else{%>
												<TD><input type="text" name="payer3Amount<%=k%>" id="payer3Amount<%=k%>" size="10" <%=payerstr3%> <% if(tpaCont3>0){%>value="<%=tpaCont3%>" <% }else {%>value="0"<%} %> onblur="ApportionmentCalculation('<%=k%>','focus3','<%=serGroupName%>')"  /></TD>	
										<%	}*/%>
										<% 	if(pBean!=null && pBean.getIsNonPayer()!=null && pBean.getIsNonPayer()==1){%>
												<td align='center'><input type="checkbox"name="nonPayable<%=k%>" id="nonPayable<%=k%>" checked onclick="nonPayableAmout(<%=k%>)"/></td>
										<%	}else{%>
												<td align='center'><input type="checkbox" name="nonPayable<%=k%>" id="nonPayable<%=k%>"  onclick="nonPayableAmout(<%=k%>)"/></td>
										<%	}if( (pBean!=null && pBean.getIsMrp()!=null && pBean.getIsMrp()==1) || isMrpFlag){%>
										<td align='center'><input type="checkbox" name="MRP<%=k%>" id="MRP<%=k%>" checked onclick="mrpAmout(<%=k%>)"/></td>
										<%	}else{%>
												<td align='center'><input type="checkbox" name="MRP<%=k%>" id="MRP<%=k%>" onclick="mrpAmout(<%=k%>)"/></td>
										<%	} %>	
											<TD><input type="hidden" name="payer2Amount<%=k%>" id="payer2Amount<%=k%>" size="8" <%=payerstr2%>  <% if(tpaCont2>0){%>value="<%=tpaCont2%>" <% }else {%>value="0"<%} %> onblur="ApportionmentCalculation('<%=k%>','focus2','<%=serGroupName%>')"  />	
											<input type="hidden" name="payer3Amount<%=k%>" id="payer3Amount<%=k%>" size="8" <%=payerstr3%> <% if(tpaCont3>0){%>value="<%=tpaCont3%>" <% }else {%>value="0"<%} %> onblur="ApportionmentCalculation('<%=k%>','focus3','<%=serGroupName%>')"  />
											<input type="hidden" name="serviceRenderedId<%=k%>" id="serviceRenderedId<%=k%>" value="<%=epiSerRenderId%>" size="8">
											<input type="hidden" name="payersri<%=k%>" id="payersri<%=k%>" value="<%=payerIdOne%>" size="8">
											<input type="hidden" name="minPrice1<%=k%>" id="minPrice1<%=k%>" />
											<input type="hidden" name="personalrank<%=k%>" id="personalrank<%=k%>"   value="<%=pBean.getPersonalrank()%>"/></TD>
										<%	if(tpaCont1==0 && patConAmt==0){%>
												<script>document.getElementById('row<%=k%>').bgColor = '#FA8072';</script>
										<%	}%>
										</TR>
								<%  k=k+1; 
											}
										} %> 
										<input type='hidden' name='tablength' id='tablength' value="<%=k%>" />
										<input type='hidden' name='tablength1' id='tablength' value="<%=m%>" />
										<input type="hidden" id="TotalRows" name="TotalRows" value="<%=k%>"/>  
										<th colspan="9">&nbsp;Total</th>
										<td><input type="text" size="8" name="totpatient" readOnly id="totpatient" value=""></td> 
										<td><input type="text" size="8" name="totPayer1" readOnly id="totPayer1" value=""></td>
										<td><input type="hidden"  name="totPayer2" readOnly id="totPayer2" value="1000"></td>
										<td><input type="hidden"  name="totPayer3" readOnly id="totPayer3" value="1000"></td>
									</table>
								</div>
								<!--<input type="button"  style="text-align:right;position:relative;left:86%" value="Calculate Non Medical" name="calculatenon"  onClick="calnonmedical()"/>-->
								<div  style="width:100%; height:300px; border:1px solid">
									<table width="100%" border="0" id="tblSample2" align="left">
										<tr >
										  <td colspan="12"  align="right">
										  <input type="button" value="Calculate Billable Value" name="calculate"  onClick="GetTable();"/></td> 
										</tr>
										<tr class="hder">
											<td width="20">S.No</td>			
											<td width="20">Ser. Grp</td>
											<td width="20">Ser. Price</td>
											<td width="20">Qty</td>
											<td width="20">Patient Contribution</td>			    
											<td width="20">Payer1 Contribution</td>
											<!-- <td width="20">Payer2 Contribution</td>
											<td width="20">Payer3 Contribution</td> -->
										</tr>
									</table>
									<br /><br />
								</div>
								
									<table width="100%" height="50%" border="0" id="tblSample2">    
										<tr>
											<th colspan="0" width="50%">&nbsp;Total</th>
											<td align="right" ><input type="text" size="15" readOnly name="text1" id="text1"></td>
											<td><input type="text" size="15" readOnly name="text2" id="text2"></td>
											<td><input type="hidden" size="15" readOnly name="text3" id="text3"></td>
											<td><input type="hidden" size="15" readOnly name="text4" id="text4"></td>
										</tr>
										<tr>
											<td colspan="120" align="right">
												<input type="button" id="View History" disabled value="View History" onClick="viewHistory()" />
												<input type="submit" value="Save" name="saveContributions" id="saveContributions" class="addPointerEvents" onclick="setMethod('updatePApportionment');return saveValiddation()">&nbsp;
												<input type="submit" value="Reset" name="reset" id="reset" onclick="setMethod('reset');">&nbsp;
											</td>
											<input type="hidden" name="dispatch" id="dispatch"/> 
											<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
											<input type="hidden" id="kkk" name="kkk" value="" /> 
											<input type="hidden" name="caphide" id ="caphide" value="<%=m%>">
										</tr>	 
									</table>
							</td>
						</tr>	
					</table>
				</form>		
			</div>
        </div>
	</body>



