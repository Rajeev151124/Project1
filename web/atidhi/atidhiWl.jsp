<%@ page import="java.util.Date"%>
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
			
			$('#searchAtidhi tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				});
			
			$('#searchAtidhi tbody tr').live('click', function (event) {
				$('#fromDate').removeClass('validate[required,custom[custdate],past[now]]');
				$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]]');	
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("atidhiId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayAtidhi';
					$('#searchForm').trigger('submit');
				}
			});
			$(function () {
			$("#search").click(function() {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					var fromDate=	document.getElementById("fromDate").value;
					var toDate	=	document.getElementById("toDate").value;
					var oTable1 = $("#searchAtidhi").dataTable();
					oTable1.fnDestroy();
					oTable		=	$("#searchAtidhi").dataTable({
												"bServerSide": true,
												"sAjaxSource": "searchAtidhiBookingAction.do?dispatch=searchAtidhi&fromDate="+fromDate+"&toDate="+toDate,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												
									} );
					oTable.fnSetColumnVis( 0, false );
					
				}
			});
		});
			function gridRefresh() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#searchAtidhi").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#searchAtidhi").dataTable({
											"bServerSide": true,
											"sAjaxSource": "searchAtidhiBookingAction.do?dispatch=searchAtidhi&fromDate="+fromDate+"&toDate="+toDate,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true
								} );
			}
			
			
			/* Ajax Data grid*/
			//var oTableOpd;
			var oTable;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				gridRefresh();
			});
			
			function refresh(){
				gridRefresh();
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Athidhi Search</h3>
				</div>
				<form id="searchForm" name="searchForm" action="searchAtidhiBookingAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search" /></td>
									<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="searchAtidhi" class="display" width="100%">
								<thead>
									<tr>
										<th>Atidhi Id</th>
										<th>Room Booking Id</th>
										<th>Patient Id</th>
										<th>Name</th>
										<th>Attendant Name</th>
										<th>Room No.</th>
										<th>No. of Days</th>
										<th>Paid Amount</th>
										<th>Key charge</th>
										<th>Total Amount</th>
										<th>Room Charges (per day)</th>
									    <th>Generated date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name=atidhiId id="atidhiId"/>
				</form>
			</div>
		</div>
	</body>