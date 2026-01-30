<%@ page import="java.util.Date"%>
	<head>
		<script type="text/javascript">
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			<%	
			if(request.getAttribute("fromDate") != null){ %>
				document.getElementById('fromDate').value = '<%=request.getAttribute("fromDate")%>'
			<%	}	%>
			<%	if(request.getAttribute("toDate") != null){ %>
				document.getElementById('toDate').value = '<%=request.getAttribute("toDate")%>'
			<%	}	%>
				$(function() {
				// grab the button and assign event
				//$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();	
						grid_refresh1();
						grid_refresh3();
						grid_refresh4();						
					}
				//});
				});
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("printFinalPatientId") != null){
					String id = request.getAttribute("printFinalPatientId").toString(); %>
					printBill('<%=id%>');

			<%	}	%>
			<%	if(request.getAttribute("printStockId") != null){
					String id = request.getAttribute("printStockId").toString(); %>
					printBillOPD('<%=id%>');
			<%	}	%>
			<%	if(request.getAttribute("pdfId") != null){	
					String id = request.getAttribute("pdfId").toString(); %>
					printBillIPD('<%=id%>');
			<%	}
				if(request.getAttribute("pdfReturnedId") != null){%>
		            printBillForReturnedItems('<%=request.getAttribute("pdfReturnedId").toString()%>');
            <%	}	if(request.getAttribute("pdfUnReturnedId") != null){%>
			        printBillForUnReturnedItems('<%=request.getAttribute("pdfUnReturnedId").toString()%>');
	        <%	}	if(request.getAttribute("pdfUnReturnedId1") != null){%>
	       			 printBillForUnReturnedItems('<%=request.getAttribute("pdfUnReturnedId1").toString()%>');
			<%}%>
			});
			
			function printBill(printPatientId){
				wind = window.open("Prints/rptPharmacyStockIssuePayment"+printPatientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			
			function printBillOPD(id){
				wind = window.open("Prints/"+id+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			
			function printBillIPD(printStockIssueId){
				wind = window.open("Prints/Pharmacy"+printStockIssueId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			
			function printBillForReturnedItems(idReturn){
				var wind1 = "";
				wind1 = window.open("Prints/PharmacyReturnedBill"+idReturn+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
			}
            function printBillForUnReturnedItems(idReturn){
				var wind1 = "";
				wind1 = window.open("Prints/PharmacyUnReturnedBill"+idReturn+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind1.window.focus();
			}

			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchPharmacyReceipt.do?dispatch=searchBillReprint&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "billAmt" },
												{ "sName": "generatedDate" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																if(oData[8]=="retail"){
																	document.getElementById("printPatientId").value=oData[1];
																	document.getElementById("printStockId").value=oData[7];
																	document.searchForm.dispatch.value	=	'printBill';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="opd"){
																	document.getElementById("printStockId").value=oData[7];
																	document.searchForm.dispatch.value	=	'printBillReprint';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="ipd" && oData[3]!=''){
																	document.getElementById("printStockId").value=oData[7];
																	document.searchForm.dispatch.value	=	'reprintIPDBill';
																	$("#searchForm")[0].submit();
																}else {
																	document.getElementById("printStockId").value=oData[7];
																	document.getElementById("ipPharmacyWlBill").value=oData[8];
																	document.searchForm.dispatch.value	=	'reprintIPDBill';
																	$("#searchForm")[0].submit();
																}
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">withOutPrint</button>');
															b.button();
															b.on('click',function(){
																if(oData[8]=="retail"){
																	document.getElementById("printPatientId").value=oData[1];
																	document.getElementById("printStockId").value=oData[7];
																	document.searchForm.dispatch.value	=	'printBillWithOut';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="opd"){
																	document.getElementById("printStockId").value=oData[7];
																	document.searchForm.dispatch.value	=	'printBillReprintWithOut';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="ipd" && oData[3]!=''){
																	document.getElementById("printStockId").value=oData[7];
																	document.searchForm.dispatch.value	=	'reprintIPDBillWithOut';
																	$("#searchForm")[0].submit();
																}else {
																	document.getElementById("printStockId").value=oData[7];
																	document.getElementById("ipPharmacyWlBill").value=oData[8];
																	document.searchForm.dispatch.value	=	'reprintIPDBillWithOut';
																	$("#searchForm")[0].submit();
																}
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},
												{ "sName": "stockissueID" },
												{ "sName": "customerType" }
											  ]
							});			  
			}
			function grid_refresh3() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#authPatient").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#authPatient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchPharmacyReceipt.do?dispatch=searchBillReprint&fromDate="+fromDate+"&toDate="+toDate+"&authorizeGrid=authorized",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "billAmt" },
												{ "sName": "generatedDate" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																if(oData[8]=="retail"){
																	document.getElementById("printPatientId").value=oData[1];
																	document.getElementById("printStockId").value=oData[7];
																	document.getElementById("receiptIdForRec").value=oData[0];
																	document.searchForm.dispatch.value	=	'printBill';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="opd"){
																	document.getElementById("printStockId").value=oData[7];
																	document.getElementById("receiptIdForRec").value=oData[0];
																	document.searchForm.dispatch.value	=	'printBillReprint';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="ipd"){
																	document.getElementById("printStockId").value=oData[7];
																	document.searchForm.dispatch.value	=	'reprintIPDBill';
																	$("#searchForm")[0].submit();
																}
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">withOutPrint</button>');
															b.button();
															b.on('click',function(){
																if(oData[8]=="retail"){
																	document.getElementById("printPatientId").value=oData[1];
																	document.getElementById("printStockId").value=oData[7];
																	document.getElementById("receiptIdForRec").value=oData[0];
																	document.searchForm.dispatch.value	=	'printBillWithOut';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="opd"){
																	document.getElementById("printStockId").value=oData[7];
																	document.getElementById("receiptIdForRec").value=oData[0];
																	document.searchForm.dispatch.value	=	'printBillReprintWithOut';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="ipd"){
																	document.getElementById("printStockId").value=oData[7];
																	document.searchForm.dispatch.value	=	'reprintIPDBillWithOut';
																	$("#searchForm")[0].submit();
																}
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},
												{ "sName": "stockissueID" },
												{ "sName": "customerType" }
											  ]
							});			  
			}
			function grid_refresh4() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#authPatientBill").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#authPatientBill").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchPharmacyReceipt.do?dispatch=searchBillReprint&fromDate="+fromDate+"&toDate="+toDate+"&authorizeGrid=pharAuthoBillGrid",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "billAmt" },
												{ "sName": "generatedDate" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																
																if(oData[8]=="retail"){
																	document.getElementById("printPatientId").value=oData[1];
																	document.getElementById("printStockId").value=oData[7];
																	document.getElementById("totalBillAmt").value=oData[1];
																	document.getElementById("receiptIdForRec").value=oData[0];
																	document.searchForm.dispatch.value	=	'printBill';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="opd"){
																	document.getElementById("printStockId").value=oData[7];
																	document.getElementById("totalBillAmt").value=oData[1];
																	document.getElementById("receiptIdForRec").value=oData[0];
																	document.searchForm.dispatch.value	=	'printBillReprint';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="ipd"){
																	document.getElementById("printStockId").value=oData[7];
																	document.searchForm.dispatch.value	=	'reprintIPDBill';
																	$("#searchForm")[0].submit();
																}
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">withOutPrint</button>');
															b.button();
															b.on('click',function(){
																if(oData[8]=="retail"){
																	document.getElementById("printPatientId").value=oData[1];
																	document.getElementById("printStockId").value=oData[7];
																	document.getElementById("receiptIdForRec").value=oData[0];
																	document.getElementById("totalBillAmt").value=oData[1];
																	document.searchForm.dispatch.value	=	'printBillWithOut';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="opd"){
																	document.getElementById("printStockId").value=oData[7];
																	document.getElementById("totalBillAmt").value=oData[1];
																	document.getElementById("receiptIdForRec").value=oData[0];
																	document.searchForm.dispatch.value	=	'printBillReprintWithOut';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="ipd"){
																	document.getElementById("printStockId").value=oData[7];
																	document.searchForm.dispatch.value	=	'reprintIPDBillWithOut';
																	$("#searchForm")[0].submit();
																}
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},
												{ "sName": "stockissueID" },
												{ "sName": "customerType" }
											  ]
							});			  
			}
			function grid_refresh1() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#returnPatient").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#returnPatient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchPharmacyReceipt.do?dispatch=searchReturnBillReprint&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "patId" },
												{ "sName": "patName" },
												{ "sName": "billAmt" },
												{ "sName": "billReturnAmt" },
												{ "sName": "generatedDate" },
												{ "sName": "retunDate" },
												{ "sName": "retunId" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
															
																	document.getElementById("printPatientId").value=oData[0];
																	document.getElementById("printReturnId").value=oData[7];
																	document.searchForm.dispatch.value	=	'printReturnBill';
																	$("#searchForm")[0].submit();
																
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">UnReturn Print</button>');
															b.button();
															b.on('click',function(){
															
																	document.getElementById("printPatientId").value=oData[0];
																	document.getElementById("printReturnId").value=oData[7];
																	document.searchForm.dispatch.value	=	'printUnReturnBill';
																	$("#searchForm")[0].submit();
																
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
												/*{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">withOutPrint</button>');
															b.button();
															b.on('click',function(){
																if(oData[8]=="retail"){
																	document.getElementById("printPatientId").value=oData[1];
																	document.getElementById("printStockId").value=oData[7];
																	document.searchForm.dispatch.value	=	'printBillWithOut';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="opd"){
																	document.getElementById("printStockId").value=oData[7];
																	document.searchForm.dispatch.value	=	'printBillReprintWithOut';
																	$("#searchForm")[0].submit();
																}else if(oData[8]=="ipd"){
																	document.getElementById("printStockId").value=oData[7];
																	document.searchForm.dispatch.value	=	'reprintIPDBillWithOut';
																	$("#searchForm")[0].submit();
																}
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},*/
											  ]
							});			  
			}
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();	
						grid_refresh1();
						grid_refresh3();
						grid_refresh4();						
					}
				});
			});
			
			$(function(){
			  var myTable=$('#patient').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Receipt Search', 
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
			$(function(){
			  var myTable=$('#returnPatient').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Receipt Search', 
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
			$(function(){
			 var myTable=$('#authPatient').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Receipt Search', 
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
					<h3>Pharmacy Receipt Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchPharmacyReceipt.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
						<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Pharmacy Bill</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%">Receipt No.</th>
										<th width="25%">Patient Id</th>
										<th width="25%">Patient Name</th>
										<th width="10%">Bill Amount</th>
										<th width="10%">Generated Date</th>
										<th width="10%">Print</th>
										<th width="10%">Print without Logo</th>
										<th width="10%">Stock Issue Id</th>
										<th width="10%">Customer Type</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<br><br>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Pharmacy Authorized bills</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="authPatient" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%">Authorized Id</th>
										<th width="25%">Patient Id</th>
										<th width="25%">Patient Name</th>
										<th width="10%">Bill Amount</th>
										<th width="10%">Generated Date</th>
										<th width="10%">Print</th>
										<th width="10%">Print without Logo</th>
										<th width="10%">Stock Issue Id</th>
										<th width="10%">Customer Type</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<br><br>
							
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Pharmacy Authorized Payment Bills</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="authPatientBill" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%">Receipt Id</th>
										<th width="25%">Patient Id</th>
										<th width="25%">Patient Name</th>
										<th width="10%">Bill Amount</th>
										<th width="10%">Generated Date</th>
										<th width="10%">Print</th>
										<th width="10%">Print without Logo</th>
										<th width="10%">Stock Issue Id</th>
										<th width="10%">Customer Type</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<br><br>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Pharmacy Return Bill</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="returnPatient" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%">Bill No.</th>
										<th width="25%">Patient Id</th>
										<th width="25%">Patient Name</th>
										<th width="10%">Bill Amount</th>
										<th width="10%">Return Amount</th>
										<th width="10%">Bill Generated Date</th>
										<th width="10%">Bill Return Date</th>
										<th width="10%">Return Id</th>
										<th width="10%">Print</th>
										<th width="10%">UnReturnPrint</th>
										
									</tr>
								</thead>
								<tbody>
								</tbody>
							</table>
							
							
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="printPatientId" id="printPatientId"/>
					<input type="hidden" name="printReturnId" id="printReturnId"/>
					<input type="hidden" name="printStockId" id="printStockId"/>
					<input type="hidden" name="receiptIdForRec" id="receiptIdForRec"/>
					
					<input type="hidden" name="printReturnPatientId" id="printReturnPatientId"/>
					<input type="hidden" name="totalBillAmt" id="totalBillAmt"/>
					<input type="hidden" name="ipPharmacyWlBill" id="ipPharmacyWlBill"/>
					
				</form>
			</div>
		</div>
    </body>