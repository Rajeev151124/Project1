<%@page import="com.cgsl.neura.bean.PaymentDetailsTbl"%>
<%@page import="com.cgsl.neura.bean.EpisodeServiceRenderedTbl"%>
<%@page import="org.apache.struts.Globals"%>
<%@page import="org.apache.struts.util.TokenProcessor"%>
<%@page import="org.apache.struts.taglib.html.Constants"%>
<%@page import="org.apache.struts.action.Action"%>
<%@ page import="com.cgsl.neura.bean.MasterSchemeTbl" %>
<%@ page import="java.util.ArrayList"%>
<%@ page import="java.util.Iterator"%>
<%@ page import="java.text.SimpleDateFormat" %>
<%@ page import="com.cgsl.neura.utility.Utility" %>
<%@ page import="java.util.Date"%>
<%@ page import="java.util.Map"%>
<%@ page import="java.util.HashMap"%>
<%@ page import="java.util.Hashtable"%>
<%@ page import="java.util.Set"%>
<%@ page import="com.cgsl.neura.bean.FinancialReportVO" %>
<%@ page import="com.cgsl.neura.bean.SpecialityWiseSummaryVO" %>
<%@ page import="com.cgsl.neura.bean.GenericVO" %>
<%@ page import="java.text.DecimalFormat" %>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	DecimalFormat df     	= 	new DecimalFormat("#0.00");
	tp.saveToken(request);
	ArrayList list	=	new ArrayList();

		if(request.getAttribute("advanceCategoryList")!=null){
			list	=	(ArrayList)request.getAttribute("advanceCategoryList");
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
			function printReports() {
				var fromDate1		=	document.getElementById("fromDate").value;
				var toDate1			=	document.getElementById("toDate").value;
			}
			function printFronOfficeReports() {
				var queryString 	= 	"";	
				var fromDate		=	document.getElementById("fromDate").value;
				var toDate			=	document.getElementById("toDate").value;
				queryString 		= 	queryString +"fromDate="+fromDate+"&toDate="+toDate;   
			}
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
				String advanceCategory= "";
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
				if(request.getAttribute("AdvanceCategory")!=null && !request.getAttribute("AdvanceCategory").equals("")){
					advanceCategory	=	(String)request.getAttribute("AdvanceCategory");%>
					$("#AdvanceCategory option[value='<%=advanceCategory%>']").attr("selected","selected");
					document.getElementById("rprtText").innerHTML='DEPOSIT REPORT';
			<%  }
				if(!advanceCategory.equals("") && advanceCategory.equals("AdvanceReport")){%>
					advancedReport();
					document.getElementById('AdvancedReportTbl').style.display	=	"table";
			<%	}%>
			});			
			function advancedReport(){	
				var str = 'Deposit Report';
				$("#pdf").click(function()
				{
					generatePDF(false,str+' ','From : '+ document.getElementById('frDate').value +'  To : '+document.getElementById('tDate').value,'#AdvancedReportTbl','<%=userName%>');
				});
					$("#AdvancedReportTbl").dataTable( {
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
											{ "sName": "episode Id" },
											{ "sName": "Receipt No" },
											{ "sName": "Payment Mode" },
											{ "sName": "Paying Amount" },
											{ "sName": "User Name"},
											{ "sName": "Generated time"}
										 ],
							"fnFooterCallback": function ( nRow, aaData, iStart, iEnd, aiDisplay ) {
								var row	=	aiDisplay.toString().split(",");
								var TotalMarks = 0;
								if(row.length>=1 && aiDisplay.toString()!=""){
									for ( var i=0 ; i<row.length; i++ )
									{	
										TotalMarks += aaData[row[i]][6]*1;
										
									}
									document.getElementById("advTot").innerHTML=TotalMarks.toFixed(2);
								}
							}			 
				});
			} 
			
			function closeWin(){
				if(wind && wind.open() && !wind.closed)wind.close();
			}
			
			
			
			function exportToExcelFun() {
			var str="DEPOSITREPORT";
				if(str=="DEPOSITREPORT"){
						$j('#AdvancedReportTbl').table2excel({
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
					<h3>Deposit Reports</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="advancedReportsForPayment.do" method="post">	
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
							<input type="hidden" id="AdvanceCategory" name="AdvanceCategory" value="AdvanceReport"/>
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
					<table id="AdvancedReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>Sno</th>
								<th>Patient Id</th>
								<th>Patient Name</th>
								<th>Encounter Id</th>
								<th>Receipt No</th>
								<th>Payment Mode</th>
								<th>Deposite Amount (Rs.)</th>
								<th>User Name</th>
								<th>Generated Time</th>
							</tr>
						</thead>
						<tbody>
						<% if(list!=null && list.size()>0){
							int i=0;
								Iterator it 	=	list.iterator();
								while(it.hasNext()){
									i++;
									PaymentDetailsTbl  bean 	=(PaymentDetailsTbl)it.next();%>
							  <tr>
							  		<%	if(bean!=null){%>
									<td><%=i%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getPatientDetailsTbl()!=null){%>
											<td><%=bean.getPatientDetailsTbl().getPatientId()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										String patName	=	"";
									if(bean.getPatientDetailsTbl()!=null){
										if(bean.getPatientDetailsTbl().getFirstName()!=null && !bean.getPatientDetailsTbl().getFirstName().equals("")){
											patName	=	bean.getPatientDetailsTbl().getFirstName();
										}
										if(bean.getPatientDetailsTbl().getLastName()!=null && !bean.getPatientDetailsTbl().getLastName().equals("")){
											patName	=	patName+" "+bean.getPatientDetailsTbl().getLastName();
										}%>
										<td><%=patName%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getEpisodeDetailsTbl()!=null){%>
											<td><%=bean.getEpisodeDetailsTbl().getEpisodeId()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
											<td><%=bean.getReceiptId()%></td>
									<%	if(bean.getPaymentMode()!=null && !bean.getPaymentMode().equals("")){%>
											<td><%=bean.getPaymentMode()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
											<td align="right"><%=df.format(bean.getTotalAmount())%></td>
									<%	if(bean.getGeneratedBy()!=null && !bean.getGeneratedBy().equals("")){%>
											<td><%=bean.getGeneratedBy()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(bean.getGeneratedTime()!=null && !bean.getGeneratedTime().equals("")){%>
											<td><%=sdf2.format(bean.getGeneratedTime())%></td>
									<%	}else{%>
											<td></td>
									<%	}%>			
								</tr>
						<%	}
							}%>	 
						<tfoot>
								<tr>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td></td>
									<td><b>Total</b></td>
									<td align="right" id="advTot" style="font-weight:bold;"></td>
									<td></td>
									<td></td>
								</tr></tfoot>
						</tbody>
					</table>
				</div>
				<style type="text/css">
					#AdvancedReportTbl td, th {
						font-size: 10px;
					}
				</style>
				
				</form>
			</div>
		</div>
	</body>
	