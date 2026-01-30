	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#patientCategory tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#patientCategory tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("patientCategoryId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#patientCategory").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchPatientCategoryAction.do?dispatch=search",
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
					<h3>Patient Category Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchPatientCategoryAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="patientCategory" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Patient Category Code</th>
										<th>Patient Codes Description</th>
										<th>Amount</th>
										<th>G/L Account</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientCategoryId" id="patientCategoryId"/>
				</form>
			</div>
		</div>
    </body>