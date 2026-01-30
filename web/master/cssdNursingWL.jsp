<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%	
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf3   =   new SimpleDateFormat("MMM/yyyy");
	Date date				=	new Date();
	ArrayList list	=	new ArrayList();
	
%>
	<head>
		<script language="javaScript" type="text/javaScript" src="js/ajax.js"></script>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		<script type="text/javascript">
			
			var oTable;
			var oTable3;
			
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				gridRefresh();
				gridRefresh1();
				$( "#fromDate" ).datepicker({dateFormat:"dd/mm/yy"}).datepicker("setDate",new Date());
$( "#toDate" ).datepicker({dateFormat:"dd/mm/yy"}).datepicker("setDate",new Date());
			});
			$(function() {
				$('#fromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true
				});
				
			});
		
		
			function search1(){
				var setName1 		= 	$('#setName1').val();
				var setId1			= 	$('#setId1').val();	
				var setCode1			= 	$('#setCode1').val();	
				//var indentID 		= 	$('#indentHeaderId').val();
				
				if((setName1 == 0 || setName1==""|| setName1=="null")  && setId1==""){
					
				}else{
					 gridRefresh();
				}
			}
			function search2(){
				var setName2 		= 	$('#setName2').val();
				var setId2			= 	$('#setId2').val();	
				var setCode2		= 	$('#setCode2').val();	
				//var indentID 		= 	$('#indentHeaderId').val();
				
				if((setName2 == 0 || setName2==""|| setName2=="null")  && setId2==""){
					
				}else{
					 gridRefresh1();
				}
			}
		function gridRefresh() {
					var fromDate=	document.getElementById("fromDate").value;
					var toDate	=	document.getElementById("toDate").value;
					var setName1=	document.getElementById("setName1").value;
					var setId1	=	document.getElementById("setId1").value;
					var setCode1	=	document.getElementById("setCode1").value;
					var departmentName1	=	document.getElementById("departmentName1").value;
					var oTable1 = $("#setWL").dataTable();
					var i=0;
					oTable1.fnDestroy();
					oTable		=	$("#setWL").dataTable({
												"bServerSide": true,
												"sAjaxSource": "departmentNursingWLAction.do?dispatch=searchRequestSets&fromDate="+fromDate+"&toDate="+toDate+"&setName1="+setName1+"&setId1="+setId1+"&departmentName1="+departmentName1+"&setCode1="+setCode1,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												"aoColumns": [	{ "sName": "departmentName" },
																{ "sName": "setName" },
																{ "sName": "setId",bVisible:false},
																{ "sName": "setCode"},
																{ "sName": "requestId",bVisible:false},
																{ "sName": "quantity"},
																{ "sName": "requestedBy"},
																{ "sName": "typeOfSterilization"},
																{ "sName": "requestDate&Time"},
																{ "sName": "issuedDate&Time"},
																{ "sName": "status"}
																
																],
												"fnDrawCallback": function() {
													$('#setWL tr').on('click', function (e) {
															$(oTable.fnSettings().aoData).each(function () {
																$(this.nTr).removeClass('row_selected');
															});
															$(e.target.parentNode).addClass('row_selected');
															var data = "";
															if ( typeof oTable != 'undefined' ) {
																data=oTable.fnGetData(this);
															}
															if(data!=null&&  data[10]!='Rejected'){
																if(data[10]=="Accepted"){
																	$('#myMenu').disableContextMenuItems('#receivedSetsFromCSSD,#recallToCssd');
																	$('#myMenu').enableContextMenuItems('#returnToCssd');
																}else if(data[10]=="Issued"){
																	$('#myMenu').disableContextMenuItems('#returnToCssd,#recallToCssd');
																	$('#myMenu').enableContextMenuItems('#receivedSetsFromCSSD');
																}else if(data[10]=="Recall"){
																	$('#myMenu').disableContextMenuItems('#returnToCssd,#receivedSetsFromCSSD');
																	$('#myMenu').enableContextMenuItems('#recallToCssd');
																}else if(data[10]=="RecallSucess"){
																	$('#myMenu').disableContextMenuItems('#returnToCssd,#receivedSetsFromCSSD,#recallToCssd');
																}else if(data[10]=="Returned"){
																	$('#myMenu').disableContextMenuItems('#returnToCssd,#receivedSetsFromCSSD,#recallToCssd');
																}
																$(this).contextMenu({
																	menu: 'myMenu',
																	data:data															
																},
																function (action, el, pos, data) {
																	if(action == "receivedSetsFromCSSD"){
																		document.getElementById('requestId').value	=	data[4];
																		document.searchForm.dispatch.value	=	'dispalyreceivedSetsFromCSSD';
																		$('#searchForm').trigger('submit');
																	}else if(action == "returnToCssd"){
																		document.getElementById('requestId').value	=	data[4];
																		document.searchForm.dispatch.value	=	'dispalyreturnToCSSD';
																		$('#searchForm').trigger('submit');
																	}else if(action == "recallToCssd"){
																		document.getElementById('requestId').value	=	data[4];
																		document.searchForm.dispatch.value	=	'dispalyrecallToCSSD';
																		$('#searchForm').trigger('submit');
																	}			
																});
															}
														}); 
														
												}
										} );
		}
			
		
			function gridRefresh1() {
					var fromDate=	document.getElementById("fromDate").value;
					var toDate	=	document.getElementById("toDate").value;
					var setName2=	document.getElementById("setName2").value;
					var setId2	=	document.getElementById("setId2").value;
					var setCode2	=	document.getElementById("setCode2").value;
					var sendSetId	=	document.getElementById("sendSetId").value;
					var departmentName2	=	document.getElementById("departmentName2").value;
					var oTable2 = $("#rejectWL").dataTable();
					//var i=0;
					oTable2.fnDestroy();
					oTable3		=	$("#rejectWL").dataTable({
												"bServerSide": true,
												"sAjaxSource": "departmentNursingWLAction.do?dispatch=searchRejectSets&fromDate="+fromDate+"&toDate="+toDate+"&setName2="+setName2+"&setCode2="+setCode2+"&departmentName2="+departmentName2,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
										"aoColumns": [	{ "sName": "departmentName" },
														{ "sName": "setName" },
														{ "sName": "setId",bVisible:false},
														{ "sName": "setCode"},
														{ "sName": "sendSetId",bVisible:false},
														{ "sName": "quantity"},
														{ "sName": "rejectedBy"},
														{ "sName": "reason"},
														{ "sName": "requestDate&Time"},
														{ "sName": "status"}
														
														],
														"fnDrawCallback": function() {
															$('#rejectWL tr').on('click', function (e) {
																$(oTable3.fnSettings().aoData).each(function () {
																$(this.nTr).removeClass('row_selected');
															});
															$(e.target.parentNode).addClass('row_selected');
																	var data = "";
																	if ( typeof oTable3 != 'undefined' ) {
																		data=oTable3.fnGetData(this);
																	}
																	if(data!=null){
																		$(this).contextMenu({
																			menu: 'myMenu2',
																			data:data															
																		},
																		function (action, el, pos, data) {
																		if(action="resend"){
																				document.getElementById('sendSetId').value	=	data[4];
																				document.searchForm.dispatch.value	=	'resend';
																				$('#searchForm').trigger('submit');
																			}		
																		});
																	}
																});
																
													}
												} );
			}

		
	
				$('#setWL tbody tr').live('dblclick', function (event) {
				/*change the color of the row which is selected*/
					$(oTable.fnSettings().aoData).each(function () {
						$(this.nTr).removeClass('row_selected');
					});
					$(event.target.parentNode).addClass('row_selected');
				});
				
				$('#rejectWL tbody tr').live('dblclick', function (event) {
					/*change the color of the row which is selected*/
						$(oTable3.fnSettings().aoData).each(function () {
							$(this.nTr).removeClass('row_selected');
						});
						$(event.target.parentNode).addClass('row_selected');
					});
			
				function set(target){
					document.saveForm.dispatch.value=target;		
				}
			
		
			
			
			$('#search1').live('click', function (event) {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					gridRefresh();
				}
			});
			$('#search2').live('click', function (event) {
						var formStatus = $('#searchForm').validationEngine('validate');
						if(formStatus) {
							gridRefresh1();
						}
					});
			
			
			
			
			
			function refresh(){
				gridRefresh1();
				gridRefresh();
			}
			$(function() {
				var validOptions = ["'","|","\\","~","`"];
				previousValue = "";
				$( "#setName1" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=autoCssdWL",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						
						$(" #setName1").val( ui.item.name);
						$(" #setCode1").val( ui.item.code);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("setName1").value='';
							document.getElementById("setCode1").value='';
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
					.append( "<a>" + item.code + "-" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
				
			});	
				$(function() {
				var validOptions = ["'","|","\\","~","`"];
				previousValue = "";
				$( "#setName2" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=autoCssdWL",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
					
						$(" #setName2").val( ui.item.name);
						$(" #setCode2").val( ui.item.code);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("setName2").value='';
							document.getElementById("setCode2").value='';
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
					.append( "<a>" + item.code + "-" + item.name +"</a>" )
					.appendTo( ul );
					
				};	
				
			});
			
		</script>
	</head>
	<body id="dt_example">
			<div id="content">
				<div id="wrapper">
					<div style="" id="titletxt">
						<h3>Department WL/Nursing </h3>
					</div>
				<form id="searchForm" name="searchForm"action="departmentNursingWLAction.do" method="post">
					<div id="container">
						<div>
							<table>		
									<tr>
										<td>From Date </td>
										<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
										<td>To Date &nbsp;</td>
										<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
									</tr>
							</table>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>New Set</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table>
								<tr></tr>
								<tr>
								<td>Set Name</td>
									<td><input type="text" id="setName1" name="setName1" /></td>
								<td>Set Code</td>
									<td><input type="text" id="setCode1" name="setCode1" readonly="" /><input type="hidden" id="setId1" name="setId1" /></td>
									<td>Ward Name</td>
									<td>
										<select name="departmentName1" id="departmentName1" class="input_field_mdropdown validate" >
										<option value="">Select</option>
										<% 	try{
												Hashtable ht= util.getWardNames();
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												String id=""; String desc="";
												for(int i=0;i<listOfIds.size();i++){
													id = listOfIds.get(i).toString();
													desc = ht.get(id).toString();%>
													<option value="<%=id%>"> <%=desc%></option>
										<%  	}
												} catch (Exception e) {
												e.printStackTrace();
											} 	%>
										</select>
									</td>
									<td><input type="button" id="search1" name="search1" value="Search" /></td>
								</tr>
							</table>
							</div>
						<div id="demo_jui">
							<table id="setWL" class="display" width="100%">
								<thead>
									<tr>
										<th>Dept Name</th>
										<th>Set Name</th>
										<th>Set ID</th>
										<th>Set Code</th>
										<th>Request ID</th>
										<th>Quantity</th>
										<th>Requested By</th>
										<th>Type of Sterilizatioon</th>
										<th>Request D&T</th>
										<th>Issued D&T</th>
										<th>Status</th>
									</tr>
									</thead>
								<tbody> </tbody>
							</table>
							
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Rejected sets From CSSD Depts</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table>
								<tr></tr>
								<tr>
								<td>Set Name</td>
									<td><input type="text" id="setName2" name="setName2" /></td>
								<td>Set Code </td>
									<td><input type="text" id="setCode2" name="setCode2" readonly="" /><input type="hidden" id="setId2" name="setId2" /></td>
									<td>Ward Name</td>
									<td>
										<select name="departmentName2" id="departmentName2" class="input_field_mdropdown validate" >
										<option value="">Select</option>
										<% 	try{
												Hashtable ht= util.getWardNames();
												ArrayList listOfIds =(ArrayList)ht.get("Ids");
												String id=""; String desc="";
												for(int i=0;i<listOfIds.size();i++){
													id = listOfIds.get(i).toString();
													desc = ht.get(id).toString();%>
													<option value="<%=id%>"> <%=desc%></option>
										<%  	}
												} catch (Exception e) {
												e.printStackTrace();
											} 	%>
										</select>
									</td>
									<td><input type="button" id="search2" name="search2" value="Search" /></td>
								</tr>
							</table>
								<table id="rejectWL" class="display" width="100%">
										<thead>
											<tr>
												<th>Department Name</th>
												<th>Set Name</th>
												<th>Set ID</th>
												<th>Set Code</th>
												<th>SendSet ID</th>
												<th>Quantity</th>
												<th>Rejected By</th>
												<th>Reason</th>
												<th>D&T Of Request</th>
												<th>Status</th>
											</tr>
										</thead>
										<tbody> </tbody>
								</table>
						</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="sendSetId" id="sendSetId"/>
					<input type="hidden" name="requestId" id="requestId"/>
				</form>
			</div>
		</div>
	</div>	
	<ul id="myMenu2" class="contextMenu">
			<li ><a href="#resend">Resend</a></li>
	</ul>
	<ul id="myMenu" class="contextMenu">
			<li ><a href="#receivedSetsFromCSSD">Accept/Reject</a></li>
			<li ><a href="#returnToCssd">ReturnToCssd</a></li>
			<li ><a href="#recallToCssd">RecallToCssd</a></li>
	</ul>
		