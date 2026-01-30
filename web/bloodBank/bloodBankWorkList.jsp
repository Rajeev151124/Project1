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
			});
			$('#search').live('click', function (event) {
				var flag = $("#searchForm").validationEngine('validate');
				if(flag){
					grid_bloodBankWLForOp();
					grid_bloodBankWLForIp();
				}else{
					return false;
				}
			});
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				var stamp = new Date();
				var currentDate = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
				document.getElementById("fromDate").value = currentDate;
				document.getElementById("toDate").value = currentDate;
				grid_bloodBankWLForOp();
				grid_bloodBankWLForIp();
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
			function refresh(){
				//grid_bloodBankWLForOp();
				//grid_bloodBankWLForIp();
				var flag = $("#searchForm").validationEngine('validate');
				if(flag){
					grid_bloodBankWLForOp();
					grid_bloodBankWLForIp();
				}
				
			}
			/*$('#bloodBankWL tbody tr').live('click', function (event) {
				$('#fromDate').removeClass('validate[required,custom[custdate],past[now]]');
				$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]]');		
				var data = bbwlTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				/*if (null != data) {  // null if we clicked on title row
					//document.getElementById("predonorId").value	=	aData[0];
					var url='bloodBankWorkListAction.do?dispatch=crossMatch&patientId='+data[0]+'&episodeId='+data[1]+'&serviceRenderedId='+data[17];
					var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
				}
			});*/
			function grid_bloodBankWLForOp(){
			
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var bbwlTable2 = $("#bloodBankWLForOp").dataTable();
				bbwlTable2.fnDestroy();
				bbwlTablee		=	$("#bloodBankWLForOp").dataTable( {
													"bServerSide": true,
													"sAjaxSource": "bloodBankWorkListAction.do?dispatch=searchBloodBankWLForOp&fromDate="+fromDate+"&toDate="+toDate+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aaSorting": [[ 14, "desc" ]],
													"aoColumns": [	
																	{ "sName": "patient_Id"},
																	{ "sName": "epiosde_Id"},
																	{ "sName": "patient_name"},
																	{ "sName": "Age"},
																	{ "sName": "gender"},
																	{ "sName": "doctor_name"},
																	{ "sName": "speciality"},
																	{ "sName": "blood_Group"},
																	{ "sName": "blood_components"},
																	{ "sName": "quantity"},
																	{ "sName": "pending_quantity"},
																	{ "sName": "confirmed_quantity"},
																	{ "sName": "Required_Date"},
																	{ "sName": "Required_time"},
																	{ "sName": "serv_rendered_id"},
																	{ "sName": "cross_match_id_count"},
																 ],
													"fnDrawCallback": function() {
																$('#bloodBankWLForOp tr').on('mouseenter', function (e) {
																	var data = "";
																	if ( typeof bbwlTablee != 'undefined' ) {
																		data = bbwlTablee.fnGetData(this);
																		if(data!=null){
																			if(parseInt(data[15])>0){
																				$('#bloodBankMenu').enableContextMenuItems('#crossMatch');
																				$('#bloodBankMenu').enableContextMenuItems('#issue');	
																			}else{
																				$('#bloodBankMenu').enableContextMenuItems('#crossMatch');	
																				$('#bloodBankMenu').disableContextMenuItems('#issue');
																			}
																			if(parseInt(data[9]) == parseInt(data[11])){
																				$('#bloodBankMenu').disableContextMenuItems('#crossMatch');	
																				$('#bloodBankMenu').disableContextMenuItems('#issue');	
																			}
																			$(this).contextMenu({
																				menu: 'bloodBankMenu',
																				data:data															
																			},
																			function (action, el, pos, data) {
																				if(action == "crossMatch"){
																					var url='bloodBankWorkListAction.do?dispatch=crossMatch&patientId='+data[0]+'&episodeId='+data[1]+'&serviceRenderedId='+data[14];
																					var targetWin = window.open(url, '123', 'scrollbars=yes,;dialogWidth:1300; dialogHeight:650;');
																				}else if(action == "issue"){
																					var url='bloodBankWorkListAction.do?dispatch=issue&patientId='+data[0]+'&episodeId='+data[1]+'&serviceRenderedId='+data[14];
																					var targetWin = window.open(url, '321', 'scrollbars=yes,;dialogWidth:1300; dialogHeight:650;');
																				}
																			}); 
																	
																		}
																	}
																});
																$('#bloodBankMenu tr').on('mouseout', function (e) {
																	$(".contextMenu").hide();
																});
													}
								} );
			}
			
			function grid_bloodBankWLForIp(){
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var bbwlTable1 = $("#bloodBankWLForIp").dataTable();
				bbwlTable1.fnDestroy();
				bbwlTable		=	$("#bloodBankWLForIp").dataTable( {
													"bServerSide": true,
													"sAjaxSource": "bloodBankWorkListAction.do?dispatch=searchBloodBankWLForIp&fromDate="+fromDate+"&toDate="+toDate+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aaSorting": [[ 17, "desc" ]],
													"aoColumns": [	
																	{ "sName": "patient_Id"},
																	{ "sName": "epiosde_Id"},
																	{ "sName": "patient_name"},
																	{ "sName": "Age"},
																	{ "sName": "gender"},
																	{ "sName": "doctor_name"},
																	{ "sName": "speciality"},
																	{ "sName": "floor"},
																	{ "sName": "ratetype"},
																	{ "sName": "nursing station"},
																	{ "sName": "blood_Group"},
																	{ "sName": "blood_components"},
																	{ "sName": "quantity"},
																	{ "sName": "pending_quantity"},
																	{ "sName": "confirmed_quantity"},
																	{ "sName": "Required_Date"},
																	{ "sName": "Required_time"},
																	{ "sName": "serv_rendered_id"},
																	{ "sName": "cross_match_id_count"},
																 ],
													"fnDrawCallback": function() {
																$('#bloodBankWLForIp tr').on('mouseenter', function (e) {
																	var data = "";
																	if ( typeof bbwlTable != 'undefined' ) {
																		data = bbwlTable.fnGetData(this);
																		if(data!=null){
																			if(parseInt(data[18])>0){
																				$('#bloodBankMenu').enableContextMenuItems('#crossMatch');
																				$('#bloodBankMenu').enableContextMenuItems('#issue');	
																			}else{
																				$('#bloodBankMenu').enableContextMenuItems('#crossMatch');
																				$('#bloodBankMenu').disableContextMenuItems('#issue');
																			}
																			if(parseInt(data[12]) == parseInt(data[14])){
																				$('#bloodBankMenu').disableContextMenuItems('#crossMatch');	
																				$('#bloodBankMenu').disableContextMenuItems('#issue');	
																			}
																			$(this).contextMenu({
																				menu: 'bloodBankMenu',
																				data:data															
																			},
																			function (action, el, pos, data) {
																				if(action == "crossMatch"){
																					var url='bloodBankWorkListAction.do?dispatch=crossMatch&patientId='+data[0]+'&episodeId='+data[1]+'&serviceRenderedId='+data[17];
																					var targetWin = window.open(url,'456','scrollbars=yes,width=1100,height=650;');
																				}else if(action == "issue"){
																					var url='bloodBankWorkListAction.do?dispatch=issue&patientId='+data[0]+'&episodeId='+data[1]+'&serviceRenderedId='+data[17];
																					var targetWin = window.open(url,'789','scrollbars=yes,width=1300,height=650;');
																				}
																			}); 
																	
																		}
																	}
																});
																$('#bloodBankMenu tr').on('mouseout', function (e) {
																	$(".contextMenu").hide();
																});
													}
								} );
			}
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Blood Bank Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="bloodBankWorkListAction.do" method="post">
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
						</div>
						<div id="demo_jui">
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
							<table id="bloodBankWLForOp" class="display" width="100%">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Encounter Id</th>
										<th>Patient Name</th>
										<th>Age</th>
										<th>Gender </th>
										<th>Doctor Name</th>
										<th>Speciality</th>
										<th>Blood Group & Rh Type</th>
										<th>Blood Components</th>
										<th>Quantity</th>
										<th>Pending Qty</th>
										<th>Confirmed Qty</th>
										<th>Required Date</th>
										<th>Required Time</th>
										<th>Service Rendered Id</th>
										<th>Cross Match Id</th>
									</tr>
								</thead>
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
							<table id="bloodBankWLForIp" class="display" width="100%">
								<thead>
									<tr>
										<th>Patient Id</th>
										<th>Encounter Id</th>
										<th>Patient Name</th>
										<th>Age</th>
										<th>Gender </th>
										<th>Doctor Name</th>
										<th>Speciality</th>
										<th>Floor</th>
										<th>Room</th>
										<th>Nursing Station</th>
										<th>Blood Group & Rh Type</th>
										<th>Blood Components</th>
										<th>Quantity</th>
										<th>Pending Qty</th>
										<th>Confirmed Qty</th>
										<th>Required Date</th>
										<th>Required Time</th>
										<th>Service Rendered Id</th>
										<th>Cross Match Id</th>
									</tr>
								</thead>
							</table>
							
						</div>
					</div>

					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
					
				</form>
			</div>
		</div>
		<ul id="bloodBankMenu" class="contextMenu">
			<li><a href="#crossMatch">Cross Match</a></li>
			<li><a href="#issue">Issue</a></li>
		</ul>
	</body>