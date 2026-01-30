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
		
	/* 	function search1(){
			alert('in search');
			var fromDate		= 	$('#fromDate').val();
			var toDate			= 	$('#toDate').val();	
			var leaveID 		= 	$('#leaveHeaderId').val();
			var status 			= 	$('#status').val();
			if((fromDate == 0 || fromDate==""|| fromDate=="null") ||(toDate == 0 || toDate==""|| toDate=="null") && leaveID==""){
				
			}else{
				 gridRefresh();
			}
		}
		
		$('#leaveWLTbl tbody tr').live('click', function (event) {
			
			$(oTable.fnSettings().aoData).each(function () {
				$(this.nTr).removeClass('row_selected');
			});
			$(event.target.parentNode).addClass('row_selected');
		});	

		function gridRefresh() {
			var fromDate	=document.getElementById("fromDate").value;
			var toDate		=document.getElementById("toDate").value;
			// var fromStore	=	document.getElementById("fromStore").value;
			// var toStore		=	document.getElementById("toStore").value;
			var oTable1 	= $("#leaveWLTbl").dataTable();
			oTable1.fnDestroy();
			oTable		=	$("#leaveWLTbl").dataTable({
										"bServerSide": true,
										"sAjaxSource": "supervisorWorkListAction.do?dispatch=searchSupervisorWL&fromDate="+fromDate+"&toDate="+toDate+"&fromStore="+fromStore+"&toStore="+toStore+"&status="+status,
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										"aoColumns": [	
													{ "sName": "employeeId"},
										            { "sName": "employeeName" },
													{ "sName": "department"},
													{ "sName": "position"},
													{ "sName": "status"},													
													],
										"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
												if (aData[6] == "Partial Issued") {
													$('td', nRow).css("background-color", "#CCCCFF");
												}                  
											},
										"fnRowCallback": function( nRow, aData, iDisplayIndex,iDisplayIndexFull) {
												if (aData[6] == "Rejected") {
													$('td', nRow).css("background-color", "#FF0000");
												}                  
											},
										"fnDrawCallback": function () {
												 	$('#leaveWLTbl tr').on('click', function (e) {
														var data = "";
														if ( typeof oTable != 'undefined' ) {
															data=oTable.fnGetData(this);
														}
														var k = data[6].trim();	
														if(data!=null ){
														 if(k=="pending"){
																$('#myMenu').enableContextMenuItems('#issueIndent,#reject');
															}else if(k=="Approved"){
																$('#myMenu').disableContextMenuItems('#pending,#reject');
															}else if(k=="Rejected"){
																$('#myMenu').disableContextMenuItems('#approve,#pending');
															}else if(k=="Approved"){
																$('#myMenu').disableContextMenuItems('#pending,#reject');
															}
															$(this).contextMenu({
																menu: 'myMenu',
																data:data															
															}, 
															function (action, el, pos, data) {
																//console.log(data);		
																if(action=="issueIndent"){
																	document.getElementById('leaveHeaderId').value	=	data[0];
																	document.empLeaveForm.dispatch.value	=	'getIssueIndentDetails';
																	$('#empLeaveForm').trigger('submit');
																}else if(action=="completePartialIssue"){
																	document.getElementById('leaveHeaderId').value	=	data[0];
																	document.empLeaveForm.dispatch.value	=	'displayIssueIndentDetails';
																	$('#empLeaveForm').trigger('submit');
																}
																else if(action=="reject"){
																	document.getElementById('leaveHeaderId').value	=	data[0];
																	document.empLeaveForm.dispatch.value	=	'displayCreateIndentDetails';
																	$('#empLeaveForm').trigger('submit');
																	
																}		
															});
														}
													});
												}
									} );			
		} */
		
			$('#leaveWLTbl tbody tr').live('click', function (event) {
				$('#fromDate').removeClass('validate[required,custom[custdate],past[now]]');
				$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]]');	
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display*/
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("leaveHeaderId").value	=	aData[2];
					document.empLeaveForm.dispatch.value	=	'displayEmpLeaveApprove';
					$('#empLeaveForm').trigger('submit');
				}
			});
			$(function () {
			$("#search").click(function() {
				var formStatus = $('#empLeaveForm').validationEngine('validate');
				if(formStatus) {
					var fromDate=	document.getElementById("fromDate").value;
					var toDate	=	document.getElementById("toDate").value;
					var oTable1 = $("#leaveWLTbl").dataTable();
					oTable1.fnDestroy();
					oTable		=	$("#leaveWLTbl").dataTable({
												"bServerSide": true,
												"sAjaxSource": "employeeWorkListAction.do?dispatch=searchEmployeeWL&fromDate="+fromDate+"&toDate="+toDate,
												"bProcessing": true,
												"sPaginationType": "full_numbers",
												"bJQueryUI": true,
												
									} );
				}
			});
		});
			function gridRefresh() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var oTable1 = $("#leaveWLTbl").dataTable();
				oTable1.fnDestroy();
				oTable		=	$("#leaveWLTbl").dataTable({
											"bServerSide": true,
											"sAjaxSource": "employeeWorkListAction.do?dispatch=searchEmployeeWL&fromDate="+fromDate+"&toDate="+toDate,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true
								} );
			}
			
		var oTable;
			$(document).ready(function () {
				$("#empLeaveForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				gridRefresh();
			});
			
			function refresh(){
				gridRefresh();
			}
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Employee WL</h3>
				</div>
				<form id="empLeaveForm" name="empLeaveForm" action="employeeWorkListAction.do" method="post">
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
									                              <%		}}}catch(Exception ex) {
													                          ex.printStackTrace();} 	%> </select>
													     </td>
										<td><input type="button" value="search"  id="search" name="search" /> </td>				 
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
										<th>Employee ID</th>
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
					<input type="hidden" name="returnHeaderId" id="returnHeaderId"/>
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
			<li><a href="#pending"></a></li>
			<li><a href="#approve">Approve</a></li>
			<li><a href="#reject">Reject</a></li>
		</ul>
		
	</body>