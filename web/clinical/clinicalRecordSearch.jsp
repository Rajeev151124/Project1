    <head>
        <script type="text/javascript">
		
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
			
			/*--row click event to capture row value which is invisible--*/
			$('#clinicalRecord tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#clinicalRecord tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("docID").value	=	aData[0];
				}
				document.searchForm.dispatch.value	=	'display';
				$('#searchForm').trigger('submit');
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#clinicalRecord").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "clinicalSearchAction.do?dispatch=searchClinicalRecord",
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
					<h3>Clinical Record  Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="clinicalSearchAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="clinicalRecord" class="display">
								<thead>
									<tr>
										<th width="25%">Clinical Record Id</th>
										<th width="25%">Patient ID</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Episode Id</th>
										<th width="25%">Generated Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="docID" id="docID"/> 
				</form>
			</div>
		</div>
    </body>