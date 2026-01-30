	<head>
		<script type="text/javascript">
		
			/*change the color of the row which is selected*/
			$('#cComponent tbody tr').live('click', function (event) {        
				$(oTable.fnSettings().aoData).each(function (){
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#cComponent tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("ccGlAccountAssignmentId").value=aData[0];
					document.searchForm.dispatch.value='displayCostCompToGLAccAssign';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable=$("#cComponent").dataTable({
					"bServerSide": true,
					"sAjaxSource": "costcomponentGLAcctSearch.do?dispatch=searchCostCompToGLAccAssign",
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
					<h3>Cost Component To GL Account Search </h3>    
				</div>
				<form name="searchForm" id="searchForm" action="costcomponentGLAcctSearch.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="cComponent" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Service Entity</th>
										<th>Gl Account</th>
										<th>Cost Component</th>
									</tr>
									</tr>
								</thead>
								<tbody></tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="ccGlAccountAssignmentId" id="ccGlAccountAssignmentId"/>
				</form>
			</div>
		</div>
    </body>