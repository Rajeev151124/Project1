
			    <head> 
        <script type="text/javascript">
        
			$("#item tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("itemId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#item").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchLaundryItemAction.do?dispatch=search",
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
				   <h3>Item Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchLaundryItemAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="item" class="display"  align="center">
								<thead>
									<tr align="center">
										<th>Item Id</th>
										<th>Item Description</th>
										<th>Quantity</th>
									</tr>
								</thead>
								<tbody align="center"> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="setId" name="setId"/> 
					<input type="hidden" id="itemId" name="itemId"/>
				</form>
			</div>
		</div>
    </body>