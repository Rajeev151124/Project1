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
			
			
			
			function grid_refresh() {
				console.log("hi");
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var patId=document.getElementById('patientId').value;
				var epdId=document.getElementById('episodeId').value;
				var oTable1 = $("#notesTbl").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#notesTbl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "clinicalSearchAction.do?dispatch=searchNotes&patientId="+patId+"&episodeId="+epdId+"&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id" },
												{ "sName": "first_name" },
												{ "sName": "Encounter Id" },
												{ "sName": "Notes" },
												{ "sName": "written_by" },
												{ "sName": "date"}
											 ]	
							});	
			}
			
			$('#save').live('click', function (event) {
				var jqxhr = $.post("clinicalRecordAjaxAction.do?dispatch=saveNotes",$( "#searchForm" ).serialize(), {type: "data",success: function (data) {	}	})
									.done(function(responseText) {
										console.log(responseText);
										if(responseText=="success"){
											$('#searchForm')[0].reset();
											grid_refresh();
											jQuery.blockUI( {
												theme:     true,
												title:    'Notes',
												message:  'Saved Successfully',
												timeout:   2000
											});
										}else{
											jQuery.blockUI( {
												theme:     true,
												title:    'Notes',
												message:  'Please enter notes',
												timeout:   2000
											});
										}
									}) 
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();						
					}
				});
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				//alert("hi");
				<%String patId=request.getParameter("patientId");
				String epdId=request.getParameter("episodeId");%>
				document.getElementById("patientId").value='<%=patId%>';
				document.getElementById("episodeId").value='<%=epdId%>';
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});				
				grid_refresh();	
				
				//$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				//$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));				
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Notes</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchPatient.do" method="post">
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
							<table id="notesTbl" class="display">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Encounter Id</th>
										<th>Notes</th>
										<th>Written By</th>
										<th>Entered date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
						<div>
							<table>
								<tr>
									<td>Note</td>
									<td><textarea name="notes" id="notes" cols="140" rows="3" style="overflow:auto" class="input_field_color"></textarea></td>
									<td><input type="button" id="save" name="save" value="Save"/></td>
								</tr>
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
</html>