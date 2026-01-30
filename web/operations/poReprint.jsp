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
			<%	if(request.getAttribute("fromDate") != null){%>
					$("#fromDate").val('<%=request.getAttribute("fromDate").toString()%>');
			<%	}if(request.getAttribute("toDate") != null){%>
					$("#toDate").val('<%=request.getAttribute("toDate").toString()%>');
			<%	}%>
				grid_refresh();
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});				
				<%	if(request.getAttribute("printPoId") != null){
					String id = request.getAttribute("printPoId").toString();
					String[] args= id.split("-"); 
					String randomNo = args[0];
					String porecId  = args[1];%>
					printBill('<%=porecId%>','<%=randomNo%>');

			<%	}	%>
			});
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#poReprint").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#poReprint").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "purchaseOrderAction.do?dispatch=poReprintSearch&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "vendor" },
												{ "sName": "grandTotal" },
												{ "sName": "genBy" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																//receipt(oData[0],oData[1]);
																document.getElementById("tempId").value=oData[0];
																document.searchForm.dispatch.value	=	'printPO';
																$("#searchForm")[0].submit();
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},
											],
										"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
												var row = aiDisplay.toString().split(",");
												var grandTtl = 0.00;
												if (row.length >= 1 && aiDisplay.toString() != "") {
													for ( var i = 0; i < row.length; i++) {
														grandTtl  += aaData[row[i]][2] * 1;
													}
												document.getElementById("total").innerHTML=grandTtl.toFixed(2);
											  }
											}
										
							});			  
			}
			function printBill(printPoId,randomNo){
				wind = window.open("Prints/"+randomNo+"PO"+printPoId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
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
			  var myTable=$('#poReprint').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'PO Reprint', 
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
					<h3>PO Reprint</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="purchaseOrderAction.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="poReprint" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%">PO No.</th>
										<th width="25%">Vendor</th>
										<th width="15%">Total Amount</th>
										<th width="20%">Generated By</th>
										<th width="10%">Print</th>
										<!-- <th width="25%">Duplicate Print</th> -->
									</tr>
								</thead>
								<tbody> </tbody>
								<tfoot><tr bgcolor="#DCDCDC"><td></td><td style="font-weight:bold;" align="right">Total :</td><td id="total" align="left"></td><td></td><td></td></tr></tfoot>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="tempId" id="tempId"/>
					<input type="hidden" name="requestFrom" id="requestFrom" value="PoReprint"/>
				</form>
			</div>
		</div>
    </body>