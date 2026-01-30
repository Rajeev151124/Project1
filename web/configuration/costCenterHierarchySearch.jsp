	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#costCenterHierarchys tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#costCenterHierarchys tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("costCenterHierarchyId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayCostCenterHierarchy';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#costCenterHierarchys").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "costCenterHierarchySearchAction.do?dispatch=searchCostCenterHierarchy",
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
					<h3>Cost Center Hierarchy Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="costCenterHierarchySearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="costCenterHierarchys" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th width="40%">Cost Center Hierarchy Code</th>
										<th width="60%">Cost Center Hierarchy Description</th>
										
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="costCenterHierarchyId" name="costCenterHierarchyId"/>
				</form>
			</div>
		</div>
    </body>