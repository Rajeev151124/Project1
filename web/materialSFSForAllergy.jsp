<html>
    <head>
        <title>..:: Neura - Material Master SFS ::..</title>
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
	<%  String lno	=	"";
		if(request.getParameter("lno") != null) {
			lno		=	request.getParameter("lno").toString();
		} if(request.getAttribute("Linenos") != null) {
			lno 	=	request.getAttribute("Linenos").toString();
		}	%>		
        <script type="text/javascript"> 
		
			/*--row click event to capture row value which is invisible--*/
			$('#materialMaster tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#materialMaster tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("materialId").value	=	aData[0]; 
					//alert("code= "+aData[8]+"code= "+aData[7]+"code= "+aData[1]+"code= "+aData[11]+" sgst "+aData[13]+" cgst= "+aData[14]+"igst=  "+aData[15]);
				}
				//window.opener.getMaterialIdFromMaterialSFS(aData[0],'<%=lno%>',aData[1],aData[7],aData[8],aData[9]); // MaterialId, lineNo, MaterialName,cost,profit,amount
				window.opener.getMaterialIdFromMaterialSFS(aData[0]);
				//window.opener.getMaterialIdFromMaterialSFS(aData[0],'<%=lno%>',aData[1],aData[2],aData[9],aData[10],aData[4],aData[13],aData[14],aData[15]); // MaterialId, lineNo, MaterialName,cost,profit,amount,hsnCode,sgstPer,cgstPer,igstPer
				window.close();
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#materialMaster").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "materialMasterSearchAction.do?dispatch=searchMaterialMasterSFS&generic="+'<%=lno%>'+"&sfsType=allergy",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": false,
													"bSortable": false,
													"bVisible": true },
												{ "sName": "material_name" },
												{ "sName": "hsn_code" },
												{ "sName": "material_type" },
												/* { "sName": "service_entity" },
												{ "sName": "location" }, */
												{ "sName": "material_group" },
												{ "sName": "material_group" }
                                              /*   { "sName": "Center" },	
                                                { "sName": "Profit" },	
                                                 { "sName": "Amount" } */													
											 ]
							});
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Material Master SFS</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="materialMasterSearchAction.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
							<table id="materialMaster" class="display">
								<thead>
									<tr>
										<th>Material Id</th>
										<th>Material Name</th>
										<th>HSN Code</th>
										<th>Material Type</th>
										 <th>Service Entity</th>
										<th>Location</th> 
										<!-- <th>Super Speciality</th>
										<th>Speciality</th>
										<th>Center</th>
										<th>Profit</th>
										<th>Amount</th> -->
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<div align="right">
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="materialId" id="materialId"/>
						<input type="hidden" name="lineNo" id="lineNo" value="<%=lno%>"/>						
					</div>
				</form>
			</div>
		</div>
    </body>
</html>	