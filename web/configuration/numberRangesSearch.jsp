    <head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#ranges tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#ranges tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("numberRangesId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#ranges").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "numberRangesSearchAction.do?dispatch=search",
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
					<h3>Number Ranges Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="numberRangesSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="ranges" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th width="25%">Document Type</th>
										<th width="30%">Service Entity</th>
										<th width="25%">Prefix</th>
										<th width="20%">From No.</th>
										<th width="25%">To No.</th>
										<th width="20%">Current No.</th>
										<th width="25%">Year</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch" />
					<input type="hidden" id="numberRangesId" name="numberRangesId"/>
				</form>
			</div>
		</div>
    </body>