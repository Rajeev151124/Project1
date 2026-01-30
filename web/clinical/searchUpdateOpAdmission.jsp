    <head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#episode tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#episode tbody tr").live('click',function (event) {
				$('#fromDate').removeClass('validate[required,custom[custdate]]');
				$('#toDate').removeClass('validate[required,custom[custdate]]');		
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("patientId").value	=	aData[1];
					document.getElementById("episodeId").value	=	aData[3];
				}
				var status=aData[6];
				if(status!="close"){
					document.searchForm.dispatch.value	=	'displayEpisode';
					$('#searchForm').trigger('submit');
				}
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate	=	document.getElementById('fromDate').value;
						var toDate		=	document.getElementById('toDate').value;
						var oTable1 	= 	$("#episode").dataTable();
						oTable1.fnDestroy();
						oTable			=	$("#episode").dataTable( {
												"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
																	$(nRow).children().each(function(index, td) {							
																				if(index == 5)  {							
																					if ($(td).html() === "close") {
																						$(td).parent().css("color", "#374A99");
																					}else {
																						$(td).parent().css("color", "#000");
																					}                    
																				}
																	});                       
																	return nRow;
																},
												"bServerSide": true,
												"sAjaxSource": "searchUpdateOpdRegAction.do?dispatch=searchEpisode&fromDate="+fromDate+"&toDate="+toDate+"",
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true
											});
						oTable.fnSetColumnVis( 0, false );
					}						
				});
			}); 
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				oTable	=	$("#episode").dataTable( {
				"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
									$(nRow).children().each(function(index, td) {							
												if(index == 5)  {							
													if ($(td).html() === "close") {
														$(td).parent().css("color", "#374A99");
													}else {
														$(td).parent().css("color", "#000");
													}                    
												}
									});                       
									return nRow;
								},
								"bServerSide": true,
								"sAjaxSource": "searchUpdateOpdRegAction.do?dispatch=searchEpisode&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});	
							oTable.fnSetColumnVis( 0, false, false );
							$('#fromDate').datepicker({	maxDate: new Date,dateFormat: 'dd/mm/yy'});
							$('#toDate').datepicker({ maxDate: new Date,dateFormat: 'dd/mm/yy'});
			});
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			});
			$(function(){
				  var myTable=$('#episode').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Episode Search', 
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
				function dateFormat(date, format) {
					// Calculate date parts and replace instances in format string accordingly
					format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
					format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
					format = format.replace("YYYY", date.getFullYear());
					return format;
				}
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>OPD Registration Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchUpdateOpdRegAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate]] text-input datepicker" "/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker" /></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="episode" class="display" width="100%">
								<thead>
									<tr>
										<th>Generated Date</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>OP No.</th>
										<th>Encounter Type</th>
										<th>Encounter Date</th>
										<th>Status</th>
										<!-- <th>Department</th>
										<th>Unit</th> -->
										<th>Gender</th>
										<!--<th>Patient Group</th> -->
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