	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#cctoVal tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#cctoVal tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("assignCostComponentValuationId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayCostCompTOValAssign';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#cctoVal").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "costCompToValClassAssignSearchAction.do?dispatch=searchCostCompTOValAssign",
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
					<h3>Cost Component To Valuation Class Assign Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="costCompToValClassAssignSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="cctoVal" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Valuation Calss</th>
										<th>Valuation GL A/c Code</th>
										<th>Valuation GL A/c Description</th>
										<th>Cost Component</th>
										<th>Cost GL A/c Code</th>
										<th>Cost GL A/c Description</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="assignCostComponentValuationId" name="assignCostComponentValuationId"/> 
				</form>
			</div>
		</div>
    </body>