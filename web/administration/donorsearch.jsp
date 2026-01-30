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
			$('#donor tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#donor tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("donarId").value	=	aData[0];
				}
				document.searchForm.dispatch.value	=	'display';
				$('#searchForm').trigger('submit');
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate=document.getElementById('fromDate').value;
						var toDate=document.getElementById('toDate').value;
						var oTable1 = $("#donor").dataTable();
						oTable1.fnDestroy();
						oTable	=	$("#donor").dataTable( {
										"bServerSide": true,
										"sAjaxSource": "searchDonor1.do?dispatch=search&fromDate="+fromDate+"&toDate="+toDate+"",
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
														  "aoColumns": [	{  "sName": "Id",
														  "bSearchable": true,
														  "bSortable": true,
														  "bVisible": true },
														{ "sName": "first_name" },
														{ "sName": "Gender" },
														{ "sName": "blood_group" },
														{ "sName": "DOB" },
														{ "sName": "phone" ,
															"bSearchable": true,
															"bSortable": true,
															"bVisible": true },
														{ "sName": "City" },
														{  "sName": "country",
															"bSearchable": false,
															"bSortable": false,
															"bVisible": false },
														{ "sName": "State" },
														{  "sName": "pin_Code",
															"bSearchable": false,
															"bSortable": false,
															"bVisible": false }
													  ]
									});
					}				
				});
			}); 
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#donor").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchDonor1.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "first_name" },
												{ "sName": "Gender" },
												{ "sName": "blood_group" },
												{ "sName": "DOB" },
												{ "sName": "phone" ,
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "City" },
												{  "sName": "country",
													"bSearchable": false,
													"bSortable": false,
													"bVisible": false },
												{ "sName": "State" },
												{  "sName": "pin_Code",
													"bSearchable": false,
													"bSortable": false,
													"bVisible": false }
											  ]
							});
			});
			$(function(){
			  var myTable=$('#donor').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Donor Search', 
							message:  'Special symbols not allowed', 
							timeout:   2000 
						});
						$(this).val("");
						return false;
					}else {
						myTable.fnFilter($(this).val());
					}
				});
			});
			
			
			function checkGreaterDate (){
			}
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Donor Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchDonor1.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now],maxSize[10]] text-input datepicker" maxlength="10" /></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],maxSize[10]] text-input datepicker" maxlength="10" /></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="donor" class="display">
								<thead>
									<tr>
										<th width="25%">Donor Id</th>
										<th width="25%">Donor Name</th>
										<th width="25%">Gender</th>
										<th width="25%">Blood Group</th>
										<th width="25%">DOB</th>
										<th width="25%">Phone</th>
										<th width="25%">City</th>
										<th width="25%">Country</th>
										<th width="25%">State</th>
										<th width="25%">Pin Code</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="donarId" id="donarId"/>
				</form>
			</div>
		</div>
    </body>