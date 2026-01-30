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
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#serES tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#serES tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("entrySheetNo").value	=	aData[0];
					document.getElementById("entrySheetNo").value=	aData[0];
				}
				window.opener.GetValueFromChildSES(aData[0]);
				window.close();
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#serES").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "serviceentry.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{ "sName": "entry sheet NO" },
												{ "sName": "poid"},
												{ "sName": "po quantity" },
												{ "sName": "generated date" }
											  ]
							});
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Service Entry Sheet Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="serviceentry.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
							<table id="serES" class="display">
								<thead>
									<tr>
										<th width="25%">Entry Sheet No.</th>
										<th width="25%">PO_Id</th>
										<th width="25%">PO Quantity</th>
										<th width="25%">Generated Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="entrySheetNo" id="entrySheetNo"/> 
				</form>
			</div>
		</div>
    </body>
</html>