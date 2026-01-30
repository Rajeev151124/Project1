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
			function dateFormat(date, format) {
					// Calculate date parts and replace instances in format string accordingly
					format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
					format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
					format = format.replace("YYYY", date.getFullYear());
					return format;
				}
			function gridRefresh() {
					var fromDate=	document.getElementById("fromDate").value;
					var toDate	=	document.getElementById("toDate").value;
					var oTable1 = $("#predonor").dataTable();
					oTable1.fnDestroy();
					oTable		=	$("#predonor").dataTable({
												"bServerSide": true,
												"sAjaxSource": "searchPreDonorWLAction.do?dispatch=searchPreDonorWL&fromDate="+fromDate+"&toDate="+toDate,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												
									} );
			}
			/*--row click event to capture row value which is invisible--*/
			$('#predonor tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$('#predonor tbody tr').live('click', function (event) {
				$('#fromDate').removeClass('validate[required,custom[custdate],past[now]]');
				$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]]');		
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					//document.getElementById("predonorId").value	=	aData[0];
					var url='donationDetailsAction.do?dispatch=getDonationRegDetails&donorId='+aData[0]+'&preDonorId='+aData[2];
					var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:800; dialogHeight:550;');
				}
			});
			 $('#search').live('click', function (event) {
			   var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
				
				gridRefresh();
				
				}
				//gridSampleCollected()
			});
			
			function refresh(){
				gridRefresh();
			}
			
			// RePrint functionality Added by (Vijay M)
			
			$(function() {
				$('#fromDate1').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
				$('#toDate1').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
			});
			
			 $('#search1').live('click', function (event) {
			    var formStatus = $('#searchForm1').validationEngine('validate');
				if(formStatus) {
				
				gridRefresh1();
				
				}
				//gridSampleCollected()
			});
			
		    function gridRefresh1() {
					var fromDate=	document.getElementById("fromDate1").value;
					var toDate	=	document.getElementById("toDate1").value;
					var oTable1 = $("#predonor1").dataTable();
					oTable1.fnDestroy();
					oTable2		=	$("#predonor1").dataTable({
												"bServerSide": true,
												"sAjaxSource": "searchPreDonorWLAction.do?dispatch=searchPreDonorWL&fromDate="+fromDate+"&toDate="+toDate,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												
									} );
			}
			
			/*--row click event to capture row value which is invisible--*/
			$('#predonor1 tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable2.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$('#predonor1 tbody tr').live('click', function (event) {
				$('#fromDate1').removeClass('validate[required,custom[custdate],past[now]]');
				$('#toDate1').removeClass('validate[required,custom[custdate],future[#fromDate1],past[now]]');		
				var aData = oTable2.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					//document.getElementById("predonorId").value	=	aData[0];
					var url		=	'preDonorBarCodePrint.jsp?preDonorId='+aData[2];
					window.open(url,'123','height=450, width=700');
				}
			});
			
			function refresh1(){
				gridRefresh1();
			}
			
			/* Ajax Data grid*/
			//var oTableOpd;
			var oTable;
			var oTable2;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#fromDate1").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate1").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$("#searchForm1").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				gridRefresh();
				gridRefresh1();
			});
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Blood Unit WL Search</h3>
				</div>
				<form id="searchForm" name="searchForm" action="searchPreDonorWLAction" method="post">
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
							<table id="predonor" class="display" width="100%">
								<thead>
									<tr>
										<th>Donor Id</th>
										<th>Donor Name</th>
										<th>Pre Donor Id</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Blood Group</th>
										<th>Generated by</th>
										<th>Generated Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="donationId" id="donationId"/>
				</form>
				<div style="" id="titletxt">
					<h3>RePrint WL</h3>
				</div>
				<form id="searchForm1" name="searchForm1" action="searchPreDonorWLAction" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate1" name="fromDate1" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate1" name="toDate1" class="input_field_medium validate[required,custom[custdate],future[#fromDate1],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search1" name="search1" value="Search" /></td>
									<td align="right" width="53%"><a href="javascript:refresh1();" ><b>Refresh</b></a></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="predonor1" class="display" width="100%">
								<thead>
									<tr>
										<th>Donor Id</th>
										<th>Donor Name</th>
										<th>Pre Donor Id</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Blood Group</th>
										<th>Generated by</th>
										<th>Generated Date</th>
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