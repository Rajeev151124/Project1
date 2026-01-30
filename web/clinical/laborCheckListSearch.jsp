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
			$('#laborChecklist tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#laborChecklist tbody tr").live('dblclick',function (event) {
				$('#fromDate').removeClass("validate[required,custom[custdate],past[now]] text-input datepicker");
				$('#toDate').removeClass("validate[required,custom[custdate],future[#fromDate]] text-input datepicker");
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("laborCheckListId").value	=	aData[0];
				}
				document.searchForm.dispatch.value	=	'display';
				$('#searchForm').trigger('submit');
			});
			
			$(function() {
				// grab the button and assign event
			  $("#search").click(function() {
			  var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate1=document.getElementById('fromDate').value;
						var toDate1=document.getElementById('toDate').value;
						var oTable1 = $("#laborChecklist").dataTable();
						oTable1.fnDestroy();
						oTable	=	$("#laborChecklist").dataTable( {
										"bServerSide": true,
										"sAjaxSource": "laborchecklistSearchAction.do?dispatch=search&fromDate1="+fromDate1+"&toDate1="+toDate1+"",
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true
									});
								//	oTable.fnSetColumnVis( 0, false );
					}
				});
			}); 
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				var fromDate1=document.getElementById('fromDate').value;
				var toDate1=document.getElementById('toDate').value;
				oTable	=	$("#laborChecklist").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "laborchecklistSearchAction.do?dispatch=search&fromDate1="+fromDate1+"&toDate1="+toDate1+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							$("#searchForm").validationEngine();
			});
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
		</script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3> Labour Checklist Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="laborchecklistSearchAction.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate"  class="input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker" readOnly /></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[optional,custom[custdate],future[#fromDate]] text-input datepicker" readOnly /></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="laborChecklist" class="display" width="100%">
								<thead>
									<tr>
										<th width="25%">Labour Checklist ID</th>
										<th width="25%">Patient ID</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Gender</th>
										<th width="25%">Episode ID</th>
										<th width="25%">Department</th>
										<th width="25%">Ward</th>
										<th width="25%">Bed</th>
										<th width="25%">Consultant Name</th>
										<th width="25%">Remarks</th>
										<th width="25%">Created Date</th>
										<th width="25%">Created Time</th>
										<th width="25%">Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="laborCheckListId" id="laborCheckListId"/> 
				</form>
			</div>
		</div>
    </body>