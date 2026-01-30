<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<% UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   Integer empTypeId			=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
   %>
<head>
<script>
			$(function() {
				
			});
			
			function getInitiateDischargePatients() {
				var opdTable1 = $("#initiatePatient").dataTable();
				opdTable1.fnDestroy();
				opdTable		=	$("#initiatePatient").dataTable( {
													"fnRowCallback": function( nRow, aData, iDisplayIndex) {
														if(aData[10]!='') {
														
															$('td', nRow).css("background-color", "#D7C786");
															$('td', nRow).css("border", "0.5px solid #C5B265");
															
														}else{
															$('td', nRow).css("color", "#000");
														}
													},
													"bServerSide": true,
													"sAjaxSource": "medDisAction.do?dispatch=searchInitiatePatients",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{  "sName": "adm_date" },
																	{  "sName": "enc_id"},
																	{ "sName": "pat_id"},
																	{ "sName": "first_name"},
																	{ "sName": "gender"},
																	{ "sName": "atten_doc"},
																	{ "sName": "speciality"},
																	{ "sName": "nurse_unit"},
																	{ "sName": "room"},
																	{ "sName": "bed"},
																	{ "sName": "med_dis_id"},
																	{ "sName": "med_dis_date",bSortable:false}
																 ]
								} );
				setTimeout(getInitiateDischargePatients, 240000); // schedule next refresh after 15sec
			}
			
			/*--row click event to capture row value which is invisible--*/
			$('#initiatePatient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(opdTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			var clickEnabled = true;
			$("#initiatePatient tbody tr").live('click',function (event) {
				if (!clickEnabled) {
					return; // Prevent further action if click is disabled
				}
				clickEnabled = false; // Disable further clicks
				var aData = opdTable.fnGetData(this); // get datarow
				var empType=<%=empTypeId%>;
				//assign a value to display
				if (null != aData) {  // null if we clicked on title row
					if(aData[10]!=''){
							var url='initiateDisAction.do?dispatch=searchInitiateDischargeDetails&dischargeId='+aData[10];
							if (!window.targetWin || window.targetWin.closed) {
								window.targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
							} else {
								window.targetWin.location.href = url;
								window.targetWin.focus();
							}
						
					}else{
						var url='initiateDisAction.do?dispatch=searchDischargeDetails&patientId='+aData[2]+'&episodeId='+aData[1];
						if (!window.targetWin || window.targetWin.closed) {
						window.targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
						} else {
							window.targetWin.location.href = url;
							window.targetWin.focus();
						}
					}
				}
				// Enable click after a certain delay or completion of a task
				  setTimeout(function() {
					clickEnabled = true;
				  }, 3000); // Adjust the time as needed
			});
			
			/* Ajax Data grid*/
			//var opdTable;
			$(document).ready(function () {
				getInitiateDischargePatients();
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
			$(function(){
			  var myTable=$('#initiatePatient').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Discharge Work List', 
							message:  'Special symbols not allowed', 
							timeout:   2000 
						});
						$(this).val("");
						return false;
					}else {
						myTable.fnFilter($(this).val());
					}
				});
			});
</script>
</head>
<body id="dt_example">
	<div id="content">
		<div id="wrapper">
			<div style="" id="titletxt">
				<h3>Prepare Discharge Advice</h3>
			</div>
			<form id="searchForm" name="searchForm"
				action="doctorWorkListAction.do" method="post">
				<div id="container">
					<div id="demo_jui">
						<table id="initiatePatient" class="display" width="100%">
							<thead>
								<tr>
									<th>Admission Date</th>
									<th>Encounter Id</th>
									<th>Patient Id</th>
									<th>Patient Name</th>
									<th>Gender</th>
									<th>Attending Doctor</th>
									<th>Speciality</th>
									<th>Nursing Station</th>
									<th>Room</th>
									<th>Bed</th>
									<th>Medical Discharge Id</th>
									<th>Medical Discharge Date</th>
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
			</form>
		</div>
	</div>
</body>