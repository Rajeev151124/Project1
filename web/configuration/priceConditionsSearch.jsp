    <head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#priceConditions tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#priceConditions tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("serviceId").value			=	aData[1];
					document.getElementById("payerPlanId").value		=	aData[3];
					document.getElementById("serviceGroupId").value		=	aData[5];
					document.getElementById("categoryId").value			=	aData[9];
					document.searchForm.dispatch.value	=	'displayPriceConditions';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#priceConditions").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "priceConditionsSearchAction.do?dispatch=searchPriceConditions",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false,false );
							oTable.fnSetColumnVis( 1, false,false );
							oTable.fnSetColumnVis( 3, false,false );
							oTable.fnSetColumnVis( 5, false,false );
							oTable.fnSetColumnVis( 7, false,false );
							oTable.fnSetColumnVis( 9, false,false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Condition Records(Services) & Calculation Rules Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="priceConditionsSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="priceConditions" class="display">
								<thead>
									<tr>
										<th width="25%">Pricing conditions Id</th>
										<th width="25%">Service Id</th>
										<th width="25%">Service</th>
										<th width="25%">Pricing Procedure Id</th>
										<th width="25%">Pricing Procedure</th>
										<th width="25%">Service Group Id</th>
										<th width="25%">Service Group</th>
										<th width="25%">Condition Type Id</th>
										<th width="25%">Condition Type</th>
										<th width="25%">Category Id</th>
										<th width="25%">Category Type</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="serviceId" name="serviceId"/>
					<input type="hidden" id="payerPlanId" name="payerPlanId"/>
					<input type="hidden" id="serviceGroupId" name="serviceGroupId"/>
					<input type="hidden" id="categoryId" name="categoryId"/>
				</form>
			</div>
		</div>
    </body>