    <head>
        <title>..:: Neura -  Drug Search ::..</title>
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
			$('#drug tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#drug tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				<%	HttpSession session1=request.getSession(false);
					String purpose = "";
					String reason  = "";
					if(request.getParameter("purpose")!=null){
						purpose = request.getParameter("purpose");
						reason	= request.getParameter("purpose");
						session1.setAttribute("purpose",purpose);
					} if(session1.getAttribute("purpose")!=null){
						purpose = (String)session1.getAttribute("purpose");
					} if(request.getParameter("criteria")!=null){
						reason	= request.getParameter("criteria");
					}%>	
					var p = '<%=purpose%>';
				<%	if(!purpose.equalsIgnoreCase("")){	 %>	
						window.opener.getDrugValuesFromDrugSFS(aData[0],aData[1],p,aData[2],aData[3],aData[5],aData[6]);
						window.close();
				<% 	} else {	%>
				   		window.opener.getDrugValuesFromDrugSFS(aData[0],aData[1],aData[2],aData[3],aData[4],aData[5],aData[6]);
						window.close();
				<%	}	%>	
				/*assign a value to display*/  //drug_id,drug_name,molecule,route,storage_location,strength(dosage),stock
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#drug").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchICDCode.do?dispatch=searchDrugs&purpose=<%=reason%>",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{ "sName": "Drug_ID" },
												{ "sName": "Drug_Description"},
												{ "sName": "Molecule" },
												{ "sName": "Route" },
												{ "sName": "Storage_location" },
												{ "sName": "Strength"},
												{ "sName": "Stock" }												
											 ]
							});
							oTable.fnSetColumnVis( 0, false,false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Drug SFS</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchICDCode.do" method="post">
					<div id="container">
						<div id="demo_jui">
							<table id="drug" class="display">
								<thead>
									<tr>
										<th>Drug ID</th>
										<th>Drug Name</th>
										<th>Molecule</th>
										<th>Route</th>
										<th>Storage Location</th>
										<th>Strength</th>
										<th>Stock</th>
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
</html>