<%@ page import="java.util.Date"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<% Utility util = Utility.getInstance();%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>

<html>
<head>
<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>

	<head>
		<script type="text/javascript">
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
			//gridRefreshOpd();
			//gridRefreshIpd();
			//gridRefreshCancelOpd();
			//gridRefreshCancelIpd();
		});
			
			
		function gridRefreshOpd() {
			var fromDate=	document.getElementById("fromDate").value;
			var toDate	=	document.getElementById("toDate").value;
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
											"sAjaxSource": "cardiologyWorkListAction.do?dispatch=searchOpd&fromDate="+fromDate+"&toDate="+toDate+"",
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
															{ "sName": "Status"},
															{	"aTargets": [0],
																"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
																	if(oData[12]=="Pending" || oData[12]=="Arrived" || oData[12]=="Check Out" ){
																		
																		console.log("IROW-123------"+iRow);
																		var b = $('<button id="resultBtn'+iRow+'" disabled style="margin:0;height:25px;font-size:8pt;">Result</button>');
																	//	$('#resultBtn'+iRow+'').attr("disabled","disabled");
																	}else{
																		var b = $('<button style="margin:0;height:25px;font-size:8pt;">Result</button>');
																	}
																	
																	b.button();
																	b.on('click',function(){
																		var url='cardiologyWorkListAction.do?dispatch=displayOpdResultTemplate&serviceRenderedId='+oData[1]+'&patientId='+oData[2]+'&patientName='+oData[3]+'&age='+oData[4]+'&gender='+oData[5]+'&episodeId='+oData[6]+'&serviceId='+oData[8]+'&serviceName='+oData[9];
																		var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
																		return false;
																	});
																	$(nTd).empty();
																	$(nTd).prepend(b);
																},
																"bSortable": false
															},
															
														 ],
														 	"fnDrawCallback": function() {
																$('#patient tr').on('mouseenter', function (e) {
																	var data = "";
																	if ( typeof oTable != 'undefined' ) {
																		data = oTable.fnGetData(this);
																		if(data!=null){
																			if(data[12]=="Pending"){
																				//$('#myMenu').disableContextMenuItems('#pending');
																				$('#myMenu').enableContextMenuItems('#cancelService,#arrived,#procedureStart,#procedureend,#checkOut');	
																			}else if(data[12]=="Arrived"){
																				$('#myMenu').disableContextMenuItems('#arrived,#procedureend,#checkOut');
																				$('#myMenu').enableContextMenuItems('#cancelService,#procedureStart');
																			}else if(data[12]=="Procedure Started"){
																				$('#myMenu').disableContextMenuItems('#arrived,#procedureStart,#checkOut');
																				$('#myMenu').enableContextMenuItems('#cancelService,#procedureend');
																			}else if(data[12]=="Procedure Endes"){
																				$('#myMenu').disableContextMenuItems('#cancelService,#arrived,#procedureStart,#procedureend');
																				$('#myMenu').enableContextMenuItems('#checkOut');
																			}else if(data[12]=="Check Out"){
																				$('#myMenu').disableContextMenuItems('#cancelService,#arrived,#procedureStart,#procedureend,#checkOut');
																			}
																			$(this).contextMenu({
																				menu: 'myMenu',
																				data:data															
																			},
																			function (action, el, pos, data) {
																				if(action == "cancelService"){
																					var url='cardiologyWorkListAction.do?dispatch=getCancelCardiologyServices&episodeId='+data[6]+'&serviceRenderedId='+data[1];
																					var targetWin = window.open(url,'_bank','scrollbars=yes;dialogWidth:800; dialogHeight:650;');	
																					gridRefreshOpd();
																					gridRefreshCancelOpd();
																																														
																				}
																				if(action == "arrived"){
																					var jqxhr = $.post("cardiologyWorkListAction.do?dispatch=getUpdateStatus", {type: "data",serviceRenderedId:data[1],success: function (data){
																						//window.location.reload(true);
																					} })
																					.done(function(responseText) { 																					
																						if(responseText == "success") {																						
																							oTable.fnDraw();
																							
																						} 
																					})
																				}
																				if(action == "procedureStart"){
																				//	alert("epStId:"+test);
																			/*		var jqxhr = $.post("cardiologyWorkListAction.do?dispatch=UpdateEpisodeStatusTblForStatus", {type: "data",serviceRenderedId:data[1],success: function (data){
																						window.location.reload(true);
																					} })*/
																					var jqxhr = $.post("cardiologyWorkListAction.do?dispatch=UpdateEpisodeStatusTblForStatus", {type: "data",serviceRenderedId:data[1],cardioStatus:action,success: function (data){
																						//window.location.reload(true);
																					} })								
																					.done(function(responseText) { 
																						if(responseText == "success") {
																							oTable.fnDraw();
																						} 
																					})
																				}
																				if(action == "procedureend"){
																					//alert("epStId:"+test);
																				/*	var jqxhr = $.post("cardiologyWorkListAction.do?dispatch=UpdateEpisodeStatusTblForprocedureEnd", {type: "data",serviceRenderedId:data[1],success: function (data){
																						window.location.reload(true);
																					} })*/
																						var jqxhr = $.post("cardiologyWorkListAction.do?dispatch=UpdateEpisodeStatusTblForStatus", {type: "data",serviceRenderedId:data[1],cardioStatus:action,success: function (data){
																						//window.location.reload(true);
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
																				/*	var jqxhr = $.post("cardiologyWorkListAction.do?dispatch=UpdateEpisodeStatusTblForCheckOut", {type: "data",serviceRenderedId:data[1],success: function (data){
																						window.location.reload(true);
																					} })*/
																					var jqxhr = $.post("cardiologyWorkListAction.do?dispatch=UpdateEpisodeStatusTblForStatus", {type: "data",serviceRenderedId:data[1],cardioStatus:action,success: function (data){
																						//window.location.reload(true);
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
							
			oTable.fnSetColumnVis( 1, false, false );
			oTable.fnSetColumnVis( 8, false, false );
			//gridRefreshOpd();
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
									"sAjaxSource": "cardiologyWorkListAction.do?dispatch=searchIpd&fromDate="+fromDate+"&toDate="+toDate+"",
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
													{ "sName": "Status"},
													{	"aTargets": [0],
															"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
														//	var b = $('<button style="margin:0;height:25px;font-size:8pt;"  >Result</button>');
															if(oData[13]=="Pending" || oData[13]=="Arrived" || oData[13]=="Check Out"){
																	console.log("IROW-------"+iRow);
																	var b = $('<button id="resultBtn'+iRow+'" disabled style="margin:0;height:25px;font-size:8pt;">Result</button>');
																//	$('#resultBtn'+iRow+'').attr("disabled","disabled");
																}else{
																	var b = $('<button style="margin:0;height:25px;font-size:8pt;">Result</button>');
																}
															b.button();
															b.on('click',function(){
																var url='cardiologyWorkListAction.do?dispatch=displayIpdResultTemplate&serviceRenderedId='+oData[1]+'&patientId='+oData[2]+'&patientName='+oData[3]+'&age='+oData[4]+'&gender='+oData[5]+'&episodeId='+oData[6]+'&serviceId='+oData[7]+'&serviceName='+oData[8];
																var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
																return false;
															});
															$(nTd).empty();
															$(nTd).prepend(b);
															},
															"bSortable": false
													},

												 ],
												 "fnDrawCallback": function() {
																$('#ipdpatient tr').on('mouseenter', function (e) {
																	var data = "";
																	if ( typeof oTable2 != 'undefined' ) {
																		data = oTable2.fnGetData(this);
																		if(data!=null){
																			if(data[13]=="Pending"){
																			//	document.getElementById("nTd").disabled =true;
																				$('#myMenu').disableContextMenuItems('#pending');
																				$('#myMenu').enableContextMenuItems('#cancelService,#arrived,#procedureStart,#procedureend,#checkOut');	
																			}else if(data[13]=="Arrived"){
																				//document.getElementById("nTd").disabled =true;
																				$('#myMenu').disableContextMenuItems('#arrived,#procedureend,#checkOut');
																				$('#myMenu').enableContextMenuItems('#cancelService,#procedureStart');
																			}else if(data[13]=="Procedure Started"){
																				//document.getElementById("nTd").disabled=false;
																				$('#myMenu').disableContextMenuItems('#arrived,#procedureStart,#checkOut');
																				$('#myMenu').enableContextMenuItems('#cancelService,#procedureend');
																			}else if(data[13]=="Procedure Endes"){
																				//document.getElementById("nTd").disabled=false;
																				$('#myMenu').disableContextMenuItems('#cancelService,#arrived,#procedureStart,#procedureend');
																				$('#myMenu').enableContextMenuItems('#checkOut');
																			}else if(data[13]=="Check Out"){
																				//document.getElementById("nTd").disabled=false;
																				$('#myMenu').disableContextMenuItems('#cancelService,#arrived,#procedureStart,#procedureend,#checkOut');
																			}
																			$(this).contextMenu({
																				menu: 'myMenu',
																				data:data															
																			},
																			function (action, el, pos, data) {
																				if(action == "cancelService"){
																					var url='cardiologyWorkListAction.do?dispatch=getCancelCardiologyServices&episodeId='+data[6]+'&serviceRenderedId='+data[1];
																					var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:800; dialogHeight:650;');		
																					gridRefreshIpd();
																					gridRefreshCancelIpd();
																																													
																					}
																				if(action == "arrived"){
																					var jqxhr = $.post("cardiologyWorkListAction.do?dispatch=getUpdateStatus", {type: "data",serviceRenderedId:data[1],success: function (data){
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
																					var jqxhr = $.post("cardiologyWorkListAction.do?dispatch=UpdateEpisodeStatusTblForStatus", {type: "data",serviceRenderedId:data[1],cardioStatus:action,success: function (data){
																						//window.location.reload(true);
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
																			/*		var jqxhr = $.post("cardiologyWorkListAction.do?dispatch=UpdateEpisodeStatusTblForprocedureEnd", {type: "data",serviceRenderedId:data[1],cardioStatus:action,success: function (data){
																						//window.location.reload(true);
																					} })*/
																					var jqxhr = $.post("cardiologyWorkListAction.do?dispatch=UpdateEpisodeStatusTblForStatus", {type: "data",serviceRenderedId:data[1],cardioStatus:action,success: function (data){
																						//window.location.reload(true);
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
																				/*	var jqxhr = $.post("cardiologyWorkListAction.do?dispatch=UpdateEpisodeStatusTblForCheckOut", {type: "data",serviceRenderedId:data[1],success: function (data){
																						window.location.reload(true);
																					} })*/
																					var jqxhr = $.post("cardiologyWorkListAction.do?dispatch=UpdateEpisodeStatusTblForStatus", {type: "data",serviceRenderedId:data[1],cardioStatus:action,success: function (data){
																						//window.location.reload(true);
																					} }).done(function(responseText) { 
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

								
								
				oTable2.fnSetColumnVis( 1, false, false );
				oTable2.fnSetColumnVis( 7, false, false );
				//setTimeout(gridRefreshIpd, 240000); // schedule next refresh after 15sec
			}

			
			
			function gridRefreshCancelOpd() {
				
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#cancelPatient").dataTable();
				oTable1.fnDestroy();
				oTableCancel		=	$("#cancelPatient").dataTable( {
													"bServerSide": true,
													"sAjaxSource": "cardiologyWorkListAction.do?dispatch=searchCardiologyForCancelPatientOpd&fromDate="+fromDate+"&toDate="+toDate+"",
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
				oTableCancel.fnSetColumnVis( 1, false, false );
				oTableCancel.fnSetColumnVis( 8, false, false );
			
					
			}
			
	function gridRefreshCancelIpd() {
				
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#cancelIpdPatient").dataTable();
				oTable1.fnDestroy();
				oTableIpdCancel		=	$("#cancelIpdPatient").dataTable( {
													"bServerSide": true,
													"sAjaxSource": "cardiologyWorkListAction.do?dispatch=searchCardiologyForCancelPatientIpd&fromDate="+fromDate+"&toDate="+toDate+"",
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
			
		
			
			//$('#searchForm').live('click', function (event) {
			//	gridRefreshOpd();
			//	gridRefreshIpd();
			//	gridRefreshCancelOpd();
			//	gridRefreshCancelIpd();
			//});
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						gridRefreshOpd();
						gridRefreshIpd();
						gridRefreshCancelOpd();
						gridRefreshCancelIpd();
					}
				});
			});
			/* Ajax Data grid*/
			var oTable;
			var oTable2;
			var oTableCancel;
			var oTableIpdCancel;
			var test="";
			var test2="";

			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				gridRefreshOpd();
				gridRefreshIpd();
				gridRefreshCancelOpd();
				gridRefreshCancelIpd();

			});
			
			function refresh(){
				gridRefreshOpd();
				gridRefreshIpd();
				gridRefreshCancelOpd();
				gridRefreshCancelIpd();

			}
			
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Cardiology Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="cardiologyWorkListAction.do" method="post">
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
										<th width="1%" id="resultsOp">Results</th>
										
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
										<th >Results</th>

									</tr>
								</thead>
								<tbody> </tbody>
							</table><table width="100%">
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
												<legend>Cancelled Cardiology OPD Patients</legend>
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
												<legend>Cancelled Cardiology IPD Patients</legend>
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
					<input type="hidden" name="cardiologyId" id="cardiologyId"/>
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
			<li ><a href="#cancelService">Cancel Cardiology Service</a></li>
			<li ><a href="#arrived" id="arrived">Arrived</a></li>
			<li ><a href="#procedureStart" id="procedureStart">Procedure Start</a></li>
			<li ><a href="#procedureend" id="procedureend" >Procedure End</a></li>	
			<li><a href="#checkOut" id="checkOut">Check Out</a></li>		 
		</ul>
	</body>