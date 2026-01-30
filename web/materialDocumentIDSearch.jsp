<html>
    <head>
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
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
		<link type="text/css" rel="stylesheet" href="css/template.css"/>
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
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
			$('#patient tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#patient tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("poId").value	=	aData[0];
				}
				window.opener.GetMaterialDocumentIDFromChild(aData[0],aData[3]);
				window.close();
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate=document.getElementById('transaction').value;
						var oTable1 = $("#patient").dataTable();
						oTable1.fnDestroy();
						oTable	=	$("#patient").dataTable( {
										"bServerSide": true,
										"sAjaxSource": "materialDocument.do?dispatch=materialSearch&tableName="+fromDate+"",
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										"aoColumns": [	{  "sName": "Id" },
														{ "sName": "first_name" },
														{ "sName": "Gender" },
														{ "sName": "challanNo" }
													 ]
									});
					}			
				});
			});
			
			/* Ajax Data grid*/
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#searchForm").validationEngine(); // for non ajax calls
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Material Document Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="materialDocument.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div>
							<table class="display">
								<tr>
									<td align="right">Transaction</td>
									<td>	  
										<select name="transaction" id="transaction" class="validate[required]" >
											<option value="Select">Select</option>
											<option value="Goods receive">Goods Receive</option>
											<!-- <option value="Goods Issue">Goods Issue</option>
											<option value="Transfer Posting" >Transfer Posting</option> -->
										</select>
										<input type="button" id="search" name="search" value="Search"/>
									</td> 
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="patient" class="display">
								<thead>
									<tr>
										<th width="25%">Material Document Id</th>
										<th width="25%">Document Id</th>
										<th width="25%">Generated Date</th>
										<th width="25%">Challan No.</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="poId" id="poId"/> 
				</form>
			</div>
		</div>
    </body>
</html>