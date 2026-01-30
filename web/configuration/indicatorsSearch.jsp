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
			
			$("#indicators tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
				        //alert(aData[0]);
					document.getElementById("indicatorId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#indicators").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchIndicatorsAction.do?dispatch=search",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true
							});
							oTable.fnSetColumnVis( 0, false, false );
							var myTable=$('#indicators').dataTable();                          
                            $('.dataTables_filter input')
                                  .unbind('keyup change')
                                  .bind('keyup change', function(e){
                                          if( /['<>]/.test($(this).val()) ) {                                                
                                                  $(this).val("");
                                                  return false;
                                          }else {
                                                  myTable.fnFilter($(this).val());
                                          }
                                  });
							
			});
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
				   <h3>Indicators Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchIndicatorsAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="indicators" class="display"  align="center">
								<thead>
									<tr align="center">
										<th> Indicators Idss</th>
										<th width="40%">Indicators Code</th>
										<th width="60%">Indicators Description</th>
									</tr>
								</thead>
								<tbody align="center"> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="indicatorId" name="indicatorId"/> 
				</form>
			</div>
		</div>
    </body>
    </html>