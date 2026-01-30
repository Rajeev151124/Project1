	<head>
		<script type="text/javascript">
		
			function set(target){
				document.searchForm.dispatch.value=target;
			}
			
			$('#variant tbody tr').live('click', function (event) {        
				var aData = oTable.fnGetData(this); // get datarow
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function (){
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#variant tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("openClosePostingPeriodsId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayOpenclosepostingperiod';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable=$("#variant").dataTable({
					"bServerSide": true,
					"sAjaxSource": "searchopenclosepostingAction.do?dispatch=searchOpenclosepostingperiod",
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
					<h3>Open Close Posting Period Search</h3>    
				</div>
				<form name="searchForm" id="searchForm" action="searchopenclosepostingAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="variant" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Posting Period Variant</th>
										<th>Account Type</th>
										<th>From A/C No</th>
										<th>To A/C No</th>
										<th>From Period</th>
										<th>Year</th>
										<th>To Period </th>	
										<th>Year</th>
										<th>From Period</th>
										<th>Year</th>
										<th>To Period </th>	
										<th>Year</th>								
									</tr>
								</thead>
								<tbody></tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="openClosePostingPeriodsId" id="openClosePostingPeriodsId"/>
				</form>
			</div>
		</div>
	</body>