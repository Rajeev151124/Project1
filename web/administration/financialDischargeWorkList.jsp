    <head>
        <script type="text/javascript">
			
			$('#discharge tbody tr').live('dblclick', function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("patientId").value	=	aData[1];
					document.getElementById("episodeId").value	=	aData[2];
					document.searchForm.dispatch.value	=	'financeRedirect';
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
				var oTable1 	= 	$("#discharge").dataTable();
				oTable1.fnDestroy();
				oTable			=	$("#discharge").dataTable( {
										"bServerSide": true,
										"sAjaxSource": "financialDischargeWorkListAction.do?dispatch=searchFinancialDischargeWorkList&fromDate="+fromDate+"&toDate="+toDate+"",
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
														if(aData[11]=='Advised'){
															$('td', nRow).css("background-color", "#00FF00");
														}else if(aData[11]=='Bill Preparation'){
															$('td', nRow).css("background-color", "#00FFFF");
														}else if(aData[11]=='Bill Finalized'){
															$('td', nRow).css("background-color", "#FFA500");
														}else if(aData[11]=='Sent for Approval'){
															$('td', nRow).css("background-color", "#FFFF00");
														}else if(aData[11]=='Approval rejected'){
															$('td', nRow).css("background-color", "#800000");
														}else if(aData[11]=='Sent to Cashier Work List'){
															$('td', nRow).css("background-color", "#FF00FF");
														}else if(aData[11]=='Financial Discharged'){
															$('td', nRow).css("background-color", "#008080");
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
									}).makeEditable({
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
								});
				
			}
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				grid_refresh();	
				$('#fromDate').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy'});
				$('#toDate').datepicker({ maxDate: new Date,dateFormat: 'dd/mm/yy'});
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			});
			
			$(function(){
			  var myTable=$('#discharge').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Finacial Discharge Worklist', 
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
					<h3>Financial Discharge WorkList </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="financialDischargeWorkListAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="discharge" class="display" width="100%">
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
										<th>User ID</th>
										<th>TAT in Hrs & Min</th>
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