    <head>    
		<script type="text/javascript">
		
			$(function() {
				$('#fromDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "0:+100"
				});
				$('#toDate').datepicker({ 
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
					yearRange: "0:+100"
				});
						//var stamp = new Date();
						//document.getElementById('fromDate').value = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
						//document.getElementById('toDate').value = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
			});
			
			/*--row click event to capture row value which is invisible--*/
			$('#patient tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#patient tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
				    document.getElementById("rosterId").value	=	aData[0];
					document.getElementById("rosterSlotTime").value	=	aData[5];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');					
				}				
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate=document.getElementById('fromDate').value;
						var toDate=document.getElementById('toDate').value;
						var oTable1 = $("#patient").dataTable();
						oTable1.fnDestroy();
						oTable	=	$("#patient").dataTable( {
										"bServerSide": true,
										"sAjaxSource": "searchRoster.do?dispatch=search&fromDate="+fromDate+"&toDate="+toDate+"",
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
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchRoster.do?dispatch=search&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false );
			});
			
			$(document).ready(function (){
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			$(function(){
			  var myTable=$('#patient').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Roster Search', 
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
					<h3>Roster Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchRoster.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],future[now],maxSize[10]] text-input datepicker" maxlength="10" /></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],maxSize[10]] text-input datepicker" maxlength="10" /></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th width="20%">Roster Id</th>
										<th width="20%">Resource Name</th>
										<th width="25%">Resource Type</th>
										<th width="25%">Department</th>
										<!-- <th width="25%" style="display:none">Ward</th>
										<th width="25%" style="display:none">Activity Area</th> -->
										<th width="15%">Rostered Date</th>
										<th width="25%">Rostered Time</th>
										
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="rosterId" id="rosterId"/> 
					<input type="hidden" name="rosterSlotTime" id="rosterSlotTime"/> 
				</form>
			</div>
		</div>
    </body>