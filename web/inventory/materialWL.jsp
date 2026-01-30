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
	ArrayList list	=	new ArrayList();%>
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
				gridRefresh1();
				gridRefresh2();
				//gridRefresh3();
			});
			function search1(){
				var fromStore 		= 	$('#fromStore').val();
				var toStore			= 	$('#toStore').val();	
				var indentID 		= 	$('#indentHeaderId').val();
				
				var status 		= 	$('#status').val();
				if((fromStore == 0 || fromStore==""|| fromStore=="null") ||(toStore == 0 || toStore==""|| toStore=="null") && indentID==""){
					
				}else{
					 gridRefresh1();
				}
			}
			function search2(){
				var fromStore 		= 	$('#fromStore').val();
				var toStore			= 	$('#toStore').val();	
				var returnID 		= 	$('#returnHeaderId').val();
				var status 		= 	$('#status').val();
				if((fromStore == 0 || fromStore==""|| fromStore=="null") ||(toStore == 0 || toStore==""|| toStore=="null") && returnID==""){
					
				}else{
					gridRefresh2();
				}
			}
			
			/*function search3(){
				var fromStore 		= 	$('#fromStore').val();
				var materialID 		= 	$('#materialID').val();
				var status 			= 	$('#status').val();
				if((fromStore == 0 || fromStore==""|| fromStore=="null") ||(toStore == 0 || toStore==""|| toStore=="null") && materialID==""){
					
				}else{
					gridRefresh3();
				}
			}*/
			function gridRefresh1() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var fromStore=	document.getElementById("fromStore").value;
				var toStore	=	document.getElementById("toStore").value;
				var oTable1 = $("#matWL").dataTable();
				var i=0;
				oTable1.fnDestroy();
				oTable		=	$("#matWL").dataTable({
										"bServerSide": true,
										"sAjaxSource": "materialWLAction.do?dispatch=searchSubStoreIndent&fromDate="+fromDate+"&toDate="+toDate+"&fromStore="+fromStore+"&toStore="+toStore,
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										/*"aoColumnDefs"  : [
															{
																"bUseRendered": false,
																"fnRender" : function ( oObj ) {
																	return '<input type="checkbox" name=check'+ ++i +' value='+ oObj.aData[5] +'  id=check'+ i +'> ';
																},
																sClass: 'center', 
																"aTargets": [ 0 ],
																bVisible:true
																
															}],*/
										"aoColumns": [	//{ "sName": "checkBox" },
														{ "sName": "fromStore" },
														{ "sName": "toStore"},
														{ "sName": "indentedBy"},
														{ "sName": "approvedBy"},
														{ "sName": "indentHeaderId"},
														{ "sName": "indentDate&Time"},
														{ "sName": "status"},
														{ "sName": "subStoreStatus"},
														{ "sName": "rejectedReason"},
														{ "sName": "issusedDate&Time"}
														],
										/*"fnDrawCallback": function() {
											$('#matWL tr').on('click', function (e) {
													var data = "";
													if ( typeof oTable != 'undefined' ) {
														data=oTable.fnGetData(this);
													}
													if(data!=null){
														$(this).contextMenu({
															menu: 'myMenu',
															data:data															
														},
														function (action, el, pos, data) {
														if(action="accept"){
																var jqxhr = $.post("materialWLAction.do?dispatch=accept", {type: "data", id:data[5],value:action,success: function (data){} })
																.done(function(responseText) { 
																	//alert(responseText);
																	//if(responseText == "success") {
																		oTable.fnDraw();
																	//} 
																})
															}		
														});
													}
												});
									},*/
									"fnRowCallback": function( nRow, aData, iDisplayIndex ) {
										if(aData[4]!=""){
											i=0;
										}
									}
								} );
			}
			$('#matWL tbody tr').live('dblclick', function (event) {
			/*change the color of the row which is selected*/
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			$('#matWL tbody tr').live('dblclick', function (event) {
				$('#fromDate').removeClass('validate[required,custom[custdate],past[now]]');
				$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]]');	
				var aData = oTable.fnGetData(this);
				var status	=	aData[6].trim();				// get datarow
				/*assign a value to display*/
				if (null != status && status!=='Rejected' && aData[7].trim()!=='Approved') {  // null if we clicked on title row
					document.getElementById("indentHeaderId").value	=	aData[4].trim();
					document.searchForm.dispatch.value	=	'displayCreateIndent';
					$('#searchForm').trigger('submit');
				}
			});
			$('#returnWl tbody tr').live('dblclick', function (event) {
				/*change the color of the row which is selected*/
				$(oTable3.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
				
			$('#returnWl tbody tr').live('dblclick', function (event) {
				$('#fromDate').removeClass('validate[required,custom[custdate],past[now]]');
				$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]]');	
				var aData = oTable3.fnGetData(this); // get datarow
				var status	=	aData[9].trim();
				/*assign a value to display*/
				if (null != aData && status!=='Accepted') {  // null if we clicked on title row
					document.getElementById("returnHeaderId").value	=	aData[5];
					document.searchForm.dispatch.value	=	'displayStockReturn';
					$('#searchForm').trigger('submit');
					}
			});
			function set(target){
				document.saveForm.dispatch.value=target;		
			}
			function gridRefresh2() {
				var fromDate=	document.getElementById("fromDate").value;
				var toDate	=	document.getElementById("toDate").value;
				var fromStore=	document.getElementById("fromStore1").value;
				var toStore	=	document.getElementById("toStore1").value;
				var oTable2 = $("#returnWl").dataTable();
				var i=0;
				oTable2.fnDestroy();
				oTable3		=	$("#returnWl").dataTable({
											"bServerSide": true,
											"sAjaxSource": "materialWLAction.do?dispatch=searchReturn&fromDate="+fromDate+"&toDate="+toDate+"&fromStore="+fromStore+"&toStore="+toStore,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
										/*	"aoColumnDefs"  : [
																	{
																		"bUseRendered": false,
																		"fnRender" : function ( oObj ) {
																			return '<input type="checkbox" name=check1'+ ++i +' value='+ oObj.aData[6] +'  id=check1'+ i +'> ';
																		},
																		sClass: 'center', 
																		"aTargets": [ 0 ],
																		bVisible:true
																		
																	}],*/
												"aoColumns": [	//{ "sName": "checkBox" },
																{ "sName": "returnQty" },
																{ "sName": "returnedBy"},
																{ "sName": "approvedBy"},
																{ "sName": "fromStore" },
																{ "sName": "toStore"},
																{ "sName": "returnHeaderId"},
																{ "sName": "returnDate&Time"},
																{ "sName": "remarks"},
																{ "sName": "status"},
																{ "sName": "mainStoreStatus"},
																{ "sName": "rejectedReason"}
																],
										} );
			}
			/*function gridRefresh3() {
				var fromDate	=document.getElementById("fromDate").value;
				var toDate		=document.getElementById("toDate").value;
				var toStore		=	document.getElementById("fromStore2").value;
				var oTable4	= $("#subtoreStockWl").dataTable();
				oTable4.fnDestroy();
				oTable5		=	$("#subtoreStockWl").dataTable({
											"bServerSide": true,
											"sAjaxSource": "materialWLAction.do?dispatch=searchSubStoreStock&fromDate="+fromDate+"&toDate="+toDate+"&fromStore="+fromStore,
											"bProcessing": true,
											"sPaginationType": "full_numbers",
											"bJQueryUI": true,
											"aoColumns": [	
														{ "sName": "materialID"},
														{ "sName": "materialDesc" },
														{ "sName": "Qoh"},
														{ "sName": "batchNo"},
														{ "sName": "MRP"},
														]
										} );
			}*/
			
			$('#search1').live('click', function (event) {
				$('#fromStore').removeClass('validate[required]');
				$('#toStore').removeClass('validate[required]');
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					gridRefresh1();
				}
			});
			
			$('#search2').live('click', function (event) {
				$('#fromStore').removeClass('validate[required]');
				$('#toStore').removeClass('validate[required]');
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					gridRefresh2();
				}
			});
		
			/*$('#search3').live('click', function (event) {
				$('#fromStore').removeClass('validate[required]');
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					gridRefresh3();
				}
			});*/
			
			var oTable;
			var oTable3;
		//	var oTable5;
			
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			    $("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
			
			
			function refresh(){
				gridRefresh1();
				gridRefresh2();
				gridRefresh3();
			}
			  function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			function approveReturn(){
				var length=	oTable3.fnGetData().length;
				document.getElementById('length').value=length;
				/*for(var i=1;i<=length;i++){
					if(document.getElementById("check1"+i).checked){
						alert(document.getElementById("check1"+i).value);
					}
				}*/
				document.searchForm.dispatch.value='approveReturn';
			}
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Sub-Store WL</h3>
				</div>
				<form id="searchForm" name="searchForm"action="materialWLAction.do" method="post">
					<div id="container">
						<div>
							<table>		
									<tr>
										<td>From Date</td>
										<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
										<td>To Date</td>
										<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
									</tr>
							</table>
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Sub-Store Indents</legend>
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
										<select name="fromStore" id="fromStore" class="input_field_mdropdown validate" >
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
										}catch (Exception e) {
											e.printStackTrace();
										}%>
										</select>
									</td>
									<td>To Store</td>
									<td>
										<select name="toStore" id="toStore" class="input_field_mdropdown validate" >
										<option value="">Select</option>
										<% 	try{
									Hashtable ht= util.getToStore();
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
									<!--<td><input name="approve" type="button" value="Approve" id="approve" onclick="approveSubStore()" /></td> -->
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="matWL" class="display" width="100%">
								<thead>
									<tr>
										<!--<th>Check</th>-->
										<th>From Sub-Store</th>
										<th>To Central Store</th>
										<th>Indented By</th>
										<th>Approved By</th>
										<th>Indent ID</th>
										<th>Indent Date & Time</th>
										<th>Main Store Status</th>
										<th>Sub-Store Status</th>
										<th>Rejected Reason</th>
										<th>Issued Date & Time</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							
							<table width="100%">
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Returns</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>
							
							<table>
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
										}catch (Exception e) {
											e.printStackTrace();
										}%>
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
										}catch (Exception e) {
											e.printStackTrace();
										} 	%>	
										</select>
									</td>
									<td><input type="button" id="search2" name="search2" value="Search" /></td>
								<!--	<td><input name="approve2" type="button" value="Approve" id="approve2" onclick="approveReturn()" /></td> -->
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="returnWl" class="display" width="100%">
								<thead>
									<tr>
										<!--<th>Check</th>-->
										<th>Return Qty</th>
										<th>Returned By</th>
										<th>Approved By</th>
										<th>From Sub-Store</th>
										<th>To Central Store</th>
										<th>Return ID</th>
										<th>Date & Time</th>
										<th>Remarks</th>
										<th>Sub-Store Status</th>
										<th>Main Store Status</th>
										<th>Rejected Reason</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						<!--	<table>
								<tbody>
									<tr align="left">
										<td>
											<fieldset class="step">
												<legend>Sub Store Stock</legend>
											</fieldset>
										</td>
									</tr>
								</tbody>
							</table>-->
						<!--	<table>
								<tr>
									<td>Sub Store</td>
									<td>
										<select name="fromStore2" id="fromStore2"  >
										<option value="">Select</option>
										</select>
									</td>
									<td>Material ID</td>
									<td><input type="text" id="materialId" name="materialId" /></td>
									<td>Material Desc</td>
									<td><input type="text" id="materialdesc" name="materialdesc" /></td>
									<td align="right"><input type="button" id="search3" name="search3" value="Search" /></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="subtoreStockWl" class="display" width="100%">
								<thead>
									<tr>
										<th>Material Id</th>
										<th>Material Desc</th>
										<th>QOH</th>
										<th>Batch No </th>
										<th>MRP</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>-->
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="length" id="length"/>
					<input type="hidden" name="indentHeaderId" id="indentHeaderId"/>
					<input type="hidden" name="returnHeaderId" id="returnHeaderId"/>
				</form>
			</div>
		</div>
	</div>
		<!-- <ul id="myMenu" class="contextMenu">
			<li ><a href="#accept">Accept</a></li>
		</ul> -->
	</body>	