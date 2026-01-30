	<head>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/dataTables/data_table_jui.css"/>
		<link type="text/css" rel="stylesheet" href="grid/media/themes/base/jquery-ui.css" media="all"/>
		<link type="text/css" rel="stylesheet" href="grid/media/themes/smoothness/jquery-ui-1.7.2.custom.css" media="all"/>
		<script type="text/javascript" src="grid/scripts/jquery.js"></script>
		<script type="text/javascript" src="grid/scripts/jquery.dataTables.min.js"></script>
		<script type="text/javascript" src="js/jquery-ui.min.js"></script>
		<link rel="stylesheet" type="text/css" href="css/jquery-ui.css">
		<script type="text/javascript" src="js/jquery.session.js"></script>
		<link type="text/css" rel="stylesheet" href="css/generic.css"/>
		<link type="text/css" rel="stylesheet" href="css/mainstyle.css"/>
		<script type="text/javascript">
			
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
				window.opener.getCptValueFromChild(aData[0],aData[1]);// cptCode_id,cptCode,
				window.close();
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchCPTCode.do?dispatch=searchCPTCodes",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{ "sName": "cpt_Code" },
												{ "sName": "cpt_Code_Description" }
											 ]
							});
			});
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>CPT Search</h3>
				</div>
				<form id="searchForm" name="searchForm" action="searchICDCode.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:opx solid">
						<div id="demo_jui">
							<table id="patient" class="display">
								<thead>
									<tr>
										<th>CPT Code</th>
										<th>CPT Code Desc</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
				</form>
			</div>
		</div>
	</body>