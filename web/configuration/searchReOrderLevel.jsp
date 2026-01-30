    <head> 
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#testGroup tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#testGroup tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("materialServiceSpId").value	=	aData[0];
					document.searchForm.dispatch.value			=	'displayReOrderLevel';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#testGroup").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchUpdateReOrderLevelAction.do?dispatch=searchReOrderLevel",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
						//	oTable.fnSetColumnVis( 0, false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Reorder Level Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchUpdateReOrderLevelAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="testGroup" class="display">
								<thead>
									<tr>
										<!-- <th width="25%">ReOrder Level Id</th> -->
										<th width="25%">Material Id</th>
										<th width="25%">Material Desc</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="reOrderLevelId" name="reOrderLevelId"/>
					<input type="hidden" id="materialServiceSpId" name="materialServiceSpId"/>
				</form>
			</div>
		</div>
    </body>