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
					document.getElementById("rosterId").value	=	aData[0];		
					var rosName		  	=	document.getElementById("rosterId").value;
					var patId			=	'<%=request.getParameter("patId")%>';
					var patName			=	'<%=request.getParameter("patName")%>';
					var gender			=	'<%=request.getParameter("gender")%>';
					var dob				=	'<%=request.getParameter("dob")%>';
					MM_openBrWindow1('showcalend.do?dispatch=displaySchedule&rosName='+rosName+'&patId='+patId+'&patName='+patName+'&gender='+gender+'&dob='+dob,'124','width=800,height=500,scrollbars=1');
				}
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate=document.getElementById('fromDate').value;
						var toDate=document.getElementById('toDate').value;
						var oTable1 = $("#patient").dataTable();
						oTable1.fnDestroy();
						oTable	=	$("#patient").dataTable( {
										"bServerSide": true,
										"sAjaxSource": "bookSchedule.do?dispatch=search&fromDate="+fromDate+"&toDate="+toDate+"",
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										"aoColumns": [	{  "sName": "Id",
															"bSearchable": true,
															"bSortable": true,
															"bVisible": true },
														{ "sName": "department" },
														{ "sName": "resourceType" },
														{ "sName": "resourceName" },
														{ "sName": "ward","bSortable": false },
														{ "sName": "activityArea" },
														{ "sName": "rosteredDate" },
														{ "sName": "patients" },
														{  "sName": "fromTime" },
														{ "sName": "toTime","bSortable": false  },
														{  "sName": "day"}
													   ]
									});
									oTable.fnSetColumnVis( 0, false,false );
					}
				});
			}); 
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#patient").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "bookSchedule.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "department" },
												{ "sName": "resourceType" },
												{ "sName": "resourceName" },
												{ "sName": "ward","bSortable": false },
												{ "sName": "activityArea" },
												{ "sName": "rosteredDate" },
												{ "sName": "patients" },
												{  "sName": "fromTime" },
												{ "sName": "toTime","bSortable": false  },
												{  "sName": "day"}
											  ]
							});
			});
			function MM_openBrWindow1(theURL,winName,features) { 				
				 window.open(theURL,winName,features);				 	
		    }
			
			$(document).ready(function (){
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
			
        </script>
    </head>
	<body id="dt_example">
	<div id="content">            
            <div id="wrapper">
			<div style="" id="titletxt">
               <h3>Book Scheduling</h3>    
            </div>
		<form id="searchForm" name="searchForm" action="bookSchedule.do" method="post">			
			<div id="container">
				<div>
					<table>
						<tr>
							<td>From Date</td>
							<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now],maxSize[10]] text-input datepicker" maxlength="10" /></td>
							<td>To Date</td>
							<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],maxSize[10]] text-input datepicker" maxlength="10" /></td>
							<td><input type="button" id="search" name="search" value="Search"/></td>
						</tr>
					</table>
				</div>
				<div id="demo_jui">
					<table id="patient" class="display">
						<thead>
							<tr>
								<th width="25%">Roster Id</th>
								<th width="25%">Department</th>
								<th width="25%">Resource Type</th>
								<th width="25%">Resource Name</th>
								<th width="25%">Ward</th>
								<th width="25%">Activity Area</th>
								<th width="25%">Rostered Date</th>
								<th width="25%">Patients</th>
								<th width="25%">From Time</th> 
								<th width="25%">To Time</th>
								<th width="25%">Day</th>								
							</tr>
						</thead>
						<tbody> </tbody>
					</table>
				</div>
			</div>	
			<div align="right">
				<input type="hidden" name="dispatch" id="dispatch"/>
				<input type="hidden" name="rosterId" id="rosterId"/> 				
			</div>
		</form>
		</div>
		</div>
    </body>