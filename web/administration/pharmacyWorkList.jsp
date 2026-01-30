<%@ page import="java.util.Date"%>
	<head>
		<script type="text/javascript">
		
			$(function() {
				$('#fromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				//autorefresh
				//grid_refresh();
				//grid_refreshIPD();
				//grid_refreshEmg();
			});
			
			function grid_refresh() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				//$('#commentRow').hide();
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable( {
													"fnDrawCallback": function() {
														// after table is redrawndo something here
														document.getElementById("patientId").value	=	"";
														document.getElementById("episodeId").value	=	"";
														document.getElementById("processId").value	=	"";
													},
													"bServerSide": true,
													"sAjaxSource": "pharmacyWorkListAction.do?dispatch=search&fromDate="+fromDate+"&toDate="+toDate+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{ "sName": "SNO" },
																	{ "sName": "date" },
																	{ "sName": "patient_Id" },
																	{ "sName": "patient_name"},
																	{ "sName": "episode_Id"},
																	{ "sName": "prescribed_by"},
																	{ "sName": "indented_by"},
																	{ "sName": "orderId",bVisible:false },
																	{ "sName": "patientStatus",bVisible:false },
																	{ "sName": "remarks",bVisible:false },
																	{ "sName": "doctorId" , bVisible:false  }
																 ]
								} );
				//setTimeout(grid_refresh, 240000); // schedule next refresh after 15sec
			}
			
			/*--row click event to capture row value which is invisible--*/
			$('#patient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); 
				/*assign a value to display*/
				if ( aData!= null ) {
					if(aData[13]!="" && aData[13]=="1"){
                    	document.getElementById("billingType").value = "On Payment";
                    }else{
                    	document.getElementById("billingType").value = "Free of Cost";
                    }					
					document.getElementById("generatedDate").value		=	aData[1];
					document.getElementById("patientId").value			=	aData[2];
					document.getElementById("patientName").value		=	aData[3];
					document.getElementById("episodeId").value			=	aData[4];
					document.getElementById("prescribedBy").value		=	aData[5];
					document.getElementById("indentedBy").value			=	aData[6];
					document.getElementById("orderID").value			=	aData[8];
					document.getElementById("patientStatus").value		=	aData[9];
					document.getElementById("remarks").value			=	aData[10];
					document.getElementById("doctorId").value			=	aData[11];
					document.getElementById("materialGrpSPID").value	=	aData[12];
					document.getElementById("patientCategory").value	=	aData[7];
					document.searchForm.dispatch.value					=	'display';
					$('#searchForm').trigger('submit');
				}
			});
			
			$('#confirm').live('click', function (event) {
				document.searchForm.dispatch.value	=	'confirmdrugs';
				$('#searchForm').trigger('submit');
			});
			
			$('#search').live('click', function (event) {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus){
					grid_refresh();
					grid_refreshIPD();
					grid_refreshEmg();
				}
				
			});
			/* Ajax Data grid*/
			/* Ajax Data grid*/
			 function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			    $("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				grid_refresh();//OPD
				grid_refreshIPD();//IPD
				grid_refreshEmg();//Emg
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String status=(String)request.getAttribute("status");%>
					jQuery.blockUI( {
						theme:     true,
						title:    'Pharmacy Woklist',
						message:  '<%=status%>',
						timeout:   2000
					});
		<%		}	%>	
			});
			
			//IPD 
			
			function grid_refreshIPD() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;

				//$('#commentRow').hide();
				var ipdTable1 = $("#ipdPatient").dataTable();
				ipdTable1.fnDestroy();
				ipdTable		=	$("#ipdPatient").dataTable( {
													"fnDrawCallback": function() {
														// after table is redrawndo something here
														//$('#commentRow').hide();
														document.getElementById("patientId").value	=	"";
														document.getElementById("episodeId").value	=	"";
														document.getElementById("processId").value	=	"";
													},
													"bServerSide": true,
													"sAjaxSource": "pharmacyWorkListAction.do?dispatch=searchIPD&fromDate="+fromDate+"&toDate="+toDate+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	
																	{ "sName": "patient_Id"},
																	{ "sName": "patient_name"},
																	{ "sName": "episode_Id"},
																	{ "sName": "prescribed_by"},
																	{ "sName": "indented_by"},
																	{ "sName": "patient_category"},
																	{ "sName": "floor_NS"},
																	{ "sName": "room_Bed"},
																	{ "sName": "generated_datetime"},
																	{ "sName": "age",bVisible:false },
																	{ "sName": "orderId",bVisible:false }
													
																 ]
									} );
				//setTimeout(grid_refreshIPD, 240000); // schedule next refresh after 15sec
			}
			
			/*--row click event to capture row value which is invisible--*/
			$('#ipdPatient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(ipdTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = ipdTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData ) {  // null if we clicked on title row
				    if(aData[15]!="" && aData[15]=="1"){
                    	document.getElementById("billingType").value = "On Payment";
                    }else{
                    	document.getElementById("billingType").value = "Free of Cost";
                    }	
					document.getElementById("patientId").value			=	aData[1];
					document.getElementById("patientName").value		=	aData[2];
					document.getElementById("episodeId").value			=	aData[3];
					document.getElementById("indentedBy").value			=	aData[4];
					document.getElementById("prescribedBy").value		=	aData[5];
					
					document.getElementById("patientCategory").value	=	aData[6];
					document.getElementById("floorNS").value			=	aData[7];
					document.getElementById("roomBed").value			=	aData[8];
					document.getElementById("generatedDate").value		=	aData[9];
					document.getElementById("age").value				=	aData[10];
					document.getElementById("orderID").value			=	aData[11];
					
					document.searchForm.dispatch.value					=	'displayIPD';		
					$('#searchForm').trigger('submit');
				}
			});
			
			//Emergency Patients
			
			function grid_refreshEmg() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;

				var emgTable1 = $("#emgPatient").dataTable();
				emgTable1.fnDestroy();
				emgTable		=	$("#emgPatient").dataTable( {
													"fnDrawCallback": function() {
														// after table is redrawndo something here
														document.getElementById("patientId").value	=	"";
														document.getElementById("episodeId").value	=	"";
														document.getElementById("processId").value	=	"";
													},
													"bServerSide": true,
													"sAjaxSource": "pharmacyWorkListAction.do?dispatch=searchEmg&fromDate="+fromDate+"&toDate="+toDate+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	
																	{ "sName": "patient_Id"},
																	{ "sName": "patient_name"},
																	{ "sName": "episode_Id"},
																	{ "sName": "prescribed_by"},
																	{ "sName": "indented_by"},
																	{ "sName": "patient_category"},
																	{ "sName": "floor_NS"},
																	{ "sName": "room_Bed"},
																	{ "sName": "generated_datetime"},
																	{ "sName": "age",bVisible:false },
																	{ "sName": "orderId",bVisible:false }
																 ]
								} );
				//setTimeout(grid_refreshEmg, 240000); // schedule next refresh after 15sec
			}
			
			/*--row click event to capture row value which is invisible--*/
			$('#emgPatient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(emgTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = emgTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
				  if(aData[12]!="" && aData[12]=="1"){
                    	document.getElementById("billingType").value = "On Payment";
                    }else{
                    	document.getElementById("billingType").value = "Free of Cost";
                    }	
					document.getElementById("patientId").value			=	aData[1];
					document.getElementById("patientName").value		=	aData[2];
					document.getElementById("episodeId").value			=	aData[3];
					document.getElementById("prescribedBy").value		=	aData[4];
					document.getElementById("indentedBy").value			=	aData[5];
					document.getElementById("patientCategory").value	=	aData[6];
					document.getElementById("floorNS").value			=	aData[7];
					document.getElementById("roomBed").value			=	aData[8];
					document.getElementById("generatedDate").value		=	aData[9];
					document.getElementById("age").value				=	aData[10];
					document.getElementById("orderID").value			=	aData[11];
					document.searchForm.dispatch.value					=	'displayEmg';
					$('#searchForm').trigger('submit');
				}else{
					
				}
			});
			function refresh(){
				grid_refresh();//OPD
				grid_refreshIPD();//IPD
				grid_refreshEmg();//Emg
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Pharmacy Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="pharmacyWorkListAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
									<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
								</tr>
							</table>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>OPD Patients</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
						</div>
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th>S.No.</th>
										<th>Date</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Episode Id</th>
										<th>Prescribed By</th>
										<th>Indented By</th>
										<th style="display : none">Drug Id</th>
										<th>Patient Status</th>
										<th>Remarks</th>
										<th>Doctor Id</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<!--  IPD PharmacyWorkList -->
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
							<table id="ipdPatient" class="display" width="100%">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Episode Id</th>
										<th>Prescribed By</th>
										<th>Indented By</th>
										<th>Patient Category</th>
										<th>Floor/NS</th>
										<th>Room/Bed</th>
										<th>Date</th>
										<th>Age</th>
										<th>Order Id</th>
									</tr>
								</thead>
								<tbody>
								</tbody>
							</table>
							
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Emergency Patients</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="emgPatient" class="display" width="100%">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Episode Id</th>
										<th>Prescribed By</th>
										<th>Indented By</th>
										<th>Patient Category</th>
										<th>Floor/NS</th>
										<th>Room/Bed</th>
										<th>Date</th>
										<th>Age</th>
										<th>Order Id</th>
									</tr>
								</thead>
								<tbody>
								</tbody>
							</table>
						</div>
					</div>

					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
					<input type="hidden" name="processId" id="processId"/>
					<input type="hidden" name="orderID" id="orderID"/>
					<input type="hidden" name="patientName" id="patientName"/>
					<input type="hidden" name="clinicalRecordId" id="clinicalRecordId"/>
					<input type="hidden" name="drugName" id="drugName"/>
					<input type="hidden" name="drugId" id="drugId"/>
					<input type="hidden" name="prescribedBy" id="prescribedBy"/>
					<input type="hidden" name="age" id="age"/>
					<input type="hidden" name="quantity" id="quantity"/>
					<input type="hidden" name="floor" id="floor"/>
					<input type="hidden" name="nursingStation" id="nursingStation"/>
					<input type="hidden" name="room" id="room"/>
					<input type="hidden" name="bed" id="bed"/>
					<input type="hidden" name="time" id="time"/>
					<input type="hidden" name="date" id="date"/>
					<input type="hidden" name="reasonForChange" id="reasonForChange"/>
					<input type="hidden" name="serviceRenderedId" id="serviceRenderedId"/>
					<input type="hidden" name="generatedDate" id="generatedDate"/>
					<input type="hidden" name="indentedBy" id="indentedBy"/>
					<input type="hidden" name="patientCategory" id="patientCategory"/>
					<input type="hidden" name="floorNS" id="floorNS"/>
					<input type="hidden" name="roomBed" id="roomBed"/>
					<input type="hidden" name="changedQuantity" id="changedQuantity"/>
					<input type="hidden" name="patientStatus" id="patientStatus"/>
					<input type="hidden" name="remarks" id="remarks"/>
					<input type="hidden" name="doctorId" id="doctorId"/>
					<input type="hidden" name="materialGrpSPID" id="materialGrpSPID"/>
					<input type="hidden" name="billingType" id="billingType"/>
				</form>
			</div>
		</div>
	</body>