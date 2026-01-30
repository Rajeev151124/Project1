<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<head>
<style>
a.right {
   display: inline-block;
   text-align: right;
   width: 88%;
   }
   .butStyle{
margin:0;background: #bebebe;border: 1px solid #000000;
}
.butStyle:hover{
background: #ff0202;
}
</style>
<script>
		<% SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy"); %>
	</script>
<script type="text/javascript">

			$(function() {
				$('#fromDate').datepicker({
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				$('#toDate').datepicker({
					minDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
				});
				
			$(function() {
				
			});
			var opdTable;
			var ipdTable;
			//var emgTable;
			function getOPDPatients() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var opdTable1 = $("#opdPatient").dataTable();
				opdTable1.fnDestroy();
				opdTable		=	$("#opdPatient").dataTable( {
													
													"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
									
													},
													"bServerSide": true,
													"sAjaxSource": "futureAppointSearchAction.do?dispatch=futureAppointmentSearch&fromDate="+fromDate+"&toDate="+toDate+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	
																	{ "sName": "tokenNo" },
																	{ "sName": "pat_id"},
																	{ "sName": "first_name"},
																	{ "sName": "age",bSortable:false},
																	{ "sName": "gender"},
																	{ "sName": "episode_Id"},
																	{ "sName": "action"},
																	{ "sName": "status"},
																	{ "sName": "epd_status"},
																	{
													
						   "fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
							var dateString = oData[4]; // Oct 23
							const [day, month, year]=dateString.split('/');
							const dateObj = new Date(+year, +month - 1, +day);
							var today = new Date();
							var b = ''; //if(dateObj>=today){
                            if(dateObj>=today ){
                               b=$('<button id="createOpButton" style="margin:0;" disabled>Create OP Visit</button>');
								 }else if (oData[12]=='TP'){
												b=$('<button id="createOpButton" style="margin:0;" disabled>Create OP Visit</button>');
										}else{
											b=$('<button id="createOpButton" style="margin:0;" >Create OP Visit</button>');
                                        }														
															b.button();
															b.on('click',function(){
															//alert("===h========="+oData[0]+"========"+oData[6]);
															document.getElementById('shedulingId').value = oData[0];
															document.searchForm.dispatch.value	=	'createOPVisit';
															$("#searchForm")[0].submit();
															window.location.href = "episode.do?shedulingId="+document.getElementById('shedulingId').value+"&type=createOPVisit";
                                                        //appointmentPrint1(oData[0]);
														return false;
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
																	
																 ]
								} );
				setTimeout(getOPDPatients, 240000); // schedule next refresh after 15sec
			}
			
			$("#opdPatient tbody tr").live('click',function (event) {
				$(opdTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				
				var aData = opdTable.fnGetData(this); 
				if (null != aData) {  
						getOPDPatients();
						
				}
			});
			
			$(document).ready(function () {
				getOPDPatients();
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
		/*  $('#search').live('click', function (event) {
			var flag=$("#searchForm").validationEngine('validate');
				if(flag){
					getOPDPatients();
				}
			});  */
      
           function searchRec(){
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					getOPDPatients();	
				}
			} 
      
		function refresh(){
				getOPDPatients();
			}
			function walkInfunc(){
				window.location.href = "episode.do";
			}
				
</script>
</head>
<body id="dt_example">
	
	<div id="content">
		<div id="wrapper">
			<div style="width:100%" id="titletxt">
				<h3><a class="right" href="javascript:void(0);" onclick="walkInfunc()" >Walk-In</a></h3>
			
			</div>
			<form id="searchForm" name="searchForm"
				action="futureAppointSearchAction.do" method="post">
				<div id="container">
				<div>
							<table>
								<tr>
								<% 	Date d= new Date();
								String currDate=sdf1.format(d);%>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],future[now]] text-input datepicker"  value="<%=currDate%>"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate"  class="input_field_medium validate[required,custom[custdate],future[#fromDate]] text-input datepicker" value="<%=currDate%>"/></td>
									<td><input type="button" id="search" name="search" value="Search"  onClick="searchRec()" /></td>
								</tr>
							</table>
						</div>
					<div id="demo_jui">
						<table width="100%">
							<tbody>
								<tr align="left">
									<td>
										<fieldset class="step">
											<legend>Future Appointments Search</legend>
										</fieldset>
									</td>
								</tr>
							</tbody>
						</table>
						<table id="opdPatient" class="display" >
							<thead>
								<tr>
									<th>Scheduling ID</th>
									<th>PatientID</th>
									<th>Patient Name</th>
									<th>Mobile No</th>
									<th>Schedule Date</th>
									<th>From Time</th>
									<th>To Time</th>
									<th>Doctor Name</th>
									<th>Department</th>
									<th style="width:12%"></th>
									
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
				<input type="hidden" name="shedulingId" id="shedulingId"/>
				<input type="hidden" name="referralId" id="referralId"/>
			</form>
		</div>
	</div>
	<ul id="myMenu" class="contextMenu">
		<li><a href="#secondaryTriage">Secondary Triage Details</a></li>
		<li><a href="#patientChart">Patient Chart</a></li>
		<li><a href="#erCheckOut">ER Check Out</a></li>
	</ul>
</body>