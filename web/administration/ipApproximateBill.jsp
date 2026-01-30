
 <head>
        <script type="text/javascript">
			$(document).ready(function () {
				grid_refresh();
			});
			/* Ajax Data grid*/
			var oTable;
			
			function grid_refresh() {
				var oTable1 = $("#ipApprmteBill").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#ipApprmteBill").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "ApproximateBillAction.do?dispatch=searchPatientPaymentDetails",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	
													{ "sName": "patientId"},
													{ "sName": "patientname"},
													{ "sName": "episodeId"},
													{ "sName": "mobile",bVisible:false},
													{ "sName": "dateofadmission"},
													{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																receiptForPrint(oData[0],oData[1],oData[2],oData[3],oData[4]);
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
			function receiptForPrint(patId,patName,epsId,phnno,admTime){
				
				var queryString 	= 	"";	 
				queryString = queryString +"patientId="+patId+"&patientName="+patName+"&episodeId="+epsId+"&mobile="+phnno+"&admissionTime="+admTime;   
				MM_openBrWindow('ipApprBillPrint.jsp?'+queryString,'','width=750,height=900');
				return false;  
			}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
		$(function(){
			  var myTable=$('#ipApprmteBill').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'patient Search', 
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
					<h3>IP Approximate Bill WL</h3>    
				</div>
				<form id="searchForm" name="searchForm" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="ipApprmteBill" width="100%" class="display">
								<thead>
									<tr>
										<th>Patient ID</th>
										<th>Patient Name</th>
										<th>Encounter ID</th>
										<th>Phone No</th>
										<th>Date Of Admission</th>
										<th>IP Bill Print</th>
										
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
				</form>
			</div>
		</div>
    </body>