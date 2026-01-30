 <head>
        <script type="text/javascript">
			$(document).ready(function () {
				grid_refresh();
			});
			/* Ajax Data grid*/
			var oTable;
			
			function grid_refresh() {
				var oTable1 = $("#admissionReceipt").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#admissionReceipt").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "AdmissionReceiptAction.do?dispatch=searchPatientEncounterDetails",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	
													{ "sName": "dateofadmission" ,bVisible:false},
													{ "sName": "patientId"},
													{ "sName": "patientname"},
													{ "sName": "age"},
													{ "sName": "episodeId"},
													{ "sName": "mobile",bVisible:false},
													{ "sName": "dateofadmission"},
													{
													"aTargets": [1],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																receiptForPrint(oData[1],oData[2],oData[3],oData[4],oData[5],oData[6]);
																$(this).prop('disabled', true);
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
			function receiptForPrint(patId,patName,age,epsId,phnno,admTime){
				
				var queryString 	= 	"";	 
				queryString = queryString +"patientId="+patId+"&patientName="+patName+"&age="+age+"&episodeId="+epsId+"&mobile="+phnno+"&admissionTime="+admTime;   
				MM_openBrWindow('ipPrint.jsp?'+queryString,'','width=750,height=900');
				return false;  
			}
			
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
		
		
        </script>
    </head>		
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Admission Receipt WL</h3>    
				</div>
				<form id="searchForm" name="searchForm" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="admissionReceipt" class="display" width="100%">
								<thead>
									<tr>
										<th>Date of Admission</th>
										<th>Patient ID</th>
										<th>Patient Name</th>
										<th>Gender</th>
										<th>Encounter ID</th>
										<th>Phone No</th>
										<th>Date of Admission</th>
										<th>Print</th>
										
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