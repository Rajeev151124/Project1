    <head>    
		<script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#purchaseConditions tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#purchaseConditions tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("payerPlanId").value		=	aData[2];
					document.searchForm.dispatch.value	=	'displayPurchaseConditions';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#purchaseConditions").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "purchaseConditionsSearchAction.do?dispatch=searchPurchaseConditions",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": false,
													"bSortable": false,
													"bVisible": false },
												{  "sName": "ptype"},
												{  "sName": "ppId",
													"bSearchable": false,
													"bSortable": false,
													"bVisible": false },
												{ "sName": "Pricing_Procedure"},
												{ "sName": "Condition_Type"} ]
							});
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Condition Records(Purchase) & Calculation Rules Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="purchaseConditionsSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="purchaseConditions" class="display">
								<thead>
									<tr>
										<th width="25%">Id</th>
										<th width="25%">Pricing Type</th>
										<th width="25%">Pricing Procedure Id</th>
										<th width="25%">Pricing Procedure</th>
										<th width="25%">Condition Type</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="payerPlanId" name="payerPlanId"/>
				</form>
			</div>
		</div>
    </body>