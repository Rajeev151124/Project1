<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%%>
	<head>
	<style>
                .tblFooters {
					FONT-WEIGHT: normal; BACKGROUND: #d3dce3; COLOR: #000000
				}
		        .nonPayable {
					color: #FFB6C1;
					background-color: LightPink;
					font-weight: bold;
				}
	</style>
		<script type="text/javascript">
	       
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
				//autorefresh
                //grid_refresh();
			});
			
			function grid_refresh() {
				//alert("grid");
				let fromDate=	document.getElementById("fromDate").value;
				let toDate	=	document.getElementById("toDate").value;
				//$('#commentRow').hide();
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable( {
													"fnDrawCallback": function() {
														// after table is redrawndo something here
														document.getElementById("patientId").value	=	"";
														document.getElementById("episodeId").value	=	"";
														document.getElementById("processId").value	=	"";
													},
													"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
														if (aData[13] == "0") {
															$('td', nRow).css("color", "#000");
														}else{
															$('td', nRow).css("background-color", "#FFB6C1");
														}  
													},
													"bServerSide": true,
													"sAjaxSource": "pharmacyWorkListAction.do?dispatch=search&fromDate="+fromDate+"&toDate="+toDate+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{ "sName": "Sno","bVisible":false},
																	{ "sName": "date" },
																	{ "sName": "patient_Id" },
																	{ "sName": "patient_name"},
																	{ "sName": "episode_Id"},
																	{ "sName": "prescribed_by"},
																	{ "sName": "indented_by"},
																	{ "sName": "Patient_Category"},
																	{ "sName": "orderId",bVisible:false },
																	{ "sName": "patientStatus",bVisible:false },
																	{ "sName": "remarks",bVisible:false },
																	{ "sName": "doctorId" , bVisible:false  }
																 ]
								} );
				//setTimeout(grid_refresh, 240000); // schedule next refresh after 15sec
			}
			//IPD 
			
			function grid_refreshIPD() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;

				//$('#commentRow').hide();
				var ipdTable1 = $("#ipdPatient").dataTable();
				ipdTable1.fnDestroy();
				ipdTable		=	$("#ipdPatient").dataTable( {
													"fnDrawCallback": function() {
														// after table is redrawndo something here
														//$('#commentRow').hide();
														document.getElementById("patientId").value	=	"";
														document.getElementById("episodeId").value	=	"";
														document.getElementById("processId").value	=	"";
													},
													"bServerSide": true,
													"sAjaxSource": "pharmacyWorkListAction.do?dispatch=searchIPD&fromDate="+fromDate+"&toDate="+toDate+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{ "sName": "Sno","bVisible":false},
																	{ "sName": "patient_Id"},
																	{ "sName": "patient_name"},
																	{ "sName": "episode_Id"},
																	{ "sName": "prescribed_by"},
																	{ "sName": "indented_by"},
																	{ "sName": "patient_category"},
																	{ "sName": "floor_NS"},
																	{ "sName": "room_Bed"},
																	{ "sName": "generated_datetime"},
																	{ "sName": "age","bVisible":false},
																	{ "sName": "orderId","bVisible":false},
																	{ "sName": "generated_datetime","bVisible":false},
																	{ "sName": "payer","bSortable":false},
																	
																 ],
																 "fnRowCallback": function( nRow, aData, iDisplayIndex ) {
																// alert('fff'+aData[13])
																	 if (aData[15] == "1") {
																        	$('td', nRow).css("background-color", "#FFB6C1");
																		}else{
																			$('td', nRow).css("color", "#000");
																		}
																}
									} );
				//setTimeout(grid_refreshIPD, 240000); // schedule next refresh after 15sec
			}
			/*--row click event to capture row value which is invisible--*/
			$('#patient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); 
				/*assign a value to display*/
				if ( aData!= null ) {  
                  //alert(aData[10]);
					 if(aData[13]!="" && aData[13]=="1"){
	                    	document.getElementById("billingType").value = "On Payment";
	                    }else{
	                    	document.getElementById("billingType").value = "Free of Cost";
	                    }
					document.getElementById("generatedDate").value		=	aData[1];
					document.getElementById("patientId").value			=	aData[2];
					document.getElementById("patientName").value		=	aData[3];
					document.getElementById("episodeId").value			=	aData[4];
					document.getElementById("prescribedBy").value		=	aData[5];
					document.getElementById("indentedBy").value			=	aData[6];
					document.getElementById("orderID").value			=	aData[8];
					document.getElementById("patientStatus").value		=	aData[9];
					document.getElementById("patientCategory").value	=	aData[7];
					document.getElementById("remarks").value			=	aData[10];
					document.getElementById("doctorId").value			=	aData[11];
					document.getElementById("materialGrpSPID").value	=	aData[12];
					document.searchForm.dispatch.value					=	'displayForOutPatient';
					$('#searchForm').trigger('submit');
				}
			});
			//IPD
			/*--row click event to capture row value which is invisible--*/
			$('#ipdPatient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(ipdTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = ipdTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData ) {  // null if we clicked on title row
					 if(aData[15]!="" && aData[15]=="1"){
	                    	document.getElementById("billingType").value = "On Payment";
	                    }else{
	                    	document.getElementById("billingType").value = "Free of Cost";
	                    }
					document.getElementById("patientId").value			=	aData[1];
					document.getElementById("patientName").value		=	aData[2];
					document.getElementById("episodeId").value			=	aData[3];
					document.getElementById("prescribedBy").value		=	aData[4];
					document.getElementById("indentedBy").value			=	aData[5];
					document.getElementById("patientCategory").value	=	aData[6];
					document.getElementById("floorNS").value			=	aData[7];
					document.getElementById("roomBed").value			=	aData[8];
					document.getElementById("generatedDate").value		=	aData[9];
					document.getElementById("age").value				=	aData[10];
					document.getElementById("orderID").value			=	aData[11];
					document.getElementById("epiPayer").value			=	aData[12];
					document.searchForm.dispatch.value					=	'displayExternalIPD';		
					$('#searchForm').trigger('submit');
				}
			});
			//Emergency Patients
			
			function grid_refreshEmg() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;

				var emgTable1 = $("#emgPatient").dataTable();
				emgTable1.fnDestroy();
				emgTable		=	$("#emgPatient").dataTable( {
													"fnDrawCallback": function() {
														// after table is redrawndo something here
														document.getElementById("patientId").value	=	"";
														document.getElementById("episodeId").value	=	"";
														document.getElementById("processId").value	=	"";
													},
													"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
														if (aData[11] == "0") {
															$('td', nRow).css("color", "#000");
														}else{
															$('td', nRow).css("background-color", "#FFB6C1");
														}  
													},
													"bServerSide": true,
													"sAjaxSource": "pharmacyWorkListAction.do?dispatch=searchEmg&fromDate="+fromDate+"&toDate="+toDate+"",
													"bProcessing": true,
													"sPaginationType": "full_numbers",
													"bJQueryUI": true,
													"aoColumns": [	{ "sName": "Sno",bVisible:false },
																	{ "sName": "patient_Id"},
																	{ "sName": "patient_name"},
																	{ "sName": "episode_Id"},
																	{ "sName": "prescribed_by"},
																	{ "sName": "indented_by"},
																	{ "sName": "patient_category"},
																	{ "sName": "floor_NS"},
																	{ "sName": "room_Bed"},
																	{ "sName": "generated_datetime"}
																	//{ "sName": "age",bVisible:false },
																	//{ "sName": "orderId",bVisible:false }
																 ]
								} );
				//setTimeout(grid_refreshEmg, 240000); // schedule next refresh after 15sec
			}
			
			/*--row click event to capture row value which is invisible--*/
			$('#emgPatient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(emgTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = emgTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
				if(aData[12]!="" && aData[12]=="1"){
	                    	document.getElementById("billingType").value = "On Payment";
	                    }else{
	                    	document.getElementById("billingType").value = "Free of Cost";
	                    }
					document.getElementById("patientId").value			=	aData[1];
					document.getElementById("patientName").value		=	aData[2];
					document.getElementById("episodeId").value			=	aData[3];
					document.getElementById("prescribedBy").value		=	aData[4];
					document.getElementById("indentedBy").value			=	aData[5];
					document.getElementById("patientCategory").value	=	aData[6];
					document.getElementById("floorNS").value			=	aData[7];
					document.getElementById("roomBed").value			=	aData[8];
					document.getElementById("generatedDate").value		=	aData[9];
					document.getElementById("age").value				=	aData[10];
					document.getElementById("orderID").value			=	aData[11];
					document.searchForm.dispatch.value					=	'displayExternalEmg';
					$('#searchForm').trigger('submit');
				}else{
					
				}
			});
			
			
			
			
			
			
			$('#confirm').live('click', function (event) {
				document.searchForm.dispatch.value	=	'confirmdrugs';
				$('#searchForm').trigger('submit');
			});
			
			$('#search').live('click', function (event) {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					grid_refresh();	
					grid_refreshIPD();
					grid_refreshEmg();
				}
			});
			/* Ajax Data grid*/
			 function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			    $("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				
				$(function() {
				// grab the button and assign event
				//$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();//OPD
						grid_refreshIPD()//IPD
						grid_refreshEmg(); //EMG				
					}
				//});
				});
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%	String remarksss = "";
					if(request.getParameter("remarks")!=null && !request.getParameter("remarks").equals("")) { 
						remarksss = request.getParameter("remarks"); %>
				<%	 }  %>
				<%  if(request.getParameter("patientStatus")!=null && request.getParameter("patientStatus").toString().equalsIgnoreCase("Inactive")){ %>
					$('#blockedId').html("<marquee width='100%' id='marque'></marquee>");
					document.getElementById("marque").textContent = "This Patient is Blocked... Remarks:"+'<%=remarksss%>';
					<%	     } %>
				<%		if(request.getAttribute("status")!=null){
							String status=(String)request.getAttribute("status");%>
							jQuery.blockUI( {
								theme:     true,
								title:    'OP Pharmacy Woklist',
								message:  '<%=status%>',
								timeout:   2000
							});
				<%		}	%>
				
				var myTable=$('#patient').dataTable();			  
					  $('.dataTables_filter input')
						.unbind('keyup change')
						.bind('keyup change', function(e){
							if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
								jQuery.blockUI({ 
									theme:     true, 
									title:    'OP pharmacy work list', 
									message:  'Special symbols are not allowed', 
									timeout:   2000 
								});
								$(this).val("");
								return false;
							}else {
								myTable.fnFilter($(this).val());
							}
						});
			});
			
			$(function(){
			  var myTable=$('#ipdPatient').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'IP Pharmacy Worklist', 
							message:  'Special symbols are not allowed', 
							timeout:   2000 
						});
						$(this).val("");
						return false;
					}else {
						myTable.fnFilter($(this).val());
					}
				});
			});
				$(function(){
			  var myTable=$('#emgPatient').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Emergency Worklist', 
							message:  'Special symbols are not allowed', 
							timeout:   2000 
						});
						$(this).val("");
						return false;
					}else {
						myTable.fnFilter($(this).val());
					}
				});
			});
			function refresh(){
				grid_refresh();
				grid_refreshIPD();
				grid_refreshEmg();
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>External pharmacy Issue</h3>
				</div>
				<div id="blockedId" style="background: rgb(96, 146, 195) none repeat scroll 0% 0%; color: rgb(255, 255, 255); font-weight: 700; font-size: small;"></div>
				<form id="searchForm" name="searchForm" action="pharmacyWorkListAction.do" method="post">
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
							
							<table width="100%">
								<tbody>
								<tr>
							<td colspan="2">
								<table width="20%">
									<tr class="tblFooters">
										<td class="tblFooters" align="left"></td>&nbsp;&nbsp;
										<td align="right"class="nonPayable">&nbsp;&nbsp;</td>
										<td align="left">Payable</td>
									</tr>
								</table>
							</td>
						    </tr>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>OPD Patients</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
						</div>
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th style="display : none">SNo</th>
										<th>Date/Time</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Episode Id</th>
										<th>Prescribed By</th>
										<th>Indented By</th>
										<th>Patient Category</th>
										<th style="display : none">Drug ID</th>
										<th>Patient Status</th>
										<th>Remarks</th>
										<th>doctorId</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
						<div id="demo_jui">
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
									    <th style="display : none">S.No</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Episode Id</th>
										<th>Prescribed By</th>
										<th>Indented By</th>
										<th>Patient Category</th>
										<th>Floor/NS</th>
										<th>Room/Bed</th>
										<th>Date/Time</th>
										<th>Age</th>
										<th>OrderId</th>
										<th>PharmacyStatus</th>
										<th>Payer</th>
									</tr>
								</thead>
								<tbody>
								</tbody>
							</table>
						</div>
						<div>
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
									<th style="display:none">Sno</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>Episode Id</th>
										<th>Prescribed By</th>
										<th>Indented By</th>
										<th>Patient Category</th>
										<th>Floor/NS</th>
										<th>Room /Bed</th>
										<th>Date</th>
										<th style="display:none">Age</th>
										<th style="display:none">OrderId</th>
									</tr>
								</thead>
								<tbody>
								</tbody>
							</table>
						</div>
					</div>

					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
					<input type="hidden" name="processId" id="processId"/>
					<input type="hidden" name="orderID" id="orderID"/>
					<input type="hidden" name="patientName" id="patientName"/>
					<input type="hidden" name="clinicalRecordId" id="clinicalRecordId"/>
					<input type="hidden" name="drugName" id="drugName"/>
					<input type="hidden" name="drugId" id="drugId"/>
					<input type="hidden" name="prescribedBy" id="prescribedBy"/>
					<input type="hidden" name="age" id="age"/>
					<input type="hidden" name="quantity" id="quantity"/>
					<input type="hidden" name="floor" id="floor"/>
					<input type="hidden" name="nursingStation" id="nursingStation"/>
					<input type="hidden" name="room" id="room"/>
					<input type="hidden" name="bed" id="bed"/>
					<input type="hidden" name="time" id="time"/>
					<input type="hidden" name="date" id="date"/>
					<input type="hidden" name="reasonForChange" id="reasonForChange"/>
					<input type="hidden" name="serviceRenderedId" id="serviceRenderedId"/>
					<input type="hidden" name="generatedDate" id="generatedDate"/>
					<input type="hidden" name="indentedBy" id="indentedBy"/>
					<input type="hidden" name="patientCategory" id="patientCategory"/>
					<input type="hidden" name="floorNS" id="floorNS"/>
					<input type="hidden" name="roomBed" id="roomBed"/>
					<input type="hidden" name="changedQuantity" id="changedQuantity"/>
					<input type="hidden" name="patientStatus" id="patientStatus"/>
					<input type="hidden" name="remarks" id="remarks"/>
					<input type="hidden" name="doctorId" id="doctorId"/>
					<input type="hidden" name="epiPayer" id="epiPayer"/>
					<input type="hidden" name="materialGrpSPID" id="materialGrpSPID"/>
					<input type="hidden" name="billingType" id="billingType"/>
				</form>
			</div>
		</div>
	</body>