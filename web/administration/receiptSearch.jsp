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
			
			/*$('#cancel').live('click', function (event) {
				var flag = $("#searchForm").validationEngine('validate');								
				if(flag){
					var jqxhr = $.post("searchPatient.do?dispatch=cancelReceipt",$( "#searchForm" ).serialize(), {type: "data",success: function (data) {	}	})
								.done(function(responseText) { 
									jQuery.blockUI({ 
										theme:     true, 
										title:    'MAR Save', 
										message:  responseText, 
										timeout:   3000 
									});
									$('#searchForm')[0].reset();
									document.getElementById('cancelDiv').style.display='none';
									grid_refresh();
								})
				}
			});*/
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				grid_refresh();
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});				
			});
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchPatient.do?dispatch=receiptSearch&fromDate="+fromDate+"&toDate="+toDate+"",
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
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																receipt(oData[0],oData[1]);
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
																duplicateReceipt(oData[0],oData[1]);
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
															var b = $('<button style="margin:0">Without Logo Print</button>');
															b.button();
															b.on('click',function(){
																withoutLogoReceipt(oData[0],oData[1]);
																return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
											  ]
							});			  
			}
			function receipt(billNo,patientId){
				var queryString 	= 	"";	 
				var pid				= 	patientId;	
				var receiptNo		=	billNo;
				queryString = queryString +"patientId="+pid+"&receiptNo="+receiptNo;   
				MM_openBrWindow('receipt.jsp?'+queryString,'','width=750,height=900');
				return false;
			}
			function duplicateReceipt(billNo,patientId){
				var queryString 	= 	"";	 
				var pid				= 	patientId;	
				var receiptNo		=	billNo;
				queryString = queryString +"patientId="+pid+"&receiptNo="+receiptNo+"&duplicate=duplicate";   
				MM_openBrWindow('receipt.jsp?'+queryString,'','width=750,height=900');
				return false;
			}
			
			function withoutLogoReceipt(billNo,patientId){
				var queryString 	= 	"";	 
				var pid				= 	patientId;	
				var receiptNo		=	billNo;
				queryString = queryString +"patientId="+pid+"&receiptNo="+receiptNo+"&isLogo=yes";   
				MM_openBrWindow('receipt.jsp?'+queryString,'','width=750,height=900');
				return false;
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
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Receipt Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchPatient.do" method="post">			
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
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%">Receipt No.</th>
										<th width="10%">Patient Id</th>
										<th width="25%">Patient Name</th>
										<th width="10%">Bill Amount</th>
										<th width="10%">Print</th>
										<th width="15%">Duplicate Print</th>
										<th width="20%">Without Logo Print</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<!--<div id="cancelDiv" style="display:none;">
						<table width="100%" border="0">
							<tr>
								<td align="right" width="70%">Reason For Cancel<span class="mandatory">*</span></td>
								<td align="left"><textarea name="reason" id="reason" cols="25" rows="3" style="overflow:auto" class="input_field_color validate[required]"></textarea></td>
								<td><input type="button" name="cancel" id="cancel" value="Receipt Cancel"/></td>
								<input type="hidden" id="receiptId" name="receiptId"/>
							</tr> 
						</table>
					</div>-->
					<input type="hidden" name="dispatch" id="dispatch"/>
					
				</form>
			</div>
		</div>
    </body>