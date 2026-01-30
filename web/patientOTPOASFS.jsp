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
		<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
		<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
		<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
        <script type="text/javascript">
		
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
			   });
			});
			
			/*--row click event to capture row value which is invisible--*/
			$('#poa tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#poa tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("otId").value		=	aData[0];
					document.getElementById("patientId").value	=	aData[1];
					document.getElementById("episodeId").value	=	aData[2];
															// otId,pacId,firstName,episodeId,gender,DOB,Surgeon,Anesthetist,ScrubNurse,Technician
					window.opener.getOTPatientDetailsFromSFS(aData[0],aData[1],aData[2],aData[3],aData[4],aData[5],aData[6],aData[7],aData[8],aData[9]);
					window.close();
				}
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var fromDate	=	document.getElementById('fromDate').value;
					var toDate		=	document.getElementById('toDate').value;
					var oTable1 	= 	$("#poa").dataTable();
					oTable1.fnDestroy();
					oTable			=	$("#poa").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "preOperativeAssessmentSearchAction.do?dispatch=searchPreOperativeAssessment&fromDate="+fromDate+"&toDate="+toDate+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true
										});
				});
			}); 
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#poa").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "preOperativeAssessmentSearchAction.do?dispatch=searchPreOperativeAssessment",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>OT Patient Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="preOperativeAssessmentSearchAction.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:opx solid">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="poa" class="display">
								<thead>
									<tr>
										<th>OT Id</th>
										<th>Patient Id</th>
										<th>Episode Id</th>
										<th>Patient Name</th>
										<th>Gender</th>
										<th>Service</th>
										<th>Anesthetist</th>
										<th>Surgeon</th>
										<th>Operation Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="otId" name="otId"/>
					<input type="hidden" id="patientId" name="patientId"/>
					<input type="hidden" id="episodeId" name="episodeId"/>
				</form>
			</div>
		</div>
    </body>