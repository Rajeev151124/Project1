<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<%@ page import="com.cgsl.neura.hrutility.HrUtility" %>
<% SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy"); %>

<%	HrUtility util = HrUtility.getInstance(); 
	Utility util1			= 	Utility.getInstance();
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd/MM/yyyy");
	//SimpleDateFormat sdf2	=	new SimpleDateFormat(util1.getDateFormat());
	SimpleDateFormat sdf3   =   new SimpleDateFormat("MMM/yyyy");
	Date date				=	new Date();
	ArrayList list	=	new ArrayList();
%>

	<head>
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
		
		});
		
		
		
		/*$('#leaveWLTbl tbody tr').live('dblclick', function (event) {
			$('#fromDate').removeClass('validate[required,custom[custdate],past[now]]');
			$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]]');	
			var aData = oTable.fnGetData(this); // get datarow
			//assign a value to display
			if (null != aData) {  // null if we clicked on title row
				document.getElementById("leaveHeaderId").value	=	aData[0];
				document.searchForm.dispatch.value	=	'displayEmployee';
				$('#searchForm').trigger('submit');
			}
		});*/
		$(function () {
			$("#search").click(function() {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					var fromDate=	document.getElementById("fromDate").value;
					var toDate	=	document.getElementById("toDate").value;
					var department=	document.getElementById("department").value
					var oTable1 = $("#leaveWLTbl").dataTable();
					oTable1.fnDestroy();
					oTable		=	$("#leaveWLTbl").dataTable({
												"bServerSide": true,
												"sAjaxSource": "employeeWorkListAction.do?dispatch=searchEmployeeWL&fromDate="+fromDate+"&toDate="+toDate+"&department="+department,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												"aoColumns": [	
													{ "sName": "leaveID"},
										            { "sName": "employee ID" },
													{ "sName": "employee Name"},
													{ "sName": "department"},
													{ "sName": "position"},
													{ "sName": "status"},
													],
											"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
												if (aData[5] == "Cancelled") {
													$('td', nRow).css("background-color", "#CCCCFF");
												}                  
											},
											"fnDrawCallback": function () {
												 	$('#leaveWLTbl tr').on('click', function (e) {
														var data = "";
														if ( typeof oTable != 'undefined' ) {
															data=oTable.fnGetData(this);
														}
														if(data!=null ){
														 if(data[5]=="pending"){
																$('#myMenu').enableContextMenuItems('#cancel');
																$('#myMenu').enableContextMenuItems('#display');																
															}else{
																$('#myMenu').enableContextMenuItems('#display');
																$('#myMenu').disableContextMenuItems('#cancel');
															}
															$(this).contextMenu({
																menu: 'myMenu',
																data:data															
															}, 
															function (action, el, pos, data) {
																//console.log(data);		
																if(action=="display"){
																	document.getElementById('leaveHeaderId').value	=	data[0];
																	document.searchForm.dispatch.value	=	'displayEmployee';
																	$('#searchForm').trigger('submit');
																}else if(action=="cancel"){
																	/*document.getElementById('leaveHeaderId').value	=	data[0];
																	document.searchForm.dispatch.value	=	'cancelEmpLeave';
																	$('#searchForm').trigger('submit');*/
																	reasonForCanc();
																}		
															});
														}
													});
											}
												
									} );
				}
			});
		});
		function dateFormat(date, format) {
			// Calculate date parts and replace instances in format string accordingly
			format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
			format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
			format = format.replace("YYYY", date.getFullYear());
			return format;
		}
		function gridRefresh() {
			var fromDate=	document.getElementById("fromDate").value;
			var toDate	=	document.getElementById("toDate").value;
			var department=	document.getElementById("department").value
			var oTable1 = $("#leaveWLTbl").dataTable();
			oTable1.fnDestroy();
			oTable		=	$("#leaveWLTbl").dataTable({
										"bServerSide": true,
										"sAjaxSource": "employeeWorkListAction.do?dispatch=searchEmployeeWL&fromDate="+fromDate+"&toDate="+toDate+"&department="+department,
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										"aoColumns": [	
													{ "sName": "leaveID"},
										            { "sName": "employee ID" },
													{ "sName": "employee Name"},
													{ "sName": "department"},
													{ "sName": "position"},
													{ "sName": "status"},
													],
											"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
												if (aData[5] == "Cancelled") {
													$('td', nRow).css("background-color", "#CCCCFF");
												}                  
											},
											"fnDrawCallback": function () {
												 	$('#leaveWLTbl tr').on('click', function (e) {
														var data = "";
														if ( typeof oTable != 'undefined' ) {
															data=oTable.fnGetData(this);
														}
														if(data!=null ){
														 if(data[5]=="pending"){
																$('#myMenu').enableContextMenuItems('#cancel');
																$('#myMenu').enableContextMenuItems('#display');																
															}else{
																$('#myMenu').enableContextMenuItems('#display');
																$('#myMenu').disableContextMenuItems('#cancel');
															}
															$(this).contextMenu({
																menu: 'myMenu',
																data:data															
															}, 
															function (action, el, pos, data) {
																//console.log(data);		
																if(action=="display"){
																	document.getElementById('leaveHeaderId').value	=	data[0];
																	document.searchForm.dispatch.value	=	'displayEmployee';
																	$('#searchForm').trigger('submit');
																}else if(action=="cancel"){
																	/*document.getElementById('leaveHeaderId').value	=	data[0];
																	document.searchForm.dispatch.value	=	'cancelEmpLeave';
																	$('#searchForm').trigger('submit');*/
																	reasonForCanc(data[0]);
																}		
															});
														}
													});
											}
							} );
		}
			
		var oTable;
		$(document).ready(function () {
			$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			gridRefresh();
		});
		
		function refresh(){
			gridRefresh();
		}
		function reasonForCanc(leaveHeaderId){
			$('#search_form').empty();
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
			//leaveHeaderId
			var ccHidElement1 = document.createElement("input");
				ccHidElement1.setAttribute("type", "hidden");
				ccHidElement1.setAttribute("name", "leaveHdrId");
				ccHidElement1.setAttribute("id","leaveHdrId" );
				ccHidElement1.setAttribute("value", leaveHeaderId);
				
			var formEl = document.createElement("form");
				formEl.setAttribute("name","dialForm");
				formEl.setAttribute("id","dialForm");
			ccLabel.appendChild(ccElement);
			/*ccLabel.appendChild(ccHidElement);*/
			ccLabel.appendChild(ccHidElement1);
			divTag1.appendChild(ccLabel);
			formEl.appendChild(divTag1);
			$('#search_form').append(formEl);
			$("#dialForm").validationEngine();
			$( "#search_form" ).dialog( "open" );
		}
		$(function() {
			$( "#search_form" ).dialog({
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
							document.getElementById("reasonForCancellation").value=document.getElementById("reason").value;
							document.getElementById("leaveHeaderId").value=document.getElementById("leaveHdrId").value;
							if(document.getElementById("reasonForCancellation").value==""){
								alert('Please Enter Reason For Cancellation');
							}else{
								setForCancel('cancelEmpLeave');
								$( this ).dialog( "close" );
							}
						}	
					}   
				},
				close: function() {
				
				}
			});
		});
		function setForCancel(target){
			document.searchForm.dispatch.value	=	target;
			$('#searchForm').trigger('submit');
		}
		</script>
	</head>
	<body id="dt_example">
	<div id="search_form" title="Cancel leave"></div>
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Employee WL</h3>
				</div>
				<form id="searchForm" name="searchForm" action="employeeWorkListAction.do" method="post">
					<div id="container">
						<div>
							<table width="100%">
								<tbody>
									<tr>
										<td>From Date</td>
										<td align="left"><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
										<td>To Date</td>
										<td align="left"><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
										
										<td>Department</td>
										<td><select  id="department" name="department" class="input_field_mdropdown validate[optional]" >
											<option value="">Select</option>
												  <%try {
															  Hashtable ht		= 	util.getDepartmentType();
															  ArrayList listOfIds =	(ArrayList)ht.get("Ids");
															  int id				=	0; 
															  String desc			=	"";
															  if(listOfIds != null) {
																 for(int i=0;i<listOfIds.size();i++) {
																	 id 			= 	Integer.parseInt(listOfIds.get(i).toString());
																	 desc 		    = 	ht.get(id).toString();	%>
																	<option value="<%=id%>"> <%=desc%></option>					 
											<%		  }}}catch(Exception ex) {
															  ex.printStackTrace();} 	%> </select>
										</td>
										<td><input type="button" value="Search"  id="search" name="search" /> </td>				 
										<td align="right" ><a href="javascript:refresh();" ><b>Refresh</b></a></td>										
									</tr>
								</tbody>
							</table>
							<table width="100%">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>Employee Work List</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
							</table>							
						</div>
						<div id="demo_jui">
							<table id="leaveWLTbl" class="display" width="100%">
								<thead>
									<tr>
								     	<th>Leave Id</th>
										<th>Employee Id</th>
										<th>Employee Name</th>
										<th>Department</th>
										<th>Position</th>
										<th>Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>						
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="leaveHeaderId" id="leaveHeaderId"/>
					<input type="hidden" name="reasonForCancellation" id="reasonForCancellation"/>
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
			<li><a href="#display">Display</a></li>
			<li><a href="#cancel">Cancel</a></li>
		</ul>
		
	</body>