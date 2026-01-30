	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#accountDetermination tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#accountDetermination tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("masterAccountDeterminationId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayAccountDetermination';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#accountDetermination").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "accountDeterminationSearchAction.do?dispatch=searchAccountDetermination",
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
					<h3>SDFI Determination Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="accountDeterminationSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="accountDetermination" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Group</th>
										<th>Service Entity</th>										
										<th>Location</th>
										<th>Chart Of A/c	</th>
										<th>Patient Category</th>
										<th>Transaction Type</th>
										<th>Document Type</th>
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
					<input type="hidden" id="masterAccountDeterminationId" name="masterAccountDeterminationId"/>
				</form>
			</div>
		</div>
    </body>