	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#serviceEntitys tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#serviceEntitys tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("serviceMaterialGroupId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayMaterialGroup';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#serviceEntitys").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchMaterialGroupAction.do?dispatch=searchMaterialGroup",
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
					<h3>Material Group Search </h3>    
				</div>
				<form id="searchForm"name="searchForm" action="searchMaterialGroupAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="serviceEntitys" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th width="25%">Material Group Code</th>
										<th width="25%">Material Group Description</th>
										<th width="25%">Stockable</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="serviceMaterialGroupId" id="serviceMaterialGroupId"/>
				</form>
			</div>
		</div>
    </body>