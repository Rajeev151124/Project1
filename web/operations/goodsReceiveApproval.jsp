<%@ page import="java.util.Date"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%
TokenProcessor tp		=	TokenProcessor.getInstance();
tp.saveToken(request);
%>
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
			
			/*--row click event to capture row value which is invisible--*/
			$('#grnApprovalTbl tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#grnApprovalTbl tbody tr").live('click',function (event) {
				$('#fromDate').removeClass('validate[required,custom[custdate]]');
				$('#toDate').removeClass('validate[required,custom[custdate]]');		
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (aData!=null) {  // null if we clicked on title row
					document.getElementById("grnId").value	=	aData[0];
					document.getElementById("poId").value	=	aData[1];
					//ashok
					if(document.getElementById("poId").value =='0'){
					document.searchForm.dispatch.value	=	'displayGRNForOthers';
					}else{
						document.searchForm.dispatch.value	=	'displayGRN';
					}
					
					$('#searchForm').trigger('submit');
				}
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				grid_refresh();
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
				<%	if(request.getAttribute("mess") != null) {
					String status 			=	(String) request.getAttribute("mess");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'GRN Approval', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
			<%	} %>
			});
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#grnApprovalTbl").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#grnApprovalTbl").dataTable( {
								"oTableTools": {
									"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
									"aButtons": [
										"copy",
										"csv",
										"xls",
										{
											"sExtends": "pdf",
											"sPdfOrientation": "landscape",
											"sPdfMessage": "GRN List"
										},
										//"print"
									]
								},
								"sDom": 'W T<"clear">lfrtip',
								"bServerSide": true,
								"sAjaxSource": "goodsreceived.do?dispatch=searchGoodsApprovalWL&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "poId" },
												{ "sName": "vendorName" },
												{ "sName": "store" },
												{ "sName": "challanNo" },
												{ "sName": "Net Amount" },
												{ "sName": "genDate" },
												{ "sName": "genBy" }
												
											  ]
							});			  
			}
			/* function printFile(prId){
				wind = window.open("Prints/GRPurchaseOrder"+prId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function printFile1(grnOthersId){
				wind = window.open("Prints/GROthers"+grnOthersId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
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
			  var myTable=$('#grnApprovalTbl').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'GRN RePrint', 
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
			
			<%if(request.getAttribute("grnreceiptId")!=null && !request.getAttribute("grnreceiptId").equals("")){
				String recId	=	request.getAttribute("grnreceiptId").toString();%>
				printFile('<%=recId%>');
			<%	}if(request.getAttribute("grnothersreceiptId")!=null && !request.getAttribute("grnothersreceiptId").equals("")){
				String recId	=	request.getAttribute("grnothersreceiptId").toString();
				String[] args= recId.split("-"); 
				String randomNo = args[0];
				String grnrecId  = args[1];%>
				printFile1('<%=grnrecId%>','<%=randomNo%>');
			<%}%>
					
			function printFile(receiptId){
				wind = window.open("Prints/"+receiptId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function printFile1(grnOthersId,randomNo){
				wind = window.open("Prints/"+randomNo+"GROthers"+grnOthersId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>GRN Approval WL</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="goodsreceived.do" method="post">			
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
							<table id="grnApprovalTbl" class="display" width="100%">
								<thead>
									<tr>
										<th>GRN No.</th>
										<th >PO No.</th>
										<th  width="15%">Vendor</th>
										<th >Store</th>
										<th width="8%">Invoice No.</th>
										<th width="8%">Amount (Rs.)</th>
										<th >Generated Date</th>
										<th width="15%">Generated By</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="grnId" id="grnId"/>
					<input type="hidden" name="poId" id="poId"/>
					
				</form>
			</div>
		</div>
    </body>