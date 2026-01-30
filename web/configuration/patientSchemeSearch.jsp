    <head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
// 			$('#patientScheme tbody tr').live('click', function (event) { 
// 				/*change the color of the row which is selected*/
// 				$(oTable.fnSettings().aoData).each(function () {
// 					$(this.nTr).removeClass('row_selected');
// 				});
// 				$(event.target.parentNode).addClass('row_selected');
// 			});
			
			
			$("#patientScheme tbody tr").live('click',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if(null != aData){
					var currDate=	new Date();
					var dd = currDate.getDate();
					var mm = currDate.getMonth()+1; //January is 0!
					var yyyy = currDate.getFullYear();
					if(dd<10){dd='0'+dd} if(mm<10){mm='0'+mm} 
					currDate = dd+'/'+mm+'/'+yyyy;
					var toDte	=	aData[5];
					if(toDte>currDate || toDte=="" ){
						document.getElementById("patientSchemeId").value			=	aData[0];
						document.searchForm.dispatch.value	=	'display';
						$('#searchForm').trigger('submit');
					}else{
						jQuery.blockUI( { 
				            theme:     true, 
				            title:    'Patient Scheme', 
				            message:  'Record Cannot be Updated', 
				            timeout:   2000 
				        });
					}	
				}
			});
// 			$("#patientScheme tbody tr").live('dblclick',function (event) {
// 				var aData = oTable.fnGetData(this); // get datarow
// 				/*assign a value to display*/
// 				if (null != aData) {  // null if we clicked on title row
// 					document.getElementById("patientSchemeId").value			=	aData[0];
// 					document.searchForm.dispatch.value	=	'display';
// 					$('#searchForm').trigger('submit');
// 				}				
// 			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#patientScheme").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchPatientSchemeAction.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
				oTable.fnSetColumnVis( 0, false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Scheme Structure Details Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchPatientSchemeAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="patientScheme" class="display">
								<thead>
									<tr>
										<th width="25%">PatientSchemeID</th>
										<th width="25%">PatientID</th>
										<th width="25%">PatientName</th>
										<th width="25%">Scheme</th>
										<th width="25%">From Date</th>
										<th width="25%">To Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="patientSchemeId" name="patientSchemeId"/>
				</form>
			</div>
		</div>
    </body>