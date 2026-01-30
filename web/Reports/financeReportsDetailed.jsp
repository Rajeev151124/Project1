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
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="com.cgsl.neura.utility.TimeDiff" %>
<%@ page import="java.util.Calendar" %>
<%@ page import="com.cgsl.neura.login.ExpiryDateCheck" %>
<%@ page import="com.cgsl.neura.bean.TurnArndPayrBillSubmitTbl" %>
<jsp:useBean id="userForm" class="com.cgsl.neura.bean.UserProfilesTbl" scope="page" />
<%		
	TokenProcessor tp		=	TokenProcessor.getInstance();
	Utility util 			= 	Utility.getInstance();
	SimpleDateFormat sdf	=	new SimpleDateFormat(util.getDateFormat());
	SimpleDateFormat sdf1	=	new SimpleDateFormat("dd/MM/yyyy");
	SimpleDateFormat sdf2	=	new SimpleDateFormat("dd-MMM-yy");
	SimpleDateFormat sdf3	=	new SimpleDateFormat("yyyy-MM-dd");
	SimpleDateFormat sdfDate=	new SimpleDateFormat("dd/MM/yyyy HH:mm");
	SimpleDateFormat sdfTime=	new SimpleDateFormat("HH:mm");
	DecimalFormat df     	= 	new DecimalFormat("#0.00");
	tp.saveToken(request);
	Integer loginUserId	= 0;
	HttpSession userSession	=	request.getSession(false);
	if(userSession.getAttribute("LoginDetails") != null) {
		userForm = (UserProfilesTbl)userSession.getAttribute("LoginDetails");
		loginUserId = userForm.getUserId();
	}
	ArrayList list	=	null;
	//ArrayList  userwiseSummeryRpt = null;
	int listSize	=	0;
	if(request.getAttribute("paymentCategoryList")!=null){
		list	=	(ArrayList)request.getAttribute("paymentCategoryList");
		listSize	=	list.size();
	}
	//if(request.getAttribute("paymentCategoryMap")!=null){
		//userwiseSummeryRpt	=	(ArrayList)request.getAttribute("paymentCategoryMap");
	//}
	HttpSession	session1	=	request.getSession(false);
	String userName			=	session1.getAttribute("LoginUser").toString();
	%>
	<head>
		<script type="text/javascript" src="js/validations.js"></script>
		<script type="text/javascript" src="js/ajax.js"></script>	
		<script type="text/javascript" src="js/financeReportDetailed.js"></script>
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
						Date toDate			= null;
						String paymentCategory	= "";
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
						if(request.getAttribute("paymentCategory")!=null && !request.getAttribute("paymentCategory").equals("")){
							paymentCategory	=	(String)request.getAttribute("paymentCategory");%>
							$("#paymentCategory option[value='<%=paymentCategory%>']").attr("selected","selected");
							document.getElementById("rprtText").innerHTML=$("#paymentCategory option:selected").text().toUpperCase();
					 <% }
						if(!paymentCategory.equals("") && paymentCategory.equals("PatientLedgerReport")){%>
							PatientLedgerReportTbl("<%=userName%>");
					        document.getElementById('PatientLedgerReportTbl').style.display	=	"table";
						<% }if(!paymentCategory.equals("") && paymentCategory.equals("ARSDuesReport")){%>
							ARSDuesReportTbl("<%=userName%>");
					        document.getElementById('ARSDuesReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("CompanyWiseDisallowanceReport")){%>
							CompanyWiseDisallowanceReportTbl("<%=userName%>");
					        document.getElementById('CompanyWiseDisallowanceReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("CashDuesIP")){%>
							CashDuesIPTbl("<%=userName%>");
					        document.getElementById('CashDuesIPTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("AllCompanySummaryReport")){%>
							AllCompanySummaryReportTbl("<%=userName%>");
					        document.getElementById('AllCompanySummaryReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("ServiceWiseCollectionReport")){%>
							ServiceWiseCollectionReportTbl("<%=userName%>");
					        document.getElementById('ServiceWiseCollectionReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("SpecialDepositLedgerReport")){%>
							SpecialDepositLedgerReportTbl("<%=userName%>");
					        document.getElementById('SpecialDepositLedgerReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("RadiotherapyFractionsConsolidatedReport")){%>
							RadiotherapyFractionsConsolidatedReportTbl("<%=userName%>");
					        document.getElementById('RadiotherapyFractionsConsolidatedReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("DoctorWiseRadiotherapyConsolidatedReport")){%>
							DoctorWiseRadiotherapyConsolidatedReportTbl("<%=userName%>");
					        document.getElementById('DoctorWiseRadiotherapyConsolidatedReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("RTDuesReport")){%>
							RTDuesReportTbl("<%=userName%>");
					        document.getElementById('RTDuesReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("ScrollReport")){%>
							ScrollReportTbl("<%=userName%>");
					        document.getElementById('ScrollReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("CreditCardCollectionReport")){%>
							CreditCardCollectionReportTbl("<%=userName%>");
					        document.getElementById('CreditCardCollectionReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("ChequeCollectionsReport")){%>
							ChequeCollectionsReportTbl("<%=userName%>");
					        document.getElementById('ChequeCollectionsReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("CashBookReport")){%>
							CashBookReportTbl("<%=userName%>");
					        document.getElementById('CashBookReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("DepartmentWiseCollectionsDetailReport")){%>
							DepartmentWiseCollectionsDetailReportTbl("<%=userName%>");
					        document.getElementById('DepartmentWiseCollectionsDetailReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("DepartmentWiseserviceCollectionsReport")){%>
							DepartmentWiseserviceCollectionsReportTbl("<%=userName%>");
					        document.getElementById('DepartmentWiseserviceCollectionsReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("DepartmentWiseCollectionsConsolidated")){%>
							DepartmentWiseCollectionsConsolidatedTbl("<%=userName%>");
					        document.getElementById('DepartmentWiseCollectionsConsolidatedTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("CashDuesOP")){%>
							CashDuesOPTbl("<%=userName%>");
					        document.getElementById('CashDuesOPTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("IPDepartmentWiseCollectionsDetailReport")){%>
							IPDepartmentWiseCollectionsDetailReportTbl("<%=userName%>");
					        document.getElementById('IPDepartmentWiseCollectionsDetailReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("IPDepartmentWiseServiceCollectionsReport")){%>
							IPDepartmentWiseServiceCollectionsReportTbl("<%=userName%>");
					        document.getElementById('IPDepartmentWiseServiceCollectionsReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("IPDepartmentWiseCollectionsConsolidated")){%>
							IPDepartmentWiseCollectionsConsolidatedTbl("<%=userName%>");
					        document.getElementById('IPDepartmentWiseCollectionsConsolidatedTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("CreditDuesReport")){%>
							CreditDuesReportTbl("<%=userName%>");
					        document.getElementById('CreditDuesReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("CompanyWiseOutstandingReport")){%>
							CompanyWiseOutstandingReportTbl("<%=userName%>");
					        document.getElementById('CompanyWiseOutstandingReportTbl').style.display	=	"table";
						<% 	}if(!paymentCategory.equals("") && paymentCategory.equals("OPCreditBillsList")){%>
							OPCreditBillsListTbl("<%=userName%>");
					        document.getElementById('OPCreditBillsListTbl').style.display	=	"table";
						<% 	}
						
						%>
						<% 	if(!paymentCategory.equals("") && paymentCategory.equals("Discountsperiodreport")){%>
							DiscountsperiodreportTbl("<%=userName%>");
							document.getElementById('DiscountsperiodreportTbl').style.display= "table";
						<% }if(!paymentCategory.equals("") && paymentCategory.equals("Rtservicefraction")){%>
							RtservicefractionTbl("<%=userName%>");
							document.getElementById('RtservicefractionTbl').style.display= "table";
						 <%}if(!paymentCategory.equals("") && paymentCategory.equals("Rtdoctorfraction")){%>
							RtdoctorfractionTbl("<%=userName%>");
							document.getElementById('RtdoctorfractionTbl').style.display= "table";
						 <%}%>
			});				
		</script>
	</head>
	<body>
		<div id="content">            
			<div id="wrapper_report">
				<div style="" id="titletxt">
					<h3>Finance Reports Detailed</h3>    
				</div>
				<form id="searchForm" name="searchForm" action="financeReportsDetailedAction.do" method="post">		
							<table>
								<tr>
									<td>Payment Report Category<span class="mandatory">*</span></td>
									<td><select style="background-color: #ECF6C3;width: 120px;" name="paymentCategory" id="paymentCategory" class="validate[required]" onChange="abc1(this.value);" >	
											<option value="">Select</option>
									<%		try {
												Hashtable ht		= 	util.getReportsListBasedOnUser(loginUserId,"FinanceDetailed");
												ArrayList listOfIds =	(ArrayList)ht.get("Ids");
												String id			=	""; 
												String desc			=	"";
												int listOfIdsSize		=	listOfIds.size();
												if(listOfIds != null) {
													for(int i=0;i<listOfIdsSize;i++) {
														id 			= 	listOfIds.get(i).toString();
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id.trim()%>"> <%=desc%></option>					 
									<%				}
												}
												ht.clear();
											}catch(Exception ex) {
												ex.printStackTrace();
											} 	%>
										</select>
									</td>
									<td>From Date<span class="mandatory">*</span></td>
									<td><input type="text" id="fromDate" name="fromDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],past[now]] text-input datepicker"/>
										<input type="hidden" name="frDate" id="frDate"/></td>
									<td>To Date<span class="mandatory">*</span></td>
									<td><input type="text" id="toDate" name="toDate" style="background-color: #ECF6C3;" class="input_field_medium validate[required,custom[custdate],future[#fromDate],past[now]] text-input datepicker"/>
										<input type="hidden" name="tDate" id="tDate"/></td>
									
								</tr>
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
												if(listOfIds != null && listOfIds.size()>0) {
													int listOfIdSize	=	listOfIds.size();
													for(int i=0;i<listOfIdSize;i++) {
														id 			= 	Integer.parseInt(listOfIds.get(i).toString());
														desc 		= 	ht.get(id).toString();	%>
														<option value="<%=id%>"> <%=desc%></option>					 
									<%				}
												}ht.clear();
												}catch(Exception ex) {
													ex.printStackTrace();
												} 	%>
										</select>
									</td>
								
								</tr>
							</table>	
							
					<table width="100%">								
						<tr>
							<th class="tblFooters" align="right" colspan="2">
								<input type="submit" id="printReport" name="printReport" value="Search" onclick="set('dailyCollectionReport')" />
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
			<div id="demo_jui">
		        <table id="PatientLedgerReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Bill No</th>
								<th>Bill Date</th>
								<th>Receipt ID</th>
								<th>Total Bill Amount</th>
								<th>Discount Amount</th>
								<th>Net Amount</th>
								<th>Cash/Payer</th>
								
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("PatientLedgerReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=sdf1.format((Date)bean[3])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				
				<table id="ARSDuesReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th></th>
								<th>MR No</th>
								<th>Encounter Id</th>
								<th>Patient Name</th>
								<th>Patient Category</th>
								<th>Ward</th>
								<th>Floor</th>
								<th>Bed</th>
								<th>Admission Date</th>
								<th>Admission Time</th>
								<th>Doctor</th>
								<th>Utilized Amount</th>
								<th>Approval Amount</th>
								<th>WAP</th>
								<th>Case No.</th>
								<th>Remarks</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("ARSDuesReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=sdf1.format((Date)bean[7])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=sdfTime.format((Date)bean[8])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>9 && bean[9]!=null){%>
									<td><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>10 && bean[10]!=null){%>
										<td><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>11 && bean[11]!=null){%>
										<td><%=bean[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>12 && bean[12]!=null){%>
										<td><%=bean[12].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>13 && bean[13]!=null){%>
										<td><%=bean[13].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>14 && bean[14]!=null){%>
										<td><%=bean[14].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				
				<table id="CompanyWiseDisallowanceReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th></th>
								<th>MR No</th>
								<th>Encounter Id</th>
								<th>Patient Name</th>
								<th>Corporate Payment ID</th>
								<th>Bill No.</th>
								<th>Generated Date</th>
								<th>Net Amount</th>
								<th>Credit Amount</th>
								<th>Received Amount</th>
								<th>Disallowance</th>
								<th>TDS</th>
								<th>Discount</th>
								<th>Outstanding Amount</th>
								<th>Payer Name</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("CompanyWiseDisallowanceReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=sdf1.format((Date)bean[5])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>9 && bean[9]!=null){%>
									<td><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>10 && bean[10]!=null){%>
										<td><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>11 && bean[11]!=null){%>
										<td><%=bean[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>12 && bean[12]!=null){%>
										<td><%=bean[12].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>13 && bean[13]!=null){%>
										<td><%=bean[13].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									
								%>
								 </tr>
								<%	} %>
							
				<% }%>	
					</tbody>
				</table>
				
			<table id="CashDuesIPTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th></th>
								<th>MR No</th>
								<th>Encounter Id</th>
								<th>Encounter Type</th>
								<th>Patient Name</th>
								<th>Bed</th>
								<th>Floor</th>
								<th>Ward</th>
								<th>Admission Date</th>
								<th>Doctor</th>
								<th>Utilized Amount</th>
								<th>Deposit</th>
								<th>Receipt</th>
								<th>Balance</th>
								<th>Status</th>
								<th>Remarks</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("CashDuesIP") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=sdf1.format((Date)bean[7])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>9 && bean[9]!=null){%>
									<td><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>10 && bean[10]!=null){%>
										<td><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>11 && bean[11]!=null){%>
										<td><%=bean[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>12 && bean[12]!=null){%>
										<td><%=bean[12].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>13 && bean[13]!=null){%>
										<td><%=bean[13].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>14 && bean[14]!=null){%>
										<td><%=bean[14].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
					
				<table id="AllCompanySummaryReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th></th>
								<th>Company</th>
								<th>No.of Patients</th>
								<th>Total Bill Amount</th>
								<th>Total Discount</th>
								<th>Total Adv/Co Payment</th>
								<th>Credit Amount</th>
								<th>TAX</th>
								<th>Total Net Amount</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("AllCompanySummaryReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
	
				<table id="ServiceWiseCollectionReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th></th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Service Name</th>
								<th>Generated Date</th>
								<th>Generated Time</th>
								<th>Amount</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("ServiceWiseCollectionReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=sdf1.format((Date)bean[3])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=sdfTime.format((Date)bean[4])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				<table id="DiscountsperiodreportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Bill No</th>
								<th>Generated Date</th>
								<th>Company</th>
								<th>Total Amount</th>
								<th>Paid Amount</th>
								<th>Total Discount Amount</th>
								<th>Net Amount</th>
								<th>Bill Status</th>								
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("Discountsperiodreport") && list!=null && list.size()>0){ 
							
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=sdf1.format((Date)bean[3])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>6 && bean[6]!=null){%>
								<td><%=bean[6]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>7 && bean[7]!=null){%>
								<td><%=bean[7]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>8 && bean[8]!=null){%>
								<td><%=bean[8]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>9 && bean[9]!=null){%>
								<td><%=bean[9]%></td>
								<%	}else{%>
										<td></td>
								<%	}	
								 %>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				<table id="RtservicefractionTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>RT No</th>
								<th>Patient Name</th>
								<th>Service Name</th>
								<th>Doctor Name</th>
								<th>Payer</th>
								<th>Generated Date</th>							
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("Rtservicefraction") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>6 && bean[6]!=null){%>
										<td><%=sdf1.format((Date)bean[6])%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								 </tr>
								<%	}%>			
							<% }%>	
					</tbody>
				</table>
				<table id="RtdoctorfractionTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>RT No</th>
								<th>Patient Name</th>
								<th>Service Name</th>
								<th>Doctor Name</th>
								<th>Payer</th>
								<th>Generated Date</th>							
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("Rtdoctorfraction") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>6 && bean[6]!=null){%>
										<td><%=sdf1.format((Date)bean[6])%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								 </tr>
								<%	}%>			
							<% }%>	
					</tbody>
				</table>
				
				<table id="SpecialDepositLedgerReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th></th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Deposit ID</th>
								<th>Deposit Date</th>
								<th>Type of Transactions</th>
								<th>Amount</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("SpecialDepositLedgerReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=sdf1.format((Date)bean[3])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				
				<table id="RadiotherapyFractionsConsolidatedReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th></th>
								<th>Service Name</th>
								<th>ARS Count</th>
								<th>Cash Count</th>
								<th>Credit Count</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("RadiotherapyFractionsConsolidatedReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
										
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				<table id="DoctorWiseRadiotherapyConsolidatedReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th></th>
								<th>Doctor Name</th>
								<th>ARS Count</th>
								<th>Cash Count</th>
								<th>Credit Count</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("DoctorWiseRadiotherapyConsolidatedReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				
				<table id="RTDuesReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>MR No.</th>
								<th>Patient Name</th>
								<th>Bill No</th>
								<th>Start Date</th>
								<th>End Date</th>
								<th>Prescribed Fraction</th>
								<th>Utilized Fraction</th>
								<th>Balance Fraction</th>
								<th>Total Bill Amount</th>
								<th>Paid Amount</th>
								<th>Net Amount</th>
								<th>Doctor Name</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("RTDuesReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=sdf1.format((Date)bean[3])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=sdf1.format((Date)bean[4])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								if(bean.length>9 && bean[9]!=null){%>
										<td><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>10 && bean[10]!=null){%>
										<td><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>11 && bean[11]!=null){%>
									<td><%=bean[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				<table id="ScrollReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>MR No.</th>
								<th>Episode No.</th>
								<th>Patient Name</th>
								<th>Invoice No.</th>
								<th>Receipt No.</th>
								<th>Cash</th>
								<th>Credit Card</th>
								<th>Cheque</th>
								<th>Remarks</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("ScrollReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				
				<table id="CreditCardCollectionReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>MR No.</th>
								<th>Episode No.</th>
								<th>Patient Name</th>
								<th>Invoice No.</th>
								<th>Receipt No.</th>
								<th>Amount</th>
								<th>Credit Card No.</th>
								<th>CC Invoice No.</th>
								<th>TID No.</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("CreditCardCollectionReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				
				<table id="ChequeCollectionsReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>MR No.</th>
								<th>Episode No.</th>
								<th>Patient Name</th>
								<th>Invoice No.</th>
								<th>Receipt No.</th>
								<th>Amount</th>
								<th>Cheque No.</th>
								<th>Cheque Date</th>
								<th>Bank Name</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("ChequeCollectionsReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=sdf1.format((Date)bean[7])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				
				<table id="CashBookReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>MR No.</th>
								<th>Episode No.</th>
								<th>Patient Name</th>
								<th>Invoice No.</th>
								<th>Receipt No.</th>
								<th>Amount</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("CashBookReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				<table id="DepartmentWiseCollectionsDetailReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Service Name</th>
								<th>Department</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Generated Date</th>
								<th>Episode ID</th>
								<th>Bill ID</th>
								<th>Cash</th>
								<th>Credit</th>
								<th>Discount Amount</th>
								<th>Net Amount</th>
										
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("DepartmentWiseCollectionsDetailReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=sdf1.format((Date)bean[4])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>9 && bean[9]!=null){%>
										<td><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>10 && bean[10]!=null){%>
										<td><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				<table id="DepartmentWiseserviceCollectionsReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Service</th>
								<th>Cash(no. of patients)</th>
								<th>ARS(no. of patients</th>
								<th>Others Credits(no. of patients)	</th>
								<th>No of Patients</th>
								<th>Cash Amount</th>
								<th>Credit Amount</th>
								<th>Discount Amount</th>
								<th>Net Amount</th>
														
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("DepartmentWiseserviceCollectionsReport") && list!=null && list.size()>0){ 
							for (int i = 0; i <listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				<table id="DepartmentWiseCollectionsConsolidatedTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Department Name</th>
								<th>Cash(no. of patients)</th>
								<th>ARS(no. of patients</th>
								<th>Others Credits(no. of patients)	</th>
								<th>No of Patients</th>
								<th>Cash Amount</th>
								<th>Credit Amount</th>
								<th>Discount Amount</th>
								<th>Net Amount</th>	
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("DepartmentWiseCollectionsConsolidated") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				<table id="CashDuesOPTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Bill No.</th>
								<th>Patient ID</th>
								<th>Encounter Id</th>
								<th>Generated Date</th>
								<th>Patient Name</th>
								<th>Gross Amount</th>
								<th>Discount Amount</th>
								<th>Paid Amount</th>
								<th>Dues</th>
								<th>Bill Status</th>
								<th>Generated By</th>							
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("CashDuesOP") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=sdf1.format((Date)bean[3])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>9 && bean[9]!=null){%>
									<td><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>10 && bean[10]!=null){%>
										<td><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				<table id="IPDepartmentWiseCollectionsDetailReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Service Name</th>
								<th>Department</th>
								<th>Patient ID</th>
								<th>Patient Name</th>
								<th>Generated Date</th>
								<th>Episode ID</th>
								<th>Bill ID</th>
								<th>Cash</th>
								<th>Credit</th>
								<th>Discount Amount</th>
								<th>Net Amount</th>
										
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("IPDepartmentWiseCollectionsDetailReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=sdf1.format((Date)bean[4])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>9 && bean[9]!=null){%>
										<td><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>10 && bean[10]!=null){%>
										<td><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				<table id="IPDepartmentWiseServiceCollectionsReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Service</th>
								<th>Cash(no. of patients)</th>
								<th>ARS(no. of patients</th>
								<th>Others Credits(no. of patients)	</th>
								<th>No of Patients</th>
								<th>Cash Amount</th>
								<th>Credit Amount</th>
								<th>Discount Amount</th>
								<th>Net Amount</th>
														
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("IPDepartmentWiseServiceCollectionsReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				<table id="IPDepartmentWiseCollectionsConsolidatedTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Department Name</th>
								<th>Cash(no. of patients)</th>
								<th>ARS(no. of patients</th>
								<th>Others Credits(no. of patients)	</th>
								<th>No of Patients</th>
								<th>Cash Amount</th>
								<th>Credit Amount</th>
								<th>Discount Amount</th>
								<th>Net Amount</th>	
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("IPDepartmentWiseCollectionsConsolidated") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1].toString()%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				<table id="CreditDuesReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th></th>
								<th>Patient ID</th>
								<th>Encounter Id</th>
								<th>Patient Name</th>
								<th>Payer</th>
								<th>Ward</th>
								<th>Floor</th>
								<th>Bed</th>
								<th>Generated Date</th>
								<th>Utilized Amount</th>
								<th>Deposit</th>
								<th>Balance</th>
								<th>Status</th>
								<th>Remarks</th>
								<th>Doctor</th>
															
							</tr>
						</thead>
						<tbody>
						<% if(paymentCategory!=null && paymentCategory.equals("CreditDuesReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=sdf1.format((Date)bean[7])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>9 && bean[9]!=null){%>
									<td><%=bean[9].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>10 && bean[10]!=null){%>
										<td><%=bean[10].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>11 && bean[11]!=null){%>
										<td><%=bean[11].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>12 && bean[12]!=null){%>
										<td><%=bean[12].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>13 && bean[13]!=null){%>
										<td><%=bean[13].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								%>
								 </tr>
								<%	}%>
							
				<% }%>	
					</tbody>
				</table>
				
				<table id="CompanyWiseOutstandingReportTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Patient ID</th>
								<th>Encounter Id</th>
								<th>Patient Name</th>
								<th>Bill No.</th>
								<th>Generated Date</th>
								<th>Gross Amount</th>
								<th>Discount Amount</th>
								<th>Paid Amount</th>
								<th>Outstanding Amount</th>
														
							</tr>
						</thead>
						<tbody>
					<%  if(paymentCategory!=null && paymentCategory.equals("CompanyWiseOutstandingReport") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=sdf1.format((Date)bean[4])%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>7 && bean[7]!=null){%>
										<td><%=bean[7].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>8 && bean[8]!=null){%>
										<td><%=bean[8].toString()%></td>
								<%	}else{%>
										<td></td>
								<%	}
								%>
								 </tr>
								<%	} %>
							
				<% }%>	
					</tbody>
				</table>
				<table id="OPCreditBillsListTbl" style="display:none" class="display">
						<thead>
							<tr>
								<th>S.No</th>
								<th>Payer</th>
								<th>Bill No</th>
								<th>Bill Amount</th>
								<th>Discount</th>
								<th>Co Payment</th>
								<th>Net Amount</th>
								<th>Approval Amount</th>							
							</tr>
						</thead>
						<tbody>
					<%  if(paymentCategory!=null && paymentCategory.equals("OPCreditBillsList") && list!=null && list.size()>0){ 
							for (int i = 0; i < listSize; i++){
								Object[] bean	=	(Object[])list.get(i);		 %>
								<tr>
								<%	if(bean!=null){%>
										<td><%=i+1%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>0 && bean[0]!=null){%>
										<td><%=bean[0]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>1 && bean[1]!=null){%>
										<td><%=bean[1]%></td>
								<%	}else{%>
										<td></td>
							 	<%	}
									if(bean.length>2 && bean[2]!=null){%>
										<td><%=bean[2]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>3 && bean[3]!=null){%>
										<td><%=bean[3]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>4 && bean[4]!=null){%>
										<td><%=bean[4]%></td>
								<%	}else{%>
										<td></td>
								<%	}
									if(bean.length>5 && bean[5]!=null){%>
										<td><%=bean[5]%></td>
								<%	}else{%>
										<td></td>
								<%	}if(bean.length>6 && bean[6]!=null){%>
										<td><%=bean[6]%></td>
								<%	}else{%>
										<td></td>
								<%	}%>
								 </tr>
								<%	} %>			
							<% }%>	
					</tbody>
				</table>
			<%	if(list!=null && list.size()>0){
					System.out.println("------before------"+list.size());
					list.clear();
					System.out.println("------after------"+list.size());
				}%>
			</div>
			<style type="text/css">
				div#demo_jui th, div#demo_jui td {
					font-size: 10px;
				}				
			</style></form></div></div></body>