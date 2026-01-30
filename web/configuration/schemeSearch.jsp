    <head> 
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
// 			$('#scheme tbody tr').live('click', function (event) { 
// 				/*change the color of the row which is selected*/
			
// 			});
			
			$("#scheme tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("schemeId").value	=	aData[0];
					document.searchForm.dispatch.value			=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#scheme").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchSchemeAction.do?dispatch=search",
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
				   <h3>Scheme Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchSchemeAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="scheme" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th width="40%">Scheme Code</th>
										<th width="60%">Description</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="schemeId" name="schemeId"/> 
				</form>
			</div>
		</div>
    </body>