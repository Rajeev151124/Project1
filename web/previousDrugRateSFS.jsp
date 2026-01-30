<html>
    <head>
        <title>..:: Neura - Previous Material MRP SFS ::..</title>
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
	<%  String lno	=	"";String drugId="";
		if(request.getParameter("lno") != null) {
			lno		=	request.getParameter("lno").toString();
		} if(request.getAttribute("Linenos") != null) {
			lno 	=	request.getAttribute("Linenos").toString();
		}if(request.getParameter("materialId") != null){
			drugId = request.getParameter("materialId");
			System.out.println("****hello***"+drugId);
		}	%>		
        <script type="text/javascript"> 
		
			/*--row click event to capture row value which is invisible--*/
			$('#previousMaterialMrp tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			/*$("#previousMaterialMrp tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("materialId").value	=	aData[0]; 
				}
				window.opener.getMaterialIdFromMaterialSFS(aData[0],'<%=lno%>',aData[1],aData[2],aData[3],aData[4]); // MaterialId, lineNo, MaterialName
				window.close();
			});*/
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#previousMaterialMrp").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "purchaseOrderSearch.do?dispatch=searchPreviousMaterialMrpSFS&materialId=<%=drugId%>",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													//"bSortable": true,
													"bVisible": true },
												{ "sName": "material_name" },
												{ "sName": "vendor" },
												{ "sName": "mrp" },
                                                { "sName": "generatedDate" },
												{ "sName": "cgst" },
                                                 { "sName": "sgst" },
												{ "sName": "igst" },
												{ "sName": "disc" }														
											 ]
							});
			});
				
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Material Previous MRP SFS</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="purchaseOrderSearch.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
							<table id="previousMaterialMrp" class="display">
								<thead>
									<tr>
										<th>Material Id</th>
										<th>Material Name</th>
										<th>Vendor</th>
										<th>Costing Price</th>
										<th>Generated Date</th>
										<th>CGST %</th>
										<th>SGST %</th>
										<th>IGST %</th>
										<th>DISC %</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<div align="right">
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="materialId" id="materialId" value="<%=drugId%>"/>
						<input type="hidden" name="lineNo" id="lineNo" value="<%=lno%>"/>						
					</div>
				</form>
			</div>
		</div>
    </body>
</html>	