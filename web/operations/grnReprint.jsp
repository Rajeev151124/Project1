<%@ page import="java.util.Date"%>
	<head>
		<script type="text/javascript">
			$(function() {
				$('#fromDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
				$('#toDate').datepicker({ 
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
				});
			});
			
			
			/* Ajax Data grid*/
			var oTable;
			$(document).ready(function () {
				$("#fromDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
				$("#toDate").val(dateFormat(new Date(), "DD/MM/YYYY"));
			<%	if(request.getAttribute("fromDate") != null){%>
					$("#fromDate").val('<%=request.getAttribute("fromDate").toString()%>');
			<%	}if(request.getAttribute("toDate") != null){%>
					$("#toDate").val('<%=request.getAttribute("toDate").toString()%>');
			<%	}%>
				grid_refresh();
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});				
				<%	if(request.getAttribute("printGrnPRId") != null){
						String id = request.getAttribute("printGrnPRId").toString(); %>
						printFile('<%=id%>');

				<%	}if(request.getAttribute("printGrnOthersId") != null){
					    String randomNo ="";
						String id = request.getAttribute("printGrnOthersId").toString(); 
						if(request.getAttribute("randomNo") != null){
						 randomNo = request.getAttribute("randomNo").toString();} %>
						printFile1('<%=id%>','<%=randomNo%>');
				<% } if(request.getAttribute("printGrnOthersApproveId") != null){
						String id = request.getAttribute("printGrnOthersApproveId").toString();
						String[] args= id.split("-"); 
						String randomNo = args[0];
						String grnrecId  = args[1];%>
						printFile2('<%=grnrecId%>','<%=randomNo%>');
				<%	}	%> 
			
			
			});
			function grid_refresh() {
				var fromDate=document.getElementById('fromDate').value;
				var toDate=document.getElementById('toDate').value;
				var oTable1 = $("#grnReprintTbl").dataTable();
				oTable1.fnDestroy();
				oTable	=	$("#grnReprintTbl").dataTable( {
								"oTableTools": {
									"sSwfPath": "grid/media/swf/copy_csv_xls_pdf.swf",
									"aButtons": [
										"copy",
										"csv",
										"xls",
										{
											"sExtends": "pdf",
											"sPdfOrientation": "landscape",
											"sPdfMessage": "GRN List"
										},
										//"print"
									]
								},
								/* "sDom": 'W T<"clear">lfrtip', */
								"bServerSide": true,
								"sAjaxSource": "goodsreceived.do?dispatch=grnReprintSearch&fromDate="+fromDate+"&toDate="+toDate+"",
								"bProcessing": true,
								"sPaginationType": "full_numbers",
								"bJQueryUI": true,
								"aoColumns": [	{  "sName": "Id",
													"bSearchable": true,
													"bSortable": true,
													"bVisible": true },
												{ "sName": "poId" },
												{ "sName": "vendorName" },
												{ "sName": "store" },
												{ "sName": "challanNo" },
												{ "sName": "amount" },
												{ "sName": "genDate",bSortable:false },
												{ "sName": "genBy" },
												{ "sName": "approvedFlag" ,"bVisible": false},
												{
													"aTargets": [0],
													"fnCreatedCell" : function(nTd, sData, oData, iRow, iCol){
															var b = $('<button style="margin:0">Print</button>');
															b.button();
															b.on('click',function(){
																console.log("approve flg---"+oData[8]);
																document.getElementById("grnId").value=oData[0];
																if(oData[1] == "0" && oData[8]!="1"){
																  //console.log("if---"+oData[1]);
																  document.getElementById("grnOthersAmt").value=oData[5];
																  document.searchForm.dispatch.value	=	'printGrnOthers';
																  $("#searchForm")[0].submit();
																}else if(oData[1] == "0" && oData[8]=="1"){
																  console.log("else if---"+oData[1]);
																  document.searchForm.dispatch.value	=	'printGrnOthersApprove';
																  $("#searchForm")[0].submit();
																}else{
																	//console.log("Else---"+oData[1]);
																	document.searchForm.dispatch.value	=	'printForGoodsReceiveWithPR';
																	$("#searchForm")[0].submit();
																}
																//$("#searchForm")[0].submit();
																//return false;	
															});
															$(nTd).empty();
															$(nTd).prepend(b);
														
													},
													"bSortable": false
												}
											],
										"fnFooterCallback" : function(nRow, aaData, iStart,iEnd, aiDisplay) {
												var row = aiDisplay.toString().split(",");
												var grandTtl = 0.00;
												if (row.length >= 1 && aiDisplay.toString() != "") {
													for ( var i = 0; i < row.length; i++) {
														grandTtl  += aaData[row[i]][5] * 1;
													}
												document.getElementById("total").innerHTML=grandTtl.toFixed(2);
											  }
											}
										
							});			  
			}
			function printFile(prId){
				wind = window.open("Prints/"+prId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function printFile1(grnOthersId,randomNo){
				wind = window.open("Prints/"+randomNo+"GROthers"+grnOthersId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function printFile2(grnOthersApproveId,randomNo){
				wind = window.open("Prints/"+randomNo+"GROthers"+grnOthersApproveId+".pdf","Report","toolbar=yes,scrollbars=yes,resizable=yes,top=0,left=0,menubar=yes");
				wind.window.focus();
			}
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			function dateFormat(date, format) {
				// Calculate date parts and replace instances in format string accordingly
				format = format.replace("DD", (date.getDate() < 10 ? '0' : '') + date.getDate()); // Pad with '0' if needed
				format = format.replace("MM", (date.getMonth() < 9 ? '0' : '') + (date.getMonth() + 1)); // Months are zero-based
				format = format.replace("YYYY", date.getFullYear());
				return format;
			}
			$(function() {
				// grab the button and assign event
				$("#search").click(function() {
					var formStatus = $('#searchForm').validationEngine('validate');
					if(formStatus) {
						grid_refresh();						
					}
				});
			});
			$(function(){
			  var myTable=$('#grnReprintTbl').dataTable();			  
			  $('.dataTables_filter input')
				.unbind('keyup change')
				.bind('keyup change', function(e){
					if( /[!@#$%^&*()_='",]/.test($(this).val()) ) {						
						jQuery.blockUI({ 
							theme:     true, 
							title:    'GRN RePrint', 
							message:  'Special symbols are not allowed', 
							timeout:   2000 
						});
						$(this).val("");
						return false;
					}else {
						myTable.fnFilter($(this).val());
					}
				});
			});
        </script>
    </head>
	<body id="dt_example">
		<div id="content">            
            <div id="wrapper">
				<div style="" id="titletxt">
					<h3>GRN Reprint</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="goodsreceived.do" method="post">			
					<div id="container">
						<div>
							<table>
								<tr>
									<td>From Date</td>
									<td><input type="text" id="fromDate" name="fromDate" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/></td>
									<td>To Date</td>
									<td><input type="text" id="toDate" name="toDate" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/></td>
									<td><input type="button" id="search" name="search" value="Search"/></td>
								</tr>
							</table>
						</div>
						<div id="demo_jui">
							<table id="grnReprintTbl" class="display" width="100%">
								<thead>
									<tr>
										<th>GRN No.</th>
										<th >PO No.</th>
										<th  width="15%">Vendor</th>
										<th >Store</th>
										<th width="8%">Invoice No.</th>
										<th width="8%">Amount (Rs.)</th>
										<th >Generated Date</th>
										<th width="15%">Generated By</th>
										<th width="15%" style="display:none">Approved flag</th>
										<th >Print</th>
										<!-- <th width="25%">Duplicate Print</th> -->
									</tr>
								</thead>
								<tbody> </tbody>
								<tfoot><tr bgcolor="#DCDCDC"><td></td><td></td><td></td><td></td><td style="font-weight:bold;" align="right">Total :</td><td id="total" align="left"></td><td></td><td></td><td></td><td></td></tr></tfoot>
							
							</table>
						</div>
					</div>
					<input type="hidden" name="dispatch" id="dispatch"/>
					<input type="hidden" name="grnId" id="grnId"/>
					<input type="hidden" name="grnOthersAmt" id="grnOthersAmt"/>
				</form>
			</div>
		</div>
    </body>