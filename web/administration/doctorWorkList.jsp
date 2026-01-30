<%@ page import="java.util.Date"%>
<head>
<style>
a.right {
   display: inline-block;
   text-align: right;
   width: 88%;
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
														/* if(aData[3]!=""){
														$('td:eq(1)', nRow).html('<a href="#">' + aData[3] + '</a>')
													}
													if(aData[12]==true){
														
														$('td', nRow).css("background-color", "#9FF4C8");//Green
													}else{
													if (aData[11] == false) {
														$('td', nRow).css("color", "#000");
													}else{
														$('td', nRow).css("background-color", "#FDACB4");//RED
													}*/  
														//sagar  visit type color
														if(aData[3]!=""){
															$('td:eq(1)', nRow).html('<a href="#">' + aData[3] + '</a>')
														}
														if(aData[14]=="First Visit"){
															$('td', nRow).css("background-color", "#9FF4C8");//Green
														}else if(aData[14]!="First Visit"){
															$('td', nRow).css("background-color", "#FDACB4");//RED
														}
														if (aData[11] == true) {
															$('td', nRow).css("color", "#3333FF");//blue
														}
													},
													"bServerSide": true,
													"sAjaxSource": "doctorWorkListAction.do?dispatch=searchOpdPatients",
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
																	{ "sName": "epd_status"},
																	{ "sName": "refFlag", bVisible:false},
																	{ "sName": "greenFlag", bVisible:false},
																	{ "sName": "visit_date"},
																	{ "sName": "First Visit"}	
																 ]
								} );
				setTimeout(getOPDPatients, 240000); // schedule next refresh after 15sec
			}
			
			$("#opdPatient tbody tr").live('click',function (event) {
				$(opdTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				
				var aData = opdTable.fnGetData(this); // get datarow
				//assign a value to display
				if (null != aData) {  // null if we clicked on title row
					//if(aData[8]=="Consultation in progress"){
						//document.getElementById("patientId").value	=	aData[2];
						//document.getElementById("episodeId").value	=	aData[6];
						var url='doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId='+aData[3]+'&episodeId='+aData[7]+'&tatId='+aData[1];
						var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
						getOPDPatients();
						//document.searchForm.dispatch.value	=	'dwlClinicalRecord';
						//$('#searchForm').trigger('submit');
					//}
				}
			});
			
			function getIPDPatients() {
				var ipdTable1 = $("#ipdPatient").dataTable();
				ipdTable1.fnDestroy();
				ipdTable		=	$("#ipdPatient").dataTable( {
													"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
													   // alert("ipd"+aData[11]);
													    if(aData[12] == true && aData[9] == ""){
													    	$('td', nRow).css("background-color", "#9FF4C8");
													    }else{
														if (aData[11]== false && aData[9] == "") {
															$('td', nRow).css("color", "#000");
														}else{
															if(aData[11]== true && aData[9] == ""){
															$('td', nRow).css("background-color", "#FDACB4");
															}else{
																if(aData[11]== true && aData[9] != ""){
																	$('td', nRow).css("background-color", "#FFA500");
															  }else{
																  $('td', nRow).css("background-color", "#FFA500");
															  }
														  } 
														}
													    }
														if(aData[1]!=""){
															$('td:eq(0)', nRow).html('<a href="#">' + aData[1] + '</a>')
														}		
													},
													"bServerSide": true,
													"sAjaxSource": "doctorWorkListAction.do?dispatch=searchIpdPatients",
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
																	{ "sName": "refFlag", bVisible:false},
																	{ "sName": "greenFlag", bVisible:false},
																	{ "sName": "admission_date"}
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
				setTimeout(getIPDPatients, 240000); // schedule next refresh after 15sec
			}
			
			$("#ipdPatient tbody tr").live('click',function (event) {
				var aData = ipdTable.fnGetData(this); // get datarow
				//assign a value to display
				if (null != aData) {  // null if we clicked on title row
					var url='doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId='+aData[1]+'&episodeId='+aData[8]+'&tatId='+aData[10];
					var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
					getIPDPatients();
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
														$('#emgPatient tr').on('mouseover', function (e) {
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
																			var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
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
																	/*var jqxhr = $.post("doctorWorkListAction.do?dispatch=checkSndryTriageStatus", {type: "data", id:data[1],value:data[8],success: function (data){} })
																	.done(function(responseText) { 
																		if(responseText == "success") {
																			var url='doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId='+data[1]+'&episodeId='+data[8]+'&tatId='+data[9];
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
																	var url='doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId='+data[1]+'&episodeId='+data[8]+'&tatId='+data[9];
																	var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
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
														if(aData[12] == true){
															$('td', nRow).css("background-color", "#9FF4C8");
														}else{
														if (aData[11] == false) {
															$('td', nRow).css("color", "#000");
														}else{
															$('td', nRow).css("background-color", "#FDACB4");
														}
														}
														
													},
													"bServerSide": true,
													"sAjaxSource": "doctorWorkListAction.do?dispatch=searchEmgPatients",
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
																	{ "sName": "refFlag", bVisible:false},	
																	{ "sName": "greenFlag", bVisible:false},
																	{ "sName": "admission_date"}
																 ]
								} );
				setTimeout(getEmgPatients, 240000); // schedule next refresh after 15sec
			}
			$("#emgPatient tbody tr").live('click',function (event) {
				var aData = emgTable.fnGetData(this); // get datarow
				//assign a value to display
				if (null != aData) {  // null if we clicked on title row
					getEmgPatients();
					var url='doctorWorkListAction.do?dispatch=dwlClinicalRecord&patientId='+aData[1]+'&episodeId='+aData[8]+'&tatId='+aData[9];
					var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
					getEmgPatients();
				}
			});
			
			/* Ajax Data grid*/
			
			$(document).ready(function () {
				getOPDPatients();
				getIPDPatients();
				getEmgPatients();
				getRTDPatients();
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		 if (request.getAttribute("status") != null) {
					String status =(String)request.getAttribute("status"); %>
					jQuery.blockUI( {
						theme:     true,
						title:    'Doctor Woklist',
						message:  '<%=status%>',
						timeout : 2000
					});
		<%		 }%>
			});
			
			function refresh(){
				getOPDPatients();
				getIPDPatients();
				getEmgPatients();
				getRTDPatients();
				
			}
			
			/* $(function(){			
				  var myTable=$('#opdPatient').dataTable();			  
				  $('myTable.dataTables_filter input')
					.unbind('keyup change')
					.bind('keyup change', function(e){
						if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Doctor Work List', 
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
								title:    'Doctor Work List', 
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
								title:    'Doctor Work List', 
								message:  'Special symbols not allowed', 
								timeout:   2000 
							});
							$(this).val("");
							return false;
						}else {
							myTable2.fnFilter($(this).val());
						}
					});
				}); */
				
				function getRTDPatients() {
				var unitw = "N";
				if(document.getElementById("unit").checked==true){
					unitw ="Y";
				}
				var rtdTable1 = $("#rtdPatient").dataTable();
				rtdTable1.fnDestroy();
				rtdTable		=	$("#rtdPatient").dataTable( {
													"fnDrawCallback": function() {
														document.getElementById("patientId").value	=	"";
														document.getElementById("episodeId").value	=	"";
														

													},
													"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
														if(aData[3]!=""){
															$('td:eq(1)', nRow).html('<a href="#">' + aData[3] + '</a>')
														}
														if(aData[14]=="true"){
															$('td', nRow).css("background-color", "#00bfff");
														}
														if(aData[12]==true){
															
															$('td', nRow).css("background-color", "#9FF4C8");
														}else{
														if (aData[11] == false) {
															$('td', nRow).css("color", "#000");
														}else{
															$('td', nRow).css("background-color", "#FDACB4");
														} 
														}
													},
													"bServerSide": true,
													"sAjaxSource": "doctorWorkListAction.do?dispatch=searchRtdPatients&unit="+unitw,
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
																	{ "sName": "episode_Id",bVisible:false},
																	{ "sName": "action",bVisible:false},
																	{ "sName": "status",bVisible:false},
																	{ "sName": "epd_status",bVisible:false},
																	{ "sName": "refFlag", bVisible:false},
																	{ "sName": "greenFlag", bVisible:false},
																	{ "sName": "visit_date"},
																	{ "sName": "capture_from", bVisible:false},
																	{ "sName": "Doctor Name"}
																 ]
								} );
			}
			
			$("#rtdPatient tbody tr").live('click',function (event) {
				$(rtdTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				
				var aData = rtdTable.fnGetData(this); 
				if (null != aData) {  
					
						var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordRtd&patientId='+aData[3]+'&episodeId='+aData[7]+'&tatId='+aData[1];
						var strWindowFeatures = window.open(url, "CNN_WindowName", "menubar=yes,location=yes,resizable=yes,scrollbars=yes,status=yes");
						getRTDPatients();
				}
			});
			
			
			function set(target){ 
			document.searchForm.dispatch.value=target; 
		}
		
	$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchPatientForEncounter",
					open: function(event, ui) {
					$(this).autocomplete("widget").css({
						"width": 600
					});					
					},
					select: function( event, ui ) {
						$(" #patientId ").val( ui.item.id );
						document.getElementById("patientId").readOnly=true;
						return false;
					},
					
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientId").value='';
							return false;
						}
					}
				}).keyup(function() {
					var isValid = false;
					for (i in validOptions) {
						if (this.value.includes(validOptions[i])) {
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
					.append( "<a>" + item.id + "-" + item.name + "-" + item.gender+ "-" + item.age+"-" + item.mobile+"</a>" )
					.appendTo( ul );
					
				};	
				
			});		
				
				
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
			<div style="" id="titletxt">
				<h3>Doctor Worklist<a class="right" href="javascript:refresh();" >Refresh</a></h3>
			
			</div>
			<form id="searchForm" name="searchForm"
				action="doctorWorkListAction.do" method="post">
				<div id="container">
					<div id="demo_jui">
					 <table>
					 <tr>
										<td style="display:none" align=right>UNIT WISE</td>  
										<td style="display:none"> <input type="checkbox" value="0" id="unit" name="unit" " />
										</td>		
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
									<th>Reference Flag</th>
									<th>Green Flag</th>
									<th>Visit Date</th>
									<th>Visit Type</th>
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
									<th>Doc Flag</th>
									<th>Green Flag</th>
									<th>Admission Date</th>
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
									<th>Doc Flag</th>
									<th>Green Flag</th>
									<th>Admission Date</th>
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
											<legend>Radiotherapy Patients</legend>
										</fieldset>
									</td>
								</tr>
							</tbody>
						</table>
						<table id="rtdPatient" class="display" width="100%">
							<thead>
								<tr>
									<th>date</th>
									<th>Id</th>
									<th>Patient Q</th>
									<th>Patient Id</th>
									<th>Patient Name</th>
									<th>Age</th>
									<th>Gender</th>
									<th>Visit Id</th>
									<th>Action</th>
									<th>Status</th>
									<th>Visit Status</th>
									<th>Reference Flag</th>
									<th>Green Flag</th>
									<th>Visit Date</th>
									<th>Capture From</th>
									<th>Doctor Name</th>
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