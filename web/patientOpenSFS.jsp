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
				var status=aData[5];
				//if(status!="close"){
					window.opener.GetValueFromChild(aData[0],aData[1],aData[2],aData[3],aData[4],aData[5],aData[6],aData[7]);
					// id,firstName,episodeId,epiosdeType,EpsiodeDate,Status,gender,dob
					window.close();
				//}
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					var stage='<%=request.getParameter("stage")%>';
					if(formStatus) {
						var fromDate=document.getElementById('fromDate').value;
						var toDate=document.getElementById('toDate').value;
						var oTable1 = $("#episode").dataTable();
						oTable1.fnDestroy();
						oTable	=	$("#episode").dataTable( {
										"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
															$(nRow).children().each(function(index, td) {							
																if(index == 5)  {							
																	if ($(td).html() === "close") {
																		$(td).parent().css("color", "#FF3229");
																	}else {
																		$(td).parent().css("color", "#000");
																	}                    
																}
															});                       
															return nRow;
										},
										"bServerSide": true,
										"sAjaxSource": "episodeSearchAction.do?dispatch=searchOpenEpisode&fromDate="+fromDate+"&toDate="+toDate+"&maternity=maternity&stage="+stage+"",
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true
						});
						oTable.fnSetColumnVis( 7, false,false);
					}
				});
			}); 
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var stage='<%=request.getParameter("stage")%>';
				oTable	=	$("#episode").dataTable( {				
								"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
													$(nRow).children().each(function(index, td) {							
														if(index == 5)  {							
															if ($(td).html() === "close") {
																$(td).parent().css("color", "#FF3229");
															}else {
																$(td).parent().css("color", "#000");
															}                    
														}
													});                       
													return nRow;
												},
								"bServerSide": true,
								"sAjaxSource": "episodeSearchAction.do?dispatch=searchOpenEpisode&fromDate="+fromDate+"&toDate="+toDate+"&maternity=maternity&stage="+stage+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 7, false,false);
							$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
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
					<h3>Patient Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="episodeSearchAction.do" method="post">
					<div id="container" style="width:100%; height:97%; overflow:scroll; border:opx solid">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" readOnly /></td>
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
										<th width="25%">Episode Open Date</th>
										<th width="25%">Status</th>
										<th width="25%">Gender</th>
										<th width="25%">DOB</th>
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