	<head>
        <script type="text/javascript">
		
			/*--row click event to capture row value which is invisible--*/
			$('#CAsearch tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#CAsearch tbody tr").live('dblclick', function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("controlAreaId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});

			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable=$("#CAsearch").dataTable({
					"bServerSide": true,
					"sAjaxSource": "searchAction.do?dispatch=search",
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
				   <h3>Controlling Area Search</h3>    
				</div>
				<form name="searchForm" id="searchForm" action="searchAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="CAsearch" class="display">
								<thead>
									<tr>
										<th>Controlling Area Id</th>
										<th>Controlling Area Code</th>
										<th>Controlling Area Name</th>
										<th>Service Entity</th>
									</tr>
								</thead>
								<tbody>
								</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="controlAreaId" id="controlAreaId"/>
				</form>
			</div>
		</div>
    </body>