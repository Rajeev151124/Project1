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
					
			$('#postissued tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			$(function () {
			$("#search").click(function() {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					var fromDate=	document.getElementById("fromDate").value;
					var toDate	=	document.getElementById("toDate").value;
					var oTable1 = $("#postissued").dataTable();
					oTable1.fnDestroy();
					oTable		=	$("#postissued").dataTable({
												"bServerSide": true,
												"sAjaxSource": "postIssueWLAction.do?dispatch=searchPostIssuedWL&fromDate="+fromDate+"&toDate="+toDate,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												
									} );
					
				}
			});
		});
		$('#postissued tbody tr').live('click', function (event) {
			$('#fromDate').removeClass('validate[required,custom[custdate],past[now]]');
			$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]]');		
			var aData = oTable.fnGetData(this); // get datarow
			/*assign a value to display*/
			if (null != aData) {  // null if we clicked on title row
				//document.getElementById("predonorId").value	=	aData[0];
				var url='reactionDetailsAction.do?dispatch=getPatientIssueDetails&patId='+aData[0]+'&issueId='+aData[11];
				var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:800; dialogHeight:550;');
			}
		});
		
		function gridRefresh() {
			var fromDate=	document.getElementById("fromDate").value;
			var toDate	=	document.getElementById("toDate").value;
			var oTable1 = $("#postissued").dataTable();
			oTable1.fnDestroy();
			oTable		=	$("#postissued").dataTable({
										"bServerSide": true,
										"sAjaxSource": "postIssueWLAction.do?dispatch=searchPostIssuedWL&fromDate="+fromDate+"&toDate="+toDate,
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										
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
			
			$(function(){
				  var myTable=$('#postissued').dataTable();			  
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
					<h3>Post Issue WL Search</h3>
				</div>
				<form id="searchForm" name="searchForm" action="postIssueWLAction.do" method="post">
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
							<table id="postissued" class="display" width="100%">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Patient Blood Group</th>
										<th>Pre Donor Id</th>
										<th>Donor Name</th>
										<th>Donor Blood Group</th>
										<th>Component</th>
										<th>Issued Qty</th>
										<th>Status</th>
										<th>Generated By</th>
										<th>Issued Date</th>
										<th>Issue Id</th>
										<th>Split Id</th>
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