    <head> 
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
// 			$('#counsellorType tbody tr').live('click', function (event) { 
// 				/*change the color of the row which is selected*/
				
// 			});
			
			$("#counsellorType tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("counsellorTypeId").value	=	aData[0];
					document.searchForm.dispatch.value				=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#counsellorType").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchCounsellorTypeAction.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false,false);
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Counsellor Type Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchCounsellorTypeAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="counsellorType" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th width="40%">Counsellor Type Code</th>
										<th width="60%">Description</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="counsellorTypeId" name="counsellorTypeId"/> 
				</form>
			</div>
		</div>
    </body>