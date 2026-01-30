    <head>    
		<script type="text/javascript">
			$('#cags tbody tr').live('click', function (event) {        
				$(oTable.fnSettings().aoData).each(function (){
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#cags tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) { // null if we clicked on title row
					document.getElementById("cagId").value	=	aData[0];
					document.searchForm.dispatch.value			=	'displayCustomerAccountGroup';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#cags").dataTable({
								"bServerSide": true,
								"sAjaxSource": "customerAccountGroupSearchAction.do?dispatch=searchCustomerAccountGroup",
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
					<h3>Customer Account Group Search</h3>    
				</div>
				<form name="searchForm" id="searchForm" action="customerAccountGroupSearchAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="cags" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>CAG Code</th>
										<th>CAG Description</th>
										<th>Prefix</th>
										<th>From No.</th>
										<th>To No.</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="cagId" id="cagId"/>
				</form>
			</div>
		</div>
    </body>