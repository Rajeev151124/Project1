    <head> 
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
// 			$('#paymentMode tbody tr').live('click', function (event) { 
// 				/*change the color of the row which is selected*/
				
// 			});
			
			$("#paymentMode tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("paymentModeId").value	=	aData[0];
					document.searchForm.dispatch.value				=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#paymentMode").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchPaymentModeAction.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Payment Mode Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchPaymentModeAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="paymentMode" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th width="20%">Payment Mode Code</th>
										<th width="40%">Description</th>
										<th width="40%">Gl Account</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="paymentModeId" name="paymentModeId"/> 
				</form>
			</div>
		</div>
    </body>