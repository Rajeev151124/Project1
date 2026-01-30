	<head>	
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#profitCenterGroups tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#profitCenterGroups tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("profitCenterGroupId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayProfitCenterGroup';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#profitCenterGroups").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "profitCenterGroupSearchAction.do?dispatch=searchProfitCenterGroup",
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
					<h3>Profit Center Group Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="profitCenterGroupSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="profitCenterGroups" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th width="40%">Profit Center Group Code</th>
										<th width="60%">Profit Center Group Description</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="profitCenterGroupId" name="profitCenterGroupId"/>
				</form>
			</div>
		</div>
    </body>