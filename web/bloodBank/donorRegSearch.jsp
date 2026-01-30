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
			
			$('#donor tbody tr').live('click', function (event) {
				$('#fromDate').removeClass('validate[required,custom[custdate],past[now]] ');
				$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]]');
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("donorId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}
			});
			function gridRefresh() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#donor").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#donor").dataTable({
											"bServerSide": true,
											"sAjaxSource": "searchDonorRegAction.do?dispatch=searchDonorReg&fromDate="+fromDate+"&toDate="+toDate,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	{  "sName": "donorId"},
															{ "sName": "name" },
															{ "sName": "age"},
															{ "sName": "gender"},
															{ "sName": "bloodGroup"},
															{ "sName": "mobileNo"},
															{ "sName": "telephoneNo"},
															{ "sName": "isNeedBlood",bVisible:false},
															{ "sName": "address1"}
															
														 ],
											"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
													if (aData[8] == "1") {
														$('td', nRow).css("background-color", "#93FFE8");
													}else{
														$('td', nRow).css("color", "#000");
													}
											}
								} );
			}
			function dateFormat(date, format) {
					// Calculate date parts and replace instances in format string accordingly
					format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
					format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
					format = format.replace("YYYY", date.getFullYear());
					return format;
				}
			
			/* Ajax Data grid*/
			//var oTableOpd;
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				gridRefresh();
			});
			
			function refresh(){
				gridRefresh();
			}
			$(function () {
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate=	document.getElementById("fromDate").value;
						var toDate	=	document.getElementById("toDate").value;
						var oTable1 = $("#donor").dataTable();
						oTable1.fnDestroy();
						oTable		=	$("#donor").dataTable({
													"bServerSide": true,
													"sAjaxSource": "searchDonorRegAction.do?dispatch=searchDonorReg&fromDate="+fromDate+"&toDate="+toDate,
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{  "sName": "donorId"},
															{ "sName": "name" },
															{ "sName": "age"},
															{ "sName": "gender"},
															{ "sName": "bloodGroup"},
															{ "sName": "mobileNo"},
															{ "sName": "telephoneNo"},
															{ "sName": "isNeedBlood",bVisible:false},
															{ "sName": "address1"}	
														 ],
													"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
														if (aData[8] == "1") {
															$('td', nRow).css("background-color", "#93FFE8");
														}else{
															$('td', nRow).css("color", "#000");
														}
													}
										} );
					
						}
				});
			});
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Donor Registration Search</h3>
				</div>
				<form id="searchForm" name="searchForm" action="searchDonorRegAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
									<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="donor" class="display" width="100%">
								<thead>
									<tr>
										<th>Donor Id</th>
										<th>Name</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Blood Group</th>
										<th>Mobile No</th>
										<th>Telephone No</th>
										<th>IsNeedOfBlood</th>
										<th>Address</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="donorId" id="donorId"/>
				</form>
			</div>
		</div>
	</body>