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
		function dateFormat(date, format) {
			// Calculate date parts and replace instances in format string accordingly
			format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
			format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
			format = format.replace("YYYY", date.getFullYear());
			return format;
		}
		$('#leaveCancellationTbl tbody tr').live('dblclick', function (event) {
				/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
		$('#leaveCancellationTbl tbody tr').live('dblclick', function (event) {
			$('#fromDate').removeClass('validate[required,custom[custdate],past[now]]');
			$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]]');	
			var aData = oTable.fnGetData(this); // get datarow
			/*assign a value to display*/
			if (null != aData) { 
				if (aData[5]=='pending' || aData[5]=='Partial Approved' || aData[5]=='Approved') {  // null if we clicked on title row
					document.getElementById("leaveHeaderId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayLeaveCancellationDetails';
					$('#searchForm').trigger('submit');
				}
			}
		});
		$(function () {
			$("#search").click(function() {
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					var fromDate=	document.getElementById("fromDate").value;
					var toDate	=	document.getElementById("toDate").value;
					var department=	document.getElementById("department").value
					var oTable1 = $("#leaveCancellationTbl").dataTable();
					oTable1.fnDestroy();
					oTable		=	$("#leaveCancellationTbl").dataTable({
												"bServerSide": true,
												"sAjaxSource": "ApprovedLeaveCancellationAction.do?dispatch=searchLeaveCancaellationWL&fromDate="+fromDate+"&toDate="+toDate+"&department="+department,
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
			var department=	document.getElementById("department").value
			var oTable1 = $("#leaveCancellationTbl").dataTable();
			oTable1.fnDestroy();
			oTable		=	$("#leaveCancellationTbl").dataTable({
										"bServerSide": true,
										"sAjaxSource": "ApprovedLeaveCancellationAction.do?dispatch=searchLeaveCancaellationWL&fromDate="+fromDate+"&toDate="+toDate+"&department="+department,
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true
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
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
				<h3>Approved Leave Cancellation</h3>
				</div>
				<form id="searchForm" name="searchForm" action="ApprovedLeaveCancellationAction.do" method="post">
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
													<legend>Approved Leave Cancellation Work List</legend>
												</fieldset>
											</td>
										</tr>
									</tbody>
							</table>							
						</div>
						<div id="demo_jui">
							<table id="leaveCancellationTbl" class="display" width="100%">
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