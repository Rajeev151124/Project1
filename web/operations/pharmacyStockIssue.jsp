<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.PharmacyStockIssueItemTbl"%>
<%@ page import="com.cgsl.neura.bean.DrugsVo"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%Utility util = Utility.getInstance(); %>
<%	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdfTime=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
  	SimpleDateFormat sdfDB=	new SimpleDateFormat("yyyy-MM-dd");
  	TokenProcessor tp		=	TokenProcessor.getInstance();
	tp.saveToken(request);
	String empName			=	"";
	String loginUserStore	=  "";
    HttpSession userSession	=	request.getSession(false);
    if(userSession.getAttribute("LoginDetails") != null) {
		UserProfilesTbl user			=	(UserProfilesTbl)userSession.getAttribute("LoginDetails");
		if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getFirstName()!=null){
			empName	=	user.getEmpDetailsTbl().getFirstName();
		}
		if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getLastName()!=null){
			empName	=	empName+" "+user.getEmpDetailsTbl().getLastName();
		}
		if(user!=null && user.getMasterStoreTbl()!=null && user.getMasterStoreTbl().getStoreId()!=null  ){
			loginUserStore 			= 	user.getMasterStoreTbl().getStoreId().toString();
			//System.out.println("************loginUserStore*******"+loginUserStore);
		}
	 }
      
		
	
%>

<jsp:useBean id="form" class="com.cgsl.neura.bean.PharmacyStockIssueItemTbl" scope="page" />
<jsp:useBean id="formOPD" class="com.cgsl.neura.bean.DrugsVo" scope="page" />
	<head>
		<style>
                .pointerEvents{
                pointer-events:none !important;
                }
                .tblFooters {
					FONT-WEIGHT: normal; BACKGROUND: #d3dce3; COLOR: #000000
				}
		        .highRiskColor {
					color: #FFFFFF;
					background-color: Red;
					font-weight: bold;
				}
				.laslColor {
					color: #FFFFFF;
					background-color: Blue;
					font-weight: bold;
				}
				.antiBioColor {
					color: #FFFFFF;
					background-color: Orange;
					font-weight: bold;
				}
		</style>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>		
		<script>
			function set(target) {
				$('.addPointerEvents').addClass('pointerEvents');
                                   setTimeout(function () {
                    $('.addPointerEvents').removeClass('pointerEvents');
                                }, 3000);
				document.saveForm.dispatch.value				=	target;
				$('#saveForm').trigger('submit');
			}
			function isNumberKey(evt){
				var charCode = (evt.which) ? evt.which : evt.keyCode;
				if (charCode != 46 && charCode > 31 && (charCode < 48 || charCode > 57))
				return false;
				return true;
			}
			function PopupCenter(pageURL, title,w,h,criteria) {
				var pageURL				=	""+pageURL+"?criteria="+criteria;
				var left 				= 	(screen.width/2)-(w/2)+85;
				var top 				= 	(screen.height/2)-(h/2)-32;
				var targetWin 			= 	window.open (pageURL, title, 'toolbar=no, location=no, directories=no, status=no, menubar=no, scrollbars=yes, resizable=no, copyhistory=no, width='+w+', height='+h+', top='+top+', left='+left);
				targetWin.focus();
			}			
			function dynamicCal(iteration) {
			$('#chequeDate'+iteration).datepicker({ 
				minDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true
			});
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
			$('#dateOfBirth').datepicker({
				maxDate: new Date,
				dateFormat: 'dd/mm/yy',
				changeMonth: true,
				changeYear: true
			});
		});//]]>
		//<![CDATA[ 
		$(function(){
			$(function() {
			   $('#cdate').datepicker({dateFormat: 'dd/mm/yy',minDate:0});
			});
		});//]]>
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
				$('#chequeDate2').addClass("validate[required,text-input datepicker]");
				$('#chequeNeftRno2').addClass("validate[required,maxSize[9]]");
				$('#tid2').removeClass("validate[optional, custom[onlyNumbers,minSize[3],maxSize[10]]]");
			}
			else if(value==1002 || value==1003 ){
				//alert("rk");
				//alert(value);
				//$('#amt').show();
				$('#amt2').addClass("validate[required,custom[amount]]");
				$('#holderName2').addClass("validate[required,custom[onlyLetterSp]]");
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
			function addRowToTable(){
				var drugsID			=	document.getElementById("drugsId").value;
				var drugsQuantity	=	document.getElementById("drugsQuantity").value;
				var pickingOption	=	$('input:radio[name=stockPickingStatus]:checked').val();
				
				if(drugsID==""){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pharmacy Stock Issue', 
						message:   'Please Enter Drug Name',
						timeout:   1500 
					});
					return false;
				}else if(pickingOption=="system" && (isNaN(drugsQuantity) || drugsQuantity=="" || parseInt(drugsQuantity)==0)){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pharmacy Stock Issue', 
						message:   'Please Enter a Valid Quantity',
						timeout:   1500 
					});
					return false;
				}
				//alert(drugsID);
				$.ajax({
					type: "POST",
					url: "ajaxAction.do?dispatch=getSpPharmacyStock&id="+drugsID+"&quantity="+drugsQuantity+"&pickingOption="+pickingOption,
					dataType:"json",
					success: function(data){
						if(data.Messages.length){
							$.each(data.Messages, function(i,small){
								$.each(small, function(property, cheif) {
									//console.log("property----"+property);
									if(property=="drugsArray"){
										if(cheif.length){
											//console.log("cheif.length----"+cheif.length);
											$.each(cheif, function(s,data){
											//console.log("property----"+property);
												checkIsExistDrug(data,pickingOption);
												//addPharmacyRowsFromAjax(data,pickingOption);
											});	
										}else{
											jQuery.blockUI( { 
										            theme:     true, 
										            title:    'Pharmacy Stock Issue', 
										            message:   'No Stock in this store with this Material',
										            timeout:   3000 
										        });
										}
									}
									if(property=="status"){
										if(cheif!=null && cheif.length){
											$.each(cheif, function(s,data){
												jQuery.blockUI( { 
										            theme:     true, 
										            title:    'Pharmacy Stock Issue', 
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
			
            function checkIsExistDrug(data,pickingOption){
				if(pickingOption=="system"){ 
					var length = parseInt(document.getElementById('pharmacyTblLength').value);
					var flag = "false";
					if(length>=1){
						for (i=1;i<=length;i++){	
							if(document.getElementById('materialId'+i).value==data.product){
								flag = "true";
							}
						}
					}
				}else{
					var length = parseInt(document.getElementById('pharmacyTblLength').value);
					var flag = "false";
					if(length>=1){
						for (i=1;i<=length;i++){	
							if(document.getElementById('materialId'+i).value==data.product && document.getElementById('batchNo'+i).value==data.batchNo && document.getElementById('expDate'+i).value==data.expDate ){
								flag = "true";
							}
						}
					}
					//addPharmacyRowsFromAjax(data,pickingOption);
				}
				if(flag=="true"){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pharmacy Stock Issue', 
						message:   'Material Already Added, So you just update the Stock',
						timeout:   3000 
					});
				}else{
					addPharmacyRowsFromAjax(data,pickingOption);
				}
			}		

		function addPharmacyRowsFromAjax(data,pickingOption) {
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
				tbl.style.width	=	'100%';
				var lastRow 	= 	tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				var iteration 	= 	lastRow;
				var row 		= 	tbl.insertRow(lastRow);  
				var drugsName	=	document.getElementById("drugs").value;
				var genericName	=	document.getElementById("genericName").value;
				
				var cell0 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('input');
				el0.type 		= 	'Checkbox';
				el0.name 		= 	'pharmacyCheck' + iteration;
				el0.id 			= 	'pharmacyCheck' + iteration;
				el0.onclick		=	function(){getTotAmount(iteration) };
				cell0.appendChild(el0);
				
				var el11 		= 	document.createElement('Input') ;
				el11.type		=	'hidden';
				el11.name 		= 	'documentId' + iteration;
				el11.id 		= 	'documentId' + iteration;
				el11.value		=	data.matDocId;
				cell0.appendChild(el11);
				
				var el111 		= 	document.createElement('Input') ;
				el111.type		=	'hidden';
				el111.name 		= 	'locationId' + iteration;
				el111.id 		= 	'locationId' + iteration;
				el111.value		=	data.plant;
				cell0.appendChild(el111);	
				
				var el112 		= 	document.createElement('Input') ;
				el112.type		=	'hidden';
				el112.name 		= 	'storeId' + iteration;
				el112.id 		= 	'storeId' + iteration;
				el112.value		=	data.storageLoc;
				cell0.appendChild(el112);
				
				var el113 		= 	document.createElement('Input') ;
				el113.type		=	'hidden';
				el113.name 		= 	'movementType' + iteration;
				el113.id 		= 	'movementType' + iteration;
				el113.value		=	data.movType;
				cell0.appendChild(el113);
				
				//cgst
				var el110 		= 	document.createElement('Input') ;
				el110.type		=	'hidden';
				el110.name 		= 	'cgstId' + iteration;
				el110.id 		= 	'cgstId' + iteration;
				el110.value		=	data.cgstId;
				cell0.appendChild(el110);
				
				//sgst
				var el111 		= 	document.createElement('Input') ;
				el111.type		=	'hidden';
				el111.name 		= 	'sgstId' + iteration;
				el111.id 		= 	'sgstId' + iteration;
				el111.value		=	data.sgstId;
				cell0.appendChild(el111);
				
				//igst
				var el112 		= 	document.createElement('Input') ;
				el112.type		=	'hidden';
				el112.name 		= 	'igstId' + iteration;
				el112.id 		= 	'igstId' + iteration;
				el112.value		=	data.igstId;
				cell0.appendChild(el112);
				
				
				var cell1 		= 	row.insertCell(1);
				var el1 		= 	document.createTextNode(iteration);
				cell1.appendChild(el1); 
				var el11 		= 	document.createElement('Input') ;
				el11.type		=	'hidden';
				el11.name 		= 	'materialId' + iteration;
				el11.id 		= 	'materialId' + iteration;
				el11.value		=	data.product;
				cell1.appendChild(el11);
				
				var cell2 		= 	row.insertCell(2);
				var el2 		=	document.createTextNode(data.drugName);
				cell2.appendChild(el2); 
				var el21 		= 	document.createElement('Input') ;
				el21.type		=	'hidden';
				el21.name 		= 	'materialDesc' + iteration;
				el21.id 		= 	'materialDesc' + iteration;
				el21.value		=	data.drugName;
				cell2.appendChild(el21);
				
				
				//HSN CODE
				var cell22 		= 	row.insertCell(3);
				var el22 		=	document.createTextNode(data.hsncode);
				cell22.appendChild(el22); 
				var el212 		= 	document.createElement('Input') ;
				el212.type		=	'hidden';
				el212.name 		= 	'hsncode' + iteration;
				el212.id 		= 	'hsncode' + iteration;
				el212.value		=	data.hsncode;
				cell22.appendChild(el212);
				
				
				
				var cell3 		=	row.insertCell(4);
				var e133		=   document.createTextNode(genericName);
				cell3.appendChild(e133);
				var el3 		= 	document.createElement('input');
				el3.type 		= 	'hidden';
				el3.name 		= 	'genericName' + iteration;
				el3.id 			= 	'genericName' + iteration;
				el3.setAttribute('class','input_field_text');
				el3.setAttribute("readOnly","true");
				cell3.appendChild(el3);	
				
				var cell4 		= 	row.insertCell(5);
				var el4 		=	document.createTextNode(data.matDocId);
				cell4.appendChild(el4);	
				var el41 		= 	document.createElement('Input') ;
				el41.type		=	'hidden';
				el41.name 		= 	'scheduled' + iteration;
				el41.id 		= 	'scheduled' + iteration;
				el41.value		=	data.matDocId;
				cell4.appendChild(el41);
				
				var cell5 		= 	row.insertCell(6);
				var el5 		=	document.createTextNode(data.batchNo);
				cell5.appendChild(el5);
				var el51 		= 	document.createElement('input') ;
				el51.type		=	'hidden';
				el51.name 		= 	'batchNo' + iteration;
				el51.id 		= 	'batchNo' + iteration;
				el51.value		=	data.batchNo;
				cell5.appendChild(el51); 
				
				var cell6 		= 	row.insertCell(7);
				var el6 		=	document.createTextNode(data.expDate);
				cell6.appendChild(el6);	
				var el61 		= 	document.createElement('input') ;
				el61.type		=	'hidden';
				el61.name 		= 	'expDate' + iteration;
				el61.id 		= 	'expDate' + iteration;
				el61.value		=	data.expDate;
				cell6.appendChild(el61); 				
				
				var cell7 		= 	row.insertCell(8);
				var el7 		= 	document.createTextNode(data.mrp);
				cell7.appendChild(el7);				
				var el71 		= 	document.createElement('input') ;
				el71.type		=	'hidden';
				el71.name 		= 	'mrp' + iteration;
				el71.id 		= 	'mrp' + iteration;
				el71.value		=	data.mrp;
				cell7.appendChild(el71);				
				
				/* var cell8 		= 	row.insertCell(8);
				var el8 		= 	document.createTextNode(data.vatPer);
				cell8.appendChild(el8);				
				var el81 		= 	document.createElement('input') ;
				el81.type		=	'hidden';
				el81.name 		= 	'vat' + iteration;
				el81.id 		= 	'vat' + iteration;
				el81.value		=	data.vatPer;
				var el81h 		= 	document.createElement('Input') ;
				el81h.type		=	'hidden';
				el81h.name 		= 	'vatAmt' + iteration;
				el81h.id 		= 	'vatAmt' + iteration;
				cell8.appendChild(el81h);	
				cell8.appendChild(el81); */	
				
				//added location
				var cell8 		= 	row.insertCell(9);
				var el8 		=	document.createTextNode(data.locationDesc);
				//el611.setAttribute('class','locBorder');
				// var cell6 ("#location").addClass("locBorder");
				cell8.appendChild(el8);	
				var el8 		= 	document.createElement('input') ;
				el8.type		=	'hidden';
				el8.name 		= 	'location' + iteration;
				el8.id 		= 	'location' + iteration;
				el8.value		=	data.locationDesc;
				cell8.setAttribute('class','locBorder');
				if(data.locationDesc!="null" && data.locationDesc!="" && data.locationDesc!=undefined){
					el8.value 		=  data.locationDesc;	
				}else{
					el8.value 		=  "";
				}
				cell8.appendChild(el8);
				
				var cell9 		= 	row.insertCell(10);
				var el9 		= 	document.createElement('input'); 
				el9.type		=	'text';
				el9.name		=	'drugStock'+iteration;
				el9.id			=	'drugStock'+iteration;
				el9.readOnly	=	true;
				el9.size		=	4;
				el9.value		=	data.stock;
				cell9.appendChild(el9);	
				
				var cell10		= 	row.insertCell(11);
				var el10 		= 	document.createElement('input'); 
				el10.type		=	'text';
				el10.size		=	4;
				el10.name		=	'drugCfrmQty'+iteration;
				el10.id			=	'drugCfrmQty'+iteration;
				el10.className	=	'input_field_text validate[custom[onlyNumbers],maxSize[4]]';
				el10.setAttribute("onkeypress","return isNumberKey(event)");
				el10.onchange	=	function(){calculateAmount(iteration)};
				var el10h 		= 	document.createElement('input') ;
				el10h.type		=	'hidden';
				el10h.name 		= 	'UOM' + iteration;
				el10h.id 		= 	'UOM' + iteration;
				el10h.value		=	data.UOM;
				cell10.appendChild(el10h);				
				cell10.appendChild(el10);		


				
				var cell11 		= 	row.insertCell(12);
				var el11 		= 	document.createElement('input'); 
				el11.type		=	'text';
				el11.size		=	9;
				el11.name		=	'drugAmount'+iteration;
				el11.id			=	'drugAmount'+iteration;
				el11.className	=	'input_field_text validate[custom[amount],maxSize[12]]';
				el11.readOnly	=	true;
				cell11.appendChild(el11);
				
				
				var cell12 		= 	row.insertCell(13);
				var el12 		= 	document.createElement('input') ;
				el12.type		=	'text';
				el12.size		=	3;
				el12.name 		= 	'discountPer' + iteration;
				el12.id 		= 	'discountPer' + iteration;
				el12.className	=	'input_field_text validate[custom[amount]]';
				el12.onchange	=	function(){calculateDiscAmount(iteration)};
				cell12.appendChild(el12);	
				//discount percentage without gst
				/* var el7101 		= 	document.createElement('input') ;
				el7101.type		=	'hidden';
				el7101.name 	= 	'discountPerWitOutGst' + iteration;
				el7101.id 		= 	'discountPerWitOutGst' + iteration;
				cell12.appendChild(el7101);
				 */
				var cell13 		= 	row.insertCell(14);
				var el13 		= 	document.createElement('input') ;
				el13.type		=	'text';
				el13.size		=	7;
				el13.name 		= 	'discAmnt' + iteration;
				el13.id 		= 	'discAmnt' + iteration;
				el13.className	=	'input_field_text validate[custom[amount]]';
				//el13.setAttribute("readOnly","true");
				el13.onchange	=	function(){calculateDiscPer(iteration)};
				cell13.appendChild(el13);
				//discount amt without gst
				/* var el71011 		= 	document.createElement('input') ;
				el71011.type		=	'hidden';
				el71011.name 	= 	'discountAmtWitOutGst' + iteration;
				el71011.id 		= 	'discountAmtWitOutGst' + iteration;
				//el7101.value		=	data.cgstPer;
				cell13.appendChild(el71011); */
				
				
				//cgst
				var cell14 		= 	row.insertCell(15);
				var el14 		= 	document.createTextNode(data.cgstPer);
				cell14.appendChild(el14);				
				var el710 		= 	document.createElement('input') ;
				el710.type		=	'hidden';
				el710.name 		= 	'cgstPer' + iteration;
				el710.id 		= 	'cgstPer' + iteration;
				el710.value		=	data.cgstPer;
				cell14.appendChild(el710);
				
				var cell140 		= 	row.insertCell(16);
				//var el140 		= 	document.createTextNode(data.cgstAmt.toFixed(2));
				//cell140.appendChild(el140);				
				var el7100 		= 	document.createElement('input') ;
				el7100.type		=	'text';
				el7100.size		=	9;
				el7100.name 	= 	'cgstAmt' + iteration;
				el7100.id 		= 	'cgstAmt' + iteration;
				el7100.readOnly	=	true;
				//el7100.value		=	data.cgstAmt.toFixed(2);
				cell140.appendChild(el7100);
				
				//sgst
				var cell15 		= 	row.insertCell(17);
				var el15 		= 	document.createTextNode(data.sgstPer);
				cell15.appendChild(el15);				
				var el711 		= 	document.createElement('input') ;
				el711.type		=	'hidden';
				el711.name 		= 	'sgstPer' + iteration;
				el711.id 		= 	'sgstPer' + iteration;
				el711.value		=	data.sgstPer;
				cell15.appendChild(el711);
				
				var cell141 		= 	row.insertCell(18);
				//var el141 		= 	document.createTextNode(data.sgstAmt.toFixed(2));
				//cell141.appendChild(el141);				
				var el7101 		= 	document.createElement('input') ;
				el7101.type		=	'text';
				el7101.readOnly	=	true;
				el7101.size		=	9;
				el7101.name 		= 	'sgstAmt' + iteration;
				el7101.id 		= 	'sgstAmt' + iteration;
				//el7101.value		=	data.sgstAmt.toFixed(2);
				cell141.appendChild(el7101);
				
				
				//igst
				var cell16 		= 	row.insertCell(19);
				var el16 		= 	document.createTextNode(data.igstPer);
				cell16.appendChild(el16);				
				var el712 		= 	document.createElement('input') ;
				el712.type		=	'hidden';
				el712.name 		= 	'igstPer' + iteration;
				el712.id 		= 	'igstPer' + iteration;
				el712.value		=	data.igstPer;
				cell16.appendChild(el712);
				
				var cell142 		= 	row.insertCell(20);
				//var el142 		= 	document.createTextNode(data.igstAmt.toFixed(2));
				//cell142.appendChild(el142);				
				var el7102 		= 	document.createElement('input') ;
				el7102.type		=	'text';
				el7102.readOnly	=	true;
				el7102.size		=	9;
				el7102.name 		= 	'igstAmt' + iteration;
				el7102.id 		= 	'igstAmt' + iteration;
				//el7102.value		=	data.igstAmt.toFixed(2);
				cell142.appendChild(el7102);
				
				//var cell143 		= 	row.insertCell(20);
				//var el143 		= 	document.createTextNode(data.matRate.toFixed(2));
				//cell143.appendChild(el143);				
				var el7103 		= 	document.createElement('input') ;
				el7103.type		=	'hidden';
				//el7103.size		=	9;
				el7103.name 		= 	'rate' + iteration;
				el7103.id 		= 	'rate' + iteration;
				el7103.value		=	rateWithOutGst.toFixed(2);
				el7103.readOnly	=	true;
				cell142.appendChild(el7103);
				
				var cell13 		= 	row.insertCell(21);
				var el13 		= 	document.createElement('input') ;
				el13.type		=	'text';
				el13.size		=	30;
				el13.value		=	'';
				el13.name 		= 	'dosageDet' + iteration;
				el13.id 		= 	'dosageDet' + iteration;
				el13.className	=	'input_field_large ';
				cell13.appendChild(el13);	
				
				document.saveForm.pharmacyTblLength.value					=	iteration;
				if(pickingOption=="system"){
					document.getElementById("drugCfrmQty"+iteration).value	=	data.drugQuantity;
					calculateAmount(iteration);
				}
				resetDrugValue();
			}
			
			function calculateDiscAmount(iteration){//on change of line item discounts percentage
			    if(document.getElementById('drugCfrmQty'+iteration).value=="" || parseInt(document.getElementById('drugCfrmQty'+iteration).value)==0 ){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pharmacy Stock Issue', 
						message:  'Please Enter Quantity', 
						timeout:   2000 
					});
					document.getElementById('discountPer'+iteration).value		=	"";
					document.getElementById('discAmnt'+iteration).value		=	"";
				}else{
					if(document.getElementById('discountPer'+iteration).value!=""){
						var discPer = document.getElementById('discountPer'+iteration).value;
						if(discPer>100){
								 jQuery.blockUI({ 
								theme:     true, 
								title:    'Pharmacy Stock Issue', 
								message:  'Discount Amount is more than 100%', 
								timeout:   2000 
							});
							document.getElementById('discountPer'+iteration).value="";
							document.getElementById('discAmnt'+iteration).value="";
							document.getElementById("discAmt").value="";
							document.getElementById("disc").value="";
						}else{
							var disamt	=	(parseFloat(document.getElementById('drugAmount'+iteration).value)*parseFloat(document.getElementById('discountPer'+iteration).value))/100;
							//alert("disamt"+disamt);
							var qty = document.getElementById('drugCfrmQty'+iteration).value;
							var rateAmt = document.getElementById('rate'+iteration).value;
							var val = qty * rateAmt;
							var disamtwitoutgst	=	(parseFloat(val)*parseFloat(document.getElementById('discountPer'+iteration).value))/100;
							if(!isNaN(disamt) && disamt != null && disamt != ''){
								document.getElementById('discAmnt'+iteration).value	=	(disamt).toFixed(2);
								//document.getElementById('discountAmtWitOutGst'+iteration).value	=	(disamtwitoutgst).toFixed(2);
								document.getElementById("discAmt").readOnly=true;
								document.getElementById("disc").readOnly=true;
								//rev calculation
								gstRevCalAfterDisc(iteration)
								calculateEndAmounts();
							}else{
								document.getElementById('discAmnt'+iteration).value	='';
								calculateEndAmounts();
							}
						}
					}else{
						//alert("ell");
					   document.getElementById('discountPer'+iteration).value		=	"";
					   document.getElementById('discAmnt'+iteration).value		=	"";
						gstCalculation(iteration);
					   calculateEndAmounts();
					}
				}
			    if(document.getElementById('discAmnt'+iteration).value!="" && document.getElementById('discAmnt'+iteration).value!="0" && document.getElementById("discAuthorisedBy").value=="" ){
					$('#discAuthorisedBy').addClass("validate[required,maxSize[4000]]");
					return false;
				}else{
					$('#discAuthorisedBy').removeClass("validate[required,maxSize[4000]]");
					return true;
				}
			}
			function gstRevCalAfterDisc(iteration){
							var totamtwitgst = document.getElementById('drugAmount'+iteration).value;
							var discAmtwitgst= document.getElementById('discAmnt'+iteration).value;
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
							var finAmt = ((totamtwitgst-discAmtwitgst)/gst)*100;
							//alert("totamtwitgst--"+totamtwitgst+"-discAmtwitgst--"+discAmtwitgst+"-gst--"+gst+"-finAmt--"+finAmt);
						
						document.getElementById('cgstAmt'+iteration).value	=	(((finAmt)*document.getElementById('cgstPer'+iteration).value)/100).toFixed(2);
						document.getElementById('sgstAmt'+iteration).value	=	(((finAmt)*document.getElementById('sgstPer'+iteration).value)/100).toFixed(2);
						document.getElementById('igstAmt'+iteration).value	=	(((finAmt)*document.getElementById('igstPer'+iteration).value)/100).toFixed(2);
			}
			function gstCalculation(iteration){
				var discAmtt = document.getElementById("discAmnt"+iteration).value;
				var qty = document.getElementById('drugCfrmQty'+iteration).value;
				var rateAmt = document.getElementById('rate'+iteration).value;
				var val = qty * rateAmt;
						var discAmttmp=0;
						if(discAmtt!=""){
							discAmttmp =discAmttmp+discAmtt;
						}
						document.getElementById('cgstAmt'+iteration).value	=	(((val-discAmttmp)*document.getElementById('cgstPer'+iteration).value)/100).toFixed(2);
						document.getElementById('sgstAmt'+iteration).value	=	(((val-discAmttmp)*document.getElementById('sgstPer'+iteration).value)/100).toFixed(2);
						document.getElementById('igstAmt'+iteration).value	=	(((val-discAmttmp)*document.getElementById('igstPer'+iteration).value)/100).toFixed(2);
						
			}
			function calculateDiscPer(iteration){//on change of line item discounts percentage
			   // alert("calculateDiscPer");
				if(document.getElementById('drugCfrmQty'+iteration).value=="" || parseInt(document.getElementById('drugCfrmQty'+iteration).value)==0 ){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pharmacy Stock Issue', 
						message:  'Please Enter Quantity', 
						timeout:   2000 
					});
					document.getElementById('discountPer'+iteration).value		=	"";
					document.getElementById('discAmnt'+iteration).value		=	"";
					
				}else{
					if(document.getElementById('discAmnt'+iteration).value!=""){
						var disAmt = document.getElementById('discAmnt'+iteration).value;
						var drugAmt =document.getElementById('drugAmount'+iteration).value;
						if(drugAmt<disAmt){
								 jQuery.blockUI({ 
								theme:     true, 
								title:    'Pharmacy Stock Issue', 
								message:  'Discount Amount is more than Drug Amount', 
								timeout:   2000 
							});
							document.getElementById('discountPer'+iteration).value		=	"";
							document.getElementById('discAmnt'+iteration).value		=	"";
							document.getElementById("discAmt").value="";
							document.getElementById("disc").value="";
						}else{
							var drugAmount = document.getElementById('drugAmount'+iteration).value;
							var disper  = (parseFloat(document.getElementById('discAmnt'+iteration).value)*100 )/ parseFloat(drugAmount) ;
							var qty = document.getElementById('drugCfrmQty'+iteration).value;
							var rateAmt = document.getElementById('rate'+iteration).value;
							var val = qty * rateAmt;
							var disperwithoutgst  = (parseFloat(document.getElementById('discAmnt'+iteration).value)*100 )/ parseFloat(val) ;
							if(!isNaN(disper) && disper != null && disper != ''){
								document.getElementById('discountPer'+iteration).value	=	(disper).toFixed(2);
								//document.getElementById('discountPerWitOutGst'+iteration).value	=	(disperwithoutgst).toFixed(2);
								document.getElementById("discAmt").readOnly=true;
								document.getElementById("disc").readOnly=true;
								//gstCalculation(iteration);
								//rev calculation
								gstRevCalAfterDisc(iteration)
								calculateEndAmounts();
							}else{
								document.getElementById('discAmnt'+iteration).value	='';
								calculateEndAmounts();
							}
						}
					}else{
					   document.getElementById('discountPer'+iteration).value		=	"";
					   document.getElementById('discAmnt'+iteration).value		=	"";	
						gstCalculation(iteration);
					   calculateEndAmounts();
					}
				}
				if(document.getElementById('discAmnt'+iteration).value!="" && document.getElementById('discAmnt'+iteration).value!="0" && document.getElementById("discAuthorisedBy").value=="" ){
					$('#discAuthorisedBy').addClass("validate[required,maxSize[4000]]");
					return false;
				}else{
					$('#discAuthorisedBy').removeClass("validate[required,maxSize[4000]]");
					return true;
				}
			}
			function lineItemVatAmt(iteration){//calc line wise vat
				var totVatAmt=0.0;
				var vatAmt=((document.getElementById('drugAmount'+iteration).value) * (document.getElementById('vat'+iteration).value)/100);
				if(!isNaN(vatAmt) && vatAmt != null && vatAmt != ''){
					document.getElementById('vatAmt'+iteration).value = parseFloat(vatAmt).toFixed(2);
				}	
			}
			function calculateAmount(iteration) {//on change of drug quantity
				$('#paymentModeId').removeClass('validate[required]');
				$('#recAmt').removeClass('validate[required,custom[amount],maxSize[15]]');
				if(document.getElementById('drugCfrmQty'+iteration).value=="" || document.getElementById('drugCfrmQty'+iteration).value=="0"){
					jQuery.blockUI( { 
						theme:     true, 
						title:    'Pharmacy Stock Issue', 
						message:  'Please Enter Quantity ', 
						timeout:   2000 
					});
					document.getElementById('pharmacyCheck'+iteration).checked	=	false;
					document.getElementById('drugAmount'+iteration).value		=	"";
					document.getElementById('discountPer'+iteration).value		=	"";
					document.getElementById('discAmnt'+iteration).value			=	"";
					document.getElementById('drugCfrmQty'+iteration).value		=	"";
					getTotAmount(iteration);
					return false;
				}else {
					
					if(parseInt(document.getElementById('drugCfrmQty'+iteration).value)<=parseInt(document.getElementById('drugStock'+iteration).value)){
						document.getElementById('drugAmount'+iteration).value	=	((document.getElementById('drugCfrmQty'+iteration).value*document.getElementById('mrp'+iteration).value)).toFixed(2);
						/* //teja
						var discAmtt = document.getElementById("discAmnt"+iteration).value;
						var discAmttmp=0;
						if(discAmtt!=""){
							discAmttmp =discAmttmp+discAmtt;
						}
							 
						
						document.getElementById('cgstAmt'+iteration).value	=	(((document.getElementById('drugAmount'+iteration).value-discAmttmp)*document.getElementById('cgstPer'+iteration).value)/100).toFixed(2);
						document.getElementById('sgstAmt'+iteration).value	=	(((document.getElementById('drugAmount'+iteration).value-discAmttmp)*document.getElementById('sgstPer'+iteration).value)/100).toFixed(2);
						document.getElementById('igstAmt'+iteration).value	=	(((document.getElementById('drugAmount'+iteration).value-discAmttmp)*document.getElementById('igstPer'+iteration).value)/100).toFixed(2); */
						//rate1
						//document.getElementById('rate'+iteration).value	=	((document.getElementById('drugAmount'+iteration).value)-(document.getElementById('igstAmt'+iteration).value)-(document.getElementById('sgstAmt'+iteration).value)-(document.getElementById('cgstAmt'+iteration).value)-discAmttmp).toFixed(2)
						//lineItemVatAmt(iteration);
						gstCalculation(iteration);
						calculateDiscAmount(iteration);
						calculateEndAmounts();
						document.getElementById('pharmacyCheck'+iteration).checked	=	true;
						getTotAmount(iteration);
					}else{
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Pharmacy Stock Issue', 
							message:  'Quantity should not exceed stock ', 
							timeout:   2000 
						});
						document.getElementById('drugCfrmQty'+iteration).value	=	"";
						document.getElementById('drugAmount'+iteration).value	=	"";
						document.getElementById('discountPer'+iteration).value		=	"";
						document.getElementById('discAmnt'+iteration).value			=	"";
						document.getElementById('pharmacyCheck'+iteration).checked	=	false;
						getTotAmount(iteration);
						return false;
					}
				}
				
				/* } */
				$('#paymentModeId').addClass('validate[required]');
				$('#recAmt').addClass('validate[required,custom[amount],maxSize[15]]');
				$('#saveForm').validationEngine('hide');
			}
			
			function calculateEndAmounts(){//Calc lower grid of form
				var tbllen 		= 	document.saveForm.pharmacyTblLength.value;	
				var totDiscAmt=0;
				var totAmt=0;
				var totVatAmt=0;
				var totRateAmt =0;
				var totCgstAmt = 0;
				var totSgstAmt = 0;
				var totIgstAmt = 0;
				var FinalGstAmt =0;
				var tableDisplay	=	0;	
				for (i=1;i<=tbllen;i++){					
					if(document.getElementById('pharmacyCheck'+i).checked) {
						var drugAmt	=	document.getElementById('drugAmount'+i).value;
						var disctAmt=   document.getElementById('discAmnt'+i).value;
						//var vatAmt=   document.getElementById('vatAmt'+i).value;
						//var  rateAmt = document.getElementById('rate'+i).value;
						var cgstAmt	= document.getElementById('cgstAmt'+i).value;
						var sgstAmt	= document.getElementById('sgstAmt'+i).value;
						var igstAmt	= document.getElementById('igstAmt'+i).value;
						//alert(rateAmt);
						if(disctAmt!=""){
							totDiscAmt	=	parseFloat(totDiscAmt)	+	parseFloat(disctAmt);
						}
						
						if(drugAmt!=""){
							//alert(drugAmt);
							totAmt		=	parseFloat(totAmt)	+	parseFloat(drugAmt);
						}
						/* if(rateAmt!=""){
							totRateAmt		=	parseFloat(totRateAmt)	+	parseFloat(rateAmt);
							//alert("totRateAmt"+totRateAmt);
						} */
						if(cgstAmt!=""){
							totCgstAmt		=	parseFloat(totCgstAmt)	+	parseFloat(cgstAmt);
						}
						if(sgstAmt!=""){
							totSgstAmt		=	parseFloat(totSgstAmt)	+	parseFloat(sgstAmt);
						}
						if(igstAmt!=""){
							totIgstAmt		=	parseFloat(totIgstAmt)	+	parseFloat(igstAmt);
						}
						FinalGstAmt =(totCgstAmt+totSgstAmt+totIgstAmt);
						//alert("kkk"+totAmt);
						/* if(vatAmt!=""){
							totVatAmt	=	parseFloat(totVatAmt)	+	parseFloat(vatAmt);
						} */
											
						tableDisplay	=	1;
					}
				}
				if(tableDisplay== 0){
					document.getElementById('disc').value		=	'';
					document.getElementById('discAmt').value 	=	'';
					document.getElementById('bal').value		=	'';
					document.getElementById('recAmt').value		=	'';			
				}else{
					if(totAmt == 0) {
						document.getElementById('totAmount').value			=	"";
					}else{
						var tot = parseFloat(totAmt).toFixed(2)-parseFloat(FinalGstAmt).toFixed(2);
						document.getElementById('totAmount').value	=	parseFloat(tot).toFixed(2);
						//alert("else---"+parseFloat(tot).toFixed(2));
					}
					if(totDiscAmt == 0) {
						document.getElementById('discAmt').value			=	"";
						document.getElementById('disc').value				=	"";
					}else{
						document.getElementById('discAmt').value	=	parseFloat(totDiscAmt).toFixed(2);
					}
					document.getElementById('netAmt').value		=	Math.round(parseFloat(totAmt).toFixed(2)-parseFloat(totDiscAmt).toFixed(2)).toFixed(2);
					document.getElementById('amt2').value		=	Math.round(parseFloat(totAmt).toFixed(2)-parseFloat(totDiscAmt).toFixed(2)).toFixed(2);
					//document.getElementById('vat').value		=	parseFloat(totVatAmt).toFixed(2);
					//alert(+document.getElementById('netAmt').value);
					document.getElementById('GSTAmt').value		=	parseFloat(FinalGstAmt).toFixed(2);
				}	
				if(document.getElementById('totAmount').value != document.getElementById('recAmt').value) {
					document.getElementById('recAmt').value				=	"";
				} 
				GetDiscPercentage();
				if(document.getElementById('bal').value!=''){
					document.getElementById('bal').value='';
				}
			}
			
			function getTotAmount(line) {//onclick of line item checkbox
				var flag	=	"false";
				var tbllen 		= 	document.saveForm.pharmacyTblLength.value;	
				if(document.getElementById('pharmacyCheck'+line).checked) {
					$('#saveForm').validationEngine('hide');
					if( isNaN(document.getElementById('drugCfrmQty'+line).value) || document.getElementById('drugCfrmQty'+line).value == "" || document.getElementById('drugCfrmQty'+line).value == "0" ) {
						jQuery.blockUI( { 
							theme:     true, 
							title:    'Pharmacy Stock Issue', 
							message:  'Enter Quantity', 
							timeout:   2000 
						});
						document.getElementById('pharmacyCheck'+line).checked	=	false;
						calculateEndAmounts();
						return false;
					}else{
						document.getElementById('paymentTbl').style.display		=	"table";
						calculateEndAmounts();						
					}
				}else{
					for (i=1;i<=tbllen;i++){					
						if(document.getElementById('pharmacyCheck'+i).checked) {
							flag="true";
						}
					}
					if(flag=="false"){
						document.getElementById('paymentTbl').style.display		=	"none";
						document.getElementById('disc').value		=	'';
						document.getElementById('discAmt').value 	=	'';
						document.getElementById('bal').value		=	'';
						document.getElementById('recAmt').value		=	'';	
						document.getElementById('totAmount').value	=	'';
						document.getElementById('discAmt').value	=	'';
						document.getElementById('netAmt').value		=	'';
						document.getElementById('amt2').value		=	'';
						//document.getElementById('vat').value		=	'';
					}else{
						calculateEndAmounts();
					}	
				}
			}
			
			function GetDiscPercentage() {//getting percentage from disc amount
				//var aRow1 		= 	document.getElementById('totAmount').value;
				//alert("GetDiscPercentage");
				var aRow1 		= 	document.getElementById('totAmount').value;
				var aRow2 		= 	document.getElementById('disc').value;
				var aRow3 		= 	document.getElementById('discAmt').value; 
				var aRow5		=		document.getElementById('GSTAmt').value; 
				//var discp		= document.getElementById('netAmt').value;
				if(aRow1 !="" && aRow3!="" ) { 
				var aRow4 = (parseFloat(aRow5)+  parseFloat(aRow1))-parseFloat(aRow3)
				  document.getElementById('netAmt').value=Math.round(aRow4).toFixed(2);
					var discp		= document.getElementById('netAmt').value;
				  var percentage=((100)*(aRow3/(parseFloat(aRow5)+parseFloat(aRow1))));
					//alert("percentage---"+percentage+"--discAmt--"+aRow3+"---discp--"+discp);				  
				  document.getElementById('disc').value=percentage.toFixed(2);  
				  
				  document.getElementById('amt2').value	=	Math.round(aRow4).toFixed(2);
				}else{
					//alert("ji"+Math.round(aRow1+aRow5).toFixed(2));
					//alert("jiiiooo"+(aRow1+aRow5));
					document.getElementById('netAmt').value=Math.round(parseFloat(aRow5)+  parseFloat(aRow1)).toFixed(2);
					document.getElementById('amt2').value=Math.round(parseFloat(aRow5)+  parseFloat(aRow1)).toFixed(2);
				}
			} 
			
			function GetPercentage() {
				//get percentage from disc amount of main footer and adjusting it above
				//alert("CON000003")
				var flag = checkDiscAmt();
			//if(flag=="1"){	
				var tbl 		= 	document.getElementById('pharmacyTbl');
				var lastRow 	= 	tbl.rows.length;
				var gstmat	=	document.getElementById('GSTAmt').value;
				var tot		=	document.getElementById('totAmount').value
				var aRow1 = parseFloat(gstmat) + parseFloat(tot);
				var aRow3 		= 	document.getElementById('discAmt').value; 
				if(aRow1 !="" && aRow3!="" ) {  
					aRow3		=	(parseFloat(aRow3)).toFixed(2);
					document.getElementById('discAmt').value	=	aRow3;	
					var tempAmnt	=	parseFloat(aRow3).toFixed(2);
					var percentage=((100)*(aRow3/parseFloat(aRow1))).toFixed(2);        
					document.getElementById('disc').value=percentage;  
					var lastIndex	=	0;
					for(var l=1;l<lastRow;l++){
						var totla	=	0;
						if(document.getElementById('pharmacyCheck'+l).checked) {
							var d	=	document.getElementById('drugAmount'+l).value;
							var mrp = parseFloat(document.getElementById('mrp'+l).value);
							var cfrmQty	=	parseFloat(document.getElementById('drugCfrmQty'+l).value);
							var totLIAmt	=	parseFloat(document.getElementById('totAmount').value);
							lastIndex		=	l;
							if(percentage!=0 && percentage<=100 ){
								document.getElementById('discountPer'+l).value	= percentage;	
								document.getElementById('discAmnt'+l).value	=	((parseFloat(d) * parseFloat(percentage))/100).toFixed(2);
								tempAmnt	=	(parseFloat(tempAmnt) -	parseFloat(document.getElementById('discAmnt'+l).value)).toFixed(2); 
							}else{
								 jQuery.blockUI({ 
									theme:     true, 
									title:    'Pharmacy Stock Issue',  
									message:  'Discount should not be Zero/greater than 100%', 
									timeout:   2000 
								});
								document.getElementById('discountPer'+l).value	= 0;	
								document.getElementById('discAmnt'+l).value	=	0;
								document.getElementById("discAmt").value="";
								document.getElementById("disc").value="";
								document.getElementById("netAmt").value="";
							}
							gstRevCalAfterDisc(l);
						}
					}
					if(lastIndex>0 && percentage<=100){
						document.getElementById('discAmnt'+lastIndex).value	=	(parseFloat(document.getElementById('discAmnt'+lastIndex).value) + parseFloat(tempAmnt)).toFixed(2);
					}else{
						for(var l=1;l<lastRow;l++){
							document.getElementById('discAmnt'+l).value="";
						}
					}
					var aRow4 = aRow1-document.getElementById('discAmt').value;
					document.getElementById('netAmt').value=Math.round(parseFloat(aRow4)).toFixed(2);
					if(document.getElementById('recAmt').value!=null && document.getElementById('recAmt').value!=""){
						document.getElementById('bal').value=Math.round(parseFloat(aRow4)).toFixed(2)-parseFloat(document.getElementById('recAmt').value);
					}
					document.getElementById('amt2').value=Math.round(parseFloat(aRow4)).toFixed(2);
				}
				else{
					document.getElementById('netAmt').value=Math.round(parseFloat(aRow1)).toFixed(2);
					if(document.getElementById('recAmt').value!=null && document.getElementById('recAmt').value!=""){
						document.getElementById('bal').value=Math.round(parseFloat(aRow1)).toFixed(2)-parseFloat(document.getElementById('recAmt').value);
					}
					document.getElementById('amt2').value=Math.round(parseFloat(aRow1)).toFixed(2);
					document.getElementById('disc').value="";
				for(var l=1;l<lastRow;l++){
						document.getElementById('discountPer'+l).value	= "";	
						document.getElementById('discAmnt'+l).value	=	"";
						gstRevCalAfterDisc(l);
					}
					
					
				}
				for(var l=1;l<lastRow;l++){
					if(document.getElementById('discAmnt'+l).value!="" && document.getElementById('discAmnt'+l).value!="0" && document.getElementById("discAuthorisedBy").value=="" ){
						$('#discAuthorisedBy').addClass("validate[required,maxSize[4000]]");
						return false;
					}else{
						$('#discAuthorisedBy').removeClass("validate[required]");
						return true;
					}
				}
			  /*}else{
				       jQuery.blockUI({ 
							theme:     true, 
							title:    'PAYMENT', 
							message:  'Discount Amount is more than 100%', 
							timeout:   2000 
						});
						document.getElementById("discAmt").value="";
						document.getElementById("disc").value="";
						document.getElementById("netAmt").value="";
						
						return false;
						
			  }//flage;*/
			}
			//123456
			function GetOfferAmount(){//onchange of discount perc of final footer
				var gstmat	=	document.getElementById('GSTAmt').value;
				var tot		=	document.getElementById('totAmount').value
				//var aRow1 = document.getElementById('totAmount').value;
				var aRow1 = parseFloat(gstmat) + parseFloat(tot);
				var aRow2 = document.getElementById('disc').value;
				var aRow3 = document.getElementById('discAmt').value; 
				if(aRow1 !="" && aRow2!="" )  {
					//alert(aRow1+"----"+aRow2);
					var percentageinrupees=parseFloat(aRow1)*(parseFloat(aRow2) /100);
					var finalAmt=parseFloat(aRow1)-parseFloat(percentageinrupees);
					document.getElementById('discAmt').value=(percentageinrupees).toFixed(2); 
					var aRow4 = aRow1-document.getElementById('discAmt').value;
					document.getElementById('netAmt').value=Math.round(aRow4).toFixed(2);
					document.getElementById('amt2').value=Math.round(aRow4).toFixed(2);
					//gstRevCalAfterDisc();
					GetPercentage();
				}else{
					document.getElementById('disc').value="";
					document.getElementById('discAmt').value="";
					GetPercentage();
				}
			}
			function gstRevCalAfterDisc(iteration){
				//alert("gstRevCalAfterDisc");
					var tbl 		= 	document.getElementById('pharmacyTbl');
					var lastRow 	= 	tbl.rows.length;
						if(document.getElementById('pharmacyCheck'+iteration).checked) {
							
							var totamtwitgst = document.getElementById('drugAmount'+iteration).value;
							var discAmtwitgst= document.getElementById('discAmnt'+iteration).value;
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
							var finAmt = ((totamtwitgst-discAmtwitgst)/gst)*100;
							//alert("totamtwitgst--"+totamtwitgst+"-discAmtwitgst--"+discAmtwitgst+"-gst--"+gst+"-finAmt--"+finAmt);
						
						document.getElementById('cgstAmt'+iteration).value	=	(((finAmt)*document.getElementById('cgstPer'+iteration).value)/100).toFixed(2);
						document.getElementById('sgstAmt'+iteration).value	=	(((finAmt)*document.getElementById('sgstPer'+iteration).value)/100).toFixed(2);
						document.getElementById('igstAmt'+iteration).value	=	(((finAmt)*document.getElementById('igstPer'+iteration).value)/100).toFixed(2);
							
						}
					
			}
			
			function calcBalance() {//Getting final bal
				var recAmt 		= 	document.getElementById('recAmt').value;
				var netamt 		= 	document.getElementById('netAmt').value;
				if(recAmt != null && recAmt != "" && netamt != null && netamt != "") {
					var bal 	= 	parseFloat(netamt)-parseFloat(recAmt);
					document.getElementById('bal').value	=	bal.toFixed(2);
				}
				if(parseFloat(recAmt) <= parseFloat(netamt)){
				     console.log("if-----");
				}else{
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Pharmacy billing issue', 
						message:  'Please enter lessthan or equal to Total Amount', 
						timeout:   2000 
				});
				document.getElementById("recAmt").value ='';
				document.getElementById('bal').value ='';
				//document.getElementById('amt2').value =netamt;
				}
				if(recAmt==0.0){
					document.getElementById("multiPaymentTbl").style.display="none";
					document.getElementById("btnAdd").style.display="none";
				}else{			
					document.getElementById("multiPaymentTbl").style.display="table";
					document.getElementById("btnAdd").style.display="table";
				}
			var discAmt 		= 	document.getElementById('discAmt').value;   
			if(parseFloat(recAmt)==parseFloat(netamt)){
				if(parseFloat(discAmt)<=0.0){
					document.getElementById("authenticateABC").style.display="none";
				}
			}else{			
				document.getElementById("authenticateABC").style.display="table-row";
			}
			if(document.getElementById("recAmt").value!=""){
				//alert("if");
				document.getElementById("amt2").value = parseFloat(document.getElementById("recAmt").value);
			}else{
				document.getElementById("amt2").value = parseFloat(document.getElementById("netAmt").value);
			}
			
			var tbl = document.getElementById('multiPaymentTbl');
			var lastRow = tbl.rows.length;
			for(var i=3;i<lastRow;i++){
				document.getElementById("amt"+i).value=0.0; 
			}
		}
			
			
			function displayCustomerTypeValues(val) {
				if(val == "retail") {
					document.getElementById("retail1").style.display			=	"table-row";
					document.getElementById("retail2").style.display			=	"table-row";
					document.getElementById("retail3").style.display			=	"table-row";
					document.getElementById("drug").style.display				=	"table-row";
					//document.getElementById("drugCfrmQty").style.display		=	"none";
					//document.getElementById("modifyRow").style.display			=	"none";
					//document.getElementById("resetRow").style.display			=	"none";
					//document.getElementById("reasonForChange").style.display	=	"none";
					//document.getElementById("drugInstruction").style.display	=	"none";
					//document.getElementById("balQty").style.display				=	"none";
					//document.getElementById("dosageDetails").style.display		=	"none";
					//document.getElementById("issueQty").style.display			=	"none";
					//document.getElementById("generatedDate").style.display		=	"none";
					//document.getElementById("vatAmt").style.display				=	"none";
					// document.getElementById("discountPer").style.display		=	"none";
					document.getElementById('paymentTbl').style.display			=	"none";
				} 
			}
			
			
			function validations(target) {
				set(target);
			}
			 function withoutLog() {
				<%  if(request.getAttribute("pharmacyStockIssueId1") != null){
						String StockId = request.getAttribute("pharmacyStockIssueId1").toString(); %>
						printLogo('<%=StockId%>');// it is stock issue ID
	<%               } %>
				
			} 
			
			function resetValidation(){
				$('#saveForm')[0].submit();
			}
						
			$(document).ready(function () {
				$('#saveForm').validationEngine();
		<%		if(request.getAttribute("formBeanDetails")!=null){%>
					
		<%		}else{%>
					displayCustomerTypeValues("retail");
		<%		}
				HttpSession session1		=	request.getSession(false);
				UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");
				String deductedStore = "";
				if(user.getMasterStoreTbl()!= null){
					deductedStore 			= 	user.getMasterStoreTbl().getStoreDesc();%>
					document.getElementById("deductedStore").value = '<%=deductedStore%>';
			<%	}

				if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   
					if(!status.equalsIgnoreCase("Drugs Saved Successfully")){	%>
							jQuery.blockUI( { 
							theme:     true, 
							title:    'Pharmacy Stock Issue', 
							message:  '<%=status%>',
							timeout:   2000 
						});
		<%			}
				
				} 	
				if(request.getAttribute("pharmacyStockIssueId") != null){
						String id = request.getAttribute("pharmacyStockIssueId").toString(); %>
						printBill('<%=id%>');// it is stock issue ID

		<%		}	%>
				//loadValues();
				<%
					long serverTime 					=	System.currentTimeMillis(); // Get current server time.
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					String currentDate					=	sdfTime.format(resultdate);	
				%>
				var wind=""; 
				
				<%if(request.getAttribute("status")!=null){
					String status =(String)request.getAttribute("status"); 
						if(request.getAttribute("printPatientId")!=null){
						String id = request.getAttribute("printPatientId").toString();%>
						/*$('<div></div>').appendTo('body')
							.html('<div><h6><%=status%> <br> Do you want to print details?</h6></div>')
							.dialog({
								modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
								width: 'auto', resizable: false,
								buttons: {
									Close: function () {
										$(this).dialog("close");
									},
									Print: function () {
										document.getElabc)+ yId("printPatientId").value	='<%=request.getAttribute("printPatientId")%>';
										document.getElementById("printStockId").value	='<%=request.getAttribute("printStockId")%>';
										document.saveForm.dispatch.value	=	'printBill';
										$("#saveForm")[0].submit();
										$(this).dialog("close");
									}
								},
								close: function (event, ui) {
									$(this).remove();
								}
						});*/
					<%}else{%>
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Pharmacy Stock Issue', 
							message:  '<%=status%>', 
							timeout:   2000 
						});
			    <% 	 }
				}  	%>
				
			});
			
			var wind=""; 
			function printFile(customerId){
				wind = window.open("Prints/"+customerId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			
			$(function() {
			    var flag= '<%=loginUserStore%>';
				//alert("flag"+flag);
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
			if(flag!=""){	
				$( "#drugs" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchTempPharmacy",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 400
						});					
						},		
					select: function( event, ui ) {
						$( "#drugsId" ).val( ui.item.drugsId );
						$( "#drugs" ).val( ui.item.drugs );
						document.getElementById("drugs").readOnly=true;
						document.getElementById("genericName").value=ui.item.genericName;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("drugsId").value='';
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
					.append( "<a>" + item.drugs + "-"+ item.genericName + "-"+ item.Qty +"</a>" )
					.appendTo( ul );
					
				};	
			  }else{
				  let message  = "User is not Assigned a Store";
				  jQuery.blockUI( {
						theme:     true,
						title:    'Pharmacy Stock Issue',
						message:  message,
						timeout:   2000
					});
			  }
			});
			function resetDrugValue(){
				document.getElementById("drugsId").value='';
				document.getElementById("drugsId").readOnly=false;
				document.getElementById("drugs").value='';
				document.getElementById("drugs").readOnly=false;
				document.getElementById("drugsQuantity").value="";
			}
			
			function a(dob){
				var formStatus = $('#dateOfBirth').validationEngine('validate');
				if(!formStatus) {
					findAgeFromDOB(dob,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');
				}
			}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			
			function saveValidate(){
				var tbllen 		= 	document.saveForm.pharmacyTblLength.value;
				var flag		=	"0";
				for (i=1;i<=tbllen;i++){
					if(document.getElementById('pharmacyCheck'+i).checked) {
						flag	=	"1";
					}
				}
				return flag;
			}
			
			function printBill(printPatientId){
				 wind = window.open("Prints/PharmacyIssueBill"+printPatientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			function printLogo(stockId){
				 wind = window.open("Prints/PharmacyIssue"+stockId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				 wind.window.focus();
			}
			
			function addPaymentModeRows(){
				var mlastRow=document.getElementById('multiPaymentTbl').rows.length-1;
				var tbl = document.getElementById('multiPaymentTbl');
				var lastRow = tbl.rows.length;
				// if there's no header row in the table, then iteration = lastRow + 1
				if(lastRow < 21){
			//if(lastRow < 7){
				var iteration = lastRow;
				var row = tbl.insertRow(lastRow);
				// create a new cell   --0 type of text field
				var cell10 		= 	row.insertCell(0);
				var el0 		= 	document.createElement('SELECT');
				el0.name 		= 	'paymentMode' + iteration;
				el0.id 			= 	'paymentMode' + iteration;
				cell10.align	=	'center'
				el0.className	=	'input_field_mdropdown validate[required]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el0.options.add(objOption)						
				<% try{
					 Hashtable ht			=	util.getPaymentModeList() ;
					 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					 Integer id				=	0;
					 String desc			=	"";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc				= 	ht.get(id).toString(); %>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							if(objOption1.value!='1006' && objOption1.value!='1007'){
								el0.options.add(objOption1)
							}
		<% 				}
					} catch(Exception ex) {
						ex.printStackTrace();
					} 	%>
				el0.onchange	=	function (){paymentModeSelect(this.value,iteration);};				
				cell10.appendChild(el0);
				// create a new cell   --1 text field name
				var cell1 = row.insertCell(1);
				var el1 = document.createElement('input');
					el1.type = 'text';
					el1.name = 'amt' + iteration;
					el1.id = 'amt' + iteration;
					//el1.size = '10';
					el1.className	=	"input_field_small validate[required,custom[amount]]"; 
					el1.style.display='none';
					el1.style.direction='RTL';
					el1.onblur	=	function (){amountBalance(this.value,iteration);};
					//el1.style.display='table';
					cell1.align	=	'center'
					cell1.appendChild(el1);	
				// create a new cell   --2 text field value
				var cell2 = row.insertCell(2);
				var el2 = document.createElement('input');
					el2.type = 'text';
					el2.name = 'holderName' + iteration;
					el2.id = 'holderName' + iteration;
					//el2.size = '40';
					el2.className	=	"input_field_medium validate[optional,custom[onlyLetterSp]]";  
					//el2.style.display='table';
					el2.style.display='none';
					cell2.align	=	'center'
					cell2.appendChild(el2);
				// create a new cell   --3 //text filed size  
				var cell3 = row.insertCell(3);
				var el3 = document.createElement('input');
					el3.type = 'text';
					el3.name = 'cardNumber' + iteration;
					el3.id = 'cardNumber' + iteration;
					//el3.size = '16';
					el3.className	=	"input_field_medium validate[optional, custom[onlyNumbers,maxSize[16]]]"; 
					//el3.style.display='table';
					el3.style.display='none';
					cell3.align	=	'center'
					cell3.appendChild(el3);	
				// create a new cell   --4 //text field validation 
				var cell14 		= 	row.insertCell(4);
				var el4 		= 	document.createElement('SELECT');
				el4.name 		= 	'bank' + iteration;
				el4.id 			= 	'bank' + iteration;
				el4.className	=	'input_field_mdropdown validate[optional]';
				el4.style.display='none';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				cell14.align	=	'center'
				el4.options.add(objOption)
				<% try{
					 Hashtable ht			=	util.getBankList() ;
					 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
					 Integer id				=	0;
					 String desc			=	"";
						for(int i=0;i<listOfIds.size();i++){
							id = Integer.parseInt(listOfIds.get(i).toString());
							desc				= 	ht.get(id).toString(); %>
							var objOption1 		= 	document.createElement('option') ;  
							objOption1.text		=	"<%=desc%>"; 
							objOption1.value	=	"<%=id%>";
							el4.options.add(objOption1)
		<% 				}
					} catch(Exception ex) {
						ex.printStackTrace();
					} 	%>																		
				cell14.appendChild(el4);
				// create a new cell   --5 //text field validation 
				var cell15 		= 	row.insertCell(5);
				var el5 		= 	document.createElement('SELECT');
				el5.name 		= 	'cardType' + iteration;
				el5.id 			= 	'cardType' + iteration;
				el5.className	=	'input_field_mdropdown validate[optional]';
				var objOption 	= 	document.createElement('option') ;  
				objOption.text	=	"Select"; 
				objOption.value	=	"";
				el5.style.display='none';
				el5.options.add(objOption)
				var objOption1	=	document.createElement('option');
				var objOption2	=	document.createElement('option');
				var objOption3	=	document.createElement('option');
				var objOption4	=	document.createElement('option');
				var objOption5	=	document.createElement('option');
				var objOption6	=	document.createElement('option');
				objOption1.text	=	"VISA Card"; 
				objOption1.value=	"VISA";
				objOption2.text	=	"VISA ELECTRON"; 
				objOption2.value=	"VISAELECTRON";
				objOption3.text	=	"MASTER CARD"; 
				objOption3.value=	"MASTERCARD";
				objOption4.text	=	"MAESTRO"; 
				objOption4.value=	"MAESTRO";
				objOption5.text	=	"CIRRUS"; 
				objOption5.value=	"CIRRUS";
				objOption6.text	=	"AMERICAN EXPRESS"; 
				objOption6.value=	"AMERICANEXPRESS";
				el5.options.add(objOption1);
				el5.options.add(objOption2)
				el5.options.add(objOption3)	
				el5.options.add(objOption4)
				el5.options.add(objOption5)
				el5.options.add(objOption6)
				cell15.align	=	'center'				
				cell15.appendChild(el5);
				// create a new cell   --6 //text filed size  
				var cell6 = row.insertCell(6);
				var el6 = document.createElement('input');
					el6.type = 'text';
					el6.name = 'batchNumber2' + iteration;
					el6.id = 'batchNumber2' + iteration;
					//el6.size = '3';
					el6.className	=	"input_field_medium validate[optional]"; 
					//el6.style.display='table';
					el6.style.display='none';
					cell6.align	=	'center'
					cell6.appendChild(el6);
					
				var cell7 = row.insertCell(7);
				var el7 = document.createElement('input');
				el7.type = 'text';
				el7.name = 'approvalNo' + iteration;
				el7.id = 'approvalNo' + iteration;
				el7.className	=	"input_field_medium validate[required]"; 
				el7.style.display='none';
				cell7.align	=	'center'
				cell7.appendChild(el7);

				var cell71 = row.insertCell(8);
				var el71 = document.createElement('input');
				el71.type = 'text';
				el71.name = 'tid' + iteration;
				el71.id = 'tid' + iteration;
				el71.className	=	"input_field_medium validate[required,custom[onlyNumbers,minSize[3]]]"; 
				el71.style.display='none';
				cell71.align	=	'center'
				cell71.appendChild(el71);
				
				//added code for date
				var cell8= row.insertCell(9);
				var el8=document.createElement("input");
				el8.type='text';
				el8.name='chequeDate'+ iteration;
				el8.id='chequeDate'+ iteration;
				el8.className="input_field_medium validate[required, text-input datepicker]";
				el8.style.display='none';
				cell8.align='center';
				cell8.appendChild(el8);
				
				//added code for cheque/neft R.no
				var cell9= row.insertCell(10);
				var el9=document.createElement("input");
				el9.type='text';
				el9.name='chequeNeftRno'+ iteration;
				el9.id='chequeNeftRno'+ iteration;
				el9.className="input_field_medium validate[required]";
				el9.style.display='none';
				cell9.align='center';
				cell9.appendChild(el9);
												
				//added code for remarks
				var cell10= row.insertCell(11);
				var el10=document.createElement("input");
				el10.type='text';
				el10.name='remarks'+ iteration;
				el10.id='remarks'+ iteration;
				el10.className="input_field_medium validate[optional]";
				el10.style.display='none';
				cell10.align='center';
				cell10.appendChild(el10);
									
				//create a cell for delete --7
				var cell11 = row.insertCell(12);
				var el11 = document.createElement('img');
				el11.name = 'rowDel' + iteration;
				el11.id = 'rowDel' + iteration;
				el11.src="images/delete.png";
				el11.onclick = function(){deleteRecordFromServicesTable(iteration)};
				cell11.appendChild(el11);
				
				var cell21= row.insertCell(13);
				var e20=document.createElement("input");
				e20.type='text';
				e20.name='batchNumber'+ iteration;
				e20.id='batchNumber'+ iteration;
				e20.className="input_field_medium validate[required]";
				e20.style.display='none';
				cell21.align='center';
				cell21.appendChild(e20);
				dynamicCal(iteration);
					document.getElementById("multiPaymentTblLength").value	=	lastRow;
					//alert(""+document.getElementById("paymentTblLength").value);
			}else{
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Pyament Mode', 
					message:  'Can Not Allow More Than 3 Rows ', 
					timeout:   2000 
				});
			}	
		}
			
			function deleteRecordFromServicesTable(index) {
				document.getElementById('rowDel' + index).onclick			=	"";
				$('<div></div>').appendTo('body')
					.html('<div><h6><br> Do you want to Delete?</h6></div>')
					.dialog({
						modal: true, title: 'Message', zIndex: 8000, autoOpen: true,
						width: '150px', resizable: false, position:"top",
						buttons: {
							No: function () {
								$(this).dialog("close");
								document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
							},
							Yes: function () {
								var length=document.getElementById('multiPaymentTbl').rows.length-1;
								document.getElementById("multiPaymentTbl").deleteRow(index);
								for(var i=index+1;i<=length;i++) {
									(function(i) {
										var j	=	i-1;
										document.getElementById('paymentMode'+i).id			=	'paymentMode' + j;
										document.getElementById('paymentMode'+j).name		=	'paymentMode' + j;
										document.getElementById('paymentMode'+j).onchange 	= 	function() { paymentModeSelect(this.value,j)};
										document.getElementById('amt'+i).id					=	'amt' + j;
										document.getElementById('amt'+j).name				=	'amt' + j;
										document.getElementById('holderName' + i).id		=	'holderName' + j;
										document.getElementById('holderName' + j).name		=	'holderName' + j;
										document.getElementById('cardNumber' + i).id		=	'cardNumber' + j;
										document.getElementById('cardNumber' + j).name		=	'cardNumber' + j;
										document.getElementById('bank' + i).id				=	'bank' + j;
										document.getElementById('bank' + j).name			=	'bank' + j;
										document.getElementById('cardType' + i).id			=	'cardType' + j;
										document.getElementById('cardType' + j).name		=	'cardType' + j;
										document.getElementById('batchNumber' + i).id		=	'batchNumber' + j;
										document.getElementById('batchNumber' + j).name		=	'batchNumber' + j;
										document.getElementById('rowDel' + i).id			=	'rowDel' + j;
										document.getElementById('rowDel' + j).name			=	'rowDel' + j;
										document.getElementById('rowDel' + j).onclick		=	function(){deleteRecordFromServicesTable(j)};
									}(i));	
								}
								document.getElementById('multiPaymentTblLength').value		=	length-1;
								if(document.getElementById('multiPaymentTblLength').value == 0) {
									document.getElementById("multiPaymentTbl").style.display ="none";
								}
								$(this).remove();
							}
						},
						close: function (event, ui) {
							$(this).remove();
							if(document.getElementById('multiPaymentTblLength').value != 0){
								document.getElementById('rowDel' + index).onclick			=	function(){deleteRecordFromServicesTable(index)};
							}
						}
					});
			}
			function checkAmountBalance(value){
				var tbl = document.getElementById('multiPaymentTbl');
				var lastRow = tbl.rows.length;
				var recvingAmt = parseFloat(document.getElementById("recAmt").value);
				var rowamt=0.00;
				var amt= value;
				for(var i=3;i<lastRow;i++){
					rowamt = document.getElementById("amt"+i).value;
				}
				var remain		=	amt-rowamt;
				var remainAmt   =  recvingAmt-amt;
				if(remain >0){
					for(var i=3;i<lastRow;i++){
						document.getElementById("amt"+i).value="";
					}
				}
				if(remainAmt>0){
					for(var i=3;i<lastRow;i++){
						document.getElementById("amt"+i).value=remainAmt;
						break;
					}
				}
				if(value>recvingAmt){
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Pharmacy Stock Issue', 
						message:  'Entered Amount is more than Receiving Amount', 
						timeout:   2000 
					});
					document.getElementById("amt2").value="";
				}
				
			}
			function amountBalance(value,iteration){
				var tbl = document.getElementById('multiPaymentTbl');
				var lastRow = tbl.rows.length;
				var amt=0.00;
				var recvingAmt = parseFloat(document.getElementById("recAmt").value);
				var netAmt = parseFloat(document.getElementById("netAmt").value);
				for(var i=3;i<lastRow;i++){
					if(recvingAmt>0){
						if(document.getElementById("amt"+i).value !=''){
							amt	=	amt	+	parseFloat(document.getElementById("amt"+i).value);
						}	
					
						var payingAmt	=	parseFloat(document.getElementById("recAmt").value);
						var remain		=	payingAmt	-	amt;
						//alert("remain"+remain);
						if(remain >0){
							document.getElementById("amt2").value	=	parseFloat(remain).toFixed(2);
							//document.getElementById("amt"+i).value	=	0.00;
						}else if(payingAmt<amt){
							var finalAmt = payingAmt-amt;
							jQuery.blockUI({ 
									theme:     true, 
									title:    'Pharmacy Stock Issue', 
									message:  'Entered Amount is more than Receiving Amount', 
									timeout:   2000 
								});
							for(var i=3;i<lastRow;i++){
								document.getElementById("amt"+i).value ='';
							}
							if(!isNaN(payingAmt)){
								document.getElementById("amt2").value	=	payingAmt;
							}else{
								document.getElementById("amt2").value	= netAmt;
							}
							
						}else{
							document.getElementById("amt2").value	=	0.0;
						}
					}else{
						jQuery.blockUI({ 
									theme:     true, 
									title:    'Pharmacy Stock Issue', 
									message:  'Please Enter Recieving Amount', 
									timeout:   2000 
								});
						document.getElementById("amt"+i).value	=	0.00;
					}	
				}//alert(value);
			}
			
		function paymentModeSelectInitial(){

		//alert("paymentModeSelectInitial");
		//alert('payment mode:'+document.getElementById("paymentMode2").value);
		if(document.getElementById("paymentMode2").value=='1001'){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNumber2").style.display="none";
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
			document.getElementById("batchNumber2").style.display="table";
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
			document.getElementById("batchNumber2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="table";
			document.getElementById("chequeNeftRno2").style.display="table";
			document.getElementById("remarks2").style.display="table";
		}else if(document.getElementById("paymentMode2").value=='1006' ){
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNumber2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="none";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="none";
		}else{
			
			document.getElementById("amt2").style.display="table";
			document.getElementById("holderName2").style.display="none";
			document.getElementById("cardNumber2").style.display="none";
			document.getElementById("bank2").style.display="none";
			document.getElementById("cardType2").style.display="none";
			document.getElementById("batchNumber2").style.display="none";
			document.getElementById("approvalNo2").style.display="none";
			document.getElementById("tid2").style.display="none";
			document.getElementById("chequeDate2").style.display="none";
			document.getElementById("chequeNeftRno2").style.display="none";
			document.getElementById("remarks2").style.display="table";
		}		
	}
			
			function paymentModeSelect(value,iteration){
			if(document.getElementById("paymentMode"+iteration).value=='1001'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNumber2"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}else if(document.getElementById("paymentMode"+iteration).value=='1002' || document.getElementById("paymentMode"+iteration).value=='1003'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="table";
				document.getElementById("cardNumber"+iteration).style.display="table";
				document.getElementById("bank"+iteration).style.display="table";
				document.getElementById("cardType"+iteration).style.display="table";
				document.getElementById("batchNumber2"+iteration).style.display="table";
				document.getElementById("approvalNo"+iteration).style.display="table";
				document.getElementById("tid"+iteration).style.display="table";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}else if(document.getElementById("paymentMode"+iteration).value=='1004' || document.getElementById("paymentMode"+iteration).value=='1005'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="table";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNumber2"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="table";
				document.getElementById("remarks"+iteration).style.display="table";
				document.getElementById("rowDel"+iteration).style.display="table";
			}else if(document.getElementById("paymentMode"+iteration).value=='1008'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}else if(document.getElementById("paymentMode"+iteration).value=='1009'){
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="table";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNo"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="table";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="table"; 
				document.getElementById("rowDel"+iteration).style.display="table";
			}else{
				document.getElementById("amt"+iteration).style.display="table";
				document.getElementById("holderName"+iteration).style.display="none";
				document.getElementById("cardNumber"+iteration).style.display="none";
				document.getElementById("bank"+iteration).style.display="none";
				document.getElementById("cardType"+iteration).style.display="none";
				document.getElementById("batchNumber2"+iteration).style.display="none";
				document.getElementById("approvalNo"+iteration).style.display="none";
				document.getElementById("tid"+iteration).style.display="none";
				document.getElementById("chequeDate"+iteration).style.display="none";
				document.getElementById("chequeNeftRno"+iteration).style.display="none";
				document.getElementById("remarks"+iteration).style.display="none";
				document.getElementById("rowDel"+iteration).style.display="table";
			}
		}
			/*function checkQuantity(){
				var tbllen 				= 	document.saveForm.pharmacyTblLength.value;
				var str					=	"";
				var matQuant		 	= 	"";
				for (i=1;i<=tbllen;i++){
					if(document.getElementById('pharmacyCheck'+i).checked) {
						str				=	str+i+","+document.getElementById('materialId'+i).value+","+document.getElementById('batchNo'+i).value+","+document.getElementById('drugCfrmQty'+i).value+"#";
					}
				}
				if(str!=""){
					var jqxhr = $.post("ajaxAction.do?dispatch=checkBtachWiseQuantity&str="+str,{type: "data",success: function (data) {	}	})
								.done(function(responseText) { 
									if(responseText!=""){
										matQuant	=	responseText;
										return matQuant;
									}	
								});
				}
				
			}*/
			function checkDiscAmt(){
				var flag = 1;
				var discAmt 	=  parseFloat(document.getElementById("discAmt").value);
				var gstAmt		= parseFloat(document.getElementById("GSTAmt").value);
				var netAmtwithoutGst = parseFloat(document.getElementById("totAmount").value);
				var totNetAmt   = netAmtwithoutGst + gstAmt;
				//alert("totNetAmt"+totNetAmt+"--discAmt--"+discAmt);
				if(totNetAmt<discAmt){
					flag=0;
				}
				 return flag;
			}
			
			function checkBalance(){
				var validatonFlag = $("#saveForm").validationEngine('validate');
				var flag;
				if(validatonFlag){
					flag		=	saveValidate();
				}else{
					flag = "0";
					return false;
				}
				
				
				if(flag=="1"){
					/*var tbllen 		= 	document.saveForm.pharmacyTblLength.value;
					var str			=	"";
					for (var k=1;k<=parseInt(tbllen);k++){
						if(document.getElementById('pharmacyCheck'+k).checked) {
							if(str!=""){
								str				=	str+"#"+k+","+document.getElementById('materialId'+k).value+","+document.getElementById('batchNo'+k).value+","+document.getElementById('drugCfrmQty'+k).value;
							}else{
								str				=	k+","+document.getElementById('materialId'+k).value+","+document.getElementById('batchNo'+k).value+","+document.getElementById('drugCfrmQty'+k).value;
							}
						}
					}
					var jqxhr = $.post("ajaxAction.do?dispatch=checkBtachWiseQuantity&str="+encodeURIComponent(str),{type: "data",success: function (data) {	}	})
					.done(function(responseText) { 
						if(responseText!=""){
							var rowid		=	responseText.split(",");
							var matStr		=	"";
							for(var j=0;j<rowid.length;j++){
								var row		=	rowid[j].split('#');
								matStr		=	matStr+""+document.getElementById('materialDesc'+row[0]).value +" ===> "+document.getElementById('batchNo'+row[0]).value+" ===> "+row[1]+"\n";		
							}
							alert("You have shortage of stock in Batches\n"+matStr);
							return false;
						}else{
							var payingAmt	=	parseFloat(document.getElementById("netAmt").value);
							var tbl 		= 	document.getElementById('multiPaymentTbl');
							var lastRow 	= 	tbl.rows.length;
							var recieveAmt	=	parseFloat(document.getElementById("recAmt").value);
							var totalAmt	=	0.0;
							for(var i=2;i<lastRow;i++){
								if(document.getElementById("amt"+i).value != ""){
									totalAmt	=	totalAmt+parseFloat(document.getElementById("amt"+i).value);
								}
							}
							//alert(totalAmt+""+payingAmt)
							if(payingAmt != totalAmt){
								jQuery.blockUI({ 
									theme:     true, 
									title:    'Pharmacy stock issue', 
									message:  'Amount not match in payment mode', 
									timeout:   2000 
								});
								return false;
							}else{
								if(parseFloat(payingAmt) > parseFloat(recieveAmt)){
									jQuery.blockUI({ 
										theme:     true, 
										title:    'Pharmacy stock issue', 
										message:  'Recieving Amount Not Matched', 
										timeout:   2000 
									});
									return false;
								}else{
									if(document.getElementById("discAmt").value!="" && document.getElementById("discAmt").value!="0"){
										$('#discAuthorisedBy').addClass("validate[required,maxSize[4000]]");
									}
									set('savePharmacyStockIssueForRetail');
								}
								
							}
						}	
					});*/
					var payingAmt	=	parseFloat(document.getElementById("netAmt").value);
					var tbl 		= 	document.getElementById('multiPaymentTbl');
					var lastRow 	= 	tbl.rows.length;
					var recieveAmt	=	parseFloat(document.getElementById("recAmt").value);
					var outstdamt    =  parseFloat(document.getElementById("bal").value);
					var totalAmt	=	0.0;
					var discAmt 	=  parseFloat(document.getElementById("discAmt").value);
					var gstAmt		= parseFloat(document.getElementById("GSTAmt").value);
					var netAmtwithoutGst = parseFloat(document.getElementById("totAmount").value);
					var totNetAmt   = netAmtwithoutGst + gstAmt;
					//alert("totNetAmt"+totNetAmt+"--discAmt--"+discAmt);
					if( totNetAmt == discAmt && (document.getElementById('authenticatedBy').value=="null" || document.getElementById('authenticatedBy').value=="") ){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Pharmacy stock issue', 
							message:  'Please Enter Authenticate Credentials', 
							timeout:   2000 
						});
						return false;
					}
					for(var i=2;i<lastRow;i++){
						if(document.getElementById("amt"+i).value != ""){
							totalAmt	=	totalAmt+parseFloat(document.getElementById("amt"+i).value);
						}
					}
					if(totalAmt > payingAmt){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'PAYMENT', 
							message:  'Amount not match in payment mode', 
							timeout:   2000 
						});
						return false;
					}
					if(recieveAmt != totalAmt){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'PAYMENT', 
							message:  'Amount not match in payment mode', 
							timeout:   2000 
						});
						return false;
					}
					//alert(totalAmt+""+payingAmt)
					if( outstdamt > 0 && (document.getElementById('authenticatedBy').value=="null" || document.getElementById('authenticatedBy').value=="") ){
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Pharmacy stock issue', 
							message:  'Please Enter Authenticate Credentials', 
							timeout:   2000 
						});
						return false;
					}else{
						if(parseFloat(payingAmt) > parseFloat(recieveAmt) && (document.getElementById('authenticatedBy').value=="null" || document.getElementById('authenticatedBy').value=="")){
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Pharmacy stock issue', 
								message:  'Recieving Amount Not Matched', 
								timeout:   2000 
							});
							//console.log("========= chech balnce 4");
							return false;
						}else{
							if(document.getElementById("discAmt").value!="" && document.getElementById("discAmt").value!="0" && document.getElementById("discAuthorisedBy").value=="" ){
								$('#discAuthorisedBy').addClass("validate[maxSize[4000]]");
								//console.log("========= chech balnce 5");
								return false;
							}else{
								//console.log("========= chech balnce 6");
								return true;
							}
						}
						
					}
				
				}else{
					jQuery.blockUI({ 
						theme:     true, 
						title:    'Pharmacy stock issue', 
						message:  'Please Select a Drug To Issue', 
						timeout:   2000 
					});
					//console.log("========= chech balnce 6");
					return false;
				}
				
			}
			
			var Example1 = new (function() {
				var $stopwatch, // Stopwatch element on the page
				incrementTime = 70, // Timer speed in milliseconds
				currentTime = 0, // Current time in hundredths of a second
				updateTimer = function() {
					$stopwatch.html(formatTime(currentTime));
					currentTime += incrementTime / 10;
				},
				init = function() {
					$stopwatch = $('#stopwatch');
					Example1.Timer = jQuery.timer(updateTimer, incrementTime, true);
				};
				this.resetStopwatch = function() {
					currentTime = 0;
					this.Timer.stop().once();
				};
				$(init);
			});
			
			function pad(number, length) {
				var str = '' + number;
				while (str.length < length) {str = '0' + str;}
				return str;
			}
			function formatTime(time) {
				var min = parseInt(time / 6000),
					sec = parseInt(time / 100) - (min * 60),
					hundredths = pad(time - (sec * 100) - (min * 6000), 2);
				return (min > 0 ? pad(min, 2) : "00") + ":" + pad(sec, 2) + ":" + hundredths;
			}
			
			$('#sapTest').live('click', function (event) {
				var jqxhr = $.post("ajaxAction.do?dispatch=sapTest", {type: "data", success: function (data){} })
							.done(function(responseText) { 
								
							})			
			});
			
			function hideDetails(val){				
				if(val=="new"){
					document.getElementById("patientIdRow").style			=	"display:none";
					document.getElementById("existingPatientId").value		=	"";
					document.getElementById("existingEpisodeId").value		=	"";
					document.getElementById("existingPatientId").readOnly	=	false;	
				}else{
					document.getElementById("patientIdRow").style			=	"empty-cells:table-row";
					document.getElementById("rPrescribedBy").value		=	"";
				}
			}
			
			function clearExistingPatientId(){
				document.getElementById("existingPatientId").value		=	"";
				document.getElementById("existingEpisodeId").value		=	"";
				$( "#firstName" ).val('');
				$( "#lastName" ).val('');
				$( "#dateOfBirth" ).val('');
				$( "#mobileNo" ).val('');
				$( "#emailId" ).val('');
				$( "#gender" ).val('');
				$( "#ageYear" ).val('');
				$( "#ageMonth" ).val('');
				$( "#ageDays" ).val('');
				document.getElementById("existingPatientId").readOnly	=	false;
			}
			
			//Auto Complete Manager
			$(function() {
				$( "#existingPatientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForRetailPharmacyWithFullName",
					position: {
						my: "right top",
						of: "#existingPatientId",
						collision:"fit",
					},
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600,
							"max-height":'200px',
							"overflow-y": 'auto',
							"overflow-x": 'hidden'
						});					
					},
					select: function( event, ui ) {
						$( "#existingPatientId" ).val( ui.item.id );
						//$( "#existingEpisodeId" ).val( ui.item.episodeID );
						$( "#firstName" ).val( ui.item.firstName );
						$( "#lastName" ).val( ui.item.lastName );
						$( "#dateOfBirth" ).val( ui.item.dob );
						if(ui.item.dob!=""){
							a(ui.item.dob);
						}
						$( "#mobileNo" ).val( ui.item.mobile );
						$( "#emailId" ).val( ui.item.emailId );
						$( "#gender" ).val( ui.item.genderId );
						document.getElementById("existingPatientId").readOnly=true;
						document.getElementById("firstName").readOnly=true;
						document.getElementById("lastName").readOnly=true;
						document.getElementById("dateOfBirth").readOnly=true;
							$( "#dateOfBirth" ).datepicker( "option", "disabled", true );
						document.getElementById("mobileNo").readOnly=true;
						document.getElementById("emailId").readOnly=true;
						$("#gender option[value='"+document.getElementById("gender").value+"']").attr("selected","selected");
					    $("#gender option[value!='"+document.getElementById("gender").value+"']").attr("disabled","disabled");
						document.getElementById("ageYear").readOnly=true;
						document.getElementById("ageMonth").readOnly=true;
						document.getElementById("ageDays").readOnly=true;
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("existingPatientId").value='';
							//document.getElementById("existingEpisodeId").value='';
							$( "#firstName" ).val('');
							$( "#lastName" ).val('');
							$( "#dateOfBirth" ).val('');
							$( "#mobileNo" ).val('');
							$( "#emailId" ).val('');
							$( "#gender" ).val('');
							$( "#ageYear" ).val('');
							$( "#ageMonth" ).val('');
							$( "#ageDays" ).val('');
							return false;
						}
					}
				}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
					return $( "<li>" )
					 .append( "<a>" + item.id + "-" + item.firstName +" "+ item.lastName + "-" + item.genderDesc+ "-" + item.age+"-" + item.mobile+ "</a>" )
					.appendTo( ul );
					
				};	
			});
				//Auto Complete Manager for Doctor Name.
        function myFunction() {
                if (document.getElementById("status1").checked == true) {
                        $("#rPrescribedBy").autocomplete("destroy");
                } else {
                        callAutoComplete();
                }
        }

           function callAutoComplete() {                
                                $( "#rPrescribedBy" ).autocomplete({
                                        minLength: 3,
                                        source: "ajaxAction.do?dispatch=searchDoctors",                                        
                                        open: function(event, ui) {
                                                  
                                                $(this).autocomplete("widget").css({
                                                        "width": 400,
                                                        "max-height":'200px',
                                                        "overflow-y": 'auto',
                                                        "overflow-x": 'hidden'
                                                });                                        
                                        },
                                        select: function( event, ui ) {
                                                // alert(ui.item.empCode);
                                                $( "#rPrescribedBy" ).val( ui.item.title + " "+ui.item.firstName+" "+ ui.item.lastName + " " + ui.item.middleName );                                                
                                                //$( "#firstName" ).val( ui.item.firstName );
                                                //$( "#lastName" ).val( ui.item.lastName );
                                                //$( "#dateOfBirth" ).val( ui.item.dob );                                                
                                                //document.getElementById("rPrescribedBy").readOnly=true;
												$( "#doctorId" ).val( ui.item.empCode );
                                                return false;
                                        },
                                        change: function( event, ui ) {
                                                if(ui.item==null){
                                                        document.getElementById("rPrescribedBy").value='';
                                                        //document.getElementById("existingEpisodeId").value='';
                                                        //$( "#firstName" ).val('');
                                                        //$( "#lastName" ).val('');                                                        
                                                        return false;
                                                }
                                        }
                                }).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
                                        return $( "<li>" )
                                         .append( "<a>"+item.title+ "-"+ item.firstName +" "+ item.lastName + " " + item.middleName+ "</a>" )
                                        .appendTo( ul );
                                        
                                };        
                }
		</script>
	</head>
	<body>
	 	<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Pharmacy Stock Issue </h3>    
				</div>
				<form id="saveForm" name="saveForm" action="pharmacyStockIssueAction.do" method="post">
					<table width="100%" border="0">
						<tr >
							<td  width="25%" align="right" >Start Time </td>
							<td  width="35%" ><%=currentDate%><input type="hidden" id="time" name="time" value="<%=currentDate%>" readOnly /> </td>
							<td  width="20%" align="right" style="display:none;" >Timer :  </td>
							<td  width="20%" style="display:none;" ><span id="stopwatch">00:00:00</span> </td>
						</tr>
						<tr>
							<td align="right" width="25%">Customer Type </td>
							<td width="35%">
								<input type="radio"  id="status1" name="status" value="new" checked="true" onchange="hideDetails(this.value)">New&nbsp;&nbsp;
								<input type="radio"  id="status2" name="status" value="existing" onchange="hideDetails(this.value)">Existing
							</td>
							<td colspan="2" align="right" width="40%" id="patientIdRow" style="display:none">
								<table width="100%">
									<tr>
										<td align="right" width="64%">Patient Id<span class="mandatory">*</span></td>
										<td align="left" width="46%">
											<input type="text" name="existingPatientId" id="existingPatientId" value="" class="input_field_medium validate[required]"/>
											<input type="hidden" name="existingEpisodeId" id="existingEpisodeId" value=""/>
										</td>
										<td align="right">
											<input type="button" name="existingClear" id="existingClear" onclick="clearExistingPatientId()" value="Clear"></input>
										</td>
									</tr>
								</table>
							</td>
						</tr>
						<tr style="display:none">
							<td align="right" width="25%">Customer Type </td>
							<td width="35%">
								<select style="width:200px" name="customerType" id="customerType" class="input_field_dropdown" onchange="displayCustomerTypeValues(this.value)">
									<option  value="retail">Retail</option>
								</select>
							</td>
							<td width="20%">&nbsp;<!-- <input type="button" name="sapTest" id="sapTest" value="SAP Test"/> --></td>
							<td width="20%">&nbsp;</td>
						</tr>
						<tr id="retail1" >
							<td align="right">Name [First-Last]<span class="mandatory">*</span></td>
							<td><input  style="width:200px" type="text" type="text" id="firstName" name="firstName" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" maxlength="40"/> - <input style="width:145px" type="text" type="text" id="lastName" name="lastName" class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" maxlength="40"/></td>
							<td align="right">Gender<span class="mandatory">*</span> </td>
							<td>
								<select style="width:144px" name="gender" id="gender" class="input_field_dropdown validate[required]">
									<option value="" selected>Select</option>
									<option value="1001">Male</option>
									<option value="1002">Female</option>
									<option value="1003">Others</option>
								</select>
							</td>
						</tr>
						<tr id="retail2" >
							<td align="right">Date of Birth </td>
									<input type="hidden" id="estimatedAge" name="estimatedAge"
										value="" />
									<td><input placeholder="DD/MM/YYYY"
										class="term input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker"
										type="text" id="dateOfBirth" name="dateOfBirth"
										onBlur="var formStatus = $('#dateOfBirth').validationEngine('validate');	if(!formStatus) {findAgeFromDOB(this.value,'ageYear','ageMonth','ageDays','dateOfBirth','estimatedAge');}">
									</td>
									<td  align=right class="amd">Age [ Years -
										Months - Days]</td>
									<td ><input type="text" id="ageYear"
										name="ageYear" size="3" maxlength="3"
										onBlur="var formStatus = $('#ageYear').validationEngine('validate');	if(!formStatus) {findDOBFromAge(this.value,document.saveForm.ageMonth.value,document.saveForm.ageDays.value,'dateOfBirth','ageYear','ageMonth','ageDays','estimatedAge');}  "
										class="input_field_color validate[custom[onlyNumbers],max[150]]" />
										- <input type="text" id="ageMonth" name="ageMonth" size="2"
										maxlength="2"
										onBlur="var formStatus = $('#ageMonth').validationEngine('validate');	if(!formStatus) {findDOBFromAge(document.saveForm.ageYear.value,this.value,document.saveForm.ageDays.value,'dateOfBirth','ageYear','ageMonth','ageDays','estimatedAge');}"
										class="input_field_color validate[custom[onlyNumbers],max[11]]" />
										- <input type="text" id="ageDays" name="ageDays" size="2"
										maxlength="2"
										onBlur="var formStatus = $('#ageDays').validationEngine('validate');	if(!formStatus) {findDOBFromAge(document.saveForm.ageYear.value,document.saveForm.ageMonth.value,this.value,'dateOfBirth','ageYear','ageMonth','ageDays','estimatedAge');}"
										class="input_field_color validate[custom[onlyNumbers],max[31]]" />
									</td>
						</tr>
						<tr id="retail4">
							<td align="right">Email Id</td>
							<td ><input type="text" id="emailId" name="emailId" class="input_field_large validate[optional,custom[email]]" value="" /></td>
							<td align="right">Mobile No.</td>
							<td><input style="width:146px" type="text" id="mobileNo" name="mobileNo" size="15" maxlength="10" class="input_field_medium validate[maxSize[15]]" /></td>
						</tr>
						<tr id="retail3">
							<td align="right">Prescribed By<span class="mandatory">*</span> </td>
							<td ><input type="text" id="rPrescribedBy" name="rPrescribedBy" class="input_field_large validate[required,custom[onlyLetterSp],maxSize[40]]" value=""  onfocus="myFunction();"/></td> 

							<td align="right">Store Point</td>
							<td><input type="text" id="deductedStore" name="deductedStore" class="input_field_medium" readOnly /></td>
						</tr>
						<tr id="drug" >
							<td align="right">Drugs Name - Quantity<span class="mandatory">*</span></td>
							<td colspan = "2">
								<input type="text" name="drugs" id="drugs" size="48" class="input_field_large" title="Drug Name"/>&nbsp;-&nbsp;
								<input type="text" name="drugsQuantity" id="drugsQuantity" size="10" onkeypress="return isNumberKey(event)" class="input_field_medium" title="Quantity"/>
								<input type="button" id="drugClear" name="drugClear" value="Clear" onclick="resetDrugValue()"/>	
								<input type="button" name="add" value="Add" onclick="addRowToTable(); "/>	
							</td>
							<td align="left">
								<input type="radio" checked="checked" name="stockPickingStatus" value="system">System
								<input type="radio" name="stockPickingStatus" value="manual">Manual
							</td>
						</tr>
						
						<tr>
							<td colspan="4">
								<table width="50%">
									<tr class="tblFooters">
										<td class="tblFooters" align="left"></td>&nbsp;&nbsp;
										<td align="right"class="highRiskColor">&nbsp;&nbsp;</td>
										<td align="left">High Risk Drugs</td>
										<td  class="laslColor">&nbsp;</td>
										<td align="left">LASA Drug</td>
										<td  class="antiBioColor">&nbsp;</td>
										<td align="left">Restricted Antibiotics</td>
									</tr>
								</table>
							</td>
						</tr>
						
						<tr align="center">
							<td colspan="4" align="left"><fieldset class="step"><legend>Drug Details1</legend></fieldset></td>
						</tr>
						<tr>
							<td colspan="4">
								<div style="width:100%; height:200px; overflow:scroll; border:1px solid;">
									<table border="0" id="pharmacyTbl" name="pharmacyTbl" width="100%">
										<tr class="hder">
											<td width="2%">Check</td>
											<td width="2%">S.No.</td>
											<td width="10%">Drugs Name<span class="mandatory">*</span></td>
											<td width="2%">HSN Code</td>
											<td width="12%" id="genericName">Generic Name</td>
											<td width="2%">Scheduled</td>
											<td width="5%">Batch No.</td>
											<td width="5%">Expiry</td>
											<td width="5%">MRP</td>
											<td width="5%">Location</td>
											<!--<td width="2%" >VAT(%)</td>-->
											<!--<td width="2%" id="vatAmt">VATAmt</td>-->
											<td width="2%">Stock</td>
											<td width="2%">Ordered Qty</td>
											<!--<td width="2%" id="issueQty">Issue Qty</td>
											<td width="5%" id="drugCfrmQty">Cnf Qty<span class="mandatory">*</span></td>
											<td width="5%" id="balQty">Balance Qty</td>-->
											<td width="8%">Amount</td>
											<td width="2%" id="discountPer">Discount(%)</td>
											<td width="2%" id="discAmnt">Discount Amt</td>
											<td width="2%" id="cgstPer">CGST(%)</td>
											<td width="2%" id="cgstAmt">CGST Amt</td>
											<td width="2%" id="sgstPer">SGST(%)</td>
											<td width="2%" id="sgstAmt">SGST Amt</td>
											<td width="2%" id="igstPer">IGST(%)</td>
											<td width="2%" id="igstAmt">IGST Amt</td>
											<!--<td width="2%" id="matrate">Rate</td>-->
											<td width="5%">Dosage Details</td>
											<!--<td width="10%" id="reasonForChange">Reason for change<span class="mandatory">*</span></td>
											<td width="5%" id="drugInstruction">Drug Instruction</td>
											<td width="35%" id="dosageDetails">Dosage Details</td>
											<td width="5%" id="generatedDate">Date</td>
											<td width="5%" id="modifyRow">Substitute</td>
											<td width="5%" id="resetRow">Reset</td>-->
										</tr>
									</table>
									<input type="hidden" name="pharmacyTblLength" id="pharmacyTblLength" value=""/>
								</div>
							</td>
						</tr>
						<tr>
							<td colspan="4">
								<table id="paymentTbl" name="paymentTbl" border="0" width="100%" style="display:none;">
									<tr align="center">
										<td colspan="4" align="left"><fieldset class="step"><legend>Payment Details*****</legend></fieldset></td>
									</tr>
									<tr>
										<td align="right" width="40%" >Net Amount</td>
										<td>&#x20b9; &nbsp;<input type="text" id="totAmount" name="totAmount" class="input_field_medium validate[custom[amount]]" value="0" readonly > </td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<!--<td align="right">VAT Amount</td>
										<td>&#x20b9; &nbsp;<input type="text" id="vat" name="vat" class="input_field_medium validate[custom[amount]]" size="5" value="0" ></td>
										<td colspan="2">&nbsp;</td>	-->
										<td align="right">GST Amount</td>
										<td>&#x20b9; &nbsp;<input type="text" id="GSTAmt" name="GSTAmt" readOnly class="input_field_medium validate[custom[amount]]" size="5" value="0" ></td>
										<td colspan="2">&nbsp;</td>											
									</tr>
									<tr>
										<td align="right">Discount Amount</td>
										<td>&#x20b9; &nbsp;<input type="text" id="discAmt" name="discAmt" class="input_field_medium validate[custom[amount]]" onchange="GetPercentage()"  > <input type="text" id="disc" name="disc" size="5" class="input_field_medium " onchange="GetOfferAmount()">% </td>
										<td align="right">Reason for Discount</td>
										<td>&nbsp;<textarea id="discAuthorisedBy" name="discAuthorisedBy"></textarea></td>
									</tr>
									<tr>
										<td align="right">Total Amount</td>
										<td>&#x20b9; &nbsp;<input type="text" id="netAmt"  readOnly name="netAmt" class="input_field_medium validate[custom[amount],maxSize[15]]"  ></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<td align="right">Received Amount<span class="mandatory">*</span></td>
										<td>&#x20b9; &nbsp;<input type="text" id="recAmt" name="recAmt" class="input_field_medium validate[required,custom[amount],maxSize[15]]" onblur="calcBalance();"></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									<tr>
										<td align="right">Balance</td>
										<td>&#x20b9; &nbsp;<input type="text" id="bal" name="bal" class="input_field_medium " readonly></td>
										<td colspan="2">&nbsp;</td>
									</tr>
									
									<tr>
										<td colspan="6">
											<table width="100%" border="0" id="multiPaymentTbl">
												<tr align="center">
													<td colspan="11" align="left"><fieldset class="step"><legend></legend></fieldset></td>
												</tr>
												<tr class="hder">
													<td width="12%">Payment Mode<span class="mandatory">*</span></td>
													<td width="5%">Amount<span class="mandatory">*</span></td>
													<td width="12%">Card Holder Name<span class="mandatory">*</span></td>
													<td width="12%">Card Number<span class="mandatory">*</span></td>
													<td width="12%">Bank<span class="mandatory">*</span></td>
													<td width="12%">Card Type</td>
													<td width="8%">Batch Number</td>
													<td width="7%">Invoice No.</td>
												<td width="7%" class="invoice">TID</td>
												<td width="6%" >Date<span class="mandatory">*</span></td>
												<td width="7%">Cheque/NEFT R.No.<span class="mandatory">*</span></td>
												<td width="6%"class="amd">Remarks</td>
												<td width="5%">Delete</td>
												</tr>
												<tr>
													<td align="center">
														<select name="paymentMode2" id="paymentMode2" onChange="paymentModeSelectInitial();changeMandotory(this.value);"class="input_field_mdropdown validate[required]">
															<option  value="" >Select</option>
																<% try{
																 Hashtable ht			=	util.getPaymentModeList() ;
																 ArrayList listOfIds 	=	(ArrayList)ht.get("Ids");
																 Integer id				=	0;
																 String desc			=	"";
																 for(int i=0;i<listOfIds.size();i++){
																	id = Integer.parseInt(listOfIds.get(i).toString());
																	desc = ht.get(id).toString();
																	if(desc.equalsIgnoreCase("Cash")){%>
																		<option value="<%=id%>"  selected="selected"> <%=desc%></option>
																	<%}else{%>
																	
																		<option value="<%=id%>" > <%=desc%></option>
																	<%}
															     }	
															}catch(Exception ex){
																	ex.printStackTrace();
																} %>	
														</select>
														<script>
															$("#paymentMode2 option[value=1006]").hide();
															$("#paymentMode2 option[value=1007]").hide();
														</script>
														
													</td>
													<td align="center"><input type="text" maxlength="10" name="amt2" id="amt2" style="direction:RTL;" readOnly class="input_field_small validate[required,custom[amount]]" onChange="checkAmountBalance(this.value);" value="" style="display:table"/></td>
												    <td align="center"><input type="text" maxlength="10" name="holderName2" id="holderName2"  class="input_field_medium validate[required,custom[onlyLetterSp],maxSize[40]]" style="display:none"/></td>
													<td align="center"><input type="text" name="cardNumber2" id="cardNumber2"  maxlength="16" class="input_field_medium validate[required, custom[onlyNumbers,minSize[4],maxSize[16]]]" style="display:none"/></td>
													<td align="center"><select id="bank2" name="bank2" class="input_field_medium validate[required]" style="display:none">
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
												<td align="center"><input type="text" name="batchNumber2" id="batchNumber2"  style="display:none"/></td>
												<td align="center"><input type="text" name="approvalNo2" id="approvalNo2" class="input_field_medium validate[optional, custom[onlyNumbers,minSize[1]]]" style="display:none"/></td>
												<td align="center"><input type="text" name="tid2" id="tid2"  class="input_field_medium validate[optional,custom[onlyNumbers,minSize[3]]]" style="display:none"/></td>
												<td align="center"><input type="text" name="chequeDate2" id="chequeDate2" placeholder="DD/MM/YYYY" size="7"  readOnly> </td>										
												<td align="center"><input type="text" name="chequeNeftRno2" id="chequeNeftRno2"  type="String" style="display:none"/></td>
												<td align="center"><input type="text" name="remarks2" id="remarks2"  style="display:none"/></td>
												 
												<td align="center"></td>
												</tr>
											</table>
										</td>
									</tr>
									<tr id="PaymentModeAddButtonId" style="display:table;">
										<td colspan="4" align="right">
											<input type="button" id="btnAdd" value="Add Row" onClick="addPaymentModeRows()">
											<input type="hidden" id="multiPaymentTblLength" name="multiPaymentTblLength" value="2">
										</td>
									</tr>
								</table>
							</td>
						</tr>
						<tr>
							<th align="right" colspan="2">											
<!-- 							<input type="submit" id="bill" name="bill" value="Bill" onclick="return validations('printReceipt');" /> -->
							    <input type="button" id="save" name="save" value="Save"  onclick="if(checkBalance()){console.log('checkblance true');set('savePharmacyStockIssueForRetail');document.getElementById('save').disabled=true}else{console.log('checkblance false');document.getElementById('save').disabled=false;return false;}" />
							    <input type="button" id="print" name="print" value="Print Without Logo"  onclick="withoutLog()"/>
									<input type="button" name="authenticateABC" id="authenticateABC" value="Authenticate"/>
									<input type="hidden" id="authenticatedBy" name="authenticatedBy" value=""/>
								<input type="hidden" id="dispatch" name="dispatch"/>
								<input type="hidden" name="<%=org.apache.struts.taglib.html.Constants.TOKEN_KEY %>"  value='<%= session.getAttribute("org.apache.struts.action.TOKEN") %>' />
								<input type="hidden" id="drugsId" name="drugsId" value=""/>
								<input type="hidden" id="molecule" name="molecule"/>
								<input type="hidden" id="route" name="route"/>
								<input type="hidden" id="strength" name="strength"/>
								<input type="hidden" id="stock" name="stock"/> 
								<input type="hidden" id="episodeId" name="episodeId"/> 
								<input type="hidden" id="doctorId" name="doctorId"/> 
								<input type="hidden" id="printPatientId" name="printPatientId"/>
								<input type="hidden" id="printStockId" name="printStockId" value=="<%=request.getAttribute("printStockId")%>"/>								
							</th>
						</tr>
					</table>
				</form>
				 <div id="authenticateABC-content"></div>
			</div>
		</div>
	</body>