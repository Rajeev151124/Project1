    <head>
        <script type="text/javascript">
			
			
			$("#rtdPackage tbody tr").live('click',function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				if (null != aData) { 
					document.getElementById("rtdPackageHdrCustId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayRTDPackagePayerRate';
					$('#searchForm').trigger('submit');
				}
			});
			
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#rtdPackage").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "rtdPackagePayerRateSearchAction.do?dispatch=searchRTDPackagePayerRate",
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
					<h3> RTD Package Payer Rate Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="rtdPackagePayerRateSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="rtdPackage" class="display">
								<thead>
									<tr>
										<th width="25%">Id</th>
										<th width="25%">Payer</th>
										<th width="25%">Rate Type</th>
										<th width="25%">Package Name</th>
										<th width="25%">No. Of Days</th>
										<th width="25%">Amount</th>
										<th width="25%">Valid From</th>
										<th width="25%">Valid To</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="rtdPackageHdrCustId" id="rtdPackageHdrCustId"/> 
				</form>
			</div>
		</div>
    </body>