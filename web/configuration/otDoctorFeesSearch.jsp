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
					document.getElementById("otDocFeeId").value	=	aData[0];
					document.searchForm.dispatch.value			=	'display';
					$('#searchForm').trigger('submit');
				}
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#searchTbl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchOtDoctotFeesAction.do?dispatch=searchOTDoctorFee",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false, false );
							oTable.fnSetColumnVis( 1, false, false );
							oTable.fnSetColumnVis( 2, false, false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>OT Doctor Fee Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchOtDoctotFeesAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="searchTbl" class="display">
								<thead>
									<tr>
										<th >Id</th>
										<th >Procedure</th>
										<th >Surgeon Percentage</th>
										<th >Anaesthetist Percentage</th>
										<th >Asst. Surgeon Percentage</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="otDocFeeId" name="otDocFeeId"/> 
				</form>
			</div>
		</div>
    </body>