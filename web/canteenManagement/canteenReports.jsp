<%@page import="com.cgsl.neura.bean.CanteenMgmtHeaderTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf3	=	new SimpleDateFormat("dd/MM/yyyy hh:mm");
	tp.saveToken(request);
	ArrayList list	=	null;
	int listSize	=	0;
	if(request.getAttribute("reportCategoryList")!=null){
		list		=	(ArrayList)request.getAttribute("reportCategoryList");
		listSize	=	list.size();
	}
	HttpSession	session1	=	request.getSession(false);
	String userName			=	session1.getAttribute("LoginUser").toString();
	%>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>
		
			
	
		<script>
		
			
			
			function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}
			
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
			});
			
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
	
					<%	SimpleDateFormat sdf1=new SimpleDateFormat("dd/MM/yyyy");
						Date fromDate			= null;
						Date toDate			= null;
						String reportCategory	= "";
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf1.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf.format(fromDate)%>';
					<%	}
						if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate	=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf1.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf.format(toDate)%>';
					<%	}
						if(request.getAttribute("reportCategory")!=null && !request.getAttribute("reportCategory").equals("")){
							reportCategory	=	(String)request.getAttribute("reportCategory");%>
							$("#reportCategory option[value='<%=reportCategory%>']").attr("selected","selected");
							document.getElementById("rprtText").innerHTML=$("#reportCategory option:selected").text().toUpperCase();
					 <% }
						if(reportCategory.equals("saleReport")){%>
						    inTransitReports("<%=userName%>");
							document.getElementById('inTransitStockTbl').style.display			=	"table";
							
					<%	}if(reportCategory.equals("refundReport")){%>
					        hariTransitReports("<%=userName%>");
							document.getElementById('dischargeReportTbl').style.display			=	"table";
							
				     <%	}if(reportCategory.equals("invoiceReport")){%>
				    		 opConsultationReportFun("<%=userName%>");
							document.getElementById('opConsultationReportTbl').style.display	=	"table";
							
					<%	}if(reportCategory.equals("creditReport")){%>
				    		 harConsultationReportFun("<%=userName%>");
							document.getElementById('harConsultationReportTbl').style.display	=	"table";
							
							<%	}if(request.getAttribute("status") != null) {
				String status 	=	(String) request.getAttribute("status");   	%>
							jQuery.blockUI( { 
					theme:     true, 
					title:    'Reports', 
					message:  '<%=status%>', 
					timeout:   2000 
				});
							
					<%	}%>
							
			});			
			var str = '';
			function inTransitReports(){
				var	str = 'Item Wise Sale Report';
				$("#pdf").live('click',function()
			{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#inTransitStockTbl','<%=userName%>');
			});
				
		
				$("#inTransitStockTbl").dataTable( {
					"oTableTools" : {
						"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
						"aButtons" : [ {
							"sExtends" : "xls",
							"sTitle" : str.toUpperCase()
									+ "  From Date  "
									+ document.getElementById('fromDate').value
									+ "  To Date  "
									+ document.getElementById('toDate').value,
							"bShowAll" : false
						} ]
					},
							"sDom" : 'W T<"clear">lfrtip',
							"bJQueryUI" : true,
							"sPaginationType" : "full_numbers",
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"bDestroy": true,
							"aoColumns": [	{  "sName": "AssetsaleId" },
											{  "sName": "CompanyCode" },
											{ "sName": "Assetclass" },
											{  "sName": "AssetName" },
											{ "sName": "Amount" },
											{ "sName": "ProfitAmount"},
											{ "sName": "SellingAmount"},
											{ "sName": "LossAmount" },
											{ "sName": "CustomerName"},
											{ "sName": "GeneratedBy"},
											//{ "sName": "GeneratedDate"},
											{ "sName": "GeneratedDate"}
										],
								"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
								var row	=	aiDisplay.toString().split(",");
								var totalQuantity = 0;
								var Quantity =0;
								//var totalAmount=0;
								//var grandTotal =0;
								//var discount =0;
							
								
								if(row.length>=1 && aiDisplay.toString()!=""){
									for ( var i=0 ; i<row.length; i++ ){	
										totalQuantity += aaData[row[i]][7]*1;
										Quantity += aaData[row[i]][8]*1;
										//totalAmount += aaData[row[i]][7]*1;
										//grandTotal += aaData[row[i]][8]*1;
										//discount += aaData[row[i]][9]*1;
										
										
									}
									document.getElementById("totalQuantity").innerHTML=totalQuantity.toFixed(2);;
									document.getElementById("Quantity").innerHTML=Quantity.toFixed(2);;
									//document.getElementById("totalAmount").innerHTML=totalAmount;
									//document.getElementById("grandTotal").innerHTML=grandTotal;
									//document.getElementById("discount").innerHTML=discount;
									
									
								}
							  }
						});
	}	
				
			
				function hariTransitReports(){
					var	str = 'Refund Report';
					$("#pdf").live('click',function()
				{
						generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#dischargeReportTbl','<%=userName%>');
				});	
					$("#dischargeReportTbl").dataTable( {
						"oTableTools" : {
							"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons" : [ {
								"sExtends" : "xls",
								"sTitle" : str.toUpperCase()
										+ "  From Date  "
										+ document.getElementById('fromDate').value
										+ "  To Date  "
										+ document.getElementById('toDate').value,
								"bShowAll" : false
							} ]
						},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "AssetsaleId" },
											{  "sName": "CompanyCode" },
											{ "sName": "Assetclass" },
											{  "sName": "AssetName" },
											{ "sName": "Amount" },
											{ "sName": "ProfitAmount"},
											{ "sName": "SellingAmount"},
											{ "sName": "LossAmount" },
											{ "sName": "CustomerName"},
											{ "sName": "GeneratedBy"}
											
										],
										
							"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
								var row	=	aiDisplay.toString().split(",");
								var totalAmt11 = 0;
								//var totalAmt111 =0;
								var totalAmt1111=0;
								//var grandTotalAmt =0;
								//var refundAmt =0;
							
								
								if(row.length>=1 && aiDisplay.toString()!=""){
									for ( var i=0 ; i<row.length; i++ ){	
										totalAmt11 += aaData[row[i]][5]*1;
										//totalAmt111 += aaData[row[i]][6]*1;
										totalAmt1111 += aaData[row[i]][7]*1;
									    //grandTotalAmt += aaData[row[i]][4]*1;
										//refundAmt += aaData[row[i]][9]*1;
										
										
									}
									document.getElementById("totalAmt11").innerHTML=totalAmt11.toFixed(2);
									//document.getElementById("totalAmt111").innerHTML=totalAmt111.toFixed(2);
									document.getElementById("totalAmt1111").innerHTML=totalAmt1111.toFixed(2);
									//document.getElementById("grandTotalAmt").innerHTML=grandTotalAmt.toFixed(2);
									//document.getElementById("refundAmt").innerHTML=refundAmt;
								
								}
							  }	
									
							
				});
			}
			
				function opConsultationReportFun(){
					var	str = 'Invoice Sale Report';
					
					$("#pdf").live('click',function()
							{
						generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#opConsultationReportTbl','<%=userName%>');
							});		
					
				
					$("#opConsultationReportTbl").dataTable( {
						"oTableTools" : {
							"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons" : [ {
								"sExtends" : "xls",
								"sTitle" : str.toUpperCase()
										+ "  From Date  "
										+ document.getElementById('fromDate').value
										+ "  To Date  "
										+ document.getElementById('toDate').value,
								"bShowAll" : false
							} ]
						},
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "AssetsaleId" },
											{  "sName": "CompanyCode" },
											{ "sName": "Assetclass" },
											{  "sName": "AssetName" },
											{ "sName": "Amount" },
											{ "sName": "ProfitAmount"},
											{ "sName": "SellingAmount"},
											{ "sName": "LossAmount" },
											{ "sName": "payStatus"}
											
										],
										
						"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
								var row	=	aiDisplay.toString().split(",");
								var netPrice = 0;
								var qty =0;
								var totalAmt=0;
								var grandTotalAmt =0;
								//var refundAmt =0;
							
								
								if(row.length>=1 && aiDisplay.toString()!=""){
									for ( var i=0 ; i<row.length; i++ ){	
										netPrice += aaData[row[i]][6]*1;
										qty += aaData[row[i]][2]*1;
										totalAmt += aaData[row[i]][3]*1;
									    grandTotalAmt += aaData[row[i]][4]*1;
										//refundAmt += aaData[row[i]][9]*1;
										
										
									}
									document.getElementById("netPrice").innerHTML=netPrice.toFixed(2);
									document.getElementById("qty").innerHTML=qty.toFixed(2);
									document.getElementById("totalAmt").innerHTML=totalAmt.toFixed(2);
									document.getElementById("grandTotalAmt").innerHTML=grandTotalAmt.toFixed(2);
									//document.getElementById("refundAmt").innerHTML=refundAmt;
								
								}
							  }	
										
				});
			}
			
				
				function harConsultationReportFun(){0
					var	str = 'Customer wise credit report';
					$("#pdf").live('click',function()
				{
						generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#harConsultationReportTbl','<%=userName%>');
				});
					
			
					$("#harConsultationReportTbl").dataTable( {
						"oTableTools" : {
							"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
							"aButtons" : [ {
								"sExtends" : "xls",
								"sTitle" : str.toUpperCase()
										+ "  From Date  "
										+ document.getElementById('fromDate').value
										+ "  To Date  "
										+ document.getElementById('toDate').value,
								"bShowAll" : false
							} ]
						},
								"sDom" : 'W T<"clear">lfrtip',
								"bJQueryUI" : true,
								"sPaginationType" : "full_numbers",
								"sDom": 'W T<"clear">lfrtip',
								"bJQueryUI": true,
								"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
								"sPaginationType": "full_numbers",
								"aoColumns": [	{  "sName": "AssetsaleId" },
												{  "sName": "CompanyCode" },
												{ "sName": "Assetclass" },
												{  "sName": "AssetName" },
												{ "sName": "Amount" },
												{ "sName": "ProfitAmount"},
												{ "sName": "SellingAmount"},
												{ "sName": "LossAmount" },
												{ "sName": "CustomerName"},
												{ "sName": "GeneratedBy"},
												{ "sName": "GeneratedDate"},
												{ "sName": "GeneratedDate"},
												{ "sName": "GeneratedDate"},
												{ "sName": "GeneratedDate"},
												{ "sName": "GeneratedDate"}
												
											],
											
								"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
								var row	=	aiDisplay.toString().split(",");
								var qty143 = 0;
								var qty111 =0;
								var qty222=0;
								var qty222143 =0;
								var qty22214311 =0;
							
								
								if(row.length>=1 && aiDisplay.toString()!=""){
									for ( var i=0 ; i<row.length; i++ ){	
										qty143 += aaData[row[i]][6]*1;
										qty111 += aaData[row[i]][7]*1;
										qty222 += aaData[row[i]][8]*1;
									    qty222143 += aaData[row[i]][11]*1;
									    qty22214311 += aaData[row[i]][12]*1;
										
										
									}
									document.getElementById("qty143").innerHTML=qty143.toFixed(2);
									document.getElementById("qty111").innerHTML=qty111.toFixed(2);
									document.getElementById("qty222").innerHTML=qty222.toFixed(2);
									document.getElementById("qty222143").innerHTML=qty222143.toFixed(2);
									document.getElementById("qty22214311").innerHTML=qty22214311.toFixed(2);
								
								}
							  }				
							
								
				});
			}
								function exportToExcelFun(val) {

									if (val === "saleReport") {
										$j('#inTransitStockTbl').table2excel({
										include: ".noExl",
										name: "Excel Document Name",
										filename: val + str.toUpperCase()
														+ "  From Date  "
														+ document.getElementById('frDate').value
														+ "  To Date  "
														+ document.getElementById('tDate').value + ".xls",
													fileext: ".xls",
													exclude_img: true,
													exclude_links: true,
													exclude_inputs: true
												});
											}

											 if (val === "dischargeReport") {
												$j('#dischargeReportTbl').table2excel({
													include: ".noExl",
													name: "Excel Document Name",
													filename: val + str.toUpperCase()
														+ "  From Date  "
														+ document.getElementById('frDate').value
														+ "  To Date  "
														+ document.getElementById('tDate').value + ".xls",
													fileext: ".xls",
													exclude_img: true,
													exclude_links: true,
													exclude_inputs: true
												});
											}

											 if (val === "invoiceReport") {
												$j('#opConsultationReportTbl').table2excel({
													include: ".noExl",
													name: "Excel Document Name",
													filename: val + str.toUpperCase()
														+ "  From Date  "
														+ document.getElementById('frDate').value
														+ "  To Date  "
														+ document.getElementById('tDate').value + ".xls",
													fileext: ".xls",
													exclude_img: true,
													exclude_links: true,
													exclude_inputs: true
												});
											}

											 if (val === "harConsultationReport") {
												$j('#harConsultationReportTbl').table2excel({
													include: ".noExl",
													name: "Excel Document Name",
													filename: val + str.toUpperCase()
														+ "  From Date  "
														+ document.getElementById('frDate').value
														+ "  To Date  "
														+ document.getElementById('tDate').value + ".xls",
													fileext: ".xls",
													exclude_img: true,
													exclude_links: true,
													exclude_inputs: true
												});
											}
										}

				
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Canteen Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="canteenMgmtReportsAction.do" method="post">		
					<table>
						<tr>
								<td>Report Category<span class="mandatory">*</span></td>
								<td><select style="background-color: #ECF6C3;width: 120px;" name="reportCategory" id="reportCategory" class="input_field_mdropdown validate[required]" >	
										<option value="">Select</option>
										<option value="saleReport">Item Wise Sale Report</option>
										<option value="refundReport">Refund Report</option>
										<option value="invoiceReport">Invoice wise Sale Report </option>
										<option value="creditReport">Customer wise credit report </option>
									</select>
								</td>
								<td>From Date<span class="mandatory">*</span></td>
								<td><input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
									<input type="hidden" name="frDate" id="frDate"/></td>
								<td>To Date<span class="mandatory">*</span></td>
								<td><input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
									<input type="hidden" name="tDate" id="tDate"/></td>
							</tr>
						
					</table>
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('searchCanteenReport')" />
								<input type="reset" id="reset" name="reset" value="Reset" />
								<input type="hidden" id="dispatch" name="dispatch" />
							</th>
						</tr>
					</table>
					<table>
						<tr>
							<td><h3 id="rprtText"></h3></td>
						</tr>
					</table>
					<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
					<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun(document.getElementById('reportCategory').value)">
					<table id="inTransitStockTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>Invoice No</th>
								<th>Item Code</th>
								<th>Item Name</th>
								<th>Category</th>
								<th>Units</th>
								<th>Item Price</th>
								<th>Quantity</th>								
								<th>Discount</th>
								<th>Item wise total amt</th>
								<th>Generated By </th>
								<th>Generated Date Time </th>
							</tr>
						<tbody>
							<% 	if(list!=null && list.size()>0){ %>
							      
								  <%
									Date date1 = null;
									Date date2 = null;
								   SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy HH:MM");
									for(int i = 0; i < list.size(); i++){
										Object[] turn = (Object[])list.get(i);%>
										<tr>
										<% if(turn.length>0 && turn[0]!=null){%>
												<td><%=turn[0]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>1 && turn[1]!=null){%>
												<td><%=turn[1].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>2&& turn[2]!=null){%>
												<td><%=turn[2].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>3&& turn[3]!=null){%>
												<td><%=turn[3].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>4&& turn[4]!=null){%>
												<td><%=turn[4]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>5&& turn[5]!=null){%>
												<td><%=turn[5]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>6&& turn[6]!=null){%>
												<td><%=turn[6]%></td>
										<%	}else{ %>
												<td></td>
										<%	}
											if(turn.length>7&& turn[7]!=null){%>
												<td><%=turn[7]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>8&& turn[8]!=null){%>
												<td><%=turn[8]%></td>
										<%	}else{ %>
												<td></td>
										<%  }if(turn.length>9&& turn[9]!=null){%>
												<td><%=turn[9]%></td>
										<%	}else{ %>
												<td></td> 
										<%  }if(turn.length>10&& turn[10]!=null){%>
												<td><%=turn[10]%></td>
										<%	}else{ %>
												<td></td>
										<%	} %>
										</tr>
								  <%}
								}%>
								<tfoot>
								<tr>
									<td></td>
									<td></td>
									<td ></td>
									<td></td>
									<td></td>
									<td></td>
									<td><b>Total</b></td>
									<td id="totalQuantity" style="font-weight:bold;" align="left"></td>
									<td id="Quantity" style="font-weight:bold;" align="left"></td>								
									<td></td>																	
									<td ></td>
									
								</tr>
							</tfoot> 
						</tbody>

					</table>
					
			<table id="dischargeReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>Invoice No</th>
								<th>Item Code</th>
								<th>Item Name</th>
								<th>Category</th>
								<th>Units</th>
								<th>Item Price</th>
								<th>Quantity</th>
								<th>Refund Amount</th>
								<th>Generated By </th>
								<th>Generated Date Time </th>
							</tr>
						</thead>
						<tbody>
							<% 	if(list!=null && list.size()>0){ 
									Date date1 = null;
									Date date2 = null;
								   SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy HH:MM");
									for(int i = 0; i < list.size(); i++){
										Object[] turn = (Object[])list.get(i);%>
										<tr>
										<% if(turn.length>0 && turn[0]!=null){%>
												<td><%=turn[0]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>1 && turn[1]!=null){%>
												<td><%=turn[1].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>2&& turn[2]!=null){%>
												<td><%=turn[2].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>3&& turn[3]!=null){%>
												<td><%=turn[3].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>4&& turn[4]!=null){%>
												<td><%=turn[4]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>5&& turn[5]!=null){%>
												<td><%=turn[5]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>6&& turn[6]!=null){%>
												<td><%=turn[6]%></td>
										<%	}else{ %>
												<td></td>
										<%	}
											if(turn.length>7&& turn[7]!=null){%>
												<td><%=turn[7]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>8&& turn[8]!=null){%>
												<td><%=turn[8]%></td>
										<%	}else{ %>
												<td></td>
										<%  }if(turn.length>9&& turn[9]!=null){%>
												<td><%=turn[9]%></td>
										<%	}else{ %>
												
												<td></td>
										<%	} %>
										</tr>
								  <%}
								}%>
								
						<tfoot>
								<tr>
									<td></td>
									<td></td>
									<td ></td>
									<td ></td>
									<td ><b>Total</b></td>
									<td id="totalAmt11" style="font-weight:bold;" align="left"></td>
								   <td id="totalAmt111" style="font-weight:bold;" align="left"></td>
									<td id="totalAmt1111" style="font-weight:bold;" align="left"></td>
									<td ></td>
									<td ></td>
								   
								</tr>
							</tfoot> 	
								
						</tbody>

					</table>
					
					<table id="opConsultationReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>Canteen Invoice No</th>
								<th>Payment Mode</th>
								<th>Discount Amount</th>
								<th>Refund Amount</th>
								<th>Grand Total Amount</th>
								<th>Payment Status</th>
								<th>Net Amount</th>
								<th>Generated By </th>
								<th>Generated Date Time </th>
							</tr>
						</thead>
						<tbody>
							<% 		if(reportCategory.equals("invoiceReport")){
							if(list!=null && list.size()>0){ 
									Date date1 = null;
									Date date2 = null;
								   SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy");
								   Double grandTot = 0.00;
								   Double netAmt = 0.00;
									for(int i = 0; i < list.size(); i++){
										Object[] turn = (Object[])list.get(i);%>
										<tr>
										<% if(turn.length>0 && turn[0]!=null){%>
												<td><%=turn[0]%></td>	
										<%	}else{ %>
										          <td></td>
										<%	}if(turn.length>1 && turn[1]!=null){%>
												<td><%=turn[1].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>2&& turn[2]!=null){%>
												<td><%=turn[2].toString()%></td>
										<%	}else{ %>
												<td>0.00</td>
										<%	}if(turn.length>3&& turn[3]!=null){%>
												<td><%=turn[3].toString()%></td>
										<%	}else{ %>
												<td>0.00</td>
										<%	}if((turn.length>4 && turn[4]!=null) && (turn.length>2 && turn[2]!=null)){
											grandTot = Double.parseDouble(turn[4].toString())+Double.parseDouble(turn[2].toString());
										%>
												<td><%=grandTot%></td>
										<%	}else if(turn.length>4 && turn[4]!=null){ %>
												<td><%=turn[4]%></td>
										<%	}else{ %>
												<td>0.00</td>
										<%	}if(turn.length>5&& turn[5]!=null){%>
												<td><%=turn[5]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if((turn.length>4 && turn[4]!=null) && (turn.length>3 && turn[3]!=null)){
											netAmt = Double.parseDouble(turn[4].toString())-Double.parseDouble(turn[3].toString());
										%>
												<td><%=netAmt%></td>
										<%	}else if(turn.length>4 && turn[4]!=null){ %>
												<td><%=turn[4]%></td>
										<%	}else{ %>
												<td>0.00</td>
										<%	}if(turn.length>6&& turn[6]!=null){%>
												<td><%=turn[6]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>7 && turn[7]!=null){%>
												<td><%=turn[7]%></td>
										<%	}else{ %>
												
												<td></td>
										<%	} %>
										</tr>
								  <%}
								}
								}%>
								<tfoot>
								<tr>
									<td></td>
									<td><b>Total</b></td>
									<td id="qty" style="font-weight:bold;" align="left"></td>
									<td id="totalAmt" style="font-weight:bold;" align="left"></td>
									<td id="grandTotalAmt" style="font-weight:bold;" align="left"></td>
									<td></td>
									<td id="netPrice" style="font-weight:bold;" align="left"></td>
									<td ></td>
									<td ></td>
								   
								</tr>
							</tfoot> 	
								
						</tbody>
					</table>
					
			<table id="harConsultationReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>Invoice No</th>
								<th>Item Code</th>
								<th>Customer Name</th>
								<th>Item Name</th>
								<th>Category</th>
								<th>Units</th>
								<th>Item Price</th>
								<th>Quantity</th>
								<th>Refund Amount</th>
								<th>Pay mode</th>
								<th>Payment Status</th>
								<th>Total Amount</th>
								<th>Discount Amount</th>
								<th>Generated By </th>
								<th>Generated Date Time </th>
							</tr>

						</thead>
						<tbody>
							<% 	if(list!=null && list.size()>0){ 
									Date date1 = null;
									Date date2 = null;
								   SimpleDateFormat sdfT	=	new SimpleDateFormat("dd/MM/yyyy HH:MM");
									for(int i = 0; i < list.size(); i++){
										Object[] turn = (Object[])list.get(i);%>
										<tr>
										<% if(turn.length>0 && turn[0]!=null){%>
												<td><%=turn[0]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>1 && turn[1]!=null){%>
												<td><%=turn[1].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%  }if(turn.length>10&& turn[10]!=null){%>
												<td><%=turn[10]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>2&& turn[2]!=null){%>
												<td><%=turn[2].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>3&& turn[3]!=null){%>
												<td><%=turn[3].toString()%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>4&& turn[4]!=null){%>
												<td><%=turn[4]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>5&& turn[5]!=null){%>
												<td><%=turn[5]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>6&& turn[6]!=null){%>
												<td><%=turn[6]%></td>
										<%	}else{ %>
												<td></td>
										<%	}
											if(turn.length>7&& turn[7]!=null){%>
												<td><%=turn[7]%></td>
										<%	}else{ %>
												<td></td>
										<%	}if(turn.length>8&& turn[8]!=null){%>
												<td><%=turn[8]%></td>
										<%	}else{ %>
												<td></td>
										<%  }if(turn.length>9&& turn[9]!=null){%>
												<td><%=turn[9]%></td>
										<%	}else{ %>
												<td></td> 
									
										 <%  }if(turn.length>11&& turn[11]!=null){%>
												<td><%=turn[11]%></td>
										<%	}else{ %>
												<td></td>
										<%  }if(turn.length>12&& turn[12]!=null){%>
												<td><%=turn[12]%></td>
										<%	}else{ %>
												<td></td>
										<%  }if(turn.length>13&& turn[13]!=null){%>
												<td><%=turn[13]%></td>
										<%	}else{ %>
												<td></td>
										<%  }if(turn.length>14&& turn[14]!=null){%>
												<td><%=turn[14]%></td>
										<%	}else{ %>
												<td></td>
										
									<%	} %>
										</tr>
								  <%}
								}%>
								
								
						<tfoot>
								<tr>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td ></td>
									<td ><b>Total</b></td>
									<td id="qty143" style="font-weight:bold;" align="left"></td>
									<td id="qty111" style="font-weight:bold;" align="left"></td>
									<td id="qty222" style="font-weight:bold;" align="left"></td>
									<td></td>
									<td></td>
									<td id="qty222143" style="font-weight:bold;" align="left"></td>
									<td id="qty22214311" style="font-weight:bold;" align="left"></td>
									<td></td>
									<td></td>
								   
								</tr>
							</tfoot> 	
							
						</tbody>
					</table>		
				</form>
				<%	if(list!=null && list.size()>0){
							list.clear();
						}%>
					</div>
					<style type="text/css">
						div#demo_jui th, div#demo_jui td {
							font-size: 10px;
						}		
				</style>
			</div>
	</body>
	