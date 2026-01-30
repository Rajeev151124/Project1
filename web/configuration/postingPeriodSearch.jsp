	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#periods tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#periods tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("postingId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#periods").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "postingSearchAction.do?dispatch=search",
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
					<h3>Posting Period Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="postingSearchAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="periods" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Fiscal Variant Code</th>
										<th>Language Desc</th>
										<th>Fiscal Month</th>
										<th>Fiscal Day</th>
										<th>Period</th>
										<th>Description</th>
										<th>Year Shift</th>
									</tr>
								</thead>
								<tbody></tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="postingId" id="postingId"/>
				</form>
			</div>
		</div>
	</body>