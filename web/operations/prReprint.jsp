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
			
			function printBill(printPoId) {
					let wind = window.open("Prints/PO" + printPoId + ".pdf", "Report", "toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					if (wind) {
						try {
							wind.focus();
						} catch (e) {
							console.error("Error focusing the window: ", e);
						}
					} else {
						// If the window is null, likely due to pop-up blocking
						console.error("Failed to open the print window. It might be blocked by a pop-up blocker.");
						alert("Please allow pop-ups to view the print preview.");
					}
			}
			function printBill1(printPoId){
				//wind = window.open("Prints/PaymentWaterMark"+printPoId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				//wind.window.focus();
				let wind = window.open("Prints/PaymentWaterMark" + printPoId + ".pdf", "Report", "toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
					if (wind) {
						try {
							wind.focus();
						} catch (e) {
							console.error("Error focusing the window: ", e);
						}
					} else {
						// If the window is null, likely due to pop-up blocking
						console.error("Failed to open the print window. It might be blocked by a pop-up blocker.");
						alert("Please allow pop-ups to view the print preview.");
					}
			}
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			<%	if(request.getAttribute("fromDate") != null){%>
					$("#fromDate").val('<%=request.getAttribute("fromDate").toString()%>');
			<%	}if(request.getAttribute("toDate") != null){%>
					$("#toDate").val('<%=request.getAttribute("toDate").toString()%>');
			<%	}%>
				grid_refresh();
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});				
				<%	if(request.getAttribute("printPoId") != null){
					String id = request.getAttribute("printPoId").toString(); %>
					printBill('<%=id%>');

			<%	}if(request.getAttribute("printDuplicatePoId") != null){
				String id = request.getAttribute("printDuplicatePoId").toString(); %>
				printBill1('<%=id%>');

			<%	}	%>
			});
			
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#prReprintTbl").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#prReprintTbl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "prsave.do?dispatch=prReprintSearch&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "name" },
												{ "sName": "genBy" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																//receipt(oData[0],oData[1]);
																document.getElementById("prId").value=oData[0];
																document.getElementById("duplicateprintId").value="";
																document.searchForm.dispatch.value	=	'printPR';
																$("#searchForm")[0].submit();
																return false;
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Duplicate Print</button>');
															b.button();
															b.on('click',function(){
																//duplicateReceipt(oData[0],oData[1]);
																document.getElementById("prId").value=oData[0];
																document.getElementById("duplicateprintId").value="duplicateprintId";
																
																document.searchForm.dispatch.value	=	'printPR';
																$("#searchForm")[0].submit();	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
											  ]
							});			  
			}
			/* function receipt(billNo,patientId){
				var queryString 	= 	"";	 
				var pid				= 	patientId;	
				var receiptNo		=	billNo;
				queryString = queryString +"patientId="+pid+"&receiptNo="+receiptNo;   
				MM_openBrWindow('prPrint.jsp?'+queryString,'','width=750,height=900');
				return false;
			}
			function duplicateReceipt(billNo,patientId){
				var queryString 	= 	"";	 
				var pid				= 	patientId;	
				var receiptNo		=	billNo;
				queryString = queryString +"patientId="+pid+"&receiptNo="+receiptNo+"&duplicate=duplicate";   
				MM_openBrWindow('prPrint.jsp?'+queryString,'','width=750,height=900');
				return false;
			} */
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
					}
				});
			});
			$(function(){
			  var myTable=$('#prReprintTbl').dataTable();			  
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
					<h3>PR Reprint</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="prsave.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date<span class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date<span class="mandatory">*</span></td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="prReprintTbl" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%">PR No.</th>
										<th width="25%">Name</th>
										<th width="10%">Generated By</th>
										<th width="10%">Print</th>
										<th width="25%">Duplicate Print</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="prId" id="prId"/>
						<input type="hidden" name="duplicateprintId" id="duplicateprintId"/>
						<input type="hidden" name="requestFrom" id="requestFrom" value="prReprintTbl"/>
					
				</form>
			</div>
		</div>
    </body>