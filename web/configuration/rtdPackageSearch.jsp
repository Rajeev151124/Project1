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
					/*assign a value to display*/
						document.getElementById("rtdPackageHdrId").value	=	aData[0];
						document.searchForm.dispatch.value	=	'displayRTDPackage';
						$('#searchForm').trigger('submit');
					
				}
			});
			
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#rtdPackage").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "rtdPackageSearchAction.do?dispatch=searchRTDPackage",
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
					<h3> RTD Package Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="rtdPackageSearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="rtdPackage" class="display">
								<thead>
									<tr>
										<th width="25%">Id</th>
										<th width="25%">Package</th>
										<th width="25%">No. of Days</th>
										<th width="25%">Valid From</th>
										<th width="25%">Valid To</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="rtdPackageHdrId" id="rtdPackageHdrId"/> 
				</form>
			</div>
		</div>
    </body>