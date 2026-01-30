    <head>
        <script type="text/javascript">
			
			$('#cashierTbl tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("pati").value	=	aData[0];
					document.getElementById("episodeId").value	=	aData[3];
					document.searchForm.dispatch.value	=	'paymentRedirect';
					$('#searchForm').trigger('submit');
				}
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();
					}						
				});
			}); 
			
			function grid_refresh(){
				var fromDate	=	document.getElementById('fromDate').value;
				var toDate		=	document.getElementById('toDate').value;
				var oTable1 	= 	$("#cashierTbl").dataTable();
				oTable1.fnDestroy();
				oTable			=	$("#cashierTbl").dataTable( {
										"bServerSide": true,
										"sAjaxSource": "cashierWork.do?dispatch=search&fromDate="+fromDate+"&toDate="+toDate+"",
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										"aoColumns":[	{ "sName": "patientId" },
														{ "sName": "patName"},
														{ "sName": "Date",bSortable:false},
														{ "sName": "Episode Id"},
														{ "sName": "Episode Type"},
														{ "sName": "Service Name"},
														{ "sName": "S Group"},
														{ "sName": "S Department"},
														{ "sName": "Service Price",bSortable:false},
														{ "sName": "Due",bSortable:false}
													]	
									});
				
			}
			
			function grid_refresh_cashier(){
				var fromDate	=	document.getElementById('fromDate').value;
				var toDate		=	document.getElementById('toDate').value;
				var oTable1 	= 	$("#discharge").dataTable();
				oTable1.fnDestroy();
				oTable			=	$("#discharge").dataTable( {
										"bServerSide": true,
										"sAjaxSource": "financialDischargeWorkListAction.do?dispatch=searchFinancialDischargeWorkListForCashier&fromDate="+fromDate+"&toDate="+toDate+"",
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
														if(aData[11]=='Sent to Cashier Work List'){
															$('td', nRow).css("background-color", "#FF00FF");
														}
													},
										"aoColumns":[	{ "sName": "medicalDischarge",bVisible:false},
														{ "sName": "patientId" },
														{ "sName": "Episode Id"},
														{ "sName": "Episode Type"},
														{ "sName": "patName"},
														{ "sName": "Admission Date"},
														{ "sName": "Discharge Date"},
														{ "sName": "Nursing Station/Room/Bed"},
														{ "sName": "Payer"},
														{ "sName": "user"},
														{ "sName": "tat"},
														{ "sName": "status"}
														
													]	
									});/*.makeEditable({
									sUpdateURL: "financialDischargeWorkListAction.do?dispatch=updateStatus",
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
										null,
										{
											indicator: 'Updating...',
											tooltip: 'Double Click to change status',
											loadtext: 'loading...',
											type: 'select',
											onblur: 'cancel',
											submit: 'Ok',
											//data: '{"Advised":"Advised","Bill Preparation":"Bill Preparation","Bill Finalized":"Bill Finalized","Sent for Approval":"Sent for Approval","Approval rejected":"Approval rejected","Sent to Cashier Work List":"Sent to Cashier Work List","Financial Discharged":"Financial Discharged"}',
											data: '{"Advised":"Advised","Bill Preparation":"Bill Preparation","Bill Finalized":"Bill Finalized","Sent for Approval":"Sent for Approval","Approval rejected":"Approval rejected","Sent to Cashier Work List":"Sent to Cashier Work List"}',
											event     : "click"
										}
									]
								});*/
				
			}
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				grid_refresh();	
				grid_refresh_cashier();
				$('#fromDate').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy'});
				$('#toDate').datepicker({ maxDate: new Date,dateFormat: 'dd/mm/yy'});
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			});
			
			$(function(){
			  var myTable=$('#cashierTbl').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Cashier WorkList', 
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
					<h3>Cashier WorkList </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="cashierWork.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search" /></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="cashierTbl" class="display">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Date</th>
										<th>Episode ID</th>
										<th>Episode Type</th>
										<th>Service Name</th>
										<th>Service Group</th>
										<th>Service Department</th>
										<th>Service Price</th>
										<th>Due</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<table width="100%">
							<tbody>
								<tr align="left">
									<td>
										<fieldset class="step">
											<legend>Finance Worklist</legend>
										</fieldset>
									</td>
								</tr>
							</tbody>
						</table>
							<table id="discharge" class="display">
								<thead>
									<tr>
										<th>DischargeId</th>
										<th>Patient Id</th>
										<th>Encounter ID</th>
										<th>Episode Type</th>
										<th>Patient Name</th>
										<th>Admission Date</th>
										<th>Discharge Advice Date</th>
										<th>Ward/Room/Bed</th>
										<th>Self/Payer</th>
										<th>UserID</th>
										<th>TAT in Hrs & Min</th>
										<th>Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="pati" id="pati"/> 
					<input type="hidden" name="episodeId" id="episodeId"/>
				</form>
			</div>
		</div>
    </body>