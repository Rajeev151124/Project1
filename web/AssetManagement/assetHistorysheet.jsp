<head>
<script type="text/javascript">
	/*--row click event to capture row value which is invisible--*/
	/*$('#posMacAdresses tbody tr').live('click', function(event) {
		/*change the color of the row which is selected
		$(oTable.fnSettings().aoData).each(function() {
			$(this.nTr).removeClass('row_selected');
		});
		$(event.target.parentNode).addClass('row_selected');
	});

	$("#posMacAdresses tbody tr").live('dblclick', function(event) {
		var aData = oTable.fnGetData(this); // get datarow
		/*assign a value to display
		if (null != aData) { // null if we clicked on title row
			document.getElementById("macAddres").value = aData[2];
			document.getElementById("ipAddres").value = aData[3];
			document.searchForm.dispatch.value = 'display';
			$('#searchForm').trigger('submit');
		}
	});*/

	function deleteRecord(id) {
		$('<div></div>')
				.appendTo('body')
				.html('<div><h6><br> Do you want to Delete?</h6></div>')
				.dialog(
						{
							modal : true,
							title : 'Message',
							zIndex : 10000,
							autoOpen : true,
							width : 'auto',
							resizable : false,
							buttons : {
								No : function() {
									$(this).dialog("close");
								},
								Yes : function() {
									$(this).remove();
									var jqxhr = $
											.post(
													"ajaxAction.do?dispatch=cardPaymentCancel",
													{
														type : "data",
														posId : id,
														success : function(data) {
														}
													})
											.done(function(responseText) {
												oTable.fnDraw();
												jQuery.blockUI({
													theme : true,
													title : 'Service Worklist',
													message : responseText,
													timeout : 2000
												});
											})
									return false;

								}
							},
							close : function(event, ui) {
								$(this).remove();
							}
						});

	}

	/* Ajax Data grid*/
	var oTable;
	$(document)
			.ready(
					function() {
						oTable = $("#posMacAdresses")
								.dataTable(
										{
											"bServerSide" : true,
											"sAjaxSource" : "assetHistorysheetAction.do?dispatch=searchAssetServiceHistory",
											"bProcessing" : true,
											"sPaginationType" : "full_numbers",
											"bJQueryUI" : true
											
										});
										//oTable.fnSetColumnVis( 0, false );
										//oTable.fnSetColumnVis( 2, false );

					});
</script>
</head>
<body id="dt_example">
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Asset Service History Sheet</h3>
			</div>
			<form id="searchForm" name="searchForm" action="assetHistorysheetAction.do"
				method="post">
				<div id="container">
					<div id="demo_jui">
						<table id="posMacAdresses" class="display">
							<thead>
								<tr>
									<th>Company Code</th>
									<th>Asset Name</th>
									<!--<th>Warranty Year</th>-->
									<th>Warranty Month</th>
									<th>Service Company Name</th>
									<th>Service Start Date</th>
									<th>Service End Date</th>
									<th>Contact Number</th>
									<th>Mail Id</th>
								</tr>
							</thead>
							<tbody>
							</tbody>
						</table>
					</div>
				</div>
				<input type="hidden" name="dispatch" id="dispatch" /> 
				 <input type="hidden" name="macAddres" id="macAddres" />
				<input type="hidden" name="ipAddres" id="ipAddres" />
			</form>
		</div>
	</div>
</body>
</body>