    <head> 
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#searchTbl tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("otProcedureFeesId").value	=	aData[0];
					document.searchForm.dispatch.value			=	'display';
					$('#searchForm').trigger('submit');
				}
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#searchTbl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchotprocFeesAction.do?dispatch=searchOTProcedureFee",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false, false );
							
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>OT Continuous Procedure Fees Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchotprocFeesAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="searchTbl" class="display">
								<thead>
									<tr>
										<th >Id</th>
										<th >First Procedure Percentage</th>
										<th >Second Procedure Percentage</th>
										<th >Third Procedure Percentage</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="otProcedureFeesId" name="otProcedureFeesId"/> 
				</form>
			</div>
		</div>
    </body>