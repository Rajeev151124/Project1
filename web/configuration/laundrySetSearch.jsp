    <head> 
        <script type="text/javascript">
        
			$("#set tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("setId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#set").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchLaundrySetAction.do?dispatch=search",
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
				   <h3>Set Search</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchLaundrySetAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="set" class="display"  align="center">
								<thead>
									<tr align="center">
										<th>Id</th>
										<th width="40%">Set Code</th>
										<th width="60%">Description</th>
									</tr>
								</thead>
								<tbody align="center"> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" id="dispatch" name="dispatch"/>
					<input type="hidden" id="setId" name="setId"/> 
				</form>
			</div>
		</div>
    </body>