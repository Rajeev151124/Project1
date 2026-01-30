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
			
			/*--row click event to capture row value which is invisible--*/
			$('#assetSheet tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#assetSheet tbody tr").live('click',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("assetservicesheetid").value	=	aData[1];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
					/* if(aData[10]!="1"){
						document.getElementById("assetservicesheetid").value	=	aData[1];
						document.searchForm.dispatch.value	=	'display';
						$('#searchForm').trigger('submit');
					}else{
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Patient Registration Search', 
							message:  'User '+aData[11]+' is editing this record', 
							timeout:   2000 
						});
					} */
				}				
			});
			
			function grid_refresh() {
				var fromDate="";
				var toDate="";
				var oTable1 = $("#assetSheet").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#assetSheet").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchUpdateAssetSheetAction.do?dispatch=search&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "S.no" },
								              	{  "sName": "assetSheetId" },
												{  "sName": "companyCode" },
												{  "sName": "assetName" },
												{  "sName": "Warrany Year" },
												{  "sName": "Warrany Month" },
												{ "sName": "serviceStartDate" },
												{ "sName": "serviceEndDate" },
												{ "sName": "serviceCompanyName"},
												{ "sName": "mailId"},
												{ "sName": "contactNumber"}
											 ]	
							});	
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
			
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				//$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				//$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				grid_refresh();	
				 var myTable=$('#assetSheet').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Asset Sheet', 
								message:  'Special symbols not allowed', 
								timeout:   2000 
							});
							$(this).val("");
							return false;
						}else {
							myTable.fnFilter($(this).val());
						}
					});
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});				
				//$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				//$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));				
			});
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			$(function(){
			 
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Asset Sheet Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchUpdateAssetSheetAction.do" method="get">			
					<div id="container">
						<div>
							<table style="display:none">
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
							<table id="assetSheet" class="display">
								<thead>
									<tr>
										<th width="1%">S.No</th>
										<th width="1%">Asset Sheet Id</th>
										<th width="10%">Company code</th>
										<th width="10%">Asset Name</th>
										<th width="10%">Warranty Year</th>
										<th width="10%">Warranty Month</th>
										<th width="20%">Service Start Date</th>
										<th width="10%">Service End Date</th>
										<th width="10%">Service Company Name</th>
										<th width="10%">Mail Id</th>
										<th width="10%">Contact Number</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="assetservicesheetid" id="assetservicesheetid"/> 
				</form>
			</div>
		</div>
    </body>