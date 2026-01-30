    <%@ page import="java.util.Date"%>
    <head> 
	    <style>
			#searchTrainTbl tr td {
		    	text-transform: unset !important;
			}
		</style>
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
			$('#searchTrainTbl tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#searchTrainTbl tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("employeeId").value		=	aData[0];
					document.getElementById("employeeName").value	=	aData[1];
					document.getElementById("designation").value	=	aData[2];
					document.getElementById("dept").value			=	aData[3];
					document.getElementById("doj").value			=	aData[4];
					document.searchForm.dispatch.value				=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				grid_refresh();	
				 var myTable=$('#searchTrainTbl').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Training Card', 
								message:  'Special symbols not allowed', 
								timeout:   2000 
							});
							$(this).val("");
							return false;
						}else {
							myTable.fnFilter($(this).val());
						}
					});
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});				
							
			});
			
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#searchTrainTbl").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#searchTrainTbl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchTrainingCardAction.do?dispatch=searchTrainedEmp&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "employeeId" },
												{  "sName": "employeeName" },
												{ "sName": "department" },
												{ "sName": "designation" },
												{ "sName": "doj" }
												
											 ]	
							});	
			}
			
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();	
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
				   <h3>Training Card Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchTrainingCardAction.do" method="post">			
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
							<table id="searchTrainTbl" class="display">
								<thead>
									<tr>
										<th>Employee Id</th>
										<th>Employee Name</th>										
										<th>Designation</th>
										<th>Department</th>
										<th>Date of Join</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="trainId" name="trainId"/> 
					<input type="hidden" id="employeeId" name="employeeId"/> 
					<input type="hidden" id="employeeName" name="employeeName"/> 
					<input type="hidden" id="dept" name="dept"/> 
					<input type="hidden" id="designation" name="designation"/> 
					<input type="hidden" id="doj" name="doj"/>
				</form>
			</div>
		</div>
    </body>