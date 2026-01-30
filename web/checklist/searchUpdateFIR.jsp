	<%@ page import="java.util.Date"%>
	<%@ page import="java.text.SimpleDateFormat" %>
	<%SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	Date d = new Date();
	String currDate=sdf.format(d);%>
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
		var val="FIRST INFORMATION REPORT";
			
			/*--row click event to capture row value which is invisible--*/
			
			$("#firIdTable tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("firId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayForFIR';
					$('#searchForm').trigger('submit');
				}				
			});
			$("#firId tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("firId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayForFIR';
					$('#searchForm').trigger('submit');
				}				
			});
			$(document).ready(function () {
					$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$('#fromDate').val('<%=currDate%>');
				$('#toDate').val('<%=currDate%>');
				gridRefresh();
				});
			/* Ajax Data grid*/
			var oTable;
			function gridRefresh(){
			var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#firIdTable").dataTable();
			   oTable1.fnDestroy();
			
				oTable	=	$("#firIdTable").dataTable( {
								"aLengthMenu": [ [10, 50, 100, 1000], [10, 50, 100, "ALL"]],
								"bServerSide": true,
								"sAjaxSource": "searchUpdateFIRAction.do?dispatch=searchFIR&fromDate="+fromDate+"&toDate="+toDate,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
								
							});
							oTable.fnSetColumnVis( 0, false, false );
			}
			$('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				document.getElementById('firIdTable').style.display='table'
				
				gridRefresh();
			}
		});
			
			$(function(){
				  var myTable=$('#firIdTable').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'firId', 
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
function exportToExcelFun() {
    var fromDate = $('#fromDate').val();
    var toDate = $('#toDate').val();
    fromDate = fromDate ? fromDate : "No From Date";
    toDate = toDate ? toDate : "No To Date";
    $j('#firIdTable').table2excel({
        include: ".noExl",
        name: "Excel Document Name",
        filename: val.toUpperCase()
            + "  From Date: " + fromDate
            + "  To Date: " + toDate
            + ".xls",
        fileext: ".xls",
        exclude_img: true,
        exclude_links: true,
        exclude_inputs: true
    });
}

        </script>
    </head>	
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Search FIRST INFORMATION REPORT  </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchUpdateFIRAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
						<table>
						<td>From Date<span class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" readOnly  name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>To Date<span class="mandatory">*</span></td>
									<td><input type="text" id="toDate" readOnly  name="toDate" class="input_field_medium validate[required,custom[custdate],future1[#fromDate],past[now]] text-input datepicker" /></td>
						<td align="right"><input type="button" id="search" name="search" value="Search" /></td>
						<td><input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="left" style="text-align: right;float:right;margin-left:7px;" onclick="exportToExcelFun()"></td>
						</table>
							<table id="firIdTable" class="display">
								<thead>
									<tr>
										
										<th width="10%">Sno</th>
										<th width="20%">Patient Id</th>
										<th width="20%">Name</th>
										<th width="20%">Date</th>
										<th width="20%">Designation</th>
										<th width="20%">Emp Code</th>
										<th width="20%">Time Of Reporting At OHC</th>
										<th width="20%">Department</th>
										<th width="20%">Section</th>
										<th width="20%">Hospital Arrival Time</th>
										<th width="20%">Age</th>
										<th width="20%">Gender</th>
										<th width="20%">Address</th>
										<th width="20%">Bystander Name</th>
										<th width="20%">Status</th>
										<th width="20%">Advised Rest Days</th>
										<th width="20%">Provisional Diagnosis</th>
										<th width="20%">Referred To</th>
										<th width="20%">Generated By</th>
										<th width="20%">Generated Time</th>
										<th width="20%">Location</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="firId" id="firId"/>
					
				</form>
			</div>
		</div>
    </body>