<%@ page import="java.util.Date"%>
<head>
	<style>
		a.right {
		   display: inline-block;
		   text-align: right;
		   width: 95%;
		}
	</style>

<script>
			$(function() {
				
			});
			var opdTable;
			var ipdTable;
			var emgTable;
			function getOPDPatients() {
				var opdTable1 = $("#opdPatient").dataTable();
				opdTable1.fnDestroy();
				opdTable		=	$("#opdPatient").dataTable( {
													"fnDrawCallback": function() {
														// after table is redrawndo something here
														document.getElementById("patientId").value	=	"";
														document.getElementById("episodeId").value	=	"";
													},
													"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
														if(aData[3]!=""){
															$('td:eq(1)', nRow).html('<a href="#">' + aData[3] + '</a>')
														}
														if(aData[10]!="open"){
															$('td', nRow).css("background-color", "#FFE5B4");
															$('td', nRow).css("border", "0.5px solid #C5B265");
															//$('td', nRow).parent().css("color", "#FF3229");
														}	
													},
													"bServerSide": true,
													"sAjaxSource": "recaccesPatWLAction.do?dispatch=searchRecentOpdPatients",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{  "sName": "date",bVisible:false },
																	{  "sName": "id",bVisible:false },
																	{ "sName": "tokenNo" },
																	{ "sName": "pat_id"},
																	{ "sName": "first_name"},
																	{ "sName": "age",bSortable:false},
																	{ "sName": "gender"},
																	{ "sName": "episode_Id"},
																	{ "sName": "action"},
																	{ "sName": "status"},
																	{ "sName": "epd_status"}
																 ]
								} );
				//setTimeout(getOPDPatients, 240000); // schedule next refresh after 15sec
			}
			
			$("#opdPatient tbody tr").live('click',function (event) {
				$(opdTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				
				var aData = opdTable.fnGetData(this); // get datarow
				//assign a value to display
				if (null != aData) {  // null if we clicked on title row
					if(aData[10]!='open'){
						var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+aData[3]+'&episodeId='+aData[7]+'&encounterStatus=close';
						var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
					}else{
						var url='doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId='+aData[3]+'&episodeId='+aData[7]+'&tatId='+aData[1];
						var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
					}
					
				}
			});
			
			function getIPDPatients() {
				var ipdTable1 = $("#ipdPatient").dataTable();
				ipdTable1.fnDestroy();
				ipdTable		=	$("#ipdPatient").dataTable( {
													"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
														if (aData[9] == "") {
															$('td', nRow).css("color", "#000");
														}else{
															//$('td', nRow).css("background-color", "#FFA500");
														}
														if(aData[1]!=""){
															$('td:eq(0)', nRow).html('<a href="#">' + aData[1] + '</a>')
														}
														if(aData[11]!="open"){
															$('td', nRow).css("background-color", "#FFE5B4");
															$('td', nRow).css("border", "0.5px solid #C5B265");
															//$('td', nRow).parent().css("color", "#FF3229");
														}
													},
													"bServerSide": true,
													"sAjaxSource": "recaccesPatWLAction.do?dispatch=searchRecentIpdPatients",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{  "sName": "date" ,bVisible:false},
																	{  "sName": "id" },
																	{ "sName": "first_name" },
																	{ "sName": "age",bSortable:false},
																	{ "sName": "gender"},
																	{ "sName": "nursingStation"},
																	{ "sName": "room"},
																	{ "sName": "bed"},
																	{ "sName": "episodeId",bVisible:false},
																	{ "sName": "otStaus",bVisible:false},
																	{ "sName": "tatId",bVisible:false},
																	{ "sName": "epd_status",bVisible:false}
																 ]
								} );
				
								$('#ipdPatient tr').live('mouseover', function () {
									var data = "";
									if ( typeof ipdTable != 'undefined' ) {
										data=ipdTable.fnGetData(this);
										if(data!=null){
											var sTitle;
											sTitle= data[9];
											this.setAttribute( 'title', sTitle );
										}	
									}
								} );
								ipdTable.$('tr').tooltip( {
									"delay": 0,
									"track": true,
									"fade": 250
								} );
				//setTimeout(getIPDPatients, 240000); // schedule next refresh after 15sec
			}
			
			$("#ipdPatient tbody tr").live('click',function (event) {
				var aData = ipdTable.fnGetData(this); // get datarow
				//assign a value to display
				if (null != aData) {  // null if we clicked on title row	
					if(aData[11]!='open'){
						var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+aData[1]+'&episodeId='+aData[8]+'&encounterStatus=close';
						var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
					}else{
						var url='doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId='+aData[1]+'&episodeId='+aData[8]+'&tatId='+aData[10];
						var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
					}
				}
			});
			
			
				
			//Sandeep 
			function getEmgPatients() {
				var emgTable1 = $("#emgPatient").dataTable();
				emgTable1.fnDestroy();
				emgTable		=	$("#emgPatient").dataTable( {
													"fnDrawCallback": function() {	
														// after table is redrawndo something here
														document.getElementById("patientId").value	=	"";
														document.getElementById("episodeId").value	=	"";
														$('#emgPatient tr').on('mouseenter', function (e) {
															var data = "";
															if ( typeof emgTable != 'undefined' ) {
																data=emgTable.fnGetData(this);
																if(data!=null){
																	if(data[10]=="Secondary Triage"){
																		$('#myMenu').enableContextMenuItems('#erCheckOut');
																	}else{
																		$('#myMenu').disableContextMenuItems('#erCheckOut');
																	}
																}
															}
															$(this).contextMenu({
																menu: 'myMenu',
																data:data															
															},
															
															function (action, el, pos, data) {
																if(action == "secondaryTriage"){
																	var url='doctorWorkListAction.do?dispatch=secondaryTriage&patientId='+data[1]+'&episodeId='+data[8];
																	var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
																}else if(action == "erCheckOut"){
																	var jqxhr = $.post("doctorWorkListAction.do?dispatch=checkPatientChartStatus", {type: "data", id:data[1],value:data[8],success: function (data){} })
																	.done(function(responseText) { 
																		if(responseText == "success") {
																			var url='doctorWorkListAction.do?dispatch=erCheckOut&patientId='+data[1]+'&episodeId='+data[8];
																			var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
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
																							var url='doctorWorkListAction.do?dispatch=erCheckOut&patientId='+data[1]+'&episodeId='+data[8];
																							var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
																						}
																					}
																				});
																			});
																		}
																	})
																	
																}else{
																	var jqxhr = $.post("doctorWorkListAction.do?dispatch=checkSndryTriageStatus", {type: "data", id:data[1],value:data[8],success: function (data){} })
																	.done(function(responseText) { 
																		if(responseText == "success") {
																			if(data[11]!='open'){
																				var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+data[1]+'&episodeId='+data[8]+'&encounterStatus=close';
																				var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
																			}else{
																				var url='doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId='+data[1]+'&episodeId='+data[8]+'&tatId='+data[9];
																				var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
																			}																			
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
																	})
																	
																}
															}); 
															
														});
														$('#emgPatient tr').on('mouseout', function (e) {
															$(".contextMenu").hide();
														});	
													},
													"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
														if(aData[1]!=""){
															$('td:eq(0)', nRow).html('<a href="#">' + aData[1] + '</a>')
														}
														if(aData[11]!="open"){
															$('td', nRow).css("background-color", "#FFE5B4");
															$('td', nRow).css("border", "0.5px solid #C5B265");
															//$('td', nRow).parent().css("color", "#FF3229");
														}
													},
													"bServerSide": true,
													"sAjaxSource": "recaccesPatWLAction.do?dispatch=searchRecentEmgPatients",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{  "sName": "date",bVisible:false },
																	{  "sName": "id" },
																	{ "sName": "first_name" },
																	{ "sName": "age",bSortable:false},
																	{ "sName": "gender"},
																	{ "sName": "nursingStation"},
																	{ "sName": "room"},
																	{ "sName": "bed"},
																	{ "sName": "episodeId"},
																	{ "sName": "tatId",bVisible:false},
																	{ "sName": "tatStatus",bVisible:false},
																	{ "sName": "epd_status",bVisible:false}
																 ]
								} );
				//setTimeout(getEmgPatients, 240000); // schedule next refresh after 15sec
			}
			
			/* Ajax Data grid*/
			
			$(document).ready(function () {
				getOPDPatients();
				getIPDPatients();
				getEmgPatients();
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if (request.getAttribute("status") != null) {
					String status = (String) request.getAttribute("status");%>
					jQuery.blockUI( {
						theme:     true,
						title:    'Recent Doctor Woklist',
						message:  '<%=status%>',
						timeout : 2000
					});
		<%		}%>
					var myTable=$('#opdPatient').dataTable();			  
				  $('myTable.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Patient Work List', 
								message:  'Special symbols not allowed', 
								timeout:   2000 
							});
							$(this).val("");
							return false;
						}else {
							myTable.fnFilter($(this).val());
						}
					});
				  var myTable1=$('#ipdPatient').dataTable();			  
				  $('myTable1.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Patient Work List', 
								message:  'Special symbols not allowed', 
								timeout:   2000 
							});
							$(this).val("");
							return false;
						}else {
							myTable1.fnFilter($(this).val());
						}
					});
					var myTable2=$('#emgPatient').dataTable();			  
				  $('myTable2.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Patient Work List', 
								message:  'Special symbols not allowed', 
								timeout:   2000 
							});
							$(this).val("");
							return false;
						}else {
							myTable2.fnFilter($(this).val());
						}
					});
			});
	function refresh(){
		getOPDPatients();
		getIPDPatients();
		getEmgPatients();	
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
	<div id="content">
		<div id="wrapper">
			<div id="titletxt">
				<h3 style="float:left;">Recently Accessed Patient List</h3><div style="float:right;margin: 5px 10px 5px 5px;"><a class="right" href="javascript:refresh();" ><b>Refresh</b></a></div>
			</div>
			<form id="searchForm" name="searchForm"
				action="recaccesPatWLAction.do" method="post">
				<div id="container">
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
						<table id="opdPatient" class="display" width="100%">
							<thead>
								<tr>
									<th>date</th>
									<th>Id</th>
									<th>Patient Q</th>
									<th>Patient Id</th>
									<th>Patient Name</th>
									<th>Age</th>
									<th>Gender</th>
									<th>Encounter Id</th>
									<th>Action</th>
									<th>Status</th>
									<th>Encounter Status</th>
								</tr>
							</thead>
							<tbody>
							</tbody>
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
						<table id="ipdPatient" class="display" width="100%">
							<thead>
								<tr>
									<th>Date</th>
									<th>Patient Id</th>
									<th>Patient Name</th>
									<th>Age</th>
									<th>Gender</th>
									<th>Nursing Station</th>
									<th>Room</th>
									<th>Bed</th>
									<th>Encounter Id</th>
									<th>Ot Status</th>
									<th>Tat Id</th>
									<th>Encounter Status</th>
								</tr>
							</thead>
							<tbody>
							</tbody>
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
											<legend>Emergency Patients</legend>
										</fieldset>
									</td>
								</tr>
							</tbody>
						</table>
						<table id="emgPatient" class="display" width="100%">
							<thead>
								<tr>
									<th>Date</th>
									<th>Patient Id</th>
									<th>Patient Name</th>
									<th>Age</th>
									<th>Gender</th>
									<th>Priority Zone</th>
									<th>Treatment Area</th>
									<th>Bed</th>
									<th>Encounter Id</th>
									<th>Tat Id</th>
									<th>Tat Status</th>
									<th>Encounter Status</th>
								</tr>
							</thead>
							<tbody>
							</tbody>
						</table>
					</div>
				</div>
				<input type="hidden" name="dispatch" id="dispatch" /> 
				<input type="hidden" name="patientId" id="patientId" /> 
				<input type="hidden" name="episodeId" id="episodeId" />
				<input type="hidden" name="wList" id="wList" value="doctorWL" />
			</form>
		</div>
	</div>
	<ul id="myMenu" class="contextMenu">
		<li><a href="#secondaryTriage">Secondary Triage Details</a></li>
		<li><a href="#patientChart">Patient Chart</a></li>
		<li><a href="#erCheckOut">ER Check Out</a></li>
	</ul>
</body>