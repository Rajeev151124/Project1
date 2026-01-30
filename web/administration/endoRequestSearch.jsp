<%@ page import="java.util.Date"%>  
<%@ page import="java.util.Calendar"%>
<%@ page import="java.text.SimpleDateFormat"%>

<%
SimpleDateFormat sdf1 	= 	new SimpleDateFormat("dd/MM/yyyy");
%>
	<head>
	<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>		
		<script type="text/javascript"></script>
<script language="javaScript" type="text/javascript" src="js/episodeajax.js"></script>
<script language="javaScript" type="text/javascript" src="js/ajax.js"></script>
<SCRIPT LANGUAGE="JavaScript" type="text/javascript" SRC="js/timepicker.js"></SCRIPT>
<link type="text/css" rel="stylesheet" href="css/validationEngine.jquery.css"/>
<script type="text/javascript" src="js/jquery.validationEngine.js" charset="utf-8"></script>
<script type="text/javascript" src="js/jquery.validationEngine-en.js" charset="utf-8"></script>
        <script type="text/javascript">
		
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
			
			
			$(document).ready(function () {
				//$("#materialMaster").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				$("#searchForm").validationEngine(); // for non ajax calls
				gridRefresh();
			});
			
			$(function(){			  
			  var myTable=$('#patient').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'Endoscopy Search', 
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
			$('#search').live('click', function (event) {
				var flag =$("#searchForm").validationEngine('validate');
				if(flag){
					gridRefresh();
				}
				
				
			});
			var oTable;
			function gridRefresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 	= $("#patient").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#patient").dataTable({
											"bServerSide": true,
											"sAjaxSource": "searchEndoSchedule.do?dispatch=search&fromDate="+fromDate+"&toDate="+toDate+"",
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [
													{  "sName": "endoid",bVisible:true },
													{ "sName": "pname"},
													{ "sName": "age"},
													{ "sName": "pid"},
													{ "sName": "eid"},
													{ "sName": "docid"},
													{ "sName": "prodname"},
													{ "sName": "rdate"},
													{ "sName": "rtime"},
													{ "sName": "diag"},
													{ "sName": "remarks"},
													{ "sName": "status"}
													],
								"fnDrawCallback": function () {
											$('#patient tr').on('click', function (e) {
												var data = "";
												if ( typeof oTable != 'undefined' ) {
													data=oTable.fnGetData(this);
												}
												if(data!=null){
													if(data[11]=="Booked"){
														$('#myMenu').disableContextMenuItems('#Booked');
														$('#myMenu').enableContextMenuItems('#Update');
														$('#myMenu').enableContextMenuItems('#Completed');
														$('#myMenu').enableContextMenuItems('#Cancel');
													}
													if(data[11]=="Cancel"){
														$('#myMenu').disableContextMenuItems('#Booked');
														$('#myMenu').disableContextMenuItems('#Update');
														$('#myMenu').disableContextMenuItems('#Completed');
														$('#myMenu').disableContextMenuItems('#Cancel');
													} 
													if(data[11]=="Completed"){
														$('#myMenu').disableContextMenuItems('#Booked');
														$('#myMenu').disableContextMenuItems('#Update');
														$('#myMenu').disableContextMenuItems('#Cancel');
														$('#myMenu').disableContextMenuItems('#Completed');
													}
													$(this).contextMenu({
														menu: 'myMenu',
														data:data															
													},
													function (action, el, pos, data) {
																if (action== 'Update') {
																	document.getElementById("otreqId").value	=	data[0];
																	document.searchForm.dispatch.value	=	'display';
																	$('#searchForm').trigger('submit');
																}else{
																	var jqxhr = $.post("searchEndoSchedule.do?dispatch=statusUpdate", {type: "data", id:data[0],value:action,success: function (data){
																				 // window.location.reload(true);
																	} }).done(function(responseText) { 
																			if(responseText == "success") {
																				oTable.fnDraw();
																			} 
																		})
																}
																		
													});
												}
											});	
								},
								"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
									if(aData!=null){
										if(aData[11]=="Booked"){
												 $('td', nRow).css("background-color", "#FADA5E");
										}
										if(aData[11]=="Cancel"){
											$('td', nRow).css("background-color", "#ef8888");
										}
										if(aData[11]=="Completed"){
											$('td', nRow).css("background-color", "#50C878");
										}
									}
								}
					} );
			}
									
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>Endoscopy schedule Search </h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchEndoSchedule.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
								<% 	Date d= new Date();
									Calendar cal2	=	Calendar.getInstance();
									String currDate=sdf1.format(d);
									cal2.setTime(d);
									cal2.add(Calendar.DAY_OF_YEAR, -7);
									Date frDate=cal2.getTime();
									String yesDate=sdf1.format(frDate);
								%>
							
									<td id="fromDateLbl">From Date<span id="frmDt" class="mandatory">*</span></td>
									<td>
								<input type="text" class="input_field_medium validate[required,custom[custdate],maxSize[10]] input-text datepicker]"  id="fromDate" name="fromDate" maxlength="10" size="10" value='<%=currDate%>' />&nbsp;-
									<input type="hidden" name="frDate" id="frDate"/>
									</td>
									<td id="toDateLbl">To Date<span  id="toDte" class="mandatory">*</span></td>
									<td>
								<input type="text" class="input_field_medium validate[required,custom[custdate],future[#fromDate],maxSize[10]] input-text datepicker]"  id="toDate" name="toDate" maxlength="10" size="10" value='<%=currDate%>' />
										<input type="hidden" name="tDate" id="tDate"/>	
									</td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="patient" class="display">
								<thead>
									<tr>
										<th width="25%">EndoScopy ReqId</th>
										<th width="25%">Patient Name</th>
										<th width="25%">Age</th>
										<th width="25%">Patient Id</th>
										<th width="25%">Episode Id</th>
										<th width="25%">Physician Name</th>
										<th width="25%">Procedure</th>
										<th width="25%">Request Date</th>
										<th width="25%">Time</th>								
										<th width="25%">Diagnosis</th>
										<th width="25%">Remarks</th>
										<th width="25%">status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="otreqId" id="otreqId"/>
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
			<li ><a href="#Booked">Booked</a></li>
			<li ><a href="#Update">Update</a></li>
			<li ><a href="#Cancel">Cancel</a></li>
			<li ><a href="#Completed">Completed</a></li>
		</ul>
    </body>