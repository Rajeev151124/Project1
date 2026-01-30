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
			$('#rfqRable tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#rfqRable tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("rfqId").value	=	aData[0];
					document.getElementById("rfqId").value=	aData[0];
				}
				<%  String lno	=	"";
					if(request.getParameter("lno") != null) {
						lno		=	request.getParameter("lno").toString(); %>
						window.opener.GetValueFromChild2(aData[0],'<%=lno%>',aData[7]);
				<% 	} %>		
					window.close();
			});
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#rfqRable").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "requestForQuotationSearch.do?dispatch=searchRequestForQuotation",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{ "sName": "RFQ NO" },
												{ "sName": "RFQ Date"},
												{ "sName": "Material ID" },
												{ "sName": "Material Desc" },
												{ "sName": "Vendor" },
												{ "sName": "Location"},
												{ "sName": "Store" },
												{ "sName": "collective" }																							
											  ]
							});
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>RFQ Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="requestForQuotationSearch.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
							<table id="rfqRable" class="display">
								<thead>
									<tr>
										<th width="25%">RFQ No.</th>
										<th width="25%">RFQ Date</th>
										<th width="25%">Material Id</th>
										<th width="25%">Material Desc</th>
										<th width="25%">Vendor</th>
										<th width="25%">Location</th>
										<th width="25%">Store</th>
										<th width="25%">Collective</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="rfqId" id="rfqId"/>
				</form>
			</div>
		</div>	
    </body>
</html>