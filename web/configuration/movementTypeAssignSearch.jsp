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
					document.getElementById("movementTypeID").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayMovementTypeAssign';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#companies").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "movementTypeAssignSearchAction.do?dispatch=searchMovementTypeAssign",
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
					<h3>Movement Type Assign Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="movementTypeAssignSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="companies" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Movement Type Code</th>
										<th>Movement Type Description</th>
										<th>Service Entity Code</th>
										<th>Service Entity Description</th>
										<th>Account Key</th>
										<th>Account Key Description</th>
									</tr>
								</thead>
								<tbody></tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="movementTypeID" id="movementTypeID"/>
				</form>
			</div>
		</div>
    </body>