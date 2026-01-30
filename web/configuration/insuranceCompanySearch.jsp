	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			
			
			$("#insurancecompany tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("insuranceCompanyId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#insurancecompany").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchInsuranceCompanyAction.do?dispatch=search",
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
					<h3>Insurance Company Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchInsuranceCompanyAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="insurancecompany" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Insurance Company Code</th>
										<th>Insurance Company Type</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="insuranceCompanyId" id="insuranceCompanyId"/>
				</form>
			</div>
		</div>
    </body>