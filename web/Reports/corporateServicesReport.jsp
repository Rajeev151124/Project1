<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Set"%>
<%@ page import="java.util.Calendar" %>
<%		
	TokenProcessor tp			=	TokenProcessor.getInstance();
	Utility util 				= 	Utility.getInstance();
	SimpleDateFormat sdf		=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1		=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2		=	new SimpleDateFormat("dd-MMM-yy");
	DecimalFormat df     		= 	new DecimalFormat("#0.00");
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
		<style>.hide{visibility: hidden}</style>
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
					var wind=""; 
					<%	Date fromDate			= null;
						Date toDate				= null;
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
						if(reportCategory.equals("admissionReport")){%>
							admissionReportFun("<%=userName%>");
							document.getElementById('admissionReportTbl').style.display			=	"table";
					<%	}if(reportCategory.equals("dischargeReport")){%>
							dischargeReportFun("<%=userName%>");
							document.getElementById('dischargeReportTbl').style.display			=	"table";
				     <%	}if(reportCategory.equals("opConsultationReport")){%>
				    		 opConsultationReportFun("<%=userName%>");
							document.getElementById('opConsultationReportTbl').style.display	=	"table";
					 <%	}if(reportCategory.equals("opDiagnosticReport")){%>
					 		opDiagnosticReportFun("<%=userName%>");
							document.getElementById('opDiagnosticReportTbl').style.display	    =	"table";
					<%	}%>
			});	
		
			var str = '';
			function admissionReportFun(user) {
				str = 'Admission Report';
				$("#pdf").live('click',function() {
							generatePDF1(false, str + ' ', 'From : '
									+ document.getElementById('frDate').value + '  To : '
									+ document.getElementById('tDate').value,
									'#admissionReportTbl', user,1);
				});
				$("#admissionReportTbl").dataTable({
									"oTableTools" : {
										"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
										"aButtons" : [ {
											"sExtends" : "xls",
											"sTitle" : str.toUpperCase()
													+ "  From Date  "
													+ document.getElementById('frDate').value
													+ "  To Date  "
													+ document.getElementById('tDate').value,
											"bShowAll" : false
										} ]
									},
									"sDom" : 'W T<"clear">lfrtip',
									"bJQueryUI" : true,
									"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
									"sPaginationType" : "full_numbers",
									"aoColumns" : [ 
									                {"sName" : "sno"},
													{"sName" : "Patient ID"},
													{"sName" : "patientName"},
													{"sName" : "Encounter ID"},
													{"sName" : "Admission Date"},
													{"sName" : "speciality"},
													{"sName" : "consultant_name"}, 
													{"sName" : "RefDoctor"}, 
													{"sName" : "Details"}, 
													{"sName" : "Room Type"}, 
													{"sName" : "Bed Name"}, 
													{"sName" : "location"},
													{"sName" : "city"},
													{"sName" : "district"},
													{"sName" : "state"}, 
													{"sName" : "country"}, 
													{"sName" : "payer"} 
												  ]
								});
			}	
			
			function dischargeReportFun(user) {
				str = 'Discharge Report';
				$("#pdf").live('click',function() {
							generatePDF1(false, str + ' ', 'From : '
									+ document.getElementById('frDate').value + '  To : '
									+ document.getElementById('tDate').value,
									'#dischargeReportTbl', user,1);
				});
				$("#dischargeReportTbl").dataTable({
									"oTableTools" : {
										"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
										"aButtons" : [ {
											"sExtends" : "xls",
											"sTitle" : str.toUpperCase()
													+ "  From Date  "
													+ document.getElementById('frDate').value
													+ "  To Date  "
													+ document.getElementById('tDate').value,
											"bShowAll" : false
										} ]
									},
									"sDom" : 'W T<"clear">lfrtip',
									"bJQueryUI" : true,
									"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
									"sPaginationType" : "full_numbers",
									"aoColumns" : [ 
									                {"sName" : "sno"},
													{"sName" : "Patient ID"},
													{"sName" : "patientName"},
													{"sName" : "Encounter ID"},
													{"sName" : "Admission Date"},
													{"sName" : "Discharge Date"},
													{"sName" : "speciality"},
													{"sName" : "consultant_name"}, 
													{"sName" : "RefDoctor"}, 
													{"sName" : "Details"}, 
													{"sName" : "RoomType"}, 
													{"sName" : "bedname"}, 
													{"sName" : "location"},
													{"sName" : "city"},
													{"sName" : "district"},
													{"sName" : "state"}, 
													{"sName" : "country"}, 
													{"sName" : "payer"},
													{"sName" : "bill_no"}, 
													{"sName" : "total_bill_amount"},
													{"sName" : "discount"} ,
													{"sName" : "pharmacy"} 
									],
								"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
											var row	=	aiDisplay.toString().split(",");
											var billAmt = 0;
											var discAmt = 0;
											var pharmacy = 0;
											if(row.length>=1 && aiDisplay.toString()!=""){
												for ( var i=0 ; i<row.length; i++ )
												{	
													billAmt  += aaData[row[i]][19]*1;
													discAmt  += aaData[row[i]][20]*1;
													pharmacy += aaData[row[i]][21]*1;
												}
												document.getElementById("totBillAmt").innerHTML      = billAmt.toFixed(2);
												document.getElementById("totDiscnt").innerHTML       = discAmt.toFixed(2);
											    document.getElementById("totalPharmacy").innerHTML   = pharmacy.toFixed(2);
											
											}	
										  }	
														
								});
			}	
			
			function opConsultationReportFun(user) {
				str = 'OP Consultation Report';
				$("#pdf").live('click',function() {
							generatePDF1(false, str + ' ', 'From : '
									+ document.getElementById('frDate').value + '  To : '
									+ document.getElementById('tDate').value,
									'#opConsultationReportTbl', user,1);
				});
				$("#opConsultationReportTbl").dataTable({
									"oTableTools" : {
										"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
										"aButtons" : [ {
											"sExtends" : "xls",
											"sTitle" : str.toUpperCase()
													+ "  From Date  "
													+ document.getElementById('frDate').value
													+ "  To Date  "
													+ document.getElementById('tDate').value,
											"bShowAll" : false
										} ]
									},
									"sDom" : 'W T<"clear">lfrtip',
									"bJQueryUI" : true,
									"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
									"sPaginationType" : "full_numbers",
									"aoColumns" : [ 
									                {"sName" : "sno"},
													{"sName" : "Patient ID"},
													{"sName" : "patientName"},
													{"sName" : "Encounter ID"},
													{"sName" : "Admission Date"},
													{"sName" : "speciality"},
													{"sName" : "consultant_name"}, 
													{"sName" : "RefDoctor"}, 
													{"sName" : "Details"}, 
													{"sName" : "location"},
													{"sName" : "city"},
													{"sName" : "district"},
													{"sName" : "state"}, 
													{"sName" : "country"}, 
													{"sName" : "payer"},
													{"sName" : "firstvisit"}, 
													{"sName" : "paidfollowup"},
													{"sName" : "freefollowup"} ,
													{"sName" : "consultationfee"},
													{"sName" : "discount"} 
												  ],
						
								 "fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
										var row	=	aiDisplay.toString().split(",");
										var consulFee = 0;
										var discount = 0;
										if(row.length>=1 && aiDisplay.toString()!=""){
											for ( var i=0 ; i<row.length; i++ )
											{	
												consulFee += aaData[row[i]][18]*1;
												discount += aaData[row[i]][19]*1;
											}
											document.getElementById("totalConsultFee").innerHTML = consulFee.toFixed(2);
										    document.getElementById("totalDiscount").innerHTML   = discount.toFixed(2);
										
										}	
									  }	
													
							});
			}	
			
			function opDiagnosticReportFun(user) {
				str = 'OP Diagnostic Report';
				$("#pdf").live('click',function() {
							generatePDF1(false, str + ' ', 'From : '
									+ document.getElementById('frDate').value + '  To : '
									+ document.getElementById('tDate').value,
									'#opDiagnosticReportTbl', user,1);
				});
				$("#opDiagnosticReportTbl").dataTable({
									"oTableTools" : {
										"sSwfPath" : "grid/media/swf/copy_csv_xls_pdf.swf",
										"aButtons" : [ {
											"sExtends" : "xls",
											"sTitle" : str.toUpperCase()
													+ "  From Date  "
													+ document.getElementById('frDate').value
													+ "  To Date  "
													+ document.getElementById('tDate').value,
											"bShowAll" : false
										} ]
									},
									"sDom" : 'W T<"clear">lfrtip',
									"bJQueryUI" : true,
									"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
									"sPaginationType" : "full_numbers",
									"aoColumns" : [ 
									                {"sName" : "sno"},
													{"sName" : "Patient ID"},
													{"sName" : "patientName"},
													{"sName" : "Encounter ID"},
													{"sName" : "Admission Date"},
													{"sName" : "speciality"},
													{"sName" : "consultant_name"}, 
													{"sName" : "RefDoctor"}, 
													{"sName" : "Details"}, 
													{"sName" : "location"},
													{"sName" : "city"},
													{"sName" : "district"},
													{"sName" : "state"}, 
													{"sName" : "country"}, 
													{"sName" : "payer"},
													{"sName" : "billAmount"} 
												  ],
						
								 "fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
										var row	=	aiDisplay.toString().split(",");
										var billAmount = 0;
										if(row.length>=1 && aiDisplay.toString()!=""){
											for ( var i=0 ; i<row.length; i++ )
											{	
												billAmount += aaData[row[i]][15]*1;
											}
											document.getElementById("totalBillAmount").innerHTML=billAmount.toFixed(2);
										}	
									  }	
													
							});
			}	
		</script>
		
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Corporate Services Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="corporateServicesReportAction.do" method="post">		
						<table>
							<tr>
								<td>Report Category<span class="mandatory">*</span></td>
								<td><select style="background-color: #ECF6C3;width: 120px;" name="reportCategory" id="reportCategory" class="input_field_mdropdown validate[required]" >	
										<option value="">Select</option>
										<option value="admissionReport">Admission Report</option>
										<option value="dischargeReport">Discharge Report</option>
										<option value="opConsultationReport">OP Consultation Report</option>
										<option value="opDiagnosticReport">OP Diagnostic Report</option>
					
									</select>
								</td>
								<td>From Date<span class="mandatory">*</span></td>
								<td><input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
									<input type="hidden" name="frDate" id="frDate"/></td>
								<td>To Date<span class="mandatory">*</span></td>
								<td><input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
									<input type="hidden" name="tDate" id="tDate"/></td>
							</tr>
		
						</table>	
							
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('corporateServicesReport')" />
								<!-- <input type="submit" id="directExcel" name="directExcel" value="DirectExcel" onclick="set('corporateServicesReportExcel')" /> -->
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
					<div id="demo_jui">
						<table id="admissionReportTbl" style="display:none" class="display">
							<thead>
								<tr>
									<th>S.No</th>
									<th>Patient ID</th>
									<th>Patient Name</th>
									<th>Encounter ID</th>
									<th>Admission Date</th>
									<th>Speciality</th>
									<th>Consultant name</th>
									<th>Ref Doctor</th>
									<th>Details</th>
									<th>Room Type</th>
									<th>Bed Name</th>
									<th>Location</th>
									<th>City</th>
									<th>District</th>
									<th>State</th>
									<th>Country</th>
									<th>Payer</th>
								</tr>
							</thead>
							<tbody>
								<%  if(!reportCategory.equals("") && reportCategory.equals("admissionReport") && list!=null && list.size()>0){ 
										for (int i = 0; i < listSize; i++){
											Object[] obj		=	(Object[])list.get(i);%>
											<tr>
												<%	if(obj!=null){%>
														<td align="center"><%=i+1%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>0 && obj[0]!=null){%>
														<td><%=obj[0].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>1 && obj[1]!=null){%>
														<td><%=obj[1].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>2 && obj[2]!=null){%>
														<td><%=obj[2].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>3 && obj[3]!=null){%>
														<td ><%=sdf1.format(obj[3])%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>4 && obj[4]!=null){%>
														<td ><%=obj[4].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>5 && obj[5]!=null){%>
														<td><%=obj[5].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>6 && obj[6]!=null){%>
														<td><%=obj[6].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>7 && obj[7]!=null){%>
														<td><%=obj[7].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>9 && obj[9]!=null){%> 
														<td><%=obj[9].toString()%></td>
												<%	}else{%>
														<td></td>
													<%	}if(obj.length>8 && obj[8]!=null){%>
														<td><%=obj[8].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>10 && obj[10]!=null){%>
														<td><%=obj[10].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>11 && obj[11]!=null){%>
														<td><%=obj[11].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>12 && obj[12]!=null){%>
														<td><%=obj[12].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>13 && obj[13]!=null){%>
														<td><%=obj[13].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>14 && obj[14]!=null){%>
														<td><%=obj[14].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>15 && obj[15]!=null){%>
														<td><%=obj[15].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}%>
											</tr>
									  <%}%>
							<%	} %>
						</tbody>
					</table>
					<table id="dischargeReportTbl" style="display:none" class="display">
							<thead>
								<tr>
									<th>S.No</th>
									<th>Patient ID</th>
									<th>Patient Name</th>
									<th>Encounter ID</th>
									<th>Admission Date</th>
									<th>Discharge Date</th>
									<th>Speciality</th>
									<th>Consultant name</th>
									<th>Ref Doctor</th>
									<th>Details</th>
									<th>Room Type</th>
									<th>Bed Name</th>
									<th>Location</th>
									<th>City</th>
									<th>District</th>
									<th>State</th>
									<th align="left">Country</th>
									<th>Payer</th>
									<th>Bill No</th>
									<th>Total Bill Amount (Rs.)</th>
									<th>Discount</th>
									<th>Pharmacy</th>
								</tr>
							</thead>
							<tbody>
								<%  if(!reportCategory.equals("") && reportCategory.equals("dischargeReport") && list!=null && list.size()>0){ 
										for (int i = 0; i < listSize; i++){
											Object[] obj		=	(Object[])list.get(i);%>
											<tr>
												<%	if(obj!=null){%>
														<td align="center"><%=i+1%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>0 && obj[0]!=null){%>
														<td><%=obj[0].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>1 && obj[1]!=null){%>
														<td><%=obj[1].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>2 && obj[2]!=null){%>
														<td><%=obj[2].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>3 && obj[3]!=null){%>
														<td ><%=sdf1.format(obj[3])%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>4 && obj[4]!=null){%>
														<td ><%=sdf1.format(obj[4]) %></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>5 && obj[5]!=null){%>
														<td><%=obj[5].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>6 && obj[6]!=null){%>
														<td><%=obj[6].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>7 && obj[7]!=null){%>
														<td><%=obj[7].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>8 && obj[8]!=null){%>
														<td><%=obj[8].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
											    <%	}if(obj.length>9 && obj[9]!=null){%>
														<td><%=obj[9].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>10 && obj[10]!=null){%>
														<td><%=obj[10].toString()%></td>
												<%	}else{%>
														<td></td>
													
												<%	}if(obj.length>11 && obj[11]!=null){%>
														<td><%=obj[11].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>12 && obj[12]!=null){%>
														<td><%=obj[12].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>13 && obj[13]!=null){%>
														<td><%=obj[13].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>14 && obj[14]!=null){%>
														<td><%=obj[14].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>15 && obj[15]!=null){%>
														<td align="right"><%=obj[15].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>16 && obj[16]!=null){%>
														<td align="right"><%=obj[16].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>17 && obj[17]!=null){%>
														<td align="right"><%=obj[17].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>18 && obj[18]!=null){%>
														<td align="right"><%=obj[18].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>19 && obj[19]!=null){%>
														<td align="right"><%=obj[19].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>20 && obj[20]!=null){%>
														<td align="right"><%=obj[20].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}%>
											</tr>
									  <%}%>
								
							<%	} %>
						</tbody>
						<tfoot><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>
						<td></td><td></td><td></td><td></td><td></td><td align="right"><b>Total:</b></td><td id="totBillAmt" align="right"></td><td id="totDiscnt" align="right"></td><td id="totalPharmacy" align="right"></td></tfoot>
					
					</table>
					<table id="opConsultationReportTbl" style="display:none" class="display">
							<thead>
								<tr>
									<th>S.No</th>
									<th>Patient ID</th>
									<th>Patient Name</th>
									<th>Encounter ID</th>
									<th>Date</th>
									<th>Speciality</th>
									<th>Consultant name</th>
									<th>Ref Doctor</th>
									<th>Deatils</th>
									<th>Location</th>
									<th>City</th>
									<th>District</th>
									<th>State</th>
									<th>Country</th>
									<th>Payer</th>
									<th>First Visit</th>
									<th>Paid Follow up</th>
									<th>Free Follow up</th>
									<th>Consultation fee</th>
									<th>Discount</th>
								</tr>
							</thead>
							<tbody>
								<%  if(!reportCategory.equals("") && reportCategory.equals("opConsultationReport") && list!=null && list.size()>0){ 
										for (int i = 0; i < listSize; i++){
											Object[] obj		=	(Object[])list.get(i);%>
											<tr>
												<%	if(obj!=null){%>
														<td align="center"><%=i+1%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>0 && obj[0]!=null){%>
														<td><%=obj[0].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>1 && obj[1]!=null){%>
														<td><%=obj[1].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>2 && obj[2]!=null){%>
														<td><%=obj[2].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>3 && obj[3]!=null){%>
														<td ><%=sdf1.format(obj[3])%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>4 && obj[4]!=null){%>
														<td ><%=obj[4].toString() %></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>5 && obj[5]!=null){%>
														<td><%=obj[5].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>6 && obj[6]!=null){%>
														<td><%=obj[6].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>7 && obj[7]!=null){%>
														<td><%=obj[7].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>8 && obj[8]!=null){%>
														<td><%=obj[8].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
											    <%	}if(obj.length>9 && obj[9]!=null){%>
														<td><%=obj[9].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>10 && obj[10]!=null){%>
														<td><%=obj[10].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>11 && obj[11]!=null){%>
														<td><%=obj[11].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>12 && obj[12]!=null){%>
														<td><%=obj[12].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>13 && obj[13]!=null){%>
														<td><%=obj[13].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>14 && obj[14]!=null){%>
														<td><%=obj[14].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>15 && obj[15]!=null){%>
														<td align="right"><%=obj[15].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>16 && obj[16]!=null){%>
														<td align="right"><%=obj[16].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>17 && obj[17]!=null){%>
														<td align="right"><%=obj[17].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>18 && obj[18]!=null){%>
														<td align="right"><%=obj[18].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}%>
											</tr>
									  <%}%>
								
							<%	} %>
						</tbody>
						<tfoot><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>
						<td></td><td></td><td></td><td align="right"><b>Total:</b></td><td id="totalConsultFee" align="right"></td><td id="totalDiscount" align="right"></td></tfoot>
				
					</table>
				    	<table id="opDiagnosticReportTbl" style="display:none" class="display">
							<thead>
								<tr>
									<th>S.No</th>
									<th>Patient ID</th>
									<th>Patient Name</th>
									<th>Encounter ID</th>
									<th>Date</th>
									<th>Speciality</th>
									<th>Consultant name</th>
									<th>Ref Doctor</th>
									<th>Details</th>
									<th>Location</th>
									<th>City</th>
									<th>District</th>
									<th>State</th>
									<th>Country</th>
									<th>Payer</th>
									<th>Bill Amount</th>
								</tr>
							</thead>
							<tbody>
								<%  if(!reportCategory.equals("") && reportCategory.equals("opDiagnosticReport") && list!=null && list.size()>0){ 
										for (int i = 0; i < listSize; i++){
											Object[] obj		=	(Object[])list.get(i);%>
											<tr>
												<%	if(obj!=null){%>
														<td align="center"><%=i+1%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>0 && obj[0]!=null){%>
														<td><%=obj[0].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>1 && obj[1]!=null){%>
														<td><%=obj[1].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>2 && obj[2]!=null){%>
														<td><%=obj[2].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>3 && obj[3]!=null){%>
														<td ><%=sdf1.format(obj[3])%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>4 && obj[4]!=null){%>
														<td ><%=obj[4].toString() %></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>5 && obj[5]!=null){%>
														<td><%=obj[5].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>6 && obj[6]!=null){%>
														<td><%=obj[6].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>7 && obj[7]!=null){%>
														<td><%=obj[7].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>8 && obj[8]!=null){%>
														<td><%=obj[8].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
											    <%	}if(obj.length>9 && obj[9]!=null){%>
														<td><%=obj[9].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>10 && obj[10]!=null){%>
														<td><%=obj[10].toString()%></td>
												<%	}else{%>
														<td></td>
												<%	}if(obj.length>11 && obj[11]!=null){%>
														<td><%=obj[11].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>12 && obj[12]!=null){%>
														<td><%=obj[12].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>13 && obj[13]!=null){%>
														<td><%=obj[13].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}if(obj.length>14 && obj[14]!=null){%>
														<td><%=obj[14].toString()%></td>
												<%	}else{%>
														<td align="right"></td>
												<%	}%>
											</tr>
									  <%}%>
								
							<%	} %>
						</tbody>
						<tfoot><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>
						<td></td><td></td><td></td><td align="left"><b>Total:</b></td><td id="totalBillAmount"></td></tfoot>
					</table>
					<%	if(list!=null && list.size()>0){
							list.clear();
						}%>
					</div>
					<style type="text/css">
						div#demo_jui th, div#demo_jui td {
							font-size: 10px;
						}				
					</style>
				</form>
			</div>
		</div>
		<script>
			function exportToExcelFun(val) {
						   if(val=="admissionReport"){
								   $j('#admissionReportTbl').table2excel({
									   include: ".noExl",
									   name: "Excel Document Name",
									   filename: val +  str.toUpperCase()
											   + "  From Date  "
											   + document.getElementById('frDate').value
											   + "  To Date  "
											   + document.getElementById('tDate').value+ ".xls",
									   fileext: ".xls",
									   exclude_img: true,
									   exclude_links: true,
									   exclude_inputs: true
									   
								   });
						   }
						   if(val=="dischargeReport"){
								   $j('#dischargeReportTbl').table2excel({
									   include: ".noExl",
									   name: "Excel Document Name",
									   filename: val +  str.toUpperCase()
											   + "  From Date  "
											   + document.getElementById('frDate').value
											   + "  To Date  "
											   + document.getElementById('tDate').value+ ".xls",
									   fileext: ".xls",
									   exclude_img: true,
									   exclude_links: true,
									   exclude_inputs: true
									   
								   });
						   }
						   if(val=="opConsultationReport"){
								   $j('#opConsultationReportTbl').table2excel({
									   include: ".noExl",
									   name: "Excel Document Name",
									   filename: val +  str.toUpperCase()
											   + "  From Date  "
											   + document.getElementById('frDate').value
											   + "  To Date  "
											   + document.getElementById('tDate').value+ ".xls",
									   fileext: ".xls",
									   exclude_img: true,
									   exclude_links: true,
									   exclude_inputs: true
									   
								   });
						   }
						   if(val=="opDiagnosticReport"){
								   $j('#opDiagnosticReportTbl').table2excel({
									   include: ".noExl",
									   name: "Excel Document Name",
									   filename: val +  str.toUpperCase()
											   + "  From Date  "
											   + document.getElementById('frDate').value
											   + "  To Date  "
											   + document.getElementById('tDate').value+ ".xls",
									   fileext: ".xls",
									   exclude_img: true,
									   exclude_links: true,
									   exclude_inputs: true
									   
								   });
						   }
									   
					   }
		   </script>
	</body>