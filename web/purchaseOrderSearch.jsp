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
			$('#poTbl tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#poTbl tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("poId").value	=	aData[0];
					document.getElementById("poId").value=	aData[0];
				}
				window.opener.GetPONoFromChild(aData[0]);
				window.close();
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#poTbl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "purchaseOrderSearch.do?dispatch=searchPurchaseOrder",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{ "sName": "PO NO" },
												{ "sName": "PO Date"},
												{ "sName": "Material ID" },
												{ "sName": "Material Desc" },
												{ "sName": "Hsn code" },
												{ "sName": "Vendor" },
												{ "sName": "serEntity"},
												{ "sName": "Location"},
												{ "sName": "Store" }																							
											  ]
							});
			});
			$(function(){
				  var myTable=$('#poTbl').dataTable();			  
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
					<h3>Purchase Order Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="purchaseOrderSearch.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
							<table id="poTbl" class="display">
								<thead>
									<tr>
										<th width="25%">PO No.</th>
										<th width="25%">PO Date</th>
										<th width="25%">Material Id</th>
										<th width="25%">Material Desc</th>
										 <th width="25%">HSN Code</th>
										<th width="25%">Vendor</th>
										<th width="25%">Service Entity</th>
										<th width="25%">Location</th>
										<th width="25%">Store</th>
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