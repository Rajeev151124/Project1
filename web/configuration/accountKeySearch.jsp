	<head>
		<script type="text/javascript">
		
			$('#accountkey tbody tr').live('click', function (event) {        
				$(oTable.fnSettings().aoData).each(function (){
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			$("#accountkey tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("accountKeyId").value=aData[0];
					document.searchForm.dispatch.value='displayAccountKey';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable=$("#accountkey").dataTable({
					"bServerSide": true,
					"sAjaxSource": "accountKeySearchAction.do?dispatch=searchAccountKey",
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
					<h3>Account Key Search</h3>    
				</div>
				<form id ="searchForm"name="searchForm" action="accountKeySearchAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="accountkey" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Account Key Code</th>
										<th>Account Key Name</th>
									</tr>
								</thead>
								<tbody>
								</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="accountKeyId" id="accountKeyId"/>
				</form>
			</div>
		</div>
    </body>