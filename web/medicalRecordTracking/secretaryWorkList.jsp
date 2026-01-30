<%@ page import="java.util.Date"%>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="java.util.Hashtable"%>
<%@page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="java.util.ArrayList"%>
<% Utility util = Utility.getInstance(); %>
<%HttpSession session1	=	request.getSession(false);
  UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");%>
	<head>
		<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>
		<script type="text/javascript">
		
			$(function() {
				grid_refresh();
			});
			
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					changeMonth: true,
					changeYear: true,
					//yearRange: "-100:+100",
					dateFormat: 'dd/mm/yy',
					onSelect: checkGreaterDate,
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					changeMonth: true,
					changeYear: true,
					//yearRange: "-100:+100",
					dateFormat: 'dd/mm/yy',
					onSelect: checkGreaterDate,
				});
			});
					
			$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#patientIdforTrack" ).autocomplete({
					minLength: 4,
					autoFocus: true,
					source: "ajaxAction.do?dispatch=searchPatientForFileTracking",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},
					select: function( event, ui ) {
						$(" #patientIdforTrack ").val( ui.item.id );
						document.getElementById("patientIdforTrack").readOnly=true;
						$(" #fileAvailableLoc").val( ui.item.fileLocation );
						document.getElementById("fileAvailableLoc").readOnly=true;
						
							return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("patientIdforTrack").value='';
							return false;
						}
					}
				}).focus(function(){
				  $(this).autocomplete('search');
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
					.append( "<a>" + item.id + "-" + item.name +  "</a>" )
					.appendTo( ul );
					
				};	
			
			});
			$(function() {
				$( "#dialog_form" ).dialog({
					autoOpen: false,
					height: 180,
					width: 375,
					modal: true,
					buttons: {
						Cancel: function() {
							$( this ).dialog( "close" );
						},
						"OK": function() {
							var flag = $("#dialForm").validationEngine('validate');								
							if(flag){
								//document.getElementById("reasonForCancellation").value=document.getElementById("reason").value;
								//document.getElementById("patientId").value=document.getElementById("patientId").value;
								var patientId		=	document.getElementById("patientId2").value;
								var fileTrackingId		=	document.getElementById("fileTrackingId").value;
								var cancelReason	=	document.getElementById("reason").value;
								if(document.getElementById("reason").value==""){
									alert('Please Enter Reason For Cancellation');
								}else{
									setForCancel(patientId,fileTrackingId,cancelReason);
									$( this ).dialog( "close" );
								}
							}	
						}
					},
					close: function() {
					
					}
				});
			});
			$(function() {
				$( "#dialog_form2" ).dialog({
					autoOpen: false,
					height: 180,
					width: 375,
					modal: true,
					buttons: {
						Cancel: function() {
							$( this ).dialog( "close" );
						},
						"OK": function() {
							var flag = $("#dialForm2").validationEngine('validate');								
							if(flag){
								var patientId		=	document.getElementById("patientId3").value;
								var fileTrackingId		=	document.getElementById("fileTrackingId2").value;
								var transferLocation	=	document.getElementById("transferLocation").value;
								var fromLocationId	    =	document.getElementById("fromLocationId").value;
								var toLocationId   		= 	document.getElementById("toLocationId").value;
								var currentStatus  		=   document.getElementById("currentStatus").value;
								//alert("transferLocation."+transferLocation);
								if(document.getElementById("transferLocation").value==""){
									alert('Please Enter Reason For Cancellation');
								}else{
									setFileTransfer(patientId,fileTrackingId,fromLocationId,transferLocation,toLocationId,currentStatus);
									$( this ).dialog( "close" );
								}
							}	
						}
					},
					close: function() {
					
					}
				});
			});
			function setForCancel(patientId,fileTrackingId,cancelReason){
				//alert("patid"+patientId+"fileID"+fileTrackingId+"Reason"+cancelReason);
				var jqxhr = $.post("secretaryWLAction.do?dispatch=cancelFileRequest", {type: "data", patientId:patientId,fileTrackingId:fileTrackingId,cancelReason:cancelReason,success: function (data) {	}	})
																.done(function(responseText) { 
																	oTable.fnDraw();
																	jQuery.blockUI( { 
																		theme:     true, 
																		title:    'Cancel Request', 
																		message:  responseText, 
																		timeout:   2000 
																	});
																})
			}
			function setFileTransfer(patientId,fileTrackingId,fromLocationId,transferLocation,toLocationId,currentStatus){
			//alert("patid"+patientId+"fileID"+fileTrackingId+"transferLocation"+transferLocation+"fromLid."+fromLocationId);
			var jqxhr = $.post("secretaryWLAction.do?dispatch=fileTransferToOtherLocation", {type: "data", patientId:patientId,fileTrackingId:fileTrackingId,transferLocation:transferLocation,fromLocationId:fromLocationId,toLocationId:toLocationId,currentStatus:currentStatus,success: function (data) {	}	})
															.done(function(responseText) { 
																oTable.fnDraw();
																jQuery.blockUI( { 
																	theme:     true, 
																	title:    'File Transfer', 
																	message:  responseText, 
																	timeout:   2000 
																});
															})
			}
			function reasonForCanc(fileTrackingId,patientId){
				$('#dialog_form').empty();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Reason For Cancellation";
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
					
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.setAttribute("style","margin-top:30px");
					ccLabel.innerHTML = "Reason";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';
				var ccElement = document.createElement("input");
					ccElement.setAttribute("type", "text");
					ccElement.setAttribute("name", "reason");
					ccElement.setAttribute("id", "reason");
					ccElement.setAttribute("class", "validate[required]");
						//patient Id
				var ccHidElement1 = document.createElement("input");
					ccHidElement1.setAttribute("type", "hidden");
					ccHidElement1.setAttribute("name", "patientId2");
					ccHidElement1.setAttribute("id","patientId2" );
					ccHidElement1.setAttribute("value", patientId);
				//fileTrackingId
				var ccHidElement2 = document.createElement("input");
					ccHidElement2.setAttribute("type", "hidden");
					ccHidElement2.setAttribute("name", "fileTrackingId");
					ccHidElement2.setAttribute("id","fileTrackingId" );
					ccHidElement2.setAttribute("value", fileTrackingId);
		
				var formEl = document.createElement("form");
					formEl.setAttribute("name","dialForm");
					formEl.setAttribute("id","dialForm");
				ccLabel.appendChild(ccElement);
				ccLabel.appendChild(ccHidElement1);
				ccLabel.appendChild(ccHidElement2);
				divTag1.appendChild(ccLabel);
				formEl.appendChild(divTag1);
				$('#dialog_form').append(formEl);
				$("#dialForm").validationEngine();
				$( "#dialog_form" ).dialog( "open" );
			}
			
			function tranferToOtherLoc(fileTrackingId,patientId,fromLocationId,toLocationId,currentStatus){
				$('#dialog_form2').empty();
				var hElement = document.createElement("h3");
					hElement.innerHTML ="Transfer to other Location";
				var divTag1 = document.createElement("div");
					divTag1.className = 'formContainer';
					
				var ccLabel = document.createElement("div");
					ccLabel.className = 'label';
					ccLabel.setAttribute("style","margin-top:30px");
					ccLabel.innerHTML = "TransferLocation";
				var divTag2 = document.createElement("div");
					divTag2.className = 'formContainer';					
				var sel = document.createElement('select');
				sel.setAttribute("name", "transferLocation");
				sel.setAttribute("id", "transferLocation");
				sel.setAttribute("class", "validate[required]");
				sel.setAttribute('name', 'item[]');
				<% try {							
													int locationId	=	0;
													if(user.getMasterFileLocationTbl()!=null && user.getMasterFileLocationTbl().getFileLocationId()!=null){
													locationId		= 	user.getMasterFileLocationTbl().getFileLocationId();
													}
													//System.out.println("id..."+locationId);
													Hashtable ht		= 	util.getMasterFileLocationsList();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													int  id			=   0;
													String desc			=	"";%>
													var opt = document.createElement('option');
													opt.setAttribute('value', '');
													opt.setAttribute('text', '');
													opt.appendChild(document.createTextNode('SELECT'));
													sel.appendChild(opt);
													<%for(int i=1;i<listOfIds.size();i++) {
														id 				= Integer.parseInt(listOfIds.get(i).toString());
														desc 			= 	ht.get(id).toString();
														if(locationId!=id){%>
															var opt = document.createElement('option');
															opt.setAttribute('value', '<%=id%>');
															opt.setAttribute('text', '<%=desc%>');
															opt.appendChild(document.createTextNode('<%=desc%>'));
															sel.appendChild(opt);
														<%}%>
									<%				}
												} catch (Exception e) {
													e.printStackTrace();
												} 	%>
				//patient Id
				var ccHidElement1 = document.createElement("input");
					ccHidElement1.setAttribute("type", "hidden");
					ccHidElement1.setAttribute("name", "patientId3");
					ccHidElement1.setAttribute("id","patientId3" );
					ccHidElement1.setAttribute("value", patientId);
				//fileTrackingId
				var ccHidElement2 = document.createElement("input");
					ccHidElement2.setAttribute("type", "hidden");
					ccHidElement2.setAttribute("name", "fileTrackingId2");
					ccHidElement2.setAttribute("id","fileTrackingId2" );
					ccHidElement2.setAttribute("value", fileTrackingId);
				//fromLocationId	
				var ccHidElement3 = document.createElement("input");
					ccHidElement3.setAttribute("type", "hidden");
					ccHidElement3.setAttribute("name", "fromLocationId");
					ccHidElement3.setAttribute("id","fromLocationId" );
				ccHidElement3.setAttribute("value", fromLocationId);
				//toLocationId
				var ccHidElement4 = document.createElement("input");
				ccHidElement4.setAttribute("type", "hidden");
				ccHidElement4.setAttribute("name", "toLocationId");
				ccHidElement4.setAttribute("id","toLocationId" );
				ccHidElement4.setAttribute("value", toLocationId);
			   //current status
				var ccHidElement5 = document.createElement("input");
				ccHidElement5.setAttribute("type", "hidden");
				ccHidElement5.setAttribute("name", "currentStatus");
				ccHidElement5.setAttribute("id","currentStatus" );
				ccHidElement5.setAttribute("value", currentStatus);
		
				var formEl = document.createElement("form");
					formEl.setAttribute("name","dialForm2");
					formEl.setAttribute("id","dialForm2");
				//ccLabel.appendChild(ccElement);
				ccLabel.appendChild(sel);
				ccLabel.appendChild(ccHidElement1);
				ccLabel.appendChild(ccHidElement2);
				ccLabel.appendChild(ccHidElement3);
				ccLabel.appendChild(ccHidElement4);
				ccLabel.appendChild(ccHidElement5);
				divTag1.appendChild(ccLabel);
				formEl.appendChild(divTag1);
				$('#dialog_form2').append(formEl);
				$("#dialForm2").validationEngine();
				$("#dialog_form2").dialog( "open" );
			}
			
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var fileLocation=document.getElementById('fileLocation').value;
				var oTable1 = $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable( {
									"bServerSide": true,
									"sAjaxSource": "secretaryWLAction.do?dispatch=searchForSecretaryWL&fromDate="+fromDate+"&toDate="+toDate+"&fileLocation="+fileLocation,
									"bProcessing": true,
									"sPaginationType": "full_numbers",
									"bJQueryUI": true,
									"aoColumns": [	{  "sName": "Id",bVisible:false },
													{ "sName": "patId" },
													{ "sName": "pat_name"},
													{ "sName": "fromLocationId",bVisible:false},
													{ "sName": "fromLocationdesc"},
													{ "sName": "toLocationId",bVisible:false},
													{ "sName": "toLocationdesc"},													
													{ "sName": "fromGenBy"},
													{ "sName": "toGenBy"},													
													{ "sName": "status"},												
													
													{ "sName": "empId",bVisible:false},
													{ "sName": "empName"},
													{ "sName": "fromGenDate"},
													{ "sName": "toGenDate"}
												 ],
									/*"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
										if (aData[4] != "" && aData[4] !=null && aData[4]!="neg") {
											$('td', nRow).css("background-color", "red");
										}
									
									},*/
									"fnDrawCallback": function () {
										$('#patient tr').on('mouseenter', function () {
											var data = "";
											if ( typeof oTable != 'undefined' ) {
												data=oTable.fnGetData(this);
												if(data!=null){
													//alert("status"+data[9]);
													//data[13] does not depend on hidden field. count start from 0(include hidden) only.
													
													if(data[9]=="requested by me"){
														$('#myMenu').enableContextMenuItems('#cancel');
														$('#myMenu').disableContextMenuItems('#tranferToOtherLoc,#issue,#accept');	
													}else if(data[9]=="issued by other") {
														$('#myMenu').enableContextMenuItems('#accept');
														$('#myMenu').disableContextMenuItems('#cancel,#issue,#tranferToOtherLoc');
													}else if(data[9]=="requested by other") {
														$('#myMenu').enableContextMenuItems('#issue');
														$('#myMenu').disableContextMenuItems('#cancel,#tranferToOtherLoc,#accept');
													}else if(data[9]=="cancelled") {
														$('#myMenu').disableContextMenuItems('#issue,#cancel,#tranferToOtherLoc,#accept');
													}else if(data[9]=="returned to MRD") {
														$('#myMenu').disableContextMenuItems('#issue,#cancel,#tranferToOtherLoc,#accept');
													}else if(data[9]=="accepted"){
														$('#myMenu').enableContextMenuItems('#tranferToOtherLoc');
														$('#myMenu').disableContextMenuItems('#cancel,#issue,#accept');
													}else if(data[9]=="issueCancelled"){
														$('#myMenu').disableContextMenuItems('#cancel,#issue,#accept,#tranferToOtherLoc');
													}else if(data[9]=="issued by me") {
														$('#myMenu').disableContextMenuItems('#cancel,#issue,#accept,#tranferToOtherLoc');
													}else if(data[9]=="accepted and transfered"){
														$('#myMenu').disableContextMenuItems('#cancel,#issue,#accept,#tranferToOtherLoc');
													}
												}
											};
											$(this).contextMenu({
												menu: 'myMenu',
												data:data
											}, 
											function (action, el, pos, data) {
												if(action=="cancel"){
													reasonForCanc(data[0],data[1]);
													//var url='otNurseWorkListAction.do?dispatch=displayPreOpNursingNotes&otWorklistId='+data[0];
													//var targetWin = showModalDialog(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
												if(action=="issue"){
													//alert("data.."+data[0]);
														var jqxhr = $.post("secretaryWLAction.do?dispatch=fileIssue", {type: "data",fileTrackingId:data[0],patientId:data[1],status:action,success: function (data){
																					} }).done(function(responseText) {
																						if(responseText == "success") {																				
																							oTable.fnDraw();
																							jQuery.blockUI( { 
																								theme:     true, 
																								title:    'File issued successfully', 
																								message:  responseText, 
																								timeout:   2000 
																							});
																						}else if(responseText == "notIssued"){
																							oTable.fnDraw();
																							jQuery.blockUI( { 
																								theme:     true, 
																								title:    'File Not issued', 
																								message:  'File not there in your Location', 
																								timeout:   2000 
																							});
																						} 
																					})
													
												}if(action=="accept"){
													//alert("data.."+data[0]);
														var jqxhr = $.post("secretaryWLAction.do?dispatch=fileAccept", {type: "data",fileTrackingId:data[0],patientId:data[1],status:action,success: function (data){
																					} }).done(function(responseText) { 																					
																						if(responseText == "success") {																				
																							oTable.fnDraw();
																						} else if(responseText == "Already Accepted"){
																							oTable.fnDraw();
																							jQuery.blockUI( { 
																								theme:     true, 
																								title:    'File Accept', 
																								message:  'File Already Accepted', 
																								timeout:   2000 
																							});
																						} 
																					})
													
												}/* if(action=="returnToMrd"){
													//alert("data.."+data[0]);
														var jqxhr = $.post("secretaryWLAction.do?dispatch=returnToMrd", {type: "data",fileTrackingId:data[0],patientId:data[1],fromLocationId:data[3],currentStatus:data[9],status:action,success: function (data){
																					} }).done(function(responseText) { 																					
																						if(responseText == "success") {																				
																							oTable.fnDraw();
																							
																						} 
																					})
													
												} */if(action=="tranferToOtherLoc"){
													tranferToOtherLoc(data[0],data[1],data[3],data[5],data[9]);
													//var url='otNurseWorkListAction.do?dispatch=displayPreOpNursingNotes&otWorklistId='+data[0];
													//var targetWin = showModalDialog(url,'123','scrollbars=yes;dialogWidth:1300; dialogHeight:650;');
												}
											});
										});
										$('#myMenu tr').on('mouseout', function (e) {
											$(".contextMenu").hide();
										}); 
									}

								} );
				oTable.$('tr').tooltip( {
					"delay": 0,
					"track": true,
					"fade": 250
				} );							
				//setTimeout(grid_refresh, 240000); // schedule next refresh after 15sec
			}
			
			
			$('#patient tbody tr').live('click', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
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
						title:    'Secretary Woklist',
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
			
			/* function refresh(){
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
				grid_refresh();
			}
			} */
			function refresh(){
				grid_refresh();
			}
			function resetServiceValueforTrack(){
			document.getElementById("patientIdforTrack").value='';
			document.getElementById("patientIdforTrack").readOnly=false;
			document.getElementById("fileAvailableLoc").value='';
			}
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
		<div id="dialog_form" title="Cancel Service"></div>
		<div id="dialog_form2" title="Tranfer Location"></div>
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Secretary Worklist</h3>
				</div>
				<form id="searchForm" name="searchForm" action="secretaryWLAction.do" method="post">
					<table>
						<tr>
							<td  align="left" >From Date</td>
							<td align="left">
								<input type="text" class="input_field_medium validate[custom[custdate],maxSize[10]] input-text datepicker]" onblur="checkGreaterDate();"  id="fromDate" name="fromDate" maxlength="10" size="10" value="" />
							</td>
							<td  align="left" >To Date</td>
							<td>	
								<input type="text" class="input_field_medium validate[custom[custdate],maxSize[10]] input-text datepicker]" onblur="checkGreaterDate();" id="toDate" name="toDate" maxlength="10" size="10" value="" />
							</td>
							<td align="right"><label id="location" >Location</label><span class="mandatory">*</span></td>
							<td>
								<select id="fileLocation" name="fileLocation" class="input_field_mdropdown validate[required]" >
									<option value="">Select</option>
											<% try {		
															String locationId	=	"0";
															if(user.getMasterFileLocationTbl()!=null && user.getMasterFileLocationTbl().getFileLocationId()!=null){
															locationId		= 	user.getMasterFileLocationTbl().getFileLocationId().toString();
															}
															Hashtable ht		= 	util.getFromFileLocation(locationId);
															ArrayList listOfIds =	(ArrayList) ht.get("Ids");
															String  id			=   "";
															String desc			=	"";
															for(int i=0;i<listOfIds.size();i++) {						
																id 				= listOfIds.get(i).toString();
																desc 			= 	ht.get(id).toString();
																%>
																<option value="<%=id%>" selected > <%=desc%></option>
											<%				}
														} catch (Exception e) {
															e.printStackTrace();
														} 	%>
								</select>
							</td>
							<td align="right"><input type="button" name="search" id="search" value="Search" onClick="searchRec()"/></td>
							<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
						</tr>
					</table>
					<div id="container">
						<div id="demo_jui">
							<table id="patient" class="display" width="100%">
								<thead>
									<tr>
										<th>ID</th>
										<th>Patient Id</th>
										<th>Patient Name</th>
										<th>fromLocationId</th>
										<th>Requested Location</th>
										<th>ToLocationId</th>
										<th>To Location</th>
										<th>Requested by</th>
										<th>Issued by</th>
										<th>Status</th>
										<th>Requested doctor id</th>
										<th>Requested doctor</th>
										
										<th>Requested Date</th>										
										<th>Issued Date</th>
										
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<div style="" id="titletxt">
					<h3>File Current Location</h3>
					</div>
					<table>
						<tr>
							<td width="15%" align='right'>Patient ID</td>						
							<td width="30%">
								<input type="text" class="input_field_medium validate[]" id="patientIdforTrack" size="15" name="patientIdforTrack"  maxlength="14" value="" /> 
								<input type="button" id="patClearforTrack" name="patClearforTrack" value="Clear" onclick="resetServiceValueforTrack()"/>
							</td>	
						</tr>
						<tr>
						<td width="15%" align='right'>File Current Location</td>
						<td width="15%">
								<input type="text" class="input_field_medium validate[]" id="fileAvailableLoc" size="30" name="fileAvailableLoc"  maxlength="50" value="" /> 
							</td>
						</tr>
					</table>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="patientId" id="patientId"/>
					<input type="hidden" name="episodeId" id="episodeId"/>
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
			<li class="cancel"><a href="#cancel">Cancel</a></li>
			<!-- <li class="returnToMrd"><a href="#returnToMrd">Return To Mrd</a></li> -->
			<li class="tranferToOtherLoc"><a href="#tranferToOtherLoc">Transfer To Other Location</a></li>
			<li class="issue"><a href="#issue">issue</a></li>
			<li class="accept"><a href="#accept">accept</a></li>
		</ul>
	</body>