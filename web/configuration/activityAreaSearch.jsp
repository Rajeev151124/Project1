    <head> 
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#activityAreas tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#activityAreas tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("activityAreaId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayActivityArea';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#activityAreas").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "activityAreaSearchAction.do?dispatch=searchActivityArea",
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
				   <h3>Activity Area Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="activityAreaSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="activityAreas" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th width="40%">Activity Area Code</th>
										<th width="60%">Activity Area Description</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="activityAreaId" name="activityAreaId"/>
				</form>
			</div>
		</div>
    </body>