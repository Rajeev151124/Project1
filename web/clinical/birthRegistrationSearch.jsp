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
			$('#birthRegistration tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#birthRegistration tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("babyId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); 
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				oTable	=	$("#birthRegistration").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchBirthregistrationAction.do?dispatch=searchBirthRegistration&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
			});
		function	fetchData(){
var formStatus = $('#searchForm').validationEngine('validate');
						if(formStatus) {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				//alert(fromDate+"--"+toDate);
				var dueTable1 = $("#birthRegistration").dataTable();
			dueTable1.fnDestroy();
				oTable	=	$("#birthRegistration").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchBirthregistrationAction.do?dispatch=searchBirthRegistration&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
						});}
			}
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Birth Registration Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchBirthregistrationAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker " readOnly /></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[optional,custom[custdate],future[#fromDate],past[now]] text-input datepicker" readOnly /></td>
									<td><input type="button" id="search" name="search" value="Search" onclick="fetchData()"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="birthRegistration" class="display" width="100%">
								<thead>
									<tr>
										<th width="25%">Baby ID</th>
										<th width="25%">Mother ID</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Episode ID</th>
										<th width="25%">Delivery Method</th>
										<th width="25%">Delivery Date</th>
										<th width="25%">Delivery Time</th>
										<th width="25%">Gender</th>
										<th width="25%">Still Birth</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="babyId" id="babyId"/> 
				</form>
			</div>
		</div>
    </body>