	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#subAssetAcquisition tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#subAssetAcquisition tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("subAssetAcquisitionId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displaySubAssetAquisition';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#subAssetAcquisition").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "createSubAssetMasterAction.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns" : [             
																{
																	"sName" : "Sub Asset Acquisition ID"
																},
																{
																	"sName" : "Company Code"
																},
																{
																	"sName" : "Vendor Name"
																},
																{
																	"sName" : "Asset Name"
																},
																{
																	"sName" : "Sub Asset Name"
																},
																{
																	"sName" : "Amount"
																},
																{
																	"sName" : "Document Date"
																},
																{
																	"sName" : "Posting Date"
																},
																{
																	"sName" : "Sub Asset EndDate"
																},
																 ]
													});
							oTable.fnSetColumnVis( 0, false, false );
			});
			
        </script>
    </head>	
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Sub Asset Acquisition Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="createSubAssetMasterAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="subAssetAcquisition" class="display">
								<thead>
									<tr>
									<th>Sub Asset Acquisition ID</th> 	
									   <th>Company Code</th>
										<th>Vendor Name</th>
										<th>Asset Name</th>
										<th>Sub Asset Name</th>
										<th>Amount</th>
										<th>Document Date</th>
										<th>Posting Date</th>
										<th>Sub Asset End Date</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="subAssetAcquisitionId" id="subAssetAcquisitionId"/>
				</form>
			</div>
		</div>
    </body>