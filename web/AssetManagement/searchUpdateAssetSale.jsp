<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
<title>search Update Asset sale</title>
</head>
<body>
    <head> 
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			$('#AssetSalesTbl tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#AssetSalesTbl tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("assetSalesId").value	=	aData[0];
					document.searchForm.dispatch.value			=	'displayAssetSale';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#AssetSalesTbl").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchUpdateAssetSaleAction.do?dispatch=searchAssetSale",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
						//	oTable.fnSetColumnVis( 0, false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>SearchUpdateAssetSale</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchUpdateAssetSaleAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="AssetSalesTbl" class="display">
								<thead>
									<tr>
									  <th>Asset Sale Id</th>
									    <th>Company Code</th>
                                        <th>Asset Class</th>
                                        <th>Asset Name</th>
                                         <th>Amount</th>
                                         <th>Selling Price</th>
                                          <th>Profit Amount</th>
                                          <th>Loss Amount</th>
                                          <th>Customer Name</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" id="assetSalesId" name="assetSalesId"/> 
				</form>
			</div>
		</div>
    </body>
</body>
</html>