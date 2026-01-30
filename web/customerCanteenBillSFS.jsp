<html>
    <head>
        <title>..:: Neura - canteen Hold SFS ::..</title>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
        <link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
        <link type="text/css" rel="stylesheet" href="grid/media/themes/base/jquery-ui.css" media="all"/>
        <link type="text/css" rel="stylesheet" href="grid/media/themes/smoothness/jquery-ui-1.7.2.custom.css" media="all"/>
		<link type="text/css" rel="stylesheet" href="css/jquery-ui.css">
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<script type="text/javascript" src="grid/scripts/jquery.js"></script>
        <script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
		<script type="text/javascript" src="js/jquery.session.js"></script>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
			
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
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#employeeDetails").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "canteenDashboardAction.do?dispatch=searchCustomerRecordsSFS",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "invNo" },
												{ "sName": "payMode" },
												{ "sName": "totAmt" },
												{ "sName": "BillStat" },
												{ "sName": "credCust" },
												{ "sName": "hold" },
												{ "sName": "cgst" },
												{"sName": "sgst" },
												{"sName": "totAmt","bVisible": false }
												 
											 ]
							});
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Customer Recall</h3>    
				</div>
				<form id="searchForm" >
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
							<table id="employeeDetails" class="display">
								<thead>
									<tr>
										<th>Invoice No</th>
										 <th width="40%">Payment Mode</th>
										 <th width="40%">Total amt</th>
										 <th width="40%">Bill status</th>
										 <th width="40%">Credit cust name</th>
										 <th width="40%">Hold By</th>									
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