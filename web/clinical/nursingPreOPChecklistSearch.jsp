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
			$('#preOP tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#preOP tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("opCheckListId").value	=	aData[0];
					document.getElementById("patientId").value		=	aData[1];
					document.getElementById("episodeId").value		=	aData[3];
					document.searchForm.dispatch.value				=	'displayNursingPreOPCheckList';
					$('#searchForm').trigger('submit');	
				}			
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var fromDate	=	document.getElementById('fromDate').value;
						var toDate		=	document.getElementById('toDate').value;
						var oTable1 	= 	$("#preOP").dataTable();
						oTable1.fnDestroy();
						oTable			=	$("#preOP").dataTable( {
												"bServerSide": true,
												"sAjaxSource": "nursingPreOPChecklistSearchAction.do?dispatch=searchNursingPreOPCheckList&fromDate="+fromDate+"&toDate="+toDate+"",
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
				oTable			=	$("#preOP").dataTable( {
										"bServerSide": true,
										"sAjaxSource": "nursingPreOPChecklistSearchAction.do?dispatch=searchNursingPreOPCheckList",
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true
									});
			});
			
			$(document).ready(function() {
				// binds form submission and fields to the validation engine
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});// for non ajax calls
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Nursing PreOP CheckList Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="nursingPreOPChecklistSearchAction.do" method="post">			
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
							<table id="preOP" class="display">
								<thead>
									<tr>
										<th width="25%">PreOP CheckListId</th>
										<th width="25%">patient Id</th>
										<th width="25%">patient Name</th>
										<th width="25%">Episode Id</th>
										<th width="25%">Procedure</th>
										<th width="25%">Surgeon</th>
										<th width="25%">Anesthetist</th>								
										<th width="25%">Operation Date</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="opCheckListId" id="opCheckListId"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
				</form>
			</div>
		</div>
    </body>