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
			$('#grnTbl tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#grnTbl tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("grnId").value	=	aData[0];
					document.getElementById("poId").value=	aData[3];
				}
				window.opener.GetGRNNoFromChild(aData[0],aData[3]);
				window.close();
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#grnTbl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "grnSearch.do?dispatch=searchDirectGRN",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{ "sName": "GRN NO" },
												{ "sName": "GRN Date"},
												{ "sName": "Invoice No" }																							
											  ]
							});
			});
			$(function(){
				  var myTable=$('#grnTbl').dataTable();			  
				  $('.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'organism', 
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
					<h3>GRN Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="grnSearch.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
							<table id="grnTbl" class="display">
								<thead>
									<tr>
										<th width="25%">GRN No.</th>
										<th width="25%">GRN Date</th>
										<th width="25%">Invoice No.</th>
								<!-- 		<th width="25%">Material Id</th>
										<th width="25%">Material Desc</th>
										<th width="25%">Vendor</th>
										<th width="25%">Store</th> -->
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="grnId" id="grnId"/> 
						<input type="hidden" name="poId" id="poId"/> 
				</form>
			</div>
		</div>
    </body>
</html>