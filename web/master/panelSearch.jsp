	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			
			$("#ratetype tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("materialServiceSpId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayPanel';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#ratetype").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchPanelAction.do?dispatch=searchPanel",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							//oTable.fnSetColumnVis( 0, false );
			});
			$(function(){
			  var myTable=$('#ratetype').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Test Panel Search', 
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
					<h3>Panel Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchPanelAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="ratetype" class="display">
								<thead>
									<tr>
										<th>Panel ID</th>
										<th>Panel Name</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="materialServiceSpId" id="materialServiceSpId"/>
				</form>
			</div>
		</div>
    </body>