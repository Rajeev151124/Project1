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
	
$(document).ready(function() {
           <%
			UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
			if(user!=null && user.getEmpDetailsTbl()!=null && user.getEmpDetailsTbl().getMasterRoleTbl()!=null && user.getEmpDetailsTbl().getMasterRoleTbl().getRoleId().toString().equals("9")){%>
				document.getElementById("labelText").innerHTML	=	"ICU Worklist";
				document.getElementById("worklistLabelText").innerHTML	=	"ICU Worklist";
		<%	}	%>
		getNurseList();
});
	function getNurseList() {
		var patientsTable1 = $("#nurseList").dataTable();
		patientsTable1.fnDestroy();
		patientsTable		=	$("#nurseList").dataTable( {
											"bServerSide": true,
											"sAjaxSource": "createERList.do?dispatch=erlist",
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
													
													//alert(aData);													
													if(aData[1]!="" && aData[5]!="" ){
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
															if(data[11]=="Secondary Triage"){
																$('#emgMenu').enableContextMenuItems('#erCheckOut');
															}else{
																$('#emgMenu').disableContextMenuItems('#erCheckOut');
															}
														}
													}
													
													if(data!=null){
														
														$(this).contextMenu({
															menu: 'emgMenu',
															data:data															
														},
														function (action, el, pos, data) {
															if (action == "secondaryTriage") {
																openSecondaryTriageWindow(data); 
                                                               } else if(action == "erCheckOut"){
																var jqxhr = $.post("doctorWorkListAction.do?dispatch=checkPatientChartStatus", {type: "data", id:data[1],value:data[5],success: function (data){} })
																.done(function(responseText) { 
																	if(responseText == "success") {
																		var url='doctorWorkListAction.do?dispatch=erCheckOut&patientId='+data[1]+'&episodeId='+data[5];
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
																							var url='doctorWorkListAction.do?dispatch=erCheckOut&patientId='+data[1]+'&episodeId='+data[5];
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
															}
														}); 
													
													}
													
												});
												/* $('#nurseList tr').on('mouseout', function (e) {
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
	var secondaryTriageWindow =null;
	 function openSecondaryTriageWindow(data) {
	        if (secondaryTriageWindow && !secondaryTriageWindow.closed) {
	            secondaryTriageWindow.close();
	        }
	        secondaryTriageWindow = window.open(
	            'doctorWorkListAction.do?dispatch=secondaryTriage&patientId=' + data[1] + '&episodeId=' + data[5],
	            '_blank',
	            'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0'
	        );
	    }
	
	function refresh(){
		getNurseList();	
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
				<h3 id="labelText">Emergency Worklist</h3>
			</div>
			<form id="searchForm" name="searchForm" action="createERList.do" method="post">
				<div id="container">
					<div id="demo_jui">
						<div id="nwl" >
							<table id="legendId" width="100%">
								<tbody>
									<tr align="left">
										<td width="90%">
											<fieldset class="step">
												<legend id='worklistLabelText'>ER WorkList</legend>
											</fieldset>
										</td>
										<td align="left" ><a href="javascript:refresh();" ><b>Refresh</b></a></td>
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
	
	<ul id="emgMenu" class="contextMenu">
		<li><a href="#secondaryTriage">Secondary Triage Details</a></li>
		<li><a href="#patientChart">Patient Chart</a></li>
		<!-- <li><a href="#erCheckOut">ER Check Out</a></li> -->
	</ul>
</body>
</html>