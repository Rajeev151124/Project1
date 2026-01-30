    <head>
        <script type="text/javascript">
		
			/*--row click event to capture row value which is invisible--*/
			$('#customerMaster tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#customerMaster tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("customerSpCode").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayCustomerMaster';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#customerMaster").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "customerMasterSearchAction.do?dispatch=searchCustomerMaster",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{"sName": "CustomerCode"},
												{"sName": "CustomerName"},
												{"sName": "CustomerGroupName"}
											 ]
							});
							//oTable.fnSetColumnVis( 0, false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Customer Masters Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="customerMasterSearchAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="customerMaster" class="display">
								<thead>
									<tr>
										<th>Customer Code</th>
										<th>Customer Name</th>
										<th>Customer Group Name</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="customerSpCode" id="customerSpCode"/>
				</form>
			</div>
		</div>
    </body>