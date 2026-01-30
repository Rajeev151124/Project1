<%@ page import="java.util.Date"%>
	<head>
		<script type="text/javascript">
		
			$(function() {
				$('#fromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
			});

		$('#donarWl tbody tr').live('click', function (event) {
			$('#fromDate').removeClass('validate[required,custom[custdate],past[now]]');
			$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]]');		
			var aData = oTable3.fnGetData(this); // get datarow
			/*assign a value to display*/
			if (null != aData) {  // null if we clicked on title row
				//document.getElementById("predonorId").value	=	aData[0];
				var url='bloodComponentAction.do?dispatch=getDonationRegDetailsForComponent&donorId='+aData[1]+'&preDonorId='+aData[3]+'&donationId='+aData[0]+'&bagType='+aData[4]+'&status='+aData[12];
				var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1200; dialogHeight:550;');
			}
		});
		
		function gridRefresh1() {
					var fromDate=	document.getElementById("fromDate").value;
					var toDate	=	document.getElementById("toDate").value;
					var oTable2 = $("#donarWl").dataTable();
					oTable2.fnDestroy();
					oTable3		=	$("#donarWl").dataTable({
												"bServerSide": true,
												"sAjaxSource": "searchPreDonorWLAction.do?dispatch=searchDonationDetailsForCmpSplitting&fromDate="+fromDate+"&toDate="+toDate,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												
									} );
			}
			$('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
				gridRefresh1();
				
				}
				//gridSampleCollected()
			});
			function dateFormat(date, format) {
					// Calculate date parts and replace instances in format string accordingly
					format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
					format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
					format = format.replace("YYYY", date.getFullYear());
					return format;
				}
			/* Ajax Data grid*/
			//var oTableOpd;
			var oTable3;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				gridRefresh1();
			});
			
			function refresh(){
				gridRefresh1();
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Component Splitting WL Search</h3>
				</div>
				<form id="searchForm" name="searchForm" action="searchcomponentSplittingWLAction" method="post">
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
							
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Donation Details</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="donarWl" class="display" width="100%">
								<thead>
									<tr>
										<th>Donation Id</th>
										<th>Donor Id</th>
										<th>Donor Name</th>
										<th>Pre Donor Id</th>
										<th>Blood Bag Type</th>
										<th>Volume</th>
										<th>Start Date</th>
										<th>Start Time</th>
										<th>End Date</th>
										<th>End Time</th>
										<th>Collected By</th>
										<th>Generated Date</th>
										<th>Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="donationId" id="donationId"/>
				</form>
			</div>
		</div>