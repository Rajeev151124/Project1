<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.IndentVO" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Hashtable"%>

<%
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf1	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm:ss");
	Date d = new Date();
	String currDate=sdf.format(d);
	tp.saveToken(request);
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
					changeYear: true,
				});
				$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});
					//gridRefresh();	
			});
		
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
				$('#fromDate').val('<%=currDate%>');
				$('#toDate').val('<%=currDate%>');
				
				
			});	
			
			function search(){
			var fromStore 		= 	$('#fromStore').val();
			var indentID 		= 	$('#indentId').val();
			if((fromStore == 0 || fromStore==""|| fromStore=="null") && indentID==""){
				
			}else{
				 gridRefresh();
			}
		}
		function gridRefresh() {
			var fromDate=	document.getElementById("fromDate").value;
			var toDate	=	document.getElementById("toDate").value;
			var fromStore=	document.getElementById("fromStore").value;
			var oTable1 = $("#searchIndent").dataTable();
			oTable1.fnDestroy();
			oTable		=	$("#searchIndent").dataTable({
										"bServerSide": true,
										"sAjaxSource": "searchIndentAction.do?dispatch=searchIndent&fromDate="+fromDate+"&toDate="+toDate+"&fromStore="+fromStore,
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										"aoColumns": [	{ "sName": "indentId" },
														{ "sName": "material Id"},
														{ "sName": "material Desc"},
														{ "sName": "UOM"},
														{ "sName": "raised Quantity"},
														{ "sName": "Indent Date&Time"},
														{ "sName": "Indent By"},
														{ "sName": "fromstore"},
														{ "sName": "issue Qty"}
														],
															
								} );
		}
			$('#searchIndent tbody tr').live('dblclick', function (event) {
			/*change the color of the row which is selected*/
			$(oTable.fnSettings().aoData).each(function () {
				$(this.nTr).removeClass('row_selected');
			});
			$(event.target.parentNode).addClass('row_selected');
		});
		$('#search').live('click', function (event) {
			$('#fromStore').removeClass('validate[required]');
			$('#toStore').removeClass('validate[required]');
			var formStatus = $('#searchForm').validationEngine('validate');
			if(formStatus) {
				gridRefresh();
			}
		});
		var oTable;
		
		function refresh(){
			gridRefresh();
		}
	</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Search Indent</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="searchIndentAction.do" method="post">	
					<div id="container">	
						<div>
							<table width="100%">
								<tr>
									<td>From Date<span class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker" /></td>
									<td>To Date<span class="mandatory">*</span></td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker" /></td>
									<td>From Store</td>
									<td>
										<select name="fromStore" id="fromStore" class=" input_field_ldropdown" >
											<option value="">Select</option>
											<% try {	    
														Hashtable ht		= 	util.getFromStore();
														ArrayList listOfIds =	(ArrayList) ht.get("Ids");
														String   id			=	"";
														String desc			=	"";
														for(int i=0;i<listOfIds.size();i++) {
															id 				= 	listOfIds.get(i).toString();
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
							<table id="searchIndent"  class="display">
								<thead>
									<tr>
										<th>Indent Id </th>				
										<th>Material Id</th>
										<th>Material Desc.</th>
										<th>UOM</th>
										<th>Raised Qty</th>
										<th>Indent Date & Time</th>
										<th>Indent By</th>
										<th>From Store</th>
										<th>Issued Qty</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>
					</div>	
						<input type="hidden" name="dispatch" id="dispatch"/>
						<input type="hidden" name="indentId" id="indentId"/>
				</form>
			</div>
		</div>
	</body>

				        
			
			