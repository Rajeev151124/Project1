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
			$('#episode tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#episode tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("patientId").value	=	aData[0];
					document.getElementById("episodeId").value	=	aData[2];
				}
				window.opener.GetValueFromChild(aData[0],aData[1],aData[2],aData[3],aData[4],aData[5],aData[6],aData[7],aData[8]);
				// id,firstName,episodeId,epiosdeType,EpsiodeDate,Status
				window.close();
			});
			var genderCondition='True';
			$(function() {
				// grab the button and assign event
			  $("#search").click(function() {
				  $("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				  var formStatus = $('#searchForm').validationEngine('validate');
				  if(formStatus){
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#episode").dataTable();
				var stage='<%=request.getParameter("stage")%>';
				oTable1.fnDestroy();
				oTable	=	$("#episode").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "ipdSearchAction.do?dispatch=searchPatientIPD&fromDate="+fromDate+"&toDate="+toDate+"&genderCondition="+genderCondition+"&stage="+stage+" ",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	
														{ "sName": "department"},
														{ "sName": "resourceType"},
														{ "sName": "resourceName"},
														{ "sName": "rosteredDate"},
														{  "sName": "fromTime"},
														{ "sName": "toTime"},
														{  "sName": "day"},
														{ "sName": "patients"}
													
													   ]

			  });}
			  });
			}); 
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
								$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
var stage='<%=request.getParameter("stage")%>';
			//	$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				//$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				oTable	=	$("#episode").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "ipdSearchAction.do?dispatch=searchPatientIPD&genderCondition="+genderCondition+"&stage="+stage+"&fromDate="+fromDate+"&toDate="+toDate+" ",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
				
			});
			function dateFormat(date, format) {
					// Calculate date parts and replace instances in format string accordingly
					format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
					format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
					format = format.replace("YYYY", date.getFullYear());
					return format;
				}
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>IPD Patient Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="ipdSearchAction.do" method="post">		
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:opx solid">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" readOnly   /></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker" readOnly /></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="episode" class="display" width="100%">
								<thead>
									<tr>
										<th width="25%">Patient Id</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Episode Id</th>
										<th width="25%">Episode Type</th>
										<th width="25%">Gender</th>
										<th width="25%">Episode Open Date</th>
										<th width="25%">Status</th>
										<th width="25%">Dept Desc</th>
										
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
					<input type="hidden" name="deptDesc" id="deptDesc"/>
				</form>
			</div>
		</div>
    </body>
</html>