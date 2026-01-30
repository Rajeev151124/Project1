    <head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#payer tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#payer tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("payerPlanId").value	=	aData[0];
				}
				document.searchForm.dispatch.value	=	'display';
				$('#searchForm').trigger('submit');
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#payer").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchPayer.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false,false );
			});
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#searchForm").validationEngine(); // for non ajax calls
			});		
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Payer Plan/Pricing Procedure Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchPayer.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="payer" class="display">
								<thead>
									<tr>
										<th width="25%">Payer Plan Id</th>
										<th width="25%">Payer Plan Name</th>
										<th width="25%">Customer Desc</th>
										<th width="25%">Customer Group</th>
										<th width="25%">Valid From</th>
										<th width="25%">Valid To</th>
										<th width="25%">Service Entity</th>
										<th width="25%">Location</th>
										<th width="25%">Pricing Type</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="payerPlanId" id="payerPlanId"/>
				</form>
			</div>
		</div>
    </body>