	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			
			$("#wardoccupancy tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("wardOccupancyId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#wardoccupancy").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchWardOccupancyAction.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false,false );
			});
			
        </script>
    </head>	
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Ward Occupancy Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchWardOccupancyAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="wardoccupancy" class="display">
								<thead>
									<tr>
										<th width="25%">Id</th>
										<th width="25%">Business Transaction Type</th>
										<th width="25%">Ward Occupancy Description</th>
										<th width="25%">Country</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="wardOccupancyId" id="wardOccupancyId"/>
				</form>
			</div>
		</div>
    </body>