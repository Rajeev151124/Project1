	<head>
		<script type="text/javascript">
		
			/*--row click event to capture row value which is invisible--*/
			$('#eqmp tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#eqmp tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("equipmentId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#eqmp").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchEqmp.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Asset Master Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchEqmp.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="eqmp" class="display">
								<thead>
									<tr>
										<th width="25%">Asset Id</th>
										<th width="25%">Asset Name</th>
										<th width="25%">Asset Type</th>
										<th width="25%">Manufacturer</th>
										<th width="25%">Activity Area</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="equipmentId" id="equipmentId"/>
				</form>
			</div>
		</div>
    </body>