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
			
			$('#patient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTableOpd.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTableOpd.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
				
				/*	document.getElementById("patientId").value	=	aData[1];
					document.getElementById("episodeId").value	=	aData[5];
					document.getElementById("orderId").value	=	aData[6];
					document.getElementById("generatedDate").value	=	aData[8];
					document.searchForm.dispatch.value	=	'collectSample';
					$('#searchForm').trigger('submit'); */
				}
			});
			
			function gridRefreshSub() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var episodeId1 = "";
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTableOpd		=	$("#patient").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "submissionWLAction.do?dispatch=searchSubmissionWL&fromDate="+fromDate+"&toDate="+toDate+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns":[	{ "sName": "patId&epiId",bVisible:false},
															{ "sName": "patient ID" },
															{ "sName": "Patient Name"},
															{ "sName": "Encounter ID"},
															{ "sName": "Payer Name"},
															{ "sName": "Age"},
															{ "sName": "Gender"},
															{ "sName": "Generated Date"},
															{ "sName": "DischargeBy"},
															{ "sName": "Amount"},
															{ "sName": "Status"}
														]	
									}).makeEditable({
										sUpdateURL: "submissionWLAction.do?dispatch=updateStatus&episodeId="+episodeId1,
										oEditableSettings: { event: 'click' },
										"aoColumns": [
											null,
											null,
											null,
											null,
											null,
											null,
											null,
											null,
											null,
											{
												indicator: 'Updating...',
												tooltip: 'Double Click to change status',
												loadtext: 'loading...',
												type: 'select',
												onblur: 'cancel',
												submit: 'Ok',
												data: '{"Bill Submitted":"Bill Submitted","Bill Claimed":"Bill Claimed"}',
												event     : "click"
											}
										]
									});
							 	//setTimeout(gridRefreshSub, 240000);
			}
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						gridRefreshSub();
					}						
				});
			});
			/* Ajax Data grid*/
			var oTableOpd;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Lab', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>	
				gridRefreshSub();
			});
			
			function refresh(){
				gridRefreshSub();
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Submission Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="submissionWLAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
									<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th>PatientId#EpisodeId</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Encounter Id</th>
										<th>Payer</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Financial Discharge Date</th>
										<th>Discharged By</th>
										<th>Amount</th>
										<th>Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
				</form>
			</div>
		</div>
	</body>