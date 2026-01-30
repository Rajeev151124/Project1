	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#mmfiIntegration tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#mmfiIntegration tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("mmfiIntegrationId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayMMFIIntegration';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#mmfiIntegration").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "mmfintegrationsearchAction.do?dispatch=searchMMFIIntegration",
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
					<h3>MMFI Integration Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="mmfintegrationsearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="mmfiIntegration" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Group</th>
										<th>Service Entity</th>										
										<th>Location</th>
										<th>Valuation Calss</th>
										<th>Movement Type</th>
										<th>Account Key</th>
										<th>Transaction Type</th>
										<th>Credit Posting Key</th>
										<th>Credit A/c Code</th>
										<th>Credit A/c Description</th>
										<th>Debit Posting Key</th>
										<th>Debit A/c Code</th>
										<th>Debit A/c Description</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="mmfiIntegrationId" name="mmfiIntegrationId"/>
				</form>
			</div>
		</div>
    </body>