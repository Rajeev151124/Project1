<%@ page import="java.util.Date"%>
	<head>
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

			function gridRefreshOpd() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTableOpd		=	$("#patient").dataTable( {
											"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
												if (aData[9] == "0") {
													$('td', nRow).css("color", "#000");
												}else{
													$('td', nRow).css("background-color", "#FFA500");
												}                   
											},
											"bServerSide": true,
											"sAjaxSource": "RtserviceWork.do?dispatch=searchRadiotheraphyhOpd&fromDate="+fromDate+"&toDate="+toDate+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"fnDrawCallback": function() {
																$('#patient tr').on('mouseenter', function (e) {
																	var data = "";
																	if ( typeof oTableOpd != 'undefined' ) {
																		data = oTableOpd.fnGetData(this);
																		if(data!=null){
																			$(this).contextMenu({
																				menu: 'myMenu',
																				data:data															
																			},
																			function (action, el, pos, data) {
																				if(action == "recordService"){
																					var url='fractionDetailsAction.do?dispatch=getFractionDetails&episodeId='+data[5]+'&serviceRenderId='+data[13]+'&confirmquantity='+data[10]+'&pendinQuantity='+data[9]+'&radiotheraphyId='+data[6];
																					var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:800; dialogHeight:550;');
																					}else if(action == "cancelService"){
																						var url='fractionDetailsAction.do?dispatch=getCancelFractionDetails&episodeId='+data[5]+'&serviceRenderId='+data[13]+'&radiotheraphyId='+data[6];
																						
																					//	var url='fractionDetailsAction.do?dispatch=getCancelFractionDetails&episodeId='+data[5]+'&serviceRenderId='+data[14]+'&radiotheraphyId='+data[6];
																						var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:800; dialogHeight:650;');
																				}else if(action == "postPoneService"){
																					var url='fractionDetailsAction.do?dispatch=getPostPoneFractionDeatils&episodeId='+data[5]+'&serviceRenderId='+data[13]+'&radiotheraphyId='+data[6];
																					var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:800; dialogHeight:650;');
																			}
																			}); 
																	
																		}
																	}
																});
																$('#myMenu tr').on('mouseout', function (e) {
																	$(".contextMenu").hide();
																});
													}
								} );

			}
			
				
			
			function gridRefreshCancel() {
				
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#cancelPatient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#cancelPatient").dataTable( {
													"bServerSide": true,
													"sAjaxSource": "RtserviceWork.do?dispatch=searchRadiotheraphyhForCancelPatient&fromDate="+fromDate+"&toDate="+toDate+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true
								} );
					
			}
		
			$('#search').live('click', function (event) {
				gridRefreshOpd();
				gridRefreshCancel();
			});
			/* Ajax Data grid*/
			var oTableOpd;
			var oTable;
			var sampleTable;
			$(document).ready(function () {
				$("#radiotheraphySearchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				gridRefreshOpd();
				gridRefreshCancel();
			});
			$(document).ready(function () {
				<%		if(request.getAttribute("status") != null) {
					String status 	=	(String) request.getAttribute("status"); 
					%>
					//alert("Status"+status);
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'Radiotheraphy', 
			            message:  '<%=status%>', 
			            timeout:   2000 
			        });
		<%		}	%>	
				});
			function refresh(){
				gridRefreshOpd();
				gridRefreshCancel();
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Radiotherapy Service WL</h3>
				</div>
				<form id="radiotheraphySearchForm" name="radiotheraphySearchForm" action="RtserviceWork.do" method="post">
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
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Radiotherapy Service WL</legend>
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
										<th width="45%">Service Name</th>
										<th>Encounter Id</th>
										<th>Radiotheraphy Id</th>
										<th>Order Id</th>									
										<th>No of Fraction</th>
										<th>Pending Fraction</th>
										<th>Fraction Done</th>
										<th>Date</th>
										<th>Prescribed By</th>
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
												<legend>Cancelled Radiotherapy Services</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="cancelPatient" class="display" width="100%">
								<thead>
									<tr>
										<th>S No</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Gender</th>
										<th width="45%">Service Name</th>
										<th>Encounter Id</th>
										<th>Radiotheraphy Id</th>
										<th>Order Id</th>									
										<th>No of Fractions</th>
										<th>Pending Fractions</th>
										<th>Fractions Done</th>
										<th>Cancelled Reason</th>
										<th>Date</th>
										<th>Prescribed By</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						
							
						</div>
					</div>
					<input type="hidden" name="radiotheraphyId" id="radiotheraphyId"/>					
					<input type="hidden" name="pendinQuantity" id="pendinQuantity"/>
					<input type="hidden" name="confirmquantity" id="confirmquantity"/>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
					<input type="hidden" name="serviceRenderId" id="serviceRenderId"/>
					<input type="hidden" name="orderId" id="orderId"/>
					<input type="hidden" name="generatedDate" id="generatedDate"/>
					<input type="hidden" name="bgcolor" id="bgcolor"/>
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
			<li ><a href="#recordService">Record Service</a></li>
			<li ><a href="#cancelService">Cancel RT Service</a></li>
<!-- 		<li ><a href="#postPoneService">Postpone RT Service</a></li>	-->		 
		</ul>
	</body>