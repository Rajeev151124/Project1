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
	function search1(){
		var floorId = $('#floorId').val();
		var patId	= $('#patientID').val();	
		var nursingId = $('#nursingStationId').val();
		if((floorId == 0 || floorId==""|| floorId=="null") && patId==""){
			jQuery.blockUI({ 
				theme:     true, 
				title:    'Nursing WorkList', 
				message:  'Please select Floor or Patient ID', 
				timeout:   2000 
			});
		}else{
			document.getElementById('nwl').style.display = 'inline';
			getNurseList();
		}
	}
	
	$(document).ready(function () {
		<%
			UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterRoleTbl()!=null && user.getEmpDetailsTbl().getMasterRoleTbl().getRoleId().toString().equals("9")){%>
				document.getElementById("labelText").innerHTML	=	"ICU Worklist";
				document.getElementById("worklistLabelText").innerHTML	=	"ICU Worklist";
		<%	}	%>
		//
	});
	
	$(function() {
		var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
		previousValue = "";
		$( "#patientID" ).autocomplete({
			minLength: 3,
			source: "ajaxAction.do?dispatch=searchPatientWithIPDTypeOpenEncounters",
			open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 600
				});					
				},
			select: function( event, ui ) {
				$(" #patientID ").val( ui.item.id );
				document.getElementById("patientID").readOnly=true;
				return false;
			},
			change: function( event, ui ) {
				if(ui.item==null){
					document.getElementById("patientID").value='';
					return false;
				}
			}
		}).keyup(function() {
			var isValid = false;
			for (i in validOptions) {
				if (validOptions[i]==(this.value.slice(-1))) {
					isValid = true;
				}
			}
			if (isValid) {
				this.value = previousValue
			} else {
				previousValue = this.value;
			}
		}).data( "uiAutocomplete" )._renderItem = function( ul, item ) {
			return $( "<li>" )
			.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile + "-"+ item.episodeId +"</a>" )
			.appendTo( ul );
			
		};	
		
	});
	//});	
	function getNurseList() {
		var patientsTable1 = $("#nurseList").dataTable();
		patientsTable1.fnDestroy();
		patientsTable		=	$("#nurseList").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "createNursingNotes.do?dispatch=searchNurseWL&floorId="+document.getElementById('floorId').value+"&nursingId="+document.getElementById('nursingStationId').value+"&patientId="+document.getElementById('patientID').value,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	{  "sName": "id",bVisible:false },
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
															{ "sName": "bedId",bVisible:false},
															{ "sName": "financeStatus",bVisible:false},
															{ "sName": "PAYER","bSortable":false},
															{ "sName": "Rx","bVisible":false},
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
														$('td', nRow).css("background-color", "#93FFE8");
													}  
													if(aData[1]!="" && aData[5]!="" && aData[15]==""){
															$('td:eq(0)', nRow).html('<a href="#ClinicalRecord">' + aData[1] + '</a>'),
															$('td:eq(0)', nRow).addClass('clickable').click(function() {
																if(aData[11]=="Arrived and Occupied" ||aData[11]=="Prepare Discharge Advice" ||aData[11]=="Discharge" || aData[11]=="Secondary Triage"){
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
															
															//icon start here
															$('td:eq(12)', nRow).html('<a href="#ClinicalRecord">' + aData[17] + '</a>'),
															$('td:eq(12)', nRow).addClass('clickable').click(function() {
																if(aData[11]=="Arrived and Occupied" ||aData[11]=="Prepare Discharge Advice" ||aData[11]=="Discharge" || aData[11]=="Secondary Triage"){
																	var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+aData[1]+'&episodeId='+aData[5]+'&criteria=ipwl&icon';
																	var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
																}else if(aData[12]=="emg"){
																	/*jQuery.blockUI({ 
																		theme:     true, 
																		title:    'Nursing WorkList', 
																		message:  'Patient secondaryTriage not done..Cannot access Patient Chart', 
																		timeout:   3000 
																	});*/
																	var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+aData[1]+'&episodeId='+aData[5]+'&criteria=ipwl&icon';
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
															//icon end here
															
															
															
															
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
																}else if(data[11]=="Prepare Discharge Advice"){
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
																var jqxhr = $.post("createNursingNotes.do?dispatch=updateTurnAroundStatus", {type: "data", id:data[0],value:action,episodeId:data[5],bedId:data[14],patientId:data[1],episodeType:data[12],success: function (data){} })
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
											/* 	$('#nurseList tr').on('mouseout', function (e) {
													$(".contextMenu").hide();
												}); */	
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
	function refresh(){
		getNurseList();	
	}
	
	
</script>
</head>
<body id="dt_example">
	<div id="secondaryTriage" title="Patient Chart" style="display:none">
		<p>Secondary Triage Details does not exist..Cannot access PatientChart</p>
	</div>
	<div id="erCheckout" title="ER CheckOut" style="display:none">
		<p>Consulting fee does not exist.Do you want to proceed ER CheckOut?</p>
	</div>
	<div id="discharge" title="Discharge" style="display:none">
		<p>Discharge CheckList is Pending for this Patient</p>
	</div>
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3 id="labelText">IP Worklist</h3>
			</div>
			<form id="searchForm" name="searchForm" action="createNursingNotes.do" method="post">
				<div id="container">
					<div id="demo_jui">
						<table width="100%">
							<tbody>
								<TR>
									<td align=right>Patient ID</td>
									<td>  
										<input type="text" id="patientID" name="patientID" class="input_field_medium"></input>
										<input type="button" id="patClear" name="patClear" value="Clear" onclick="resetServiceValues()"/>
									</td>
								</TR>
								<TR>
									<td align=right>Floor</td>
									<td>  
										<select id="floorId" name="floorId" onchange="getNursingName(this.value,'nursingStationId')" class="input_field_mdropdown validate[required]">
										<option value="">Select</option>
							<% 			try {	    
											Hashtable ht		= 	util.getFloorWithOutAtidhiList();
											ArrayList listOfIds =	(ArrayList) ht.get("Ids");
											Integer id			=	0; 
											String desc			=	"";
											int floorId			=	0;
											if(bean.getMasterFloorTbl() != null) {
												floorId		=	bean.getMasterFloorTbl().getFloorId(); 
											}
											for(int i=0;i<listOfIds.size();i++) {
												id 				= 	Integer.parseInt(listOfIds.get(i).toString());
												desc 			= 	ht.get(id).toString();
												if(floorId	==	id) {	%>
													<option value="<%=id%>" selected="selected"> <%=desc%></option>
							<%					} else {	%>
													<option value="<%=id%>" > <%=desc%></option>
							<% 					}				
											}
										} catch (Exception e) {
											e.printStackTrace();
										} 	%>
										</select>
									</td>
								</TR>
								<TR>
									<td align=right>Nursing Station</td>
									<td>  
										<select id="nursingStationId" name="nursingStationId"  class="input_field_mdropdown">
											<option value="">Select</option>
								
										</select>&nbsp;
										<input type="button" id="search" name="search" value="Search" onClick="search1()">
									</td>
								</TR>
							</tbody>
						</table>
						<div id="nwl" style="display:none">
							<table id="legendId" width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend id='worklistLabelText'>IP Nursing WorkList
												<a style="float:right;" href="javascript:refresh();" ><b>Refresh</b></a></legend>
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
										<th>Finance Status</th>
										<th>Payer</th>
										<th style="display:none">Order Services</th>
									</tr>
								</thead>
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
	<ul id="myMenu" class="contextMenu">
		<li><a href="#occupiedNArrived">Arrived and Occupied</a></li>
		<!-- <li><a href="#prepareDischargeAdv">Prepare Discharge Advice</a></li> -->
		<li><a href="#discharge">Discharge</a></li>
	</ul>
	<ul id="emgMenu" class="contextMenu">
		<li><a href="#secondaryTriage">Secondary Triage Details</a></li>
		<li><a href="#patientChart">Patient Chart</a></li>
		<!--   <li><a href="#erCheckOut">ER Check Out</a></li> -->
	</ul>
</body>
</html>