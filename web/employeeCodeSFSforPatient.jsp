<html>
<html>
    <head>
        <title>..:: Neura -  ::..</title>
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
		<script type="text/javascript" src="js/jquery.blockUI.js"></script>
	
        <script type="text/javascript"> 
		
		
		var empSubType="";
		
		
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#patientmaster").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "employeeAction.do?dispatch=searchDocForReportsSFS&vendorType="+empSubType,
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	//{  "sName": "id","bVisible": false},
												
												{ "sName": "Status" },
												{ "sName": "Status" }
                                             											
											 ]
							});
			});
		
			/*--row click event to capture row value which is invisible--*/
			$('#patientmaster tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
		
			$("#patientmaster tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("empCode").value	=	aData[0]; 
					window.opener.getEmpDetailsForRcfDoc(aData[0],aData[1],aData[2],aData[3],aData[4],aData[5]); 

					window.close();
				}
				
			});	
  

        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Employee Details</h3>    
				</div>
						
				
				<form id="searchForm" name="searchForm" action="employeeAction.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:1px solid">
						<div id="demo_jui">
							<table id="patientmaster" class="display">
								<thead>
									<tr align="center">
										
										<th>Employee Id</th>
										<th>Employee Name</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<div align="right">
						<input type="hidden" name="dispatch" id="dispatch"/>
					   <input type="hidden" name="empCode" id="empCode"/>
					</div>
				</form>
			</div>
		</div>
    </body>
</html>	    