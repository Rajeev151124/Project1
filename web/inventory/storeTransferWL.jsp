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
			gridRefresh();	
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
		function gridRefresh() {
			var fromDate=	document.getElementById("fromDate").value;
			var toDate	=	document.getElementById("toDate").value;
			var fromStore=	document.getElementById("fromStore").value;
			var toStore	=	document.getElementById("toStore").value;
			var oTable1 = $("#transferWL").dataTable();
			oTable1.fnDestroy();
			oTable		=	$("#transferWL").dataTable({
										"bServerSide": true,
										"sAjaxSource": "storeTransferWLAction.do?dispatch=searchTransferWL&fromDate="+fromDate+"&toDate="+toDate+"&fromStore="+fromStore+"&toStore="+toStore,
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										"aoColumns": [	{ "sName": "transferHeaderId" },
														//{ "sName": "sent Qty"},
														//{ "sName": "UOM"},
														{ "sName": "FromStore"},
														{ "sName": "ToStore"},
														{ "sName": "IndentBy"},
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
															
								} );
		}
		$('#transferWL tbody tr').live('dblclick', function (event) {
			/*change the color of the row which is selected*/
			$(oTable.fnSettings().aoData).each(function () {
				$(this.nTr).removeClass('row_selected');
			});
			$(event.target.parentNode).addClass('row_selected');
		});
		
		$('#transferWL tbody tr').live('dblclick', function (event) {
			$('#fromDate').removeClass('validate[required,custom[custdate],past[now]]');
			$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]]');			
			var aData = oTable.fnGetData(this); // get datarow
			var status	=	aData[6].trim();
			/*assign a value to display*/
			if (null != status && status!='Issued') {  // null if we clicked on title row
				document.getElementById('transferHeaderId').value	=	aData[0];
				document.searchForm.dispatch.value	=	'displayTransferIndent';
				$('#searchForm').trigger('submit');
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
		/* Ajax Data grid*/
		var oTable;
		$(document).ready(function () {
			$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
		    $("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			
			$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});				
			//gridRefresh();
		});
		
		function refresh(){
			gridRefresh();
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
							<h3>Store Transfer Issue WL </h3>
						</div>
						<form id="searchForm" name="searchForm" action="storeTransferWLAction.do" method="post">
							<div id="container">
								<div>
									<table width="100%">
										<tbody>
											<tr align="left">
												<td>										
												<h4> Sub-Store Transfer</h4>
												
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
														<input type="hidden" name="tDate" id="tDate"/>	
														<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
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
												<th width="7%">Indent ID</th>
											<!--<th>sent Qty</th>-->
											<!--<th>UOM</th>-->
												<th width="10%">From Store</th>
												<th width="10%">To Store</th>
												<th width="18%">Indent By</th>
												<th width="18%">Issue By</th>
											<!--<th>Approved By</th>-->
												<th width="15%">Date & Time</th>
											<!--<th>MRP</th>-->
											<!--<th>ExpairyDate</th>-->
											<!--<th>BatchNo</th>-->
												<th width="15%">To Store Status</th>
												<th width="15%">From Store Status</th>												  
												<th width="15%">Remarks</th>
											</tr>
										</thead>
										<tbody> </tbody>
									</table>
								</div>
							</div>
							
							<input type="hidden" name="dispatch" id="dispatch"/>
							<input type="hidden" name="transferHeaderId" id="transferHeaderId"/>
						</form>
					</div>
				</div>
				<ul id="myMenu" class="contextMenu">
					<li ><a href="#acknowledge">Acknowledge</a></li>
				</ul>
			</body>