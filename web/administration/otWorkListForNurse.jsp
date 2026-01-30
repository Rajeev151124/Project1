<%@ page import="java.util.Date"%>
	<head>
		<script type="text/javascript">
		
			$(function() {
				grid_refresh();
			});
			
			$(function() {
				$('#fromDate').datepicker({ 
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+100",
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					changeMonth: true,
					changeYear: true,
					yearRange: "-100:+100",
					dateFormat: 'dd/mm/yy',
				});
			});
			
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "otnWorkListAction.do?dispatch=otWorklistSearchForOTNurse&fromDate="+fromDate+"&toDate="+toDate,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aoColumns": [	{  "sName": "Id",bVisible:false },
													{ "sName": "patId" },
													{ "sName": "pat_name"},
													{ "sName": "episodeId"},
													{ "sName": "Age"},
													{ "sName": "Gender"},
													{ "sName": "Diagnosis"},
													{ "sName": "Procedure"},
													{ "sName": "Speciality"},
													{ "sName": "Surgeon"},
													{ "sName": "Anesthesiologist"},
													{ "sName": "Anesthesia Type"},
													{ "sName": "Estimated Time"},
													{ "sName": "Action"},
													{ "sName": "Episode Date"},
													{ "sName": "status",bVisible:false},
													{ "sName": "valdata",bVisible:false},
													{ "sName": "addSurgeon"},
													{ "sName": "addAnastic"}
												 ],
									/*"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
										$(nRow).children().each(function(index, td) {							
													if(index ==13)  {
														console.log("ot init-------"+$(td).html());
														if ($(td).html() == "OT Initiated") {
															$('#myMenu').disableContextMenuItems('#a');
														}else{
															$('#myMenu').enableContextMenuItems('#cut,#copy');
														}	
													}
										});                       
										return nRow;
									},*/
									"fnDrawCallback": function () {
										//$('#patient tr').on('mouseover', function () {
										$('#patient tr').on('click', function () {
											var data = "";
											if ( typeof oTable != 'undefined' ) {
												data=oTable.fnGetData(this);
												if(data!=null){
													//data[13] does not depend on hidden field. count start from 0(include hidden) only.
													
													if(data[13]=="Nursing Documentation"){
														$('#myMenu').enableContextMenuItems('#preOpCheck,#preOpNotes,#contProcedure');
														$('#myMenu').disableContextMenuItems('#swabCount,#surSafetyCheck,#intraOpNotes,#postOpCheck,#postOpNotes,#aldreteScore,#bloodTrans');	
													}else if(data[13]=="Check In OR") {
														$('#myMenu').enableContextMenuItems('#preOpCheck,#swabCount,#preOpNotes,#surSafetyCheck,#intraOpNotes,#bloodTrans,#contProcedure');
														$('#myMenu').disableContextMenuItems('#postOpNotes,#aldreteScore,#postOpCheck');
													}else if(data[13]=="Check Out From OR") {
														$('#myMenu').enableContextMenuItems('#preOpCheck,#swabCount,#preOpNotes,#surSafetyCheck,#intraOpNotes,#bloodTrans,#postOpCheck,#postOpNotes,#aldreteScore');
														$('#myMenu').disableContextMenuItems('#contProcedure');
													}else{
														$('#myMenu').disableContextMenuItems('#preOpCheck,#swabCount,#preOpNotes,#surSafetyCheck,#intraOpNotes,#bloodTrans,#postOpCheck,#postOpNotes,#aldreteScore,#contProcedure');
													}
												}
											};
											$(this).contextMenu({
												menu: 'myMenu',
												data:data
											}, 
											function (action, el, pos, data) {
												if(action=="preOpNotes"){
													var url='otNurseWorkListAction.do?dispatch=displayPreOpNursingNotes&otWorklistId='+data[0];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="intraOpNotes"){
													var url='otNurseWorkListAction.do?dispatch=displayIntraOpNursingNotes&otWorklistId='+data[0];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="postOpNotes"){
													var url='otNurseWorkListAction.do?dispatch=displayPostOpNursingNotes&otWorklistId='+data[0];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="swabCount"){
													var url='otNurseWorkListAction.do?dispatch=displaySwabCount&otWorklistId='+data[0];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="preOpCheck"){
													var url='otNurseWorkListAction.do?dispatch=displayPreOpCheckList&otWorklistId='+data[0];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="postOpCheck"){
													var url='otNurseWorkListAction.do?dispatch=displayPostOpCheckList&otWorklistId='+data[0];
													var targetWin = window.open(url,'blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="surSafetyCheck"){
													var url='otNurseWorkListAction.do?dispatch=displaySurgicalSafetyCheckList&otWorklistId='+data[0];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="aldreteScore"){
													var url='otNurseWorkListAction.do?dispatch=displayAldreteScore&otWorklistId='+data[0];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="bloodTrans"){
													var url='otNurseWorkListAction.do?dispatch=displayBloodTransfusionForm&otWorklistId='+data[0];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="clinicalNote"){
													var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+data[1]+'&episodeId='+data[3];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="contProcedure"){
													var url='otNurseWorkListAction.do?dispatch=displayContinuousProcedureForm&otWorklistId='+data[0];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
											});
										});
										/* $('#patient tr').on('mouseout', function (e) {
											$(".contextMenu").hide();
										}); */
									}

								} ).makeEditable({
									sUpdateURL: "otnWorkListAction.do?dispatch=paSearchUpdate",
									"aoColumns": [
										null,
										null,
										null,
										null,
										null,
										null,
										null,
										null,
										null,
										null,
										null,
										null,
										{
											tooltip: 'Double Click to change status of patient',
											loadtext: 'loading...',
											type: 'select',
											onblur: 'cancel',
											submit: 'Ok',
											data: '{"OT Initiated":"OT Initiated","Patient Arrived":"Patient Arrived","Nursing Documentation":"Nursing Documentation","Check In OR":"Check In OR","Check Out From OR":"Check Out From OR","Check Out From Recovery Room":"Check Out From Recovery Room"}',
                						}
									]
								});
				$('#patient tr').live('mouseover', function () {
					var data = "";
					if ( typeof oTable != 'undefined' ) {
						data=oTable.fnGetData(this);
						if(data!=null){
							var sTitle;
							var time = data[16].split(",");
							if(time[0]=='empty'){
								time[0]="Not Done";
							}
							if(time[1]=='empty'){
								time[1]="Not Done";
							}
							if(time[2]=='empty'){
								time[2]="Not Done";
							}
							if(time[3]=='empty'){
								time[3]="Not Done";
							}
							if(time[4]=='empty'){
								time[4]="Not Done";
							}
							if(time[5]=='empty'){
								time[5]="Not Done";
							}
							if(time[6]=='empty'){
								time[6]="Not Done";
							}
							if(time[7]=='empty'){
								time[7]="Not Done";
							}
							if(time[8]=='empty'){
								time[8]="Not Done";
							}
							sTitle="Pre Operative CheckList:"+"  "+ time[0]+"\nPreOp Nursing Notes:"+"  "+ time[1]+"\nSwab Count Form:"+"  "+ time[2];
							sTitle=sTitle+"\nSurgical Safety CheckList:"+"  "+ time[3]+"\nIntraOp Nursing Notes:"+"  "+ time[4]+"\nPost Operative CheckList:"+"  "+ time[5];
							sTitle=sTitle+"\nPostOp Nursing Notes:"+"  "+ time[6]+"\nAldrete Score:"+"  "+ time[7]+"\nBlood Transfusion Record Form:"+"  "+ time[8];
							this.setAttribute( 'title', sTitle );
							//this.setAttribute('style', "white-space: pre-line;");
						}	
					}
				} );
				oTable.$('tr').tooltip( {
					"delay": 0,
					"track": true,
					"fade": 250
				} );				
				document.getElementById("otId").value	=	"";				
				//setTimeout(grid_refresh, 240000); // schedule next refresh after 15sec
			}
			
			
			$('#patient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("otId").value	=	aData[0];
				}
			});
			
			$('#notes').live('click', function (event) {
				if(document.getElementById("otId").value==""){
					jQuery.blockUI( { 
			            theme:     true, 
			            title:    'OT WorkList', 
			            message:  'Select Patient First', 
			            timeout:   2000 
			        });
					return false;
				}
				var id= document.getElementById("otId").value;
				var url='otNotesView.jsp?otWorklistId='+id;
				var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
			});
			
			function MM_openBrWindow(theURL,winName,features) {
				targetWin = window.open(theURL,winName,features);
				targetWin.focus();
			}
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status")!=null){
					String status=(String)request.getAttribute("status");%>
					jQuery.blockUI( {
						theme:     true,
						title:    'OT Woklist',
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
							title:    'OT Work List for nurse Search', 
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

			function searchRec(){
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					grid_refresh();	
				}
			}	
			
			function refresh(){
				grid_refresh();
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>OT Nurse Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="otnWorkListAction.do" method="post">
					<table>
						<tr>
							<td  align=right >Date [From - To]</td>
							<td align="left">
								<input type="text" class="input_field_medium validate[custom[custdate],maxSize[10]] input-text datepicker]"  id="fromDate" name="fromDate" maxlength="10" size="10" value="" />&nbsp;-
								<input type="text" class="input_field_medium validate[custom[custdate],future[#fromDate],maxSize[10]] input-text datepicker]"  id="toDate" name="toDate" maxlength="10" size="10" value="" />
							</td>
							<td align="left"><input type="button" name="search" id="search" value="Search" onClick="searchRec()"/></td>
							<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
						</tr>
					</table>
					<div id="container">
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th>ID</th>
										<th>Patient ID</th>
										<th>Patient Name</th>
										<th>Encounter ID</th>
										<th>Age</th>
										<th>Gender</th>
										<th>Diagnosis</th>
										<th>Procedure</th>
										<th>Speciality</th>
										<th>Surgeon</th>
										<th>Anesthesia Type</th>
										<th>Anesthesiologist</th>
										<th>Scheduled Date & Time</th>
										<th>Action</th>
										<th>Status</th>
										<th>Encounter Status</th>
										<th>hideData</th>
										<th>Additional Surgeon</th>
										<th>Additional Anesthesiologist</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							<table width="100%">
								<tr width="100%" align="right">
									<td>
										<input type="button" name="notes" id="notes" value="View Notes"/>
									</td> 
								</tr>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="otId" id="otId"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
			<li class="preOpCheck"><a href="#preOpCheck">Pre Operative CheckList</a></li>
			<li class="preOpNotes"><a href="#preOpNotes">PreOp Nursing Notes</a></li>
			<li class="surSafetyCheck"><a href="#surSafetyCheck">Surgical Safety CheckList</a></li>
			<li class="swabCount"><a href="#swabCount">Swab Count Form</a></li>
			<li class="intraOpNotes"><a href="#intraOpNotes">IntraOp Nursing Notes</a></li>
			<li class="postOpCheck"><a href="#postOpCheck">Post Operative CheckList</a></li>
			<li class="postOpNotes"><a href="#postOpNotes">PostOp Nursing Notes</a></li>
			<li class="aldreteScore"><a href="#aldreteScore">Aldrete Score</a></li>
			<li class="bloodTrans"><a href="#bloodTrans">Blood Transfusion Record</a></li>
			<li class="ClinicalNote"><a href="#clinicalNote" id="clinicalNote">Clinical Record</a></li>
			<li class="NewProcedure"><a href="#contProcedure" id="contProcedure">New Procedure</a></li>
		</ul>
	</body>