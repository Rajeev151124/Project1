<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<% 	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy"); %>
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
			
			function parseDate(str) {
				var mdy = str.split('/')
				return new Date(mdy[2], mdy[1],mdy[0]-1);
			}

			function daydiff(second,first) {
				return (second-first)/(1000*60*60*24);
			}	
			function dateFormat(date, format) {
					// Calculate date parts and replace instances in format string accordingly
					format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
					format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
					format = format.replace("YYYY", date.getFullYear());
					return format;
				}		
			$('#predonor tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			$('#predonor tbody tr').live('click', function (event) {
				$('#fromDate').removeClass('validate[required,custom[custdate],past[now]]');
				$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]] ');	
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("donorId").value	=	aData[0];
			<%		long serverTime 					=	System.currentTimeMillis();
					java.util.Date resultdate 			=	new java.util.Date(serverTime);
					String currentDate					=	upSdf.format(resultdate);	 %>
					var diff = daydiff(parseDate('<%=currentDate%>'), parseDate(aData[8]));
					if(diff < 90){
						jQuery.blockUI({ 
							theme:     true, 
							message:  'Donor is not eligible to donate Blood Before 3 Months', 
							timeout:   2000 
						});
					}else{
						document.searchForm.dispatch.value	=	'displayPreDonation';
						$('#searchForm').trigger('submit');
					}
				}
			});
			$(function () {
			$("#search").click(function() {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					var fromDate=	document.getElementById("fromDate").value;
					var toDate	=	document.getElementById("toDate").value;
					var oTable1 = $("#predonor").dataTable();
					oTable1.fnDestroy();
					oTable		=	$("#predonor").dataTable({
												"bServerSide": true,
												"sAjaxSource": "predonationRegWL.do?dispatch=searchPreDonorRegWL&fromDate="+fromDate+"&toDate="+toDate,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												
									} );
					oTable.fnSetColumnVis( 0, false,false);
					
				}
			});
		});
		
		function gridRefresh() {
			var fromDate=	document.getElementById("fromDate").value;
			var toDate	=	document.getElementById("toDate").value;
			var oTable1 = $("#predonor").dataTable();
			oTable1.fnDestroy();
			oTable		=	$("#predonor").dataTable({
										"bServerSide": true,
										"sAjaxSource": "predonationRegWL.do?dispatch=searchPreDonorRegWL&fromDate="+fromDate+"&toDate="+toDate,
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										
							} );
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
			
			$(function(){
				  var myTable=$('#predonor').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Donor Work List', 
								message:  'Special symbols are not allowed', 
								timeout:   2000 
							});
							$(this).val("");
							return false;
						}else {
							myTable.fnFilter($(this).val());
						}
					});
				});
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Donor Consent WL </h3>
				</div>
				<form id="searchForm" name="searchForm" action="predonationRegWL.do" method="post">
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
										<th>Donor ID</th>
										<th>Donor Name</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Blood Group</th>
										<th>Generated by</th>
										<th>Generated Date</th>
										<th>Pre Donor ID</th>
										<th>Pre Donation Date</th>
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