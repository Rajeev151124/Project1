 <%@ page language="java" contentType="text/html; charset=ISO-8859-1"
 pageEncoding="ISO-8859-1"%>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
    <head> 
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
// 			$('#rates tbody tr').live('click', function (event) { 
// 				/*change the color of the row which is selected*/
// 				$(oTable.fnSettings().aoData).each(function () {
// 					$(this.nTr).removeClass('row_selected');
// 				});
// 				$(event.target.parentNode).addClass('row_selected');
// 			});
			
			$("#sterilization tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("sterilizationId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#sterilization").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchSterilizationAction.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false,false );
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Sterilization Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchSterilizationAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="sterilization" class="display"  align="center">
								<thead>
									<tr align="center">
										<th>Id</th>
										<th width="40%">Sterilization Code</th>
										<th width="60%">Sterilization Description</th>
									</tr>
								</thead>
								<tbody align="center"> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="sterilizationId" name="sterilizationId"/> 
				</form>
			</div>
		</div>
    </body>
    </html>