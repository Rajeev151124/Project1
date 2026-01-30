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
				gridRefresh() ;
				gridRefresh1();
			});
		
		
			function search(){
				var fromStore 		= 	$('#fromStore').val();
				var toStore			= 	$('#toStore').val();	
				var transferID 		= 	$('#transferHeaderId').val();
				//var status 			= 	$('#status').val();
				if((fromStore == 0 || fromStore==""|| fromStore=="null") ||(toStore == 0 || toStore==""|| toStore=="null") && transferID==""){
					
				}else{
					 gridRefresh();
				}
			}
			
		function search2(){
			var fromStore 		= 	$('#fromStore').val();
			var toStore			= 	$('#toStore').val();	
			var returnID 		= 	$('#returnHeaderId').val();
			var status 			= 	$('#status').val();
			if((fromStore == 0 || fromStore==""|| fromStore=="null") ||(toStore == 0 || toStore==""|| toStore=="null") && returnID==""){
				
			}else{
				gridRefresh1();
			}
		}
			
			function gridRefresh() {
					var fromDate=	document.getElementById("fromDate").value;
					var toDate	=	document.getElementById("toDate").value;
					var fromStore=	document.getElementById("fromStore").value;
					var toStore	=	document.getElementById("toStore").value;
					var oTable1 = $("#transferWL").dataTable();
					oTable1.fnDestroy();
					oTable		=	$("#transferWL").dataTable({
												"bServerSide": true,
												"sAjaxSource": "storeTransferWLAction.do?dispatch=searchTransferApproveWL&fromDate="+fromDate+"&toDate="+toDate+"&fromStore="+fromStore+"&toStore="+toStore,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												"aoColumns": [	{ "sName": "transferHeaderId" },
																//{ "sName": "sent Qty"},
																//{ "sName": "UOM"},
																{ "sName": "FromStore"},
																{ "sName": "ToStore"},
																{ "sName": "Approved By"},
																//{ "sName": "Transfer By"},
																{ "sName": "Date&Time"},
																//{ "sName": "MRP"},
																//{ "sName": "ExpairyDate"},
																//{ "sName": "BatchNo"},
																{ "sName": "fromstoreStatus"},
																{ "sName": "tostoreStatus"},
																{ "sName": "Remarks"}
																],
																																																	
													
											"fnDrawCallback": function () {
												 	$('#transferWL tr').on('click', function (e) {
														var data = "";
														if ( typeof oTable != 'undefined' ) {
															data=oTable.fnGetData(this);
														}
														if(data!=null ){
															var status	=	data[6].trim();
															if(status=="Acknowledged"){
																//alert("---data---");
																$('#myMenu').disableContextMenuItems('#acknowledge');																
															}else{
																$('#myMenu').enableContextMenuItems('#acknowledge');
															}
															/*if(data[6]=="Partial Acknowledged"){
															$('#myMenu').disableContextMenuItems('#acknowledge');
															}*/
															$(this).contextMenu({
																menu: 'myMenu',
																data:data															
															}, 
															function (action, el, pos, data) {
																//console.log(data);		
																if(action=="acknowledge"){
																	document.getElementById('transferHeaderId').value	=	data[0];
																	document.searchForm.dispatch.value	=	'displayStoreTransferIndent';
																	$('#searchForm').trigger('submit');
																}
																	
															});
														}
													});
										}
										} );
			}
					
					
				function gridRefresh1() {
				var fromDate	=document.getElementById("fromDate").value;
				var toDate		=document.getElementById("toDate").value;
				var fromStore=	document.getElementById("fromStore1").value;
				var toStore	=	document.getElementById("toStore1").value;
				var oTable2 = $("#returnWl").dataTable();
				oTable2.fnDestroy();
				oTable3		=	$("#returnWl").dataTable({
											"bServerSide": true,
											"sAjaxSource": "storeTransferWLAction.do?dispatch=searchReturnForSubstore&fromDate="+fromDate+"&toDate="+toDate+"&fromStore="+fromStore+"&toStore="+toStore,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	
											            { "sName": "returnHeaderId" },
														{ "sName": "returnBy"},
														{ "sName": "approvedBy"},
														{ "sName": "fromStore"},
														{ "sName": "toStore"},
														{ "sName": "date&Time"},
														{ "sName": "remarksbysubstore"},
														{ "sName": "remarksbymainstore"},
														{ "sName": "substorestatus"},
														{ "sName": "mainstorestatus"},
														],
								
								} );
		}		
			/*$('#transferWL tbody tr').live('dblclick', function (event) {
				//change the color of the row which is selected
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});*/
			$('#returnWl tbody tr').live('dblclick', function (event) {
				$('#fromStore').removeClass('validate[required,custom[custdate],past[now]]');
				$('#toStore').removeClass('validate[required,custom[custdate],future[#fromStore],past[now]]');		
				var aData = oTable3.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData && aData[9]!=='Accepted') {  // null if we clicked on title row
					if(aData[9]=="Partial Accepted"){					//var url='returnIndentAction.do?dispatch=returndisplay&returnHeaderId='+aData[0];
					//var targetWin = window.open(url,'123','scrollbars=yes;dialogWidth:800; dialogHeight:550;');
					document.getElementById('returnHeaderId').value	=	aData[0];
					document.searchForm.dispatch.value	=	'getReturnsReceiveDetails';
					$('#searchForm').trigger('submit');
					}else {
					document.getElementById('returnHeaderId').value	=	aData[0];
					document.searchForm.dispatch.value	=	'getReturnsReceiveDetails';
					$('#searchForm').trigger('submit');
					}
				}
			});
			$('#search').live('click', function (event) {
				$('#fromStore').removeClass('validate[required]');
				$('#toStore').removeClass('validate[required]');
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					gridRefresh();
				}
			});
			$('#search2').live('click', function (event) {
				//alert("------search222-------");
				$('#toStore').removeClass('validate[required]');
				$('#fromStore').removeClass('validate[required]');
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					gridRefresh1();
				}
			});
			var oTable;
			var oTable3;
			
			/* Ajax Data grid*/
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			    $("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});				
				//gridRefresh();
			});
			function refresh(){
				gridRefresh();
				gridRefresh1();
			}
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			</script>
			</head>
			<body id="dt_example">
				<div id="content">
					<div id="wrapper">
						<div style="" id="titletxt">
							<h3>Store Transfer Approve WL </h3>
						</div>
						<form id="searchForm" name="searchForm" action="storeTransferWLAction.do" method="post">
							<div id="container">
								<div>
									<table width="100%">
										<tbody>
											<tr align="left">
												<td>										
												<h4> Sub-StoreTransfer</h4>
												
												</td>
											</tr>
										<tr align="left">
												<td>
										  	<table>
												<tr>
													<td id="fromDateLbl">From Date</td>
													<td>
														<input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[optional,custom[custdate],past[now]] text-input datepicker"/>
														<input type="hidden" name="frDate" id="frDate"/>
													</td>
													<td id="toDateLbl">To Date</td>
													<td>
														<input type="text" id="toDate" name="toDate" class="input_field_medium validate[optional,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
														<input type="hidden" name="tDate" id="tDate"/><a href="javascript:refresh();" ><b>Refresh</b></a>	
														<td align="right" width="53%"></td>
													</td>
												</tr>
											</table>
												</td>
										</tr>
										</tbody>
									</table>
									<table>
										<tr></tr>
										<tr>
											<td>From Store</td>
											<td>
												<select name="fromStore" id="fromStore" class="input_field_mdropdown validate[optional]" >
												<option value="">Select</option>
												<% try {	    
													Hashtable ht		= 	util.getFromStore();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													String  id			=   "";
													String desc			=	"";
													for(int i=0;i<listOfIds.size();i++) {
														id 				= listOfIds.get(i).toString();
														desc 			= 	ht.get(id).toString();%>
														<option value="<%=id%>" > <%=desc%></option>
									<%				}
											} catch (Exception e) {
												e.printStackTrace();
											} 	%>
												</select>
											</td>
											<td>To Store</td>
											<td>
												<select name="toStore" id="toStore" class="input_field_mdropdown validate[optional]" >
												<option value="">Select</option>
												<% try {	    
													Hashtable ht		= 	util.getFromStore();
													ArrayList listOfIds =	(ArrayList) ht.get("Ids");
													String  id			=   "";
													String desc			=	"";
													for(int i=0;i<listOfIds.size();i++) {
														id 				= listOfIds.get(i).toString();
														desc 			= 	ht.get(id).toString();%>
														<option value="<%=id%>" > <%=desc%></option>
									<%				}
											} catch (Exception e) {
												e.printStackTrace();
											} 	%>
												</select>
											</td>
											
											<td align="right"><input type="button" id="search" name="search" value="Search" /></td>
										</tr>
									</table>
								</div>
								<div id="demo_jui">
									<table id="transferWL" class="display" width="100%">
										<thead>
											<tr>
												<th>Transfer ID</th>
											<!--<th>sent Qty</th>-->
											<!--<th>UOM</th>-->
												<th>From Store</th>
												<th>To Store</th>
												<th>Transfer By</th>
											<!--<th>Approved By</th>-->
												<th>Date & Time</th>
											<!--<th>MRP</th>-->
											<!--<th>ExpairyDate</th>-->
											<!--<th>BatchNo</th>-->
												<th>To Store Status</th>
												<th>From Store Status</th>												  
												<th>Remarks</th>
											</tr>
										</thead>
										<tbody> </tbody>
									</table>
								</div>
							</div>
							<div id="demo_jui">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Returns from Sub-Store</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table>
								<tr></tr>
								<tr>
									<td>From Store</td>
									<td>
										<select name="fromStore1" id="fromStore1" class="input_field_mdropdown validate" >
										<option value="">Select</option>
										<% 	try{
									Hashtable ht= util.getFromStore();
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
									<td>To Store</td>
									<td>
										<select name="toStore1" id="toStore1" class="input_field_mdropdown validate" >
										<option value="">Select</option>
										<% 	try{
									Hashtable ht= util.getFromStore();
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
							
							<table id="returnWl" class="display" width="100%">
								<thead>
									<tr>
										<th>Return Id</th>
										<th>Return By</th>
										<th>Approved By</th>
										<th>From Store </th>
										<th>To Store</th>
										<th>Date & Time</th>
										<th>Remarks by Sub-store</th>
										<th>Remarks by Main store</th>
										<th>Sub-Store Status</th>
										<th>Main Store Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							
						</div>
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="transferHeaderId" id="transferHeaderId"/>
							<input type="hidden" name="returnHeaderId" id="returnHeaderId"/>
						</form>
					</div>
				</div>
				<ul id="myMenu" class="contextMenu">
					<li ><a href="#acknowledge">Acknowledge</a></li>
				</ul>
			</body>