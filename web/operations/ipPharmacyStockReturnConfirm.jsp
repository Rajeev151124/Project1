<%@ page import="java.util.Date"%>
	<head>
		<script type="text/javascript">
		
			/*--row click event to capture row value which is invisible--*/
			$('#patient tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			/*$("#patient tbody tr").live('click',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				//assign a value to display
				if (null != aData) {  // null if we clicked on title row
						document.getElementById("patientId").value	=	aData[1];
						document.searchForm.dispatch.value	=	'display';
						$('#searchForm').trigger('submit');
				}				
			});*/
			
			function grid_refresh() {
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "ipPharmacyStockReturn.do?dispatch=searchPharmacyStockReturnConfirm",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "patient_id" },
												{  "sName": "patient_name" },
												{  "sName": "episode_id" },
												{ "sName": "drug_name" },
												{ "sName": "drug_batch" },
												{ "sName": "drug_issQty","bSortable": false },
												{ "sName": "drug_retQty","bSortable": false },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Confirm</button>');
															b.button();
															b.on('click',function(){
																var jqxhr = $.post("ipPharmacyStockReturn.do?dispatch=checkMedicalDischargeStatus", {type: "data", patientId:oData[0],episodeId:oData[2],success: function (data){} })
																.done(function(responseText) { 
																	if(responseText == "NotAvailable") {
																	//alert(oData[6]+"@"+oData[8]+"@"+oData[9]+"@"+oData[10]+"@"+oData[4]+"@"+oData[11]+"@"+oData[12]+"@"+oData[13]+"@"+oData[14]);
																		stockAck(oData[6],oData[15],oData[9],oData[10],oData[4],oData[11],oData[12],oData[13],oData[14]);
																		return false;
																	}else{
																		jQuery.blockUI( {
																			theme:     true,
																			title:    'IPD Stock Return',
																			message:  'Medical Discharge has been done for this patient, so you cannot confirm the Returns.',
																			timeout:   2500
																		});
																		return false;
																	}
																})
																return false;
															});
															$(nTd).empty();
															$(nTd).prepend(b);
													},
													"bSortable": false
												},
												//Added by Bimal--for cancell Button
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Cancel</button>');
															b.button();
															b.on('click',function(){
																var jqxhr = $.post("ipPharmacyStockReturn.do?dispatch=cancellipPharamcyDrugReturn", {type: "data", stockId:oData[9],lineNo:oData[10],success: function (data){} })
																.done(function(responseText) { 
																	// alert after cancell button its Showing
																	alert(responseText);
																		//Refresh Page or Relode
	                                                                window.location.reload();
																})
																return false;
															});
															$(nTd).empty();
															$(nTd).prepend(b);
													},
													"bSortable": false
												},
												
												{ "sName": "stockId",bVisible:false },
												{ "sName": "lineNo",bVisible:false },
												{ "sName": "serviceRendId",bVisible:false },
												{ "sName": "materialId",bVisible:false },
												{ "sName": "storeId",bVisible:false },
												{ "sName": "locationId",bVisible:false },
												{ "sName": "expDate",bVisible:false }
											 ]	
							});	
			}
		//	returnqty,emepty,returnPharId,line No,batchNo,serviceRendreId,matId,storeId,storeId
			function stockAck(reqRetQuant,expDate,stockid,lineNo,batchNo,renId,matId,storeId,locationId){
			//alert("reqRetQuant"+reqRetQuant+"stockid"+stockid+"lineNo"+lineNo+"renId"+renId+"batchNo"+batchNo+"matId"+matId+"locationId"+locationId+"expDate"+expDate);
				$('#dialog-form').empty();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Acknowledged Quanitity";
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.innerHTML = "Quantity";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';
				var ccElement = document.createElement("input");
					ccElement.setAttribute("type", "text");
					ccElement.setAttribute("name", "quantity");
					ccElement.setAttribute("id", "quantity");
					ccElement.setAttribute("value", reqRetQuant);
					ccElement.setAttribute("class", "validate[required]");
					ccElement.readOnly	=	true;
				var ccHidElement1 = document.createElement("input");
					ccHidElement1.setAttribute("type", "hidden");
					ccHidElement1.setAttribute("name", "stockID");
					ccHidElement1.setAttribute("id", "stockID");
					ccHidElement1.setAttribute("value", stockid);
				var ccHidElement2 = document.createElement("input");
					ccHidElement2.setAttribute("type", "hidden");
					ccHidElement2.setAttribute("name", "lineNO");
					ccHidElement2.setAttribute("id", "lineNO");
					ccHidElement2.setAttribute("value", lineNo);
				var ccHidElement3 = document.createElement("input");
					ccHidElement3.setAttribute("type", "hidden");
					ccHidElement3.setAttribute("name", "renID");
					ccHidElement3.setAttribute("id", "renID");
					ccHidElement3.setAttribute("value", renId);
				var ccHidElement4 = document.createElement("input");
					ccHidElement4.setAttribute("type", "hidden");
					ccHidElement4.setAttribute("name", "batchNO");
					ccHidElement4.setAttribute("id", "batchNO");
					ccHidElement4.setAttribute("value", batchNo);
				var ccHidElement5 = document.createElement("input");
					ccHidElement5.setAttribute("type", "hidden");
					ccHidElement5.setAttribute("name", "matID");
					ccHidElement5.setAttribute("id", "matID");
					ccHidElement5.setAttribute("value", matId);	
				var ccHidElement6 = document.createElement("input");
					ccHidElement6.setAttribute("type", "hidden");
					ccHidElement6.setAttribute("name", "requestedQuant");
					ccHidElement6.setAttribute("id", "requestedQuant");
					ccHidElement6.setAttribute("value", reqRetQuant);	
					//Added by rajababu
					var ccHidElement7 = document.createElement("input");
					ccHidElement7.setAttribute("type", "hidden");
					ccHidElement7.setAttribute("name", "storeId");
					ccHidElement7.setAttribute("id", "storeId");
					ccHidElement7.setAttribute("value", storeId);
					var ccHidElement8 = document.createElement("input");
					ccHidElement8.setAttribute("type", "hidden");
					ccHidElement8.setAttribute("name", "locId");
					ccHidElement8.setAttribute("id", "locId");
					ccHidElement8.setAttribute("value", locationId);
					var ccHidElement9 = document.createElement("input");
					ccHidElement9.setAttribute("type", "hidden");
					ccHidElement9.setAttribute("name", "expDate");
					ccHidElement9.setAttribute("id", "expDate");
					ccHidElement9.setAttribute("value", expDate);
					//end by rajababu
				var formEl = document.createElement("form");
					formEl.setAttribute("name","saveForm");
					formEl.setAttribute("id","saveForm");
					formEl.setAttribute("method","POST");
				ccLabel.appendChild(ccElement);
				ccLabel.appendChild(ccHidElement1);
				ccLabel.appendChild(ccHidElement2);
				ccLabel.appendChild(ccHidElement3);
				ccLabel.appendChild(ccHidElement4);
				ccLabel.appendChild(ccHidElement5);
				ccLabel.appendChild(ccHidElement6);
				ccLabel.appendChild(ccHidElement7);
				ccLabel.appendChild(ccHidElement8);
				ccLabel.appendChild(ccHidElement9);
				divTag1.appendChild(ccLabel);
				formEl.appendChild(divTag1);
				formEl.appendChild(divTag2);
				$('#dialog-form').append(formEl);
				$( "#dialog-form" ).dialog( "open" );
			}
			
			$(function() {
				$( "#dialog-form" ).dialog({
					autoOpen: false,
					height: 180,
					width: 350,
					modal: true,
					buttons: {
						Cancel: function() {
							$( this ).dialog( "close" );
						},
						"Confirm": function() {
							var quant		=	$("#quantity").val();
							var stockID		=	$("#stockID").val();
							var lineNO		=	$("#lineNO").val();
							var renID		=	$("#renID").val();
							var batchNO		=	$("#batchNO").val();
							var matID		=	$("#matID").val();
							var reqQuant	=	$("#requestedQuant").val();
							var storeID	    =	$("#storeId").val();
							var locID       =	$("#locId").val();
							var expDate       =	$("#expDate").val();
							if(quant=="" || isNaN(quant)){
								jQuery.blockUI( {
									theme:     true,
									title:    'IPD Stock Return',
									message:  'Please Enter a valid Qunatity',
									timeout:   2000
								});
								document.getElementById('quantity').value	=	"";
								document.getElementById('quantity').focus();
							}else if (parseInt(quant) > parseInt(reqQuant)){
								jQuery.blockUI( {
									theme:     true,
									title:    'IPD Stock Return',
									message:  'Maximum quantity that can be returned is '+reqQuant,
									timeout:   2000
								});
								document.getElementById('quantity').value	=	"";
								document.getElementById('quantity').focus();
							}else{
								var jqxhr 		= 	$.post("ipPharmacyStockReturn.do?dispatch=confirmReturn", {type: "data", retQty:quant,stockid:stockID,lineNo:lineNO,renId:renID,batchNo:batchNO,matId:matID,storeId:storeID,locId:locID,expDt:expDate,success: function (data) {	}	})
													.done(function(responseText) { 
														jQuery.blockUI( {
															theme:     true,
															title:    'IPD Stock Return',
															message:  responseText,
															timeout:   2000
														});
														grid_refresh();
													});
								$(this).dialog("close");
							}
							
						}
					},
					close: function() {
						$(this).dialog("close");
					}
				});
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				grid_refresh();	
			});
			
			$(function(){
				  var myTable=$('#patient').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'IPD Drugs Return Search', 
								message:  'Special symbols are not allowed', 
								timeout:   2000 
							});
							$(this).val("");
							return false;
						}else {
							myTable.fnFilter($(this).val());
						}
					});
				});
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>IPD Drugs Return Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchPharmacyStockReturn.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Encounter Id</th>
										<th>Drug Name</th>
										<th>Batch No.</th>
										<th>Issue Qty</th>
										<th>Return Qty</th>
										<th>Confirm</th>
										<th>Cancel</th>
										<th>Stock Id</th>
										<th>Line No</th>
										<th>Rendered Id</th>
										<th>Material Id</th>
										<th>Store Id</th>
										<th>Location Id</th>
										<th>Exp Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<div id="dialog-form" title="Acknowledge Quantity">
			
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/> 
				</form>
			</div>
		</div>
    </body>