    <head> 
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#swabResultTbl tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#swabResultTbl tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("swabCollectionResultId").value	=	aData[0];
					document.searchForm.dispatch.value			=	'displayResultEntry';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#swabResultTbl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchInfectionAction.do?dispatch=searchResultEntry",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});						
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Swab Collection List For Result Entry</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="verifyResultEnrtyAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="swabResultTbl" class="display">
								<thead>
									<tr>
										<th>Swab Collection Id</th>
										<th>Swab Collection Area</th>
										<th>Swab Collected by</th>
										<th>Collection Date</th>
										<th>Investigation Date</th>
										<th>Organism</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="swabCollectionResultId" name="swabCollectionResultId"/> 
				</form>
			</div>
		</div>
    </body>