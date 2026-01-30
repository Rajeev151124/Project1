<%@page import="com.cgsl.neura.utility.Utility"%>
<%@page import="java.util.ArrayList"%>
<%@page import="java.util.Hashtable"%>
<% Utility util = Utility.getInstance();%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.NursingCategoryAssgnTbl" scope="page" />
<html>
<head>
<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
<script>
	
	//$('#search').live('click', function (event) {
	function redirectToEpisode(epdId,patId,tarTatId){
		document.getElementById('patientId').value=	patId;
		document.getElementById('episodeId').value=	epdId;
		document.getElementById('trTatId').value=	tarTatId;
		document.searchForm.dispatch.value	=	'transferERToIp';
		$('#searchForm').trigger('submit');
	}
	
	
	$(document).ready(function () {
	    
		<%
			UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterRoleTbl()!=null && user.getEmpDetailsTbl().getMasterRoleTbl().getRoleId().toString().equals("9")){%>
				document.getElementById("labelText").innerHTML	=	"ICU Worklist";
				document.getElementById("worklistLabelText").innerHTML	=	"ICU Worklist";
		<%	}	%>
		
		//alert("Hi");
		getNurseList();
		grid_refresh();
		//
	});
	
	
	//});	
	function getNurseList() {
		var patientsTable1 = $("#nurseList").dataTable();
		patientsTable1.fnDestroy();
		patientsTable		=	$("#nurseList").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "recentList.do?dispatch=recentList",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	{ "sName": "id",bVisible:false },
															{ "sName": "patientId" },
															{ "sName": "patName"},
															{ "sName": "age",bSortable:false},
															{ "sName": "gender"},
															{ "sName": "episodeId"},
															{ "sName": "speciality"},
															{ "sName": "docName"},
															{ "sName": "admissionDate",bSortable:false},
															{ "sName": "bed"},
															{ "sName": "room"},
															{ "sName": "qStatus"},
															{ "sName": "episodeType",bVisible:false},
															{ "sName": "otStaus",bVisible:false},
															{ "sName": "bedId",bVisible:false}
															
														 ],
											"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
													if (aData[13] == "") {
														$('td', nRow).css("color", "#000");
													}else{
														$('td', nRow).css("background-color", "#FFA500");
													}
													if (aData[15] == "") {
														$('td', nRow).css("color", "#000");
													}else{
														$('td', nRow).css("background-color", "#BA55D3");
													}  
													if(aData[1]!="" && aData[5]!="" && aData[15]==""){
															$('td:eq(0)', nRow).html('<a href="#ClinicalRecord">' + aData[1] + '</a>'),
															$('td:eq(0)', nRow).addClass('clickable').click(function() {
																if(aData[11]=="Arrived and Occupied" ||aData[11]=="Prepare Discharge Advices" ||aData[11]=="Discharge" || aData[11]=="Secondary Triage"){
																	var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+aData[1]+'&episodeId='+aData[5]+'&criteria=ipwl';
																	var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
																}else if(aData[12]=="emg"){
																	/*jQuery.blockUI({ 
																		theme:     true, 
																		title:    'Nursing WorkList', 
																		message:  'Patient secondaryTriage not done..Cannot access Patient Chart', 
																		timeout:   3000 
																	});*/
																	var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+aData[1]+'&episodeId='+aData[5]+'&criteria=ipwl';
																	var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
																}else{
																	jQuery.blockUI({ 
																		theme:     true, 
																		title:    'Nursing WorkList', 
																		message:  'Patient does not arrived..Cannot access Patient Chart', 
																		timeout:   3000 
																	});
																}
															});
														}
													
											},
											"fnDrawCallback": function() {
												$('#nurseList tr').on('mouseenter', function (e) {
													var data = "";
													if ( typeof patientsTable != 'undefined' ) {
														data=patientsTable.fnGetData(this);
														if(data!=null){
															if(data[12]!="emg"){
																if(data[11]=="Arrived and Occupied"){
																	$('#myMenu').disableContextMenuItems('#occupiedNArrived');
																	$('#myMenu').enableContextMenuItems('#prepareDischargeAdv,#discharge');	
																}else if(data[11]=="Prepare Discharge Advices"){
																	$('#myMenu').disableContextMenuItems('#occupiedNArrived,#prepareDischargeAdv');
																	$('#myMenu').enableContextMenuItems('#discharge');	
																}else if(data[11]=="Discharge"){
																	$('#myMenu').disableContextMenuItems('#discharge,#occupiedNArrived,#prepareDischargeAdv');
																}else{
																	$('#myMenu').enableContextMenuItems('#occupiedNArrived,#prepareDischargeAdv,#discharge');	
																}
															}else{
																if(data[11]=="Secondary Triage"){
																	$('#emgMenu').enableContextMenuItems('#erCheckOut');
																}else{
																	$('#emgMenu').disableContextMenuItems('#erCheckOut');
																}
															}
														}
													}
													if(data!=null && data[12]!="emg"){
														$(this).contextMenu({
															menu: 'myMenu',
															data:data															
														},
														function (action, el, pos, data) {
															if(action == "occupiedNArrived"){
																var jqxhr = $.post("createNursingNotes.do?dispatch=updateTurnAroundStatus", {type: "data", id:data[0],value:action,episodeId:data[5],bedId:data[14],success: function (data){} })
																	.done(function(responseText) { 
																		if(responseText == "success") {
																			//getNurseList();
																			patientsTable.fnDraw();
																		} 
																	})
															}else if(action == "prepareDischargeAdv"){
																var jqxhr = $.post("createNursingNotes.do?dispatch=updateTurnAroundStatus", {type: "data", id:data[0],value:action,episodeId:data[5],success: function (data){} })
																	.done(function(responseText) { 
																		if(responseText == "success") {
																			//getNurseList();
																			patientsTable.fnDraw();
																		} 
																	})
															}else{
																var jqxhr = $.post("createNursingNotes.do?dispatch=checkDischageCheckListStatus", {type: "data", id:data[1],episodeId:data[5],success: function (data){} })
																.done(function(responseText) { 
																	if(responseText == "success") {
																		var jqxhr = $.post("createNursingNotes.do?dispatch=updateTurnAroundStatus", {type: "data", id:data[0],value:action,episodeId:data[5],success: function (data){} })
																		.done(function(responseText) { 
																			if(responseText == "success") {
																				//getNurseList();
																				patientsTable.fnDraw();
																			} 
																		})
																	}else{
																		$(function() {
																			$( "#discharge" ).dialog({
																				modal: true,
																				buttons: {
																					Ok: function() {
																					$( this ).dialog( "close" );
																					}
																				}
																			});
																		});
																	}
																})
															}
														}); 
													}else{
														$(this).contextMenu({
															menu: 'emgMenu',
															data:data															
														},
														function (action, el, pos, data) {
															if(action == "secondaryTriage"){
																var url='doctorWorkListAction.do?dispatch=secondaryTriage&patientId='+data[1]+'&episodeId='+data[5]+'&criteria=ipwl';
																var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
															}else if(action == "erCheckOut"){
																var jqxhr = $.post("doctorWorkListAction.do?dispatch=checkPatientChartStatus", {type: "data", id:data[1],value:data[5],success: function (data){} })
																.done(function(responseText) { 
																	if(responseText == "success") {
																		var url='doctorWorkListAction.do?dispatch=erCheckOut&patientId='+data[1]+'&episodeId='+data[5]+'&criteria=ipwl';
																		var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
																	}else{
																		$(function() {
																				$( "#erCheckout" ).dialog({
																					resizable: false,
																					height:140,
																					modal: true,
																					buttons: {
																						"No": function() {
																							$( this ).dialog( "close" );
																						},
																						"Yes": function() {
																							$( this ).dialog( "close" );
																							var url='doctorWorkListAction.do?dispatch=erCheckOut&patientId='+data[1]+'&episodeId='+data[5]+'&criteria=ipwl';
																							var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
																						}
																					}
																				});
																			});
																	}
																})
																
															}else{
																var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+data[1]+'&episodeId='+data[5]+'&criteria=ipwl';
																var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
																/*var jqxhr = $.post("doctorWorkListAction.do?dispatch=checkSndryTriageStatus", {type: "data", id:data[1],value:data[5],success: function (data){} })
																.done(function(responseText) { 
																	if(responseText == "success") {
																		var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+data[1]+'&episodeId='+data[5];
																		var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
																	}else{
																		$(function() {
																			$( "#secondaryTriage" ).dialog({
																				modal: true,
																				buttons: {
																					Ok: function() {
																					$( this ).dialog( "close" );
																					}
																				}
																			});
																		});
																	}
																})*/
																
															}
														}); 
													
													}
													
												});
												$('#nurseList tr').on('mouseout', function (e) {
													$(".contextMenu").hide();
												});	
											}
											
						} );
						$('#nurseList tr').live('mouseover', function () {
							var data = "";
							if ( typeof patientsTable != 'undefined' ) {
								data = patientsTable.fnGetData(this);
								if(data!=null){
									var sTitle;
									sTitle= data[13];
									this.setAttribute( 'title', sTitle );
								}	
							}
						} );
						patientsTable.$('tr').tooltip( {
							"delay": 0,
							"track": true,
							"fade": 250
						} );
						//setTimeout(getNurseList, 240000); // schedule next refresh after 15sec
						
	}
	
	function resetServiceValues(){
		document.getElementById("patientID").value='';
		document.getElementById("patientID").readOnly=false;
	}
	
	
	$(function() {
		
		$( "#dialog-form" ).dialog({
			autoOpen: false,
			height: 180,
			width: 350,
			modal: true,
			buttons: {
				Cancel: function() {
					$( this ).dialog( "close" );
				},
				"Reassign": function() {
					console.log($("#ccName").val());
					var docId=$("#ccName").val();
					var tat	=$("#tatId").val()
					var jqxhr = $.post("praWorkListAction.do?dispatch=reassignPractionar", {type: "data", id:tat,value:docId,success: function (data){} })
								.done(function(responseText) {
									console.log("hi-----");		
									if(responseText == "success") {
										//$( this ).dialog( "close" );
										
										grid_refresh();
										
									} 
								})
					$(this).dialog("close");
				}
			},
			close: function() {
				$(this).dialog("close");
			}
		});
	});
	
	function reassignPract(tatId,deptId,empId){
		console.log("deptid----"+deptId+"---empId----"+empId);
		$('#dialog-form').empty();
		var hElement = document.createElement("h3");
			hElement.innerHTML ="Doctor Reassignment";
		var divTag1 = document.createElement("div");
			divTag1.className = 'formContainer';
		var ccLabel = document.createElement("div");
			ccLabel.className = 'label';
			ccLabel.innerHTML = "Doctor Name";
		var divTag2 = document.createElement("div");
			divTag2.className = 'formContainer';
		var ccElement = document.createElement("select");
			ccElement.setAttribute("name", "ccName");
			ccElement.setAttribute("id", "ccName");
			ccElement.setAttribute("onfocus","getDoctorListByDept(this.id,'"+deptId+"','"+empId+"')");
			ccElement.setAttribute("onchange","getDoctorAvailCheck(this.value)");
		var ccHidElement = document.createElement("input");
			ccHidElement.setAttribute("type", "hidden");
			ccHidElement.setAttribute("name", "tatId");
			ccHidElement.setAttribute("id", "tatId");
			ccHidElement.setAttribute("value", tatId);	
		var ccOption = document.createElement("option");
			ccOption.setAttribute("value", "");
			//ccElement.setAttribute("id", "ccName");
		ccElement.appendChild(ccOption);	
		var formEl = document.createElement("form");
			formEl.setAttribute("name","saveForm");
			formEl.setAttribute("id","saveForm");
			formEl.setAttribute("method","POST");
		ccLabel.appendChild(ccElement);
		ccLabel.appendChild(ccHidElement);
		divTag1.appendChild(ccLabel);
		formEl.appendChild(divTag1);
		formEl.appendChild(divTag2);
		$('#dialog-form').append(formEl);
		//$("select[name='ccName'] option[value='"+empId+"']").attr("disabled", true);
		$( "#dialog-form" ).dialog( "open" );
	 }
	function getDoctorAvailCheck(empId){
		/*var jqxhr = $.post("ajaxAction.do?dispatch=doctorStatuswithdate&empId="+empId,{type: "data",success: function (data) {	}	})
		.done(function(responseText) { 
			if(responseText=="A"){
				jQuery.blockUI({ 
					theme:     true, 
					title:    'Doctor availability', 
					message:  "Doctor is on Leave", 
					timeout:   3000 
				});
				document.getElementById("ccName").value	=	"";
			}
		})*/
	}
	
	function grid_refresh() {
		 var oTable1 = $("#patient").dataTable();
		oTable1.fnDestroy();
		oTable		=	$("#patient").dataTable( {
							"bServerSide": true,
							"sAjaxSource": "recentList.do?dispatch=recentPaSearch",
							"bProcessing": true,
							"sPaginationType": "full_numbers",
							"bJQueryUI": true,
							"aoColumns": [	{  "sName": "Id",bVisible:false },
											{  "sName": "patientQ"},
											{ "sName": "patId"},
											{ "sName": "pat_name"},
											{ "sName": "episodeId"},
											{ "sName": "speciality"},
											{ "sName": "doctor"},
											{ "sName": "Action"},
											{ "sName": "staus"},
											{ "sName": "episode_status"},
											{ "sName": "appointment_time"},
											{ "sName": "episode_genTime"},
											{
												"aTargets": [0],
												"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
													if(oData[7]!="Pending"){
														var b = $('<button style="margin:0;height:25px;font-size:8pt;">Vitals</button>');
														b.button();
														b.on('click',function(){
															var url='vitalsSFS.jsp?purpose=clinicalRecord&vitaltype=normal&patientID='+oData[2]+'&episodeId='+oData[4];
															var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
															return false;
														});
														$(nTd).empty();
														$(nTd).prepend(b);
													}
												},
												"bSortable": false
											},
											{
												"aTargets": [0],
												"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
													if(oData[7]!="Pending"){
														var b = $('<button style="margin:0;height:25px;font-size:8pt;">Allergies</button>');
														b.button();
														b.on('click',function(){
															var url='patientAllergySFS.jsp?purpose=clinicalRecord&patientID='+oData[2]+'&episodeId='+oData[4];
															var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1060; dialogHeight:650; dialogLeft:300px;');
															return false;
														});
														$(nTd).empty();
														$(nTd).prepend(b);
													}
												},
												"bSortable": false
											},
											{ "sName": "deptId",bVisible:false},
											{ "sName": "empId",bVisible:false }
										 ],
										 "fnRowCallback": function( nRow, aData, iDisplayIndex ) {
													if(aData[8]=="Start Consultation "){
														if(aData[2]!="" && aData[4]!=""){
															$('td:eq(1)', nRow).html('<a href="#ClinicalRecord">' + aData[2] + '</a>'),
															$('td:eq(1)', nRow).addClass('clickable').click(function() {
																var url='doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId='+aData[2]+'&episodeId='+aData[4]+'&tatId='+aData[0];
																var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
															});
														}
													}
											},
										 "fnDrawCallback": function () {
										 	$('#patient tr').on('mouseenter', function (e) {
												var data = "";
												if ( typeof oTable != 'undefined' ) {
													data=oTable.fnGetData(this);
													if(data!=null){
														if(data[7]=="Pending"){
															$('#myMenu').disableContextMenuItems('#pending');
															$('#myMenu').enableContextMenuItems('#arrived,#preConsultation,#inProgress,#checkOut,#reassignPractitionar');	
														}else if(data[7]=="Arrived"){
															$('#myMenu').disableContextMenuItems('#pending,#arrived');
															$('#myMenu').enableContextMenuItems('#preConsultation,#inProgress,#checkOut,#reassignPractitionar');
														}else if(data[7]=="Pre-consultation Evaluation"){
															$('#myMenu').disableContextMenuItems('#pending,#arrived,#preConsultation');
															$('#myMenu').enableContextMenuItems('#inProgress,#checkOut,#reassignPractitionar');
														}else if(data[7]=="Consultation in progress"){
															$('#myMenu').disableContextMenuItems('#pending,#arrived,#preConsultation,#inProgress,#reassignPractitionar');
															$('#myMenu').enableContextMenuItems('#checkOut');
														}else if(data[7]=="Check out"){
															$('#myMenu').disableContextMenuItems('#pending,#arrived,#preConsultation,#inProgress,#reassignPractitionar,#checkOut');
														}
													}
												};
												$(this).contextMenu({
													menu: 'myMenu',
													data:data															
												}, 
												function (action, el, pos, data) {
													//console.log(data);		
													if(action!="reassignPractitionar"){
														var jqxhr = $.post("praWorkListAction.do?dispatch=paSearchUpdate", {type: "data", id:data[0],value:action,success: function (data){} })
															.done(function(responseText) { 
																if(responseText == "success") {
																	//grid_refresh();
																	oTable.fnDraw();
																} 
															})
															//data[7]="Test";
													}else{
														reassignPract(data[0],data[14],data[15]);
													}		
												});
											});
											// $('#patient tr').on('mouseout', function (e) {
												// $(".contextMenu").hide();
											// });	
										}
						} )
		//setTimeout(grid_refresh, 240000); // schedule next refresh after 15sec
		
	}
	function refresh(){
		getNurseList();
		grid_refresh();
	}
	
</script>
</head>
<body id="dt_example">
	<!-- <div id="secondaryTriage" title="Patient Chart" style="display:none">
		<p>Secondary Triage Details does not exist..Cannot access PatientChart</p>
	</div> -->
	<div id="erCheckout" title="ER CheckOut" style="display:none">
		<p>Consulting fee does not exist.Do you want to proceed ER CheckOut?</p>
	</div>
	
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				
				<h3 style="float:left;">Recently Accessed Patients List</h3><div style="float:right;margin: 5px 10px 5px 5px;"><a class="right" href="javascript:refresh();" ><b>Refresh</b></a></div>
			</div>
			<form id="searchForm" name="searchForm" action="createERList.do" method="post">
				<div id="container">
					<div id="demo_jui">
						<div id="nwl" >
							<table id="legendId" width="100%">
								<tbody>
									 <tr align="left">
										<td>
											<fieldset class="step">
												<legend id='worklistLabelText'>IPD/ER List</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table id="nurseList" class="display" width="100%">
								<thead>
									<tr>
										<th>TAT Id</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Encounter Id</th>
										<th>Speciality</th>
										<th>Attending Doctor</th>
										<th>Admission Date</th>
										<th>Bed</th>
										<th>Room</th>
										<th>Queue Status</th>
										<th>Episode Type</th>
										<th>Ot Status</th>
										<th>Bed Id</th>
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
											<legend>OPD Patients</legend>
										</fieldset>
									</td>
								</tr>
							</tbody>
						</table>
							<table id="patient" class="display" style="display:display;" width="100%">
								<thead>
									<tr width="100%">
										<th >ID</th>
										<th>Patient Q</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Encounter Id</th>
										<th>Speciality</th>
										<th>Doctor</th>
										<th>Action</th>
										<th>Status</th>
										<th>Encounter Status</th>
										<th>Appt Time</th>
										<th>Regn Time</th>
										<th>Vitals</th>
										<th>Allergies</th>
										<th>Dept Id</th>
										<th>Emp Id</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							
						</div>
					</div>
				</div>
				<input type="hidden" name="wList" id="wList" value="nurseWL" />
				<input type="hidden" name="patientId" id="patientId"/>
				<input type="hidden" name="episodeId" id="episodeId"/>
				<input type="hidden" name="trTatId" id="trTatId"/>
				<input type="hidden" name="dispatch" id="dispatch"/>
			</form>
		</div>
	</div>
	<div id="dialog-form" title="Reassign Doctor">
			
	</div>
	<ul id="myMenu" class="contextMenu">
		<li><a href="#occupiedNArrived">Arrived and Occupied</a></li>
		<!-- <li><a href="#prepareDischargeAdv">Prepare Discharge Advices</a></li> -->
		<li><a href="#discharge">Discharge</a></li>
	</ul>
	<ul id="emgMenu" class="contextMenu">
		<li><a href="#secondaryTriage">Secondary Triage Details</a></li>
		<li><a href="#patientChart">Patient Chart</a></li>
		<li><a href="#erCheckOut">ER Check Out</a></li>
	</ul>
</body>
</html>