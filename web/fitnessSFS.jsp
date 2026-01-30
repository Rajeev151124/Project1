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
			$("#visitMaster tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); 	
							//alert(aData[3]);
				document.getElementById("materialId").value	=	aData[1];
				var ss4=document.getElementById("materialId").value	
				if (null != aData) {  
				
					document.getElementById("materialId").value	=	aData[0]; 
				}
				window.opener.getMaterialIdFromMaterialSFS(aData[0],aData[1],aData[2],aData[4],aData[3],aData[5],aData[6],aData[7]); 
				window.close();
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#visitMaster").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "sickLeaveCertificateAction.do?dispatch=searchFitnessCertificateSFS",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								
							});
							
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Visit  SFS</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="sickLeaveCertificateAction.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
							<table id="visitMaster" class="display">
								<thead>
									<tr>
										<th width="20%">Sickness Id</th>
										<th width="20%">Patient Id</th>
										<th width="40%">Patient Name</th>
										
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