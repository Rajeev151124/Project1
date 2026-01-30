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
			$('#ot tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#ot tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("patientId").value	=	aData[0];
					document.getElementById("episodeId").value	=	aData[2];
													// id,firstName,episodeId,epiosdeType,EpsiodeDate,Status,gender,DOB
					window.opener.GetValueFromChild(aData[0],aData[1],aData[2],aData[3],aData[4],aData[5],aData[6],aData[7]);
					window.close();
				}
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var fromDate	=	document.getElementById('fromDate').value;
					var toDate		=	document.getElementById('toDate').value;
					var oTable1 	= 	$("#ot").dataTable();
					oTable1.fnDestroy();
					oTable			=	$("#ot").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "patientOTSFSAction.do?dispatch=searchOTPatient&fromDate="+fromDate+"&toDate="+toDate+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true
										});
										oTable.fnSetColumnVis( 6, false,false );
										oTable.fnSetColumnVis( 7, false,false );
				});
			}); 
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#ot").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "patientOTSFSAction.do?dispatch=searchOTPatient",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 6, false,false );
							oTable.fnSetColumnVis( 7, false,false );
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
				<form id="searchForm" name="searchForm" action="patientOTSFSAction.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:opx solid">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="ot" class="display">
								<thead>
									<tr>
										<th width="25%">Patient Id</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Episode Id</th>
										<th width="25%">Episode Type</th>
										<th width="25%">Episode Open Date</th>
										<th width="25%">Status</th>
										<th>Gender</th>
										<th>DOB</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
				</form>
			</div>
		</div>	
    </body>