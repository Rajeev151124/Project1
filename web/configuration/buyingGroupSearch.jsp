	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#companies tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#companies tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("buyingGroupId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#companies").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "buyingSearchAction.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false, false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Buying Group Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="buyingSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="companies" class="display">
								<thead>
									<tr>
										<th>Buying Group Id</th>								
										<th>Buying Group Code</th>
										<th>Buying Group Description</th>
										<th>Telephone No.</th>
										<th>Extension</th>
										<th>Fax No.</th>
										<th>Email Id</th>								
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="buyingGroupId" id="buyingGroupId"/>
				</form>
			</div>
		</div>
    </body>