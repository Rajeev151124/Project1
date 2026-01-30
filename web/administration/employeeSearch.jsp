	<head>
		<script type="text/javascript">
		
			/*--row click event to capture row value which is invisible--*/
			$('#emp tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#emp tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("employeeID").value	=	aData[0];
				}
				document.searchForm.dispatch.value	=	'displayEmployee';
				$('#searchForm').trigger('submit');
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#emp").dataTable( {
								"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
													$(nRow).children().each(function(index, td) {
																//if(index == 10)  {							
																	if (aData[10] == "1") {
																		$(td).parent().css("color", "#FF3229");
																	}else {
																		$(td).parent().css("color", "#000");
																	}                    
																//}
													});                       
													return nRow;
												},
								"bServerSide": true,
								"sAjaxSource": "employeeSearchAction.do?dispatch=searchEmployee",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id" },
												{ "sName": "emp_code" },
												{ "sName": "first_name" },
												{ "sName": "emp_type"},
												{ "sName": "role"},
												{ "sName": "dept_name"},
												{ "sName": "gender" },
												{ "sName": "doj"},
												{ "sName": "contactno" },
												{ "sName": "status" }
											  ]
							});
			});
			
			function getEmployeeMaster(){
				jQuery.blockUI({ css: { 
					border: 'none', 
					padding: '10px', 
					backgroundColor: '#000', 
					'-webkit-border-radius': '10px', 
					'-moz-border-radius': '10px', 
					opacity: .5, 
					color: '#fff'
				} });
				var jqxhr = $.post("ajaxAction.do?dispatch=getEmployeeMaster", {type: "data",success: function (data){} })
						.done(function(responseText) { 
							if(responseText == "success") {
								
							} 
						})	
				jQuery.unblockUI();	
			}
			
			$(function(){
			  var myTable=$('#emp').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Employee Search', 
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
					<h3>Employee Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="employeeSearchAction.do" method="post">			
					<div id="container">
						<div>
							<table style="display:none">
								<tr>
									<td>Employee Master Data From SAP</td>
									<td><input type="button" id="rfcData" name="rfcData" value="Click Here" onclick="getEmployeeMaster()"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="emp" class="display">
								<thead>
									<tr>
										<th width="10">Employee ID</th>
										<th width="10">Employee Code</th>
										<th width="15">Name</th>
										<th width="15">Employee Type</th>
										<th width="15">Role</th>
										<th width="10">Department</th>
										<th width="5">Gender</th>
										<th width="10">DOJ</th>
										<th width="10">Contact No.</th>
										<th width="10">Employee Status.</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="employeeID" id="employeeID"/> 
				</form>
			</div>
		</div>
    </body>