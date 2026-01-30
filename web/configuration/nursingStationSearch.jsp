	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$("#nurse tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("nursingStationId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#nurse").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchNursingStationAction.do?dispatch=search",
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
					<h3>Nursing Station Codes Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchNursingStationAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id=nurse class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Nursing Station Code</th>
										<th>Nursing Station Description</th>
										<th>Floor</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="nursingStationId" id="nursingStationId"/>
				</form>
			</div>
		</div>
    </body>