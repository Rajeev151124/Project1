<%@ page import="java.util.Date"%>
	<head>
		<script type="text/javascript">
			function test1(visibl) {
				if(visibl=="hide") {
					/*var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '34px,*'); */
					setElementVisibility(document.getElementById('main'),false,false);	
					setElementVisibility(document.getElementById('sub'),true,true);	
					$("#content_left_panel").css("width","3.5%");   
					$("#content").css("width","96.2%"); 
				}else if(visibl=="show") {
				/*	var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '178px,*'); */
					setElementVisibility(document.getElementById('sub'),false,false);	
					setElementVisibility(document.getElementById('main'),true,true);
					$("#content_left_panel").css("width","15%");
					$("#content").css("width","initial"); 
				}
			}
		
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
									"sAjaxSource": "otWorkListAction.do?dispatch=otWorklistSearch&fromDate="+fromDate+"&toDate="+toDate,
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
													{ "sName": "Anesthesia Type"},
													{ "sName": "Anesthesiologist"},
													{ "sName": "Estimated Date & Time"},
													{ "sName": "Action"},
													{ "sName": "Episode Date"},
													{ "sName": "status",bVisible:false},
													{ "sName": "time",bVisible:false},
													{ "sName": "addSurgeon"},
													{ "sName": "addAnastic"},
													{ "sName": "addSurgeon2"},
													{ "sName": "addAnastic2"},
													{ "sName": "addSurgeon3"},
													{ "sName": "addAnastic3"},
													{ "sName": "addSurgeon4"},
													{ "sName": "addAnastic4"},
													{ "sName": "addSurgeon5"},
													{ "sName": "addAnastic5"}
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
										//$('#patient tr').on('mouseenter', function () {
										$('#patient tr').on('click', function () {
											var data = "";
											if ( typeof oTable != 'undefined' ) {
												data=oTable.fnGetData(this);
												if(data!=null){
													//data[13] does not depend on hidden field. count start from 0(include hidden) only.
													/*if(data[13]=="Nursing Documentation"){
														$('#myMenu').enableContextMenuItems('#preOpNotes');
														$('#myMenu').disableContextMenuItems('#surgeon,#poNotes');	
													}else if(data[13]=="Check In OR"){
														$('#myMenu').enableContextMenuItems('#preOpNotes,#surgeon');
														$('#myMenu').disableContextMenuItems('#poNotes');	
													}else if(data[13]=="Check Out From OR") {
														$('#myMenu').enableContextMenuItems('#preOpNotes,#surgeon,#poNotes');
													}else{
														$('#myMenu').disableContextMenuItems('#preOpNotes,#surgeon,#poNotes');
													}*/
													var formTimes	=	data[16].split(",");
													if(formTimes[0]!='empty'){
														document.getElementById("preOpNotes").title="Form Done At "+formTimes[0];
													}else{
														document.getElementById("preOpNotes").title="Click To Enter"
													}
													if(formTimes[1]!='empty'){
														document.getElementById("surgeon").title="Form Done At "+formTimes[1];
													}else{
														document.getElementById("surgeon").title="Click To Enter"
													}
													if(formTimes[2]!='empty'){
														document.getElementById("poNotes").title="Form Done At "+formTimes[2];
													}else{
														document.getElementById("poNotes").title="Click To Enter"
													}
													
												}
											};
											$(this).contextMenu({
												menu: 'myMenu',
												data:data
											}, 
											function (action, el, pos, data) {
												if(action=="preOpNotes"){
													var url='otSurgeonWorkListAction.do?dispatch=displayPreOperativeNotes&otWorklistId='+data[0];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="surgeon"){
													var url='otSurgeonWorkListAction.do?dispatch=displaySurgeonNotes&otWorklistId='+data[0];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="poNotes"){
													var url='otSurgeonWorkListAction.do?dispatch=displayPostOperativeNotes&otWorklistId='+data[0];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="clinicalNote"){
													var url='doctorWorkListAction.do?dispatch=dwlClinicalRecordForIPNWL&patientId='+data[1]+'&episodeId='+data[3];
													var targetWin = window.open(url,'_blank','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
											});
										});
										/* $('#patient tr').on('mouseout', function (e) {
											$(".contextMenu").hide();
										}); */
									}
								} );
								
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
							sTitle="Pre Operative Notes:"+"  "+ time[0]+"\nSurgeon Notes:"+"  "+ time[1]+"\nPost Operative Instructions:"+"  "+ time[2];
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
							title:    'OT Work List', 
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
					<h3>Surgeon Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="otWorkListAction.do" method="post">
					<table>
						<tr>
							<td  align=right >Date [From - To]</td>
							<td  align="left">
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
										<th>Form Times</th>
										<th>Additional Surgeon1</th>
										<th>Additional Anesthesiologist1</th>
										<th>Additional Surgeon2</th>
										<th>Additional Anesthesiologist2</th>
										<th>Additional Surgeon3</th>
										<th>Additional Anesthesiologist3</th>
										<th>Additional Surgeon4</th>
										<th>Additional Anesthesiologist4</th>
										<th>Additional Surgeon5</th>
										<th>Additional Anesthesiologist5</th>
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
			<li class="preOpNotes"><a href="#preOpNotes"  id="preOpNotes">Pre Operative Notes</a></li>
			<li class="surgeonNotes"><a href="#surgeon" id="surgeon">Surgeon Notes</a></li>
			<li class="postOperativeInstruction"><a href="#poNotes" id="poNotes">Post Operative Instructions</a></li>
			<li class="ClinicalNote"><a href="#clinicalNote" id="clinicalNote">Clinical Record</a></li>
		</ul>
	</body>