<%@ page import="java.util.Date"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat"%>
<%@ page import="com.cgsl.neura.utility.Utility"%>
<% 	SimpleDateFormat upSdf=new SimpleDateFormat("dd/MM/yyyy"); %>
<%	
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf1   =   new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat(util.getDateFormat());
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
			gridRefresh() ;
			gridRefresh1();
		//	gridRefresh3() ;
		});
		
        function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
		function search1(){
			var fromStore 		= 	$('#fromStore').val();
			var toStore			= 	$('#toStore').val();	
			var indentID 		= 	$('#indentHeaderId').val();
			var status 			= 	$('#status').val();
			if((fromStore == 0 || fromStore==""|| fromStore=="null") ||(toStore == 0 || toStore==""|| toStore=="null") && indentID==""){
				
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
	/*	function search3(){
			var toStore			= 	$('#toStore').val();	
			var materialID 		= 	$('#materialID').val();
			if((toStore == 0 || toStore==""|| toStore=="null") && materialID==""){
				
			}else{
				gridRefresh3();
			}
		}*/
		/*$(function() {
				var validOptions = ["/","[","]","!","@","#","$","%","^","&","*","(",")","_","=","'",'"',",","/",":",";",".","?"]
				previousValue = "";
				$( "#materialId" ).autocomplete({
					minLength: 3,
					source: "ajaxAction.do?dispatch=searchMaterialId",
					open: function(event, ui) {
						$(this).autocomplete("widget").css({
							"width": 600
						});					
						},		
					select: function( event, ui ) {
						$(" #materialId").val( ui.item.id);
						return false;
					},
					change: function( event, ui ) {
						if(ui.item==null){
							document.getElementById("materialId").value='';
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
					.append( "<a>" + item.id +"</a>" )
					.appendTo( ul );
					
				};	
				
			});*/
		/*$('#indentWL tbody tr').live('dblclick', function (event) {
			
				change the color of the row which is selected
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
		$('#indentWL tbody tr').live('dblclick', function (event) {
			$('#fromDate').removeClass('validate[required,custom[custdate],past[now]]');
			$('#toDate').removeClass('validate[required,custom[custdate],future[#fromDate],past[now]]');
				/*change the color of the row which is selected
				$(oTable.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
				var aData = oTable.fnGetData(this); // get datarow
				/*assign a value to display
				if (null != aData) {  // null if we clicked on title row
					document.getElementById("indentHeaderId").value	=	aData[0];
					document.searchForm.dispatch.value	=	'displayCreateIndentDetails';
					$('#searchForm').trigger('submit');
					}
			});*/
		$('#returnWl tbody tr').live('dblclick', function (event) {
				/*change the color of the row which is selected*/
				$(oTable3.fnSettings().aoData).each(function () {
					$(this.nTr).removeClass('row_selected');
				});
				$(event.target.parentNode).addClass('row_selected');
			});
			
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
		
		function gridRefresh() {
			var fromDate	=document.getElementById("fromDate").value;
			var toDate		=document.getElementById("toDate").value;
			var fromStore	=	document.getElementById("fromStore").value;
			var toStore		=	document.getElementById("toStore").value;
			var oTable1 	= $("#indentWL").dataTable();
			oTable1.fnDestroy();
			oTable		=	$("#indentWL").dataTable({
										"bServerSide": true,
										"sAjaxSource": "indentWLAction.do?dispatch=searchIndentWL&fromDate="+fromDate+"&toDate="+toDate+"&fromStore="+fromStore+"&toStore="+toStore+"&status="+status,
										"bProcessing": true,
										"sPaginationType": "full_numbers",
										"bJQueryUI": true,
										"aoColumns": [	
													{ "sName": "indentID"},
										            { "sName": "fromStore" },
													{ "sName": "tostore"},
													{ "sName": "loginBy"},
													{ "sName": "approvedBy"},
													{ "sName": "date&Time"},
													{ "sName": "status"},
													{ "sName": "issuedqty"},
													{ "sName": "rejectedReason"},
													{ "sName": "issueDate&Time"},
													{ "sName": "remarksbysubstore"},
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
												 	$('#indentWL tr').on('click', function (e) {
														var data = "";
														if ( typeof oTable != 'undefined' ) {
															data=oTable.fnGetData(this);
														}
														var k = data[6].trim();	
														if(data!=null ){
														 if(k=="pending"){
																$('#myMenu').disableContextMenuItems('#completePartialIssue');
																$('#myMenu').enableContextMenuItems('#issueIndent,#reject');
															}else if(k=="Issued"){
																$('#myMenu').disableContextMenuItems('#issueIndent,#reject,#completePartialIssue');
															}else if(k=="Partial Issued"){
																$('#myMenu').enableContextMenuItems('#completePartialIssue');
																$('#myMenu').disableContextMenuItems('#issueIndent,#reject');
															}else if(k=="Partial Approved"){
																$('#myMenu').enableContextMenuItems('#completePartialIssue');
																$('#myMenu').disableContextMenuItems('#issueIndent,#reject');
															}else if(k=="Rejected"){
																$('#myMenu').disableContextMenuItems('#issueIndent,#reject,#completePartialIssue');
															}else if(k=="Approved"){
																$('#myMenu').disableContextMenuItems('#issueIndent,#completePartialIssues,#reject,#completePartialIssue');
															}
															$(this).contextMenu({
																menu: 'myMenu',
																data:data															
															}, 
															function (action, el, pos, data) {
																//console.log(data);		
																if(action=="issueIndent"){
																	document.getElementById('indentHeaderId').value	=	data[0];
																	document.searchForm.dispatch.value	=	'getIssueIndentDetails';
																	$('#searchForm').trigger('submit');
																}else if(action=="completePartialIssue"){
																	document.getElementById('indentHeaderId').value	=	data[0];
																	document.searchForm.dispatch.value	=	'displayIssueIndentDetails';
																	$('#searchForm').trigger('submit');
																}
																else if(action=="reject"){
																	document.getElementById('indentHeaderId').value	=	data[0];
																	document.searchForm.dispatch.value	=	'displayCreateIndentDetails';
																	$('#searchForm').trigger('submit');
																	
																}		
															});
														}
													});
										}
									} );
		
			
		}
		function gridRefresh1() {
				//alert('Pallavi');
				var fromDate	=document.getElementById("fromDate").value;
				var toDate		=document.getElementById("toDate").value;
				var fromStore=	document.getElementById("fromStore1").value;
				var toStore	=	document.getElementById("toStore1").value;
				var oTable2 = $("#returnWl").dataTable();
				oTable2.fnDestroy();
				oTable3		=	$("#returnWl").dataTable({
											"bServerSide": true,
											"sAjaxSource": "indentWLAction.do?dispatch=searchReturn&fromDate="+fromDate+"&toDate="+toDate+"&fromStore="+fromStore+"&toStore="+toStore,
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
				
		/*function gridRefresh3() {
			var fromDate	=document.getElementById("fromDate").value;
			var toDate		=document.getElementById("toDate").value;
			var toStore		=	document.getElementById("toStore2").value;
			//var status		=	document.getElementById("status").value;
			var oTable3 	= $("#mainstoreStockWl").dataTable();
			oTable3.fnDestroy();
			oTable4		=	$("#mainstoreStockWl").dataTable({
										"bServerSide": true,
										"sAjaxSource": "indentWLAction.do?dispatch=searchMainStorestock&fromDate="+fromDate+"&toDate="+toDate+"&toStore="+toStore,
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
				$('#toStore').removeClass('validate[required]');
				$('#fromStore').removeClass('validate[required]');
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
		/*	$('#search3').live('click', function (event) {
				alert("------search333-------");
				$('#fromStore').removeClass('validate[required]');
				$('#toStore').removeClass('validate[required]');
				var formStatus = $('#searchForm').validationEngine('validate');
				if(formStatus) {
					gridRefresh3();
				}
			});*/
			var oTable;
			var oTable3;
		//	var oTable4;
			
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			    $("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
			});
			
			function refresh(){
				gridRefresh();
				gridRefresh1();
			//	gridRefresh3();
			}

			
		</script>
	</head>
	<body id="dt_example">
		<div id="content">
			<div id="wrapper">
				<div style="" id="titletxt">
					<h3>Main Store WL </h3>
				</div>
				<form id="searchForm" name="searchForm" action="indentWLAction.do" method="post">
					<div id="container">
						<div>
							<table width="100%">
								<tbody>
										<tr>
										<td>From Date</td>
										<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[custom[custdate],past[now]] text-input datepicker"/></td>
										<td>To Date</td>
										<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
										<td align="right" width="53%"><a href="javascript:refresh();" ><b>Refresh</b></a></td>
										</tr>
								</tbody>
							</table>
							<table width="100%">
									<tbody>
										<tr align="left">
											<td>
												<fieldset class="step">
													<legend>Central Store</legend>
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
										<select name="fromStore" id="fromStore" class="input_field_mdropdown" >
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
										<select name="toStore" id="toStore" class="input_field_mdropdown" >
										<option value="">Select</option>
										 <% try {	    
											Hashtable ht		= 	util.getToStore();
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
									
									<td align="right"><input type="button" id="search1" name="search1" value="Search" /></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="indentWL" class="display" width="100%">
								<thead>
									<tr>
										<th>Indent Id</th>
										<th>From Store</th>
										<th>To Store</th>
										<th>Login By</th>
										<th>Approved By</th>
										<th>Date & Time</th>
										<th>Status</th>
										<th>Issued Qty</th>
										<th>Rejected Reason</th>
										<th>Issue Date & Time </th> 
										<th>Remarks by Sub-Store</th>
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
												<legend>Returns from Sub Store</legend>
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
									/* Hashtable ht= util.getToStore(); */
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
										<th>Sub Store Status</th>
										<th>Main Store Status</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
							
						</div>
					<!--	<div id="demo_jui">
						<table width="100%">
							<tbody>
								<tr align="left">
									<td>
										<fieldset class="step">
											<legend>Main Store Stock</legend>
										</fieldset>
									</td>
								</tr>
							</tbody>
						</table>
						<table>
							<tr></tr>
							<tr>
								<td>Central Store</td>
								<td>
									<select name="toStore2" id="toStore2"  >
									<option value="">Select</option>
									</select>
								</td>
								<td>Material ID</td>
								<td><input type="text" id="materialId" name="materialId" /></td>
								<td>Material Desc</td>
								<td><input type="text" id="materialdesc" name="materialdesc" /></td>
								<td>By BatchNo</td>
								<td width="25%"><input type="text" id="batchno" name="batchno" /></td>
								<td align="right"><input type="button" id="search3" name="search3" value="Search" /></td>
							</tr>
						</table>-->
							<!--	<table id="mainstoreStockWl" class="display" width="100%">
								<thead>
									<tr>
										<th>Material Id</th>
										<th>Material Desc</th>
										<th>QOH</th>
										<th>Batch No </th>
										<th>Expiry Date</th>
										<th>MRP</th>
									</tr>
								</thead>
								<tbody> </tbody>
							</table>
						</div>-->
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="indentHeaderId" id="indentHeaderId"/>
					<input type="hidden" name="returnHeaderId" id="returnHeaderId"/>
				</form>
			</div>
		</div>
		<ul id="myMenu" class="contextMenu">
			<li ><a href="#issueIndent">Issue Indent</a></li>
			<li ><a href="#completePartialIssue">partial Issue Indent</a></li>
			<li ><a href="#reject">Reject</a></li>
		</ul>
		<ul id="myMenu1" class="contextMenu">
			<li ><a href="#accept">Accept</a></li>
			<li ><a href="#reject">Reject</a></li>
		</ul>
	</body>