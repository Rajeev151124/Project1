	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$("#nursetorate tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("nursingCategoryAssgnId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#nursetorate").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchAssgnNurseStationRateTypeAction.do?dispatch=search",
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
					<h3>Assign Rate Type To Nursing Station Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchAssgnNurseStationRateTypeAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="nursetorate" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Service Entity</th>
										<th>Location</th>
										<th>Building</th>
										<th>Floor</th>
										<th>Nursing Station</th>
										<th>Rate Type</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="nursingCategoryAssgnId" id="nursingCategoryAssgnId"/>
				</form>
			</div>
		</div>
    </body>