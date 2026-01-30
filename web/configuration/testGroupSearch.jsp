	<head>
		<script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#tests tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#tests tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("testgroupId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayTestGroup';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable=$("#tests").dataTable({
					"bServerSide": true,
					"sAjaxSource": "searchTestGroup.do?dispatch=searchTestGroup",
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
					<h3>Test Group Search </h3>    
				</div>
				<form name="searchForm" id="searchForm" action="searchTestGroup.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="tests" class="display">
								<thead>
									<tr>
										<th>Test Group Id</th>
										<th>Test Group Desctiption</th>
									</tr>
								</thead>
								<tbody></tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="testgroupId" id="testgroupId"/>
				</form>
			</div>
		</div>
    </body>