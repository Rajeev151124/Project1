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
			$('#dischargeCList tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#dischargeCList tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("dischargeId").value	=	aData[0];
				}
				document.searchForm.dispatch.value	=	'display';
				$('#searchForm').trigger('submit');
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus		= 	$('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate1	=	document.getElementById('fromDate').value;
						var toDate1		=	document.getElementById('toDate').value;
						var oTable1 	= 	$("#dischargeCList").dataTable();
						oTable1.fnDestroy();
						oTable			=	$("#dischargeCList").dataTable( {
												"bServerSide": true,
												"sAjaxSource": "searchMedAction.do?dispatch=search&fromDate="+fromDate1+"&toDate="+toDate1+"",
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true
											});
											//oTable.fnSetColumnVis( 0, false );
					}
				});
			}); 
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#dischargeCList").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchMedAction.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							//oTable.fnSetColumnVis( 0, false );
			});
			$(function(){
			  var myTable=$('#dischargeCList').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Medical Discharge Search', 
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
					<h3>Medical Discharge Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchMedAction.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now],maxSize[10]] text-input datepicker" maxlength="10" /></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],maxSize[10]] text-input datepicker" maxlength="10" /></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="dischargeCList" class="display">
								<thead>
									<tr>
										<th width="25%">DischargeId/DeathId</th>
										<th width="25%">Patient Id</th>
										<th width="25%">Episode Id</th>
										<th width="25%">Admission Date</th>
										<th width="25%">Discharge Date</th>
										<th width="25%">Discharge Time</th>
										<th width="25%">Death Date</th>
										<th width="25%">Death Time</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<div align="right">
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="dischargeId" id="dischargeId"/> 
					</div>
				</form>
			</div>
		</div>
    </body>