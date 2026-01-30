    <head>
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
					document.searchForm.dispatch.value				=	'displayPreOperativeAssessment';
					$('#searchForm').trigger('submit');
				}				
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus){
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
					}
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
			});
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Pre Operative Assessment Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="preOperativeAssessmentSearchAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="validate[custom[custdate],past[now]]" /></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="validate[custom[custdate],future[#fromDate],past[now]]"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="poa" class="display">
								<thead>
									<tr>
										<th>POA Id</th>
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
					<input type="hidden" id="dispatch" name="dispatch" />
					<input type="hidden" id="otId" name="otId"/>
					<input type="hidden" id="patientId" name="patientId" /> 
					<input type="hidden" id="episodeId" name="episodeId" />
				</form>
			</div>
		</div>
    </body>