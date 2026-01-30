	<head>
        <script type="text/javascript">
		
			function set(target){
				document.searchForm.dispatch.value=target;
			}
			
			/*--row click event to capture row value which is invisible--*/
			$('#fiscalvariant tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
				
			$("#fiscalvariant tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("fyVariantId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
				
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable=$("#fiscalvariant").dataTable({
					"bServerSide": true,
					"sAjaxSource": "fiscalSearchAction.do?dispatch=search",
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
					<h3>Fiscal Variant Search </h3>    
				</div>
				<FORM name="searchForm" id="searchForm" action="fiscalSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="fiscalvariant" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Fiscal Variant Code</th>
										<th>Fiscal Variant Name</th>
										<th>Posting Periods</th>
										<th>Special Periods</th>
									</tr>
								</thead>
								<tbody>
								</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="fyVariantId" id="fyVariantId"/>
				</form>
			</div>
		</div>
    </body>