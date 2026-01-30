<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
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
			
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				grid_refresh();
				grid_refresh1();
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			<%	if(request.getAttribute("receiptId") != null){
					String id = request.getAttribute("receiptId").toString(); %>

					
			<%	}	%>
			<%	if(request.getAttribute("printStockId") != null){
					String id = request.getAttribute("printStockId").toString(); %>
					printBillOPD('<%=id%>');
			<%	}	%>
			<%	if(request.getAttribute("pdfId") != null){	
					String id = request.getAttribute("pdfId").toString(); %>
					printBillIPD('<%=id%>');
			<%	}	%>			
			});
			
			function printBill(printPatientId){
				wind = window.open("Prints/PaymentWaterMark"+printPatientId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function duplicatePrint(recId){
			var wind1="";
			wind1 = window.open("Prints/Payment"+recId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");		
			wind1.window.focus();
			}
			
			function printBillOPD(id){
				wind = window.open("Prints/"+id+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			
			function printBillIPD(printStockIssueId){
				wind = window.open("Prints/Pharmacy"+printStockIssueId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}

			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientID" ).autocomplete({
					minLength: 4,
					source: "ajaxAction.do?dispatch=searchPatientForBillReprint",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #patientID ").val( ui.item.id );
						document.getElementById("patientID").readOnly=true;
						return false;
					},
					
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientID").value='';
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var patId=document.getElementById('patientID').value;
				if(document.getElementById('patientID1').value!=null && document.getElementById('patientID1').value!=''){
				var patId=document.getElementById('patientID1').value;	
				}
				document.getElementById('FindDup').value="Duplicate";
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "billReprintAction.do?dispatch=searchBillReprint&fromDate="+fromDate+"&toDate="+toDate+"&patId="+patId+"",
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
												{ "sName": "EpisodeId" },
												{ "sName": "BillNo" },
													{ "sName": "BillNo" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){		
															var b = $('<button style="margin:0;font-size:8px" id="a" name="a">Duplicate Print</button>');
															b.button();
															b.on('click',function(){
																	document.getElementById("patientId").value=oData[1];
																	document.getElementById("episodeId").value=oData[6];
																	document.getElementById("receiptId").value=oData[0];
																	document.getElementById("billno").value=oData[7];
																	document.getElementById("episodeType").value=oData[8];
																	document.getElementById("billdate").value=oData[4];
																if(oData[8]=="opd"){
																	var jqxhr = $.post("billReprintAction.do?dispatch=billReprintNew", {type: "data",  receiptId:oData[0],patientId:oData[1],billdate:oData[4],episodeId:oData[6],billno:oData[7],episodeType:oData[8],success: function (data) {	}	})
																		.done(function(responseText) {
																			printBill(oData[0]);
																		})
																	return false;
																}else if(oData[8]=="ipd"){
																	var jqxhr = $.post("billReprintAction.do?dispatch=billReprintNew", {type: "data",  receiptId:oData[0],patientId:oData[1],billdate:oData[4],episodeId:oData[6],billno:oData[7],episodeType:oData[8],success: function (data) {	}	})
																		.done(function(responseText) {
																			printBill(oData[0]);
																		})
																	return false;
																}else if(oData[8]=="rtd"){
																	var jqxhr = $.post("billReprintAction.do?dispatch=billReprintNew", {type: "data",  receiptId:oData[0],patientId:oData[1],billdate:oData[4],episodeId:oData[6],billno:oData[7],episodeType:oData[8],success: function (data) {	}	})
																		.done(function(responseText) {
																			printBill(oData[0]);
																		})
																	return false;
																}
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
											  ]
							});			  
			}
			
			function grid_refresh1() {	
			
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var patId=document.getElementById('patientID').value;
				if(document.getElementById('patientID1').value!=null && document.getElementById('patientID1').value!=''){
				var patId=document.getElementById('patientID1').value;	
				}
				document.getElementById('Find').value="Original";
				var oTable1 = $("#patient1").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#patient1").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "billReprintAction.do?dispatch=searchBillReprint1&fromDate="+fromDate+"&toDate="+toDate+"&patId="+patId+"",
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
												{ "sName": "EpisodeId" },
												{ "sName": "BillNo" },
													{ "sName": "BillNo" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){																											
															var b = $('<button id="dup" name="dup" style="margin:0; font-size:8px" >Original Print</button>');
															b.button();
															b.on('click',function(){
																	document.getElementById("patientId").value=oData[1];
																	document.getElementById("episodeId").value=oData[6];
																	document.getElementById("receiptId").value=oData[0];
																	document.getElementById("billno").value=oData[7];
																	document.getElementById("episodeType").value=oData[8];
																	document.getElementById("billdate").value=oData[4];
																if(oData[8]=="opd"){
																	var jqxhr = $.post("billReprintAction.do?dispatch=billReprintNew", {type: "data", receiptId:oData[0],patientId:oData[1],billdate:oData[4],episodeId:oData[6],billno:oData[7],episodeType:oData[8],success: function (data) {	}	})
																		.done(function(responseText) {
																			duplicatePrint(oData[0]);
																		})
																	return false;
																}else if(oData[8]=="ipd"){
																	var jqxhr = $.post("billReprintAction.do?dispatch=billReprintNew", {type: "data",  receiptId:oData[0],patientId:oData[1],billdate:oData[4],episodeId:oData[6],billno:oData[7],episodeType:oData[8],success: function (data) {	}	})
																		.done(function(responseText) {
																			duplicatePrint(oData[0]);
																		})
																	return false;
																}else if(oData[8]=="rtd"){
																	var jqxhr = $.post("billReprintAction.do?dispatch=billReprintNew", {type: "data", receiptId:oData[0],patientId:oData[1],billdate:oData[4],episodeId:oData[6],billno:oData[7],episodeType:oData[8],success: function (data) {	}	})
																		.done(function(responseText) {
																			duplicatePrint(oData[0]);
																		})
																	return false;
																}
															});
															$(nTd).empty();
															$(nTd).prepend(b);
													},
													"bSortable": false
												}
												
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
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate());
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); 
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			
			$(function() {
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();	
						grid_refresh1();							
					}
				});
				$("#search1").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					
				});
			});
			
			$(function(){
			  var myTable = $('#patient').DataTable();
					   function handleSearchInput(event) {
						var searchTerm = $(this).val();
						if (/[!@#$%^&*()_='",]/.test(searchTerm)) {
							$(this).val("");  
							myTable.search('');  
							myTable.draw(); 
							return; 
						}
						myTable.search(searchTerm).draw();
					}
					$('.dataTables_filter input').on('input', handleSearchInput);
			});
			function resetValues(){
				document.getElementById("patientID").value='';
				document.getElementById("patientID").readOnly= false;
				document.getElementById("patientID1").value='';
				document.getElementById("patientID1").readOnly= false;
			}
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Bill Receipt Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="billReprintAction.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" readOnly  name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" readOnly  name="toDate" class="input_field_medium validate[custom[custdate],future1[#fromDate],past[now]] text-input datepicker"/></td>
									<td align="center"><font color=red>(OR)</font></td>
									<td ><label>Patient ID</label></td>
									<td>  
										<input type="text" id="patientID" name="patientID" class="input_field_medium"/>
									</td>
									<td align="center"><font color=red>(OR)</font></td>
									<td ><label>Patient ID</label></td>
									<td>  
										<input type="text" id="patientID1" name="patientID1" class="input_field_medium"/>
									</td>
									<td align="center"><font color=red>(Without Autofetch)</font></td>									
									<td><input type="button" id="search" name="search" value="Search"/></td>
									<td><input type="button" id="patClear" name="patClear" value="Clear" onclick="resetValues()"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%">Receipt No</th>
										<th width="10%">Patient Id</th>
										<th width="20%">Patient Name</th>
										<th width="10%">Bill Amount</th>
										<th width="10%">Generated Date</th>
											<th width="10%">Type</th>
										<th width="10%">EpisodeId</th>
										<th width="10%">BillNo</th>
										<th width="20%">Duplicate Print</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Original Print</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
						</table>
						<div id="demo_jui">
							<table id="patient1" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%">Receipt No</th>
										<th width="10%">Patient Id</th>
										<th width="20%">Patient Name</th>
										<th width="10%">Bill Amount</th>
										<th width="10%">Generated Date</th>
										<th width="10%">Type</th>
										<th width="10%">EpisodeId</th>
										<th width="10%">BillNo</th>
										<th width="20%">Original Print</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
					<input type="hidden" name="receiptId" id="receiptId"/>
					<input type="hidden" name="episodeType" id="episodeType"/>
					<input type="hidden" name="billno" id="billno"/>
					<input type="hidden" id="billdate" name="billdate">
					<input type="hidden" name="printStockId" id="printStockId"/>
						<input type="hidden" name='Find' id="Find" />
						<input type="hidden" name='FindDup' id="FindDup" />
				</form>
			</div>
		</div>
    </body>