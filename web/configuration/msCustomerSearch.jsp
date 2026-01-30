    <head>
        <script type="text/javascript">
			
			
			$('#msCustomerSearch tbody tr').live('click', function (event) { 
				
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#msCustomerSearch tbody tr").live('click',function (event) {
				var aData = oTable.fnGetData(this); 
					if (null != aData) { 
					document.getElementById("payerInsuranceCode").value	=	aData[0];
				
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
					}
			});
	function grid_refresh() {
				var oTable1 = $("#msCustomerSearch").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#msCustomerSearch").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchMsCustomerAction.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "payer_Insurance_Code" },
												{  "sName": "payer_Insurance_Desc" },
												{ "sName": "company_name" },
												//{ "sName": "dummy_address"},
												//{ "sName": "address2" },
												//{ "sName": "address3" ,},
												//{ "sName": "address4",},
												//{ "sName": "address5"}
											 ]	
							});	
			}
			
			$(function() {
				
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();	
					}
				});
			});
			
			
			
			var oTable;
			$(document).ready(function () {
				grid_refresh();	
				 var myTable=$('#msCustomerSearch').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Ms Customer Search', 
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
			$(function(){
			 
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>MS Customer Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchMsCustomerAction.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="msCustomerSearch" class="display" width="100%">
								<thead>
									<tr>
										<th width="10%">Customer Code</th>
										<th width="20%">Customer Description</th>
										<th width="10%">Company Name</th>
										<!--<th width="20%">Dummy Address</th>
										<th width="10%">Address2</th>
										<th width="10%">Address3</th>
										<th width="20%">Address4</th>
										<th width="20%">Address5</th> -->
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="payerInsuranceCode" id="payerInsuranceCode"/> 
				</form>
			</div>
		</div>
    </body>