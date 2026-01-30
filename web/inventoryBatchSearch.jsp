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
					document.getElementById("patientId").value	=	aData[0];
				}								// id,Material,Location,Store,Batch No,Quantity
				<% if(request.getParameter("issue")!=null  ){%>
				
				window.opener.GetValueFromIssue(aData[4],aData[5],<%=request.getParameter("lno")%>,aData[6]);
				window.close(); 
				<% }else {  %>
				window.opener.GetValueFromChild(aData[4],aData[5],<%=request.getParameter("lno")%>,aData[6]);
				window.close(); 
				<% } %>
			});
			
			/* Ajax Data grid*/
			var bc =<%=request.getParameter("matidval")%>;
			var ab =<%=request.getParameter("fromLocation")%>;
			var cd =<%=request.getParameter("fromStore")%>;
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "inventoryBatch.do?dispatch=searchInventoryBatch&matidval="+bc+"&fromLocation="+ab+"&fromStore="+cd,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
														"bSearchable": true,
														"bSortable": true,
														"bVisible": true },
												{ "sName": "Material",
														"bSearchable": true,
														"bSortable": true,
														"bVisible": true},
												{ "sName": "Location ",
														"bSearchable": true,
														"bSortable": true,
														"bVisible": true }, 
												{ "sName": "Store ",
														"bSearchable": true,
														"bSortable": true,
														"bVisible": true },
												{ "sName": "Batch No",
														"bSearchable": true,
														"bSortable": true,
														"bVisible": true },
												{ "sName": "Quantity",
														"bSearchable": true,
														"bSortable": true,
														"bVisible": true },
												{ "sName": "materialDocumentId",
														"bSearchable": true,
														"bSortable": true,
														"bVisible": false }
											  ]
							});
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Inventory Batch Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchPatient.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
							<table id="patient" class="display">
								<thead>
									<tr>
										<th width="25%">Material Id</th>
										<th width="25%">Material</th>
										<th width="25%">Location</th>
										<th width="25%">Store</th>
										<th width="25%">Batch No.</th>
										<th width="25%">Quantity</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="patientId" id="patientId"/> 
				</form>
			</div>
		</div>
    </body>
</html>