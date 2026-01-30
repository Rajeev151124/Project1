<%@ page import="java.util.Date"%>
	<head>
	<style>
                .tblFooters {
					FONT-WEIGHT: normal; BACKGROUND: #d3dce3; COLOR: #000000
				}
		        .nonPayable {
					color: #FFB6C1;
					background-color: LightPink;
					font-weight: bold;
				}
				
	</style>
		<script type="text/javascript">
		
			$(function() {
				$('#fromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
			$('#search').live('click', function (event) {
				gridSampleCollected();
				gridSampleAck();
			});
			/* Ajax Data grid*/
			var sampleTable;
			var ackTable;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Lab', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>	
				gridSampleCollected();
				gridSampleAck();
			});
			
			$('#sampCollect tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(sampleTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = sampleTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
				
					document.getElementById("patientId").value		=	aData[0];
					document.getElementById("episodeId").value		=	aData[4];
					document.getElementById("orderId").value		=	aData[5];
					document.getElementById("generatedDate").value	=	aData[7];
					document.searchForm.dispatch.value	=	'collectSample';
					$('#searchForm').trigger('submit');
				}
			});
			
			function gridSampleCollected() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#sampCollect").dataTable();
				oTable1.fnDestroy();
				sampleTable		=	$("#sampCollect").dataTable( {
											/* "fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
												if (aData[9] == "1") {
													$('td', nRow).css("background-color", "#FFB6C1");
												}else{
													$('td', nRow).css("color", "#000");
												}                   
											}, */
											"bServerSide": true,
											"sAjaxSource": "laboratoryWorkListAction.do?dispatch=searchSampleCollected&fromDate="+fromDate+"&toDate="+toDate+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true
								} );
				sampleTable.fnSetColumnVis( 8, false, false );	
				//setTimeout(gridSampleCollected, 240000);
			}
			
			$('#sampleAck tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(ackTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = ackTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
				
					document.getElementById("patientId").value		=	aData[0];
					document.getElementById("episodeId").value		=	aData[4];
					document.getElementById("orderId").value		=	aData[5];
					document.getElementById("generatedDate").value	=	aData[7];
					document.searchForm.dispatch.value	=	'collectSample';
					$('#searchForm').trigger('submit');
				}
			});
			function gridSampleAck() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#sampleAck").dataTable();
				oTable1.fnDestroy();
				ackTable		=	$("#sampleAck").dataTable( {
											/* "fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
												if (aData[9] == "1") {
													$('td', nRow).css("background-color", "#FFB6C1");
												}else{
													$('td', nRow).css("color", "#000");
												}    
											}, */
											"bServerSide": true,
											"sAjaxSource": "laboratoryWorkListAction.do?dispatch=searchSampleAck&fromDate="+fromDate+"&toDate="+toDate+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true
								} );
				ackTable.fnSetColumnVis( 8, false, false );	
				//setTimeout(gridSampleAck, 240000);
			}
			
			function refresh(){
				gridSampleCollected();
				gridSampleAck();
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Laboratory Sample Details Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="laboratorySampleDetailsWorkListAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
									<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
								</tr>
							</table>
						</div>
						
						<div id="demo_jui">
							<table width="100%">
								<tbody>
								<!-- <tr>
							<td colspan="2">
								<table width="20%">
									<tr class="tblFooters">
										<td class="tblFooters" align="left"></td>&nbsp;&nbsp;
										<td align="right"class="nonPayable">&nbsp;&nbsp;</td>
										<td align="left">Payable</td>
									</tr>
								</table>
							</td>
						    </tr> -->
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Sample Collected</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="sampCollect" class="display" width="100%">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Gender</th>
										<th>Age</th>
										<th>Encounter Id</th>
										<th>Order Id</th>
										<th>Patient Category</th>
										<th>Date Of Collection</th>
										<th>Priority</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Sample Acknowledged</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="sampleAck" class="display" width="100%">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Gender</th>
										<th>Age</th>
										<th>Encounter Id</th>
										<th>Order Id</th>
										<th>Patient Category</th>
										<th>Acknowledged Date</th>
										<th>Priority</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
					<input type="hidden" name="orderId" id="orderId"/>
					<input type="hidden" name="generatedDate" id="generatedDate"/>
					<input type="hidden" name="bgcolor" id="bgcolor"/>
				</form>
			</div>
		</div>
	</body>