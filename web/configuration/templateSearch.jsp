	<head>
        <script type="text/javascript">
			
			/*--row click event to capture row value which is invisible--*/
			
			$("#template tbody tr").live('click',function (event) {
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("templateId").value	=	aData[0];
					document.templateForm.dispatch.value	=	'display';
					$('#templateForm').trigger('submit');
				}				
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#template").dataTable( {
								"bServerSide": true,
								"sAjaxSource": "searchTemplateAction.do?dispatch=search",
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
					<h3>Template Search </h3>    
				</div>
				<form id="templateForm" name="templateForm" action="searchTemplateAction.do" method="post">			
					<div id="container">
						<div id="demo_jui">
							<table id="template" class="display">
								<thead>
									<tr>
										<th>Id</th>
										<th>Template Description</th>
										<th>Department</th>
										<th>Template Type</th>
									</tr>
								</thead>
								<tbody>	</tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="templateId" id="templateId"/>
				</form>
			</div>
		</div>
    </body>