	<head>
	   <script type="text/javascript">
	   
			/*--row click event to capture row value which is invisible--*/
			$('#role tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#role tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("roleId").value	=	aData[0];
				}
				document.searchForm.dispatch.value	=	'displayRole';
				$('#searchForm').trigger('submit');
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {				
					var oTable1 = $("#role").dataTable();
					oTable1.fnDestroy();
					oTable	=	$("#role").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "roleSearchAction.do?dispatch=searchRole",
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aoColumns": [	{  "sName": "Id",
														"bSearchable": false,
														"bSortable": true,
														"bVisible": true },
													{ "sName": "role_name" }
												 ]
								});
				});
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#role").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "roleSearchAction.do?dispatch=searchRole",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": false,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "role_name" }												
											  ]
							});
			});
			$(function(){
			  var myTable=$('#role').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Role Search', 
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
				   <h3>Role Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="roleSearchAction.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="role" class="display">
								<thead>
									<tr>
										<th>Role Id</th>
										<th>Role Name</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="roleId" id="roleId"/> 
				</form>
			</div>
		</div>
    </body>