<%@page import="com.cgsl.neura.bean.PharStockIssueHeaderTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PharmacyStockIssueItemTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.DecimalFormat"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance(); %>
<% DecimalFormat df     	= 	new DecimalFormat("#0.00");%>
<%	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
  	SimpleDateFormat sdfDB=	new SimpleDateFormat("yyyy-MM-dd");	
  	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
%>
<jsp:useBean id="form1" class="com.cgsl.neura.bean.PharStockIssueHeaderTbl" scope="page" />
<jsp:useBean id="form" class="com.cgsl.neura.bean.PharmacyStockIssueItemTbl" scope="page" />
	<head>

	   <style>
	 	.pointerEvents{
			pointer-events:none !important;
			}
	</style>

		<title>..:: Neura - Pharmacy Stock Return ::..</title>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script>
			function set(target) {
					$('.addPointerEvents').addClass('pointerEvents');
					   setTimeout(function () {
	                 $('.addPointerEvents').removeClass('pointerEvents');
			 	    }, 6000);
					

					document.saveForm.dispatch.value					=	target;
					$('#saveForm').trigger('submit');
			}
			function returningQuantity(){
				var tbllen 		= 	document.saveForm.pharmacyTblLength.value;
				var totReturnAmt =  document.getElementById('returnAmt').value;
				var payingRetAmt =  document.getElementById('amt2').value;
				var count = 0;
				if(parseFloat(payingRetAmt) != parseFloat(totReturnAmt)){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'PAYMENT', 
						message:  'Amount not match in payment mode', 
						timeout:   2000 
					});
					document.getElementById('amt2').value="";
					return false;
				}
				for (var i=1;i<=tbllen;i++){
					if(document.getElementById('returningQty'+i).value == ''){
						count = count + 1;
					}
				}
				if(count > 0 && count == tbllen){
					jQuery.blockUI({ 
			            theme:     true, 
			            title:    'Pharmacy Stock Return', 
			            message:  'Please enter atleast one Returning Quantity.',
			            timeout:   2000 
			        });
					document.getElementById("save").disabled = true;
					return false;
				}
				
			}
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}
		$(function(){
			$(function() {
			   $('#date').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
			});
			 $('#chequeDate2').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
			});
		});
			
			
			// Patient OPD SFS
			function GetValueFromChild(id,firstName,episodeId,epiosdeType,EpsiodeDate,Status) {
				document.getElementById("patientId").value			=	id;
				document.getElementById("episodeId").value			=	episodeId;
			}
			
			function validatepass(value,value1,value2,k) {
				var val					=	value1-value2;
				if(value > val) {
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Pharmacy Stock Return', 
			            message:  'Quantity to Return should be less than Confirmed Quantity',
			            timeout:   2000 
			        });
					document.getElementById('quantityToReturn'+k).value = 	"";
					return false;
				}
				return true;
			}
			
			function validations(target) {
				set(target);
				return true;
			}
			function printBill(printPatientId){
				wind = window.open("Prints/rptPharmacyStockReturnPayment"+printPatientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function print(printPatientId){
				wind = window.open("Prints/PharmacyUnReturnedBillwithoutLogo"+printPatientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function printBillForUnReturnedItems(id){
				var wind1 = "";
				wind1 = window.open("Prints/PharmacyUnReturnedBill"+id+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
			}
			function printBillForReturnedItems(idReturn){
				var wind1 = "";
				wind1 = window.open("Prints/PharmacyReturnedBill"+idReturn+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
				var wind2 = "";
				wind2 = window.open("Prints/PharmacyReturnedBillwithout"+idReturn+".pdf","Report1","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind2.window.focus();
			}
			  function loadValues(){
					<%	if(request.getAttribute("pdfUnReturnedId1") != null){	
						String id = request.getAttribute("pdfUnReturnedId1").toString(); %>
						print('<%=id%>');
				<%	}	%>
			  }
			$(document).ready(function () {
				$('#saveForm').validationEngine();
				// Prevent form submission when "Enter" key is pressed
				$('#saveForm').on('keydown', function(e) {
					//alert(e.key);
					if (e.key === 'Enter') { 
						if ($('#save').is(':focus')) {
							 
								e.preventDefault(); 
								set('savePharmacyStockReturnWithVat');
							} else {
								e.preventDefault();
							}
					}
				});
		<%		if(request.getAttribute("status") != null) {
					String status 		=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Pharmacy Stock Return', 
			            message:  '<%=status%>',
			            timeout:   2000 
			        });
		<%		} 	%>
		
			<%	if(request.getAttribute("finalPrintPatientId") != null){	
					String id = request.getAttribute("finalPrintPatientId").toString(); %>
					printBill('<%=id%>');
			<%	}	%>
			
			<%	if(request.getAttribute("pdfUnReturnedId") != null){%>
					printBillForUnReturnedItems('<%=request.getAttribute("pdfUnReturnedId").toString()%>');
			<%	}	%>
			<%	if(request.getAttribute("pdfReturnedId") != null){%>
		            printBillForReturnedItems('<%=request.getAttribute("pdfReturnedId").toString()%>');
            <%	}	%>
			
			<%if(request.getAttribute("status")!=null){
						String status =(String)request.getAttribute("status"); 
						if(request.getAttribute("printPatientId")!=null){
						String id = request.getAttribute("printPatientId").toString();
						%>
						$('<div></div>').appendTo('body')
							.html('<div><h5><%=status%> <br> Do you want to print for Return Bill?</h5></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									Close: function () {
										$(this).dialog("close");
									},
									Print: function () {
										document.getElementById("printPatientId").value='<%=request.getAttribute("printPatientId")%>'; 
										document.getElementById("printReturnId").value='<%=request.getAttribute("returnedId")%>';
										document.saveForm.dispatch.value	=	'printReturnBill';
										$("#saveForm")[0].submit();
										$(this).dialog("close");
									}
								},
								close: function (event, ui) {
									$(this).remove();
								}
						});
					<%}else{%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Pharmacy Stock Return', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			    <% 	 }
				}  	%>
				loadValues();
			});
			
			function addRowToTable(){
				var billingNo=document.getElementById("billingNo").value;
				var patientId=document.getElementById("patientId").value;
				var patientName=document.getElementById("patientName").value;
				//alert(drugsID);
				$.ajax({
						type: "POST",
						url: "ajaxAction.do?dispatch=getSpPharmacyStockRetrieve&billingNo="+billingNo+"&patientId="+patientId+"&patientName="+patientName,
						dataType:"json",
						success: function(data){
							if(data.Messages.length){
								$.each(data.Messages, function(i,small){
									$.each(small, function(property, cheif) {
										//console.log("property----"+property);
										if(property=="drugsArray"){
											resetLineItem();
											if(cheif!=null && cheif.length){
												$.each(cheif, function(s,data){
												    //resetLineItem();
													addPharmacyRowsFromAjax(data);
												});	
											}
										}
										if(property=="amountDetails"){
											if(cheif!=null && cheif.length){
												$.each(cheif, function(s,data){
												
													// document.getElementById("totRetAmount").value = data.totAmount;
													// document.getElementById("retDiscAmt").value   = data.discAmt;
													// document.getElementById("netAmt").value    = data.netAmt;
													// document.getElementById("vatAmt").value    = data.vatAmt;
												});	
											}
										}
										if(property=="status"){
											if(cheif!=null && cheif.length!=""){
												$.each(cheif, function(s,data){
													jQuery.blockUI( { 
											            theme:     true, 
											            title:    'Pharmacy Stock Return', 
											            message:   data.status,
											            timeout:   3000 
											        });
												});	
											}
										}
									});	
								});
							}
						}
					});
									
			}
			
		
			function addPharmacyRowsFromAjax(data) {
				var rateWithOutGst =0.0;
				var mrpp=0.0;
				var gst =0.0;
				var tp = 100.0;
				if(data.mrp!=null && data.mrp !=""){
					 mrpp =  data.mrp;
					 gst = 100+data.cgstPer+data.sgstPer+data.igstPer;
					 rateWithOutGst  =	 (mrpp/gst)*tp;
					
				}
				//alert(rateWithOutGst);
				var tbl 		= 	document.getElementById('pharmacyTbl');
				var lastRow 	= 	tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration 	= 	lastRow;
				var row 		= 	tbl.insertRow(lastRow);  
				if(iteration == 1){
					billingNo	=	document.getElementById("billingNo").value;
					patientId	=	document.getElementById("patientId").value;
				}
				billingNo		=	data.billingNo;	
				document.getElementById("billNo").value = billingNo;
				patientId		=	data.patientId;	
				document.getElementById("patId").value = patientId;
				
				// var cell0 		= 	row.insertCell(0);
				// var el0 		= 	document.createElement('input');
				// el0.type 		= 	'Checkbox';
				// el0.name 		= 	'pharmacyCheck' + iteration;
				// el0.id 			= 	'pharmacyCheck' + iteration;
				// el0.checked		=	"true";
				// cell0.appendChild(el0);
				
				var cell1 		= 	row.insertCell(0);
				var el1 		= 	document.createTextNode(data.drugsId);
				cell1.appendChild(el1); 
				var el11 		= 	document.createElement('Input') ;
				el11.type		=	'hidden';
				el11.name 		= 	'drugsId' + iteration;
				el11.id 		= 	'drugsId' + iteration;
				el11.value		=	data.drugsId;
				cell1.appendChild(el11);
				
				var el11 		= 	document.createElement('Input') ;
				el11.type		=	'hidden';
				el11.name 		= 	'documentId' + iteration;
				el11.id 		= 	'documentId' + iteration;
				el11.value		=	data.matDocId;
				cell1.appendChild(el11);
				
				var el111 		= 	document.createElement('Input') ;
				el111.type		=	'hidden';
				el111.name 		= 	'locationId' + iteration;
				el111.id 		= 	'locationId' + iteration;
				el111.value		=	data.plant;
				/* el111.value		=	data.storageLoc; */
				cell1.appendChild(el111);				
				
				var el112 		= 	document.createElement('Input') ;
				el112.type		=	'hidden';
				el112.name 		= 	'storeId' + iteration;
				el112.id 		= 	'storeId' + iteration;
				el112.value		=	data.storageLoc;
				cell1.appendChild(el112);
				
				var el113 		= 	document.createElement('Input') ;
				el113.type		=	'hidden';
				el113.name 		= 	'movementType' + iteration;
				el113.id 		= 	'movementType' + iteration;
				el113.value		=	data.movType;
				cell1.appendChild(el113);
				
				//cgst
				
				var el110 		= 	document.createElement('Input') ;
				el110.type		=	'hidden';
				el110.name 		= 	'cgstId' + iteration;
				el110.id 		= 	'cgstId' + iteration;
				el110.value		=	data.cgstId;
				cell1.appendChild(el110);
				
				//sgst
				
				var el111 		= 	document.createElement('Input') ;
				el111.type		=	'hidden';
				el111.name 		= 	'sgstId' + iteration;
				el111.id 		= 	'sgstId' + iteration;
				el111.value		=	data.sgstId;
				cell1.appendChild(el111);
				
				//igst
				
				var el112 		= 	document.createElement('Input') ;
				el112.type		=	'hidden';
				el112.name 		= 	'igstId' + iteration;
				el112.id 		= 	'igstId' + iteration;
				el112.value		=	data.igstId;
				cell1.appendChild(el112);
				
				
				var cell2 		= 	row.insertCell(1);
				var el2 		=	document.createTextNode(data.drugsName);
				cell2.appendChild(el2); 
				var el21 		= 	document.createElement('Input') ;
				el21.type		=	'hidden';
				el21.name 		= 	'drugsName' + iteration;
				el21.id 		= 	'drugsName' + iteration;
				el21.value		=	data.drugsName;
				cell2.appendChild(el21);
				
				
				var cell4 		= 	row.insertCell(2);
				var el4 		=	document.createTextNode(data.batchNo);
				cell4.appendChild(el4);	
				var el41 		= 	document.createElement('Input') ;
				el41.type		=	'hidden';
				el41.name 		= 	'batchNo' + iteration;
				el41.id 		= 	'batchNo' + iteration;
				el41.value		=	data.batchNo;
				cell4.appendChild(el41);
				
				var cell5 		= 	row.insertCell(3);
				var el5 		=	document.createTextNode(data.expDate);
				cell5.appendChild(el5);
				var el51 		= 	document.createElement('input') ;
				el51.type		=	'hidden';
				el51.name 		= 	'expDate' + iteration;
				el51.id 		= 	'expDate' + iteration;
				el51.value		=	data.expDate;
				cell5.appendChild(el51); 
				
				var cell6 		= 	row.insertCell(4);
				var el6 		=	document.createTextNode(data.mrp);
				cell6.appendChild(el6);	
				var el61 		= 	document.createElement('input') ;
				el61.type		=	'hidden';
				el61.name 		= 	'mrp' + iteration;
				el61.id 		= 	'mrp' + iteration;
				el61.value		=	data.mrp;
				cell6.appendChild(el61); 				
				
				/* var cell7 		= 	row.insertCell(5);
				var el7 		= 	document.createTextNode(data.stock);
				cell7.appendChild(el7);				
				var el71 		= 	document.createElement('input') ;
				el71.type		=	'hidden';
				el71.name 		= 	'stock' + iteration;
				el71.id 		= 	'stock' + iteration;
				el71.value		=	data.stock;
				cell7.appendChild(el71);	 */			
				
				var el117 		= 	document.createElement('Input') ;
				el117.type		=	'hidden';
				el117.name 		= 	'stock' + iteration;
				el117.id 		= 	'stock' + iteration;
				el117.value		=	data.stock;
				cell6.appendChild(el117);
				
				var cell8 		= 	row.insertCell(5);
				var el8 		= 	document.createTextNode(data.quantity);
				cell8.appendChild(el8);				
				var el81 		= 	document.createElement('input') ;
				el81.type		=	'hidden';
				el81.name 		= 	'drugCfrmQty' + iteration;
				el81.id 		= 	'drugCfrmQty' + iteration;
				el81.value		=	data.quantity;
				cell8.appendChild(el81);	
				
				var cell9 		= 	row.insertCell(6);
				var el9 		= 	document.createTextNode(data.amount);
				cell9.appendChild(el9);				
				var el91 		= 	document.createElement('input') ;
				el91.type		=	'hidden';
				el91.name 		= 	'drugAmount' + iteration;
				el91.id 		= 	'drugAmount' + iteration;
				el91.value		=	data.amount;
				cell9.appendChild(el91);	
				
				
				var cel20 		= 	row.insertCell(7);
				var el10 		=	document.createTextNode(data.retQty);
				cel20.appendChild(el10); 
				var el20 		= 	document.createElement('input'); 
				el20.type		=	'hidden';
				el20.name		=	'retQty'+iteration;
				el20.id			=	'retQty'+iteration;
				el20.value		=	data.retQty;
				cel20.appendChild(el20);
								
				var cel21 		= 	row.insertCell(8);
				var el21 		= 	document.createElement('input'); 
				el21.type		=	'text';
				el21.name		=	'returningQty'+iteration;
				el21.id			=	'returningQty'+iteration;
				el21.setAttribute('class','input_field_medium validate[custom[amount],maxSize[4]]');
				el21.onblur		=	function(){calcPrice(data.mrp, this.value, data.quantity, data.retQty, iteration,rateWithOutGst); };  
// 				el21.onblur		=	function(){calcPrice(data.mrp, this.value, data.quantity, iteration); };  
				el21.maxLength  =    4;
				el21.style.width=	'100%';
				cel21.appendChild(el21);
				
				var cel22 		= 	row.insertCell(9);
				var el22        =   document.createElement("div");
				el22.id			=	"priceText"+iteration;
				el22.name		=	"priceText"+iteration;
				var textNode 	= 	document.createTextNode('');
				el22.appendChild(textNode);
				cel22.appendChild(el22);
				var el24 		= 	document.createElement('input'); 
				el24.type		=	'hidden';
				el24.name		=	'price'+iteration;
				el24.id			=	'price'+iteration;
				cel22.appendChild(el24);
				
			
				var cel23 		= 	row.insertCell(10);
				var el23 		=	document.createTextNode(data.lineItemDiscPer);
				cel23.appendChild(el23); 
				var el21 		= 	document.createElement('input'); 
				el21.type		=	'hidden';
				el21.name		=	'disc'+iteration;
				el21.id			=	'disc'+iteration;
				el21.value		=	data.lineItemDiscPer;
				cel23.appendChild(el21);
				/* //disc per for retial without gst
				var el211 		= 	document.createElement('input'); 
				el211.type		=	'hidden';
				el211.name		=	'discPerRetWitoutGst'+iteration;
				el211.id		=	'discPerRetWitoutGst'+iteration;
				//el211.value		=	data.lineItemDiscPer;
				cel23.appendChild(el211); */
				
				var el118		= 	document.createElement('Input') ;
				el118.type		=	'hidden';
				el118.name 		= 	'discAmt' + iteration;
				el118.id 		= 	'discAmt' + iteration;
				el118.value		=	data.lineItemDiscAmt;
				cel23.appendChild(el118);
				
				/*var el119		= 	document.createElement('Input') ;
				el119.type		=	'hidden';
				el119.name 		= 	'vatPer' + iteration;
				el119.id 		= 	'vatPer' + iteration;
				el119.value		=	data.lineItemVatPer;
				cel23.appendChild(el119);
				
				var el120		= 	document.createElement('Input') ;
				el120.type		=	'hidden';
				el120.name 		= 	'vatAmt' + iteration;
				el120.id 		= 	'vatAmt' + iteration;
				el120.value		=	data.lineItemVatAmt;
				cel23.appendChild(el120);
				
				var el121		= 	document.createElement('Input') ;
				el121.type		=	'hidden';
				el121.name 		= 	'vatAmtForRet' + iteration;
				el121.id 		= 	'vatAmtForRet' + iteration;
				el121.value		=	'';
				cel23.appendChild(el121);*/
				
				var el121		= 	document.createElement('Input') ;
				el121.type		=	'hidden';
				el121.name 		= 	'discAmtForRet' + iteration;
				el121.id 		= 	'discAmtForRet' + iteration;
				el121.value		=	'';
				cel23.appendChild(el121);
				/* //disc amt for retail without gst
				var el121		= 	document.createElement('Input') ;
				el121.type		=	'hidden';
				el121.name 		= 	'discAmtForRetWitOutGst' + iteration;
				el121.id 		= 	'discAmtForRetWitOutGst' + iteration;
				//el121.value		=	'';
				cel23.appendChild(el121); */
				
				//cgst Per
				var cel230 		= 	row.insertCell(11);
				var el230 		=	document.createTextNode(data.cgstPer);
				cel230.appendChild(el230); 
				var el210 		= 	document.createElement('input'); 
				el210.type		=	'hidden';
				el210.name		=	'cgstPer'+iteration;
				el210.id			=	'cgstPer'+iteration;
				el210.value		=	data.cgstPer;
				cel230.appendChild(el210);
				
				var el213		= 	document.createElement('input'); 
				el213.type		=	'hidden';
				el213.name		=	'cgstAmt'+iteration;
				el213.id			=	'cgstAmt'+iteration;
				//el213.value		=	data.cgstAmt;
				cel230.appendChild(el213);
				
				
				
				//sgstper
				var cel231 		= 	row.insertCell(12);
				var el231 		=	document.createTextNode(data.sgstPer);
				cel231.appendChild(el231); 
				var el211 		= 	document.createElement('input'); 
				el211.type		=	'hidden';
				el211.name		=	'sgstPer'+iteration;
				el211.id			=	'sgstPer'+iteration;
				el211.value		=	data.sgstPer;
				cel231.appendChild(el211);
				
				var el214		= 	document.createElement('input'); 
				el214.type		=	'hidden';
				el214.name		=	'sgstAmt'+iteration;
				el214.id			=	'sgstAmt'+iteration;
				//el214.value		=	data.sgstAmt;
				cel231.appendChild(el214);
				
				
				
				//igst
				var cel232 		= 	row.insertCell(13);
				var el232 		=	document.createTextNode(data.igstPer);
				cel232.appendChild(el232); 
				var el2112		= 	document.createElement('input'); 
				el2112.type		=	'hidden';
				el2112.name		=	'igstPer'+iteration;
				el2112.id			=	'igstPer'+iteration;
				el2112.value		=	data.igstPer;
				cel232.appendChild(el2112);
				
				var el215		= 	document.createElement('input'); 
				el215.type		=	'hidden';
				el215.name		=	'igstAmt'+iteration;
				el215.id			=	'igstAmt'+iteration;
				//el215.value		=	;
				cel232.appendChild(el215);
				//itemwise rate amt without gst
				var el2151		= 	document.createElement('input'); 
				el2151.type		=	'hidden';
				el2151.name		=	'rate'+iteration;
				el2151.id		=	'rate'+iteration;
				el2151.value	=	rateWithOutGst.toFixed(2);
				cel232.appendChild(el2151);
				
				
				
				var cel25 		= 	row.insertCell(14);
				var el25 		= 	document.createElement('textarea'); 
				el25.type		=	'textarea';
				el25.name		=	'reasonForReturn'+iteration;
				el25.id			=	'reasonForReturn'+iteration;
				el25.style.width=	'100%';
				el25.rows		=	"1";
				el25.cols		=	"50";
				cel25.appendChild(el25);
				
				document.saveForm.pharmacyTblLength.value				=	iteration;
				
				
			}
			
			function calcPrice(mrpVal, returningQnty, issueQty, retQty, lineItem,rateWithOutGst){
				// if(document.getElementById('pharmacyCheck'+i).checked) {
				document.getElementById("save").disabled = false;
				net	=	0.0;
				if(parseFloat(returningQnty)<=parseFloat(0.0) || isNaN(returningQnty) || returningQnty.includes(".") ){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Pharmacy Stock Return', 
						message:  'Enter valid Return Qty',
						timeout:   2000 
					});
					document.getElementById("returningQty"+lineItem).value = '';
					document.getElementById("price"+lineItem).value = '';
					document.getElementById("priceText"+lineItem).innerHTML ='';
					document.getElementById("returningQty"+lineItem).focus();
					return false;
				}
				if(returningQnty == ''){
					document.getElementById("price"+lineItem).value = '';
					document.getElementById("priceText"+lineItem).innerHTML = '';
					$('#reasonForReturn'+lineItem).removeClass('validate[required]');
				}
				if(!isNaN(returningQnty) && returningQnty != ''){
					var totRetQty	=	0;
					if(!isNaN(retQty)){
						totRetQty	=	parseInt(returningQnty)	+	parseInt(retQty) ;
					}					
					if(parseInt(returningQnty)	>	parseInt(issueQty) || parseInt(totRetQty)	>	parseInt(issueQty)){
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Pharmacy Stock Return', 
							message:  'Total Retnd Qty should not be greater than Issue Quantity',
							timeout:   3000 
						});
						document.getElementById("returningQty"+lineItem).value = '';
						document.getElementById("price"+lineItem).value = '';
						document.getElementById("priceText"+lineItem).innerHTML ='';
						document.getElementById("returningQty"+lineItem).focus();
						return false;
					}else{
						$('#reasonForReturn'+lineItem).addClass('validate[required]');
						document.getElementById("price"+lineItem).value = (mrpVal * returningQnty).toFixed(2);
						document.getElementById("priceText"+lineItem).innerHTML = (mrpVal * returningQnty).toFixed(2);
						//var vatAmt	=	document.getElementById("vatAmt"+lineItem).value;
						//var vatPer	=	document.getElementById("vatPer"+lineItem).value;
						/*if(vatAmt!=''){
							document.getElementById("vatAmtForRet"+lineItem).value	=	((parseFloat(vatAmt)/issueQty)*returningQnty).toFixed(2);
						}*/
						gstCalculation(lineItem,issueQty,returningQnty);
						 if(document.getElementById("disc"+lineItem).value!=""){
							gstRevCalAfterDis(lineItem);
						}
						 
						
					}
				}
				calcAmt();
				// }
			}
			
			function balance(){
			var  value	=	document.getElementById("paymentType").value;
			//alert(value);
			if(value	==	"IPRC"){
				var due		=	parseFloat(document.getElementById("dueAmount").value);
				var pay		=	parseFloat(document.getElementById("payingAmount").value);
				if(due	==	pay){
					return true;
				}else{
					//alert("sds");	
					 jQuery.blockUI({ 
							theme:     true, 
							title:    'Payment', 
							message:  'Paying amount and due amount not match', 
							timeout:   2000 
						});
					return false;
				}
				//alert();
			}	
		}
			function gstRevCalAfterDis(iteration){
				var tot = document.getElementById('price'+iteration).value;
				var discAmt = document.getElementById("discAmtForRet"+iteration).value;
				var cgstPer =document.getElementById('cgstPer'+iteration).value;
				var sgstPer = document.getElementById('sgstPer'+iteration).value;
				var igstPer = document.getElementById('igstPer'+iteration).value;
				
				var cgst=0.0;
				var sgst=0.0;
				var igst=0.0;
				if(!isNaN(igstPer) && igstPer != null && igstPer != ''){
					igst = parseFloat(igstPer);
				}
				if(!isNaN(sgstPer) && sgstPer != null && sgstPer != ''){
					sgst = parseFloat(sgstPer);
				}
				if(!isNaN(cgstPer) && cgstPer != null && cgstPer != ''){
					cgst = parseFloat(cgstPer);
				}
				var  gst = 100+cgst+sgst+igst;
				var finAmt = ((tot-discAmt)/gst)*100;
				//alert("totamtwitgst--"+totamtwitgst+"-discAmtwitgst--"+discAmtwitgst+"-gst--"+gst+"-finAmt--"+finAmt);
			
				document.getElementById('cgstAmt'+iteration).value	=	(((finAmt)*document.getElementById('cgstPer'+iteration).value)/100).toFixed(2);
				document.getElementById('sgstAmt'+iteration).value	=	(((finAmt)*document.getElementById('sgstPer'+iteration).value)/100).toFixed(2);
				document.getElementById('igstAmt'+iteration).value	=	(((finAmt)*document.getElementById('igstPer'+iteration).value)/100).toFixed(2);
			}
			function gstCalculation(lineItem,issueQty,returningQnty){
						 var discAmnt	=	document.getElementById("discAmt"+lineItem).value;
						if(discAmnt!=""){
							document.getElementById("discAmtForRet"+lineItem).value	=	((parseFloat(discAmnt)/issueQty)*returningQnty).toFixed(2);
						}  
						var disc =document.getElementById("discAmtForRet"+lineItem).value;
						var pric = document.getElementById("price"+lineItem).value;
						var  result= parseFloat(pric).toFixed(2)-parseFloat(disc).toFixed(2);
						
						var qty = document.getElementById('returningQty'+lineItem).value;
						var rateAmt = document.getElementById('rate'+lineItem).value;
						var val = qty * rateAmt;
						
						var cgstretamt = (parseFloat(val).toFixed(2)*document.getElementById('cgstPer'+lineItem).value)/100;
						var sgstretamt = (parseFloat(val).toFixed(2)*document.getElementById('sgstPer'+lineItem).value)/100;
						var igstretamt = (parseFloat(val).toFixed(2)*document.getElementById('igstPer'+lineItem).value)/100;
						document.getElementById('cgstAmt'+lineItem).value	=	parseFloat(cgstretamt).toFixed(2);
						document.getElementById('sgstAmt'+lineItem).value	=	parseFloat(sgstretamt).toFixed(2);
						document.getElementById('igstAmt'+lineItem).value	= parseFloat(igstretamt).toFixed(2);
			}
			function calcAmt(){
			
				var tbllen 		= 	document.saveForm.pharmacyTblLength.value;
				document.getElementById('returnAmt').value 				=	0;
				var tableDisplay	=	0;	
				var totVatAmt=0.0;
				var totRetAmt=0.0;
				var totRetDiscAmt=0.0;
				var cgstAmt = 0.0;
				var sgstAmt = 0.0;
				var igstAmt = 0.0;
				var FinalGstAmt =0.0;
				var totSgstAmt =0.0;
				var totCgstAmt =0.0;
				var totIgstAmt =0.0;
				for (i=1;i<=tbllen;i++){
					// alert("ite"+igstitemAmt);					
					 var discAmttmp = document.getElementById('discAmt'+i).value;
					var retrngQty	=	document.getElementById('returningQty'+i).value;	
					 var cgstitemAmt = document.getElementById('cgstAmt'+i).value;
					 var sgstitemAmt = document.getElementById('sgstAmt'+i).value;
					 var igstitemAmt = document.getElementById('igstAmt'+i).value;
						
					if(retrngQty != "" && !isNaN(retrngQty) && !isNaN(document.getElementById('price'+i).value)) {
						totRetAmt		=	totRetAmt + parseFloat(document.getElementById('price'+i).value);
						document.getElementById('totRetAmount').value		=	totRetAmt.toFixed(2);
						if(!isNaN(document.getElementById('discAmtForRet'+i).value) && document.getElementById('discAmtForRet'+i).value!=""){
							totRetDiscAmt = totRetDiscAmt + (parseFloat(document.getElementById('discAmtForRet'+i).value));
						}else{
							totRetDiscAmt = totRetDiscAmt ;
						}
						if(cgstitemAmt!=""){
							totCgstAmt		=	parseFloat(totCgstAmt)	+	parseFloat(cgstitemAmt);
						}
						if(sgstitemAmt!=""){
							totSgstAmt		=	parseFloat(totSgstAmt)	+	parseFloat(sgstitemAmt);
						}
						if(igstitemAmt!=""){
							totIgstAmt		=	parseFloat(totIgstAmt)	+	parseFloat(igstitemAmt);
						}
						//alert("1===="+totCgstAmt+"-----"+totSgstAmt+"======"+totIgstAmt);
						FinalGstAmt =(totCgstAmt+totSgstAmt+totIgstAmt);
						//alert("55555555--------"+FinalGstAmt);
					}
						
				}
				if(!isNaN(totRetDiscAmt) && totRetDiscAmt != ""){
					document.getElementById('retDiscAmt').value			=  totRetDiscAmt.toFixed(2);
				}else{
					document.getElementById('retDiscAmt').value			=  0;
				}
				document.getElementById('GSTAmt').value		=	parseFloat(FinalGstAmt).toFixed(2);
				if( !isNaN(totRetAmt) && totRetAmt>=0){
					if(totRetDiscAmt!="" && !isNaN(totRetDiscAmt)){
						document.getElementById('returnAmt').value=Math.round(totRetAmt-totRetDiscAmt).toFixed(2);
						document.getElementById('amt2').value = Math.round(totRetAmt-totRetDiscAmt).toFixed(2);
					}else{
						document.getElementById('returnAmt').value=Math.round(totRetAmt).toFixed(2);
						document.getElementById('amt2').value = Math.round(totRetAmt).toFixed(2);
					}
				}
			}
			
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#billingNo" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchTempPharBill",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 400
						});					
						},		
					select: function( event, ui ) {
						$( "#patientId" ).val( ui.item.patientId );
						$( "#patientName" ).val( ui.item.patientName );
						$( "#billingNo" ).val( ui.item.billingNo );
						document.getElementById("patientId").readOnly=true;
						document.getElementById("billingNo").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							document.getElementById("patientName").value='';
							document.getElementById("billingNo").value='';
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
					.append( "<a>" + item.billingNo+ "-" + item.patientId + "-" + item.patientName +"</a>" )
					.appendTo( ul );
					
				};	
			});
			
			function resetBillValue(){
				document.getElementById("billingNo").value='';
				document.getElementById("billingNo").readOnly=false;
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("patientName").value='';
				document.getElementById("patientName").readOnly=false;
				document.getElementById("save").disabled = false;
				/* document.getElementById("netAmt").value='';
				document.getElementById("netAmt").readOnly=false; */
			}
			
			function resetValues(){
				var table = document.getElementById("pharmacyTbl");
				for(var i = 1;i<=table.rows.length-1;i++){
					document.getElementById("returningQty"+i).value='';
					document.getElementById("reasonForReturn"+i).value='';
				}
				document.getElementById("totRetAmount").value='';
				document.getElementById("retDiscAmt").value='';
				document.getElementById("returnAmt").value='';
				document.getElementById("amt2").value='';
				document.getElementById("chequeDate2").value='';
				
				document.getElementById("billingNo").readOnly=false;
				document.getElementById("save").disabled = false;
			}
			function resetLineItem(){
				var table = document.getElementById("pharmacyTbl");
				for(var i = table.rows.length - 1; i > 0; i--){
					table.deleteRow(i);
				}
				/* document.getElementById("billingNo").value='';
				document.getElementById("billingNo").readOnly=false;
				document.getElementById("patientId").value='';
				document.getElementById("patientId").readOnly=false;
				document.getElementById("patientName").value='';
				document.getElementById("patientName").readOnly=false; */
				document.getElementById("totRetAmount").value='';
				document.getElementById("retDiscAmt").value='';
				document.getElementById("returnAmt").value='';
				document.getElementById("billingNo").readOnly=false;
				document.getElementById("save").disabled = false;
			}	
			function netRetAmtCalc(){
				var retAmt		=	document.getElementById("returnAmt").value;
				//var adjRetAmt	=	document.getElementById("adjRetAmt").value;
				// if(!isNaN(retAmt) && !isNaN(adjRetAmt) && retAmt != null && adjRetAmt != null && retAmt != '' && adjRetAmt != ''){
					netReturnAmt();
				// }
				// else{
					// jQuery.blockUI( { 
			            // theme:     true, 
			            // title:    'Pharmacy Stock Return', 
			            // message:  'Please Enter Valid Amount',
			            // timeout:   2000 
			        // });
					// //document.getElementById("returnAmt").value = '';
					// document.getElementById("adjRetAmt").value = '';
					// document.getElementById("netRetAmt").value = '';
				// }
			}
			function billNoValidate(){
				var tbl 	= document.getElementById("pharmacyTbl");
				var row	=	tbl.rows.length;
				if(row != 0){
					//alert('bill valid')
					$('#billingNo').removeClass('validate[required]');
				}				
			}	



      function paymentModeSelectInitial(){
		
		//alert("paymentModeSelectInitial**********");
		//alert('payment mode:'+document.getElementById("paymentMode2").value);
		if(document.getElementById("paymentMode2").value=='1001'){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="none";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1002' || document.getElementById("paymentMode2").value=='1003'){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="table";
			document.getElementById("cardNumber2").style.display="table";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="table";
			document.getElementById("batchNo2").style.display="table";
			document.getElementById("approvalNo2").style.display="table";
			document.getElementById("tid2").style.display="table";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1004' || document.getElementById("paymentMode2").value=='1005'){
			//alert('cheque');
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="table";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1006' ){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="table";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="table";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}else{
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNo2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="none";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}		
	}
function changeMandotory(value){
				
			if(value==1002 || value==1006){	
			
				$('#remarks2').toggleClass("validate[optional]");
			}else{
				$('#remarks2').addClass("validate[optional]");
			}
			/* if(value==1001 || value==1002 || value==1003  || value==1004 || value==1005){
				$('#tid2').removeClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
				
			}else{
				$('#tid2').addClass("validate[required, custom[onlyNumbers,minSize[10],maxSize[10]]]");
			} */
			if(value==1004 || value==1005){
				//alert(value);
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
				$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[optional]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[optional]");
				$('#chequeDate2').addClass("validate[optional,text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[required,maxSize[9]]");
				$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[3],maxSize[10]]]");
			}
			else if(value==1002 || value==1003 ){
				//alert("rk");
				//alert(value);
				//$('#amt').show();
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[required]");
				$('#cardNumber2').addClass("validate[required, custom[onlyNumbers,maxSize[16]]]");
				$('#bank2').addClass("validate[required]");
				$('#cardType2').addClass("validate[optional]");
				$('#batchNo2').addClass("validate[optional]");
				$('#approvalNo2').addClass("validate[optional],custom[onlyNumbers,minSize[1],maxSize[10]]]");
				$('#chequeDate2').addClass("validate[required, text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[optional]");
				$('#remove').addClass("validate[optional]");
				$('#tid2').addClass("validate[optional, custom[onlyNumbers,minSize[3],maxSize[5]]]");
			}
			else if(value==1001 || 1007){
				//alert(value);
				//$('#amt').show();
				$('#amt2').addClass("validate[required,custom[amount]]");
				//$('#holderName2').addClass("validate[optional,custom[onlyLetterSp]]");
				//$('#cardNumber2').addClass("validate[optional, custom[onlyNumbers,maxSize[16]]]");
				//$('#bank2').addClass("validate[optional]");
				//$('#cardType2').addClass("validate[optional]");
				//$('#batchNo2').addClass("validate[optional]");
				//$('#approvalNo2').addClass("validate[optional]");
				//$('#chequeDate2').addClass("validate[required, text-input datepicker]");
				//$('#chequeNeftRno2').addClass("validate[optional]");
				//$('#remove').addClass("validate[optional]");
				//$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[10],maxSize[10]]]");
			}
			
		}	
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Pharmacy Stock Return </h3>    
				</div>
				<form id="saveForm" name="saveForm" action="pharmacyStockReturnAction.do" method="post">
					<table width="100%" border="0">
						<tr>
							<td align="right" width="40%">Billing No.<span class="mandatory">*</span></td>
							<td width="60%"><input type="text" id="billingNo" name="billingNo" size="40" class="input_field_medium validate[required]" />
								<input type="button" id="billClear" name="billClear" value="Clear" onclick="resetBillValue();resetLineItem();$('#saveForm').validationEngine('hide');"/>
							</td>
						</tr>
						<tr>
							<td align="right" width="40%">Patient Id</td>
							<td width="60%">
							<input type="text" name="patientId" id="patientId" class="input_field_medium " readonly  />
							</td>
						</tr>
						<tr>
							<td align="right" width="40%">Patient Name</td>
							<td width="60%">
							<input type="text" id="patientName" name="patientName" class="input_field_medium" readonly />
							</td>
						</tr>
						<tr>
							<th align="right" colspan="2">
 								<input type="button" id="search" name="search" value="Search" onclick="addRowToTable()" /> 
								<input type="button" name="reset" id="reset" value="Reset" onclick="resetValues();$('#saveForm').validationEngine('hide');" >
							</th>
						</tr>
						<tr align="center">
							<td colspan="2" align="left"><fieldset class="step"><legend>Drug Details</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="2">
								<div style="width:100%; height:200px; overflow:scroll;">
									<table border="0" id="pharmacyTbl" name="pharmacyTbl">
										<tr class="hder">
											<!--td width="5%">Check</td-->
											<td width="10%"style="display:none;">Episode Id</td>
											<td width="10%">Drugs Id</td>
											<td width="18%">Drugs Name</td>
											<td width="5%">Batch No.</td>
											<td width="5%">Exp Date</td>
											<td width="5%">MRP</td>
											<!--  <td width="10%">Stock</td>-->
											<td width="5%">Issue Qty</td>
											<td width="5%">Amount</td>
											<td width="5%">Returned Quantity</td>
											<td width="5%">Returning Quantity</td>
											<td width="5%">Price</td>
											<td width="5%">Discount(%)</td>
											<td width="5%">CGST(%)</td>
																						
											<td width="5%">SGST(%)</td>
											
											<td width="5%">IGST(%)</td>	
												
											<td width="40%">Reason for Return</td>
										</tr>
									</table>
									<input type="hidden" name="pharmacyTblLength" id="pharmacyTblLength" value=""/>
								</div>
							</td>
						</tr>
						<tr>
							<td colspan="4">
								<table id="paymentTbl" name="paymentTbl" border="0" width="100%">
									<tr id="returnCalc1">
										<td align="right" width="40%">Total Return Amount</td>
										<td width="60%">
										<input type="text" id="totRetAmount" name="totRetAmount" class="input_field_medium" readonly />
										</td>
									</tr>
									<tr id="returnCalc2">
										<td align="right" width="40%">Return Discount Amount</td>
										<td width="60%">
										<input type="text" id="retDiscAmt" name="retDiscAmt" class="input_field_medium" readonly />
										</td>
									</tr>
									<tr  id="returnCalc4">
										<td align="right" width="40%">Return Amount</td>
										<td width="60%">
										<input type="text" id="returnAmt" name="returnAmt" class="input_field_medium" readonly />
										</td>
									</tr>
									<!--tr id="returnCalc5">
										<td align="right" width="40%">Adj Return Amt</td>
										<td width="60%">
										<input type="text" id="adjRetAmt" name="adjRetAmt" class="input_field_medium"  onblur="netRetAmtCalc();" />
										</td>
									</tr>
									<tr id="returnCalc6">
										<td align="right" width="40%">Net Return Amt</td>
										<td width="60%">
										<input type="text" id="netRetAmt" name="netRetAmt" class="input_field_medium"  />
										</td>
									</tr-->
									
									
									
									
									
									<tr>
									<td colspan="7">
										<table width="100%" border="0" id="paymentTbl">
											<tr align="center">
												<td colspan="13" align="left"><fieldset class="step"><legend>Payment Details</legend></fieldset></td>
											</tr>
											<tr class="hder">
												<td width="10%">Payment Mode<span class="mandatory">*</span></td>
												<td width="5%">Amount<span class="mandatory">*</span></td>
												<td width="10%">Card Holder Name<span class="mandatory">*</span></td>
												<td width="10%">Card Number<span class="mandatory">*</span></td>
												<td width="8%">Bank<span class="mandatory">*</span></td>
												<td width="8%">Card Type</td>
												<td width="6%">Batch Number</td>
												<td width="7%">Invoice No.</td>
												<td width="7%" class="invoice">TID</td>
												<td width="6%" >Date<span class="mandatory">*</span></td>
												<td width="7%">Cheque/NEFT R.No.<span class="mandatory">*</span></td>
												<td width="6%"class="amd">Remarks</td>
												<td width="5%">Delete</td>
											</tr>
											<tr>
												<td align="center">
													<select name="paymentMode2" id="paymentMode2" onChange="paymentModeSelectInitial();changeMandotory(this.value);" class="input_field_mdropdown validate[required]">
														<option  value="" >Select</option>
															<% try{
																 Hashtable ht			=	util.getPaymentModeList() ;
																 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																 Integer id				=	0;
																 String desc			=	"";
																 for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	if(desc.equalsIgnoreCase("cash")){%>
																		<option value="<%=id%>"  selected="selected"> <%=desc%></option>
																	<%}else{%>
																	
																		<option value="<%=id%>" > <%=desc%></option>
																	<%}
															    }	
															}catch(Exception ex){
																ex.printStackTrace();
															} %>
															<script>
																/* if(document.getElementById("totalBillAmount").value>=200000){
																	document.getElementById("paymentMode2").value="";
																	$("#paymentMode2 option[value='"+1001+"']").attr("disabled","disabled");
																} */
															</script>
													</select>
												</td>
												<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" class="input_field_medium validate[required,custom[amount]]" style="direction:RTL;"   /></td>
												<td align="center"><input type="text"  name="holderName2" id="holderName2" maxlength="40" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]"  style="display:none"/></td>
												<td align="center"><input type="text" name="cardNumber2" id="cardNumber2"  maxlength="16" class="input_field_medium validate[required,custom[onlyNumbers],minSize[4],maxSize[16]]" style="display:none"/></td>
												<td align="center"><select id="bank2" name="bank2"  class="input_field_medium validate[required]" style="display:none">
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
												<%			}
														} catch (Exception ex) {
															ex.printStackTrace();
														}%>
													</select>
												</td>
												<td align="center"><select id="cardType2" name="cardType2"  style="display:none">
														<option value="" >Select</option>
														<option value="VISA" >VISA CARD</option>
														<option value="VISAELECTRON" >VISA ELECTRON</option>
														<option value="MASTERCARD" >MASTER CARD</option>
														<option value="MAESTRO" >MAESTRO</option>
														<option value="CIRRUS">CIRRUS</option>
														<option value="AMERICANEXPRESS">AMERICAN EXPRESS</option>
													</select>
												</td>
												<td align="center"><input type="text" name="batchNo2" id="batchNo2"  style="display:none"/></td>
												<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" class="input_field_medium validate[optional, custom[onlyNumbers,minSize[1]]]" style="display:none"/></td>
												<td align="center"><input type="text" name="tid2" id="tid2" class="input_field_medium validate[optional, custom[onlyNumbers,minSize[3]]]" style="display:none"/></td>
												<td align="center"><input type="text" name="chequeDate2" id="chequeDate2" placeholder="DD/MM/YYYY" size="7"  readOnly> </td>										
												<td align="center"><input type="text" name="chequeNeftRno2" id="chequeNeftRno2"  type="String" style="display:none"/></td>
												<td align="center"><input type="text" name="remarks2" id="remarks2"  style="display:none"/></td>
												
												<td align="center"></td>
											</tr>
										</table>
									</td>
								</tr>
									
									
									
									
									
								</table>
							</td>
							
							<!--td colspan="4">
								<table id="paymentTbl" name="paymentTbl" border="0" width="100%">
									<tr id="returnCalc1">
										<td align="right" width="40%">Total Amount</td>
										<td width="60%">
										<input type="text" id="totAmount" name="totAmount" class="input_field_medium" readonly />
										</td>
									</tr>
									<tr id="returnCalc2">
										<td align="right" width="40%">Disc Amount</td>
										<td width="60%">
										<input type="text" id="discAmt" name="discAmt" class="input_field_medium" readonly />
										</td>
									</tr>
									<tr id="returnCalc2a">
										<td align="right" width="40%">Disc LineItem Total Amount</td>
										<td width="60%">
										<input type="text" id="vatAmt" name="vatAmt" class="input_field_medium" readonly />
										</td>
									</tr>
									<tr id="returnCalc3">
										<td align="right" width="40%">Net Amount</td>
										<td width="60%">
										<input type="text" id="netAmt" name="netAmt" class="input_field_medium" readonly />
										</td>
									</tr>
									<tr  id="returnCalc4">
										<td align="right" width="40%">Return Amount</td>
										<td width="60%">
										<input type="text" id="returnAmt" name="returnAmt" class="input_field_medium" readonly />
										</td>
									</tr>
									<tr id="returnCalc5">
										<td align="right" width="40%">Adj Return Amt</td>
										<td width="60%">
										<input type="text" id="adjRetAmt" name="adjRetAmt" class="input_field_medium"  onblur="netRetAmtCalc();" />
										</td>
									</tr>
									<tr id="returnCalc6">
										<td align="right" width="40%">Net Return Amt</td>
										<td width="60%">
										<input type="text" id="netRetAmt" name="netRetAmt" class="input_field_medium"  />
										</td>
									</tr>
								</table>
							</td-->
						</tr>
						
						<tr>
							<th align="right" colspan="2">
								<input type="button" id="save" name="save" value="Save" class="addPointerEvents" onclick="returningQuantity();set('savePharmacyStockReturnWithVat');billNoValidate();" />
								<input type="button" name="reset" id="reset" value="Reset" onclick="resetValues();$('#saveForm').validationEngine('hide');"  >
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="qtyvalue" name="qtyvalue"/>
								<input type="hidden" id="revalue" name="revalue"/>
								<input type="hidden" id="GSTAmt" name="GSTAmt"/>
								<input type="hidden" id="billingId" name="billingId"/>
								<input type="hidden" id="billNo" name="billNo"  value="<%form1.getReceiptId();%>"/>
								<input type="hidden" id="patId" name="patId"/>
								<input type="hidden" id="printPatientId" name="printPatientId"/>
								<input type="hidden" id="printReturnId" name="printReturnId"/>
							</th>
						</tr>
					</table>
				</form>
			</div>
		</div>
	</body>