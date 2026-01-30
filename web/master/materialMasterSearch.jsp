    <head>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
	   <script type="text/javascript">
		
			/*--row click event to capture row value which is invisible--*/
			$('#materialMaster tbody tr').live('click', function (event) {        
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#materialMaster tbody tr").live('dblclick',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("materialId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayMaterialMaster';
					$('#searchForm').trigger('submit');
				}				
			});
			
			/*function getMaterialMasterData(){
					jQuery.blockUI({ css: { 
						border: 'none', 
						padding: '10px', 
						backgroundColor: '#000', 
						'-webkit-border-radius': '10px', 
						'-moz-border-radius': '10px', 
						opacity: .5, 
						color: '#fff'
					} });
				var jqxhr = $.post("ajaxAction.do?dispatch=getMaterialMasterData", {type: "data",success: function (data){} })
							.done(function(responseText) { 
								if(responseText == "success") {
									
								} 
							})	
					jQuery.unblockUI();	
			}
			
			function getMaterialMasterDataFromIDOC(){
					jQuery.blockUI({ css: { 
						border: 'none', 
						padding: '10px', 
						backgroundColor: '#000', 
						'-webkit-border-radius': '10px', 
						'-moz-border-radius': '10px', 
						opacity: .5, 
						color: '#fff'
					} });
				var jqxhr = $.post("ajaxAction.do?dispatch=updateMaterialMasterDataFromIDOC", {type: "data",success: function (data){} })
							.done(function(responseText) { 
								if(responseText == "success") {
									
								} 
							})	
					jQuery.unblockUI();	
			}*/

			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				oTable	=	$("#materialMaster").dataTable( {
								"oTableTools": {
														"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
														"aButtons": [
															"copy",
															"csv",
															"xls",
															/*{
																"sExtends": "pdf",
																"sPdfOrientation": "landscape",
																"sPdfMessage": "Material Material List"
															},*/
															//"print"
														]
													},
								"sDom": 'W T<"clear">lfrtip',
								"sAjaxSource": "materialMasterSearchAction.do?dispatch=searchMaterialMaster",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
								"bJQueryUI": true
							});
							//oTable.fnSetColumnVis( 0, false );
			});
			$(function(){			  
			  var myTable=$('#materialMaster').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Material Master Search', 
							message:  'Special symbols not allowed', 
							timeout:   2000 
						});
						$(this).val("");
						return false;
					}else {
						myTable.fnFilter($(this).val());
					}
				});
			});
			$("#pdf").live('click',function() {
				var str = 'Material Master';
				generatePDF1(false, str + ' ', '','#materialMaster', '',1);
			});
			function excelPrint() {
				alert("excelPrint");
				$j('#materialMaster').table2excel({
					include: ".noExl",
					name: "Material Master Search",
					filename: "MaterialMasterSearch.xls",
					fileext: ".xls",
					exclude_img: true,
					exclude_links: true,
					exclude_inputs: true
				});
	    	}
			
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Material Master Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="materialMasterSearchAction.do" method="post">
					<div id="container">
						<div>
							<table style="display:none">
								<tr>
									<td>Material Master Data From SAP</td>
									<td><input type="button" id="rfcData" name="rfcData" value="Click Here" onclick="getMaterialMasterData()"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="materialMaster" class="display">
								<thead>
									<tr>
										<th width="10%">Material Id</th>
										<th width="40%">Material Name</th>
										<th width="10%">Material Type</th>
										<th width="20%">Material Group</th>
										<th width="20%">Department</th>
										<th width="20%">Status</th>
										
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<table width="10%" align="right">
							<tr><td><input type="button" id="excel" name="excel" value="Excel" onclick="excelPrint()"/></td>
							<td><input type="button" name="PDF" id="pdf" value="PDF Print" align="right" style="text-align: right;float:right;"/></td>
							</tr>
							</table>
						</div>
						<div>
							<table style="display:none">
								<tr>
									<td>Update Material Data From SAP</td>
									<td><input type="button" id="idocData" name="idocData" value="Click Here To Update" onclick="getMaterialMasterDataFromIDOC()"/></td>
								</tr>
							</table>
						</div>
					</div>
					<style type="text/css">
						#materialMaster td, th {
							font-size: 10px;
						}
				</style>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="materialId" id="materialId"/>
				</form>
			</div>
		</div>
    </body>