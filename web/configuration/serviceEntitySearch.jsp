	<head>
        <script type="text/javascript">
		
			$('#serviceEntitys tbody tr').live('click', function (event) {        
				$(oTable.fnSettings().aoData).each(function (){
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#serviceEntitys tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) { // null if we clicked on title row
					document.getElementById("serviceEntityId").value=aData[0];
					document.searchForm.dispatch.value='display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#serviceEntitys").dataTable({
								"bServerSide": true,
								"sAjaxSource": "searchServiceEntityAction.do?dispatch=search",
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
					<h3>Service Entity Search </h3>    
				</div>
				<form name="searchForm" id="searchForm" action="searchServiceEntityAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="serviceEntitys" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th width="25%">Company Code</th>
										<th width="25%">Company Description</th>
										<th width="25%">Country</th>
										<th width="25%">State</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="serviceEntityId" id="serviceEntityId"/>
				</form>
			</div>
		</div>
	</body>