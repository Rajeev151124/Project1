	<head>
        <script type="text/javascript">
			
			
			$('#companies tbody tr').live('click', function (event) {        
				
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#companies tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); 
				
				if (null != aData) {  
					document.getElementById("reasonId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}				
			});
			
			
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#companies").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "reasoncode.do?dispatch=search",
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
					<h3>Reason Codes Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="reasoncode.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="companies" class="display" width="100%">
								<thead>
									<tr>
										<th>Id</th>
										<th>Reason Codes Code</th>
										<th>Reason Codes Description</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="reasonId" id="reasonId"/>
				</form>
			</div>
		</div>
    </body>