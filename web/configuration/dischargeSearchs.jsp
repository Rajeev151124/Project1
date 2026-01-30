<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.text.SimpleDateFormat"%>
<% UserProfilesTbl user			=	(UserProfilesTbl)session.getAttribute("LoginDetails");
   Integer empTypeId			=	user.getEmpDetailsTbl().getMasterEmpTypeTbl().getEmpTypeId();
   %>
<head>
<script>
<% SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy"); %>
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
			
			
			
			$(function() {
		var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
		previousValue = "";
		$( "#patientID" ).autocomplete({
			minLength: 3,
			source : "ajaxAction.do?dispatch=searchDischargeSummaryPatientWiseReceipts",
			open: function(event, ui) {
				$(this).autocomplete("widget").css({
					"width": 600
				});					
				},
			select: function( event, ui ) {
				$(" #patientID ").val( ui.item.id );
				document.getElementById("patientID").readOnly=false;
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
			.append( "<a>" + item.id + "-" + item.name + "-" + item.episode+ "-" + item.gender+ "-" +item.newDischargeSummaryId + "-" + item.dischargeType+ "-" + item.dischargeDesc+"- " +item.dischargeSumDate + "</a>" )
			.appendTo( ul );
			
		};	
		
	});
			//on behalf of chagnging the---> saveDischargeSummary.do its getting this kind of Error
			//saveDischargeSummaryAction.do its getting the Grid data 
			function getInitiateDischargePatients() {
				document.getElementById('container').style.display='table';
				var opdTable1 = $("#initiatePatient").dataTable();
				var fromDate=	document.getElementById("fromDate").value;
			    var toDate	=	document.getElementById("toDate").value;
				var patId=document.getElementById("patientID").value;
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
													"sAjaxSource": "saveDischargeSummaryNewAction.do?dispatch=searchInitiatePatientsDischargeSummary&fromDate="+fromDate+"&toDate="+toDate+"&patientID="+patId+" ",
													//"sAjaxSource": "paWorkListAction.do?dispatch=paSearch&deptId="+deptId+"&docId="+docId+"&fromDate="+fromDate+"&toDate="+toDate+"&patId="+patId+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{ "sName": "sl_no"},
																	{ "sName": "pat_id"},
																	{  "sName": "enc_id"},
																	{ "sName": "first_name"},
																	{ "sName": "gender"},
																	{ "sName": "atten_doc"}, 
																	{ "sName": "speciality"},
																	{ "sName": "nurse_unit"},
																	{ "sName": "room"},
																	{ "sName": "bed"},
																	{ "sName": "med_dis_id"},
																	{ "sName": "med_dis_date"},
																	{ "sName": "discharge_summary_id"},
																	{ "sName": "discharge_summary_date"},
																	{ "sName": "discharge_type",bSortable:false}
																 ]
								} );
				//for Hiding the discharge_type/Patient Condition
				opdTable.fnSetColumnVis( 14, false,false );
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
			// double clik function 
			$("#initiatePatient tbody tr").live('click',function (event) {
				var aData = opdTable.fnGetData(this); // get datarow
				//<!--var empType=<%=empTypeId%>; this empTypeId was coming from Java Side -->
				var empType=<%=empTypeId%>;
				//var empType=1083;
				//assign a value to display
				if (null != aData) {  // null if we clicked on title row
				//alert("--------------"+JSON.stringify(aData));
				//alert(JSON.stringify(aData[10]));
					if(aData[12]!=''){//if the patient want to discharge and again edit so ,based on emp id then only this block was executed
					//alert("----------"+JSON.stringify(aData[10]));
						//if(empType==1083 || empType==1090){
							var url='searchDischargeSummaryNew.do?dispatch=searchDischargeSummaryDisplay&dischargeId='+aData[12]+'&medicalDischargeId='+aData[10];
							var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
						/* }else{
							jQuery.blockUI({ 
								theme:     true, 
								title:    'Search Discharge Summary', 
								message:  'You are not authorize for cancellation.Please contact billing department', 
								timeout:   2000 
							});
						} */
					}else{
						alert("save details first");
						//Based on the URL patId aData[1]+'&episodeId='+aData[2]; the Banner Data also coming to the Pic
						//in this URL searchDischargeSummary.do for if are click any patient or name on that screen its move next screnn or page
						//due to dischatge_type/patientCondition not available from episodedetailsTbl so we have to pass though the URL Bar 
						//var url='searchDischargeSummaryNew.do?dispatch=searchDischargeDetails&patientId='+aData[1]+'&episodeId='+aData[2];
						//+'&dischargeType='+aData[14];
						//var targetWin = window.open(url, '_blank', 'scrollbars=1,resizable=1,width=1000,height=580,left=0,top=0');
					}
				}
			});
			
			/* Ajax Data grid*/
			var opdTable;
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
			//search button for ClickFun
			
			
		</script>
		</head>
			<body id="dt_example">
						<div id="content">
						<div id="wrapper">
						<div style="" id="titletxt">
						<h3> SEARCH DISCHARGE SUMMARY:</h3>
						</div>
			<form id="searchForm" name="searchForm" action="saveDischargeSummaryNewAction.do" method="post"> 
				<table>
				<tr>
				<% 	Date d= new Date();
								String currDate=sdf1.format(d);%>
				<td id="fromDateLbl">From Date<span id="frmDt" class="mandatory">*</span></td>
									<td id="fromDateTxt">
										<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;"  value="<%=currDate%>" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
									<!--	<input type="hidden" name="frDate" id="frDate"/>-->
									</td>
									<input type="hidden" name="frTime" id="frTime"/></td>
									<td id="toDateLbl">To Date<span  id="toDte" class="mandatory">*</span></td>
									<td id="toDateTxt">
										<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" value="<%=currDate%>" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
									<!--	<input type="hidden" name="tDate" id="tDate"/>	-->
									
									<td align=right>Patient ID</td>
									<td>  
										<input type="text" id="patientID" name="patientID" style="background-color: #ECF6C3;" class="input_field_medium"></input>
										
									</td>
									
									<th class="tblFooters" align="right" colspan="2">
									<!--	<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('printOPDReports')" />-->
										<input type="button" id="disSummarySearch" name="disSummarySearch" value="Search" onclick="getInitiateDischargePatients()"/>
										<input type="hidden" id="dispatch" name="dispatch" />
										<input type="Reset" name="reset" id="reset" value="Reset">
									</th>
									</td>
									
									
				</tr>
				</table>
				<div id="container" style="display:none; width: 100%;" >
					<div id="demo_jui">
						<table id="initiatePatient" class="display" width="100%">
							<thead>
								<tr>
								 <th>SL.No </th> 
									<th>Patient Id</th>
									<th>Encounter Id</th>
									<th>Patient Name</th>
									<th>Gender</th>
									<th>Attending Doctor</th>
									<th>Speciality</th>
									<th>Nursing Station</th>
									<th>Room</th>
									<th>Bed</th>
									<th>Medical Discharge Id</th>
									<th>Medical Discharge Date</th>
									<th>Discharge Summary Id</th>
									<th>Discharge Summary Date</th>
									<th>Patient Condition</th>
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
				<input type="hidden" name="dischargeType" id="dischargeType" />
			</form>
		</div>
	</div>
</body>