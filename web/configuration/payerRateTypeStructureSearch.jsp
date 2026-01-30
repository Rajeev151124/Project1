    <head>
        <script type="text/javascript">
			$(function() {
				$('#fromDate').datepicker({ 
				 	maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
			
			/*--row click event to capture row value which is invisible--*/
// 			$('#payerRate tbody tr').live('click', function (event) {        
// 				/*change the color of the row which is selected*/
// 				$(oTable.fnSettings().aoData).each(function () {
// 					$(this.nTr).removeClass('row_selected');
// 				});
// 				$(event.target.parentNode).addClass('row_selected');
// 			});
			
			$("#payerRate tbody tr").live('click',function (event) {
				//$('#fromDate').removeClass("validate[required,custom[custdate],past[now]] text-input datepicker");
				//$('#toDate').removeClass("validate[required,custom[custdate],future[#fromDate]] text-input datepicker");
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				
				var aData = oTable.fnGetData(this); // get datarow
				/*var currDate=	new Date();
				var dd = currDate.getDate();
				var mm = currDate.getMonth()+1; //January is 0!
				var yyyy = currDate.getFullYear();
				if(dd<10){dd='0'+dd} if(mm<10){mm='0'+mm} 
				currDate = dd+'/'+mm+'/'+yyyy;
				var toDte	=	aData[4]; */
				/*assign a value to display*/
				//if ((toDte>currDate && null != aData) || toDte==""){  // null if we clicked on title row
					document.getElementById("payerRtStrucId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				/*}else{
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Payer Rate Type Structure', 
			            message:  'Record Cannot be Updated', 
			            timeout:   2000 
			        });
					
				}*/
			});
			
			
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#payerRate").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "payerRateSearch.do?dispatch=search",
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
					<h3> Payer Rate Type Structure Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="payerRateSearch.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="payerRate" class="display">
								<thead>
									<tr>
										<th width="25%">PayerRateTypeStructureID</th>
										<th width="25%">Payer/Rate/TPA Corporate</th>
										<th width="25%">Rate Type</th>
										<th width="25%">Valid From</th>
										<th width="25%">Valid To</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="payerRtStrucId" id="payerRtStrucId"/> 
				</form>
			</div>
		</div>
    </body>