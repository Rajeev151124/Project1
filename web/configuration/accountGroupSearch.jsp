	<head>
		<script type="text/javascript">
		
			$('#companies tbody tr').live('click', function (event) {        
				$(oTable.fnSettings().aoData).each(function (){
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#companies tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("accountGroupId").value=aData[0];
					document.searchForm.dispatch.value='displayAccountGroup';
					$('#searchForm').trigger('submit');
				}				
			});
		
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable=$("#companies").dataTable({
					"bServerSide": true,
					"sAjaxSource": "searchAccountGroupAction.do?dispatch=searchAccountGroup",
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
					<h3>Account Groups Search</h3>    
				</div>
				<form name="searchForm" id="searchForm"  action="searchAccountGroupAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="companies" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Account Group Code</th>
										<th>Account Group Description</th>
										<th>From No.</th>
										<th>To No.</th>
										<th>Account Type</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="accountGroupId" id="accountGroupId"/>
				</form>
			</div>
		</div>
    </body>