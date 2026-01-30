	<head>
        <script type="text/javascript">
			
			
			$('#costCenter tbody tr').live('click', function (event) { 
				
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#costCenter tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); 
				
				if (null != aData) {  
					document.getElementById("costCenterId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayCostCenter';
					$('#searchForm').trigger('submit');
				}				
			});
			
			
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#costCenter").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "costCenterSearchAction.do?dispatch=searchCostCenter1",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false );
			});
			$(function(){
				  var myTable=$('#costCenter').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'organism', 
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
					<h3>Cost Center Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="costCenterSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="costCenter" class="display" width="100%">
								<thead>
									<tr>
										<th>Id</th>
										<th width="10%">Cost Center Code</th>
										<th width="20%">Cost Center Short Description</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="costCenterId" name="costCenterId"/>
				</form>
			</div>
		</div>
    </body>