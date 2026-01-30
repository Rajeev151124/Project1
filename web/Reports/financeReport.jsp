<%@page import="com.cgsl.neura.bean.BillOutStandingReportVO"%>
<%@page import="com.cgsl.neura.bean.DoctorWiseDailyRevenueReportVO"%>
<%@page import="com.cgsl.neura.bean.UserwiseReportVO"%>
<%@page import="com.cgsl.neura.bean.DailyCollectionVO"%>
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
<%@ page import="com.cgsl.neura.bean.PaymentDetailsTbl" %>
<%@ page import="com.cgsl.neura.bean.RefundHeaderTbl" %>
<%@ page import="com.cgsl.neura.bean.SpecialityWiseSummaryVO" %>
<%@ page import="com.cgsl.neura.bean.GenericVO" %>
<%@ page import="com.cgsl.neura.bean.OpBillDueVO" %>
<%@ page import="com.cgsl.neura.bean.ServiceWiseSumVO" %>
<%@ page import="com.cgsl.neura.bean.PayerWiseVO" %>
<%@ page import="com.cgsl.neura.bean.BedOccupiedDaysVO" %>
<%@ page import="com.cgsl.neura.bean.IPCashBillReportVO" %>
<%@ page import="com.cgsl.neura.bean.IPDischagePendingReportVO" %>
<%@ page import="com.cgsl.neura.bean.IpdFinalReportVO" %>
<%@ page import="com.cgsl.neura.bean.DoctorWiseDailyRevenueVO" %>
<%@ page import="com.cgsl.neura.bean.SalesReportVO" %>
<%@ page import="java.text.DecimalFormat" %>
<%@ page import="com.cgsl.neura.bean.UserProfilesTbl" %>
<%@ page import="com.cgsl.neura.utility.TimeDiff" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="com.cgsl.neura.login.ExpiryDateCheck" %>
<%@ page import="com.cgsl.neura.bean.TurnArndPayrBillSubmitTbl" %>
<%@ page import="com.cgsl.neura.bean.SpecialDepositVO" %>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<jsp:useBean id="form" class="com.cgsl.neura.bean.EpisodeDetailsTbl" scope="page"/>
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd-MMM-yy");
	SimpleDateFormat sdf3	=	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	DecimalFormat df     	= 	new DecimalFormat("#0.00");
	tp.saveToken(request);
	Integer loginUserId	= 0;int size	=	0;
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	ArrayList list	=	null;
	FinancialReportVO v	=	null;
	Map<String, ArrayList<FinancialReportVO>> payMap	= new HashMap<String, ArrayList<FinancialReportVO>>();
	ArrayList  userwiseSummeryRpt = null;
	if(request.getAttribute("paymentCategoryList")!=null){
		list	=	(ArrayList)request.getAttribute("paymentCategoryList");
		size	=	list.size();
	}
	if(request.getAttribute("ipbillDueList")!=null){
		list	=	(ArrayList)request.getAttribute("ipbillDueList");
		size	=	list.size();
	}
	if(request.getAttribute("paymentCategoryMap")!=null){
		userwiseSummeryRpt	=	(ArrayList)request.getAttribute("paymentCategoryMap");
	}
	HttpSession	session1					=	request.getSession(false);
	String userName		=	session1.getAttribute("LoginUser").toString();%>
	<head>
		<script type="text/javascript" src="js/validations.js"></script><script type="text/javascript" src="js/ajax.js"></script>	<script type="text/javascript" src="js/financeReport.js"></script><script type="text/javascript" src="js/pdfmake.js"></script><script type="text/javascript"src="js/vfs_fonts.js"></script><script type="text/javascript"src="js/generic.js"></script>
	 <style>.hide{visibility: hidden}</style>
		<script>
           function set(target) {
				document.searchForm.dispatch.value	=	target;	
			}$(function() {
				$('#fromDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				});$('#toDate').datepicker({
					maxDate: new Date,
					dateFormat: 'dd/mm/yy',
					changeMonth: true,
					changeYear: true,
				}); });
			$(document).ready(function () {
				document.getElementById('episodeTypeLvl').style.display = "none";
				document.getElementById('episodeTypeId').style.display = "none";	
				$("#searchForm").validationEngine({autoHidePrompt: true,autoHideDelay: 3000,fadeDuration: 0.3});	
					var wind=""; 
					<%	Date fromDate			= null;
						Date toDate			= null;
						String paymentCategory	= "";
						String episodeTypeId	= "";
						if(request.getAttribute("fromDate")!=null && !request.getAttribute("fromDate").equals("")){
							fromDate	=	(Date)request.getAttribute("fromDate");%>
							document.getElementById('fromDate').value='<%=sdf1.format(fromDate)%>';
							document.getElementById('frDate').value='<%=sdf.format(fromDate)%>';
					<%	}if(request.getAttribute("toDate")!=null && !request.getAttribute("toDate").equals("")){
							toDate	=	(Date)request.getAttribute("toDate");%>
							document.getElementById('toDate').value='<%=sdf1.format(toDate)%>';
							document.getElementById('tDate').value='<%=sdf.format(toDate)%>';
					<%	}if(request.getAttribute("paymentCategory")!=null && !request.getAttribute("paymentCategory").equals("")){
							paymentCategory	=	(String)request.getAttribute("paymentCategory");%>
							$("#paymentCategory option[value='<%=paymentCategory%>']").attr("selected","selected");
							document.getElementById("rprtText").innerHTML=$("#paymentCategory option:selected").text().toUpperCase();
						<%}if(!paymentCategory.equals("")){
							if(paymentCategory.equals("DailyCollectionReport")){%>
								DailyCollectionReport("<%=userName%>");
								document.getElementById('DailyCollectionReport').style.display	=	"table";
						<%	}
						}if(!paymentCategory.equals("")){
							if(paymentCategory.equals("DailyRefundReport")){%>
								DailyRefundReport("<%=userName%>");
								document.getElementById('DailyRefundReport').style.display	=	"table";
						<%	}
						}if(!paymentCategory.equals("")){
							if(paymentCategory.equals("scrollReport")){%>
								scrollReport("<%=userName%>");
								document.getElementById('scrollReport').style.display	=	"table";
						<%	}
						}if(!paymentCategory.equals("")){
							if(paymentCategory.equals("DailySummary")){%>
								DailySummary("<%=userName%>");
								document.getElementById('DailySummary').style.display	=	"table";
						<%	}
						if(!paymentCategory.equals("")){
								if(paymentCategory.equals("SalesReport")){%>
									SalesReport("<%=userName%>");
									document.getElementById('SalesReport').style.display	=	"table";
						<%		}
							}if(!paymentCategory.equals("")){
								if(paymentCategory.equals("TotalSalesReport")){%>
									TotalSalesReport("<%=userName%>");
									document.getElementById('TotalSalesReport').style.display	=	"table";
						<%		}
							}
							if(!paymentCategory.equals("")){
								if(paymentCategory.equals("SegmentWiseSalesReport")){%>
									SegmentWiseSalesReport("<%=userName%>");
									document.getElementById('SegmentWiseSalesReport').style.display	=	"table";
						<%		}
							}  }if(!paymentCategory.equals("")){
							if(paymentCategory.equals("SubSegmentWiseSalesReport")){%>
								SubSegmentWiseSalesReport("<%=userName%>");
								document.getElementById('SubSegmentWiseSalesReport').style.display	=	"table";
					<%		}
						}if(!paymentCategory.equals("")){
								if(paymentCategory.equals("UserWiseDailyCollections")){%>
									UserWiseDailyCollections("<%=userName%>");
									document.getElementById('UserWiseDailyCollections').style.display	=	"table";																		
						<% }
						  }  if(!paymentCategory.equals("")){
								if(paymentCategory.equals("UserWiseDailyCollectionReport")){
									if(request.getAttribute("episodeTypeId")!= null && !(request.getAttribute("episodeTypeId").equals(""))) {
									episodeTypeId = (String)request.getAttribute("episodeTypeId");%>
									$("#episodeTypeId option[value='<%=episodeTypeId%>']").attr("selected","selected");
									document.getElementById("rprtType").innerHTML=" FOR "+$("#episodeTypeId option:selected").text().toUpperCase();
									
									<%}%>								
									UserWiseDailyCollectionReport("<%=userName%>","<%=episodeTypeId%>");
									document.getElementById('UserWiseDailyCollectionReport').style.display	=	"table"	
                                  abc1("UserWiseDailyCollectionReport");								
						<%	}	
							}if(!paymentCategory.equals("")){
								if(paymentCategory.equals("DoctorsWiseDailyRevenue")){%>
									DoctorsWiseDailyRevenue("<%=userName%>");
									document.getElementById('DoctorsWiseDailyRevenue').style.display	=	"table";
						<%		}
							}if(!paymentCategory.equals("")){
								if(paymentCategory.equals("RegistrationOverDue")){%>
									RegistrationOverDue("<%=userName%>");
									document.getElementById('RegistrationOverDue').style.display	=	"table";
						<%		}
							}if(!paymentCategory.equals("")){
								if(paymentCategory.equals("DoctorWiseSummerRevenue")){%>
									doctorWiseSummerRevenue("<%=userName%>");
									document.getElementById('doctorWiseSummerRevenue').style.display	=	"table";
						<%		}
							}
							if(!paymentCategory.equals("")){
								if(paymentCategory.equals("AllDoctorsWiseDailyRevenueForOpd")){%>
									allDoctorsWiseDailyRevenueForOpd("<%=userName%>");
									document.getElementById('AllDoctorsWiseDailyRevenueForOpd').style.display	=	"table";
						<%		}
							}if(!paymentCategory.equals("")){
								if(paymentCategory.equals("DoctorsWiseDailyReport")){%>
									DoctorsWiseDailyReport("<%=userName%>");
									document.getElementById('DoctorsWiseDailyReport').style.display	=	"table";
						<%		}
							}
							if(!paymentCategory.equals("")){
								if(paymentCategory.equals("AllDoctorsWiseDailyRevenueForOpdOutStanding")){%>
									allDoctorsWiseDailyRevenueForOutStanding("<%=userName%>");
									document.getElementById('AllDoctorsWiseDailyRevenueForOutStanding').style.display	=	"table";
						<%		}
							}if(!paymentCategory.equals("")){
								if(paymentCategory.equals("AllDoctorsWiseDailyRevenueForIpd")){%>
									allDoctorsWiseDailyRevenueForIpd("<%=userName%>");
									document.getElementById('AllDoctorsWiseDailyRevenueForIpd').style.display	=	"table";
						<%		}
							}if(!paymentCategory.equals("")){
								if(paymentCategory.equals("AllDoctorsWiseDailyForOpdCorporate")){%>
									allDoctorsWiseDailyForOpdCorporate("<%=userName%>");
									document.getElementById('AllDoctorsWiseDailyForOpdCorporate').style.display	=	"table";
						<%		}
							}
							if(!paymentCategory.equals("")){
								if(paymentCategory.equals("DoctorsWiseDailyRevenueSum")){%>
									doctorsWiseDailyRevenueSum("<%=userName%>");
									document.getElementById('DoctorsWiseDailyRevenueSum').style.display	=	"table";
						<%		}
							}
							if(!paymentCategory.equals("")){
								if(paymentCategory.equals("DoctorsWiseOutPatientsSum")){%>
									doctorsWiseOutPatientsSum("<%=userName%>");
									document.getElementById('DoctorsWiseOutPatientsSum').style.display	=	"table";
						<%		}
							}if(!paymentCategory.equals("")){
								if(paymentCategory.equals("SpecialityWiseSummary")){%>
									specialityWiseSummaryReport("<%=userName%>");
									document.getElementById('specialityWiseSummaryReport').style.display	=	"table";
						<%		}
							}
							if(!paymentCategory.equals("")){
								if(paymentCategory.equals("ServiceWiseReport")){%>
									serviceWiseReport("<%=userName%>");
									document.getElementById('ServiceWiseReport').style.display	=	"table";
						<%		}
							if(!paymentCategory.equals("")){
								if(paymentCategory.equals("ServiceWiseSumReport")){%>
									serviceWiseSumReport("<%=userName%>");
									document.getElementById('ServiceWiseSumReport').style.display	=	"table";
						<%		}
							}if(!paymentCategory.equals("") && paymentCategory.equals("OPPaymentDetailsReport")){%>
									opPaymentDetailsReportFun("<%=userName%>");
								document.getElementById('oPPaymentDetailsTbl').style.display =	"table";
							<%}
							if(!paymentCategory.equals("")){
								if(paymentCategory.equals("InpatientsAdmittedReports")){%>
								inpatientsAdmittedReports("<%=userName%>");
									document.getElementById('InpatientsAdmittedReports').style.display	=	"table";
<%		}}}if(!paymentCategory.equals("")){if(paymentCategory.equals("OPBillRegisterReport")){%>
opBillRegisterReport("<%=userName%>");opBillCancelReport("<%=userName%>");
document.getElementById('OPBillRegisterReport').style.display	=	"table";document.getElementById('OPBillCancellationReport').style.display	=	"table";<%		}}if(!paymentCategory.equals("")){
if(paymentCategory.equals("OPBillDueReport")){%>oPBillDueReport("<%=userName%>");
cancelMandatory();document.getElementById('OPBillDueReportTbl').style.display	=	"table";
<%		}}	if(!paymentCategory.equals("")){if(paymentCategory.equals("OpPharBillDueReport")){%>opPharBillDueReport("<%=userName%>");cancelMandatory();document.getElementById('OpPharBillDueReportTbl').style.display	=	"table";<%		}}if(!paymentCategory.equals("") && paymentCategory.equals("payerWiseRevenueAndOutStanding")){%>
payerWiseRevenueAndOutStanding("<%=userName%>");document.getElementById('payerWiseRevenueAndOutStandingTbl').style.display	=	"table";<%	}if(!paymentCategory.equals("")){if(paymentCategory.equals("CorpWiseDischargeRevenueReport")){%>
corpWiseDischargeRevenueReport("<%=userName%>");document.getElementById('CorpWiseDischargeRevenueReportTbl').style.display	=	"table";<%		}}if(!paymentCategory.equals("")){if(paymentCategory.equals("PayerWiseRevenue")){%>
payerWiseRevenue("<%=userName%>");document.getElementById('PayerWiseRevenueTbl').style.display	=	"table";
<%		}}if(!paymentCategory.equals("") && paymentCategory.equals("bedOccupiedDays")){%>
bedOccupiedDays("<%=userName%>");document.getElementById('bedOccupiedDaysTbl').style.display	=	"table";
<%	}if(!paymentCategory.equals("")){if(paymentCategory.equals("IPCashBillReport")){%>
ipCashBillReport("<%=userName%>");document.getElementById('ipCashBillReportTbl').style.display	=	"table";
<%		}}if(!paymentCategory.equals("") && paymentCategory.equals("IPCreditBillReport")){%>
ipCreditBillReport("<%=userName%>");document.getElementById('ipCreditBillReportTbl').style.display	=	"table";
<%	}if(!paymentCategory.equals("") && paymentCategory.equals("DocAppttknButNtComeReport")){%>
docAppttknButNtComeReport("<%=userName%>");	document.getElementById('DocAppttknButNtComeReportTbl').style.display	=	"table";<%	}if(!paymentCategory.equals("") && paymentCategory.equals("IPDischargePendingReport")){%>
ipdDischargePendingReport("<%=userName%>");document.getElementById('ipdDischargePendingReportTbl').style.display	=	"table";<%	}if(!paymentCategory.equals("") && paymentCategory.equals("IPDischargeReport")){%>
ipDischargeReport("<%=userName%>");document.getElementById('ipdDischargeReportTbl').style.display	=	"table";
<%	}if(!paymentCategory.equals("") && paymentCategory.equals("DoctorWiseRevenueSummary")){%>
doctorWiseRevenueSummaryReport("<%=userName%>");document.getElementById('doctorWiseRevenueSummaryReportTbl').style.display	=	"table";<%	}if(!paymentCategory.equals("") && paymentCategory.equals("AvgOperatingRevenueReprtPerBed")){%>
RevenuePerBedTbl("<%=userName%>"); document.getElementById("RevenuePerBedTbl").style.display	=	"table";
<%	}if(!paymentCategory.equals("") && paymentCategory.equals("DiscountCancelRefundReport")){%>
discountCancelRefundReport("<%=userName%>");document.getElementById('discountCancelRefundReportTbl').style.display	=	"table";<% }if(!paymentCategory.equals("") && paymentCategory.equals("BillOutstandingReport")){%>
 billOutStandingReprtTbl("<%=userName%>"); document.getElementById('billOutStandingReprtTbl').style.display	=	"table";
<% }if(!paymentCategory.equals("") && paymentCategory.equals("IpDischargeListReport")){%>  ipDischargeListReportTbl("<%=userName%>"); document.getElementById('IpDischargeListReportTbl').style.display	=	"table";
<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("TATReport")){%>tATReportTbl("<%=userName%>");
 document.getElementById('TATReportTbl').style.display	=	"table";<% 	}
if(!paymentCategory.equals("") && paymentCategory.equals("PaymentModeDetails")){%>
paymentModeDetailsReportTbl("<%=userName%>"); document.getElementById('paymentModeDetailsReportTbl').style.display	=	"table";
<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("corporatepayment")){%>corporatepaymentReportTbl("<%=userName%>");document.getElementById('corporatepaymentReportTbl').style.display	=	"table";<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("IPBillDueReport")){%>iPBillDueReportFun("<%=userName%>");document.getElementById('iPBillDueReportTbl').style.display	=	"table";<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("PackageAnalysisReport")){%>
PackageAnalysisReportFun("<%=userName%>");document.getElementById('packageAnalysisReportTbl').style.display	=	"table";
<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("PatientCashDueReport")){%>PatientCashDueReportFun("<%=userName%>");document.getElementById('patientCashDueReportTbl').style.display	=	"table";<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("DayCareFinalBillReport")){%>DayCareFinalBillReportFun("<%=userName%>");document.getElementById('DayCareFinalBillReportTbl').style.display	=	"table";<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("PayerPatientDueReport")){%> PayerPatientDueReportFun("<%=userName%>");document.getElementById('PayerPatientDueReportTbl').style.display	=	"table";<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("EmergencyReport")){%>
EmergencypatientReportFun("<%=userName%>");document.getElementById('EmergrncyReportTbl').style.display	=	"table";
<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("SpecialDeposits")){%> SpecialDepositsFun("<%=userName%>");document.getElementById('SpecialDeposits').style.display =	"table";<% 	}%>
});	
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt"><h3>Finance Reports</h3></div>
				<form id="searchForm" name="searchForm" action="financeReportsForPayment.do" method="post">		
							<table><tr><td>Payment Report Category<span class="mandatory">*</span></td>
									<td><select style="background-color: #ECF6C3;width: 120px;" name="paymentCategory" id="paymentCategory" class="validate[required]" onChange="abc1(this.value);" >	
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"Finance");
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String id			=	""; 
												String desc			=	"";
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id.trim()%>"> <%=desc%></option>					 
									<%				}
												}
											}catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select></td>
									<td>From Date<span id="frmDt" class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
										<input type="hidden" name="frDate" id="frDate"/></td><td>To Date<span id="toDte" class="mandatory">*</span></td><td><input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
										<input type="hidden" name="tDate" id="tDate"/></td><td id="episodeTypeLvl">Episode Type</td><td id="episodeType">
									<select style="background-color: #ECF6C3;" id="episodeTypeId" name="episodeTypeId" class="input_field_mdropdown">
											<option value="">Select</option>
									<%	try {
										Hashtable ht		=  (Hashtable) application.getAttribute("episodeTypeList");
										ArrayList listOfIds =	(ArrayList)ht.get("Ids");
										String id			=	""; String epType="";
										String desc			=	"";
										if(form.getEpisodeType()!=null){
											epType	=	form.getEpisodeType().toString();
											
										}
										if(listOfIds != null) {
											for(int i=0;i<listOfIds.size();i++) {
												id 			= 	listOfIds.get(i).toString();
												desc 		= 	ht.get(id).toString();
												if(id.equals(epType)) {		%>
													<option value="<%=id%>" selected> <%=desc%></option>
											<%	}else{	%>
													<option value="<%=id%>"> <%=desc%></option>	
											<%	}
											}
										}
									} catch(Exception ex) {
										ex.printStackTrace();
									} 	%>
									</select></td></tr>
								<tr id="docID" style="display:none;width:100%;">
									<td align="right">Doctors<span class="mandatory">*</span></td>
									<td>
										<select style="background-color: #ECF6C3;" id="doctorID" name="doctorID" class="input_field_mdropdown validate[required]" >
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getDoctorList();
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												int id				=	0; 
												String desc			=	"";
												if(listOfIds != null) {
													for(int i=0;i<listOfIds.size();i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id%>"> <%=desc%></option>					 
									<%				}
												}
												}catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
										</select></td></tr></table>	
					<table width="100%"><tr><th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('dailyCollectionReport')" />
								<input type="reset" id="reset" name="reset" value="Reset" />
								<input type="hidden" id="dispatch" name="dispatch" /></th></tr></table>
					<table><tr><td><h3 id="rprtText"></h3></td><td><h3 id="rprtType"></h3></td></tr></table>
			<input type="button" name="PDF" id="pdf" value="PDF to Print" align="right" style="text-align: right;float:right;"/>
			<input type="button" id="exportToExcel" name="exportToExcel"  value="Excel" align="right" style="text-align: right;float:right;" onclick="exportToExcelFun(document.getElementById('paymentCategory').value)">
			<div id="demo_jui">
		        <table id="DailyCollectionReport" style="display:none" class="display">
		            <thead><tr><th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Encounter Id</th><th>Specialty</th><th>Bill No</th><th>Deposit (Rs.)</th><th>Settled Against Bill (Rs.)</th><th>Paid Against Credit Bill (Rs.)</th><th>Paid Amount (Rs.)</th><th>Payment Mode</th><th>Bill Date</th><th>Collected By</th><th>Medical discipline</th></tr></thead> <tbody>
		          		<% if(paymentCategory!=null && paymentCategory.equals("DailyCollectionReport") && list!=null && list.size()>0){ 
							Double amount=0.00;
							for (int i = 0; i <size; i++){
								DailyCollectionVO vo	=	(DailyCollectionVO)list.get(i);	%>
						  <tr>
							<%	if(vo!=null){%>
									<td align="center"><%=i+1%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getPatientId()!=null && !vo.getPatientId().equals("")){%>
									<td><%=vo.getPatientId()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getPatName()!=null && !vo.getPatName().equals("")){%>
									<td><%=vo.getPatName()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getEpisodeId()!=null && !vo.getEpisodeId().equals("")){%>
									<td><%=vo.getEpisodeId()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getSpeciality()!=null && !vo.getSpeciality().equals("")){%>
									<td><%=vo.getSpeciality()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getBillNO()!=null && !vo.getBillNO().equals("")){%>
									<td><%=vo.getBillNO()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getDeposit()!=null){%>
									<td align="right"><%=df.format(vo.getDeposit())%></td>
							<%	}else{%>
									<td align="right">0.00</td>
							<%	}if(vo.getInComingPay()!=null){%>
									<td align="right"><%=df.format(vo.getInComingPay())%></td>
							<%	}else{%>
									<td align="right">0.00</td>
							<%	}if(vo.getCreditPay()!=null){%>
									<td align="right"><%=df.format(vo.getCreditPay())%></td>
							<%	}else{%>
									<td align="right">0.00</td>
							<%	}if(vo.getPaidAmount()!=null){%>
								<td align="right"><%=df.format(vo.getPaidAmount())%></td>
							<%	}else{%>
									<td align="right">0.00</td>
							<%	}if(vo.getPaymentMode()!=null){%>
									<td><%=vo.getPaymentMode()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getBillDate()!=null){%>
								<td><%=vo.getBillDate()%></td>
							<%	}else{%>
									<td></td>
							<%	}
							if(vo.getUserName()!=null){%>
									<td><%=vo.getUserName()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getInvoiceBillNo()!=null){%>
								<td><%=vo.getInvoiceBillNo()%></td>
							<%	}else{%>
									<td></td>
							<%	}%>
				 		 </tr>
					<% 		}%>
					<tfoot>
							<tr>
								<td></td><td></td><td></td><td></td><td></td><td><b>Grand Total</b></td><td id="deposit" style="font-weight:bold;" align="right"></td><td id="incoming" style="font-weight:bold;" align="right"></td><td id="credit" style="font-weight:bold;" align="right"></td><td id="paidAmtTtl" style="font-weight:bold;" align="right"></td><td></td><td></td><td></td><td></td>
							</tr></tfoot>
					<%} %>
		            </tbody>
		        </table>
				<table id="RevenuePerBedTbl" style="display:none" class="display">
		            <thead><tr><th>S.No</th><th>Patient Id</th><th>Episode Id</th>	<th>Total Price (Rs.)</th></tr></thead>
		            <tbody>
		             <% if(!paymentCategory.equals("") && paymentCategory.equals("AvgOperatingRevenueReprtPerBed") && list!=null && list.size()>0){
		                int j	=	0;
						for(int i=0;i<size;i++){
								EpisodeServiceRenderedTbl e = (EpisodeServiceRenderedTbl)list.get(i);
								j++;%>
								<tr>
								<%	if(e!=null){%>
										<td align="center" ><%=j%></td>
								<%	}else{%>
										<td></td>
								<%	}if(e.getPatientDetailsTbl()!=null && e.getPatientDetailsTbl().getPatientId()!=null && !e.getPatientDetailsTbl().getPatientId().equals("")){%>
										<td><%=e.getPatientDetailsTbl().getPatientId()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(e.getEpisodeDetailsTbl()!=null && e.getEpisodeDetailsTbl().getEpisodeId()!=null && !e.getEpisodeDetailsTbl().getEpisodeId().equals("")){%>
										<td><%=e.getEpisodeDetailsTbl().getEpisodeId()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(e.getPrice()!=null){%>
										<td align="right"><%=df.format(e.getPrice())%></td>
								<%	}else{%>
										<td align="right">0.00</td>
								<%	}%>
								</tr>
						<%	}
		             }%>
				    </tbody>  </table>
				 <table id="billOutStandingReprtTbl" style="display:none" class="display">
		            <thead> <tr><th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Generated Date</th><th>Sponsor</th><th>Bill No</th><th>Bill Amount (Rs.)</th><th>Discount (Rs.)</th><th>Cancelled Amount (Rs.)</th><th>Paid Amount (Rs.)</th><th>Net Amount (Rs.)</th><th>Outstanding Amount (Rs.)</th><th>Remarks</th></tr></thead>
		            <tbody>
		             <% if(!paymentCategory.equals("") && paymentCategory.equals("BillOutstandingReport") && list!=null && list.size()>0){
		                int j	=	0;
						for(int i=0;i<size;i++){
								BillOutStandingReportVO e = (BillOutStandingReportVO)list.get(i);
								j++;%>
								<tr>
								<%	if(e!=null){%>
										<td align="center"><%=j%></td>
								<%	}else{%>
										<td></td>
								<%	}if(e.getPatientId()!=null && !e.getPatientId().equals("")){%>
										<td><%=e.getPatientId()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(e.getPatientName()!=null && !e.getPatientName().equals("")){%>
										<td><%=e.getPatientName()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(e.getGeneratedDate1()!=null && !e.getGeneratedDate1().equals("")){%>
										<td><%=sdf1.format(e.getGeneratedDate1())%></td>
								<%	}else{%>
										<td></td>
								<%	}if(e.getSponsor()!=null && !e.getSponsor().equals("")){%>
								        <td align="right"><%=e.getSponsor()%></td>
								<%  }else{%>
								       <td></td>
								<%  }if(e.getBillNo()!=null && !e.getBillNo().equals("")){ %>
								       <td align="right"><%=e.getSponsor()%></td>
								<%  }else{ %>
								       <td></td>
								<%  }if(e.getBillAmt()!=null && !e.getBillAmt().equals("")){ %>
								       <td align="right"><%=df.format(e.getBillAmt())%></td>
								<%  }else{ %>
								       <td></td>
								<%  }if(e.getDiscount()!=null && !e.getDiscount().equals("")){%>
								      <td align="right"><%=df.format(e.getDiscount())%></td>
								<%  }else{ %>
								      <td></td>
								<%  }if(e.getCanceledAmt()!=null && !e.getCanceledAmt().equals("")){%>
								      <td align="right"><%=df.format(e.getCanceledAmt())%></td>
								<%  }else{ %>
									  <td></td>
								<%  }if(e.getPaidAmt()!=null && !e.getPaidAmt().equals("")){ %>
								      <td align="right"><%=df.format(e.getPaidAmt())%></td>
								<%  }else{ %>
								      <td></td>
								<%  }if(e.getNetAmt()!=null && !e.getNetAmt().equals("")){ %>
								      <td align="right"><%=df.format(e.getNetAmt())%></td>
								<%  }else{ %>
								      <td></td>
								<%  }if(e.getOutStandingAmt()!=null && !e.getOutStandingAmt().equals("")){ %>
							      		<td align="right"><%=df.format(e.getOutStandingAmt())%></td>
								<%  }else{ %>
							      		<td></td>
								<%  }if(e.getRemark()!=null && !e.getRemark().equals("")){ %>
						     		 	<td align="right"><%=e.getRemark()%></td>
								<%  }else{ %>
						      			<td></td>
								<%  } %>
								</tr>
						<%}}%>
				    </tbody></table>
                <table id="SegmentWiseSalesReport" style="display:none" class="display">
		            <thead><tr><th width="8%">S.No</th><th width="22%">Speciality Name</th><th width="20%">Speciality Code</th><th width="20%">No.of Services</th><th width="20%">Amount (Rs.)</th></tr></thead><tbody>
                    <% 	if(!paymentCategory.equals("") && paymentCategory.equals("SegmentWiseSalesReport") && list!=null && list.size()>0){ 
							int j	=	0;
							for(int i=0;i<size;i++){
								SalesReportVO	bean	=	(SalesReportVO)list.get(i);	
								if(!bean.getSpecialityName().equals("ROUNDED OFF")){
									j++;%>
									<tr>
								<%	if(bean!=null){%>
										<td align="center"><%=j%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.getSpecialityName()!=null){%>
										<td><%=bean.getSpecialityName()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.getSpecialityCode()!=null){%>
										<td align="center"><%=bean.getSpecialityCode()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.getNoOfBills()!=null){%>
										<td align="center"><%=bean.getNoOfBills()%></td>
								<%	}else{%>
										<td>0</td>
								<%	}if(bean.getAmount()!=null){%>
										<td align="center"><%=df.format(bean.getAmount())%></td>
								<%	}else{%>
										<td align="center">0.00</td>
								<%	}%>
									</tr>	
						<%		}
							}%>
							<tfoot><tr><td></td><td></td><td width="8%"><b>Grand Total</b></td><td id='totalNoOfServices'  style="font-weight:bold;" align="center"></td><td id='totalBillAmt'  style="font-weight:bold;" align="center"></td></tr></tfoot>
					<%	} %>
		            </tbody></table>
				<table id="SubSegmentWiseSalesReport" style="display:none" class="display">
		            <thead><tr><th>S.No</th><th>Speciality Code</th><th>Speciality Name</th><th>Sub Speciality Code</th><th>Sub Speciality Name</th><th>No.of Services</th><th>Amount (Rs.)</th></tr></thead>
		            <tbody>
		          	<% 	if(!paymentCategory.equals("") && paymentCategory.equals("SubSegmentWiseSalesReport") && list!=null && list.size()>0){ 
							int j	=	0;
							for(int i=0;i<size;i++){
								SalesReportVO	bean	=	(SalesReportVO)list.get(i);	
								if(!bean.getSpecialityName().equals("ROUNDED OFF")){
									j++;%>
									<tr>
								<%	if(bean!=null){%>
										<td align="center"><%=j%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.getSpecialityCode()!=null){%>
										<td align="center"><%=bean.getSpecialityCode()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.getSpecialityName()!=null){%>
										<td><%=bean.getSpecialityName()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.getSubSpecialityCode()!=null){%>
										<td align="center"><%=bean.getSubSpecialityCode()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.getSubSpecialityName()!=null){%>
										<td><%=bean.getSubSpecialityName()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.getNoOfBills()!=null){%>
										<td align="right"><%=bean.getNoOfBills()%></td>
								<%	}else{%>
										<td>0</td>
								<%	}if(bean.getAmount()!=null){%>
										<td align="right"><%=df.format(bean.getAmount())%></td>
								<%	}else{%>
										<td align="right">0.00</td>
								<%	}%>
									</tr>	
						<%		}
							}%>
							<tfoot><tr><td></td><td></td><td></td><td></td><td><b>Grand Total</b></td><td id='totalNoOfSubServices'  style="font-weight:bold;" align="right"></td><td id='totalSubBillAmt'  style="font-weight:bold;" align="right"></td></tr></tfoot>
					<%	} %>
		            </tbody></table><table id="DailyRefundReport" style="display:none" class="display">
		            <thead><tr><th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Ecounter Id</th><th>Recipt No</th><th>Recipt Vocher No</th><th>Refund Amount (Rs.)</th><th>UserName</th><th>Refund Authorized By</th></tr></thead>
		            <tbody>
		          		<% if(!paymentCategory.equals("") && paymentCategory.equals("DailyRefundReport") && list!=null && list.size()>0){ 
							for (int i = 0; i <size; i++){
								Object[] obj	=	(Object[])list.get(i);	%>
						  <tr>
							<%	if(obj!=null){%>
									<td align="center"><%=i+1%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>0 && obj[0]!=null){%>
									<td><%=obj[0].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}String patientName	=	"";
								if(obj.length>2 && obj[2]!=null){
									patientName = (String) obj[2];
								}if(obj.length>3 && obj[3]!=null){
									patientName	=	patientName + " "+ (String)obj[3];
								}%>
								<td><%=patientName%></td>
							<%	if(obj.length>1 && obj[1]!=null){%>
									<td><%=obj[1].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>4 && obj[4]!=null){%>
									<td><%=obj[4].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>5 && obj[5]!=null){%>
									<td><%=obj[5].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>6 && obj[6]!=null){
									String refund	=	df.format(obj[6]).toString();%>
									<td align="right"><%=refund%></td>
							<%	}else{%>
									<td align="right">0.00</td>
							<%	}if(obj.length>7 && obj[7]!=null){%>
									<td><%=obj[7].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>8 && obj[8]!=null){%>
									<td><%=obj[8].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}%>
				 		 </tr>
					<% 	}%>
					<%} %>
		            </tbody>
		        </table>
				<table id="DailySummary" style="display:none" class="display">
		            <thead>
		                <% if(paymentCategory!=null && paymentCategory.equals("DailySummary") && list!=null && list.size()>0){ %>
							<tr> 
								<%for (int i = 0; i < size; i++){
										Object[] obj	=	(Object[])list.get(i);	
											if(obj.length>1 && obj[1]!=null){%>
												<th></th>
										<%	}else{%>
												<th></th>
										<%	}if(obj.length>2 && obj[2]!=null){%>
												<th></th>
										<%	}else{%>
												<th></th>
										<% 	}
									}%>
							</tr>
					  <%} %>
		            </thead>
		            <tbody>
		          		<% if(paymentCategory!=null && paymentCategory.equals("DailySummary") && list!=null && list.size()>0){ %>
							<tr><%		for (int i = 0; i < size; i++){
										Object[] obj	=	(Object[])list.get(i);	
											if(obj.length>1 && obj[1]!=null){%>
												<td><%=obj[1].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>2 && obj[2]!=null){
												String amt	=	df.format(obj[2]).toString();%>
												<td><%=amt%></td>
										<%	}else{%>
												<td></td>
										<% 	}
									}%>
							</tr>
					  <%} %>
		            </tbody>
		        </table>
				<table id="UserWiseDailyCollections" style="display:none" class="display" width="100%">
		            <thead><tr><th style="width:2px;display:none;"></th><th>S.No</th> <th>User Name</th><th>Description</th><th>Cash</th><th>Credit/Debit Card  (Rs.)</th><th>Cheque     (Rs.)</th><th>Neft       (Rs.)</th><th>UPI Payment  (Rs.)</th>
					<th>Online (Rs.)</th><th>Total      (Rs.)</th>	</tr></thead>
		            <tbody>
					<%if(paymentCategory!=null && paymentCategory.equals("UserWiseDailyCollections") && userwiseSummeryRpt!=null && userwiseSummeryRpt.size()>0){ 
							Iterator  it = userwiseSummeryRpt.iterator();
							int m = 0;		
							String generatedBy	=	"";
							boolean totalFlag = false;
							boolean ZeroFlag = false; 
							int size1	=	userwiseSummeryRpt.size();
							for (int i = 0; i < size1; i++){
								Object[] obj	=	(Object[])userwiseSummeryRpt.get(i);
								if(Double.parseDouble(obj[2].toString())!=0 || Double.parseDouble(obj[3].toString())!=0 || Double.parseDouble(obj[4].toString())!=0 || Double.parseDouble(obj[5].toString())!=0 || Double.parseDouble(obj[6].toString())!=0 || Double.parseDouble(obj[7].toString())!=0 || Double.parseDouble(obj[8].toString())!=0 ) 
								{%>
								<tr><td style="display:none;"></td>
									<%if(obj[0] != null && !obj[0].toString().equalsIgnoreCase(" ")){
									%><td><%=m+1%></td>
									  <td align="right"><%=obj[0]%></td>
									<%  m++;
									}else{ %><td></td><td></td>									
									<%} %>
									<% if(obj[1]!=null && "TOTAL".equals(obj[1].toString())){
									    totalFlag = true;  %>
									<td align="right" style="font-weight:bold;"><%=obj[1].toString()%></td>
									<%}else{%>
									<td align="right"><%=obj[1].toString()%></td>
									<%} if(totalFlag){ totalFlag = false;%>
									<td align="right" style="font-weight:bold;"><%=df.format(Double.parseDouble(obj[2].toString()))%></td><td align="right" style="font-weight:bold;"><%=df.format(Double.parseDouble(obj[3].toString()))%></td><td align="right" style="font-weight:bold;"><%=df.format(Double.parseDouble(obj[4].toString()))%></td><td align="right" style="font-weight:bold;"><%=df.format(Double.parseDouble(obj[5].toString()))%></td>
									<td align="right" style="font-weight:bold;"><%=df.format(Double.parseDouble(obj[6].toString()))%></td>
									<!--<td align="right" style="font-weight:bold;"><%=df.format(Double.parseDouble(obj[7].toString()))%></td>-->
									<!--<td align="right" style="font-weight:bold;"><%=df.format(Double.parseDouble(obj[8].toString()))%></td>-->
									<td align="right" style="font-weight:bold;"><%=df.format(Double.parseDouble(obj[8].toString()))%></td>
									<td align="right" style="font-weight:bold;"><%=obj[9].toString()%></td>
									<%}else{%>									
									<td align="right"><%=df.format(Double.parseDouble(obj[2].toString()))%></td><td align="right"><%=df.format(Double.parseDouble(obj[3].toString()))%></td><td align="right"><%=df.format(Double.parseDouble(obj[4].toString()))%></td><td align="right"><%=df.format(Double.parseDouble(obj[5].toString()))%></td>
									<td align="right"><%=df.format(Double.parseDouble(obj[6].toString()))%></td>
									<!--<td align="right"><%=df.format(Double.parseDouble(obj[7].toString()))%></td>-->
									<!--<td align="right"><%=df.format(Double.parseDouble(obj[8].toString()))%></td>-->
									<td align="right"><%=df.format(Double.parseDouble(obj[8].toString()))%></td>
									<td align="right"><%=obj[9].toString()%></td>
									<% }%>
								</tr>
						<%	  }
							}userwiseSummeryRpt.clear();
						  }%>
		          	<%if(paymentCategory.equals("UserWiseDailyCollections")){%>
		        <tfoot><b>The utilized deposit amount is not included in the total collection and net collections</b><tr><td></td><td></td><td align="right"><b>Grand Total</b></td><td align="right" id="sumOfTotalCollections"  style="font-weight:bold;"></td><td align="right" id="sumOfCashs"  style="font-weight:bold;"></td><td align="right" id="sumOfCredits"  style="font-weight:bold;" ></td><td align="right" id="sumOfDebits"  style="font-weight:bold;" ></td><td align="right" id="sumOfRefunds"  style="font-weight:bold;"></td><td  align="right" id="sumOfNetCollections"  style="font-weight:bold;" ></td><td  align="right" id="sumOfAllValues"  style="font-weight:bold;" ></td></tr>
				</tfoot></tbody></table>
					<%}%>
				<table id="UserWiseDailyCollectionReport" style="display:none" class="display">

	            <thead><tr><th>S.No</th> <th>Cashier Name</th><th>No Of Receipts</th><th>Total Collection (Rs.)</th><th>Cash        (Rs.)</th> <th>CC          (Rs.)</th><th>DC          (Rs.)</th><th>Cheque      (Rs.)</th><th>NEFT/Online (Rs.)</th><th>Deposit     (Rs.)</th><th>Cash Refunds (Rs.)</th><th>Cheque Refunds (Rs.)</th><th>UPI Payment (Rs.)</th><th>Online Refunds (Rs.)</th><th>Net Collections (Rs.)</th>
			
				</tr> </thead>
		            <tbody>
					<%	Double	sumOfTotalCollections	=	0.00;Double	sumOfCashs				=	0.00;
						Double 	sumOfCredits			=	0.00;Double 	sumOfDebits				=	0.00;
						Double 	sumOfRefunds			=	0.00;Double 	sumOfchequeRefunds			=	0.00;
						Double 	sumOfonlineRefunds			=	0.00;Double 	sumOfNetCollections1		=	0.00;
						Double 	sumOfNetCollections11		=	0.00;Double 	sumOfNetCollections		=	0.00;
						
						if(paymentCategory!=null && paymentCategory.equals("UserWiseDailyCollectionReport") && list!=null && list.size()>0){
							for (int i = 0; i < size; i++) {
								UserwiseReportVO vo	=	(UserwiseReportVO)list.get(i);%>								
								<tr><td><%=i+1%></td><td><%=vo.getUserName()%></td><td align="right"><%=vo.getCountInvoice()%></td><td align="right"><%=df.format(vo.getTotalCollection())%></td><td align="right"><%=df.format(vo.getCash())%></td><td align="right"><%=df.format(vo.getCreditCard())%></td><td align="right"><%=df.format(vo.getDebitCard())%></td><td align="right"><%=df.format(vo.getCheque())%></td><td align="right"><%=df.format(vo.getNeft())%></td><td align="right"><%=df.format(vo.getDeposit())%></td><td align="right"><%=df.format(vo.getCashRefund())%></td><td align="right"><%=df.format(vo.getChequeRefund())%></td><td align="right"><%=df.format(vo.getOnlineRefund())%></td>
									<td align="right"><%=df.format(vo.getNetCollection())%></td><td align="right"><%=df.format(vo.getQRCODE())%></td></tr>
						<%	}
						  }%>
		          		<tfoot><tr><td></td><td></td><td align="left"><b>Total</b></td><td align="right" id="sumOfTotalCollections" style="font-weight:bold;"></td>
								<td align="right" id="sumOfCashs" style="font-weight:bold;"></td><td align="right" id="sumOfCheques" style="font-weight:bold;"></td><td align="right" id="sumOfCredits" style="font-weight:bold;"></td><td align="right" id="sumOfDebits" style="font-weight:bold;"></td><td align="right" id="sumOfNEFT" style="font-weight:bold;"></td><td align="right" id="sumOfDeposit" style="font-weight:bold;"></td><td align="right" id="sumOfRefunds" style="font-weight:bold;"></td><td align="right" id="sumOfchequeRefunds" style="font-weight:bold;"></td><td align="right" id="sumOfonlineRefunds" style="font-weight:bold;"></td>
								<td align="right" id="sumOfNetCollections1" style="font-weight:bold;"></td><td align="right" id="sumOfNetCollections11" style="font-weight:bold;"></td></tr></tfoot></tbody> </table>
				<table id="DoctorsWiseDailyRevenue" style="display:none" class="display">
		            <thead><tr><th>S.No</th><th>PatientID</th><th>Patient Name</th><th>Doctor Name</th><th>DoctorId No</th><th>Specialty</th><th>Specialty Code</th><th>Bill No</th><th>Bill Date</th><th>Bill Amount (Rs.)</th><th>Discount (Rs.)</th><th>Cancelled Amounts (Rs.)</th><th>Net Amount (Rs.)</th><th>Discount Authorized By</th><th>Remarks</th></tr></thead>
		            <tbody>
		          	<%		Double billAmountTotal	=	0.00;Double discoutTotal		=	0.00;
							Double cancelledAmoutTotal=	0.00;Double netAmountTotal	=	0.00;  
							if(!paymentCategory.equals("") && paymentCategory.equals("DoctorsWiseDailyRevenue") && list!=null && list.size()>0){
							for (int i = 0; i < size; i++){
							    DoctorWiseDailyRevenueReportVO obj			=	(DoctorWiseDailyRevenueReportVO)list.get(i);
								Double netAmount		=	0.00;Double netBill			=	0.00;
								Double discountAmount	=	0.00;Double refundAmount		=	0.00;%>
								  <tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getPatientId()!=null){%>
											<td><%=obj.getPatientId()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getPatientName()!=null){%>
											<td><%=obj.getPatientName()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getDoctorName()!=null){%>
											<td><%=obj.getDoctorName()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getDoctorId()!=null){%>
											<td><%=obj.getDoctorId()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getSpeciality()!=null){%>
											<td><%=obj.getSpeciality()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getSpltyCode()!=null){%>
											<td><%=obj.getSpltyCode()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getInvoiceNo()!=null){%>
											<td><%=obj.getInvoiceNo()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getInvoiceDate1()!=null){%>
											<td><%=sdf1.format(obj.getInvoiceDate1())%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getGrossBillAmt()!=0){
											netBill			=	obj.getGrossBillAmt();
											billAmountTotal	=	billAmountTotal+netBill;%>
											<td align="right"><%=df.format(obj.getGrossBillAmt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj!=null && obj.getDiscount()!=0){
											discountAmount	=	obj.getDiscount();
											discoutTotal	=	discoutTotal+discountAmount;%>
											<td align="right"><%=df.format(obj.getDiscount())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj!=null && obj.getCancelledAmt()!=0){
											refundAmount	=	obj.getCancelledAmt();
											cancelledAmoutTotal	=	cancelledAmoutTotal+refundAmount;%>
											<td align="right"><%=df.format(obj.getCancelledAmt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj!=null && obj.getNetAmt()!=0){%>
											<td align="right"><%=df.format(obj.getNetAmt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj!=null && obj.getDiscntAuthBy()!=null){%>
											<td><%=obj.getDiscntAuthBy()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getRemarks()!=null){%>
											<td><%=obj.getRemarks()%></td>
									<%	}else{%>
											<td></td>
									<%	}netAmountTotal	=	netAmountTotal+(netBill-discountAmount-refundAmount);%>	
								</tr>
					<% 		}%>
					<%  } %>
					<tfoot>
						<tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td><b>Total</b></td><td id="billAmountTotal" align="right" style="font-weight:bold;"></td><td id="discoutTotal" align="right" style="font-weight:bold;"></td><td id="cancelledAmoutTotal" align="right" style="font-weight:bold;"></b></td><td id="netAmountTotal" align="right" style="font-weight:bold;"></td><td></td><td></td></tr></tfoot> </tbody></table>
				<table id="RegistrationOverDue" style="display:none" class="display">
		            <thead> <tr><th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Age</th><th>Mobile No</th><th>Email Address</th><th>Registratin Date</th></tr>
		            </thead>
		            <tbody>
		          		<% if(!paymentCategory.equals("") && paymentCategory.equals("RegistrationOverDue") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									String patAge=	"";
									Object[] obj	=	(Object[])list.get(i);	%>
										<tr>
											<%	if(obj!=null){%>
													<td align="center"><%=i+1%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>0 && obj[0]!=null){%>
													<td><%=obj[0].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}
												String patientName	=	"";
												if(obj.length>1 && obj[1]!=null){
													patientName = (String) obj[1];
												}if(obj.length>2 && obj[2]!=null){
													patientName	=	patientName + " "+ (String)obj[2];
												}%>
												<td><%=patientName%></td>
											<%	if(obj.length>3 && obj[3]!=null){
													patAge =util.convertDatetoAge(sdf.format(obj[3]));%>
													<td><%=patAge%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>4 && obj[4]!=null){%>
													<td><%=obj[4].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>5 && obj[5]!=null){%>
													<td><%=obj[5].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>6 && obj[6]!=null){%>
													<td><%=sdf1.format(obj[6])%></td>
											<%	}else{%>
													<td></td>
											<%	}%>
										</tr>
						<% 		}%>
						  <%} %>
		            </tbody>
		        </table>
				<table id="doctorWiseSummerRevenue" style="display:none" class="display">
		            <thead><tr><th>S.No</th><th>Doctor Name</th><th>Dr ID No</th><th>Specialty</th><th>Specialty Code</th><th>No Of Bills</th><th>Gross Bill (Rs.)</th><th>Paid Bill (Rs.)</th><th>Outstanding</th></tr></thead> <tbody>
		          <%if(!paymentCategory.equals("") && paymentCategory.equals("DoctorWiseSummerRevenue") && list!=null && list.size()>0){
							for (int i = 0; i <size; i++){
								DoctorWiseDailyRevenueVO obj			=	(DoctorWiseDailyRevenueVO)list.get(i);
								Double netAmount		=	0.00;Double netBill			=	0.00;
								Double discountAmount	=	0.00;Double authAmt			=	0.00;
								Double refundAmount		=	0.00;%>
								  <tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getDoctorName()!=null){%>
											<td><%=obj.getDoctorName()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getDoctorId()!=null){%>
											<td><%=obj.getDoctorId()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getSpeciality()!=null){%>
											<td><%=obj.getSpeciality()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getSpecialityCode()!=null){%>
											<td><%=obj.getSpecialityCode()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getReceiptCount()!=null){%>
											<td align="right"><%=obj.getReceiptCount()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getBillAmnt()!=null){
											netBill			=	obj.getBillAmnt();%>
											<td align="right"><%=df.format(netBill)%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj!=null && obj.getAuthAmt()!=null){
											authAmt	=	obj.getAuthAmt();
										}netAmount	=	netBill-authAmt;
										if(obj!=null && obj.getBillAmnt()!=null){%>
											<td align="right"><%=df.format(netAmount)%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj!=null && obj.getAuthAmt()!=null){%>
											<td align="right"><%=df.format(obj.getAuthAmt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}%>
								 </tr>
					<% 		}%>
		            </tbody>
					<tfoot><tr><td></td><td></td><td></td><td></td><td  align="right"><b>Total</b></td><td id="totalNoOfBills" align="right" style="font-weight:bold;"></td><td id="totalGrossBill" align="right" style="font-weight:bold;"></td><td id="totalPaid" align="right" style="font-weight:bold;"></td><td id="totalOutStanding" align="right" style="font-weight:bold;"></td></tr></tfoot>
					 <%} %> </table>
				<table id="AllDoctorsWiseDailyRevenueForOpd" style="display:none" class="display">
		            <thead> <tr><th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Encounter ID</th><th>Doctor Name</th><th>Specialty</th><th>Bill No</th><th>Bill Amount (Rs.)</th><th>Discount (Rs.)</th><th>Cancellation (Rs.)</th><th>Net Amount (Rs.)</th><th>User Name</th></tr></thead>
		            <tbody>
		          		<% Double totalBillAmount	=	0.00;Double totalDisAmount	=	0.00;
						   Double totalRefundAmount	=	0.00;Double totalNetAmount	=	0.00;
						   String globDocName		=	"";		 Double docTot			=	0.00;
							if(!paymentCategory.equals("") && paymentCategory.equals("AllDoctorsWiseDailyRevenueForOpd") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Double netAmount	=	0.00;Double billAmount	=	0.00;
									Double disAmount	=	0.00;Double refundAmount	=	0.00;
									Object[] obj		=	(Object[])list.get(i);
									String docName		=	"";
									if(obj.length>5 && obj[5]!=null){
										docName = (String) obj[5];
									}
									if(obj.length>6 && obj[6]!=null){
										docName	=	docName + " "+ (String)obj[6];
									}%>
										<tr>
											<%	if(obj!=null){%>
													<td align="center"><%=i+1%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>0 && obj[0]!=null){%>
													<td><%=obj[0].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}String patientName	=	"";
												if(obj.length>2 && obj[2]!=null){
													patientName = (String) obj[2];
												}if(obj.length>3 && obj[3]!=null){
													patientName	=	patientName + " "+ (String)obj[3];
												}%>
												<td><%=patientName%></td>
											<%  if(obj.length>1 && obj[1]!=null){%>
													<td><%=obj[1].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}
												globDocName	=	docName; %>
												<td><%=docName%></td>
											<%	if(obj.length>11 && obj[11]!=null){%>
													<td><%=obj[11].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>7 && obj[7]!=null){%>
													<td><%=obj[7].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>8 && obj[8]!=null){
												billAmount		=	Double.parseDouble(obj[8].toString());
												totalBillAmount	=	totalBillAmount+billAmount;
												String Bamt = df.format(obj[8]).toString();
												%>
													<td align="right"><%=Bamt%></td>
											<%	}else{%>
													<td align="right">0.00</td>
											<%	}if(obj.length>9 && obj[9]!=null){
												disAmount		=	Double.parseDouble(obj[9].toString());
												totalDisAmount	=	totalDisAmount+disAmount;
												String dis = df.format(obj[9]).toString();%>
													<td align="right"><%=dis%></td>
											<%	}else{%>
													<td align="right">0.00</td>
											<%	}if(obj.length>10 && obj[10]!=null){
												refundAmount		=	Double.parseDouble(obj[10].toString());
												totalRefundAmount	=	totalRefundAmount+refundAmount;
												String cancel = df.format(obj[10]).toString();%>
													<td align="right"><%=cancel%></td>
											<%	}else{%>
													<td align="right">0.00</td>
											<%	}netAmount		=	billAmount-disAmount-refundAmount;
												totalNetAmount	=	totalNetAmount+netAmount;%>
											<td align="right"><%=df.format(netAmount)%></td>
											<%	if(obj.length>12 && obj[12]!=null){%>
													<td><%=obj[12].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}%>		
										</tr>
							  <%}%>
										<tfoot>
											<tr>
												<td></td><td></td><td></td><td></td><td></td><td></td><td align="right"><b>GrandTotal</b></td><td align="right" id="grandtotalBillAmount" style="font-weight:bold;"></td><td align="right" id="grandtotalDisAmount" style="font-weight:bold;"></td><td align="right" id="grandtotalRefundAmount" style="font-weight:bold;"></td><td align="right" id="grandtotalNetAmount" style="font-weight:bold;"></td><td></td>
											</tr></tfoot>
					      <%} %>
				</tbody>
			</table>
			<table id="AllDoctorsWiseDailyRevenueForIpd" style="display:none" class="display">
		        <thead> <tr><th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Encounter ID</th><th>Doctor Name</th><th>Specialty</th><th>Bill No</th><th>Bill Amount (Rs.)</th><th>Discount (Rs.)</th><th>Net Amount (Rs.)</th><th>User Name</th></tr></thead>
		        <tbody>
					<% Double totalBillAmount1			=	0.00;Double totalDisAmount1			=	0.00;
						Double totalRefundAmount1		=	0.00;Double totalNetAmount1			=	0.00;
						String globDocName1				=	"";		Double docTot1					=	0.0;
						if(!paymentCategory.equals("") && paymentCategory.equals("AllDoctorsWiseDailyRevenueForIpd") && list!=null && list.size()>0){ 
							for (int i = 0; i < size; i++){
								Double netAmount1	=	0.00;Double billAmount1	=	0.00;
								Double disAmount1	=	0.00;
								BedOccupiedDaysVO obj		=	(BedOccupiedDaysVO)list.get(i);
								netAmount1=obj.getFinalAmount()-obj.getDiscount();%>
									<tr>
										<td align="center"><%=i+1%></td><td><%=obj.getPatientId()%></td><td><%=obj.getPatientName()%></td><td><%=obj.getEpisodeId()%></td><td><%=obj.getDoctorName()%></td><td><%=obj.getSpeciality()%></td><td><%=obj.getFinalBillNo()%></td><td align="right"><%=df.format(obj.getFinalAmount())%></td><td align="right"><%=df.format(obj.getDiscount())%></td><td align="right"><%=df.format(netAmount1)%></td><td><%=obj.getUserName()%></td>
									</tr>
						<%	}%>
								<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td>
										<td align="right"><b>GrandTotal</b></td><td align="right" id="grandtotalBillAmount1" style="font-weight:bold;"></td><td align="right" id="grandtotalDisAmount1" style="font-weight:bold;"></td><td align="right" id="grandtotalNetAmount1" style="font-weight:bold;"></td><td></td>
									</tr></tfoot><%} %></tbody></table>
			<table id="AllDoctorsWiseDailyForOpdCorporate" style="display:none" class="display">
		            <thead> <tr><th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Encounter ID</th><th>Doctor Name</th><th>Specialty</th><th>Bill No</th><th>Bill Amount (Rs.)</th><th>Discount (Rs.)</th><th>Cancellation (Rs.)</th><th>Net Amount (Rs.)</th><th>User Name</th></tr></thead>
		            <tbody>
		          		<% Double totalBillAmount2	=	0.00; Double totalDisAmount2	=	0.00;
						   Double totalRefundAmount2=	0.00;  Double totalNetAmount2	=	0.00;
						   String globDocName2		=	"";		 Double docTot2			=	0.00;
							if(!paymentCategory.equals("") && paymentCategory.equals("AllDoctorsWiseDailyForOpdCorporate") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Double netAmount2	=	0.00;	Double billAmount2	=	0.00;
									Double disAmount2	=	0.00;Double refundAmount2=	0.00;
									Object[] obj		=	(Object[])list.get(i);
									String docName2		=	"";
									if(obj.length>5 && obj[5]!=null){
										docName2 =  obj[5].toString();
									}if(obj.length>6 && obj[6]!=null){
										docName2	=	docName2 + " "+ obj[6].toString();
									}%>
										<tr>
											<%	if(obj!=null){%>
													<td align="center"><%=i+1%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>0 && obj[0]!=null){%>
													<td><%=obj[0].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}
												String patientName2	=	"";
												if(obj.length>3 && obj[3]!=null){
													patientName2 =  obj[3].toString();
												}if(obj.length>4 && obj[4]!=null){
													patientName2	=	patientName2 + " "+ obj[4].toString();
												}%>
												<td><%=patientName2%></td>
											<%	if(obj.length>1 && obj[1]!=null){%>
													<td><%=obj[1].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}globDocName2	=	docName2; %>
												<td><%=docName2%></td>
											<%	if(obj.length>7 && obj[7]!=null){%>
													<td><%=obj[7].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>8 && obj[8]!=null){%>
													<td><%=obj[8].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>10 && obj[10]!=null){
													billAmount2		=	Double.parseDouble(obj[10].toString());
													totalBillAmount2=	totalBillAmount2+billAmount2;
													String bAmt	=	df.format(obj[10]).toString();%>
													<td align="right"><%=bAmt%></td>
											<%	}else{%>
													<td align="right">0.00</td>
											<%	}if(obj.length>11 && obj[11]!=null){
												disAmount2		=	Double.parseDouble(obj[11].toString());
												totalDisAmount2	=	totalDisAmount2+disAmount2;
												String dis	=	df.format(obj[11]).toString();%>
													<td align="right"><%=dis%></td>
											<%	}else{%>
													<td align="right">0.00</td>
											<%	}if(obj.length>12 && obj[12]!=null){
												refundAmount2		=	Double.parseDouble(obj[12].toString());
												totalRefundAmount2	=	totalRefundAmount2+refundAmount2;
												String canc	=	df.format(obj[12]).toString();%>
													<td align="right"><%=canc%></td>
											<%	}else{%>
													<td align="right">0.00</td>
											<%	}netAmount2		=	billAmount2-disAmount2-refundAmount2;
												totalNetAmount2	=	totalNetAmount2+netAmount2;%>
											<td align="right"><%=df.format(netAmount2)%></td>
											<%	if(obj.length>9 && obj[9]!=null){%>
													<td><%=obj[9].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}%>
										</tr>
							  <%}%>
										<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td align="right"><b>GrandTotal</b></td>
												<td align="right" id="opdCorpBillAmt" style="font-weight:bold;"></td><td align="right" id="opdCorpDisAmt" style="font-weight:bold;"></td><td align="right" id="opdCorpRefAmt" style="font-weight:bold;"></td><td align="right" id="opdCorpNetAmt" style="font-weight:bold;"></td><td></td></tr></tfoot> <%}%></tbody></table>
			<table id="AllDoctorsWiseDailyRevenueForOutStanding" style="display:none" class="display">
				<thead><tr><th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Encounter ID</th><th>Doctor Name</th><th>Specialty</th><th>Outstanding Amount (Rs.)</th><th>Authorized By</th></tr></thead><tbody>
					<%Double totOutStdAmount	=	0.00;
						if(!paymentCategory.equals("") && paymentCategory.equals("AllDoctorsWiseDailyRevenueForOpdOutStanding") && list!=null && list.size()>0){ 
							for (int i = 0; i < size; i++){
								Double	outStdAmount	=	0.00;
								Object[] obj	=	(Object[])list.get(i);	%>
									<tr>
										<%	if(obj!=null){%>
												<td align="center"><%=i+1%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>0 && obj[0]!=null){%>
												<td><%=obj[0].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}String patientName	=	"";
											if(obj.length>2 && obj[2]!=null){
												patientName =  obj[2].toString();
											}if(obj.length>3 && obj[3]!=null){
												patientName	=	patientName + " "+ obj[3].toString();
											}%>
											<td><%=patientName%></td>
										<%	if(obj.length>1 && obj[1]!=null){%>
												<td><%=obj[1].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}String docName	=	"";
											if(obj.length>4 && obj[4]!=null){
												docName =  obj[4].toString();
											}if(obj.length>5 && obj[5]!=null){
												docName	=	docName + " "+ obj[5].toString();
											}%>
											<td><%=docName%></td>
										<%	if(obj.length>6 && obj[6]!=null){%>
												<td><%=obj[6].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.length>7 && obj[7]!=null){
												outStdAmount	=	Double.parseDouble(obj[7].toString());
												totOutStdAmount	=	totOutStdAmount+outStdAmount;%>
												<td align="right"><%=df.format(outStdAmount)%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}if(obj.length>8 && obj[8]!=null){%>
												<td><%=obj[8].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}%>
									</tr>
					<% 		}%>
					  <%} %>
						<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td><b>Total<b></td><td id ="totOutStdAmount" align="right" style="font-weight:bold;"></td><td></td></tr></tfoot></tbody></table>
			<table id="DoctorsWiseDailyReport" style="display:none" class="display">
				<thead><tr><th>S.No</th><th>PatientID</th><th>Patient name</th><th>Doctor name</th><th>Doctor ID</th><th>Specialty</th><th>Specialty code</th><th>Bill no</th><th>Bill date</th><th>Payment Mode</th><th>Bill amount (Rs.)</th><th>Discount (Rs.)</th><th>Cancelled amounts (Rs.)</th><th>Net amount (Rs.)</th><th>Discount authorized by</th><th>Remarks</th></tr></thead>
				<tbody>
				<%if(!paymentCategory.equals("") && paymentCategory.equals("DoctorsWiseDailyReport") && list!=null && list.size()>0){
				for (int i = 0; i < size; i++){
						Object[] obj	=	(Object[])list.get(i);
						Double netAmount	=	0.00;Double netBill		=	0.00;
						Double discountAmount=	0.00;Double refundAmount	=	0.00;%>
						  <tr>
							<%	if(obj!=null){%>
									<td align="center"><%=i+1%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>5 && obj[5]!=null){%>
									<td><%=obj[5].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}String patientName	=	"";
								if(obj.length>6 && obj[6]!=null){
									patientName = (String) obj[6];
								}if(obj.length>7 && obj[7]!=null){
									patientName	=	patientName + " "+ (String)obj[7];
								}%>
								<td><%=patientName%></td>
							<%	String docterName	=	"";
								if(obj.length>0 && obj[0]!=null){
									docterName = (String) obj[0];
								}if(obj.length>1 && obj[1]!=null){
									docterName	=	docterName + " "+ (String)obj[1];
								}%>
								<td><%=docterName%></td>
							 <% if(obj.length>2 && obj[2]!=null){%>
									<td><%=obj[2].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>3 && obj[3]!=null){%>
									<td><%=obj[3].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>4 && obj[4]!=null){%>
									<td><%=obj[4].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>8 && obj[8]!=null){%>
									<td><%=obj[8].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>9 && obj[9]!=null){%>
									<td><%=sdf1.format(obj[9])%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>10 && obj[10]!=null){%>
									<td><%=obj[10].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>11 && obj[11]!=null){
									netBill		=	(Double)obj[11];%>
									<td align="right"><%=obj[11].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>13 && obj[13]!=null){
									discountAmount=	Double.parseDouble(obj[13].toString());%>
									<td align="right"><%=obj[13].toString()%></td>
							<%	}else{%>
									<td align="right">0.00</td>
							<%	}if(obj.length>17 && obj[17]!=null){
									refundAmount	=	(Double)obj[17];
									String canAmount = df.format(obj[17]).toString();%>
									<td align="right"><%=canAmount%></td>
							<%	}else{%>
									<td align="right">0.00</td>
							<%	}%>
									<td align="right"><%=df.format(netBill-discountAmount-refundAmount)%></td>
							<%	if(obj.length>14 && obj[14]!=null){%>
									<td><%=obj[14].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.length>15 && obj[15]!=null){%>
									<td><%=obj[15].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}%>	
							</tr>
			<% 		}%>
					<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td><b>Total<b></td><td align="right" id="billAmountTotal45" style="font-weight:bold;"></td>
								<td align="right" id="discoutTotal45" style="font-weight:bold;"></td><td align="right" id="cancelledAmoutTotal45" style="font-weight:bold;"></td><td align="right" id="netAmountTotal45" style="font-weight:bold;"></td><td></td><td></td></tr></tfoot><%  } %></tbody></table>
				<table id="DoctorsWiseOutPatientsSum" style="display:none" class="display">
		            <thead> <tr><th>S.No</th><th>Doctor Name</th><th>Doctor Id</th><th>Speciality</th><th>Speciality code</th><th>New Patients</th><th>FollowUps Patients</th><th>Free Visist Patients</th><th>Patient Referred by </th><th>Total</th></tr></thead>
		            <tbody>
		          		<% if(!paymentCategory.equals("") && paymentCategory.equals("DoctorsWiseOutPatientsSum") && list!=null && list.size()>0){ 
							Integer totNewPatients	 =	0;Integer totFollowPatients=	0;
							Integer totFreePatients	 =	0;Integer totRefPatients	 =	0;Integer totPatients	     =	0;
							Object[] vo	=	null;
							for (int i = 0; i < size; i++){
								vo	=	(Object[])list.get(i);%>
							<tr>
							<%	if(vo!=null){%>
									<td align="center"><%=i+1%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.length>0 && vo[0]!=null){%>
									<td><%=vo[0].toString()%></td>
							<%	}else{ %>
									<td></td>
							<%	}if(vo.length>1 && vo[1]!=null){%>
									<td><%=vo[1].toString()%></td>
							<%	}else{ %>
									<td></td>
							<%	}if(vo.length>2 && vo[2]!=null){%>
									<td><%=vo[2].toString()%></td>
							<%	}else{ %>
									<td></td>
							<%	}if(vo.length>3 && vo[3]!=null){%>
									<td><%=vo[3].toString()%></td>
							<%	}else{ %>
									<td></td>
							<%	}if(vo.length>4 && vo[4]!=null){%>
									<td><%=vo[4].toString()%></td>
							<%	}else{ %>
									<td></td>							
							<%	}if(vo.length>5 && vo[5]!=null){%>
									<td><%=vo[5].toString()%></td>
							<%	}else{ %>
									<td></td>	
							<%	}if(vo.length>6 && vo[6]!=null){%>
									<td><%=vo[6].toString()%></td>
							<%	}else{ %>
									<td></td>	
							<%	}if(vo.length>7 && vo[7]!=null){%>
									<td><%=vo[7].toString()%></td>
							<%	}else{ %>
									<td></td>
							<%	}if(vo.length>8 && vo[8]!=null){%>
									<td><%=vo[8].toString()%></td>
							<%	}else{ %>
									<td></td>
							<%	}%>
							</tr>
							<% 		}%>
						<tfoot><tr><td></td><td></td><td></td><td></td>
								<td><b>Grand Total</b></td><td id="totNewPatients" style="font-weight:bold;" align="right"></td><td id="totFollowPatients" style="font-weight:bold;" align="right"></td><td id="totFreePatients" style="font-weight:bold;" align="right"></td><td id="totRefPatients" style="font-weight:bold;" align="right"></td><td id="totPatients" style="font-weight:bold;" align="right"></td></tr></tfoot><%} %></tbody></table>
				
				         <table id="ServiceWiseSumReport" style="display:none" class="display">
		            <thead><tr><th>S.No</th><th>Dept Name</th><th>Dept Code</th><th>Sub Dept Name</th><th>Sub Dept Code</th><th>Service Code</th><th>Service Name</th><th>Quantity</th><th>Final Bill Amount (Rs.)</th><th>Discount (Rs.)</th><th>Cancelled (Rs.)</th><th>Net Bill Amount (Rs.)</th></tr></thead>
		            <tbody>
		          		<% if(!paymentCategory.equals("") && paymentCategory.equals("ServiceWiseSumReport") && list!=null && list.size()>0){ 
							for(int i=0;i<size;i++){
								Double totalBillAmt	=	0.00;Double totalDisAmt	=	0.00;
								Double totalCancelAmt=	0.00;Double totalNetAmt	=	0.00;
								Hashtable<String,ServiceWiseSumVO> ht	=	(Hashtable<String,ServiceWiseSumVO>)list.get(i);
								Set s	=	ht.keySet();
								Iterator iit	=	s.iterator();
								int n=0;
								Double temp=0.00;
								while(iit.hasNext()){
									Object key	=	iit.next();
									ServiceWiseSumVO serVo	=	(ServiceWiseSumVO)ht.get(key);
										n++;%>
										<tr>
									<%	if(serVo!=null){%>
											<td align="center"><%=n%></td>
									<%	}else{%>
											<td></td>
									<%	}if(serVo.getDeptName()!=null && !serVo.getDeptName().equals("")){%>
											<td><%=serVo.getDeptName()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(serVo.getDeptCode()!=null && !serVo.getDeptCode().equals("")){%>
											<td><%=serVo.getDeptCode()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(serVo.getSubDeptName()!=null && !serVo.getSubDeptName().equals("")){%>
											<td><%=serVo.getSubDeptName()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(serVo.getSubDeptCode()!=null && !serVo.getSubDeptCode().equals("")){%>
											<td><%=serVo.getSubDeptCode()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(serVo.getServiceName()!=null && !serVo.getServiceName().equals("")){%>
											<td><%=serVo.getServiceName()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(serVo.getServiceCode()!=null && !serVo.getServiceCode().equals("")){%>
											<td><%=serVo.getServiceCode()%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
											<td align="right"><%=serVo.getQuantity()%></td>
									<%	if(serVo.getFinalBillAmt()>0){%>
											<td align="right"><%=df.format(serVo.getFinalBillAmt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(serVo.getDiscount()>0){%>
											<td align="right"><%=df.format(serVo.getDiscount())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(serVo.getRefund()>0){%>
											<td align="right"><%=df.format(serVo.getRefund())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}%>
										<td align="right"><%=df.format(serVo.getFinalBillAmt()-(serVo.getDiscount()+serVo.getRefund())) %></td>
									</tr>	
									<%	
								}%>
								<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td><b>Grand Total</b></td><td id='totalBillAmt'  style="font-weight:bold;" align="left"></td><td id='totalDisAmt'  style="font-weight:bold;" align="left"></td><td id='totalCancelAmt'  style="font-weight:bold;" align="left"></td><td id='totalNetAmt'  style="font-weight:bold;" align="left"></td>	
									</tr></tfoot><%	}
							} %>
			</tbody> </table>
				<table id="InpatientsAdmittedReports" style="display:none" class="display">
		            <thead> <tr><th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Encounter Id</th><th>Doctor Name</th><th>Admission Date</th><th>Doctor Code</th><th>SPLTY Code</th><th>SPLTY Name</th><th>Nursing Station</th><th>Room Type</th><th>Payer</th><th>Paid Amount (Rs.)</th><th>Patient Contribution (Rs.)</th><th>Payer Contribution (Rs.)</th></tr></thead>
	            	<tbody>
		          		<% if(!paymentCategory.equals("") && paymentCategory.equals("InpatientsAdmittedReports") && list!=null && list.size()>0){ 
							GenericVO	vo	=	null;
							for (int i = 0; i < size; i++){
								vo	=	(GenericVO)list.get(i);	%>
							<tr>
							<%	if(vo!=null){%>
									<td align="center"><%=i+1%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getColumn8()!=null){%>
									<td><%=vo.getColumn8()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getColumn9()!=null){%>
									<td><%=vo.getColumn9()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getColumn11()!=null){%>
									<td><%=vo.getColumn11()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getColumn3()!=null){%>
									<td><%=vo.getColumn3()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getColumn1()!=null){%>
									<td><%=sdf1.format(sdf3.parse(vo.getColumn1().toString()))%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getColumn2()!=null){%>
									<td><%=vo.getColumn2()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getColumn4()!=null){%>
									<td><%=vo.getColumn4()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getColumn5()!=null){%>
									<td><%=vo.getColumn5()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getColumn6()!=null){
									int	nurLen	=	vo.getColumn6().toString().length();
									if(nurLen>7){%>
										<td><%=vo.getColumn6().toString().substring(0,7)%></td>
								<%	}else{%>
										<td><%=vo.getColumn6()%></td>
								<%	}
								}else{%>
									<td></td>
							<%	}if(vo.getColumn7()!=null){
									int	roomType	=	vo.getColumn7().toString().length();
									if(roomType>7){%>
										<td><%=vo.getColumn7().toString().substring(0,7)%></td>
								<%	}else{%>
										<td><%=vo.getColumn7()%></td>
								<%	}
								}else{%>
									<td></td>
							<%	}if(vo.getColumn12()!=null){
									int	payer	=	vo.getColumn12().toString().length();
									if(payer>7){%>
										<td><%=vo.getColumn12().toString().substring(0,7)%></td>
								<%	}else{%>
										<td><%=vo.getColumn12()%></td>
								<%	}
								}else{%>
									<td></td>
							<%	}if(vo.getColumn10()!=null){%>
									<td align="right"><%=df.format(Double.parseDouble(vo.getColumn10().toString()))%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getColumn13()!=null){%>
									<td align="right"><%=df.format(Double.parseDouble(vo.getColumn13().toString()))%></td>
							<%	}else{%>
									<td></td>
							<%	}if(vo.getColumn14()!=null){%>
									<td align="right"><%=df.format(Double.parseDouble(vo.getColumn14().toString()))%></td>
							<%	}else{%>
									<td></td>
							<%	}%>
							</tr>
					<% 		}%>
						<tfoot><tr bgcolor="#fgdrt"><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>
								<td>Grand Total</td><td id="totPaidAmount" style="font-weight:bold;" align="right"></td><td id="totPatientAmount" style="font-weight:bold;" align="right"></td><td id="totPayerAmount" style="font-weight:bold;" align="right"></td>
							</tr></tfoot><% } %></tbody></table>
				<table id="DoctorsWiseDailyRevenueSum" style="display:none" class="display">
		            <thead> <tr><th>S.No</th><th>Doctor Name</th><th>Doctor Id</th><th>Speciality</th><th>Speciality code</th><th>Bill Amount (Rs.)</th><th>Discount (Rs.)</th><th>Refund (Rs.)</th><th>Net Amount (Rs.)</th></tr></thead>
		            <tbody>
	          	<%if(!paymentCategory.equals("") && paymentCategory.equals("DoctorsWiseDailyRevenueSum") && list!=null && list.size()>0){
							for (int i = 0; i < size; i++){
								DoctorWiseDailyRevenueVO obj			=	(DoctorWiseDailyRevenueVO)list.get(i);
								Double netAmount		=	0.00;Double netBill			=	0.00;
								Double discountAmount	=	0.00;Double refundAmount		=	0.00;%>
								  <tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getDoctorName()!=null){%>
											<td><%=obj.getDoctorName()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getDoctorId()!=null){%>
											<td><%=obj.getDoctorId()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getSpeciality()!=null){%>
											<td><%=obj.getSpeciality()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getSpecialityCode()!=null){%>
											<td><%=obj.getSpecialityCode()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj!=null && obj.getBillAmnt()!=null){
											netBill			=	obj.getBillAmnt();%>
											<td align="right"><%=df.format(obj.getBillAmnt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj!=null && obj.getDiscAmnt()!=null){
											discountAmount	=	obj.getDiscAmnt();%>
											<td align="right"><%=df.format(obj.getDiscAmnt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj!=null && obj.getCancAmnt()!=null){
											refundAmount	=	obj.getCancAmnt();%>
											<td align="right"><%=df.format(obj.getCancAmnt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}%>
										<td align="right"><%=df.format(netBill-discountAmount-refundAmount)%></td>
								 </tr>
					<% 		}%>
						<tfoot><tr><td></td><td></td><td></td><td></td><td><b>Grand Total</b></td>
								<td id="totBillAmount" style="font-weight:bold;" align="right"></td><td id="totDiscountAmount" style="font-weight:bold;" align="right"></td><td id="totRefundAmount" style="font-weight:bold;" align="right"></td><td id="totNetAmount" style="font-weight:bold;" align="right"></td>
							</tr></tfoot><%} %></tbody></table>
				<table id="specialityWiseSummaryReport" style="display:none" class="display">
		            <thead>
						 <tr> <th rowspan="2">S.No</th><th rowspan="2">Speciality</th><th rowspan="2">Speciality Code</th><th colspan="5">Out-Patient  Revenue</th><th colspan="5">In-Patient  Revenue ( strictly up on finalisation of FINAL BILL & on adjustment of deposit)</th>
							<th >NET TOTAL REVENUE</th></tr>
		                <tr>
							<th>No of OP Bills raised</th><th>Bill Amount (Rs.)</th><th>Discount (Rs.)</th><th>Cancellations (Rs.)</th><th>Net (Rs.)</th><th>No of IP Bills raised</th><th>Final Bill Amount (Rs.)</th><th>Discount (Rs.)</th><th>Cancellations (Rs.)</th><th>Net (Rs.)</th><th>OP + IP</th>
						</tr>
		            </thead>
		            <tbody>
		          	<% 	if(!paymentCategory.equals("") && paymentCategory.equals("SpecialityWiseSummary") && list!=null && list.size()>0){ 
							for(int i = 0; i < size; i++){
								double opBillAmt=0.00;double opDiscAmt=0.00;
								double opCancAmt=0.00;double ipBillAmt=0.00;
								double ipDiscAmt=0.00;double ipCancAmt=0.00;
								SpecialityWiseSummaryVO obj	=	(SpecialityWiseSummaryVO)list.get(i);%>
								<tr>
									<td align="center"><%=i+1%></td>
							<%	if(obj.getServiceGroupName()!=null){%>
									<td><%=obj.getServiceGroupName()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.getServiceGroupCode()!=null){%>
									<td align="right"><%=obj.getServiceGroupCode()%></td>
							<%	}else{%>
									<td></td>
							<%	}if(obj.getOpBillCountList()!=null){%>
									<td align="right"><%=obj.getOpBillCountList().size()%></td>
							<%	}else{%>
									<td></td>
							<%	}%>
									<td align="right"><%=df.format(obj.getOpBillAmt())%></td>
									<td align="right"><%=df.format(obj.getOpDiscountAmount())%></td>
									<td align="right"><%=df.format(obj.getOpCancelledAmount())%></td>
							<%	double opNetAmt=obj.getOpBillAmt()-(obj.getOpDiscountAmount()+obj.getOpCancelledAmount());%>
									<td align="right"><%=df.format(opNetAmt)%></td>
							<%	if(obj.getIpBillCountList()!=null){%>
									<td align="right"><%=obj.getIpBillCountList().size()%></td>
							<%	}else{%>
									<td></td>
							<%	}%>
									<td align="right"><%=df.format(obj.getIpBillAmt())%></td>
									<td align="right"><%=df.format(obj.getIpDiscountAmount())%></td>
									<td align="right"><%=df.format(obj.getIpCancelledAmount())%></td>
							<%	double ipNetAmt=obj.getIpBillAmt()-(obj.getIpDiscountAmount()+obj.getIpCancelledAmount());%>
									<td align="right"><%=df.format(ipNetAmt)%></td>	
									<td align="right"><%=df.format(opNetAmt+ipNetAmt)%></td>	
								</tr>
					<% 		}%>
						<tfoot><tr><td></td><td></td><td><b>Total</b></td><td></td>
								<td id="opBillAmt" align="right" style="font-weight:bold;"></td><td id="opDiscAmt" align="right" style="font-weight:bold;"></td>	<td id="opCancAmt" align="right" style="font-weight:bold;"></td>
								<td id="opNetAmt"  align="right" style="font-weight:bold;"></td><td></td><td id="ipBillAmt" align="right" style="font-weight:bold;"></td><td id="ipDiscAmt" align="right" style="font-weight:bold;"></td><td id="ipCancAmt" align="right" style="font-weight:bold;"></td><td id="ipNetAmt"  align="right" style="font-weight:bold;"></td><td id="totalNetAmt" align="right" style="font-weight:bold;"></td></tr></tfoot>
					<%} %> </tbody></table>
				<table id="OPBillDueReportTbl" style="display:none" class="display">
		            <thead><tr>
							<th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Episode Id</th><th>Adm.Date</th><th>Doctor Name</th><th>Specialty</th><th>Bill No</Th><th>Payer Name</th><th>Final Bill Amount (Rs.)</th><th>Discount (Rs.)</th><th>Received Amt (Rs.)</th><th>Due Amount (Rs.)</th><th>Authorize By</th><th>Authorize Date</th>
						</tr></thead><tbody>
						<% 	if(!paymentCategory.equals("") && paymentCategory.equals("OPBillDueReport") && list!=null && list.size()>0){ 
							for(int i = 0; i < size; i++){
								OpBillDueVO obj	=	(OpBillDueVO)list.get(i);%>
								<tr>
										<td align="center"><%=i+1%></td>
									<%	if(obj.getPatientId()!=null){%>
											<td><%=obj.getPatientId()%></td>
									<%	}else{%>
										<td></td>
									<%	}if(obj.getPatientName()!=null){%>
											<td><%=obj.getPatientName()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.getEpisodeId()!=null){%>
											<td><%=obj.getEpisodeId()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.getDate()!=null){%>
											<td><%=sdfDate.format(obj.getDate())%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.getDoctorName()!=null){%>
											<td><%=obj.getDoctorName()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.getSplty()!=null){%>
											<td><%=obj.getSplty()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.getOpBillNo()!=null){%>
											<td><%=obj.getOpBillNo()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.getPayerName()!=null){%>
											<td><%=obj.getPayerName()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.getFinalBillAmt()!=null){%>
											<td align="right"><%=df.format(obj.getFinalBillAmt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}
										if(obj.getDiscountAmt()!=null){%>
											<td align="right"><%=df.format(obj.getDiscountAmt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj.getAmtReceived()!=null){%>
											<td align="right"><%=df.format(obj.getAmtReceived())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}
										if(obj.getDueAmt()!=null){%>
											<td align="right"><%=df.format(obj.getDueAmt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}
										if(obj.getUserName()!=null){%>
											<td><%=obj.getUserName()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.getAuthorizeTime()!=null){%>
											<td><%=sdfDate.format(obj.getAuthorizeTime())%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
								</tr>
						  <%}%>
							<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td><b>Total</b></td><td id="totalOpBillAmt"  align="right" style="font-weight:bold;"></td><td id="totalOpDisAmt" align="right" style="font-weight:bold;"></td><td id="totalOpRecvAmt" align="right" style="font-weight:bold;"></td>	<td id="totalOpDueAmt" align="right" style="font-weight:bold;"></td><td></td><td></td></tr></tfoot>	
					  <%}%>
					</tbody></table>
					<table id="OpPharBillDueReportTbl" style="display:none" class="display">
		            <thead><tr>
							<th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Episode Id</th><th>Adm.Date</th><th>Doctor Name</th><th>Specialty</th><th>Bill No</Th><th>Payer Name</th><th>Final Bill Amount (Rs.)</th><th>Discount (Rs.)</th><th>Received Amt (Rs.)</th><th>Due Amount (Rs.)</th><th>Authorize By</th><th>Authorize Date</th>
						</tr></thead>
		            <tbody>
						<% 	if(!paymentCategory.equals("") && paymentCategory.equals("OpPharBillDueReport") && list!=null && list.size()>0){ 
							for(int i = 0; i < size; i++){
								OpBillDueVO obj	=	(OpBillDueVO)list.get(i);%>
								<tr>
										<td align="center"><%=i+1%></td>
									<%	if(obj.getPatientId()!=null){%>
											<td><%=obj.getPatientId()%></td>
									<%	}else{%>
										<td></td>
									<%	}if(obj.getPatientName()!=null){%>
											<td><%=obj.getPatientName()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.getEpisodeId()!=null){%>
											<td><%=obj.getEpisodeId()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.getDate()!=null){%>
											<td><%=sdfDate.format(obj.getDate())%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.getDoctorName()!=null){%>
											<td><%=obj.getDoctorName()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.getSplty()!=null){%>
											<td><%=obj.getSplty()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.getOpBillNo()!=null){%>
											<td><%=obj.getOpBillNo()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.getPayerName()!=null){%>
											<td><%=obj.getPayerName()%></td>
									<%	}else{%>
											<td></td>
									<%	}
										if(obj.getFinalBillAmt()!=null){%>
											<td align="right"><%=df.format(obj.getFinalBillAmt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}
										if(obj.getDiscountAmt()!=null){%>
											<td align="right"><%=df.format(obj.getDiscountAmt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}if(obj.getAmtReceived()!=null){%>
											<td align="right"><%=df.format(obj.getAmtReceived())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}
										if(obj.getDueAmt()!=null){%>
											<td align="right"><%=df.format(obj.getDueAmt())%></td>
									<%	}else{%>
											<td align="right">0.00</td>
									<%	}
										if(obj.getUserName()!=null){%>
											<td><%=obj.getUserName()%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.getAuthorizeTime()!=null){%>
											<td><%=sdfDate.format(obj.getAuthorizeTime())%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
								</tr>
						  <%}%>
							<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td><b>Total</b></td><td id="totalOpBillAmt"  align="right" style="font-weight:bold;"></td><td id="totalOpDisAmt" align="right" style="font-weight:bold;"></td><td id="totalOpRecvAmt" align="right" style="font-weight:bold;"></td>	<td id="totalOpDueAmt" align="right" style="font-weight:bold;"></td><td></td><td></td></tr></tfoot>	
					  <%}%>
					</tbody></table>
				<table id="OPBillRegisterReport" style="display:none" class="display">
		            <thead> <tr>
							<th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Episode ID</th><th>DATE</th><th>Doctor Name</th><th>Speciality</th><th>OP BILL NO</th>
							<th>Final OP Bill Type</th><th>PAYER NAME</th><th>Total Bill Amount</th><th>Paid Amount (Rs.)</th><th>Discount (Rs.)</th><th>User Name</th></tr></thead>
		            <tbody>
		          		<% if(!paymentCategory.equals("") && paymentCategory.equals("OPBillRegisterReport") && list!=null && list.size()>0){ 
							for(int i=0;i<size;i++){
								Object[] pay	=	(Object[])list.get(i);%>
								<tr>
									<%	if(pay!=null){%>
											<td><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}if(pay.length>0 && pay[0]!=null){%>
												<td><%=pay[0]%></td>
									<%	}else{ %>
												<td></td>
									<%	}if(pay.length>1 && pay[1]!=null){%>
												<td><%=pay[1].toString()%></td>
										<%	}else{ %>
												<td></td>			
									<%	}if(pay.length>2 && pay[2]!=null){%>
												<td><%=pay[2]%></td>
										<%	}else{ %>
												<td></td>
									<%	}if(pay.length>3 && pay[3]!=null){%>
												<td><%=sdf1.format((Date)pay[3])%></td>
										<%	}else{ %>
												<td></td>
									<%	}if(pay.length>4 && pay[4]!=null){%>
												<td><%=pay[4].toString()%></td>
										<%	}else{ %>
												<td></td>
									<%	}if(pay.length>5 && pay[5]!=null){%>
												<td><%=pay[5].toString()%></td>
										<%	}else{ %>
												<td></td>
									<%	}if(pay.length>6 && pay[6]!=null){%>
												<td><%=pay[6].toString()%></td>
										<%	}else{ %>
												<td></td>
									<%	}if(pay.length>7 && pay[7]!=null){%>
												<td><%=pay[7].toString()%></td>
										<%	}else{ %>
												<td></td>
									<%	}if(pay.length>8 && pay[8]!=null){%>
												<td><%=pay[8].toString()%></td>
										<%	}else{ %>
												<td></td>	
									<%	}if(pay.length>9 && pay[9]!=null){%>
												<td><%=df.format(pay[9])%></td>
										<%	}else{ %>
												<td></td>
									<%	}if(pay.length>10 && pay[10]!=null){%>
												<td><%=df.format(pay[10])%></td>
										<%	}else{ %>
												<td></td>
									<%	}if(pay.length>11 && pay[11]!=null){%>
												<td><%=df.format(pay[11])%></td>
										<%	}else{ %>
												<td></td>
									<%	}if(pay.length>12 && pay[12]!=null){%>
												<td><%=pay[12].toString()%></td>
										<%	}else{ %>
												<td></td>									
									<%	}%>
									</tr>	
									<%	}%>
								<tfoot><tr><td></td><td></td><td></td><td></td>
										<td></td><td></td><td></td><td></td><td></td><td><b>Total</b></td><td id="totalOpBillAmt" align="right" style="font-weight:bold;"></td><td id="totalPaidAmount" align="right" style="font-weight:bold;"></td><td id="totalOpDisAmt" align="right" style="font-weight:bold;"></td><td></td></tr></tfoot>
						<%	
						}%>
		            </tbody> </table>
				<table id="OPBillCancellationReport" style="display:none" class="display">
		            <thead> <tr>
							<th>S.No</th><th>Patient Name</th><th>DATE</th> <th>Doctor Name</th><th>Speciality</th><th>OP BILL NO</th><th>Final OP Bill Type</th><th>PAYER NAME</th><th>Cancelled Bill Amount (Rs.)</th><th>User Name</th></tr> </thead>  <tbody>
		          		<% 	ArrayList cancelList=null;
							cancelList=(ArrayList)request.getAttribute("cancelledList");
							if(!paymentCategory.equals("") && paymentCategory.equals("OPBillRegisterReport") && cancelList!=null && cancelList.size()>0){ 
							for(int i=0;i<size;i++){
								Object[] pay	=	(Object[])cancelList.get(i);%>
								<tr>
								<%	if(pay!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(pay.length>0 && pay[0]!=null){%>
											<td><%=pay[0].toString()%></td>
									<%	}else{ %>
											<td></td>
								<%	}if(pay.length>1 && pay[1]!=null){%>
											<td><%=pay[1].toString()%></td>
									<%	}else{ %>
											<td></td>
								<%	}if(pay.length>2 && pay[2]!=null){%>
											<td><%=pay[2].toString()%></td>
									<%	}else{ %>
											<td></td>
								<%	}if(pay.length>3 && pay[3]!=null){%>
											<td><%=pay[3].toString()%></td>
									<%	}else{ %>
											<td></td>
								<%	}if(pay.length>4 && pay[4]!=null){%>
											<td><%=pay[4]%></td>
									<%	}else{ %>
											<td></td>
								<%	}if(pay.length>5 && pay[5]!=null){%>
											<td><%=pay[5].toString()%></td>
									<%	}else{ %>
											<td></td>
								<%	}if(pay.length>6 && pay[6]!=null){%>
											<td><%=pay[6].toString()%></td>
									<%	}else{ %>
											<td></td>
								<%	}if(pay.length>7 && pay[7]!=null){%>
												<td><%=df.format(pay[7])%></td>
										<%	}else{ %>
												<td></td>	
								<%	}if(pay.length>9 && pay[9]!=null){%>
												<td><%=pay[9].toString()%></td>
										<%	}else{ %>
												<td></td>	
								<%	}%>
									</tr>	
									<%	}%>
								<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td ><b>Total</b></td><td id="totalOpCanAmt" align="right" style="font-weight:bold;"></td><td></td></tr></tfoot>
						<%	
						} %></tbody></table>
				<table id="payerWiseRevenueAndOutStandingTbl" style="display:none" class="display">
		            <thead> <tr>
							<th>S.No</th> <th>Speciality</th><th>Comp. Name</th><th>Payer Name / Category wise</th><th>Number of Discharges</th><th>Final Bills Amount (Rs.)</th><th>Amount Paid by Payer (Rs.)</th><th>Payer Discount (Rs.)</th><th>Amount Paid by Patient (Rs.)</th><th>Patient Discount (Rs.)</th><th>Net Due (Rs.)</th>
						</tr></thead>
					<tbody>
						<% 	if(!paymentCategory.equals("") && paymentCategory.equals("payerWiseRevenueAndOutStanding") && list!=null && list.size()>0){ 
								for(int i = 0; i < size; i++){
									PayerWiseVO obj	=	(PayerWiseVO)list.get(i);%>
									<tr>
											<td align="center"><%=i+1%></td>
										<%	if(obj.getSpeciality()!=null){%>
												<td><%=obj.getSpeciality()%></td>
										<%	}else{%>
											<td></td>
										<%	}
											if(obj.getCompanyName()!=null){%>
												<td><%=obj.getCompanyName()%></td>
										<%	}else{%>
												<td></td>
										<%	}
											if(obj.getPayerName()!=null){%>
												<td><%=obj.getPayerName()%></td>
										<%	}else{%>
												<td></td>
										<%	}
											if(obj.getNoOfDischarges()!=null){%>
												<td align="right"><%=obj.getNoOfDischarges()%></td>
										<%	}else{%>
												<td align="right"><%=0%></td>
										<%	}
											if(obj.getFinalAmount()!=null){%>
												<td align="right"><%=df.format(obj.getFinalAmount())%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}
											if(obj.getAmtByPayer()!=null){%>
												<td align="right"><%=df.format(obj.getAmtByPayer())%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}
											if(obj.getPayerDisc()!=null){%>
												<td align="right"><%=df.format(obj.getPayerDisc())%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}
											if(obj.getAmtByPatient()!=null){%>
												<td align="right"><%=df.format(obj.getAmtByPatient())%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}
											if(obj.getPatDisc()!=null){%>
												<td align="right"><%=df.format(obj.getPatDisc())%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}
											if(obj.getNetDue()!=null){%>
												<td align="right"><%=df.format(obj.getNetDue())%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}%>
									</tr>
							  <%}%>
								<tfoot><tr><td></td><td></td><td></td><td ><b>Total</b></td><td id="noOfDischarges" align="right" style="font-weight:bold;"></td><td id="finalBillAmt" align="right" style="font-weight:bold;"></td><td id="payerAmt" align="right" style="font-weight:bold;"></td><td id="payerDisc" align="right" style="font-weight:bold;"></td><td id="patientAmt" align="right" style="font-weight:bold;"></td><td id="patientDisc" align="right" style="font-weight:bold;"></td><td id="netDueAmt" align="right" style="font-weight:bold;"></td></tr></tfoot>
					<%		}%></tbody>  </table><table id="CorpWiseDischargeRevenueReportTbl" style="display:none" class="display">
				<thead><tr><th>S.No</th><th>Payer Id</th><th>Payer Name</th><th>No Of Bills/Discharges</th><th>Bill Amount (Rs.)</th><th>Discount (Rs.)</th><th>Net Amount (Rs.)</th></tr></thead><tbody>
				<%		
				if(!paymentCategory.equals("") && paymentCategory.equals("CorpWiseDischargeRevenueReport") && list!=null && list.size()>0){
					for (int i = 0; i < size; i++){
						Object[] obj	=	(Object[])list.get(i);
						Double billAmt		=	0.00;Double discountAmount=	0.00;Double netAmount	=	0.00;
						%>
						  <tr>
							<%	if(obj!=null){%>
									<td align="center"><%=i+1%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(obj.length>0 && obj[0]!=null){%>
									<td><%=obj[0].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(obj.length>1 && obj[1]!=null){%>
									<td><%=obj[1].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(obj.length>2 && obj[2]!=null){%>
									<td align="right"><%=obj[2].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(obj.length>3 && obj[3]!=null){
									billAmt	=	Double.parseDouble(obj[3].toString());
								%>
									<td align="right"><%=df.format(billAmt)%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(obj.length>4 && obj[4]!=null){
									discountAmount	=	Double.parseDouble(obj[4].toString());
								}
								if(obj.length>5 && obj[5]!=null){
									discountAmount	=	discountAmount+Double.parseDouble(obj[5].toString());
								}
								if(obj.length>6 && obj[6]!=null){
									discountAmount	=	discountAmount+Double.parseDouble(obj[6].toString());
								}%>
								<td align="right"><%=df.format(discountAmount)%></td>
								<td align="right"><%=df.format(billAmt-discountAmount)%></td>
						</tr>
			<% 		}%>
						<tfoot><tr><td></td><td></td><td><b>Total<b></td><td align="right" id="totalCorpReceiptsId" style="font-weight:bold;"></td><td align="right" id="totalCorpBillAmtId" style="font-weight:bold;"></td><td align="right" id="totalCorpDisAmtId" style="font-weight:bold;"></td><td align="right" id="totalCorpNetAmtId" style="font-weight:bold;"></td>
							</tr></tfoot>
				<%  } %>
				</tbody></table>
			<table id="PayerWiseRevenueTbl" style="display:none" class="display">
				<thead><tr><th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Encounter Id</th><th>Payer Name</th><th>Doctor Name</th><th>Specialty</th><th>Final Bill Type</th><th>Final Bill No</th><th>Bill Date</th><th>Final Bill Amount (Rs.)</th><th>Discount Amount (Rs.)</th>
					</tr></thead><tbody>
				<%		
				if(!paymentCategory.equals("") && paymentCategory.equals("PayerWiseRevenue") && list!=null && list.size()>0){
					for (int i = 0; i < size; i++){
						Object[] obj	=	(Object[])list.get(i);Double billAmt		=	0.00;
						Double discountAmount=	0.00;Double netAmount	=	0.00;
						%>
						  <tr>
							<%	if(obj!=null){%>
									<td align="center"><%=i+1%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(obj.length>0 && obj[0]!=null){%>
									<td><%=obj[0].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								String patName	=	"";
								if(obj.length>3 && obj[3]!=null){
									patName	=	obj[3].toString();
									if(obj.length>4 && obj[4]!=null){
										patName	=	patName+" "+obj[4].toString();
									}
								}%>
									<td><%=patName%></td>
							<%	if(obj.length>1 && obj[1]!=null){%>
									<td><%=obj[1].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(obj.length>2 && obj[2]!=null){%>
									<td><%=obj[2].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								String docName	=	"";
								if(obj.length>5 && obj[5]!=null){
									docName	=	obj[5].toString();
									if(obj.length>6 && obj[6]!=null){
										docName	=	docName+" "+obj[6].toString();
									}
								}%>
									<td><%=docName%></td>
							<%	if(obj.length>7 && obj[7]!=null){%>
									<td><%=obj[7].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}%>
								<td>Credit</td>
							<%	if(obj.length>8 && obj[8]!=null){%>
									<td><%=obj[8].toString()%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(obj.length>9 && obj[9]!=null){%>
									<td><%=sdf1.format(obj[9])%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(obj.length>10 && obj[10]!=null){%>
									<td align="right"><%=df.format(Double.parseDouble(obj[10].toString()))%></td>
							<%	}else{%>
									<td></td>
							<%	}
								if(obj.length>11 && obj[11]!=null){
									discountAmount	=	Double.parseDouble(obj[11].toString());
								}
								if(obj.length>12 && obj[12]!=null){
									discountAmount	=	discountAmount+Double.parseDouble(obj[12].toString());
								}
								if(obj.length>13 && obj[13]!=null){
									discountAmount	=	discountAmount+Double.parseDouble(obj[13].toString());
								}%>
								<td align="right"><%=df.format(discountAmount)%></td></tr>
			<% 		}%>
						<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td><b>Total<b></td><td align="right" id="countId" style="font-weight:bold;"></td><td></td><td align="right" id="totalBillAmountId1" style="font-weight:bold;"></td><td align="right" id="totalDisAmountId1" style="font-weight:bold;"></td></tr></tfoot>
			<%  } %></tbody></table><table id="bedOccupiedDaysTbl" style="display:none" class="display">
		            <thead> <tr>
							<th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Encounter Id</th><th>DOA</th><th>Discharge Date</th><th>Doctor Name</th><th>Speciality</th><th>No.of Days Occupied</th>	<th>Final Bill Type</th><!--<th>Comp. Name</th>--><th>Payer Name</th><th>Final Bill No.</th><th>Final Bill Amount</th><th>Paid Amount (Rs.)</th><th>Discount (Rs.)</th><th>UserName</th>
						</tr> </thead>
					<tbody>
						<% 	if(!paymentCategory.equals("") && paymentCategory.equals("bedOccupiedDays") && list!=null && list.size()>0){ 
								for (int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);%>
									<tr>
										<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
										<%	}else{%>
											<td></td>
										<%	}
											if(obj.length>0 && obj[0]!=null){%>
												<td><%=obj[0].toString()%></td>
										<%	}else{%>
											<td></td>
										<%	}
											if(obj.length>1 && obj[1]!=null){%>
												<td><%=obj[1].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}
											if(obj.length>2 && obj[2]!=null){%>
												<td><%=obj[2].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}
											if(obj.length>3 && obj[3]!=null){%>
												<td><%=obj[3].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}
											if(obj.length>6 && obj[6]!=null){%>
												<td><%=obj[6].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}
											if(obj.length>4 && obj[4]!=null){%>
												<td><%=obj[4].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}
											if(obj.length>5 && obj[5]!=null){%>
												<td><%=obj[5].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}
											if(obj.length>7 && obj[7]!=null){%>
												<td align="right"><%=obj[7].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}
											if(obj.length>9 && obj[9]!=null){%>
												<td align="right"><%=obj[9].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}
											/*if(obj.getCorpName()!=null){%>
												<td align="right"><%=obj.getCorpName()%></td>
										<%	}else{%>
												<td></td>
										<%	}*/
											if(obj.length>13 && obj[13]!=null){%>
												<td align="right"><%=obj[13].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}
											if(obj.length>14 && obj[14]!=null){%>
												<td align="right"><%=obj[14].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}
											if(obj.length>10 && obj[10]!=null){%>
												<td align="right"><%=obj[10].toString()%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}
											if(obj.length>11 && obj[11]!=null){%>
												<td align="right"><%=obj[11].toString()%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}
											if(obj.length>12 && obj[12]!=null){%>
												<td align="right"><%=obj[12].toString()%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}
											if(obj.length>8 && obj[8]!=null){%>
												<td align="right"><%=obj[8].toString()%></td>
										<%	}else{%>
												<td></td>
										<%	}%>
									</tr>
							  <%}%>
								<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><!-- <td></td>--><td></td><td></td><td></td><td></td><td></td><td ><b>Total</b></td><td id="finalBillAmount" align="right" style="font-weight:bold;"></td><td id="paidAmt" align="right" style="font-weight:bold;"></td><td id="discount" align="right" style="font-weight:bold;"></td><td></td></tr></tfoot>		
					<%		}%>
					</tbody></table><table id="ipCashBillReportTbl" style="display:none" class="display"> <thead><tr>
							<th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Encounter Id</th><th>Dt Of Admission</th><th>Dt Of Discharge</th><th>Doctor Name</th><th>Speciality</th><th>Final Bill Type</th><th>Comp. Name</th><th>Final Bill No.</th><th>Final Bill Amt (Rs.)</th><th>Paid Amt (Rs.)</th><th>Discount Amt (Rs.)</th><th>Refund (Rs.)</th><th>Net Bill Amt (Rs.)</th><th>Due Amt (Rs.)</th><th>UserName</th><th>if cash bill due, authorised by</th></tr></thead>
					<tbody>
						<% 	if(!paymentCategory.equals("") && paymentCategory.equals("IPCashBillReport") && list!=null && list.size()>0){ 
								for(int i = 0; i < list.size(); i++){
									IPCashBillReportVO obj	=	(IPCashBillReportVO)list.get(i);%>
									<tr>
											<td align="center"><%=i+1%></td>
										<%	if(obj.getPatientId()!=null){%>
												<td><%=obj.getPatientId()%></td>
										<%	}else{%>
											<td></td>
										<%	}if(obj.getPatientName()!=null){%>
												<td><%=obj.getPatientName()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getEpisodeId()!=null){%>
												<td><%=obj.getEpisodeId()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getAdmissionDate()!=null){%>
												<td><%=obj.getAdmissionDate()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getDischargeDate()!=null){%>
												<td><%=obj.getDischargeDate()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getConsDocName()!=null){%>
												<td><%=obj.getConsDocName()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getDepartmentName()!=null){%>
												<td><%=obj.getDepartmentName()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getFinalBillType()!=null){%>
												<td><%=obj.getFinalBillType()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getCompName()!=null){%>
												<td align="right"><%=obj.getCompName()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getFinalBillNo()!=null){%>
												<td align="right"><%=obj.getFinalBillNo()%></td>
										<%	}else{%>
												<td></td>
										<%	}%>
												<td align="right"><%=df.format(obj.getFinalBillAmount())%></td>
												<td align="right"><%=df.format(obj.getPaidAmount())%></td>
												<td align="right"><%=df.format(obj.getDiscountAmount())%></td>
												<td align="right"><%=df.format(obj.getRefundAmount())%></td>
												<td align="right"><%=df.format(obj.getNetBillAmount())%></td>
												<td align="right"><%=df.format(obj.getDueAmount())%></td>
											
										<%	if(obj.getUserName()!=null){%>
												<td align="right"><%=obj.getUserName()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getAuthorizeUserName()!=null){%>
												<td align="right"><%=obj.getAuthorizeUserName()%></td>
										<%	}else{%>
												<td></td>
										<%	}%>
									</tr>
							  <%}%>
								<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>
										<td></td><td></td><td><b>Total</b></td><td id="ipFinalBillAmt" align="right" style="font-weight:bold;"></td>
										<td id="ipPaidBillAmt" align="right" style="font-weight:bold;"></td><td id="ipDiscBillAmt" align="right" style="font-weight:bold;"></td>
										<td id="ipRefBillAmt" align="right" style="font-weight:bold;"></td><td id="ipNetBillAmt" align="right" style="font-weight:bold;"></td>
										<td id="ipDueBillAmt" align="right" style="font-weight:bold;"></td>
										<td></td><td></td></tr></tfoot>
					<%		}%>
					</tbody></table><table id="ipCreditBillReportTbl" style="display:none" class="display">
		            <thead><tr>
							<th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Encounter Id</th><th>Dt Of Admission</th><th>Dt Of Discharge</th><th>Doctor Name</th> <th>Speciality</th><th>Final Bill Type</th><th>Comp. Name</th><th>Payer Name</th><th>Final Bill No.</th><th>Final Bill Amt (Rs.)</th><th>Paid Amt (Rs.)</th><th>Discount Amt (Rs.)</th><th>Net Amt (Rs.)</th><th>Approved Amt (Rs.)</th><th>UserName</th>
						</tr> </thead>
					<tbody>
						<% 	if(!paymentCategory.equals("") && paymentCategory.equals("IPCreditBillReport") && list!=null && list.size()>0){ 
								for(int i = 0; i < size; i++){
									IPCashBillReportVO obj	=	(IPCashBillReportVO)list.get(i);%>
									<tr>
											<td align="center"><%=i+1%></td>
										<%	if(obj.getPatientId()!=null){%>
												<td><%=obj.getPatientId()%></td>
										<%	}else{%>
											<td></td>
										<%	}if(obj.getPatientName()!=null){%>
												<td><%=obj.getPatientName()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getEpisodeId()!=null){%>
												<td><%=obj.getEpisodeId()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getAdmissionDate()!=null){%>
												<td><%=obj.getAdmissionDate()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getDischargeDate()!=null){%>
												<td><%=obj.getDischargeDate()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getConsDocName()!=null){%>
												<td><%=obj.getConsDocName()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getDepartmentName()!=null){%>
												<td><%=obj.getDepartmentName()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getFinalBillType()!=null){%>
												<td><%=obj.getFinalBillType()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getCompName()!=null){%>
												<td align="right"><%=obj.getCompName()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getPayerName()!=null){%>
												<td align="right"><%=obj.getPayerName()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(obj.getFinalBillNo()!=null){%>
												<td align="right"><%=obj.getFinalBillNo()%></td>
										<%	}else{%>
												<td></td>
										<%	}%><td align="right"><%=df.format(obj.getFinalBillAmount())%></td>
												<td align="right"><%=df.format(obj.getPaidAmount())%></td>
												<td align="right"><%=df.format(obj.getDiscountAmount())%></td>
												<td align="right"><%=df.format(obj.getNetBillAmount())%></td>
												<td align="right"></td>
										<%	if(obj.getUserName()!=null){%>
												<td align="right"><%=obj.getUserName()%></td>
										<%	}else{%>
												<td></td>
										<%	}%>
									</tr>
							  <%}%>
								<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>
										<td></td><td></td><td></td><td><b>Total</b></td><td id="ipCreditFinalBillAmt" align="right" style="font-weight:bold;"></td>
										<td id="ipCreditPaidBillAmt" align="right" style="font-weight:bold;"></td><td id="ipCreditDiscBillAmt" align="right" style="font-weight:bold;"></td>
										<td id="ipCreditNetBillAmt" align="right" style="font-weight:bold;"></td><td></td><td></td></tr></tfoot>
					<%		}%>
					</tbody></table><table id="DocAppttknButNtComeReportTbl" style="display:none" class="display">
		            <thead><tr><th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Doctor Name</th><th>Dr Code</th><th>Appointment date</th><th>Extended/cancelled</th><th>Extended/cancelled by</th><th>Remarks</th>						</tr>
		            </thead><tbody>
						<% 	if(!paymentCategory.equals("") && paymentCategory.equals("DocAppttknButNtComeReport") && list!=null && list.size()>0){ 
								for(int i = 0; i < size; i++){
									Object[] obj	=	(Object[])list.get(i);%>
										<tr>
											<%	if(obj!=null){%>
													<td align="center"><%=i+1%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>0 && obj[0]!=null){%>
													<td><%=obj[0].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}String patName	=	"";
												if(obj.length>1 && obj[1]!=null){
													patName	=	obj[1].toString();
													if(obj.length>2 && obj[2]!=null){
														patName	=	patName+" "+obj[2].toString();
													}%>
													<td><%=patName%></td>
											<%	}else{%>
													<td></td>
											<%	}String docName	=	"";
												if(obj.length>3 && obj[3]!=null){
													docName	=	obj[3].toString();
													if(obj.length>4 && obj[4]!=null){
														docName	=	docName+" "+obj[4].toString();
													}%>
													<td><%=docName%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>5 && obj[5]!=null){%>
													<td><%=obj[5].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>6 && obj[6]!=null){%>
													<td><%=sdf1.format(obj[6])%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>7 && obj[7]!=null){%>
													<td><%=obj[7].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>8 && obj[8]!=null){%>
													<td><%=obj[8].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(obj.length>9 && obj[9]!=null){%>
													<td><%=obj[9].toString()%></td>
											<%	}else{%>
													<td></td>
											<%	}%>
										</tr>	
								<%  }%>	
						<%		}%></tbody></table>
				<table id="ipdDischargePendingReportTbl" style="display:none;"  class="display">
		            <thead><tr><th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Consulting Doctor Name</th> <th>Age</th><th>Admission   date</th>							<th>NursingStation/Bed</th><th>Days</th><th>Payer</th><th>Int. Bill Amt (Rs.)</th><th>Discount (Rs.)</th><th>Payer/Corporate Pay (Rs.)</th><th>Deposit (Rs.)</th><th>Balance (Rs.)</th></tr></thead><tbody>
						<% 	if(!paymentCategory.equals("") && paymentCategory.equals("IPDischargePendingReport") && list!=null && list.size()>0){ 
								for(int i = 0; i < size; i++){
									IPDischagePendingReportVO obj	=	(IPDischagePendingReportVO)list.get(i);%>
										<tr>
											<td><%=i+1%></td>
											<td><%=obj.getPatientId()%></td>
											<td><%=obj.getPatientName()%></td>
											<td><%=obj.getDoctorName()%></td>
										<%	if(obj.getAge()!=null && !obj.getAge().equals("")){
												String age	=	obj.getAge();
												int age3=0;
												int age4=0;
												int age5=0;
												if(age.contains("Yrs")){
													String age2[]= age.split("Yrs");
													age3=Integer.parseInt(age2[0].trim());%>
														<td><%=age3+"Y"%></td>
											<% 	}else if(age.contains("Yr")){
													String age2[]= age.split("Yr");
													age3=Integer.parseInt(age2[0].trim());%>
														<td><%=age3+"Y"%></td>
											<%  }else if(age.contains("Mons")){
													String age2[]= age.split("Mons");
													age4=Integer.parseInt(age2[0].trim());%>
													<td><%=age4+"M"%></td>
													
											<%	}else if(age.contains("Mon")){
													String age2[]= age.split("Mon");
													age4=Integer.parseInt(age2[0].trim());%>
													<td><%=age4+"M"%></td>
											<%	}else if(age.contains("Days")){
													String age2[]= age.split("Days");
													age5=Integer.parseInt(age2[0].trim());%>
													<td><%=age5+"D"%></td>
											<%	}else if(age.contains("Day")){
													String age2[]= age.split("Day");
													age5=Integer.parseInt(age2[0].trim());%>
													<td><%=age5+"D"%></td>
											<%	}else{%>
													<td></td>
											<%	}
											}else{%>
											<td></td>
										<%	}%>
											<td><%=obj.getAdmitDate()%></td>
											<td><%=obj.getNursingStation()%>/<%=obj.getBedName()%></td>
											<td><%=obj.getDays()%></td>
										<%	if(obj.getPayerName()!=null && !obj.getPayerName().equals("")){
												int payerLen	=	obj.getPayerName().length();
												if(payerLen>7){%>
													<td><%=obj.getPayerName().substring(0,7)%></td>
											<%	}else{%>
													<td><%=obj.getPayerName()%></td>
											<%	}}else{%>
													<td></td>
											<%}%>
											<td align="right"><%=df.format(obj.getPatientAmount())%></td>
											<td align="right"><%=df.format(obj.getDiscountAmount())%></td>
											<td align="right"><%=df.format(obj.getPayerAmount())%></td>
											<td align="right"><%=df.format(obj.getPaidAmount())%></td>
											<td align="right"><%=df.format(obj.getBalanceAmount())%></td>
										</tr>	
								<%  }%>	
									<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>
											<td><b>Total</b></td><td id="penPatientAmt" align="right" style="font-weight:bold;"></td>
											<td id="penDiscountAmt" align="right" style="font-weight:bold;"></td>
											<td id="penPayerAmt" align="right" style="font-weight:bold;"></td>
											<td id="penPaidAmt" align="right" style="font-weight:bold;"></td>
											<td id="penBalanceAmt" align="right" style="font-weight:bold;"></td></tr></tfoot>
						<%		}%>					</tbody></table><table id="ipdDischargeReportTbl" style="display:none" class="display">
						<thead><tr>
								<th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Encounter Id</th><th>speciality</th><th>Admission Date</th><th>Discharge Date</th><th>Payer</th><th>Bill No</th><th>Total Bill Amount (Rs.)</th>
								<th>Paid Amount (Rs.)</th><th>Discount (Rs.)</th><th>Refund (Rs.)</th><th>Balance (Rs.)</th><th>Patient Contribution (Rs.)</th><th>Payer Contribution (Rs.)</th><th>User Name</th>
							</tr></thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("IPDischargeReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>15 && bean[15]!=null){%>
										<td><%=bean[15].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td><%=sdf1.format((Date)bean[3])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td><%=sdf1.format((Date)bean[4])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>7 && bean[7]!=null){%>
										<td align="right"><%=df.format(bean[7])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>8 && bean[8]!=null){%>
										<td align="right"><%=df.format(bean[8])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>9 && bean[9]!=null){%>
										<td align="right"><%=df.format(bean[9])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>10 && bean[10]!=null){%>
										<td align="right"><%=df.format(bean[10])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>11 && bean[11]!=null){%>
										<td align="right"><%=df.format(bean[11])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>12 && bean[12]!=null){%>
										<td align="right"><%=df.format(bean[12])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>13 && bean[13]!=null){%>
										<td align="right"><%=df.format(bean[13])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>14 && bean[14]!=null){%>
										<td><%=bean[14]%></td>
								<%	}else{%>
										<td></td>
							<%		}%>
								 </tr>
								 <%		} %>
							<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>	<td><b>Total</b></td>
									<td id="totalBillAmt" style="font-weight:bold;" align="right"></td><td id="totalPaidAmt" style="font-weight:bold;" align="right"></td>
									<td id="totalDisAmt" style="font-weight:bold;" align="right"></td>
									<td id="totalRefundAmt" style="font-weight:bold;" align="right"></td>
									<td id="totalBalanceAmt" style="font-weight:bold;" align="right"></td>
									<td id="patCont" style="font-weight:bold;" align="right"></td>
									<td id="payerCont" style="font-weight:bold;" align="right"></td><td></td></tr></tfoot>
						<%}%>	</tbody></table>
				<table id="doctorWiseRevenueSummaryReportTbl" style="display:none" class="display">
		            <thead> <tr>
							<th>S.No</th><th>Doctor Name</th><th>Specialty</th><th>Specialty Code</th><th>No Of Bill</th><th>Gross Bill (Rs.)</th><th>Paid Amoun (Rs.)t</th><th>Discount Amount (Rs.)</th><th>Cancelled Amount (Rs.)</th><th>Outstanding Amount (Rs.)</th>
						</tr></thead> <tbody>
		          		<%  if(paymentCategory!=null && paymentCategory.equals("DoctorWiseRevenueSummary") && list!=null && list.size()>0){
									for (int i = 0; i < size; i++){
									SalesReportVO vo	=	(SalesReportVO)list.get(i);	%>
									<tr>
										<%	if(vo!=null){%>
												<td align="center"><%=i+1%></td>
										<%	}else{%>
												<td></td>
										<%	}if(vo.getDoctorName()!=null && !vo.getDoctorName().equals("")){%>
												<td><%=vo.getDoctorName()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(vo.getSpecialityName()!=null && !vo.getSpecialityName().equals("")){%>
												<td><%=vo.getSpecialityName()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(vo.getSpecialityCode()!=null && !vo.getSpecialityCode().equals("") ){%>
												<td><%=vo.getSpecialityCode()%></td>
										<%	}else{%>
												<td></td>
										<%	}if(vo.getNoOfBills()!=null){%>
												<td align="right"><%=vo.getNoOfBills()%></td>
										<%	}else{%>
												<td align="right">0</td>
										<%	}if(vo.getGrossBill()!=null){%>
												<td align="right"><%=df.format(vo.getGrossBill())%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}if(vo.getPaidAmount()!=null){%>
												<td align="right"><%=df.format(vo.getPaidAmount())%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}if(vo.getDiscountAmount()!=null){%>
												<td align="right"><%=df.format(vo.getDiscountAmount())%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}if(vo.getCancelledAmount()!=null){%>
												<td align="right"><%=df.format(vo.getCancelledAmount())%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}if(vo.getOutstandingAmount()!=null){%>
												<td align="right"><%=df.format(vo.getOutstandingAmount())%></td>
										<%	}else{%>
												<td align="right">0.00</td>
										<%	}%>		
									</tr>
							<%	}%>
								<tfoot><tr><td></td><td></td><td></td><td><b>Total</b></td><td id="noOfBillsRev" style="font-weight:bold;" align="right"></td><td id="grossBillIdRev" style="font-weight:bold;" align="right"></td><td id="paidAmountIdRev" style="font-weight:bold;" align="right"></td><td id="disAmtIdRev" style="font-weight:bold;" align="right"></td><td id="cancelAmtIdRev" style="font-weight:bold;" align="right"></td><td id="outStdAmtIdRev" style="font-weight:bold;" align="right"></td>
										</tr></tfoot><%	} %></tbody></table> <table id="discountCancelRefundReportTbl" style="display:none" class="display">  <thead><tr>
							<th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Age</th><th>Encounter ID</th><th>Type</th><th>Amount (Rs.)</th><th>Generated Date</th><th>Generated By</th><th>Remarks</th></tr> </thead><tbody>
		          		<%  if(paymentCategory!=null && paymentCategory.equals("DiscountCancelRefundReport") && list!=null && list.size()>0){
								for (int i = 0; i < size; i++){
										SalesReportVO vo	=	(SalesReportVO)list.get(i);	%>
										<tr>
											<%	if(vo!=null){%>
													<td align="center"><%=i+1%></td>
											<%	}else{%>
													<td></td>
											<%	}if(vo.getPatientId()!=null && !vo.getPatientId().equals("")){%>
													<td><%=vo.getPatientId()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(vo.getPatientName()!=null && !vo.getPatientName().equals("") ){%>
													<td><%=vo.getPatientName()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(vo.getAge()!=null && !vo.getAge().equals("")){%>
													<td><%=vo.getAge()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(vo.getEpisodeId()!=null && !vo.getEpisodeId().equals("")){%>
													<td><%=vo.getEpisodeId()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(vo.getType()!=null && !vo.getType().equals("")){%>
													<td><%=vo.getType()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(vo.getAmount()!=null){%>
													<td align="right"><%=df.format(vo.getAmount())%></td>
											<%	}else{%>
													<td align="right">0.00</td>
											<%	}if(vo.getGeneratedDate()!=null && !vo.getGeneratedDate().equals("") ){%>
													<td><%=vo.getGeneratedDate()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(vo.getGeneratedBy()!=null && !vo.getGeneratedBy().equals("")){%>
													<td><%=vo.getGeneratedBy()%></td>
											<%	}else{%>
													<td></td>
											<%	}if(vo.getRemarks()!=null && !vo.getRemarks().equals("")){%>
													<td><%=vo.getRemarks()%></td>
											<%	}else{%>
													<td></td>
											<%	}%>		
										</tr>
							<%	}%>
								<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td><b>Total</b></td><td id="disAmtIdDCR" 	style="font-weight:bold;" align="right"></td><td></td><td></td><td></td></tr></tfoot>
						<%	} %>  </tbody></table><table id="IpDischargeListReportTbl" style="display:none" class="display"><thead><tr>
							<th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Encounter ID</th><th>Gender</th><th>Age</th><th>Admin Date Time</th><th>Disch Date Time</th><th>Admission Type</th><th>Discharge Type</th>	<th>Speciality</th><th>Attending Practitioner</th><th>Nursing Station(Code)</th><th>RoomType/BedNo</th><th>LOS</th></tr></thead><tbody>
		          	<%  if(!paymentCategory.equals("") && paymentCategory.equals("IpDischargeListReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < size; i++){
								Date admittedDate	=	null;
								Date disChargeDate	=	null;
								Long diffDays  		=  	0l;
								Object[] obj	=	(Object[])list.get(i);	%>
								<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>0 && obj[0]!=null){%>
											<td><%=obj[0].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}String patientName	=	"";
										if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName + " "+ (String)obj[2];
										}%>
										<td><%=patientName%></td>
									<%	if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}String	genderAge	=	"";
										if(obj.length>4 && obj[4]!=null){
											if(obj[4].toString().equals("Male")){
												genderAge	=	"M";
											}else if(obj[4].toString().equals("Female")){
												genderAge	=	"F";
											}%>
											<td><%=genderAge%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>5&& obj[5]!=null){
											String age	=	util.convertDatetoAge(sdf.format((Date)obj[5]));
											int age3=0;
											int age4=0;
											int age5=0;
											if(age.contains("Yrs")){
												String age2[]= age.split("Yrs");
												age3=Integer.parseInt(age2[0].trim());%>
													<td><%=age3+"Y"%></td>
										<% 	}else if(age.contains("Yr")){
												String age2[]= age.split("Yr");
												age3=Integer.parseInt(age2[0].trim());%>
													<td><%=age3+"Y"%></td>
										<%  }else if(age.contains("Mons")){
												String age2[]= age.split("Mons");
												age4=Integer.parseInt(age2[0].trim());%>
												<td><%=age4+"M"%></td>
												
										<%	}else if(age.contains("Mon")){
												String age2[]= age.split("Mon");
												age4=Integer.parseInt(age2[0].trim());%>
												<td><%=age4+"M"%></td>
										<%	}else if(age.contains("Days")){
												String age2[]= age.split("Days");
												age5=Integer.parseInt(age2[0].trim());%>
												<td><%=age5+"D"%></td>
										<%	}else if(age.contains("Day")){
												String age2[]= age.split("Day");
												age5=Integer.parseInt(age2[0].trim());%>
												<td><%=age5+"D"%></td>
										<%	}else{%>
												<td></td>
										<%	}
										}else{%>
										<td></td>
									<%	}if(obj.length>6 && obj[6]!=null){
											admittedDate	=	(Date)obj[6];%>
											<td align="right"><%=sdfDate.format((Date)obj[6])%></td>
									<%	}else{%>
										<td></td>
									<%	}if(obj.length>7 && obj[7]!=null){
											disChargeDate	=	(Date)obj[7];%>
											<td><%=sdfDate.format((Date)obj[7])%></td>
									<%	}else{%>
											<td></td>
									
									<%	}if(obj.length>8 && obj[8]!=null){%>
											<td align="center"><%=util.getIDFromDesc("episodeDesc", "divisionDesc", "MasterDivisionTbl", obj[8].toString())%></td>
									<%	}else{%>
											<td></td>
									<%	}%>
										<td>Finance</td>
									<%	if(obj.length>9 && obj[9]!=null){%>
											<td><%=obj[9].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}String docName	=	"";
										if(obj.length>10 && obj[10]!=null){
											docName = (String) obj[10];
										}if(obj.length>11 && obj[11]!=null){
											docName	=	docName + " "+ (String)obj[11];
										}%>
										<td><%=docName%></td>
									<%if(obj.length>12 && obj[12]!=null){%>
											<td><%=obj[12].toString()%></td>
									<%	}else{%>
											<td></td>
									<%	}String roomType	=	"";
										String bedNo	=	"";
										if(obj.length>13 && obj[13]!=null){
											roomType	=	obj[13].toString()+"/";
										}if(obj.length>14 && obj[14]!=null){
											bedNo	=	roomType + " "+ (String)obj[14];
										}if(bedNo!=null && !bedNo.equals("")){%>
											<td><%=bedNo%></td>
									<%	}else if(roomType!=null && !roomType.equals("")){%>
											<td><%=roomType%></td>
									<%	}else{%>
											<td></td>
									<%	}if(admittedDate!=null && disChargeDate!=null){
											Calendar currCal 	  =	 Calendar.getInstance();
											currCal.setTime(disChargeDate);
											currCal.add( Calendar.DAY_OF_YEAR, 1);
											Date nextDay 		= 	currCal.getTime();
											Date d1	=	sdf1.parse(sdf1.format(admittedDate));
											Date d2	=	sdf1.parse(sdf1.format(nextDay));
											long e	=	ExpiryDateCheck.dateDifferenceWithOrderDate(d1, d2);
											if(e!=0){%>
												<td><%=e%></td>
										<%		}else{%>
													<td>1</td>
										<%		}
										}else{%>
											<td></td>
									<%  }%>
								</tr>
						<% 	} } %></tbody></table>
				<table id="paymentModeDetailsReportTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Encounter Id</th><th>Reciept Id</th><th>Payment Type</th><th>Amount</th><th>Batch No</th><th>Payment Mode Desc</th><th>Bank</th><th>Card Holder Name</th><th>Card No</th>	<th>Card Type</th><th>Approval  no</th><th>TID No</th><th>Remarks</th><th>EFT REF</th></tr></thead><tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("PaymentModeDetails") && list!=null && list.size()>0){ 
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>9 && bean[9]!=null){%>
										<td><%=bean[9]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>10 && bean[10]!=null){%>
										<td><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>11 && bean[11]!=null){%>
										<td><%=bean[11]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>12 && bean[12]!=null){%>
										<td><%=bean[12]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>13 && bean[13]!=null){%>
										<td><%=bean[13]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>14 && bean[14]!=null){%>
										<td><%=bean[14]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>15 && bean[15]!=null){%>
										<td><%=bean[15]%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								 </tr>
								<%	} %>
							<% }%>	
				</tbody></table><table id="corporatepaymentReportTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Encounter Id</th><th>AdmissionDate</th><th>DischargeDate</th><th>Payer</th><th>Bill No</th><th>Total Bill Amount</th><th>Patient Paid Amount</th><th>Credit Amount</th><th>TDS</th><th>Discount</th><th>DisAllowance</th><th>Deductions</th><th>Remarks</th><th>Payment Mode</th><th>Bank</th><th>Received Amount</th><th>Amount Received Date</th><th>Reference No</th><th>OPT1 Ref No</th><th>OPT2 Ref No</th><th>Patient Type</th></tr></thead><tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("corporatepayment") && list!=null && list.size()>0){ 
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%><td><%=i+1%></td><%	}else{%><td></td>	<%	}if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td><%	}else{%><td></td><%	}if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td><%	}else{%><td></td>	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td><%	}else{%><td></td><%	}if(bean.length>3 && bean[3]!=null){%>
										<td><%=sdf1.format((Date)bean[3])%></td><%	}else{%><td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%><td><%=sdf1.format((Date)bean[4])%></td><%	}else{%><td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%><td><%=bean[5]%></td><%	}else{%><td></td>
								<%	}if(bean.length>6 && bean[6]!=null){%><td><%=bean[6]%></td><%	}else{%><td></td>
								<%	}if(bean.length>7 && bean[7]!=null){%><td><%=df.format(bean[7])%></td><%	}else{%><td></td>
								<%	}if(bean.length>8 && bean[8]!=null){%><td><%=df.format(bean[8])%></td><%	}else{%>
										<td></td><%	}if(bean.length>9 && bean[9]!=null){%><td><%=df.format(bean[9])%></td>
								<%	}else{%><td></td><%	}if(bean.length>10 && bean[10]!=null){%><td><%=bean[10]%></td>
								<%	}else{%><td></td><%	}if(bean.length>11 && bean[11]!=null){%><td><%=bean[11]%></td>
								<%	}else{%><td></td><%	}if(bean.length>12 && bean[12]!=null){%><td><%=bean[12]%></td>
								<%	}else{%><td></td><%	}if(bean.length>13 && bean[13]!=null){%><td><%=bean[13]%></td>
								<%	}else{%><td></td>
								<%	}if(bean.length>14 && bean[14]!=null){%>
										<td><%=bean[14]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>15 && bean[15]!=null){%>
										<td><%=bean[15]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>16 && bean[16]!=null){%>
										<td><%=bean[16]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>17 && bean[17]!=null){%>
										<td><%=df.format(bean[17])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>18 && bean[18]!=null){%>
										<td><%=sdf1.format((Date)bean[18])%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>19 && bean[19]!=null){%>
										<td><%=bean[19]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>20 && bean[20]!=null){%>
										<td><%=bean[20]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>21 && bean[21]!=null){%>
										<td><%=bean[21]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>22 && bean[22]!=null){%>
										<td><%=bean[22]%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								 </tr>
								<%	} %>
				<% }%>	
					</tbody>
				</table>
					<table id="iPBillDueReportTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Episode Id</th><th>Adm.Date</th><th>Doctor Name</th><th>Specialty</th><th>Floor</th><th>Rate</th><th>Bed Name</th><th>Payer Name</th><th>Final Bill Amount (Rs.)</th><th>Discount (Rs.)</th><th>Received Amt (Rs.)</th><th>Authorize Amount (Rs.)</th><th>Authorize By</th><th>Authorize Date</th></tr></thead><tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("IPBillDueReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%><td><%=i+1%></td><%	}else{%><td></td><%	}if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td><%	}else{%><td></td><%	}if(bean.length>1 && bean[1]!=null){%><td><%=bean[1].toString()%></td>
								<%	}else{%><td></td><%	}if(bean.length>2 && bean[2]!=null){%><td><%=bean[2]%></td><%	}else{%><td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%><td><%=sdfDate.format((Date)bean[3])%></td><%	}else{%><td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%><td><%=bean[4].toString()%></td><%	}else{%><td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> <td><%=bean[5].toString()%></td><%	}else{%><td></td>
								<%  }if(bean.length>6 && bean[6]!=null){%> <td><%=bean[6].toString()%></td><%	}else{%><td></td>
								<%  }if(bean.length>7 && bean[7]!=null){%> <td><%=bean[7].toString()%></td><%	}else{%><td></td>
								<%  }if(bean.length>8 && bean[8]!=null){%> <td><%=bean[8].toString()%></td><%	}else{%><td></td>
								<%	}if(bean.length>9 && bean[9]!=null){%><td width="25%"><%=bean[9]%></td><%	}else{%><td></td>
								<%	}if(bean.length>10 && bean[10]!=null){%><td><%=bean[10]%></td><%	}else{%><td></td>
								<%	}if(bean.length>12 && bean[12]!=null){%><td><%=bean[12]%></td><%	}else{%><td></td>
								<%	}if(bean.length>13 && bean[13]!=null){%><td><%=bean[13]%></td><%	}else{%><td></td>
								<%	}if(bean.length>14 && bean[14]!=null){%>
										<td><%=bean[14]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>15 && bean[15]!=null){%>
										<td><%=bean[15]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>16 && bean[16]!=null){%>
										<td><%=sdfDate.format((Date)bean[16])%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
							</tr>
						  <%} %>
				      <%}%>	</tbody></table>
				<table id="packageAnalysisReportTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th>Patient Id</th><th>Episode Id</th><th>Patient Name</th><th>Gender</th><th>Age</th><th>Bed Name</th><th>Payer Name</th><th>Package Name</th><th>Package Amt (Rs.)</th><th>Package Apply Date</th><th>No. Of Days Stay</th><th>Non Package Amt (Rs.)</th><th>Difference Amt (Rs.)</th></tr></thead><tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("PackageAnalysisReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%><td><%=i+1%></td><%	}else{%><td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%><td><%=bean[0]%></td>
								<%	}else{%><td></td><%	}if(bean.length>1 && bean[1]!=null){%><td><%=bean[1].toString()%></td>
								<%	}else{%><td></td><%	}if(bean.length>2 && bean[2]!=null){%><td><%=bean[2]%></td>
								<%	}else{%><td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%><td><%=bean[3].toString()%></td>
								<%	}else{%><td></td><%	}if(bean.length>4 && bean[4]!=null){%><td><%=bean[4].toString()%></td>
								<%	}else{%><td></td><%	}if(bean.length>5 && bean[5]!=null){%> <td><%=bean[5].toString()%></td>
								<%	}else{%><td></td><%  }if(bean.length>6 && bean[6]!=null){%> <td><%=bean[6].toString()%></td>
								<%	}else{%><td></td><%  }if(bean.length>7 && bean[7]!=null){%> <td><%=bean[7].toString()%></td>
								<%	}else{%><td></td><%  }if(bean.length>8 && bean[8]!=null){%> <td><%=bean[8].toString()%></td>
								<%	}else{%><td></td><%	}if(bean.length>9 && bean[9]!=null){%><td><%=sdf1.format((Date)bean[9])%></td>
								<%	}else{%><td></td><%	}if(bean.length>10 && bean[10]!=null){%><td><%=bean[10]%></td>
								<%	}else{%><td></td><%	}if(bean.length>11 && bean[11]!=null){%><td><%=bean[11]%></td>
								<%	}else{%><td></td><%	}if(bean.length>12 && bean[12]!=null){%><td><%=bean[12]%></td>
								<%	}else{%><td></td><%	}%></tr>
						  <%} %>
				      <%}%>	</tbody></table><table id="patientCashDueReportTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th>Patient Id</th><th>Episode Id</th><th>Patient Name</th><th>Adm. Date</th><th>Bed Name</th><th>Discharge Date</th><th>Discharge Type</th><th>Bill Amt (Rs.)</th><th>Discount Amt (Rs.)</th><th>Received Amt(Rs.)</th><th>Due Amt (Rs.)</th><th>Remarks</th></tr></thead><tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("PatientCashDueReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%><td><%=i+1%></td><%	}else{%><td></td><%	}if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td><%	}else{%><td></td><%	}if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td><%	}else{%><td></td><%	}if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td><%	}else{%><td></td><%	}if(bean.length>3 && bean[3]!=null){%>
										<td><%=sdf1.format((Date)bean[3])%></td><%	}else{%><td></td><%	}if(bean.length>4 && bean[4]!=null){%><td><%=bean[4].toString()%></td><%	}else{%><td></td><%	}if(bean.length>5 && bean[5]!=null){%> <td><%=sdf1.format((Date)bean[5])%></td>
								<%	}else{%><td></td><%  }if(bean.length>6 && bean[6]!=null){%> <td><%=bean[6].toString()%></td>
								<%	}else{%>	<td></td><%  }if(bean.length>7 && bean[7]!=null){%> <td><%=bean[7].toString()%></td>
								<%	}else{%><td></td><%  }if(bean.length>8 && bean[8]!=null){%> <td><%=bean[8].toString()%></td>
								<%	}else{%><td></td><%	}if(bean.length>9 && bean[9]!=null){%><td><%=bean[9].toString()%></td>
								<%	}else{%><td></td><%	}if(bean.length>10 && bean[10]!=null){%><td><%=bean[10]%></td>
								<%	}else{%><td></td><%	}if(bean.length>11 && bean[11]!=null){%><td><%=bean[11]%></td>
								<%	}else{%><td></td><%	}%>	</tr>
						  <%} %>
				      <%}%>	</tbody></table>
					  <table id="ServiceWiseReport" style="display:none" class="display">
		            <thead>
		                <tr><th>S.No</th><th>Patient Id</th> <th>Encounter Id</th><th>Dept Name</th><th>Dept Code</th><th>Sub Dept Name</th><th>Sub Dept Code</th>
							<th>Service Name</th><th>Service Code</th><th>Doctor Name</th><th>Doctor Id</th><th>Bill No</th><th>Bill Date</th><th>Bill Amount (Rs.)</th><th>Discount (Rs.)</th>
							<th>Net Bill Amount (Rs.)</th><th>Patient Contribution</th><th>Patient paid(Rs.)</th><th>Payer Contribution (Rs.)</th><th>Corporate Discount(Rs.)</th><th>Corporate Paid (Rs.)</th><th>Ref Dept</th><th>Ref Name</th>
						</tr>
		            </thead>
		            <tbody>
		          		<% if(!paymentCategory.equals("") && paymentCategory.equals("ServiceWiseReport") && list!=null && list.size()>0){ 
								Object[] bean	=	null;
							for (int i = 0; i < size; i++){
								bean	=	(Object[])list.get(i);%>
								<tr>
									<%	if(bean!=null){%><td align="center"><%=i+1%></td><%	}else{%><td></td>
									<%	}if(bean.length>0 && bean[0]!=null){%><td><%=bean[0].toString()%></td>
									<%	}else{ %><td></td><%	}if(bean.length>1 && bean[1]!=null){%><td><%=bean[1].toString()%></td>
									<%	}else{ %><td></td><%	}if(bean.length>2 && bean[2]!=null){%><td><%=bean[2].toString()%></td>
									<%	}else{ %><td></td><%	}if(bean.length>3 && bean[3]!=null){%><td><%=bean[3].toString()%></td>
									<%	}else{ %><td></td><%	}if(bean.length>4 && bean[4]!=null){%><td><%=bean[4].toString()%></td>
									<%	}else{ %><td></td><%	}if(bean.length>5 && bean[5]!=null){%><td><%=bean[5].toString()%></td>
									<%	}else{ %><td></td><%	}if(bean.length>6 && bean[6]!=null){%><td><%=bean[6].toString()%></td>
									<%	}else{ %><td></td><%	}if(bean.length>7 && bean[7]!=null){%><td><%=bean[7].toString()%></td>
									<%	}else{ %><td></td><%	}if(bean.length>8 && bean[8]!=null){%><td><%=bean[8].toString()%></td>
									<%	}else{ %><td></td><%	}if(bean.length>9 && bean[9]!=null){%><td><%=bean[9].toString()%></td>
									<%	}else{ %><td></td><%	}if(bean.length>10 && bean[10]!=null){%><td><%=bean[10].toString()%></td>
									<%	}else{ %><td></td><%	}if(bean.length>11 && bean[11]!=null){%><td><%=sdf1.format((Date)bean[11])%></td><%	}else{ %>	<td></td><%	}if(bean.length>12 && bean[12]!=null){%><td><%=df.format(bean[12])%></td><%	}else{ %><td></td><%	}if(bean.length>13 && bean[13]!=null){%><td><%=df.format(bean[13])%></td><%	}else{ %><td></td><%	}if(bean.length>14 && bean[14]!=null){%><td><%=df.format(bean[14])%></td><%	}else{ %><td></td><%	}if(bean.length>15 && bean[15]!=null){%><td><%=df.format(bean[15])%></td><%	}else{ %><td></td><%	}if(bean.length>16 && bean[16]!=null){%><td><%=df.format(bean[16])%></td><%	}else{ %><td></td><%	}if(bean.length>17 && bean[17]!=null){%><td><%=df.format(bean[17])%></td><%	}else{ %>	<td></td><%	}if(bean.length>18 && bean[18]!=null){%><td><%=bean[18]%></td><%	}else{ %><td></td><%	}if(bean.length>19 && bean[19]!=null){%><td><%=bean[19]%></td><%	}else{ %>	<td></td><%	}if(bean.length>21 && bean[21]!=null){%>
												<td><%=bean[21]%></td><%	}else{ %><td></td><%	}if(bean.length>20 && bean[20]!=null){%><td><%=bean[20]%></td><%	}else{ %><td></td>	<%	}%></tr><%	}%>
								<tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td>
										<td></td><td></td><td></td><td><b></b></td><td><b>Grand Total</b></td>
										<td id='totalBillAmt'  style="font-weight:bold;" align="right"></td><td id='totalDisAmt'  style="font-weight:bold;" align="right"></td>
										<td id='totalNetAmt'  style="font-weight:bold;" align="right"></td><td id='totalPatientContribution'  style="font-weight:bold;" align="right"></td>
										<td id='totalPatientPaid'  style="font-weight:bold;" align="right"></td><td id='totalPayerContribution'  style="font-weight:bold;" align="right"></td>
										<td id='totalCorporateDiscount'  style="font-weight:bold;" align="right"></td><td id='totalCorporatePaid'  style="font-weight:bold;" align="right"></td><td></td><td></td>
									</tr></tfoot><%	} %></tbody></table>
				<table id="DayCareFinalBillReportTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Episode ID</th><th>Doctor  Date</th><th>Other Referral</th><th>GP Referral</th><th>Bill No</th><th>Total Bill</th><th>Patient Contribution</th><th>Discount Amount</th><th>Refund Amount</th><th>Paid Amount</th>
								<th>Due Amount</th><th>Payer Contribution</th><th>Payer Discount</th><th>TDS Others</th><th>Pay Amount</th><th>Speciality</th><th>Payer Name</th><th>Daycare Type</th><th>Admission Date</th></tr></thead><tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("DayCareFinalBillReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr><%	if(bean!=null){%><td><%=i+1%></td><%	}else{%><td></td><%	}if(bean.length>0 && bean[0]!=null){%><td><%=bean[0]%></td><%	}else{%><td></td><%	}if(bean.length>1 && bean[1]!=null){%><td><%=bean[1].toString()%></td><%	}else{%><td></td><%	}if(bean.length>2 && bean[2]!=null){%><td><%=bean[2].toString()%></td><%	}else{%><td></td><%	}if(bean.length>3 && bean[3]!=null){%><td><%=bean[3].toString()%></td><%	}else{%><td></td><%	}if(bean.length>4 && bean[4]!=null){%><td><%=bean[4].toString()%></td><%	}else{%><td></td>	<%	}if(bean.length>5 && bean[5]!=null){%> <td><%=bean[5].toString()%></td>	<%	}else{%><td></td><%  }if(bean.length>6 && bean[6]!=null){%> <td><%=bean[6].toString()%></td>	<%	}else{%><td></td><%  }if(bean.length>7 && bean[7]!=null){%> <td><%=bean[7].toString()%></td>	<%	}else{%><td></td><%  }if(bean.length>8 && bean[8]!=null){%> <td><%=bean[8].toString()%></td><%	}else{%><td></td><%	}if(bean.length>9 && bean[9]!=null){%><td><%=bean[9].toString()%></td><%	}else{%><td></td>	<%	}if(bean.length>10 && bean[10]!=null){%><td><%=bean[10].toString()%></td><%	}else{%><td></td><%	}if(bean.length>11 && bean[11]!=null){%><td><%=bean[11].toString()%></td><%	}else{%><td></td><%	}if(bean.length>12 && bean[12]!=null){%><td><%=bean[12].toString()%></td><%	}else{%><td></td><%	}if(bean.length>13 && bean[13]!=null){%><td><%=bean[13].toString()%></td>	<%	}else{%><td></td><%	}if(bean.length>14 && bean[14]!=null){%><td><%=bean[14].toString()%></td><%	}else{%><td></td><%	}if(bean.length>15 && bean[15]!=null){%><td><%=bean[15].toString()%></td><%	}else{%><td></td><%	}if(bean.length>16 && bean[16]!=null){%><td><%=bean[16].toString()%></td>	<%	}else{%><td></td><%	}if(bean.length>17 && bean[17]!=null){%><td><%=bean[17].toString()%></td><%	}else{%><td></td><%	}if(bean.length>18 && bean[18]!=null){%><td><%=bean[18].toString()%></td><%	}else{%><td></td><%	}if(bean.length>19 && bean[19]!=null){%><td><%=bean[19].toString()%></td><%	}else{%><td></td><%	}if(bean.length>20 && bean[20]!=null){%><td><%=bean[20]%></td><%	}else{%><td></td><%	}%></tr> <%} %>
				      <%}%>	</tbody><tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td><b>Total</b></td><td id="totalBillAmt" style="font-weight:bold;" align="right"></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td></tr></tfoot></table>
				<table id="PayerPatientDueReportTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th>Patient Id</th><th>Episode Id</th><th>Patient Name</th><th>Payer Name</th><th>Payer Type</th><th>Admission Date</th><th>Attending Doctor</th><th>Speciality</th><th>Discharge Date</th><th>Bill No</th><th>Total Amount</th><th>Payer Contribution</th><th>Payer Discount</th><th>TDS Others</th><th>Net Payable</th><th>Amount Received</th><th>Payer Due</th></tr></thead><tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("PayerPatientDueReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])list.get(i);		 %><tr>
								<%	if(bean!=null){%><td><%=i+1%></td><%	}else{%><td></td><%	}if(bean.length>0 && bean[0]!=null){%><td><%=bean[0]%></td><%	}else{%><td></td><%	}if(bean.length>1 && bean[1]!=null){%><td><%=bean[1].toString()%></td><%	}else{%><td></td><%	}if(bean.length>2 && bean[2]!=null){%><td><%=bean[2].toString()%></td><%	}else{%><td></td><%	}if(bean.length>3 && bean[3]!=null){%><td><%=bean[3].toString()%></td><%	}else{%><td></td><%	}if(bean.length>4 && bean[4]!=null){%><td><%=bean[4].toString()%></td><%	}else{%><td></td><%	}if(bean.length>5 && bean[5]!=null){%> <td><%=bean[5].toString()%></td><%	}else{%><td></td><%  }if(bean.length>6 && bean[6]!=null){%><td><%=bean[6].toString()%></td>	<%	}else{%><td></td><%  }if(bean.length>7 && bean[7]!=null){%> <td><%=bean[7].toString()%></td>	<%	}else{%><td></td><%  }if(bean.length>8 && bean[8]!=null){%> <td><%=bean[8].toString()%></td><%	}else{%><td></td><%	}if(bean.length>9 && bean[9]!=null){%><td><%=bean[9].toString()%></td><%	}else{%><td></td><%	}if(bean.length>10 && bean[10]!=null){%><td><%=bean[10].toString()%></td><%	}else{%><td></td><%	}if(bean.length>11 && bean[11]!=null){%><td><%=bean[11].toString()%></td><%	}else{%><td></td><%	}if(bean.length>12 && bean[12]!=null){%><td><%=bean[12].toString()%></td><%	}else{%><td></td><%	}if(bean.length>13 && bean[13]!=null){%><td><%=bean[13].toString()%></td>	<%	}else{%><td></td><%	}if(bean.length>14 && bean[14]!=null){%><td><%=bean[14].toString()%></td><%	}else{%><td></td><%	}if(bean.length>15 && bean[15]!=null){%><td><%=bean[15].toString()%></td><%	}else{%><td></td><%	}if(bean.length>16 && bean[16]!=null){%><td><%=bean[16].toString()%></td><%	}else{%><td></td><%	}%></tr><%} %>
				      <%}%>	</tbody></table><table id="TATReportTbl" style="display:none" class="display"> <thead><tr>
							<th>S.No</th><th>Patient ID</th><th>Patient Name</th><th>Encounter ID</th><th>Gender</th><th>Age</th>
							<th>Payer</th><th>Financial Discharge Date&Time </th><th>SubmittedBy</th><th>Submitted Time</th>
							<th>ClamiedBy</th><th>Clamied Time</th><th>Payer Amount</th><th>Status</th></tr> </thead><tbody>
		          	<%  if(!paymentCategory.equals("") && paymentCategory.equals("TATReport") && list!=null && list.size()>0){ 
							for (int i=0;i<size;i++){
								Object[] obj	=	(Object[])list.get(i);	%>
								<tr>
									<%	if(obj!=null){%>
											<td align="center"><%=i+1%></td><%	}else{%><td></td><%	}if(obj.length>0 && obj[0]!=null){%><td><%=obj[0].toString()%></td><%	}else{%><td></td><%	}String patientName	=	"";if(obj.length>1 && obj[1]!=null){
											patientName = (String) obj[1];
										}if(obj.length>2 && obj[2]!=null){
											patientName	=	patientName + " "+ (String)obj[2];
										}%><td><%=patientName%></td><%	if(obj.length>3 && obj[3]!=null){%>
											<td><%=obj[3].toString()%></td><%	}else{%>
											<td></td><%	}String	genderAge	=	"";
										if(obj.length>4 && obj[4]!=null){
											if(obj[4].toString().equals("Male")){
												genderAge	=	"M";
											}else if(obj[4].toString().equals("Female")){
												genderAge	=	"F";
											}%>
											<td><%=genderAge%></td>
									<%	}else{%>
											<td></td>
									<%	}if(obj.length>5&& obj[5]!=null){
											String age	=	util.convertDatetoAge(sdf.format((Date)obj[5]));
											int age3=0;int age4=0;int age5=0;
											if(age.contains("Yrs")){
												String age2[]= age.split("Yrs");
												age3=Integer.parseInt(age2[0].trim());%><td><%=age3+"Y"%></td><% 	}else if(age.contains("Yr")){String age2[]= age.split("Yr");age3=Integer.parseInt(age2[0].trim());%><td><%=age3+"Y"%></td><%  }else if(age.contains("Mons")){
												String age2[]= age.split("Mons");
												age4=Integer.parseInt(age2[0].trim());%>
												<td><%=age4+"M"%></td><%	}else if(age.contains("Mon")){
												String age2[]= age.split("Mon");
												age4=Integer.parseInt(age2[0].trim());%>
												<td><%=age4+"M"%></td><%	}else if(age.contains("Days")){
												String age2[]= age.split("Days");
												age5=Integer.parseInt(age2[0].trim());%><td><%=age5+"D"%></td><%	}else if(age.contains("Day")){
												String age2[]= age.split("Day");
												age5=Integer.parseInt(age2[0].trim());%><td><%=age5+"D"%></td><%	}else{%><td></td>
										<%	} }else{%><td></td><%	}if(obj.length>6 && obj[6]!=null){%><td><%=(obj[6].toString())%></td>
									<%	}else{%>
										<td></td><%	}if(obj.length>12 && obj[12]!=null){%>
											<td><%=sdfDate.format((Date)obj[12])%></td><%	}else{%>
											<td></td><%	}if(obj.length>7 && obj[7]!=null){%><td><%=(obj[7].toString())%></td>
									<%	}else{%><td></td><%	}if(obj.length>8 && obj[8]!=null){%>
											<td><%=sdfDate.format((Date)obj[8])%></td>
									<%	}else{%><td></td><%	}if(obj.length>9 && obj[9]!=null){%><td><%=(obj[9].toString())%></td><%	}else{%><td></td><%	}if(obj.length>10 && obj[10]!=null){%><td><%=sdfDate.format((Date)obj[10])%></td><%	}else{%><td></td><%	}if(obj.length>13 && obj[13]!=null){%>
											<td><%=Double.parseDouble(obj[13].toString())%></td><%	}else{%><td></td><%	}if(obj.length>11 && obj[11]!=null){%><td><%=(obj[11].toString())%></td><%	}else{%><td></td><%	}%></tr>
						<%	}
						} %></tbody></table>
				<table id="EmergrncyReportTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Episode ID</th><th>Doctor  Date</th><th>Other Referral</th><th>GP Referral</th><th>Bill No</th><th>Total Bill</th><th>Patient Contribution</th><th>Discount Amount</th><th>Refund Amount</th><th>Paid Amount</th>
								<th> Patient Due Amount</th><th>Payer Contribution</th><th>Payer Discount</th><th>TDS Others</th><th>Pay Amount</th><th>Speciality</th><th>Payer Name</th><th>Daycare Type</th><th>Admission Date</th></tr></thead><tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("EmergencyReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%><td><%=i+1%></td><%	}else{%><td></td><%	}if(bean.length>0 && bean[0]!=null){%><td><%=bean[0]%></td><%	}else{%><td></td><%	}if(bean.length>1 && bean[1]!=null){%><td><%=bean[1].toString()%></td><%	}else{%><td></td><%	}if(bean.length>2 && bean[2]!=null){%><td><%=bean[2].toString()%></td><%	}else{%><td></td><%	}if(bean.length>3 && bean[3]!=null){%><td><%=bean[3].toString()%></td><%	}else{%><td></td><%	}if(bean.length>4 && bean[4]!=null){%><td><%=bean[4].toString()%></td><%	}else{%><td></td><%	}if(bean.length>5 && bean[5]!=null){%> <td><%=bean[5].toString()%></td><%	}else{%><td></td><%  }if(bean.length>6 && bean[6]!=null){%> <td><%=bean[6].toString()%></td><%	}else{%><td></td><%  }if(bean.length>7 && bean[7]!=null){%> <td><%=bean[7].toString()%></td><%	}else{%><td></td><%  }if(bean.length>8 && bean[8]!=null){%> <td><%=bean[8].toString()%></td><%	}else{%><td></td><%	}if(bean.length>9 && bean[9]!=null){%><td><%=bean[9].toString()%></td><%	}else{%><td></td><%	}if(bean.length>10 && bean[10]!=null){%><td><%=bean[10].toString()%></td><%	}else{%><td></td><%	}if(bean.length>11 && bean[11]!=null){%><td><%=bean[11].toString()%></td><%	}else{%><td></td><%	}if(bean.length>12 && bean[12]!=null){%><td><%=bean[12].toString()%></td><%	}else{%><td></td><%	}if(bean.length>13 && bean[13]!=null){%><td><%=bean[13].toString()%></td><%	}else{%><td></td><%	}if(bean.length>14 && bean[14]!=null){%><td><%=bean[14].toString()%></td><%	}else{%><td></td><%	}if(bean.length>15 && bean[15]!=null){%><td><%=bean[15].toString()%></td><%	}else{%><td></td><%	}if(bean.length>16 && bean[16]!=null){%><td><%=bean[16].toString()%></td><%	}else{%><td></td><%	}if(bean.length>17 && bean[17]!=null){%><td><%=bean[17].toString()%></td><%	}else{%><td></td><%	}if(bean.length>18 && bean[18]!=null){%><td><%=bean[18].toString()%></td><%	}else{%><td></td><%	}if(bean.length>19 && bean[19]!=null){%><td><%=bean[19].toString()%></td><%	}else{%><td></td><%	}if(bean.length>20 && bean[20]!=null){%><td><%=bean[20]%></td><%	}else{%><td></td><%	}%></tr>
						  <%} %>
				      <%}%>	</tbody><tfoot><tr><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td><b>Total</b></td>
					<td id="totalBillAmt1" style="font-weight:bold;" align="right"></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td></tr></tfoot></table>
					<table id="SalesReport" style="display:none" class="display">
		            <thead>
		                <tr><th align="center">S.No</th><th>Patient Id</th><th>Patient Name</th><th>Encounter Id</th><th>Inv No</th><th>Invoice Date</th><th>Dept Name</th><th>Service Name</th><th>Doctor Name</th><th>Doctor Id</th><th>Bill Amount (Rs.)</th>
						</tr></thead> <tbody>
		          	<% 	if(!paymentCategory.equals("") && paymentCategory.equals("SalesReport") && list!=null && list.size()>0){ 
							int j	=	0;
							for(int i=0;i<size;i++){
								SalesReportVO	bean	=	(SalesReportVO)list.get(i);	
								j++;%>
								<tr>
							<%	if(bean!=null){%><td align="center" ><%=j%></td><%	}else{%><td></td><%	}if(bean.getPatientId()!=null){%><td><%=bean.getPatientId()%></td><%	}else{%><td></td><%	}if(bean.getPatientName()!=null){%><td><%=bean.getPatientName()%></td><%	}else{%><td></td><%	}if(bean.getEpisodeId()!=null ){%><td><%=bean.getEpisodeId()%></td><%	}else{%><td></td><%	}if(bean.getInvoiceNo()!=null){%><td><%=bean.getInvoiceNo()%></td><%	}else{%><td></td>
							<%	}if(bean.getGeneratedDate()!=null){%><td><%=bean.getGeneratedDate()%></td><%	}else{%><td></td><%	}if(bean.getSpecialityName()!=null ){%><td><%=bean.getSpecialityName()%></td><%	}else{%><td></td><%	}if(bean.getServiceName()!=null){%><td><%=bean.getServiceName()%></td><%	}else{%><td></td>	<%	}if(bean.getDoctorName()!=null){%><td><%=bean.getDoctorName()%></td><%	}else{%><td></td><%	}if(bean.getDoctorId()!=null){%><td><%=bean.getDoctorId()%></td><%	}else{%><td></td><%	}if(bean.getAmount()!=null){	%><td align="right"><%=df.format(bean.getAmount())%></td><%	}else{%><td align="right">0.00</td><%	}%></tr><%	} %><tfoot><tr>
									<td></td><td></td><td></td><td></td><!-- <td></td><td></td><td></td><td></td> --><td></td><td></td><td></td><td></td><td><b></b></td><td><b>Grand Total</b></td><td id='totalBillAmt'  style="font-weight:bold;" align="right"></td></tr></tfoot>
					<%	} %>
		            </tbody></table>
					<table id="oPPaymentDetailsTbl" style="display:none" class="display">
						<thead><tr><th>S.No</th><th>Patient Id</th><th>Patient Name</th><th>Episode Id</th><th>Bill Amount</th><th>Received Amount</th><th>Outstanding Amount</th><th>Discount Amount</th><th>Refund Amount</th><th>Generated Date</th></tr></thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("OPPaymentDetailsReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < size; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td><%	}else{%><td></td>
								<%	}if(bean.length>0 && bean[0]!=null){%>	<td><%=bean[0]%></td><%	}else{%><td></td>
								<%	}if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>5 && bean[5]!=null){%> 
										<td><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>6 && bean[6]!=null){%> 
										<td><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%  }if(bean.length>7 && bean[7]!=null){%> 
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>8 && bean[8]!=null){%>
										<td><%=sdf1.format((Date)bean[8])%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
							</tr>
						  <%} %>
				      <%}%>	
					</tbody>
					<tfoot><td></td><td></td><td></td><td align="right"><b>Total</b></td>
						   <td  id="totalBillAmt"   style="font-weight:bold;" align="right"></td>
						   <td  id="totalRecvdAmt"  style="font-weight:bold;" align="right"></td>
						   <td  id="totalDueAmt"    style="font-weight:bold;" align="right"></td>
						   <td  id="totalDiscAmt"   style="font-weight:bold;" align="right"></td>
						   <td  id="totalRefundAmt" style="font-weight:bold;" align="right"></td><td></td>
					</tfoot>
				</table>
					<table id="TotalSalesReport" style="display:none" class="display">
		            <thead> <tr><th align="center">S.No</th><th>Patient ID</th><th>Patient Name</th><th>Encounter ID</th><th>Bill No</th><th>Bill Date</th><th>Payer</th><th>Bill Type</th><th>Bill_Amount (Rs.)</th><th>Discount (Rs.)</th><th>Refund Amount (Rs.)</th><th>Net Amount (Rs.)</th><th>Paid Amount (Rs.)</th><th>Outstanding Amount (Rs.)</th><th>Patient Contribution (Rs.)</th><th>Payer Contribution (Rs.)</th>
						</tr></thead><tbody>
		          	<% 	if(!paymentCategory.equals("") && paymentCategory.equals("TotalSalesReport") && list!=null && list.size()>0){ 
							int j	=	0;
							for(int i=0;i<size;i++){
								DailyCollectionVO	bean	=	(DailyCollectionVO)list.get(i);	
								j++;%>
								<tr>	<%	if(bean!=null){%><td align="center" ><%=j%></td><%	}else{%><td></td>
							<%	}if(bean.getPatientId()!=null ){%><td><%=bean.getPatientId()%></td>
							<%	}else{%><td></td><%	}if(bean.getPatName()!=null){%><td><%=bean.getPatName()%></td>
							<%	}else{%><td></td><%	}if(bean.getEpisodeId()!=null){%><td><%=bean.getEpisodeId()%></td>
							<%	}else{%><td></td><%	}if(bean.getBillNO()!=null){%><td><%=bean.getBillNO()%></td>
							<%	}else{%><td></td><%	}if(bean.getBillDate()!=null){%><td><%=bean.getBillDate()%></td>
							<%	}else{%><td></td><%	}
								String	payerSub	=	"";
								if(bean.getPayerType()!=null ){
									int PayerTypeLength	=	bean.getPayerType().length();
									if(PayerTypeLength>7){%>
										<td><%=bean.getPayerType().substring(0,7)%></td>
								<%	}else{%><td><%=bean.getPayerType()%></td><%	}}else{%><td></td>
							<%	}if(bean.getBillType()!=null ){%><td><%=bean.getBillType()%></td><%	}else{%><td></td>
							<%	}if(bean.getBillAmount()!=null){%><td align="right"><%=df.format(bean.getBillAmount())%></td>
							<%	}else{%><td>0.00</td><%	}if(bean.getDiscount()!=null){%><td align="right"><%=df.format(bean.getDiscount())%></td><%	}else{%><td>0.00</td><%	}if(bean.getCancelAmount()!=null){%>
									<td align="right"><%=df.format(bean.getCancelAmount())%></td><%	}else{%><td>0.00</td>
							<%	}if(bean.getNetAmt()!=null){%><td align="right"><%=df.format(bean.getNetAmt())%></td><%	}else{%>
									<td>0.00</td><%	}if(bean.getPaidAmt()!=null){%>
									<td align="right"><%=df.format(bean.getPaidAmt())%></td><%	}else{%><td>0.00</td>
							<%	}if(bean.getOutStandAmt()!=null){%><td align="right"><%=df.format(bean.getOutStandAmt())%></td>
							<%	}else{%><td>0.00</td>
							<%	}if(bean.getPatientContribution()!=null){	%><td align="right"><%=df.format(bean.getPatientContribution())%></td><%	}else{%><td align="right">0.00</td>
							<%	}if(bean.getPayerContribution()!=null){	%>
									<td align="right"><%=df.format(bean.getPayerContribution())%></td><%	}else{%>
									<td align="right">0.00</td><%	}%></tr>	
						<%	}%><tfoot><tr>	<td></td><td></td><td></td><td></td><td></td><td></td><td></td><td></td><td id='totalBillAmt'  style="font-weight:bold;" align="right"></td><td id='totalDisAmt'  style="font-weight:bold;" align="right"></td><td id='totalCancelAmt'  style="font-weight:bold;" align="right"></td><td id='totalNetAmt'  style="font-weight:bold;" align="right"></td><td id='totalPaidAmt'  style="font-weight:bold;" align="right"></td><td id='outstandAmt'  style="font-weight:bold;" align="right"></td><td id='patCont'  style="font-weight:bold;" align="right"></td><td id='payerCont'  style="font-weight:bold;" align="right"></td>	</tr></tfoot>
					<%	} %></tbody> </table><table id="SpecialDeposits" style="display:none" class="display">
<thead> <tr><th>S.No</th><th>Patient Id</th> <th>Patient Name</th><th>Transaction Type</th><th>Deposit Id</th><th>Refund Id</th><th>Amount</th><th>Payment Mode</th><th>Generated By</th><th>Generated Date  </th></tr> </thead><tbody>
<% if(!paymentCategory.equals("") && paymentCategory.equals("SpecialDeposits") && list!=null && list.size()>0){ 
for (int i = 0; i < size; i++){SpecialDepositVO vo	=	(SpecialDepositVO)list.get(i);%><tr><%	if(vo!=null){%>
<td align="center"><%=i+1%></td>	<%	}else{%><td></td>	<%	}if(vo.getPatientId()!=null && !vo.getPatientId().equals("")){
%><td><%=vo.getPatientId()%></td><%	}else{%><td></td><%	}if(vo.getPatName()!=null && !vo.getPatName().equals("")){%><td><%=vo.getPatName()%></td><%	}else{%><td></td><%	}if(vo.getTransactionType()!=null && !vo.getTransactionType().equals("")){%><td><%=vo.getTransactionType()%></td><%	}else{%><td></td><%	}if(vo.getDepositId()!=null && !vo.getDepositId().equals("")){%><td><%=vo.getDepositId()%></td><%	}else{%>	<td></td><%	}if(vo.getRefundId()!=null && !vo.getRefundId().equals("")){%><td><%=vo.getRefundId()%></td><%	}else{%><td></td><%	}if(vo.getAmount()!=null){%><td align="right"><%=df.format(vo.getAmount())%></td><%	}else{%><td align="right">0.00</td><%	}if(vo.getPaymentMode()!=null){%><td><%=vo.getPaymentMode()%></td><%	}else{%><td></td><%	}if(vo.getGeneratedBy()!=null){%>	<td><%=vo.getGeneratedBy()%></td><%	}else{%>	<td></td><%	}	if(vo.getGeneratedDate()!=null){%><td><%=vo.getGeneratedDate()%></td>	<%	}else{%><td></td>	<%	}%>	</tr><% 		}%><%}%>
</tbody><tfoot><td></td><td></td><td></td><td></td> <td></td><td align="right"><b>Total :</b></td>
<td  id="depositTotal" style="font-weight:bold;" align="left"></td><td></td> <td></td></tfoot></table><%if(list!=null && list.size()>0)list.clear(); %></div><style type="text/css">div#demo_jui th, div#demo_jui td {	font-size: 10px;}	</style></form></div></div></body>