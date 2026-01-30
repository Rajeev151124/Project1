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
			$('#admission tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#admission tbody tr").live('dblclick',function (event) {
				$('#fromDate').removeClass("validate[required,custom[custdate],past[now]] text-input datepicker");
				$('#toDate').removeClass("validate[required,custom[custdate],future[#fromDate]] text-input datepicker");
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("admissionCheckListId").value	=	aData[0];
				}
				document.searchForm.dispatch.value	=	'display';
				$('#searchForm').trigger('submit');
			});
			
			$(function() {
				// grab the button and assign event
			  $("#search").click(function() {
			  var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate1=document.getElementById('fromDate').value;
						var toDate1=document.getElementById('toDate').value;
						var oTable1 = $("#admission").dataTable();
						oTable1.fnDestroy();
						oTable	=	$("#admission").dataTable( {
										"bServerSide": true,
										"sAjaxSource": "admissionSearch.do?dispatch=search&fromDate1="+fromDate1+"&toDate1="+toDate1+"",
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true
									});
									oTable.fnSetColumnVis( 0, false );
					}
				});
			}); 
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#admission").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "admissionSearch.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							$("#searchForm").validationEngine();
			});
			$(function(){
			  var myTable=$('#admission').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Admission Checklist Search', 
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
					<h3> Admission check list Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="admissionSearch.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="admission" class="display">
								<thead>
									<tr>
										<th width="25%">Admission Id</th>
										<th width="25%">Patient Id</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Gender</th>
										<th width="25%">Episode Id</th>
										<th width="25%">Department</th>
										<th width="25%">Nursing Station</th>
										<th width="25%">Bed</th>
										<th width="25%">Doctor</th>
										<th width="25%">Created Date</th>
										<th width="25%">Created Time</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="admissionCheckListId" id="admissionCheckListId"/> 
				</form>
			</div>
		</div>
    </body>