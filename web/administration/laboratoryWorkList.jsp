<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
	<head>
	<style>
                .tblFooters {
					FONT-WEIGHT: normal; BACKGROUND: #d3dce3; COLOR: #000000
				}
		        /* .nonPayable {
					color: #FFA500;
					background-color: Orange;
					font-weight: bold;
				} */
	</style>
	<script>
		<% SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy"); %>
	</script>
	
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
			
			$('#patient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTableOpd.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTableOpd.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  
					document.getElementById("patientId").value	=	aData[1];
					document.getElementById("episodeId").value	=	aData[5];
					document.getElementById("orderId").value	=	aData[6];
					document.getElementById("generatedDate").value	=	aData[9];
					document.searchForm.dispatch.value	=	'collectSample';
					$('#searchForm').trigger('submit');
				}
			});
			
			function gridRefreshOpd() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTableOpd		=	$("#patient").dataTable( {
											"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
												if (aData[12] == "1") {
													$('td', nRow).css("background-color", "#FFA500");
												}else{
													$('td', nRow).css("color", "#000");
												}  
											},
											"bServerSide": true,
											"sAjaxSource": "laboratoryWorkListAction.do?dispatch=searchOpd&fromDate="+fromDate+"&toDate="+toDate+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true
								} );
								oTableOpd.fnSetColumnVis( 10, false, false );	
			}
			
			//start ipd grid
			/*--row click event to capture row value which is invisible--*/
			$('#ipdpatient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) { 
					document.getElementById("patientId").value	=	aData[1];
					document.getElementById("episodeId").value	=	aData[5];
					document.getElementById("orderId").value	=	aData[6];
					document.getElementById("generatedDate").value	=	aData[9];
					document.searchForm.dispatch.value	=	'collectSample';
					$('#searchForm').trigger('submit');
				}
			});
			
			function gridRefreshIpd() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#ipdpatient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#ipdpatient").dataTable( {
													"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
														console.log("orderid-------"+aData[6]+"-----"+aData[9]);
														if (aData[12] == "1") {
															$('td', nRow).css("background-color", "#FFA500");
														}else{
															$('td', nRow).css("color", "#000");
														}  
													},
													"bServerSide": true,
													"sAjaxSource": "laboratoryWorkListAction.do?dispatch=searchIpdEmgDac&fromDate="+fromDate+"&toDate="+toDate+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true
								} );
				oTable.fnSetColumnVis( 10, false, false );	
				//setTimeout(gridRefreshIpd, 240000); // schedule next refresh after 15sec
			}
			
			$('#search').live('click', function (event) {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus){
				gridRefreshOpd();
				gridRefreshIpd();
				}
				//gridSampleCollected()
			});
			/* Ajax Data grid*/
			var oTableOpd;
			var oTable;
			var sampleTable;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status");   	%>					
					$('<div></div>').appendTo('body').html('<div><h5><%=status%></h5></div>').dialog({
							modal: true, title: 'Message', zIndex: 10000, autoOpen: true,
							width: '280px', resizable: false,
							buttons: {
								Ok: function () {
									$(this).dialog("close");
									window.close();
								}
							},
							close: function (event, ui) {
								$(this).remove();
								window.close();
							}
						});
		<%		}	%>	
				gridRefreshOpd();
				gridRefreshIpd();
				//gridSampleCollected()
			});
			
			function refresh(){
				gridRefreshOpd();
				gridRefreshIpd();
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Laboratory Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="laboratoryWorkListAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
								<% 	Date d= new Date();
								String currDate=sdf1.format(d);%>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker" value="<%=currDate%>"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker" value="<%=currDate%>"/></td>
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
												<legend>OPD Patients</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th>S No</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Gender</th>
										<th>Age</th>
										<th>Encounter Id</th>
										<th>Order Id</th>
										<th>Patient Category</th>
										<th>Prescribed By</th>
										<th>Date</th>
										<th>Priority</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td></td>
									</tr>
								</tbody>
							</table>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>IPD Patients</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="ipdpatient" class="display" width="100%">
								<thead>
									<tr>
										<th>S No</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Gender</th>
										<th>Age</th>
										<th>Encounter Id</th>
										<th>Order Id</th>
										<th>Patient Category</th>
										<th>Prescribed By</th>
										<th>Date</th>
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