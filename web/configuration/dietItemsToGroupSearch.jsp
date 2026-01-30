    <head> 
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#dietItemAssign tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#dietItemAssign tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("dietItemId").value	=	aData[0];
					document.searchForm.dispatch.value				=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#dietItemAssign").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchAssignDietItemsAction.do?dispatch=search",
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
				   <h3>Diet Items To Diet Group Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchAssignDietItemsAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="dietItemAssign" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th width="40%">Diet group</th>
										<th width="60%">Diet Item</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="dietItemId" name="dietItemId"/> 
				</form>
			</div>
		</div>
    </body>