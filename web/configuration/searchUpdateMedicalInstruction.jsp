 <head> 
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#mediInst tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#mediInst tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("medicalInstructionId").value	=	aData[1];
					document.searchForm.dispatch.value			=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#mediInst").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchUpdateMedicalInstructionAction.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false,false );
							oTable.fnSetColumnVis( 1, false,false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Search Medical Instruction</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchUpdateMedicalInstructionAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="mediInst" class="display">
								<thead>
									<tr>
										<th>SNO</th>
										<th>Medical Instruction Id</th>
										<th width="20%">Medical Instruction Code</th>
										<th width="20%">Medical Instruction Desc</th>
										<th width="20%">GeneratedBy</th>
										<th width="20%">GeneratedDate</th>
										<th width="20%">UpdatedBy</th>
										<th width="20%">UpdatedDate</th>	 
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="medicalInstructionId" name="medicalInstructionId"/> 
				</form>
			</div>
		</div>
    </body>