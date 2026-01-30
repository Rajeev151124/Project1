	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#prCostEl tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#prCostEl tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("priCostEltId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayprCostElement';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#prCostEl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "primaryCostElementSearchAction.do?dispatch=searchPrimaryCostElement",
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
					<h3>Primary Cost Element Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="primaryCostElementSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="prCostEl" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th width="30%">Primary Cost Element Code</th>
										<th width="35%">Primary Cost Element Description</th>										
										<th width="20%">Controlling Area</th>
										<th width="15%">Category</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="priCostEltId" name="priCostEltId"/>
				</form>
			</div>
		</div>
    </body>