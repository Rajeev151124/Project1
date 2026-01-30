<%@page import="com.cgsl.neura.bean.PaymentDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Set"%>
<%@ page import="com.cgsl.neura.bean.IpdFinalReportVO" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="java.text.NumberFormat" %>
<%@ page import="java.math.RoundingMode" %>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	DecimalFormat df = new DecimalFormat("#0.00");
	tp.saveToken(request);
	ArrayList list	=	new ArrayList();

		if(request.getAttribute("paymentCategoryList")!=null){
			list	=	(ArrayList)request.getAttribute("paymentCategoryList");
		}
		
		HttpSession	session1					=	request.getSession(false);
		String userName		=	session1.getAttribute("LoginUser").toString();
	%>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script type="text/javascript" src="js/pdfmake.js"></script>
		<script type="text/javascript"src="js/vfs_fonts.js"></script>
		<script type="text/javascript"src="js/generic.js"></script>	
		<script>

function test1(visibl) {
				if(visibl=="hide") {
					/*var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '34px,*'); */
					setElementVisibility(document.getElementById('main'),false,false);	
					setElementVisibility(document.getElementById('sub'),true,true);	
					$("#content_left_panel").css("width","3.5%");   
					$("#content").css("width","95.2%"); 
					$(".copyright").css("padding-left","2.5%");
				}else if(visibl=="show") {
				/*	var f = parent.document.getElementById('secFr');
					f.setAttribute('cols', '178px,*'); */
					setElementVisibility(document.getElementById('sub'),false,false);	
					setElementVisibility(document.getElementById('main'),true,true);
					$("#content_left_panel").css("width","15%");
					$("#content").css("width","initial"); 
					$(".copyright").css("padding-left","15px");
				}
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
			function MM_openBrWindow(theURL,winName,features) { 	
				targetWin 			= 	window.open(theURL,winName,features);
				if(targetWin != null ) {
					targetWin.focus();
				}	
			}
			$(document).ready(function () {
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});
				<%	Date fromDate		= null;
					Date toDate			= null;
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
					if(request.getAttribute("displayTable")!=null && !request.getAttribute("displayTable").equals("")){	%>
						finalReport();
						document.getElementById('FinalReportTbl').style.display	=	"table";
						document.getElementById("rprtText").innerHTML='FINAL REPORT';
				<%	}%>	
					
			});			
			function finalReport(){	
			var	str = 'Final Report';
				$("#pdf").live('click',function()
			{
				generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#FinalReportTbl','<%=userName%>');
			});
					$("#FinalReportTbl").dataTable( {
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
							"sDom": 'W T<"clear">lfrtip',
							"bJQueryUI": true,
							"aLengthMenu": [ [10, 50, 100, -1], [10, 50, 100, "ALL"]],
							"sPaginationType": "full_numbers",
							"aoColumns": [	{  "sName": "sno" },
											{  "sName": "Patient Id" },
											{ "sName": "Patient Name" },
											{  "sName": "Patient Type" },
											{ "sName": "episode Id" },
											{ "sName": "payer" },
											{ "sName": "speciality" },
											{  "sName": "doctor_name" },
											{  "sName": "Other Referral" },
											{  "sName": "Gp Referral" },
											{ "sName": "Bill No" },
											{ "sName": "Total Bill Amount" },
											{ "sName": "Patient_Contribution"},
											{ "sName": "Discount"},
											{ "sName": "Refund"},
											{ "sName": "Paid_Amount" },
											{ "sName": "Patient_due_amount" },
											{ "sName": "Payer Contribution"},
											{  "sName": "Payer_discount" },
											{  "sName": "tds_other" },
											{  "sName": "tds_other" },
											{  "sName": "tds_other" },
											{  "sName": "tds_other" },
											{  "sName": "Pay_amount" }
											],
							 "fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
								var row	=	aiDisplay.toString().split(",");
								var totalBillAmt1=0;
								var totalBillAmt = 0;
								var totalPatientConAmt = 0;
								var totalDisAmt = 0;
								var totalRefundAmt = 0;
								var totalPaidAmt=	0;
								var totalPatDueAmt = 0;
								var totalPayerConAmt = 0;
								var totalPayerDisAmt = 0;
								var totalTDSOtherAmt = 0;
								
								var totalPayerPayableAmt=	0;
								var totalPayerPayableAmt1=	0;
								if(row.length>=1 && aiDisplay.toString()!=""){
									for ( var i=0 ; i<row.length; i++ ){
							         totalBillAmt1 += aaData[row[i]][12]*1;		
										totalBillAmt += aaData[row[i]][14]*1;
										totalPatientConAmt += aaData[row[i]][15]*1;
										totalDisAmt += aaData[row[i]][16]*1;
										totalRefundAmt += aaData[row[i]][17]*1;
										totalPaidAmt += aaData[row[i]][18]*1;
										totalPatDueAmt += aaData[row[i]][19]*1;
										totalPayerConAmt += aaData[row[i]][20]*1;
										totalPayerDisAmt += aaData[row[i]][21]*1;
										totalTDSOtherAmt += aaData[row[i]][22]*1;
										totalPayerPayableAmt += aaData[row[i]][23]*1;
										totalPayerPayableAmt1 += aaData[row[i]][54]*1;
									}
									document.getElementById("totalBillAmt1").innerHTML=totalBillAmt1.toFixed(2);
									document.getElementById("totalBillAmt").innerHTML=totalBillAmt.toFixed(2);
									document.getElementById("totalPatContAmt").innerHTML=totalPatientConAmt.toFixed(2);
									document.getElementById("totalDisAmt").innerHTML=totalDisAmt.toFixed(2);
									document.getElementById("totalRefundAmt").innerHTML=totalRefundAmt.toFixed(2);
									document.getElementById("totalPaidAmt").innerHTML=totalPaidAmt.toFixed(2);
									document.getElementById("totalPatDueAmt").innerHTML=totalPatDueAmt.toFixed(2);
									document.getElementById("totalPayerContAmt").innerHTML=totalPayerConAmt.toFixed(2);
									document.getElementById("totalPayerDiscAmt").innerHTML=totalPayerDisAmt.toFixed(2);
									document.getElementById("totalTdsOtherAmt").innerHTML=totalTDSOtherAmt.toFixed(2);
									document.getElementById("totalPayerPayableAmt").innerHTML=totalPayerPayableAmt.toFixed(2);
								}
							  }			 
				});
			} 
			
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			
			
			
			function exportToExcelFun() {
			var str="FinalReport";
				if(str=="FinalReport"){
						$j('#FinalReportTbl').table2excel({
							include: ".noExl",
							name: "Excel Document Name",
							filename: str.toUpperCase()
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
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Final Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="ipdFinalReportsForPayment.do" method="post">	
				<table>
					<tr>
						<td>From Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
							<input type="hidden" name="frDate" id="frDate"/>
						</td>
						<td>To Date<span class="mandatory">*</span></td>
						<td>
							<input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
							<input type="hidden" name="tDate" id="tDate"/>
						</td>
					</tr>
				</table>	
				<table width="100%">								
					<tr>
						<th class="tblFooters" align="right" colspan="2">
							<input type="submit" id="printReport" name="printReport" value="Search"/>
							<input type="reset" id="reset" name="reset" value="Reset" />
						</th>
					</tr>
				</table>
				
				<table>
					<tr>
						<td><h3 id="rprtText"></h3></td>
					</tr>
				</table>
				<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
				<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun()">
				<div id="demo_jui">
					<table id="FinalReportTbl" style="display:none" class="display" width="100%">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient Id</th>
								<th>Patient Name</th>
								<th>Patient Type</th>
								<th>Encounter Id</th>
								<th>Admission Date</th>
								<th>Discharge Date</th>
								
								<th>Payer</th>
								<th>Speciality</th>
								<th>Attending Doctor</th>
								<th>Other Referral</th>
								<th>Bill No</th>
								<th>LOS</th>
								<th>Bed Name</th>
								<th>Total Bill Amount (Rs.)</th>
								<th>Patient Contribution (Rs.)</th>
								<th>Discount (Rs.)</th>
								<th>Refund (Rs.)</th>
								<th>Paid Amount (Rs.)</th>
								<th>Patient Due (Rs.)</th>
								<th>Payer Contribution (Rs.)</th>
								<th>Payer Discount (Rs.)</th>
								<th>TDS & Other (Rs.)</th>
								<th>Pay Amount (Rs.)</th>
							</tr>
						</thead>
						<tbody>
						<% if(list!=null && list.size()>0){
								int j=0;
								for (int i = 0; i < list.size(); i++){
									Object[] obj = (Object[])list.get(i);
									j++;%>
									<tr>
									<%	if(obj!=null){%>
											<td><%=j%></td>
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
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
											
									<%	}if(obj.length>22 && obj[22]!=null){%>
											<td><%=obj[22].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>19 && obj[19]!=null){%>
											<td><%=obj[19].toString()%></td>
									<%	}else{%>
											<td></td>
									
									<%	}if(obj.length>18 && obj[18]!=null){%>
											<td><%=obj[18].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>17 && obj[17]!=null){%>
											<td align="right"><%=obj[17].toString()%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj.length>4 && obj[4]!=null){%>
											<td><%=obj[4].toString()%></td>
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
									<%	}if(obj.length>20 && obj[20]!=null){%>
											<td><%=obj[20].toString()%></td>
									<%	}else{%>
											<td></td>
											<%	}if(obj.length>21 && obj[21]!=null){%>
											<td><%=obj[21].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>7 && obj[7]!=null){%>
											<td><%=obj[7].toString()%></td>
									<%	}else{%>
											<td></td>
											<%	}if(obj.length>8 && obj[8]!=null){%>
											<td align="right"><%=obj[8].toString()%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj.length>9 && obj[9]!=null){%>
											<td align="right"><%=obj[9].toString()%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj.length>10 && obj[10]!=null){%>
											<td align="right"><%=obj[10].toString()%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj.length>11 && obj[11]!=null){%>
											<td align="right"><%=obj[11].toString()%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj.length>12 && obj[12]!=null){%>
											<td align="right"><%=obj[12].toString()%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj.length>13 && obj[13]!=null){%>
											<td align="right"><%=obj[13].toString()%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj.length>14 && obj[14]!=null){%>
											<td align="right"><%=obj[14].toString()%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj.length>15 && obj[15]!=null){%>
											<td align="right"><%=obj[15].toString()%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj.length>16 && obj[16]!=null){%>
											<td align="right"><%=obj[16].toString()%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}%>											
									</tr>
						<%		}list.clear();%>
								 
							<tfoot>
								<tr>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>									
									<td></td>
									<td></td>
									<td></td>									
									<td></td>
									<td></td>
									<td><b>Total</b></td>
									<td id="totalBillAmt1" style="font-weight:bold;" align="right"></td>
									<td></td>
									<td id="totalBillAmt" style="font-weight:bold;" align="right"></td>
									<td id="totalPatContAmt" style="font-weight:bold;" align="right"></td>
									<td id="totalDisAmt" style="font-weight:bold;" align="right"></td>
									<td id="totalRefundAmt" style="font-weight:bold;" align="right"></td>
									<td id="totalPaidAmt" style="font-weight:bold;" align="right"></td>
									<td id="totalPatDueAmt" style="font-weight:bold;" align="right"></td>
									<td id="totalPayerContAmt" style="font-weight:bold;" align="right"></td>
									<td id="totalPayerDiscAmt" style="font-weight:bold;" align="right"></td>
									<td id="totalTdsOtherAmt" style="font-weight:bold;" align="right"></td>
									<td id="totalPayerPayableAmt" style="font-weight:bold;" align="right"></td>
									
																		
								</tr>
							</tfoot>
						<%}%>	
						</tbody>
					</table>
				</div>	
				<style type="text/css">
					#FinalReportTbl td, th {
						font-size: 10px;
					}
				</style>
				</form>
			</div>
		</div>
	</body>
	