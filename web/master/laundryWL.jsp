<%@ page import="java.util.Date"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%Utility util 				=	Utility.getInstance();
SimpleDateFormat sdf		=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
SimpleDateFormat upSdf		=	new SimpleDateFormat("dd/MM/yyyy");
HttpSession session1		=	request.getSession(false);
UserProfilesTbl user	=	(UserProfilesTbl)session1.getAttribute("LoginDetails");%>
<jsp:useBean id="bean" class="com.cgsl.neura.bean.NursingCategoryAssgnTbl" scope="page" />
<head>
<script language="javaScript" type="text/javascript" src="js/dateValidate.js"></script>	
	<script type="text/javascript">
			$(function() {
				$('#fromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					//onSelect: checkGreaterDate,
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					//onSelect: checkGreaterDate,
				});
			});
			$("#laundryWl tbody tr").live('dblclick', function(event) {
				$(oTableOpd	.fnSettings().aoData).each(function() {
				$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTableOpd.fnGetData(this); // get datarow
				/*assign a value to display*/
				if ( aData[7] == 'Pending') { // null if we clicked on title row
					document.getElementById("fromStore").value = aData[9];
					document.getElementById("laundryRequestItemId").value = aData[10];
					document.laundryWlForm.dispatch.value = 'displayIssueItem';
					$('#laundryWlForm').trigger('submit');
				}
			});
			function search1() {
				var fromStore 		= 	$('#fromStore').val();
				var toStore			= 	$('#toStore').val();	
				var requestId1 	= 	$('#requestId1').val();
				 var status 			= 	$('#status').val();
			if((fromStore == 0 || fromStore==""|| fromStore=="null") ||(toStore == 0 || toStore==""|| toStore=="null") && requestId1==""){
				} else {
					gridRefresh1();
				}
			}
			function gridRefresh1(){
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var floorId	=	document.getElementById("fromStore").value;
				var floorId1	=	document.getElementById("toStore").value;
				var oTable1 = $("#laundryWl").dataTable();
				oTable1.fnDestroy();
				oTableOpd		=	$("#laundryWl").dataTable({										
										"bServerSide": true,
										"sAjaxSource": "housekeepingWorkListAction.do?dispatch=searchLaundryWlForRequestItem&fromDate="+fromDate+"&toDate="+toDate+"&fromStore="+floorId+"&toStore="+floorId1+"&status="+status,
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										"aoColumns": [	
													{ "sName": "LaundryId"},
										            { "sName": "fromStore" },
													{ "sName": "tostore"},
													{ "sName": "loginBy"},
													{ "sName": "approvedBy"},
													{ "sName": "date"},
													{ "sName": "requestedQty"},
													{ "sName": "requestedDiscQty"},
													{ "sName": "status"},
													{ "sName": "itemId",bVisible:false},
													],
													"fnDrawCallback": function() {
															$('#laundryWl tr').on('mouseenter', function (e) {
																var data = "";
																if ( typeof oTableOpd != 'undefined' ) {
																	data = oTableOpd.fnGetData(this);
																	if(data!=null){
																		    if(data[6]=="Pending"){
																				$('#myMenu').disableContextMenuItems('#issue');
																				$('#myMenu').enableContextMenuItems('#accept');	
																			}else if(data[6]=="accept"){
																				$('#myMenu').disableContextMenuItems('#accept');
																				$('#myMenu').enableContextMenuItems('#issue');
																			}
																		$(this).contextMenu({
																				menu: 'myMenu',
																				data:data															
																			},

															function (action, el, pos, data) {
																if(action =="accept"){
																	var jqxhr = $.post("housekeepingWorkListAction.do?dispatch=updateStatus",{type: "data",requestedQty:data[7],itemId:data[9],fromStore:data[1],requestedId:data[0],status:action,success: function (data){
																	} }).done(function(responseText) { 	
																		if(responseText == "success") {																				
																			oTableOpd.fnDraw();	
																		} 
																		gridRefresh1();
																	})
																}
																if (action =="issue") { // null if we clicked on title row
																//alert(data[0]);
																		document.getElementById("fromStore").value = data[1];
																		document.getElementById("laundryRequestItemId").value = data[0];
																		document.laundryWlForm.dispatch.value = 'displayIssueItem';
																		$('#laundryWlForm').trigger('submit');
																	}
																
														});
													}
												}	
											});
												$('#myMenu tr').on('mouseout', function (e) {
																$(".contextMenu").hide();
															});
										}			
				});
			}

			$('#search').live('click', function (event) {
				gridRefresh1();
			});

			$('#search1').live('click', function (event) {
				gridRefresh1();
			});
			/* Ajax Data grid*/
			var oTableOpd;
			var oTable;
			var sampleTable;
			$(document).ready(function () {
				$("#laundryWlForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
		<%		if(request.getAttribute("status") != null) {
				String status 	=	(String) request.getAttribute("status"); %>
				//alert("Status"+status);
				jQuery.blockUI( { 
		            theme:     true, 
		            title:    'Laundary', 
		            message:  '<%=status%>', 
		            timeout:   2000 
		        });
	<%		}	%>	
			gridRefresh1();
			
		});
		
		function refresh(){
			gridRefresh1();
		}
		
		function set(target) {
			document.saveForm.dispatch.value = target;
		}
	</script>
</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Laundry Worklist</h3>
				</div>
		<!--  	<form id="laundryWlForm" name="laundryWlForm" action="laundryWlAction.do" method="post">-->
				<form id="laundryWlForm" name="laundryWlForm" action="housekeepingWorkListAction.do" method="post">
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate]] text-input datepicker" onblur="checkGreaterDate();"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate]] text-input datepicker" onblur="checkGreaterDate();"/></td>
									<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Request for Cleaned Linen</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							<table>
								<tr></tr>
								<tr>
									<td width="50%" align="right">From Store</td>
							<td>
								<select name="fromStore" id="fromStore" class=" input_field_ldropdown validate[optional]" >
									<option value="">Select</option>
									<option value="1034">LAUNDRY FIRST FLOOR BLOCK 3</option>
									
								</select>
							</td></tr><tr>
							<td width="50%" align="right"> To Store</td>
							<td>
								<select name="toStore" id="toStore" class=" input_field_ldropdown validate[optional]" >
									<option value="">Select</option>
									 <option value="1033">LAUNDRY STORE</option>
									
								</select>
							</td>	
									<td align="right"><input type="button" id="search1" name="search1" value="Search" /></td>
								</tr>
							</table>
						
							<table id="laundryWl" class="display" width="100%">
								<thead>
									<tr>
										<th>Laundry ID</th>
										<th>From Store</th>
										<th>To Store</th>
										<th>Login By</th>
										<th>Approved By</th>
										<th>Requested Date</th>
										<th>Status</th>
										<th>Requested Qty</th>
										<th>Requested Description Qty</th>
										<th>Item Id</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>							
						</div>
					</div>
					<input type="hidden" id="requestId" name="requestId"/>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="laundryRequestItemId" id="laundryRequestItemId"/>
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
		    <li><a href="#accept">Accept</a></li>
		    <li><a href="#issue">Issue</a></li>
		</ul>
	</body>