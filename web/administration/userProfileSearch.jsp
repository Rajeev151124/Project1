	<head>
	<style>
	#user tr td {
    text-transform: unset !important;
}
	</style>
		<script type="text/javascript">
		
			/*--row click event to capture row value which is invisible--*/
			$('#user tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#user tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("userId").value	=	aData[0];
				}
				document.searchForm.dispatch.value	=	'displayUserProfile';
				$('#searchForm').trigger('submit');
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#user").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "userProfileSearchAction.do?dispatch=searchUserProfile",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false,false );
			});
			$(function(){
			  var myTable=$('#user').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'User Profile Search', 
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
					<h3>User Profile Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="userProfileSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="user" class="display">
								<thead>
									<tr>
										<th width="10%">user ID</th>
										<th width="15%">User Name</th>
										<th width="20%">Name</th>
										<th width="17%">Service Entity</th>
										<th width="17%">Location</th>
										<th width="17%">Store</th>
										<th width="7%">Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="userId" id="userId"/> 
				</form>
			</div>
		</div>
    </body>