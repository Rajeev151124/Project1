	<head>	
		<script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#tests tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#tests tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("testId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#tests").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchTestAction.do?dispatch=searchTest",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{ "sName": "Id",
												  "bSearchable": false,
												  "bSortable": false,
												  "bVisible": false },
												{ "sName": "test_desc" },
												{ "sName": "expect_time" } ,
												{ "sName": "samp_collect","bSearchable": false,
												  "bSortable": false,
												  "bVisible": true },
												{ "sName": "out_source","bSearchable": false,
												  "bSortable": false,
												  "bVisible": true }
											 ]
							});
							//oTable.fnSetColumnVis( 0, false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Test Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchTestAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="tests" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Test Desctiption</th>
										<th>Expected Time(in days)</th>
										<th>Sample Collected</th>
										<th>Outsourced</th>										
									</tr>
								</thead>
								<tbody>
								</tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="testId" id="testId"/>
				</form>
			</div>
		</div>
    </body>