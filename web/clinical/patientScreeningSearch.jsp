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
			$('#screening tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#screening tbody tr").live('dblclick',function (event) {
				$('#fromDate').removeClass("validate[required,custom[custdate],past[now]] text-input datepicker");
				$('#toDate').removeClass("validate[required,custom[custdate],future[#fromDate]] text-input datepicker");
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("patientScreeningId").value	=	aData[0];
				}
				document.searchForm.dispatch.value	=	'display';
				$('#searchForm').trigger('submit');
			});
			
			
				// grab the button and assign event
			$('#search').live('click', function (event) {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					grid_refresh();
				}
			});
			var oTable;
			function grid_refresh() {
				var fromDate1=document.getElementById('fromDate').value;
				var toDate1=document.getElementById('toDate').value;
				var oTable1 = $("#screening").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#screening").dataTable( {
								"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
																	$(nRow).children().each(function(index, td) {							
																				if(index == 4)  {							
																					if ($(td).html() === "HIGH") {
																						$(td).parent().css("color", "#e30450");
																					}else if ($(td).html() === "LOW"){
																						$(td).parent().css("color", "#007836");
																					} else{
																						$(td).parent().css("color", "###FF8C00");
																					}		
																				}
																	});                       
																	return nRow;
																},
								"bServerSide": true,
								"sAjaxSource": "screeningSearch.do?dispatch=search&fromDate1="+fromDate1+"&toDate1="+toDate1+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							//oTable.fnSetColumnVis( 0, false );
			}
			
			/* Ajax Data grid*/
			
			$(document).ready(function () {
				grid_refresh();
				$("#searchForm").validationEngine();
			});
			
		</script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3> Patient Screening Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="screeningSearch.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="screening" class="display">
								<thead>
									<tr>
										<th width="25%">PatientScreening ID</th>
										<th width="25%">Patient ID</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Episode ID</th>
										<th width="25%">Risk</th>
										<th width="25%">Counselling Needed</th>
										<th width="25%">Review Date</th>
										<th width="25%">Generated Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientScreeningId" id="patientScreeningId"/> 
				</form>
			</div>
		</div>
    </body>