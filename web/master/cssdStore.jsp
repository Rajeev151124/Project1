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
			var oTable2;
			//var oTable4;
			
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				//var stamp = new Date();
				//document.getElementById('fromDate').value = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
				//document.getElementById('toDate').value = ((stamp.getDate() < 10 ? '0' : '') + stamp.getDate())+"/"+((stamp.getMonth() < 9 ? '0' : '') + (stamp.getMonth() + 1))+"/"+(stamp.getFullYear());
				gridRefresh1();
				gridRefresh2();
				//gridRefresh3();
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
				 gridRefresh1();
				 gridRefresh2();
				// gridRefresh3();

			});
				
			function search1(){
				var setName		= 	$('#setName').val();
				var SetId1			= 	$('#setId1').val();	
				var SetCode1		= 	$('#setCode1').val();	
				var batchNo 		= 	$('#batchNo').val();
				
				if((setName == 0 || setName==""|| setName=="null") ||(SetId1 == 0 || SetId1==""|| SetId1=="null")||(batchNo == 0 || batchNo==""|| batchNo=="null")  && batchNo==""){
					
				}else{
					 gridRefresh1();
				}
			}
			function search2(){
				var setName2		= 	$('#setName').val();
				var setId2			= 	$('#setId2').val();	
				var setCode2		= 	$('#setCode2').val();	
				var batchNo 		= 	$('#batchNo').val();
				
				if((setName2 == 0 || setName2==""|| setName2=="null") ||(setId2 == 0 || setId2==""|| setId2=="null") ||(batchNo == 0 || batchNo==""|| batchNo=="null")  && batchNo==""){
					
				}else{
					 gridRefresh2();
				}
			}
			/*function search3(){
				var setName3		= 	$('#setName').val();
				var setId3			= 	$('#setId3').val();	
				var setCode3			= 	$('#setCode3').val();	
				var batchNo 		= 	$('#batchNo').val();
				
				if((setName3 == 0 || setName3==""|| setName3=="null") ||(setId3 == 0 || setId3==""|| setId3=="null") ||(batchNo == 0 || batchNo==""|| batchNo=="null")  && batchNo==""){
					
				}else{
					 gridRefresh3();
				}
			}*/

			function gridRefresh1() {
				var fromDate	=document.getElementById("fromDate").value;
				var toDate		=document.getElementById("toDate").value;
				var setName	=	document.getElementById("setName").value;
				var setId1		=	document.getElementById("setId1").value;
				var setCode1		=	document.getElementById("setCode1").value;
			//	var batchNo		=	document.getElementById("batchNo").value;
				var oTable1 	= $("#raisedSetTbl").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#raisedSetTbl").dataTable({
											"bServerSide": true,
											"sAjaxSource": "cssdStoreAction.do?dispatch=searchCssdStore&fromDate="+fromDate+"&toDate="+toDate+"&setName="+setName+"&setId1="+setId1+"&setCode1="+setCode1,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	
														{ "sName": "SetId"},
														{ "sName": "SetName"},
														{ "sName": "SetCode"},
														{ "sName": "Quantity"},
														{ "sName": "BatchNo"},
														{ "sName": "ExpairyDate"},
														{ "sName": "TypeOfSterilization"}
														]
										});
					//Added by Ashok					
					var myTable = $('#raisedSetTbl').dataTable();

					$('.dataTables_filter input').on('input', function() {
						var searchTerm = $(this).val();
						
							if (/['<>]/.test(searchTerm)) {
							$(this).val(""); 
							return false;  
						} else {
							myTable.fnFilter(searchTerm); 
						}
					});
										
			
				
			}
			function gridRefresh2() {
				var fromDate	=document.getElementById("fromDate").value;
				var toDate		=document.getElementById("toDate").value;
				var setName2	=	document.getElementById("setName2").value;
				var setId2		=	document.getElementById("setId2").value;
				var setCode2	=	document.getElementById("setCode2").value;
				//var batchNo		=	document.getElementById("batchNo").value;
				var oTable3 	= $("#expiredSetTbl").dataTable();
				oTable3.fnDestroy();
				oTable2		=	$("#expiredSetTbl").dataTable({
											"bServerSide": true,
											"sAjaxSource": "cssdWlAction.do?dispatch=searchExpCssdStore&fromDate="+fromDate+"&toDate="+toDate+"&setName2="+setName2+"&setCode2="+setCode2+"&setId2="+setId2,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	
														{ "sName": "SetName"},
														{ "sName": "SetId"},
														{ "sName": "SetCode"},
														{ "sName": "SendSetId"},
														{ "sName": "Quantity"},
														{ "sName": "BatchNo"},
														{ "sName": "ExpairyDate"},
														{ "sName": "TypeOfSterilization"},
														{ "sName": "Status"}
														],
						"fnDrawCallback": function () {
											$('#expiredSetTbl tr').on('click', function (e) {
												var data = "";
												if ( typeof oTable2 != 'undefined' ) {
													data=oTable2.fnGetData(this);
												}
									if(data!=null){
										if(data[7]=="ETO / PLASMA"){
											$('#myMenu2').disableContextMenuItems('#autoclave');
											$('#myMenu2').enableContextMenuItems('#eto');
										}else if(data[7]=="STEAM"){
											$('#myMenu2').enableContextMenuItems('#autoclave');
											$('#myMenu2').disableContextMenuItems('#decontamination,#inspection,#eto');
										}if(data[8]=="ReSterilization"){
											$('#myMenu2').enableContextMenuItems('#decontamination');
											$('#myMenu2').disableContextMenuItems('#autoclave,#eto,#inspection');
										}else if(data[8]=="Decontamination"){
											$('#myMenu2').disableContextMenuItems('#decontamination,#reject,,#autoclave,#eto');
											$('#myMenu2').enableContextMenuItems('#inspection');
										}else if(data[8]=="Inspection"){
											$('#myMenu2').disableContextMenuItems('#inspection,#reject,#decontamination');
										}else if(data[8]=="ETO"){
											$('#myMenu2').disableContextMenuItems('#inspection,#reject,#decontamination,#eto');
										}else if(data[8]=="AutoClaveProcess"){
											$('#myMenu2').enableContextMenuItems('#autoclave');
											$('#myMenu2').disableContextMenuItems('#inspection,#reject,#decontamination,#eto');
										} 
													$(this).contextMenu({
														menu: 'myMenu2',
														data:data															
													}, 
													function (action, el, pos, data) {
														if(action=="decontamination"){
															document.getElementById("sendsetId").value	=	data[3];
															document.getElementById("requestFrom").value	=	"expiredSet";
															document.searchForm.dispatch.value	=	'displayDecontaminationSet';
															$('#searchForm').trigger('submit');
														}else if(action=="inspection"){
															document.getElementById("sendsetId").value	=	data[3];
															document.getElementById("requestFrom").value	=	"expiredSet";
															document.searchForm.dispatch.value	=	'displayInspectionSet';
															$('#searchForm').trigger('submit');	
														}else if(action=="eto"){
															document.getElementById("sendsetId").value	=	data[3];
															document.getElementById("requestFrom").value	=	"expiredSet";
															document.searchForm.dispatch.value	=	'displayETO';
															$('#searchForm').trigger('submit');	
														}else if(action=="autoclave"){
															document.getElementById("sendsetId").value	=	data[3];
															document.getElementById("requestFrom").value	=	"expiredSet";
															document.searchForm.dispatch.value	=	'displayAutoClave';
															$('#searchForm').trigger('submit');	
														}
														
													});
												}
							});
											
											
						}
												
				});	
				//Added by Ashok
				var myTable = $('#expiredSetTbl').DataTable();
					 function handleSearchInput(event) {
						var searchTerm = $(this).val();

						if (/['<>]/.test(searchTerm)) {
							$(this).val("");  
							myTable.search('');
							myTable.draw(); 
							return; 
						}
						myTable.search(searchTerm).draw();
					}
					$('.dataTables_filter input').on('input', handleSearchInput);	
			}
			/*function gridRefresh3() {
					var fromDate=	document.getElementById("fromDate").value;
					var toDate	=	document.getElementById("toDate").value;
					var setName3=	document.getElementById("setName3").value;
					var setId3	=	document.getElementById("setId3").value;
					var setCode3	=	document.getElementById("setCode3").value;
					var oTable5 = $("#expiredRejectTbl").dataTable();
					oTable5.fnDestroy();
					oTable4		=	$("#expiredRejectTbl").dataTable({
												"bServerSide": true,
												"sAjaxSource": "cssdWlAction.do?dispatch=searchExpRejectCssdStore&fromDate="+fromDate+"&toDate="+toDate+"&setName3="+setName3+"&setCode3="+setCode3+"&setId3="+setId3,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												"aoColumns": [	
																{ "sName": "setName"},
																{ "sName": "setId",bVisible:false},
																{ "sName": "setCode"},
																{ "sName": "requestId",bVisible:false},
																{ "sName": "batchNo"},
																{ "sName": "expairyDate"},
																{ "sName": "typeOfSterilization"},
																{ "sName": "status"},
															],
						"fnDrawCallback": function () {
											$('#expiredRejectTbl tr').on('click', function (e) {
												var data = "";
												if ( typeof oTable4 != 'undefined' ) {
													data=oTable4.fnGetData(this);
												}
									if(data!=null){
										 if(data[6]=="ETO"){
										$('#myMenu3').disableContextMenuItems('#autoclave1');
										$('#myMenu3').enableContextMenuItems('#eto1');
										}else if(data[6]=="STEAM"){
										$('#myMenu3').enableContextMenuItems('#autoclave1');
										$('#myMenu3').disableContextMenuItems('#decontamination,#inspection,#eto1');
										}
										if(data[7]=="ReSterilization"){
										$('#myMenu3').enableContextMenuItems('#decontamination');
										$('#myMenu3').disableContextMenuItems('#autoclave1,#eto1,#inspection');
										}else if(data[7]=="Decontamination"){
										$('#myMenu3').disableContextMenuItems('#inspection,#autoclave1,#eto1');
										$('#myMenu3').enableContextMenuItems('#decontamination');
										}else if(data[7]=="Inspection"){
										$('#myMenu3').disableContextMenuItems('#inspection,#decontamination');
										}else if(data[7]=="ETO"){
										$('#myMenu3').disableContextMenuItems('#inspection,#decontamination,#eto1');
										}else if(data[7]=="AutoClaveProcess"){
										$('#myMenu3').enableContextMenuItems('#autoclave1');
										$('#myMenu3').disableContextMenuItems('#inspection,#reject,#decontamination,#eto1');
										
									} 
													$(this).contextMenu({
														menu: 'myMenu3',
														data:data															
													}, 
													function (action, el, pos, data) {
														//console.log(data);	
														
													  if(action=="decontamination"){
															document.getElementById("requestId").value	=	data[3];
															document.getElementById("requestFrom").value	=	"expiredSet";
															document.searchForm.dispatch.value	=	'displayDecontamination';
															$('#searchForm').trigger('submit');
														}else if(action=="inspection"){
															document.getElementById("requestId").value	=	data[3];
															document.searchForm.dispatch.value	=	'displayInspection';
															$('#searchForm').trigger('submit');	
														}else if(action=="eto1"){
															document.getElementById("requestId").value	=	data[3];
															document.searchForm.dispatch.value	=	'displayETOProcess';
															$('#searchForm').trigger('submit');	
														}else if(action=="autoclave1"){
															document.getElementById("requestId").value	=	data[3];
															document.searchForm.dispatch.value	=	'displayAutoClaveProcess';
															$('#searchForm').trigger('submit');	
														}
														
													});
												}
							});
											
											
						}
												
				});	
			}*/
			$('#search1').live('click', function (event) {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					gridRefresh1();
				}
			});
			$('#search2').live('click', function (event) {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					gridRefresh2();
				}
			});
			$('#search3').live('click', function (event) {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					gridRefresh3();
				}
			});
			function refresh(){
				gridRefresh1();
				gridRefresh2();
				//gridRefresh3();
			}
			$(function() {
				var validOptions = ["'","|","\\","~","`"];
				previousValue = "";
				$( "#setName" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=autoCssdWL",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
					
						$(" #setName").val( ui.item.name);
						$(" #setId1").val( ui.item.id);
						$(" #setCode1").val( ui.item.code);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("setName").value='';
							document.getElementById("setId1").value='';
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
					.append( "<a>" + item.name + "-" + item.id + "-" + item.code + "</a>" )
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
						$(" #setId2").val( ui.item.id);
						$(" #setCode2").val( ui.item.code);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("setName2").value='';
							document.getElementById("setId2").value='';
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
					.append( "<a>" + item.name + "-" + item.id + "-" + item.code + "</a>" )
					.appendTo( ul );
					
				};	
				
			});
			/*$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#setName3" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=autoCssdWL",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
					
						$(" #setName3").val( ui.item.name);
						$(" #setId3").val( ui.item.id);
						$(" #setCode3").val( ui.item.code);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("setName3").value='';
							document.getElementById("setId3").value='';
							document.getElementById("setCode3").value='';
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
					.append( "<a>" + item.name + "-" + item.id +"-" + item.code + "</a>" )
					.appendTo( ul );
					
				};	
				
			});*/
			
			function set(target){
					document.saveForm.dispatch.value=target;		
			}
			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
					<div style="" id="titletxt">
						<h3>CSSD Store</h3>
					</div>
				<form id="searchForm" name="searchForm"action="cssdWlAction.do" method="post">
					<div id="container">
						<div>
							<table>		
									<tr>
										<td>From Date</td>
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
											<legend>Sets in CSSD Store</legend>
										</fieldset>
									</td>
								</tr>
							</tbody>
							</table>
							<table>
								<tr></tr>
								<tr>
								<td>Set Name</td>
									<td><input type="text" id="setName" name="setName" /></td>
								<td>Set Code</td>
									<td><input type="hidden" id="setId1" name="setId1" /><input type="text" id="setCode1" name="setCode1" readonly="" /></td>
									
									<td>
									
									<td><input type="button" id="search1" name="search1" value="Search" /></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="raisedSetTbl" class="display" width="100%">
								<thead>
									<tr>
												<th>Set Id</th>
												<th>Set Name</th>	
												<th>Set Code</th>
												<th>Quantity</th>
												<th>Batch No.</th>
												<th>Expiry Date</th>
												<th>Type of Sterilization</th>
											</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
						<table width="100%">
							<tbody>
								<tr align="left">
									<td>
										<fieldset class="step">
											<legend>Expired Set for Sterilization</legend>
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
							<td>Set Code</td>
								<td><input type="text" id="setCode2" name="setCode2" readonly=""/><input type="hidden" id="setId2" name="setId2" /></td>
								
								<td>
								
								<td><input type="button" id="search2" name="search2" value="Search" /></td>
							</tr>
						</table>
						<div id="demo_jui">
							<table id="expiredSetTbl" class="display" width="100%">
								<thead>
									<tr>
												<th>Set Name</th>
												<th>Set Id</th>
												<th>Set Code</th>
												<th>Send Set Id</th>
												<th>Quantity</th>
												<th>Batch No.</th>
												<th>Expiry Date</th>
												<th>Type of Sterilization</th>
												<th>Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					<!--	<table width="100%">
							<tbody>
								<tr align="left">
									<td>
										<fieldset class="step">
											<legend>Expired Rejected Set</legend>
										</fieldset>
									</td>
								</tr>
							</tbody>
						</table>
						<table>
							<tr></tr>
							<tr>
							<td>Set Name</td>
								<td><input type="text" id="setName3" name="setName3" /></td>
							<td>Set Code</td>
								<td><input type="text" id="setCode3" name="setCode3" /><input type="hidden" id="setId3" name="setId3" /></td>
								<td>By BatchNo</td>
								<td>
								<td><input type="text" id="batchNo" name="batchNo" /></td>
								<td><input type="button" id="search3" name="search3" value="Search" /></td>
							</tr>
						</table>
						<div id="demo_jui">
							<table id="expiredRejectTbl" class="display" width="100%">
								<thead>
									<tr>
												<th>setName</th>
												<th>setId</th>
												<th>setCode</th>
												<th>requestId</th>
												<th>batchNo</th>
												<th>expiryDate</th>
												<th>typeOfSterilization</th>
												<th>status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>-->
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="setId1" id="setId1"/>
						<input type="hidden" name="requestFrom" id="requestFrom"/>
						<input type="hidden" name="sendsetId" id="sendsetId"/>
						<input type="hidden" name="requestId" id="requestId"/>
				</form>
					</div>
			</div>
		</div>
		<ul id="myMenu2" class="contextMenu">
			<li ><a href="#decontamination">Decontamination</a></li>
			<li ><a href="#inspection">Inspection</a></li>
			<li ><a href="#eto">ETO/PLASMA</a></li>
			<li ><a href="#autoclave">Autoclave/Processing</a></li>
		</ul>
		<ul id="myMenu3" class="contextMenu">
			<li ><a href="#decontamination">Decontamination</a></li>
			<li ><a href="#inspection">Inspection</a></li>
			<li ><a href="#eto1">ETO</a></li>
			<li ><a href="#autoclave1">Autoclave/Processing</a></li>
		</ul>
		<style>
				table.display {
		width:100% !important;
	}
	table.display tr th  {
		width:auto !important;
	}
		</style>
	</body>
		