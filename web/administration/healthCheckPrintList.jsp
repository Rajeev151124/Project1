	<head>
        <script type="text/javascript">
			$(document).ready(function () {
				grid_refresh();
			});
			/* Ajax Data grid*/
			var oTable;
			
			function grid_refresh() {
				var oTable1 = $("#ratetype").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#ratetype").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "healthCheckPrintWLAction.do?dispatch=searchBOM",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Package_Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "Package_Description" },
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																receiptForPrint(oData[0]);
																return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												},
												
											  ]
							});			  
			}
			function receiptForPrint(packId){
				var queryString 	= 	"";	 
				queryString = queryString +"packageId="+packId;   
				MM_openBrWindow('healthCheckPrint.jsp?'+queryString,'','width=750,height=900');
				return false;
			}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
		$(function(){
			  var myTable=$('#ratetype').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'BOM Search', 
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
					<h3>Health Check Package</h3>    
				</div>
				<form id="searchForm" name="searchForm" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="ratetype" class="display">
								<thead>
									<tr>
										<th>Package ID</th>
										<th>Package</th>
										<th>Print</th>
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