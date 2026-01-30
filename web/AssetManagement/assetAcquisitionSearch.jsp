
<head>
<script type="text/javascript">
	$('#assetAcquisitionSearchTbl tbody tr').live('click', function (event) { 
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#assetAcquisitionSearchTbl tbody tr").live('click',function (event) {
				
				var aData = oTable.fnGetData(this); // get datarow
				if (null != aData) {
					document.getElementById("assetAcquisitionId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'display';
					$('#searchForm').trigger('submit');
				}
			});
			
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						var oTable1 	= 	$("#assetAcquisitionSearchTbl").dataTable();
						oTable1.fnDestroy();
						oTable			=	$("#assetAcquisitionSearchTbl").dataTable( {
												"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
																	$(nRow).children().each(function(index, td) {							
																				if(index == 5)  {							
																					if ($(td).html() === "close") {
																						$(td).parent().css("color", "#374A99");
																					}else {
																						$(td).parent().css("color", "#000");
																					}                    
																				}
																	});                       
																	return nRow;
																},
												"bServerSide": true,
												"sAjaxSource": "assetAcquisitionSearchAction.do?dispatch=assetAcquisitionSearch",
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true
											});
						//oTable.fnSetColumnVis( 0, false );
					}						
				});
			}); 
			

	

	/* Ajax Data grid*/
	var oTable;
	$(document)
			.ready(
					function() {
						oTable = $("#assetAcquisitionSearchTbl")
								.dataTable(
										{
											"bServerSide" : true,
											"sAjaxSource" : "assetAcquisitionSearchAction.do?dispatch=assetAcquisitionSearch",
											"bProcessing" : true,
											"sPaginationType" : "full_numbers",
											"bJQueryUI" : true,
											"aoColumns" : [
													{
														"sName" : "Id"
													},
													{
														"sName" : "companyCode"
													},
													{
														"sName" : "vendorName"
													},
													{
														"sName" : "assetName"
													},
													{
														"sName" : "amount"
													},
													
													{
														"sName" : "documentDate"
													},
													{
														"sName" : "postingDate"
													},
													{
														"sName" : "assetEndDate"
													},
													
													
													 ]
										});
										oTable.fnSetColumnVis( 0, false );
										//oTable.fnSetColumnVis( 2, false );

					});
	$(document).ready(function() {
		// binds form submission and fields to the validation engine
		$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3}); // for non ajax calls
	});
	$(function(){
		  var myTable=$('#assetAcquisitionSearchTbl').dataTable();			  
		  $('.dataTables_filter input')
			.unbind('keyup change')
			.bind('keyup change', function(e){
				if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
					jQuery.blockUI({ 
						theme:     true, 
						title:    'AssetAcquisitionSearch', 
						message:  'Special symbols are not allowed', 
						timeout:   2000 
					});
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
				<h3>Search/Update Asset Acquistion</h3>
			</div>
			<form id="searchForm" name="searchForm" action="assetAcquisitionSearchAction.do"
				method="post">
				<div id="container">
					<div id="demo_jui">
						<table id="assetAcquisitionSearchTbl" class="display">
							<thead>
								<tr>
									<th>Id</th>
									<th>Amount</th>
									<th>Asset Name</th>
									<th>Document Date</th>
									<th>Asset End Date</th>
									<th>Posting Date</th>
									<th>Company Code</th>
									<th>Vendor Name</th>
										
								</tr>
							</thead>
							<tbody>
							</tbody>
						</table>
					</div>
				</div>
				<input type="hidden" name="dispatch" id="dispatch" /> 
				<input type="hidden" name="assetAcquisitionId" id="assetAcquisitionId" /> 
				
				 
			</form>
		</div>
	</div>
</body>
</body>