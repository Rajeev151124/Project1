<%@ page import="java.util.Date"%>
<html>
    <head>
        <title>..:: Neura - canteen Cancel SFS ::..</title>
		
<script language="javaScript" type="text/javascript" src="js/cgslJquery.js"></script>
<link type="text/css" rel="stylesheet" href="css/style.css"/>
	<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
	<link type="text/css" rel="stylesheet" href="css/basic.css" media="screen"/>
	<link type="text/css" rel="stylesheet" href="css/generic.css" media="screen"/>
	<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
	<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
    <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
	<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
	<script language="javaScript" type="text/javascript" src="js/generic.js"></script>
	<script language="javaScript" type="text/javascript" src="js/basic.js"></script>		
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
	<script type="text/javascript" src="grid/scripts/jquery.dataTables.editable.js"></script>
    <script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
	<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
	<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>	 
	<script language="javaScript" type="text/javascript" src="js/jquery.simplemodal.js"></script>	
	<link rel="stylesheet" type="text/css" href="css/jquery.sidr.light.css">
	<script type="text/javascript" src="grid/scripts/jquery.jeditable.js" type="text/javascript"></script>
	<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	<script type="text/javascript" src="js/jquery.session.js"></script>
	<script type="text/javascript" src="js/jquery.sidr.min.js"></script>
	<script language="javaScript" type="text/javaScript" src="js/tabpane.js"></script>
	<script src="autocompleteManager/jquery-ui.js"></script>
			
        <script type="text/javascript"> 
		
			/*--row click event to capture row value which is invisible--*/
			$('#employeeDetails tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#employeeDetails tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				//alert("===aData= "+aData);
				/*assign a value to display*/
				//if (null != aData) {  // null if we clicked on title row
					document.getElementById("canteenMgmt").value	=	aData[0]; 
					//alert(document.getElementById("canteenMgmtHdrId").value);
				//}
				window.opener.getCanteenSearchSFS(aData);
				window.close();
			});
			
			/* Ajax Data grid*/
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#employeeDetails").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#employeeDetails").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "canteenDashboardAction.do?dispatch=searchCancelBillSFS&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "invNo" },
												{ "sName": "payMode" },
												{ "sName": "totAmt" },
												{"sName": "BillStat" },
												{  "sName": "credCust" },
												{ "sName": "hold" },
												{ "sName": "cgst" },
												{"sName": "sgst" },
												{"sName": "totAmt","bVisible": false }
												 
											 ]
							});
			};
			
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			$(function(){
			 
			});
			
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
			
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				grid_refresh();	
							
							
			});
			
			
			
			
			
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();	
					}
				});
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Records to Cancel</h3>    
				</div>
				<form id="searchForm" >
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
						
						<table width="100%">
							<tr>
									<td>From Date<span class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>To Date<span class="mandatory">*</span></td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker" /></td>
                                     <td><input type="button" id="search" name="search" value="Search"/></td>
									</tr>
							</table>
							
							<table id="employeeDetails" class="display">
								<thead>
									<tr>
										<th>Invoice No</th>
										 <th width="40%">Payment Mode</th>
										 <th width="40%">Total amt</th>
										 <th width="40%">Bill status</th>
										 <th width="40%">Credit cust name</th>
										 <th width="40%">Status</th>									
										<th width="40%">cgst</th>	
										<th width="40%">sgst</th>
										<th width="40%">Tot amt</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<div align="right">
						
						<input type="hidden" name="canteenMgmt" id="canteenMgmt"/>					
					</div>
				</form>
			</div>
		</div>
    </body>
</html>	