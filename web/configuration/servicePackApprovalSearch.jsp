    <head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			
			$("#servicePackApproval tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("servicePackAppId").value			=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#servicePackApproval").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchServicePackApprovalAction.do?dispatch=search",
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
					<h3>Service Package Approval Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchServicePackApprovalAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="servicePackApproval" class="display">
								<thead>
									<tr>
										<th width="25%">ServicePackApprvID</th>
										<th width="25%">ServiceName</th>
										<th width="25%">Payer</th>
										<th width="25%">Rate</th>
										<th width="25%">Approval</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="servicePackAppId" name="servicePackAppId"/>
				</form>
			</div>
		</div>
    </body>