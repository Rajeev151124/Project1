<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>

	<head>
	   <script type="text/javascript"  src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript" src="js/vfs_fonts.js"></script>
		<script type="text/javascript" src="js/generic.js"></script>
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
				 <%	if(request.getAttribute("printVendorReturnsId") != null){
						String id = request.getAttribute("printVendorReturnsId").toString(); %>
						printFile('<%=id%>');
				<%	}	%>
			
			
			});
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#vendorReturnReprintTbl").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#vendorReturnReprintTbl").dataTable( {
								"oTableTools": {
									"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
									"aButtons": [
										"copy",
										"csv",
										"xls",
										{
											"sExtends": "pdf",
											"sPdfOrientation": "landscape",
											"sPdfMessage": "Vendor List"
										},
										//"print"
									]
								},
								"sDom": 'W T<"clear">lfrtip',
								"bServerSide": true,
								"sAjaxSource": "itemWiseVendorReturnsAction.do?dispatch=vendorReturnReprintSearch&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "returned Header Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												
												{ "sName": "vendorName" },
												{ "sName": "returned amt" },
												{ "sName": "returnedBy" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																document.getElementById("returnHeaderId").value=oData[0];
																document.searchForm.dispatch.value	=	'printForVendorReturns';
																  $("#searchForm")[0].submit();
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
											],
											"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
												var row = aiDisplay.toString().split(",");
												var grandTtl = 0.00;
												if (row.length >= 1 && aiDisplay.toString() != "") {
													for ( var i = 0; i < row.length; i++) {
														grandTtl  += aaData[row[i]][2] * 1;
													}
												document.getElementById("totalReturnedAmt").innerHTML=grandTtl.toFixed(2);
											  }
											}
										
							});			  
			}
			function printFile(prId){
				wind = window.open("Prints/GRReturn"+prId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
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
			  var myTable=$('#vendorReturnReprintTbl').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Vendor Return RePrint', 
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
					<h3>Vendor Return RePrint</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="itemWiseVendorReturnsAction.do" method="post">			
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
							<table id="vendorReturnReprintTbl" class="display" width="100%">
								<thead>
									<tr>

									    <th width="10%">Returned ID</th>
									    <th width="25%">Vendor</th>
										<th width="15%">Returned Amount</th>
										<th width="20%">Returned By</th>
										<th width="12%">Print</th>
									</tr>
								</thead>
								<tbody> </tbody>
							<tfoot><tr bgcolor="#DCDCDC"><td></td><td align="right"><b>Total</b></td><td id="totalReturnedAmt"></td><td></td><td></td></tr></tfoot>
							
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="returnHeaderId" id="returnHeaderId"/>
					
				</form>
			</div>
		</div>
    </body>