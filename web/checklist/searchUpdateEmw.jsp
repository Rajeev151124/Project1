<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<% UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   Integer empTypeId			=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
   %>
   	<%@ page import="java.util.Date"%>
	<%@ page import="java.text.SimpleDateFormat" %>
	<%SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	Date d = new Date();
	String currDate=sdf.format(d);%>
<head>
<script>
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
			var oTable;
			function gridRefresh(){
			var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#initiatePatient").dataTable();
				oTable1.fnDestroy();
				//var opdTable1 = $("#initiatePatient").dataTable();
				//opdTable1.fnDestroy();
				oTable	=	$("#initiatePatient").dataTable( {
								"aLengthMenu": [ [10, 50, 100, 1000], [10, 50, 100, "ALL"]],
								"bServerSide": true,
								"sAjaxSource": "saveLcrAction.do?dispatch=searchEssesMed&fromDate="+fromDate+"&toDate="+toDate,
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
																	{ "sName": "med_dis_date",bSortable:false},
																	{ "sName": "med_dis_id"},
																 ]
								
							});
							oTable.fnSetColumnVis( 0, false, false );
			}
				$('#search').live('click', function (event) {
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				document.getElementById('initiatePatient').style.display='table'
				
				gridRefresh();
			}
		});
				/* opdTable		=	$("#initiatePatient").dataTable( {
													
													"bServerSide": true,
													"sAjaxSource": "saveLcrAction.do?dispatch=searchEssesMed",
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
			 */
			/*--row click event to capture row value which is invisible--*/
			$('#initiatePatient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
			$("#initiatePatient tbody tr").live('click',function (event) {
				var aData = oTable.fnGetData(this); // get datarow
				var empType=<%=empTypeId%>;
				document.getElementById('essMedId').value=aData[1];
				document.getElementById('aed').value=aData[2];
				//assign a value to display
				if (null != aData) {  // null if we clicked on title row
					/* //alert("Gopi");
						var url='initiateSaveEmwAction.do?dispatch=searchEssenMedData&aed='+aData[2]+'&essMedId='+aData[1];
						var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;'); */
						document.searchForm.dispatch.value	=	'searchEssenMedData';
					$('#searchForm').trigger('submit');
					}
			});
			
			/* Ajax Data grid*/
			$(document).ready(function () {
					$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$('#fromDate').val('<%=currDate%>');
				$('#toDate').val('<%=currDate%>');
				gridRefresh();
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
				<h3>Essential Medical Ware Worklist</h3>
			</div>
			<form id="searchForm" name="searchForm"
				action="searchUpdateEmwAction.do" method="post">
				<div id="container">
					<div id="demo_jui">
					<table>
						<td>From Date<span class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" readOnly  name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>To Date<span class="mandatory">*</span></td>
									<td><input type="text" id="toDate" readOnly  name="toDate" class="input_field_medium validate[required,custom[custdate],future1[#fromDate],past[now]] text-input datepicker" /></td>
						<td align="right"><input type="button" id="search" name="search" value="Search" /></td>
						<td><input type="hidden" id="exportToExcel" name="exportToExcel"  value="Excel" align="left" style="text-align: right;float:right;margin-left:1431px;" onclick="exportToExcelFun()"></td>
						</table>
						<table id="initiatePatient" class="display" width="100%">
							<thead>
								<tr>
									<th>Essential Medical Date</th>
									<th>Essential Medical Id</th>
									<th>Aed</th>
									<th>Nebulization</th>
									<th>Cardiac Monitor</th>
									<th>Steam Inhaler</th>
									<th>Suction apparatus</th>
									<th>Glucometer Kit</th>
									<th>Pulse Oximter</th>
									<th>Weighting Machine</th>
									<th>Portable Oxygen Kit</th>
									<th>Generated Date</th>
									<th>Location</th>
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
				<input type="hidden" name="essMedId" id="essMedId" />
				<input type="hidden" name="aed" id="aed" />
			</form>
		</div>
	</div>
</body>