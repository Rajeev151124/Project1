<%@ page import="java.util.Date"%>
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript">
		
		//var test="";
		window.moveTo(0,0); 
		window.resizeTo(screen.availWidth ,screen.availHeight); 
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
		function refresh(){
			gridRefreshOpd();
			gridRefreshIpd();
			gridRefreshCancelOpd();
			gridRefreshCancelIpd();
		
		}
		$('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				gridRefreshOpd();
				gridRefreshIpd();
				gridRefreshCancelOpd();
				gridRefreshCancelIpd();
            }
		});
		/* Ajax Data grid*/
			var oTable;
			var oTable2;
			var oTableCancel;
			var oTableIpdCancel;
			var test= "";
			//var test1= "";

		$(document).ready(function () {
				//var test= "";
				//var test1="";
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
                gridRefreshOpd();
				gridRefreshIpd();
				gridRefreshCancelOpd();
				gridRefreshCancelIpd();
				//logout added start here 
				$("#logout").click(function(){
					var st=confirm("Are you sure you want to log out");
					if(st){
						set2('logout');
					}else{
						return false;
					}
				});	
				//logout added end here			
			
			});
			
			function gridRefreshOpd() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				//var test = " ";
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable( {
											"fnDrawCallback": function() {
												// after table is redrawndo something here
												document.getElementById("patientId").value	=	"";
												document.getElementById("episodeId").value	=	"";
												document.getElementById("generatedDate").value	=	"";
														
											},
											"bServerSide": true,
											"sAjaxSource": "entWorkListAction.do?dispatch=searchOpd&fromDate="+fromDate+"&toDate="+toDate+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	{ "sName": "SNO" },
															{ "sName": "service_render_id" },
															{ "sName": "patient_Id" },
															{ "sName": "patient_name"},
															{ "sName": "age"},
															{ "sName": "gender"},
															{ "sName": "episode_Id" },
															{ "sName": "panel_Package" },
															{ "sName": "service_Id"},
															{ "sName": "service_Name"}, 
															{ "sName": "prescribed_by"},
															{ "sName": "date"},
															{"sName": "Status"}
													 ],
														"fnDrawCallback": function() {
																$('#patient tr').on('mouseenter', function (e) {
																	var data = "";
																	var epStId = "";
																	if ( typeof oTable != 'undefined' ) {
																		data = oTable.fnGetData(this);
																		if(data!=null){
																			if(data[12]=="Pending"){
																				//$('#myMenu').disableContextMenuItems('#pending');
																				$('#myMenu').disableContextMenuItems('#arrived,#procedureStart,#procedureend,#checkOut');
																				$('#myMenu').enableContextMenuItems('#cancelService,#arrived');		
																			}else if(data[12]=="Arrived"){
																				$('#myMenu').disableContextMenuItems('#arrived,#procedureend,#checkOut');
																				$('#myMenu').enableContextMenuItems('#cancelService,#procedureStart');
																			}else if(data[12]=="Procedure Started"){
																				$('#myMenu').disableContextMenuItems('#arrived,#procedureStart,#checkOut');
																				$('#myMenu').enableContextMenuItems('#cancelService,#procedureend');
																			}else if(data[12]=="Procedure Ends"){
																				$('#myMenu').disableContextMenuItems('#cancelService,#arrived,#procedureStart,#procedureend');
																				$('#myMenu').enableContextMenuItems('#checkOut');
																			}else if(data[12]=="Check Out"){
																				$('#myMenu').disableContextMenuItems('#cancelService,#arrived,#procedureStart,#procedureend,#checkOut');
																			}
																		//}
																	//};

																			$(this).contextMenu({
																				menu: 'myMenu',
																				data:data															
																			},
																			function (action, el, pos, data) {
																					if(action == "cancelService"){
																						var url='entWorkListAction.do?dispatch=getCancelENTServices&episodeId='+data[6]+'&serviceRenderedId='+data[1];
																						var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:800; dialogHeight:650;');	
																						gridRefreshOpd();
																						gridRefreshCancelOpd();
																																												
																					}
																					if(action == "arrived"){
																						var jqxhr = $.post("entWorkListAction.do?dispatch=getUpdateStatus", {type: "data",serviceRenderedId:data[1],success: function (data){
																					//		window.location.reload(true);
																						} })
																						.done(function(responseText) { 																					
																							if(responseText == "success") {
																								//getNurseList();
																								oTable.fnDraw();
																							} 
																						})
																					}
																					if(action == "procedureStart"){
																				//	alert("epStId:"+test);
																						var jqxhr = $.post("entWorkListAction.do?dispatch=UpdateEpisodeStatusTblForStatus", {type: "data",serviceRenderedId:data[1],success: function (data){
																						//	window.location.reload(true);
																						} })
																						.done(function(responseText) { 
																							if(responseText == "success") {
																								//getNurseList();
																								oTable.fnDraw();
																							} 
																						})
																					}
																					if(action == "procedureend"){
																						//alert("epStId:"+test);
																						var jqxhr = $.post("entWorkListAction.do?dispatch=UpdateEpisodeStatusTblForprocedureEnd", {type: "data",serviceRenderedId:data[1],success: function (data){
																						//	window.location.reload(true);
																						} })
																						.done(function(responseText) { 
																							if(responseText == "success") {
																								//getNurseList();
																								oTable.fnDraw();
																							} 
																						})
																					}
																					if(action == "checkOut"){
																						//alert("epStId:"+test);
																						var jqxhr = $.post("entWorkListAction.do?dispatch=UpdateEpisodeStatusTblForCheckOut", {type: "data",serviceRenderedId:data[1],success: function (data){
																						//	window.location.reload(true);
																						} })
																						.done(function(responseText) { 
																							if(responseText == "success") {
																								//getNurseList();
																								oTable.fnDraw();
																							} 
																						})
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
								
				oTable.fnSetColumnVis( 1, false , false );
				oTable.fnSetColumnVis( 8, false , false );
				//setTimeout(gridRefreshOpd, 240000);
			}
			
			function gridRefreshIpd() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#ipdpatient").dataTable();
				oTable1.fnDestroy();
				oTable2		=	$("#ipdpatient").dataTable( {
									"fnDrawCallback": function() {
												document.getElementById("patientId").value	=	"";
												document.getElementById("episodeId").value	=	"";
												document.getElementById("generatedDate").value	=	"";
												},
									"bServerSide": true,
									"sAjaxSource": "entWorkListAction.do?dispatch=searchIpd&fromDate="+fromDate+"&toDate="+toDate+"",
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aoColumns": [	{ "sName": "SNO" },
													{ "sName": "service_render_id" },
													{ "sName": "patient_Id" },
													{ "sName": "patient_name"},
													{ "sName": "age"},
													{ "sName": "gender"},
													{ "sName": "episode_Id"},
													{ "sName": "service_Id"},
													{ "sName": "service_Name"},
													{ "sName": "prescribed_by"},
													{ "sName": "date" },
													{ "sName": "floor_NS" },
													{ "sName": "room_Bed" },
													{ "sName": "Status" }
													
												
												 ],"fnDrawCallback": function() {
																$('#ipdpatient tr').on('mouseenter', function (e) {
																	var data = "";
																	if ( typeof oTable2 != 'undefined' ) {
																		data = oTable2.fnGetData(this);
																		if(data!=null){
																			if(data[13]=="Pending"){
																				//$('#myMenu').disableContextMenuItems('#pending');
																				$('#myMenu').disableContextMenuItems('#procedureStart,#procedureend,#checkOut');
																				$('#myMenu').enableContextMenuItems('#cancelService,#arrived');	
																			}else if(data[13]=="Arrived"){
																				$('#myMenu').disableContextMenuItems('#arrived,#procedureend,#checkOut');
																				$('#myMenu').enableContextMenuItems('#cancelService,#procedureStart');
																			}else if(data[13]=="Procedure Started"){
																				$('#myMenu').disableContextMenuItems('#arrived,#procedureStart,#checkOut');
																				$('#myMenu').enableContextMenuItems('#cancelService,#procedureend');
																			}else if(data[13]=="Procedure Ends"){
																				$('#myMenu').disableContextMenuItems('#cancelService,#arrived,#procedureStart,#procedureend');
																				$('#myMenu').enableContextMenuItems('#checkOut');
																			}else if(data[13]=="Check Out"){
																				$('#myMenu').disableContextMenuItems('#cancelService,#arrived,#procedureStart,#procedureend,#checkOut');
																			}
																		
																		$(this).contextMenu({
																			menu: 'myMenu',
																			data:data															
																		},
																		function (action, el, pos, data) {
																				if(action == "cancelService"){
																					var url='entWorkListAction.do?dispatch=getCancelENTServices&episodeId='+data[6]+'&serviceRenderedId='+data[1];
																					var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:800; dialogHeight:650;');		
																					gridRefreshIpd();
																					gridRefreshCancelIpd();
																																													
																					}
																				if(action == "arrived"){
																					var jqxhr = $.post("entWorkListAction.do?dispatch=getUpdateStatus", {type: "data",serviceRenderedId:data[1],success: function (data){
																					//	window.location.reload(true);
																					} })
																					.done(function(responseText) { 																					
																						if(responseText == "success") {
																							//getNurseList();
																							oTable2.fnDraw();
																						} 
																					})
																				}
																				if(action == "procedureStart"){
																				//	alert("procedureStart:"+test2);
																					var jqxhr = $.post("entWorkListAction.do?dispatch=UpdateEpisodeStatusTblForStatus", {type: "data",serviceRenderedId:data[1],success: function (data){
																					//	window.location.reload(true);
																					} })
																					.done(function(responseText) { 
																						if(responseText == "success") {
																							//getNurseList();
																							oTable2.fnDraw();
																						} 
																					})
																				}
																				if(action == "procedureend"){
																					//alert("procedureend:"+test2);
																					var jqxhr = $.post("entWorkListAction.do?dispatch=UpdateEpisodeStatusTblForprocedureEnd", {type: "data",serviceRenderedId:data[1],success: function (data){
																					//	window.location.reload(true);
																					} })
																					.done(function(responseText) { 
																						if(responseText == "success") {
																							//getNurseList();
																							oTable2.fnDraw();
																						} 
																					})
																				}
																				if(action == "checkOut"){
																				//	alert("checkOut:"+test2);
																					var jqxhr = $.post("entWorkListAction.do?dispatch=UpdateEpisodeStatusTblForCheckOut", {type: "data",serviceRenderedId:data[1],success: function (data){
																					//	window.location.reload(true);
																					} })
																					.done(function(responseText) { 
																						if(responseText == "success") {
																							//getNurseList();
																							oTable2.fnDraw();
																						} 
																					})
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
				
				oTable2.fnSetColumnVis( 1, false, false  );
				oTable2.fnSetColumnVis( 7, false, false  );
				//setTimeout(gridRefreshIpd, 240000); // schedule next refresh after 15sec
			}

		function gridRefreshCancelOpd() {				
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#cancelPatient").dataTable();
				oTable1.fnDestroy();
				oTableCancel		=	$("#cancelPatient").dataTable( {
													"bServerSide": true,
													"sAjaxSource": "entWorkListAction.do?dispatch=searchENTForCancelPatientOpd&fromDate="+fromDate+"&toDate="+toDate+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{ "sName": "SNO" },
															{ "sName": "service_render_id" },
															{ "sName": "patient_Id" },
															{ "sName": "patient_name"},
															{ "sName": "age"},
															{ "sName": "gender"},
															{ "sName": "episode_Id" },
															{ "sName": "panel_Package" },
															{ "sName": "service_Id"},
															{ "sName": "service_Name"}, 
															{ "sName": "prescribed_by"},
															{ "sName": " Date"},
															{ "sName": "Cancelled Reason"}	
													]
									
						} );
				oTableCancel.fnSetColumnVis( 1, false, false  );
				oTableCancel.fnSetColumnVis( 8, false, false  );		
					
			}
			
	function gridRefreshCancelIpd() {
				
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#cancelIpdPatient").dataTable();
				oTable1.fnDestroy();
				oTableIpdCancel		=	$("#cancelIpdPatient").dataTable( {
													"bServerSide": true,
													"sAjaxSource": "entWorkListAction.do?dispatch=searchENTForCancelPatientIpd&fromDate="+fromDate+"&toDate="+toDate+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{ "sName": "SNO" },
																	{ "sName": "service_render_id" },
																	{ "sName": "patient_Id" },
																	{ "sName": "patient_name"},
																	{ "sName": "age"},
																	{ "sName": "gender"},
																	{ "sName": "episode_Id"},
																	{ "sName": "service_Id"},
																	{ "sName": "service_Name"},
																	{ "sName": "prescribed_by"},
																	{ "sName": "date" },
																	{ "sName": "floor_NS" },
																	{ "sName": "room_Bed" },
																	{ "sName": "Cancelled Reason"}	
													]
									
						} );
				oTableIpdCancel.fnSetColumnVis( 1, false, false );
				oTableIpdCancel.fnSetColumnVis( 7, false, false );
			
					
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>ENT Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="entWorkListAction.do" method="post">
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
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th width="1%" >SNo</th>
										<th width="2%" >ServiceRenderedId</th>
										<th width="1%" >Patient Id</th>
										<th width="15%">Patient Name</th>
										<th width="22%">Age</th>
										<th width="1%" >Gender</th>
										<th width="1%" >Encounter Id</th>
										<th width="1%" >Panel/Package</th>
										<th width="2%" >Service Id</th>
										<th width="27%">Service Name</th>
										<th width="1%" >Prescribed By</th>
										<th width="1%" >Date</th>
										<th width="1%" >Status</th>
							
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
										<th>SNo</th>
										<th>ServiceRenderedId</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Encounter Id</th>
										<th>Service Id</th>
										<th>Service Name</th>
										<th>Prescribed By</th>
										<th>Date</th>
										<th>Floor /NS</th>
										<th>Room /Bed Name</th>
										<th>Status</th>
							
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
												<legend>Cancelled ENT OPD Patients</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="cancelPatient" class="display" width="100%">
								<thead>
									<tr>
										<th width="1%" >SNo</th>
										<th width="2%" >ServiceRenderedId</th>
										<th width="1%" >Patient Id</th>
										<th width="15%">Patient Name</th>
										<th width="22%">Age</th>
										<th width="1%" >Gender</th>
										<th width="1%" >Encounter Id</th>
										<th width="1%" >Panel/Package</th>
										<th width="2%" >Service Id</th>
										<th width="27%">Service Name</th>
										<th width="1%" >Prescribed By</th>
										<th width="1%" > Date</th>
										<th width="1%">Cancelled Reason</th>
								<!-- 		<th width="1%" >Results</th>-->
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
												<legend>Cancelled ENT IPD Patients</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="cancelIpdPatient" class="display" width="100%">
								<thead>
									<tr>
										<th>SNo</th>
										<th>ServiceRenderedId</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Encounter Id</th>
										<th>Service Id</th>
										<th>Service Name</th>
										<th>Prescribed By</th>
										<th>Date</th>
										<th>Floor /NS</th>
										<th>Room /Bed Name</th>
										<th >Cancelled Reason</th>
								<!-- 		<th>Results</th>-->
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						
							
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
					<input type="hidden" name="generatedDate" id="generatedDate"/>
					<input type="hidden" name="serviceRenderedId" id="serviceRenderedId"/>
					<input type="hidden" name="serviceId" id="serviceId"/>
					<input type="hidden" name="assignParamId" id="assignParamId"/>
					<input type="hidden" name="age" id="age"/>
					<input type="hidden" name="gender" id="gender"/>
					<input type="hidden" name="episodeStatusId" id="episodeStatusId"/>
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
			<li ><a href="#cancelService">Cancel ENT Service</a></li>
			<li ><a href="#arrived">Arrived</a></li>
			<li ><a href="#procedureStart">Procedure Start</a></li>
			<li ><a href="#procedureend">Procedure End</a></li>	
			<li><a href="#checkOut">Check Out</a></li>
		</ul>
	</body>