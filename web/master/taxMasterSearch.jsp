    <head>
        <script type="text/javascript">
		
			/*--row click event to capture row value which is invisible--*/
			$('#taxMaster tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#taxMaster tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("taxId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayTaxMaster';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#taxMaster").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "taxMasterSearchAction.do?dispatch=searchTaxMaster",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis(0, false,false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Tax Master Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="taxMasterSearchAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="taxMaster" class="display">
								<thead>
									<tr>
										<th>Tax Id</th>
										<th>Tax Name</th>
										<th>Tax Rate</th>
										<th>Tax Exemption Limit</th>
										<th>Service Entity</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="taxId" id="taxId"/>
				</form>
			</div>
		</div>
    </body>